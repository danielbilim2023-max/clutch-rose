package dev.clutch.schematic;

import dev.clutch.module.impl.donut.SchematicBuilder;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.OptionalInt;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BarrelBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.EnderChestBlock;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.registry.Registries;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

/**
 * Go 2 procurement engine: keeps the stationary schematic builder supplied with blocks.
 *
 * <p>The engine is driven once per client tick from {@link SchematicBuilder}. It owns a small
 * deterministic state machine and never places blocks itself:</p>
 * <ol>
 *   <li><b>WITHDRAWING</b> - for every item still short, walk the configured
 *       {@code x,y,z;x,y,z} chests in order, open only chests within 4.5 blocks, and
 *       shift-click matching stacks into the inventory. Chests out of reach are skipped and
 *       counted; Go 2 never moves the player.</li>
 *   <li><b>BUYING</b> - for items still short after withdrawal, send {@code /ah <query>},
 *       wait for a six-row container whose title contains the configured
 *       {@code Container Title}, read the {@code Price:} tooltip line of every matching
 *       listing in slots 0..44, buy the cheapest stack whose unit price is within
 *       {@code Buy Up To}, then confirm in the three-row GUI (item at slot 13, confirm at
 *       slot 15). If nothing fits, the refresh slot (49) is clicked at most
 *       {@code Buy Refresh} times for that item.</li>
 *   <li><b>Hotbar stocking</b> - done by the builder before a placement,
 *       using {@link SlotActionType#SWAP} into an <em>empty</em> hotbar slot.</li>
 * </ol>
 *
 * <p><b>Assumptions / configurability.</b> The auction GUI layout is not published by the
 * server: the defaults are the previously working Donut layout (six rows, listings in slots
 * 0..44, refresh at 49, item preview at 13, confirm at 15). Title fragments, price
 * interpretation, refresh count and all three button slots are settings, so a different
 * layout can be adapted without a rebuild. The six-row check and the listing range are
 * constants. The engine only clicks a slot after re-checking the screen type, row count,
 * title and, for the confirmation GUI, that the preview slot still holds the item we asked
 * for. It never closes or clicks screens it did not open itself.</p>
 *
 * <p>Safety limits: a wall-clock tick budget for the whole cycle, a per-chest timeout, a
 * per-item purchase cap and a per-cycle purchase cap. A cycle that gains nothing is reported
 * to the builder, which stops automatic retries after repeated empty cycles.</p>
 */
@Environment(EnvType.CLIENT)
public final class Procurement {
   /** Listing slots scanned on the auction page (first five rows of a six-row GUI). */
   public static final int LISTING_SLOTS = 45;
   /** Refresh button slot used by the Donut auction house. */
   public static final int REFRESH_SLOT = 49;
   /** Item preview slot in the three-row confirmation GUI. */
   public static final int CONFIRM_ITEM_SLOT = 13;
   /** Confirm button slot in the three-row confirmation GUI. */
   public static final int CONFIRM_BUTTON_SLOT = 15;
   public static final int AUCTION_ROWS = 6;
   public static final int CONFIRM_ROWS = 3;
   public static final double CHEST_REACH = 4.5;

   private static final int MAX_CYCLE_TICKS = 2400;
   private static final int MAX_PER_ITEM_PURCHASES = 16;
   private static final int MAX_CYCLE_PURCHASES = 64;
   private static final int SCREEN_TIMEOUT = 120;
   private static final int CHEST_TIMEOUT = 80;
   private static final Pattern PRICE_LINE = Pattern.compile("(?i).*price\\s*:.*");
   private static final Pattern PRICE_FALLBACK = Pattern.compile("(?i).*price.*");
   private static final Pattern AMOUNT = Pattern.compile("(\\d[\\d.,\\s_]*)\\s*([kmb])?", Pattern.CASE_INSENSITIVE);

   private final SchematicBuilder builder;
   private final List<BlockPos> chests = new ArrayList<>();
   private final Set<BlockPos> outOfReachPositions = new LinkedHashSet<>();
   private final LinkedHashMap<Item, Integer> queue = new LinkedHashMap<>();
   /** Snapshot of unplaced block counts taken at cycle start; placement is paused. */
   private final Map<Item, Integer> needs = new LinkedHashMap<>();
   private final Set<Item> done = new HashSet<>();

