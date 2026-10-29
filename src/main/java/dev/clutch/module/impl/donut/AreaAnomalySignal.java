package dev.clutch.module.impl.donut;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.ChunkStatus;
import net.minecraft.world.chunk.WorldChunk;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventChunkData;
import dev.clutch.event.impl.EventSync;
import dev.clutch.event.impl.EventTick;
import dev.clutch.event.impl.EventTrace;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.impl.display.hud.Notifications;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.utils.ChatUtil;
import dev.clutch.utils.misc.Sf;

/**
 * 1:1 port of zv3's {@code PlayerChunkFinder}.
 *
 * <p>It sweeps the ring of chunks just outside the client render distance, which the server has
 * already streamed for simulation but never gets rendered. Chunks containing budding amethyst
 * above Y 16 are confirmed; chunks with at least 100 amethyst blocks above Y 16 become provisional.
 * Confirmed chunks are grouped and drawn as pulsing cells at Y 64.</p>
 */
@ModuleAnnotation(name = "Area Anomaly Signal", category = Category.PLAYER,
   desc = "zv3 player-chunk finder for amethyst farms outside render distance")
@Environment(EnvType.CLIENT)
public class AreaAnomalySignal extends Module {
   private static final int MIN_Y = 16;
   private static final int RETRIES = 20;
   private static final int AMETHYST_THRESHOLD = 100;
   private static final int RENDER_Y = 64;
   private static final int PER_TICK = 2;
   private static final int MAX_RESULTS = 256;

   public static AreaAnomalySignal INSTANCE;

   public final SliderSetting scanExtra = new SliderSetting(this, "Scan Extra", 12.0F, 2.0F, 20.0F, 1.0F);
   public final SliderSetting renderRadius = new SliderSetting(this, "Render Radius", 8.0F, 1.0F, 16.0F, 1.0F);
   public final SliderSetting boxSize = new SliderSetting(this, "Box Size", 16.0F, 4.0F, 32.0F, 1.0F);
   public final SliderSetting animationSpeed = new SliderSetting(this, "Animation Speed", 1.0F, 0.1F, 3.0F, 0.1F);
   public final BooleanSetting showBoxes = new BooleanSetting(this, "Show Boxes", true);
   public final BooleanSetting animate = new BooleanSetting(this, "Animate", true);
   public final BooleanSetting chatAlerts = new BooleanSetting(this, "Chat Alerts", true);
   public final BooleanSetting toastAlerts = new BooleanSetting(this, "Toast Alerts", true);
   public final Sf clearFinder = new Sf(this, "Clear Finder", this::clear);

   private final Set<ChunkPos> confirmed = ConcurrentHashMap.newKeySet();
   private final Set<ChunkPos> provisional = ConcurrentHashMap.newKeySet();
   private final Set<ChunkPos> processed = ConcurrentHashMap.newKeySet();
   private final Set<ChunkPos> queued = ConcurrentHashMap.newKeySet();
   private final Map<ChunkPos, Boolean> buddingCache = new HashMap<>();
   private final ConcurrentLinkedQueue<Pending> incoming = new ConcurrentLinkedQueue<>();
   private final AmethystFlagRenderer renderer = new AmethystFlagRenderer();

   private volatile List<Cell> renderCells = List.of();
   private volatile boolean renderDirty = true;
   private volatile int renderedRadius = -1;
   private ClientWorld world;
   private int sweepTicks;

   public AreaAnomalySignal() {
      super();
      INSTANCE = this;
   }

   private record Cell(int x, int z, int red, int green) {
   }

   private record Pending(int x, int z, int attempts) {
   }

   @Override
   protected void onEnable() {
      this.clear();
      super.onEnable();
   }

   @Override
   protected void onDisable() {
      this.clear();
      super.onDisable();
   }

   @EventTarget
   public void onSync(EventSync event) {
      this.clear();
   }

   @EventTarget
   public void onChunkData(EventChunkData event) {
      if (!this.isEnabled()) return;
      this.offer(event.getChunkX(), event.getChunkZ());
   }

   @EventTarget
   public void onTick(EventTick event) {
      if (!this.isEnabled()) return;
      MinecraftClient client = MinecraftClient.getInstance();
      ClientWorld current = client.world;
      if (current == null || client.player == null) {
         this.clear();
         return;
      }
      int radius = Math.max(1, client.options.getViewDistance().getValue());
      this.tick(current, client.player.getChunkPos(), radius);
   }

