package dev.clutch.module.impl.donut;

import dev.clutch.Client;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventTick;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.module.setting.StringSetting;
import dev.clutch.schematic.AuctionPriceIndex;
import dev.clutch.schematic.MovementController;
import dev.clutch.schematic.PathFinder;
import dev.clutch.schematic.Procurement;
import dev.clutch.schematic.ProgressStore;
import dev.clutch.schematic.Schematic;
import dev.clutch.schematic.SchematicLoader;
import dev.clutch.screen.SchematicBuilderScreen;
import dev.clutch.utils.misc.Sf;
import dev.clutch.utils.render.Render3DUtils;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;

/**
 * Stationary schematic builder for DonutSMP.
 *
 * <p><b>Go 1 placement.</b> Loads Sponge {@code .schem} files, previews them as wireframes,
 * and places pending blocks within reach of the player's eye. The player is rotated toward
 * each placement face instead of snapping, and the vanilla block interaction is used so the
 * server sees a normal right-click.</p>
 *
 * <p><b>Go 2 procurement.</b> When placement cannot continue because a required item is not
 * in the hotbar, the builder enters a phase state machine
 * ({@code BUILDING -> NEED_MATERIALS -> WITHDRAWING/BUYING -> BUILDING}), stocks items from
 * empty hotbar slots, withdraws from configured chests, and buys from the auction through
 * {@link Procurement}. The placed {@link BitSet} is never reset, so the build resumes from
 * exactly the same block. {@code PAUSED_OUT_OF_REACH} and {@code DONE} cover the stationary
 * and finished states.</p>
 *
 * <p><b>Implemented:</b> schematic parsing (v1/v2/v3, gzip or raw), origin capture,
 * bottom-up deterministic placement, reach/LOS/support/entity checks, hotbar selection and
 * stocking, progress, wireframe preview, auction price cache (page 1, minimum price), ETA,
 * requirement/ownership/cost reporting, an info screen, the procurement engine, and the Go 3
 * autonomy layer: A* pathfinding over standable nodes, a vanilla-input movement controller,
 * automatic travel to the next placement spot, and resumable progress files.</p>
 *
 * <p><b>Go 3 movement.</b> When a full sweep finds nothing placeable, the builder asks
 * {@link PathFinder} for the cheapest walkable route to any standing spot from which an
 * unplaced block is within reach and visible, then lets {@link MovementController} walk
 * there with ordinary key presses. Travel is one trip per out-of-reach cycle and is capped
 * by a per-session budget. The phase machine gains {@code TRAVELING}; placed progress is
 * persisted by {@link ProgressStore}.</p>
 *
 * <p><b>Deliberately not implemented:</b> crafting, block-entity NBT, exact block-state
 * orientation replication, {@code .litematic} parsing, parkour/sprint-jump movement,
 * bridging, scaffolding and block breaking. The pathfinder will refuse a gap it cannot jump
 * conservatively, so a build that requires bridging must still be reached manually.</p>
 */
@ModuleAnnotation(name = "Schematic Builder", category = Category.PLAYER, desc = "Builds Sponge .schem schematics block by block, walking to the next block with vanilla movement")
@Environment(EnvType.CLIENT)
public class SchematicBuilder extends Module {
   public static SchematicBuilder INSTANCE;

   private static final int MAX_PREVIEW_BOXES = 1200;
   private static final double PREVIEW_RADIUS = 64.0;
   private static final int MAX_ATTEMPTS = 3;
   private static final float MAX_ROTATION_STEP = 10.0F;
   private static final float ROTATION_TOLERANCE = 5.0F;
   /** Go 3: one trip per out-of-reach cycle, at most this many per session. */
   private static final int TRAVEL_BUDGET = 24;
   private static final int MAX_TRAVEL_REPATHS = 3;
   private static final int MAX_CANDIDATE_TARGETS = 48;
   private static final int MAX_CANDIDATES = 32;
   private static final int PROGRESS_SAVE_INTERVAL = 200;
   /** Candidate feet offsets around an unplaced target: r=1 cardinals, r=1 diagonals, r=2 cardinals. */
   private static final int[][] STAND_OFFSETS = {
      {1, 0, 0}, {-1, 0, 0}, {0, 0, 1}, {0, 0, -1},
      {1, 0, 1}, {-1, 0, -1}, {1, 0, -1}, {-1, 0, 1},
      {2, 0, 0}, {-2, 0, 0}
   };
   private static final Direction[] SUPPORT_ORDER = {
      Direction.DOWN, Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST, Direction.UP
   };

   public final StringSetting apiKey = new StringSetting(this, "Api Key", "");
   public final SliderSetting reach = new SliderSetting(this, "Reach", 4.5F, 3.0F, 6.0F, 0.1F);
   public final BooleanSetting lineOfSight = new BooleanSetting(this, "Line Of Sight", true);
   public final SliderSetting placeDelay = new SliderSetting(this, "Place Delay", 2.0F, 0.0F, 20.0F, 1.0F);
   public final BooleanSetting rotate = new BooleanSetting(this, "Rotate", true);
   public final BooleanSetting showPreview = new BooleanSetting(this, "Show Preview", true);
   public final StringSetting schematicName = new StringSetting(this, "Schematic", "");
   public final BooleanSetting stockHotbar = new BooleanSetting(this, "Stock Hotbar", true);
   public final BooleanSetting autoBuy = new BooleanSetting(this, "Auto Buy", false);
   public final StringSetting buyUpTo = new StringSetting(this, "Buy Up To", "2k");
   public final BooleanSetting buySearch = new BooleanSetting(this, "Buy Search", true);
   public final ModeSetting priceMode = new ModeSetting(this, "Price Mode", "Total", "Each");
   public final SliderSetting buyRefreshTries = new SliderSetting(this, "Buy Refresh", 3.0F, 0.0F, 10.0F, 1.0F);
   public final SliderSetting refreshSlot = new SliderSetting(this, "Refresh Slot", 49.0F, 0.0F, 53.0F, 1.0F);
   public final SliderSetting confirmItemSlot = new SliderSetting(this, "Confirm Item Slot", 13.0F, 0.0F, 26.0F, 1.0F);
   public final SliderSetting confirmSlot = new SliderSetting(this, "Confirm Slot", 15.0F, 0.0F, 26.0F, 1.0F);
   public final StringSetting containerTitle = new StringSetting(this, "Container Title", "Auction");
   public final BooleanSetting autoWithdraw = new BooleanSetting(this, "Auto Withdraw", false);
   public final StringSetting stashChests = new StringSetting(this, "Stash Chests", "");
   public final BooleanSetting autoTravel = new BooleanSetting(this, "Auto Travel", true);
   public final SliderSetting travelRadius = new SliderSetting(this, "Travel Radius", 48.0F, 8.0F, 128.0F, 1.0F);
   public final SliderSetting maxPath = new SliderSetting(this, "Max Path", 128.0F, 16.0F, 512.0F, 1.0F);
   public final BooleanSetting resume = new BooleanSetting(this, "Resume", true);
   public final Sf guiButton = new Sf(this, "Open Builder", this::openBuilderScreen);
   public final Sf openFolderButton = new Sf(this, "Open Folder", this::openFolder);
   public final Sf reloadButton = new Sf(this, "Reload Schematics", this::reloadCurrentSchematic);

   private final AuctionPriceIndex priceIndex = new AuctionPriceIndex();
   private final Procurement procurement = new Procurement(this);
   private final PathFinder pathFinder = new PathFinder();
   private final MovementController movement = new MovementController();
   private final Map<Item, Integer> stockFailures = new HashMap<>();
   /** Item counts when the cycle started, used to detect whether the blocked items arrived. */
   private final Map<Item, Integer> procurementFocus = new LinkedHashMap<>();
   private final ExecutorService loader = Executors.newSingleThreadExecutor(runnable -> {
      Thread thread = new Thread(runnable, "schematic-loader");
      thread.setDaemon(true);
      return thread;
   });
   private final AtomicInteger loadRequest = new AtomicInteger();
   private final BitSet placed = new BitSet();

   private volatile Schematic schematic;
   private volatile Schematic pendingSchematic;
   private volatile String pendingError = "";
   private volatile String loadedName = "";
   private volatile boolean pendingStart;
   private volatile boolean loading;
   private volatile String status = "Idle - load a schematic and use .schematic start";
   private volatile int[] preview = new int[0];

   private int[] attempts = new int[0];
   private BlockPos origin;
   private boolean running;
   private int placedCount;
   private int cooldown;
   private int previewCooldown;
   private int scanCursor;
   private int lastScanFrom = -1;
   private int lastScanTo = -1;
   private boolean previewDirty;
   private boolean reportedOutOfReach;
   private String lastAnnounced = "";
   /** Accumulated across chunked 20k-entry scans so a missing item is not forgotten. */
   private final List<String> sweepMissingHotbar = new ArrayList<>();
   private boolean sweepSawReachableAir;
   private volatile Phase phase = Phase.IDLE;
   private volatile String phaseDetail = "";
   private int procurementCooldown;
   private int procurementZeroGain;
   private boolean procurementExhausted;
   private boolean suppressBuyForCycle;

   /** Go 3 travel state: budget, current route and the destination we re-path toward. */
   private int travelsRemaining = TRAVEL_BUDGET;
   private int travelRepaths;
   private int travelCooldown;
   private BlockPos travelDestination;
   /** Last spot we walked to, used to stop back-and-forth travel when nothing gets placed. */
   private BlockPos lastTravelGoal;
   private int placedAtLastTravel;
   private volatile List<BlockPos> travelPath = List.of();
   private volatile int travelExpanded;
   private volatile boolean travelRouteReported;