   private boolean active;
   private Pass pass = Pass.WITHDRAW;
   private Item item;
   private int chestCursor;
   private int chestClicks;
   private int actionCooldown;
   private int waitTicks;
   private int cycleTicks;
   private int refreshCount;
   private int itemPurchases;
   private int purchases;
   private int bought;
   private int withdrawn;
   private int screenSyncId = -1;
   private boolean expectingChest;
   private boolean awaitingConfirm;
   private boolean pendingClose;
   private int closeDelay;
   private int pendingSlot = -1;
   private boolean searchSent;
   private boolean gained;
   private String summary = "";
   private int lastShortItems;

   public Procurement(SchematicBuilder builder) {
      this.builder = builder;
   }

   // ------------------------------------------------------------------ public API

   public boolean isActive() {
      return this.active;
   }

   public boolean hadGain() {
      return this.gained;
   }

   public String summary() {
      return this.summary;
   }

   public int lastShortItems() {
      return this.lastShortItems;
   }

   public int chestCount() {
      return this.chests.size();
   }

   /**
    * Queues short items in the builder's focus order and starts the cycle. Automatic cycles
    * pass {@code focusOnly = true} so a restock caused by a blocked placement does not spend
    * money on the rest of the schematic; a manual command queues every short item.
    */
   public boolean begin(List<Item> focus, boolean focusOnly) {
      if (this.active) return false;
      boolean withdraw = this.builder.autoWithdraw.getValue() && !parseChests(this.builder.stashChests.getValue()).isEmpty();
      boolean buy = this.builder.buyAllowed();
      if (!withdraw && !buy) return false;

      this.chests.clear();
      this.chests.addAll(parseChests(this.builder.stashChests.getValue()));
      this.outOfReachPositions.clear();
      this.queue.clear();
      this.needs.clear();
      this.done.clear();
      this.item = null;
      this.chestCursor = 0;
      this.chestClicks = 0;
      this.actionCooldown = 0;
      this.waitTicks = 0;
      this.cycleTicks = 0;
      this.refreshCount = 0;
      this.itemPurchases = 0;
      this.purchases = 0;
      this.bought = 0;
      this.withdrawn = 0;
      this.screenSyncId = -1;
      this.expectingChest = false;
      this.awaitingConfirm = false;
      this.pendingClose = false;
      this.closeDelay = 0;
      this.pendingSlot = -1;
      this.searchSent = false;
      this.gained = false;
      this.summary = "";
      this.lastShortItems = 0;

      Map<Item, Integer> remaining = this.builder.remaining();
      Set<Item> seen = new LinkedHashSet<>();
      if (focus != null) {
         for (Item candidate : focus) {
            if (candidate == null || !seen.add(candidate)) continue;
            int needed = remaining.getOrDefault(candidate, 0);
            if (needed > this.builder.totalCount(candidate)) this.needs.put(candidate, needed);
         }
      }
      // Then every other remaining material, biggest need first, so a cycle is deterministic.
      if (!focusOnly) {
         remaining.entrySet().stream()
            .filter(entry -> entry.getKey() != null && entry.getValue() > 0 && !seen.contains(entry.getKey()))
            .sorted((first, second) -> {
               int byCount = Integer.compare(second.getValue(), first.getValue());
               if (byCount != 0) return byCount;
               return itemId(first.getKey()).compareTo(itemId(second.getKey()));
            })
            .forEach(entry -> this.needs.put(entry.getKey(), entry.getValue()));
      }

      for (Map.Entry<Item, Integer> entry : this.needs.entrySet()) {
         if (entry.getValue() > this.builder.totalCount(entry.getKey())) {
            this.queue.put(entry.getKey(), entry.getValue());
         }
      }
      if (this.queue.isEmpty()) return false;

      this.active = true;
      this.pass = withdraw ? Pass.WITHDRAW : Pass.BUY;
      return true;
   }

   /** Cancels the cycle and closes only screens this engine opened. Safe when inactive. */
   public void cancel() {
      if (!this.active) return;
      MinecraftClient client = MinecraftClient.getInstance();
      this.closeOwnedScreen(client);
      this.active = false;
      this.summary = "cancelled";
      this.awaitingConfirm = false;
      this.pendingClose = false;
      this.pendingSlot = -1;
   }

