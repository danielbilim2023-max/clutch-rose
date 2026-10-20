package dev.clutch.module.impl.donut;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Blocks;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.item.Items;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventTick;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.utils.render.Render3DUtils;

/**
 * Finds ancient debris, including pieces hidden behind anti-xray.
 *
 * <p>The trick is the section palette: anti-xray replaces block states but cannot remove
 * the block type from a section's palette. So a section whose palette says
 * "ancient debris" but whose states contain none is reported as a whole-section box —
 * the debris is in there, just disguised. Sections with real debris get an exact box per
 * block.</p>
 *
 * <p>Rescans on a worker every 20 ticks; drawing is one batched frame at END_MAIN, so the
 * client cost per frame is only the boxes that survived the cap.</p>
 */
@ModuleAnnotation(name = "Netherite Finder", category = Category.PLAYER, desc = "Finds ancient debris even with anti-xray")
@Environment(EnvType.CLIENT)
public class NetheriteFinder extends Module {
   private static final int RESCAN_TICKS = 20;
   private static final int FILL_RGB = 0xC05AFF;
   private static final int LINE_RGB = 0xC05AFF;
   private static final float LINE_WIDTH = 1.5F;

   public static NetheriteFinder INSTANCE;

   public final SliderSetting maxShown = new SliderSetting(this, "Max Shown", 100.0F, 1.0F, 1000.0F, 1.0F);
   public final BooleanSetting tracers = new BooleanSetting(this, "Tracers", false);

   private volatile List<BoundingBox> hits = List.of();
   private final AtomicBoolean scanning = new AtomicBoolean();
   private volatile ExecutorService worker;
   private int timer;

   public NetheriteFinder() {
      super();
      INSTANCE = this;
   }

   @Override
   protected void onEnable() {
      this.hits = List.of();
      this.timer = 0;
      this.scanning.set(false);
      ExecutorService current = this.worker;
      if (current == null || current.isShutdown()) {
         this.worker = Executors.newSingleThreadExecutor(task -> {
            Thread thread = new Thread(task, "clutch-netherite-finder");
            thread.setDaemon(true);
            thread.setPriority(Thread.MIN_PRIORITY);
            return thread;
         });
      }
      super.onEnable();
   }

   @Override
   protected void onDisable() {
      ExecutorService current = this.worker;
      this.worker = null;
      if (current != null) {
         current.shutdownNow();
      }
      this.hits = List.of();
      this.scanning.set(false);
      super.onDisable();
   }

   @EventTarget
   public void onTick(EventTick event) {
      if (EventItemUse.world == null || EventItemUse.player == null) return;
      if (++this.timer < RESCAN_TICKS) return;
      this.timer = 0;

      ExecutorService active = this.worker;
      if (active == null || active.isShutdown() || !this.scanning.compareAndSet(false, true)) return;

      double px = EventItemUse.player.getX();
      double py = EventItemUse.player.getY();
      double pz = EventItemUse.player.getZ();
      int cap = Math.round(this.maxShown.getValue());
      List<WorldChunk> loaded = this.loadedChunks();
      active.submit(() -> {
         try {
            List<BoundingBox> found = scan(loaded, cap, px, py, pz);
            if (this.isEnabled() && this.worker == active) {
               this.hits = found;
            }
         } catch (Throwable ignored) {
         } finally {
            this.scanning.set(false);
         }
      });
   }

   private List<WorldChunk> loadedChunks() {
      List<WorldChunk> chunks = new ArrayList<>();
      if (EventItemUse.world == null || EventItemUse.player == null) return chunks;
      int distance = EventItemUse.options.getClampedViewDistance();
      ChunkPos center = EventItemUse.player.getChunkPos();
      for (int dx = -distance; dx <= distance; dx++) {
         for (int dz = -distance; dz <= distance; dz++) {
            WorldChunk chunk = EventItemUse.world.getChunkManager().getWorldChunk(center.x + dx, center.z + dz, false);
            if (chunk != null) {
               chunks.add(chunk);
            }
         }
      }
      return chunks;
   }

   private static List<BoundingBox> scan(List<WorldChunk> loaded, int cap, double playerX, double playerY, double playerZ) {
      List<BoundingBox> found = new ArrayList<>();
      for (WorldChunk chunk : loaded) {
         ChunkSection[] sections = chunk.getSectionArray();
         int bottomSection = chunk.getBottomSectionCoord();
         ChunkPos chunkPos = chunk.getPos();
         for (int sectionIndex = 0; sectionIndex < sections.length; sectionIndex++) {
            ChunkSection section = sections[sectionIndex];
            // Palette leak: the section claims debris even if the states are disguised.
            if (section == null || !section.hasAny(state -> state.isOf(Blocks.ANCIENT_DEBRIS))) continue;

            int sectionY = (bottomSection + sectionIndex) << 4;
            int before = found.size();
            for (int y = 0; y < 16; y++) {
               for (int z = 0; z < 16; z++) {
                  for (int x = 0; x < 16; x++) {
                     if (section.getBlockState(x, y, z).isOf(Blocks.ANCIENT_DEBRIS)) {
                        int worldX = chunkPos.getStartX() + x;
                        int worldY = sectionY + y;
                        int worldZ = chunkPos.getStartZ() + z;
                        found.add(new BoundingBox(worldX, worldY, worldZ, worldX + 1.0, worldY + 1.0, worldZ + 1.0, true));
                     }
                  }
               }
            }

            if (found.size() == before) {
               int startX = chunkPos.getStartX();
               int startZ = chunkPos.getStartZ();
               found.add(new BoundingBox(startX, sectionY, startZ, startX + 16.0, sectionY + 16.0, startZ + 16.0, false));
            }
         }
      }

      found.sort(Comparator
         .<BoundingBox>comparingInt(hit -> hit.exact ? 0 : 1)
         .thenComparingDouble(hit -> {
            double dx = (hit.x1 + hit.x2) * 0.5 - playerX;
            double dy = (hit.y1 + hit.y2) * 0.5 - playerY;
            double dz = (hit.z1 + hit.z2) * 0.5 - playerZ;
            return dx * dx + dy * dy + dz * dz;
         }));

      if (found.size() > cap) {
         found = new ArrayList<>(found.subList(0, cap));
      }
      return List.copyOf(found);
   }