   /**
    * Go 2 restock loop plus the Go 3 travel phase. Placement is only active in
    * {@link #BUILDING}; procurement and travel park the builder in the other phases and
    * always resume with the same placed {@link BitSet}.
    */
   public enum Phase {
      IDLE,
      BUILDING,
      NEED_MATERIALS,
      BUYING,
      WITHDRAWING,
      /** Go 3: walking to a position from which the next block can be placed. */
      TRAVELING,
      PAUSED_OUT_OF_REACH,
      DONE
   }

   public SchematicBuilder() {
      this.apiKey.onAction(() -> this.priceIndex.refresh(this.apiKey.getValue(), false));
      INSTANCE = this;
   }

   @Override
   protected void onEnable() {
      super.onEnable();
      this.reportedOutOfReach = false;
      this.previewCooldown = 0;
      this.previewDirty = true;
      this.priceIndex.refresh(this.apiKey.getValue(), false);

      String configured = this.schematicName.getValue();
      if (this.schematic == null && configured != null && !configured.isBlank()) {
         this.requestLoad(configured, false);
      }
   }

   @Override
   protected void onDisable() {
      // Always release input before anything else: a disabled module must never keep keys down.
      this.movement.stop(MinecraftClient.getInstance());
      this.saveProgress();
      this.running = false;
      this.procurement.cancel();
      this.travelPath = List.of();
      this.travelDestination = null;
      this.phase = Phase.IDLE;
      this.phaseDetail = "";
      this.preview = new int[0];
      super.onDisable();
   }

   @EventTarget
   public void onTick(EventTick event) {
      MinecraftClient client = MinecraftClient.getInstance();
      if (client.world == null || client.player == null) return;
      this.applyPendingLoad();

      if (this.showPreview.getValue()) {
         if (this.previewCooldown > 0) {
            this.previewCooldown--;
         }
         if (this.previewCooldown == 0 || this.previewDirty) {
            this.rebuildPreview(client);
            this.previewCooldown = 10;
            this.previewDirty = false;
         }
      } else if (this.preview.length != 0) {
         this.preview = new int[0];
      }

      // Procurement owns the tick while a restock cycle runs, even if placement is stopped,
      // so manual ".schematic buy/withdraw" commands work without starting a build.
      if (this.procurement.isActive()) {
         if (this.procurement.tick(client)) return;
         this.finishProcurementCycle();
      }

      if (!this.running) return;
      if (this.procurementCooldown > 0) {
         this.procurementCooldown--;
      }
      if (this.travelCooldown > 0) {
         this.travelCooldown--;
      }

      // Go 3 travel owns the tick; the placement cooldown must not stall walking.
      if (this.phase == Phase.TRAVELING) {
         this.tickTravel(client);
         return;
      }

      if (this.cooldown > 0) {
         this.cooldown--;
         return;
      }

      if (this.schematic == null) {
         this.running = false;
         this.announce("No schematic loaded");
         return;
      }
      if (this.origin == null) {
         this.origin = client.player.getBlockPos();
      }

      this.placeNext(client);
   }

   private void applyPendingLoad() {
      String error = this.pendingError;
      if (!error.isEmpty()) {
         this.pendingError = "";
         this.pendingStart = false;
         this.loading = false;
         this.running = false;
         this.announce(error);
         return;
      }

      Schematic loaded = this.pendingSchematic;
      if (loaded == null) return;
      this.pendingSchematic = null;
      this.loading = false;
      this.procurement.cancel();
      this.schematic = loaded;
      this.loadedName = loaded.name();
      this.schematicName.set(loaded.name());
      this.resetProgress();
      this.procurementExhausted = false;
      this.procurementZeroGain = 0;
      this.transitionPhase(this.running ? Phase.BUILDING : Phase.IDLE, "schematic loaded");
      this.announce("Loaded " + loaded.name() + " (" + loaded.width() + "x" + loaded.height() + "x"
         + loaded.length() + ", " + loaded.blockCount() + " blocks)");

      if (this.pendingStart) {
         this.pendingStart = false;
         this.startBuild();
      }
   }

   // ---------------------------------------------------------------- placement

   private void placeNext(MinecraftClient client) {
      Schematic current = this.schematic;
      BlockPos currentOrigin = this.origin;
      if (current == null || currentOrigin == null || client.player == null || client.world == null) return;

      World world = client.world;
      Vec3d eye = client.player.getEyePos();
      double reachValue = this.reach.getValue();
      double maxDistanceSq = reachValue * reachValue;

      if (client.currentScreen != null) {
         this.setStatus("Paused - close the open screen");
         return;
      }

      int localMinY = (int) Math.floor(eye.y - reachValue) - currentOrigin.getY();
      int localMaxY = (int) Math.ceil(eye.y + reachValue) - currentOrigin.getY();
      localMinY = MathHelper.clamp(localMinY, 0, current.height() - 1);
      localMaxY = MathHelper.clamp(localMaxY, 0, current.height() - 1);
      if (localMaxY < localMinY) {
         this.reportOutOfReach(client);
         return;
      }

      List<Schematic.BlockEntry> allBlocks = current.blocks();
      int from = current.layerStartIndex(localMinY);
      int to = current.layerStartIndex(localMaxY + 1);
      if (from != this.lastScanFrom || to != this.lastScanTo || this.scanCursor < from || this.scanCursor >= to) {
         this.scanCursor = from;
         this.sweepMissingHotbar.clear();
         this.sweepSawReachableAir = false;
      }
      this.lastScanFrom = from;
      this.lastScanTo = to;
      int scanEnd = Math.min(to, this.scanCursor + 20_000);
      boolean swept = scanEnd >= to;

      for (int index = this.scanCursor; index < scanEnd; index++) {
         Schematic.BlockEntry entry = allBlocks.get(index);
         if (this.placed.get(index)) continue;
         if (this.attempts[index] >= MAX_ATTEMPTS) continue;
         if (!entry.hasItem()) continue;

         BlockPos target = currentOrigin.add(entry.x(), entry.y(), entry.z());
         if (!world.isInBuildLimit(target)) continue;
         if (!world.getChunkManager().isChunkLoaded(target.getX() >> 4, target.getZ() >> 4)) continue;

         BlockState existing = world.getBlockState(target);
         if (existing.equals(entry.state())) {
            // Something else already produced the right state; count it without placing.
            this.markPlaced(index);
            this.previewDirty = true;
            continue;
         }
         if (!existing.isAir() && !existing.isReplaceable()) continue;

         double distanceSq = eye.squaredDistanceTo(Vec3d.ofCenter(target));
         if (distanceSq > maxDistanceSq) continue;
         this.sweepSawReachableAir = true;

         if (entry.y() > 0) {
            BlockPos below = target.down();
            if (!world.getBlockState(below).isSideSolidFullSquare(world, below, Direction.UP)) continue;
         }

         if (client.player.getBoundingBox().intersects(new Box(target))) continue;
         if (!world.getOtherEntities(client.player, new Box(target)).isEmpty()) continue;

         Support support = this.findSupport(world, target, eye, client);
         if (support == null) continue;

         int slot = this.findHotbarSlot(client, entry.item());
         if (slot < 0) {
            // Go 2: move the item from the main inventory into an empty hotbar slot before
            // declaring it missing. SWAP does not require the inventory screen to be open.
            if (this.stockHotbar.getValue() && this.stockToHotbar(client, entry.item())) {
               this.scanCursor = index;
               this.cooldown = 4;
               return;
            }
            if (!this.sweepMissingHotbar.contains(entry.itemId())) {
               this.sweepMissingHotbar.add(entry.itemId());
            }
            continue;
         }

         if (this.rotate.getValue()) {
            float[] angles = anglesTo(eye, support.hitPos());
            float yawDelta = MathHelper.wrapDegrees(angles[0] - client.player.getYaw());
            float pitchDelta = angles[1] - client.player.getPitch();
            if (Math.abs(yawDelta) > ROTATION_TOLERANCE || Math.abs(pitchDelta) > ROTATION_TOLERANCE) {
               client.player.setYaw(client.player.getYaw() + MathHelper.clamp(yawDelta, -MAX_ROTATION_STEP, MAX_ROTATION_STEP));
               client.player.setPitch(MathHelper.clamp(
                  client.player.getPitch() + MathHelper.clamp(pitchDelta, -MAX_ROTATION_STEP, MAX_ROTATION_STEP),
                  -90.0F, 90.0F));
               this.setStatus("Rotating toward " + entry.itemId());
               this.scanCursor = index;
               return;
            }
         }

         if (slot != client.player.getInventory().getSelectedSlot()) {
            client.player.getInventory().setSelectedSlot(slot);
            // Tell the server before the interaction, otherwise the click uses the old slot.
            if (client.getNetworkHandler() != null) {
               client.getNetworkHandler().sendPacket(new UpdateSelectedSlotC2SPacket(slot));
            }
         }

         ClientPlayerInteractionManager interaction = client.interactionManager;
         if (interaction == null) {
            this.announce("Not connected to a world");
            this.running = false;
            return;
         }
         BlockHitResult hit = new BlockHitResult(support.hitPos(), support.hitSide(), support.supportPos(), false);
         ActionResult result = interaction.interactBlock(client.player, Hand.MAIN_HAND, hit);
         client.player.swingHand(Hand.MAIN_HAND);
         if (result.isAccepted()) {
            this.markPlaced(index);
            this.previewDirty = true;
            this.cooldown = Math.round(this.placeDelay.getValue());
            this.reportedOutOfReach = false;
            this.travelCooldown = 0;
            this.travelRouteReported = false;
            this.lastTravelGoal = null;
            this.placedAtLastTravel = this.placedCount;
            if (this.phase == Phase.PAUSED_OUT_OF_REACH) {
               this.transitionPhase(Phase.BUILDING, "back in reach");
            }
            this.setStatus("Placed " + this.placedCount + "/" + current.placeableBlocks() + " (" + entry.itemId() + ")");
            if (this.placedCount >= current.placeableBlocks()) {
               this.running = false;
               this.transitionPhase(Phase.DONE, this.placedCount + "/" + current.placeableBlocks() + " blocks placed");
               this.announce("Complete: " + this.placedCount + "/" + current.placeableBlocks() + " blocks");
            }
         } else {
            this.attempts[index]++;
            this.announce("Server rejected placement (" + entry.itemId() + ")");
            this.cooldown = 2;
         }
         this.scanCursor = index;
         return;
      }

      this.scanCursor = swept ? from : scanEnd;
      if (this.placedCount >= current.placeableBlocks()) {
         this.running = false;
         this.transitionPhase(Phase.DONE, this.placedCount + "/" + current.placeableBlocks() + " blocks placed");
         this.announce("Complete: " + this.placedCount + "/" + current.placeableBlocks() + " blocks");
         return;
      }
      if (!swept) {
         return;
      }

      boolean sawReachableAir = this.sweepSawReachableAir;
      List<String> missingHotbar = new ArrayList<>();
      for (String itemId : this.sweepMissingHotbar) {
         Item missingItem = itemFromId(itemId);
         // The player may have restocked manually while the scan was running.
         if (missingItem != null && this.findHotbarSlot(client, missingItem) < 0 && !missingHotbar.contains(itemId)) {
            missingHotbar.add(itemId);
         }
      }
      this.sweepMissingHotbar.clear();
      this.sweepSawReachableAir = false;

      if (!missingHotbar.isEmpty()) {
         this.startProcurementForIds(missingHotbar, false);
         return;
      }
      if (sawReachableAir) {
         this.announce("No placement face available - waiting");
         return;
      }
      this.reportOutOfReach(client);
   }