   /**
    * Advances the state machine by one client tick.
    *
    * @return {@code true} while the cycle is still running
    */
   public boolean tick(MinecraftClient client) {
      if (!this.active) return false;
      if (client == null || client.player == null || client.world == null) {
         this.finish("left the world");
         return false;
      }
      if (++this.cycleTicks > MAX_CYCLE_TICKS) {
         this.finish("cycle timeout after " + (MAX_CYCLE_TICKS / 20) + "s");
         return false;
      }
      if (this.actionCooldown > 0) {
         this.actionCooldown--;
         return true;
      }
      if (this.pendingClose) {
         if (--this.closeDelay <= 0) {
            this.pendingClose = false;
            if (!this.awaitingConfirm
               && client.currentScreen instanceof GenericContainerScreen screen
               && screen.getScreenHandler().getRows() == CONFIRM_ROWS) {
               client.player.closeHandledScreen();
            }
         }
      }

      try {
         if (this.pass == Pass.WITHDRAW) {
            this.tickWithdraw(client);
         } else {
            this.tickBuy(client);
         }
      } catch (RuntimeException exception) {
         this.finish("error: " + (exception.getMessage() == null ? exception.getClass().getSimpleName() : exception.getMessage()));
      }
      return this.active;
   }

   // ------------------------------------------------------------------ withdrawal

   private void tickWithdraw(MinecraftClient client) {
      if (this.item == null) {
         if (!this.nextItem(Pass.WITHDRAW)) return;
         if (this.pass != Pass.WITHDRAW) {
            // nextItem() switched us to the auction pass; let the next tick handle it.
            return;
         }
         this.chestCursor = 0;
         this.chestClicks = 0;
      }
      if (this.shortage(this.item) <= 0) {
         this.closeOwnedScreen(client);
         this.advanceItem();
         return;
      }
      if (this.chestCursor >= this.chests.size()) {
         // Every configured chest has been tried for this item; buying handles the rest.
         this.closeOwnedScreen(client);
         this.advanceItem();
         return;
      }

      if (client.currentScreen != null && !(client.currentScreen instanceof GenericContainerScreen)) {
         // Inventory/crafting/other GUI: wait for the player to close it. Never advance the
         // chest cursor, because no chest has been opened yet.
         return;
      }

      if (client.currentScreen instanceof GenericContainerScreen screen) {
         GenericContainerScreenHandler handler = screen.getScreenHandler();
         if (this.screenSyncId < 0) {
            if (this.expectingChest) {
               // We just interacted with a configured chest and this is the resulting
               // container. Remember its sync id so later ticks cannot click a different GUI.
               this.screenSyncId = handler.syncId;
               this.expectingChest = false;
            } else {
               // A screen that we did not open through this cycle; never touch it. Wait for
               // the player/other module to close it; the cycle timeout is the backstop.
               return;
            }
         }
         if (handler.syncId != this.screenSyncId) {
            this.screenSyncId = -1;
            this.waitTicks = 0;
            return;
         }
         if (handler.getRows() < 1 || handler.getRows() > 6) {
            this.closeOwnedScreen(client);
            this.chestCursor++;
            this.waitTicks = 0;
            return;
         }

         if (this.chestClicks >= 45) {
            // The inventory is probably full or the server is rejecting moves. Move on instead
            // of hammering the same chest until the cycle timeout.
            this.closeOwnedScreen(client);
            this.screenSyncId = -1;
            this.chestCursor++;
            this.chestClicks = 0;
            this.waitTicks = 0;
            return;
         }

         int containerSlots = handler.getRows() * 9;
         for (int slot = 0; slot < containerSlots && slot < handler.slots.size(); slot++) {
            ItemStack stack = handler.getSlot(slot).getStack();
            if (stack.isEmpty() || !stack.isOf(this.item)) continue;
            this.click(client, handler.syncId, slot, 0, SlotActionType.QUICK_MOVE);
            this.withdrawn += stack.getCount();
            this.chestClicks++;
            this.gained = true;
            this.actionCooldown = 3;
            return;
         }

         // This chest has no more of the item; close it and continue in chest order.
         this.closeOwnedScreen(client);
         this.screenSyncId = -1;
         this.chestCursor++;
         this.waitTicks = 0;
         return;
      }

      // No screen: open the next chest, but only if it is genuinely within reach.
      if (this.screenSyncId >= 0) {
         // The chest we adopted closed itself (server-side close or player esc); move on.
         this.screenSyncId = -1;
         this.expectingChest = false;
         this.waitTicks = 0;
      }
      if (this.waitTicks > 0) {
         this.waitTicks--;
         if (this.waitTicks == 0) this.expectingChest = false;
         return;
      }
      BlockPos pos = this.chests.get(this.chestCursor);
      this.chestCursor++;
      if (!this.reachable(client, pos)) {
         this.outOfReachPositions.add(pos.toImmutable());
         this.waitTicks = 0;
         return;
      }
      if (!this.interact(client, pos)) {
         this.waitTicks = 0;
         return;
      }
      this.screenSyncId = -1;
      this.expectingChest = true;
      this.chestClicks = 0;
      this.waitTicks = CHEST_TIMEOUT;
      this.actionCooldown = 4;
   }

