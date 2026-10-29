package dev.clutch.module.impl.donut;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventBlockUpdate;
import dev.clutch.event.impl.EventChunkData;
import dev.clutch.event.impl.EventChunkUnload;
import dev.clutch.event.impl.EventSync;
import dev.clutch.event.impl.EventTick;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.utils.render.Render3DUtils;

/**
 * Netherite / ancient debris ESP using the chest-visualiser discovery method.
 *
 * <p>Every loaded chunk is scanned off-thread by walking its section palette and reading the real
 * block states only from sections whose palette mentions ancient debris. Results are indexed by
 * chunk, so block updates patch the index synchronously and a chunk unload simply drops its entry.
 * A chunk only needs a full re-read when it arrives (or on the low-frequency safety rescan), not
 * every frame.</p>
 *
 * <p>Anti-xray note: some servers disguise the states but leave the section palette intact. When a
 * section's palette contains ancient debris but no readable debris state does, the whole 16x16x16
 * section is reported as a leak box instead of losing the find entirely.</p>
 *
 * <p>Drawing uses the shared {@link Render3DUtils} frame, so the whole module is a single batched
 * pass at the end of world rendering. Boxes and optional tracers are neon green.</p>
 */
@ModuleAnnotation(name = "Netherite Finder", category = Category.PLAYER,
   desc = "Neon green ancient debris ESP with optional tracers")
@Environment(EnvType.CLIENT)
public class NetheriteFinder extends Module {
   private static final int NEON_GREEN = 0x39FF14;
   private static final int RESCAN_TICKS = 40;
   private static final float OUTLINE_WIDTH = 1.5F;
   private static final double REBUILD_DISTANCE_SQ = 4.0;

   public static NetheriteFinder INSTANCE;

   public final SliderSetting opacity = new SliderSetting(this, "Fill Opacity", 170.0F, 0.0F, 255.0F, 1.0F);
   public final ModeSetting shape = new ModeSetting(this, "Shape", "Both", "Fill", "Outline");
   public final BooleanSetting tracers = new BooleanSetting(this, "Tracers", false);
   public final SliderSetting tracerWidth = new SliderSetting(this, "Tracer Width", 1.5F, 0.5F, 4.0F, 0.1F)
      .setVisible(this.tracers::getValue);
   public final BooleanSetting paletteLeak = new BooleanSetting(this, "Palette Leak", true)
      .onAction(this::rescan);
   public final SliderSetting maxShown = new SliderSetting(this, "Max Shown", 300.0F, 1.0F, 2000.0F, 1.0F);

   private final ConcurrentHashMap<Long, ChunkHits> found = new ConcurrentHashMap<>();
   private final Set<Long> queued = ConcurrentHashMap.newKeySet();
   private final AtomicInteger revision = new AtomicInteger();
   private volatile ExecutorService worker;
   private volatile List<Hit> snapshot = List.of();
   private volatile int snapshotRevision = -1;
   private volatile int snapshotCap = -1;
   private volatile double snapshotX;
   private volatile double snapshotY;
   private volatile double snapshotZ;
   private Object lastWorld;
   private int timer;

   public NetheriteFinder() {
      super();
      INSTANCE = this;
   }

   @Override
   protected void onEnable() {
      this.clearState();
      this.lastWorld = EventItemUse.world;
      this.timer = 0;
      ExecutorService current = this.worker;
      if (current == null || current.isShutdown()) {
         this.worker = Executors.newSingleThreadExecutor(task -> {
            Thread thread = new Thread(task, "clutch-netherite-finder");
            thread.setDaemon(true);
            thread.setPriority(Thread.MIN_PRIORITY);
            return thread;
         });
      }
      this.rescan();
      super.onEnable();
   }

   @Override
   protected void onDisable() {
      ExecutorService current = this.worker;
      this.worker = null;
      if (current != null) current.shutdownNow();
      this.clearState();
      this.lastWorld = null;
      super.onDisable();
   }

   private void clearState() {
      this.found.clear();
      this.queued.clear();
      this.snapshot = List.of();
      this.snapshotRevision = -1;
      this.snapshotCap = -1;
      this.revision.incrementAndGet();
   }