   /**
    * Go 3 replacement for the old "move closer yourself" pause: try to walk to a spot from
    * which the next unplaced block is placeable. If no route exists (or travel is off or the
    * budget is spent) fall back to the Go 1 {@link Phase#PAUSED_OUT_OF_REACH} report.
    */
   private void reportOutOfReach(MinecraftClient client) {
      if (this.autoTravel.getValue() && this.travelsRemaining > 0 && this.travelCooldown <= 0
         && client.currentScreen == null && this.beginTravel(client)) {
         return;
      }
      if (!this.reportedOutOfReach) {
         this.reportedOutOfReach = true;
         this.transitionPhase(Phase.PAUSED_OUT_OF_REACH, "move closer to continue");
         this.announce("Out of reach - move closer to continue");
      }
      this.cooldown = Math.max(this.cooldown, 10);
   }

   // ---------------------------------------------------------------- Go 3 travel

   /**
    * Builds the candidate standing spots around the nearest unplaced blocks, runs one
    * multi-goal A* search and hands the shortest route to the movement controller.
    * Returns false (without changing the phase) when there is nothing sensible to do.
    */
   private boolean beginTravel(MinecraftClient client) {
      Schematic current = this.schematic;
      BlockPos currentOrigin = this.origin;
      if (current == null || currentOrigin == null || client.player == null || client.world == null) return false;
      if (this.movement.isActive()) return true;
      // Throttle: a failed attempt is retried after ~5 s, not every placement tick.
      this.travelCooldown = 100;

      World world = client.world;
      BlockPos start = PathFinder.standNode(world, client.player.getBlockPos());
      if (start == null) {
         this.reportNoRoute("standing position is not on walkable ground");
         return false;
      }

      Set<BlockPos> candidates = this.standingCandidates(client, current, currentOrigin);
      if (candidates.isEmpty()) {
         this.reportNoRoute("no standing spot with reach and line of sight");
         return false;
      }

      int maxLength = Math.round(this.maxPath.getValue());
      PathFinder.Path found = this.pathFinder.findPath(world, start, candidates, PathFinder.MAX_NODES, maxLength);
      if (found == null || found.nodes().isEmpty()) {
         this.reportNoRoute(found == null ? "no walkable route within " + maxLength + " nodes" : "already at the best spot");
         return false;
      }

      // Do not bounce between the same two spots when nothing could be placed there.
      if (this.lastTravelGoal != null && found.goal().getManhattanDistance(this.lastTravelGoal) <= 1
         && this.placedCount == this.placedAtLastTravel) {
         this.reportNoRoute("the closest standing spot was already tried without placing a block");
         return false;
      }

      // One travel per out-of-reach cycle, and a hard per-session budget.
      this.travelsRemaining--;
      this.travelRepaths = 0;
      this.travelDestination = found.goal();
      this.travelExpanded = found.expanded();
      this.setTravelPath(found.nodes());
      this.movement.setPath(found.nodes());
      this.reportedOutOfReach = false;
      this.transitionPhase(Phase.TRAVELING,
         found.length() + " nodes to " + fmtPos(found.destination())
            + " (" + this.travelsRemaining + " travel(s) left)");
      this.announce("Travelling " + found.length() + " nodes to " + fmtPos(found.destination())
         + " to reach the next blocks");
      return true;
   }

   /**
    * Candidate feet positions: for the nearest unplaced targets, the fixed
    * {@link #STAND_OFFSETS} ring, filtered by standability, reach and line of sight.
    */
   private Set<BlockPos> standingCandidates(MinecraftClient client, Schematic current, BlockPos currentOrigin) {
      Set<BlockPos> candidates = new LinkedHashSet<>();
      World world = client.world;
      if (world == null || client.player == null) return candidates;

      Vec3d eye = client.player.getEyePos();
      double radius = this.travelRadius.getValue();
      double radiusSq = radius * radius;
      double reachValue = this.reach.getValue();
      double reachSq = reachValue * reachValue;
      List<Schematic.BlockEntry> blocks = current.blocks();

      // Bounded nearest-target heap: O(n) over the schematic, at most 4*48 entries kept.
      PriorityQueue<Target> nearest = new PriorityQueue<>(
         Comparator.comparingDouble(Target::distanceSq).reversed().thenComparing(
            Comparator.comparingInt(Target::index).reversed()));
      int keep = MAX_CANDIDATE_TARGETS * 4;
      for (int index = 0; index < blocks.size(); index++) {
         if (this.placed.get(index)) continue;
         Schematic.BlockEntry entry = blocks.get(index);
         if (!entry.hasItem()) continue;
         BlockPos target = currentOrigin.add(entry.x(), entry.y(), entry.z());
         double dx = target.getX() + 0.5 - eye.x;
         double dy = target.getY() + 0.5 - eye.y;
         double dz = target.getZ() + 0.5 - eye.z;
         double distanceSq = dx * dx + dy * dy + dz * dz;
         if (distanceSq > radiusSq) continue;
         if (!world.isInBuildLimit(target)) continue;
         Target candidate = new Target(index, target, distanceSq);
         if (nearest.size() < keep) {
            nearest.add(candidate);
         } else if (distanceSq < nearest.peek().distanceSq()) {
            nearest.poll();
            nearest.add(candidate);
         }
      }
      if (nearest.isEmpty()) return candidates;
      List<Target> targets = new ArrayList<>(nearest);
      targets.sort(Comparator.comparingDouble(Target::distanceSq).thenComparingInt(Target::index));

      int scanned = Math.min(targets.size(), MAX_CANDIDATE_TARGETS);
      for (int i = 0; i < scanned && candidates.size() < MAX_CANDIDATES; i++) {
         BlockPos target = targets.get(i).pos();
         Schematic.BlockEntry targetEntry = blocks.get(targets.get(i).index());
         if (world.getBlockState(target).equals(targetEntry.state())) continue;
         Vec3d center = Vec3d.ofCenter(target);
         for (int[] offset : STAND_OFFSETS) {
            BlockPos candidate = target.add(offset[0], offset[1], offset[2]);
            if (candidates.contains(candidate)) continue;
            if (!PathFinder.canStand(world, candidate)) continue;
            Vec3d candidateEye = new Vec3d(candidate.getX() + 0.5, candidate.getY() + 1.62,
               candidate.getZ() + 0.5);
            if (candidateEye.squaredDistanceTo(center) > reachSq) continue;
            if (this.lineOfSight.getValue() && !PathFinder.hasLineOfSight(world, candidate, target)) continue;
            candidates.add(candidate.toImmutable());
            if (candidates.size() >= MAX_CANDIDATES) break;
         }
      }
      return candidates;
   }