   private boolean reachable(MinecraftClient client, BlockPos pos) {
      if (client.player == null || client.world == null) return false;
      if (!client.world.isInBuildLimit(pos)) return false;
      if (!client.world.getChunkManager().isChunkLoaded(pos.getX() >> 4, pos.getZ() >> 4)) return false;
      BlockState state = client.world.getBlockState(pos);
      if (state.isAir()) return false;
      // Only storage blocks: a mistyped coordinate must never open a crafting table/furnace,
      // and even if it did, the handler guard below would refuse to click it.
      if (!(state.getBlock() instanceof ChestBlock)
         && !(state.getBlock() instanceof BarrelBlock)
         && !(state.getBlock() instanceof ShulkerBoxBlock)
         && !(state.getBlock() instanceof EnderChestBlock)) {
         return false;
      }
      return client.player.getEyePos().squaredDistanceTo(Vec3d.ofCenter(pos)) <= CHEST_REACH * CHEST_REACH;
   }

   private boolean interact(MinecraftClient client, BlockPos pos) {
      ClientPlayerInteractionManager interaction = client.interactionManager;
      if (interaction == null || client.player == null) return false;
      Vec3d hitPos = Vec3d.ofCenter(pos);
      BlockHitResult hit = new BlockHitResult(hitPos, Direction.UP, pos, false);
      interaction.interactBlock(client.player, Hand.MAIN_HAND, hit);
      client.player.swingHand(Hand.MAIN_HAND);
      return true;
   }

   // ------------------------------------------------------------------ auction buying

   private void tickBuy(MinecraftClient client) {
      if (this.item == null) {
         if (!this.nextItem(Pass.BUY)) return;
         this.refreshCount = 0;
         this.itemPurchases = 0;
         this.searchSent = false;
         this.pendingSlot = -1;
         this.awaitingConfirm = false;
      }
      if (this.shortage(this.item) <= 0) {
         this.closeOwnedScreen(client);
         this.advanceItem();
         return;
      }
      if (this.itemPurchases >= MAX_PER_ITEM_PURCHASES || this.purchases >= MAX_CYCLE_PURCHASES) {
         this.advanceItem();
         return;
      }

      if (client.currentScreen == null) {
         this.tickBuyNoScreen(client);
         return;
      }
      if (this.tickBuyScreen(client)) return;

      // Any other screen belongs to the user or another module: wait, never click it.
      if (this.waitTicks++ > SCREEN_TIMEOUT) {
         this.advanceItem();
      }
   }

   private void tickBuyNoScreen(MinecraftClient client) {
      if (this.awaitingConfirm) {
         // There can be one tick with no screen between the listing and the confirmation GUI.
         if (this.waitTicks-- <= 0) {
            this.awaitingConfirm = false;
            this.pendingSlot = -1;
            this.advanceItem();
         }
         return;
      }
      if (this.searchSent) {
         if (this.waitTicks-- <= 0) {
            this.advanceItem();
         }
         return;
      }
      if (!this.builder.buySearch.getValue()) {
         // The user is expected to have the auction open already.
         this.waitTicks = SCREEN_TIMEOUT;
         this.searchSent = true;
         return;
      }
      String query = searchQuery(this.item);
      if (query.isEmpty() || client.getNetworkHandler() == null) {
         this.advanceItem();
         return;
      }
      client.getNetworkHandler().sendChatCommand("ah " + query);
      this.searchSent = true;
      this.waitTicks = SCREEN_TIMEOUT;
      this.actionCooldown = 6;
   }