   @EventTarget
   public void onRender3D(EventTrace event) {
      if (!this.isEnabled()) return;
      this.render(event);
   }

   public void offer(int chunkX, int chunkZ) {
      ChunkPos pos = new ChunkPos(chunkX, chunkZ);
      if (this.queued.add(pos)) {
         this.incoming.offer(new Pending(chunkX, chunkZ, 0));
      }
   }

   public void clear() {
      this.confirmed.clear();
      this.provisional.clear();
      this.processed.clear();
      this.buddingCache.clear();
      this.renderCells = List.of();
      this.renderDirty = true;
      this.renderedRadius = -1;
      this.incoming.clear();
      this.queued.clear();
      this.world = null;
      this.sweepTicks = 0;
   }

   private void tick(ClientWorld current, ChunkPos playerPos, int radius) {
      if (this.world != current) {
         this.clear();
         this.world = current;
      }

      if (++this.sweepTicks % 20 == 1) {
         int max = Math.min(32, radius + Math.max(1, Math.round(this.scanExtra.getValue())));
         for (int dx = -max; dx <= max; dx++) {
            for (int dz = -max; dz <= max; dz++) {
               if (Math.max(Math.abs(dx), Math.abs(dz)) <= radius) {
                  continue;
               }
               ChunkPos pos = new ChunkPos(playerPos.x + dx, playerPos.z + dz);
               if (!this.processed.contains(pos) && this.queued.add(pos)) {
                  this.incoming.offer(new Pending(pos.x, pos.z, 0));
               }
            }
         }
         this.expireUnloaded();
      }

      for (int i = 0; i < PER_TICK; i++) {
         Pending pending = this.incoming.poll();
         if (pending == null) {
            break;
         }
         ChunkPos pos = new ChunkPos(pending.x, pending.z);
         if (distance(pos, playerPos) <= radius) {
            this.queued.remove(pos);
            continue;
         }
         WorldChunk chunk = this.loaded(pos);
         if (chunk == null) {
            if (pending.attempts + 1 < RETRIES) {
               this.incoming.offer(new Pending(pos.x, pos.z, pending.attempts + 1));
            } else {
               this.queued.remove(pos);
            }
         } else {
            this.queued.remove(pos);
            this.analyze(chunk, playerPos, radius);
         }
      }
   }

   private WorldChunk loaded(ChunkPos pos) {
      if (this.world == null) {
         return null;
      }
      return this.world.getChunkManager().getChunk(pos.x, pos.z, ChunkStatus.FULL, false)
         instanceof WorldChunk chunk ? chunk : null;
   }

   private void expireUnloaded() {
      this.processed.removeIf(pos -> this.loaded(pos) == null);
      if (this.confirmed.removeIf(pos -> this.loaded(pos) == null)) {
         this.renderDirty = true;
      }
      if (this.provisional.removeIf(pos -> this.loaded(pos) == null)) {
         this.renderDirty = true;
      }
      this.buddingCache.keySet().removeIf(pos -> this.loaded(pos) == null);
   }

   private void analyze(WorldChunk chunk, ChunkPos playerPos, int radius) {
      ChunkPos pos = chunk.getPos();
      if (distance(pos, playerPos) <= radius || !this.processed.add(pos)) {
         return;
      }

      if (this.hasBudding(chunk)) {
         boolean announced = this.confirmed.stream().anyMatch(other -> distance(other, pos) <= radius * 2);
         this.provisional.removeIf(other -> distance(other, pos) <= 1);
         if (this.confirmed.add(pos) && this.confirmed.size() > MAX_RESULTS) {
            this.confirmed.remove(this.confirmed.iterator().next());
         }
         this.renderDirty = true;
         if (!announced) {
            this.notifyPlayerChunk(pos.x * 16 + 8, pos.z * 16 + 8);
         }
      } else if (!this.nearBudding(pos)) {
         ChunkSection[] sections = chunk.getSectionArray();
         int bottomSection = Math.floorDiv(this.world.getBottomY(), 16);
         int threshold = Math.max(this.world.getBottomY(), MIN_Y);
         for (int index = 0; index < sections.length; index++) {
            int baseY = (bottomSection + index) * 16;
            ChunkSection section = sections[index];
            if (baseY + 15 >= threshold && section != null
               && section.hasAny(state -> state.getBlock() == Blocks.AMETHYST_BLOCK)
               && this.countAmethyst(chunk, index) >= AMETHYST_THRESHOLD) {
               this.provisional.add(pos);
               if (this.provisional.size() > MAX_RESULTS) {
                  this.provisional.remove(this.provisional.iterator().next());
               }
               this.renderDirty = true;
               return;
            }
         }
      }
   }