   /** One tick of travel: runs the controller and handles arrival, re-paths and failure. */
   private void tickTravel(MinecraftClient client) {
      if (client.currentScreen != null) {
         this.movement.pause(client);
         this.setStatus("Paused - close the open screen");
         return;
      }
      if (client.player == null || client.world == null) {
         this.movement.stop(client);
         this.failTravel(client, "left the world");
         return;
      }

      MovementController.Result result = this.movement.tick(client);
      switch (result) {
         case RUNNING -> this.setStatus("Travelling " + this.movement.nodeIndex() + "/"
            + this.movement.pathLength() + " to "
            + (this.travelDestination == null ? "?" : fmtPos(this.travelDestination))
            + " (" + this.travelsRemaining + " travel(s) left)");
         case REACHED -> {
            BlockPos arrived = this.travelDestination;
            this.lastTravelGoal = arrived == null ? client.player.getBlockPos() : arrived;
            this.placedAtLastTravel = this.placedCount;
            this.setTravelPath(List.of());
            this.travelDestination = null;
            this.reportedOutOfReach = false;
            this.travelRouteReported = false;
            // The whole reach window changed; rescan from the bottom of the visible range.
            this.scanCursor = 0;
            this.lastScanFrom = -1;
            this.lastScanTo = -1;
            this.cooldown = 0;
            this.travelCooldown = 0;
            this.saveProgress();
            this.transitionPhase(Phase.BUILDING, "arrived at " + fmtPos(client.player.getBlockPos()));
            this.announce("Arrived - continuing placement");
         }
         case STUCK -> {
            if (this.repathTravel(client)) return;
            this.failTravel(client, "stuck after " + this.travelRepaths + " re-path(s)");
         }
         case FAILED -> this.failTravel(client, this.movement.failure());
      }
   }

   /** Re-runs A* from the current position to the same destination; max 3 attempts. */
   private boolean repathTravel(MinecraftClient client) {
      if (client.player == null || client.world == null || this.travelDestination == null) return false;
      if (this.travelRepaths >= MAX_TRAVEL_REPATHS) return false;
      this.travelRepaths++;
      BlockPos start = PathFinder.standNode(client.world, client.player.getBlockPos());
      if (start == null) return false;
      List<BlockPos> path = this.pathFinder.findPath(client.world, start, this.travelDestination,
         PathFinder.MAX_NODES, Math.round(this.maxPath.getValue()));
      if (path == null || path.isEmpty()) return false;
      this.setTravelPath(path);
      this.movement.setPath(path);
      this.announce("Re-pathing (" + this.travelRepaths + "/" + MAX_TRAVEL_REPATHS + ")");
      return true;
   }

   private void failTravel(MinecraftClient client, String reason) {
      this.movement.stop(client);
      this.setTravelPath(List.of());
      this.travelDestination = null;
      this.reportedOutOfReach = true;
      String detail = reason == null || reason.isBlank() ? "travel failed" : "travel failed - " + reason;
      this.transitionPhase(Phase.PAUSED_OUT_OF_REACH, detail);
      this.announce("Out of reach - " + detail + "; move closer to continue");
      this.cooldown = Math.max(this.cooldown, 40);
   }

   /** Reports a missing route once per out-of-reach cycle, not every placement tick. */
   private void reportNoRoute(String reason) {
      if (this.travelRouteReported) return;
      this.travelRouteReported = true;
      this.announce("Cannot travel: " + reason + " - move closer to continue");
   }

   private void setTravelPath(List<BlockPos> path) {
      this.travelPath = path == null || path.isEmpty() ? List.of() : List.copyOf(path);
   }

   // ---------------------------------------------------------------- Go 3 persistence

   /** World id used as part of the resume key, e.g. {@code minecraft:overworld}. */
   private static String dimensionOf(MinecraftClient client) {
      try {
         return client != null && client.world != null
            ? client.world.getRegistryKey().getValue().toString() : "";
      } catch (RuntimeException exception) {
         return "";
      }
   }

   /**
    * Writes the placed set atomically. Called on phase changes, on disable and every
    * {@link #PROGRESS_SAVE_INTERVAL} placed blocks. An empty set is not written, so merely
    * loading a schematic can never wipe an existing resume file.
    */
   public boolean saveProgress() {
      Schematic current = this.schematic;
      BlockPos currentOrigin = this.origin;
      if (current == null || currentOrigin == null) return false;
      if (this.placedCount == 0 && this.placed.isEmpty()) return false;
      return ProgressStore.save(current.name(), currentOrigin, dimensionOf(MinecraftClient.getInstance()), this.placed);
   }

   /**
    * Restores a matching progress file into {@link #placed}. Only used when the in-memory set
    * is empty, so an active build is never replaced by an older file.
    */
   private boolean restoreProgress(MinecraftClient client) {
      Schematic current = this.schematic;
      BlockPos currentOrigin = this.origin;
      if (current == null || currentOrigin == null) return false;
      ProgressStore.Progress stored = ProgressStore.load(current.name());
      if (stored == null) return false;
      if (!stored.name().equalsIgnoreCase(current.name())) return false;
      if (!stored.origin().equals(currentOrigin)) return false;
      if (!stored.dimension().equals(dimensionOf(client))) return false;

      this.placed.clear();
      this.placed.or(stored.placed());
      if (this.placed.length() > current.blockCount()) {
         this.placed.clear(current.blockCount(), this.placed.length());
      }
      this.placedCount = countPlaced(current.blockCount());
      this.attempts = new int[current.blockCount()];
      this.scanCursor = 0;
      this.lastScanFrom = -1;
      this.lastScanTo = -1;
      this.previewDirty = true;
      return this.placedCount > 0;
   }

   private int countPlaced(int limit) {
      int count = 0;
      for (int index = this.placed.nextSetBit(0); index >= 0 && index < limit;
           index = this.placed.nextSetBit(index + 1)) {
         count++;
      }
      return count;
   }

   /** {@code .schematic resume}: reports and restores the stored progress without starting. */
   public void commandResume() {
      Schematic current = this.schematic;
      if (current == null) {
         this.announce("No schematic loaded");
         return;
      }
      if (this.origin == null) {
         this.announce("Set the origin with .schematic pos before resuming");
         return;
      }
      if (this.running || !this.placed.isEmpty()) {
         this.announce("Already at " + this.placedCount + "/" + current.placeableBlocks()
            + " placed; resume only fills an empty session");
         return;
      }
      MinecraftClient client = MinecraftClient.getInstance();
      if (this.restoreProgress(client)) {
         this.announce("Resumed " + this.placedCount + "/" + current.placeableBlocks()
            + " placed from " + ProgressStore.sanitize(current.name()) + ProgressStore.EXTENSION);
         this.transitionPhase(Phase.IDLE, "progress restored");
      } else {
         this.announce("No matching progress for " + current.name() + " at " + fmtPos(this.origin)
            + " in " + dimensionOf(client));
      }
   }

   /** {@code .schematic resetprogress}: clears memory and deletes the progress file. */
   public void commandResetProgress() {
      Schematic current = this.schematic;
      String name = current == null ? stripExtension(this.loadedName) : current.name();
      if (name == null || name.isBlank()) name = stripExtension(this.schematicName.getValue());
      this.resetProgress();
      boolean deleted = name != null && !name.isBlank() && ProgressStore.delete(name);
      this.announce("Progress cleared" + (deleted ? " and file deleted" : " (no file found)"));
   }

   /** True when a resume file matches the loaded schematic, origin and dimension. */
   public boolean resumeAvailable() {
      Schematic current = this.schematic;
      if (current == null || this.origin == null) return false;
      return ProgressStore.matches(current.name(), this.origin, dimensionOf(MinecraftClient.getInstance()));
   }

   public String resumeText() {
      Schematic current = this.schematic;
      if (current == null) return "no schematic";
      if (this.origin == null) return "origin not set";
      return ProgressStore.describe(current.name(), this.origin, dimensionOf(MinecraftClient.getInstance()));
   }

   private record Target(int index, BlockPos pos, double distanceSq) {
   }

   private void markPlaced(int index) {
      if (this.placed.get(index)) return;
      this.placed.set(index);
      this.placedCount++;
      if (this.placedCount % PROGRESS_SAVE_INTERVAL == 0) {
         this.saveProgress();
      }
   }

   private int findHotbarSlot(MinecraftClient client, Item item) {
      if (item == null) return -1;
      for (int slot = 0; slot < 9; slot++) {
         ItemStack stack = client.player.getInventory().getStack(slot);
         if (!stack.isEmpty() && stack.isOf(item)) return slot;
      }
      return -1;
   }

   /**
    * Go 2 hotbar stocking. Uses {@link net.minecraft.screen.slot.SlotActionType#SWAP} on the
    * player screen handler (no inventory screen needs to be open) and only targets an
    * <b>empty</b> hotbar slot. If all nine slots hold something, nothing is swapped: that
    * avoids evicting another material that is still needed for the schematic. Three failed
    * attempts per item are allowed, then the item is left to procurement.
    */
   private boolean stockToHotbar(MinecraftClient client, Item item) {
      if (item == null || client.player == null) return false;
      // A full hotbar is not a failure: report it (the procurement message says so) and retry
      // once the player frees a slot, without burning the three-attempt budget.
      if (!Procurement.hasEmptyHotbarSlot(client)) return false;
      int failures = this.stockFailures.getOrDefault(item, 0);
      if (failures >= 3) return false;
      if (Procurement.stockIntoEmptyHotbar(client, item)) {
         this.stockFailures.remove(item);
         this.setStatus("Stocking " + displayItemName(itemId(item)) + " into the hotbar");
         return true;
      }
      this.stockFailures.put(item, failures + 1);
      return false;
   }