   /** A new ClientWorld is being constructed: the old dimension's hits are meaningless. */
   @EventTarget
   public void onSync(EventSync event) {
      this.clearState();
      this.lastWorld = null;
   }

   @EventTarget
   public void onTick(EventTick event) {
      if (EventItemUse.world == null || EventItemUse.player == null) return;
      if (this.lastWorld != EventItemUse.world) {
         this.lastWorld = EventItemUse.world;
         this.clearState();
         this.rescan();
         return;
      }
      if (++this.timer < RESCAN_TICKS) return;
      this.timer = 0;
      this.rescan();
   }

   @EventTarget
   public void onChunkData(EventChunkData event) {
      WorldChunk chunk = event.getChunk();
      if (chunk != null) this.scanAsync(chunk);
   }

   @EventTarget
   public void onChunkUnload(EventChunkUnload event) {
      if (event.getPos() != null && this.found.remove(event.getPos().toLong()) != null) {
         this.revision.incrementAndGet();
      }
   }

   /** Patch the per-chunk index immediately instead of waiting for the next full scan. */
   @EventTarget
   public void onBlockUpdate(EventBlockUpdate event) {
      BlockPos pos = event.getPos();
      if (pos == null) return;
      BlockState oldState = event.getOldState();
      BlockState newState = event.getNewState();
      boolean was = oldState != null && oldState.isOf(Blocks.ANCIENT_DEBRIS);
      boolean now = newState != null && newState.isOf(Blocks.ANCIENT_DEBRIS);
      if (!was && !now) return;

      long key = ChunkPos.toLong(pos.getX() >> 4, pos.getZ() >> 4);
      if (now) {
         this.found.computeIfAbsent(key, ignored ->
            new ChunkHits(ConcurrentHashMap.newKeySet(), List.of())).exact.add(pos.toImmutable());
      } else {
         ChunkHits hits = this.found.get(key);
         if (hits != null) {
            hits.exact.remove(pos);
            if (hits.exact.isEmpty() && hits.leaks.isEmpty()) this.found.remove(key, hits);
         }
      }
      this.revision.incrementAndGet();
   }

   private void rescan() {
      if (!this.isEnabled() || EventItemUse.world == null || EventItemUse.player == null) return;
      int distance = EventItemUse.options == null ? 8 : EventItemUse.options.getClampedViewDistance();
      ChunkPos center = EventItemUse.player.getChunkPos();
      for (int dx = -distance; dx <= distance; dx++) {
         for (int dz = -distance; dz <= distance; dz++) {
            WorldChunk chunk = EventItemUse.world.getChunkManager()
               .getWorldChunk(center.x + dx, center.z + dz, false);
            if (chunk != null) this.scanAsync(chunk);
         }
      }
   }

   private void scanAsync(WorldChunk chunk) {
      ExecutorService current = this.worker;
      if (current == null || current.isShutdown() || chunk == null) return;
      long key = chunk.getPos().toLong();
      if (!this.queued.add(key)) return;
      boolean leakEnabled = this.paletteLeak.getValue();
      try {
         current.execute(() -> {
            try {
               if (this.isEnabled()) this.scan(chunk, leakEnabled);
            } catch (Throwable ignored) {
            } finally {
               this.queued.remove(key);
               this.revision.incrementAndGet();
            }
         });
      } catch (RuntimeException ignored) {
         this.queued.remove(key);
      }
   }

   private void scan(WorldChunk chunk, boolean leakEnabled) {
      Set<BlockPos> exact = ConcurrentHashMap.newKeySet();
      List<SectionBox> leaks = new ArrayList<>();
      ChunkSection[] sections = chunk.getSectionArray();
      int bottom = chunk.getBottomSectionCoord();
      int startX = chunk.getPos().getStartX();
      int startZ = chunk.getPos().getStartZ();

      for (int index = 0; index < sections.length; index++) {
         ChunkSection section = sections[index];
         if (section == null || section.isEmpty()) continue;
         // Palette first: this is cheap and also catches anti-xray sections whose real states
         // have been disguised.
         if (!section.hasAny(state -> state.isOf(Blocks.ANCIENT_DEBRIS))) continue;

         int baseY = (bottom + index) << 4;
         int before = exact.size();
         for (int y = 0; y < 16; y++) {
            for (int z = 0; z < 16; z++) {
               for (int x = 0; x < 16; x++) {
                  if (section.getBlockState(x, y, z).isOf(Blocks.ANCIENT_DEBRIS)) {
                     exact.add(new BlockPos(startX + x, baseY + y, startZ + z));
                  }
               }
            }
         }

         if (leakEnabled && exact.size() == before) {
            leaks.add(new SectionBox(startX, baseY, startZ));
         }
      }

      long key = chunk.getPos().toLong();
      if (exact.isEmpty() && leaks.isEmpty()) {
         this.found.remove(key);
      } else {
         this.found.put(key, new ChunkHits(exact, List.copyOf(leaks)));
      }
   }