   private boolean hasBudding(WorldChunk chunk) {
      ChunkPos pos = chunk.getPos();
      Boolean cached = this.buddingCache.get(pos);
      if (cached != null) {
         return cached;
      }

      ChunkSection[] sections = chunk.getSectionArray();
      int bottomSection = Math.floorDiv(this.world.getBottomY(), 16);
      int threshold = Math.max(this.world.getBottomY(), MIN_Y);
      int topY = this.world.getTopYInclusive();
      for (int index = 0; index < sections.length; index++) {
         ChunkSection section = sections[index];
         int baseY = (bottomSection + index) * 16;
         if (section == null || baseY > topY || baseY + 15 < threshold) {
            continue;
         }
         if (!section.hasAny(state -> state.getBlock() == Blocks.BUDDING_AMETHYST)) {
            continue;
         }
         int startY = Math.max(0, threshold - baseY);
         for (int y = startY; y < 16 && baseY + y <= topY; y++) {
            for (int x = 0; x < 16; x++) {
               for (int z = 0; z < 16; z++) {
                  if (section.getBlockState(x, y, z).getBlock() == Blocks.BUDDING_AMETHYST) {
                     this.buddingCache.put(pos, true);
                     return true;
                  }
               }
            }
         }
      }

      this.buddingCache.put(pos, false);
      return false;
   }

   private int countAmethyst(WorldChunk chunk, int sectionIndex) {
      ChunkSection section = chunk.getSectionArray()[sectionIndex];
      if (section == null) {
         return 0;
      }
      int count = 0;
      for (int y = 0; y < 16; y++) {
         for (int x = 0; x < 16; x++) {
            for (int z = 0; z < 16; z++) {
               if (section.getBlockState(x, y, z).getBlock() == Blocks.AMETHYST_BLOCK) {
                  count++;
               }
            }
         }
      }
      return count;
   }

   private boolean nearBudding(ChunkPos pos) {
      for (int dx = -1; dx <= 1; dx++) {
         for (int dz = -1; dz <= 1; dz++) {
            if (dx == 0 && dz == 0) {
               continue;
            }
            ChunkPos other = new ChunkPos(pos.x + dx, pos.z + dz);
            if (this.confirmed.contains(other)) {
               return true;
            }
            WorldChunk chunk = this.loaded(other);
            if (chunk != null && this.hasBudding(chunk)) {
               return true;
            }
         }
      }
      return false;
   }

   private void notifyPlayerChunk(int blockX, int blockZ) {
      if (this.chatAlerts.getValue()) {
         ChatUtil.addChatMessage("\u00a7d[Amethyst] \u00a7fBudding chunk \u00a7d[" + blockX + ", " + blockZ + "]");
      }
      if (this.toastAlerts.getValue()) {
         Notifications.info("Amethyst chunk " + blockX + ", " + blockZ);
      }
   }