   private void startProcurementForIds(List<String> itemIds, boolean manual) {
      List<Item> focus = new ArrayList<>();
      for (String id : itemIds) {
         try {
            Identifier identifier = Identifier.tryParse(id);
            if (identifier == null) continue;
            Item item = Registries.ITEM.getOptionalValue(identifier).orElse(null);
            if (item != null) focus.add(item);
         } catch (RuntimeException ignored) {
         }
      }
      boolean started = this.startProcurement(focus, manual);
      if (!started && !this.procurement.isActive()) {
         String reason;
         if (this.shortTypeCount() == 0) {
            reason = " (items are in the inventory but every hotbar slot is occupied - free a slot)";
         } else if (this.procurementExhausted) {
            reason = " (procurement exhausted - use .schematic buy or .schematic withdraw)";
         } else if (this.autoBuy.getValue()
            && (this.containerTitle.getValue() == null || this.containerTitle.getValue().isBlank())) {
            reason = " (set Container Title)";
         } else if (this.autoBuy.getValue() && this.otherAuctionFlowActive()) {
            reason = " (Auto Resell owns /ah)";
         } else if (this.procurementCooldown > 0) {
            reason = " (procurement cooling down)";
         } else if (!this.autoBuy.getValue() && !this.autoWithdraw.getValue()) {
            reason = " (enable Auto Buy/Auto Withdraw)";
         } else if (this.autoWithdraw.getValue() && Procurement.parseChests(this.stashChests.getValue()).isEmpty()) {
            reason = " (set Stash Chests or enable Auto Buy)";
         } else {
            reason = "";
         }
         this.announce("Missing from hotbar: " + String.join(", ", itemIds) + reason);
         // Do not rescan the same layer every tick while nothing can be done.
         this.cooldown = Math.max(this.cooldown, 20);
      }
   }

   /**
    * Enters the Go 2 restock loop. The placement {@link BitSet} is untouched, so the build
    * resumes from exactly the same block once the cycle finishes.
    */
   public boolean startProcurement(List<Item> focus, boolean manual) {
      if (this.procurement.isActive()) return true;
      // Go 3: a restock/crafting GUI must not leave the travel keys held down.
      this.movement.stop(MinecraftClient.getInstance());
      this.setTravelPath(List.of());
      this.travelDestination = null;
      if (this.schematic == null) {
         if (manual) this.announce("No schematic loaded");
         return false;
      }
      if (!manual && (this.procurementExhausted || this.procurementCooldown > 0)) return false;

      boolean withdraw = this.autoWithdraw.getValue()
         && !Procurement.parseChests(this.stashChests.getValue()).isEmpty();
      boolean buy = this.autoBuy.getValue();
      if (!withdraw && !buy) {
         if (manual) {
            this.announce(this.autoWithdraw.getValue()
               ? "Set Stash Chests to x,y,z;x,y,z (or enable Auto Buy)"
               : "Enable Auto Buy or Auto Withdraw first");
         }
         return false;
      }
      this.suppressBuyForCycle = false;
      if (this.shortTypeCount() == 0) {
         if (manual) this.announce("Nothing missing - all remaining blocks are in the inventory");
         return false;
      }
      if (buy && (this.containerTitle.getValue() == null || this.containerTitle.getValue().isBlank())) {
         if (!withdraw) {
            this.announce("Set Container Title (for example \"Auction\") before Auto Buy");
            return false;
         }
         buy = false;
         this.suppressBuyForCycle = true;
         this.announce("Container Title is empty - this cycle withdraws only");
      }
      boolean auctionBusy = buy && this.otherAuctionFlowActive();
      if (auctionBusy && !withdraw) {
         this.announce("Auto Resell is enabled - disable it before Auto Buy (another GUI flow owns /ah)");
         return false;
      }
      this.suppressBuyForCycle = this.suppressBuyForCycle || auctionBusy;
      if (auctionBusy) {
         this.announce("Auto Resell is enabled - this cycle withdraws only (buying skipped)");
      }

      if (manual) {
         this.procurementExhausted = false;
         this.procurementZeroGain = 0;
         this.procurementCooldown = 0;
      }

      this.transitionPhase(Phase.NEED_MATERIALS, this.shortTypeCount() + " item type(s) short");
      this.transitionPhase(withdraw ? Phase.WITHDRAWING : Phase.BUYING,
         withdraw ? "withdrawing from stash chests" : "buying from the auction");
      List<Item> safeFocus = focus == null ? List.of() : focus;
      this.procurementFocus.clear();
      for (Item focusItem : safeFocus) {
         if (focusItem != null) this.procurementFocus.put(focusItem, this.totalCount(focusItem));
      }
      if (!this.procurement.begin(safeFocus, !manual && !safeFocus.isEmpty())) {
         this.procurementFocus.clear();
         this.suppressBuyForCycle = false;
         this.transitionPhase(Phase.BUILDING, "nothing to procure");
         return false;
      }
      return true;
   }

   /** Called when the engine reports that its cycle has stopped. */
   private void finishProcurementCycle() {
      String summary = this.procurement.summary();
      boolean gained = this.procurement.hadGain();
      if (!this.procurementFocus.isEmpty()) {
         // What matters is whether the items that blocked placement actually arrived. Buying
         // unrelated materials must not make an unsuccessful cycle look successful.
         boolean focusGained = false;
         for (Map.Entry<Item, Integer> entry : this.procurementFocus.entrySet()) {
            if (this.totalCount(entry.getKey()) > entry.getValue()) {
               focusGained = true;
               break;
            }
         }
         if (!focusGained) gained = false;
      }
      this.procurementFocus.clear();
      this.suppressBuyForCycle = false;
      this.cooldown = Math.max(this.cooldown, 6);
      if (gained) {
         this.procurementZeroGain = 0;
         this.procurementExhausted = false;
         this.procurementCooldown = 20;
      } else {
         this.procurementZeroGain++;
         this.procurementCooldown = 100;
      }
      this.announce("Procurement: " + summary);

      if (this.procurementZeroGain >= 3) {
         this.procurementExhausted = true;
         this.transitionPhase(Phase.NEED_MATERIALS,
            "procurement gave up after 3 empty cycles; missing " + this.shortTypeCount() + " item type(s)");
         this.announce("Procurement gave up - fix inventory/auction and use .schematic buy or .schematic withdraw");
      } else if (this.running) {
         // Placement has to re-evaluate reach after a restock; let it report again if needed.
         this.reportedOutOfReach = false;
         this.transitionPhase(Phase.BUILDING, gained ? "materials stocked; resuming placement" : "resuming placement");
      } else {
         this.transitionPhase(Phase.IDLE, "procurement finished");
      }
   }

   /** The only other bundled module that owns the /ah GUI on a timer. */
   private boolean otherAuctionFlowActive() {
      try {
         if (Client.get() == null || Client.get().moduleManager() == null) return false;
         Module resell = Client.get().moduleManager().get("AutoResell");
         return resell != null && resell.isEnabled();
      } catch (RuntimeException exception) {
         return false;
      }
   }

   private static Item itemFromId(String id) {
      if (id == null) return null;
      try {
         Identifier identifier = Identifier.tryParse(id);
         return identifier == null ? null : Registries.ITEM.getOptionalValue(identifier).orElse(null);
      } catch (RuntimeException exception) {
         return null;
      }
   }

   private static String itemId(Item item) {
      try {
         return Registries.ITEM.getId(item).toString();
      } catch (RuntimeException exception) {
         return "unknown";
      }
   }

   /**
    * Finds a neighbour face the player can click to reach {@code target}. Supports are tried
    * bottom first (the natural build order), then sides, then the block above.
    */
   private Support findSupport(World world, BlockPos target, Vec3d eye, MinecraftClient client) {
      for (Direction supportDirection : SUPPORT_ORDER) {
         BlockPos supportPos = target.offset(supportDirection);
         BlockState supportState = world.getBlockState(supportPos);
         Direction hitSide = supportDirection.getOpposite();
         if (!supportState.isSideSolidFullSquare(world, supportPos, hitSide)) continue;

         Vec3d hitPos = Vec3d.ofCenter(supportPos).add(
            hitSide.getOffsetX() * 0.5, hitSide.getOffsetY() * 0.5, hitSide.getOffsetZ() * 0.5);
         if (this.lineOfSight.getValue() && !isVisible(world, eye, hitPos, supportPos, client)) continue;
         return new Support(supportPos, hitSide, hitPos);
      }
      return null;
   }

   private static boolean isVisible(World world, Vec3d eye, Vec3d hitPos, BlockPos supportPos, MinecraftClient client) {
      try {
         BlockHitResult hit = world.raycast(new RaycastContext(
            eye, hitPos, RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, client.player));
         return hit.getType() == HitResult.Type.MISS || hit.getBlockPos().equals(supportPos);
      } catch (RuntimeException exception) {
         return false;
      }
   }

   private static float[] anglesTo(Vec3d eye, Vec3d target) {
      double dx = target.x - eye.x;
      double dy = target.y - eye.y;
      double dz = target.z - eye.z;
      float yaw = (float) Math.toDegrees(Math.atan2(-dx, dz));
      float pitch = (float) -Math.toDegrees(Math.atan2(dy, Math.sqrt(dx * dx + dz * dz)));
      return new float[]{yaw, pitch};
   }

   // ---------------------------------------------------------------- preview