   public void render(MatrixStack matrices, Vec3d camera) {
      if (EventItemUse.world == null) return;
      List<BoundingBox> snapshot = this.hits;
      boolean anyEntity = false;

      Render3DUtils renderer = Render3DUtils.getFrame();
      boolean localRenderer = renderer == null;
      if (localRenderer) renderer = new Render3DUtils(matrices);

      long phase = System.currentTimeMillis() % 2000L;
      double wave = phase < 1000L ? phase / 1000.0 : (2000L - phase) / 1000.0;
      int fillAlpha = (int) (255.0 - 155.0 * wave);
      int fillArgb = (fillAlpha << 24) | FILL_RGB;
      int lineArgb = 0xFF000000 | LINE_RGB;

      Vec3d tracerStart = null;
      if (!snapshot.isEmpty()) {
         tracerStart = new Vec3d(0.0, 0.0, 0.0);
      }

      for (BoundingBox hit : snapshot) {
         double x1 = hit.x1 - camera.x;
         double y1 = hit.y1 - camera.y;
         double z1 = hit.z1 - camera.z;
         double x2 = hit.x2 - camera.x;
         double y2 = hit.y2 - camera.y;
         double z2 = hit.z2 - camera.z;

         if (hit.exact) {
            renderer.renderStorageFilledBox(x1, y1, z1, x2, y2, z2, fillArgb, 0);
         }
         outline(renderer, lineArgb, x1, y1, z1, x2, y2, z2);
         if (hit.exact || this.tracers.getValue()) {
            renderer.renderStorageLine(lineArgb,
               tracerStart.x - camera.x, tracerStart.y - camera.y, tracerStart.z - camera.z,
               (x1 + x2) * 0.5, (y1 + y2) * 0.5, (z1 + z2) * 0.5, LINE_WIDTH);
         }
      }

      // Loose debris on the ground.
      for (Entity entity : EventItemUse.world.getEntities()) {
         if (!(entity instanceof ItemEntity item) || !item.getStack().isOf(Items.ANCIENT_DEBRIS)) continue;
         Box box = item.getBoundingBox();
         double x1 = box.minX - camera.x;
         double y1 = box.minY - camera.y;
         double z1 = box.minZ - camera.z;
         double x2 = box.maxX - camera.x;
         double y2 = box.maxY - camera.y;
         double z2 = box.maxZ - camera.z;
         renderer.renderStorageFilledBox(x1, y1, z1, x2, y2, z2, fillArgb, 0);
         outline(renderer, lineArgb, x1, y1, z1, x2, y2, z2);
         renderer.renderStorageLine(lineArgb,
            tracerStart.x - camera.x, tracerStart.y - camera.y, tracerStart.z - camera.z,
            (x1 + x2) * 0.5, (y1 + y2) * 0.5, (z1 + z2) * 0.5, LINE_WIDTH);
         anyEntity = true;
      }

      if (localRenderer && (!snapshot.isEmpty() || anyEntity)) {
         renderer.flush();
      }
   }

   private static void outline(Render3DUtils renderer, int argb,
                               double x1, double y1, double z1, double x2, double y2, double z2) {
      // bottom ring
      renderer.renderStorageLine(argb, x1, y1, z1, x2, y1, z1, LINE_WIDTH);
      renderer.renderStorageLine(argb, x2, y1, z1, x2, y1, z2, LINE_WIDTH);
      renderer.renderStorageLine(argb, x2, y1, z2, x1, y1, z2, LINE_WIDTH);
      renderer.renderStorageLine(argb, x1, y1, z2, x1, y1, z1, LINE_WIDTH);
      // top ring
      renderer.renderStorageLine(argb, x1, y2, z1, x2, y2, z1, LINE_WIDTH);
      renderer.renderStorageLine(argb, x2, y2, z1, x2, y2, z2, LINE_WIDTH);
      renderer.renderStorageLine(argb, x2, y2, z2, x1, y2, z2, LINE_WIDTH);
      renderer.renderStorageLine(argb, x1, y2, z2, x1, y2, z1, LINE_WIDTH);
      // verticals
      renderer.renderStorageLine(argb, x1, y1, z1, x1, y2, z1, LINE_WIDTH);
      renderer.renderStorageLine(argb, x2, y1, z1, x2, y2, z1, LINE_WIDTH);
      renderer.renderStorageLine(argb, x2, y1, z2, x2, y2, z2, LINE_WIDTH);
      renderer.renderStorageLine(argb, x1, y1, z2, x1, y2, z2, LINE_WIDTH);
   }

   private static final class BoundingBox {
      final double x1;
      final double y1;
      final double z1;
      final double x2;
      final double y2;
      final double z2;
      final boolean exact;

      BoundingBox(double x1, double y1, double z1, double x2, double y2, double z2, boolean exact) {
         this.x1 = x1;
         this.y1 = y1;
         this.z1 = z1;
         this.x2 = x2;
         this.y2 = y2;
         this.z2 = z2;
         this.exact = exact;
      }
   }
}