   /** @return true when this tick was consumed by an auction or confirmation GUI */
   private boolean tickBuyScreen(MinecraftClient client) {
      if (!(client.currentScreen instanceof GenericContainerScreen screen)) return false;
      GenericContainerScreenHandler handler = screen.getScreenHandler();

      if (this.awaitingConfirm) {
         if (handler.getRows() == CONFIRM_ROWS) {
            this.tickConfirm(client, handler);
            return true;
         }
         // The listing click can leave the auction page visible for a few ticks while the
         // server opens the confirmation. Wait for it, but never click anything meanwhile.
         if (this.waitTicks-- <= 0) {
            if (handler.getRows() == AUCTION_ROWS
               && !handler.getCursorStack().isEmpty()
               && this.pendingSlot >= 0
               && this.pendingSlot < handler.slots.size()) {
               // The click picked the stack up instead of opening a confirmation: put it back.
               this.click(client, handler.syncId, this.pendingSlot, 0, SlotActionType.PICKUP);
            }
            this.awaitingConfirm = false;
            this.pendingSlot = -1;
            this.advanceItem();
         }
         return true;
      }
      if (handler.getRows() == AUCTION_ROWS && this.isAuctionTitle(screen)) {
         if (this.screenSyncId >= 0 && handler.syncId != this.screenSyncId) {
            // A different auction screen replaced ours; re-validate from scratch.
            this.screenSyncId = -1;
         }
         if (this.screenSyncId < 0) this.screenSyncId = handler.syncId;
         this.scanAuction(client, handler);
         return true;
      }
      return false;
   }

   private void scanAuction(MinecraftClient client, GenericContainerScreenHandler handler) {
      if (!handler.getCursorStack().isEmpty()) {
         // Never scan or click while a stack is held on the cursor; close our page and move on.
         this.closeOwnedScreen(client);
         this.advanceItem();
         return;
      }
      double limit = parseAbbreviated(this.builder.buyUpTo.getValue());
      if (!Double.isFinite(limit) || limit <= 0.0) {
         this.finish("Buy Up To is not a positive number: " + this.builder.buyUpTo.getValue());
         return;
      }

      int bestSlot = -1;
      double bestUnit = Double.POSITIVE_INFINITY;
      int bestCount = -1;
      int scan = Math.min(LISTING_SLOTS, handler.slots.size());
      for (int slot = 0; slot < scan; slot++) {
         ItemStack stack = handler.getSlot(slot).getStack();
         if (stack.isEmpty() || !stack.isOf(this.item)) continue;
         double unit = unitPrice(client, stack);
         if (!Double.isFinite(unit) || unit <= 0.0 || unit > limit + 1.0E-6) continue;
         if (unit < bestUnit - 1.0E-6
            || (Math.abs(unit - bestUnit) <= 1.0E-6 && stack.getCount() > bestCount)) {
            bestUnit = unit;
            bestCount = stack.getCount();
            bestSlot = slot;
         }
      }

      if (bestSlot >= 0) {
         this.pendingClose = false; // a new confirmation supersedes any delayed close
         this.click(client, handler.syncId, bestSlot, 0, SlotActionType.PICKUP);
         this.pendingSlot = bestSlot;
         this.awaitingConfirm = true;
         this.waitTicks = SCREEN_TIMEOUT;
         this.actionCooldown = 5;
         return;
      }

      int refreshes = Math.max(0, Math.round(this.builder.buyRefreshTries.getValue()));
      int refreshSlot = Math.max(0, Math.min(53, Math.round(this.builder.refreshSlot.getValue())));
      if (this.refreshCount < refreshes
         && handler.slots.size() > refreshSlot
         && handler.getSlot(refreshSlot).hasStack()) {
         this.click(client, handler.syncId, refreshSlot, 0, SlotActionType.PICKUP);
         this.refreshCount++;
         this.waitTicks = 100;
         this.actionCooldown = 8;
         return;
      }
      this.advanceItem();
   }