   private void rebuildPreview(MinecraftClient client) {
      Schematic current = this.schematic;
      BlockPos currentOrigin = this.origin;
      if (!this.showPreview.getValue() || current == null || currentOrigin == null || client.player == null) {
         this.preview = new int[0];
         return;
      }
      Vec3d eye = client.player.getEyePos();
      double radiusSq = PREVIEW_RADIUS * PREVIEW_RADIUS;
      int localMinY = MathHelper.clamp((int) Math.floor(eye.y - PREVIEW_RADIUS) - currentOrigin.getY(), 0, current.height() - 1);
      int localMaxY = MathHelper.clamp((int) Math.ceil(eye.y + PREVIEW_RADIUS) - currentOrigin.getY(), 0, current.height() - 1);
      if (localMaxY < localMinY) {
         this.preview = new int[0];
         return;
      }

      List<Schematic.BlockEntry> allBlocks = current.blocks();
      int from = current.layerStartIndex(localMinY);
      int to = current.layerStartIndex(localMaxY + 1);
      int[] buffer = new int[MAX_PREVIEW_BOXES * 4];
      int count = 0;

      // Pending blocks first so the cap always shows what still needs placing.
      for (int pass = 0; pass < 2 && count < MAX_PREVIEW_BOXES; pass++) {
         for (int index = from; index < to; index++) {
            Schematic.BlockEntry entry = allBlocks.get(index);
            boolean isPlaced = this.placed.get(index);
            if (pass == 0 ? isPlaced : !isPlaced) continue;

            double worldX = currentOrigin.getX() + entry.x() + 0.5;
            double worldY = currentOrigin.getY() + entry.y() + 0.5;
            double worldZ = currentOrigin.getZ() + entry.z() + 0.5;
            double dx = worldX - eye.x;
            double dy = worldY - eye.y;
            double dz = worldZ - eye.z;
            if (dx * dx + dy * dy + dz * dz > radiusSq) continue;

            int offset = count * 4;
            buffer[offset] = currentOrigin.getX() + entry.x();
            buffer[offset + 1] = currentOrigin.getY() + entry.y();
            buffer[offset + 2] = currentOrigin.getZ() + entry.z();
            buffer[offset + 3] = isPlaced ? 0xCC4CD964 : (entry.hasItem() ? 0xCCFFFFFF : 0x66FF5555);
            count++;
            if (count >= MAX_PREVIEW_BOXES) break;
         }
      }

      int[] snapshot = new int[count * 4];
      System.arraycopy(buffer, 0, snapshot, 0, count * 4);
      this.preview = snapshot;
   }

   /** Called from {@code WorldTracerRenderer} inside the END_MAIN frame. */
   public void render(MatrixStack matrices, Vec3d camera) {
      if (!this.isEnabled() || !this.showPreview.getValue()) return;
      int[] snapshot = this.preview;
      Render3DUtils renderer = Render3DUtils.getFrame();
      if (renderer == null) return;

      if (snapshot.length != 0) {
         double radiusSq = PREVIEW_RADIUS * PREVIEW_RADIUS;
         for (int i = 0; i < snapshot.length; i += 4) {
            double x = snapshot[i] - camera.x;
            double y = snapshot[i + 1] - camera.y;
            double z = snapshot[i + 2] - camera.z;
            if (x * x + y * y + z * z > radiusSq) continue;
            this.wireBox(renderer, snapshot[i + 3], x, y, z);
         }
      }
      this.renderTravelPath(renderer, camera);
   }

   /** Go 3: draws the active route as a polyline just above the node centres. */
   private void renderTravelPath(Render3DUtils renderer, Vec3d camera) {
      List<BlockPos> path = this.travelPath;
      if (path.size() < 2) return;
      int argb = 0xFF7C6CF0;
      Vec3d previous = null;
      for (BlockPos node : path) {
         Vec3d point = new Vec3d(node.getX() + 0.5 - camera.x, node.getY() + 0.15 - camera.y,
            node.getZ() + 0.5 - camera.z);
         if (previous != null) {
            renderer.renderStorageLine(argb, previous.x, previous.y, previous.z,
               point.x, point.y, point.z, 2.0F);
         }
         previous = point;
      }
   }

   private void wireBox(Render3DUtils renderer, int argb, double x, double y, double z) {
      double x2 = x + 1.0;
      double y2 = y + 1.0;
      double z2 = z + 1.0;
      float width = 1.0F;
      renderer.renderStorageLine(argb, x, y, z, x2, y, z, width);
      renderer.renderStorageLine(argb, x2, y, z, x2, y, z2, width);
      renderer.renderStorageLine(argb, x2, y, z2, x, y, z2, width);
      renderer.renderStorageLine(argb, x, y, z2, x, y, z, width);
      renderer.renderStorageLine(argb, x, y2, z, x2, y2, z, width);
      renderer.renderStorageLine(argb, x2, y2, z, x2, y2, z2, width);
      renderer.renderStorageLine(argb, x2, y2, z2, x, y2, z2, width);
      renderer.renderStorageLine(argb, x, y2, z2, x, y2, z, width);
      renderer.renderStorageLine(argb, x, y, z, x, y2, z, width);
      renderer.renderStorageLine(argb, x2, y, z, x2, y2, z, width);
      renderer.renderStorageLine(argb, x2, y, z2, x2, y2, z2, width);
      renderer.renderStorageLine(argb, x, y, z2, x, y2, z2, width);
   }

   // ---------------------------------------------------------------- commands / UI

   public void startBuild() {
      MinecraftClient client = MinecraftClient.getInstance();
      if (client.player == null || client.world == null) {
         this.announce("Join a world first");
         return;
      }
      if (!this.isEnabled()) {
         this.setEnabled(true);
      }
      if (this.origin == null) {
         this.origin = client.player.getBlockPos();
      }

      String configured = this.schematicName.getValue();
      Schematic current = this.schematic;
      String configuredName = stripExtension(configured);
      if (current == null || (!configuredName.isEmpty() && !current.name().equalsIgnoreCase(configuredName))) {
         if (configuredName.isEmpty()) {
            if (this.loading) {
               this.pendingStart = true;
               this.announce("Will start when the schematic finishes loading");
            } else {
               this.announce("Set the Schematic setting or use .schematic load <name>");
            }
            return;
         }
         this.requestLoad(configuredName, true);
         return;
      }

      this.procurement.cancel();
      this.movement.stop(client);
      this.running = true;
      this.cooldown = 0;
      this.travelCooldown = 0;
      this.travelRepaths = 0;
      this.travelsRemaining = TRAVEL_BUDGET;
      this.travelDestination = null;
      this.travelPath = List.of();
      this.travelRouteReported = false;
      this.lastTravelGoal = null;
      this.placedAtLastTravel = 0;
      this.scanCursor = 0;
      this.lastScanFrom = -1;
      this.lastScanTo = -1;
      Arrays.fill(this.attempts, 0);
      this.reportedOutOfReach = false;
      this.procurementExhausted = false;
      this.procurementZeroGain = 0;
      this.procurementCooldown = 0;
      this.stockFailures.clear();
      this.sweepMissingHotbar.clear();
      this.sweepSawReachableAir = false;

      // Go 3 resume: only fills an empty in-memory set, so stopping/starting a live build
      // keeps its progress. The file must match name + origin + dimension.
      boolean resumed = false;
      if (this.resume.getValue() && this.placed.isEmpty()) {
         resumed = this.restoreProgress(client);
      }
      this.transitionPhase(Phase.BUILDING, current.name() + " at " + fmtPos(this.origin));
      if (resumed) {
         this.announce("Resumed " + current.name() + " at " + this.placedCount + "/"
            + current.placeableBlocks() + " placed");
      } else {
         this.announce("Building " + current.name() + " at " + fmtPos(this.origin)
            + " (" + current.placeableBlocks() + " placeable)");
      }
   }

   private static String stripExtension(String name) {
      if (name == null) return "";
      String trimmed = name.trim();
      int slash = Math.max(trimmed.lastIndexOf('/'), trimmed.lastIndexOf('\\'));
      if (slash >= 0) trimmed = trimmed.substring(slash + 1);
      int dot = trimmed.lastIndexOf('.');
      return dot > 0 ? trimmed.substring(0, dot) : trimmed;
   }

   public void stopBuild() {
      MinecraftClient client = MinecraftClient.getInstance();
      this.movement.stop(client);
      this.travelPath = List.of();
      this.travelDestination = null;
      this.running = false;
      this.procurement.cancel();
      this.procurementFocus.clear();
      this.saveProgress();
      this.transitionPhase(Phase.IDLE, "stopped at " + this.placedCount + " placed");
      this.announce("Stopped at " + this.placedCount + " placed");
   }

   public void setOriginToPlayer() {
      MinecraftClient client = MinecraftClient.getInstance();
      if (client.player == null) {
         this.announce("Join a world first");
         return;
      }
      this.movement.stop(client);
      this.travelPath = List.of();
      this.travelDestination = null;
      this.travelCooldown = 0;
      this.travelsRemaining = TRAVEL_BUDGET;
      this.travelRepaths = 0;
      this.origin = client.player.getBlockPos();
      this.resetProgress();
      this.running = false;
      this.procurement.cancel();
      this.procurementExhausted = false;
      this.procurementZeroGain = 0;
      this.transitionPhase(Phase.IDLE, "origin reset");
      this.previewDirty = true;
      this.announce("Origin set to " + fmtPos(this.origin) + "; progress reset");
   }