   private void render(EventTrace event) {
      if (!this.showBoxes.getValue() || event == null || this.confirmed.isEmpty()) {
         return;
      }
      int radius = Math.max(1, Math.round(this.renderRadius.getValue()));
      if (this.renderDirty || this.renderedRadius != radius) {
         this.rebuildRenderCells(radius);
      }
      List<Cell> cells = this.renderCells;
      if (cells.isEmpty()) {
         return;
      }

      double seconds = System.nanoTime() * 1.0E-9 * Math.max(0.1F, this.animationSpeed.getValue());
      double pulse = this.animate.getValue() ? 0.5 + 0.5 * Math.sin(seconds * 2.8) : 0.5;
      double half = Math.min(16.0, Math.max(1.0F, this.boxSize.getValue())) * 0.5;
      int fillAlpha = (int)(38.0 + 22.0 * pulse);
      int lineAlpha = (int)(170.0 + 60.0 * pulse);
      List<AmethystFlagRenderer.Box> boxes = new ArrayList<>(cells.size() * 2);

      for (Cell cell : cells) {
         double centerX = cell.x * 16 + 8;
         double centerZ = cell.z * 16 + 8;
         boxes.add(new AmethystFlagRenderer.Box(
            centerX - half, RENDER_Y, centerZ - half,
            centerX + half, RENDER_Y + 2, centerZ + half,
            cell.red, cell.green, 0, fillAlpha, lineAlpha));

         double phase = this.animate.getValue() ? animatePhase(seconds, cell.x, cell.z) : 0.5;
         double inset = 0.3 + phase * 0.65;
         boxes.add(new AmethystFlagRenderer.Box(
            centerX - half + inset, RENDER_Y + 0.04, centerZ - half + inset,
            centerX + half - inset, RENDER_Y + 0.08, centerZ + half - inset,
            cell.red, cell.green, 80, 0, (int)(80.0 + 70.0 * pulse)));
      }

      this.renderer.render(event, boxes);
   }

   private void rebuildRenderCells(int radius) {
      this.renderDirty = false;
      this.renderedRadius = radius;
      List<Cell> cells = new ArrayList<>();
      List<ChunkPos> confirmedList = new ArrayList<>(this.confirmed);
      boolean[] visited = new boolean[confirmedList.size()];
      List<ChunkPos> provisionalList = new ArrayList<>(this.provisional);

      for (int index = 0; index < confirmedList.size(); index++) {
         if (visited[index]) {
            continue;
         }
         List<ChunkPos> group = new ArrayList<>();
         ArrayDeque<Integer> stack = new ArrayDeque<>();
         stack.push(index);
         visited[index] = true;
         while (!stack.isEmpty()) {
            ChunkPos pos = confirmedList.get(stack.pop());
            group.add(pos);
            for (int other = 0; other < confirmedList.size(); other++) {
               if (!visited[other] && distance(pos, confirmedList.get(other)) <= radius * 2) {
                  visited[other] = true;
                  stack.push(other);
               }
            }
         }
         this.collectGroup(cells, group, provisionalList, radius);
      }

      this.renderCells = cells;
   }

   private void collectGroup(List<Cell> out, List<ChunkPos> group,
                             List<ChunkPos> provisionalList, int radius) {
      int minX = group.stream().mapToInt(pos -> pos.x).min().orElse(0) - radius;
      int maxX = group.stream().mapToInt(pos -> pos.x).max().orElse(0) + radius;
      int minZ = group.stream().mapToInt(pos -> pos.z).min().orElse(0) - radius;
      int maxZ = group.stream().mapToInt(pos -> pos.z).max().orElse(0) + radius;

      int bestCoverage = 1;
      if (group.size() > 1) {
         for (int x = minX; x <= maxX; x++) {
            for (int z = minZ; z <= maxZ; z++) {
               bestCoverage = Math.max(bestCoverage, coverage(group, x, z, radius));
            }
         }
      }

      int count = 0;
      for (int x = minX; x <= maxX && count < 4096; x++) {
         for (int z = minZ; z <= maxZ && count < 4096; z++) {
            if (coverage(group, x, z, radius) != bestCoverage) {
               continue;
            }
            int provisionalCoverage = coverage(provisionalList, x, z, radius);
            double factor = Math.pow(0.6, provisionalCoverage);
            int red = (int)(255.0 * factor);
            int green = (int)(220.0 * factor);
            out.add(new Cell(x, z, red, green));
            count++;
         }
      }
   }

   private static double animatePhase(double seconds, int x, int z) {
      return 0.5 + 0.5 * Math.sin(seconds * 2.0 + x * 0.28 + z * 0.28);
   }

   private static int coverage(List<ChunkPos> chunks, int x, int z, int radius) {
      int count = 0;
      for (ChunkPos pos : chunks) {
         if (Math.abs(x - pos.x) <= radius && Math.abs(z - pos.z) <= radius) {
            count++;
         }
      }
      return count;
   }

   private static int distance(ChunkPos a, ChunkPos b) {
      return Math.max(Math.abs(a.x - b.x), Math.abs(a.z - b.z));
   }
}