   private void tickConfirm(MinecraftClient client, GenericContainerScreenHandler handler) {
      int previewSlot = Math.max(0, Math.min(26, Math.round(this.builder.confirmItemSlot.getValue())));
      int buttonSlot = Math.max(0, Math.min(26, Math.round(this.builder.confirmSlot.getValue())));
      if (handler.slots.size() <= Math.max(previewSlot, buttonSlot)) {
         this.abortConfirm(client);
         return;
      }
      ItemStack preview = handler.getSlot(previewSlot).getStack();
      ItemStack button = handler.getSlot(buttonSlot).getStack();
      if (preview.isEmpty() || !preview.isOf(this.item) || button.isEmpty()) {
         // Layout changed or the listing was taken: do not press an unknown button.
         this.abortConfirm(client);
         return;
      }
      this.click(client, handler.syncId, buttonSlot, 0, SlotActionType.PICKUP);
      this.bought++;
      this.purchases++;
      this.itemPurchases++;
      this.gained = true;
      this.awaitingConfirm = false;
      this.pendingSlot = -1;
      this.searchSent = false;
      this.refreshCount = 0;
      this.actionCooldown = 10;
      this.waitTicks = 0;
      this.pendingClose = true;
      this.closeDelay = 8;
      // The next tick re-checks shortage: if the stack was not enough it searches again,
      // otherwise nextItem() moves on without ever revisiting this item in this cycle.
   }

   private void abortConfirm(MinecraftClient client) {
      // pendingSlot belongs to the auction handler, not this confirmation GUI. Closing the
      // screen lets the server resolve the cursor stack safely; never click an unknown slot.
      this.closeOwnedScreen(client);
      this.awaitingConfirm = false;
      this.pendingSlot = -1;
      this.advanceItem();
   }

   // ------------------------------------------------------------------ queue helpers

   private boolean nextItem(Pass wanted) {
      for (Map.Entry<Item, Integer> entry : this.queue.entrySet()) {
         Item candidate = entry.getKey();
         if (this.done.contains(candidate)) continue;
         if (this.shortage(candidate) <= 0) {
            this.done.add(candidate);
            continue;
         }
         this.item = candidate;
         return true;
      }
      if (wanted == Pass.WITHDRAW && this.builder.buyAllowed()) {
         this.done.clear();
         this.item = null;
         this.screenSyncId = -1;
         if (this.remainingShortTypes() == 0) {
            this.finish("");
            return false;
         }
         this.pass = Pass.BUY;
         this.builder.transitionPhase(SchematicBuilder.Phase.BUYING,
            "auction for " + this.remainingShortTypes() + " item type(s)");
         return this.nextItem(Pass.BUY);
      }
      this.finish("");
      return false;
   }

   private void advanceItem() {
      if (this.item != null) this.done.add(this.item);
      this.item = null;
      this.screenSyncId = -1;
      this.expectingChest = false;
      this.awaitingConfirm = false;
      this.pendingSlot = -1;
      this.searchSent = false;
      this.waitTicks = 0;
   }

   private int shortage(Item candidate) {
      if (candidate == null) return 0;
      Integer needed = this.needs.get(candidate);
      if (needed == null || needed <= 0) return 0;
      return Math.max(0, needed - this.builder.totalCount(candidate));
   }

   private int remainingShortTypes() {
      int count = 0;
      for (Item candidate : this.queue.keySet()) {
         if (this.shortage(candidate) > 0) count++;
      }
      return count;
   }

   private void finish(String reason) {
      this.closeOwnedScreen(MinecraftClient.getInstance());
      this.pendingClose = false;
      this.active = false;
      this.lastShortItems = this.remainingShortTypes();
      StringBuilder text = new StringBuilder();
      if (this.withdrawn > 0) {
         text.append("withdrew ").append(this.withdrawn).append(" item(s)");
      }
      if (this.bought > 0) {
         if (!text.isEmpty()) text.append(", ");
         text.append("confirmed ").append(this.bought).append(" purchase(s)");
      }
      if (!this.outOfReachPositions.isEmpty()) {
         if (!text.isEmpty()) text.append(", ");
         text.append(this.outOfReachPositions.size()).append(" chest(s) out of reach");
         BlockPos first = this.outOfReachPositions.iterator().next();
         text.append(" [").append(first.getX()).append(',').append(first.getY()).append(',')
            .append(first.getZ());
         if (this.outOfReachPositions.size() > 1) text.append(" +").append(this.outOfReachPositions.size() - 1);
         text.append(']');
      }
      if (!text.isEmpty() && !reason.isBlank()) text.append("; ");
      if (!reason.isBlank()) text.append(reason);
      if (text.isEmpty()) text.append("no material gained");
      if (this.lastShortItems > 0) {
         text.append("; ").append(this.lastShortItems).append(" item type(s) still short");
      }
      this.summary = text.toString();
   }