   private void resetProgress() {
      this.movement.stop(MinecraftClient.getInstance());
      this.travelPath = List.of();
      this.travelDestination = null;
      this.travelRepaths = 0;
      this.lastTravelGoal = null;
      this.placedAtLastTravel = 0;
      this.placed.clear();
      this.placedCount = 0;
      this.scanCursor = 0;
      this.lastScanFrom = -1;
      this.lastScanTo = -1;
      this.stockFailures.clear();
      this.procurementFocus.clear();
      this.sweepMissingHotbar.clear();
      this.sweepSawReachableAir = false;
      if (this.schematic != null) {
         this.attempts = new int[this.schematic.blockCount()];
      }
      this.previewDirty = true;
   }

   public void requestLoad(String name, boolean startAfter) {
      if (name == null || name.isBlank()) {
         this.announce("No schematic name given");
         return;
      }
      Path path;
      try {
         path = SchematicLoader.resolve(name);
      } catch (IOException exception) {
         this.announce(exception.getMessage());
         return;
      }
      if (!Files.isRegularFile(path)) {
         this.announce("Not found: " + path.getFileName() + " (use .schematic list)");
         return;
      }

      // Ticks apply the parsed result, so make sure the module is subscribed even when the
      // command is used before the module was toggled on.
      if (!this.isEnabled()) {
         this.setEnabled(true);
      }

      int request = this.loadRequest.incrementAndGet();
      this.loading = true;
      this.pendingStart = startAfter;
      this.announce("Loading " + path.getFileName() + "...");
      this.loader.execute(() -> {
         try {
            Schematic loaded = SchematicLoader.load(path);
            if (this.loadRequest.get() == request) {
               this.pendingSchematic = loaded;
            }
         } catch (Exception exception) {
            String message = exception.getMessage() == null ? exception.getClass().getSimpleName() : exception.getMessage();
            if (this.loadRequest.get() == request) {
               this.pendingError = "Load failed: " + message;
            }
         }
      });
   }

   private void reloadCurrentSchematic() {
      String name = this.loadedName;
      if (name == null || name.isBlank()) name = this.schematicName.getValue();
      if (name == null || name.isBlank()) {
         this.announce("No schematic loaded yet");
         return;
      }
      this.requestLoad(name, this.running);
   }

   public List<String> listSchematicFiles() {
      try {
         List<String> names = new ArrayList<>();
         for (Path path : SchematicLoader.listFiles()) {
            String suffix = path.getFileName().toString().toLowerCase(Locale.ROOT).endsWith(".litematic")
               ? " (unsupported)" : "";
            names.add(SchematicLoader.displayName(path) + suffix);
         }
         return names;
      } catch (IOException exception) {
         return List.of();
      }
   }

   public boolean openFolder() {
      try {
         Path folder = SchematicLoader.folder();
         Util.getOperatingSystem().open(folder.toFile());
         this.announce("Opened " + folder);
         return true;
      } catch (Exception exception) {
         this.announce("Could not open folder: " + exception.getMessage());
         return false;
      }
   }

   /** Opens the Go 4 control panel from {@code .schematic gui} or the module's Open Builder button. */
   public void openBuilderScreen() {
      MinecraftClient client = MinecraftClient.getInstance();
      this.priceIndex.refresh(this.apiKey.getValue(), false);
      client.execute(() -> {
         Screen parent = client.currentScreen;
         client.setScreen(new SchematicBuilderScreen(this, parent));
      });
   }

   public String schematicsFolder() {
      try {
         return SchematicLoader.folder().toString();
      } catch (IOException exception) {
         return "unavailable: " + exception.getMessage();
      }
   }

   public double totalCost() {
      Schematic current = this.schematic;
      if (current == null) return 0.0;
      double total = 0.0;
      for (Map.Entry<String, Integer> entry : current.materialCounts().entrySet()) {
         double price = this.priceIndex.priceFor(entry.getKey());
         if (Double.isFinite(price)) {
            total += price * entry.getValue();
         }
      }
      return total;
   }

   public List<MaterialCost> topCosts(int limit) {
      Schematic current = this.schematic;
      if (current == null) return List.of();
      List<MaterialCost> costs = new ArrayList<>();
      for (Map.Entry<String, Integer> entry : current.materialCounts().entrySet()) {
         double price = this.priceIndex.priceFor(entry.getKey());
         if (!Double.isFinite(price)) continue;
         costs.add(new MaterialCost(entry.getKey(), entry.getValue(), price, price * entry.getValue()));
      }
      costs.sort(Comparator.comparingDouble(MaterialCost::total).reversed());
      return costs.size() <= limit ? List.copyOf(costs) : List.copyOf(costs.subList(0, limit));
   }

   public List<String> missingMaterials() {
      Schematic current = this.schematic;
      if (current == null) return List.of();
      List<String> missing = new ArrayList<>();
      for (String itemId : current.materialCounts().keySet()) {
         if (!Double.isFinite(this.priceIndex.priceFor(itemId))) {
            missing.add(itemId);
         }
      }
      missing.sort(String.CASE_INSENSITIVE_ORDER);
      return missing;
   }

   public int pricedMaterialCount() {
      return this.schematic == null ? 0 : this.schematic.materialCounts().size() - this.missingMaterials().size();
   }

   public double etaSeconds() {
      Schematic current = this.schematic;
      if (current == null) return 0.0;
      return current.blockCount() * this.placeDelay.getValue() / 20.0;
   }

   // ---------------------------------------------------------------- Go 2 materials

   /**
    * Per item, how many schematic blocks are still unplaced. Items without an item form are
    * absent by construction. The map is in first-seen (bottom-up) order, which keeps
    * procurement and the UI deterministic.
    */
   public Map<Item, Integer> remaining() {
      Schematic current = this.schematic;
      if (current == null) return Map.of();
      Map<Item, Integer> result = new LinkedHashMap<>();
      List<Schematic.BlockEntry> blocks = current.blocks();
      for (int index = 0; index < blocks.size(); index++) {
         if (this.placed.get(index)) continue;
         Schematic.BlockEntry entry = blocks.get(index);
         if (!entry.hasItem()) continue;
         result.merge(entry.item(), 1, Integer::sum);
      }
      return result;
   }

   public Map<Item, Integer> inHotbar() {
      MinecraftClient client = MinecraftClient.getInstance();
      Map<Item, Integer> result = new LinkedHashMap<>();
      if (client.player == null) return result;
      for (int slot = 0; slot < 9; slot++) {
         ItemStack stack = client.player.getInventory().getStack(slot);
         if (stack.isEmpty()) continue;
         result.merge(stack.getItem(), stack.getCount(), Integer::sum);
      }
      return result;
   }

   /** Main inventory (slots 9..35). The hotbar is reported separately by {@link #inHotbar()}. */
   public Map<Item, Integer> inInventory() {
      MinecraftClient client = MinecraftClient.getInstance();
      Map<Item, Integer> result = new LinkedHashMap<>();
      if (client.player == null) return result;
      for (int slot = 9; slot < 36; slot++) {
         ItemStack stack = client.player.getInventory().getStack(slot);
         if (stack.isEmpty()) continue;
         result.merge(stack.getItem(), stack.getCount(), Integer::sum);
      }
      return result;
   }

   /** Remaining blocks that are not currently in the hotbar or main inventory. */
   public Map<Item, Integer> missing() {
      Map<Item, Integer> remaining = this.remaining();
      if (remaining.isEmpty()) return Map.of();
      Map<Item, Integer> hotbar = this.inHotbar();
      Map<Item, Integer> inventory = this.inInventory();
      Map<Item, Integer> result = new LinkedHashMap<>();
      for (Map.Entry<Item, Integer> entry : remaining.entrySet()) {
         int owned = hotbar.getOrDefault(entry.getKey(), 0) + inventory.getOrDefault(entry.getKey(), 0);
         int shortfall = Math.max(0, entry.getValue() - owned);
         if (shortfall > 0) result.put(entry.getKey(), shortfall);
      }
      return result;
   }

   public int shortage(Item item) {
      if (item == null) return 0;
      Integer needed = this.remaining().get(item);
      if (needed == null || needed <= 0) return 0;
      return Math.max(0, needed - this.totalCount(item));
   }

   public int totalCount(Item item) {
      if (item == null) return 0;
      MinecraftClient client = MinecraftClient.getInstance();
      if (client.player == null) return 0;
      int total = 0;
      for (int slot = 0; slot < 36; slot++) {
         ItemStack stack = client.player.getInventory().getStack(slot);
         if (!stack.isEmpty() && stack.isOf(item)) total += stack.getCount();
      }
      return total;
   }

   public int shortTypeCount() {
      return this.missing().size();
   }

   /** Top remaining materials by block count, with hotbar/inventory/missing and buy cost. */
   public List<MaterialStatus> topRemaining(int limit) {
      Map<Item, Integer> remaining = this.remaining();
      if (remaining.isEmpty()) return List.of();
      Map<Item, Integer> hotbar = this.inHotbar();
      Map<Item, Integer> inventory = this.inInventory();
      List<MaterialStatus> list = new ArrayList<>();
      for (Map.Entry<Item, Integer> entry : remaining.entrySet()) {
         Item item = entry.getKey();
         int needed = entry.getValue();
         int hotbarCount = hotbar.getOrDefault(item, 0);
         int inventoryCount = inventory.getOrDefault(item, 0);
         int shortfall = Math.max(0, needed - hotbarCount - inventoryCount);
         String id = itemId(item);
         double unit = this.priceIndex.priceFor(id);
         double cost = Double.isFinite(unit) ? unit * shortfall : 0.0;
         list.add(new MaterialStatus(id, item, needed, hotbarCount, inventoryCount, shortfall, unit, cost));
      }
      list.sort((first, second) -> {
         int byCount = Integer.compare(second.needed(), first.needed());
         if (byCount != 0) return byCount;
         return first.itemId().compareTo(second.itemId());
      });
      return list.size() <= limit ? List.copyOf(list) : List.copyOf(list.subList(0, limit));
   }