   private void rebuildSnapshot(int cap, double px, double py, double pz) {
      ArrayList<Hit> hits = new ArrayList<>();
      for (ChunkHits chunk : this.found.values()) {
         for (BlockPos pos : chunk.exact) {
            if (!EventItemUse.world.getChunkManager().isChunkLoaded(pos.getX() >> 4, pos.getZ() >> 4)) continue;
            hits.add(new Hit(pos.getX(), pos.getY(), pos.getZ(),
               pos.getX() + 1.0, pos.getY() + 1.0, pos.getZ() + 1.0, true));
         }
         for (SectionBox leak : chunk.leaks) {
            if (!EventItemUse.world.getChunkManager().isChunkLoaded(leak.x >> 4, leak.z >> 4)) continue;
            hits.add(new Hit(leak.x, leak.y, leak.z,
               leak.x + 16.0, leak.y + 16.0, leak.z + 16.0, false));
         }
      }
      hits.sort(Comparator.<Hit>comparingInt(hit -> hit.exact ? 0 : 1)
         .thenComparingDouble(hit -> hit.distanceSq(px, py, pz)));
      if (hits.size() > cap) hits = new ArrayList<>(hits.subList(0, cap));

      this.snapshot = List.copyOf(hits);
      this.snapshotRevision = this.revision.get();
      this.snapshotCap = cap;
      this.snapshotX = px;
      this.snapshotY = py;
      this.snapshotZ = pz;
   }

   /** Backwards-compatible entry point for callers without a crosshair origin. */
   public void render(MatrixStack matrices, Vec3d camera) {
      this.render(matrices, camera, Vec3d.ZERO);
   }

   public void render(MatrixStack matrices, Vec3d camera, Vec3d tracerOrigin) {
      if (EventItemUse.world == null || EventItemUse.player == null || camera == null) return;

      int cap = Math.max(1, Math.round(this.maxShown.getValue()));
      double px = EventItemUse.player.getX();
      double py = EventItemUse.player.getY();
      double pz = EventItemUse.player.getZ();
      double movedX = px - this.snapshotX;
      double movedY = py - this.snapshotY;
      double movedZ = pz - this.snapshotZ;
      boolean moved = movedX * movedX + movedY * movedY + movedZ * movedZ > REBUILD_DISTANCE_SQ;
      if (this.snapshotRevision != this.revision.get() || this.snapshotCap != cap || moved) {
         this.rebuildSnapshot(cap, px, py, pz);
      }

      List<Hit> hits = this.snapshot;
      if (hits.isEmpty()) return;

      int alpha = Math.max(0, Math.min(255, Math.round(this.opacity.getValue())));
      int fillArgb = (alpha << 24) | NEON_GREEN;
      int leakFillArgb = ((alpha / 6) << 24) | NEON_GREEN;
      int lineArgb = 0xFF000000 | NEON_GREEN;
      int tracerArgb = 0xFF000000 | NEON_GREEN;
      String shapeValue = this.shape.getValue();
      boolean drawFill = !"Outline".equalsIgnoreCase(shapeValue);
      boolean drawOutline = !"Fill".equalsIgnoreCase(shapeValue);
      boolean drawTracers = this.tracers.getValue();
      float tracerWidth = Math.max(0.5F, this.tracerWidth.getValue());
      Vec3d origin = tracerOrigin == null ? Vec3d.ZERO : tracerOrigin;

      Render3DUtils renderer = Render3DUtils.getFrame();
      boolean localRenderer = renderer == null;
      if (localRenderer) renderer = new Render3DUtils(matrices);

      for (Hit hit : hits) {
         int centerX = (int) Math.floor((hit.x1 + hit.x2) * 0.5);
         int centerZ = (int) Math.floor((hit.z1 + hit.z2) * 0.5);
         if (!EventItemUse.world.getChunkManager().isChunkLoaded(centerX >> 4, centerZ >> 4)) continue;

         double x1 = hit.x1 - camera.x;
         double y1 = hit.y1 - camera.y;
         double z1 = hit.z1 - camera.z;
         double x2 = hit.x2 - camera.x;
         double y2 = hit.y2 - camera.y;
         double z2 = hit.z2 - camera.z;

         if (drawFill && alpha > 0) {
            renderer.renderStorageFilledBox(x1, y1, z1, x2, y2, z2,
               hit.exact ? fillArgb : leakFillArgb, 0);
         }
         if (drawOutline) {
            drawOutline(renderer, lineArgb, x1, y1, z1, x2, y2, z2);
         }
         if (drawTracers) {
            renderer.renderStorageLine(tracerArgb,
               origin.x, origin.y, origin.z,
               (x1 + x2) * 0.5, (y1 + y2) * 0.5, (z1 + z2) * 0.5,
               tracerWidth);
         }
      }

      if (localRenderer) renderer.flush();
   }