   // ------------------------------------------------------------------ screen safety

   private boolean isAuctionTitle(GenericContainerScreen screen) {
      String needle = this.builder.containerTitle.getValue();
      // An empty title disables buying rather than matching every six-row container.
      if (needle == null || needle.isBlank()) return false;
      String title = screen.getTitle() == null ? "" : screen.getTitle().getString().toLowerCase(Locale.ROOT);
      // "Auction|AH" matches either title fragment; a single value is the common case.
      for (String part : needle.split("\\|")) {
         String fragment = part.trim().toLowerCase(Locale.ROOT);
         if (!fragment.isEmpty() && title.contains(fragment)) return true;
      }
      return false;
   }

   /**
    * Closes a screen only when it is one this cycle opened: our auction page, the confirmation
    * GUI we triggered, or a withdrawal container we recorded by sync id.
    */
   private void closeOwnedScreen(MinecraftClient client) {
      if (client == null || client.player == null) return;
      if (!(client.currentScreen instanceof GenericContainerScreen screen)) return;
      GenericContainerScreenHandler handler = screen.getScreenHandler();
      boolean auction = handler.getRows() == AUCTION_ROWS && this.isAuctionTitle(screen)
         && (this.pass == Pass.BUY);
      boolean confirm = handler.getRows() == CONFIRM_ROWS && (this.awaitingConfirm || this.pendingClose);
      boolean withdraw = this.pass == Pass.WITHDRAW && this.screenSyncId >= 0 && handler.syncId == this.screenSyncId;
      if (auction || confirm || withdraw) {
         client.player.closeHandledScreen();
      }
   }

   private void click(MinecraftClient client, int syncId, int slot, int button, SlotActionType action) {
      ClientPlayerInteractionManager interaction = client.interactionManager;
      if (interaction == null || client.player == null) return;
      interaction.clickSlot(syncId, slot, button, action, client.player);
   }

   // ------------------------------------------------------------------ price parsing

   /**
    * Reads the first {@code Price:} line from the stack tooltip and converts it to a unit
    * price. {@code Price Mode = Total} (default) divides the listed total by the stack size;
    * {@code Each} trusts the listed number as the unit price.
    */
   public double unitPrice(MinecraftClient client, ItemStack stack) {
      if (stack.isEmpty()) return Double.NaN;
      List<Text> tooltip;
      try {
         tooltip = stack.getTooltip(Item.TooltipContext.DEFAULT, client.player, TooltipType.BASIC);
      } catch (RuntimeException exception) {
         return Double.NaN;
      }
      String line = null;
      for (Text entry : tooltip) {
         String clean = Formatting.strip(entry.getString());
         if (clean != null && PRICE_LINE.matcher(clean).matches()) {
            line = clean;
            break;
         }
      }
      if (line == null) {
         for (Text entry : tooltip) {
            String clean = Formatting.strip(entry.getString());
            if (clean != null && PRICE_FALLBACK.matcher(clean).matches()) {
               line = clean;
               break;
            }
         }
      }
      if (line == null) return Double.NaN;
      double amount = parseAbbreviated(line);
      if (!Double.isFinite(amount)) return Double.NaN;
      if (this.builder.priceMode.is("Each")) return amount;
      return amount / Math.max(1, stack.getCount());
   }