   /** Estimated cost of the items that still have to be bought (not the whole schematic). */
   public double estimatedBuyCost() {
      double total = 0.0;
      for (Map.Entry<Item, Integer> entry : this.missing().entrySet()) {
         double price = this.priceIndex.priceFor(itemId(entry.getKey()));
         if (Double.isFinite(price)) total += price * entry.getValue();
      }
      return total;
   }

   public int unpricedMissingTypes() {
      int count = 0;
      for (Item item : this.missing().keySet()) {
         if (!Double.isFinite(this.priceIndex.priceFor(itemId(item)))) count++;
      }
      return count;
   }

   public String materialsSummary() {
      Schematic current = this.schematic;
      if (current == null) {
         return "No schematic loaded - use .schematic load <name>";
      }
      List<MaterialStatus> top = this.topRemaining(10);
      if (top.isEmpty()) {
         return "Nothing remaining - " + current.name() + " is fully placed";
      }
      StringBuilder text = new StringBuilder("Remaining ")
         .append(this.remaining().size()).append(" type(s): ");
      int shown = 0;
      for (MaterialStatus status : top) {
         if (shown++ > 0) text.append(", ");
         text.append(status.needed()).append("x ").append(displayItemName(status.itemId()));
         if (status.shortfall() > 0) text.append(" (missing ").append(status.shortfall()).append(")");
      }
      int extra = this.remaining().size() - top.size();
      if (extra > 0) text.append(", +").append(extra).append(" more");
      text.append("; est. buy ").append(String.format(Locale.ROOT, "$%,.2f", this.estimatedBuyCost()));
      int unpriced = this.unpricedMissingTypes();
      if (unpriced > 0) text.append(" (").append(unpriced).append(" unpriced)");
      return text.toString();
   }

   // ---------------------------------------------------------------- phases / procurement commands

   /** One chat line per phase change; detail updates are silent. */
   public void transitionPhase(Phase next, String detail) {
      if (next == null) return;
      String clean = detail == null ? "" : detail;
      boolean changed = this.phase != next;
      this.phase = next;
      this.phaseDetail = clean;
      if (!changed) return;
      String line = "Phase " + next.name() + (clean.isEmpty() ? "" : " - " + clean);
      this.status = line;
      this.sendChat(line);
      // Go 3: every phase boundary is a resume checkpoint.
      this.saveProgress();
   }

   public void commandBuy(String state) {
      if (state != null && !state.isBlank()) {
         boolean on = state.equalsIgnoreCase("on") || state.equalsIgnoreCase("true") || state.equalsIgnoreCase("1");
         this.autoBuy.set(on);
         this.announce("Auto Buy " + (on ? "on" : "off"));
         return;
      }
      if (!this.isEnabled()) this.setEnabled(true);
      this.autoBuy.set(true);
      this.procurementExhausted = false;
      this.procurementZeroGain = 0;
      this.procurementCooldown = 0;
      if (this.schematic == null) {
         this.announce("Auto Buy on - load a schematic first");
         return;
      }
      this.announce("Auto Buy on - starting auction procurement");
      this.startProcurement(List.of(), true);
   }

   public void commandWithdraw(String state) {
      if (state != null && !state.isBlank()) {
         boolean on = state.equalsIgnoreCase("on") || state.equalsIgnoreCase("true") || state.equalsIgnoreCase("1");
         this.autoWithdraw.set(on);
         this.announce("Auto Withdraw " + (on ? "on" : "off"));
         return;
      }
      if (!this.isEnabled()) this.setEnabled(true);
      this.autoWithdraw.set(true);
      this.procurementExhausted = false;
      this.procurementZeroGain = 0;
      this.procurementCooldown = 0;
      int chests = Procurement.parseChests(this.stashChests.getValue()).size();
      if (chests == 0) {
         this.announce("Auto Withdraw on - set Stash Chests to x,y,z;x,y,z");
         return;
      }
      if (this.schematic == null) {
         this.announce("Auto Withdraw on - load a schematic first");
         return;
      }
      this.announce("Auto Withdraw on - " + chests + " chest(s) configured");
      this.startProcurement(List.of(), true);
   }

   /** One-line command summary; the screen shows the full top-20/missing breakdown. */
   public String infoSummary() {
      Schematic current = this.schematic;
      if (current == null) {
         return "No schematic loaded - use .schematic load <name>";
      }
      int missing = this.missingMaterials().size();
      return current.name() + " " + current.width() + "x" + current.height() + "x" + current.length()
         + ", " + current.blockCount() + " blocks, ETA " + Math.round(this.etaSeconds()) + "s"
         + ", cost " + String.format(Locale.ROOT, "$%,.2f", this.totalCost())
         + " (" + this.pricedMaterialCount() + " priced, " + missing + " price gaps; auction page 1)"
         + ", phase " + this.phase.name()
         + ", travel " + this.travelSummary() + " (" + this.travelsRemaining + "/" + TRAVEL_BUDGET + " left)"
         + ", resume " + (this.resumeAvailable() ? "available" : "none")
         + ", " + this.remaining().size() + " material type(s) remaining, " + this.shortTypeCount() + " short"
         + ", est. buy " + String.format(Locale.ROOT, "$%,.2f", this.estimatedBuyCost());
   }

   private void setStatus(String message) {
      if (message != null) this.status = message;
   }

   /** Chat feedback only for events and state changes, never for per-block progress. */
   private void announce(String message) {
      if (message == null) return;
      this.status = message;
      if (message.equals(this.lastAnnounced)) return;
      this.lastAnnounced = message;
      this.sendChat(message);
   }

   public void feedback(String message) {
      if (message == null) return;
      this.status = message;
      this.lastAnnounced = message;
      this.sendChat(message);
   }

   private void sendChat(String message) {
      MinecraftClient client = MinecraftClient.getInstance();
      if (client.player != null) {
         client.player.sendMessage(Text.literal("[Schematic Builder] " + message), false);
      }
   }

   private static String fmtPos(BlockPos pos) {
      return pos.getX() + ", " + pos.getY() + ", " + pos.getZ();
   }

   public static String displayItemName(String itemId) {
      if (itemId == null) return "unknown";
      try {
         Identifier id = Identifier.tryParse(itemId);
         if (id != null) {
            Item item = Registries.ITEM.getOptionalValue(id).orElse(null);
            if (item != null) return item.getName().getString();
         }
      } catch (RuntimeException ignored) {
      }
      return itemId;
   }

   // ---------------------------------------------------------------- getters

   public Schematic schematic() {
      return this.schematic;
   }

   public String status() {
      return this.status;
   }

   public int placedBlocks() {
      return this.placedCount;
   }

   public boolean isRunning() {
      return this.running;
   }

   /** True while the async loader is parsing a requested schematic. */
   public boolean isLoading() {
      return this.loading;
   }

   public Phase phase() {
      return this.phase;
   }

   public String phaseDetail() {
      return this.phaseDetail;
   }

   public String phaseText() {
      return this.phaseDetail == null || this.phaseDetail.isBlank()
         ? this.phase.name() : this.phase.name() + " - " + this.phaseDetail;
   }

   public Procurement procurement() {
      return this.procurement;
   }

   public MovementController movement() {
      return this.movement;
   }

   // ---------------------------------------------------------------- Go 3 getters

   /** Remaining automatic trips; the session budget is {@link #TRAVEL_BUDGET}. */
   public int travelBudgetLeft() {
      return Math.max(0, this.travelsRemaining);
   }

   public int travelBudgetTotal() {
      return TRAVEL_BUDGET;
   }

   public boolean isTraveling() {
      return this.phase == Phase.TRAVELING;
   }

   public int travelPathLength() {
      return this.travelPath.size();
   }

   public int travelNodeIndex() {
      return this.movement.nodeIndex();
   }

   public BlockPos travelDestination() {
      return this.travelDestination;
   }

   public int travelExpandedNodes() {
      return this.travelExpanded;
   }

   public int travelRepaths() {
      return this.travelRepaths;
   }

   public String travelSummary() {
      if (this.phase == Phase.TRAVELING) {
         return "walking " + this.movement.nodeIndex() + "/" + this.travelPath.size()
            + " to " + (this.travelDestination == null ? "?" : fmtPos(this.travelDestination));
      }
      if (this.travelPath.isEmpty()) return "idle";
      return this.travelPath.size() + " nodes to "
         + (this.travelDestination == null ? "?" : fmtPos(this.travelDestination));
   }

   /** Auto Buy, unless a conflicting GUI module forced this cycle to withdraw only. */
   public boolean buyAllowed() {
      return this.autoBuy.getValue() && !this.suppressBuyForCycle;
   }

   public AuctionPriceIndex priceIndex() {
      return this.priceIndex;
   }

   public String originText() {
      return this.origin == null ? "not set (start captures player position)" : fmtPos(this.origin);
   }

   private record Support(BlockPos supportPos, Direction hitSide, Vec3d hitPos) {
   }

   public record MaterialCost(String itemId, int count, double unitPrice, double total) {
   }

   public record MaterialStatus(String itemId, Item item, int needed, int hotbar, int inventory,
                                int shortfall, double unitPrice, double cost) {
   }
}