   private static void drawOutline(Render3DUtils renderer, int argb,
                                   double x1, double y1, double z1,
                                   double x2, double y2, double z2) {
      // bottom ring
      renderer.renderStorageLine(argb, x1, y1, z1, x2, y1, z1, OUTLINE_WIDTH);
      renderer.renderStorageLine(argb, x2, y1, z1, x2, y1, z2, OUTLINE_WIDTH);
      renderer.renderStorageLine(argb, x2, y1, z2, x1, y1, z2, OUTLINE_WIDTH);
      renderer.renderStorageLine(argb, x1, y1, z2, x1, y1, z1, OUTLINE_WIDTH);
      // top ring
      renderer.renderStorageLine(argb, x1, y2, z1, x2, y2, z1, OUTLINE_WIDTH);
      renderer.renderStorageLine(argb, x2, y2, z1, x2, y2, z2, OUTLINE_WIDTH);
      renderer.renderStorageLine(argb, x2, y2, z2, x1, y2, z2, OUTLINE_WIDTH);
      renderer.renderStorageLine(argb, x1, y2, z2, x1, y2, z1, OUTLINE_WIDTH);
      // verticals
      renderer.renderStorageLine(argb, x1, y1, z1, x1, y2, z1, OUTLINE_WIDTH);
      renderer.renderStorageLine(argb, x2, y1, z1, x2, y2, z1, OUTLINE_WIDTH);
      renderer.renderStorageLine(argb, x2, y1, z2, x2, y2, z2, OUTLINE_WIDTH);
      renderer.renderStorageLine(argb, x1, y1, z2, x1, y2, z2, OUTLINE_WIDTH);
   }

   private static final class ChunkHits {
      final Set<BlockPos> exact;
      final List<SectionBox> leaks;

      ChunkHits(Set<BlockPos> exact, List<SectionBox> leaks) {
         this.exact = exact;
         this.leaks = leaks;
      }
   }

   private static final class SectionBox {
      final int x;
      final int y;
      final int z;

      SectionBox(int x, int y, int z) {
         this.x = x;
         this.y = y;
         this.z = z;
      }
   }

   private static final class Hit {
      final double x1;
      final double y1;
      final double z1;
      final double x2;
      final double y2;
      final double z2;
      final boolean exact;

      Hit(double x1, double y1, double z1, double x2, double y2, double z2, boolean exact) {
         this.x1 = x1;
         this.y1 = y1;
         this.z1 = z1;
         this.x2 = x2;
         this.y2 = y2;
         this.z2 = z2;
         this.exact = exact;
      }

      double distanceSq(double px, double py, double pz) {
         double dx = (this.x1 + this.x2) * 0.5 - px;
         double dy = (this.y1 + this.y2) * 0.5 - py;
         double dz = (this.z1 + this.z2) * 0.5 - pz;
         return dx * dx + dy * dy + dz * dz;
      }
   }
}