   /**
    * Parses {@code 2k}, {@code 1.5M}, {@code 3b}, {@code 1,250} and {@code $2 000}. With a
    * k/m/b suffix the last dot is a decimal separator; without one, dots and commas are
    * treated as grouping separators (Donut writes prices as integers).
    */
   public static double parseAbbreviated(String raw) {
      if (raw == null) return Double.NaN;
      Matcher matcher = AMOUNT.matcher(raw);
      if (!matcher.find()) return Double.NaN;
      String number = matcher.group(1).replace("$", "").replace("_", "").replace(" ", "").trim();
      String suffix = matcher.group(2) == null ? "" : matcher.group(2).toLowerCase(Locale.ROOT);
      if (!suffix.isEmpty()) {
         int dot = number.lastIndexOf('.');
         if (dot >= 0) {
            number = number.substring(0, dot).replace(".", "").replace(",", "")
               + "." + number.substring(dot + 1).replace(".", "").replace(",", "");
         } else {
            int comma = number.lastIndexOf(',');
            int tail = comma < 0 ? 0 : number.length() - comma - 1;
            if (comma >= 0 && tail > 0 && tail <= 2) {
               // European decimal: 1,5k == 1.5k. A three-digit tail is grouping.
               number = number.substring(0, comma).replace(",", "") + "." + number.substring(comma + 1);
            } else {
               number = number.replace(",", "");
            }
         }
      } else {
         number = number.replace(",", "").replace(".", "");
      }
      try {
         double value = Double.parseDouble(number);
         return switch (suffix) {
            case "k" -> value * 1_000.0;
            case "m" -> value * 1_000_000.0;
            case "b" -> value * 1_000_000_000.0;
            default -> value;
         };
      } catch (NumberFormatException exception) {
         return Double.NaN;
      }
   }

   // ------------------------------------------------------------------ parsing helpers

   /** {@code x,y,z;x,y,z} (spaces allowed); invalid entries are skipped. */
   public static List<BlockPos> parseChests(String raw) {
      List<BlockPos> result = new ArrayList<>();
      if (raw == null || raw.isBlank()) return result;
      for (String part : raw.split(";")) {
         String trimmed = part.trim();
         if (trimmed.isEmpty()) continue;
         String[] numbers = trimmed.split(",");
         if (numbers.length != 3) continue;
         try {
            int x = Integer.parseInt(numbers[0].trim());
            int y = Integer.parseInt(numbers[1].trim());
            int z = Integer.parseInt(numbers[2].trim());
            result.add(new BlockPos(x, y, z));
         } catch (NumberFormatException ignored) {
         }
      }
      return result;
   }

   /** Registry path with underscores as spaces, e.g. {@code oak_planks -> oak planks}. */
   public static String searchQuery(Item item) {
      if (item == null) return "";
      try {
         return Registries.ITEM.getId(item).getPath().replace('_', ' ');
      } catch (RuntimeException exception) {
         return "";
      }
   }

   private static String itemId(Item item) {
      try {
         return Registries.ITEM.getId(item).toString();
      } catch (RuntimeException exception) {
         return "";
      }
   }

   /**
    * Hotbar stocking helper used by the builder: SWAP the first matching main-inventory slot
    * into the first empty hotbar slot. Returns false when the hotbar is full, the item is not
    * in the main inventory, or the slot mapping cannot be verified.
    */
   public static boolean hasEmptyHotbarSlot(MinecraftClient client) {
      if (client == null || client.player == null) return false;
      PlayerInventory inventory = client.player.getInventory();
      for (int slot = 0; slot < PlayerInventory.getHotbarSize(); slot++) {
         if (inventory.getStack(slot).isEmpty()) return true;
      }
      return false;
   }

   public static boolean stockIntoEmptyHotbar(MinecraftClient client, Item item) {
      if (client == null || client.player == null || client.interactionManager == null || item == null) return false;
      PlayerInventory inventory = client.player.getInventory();
      int target = -1;
      for (int slot = 0; slot < PlayerInventory.getHotbarSize(); slot++) {
         if (inventory.getStack(slot).isEmpty()) {
            target = slot;
            break;
         }
      }
      if (target < 0) return false;

      int source = -1;
      for (int slot = PlayerInventory.getHotbarSize(); slot < 36; slot++) {
         ItemStack stack = inventory.getStack(slot);
         if (!stack.isEmpty() && stack.isOf(item)) {
            source = slot;
            break;
         }
      }
      if (source < 0) return false;

      PlayerScreenHandler handler = client.player.playerScreenHandler;
      if (handler == null) return false;
      OptionalInt mapped = handler.getSlotIndex(inventory, source);
      if (mapped.isEmpty()) return false;
      client.interactionManager.clickSlot(handler.syncId, mapped.getAsInt(), target, SlotActionType.SWAP, client.player);
      return true;
   }

   private enum Pass {
      WITHDRAW,
      BUY
   }
}
