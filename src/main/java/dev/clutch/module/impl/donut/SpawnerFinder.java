package dev.clutch.module.impl.donut;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Blocks;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.toast.SystemToast;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.ChunkStatus;
import net.minecraft.world.chunk.WorldChunk;
import org.joml.Matrix4f;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventBlockUpdate;
import dev.clutch.event.impl.EventChunkData;
import dev.clutch.event.impl.EventChunkUnload;
import dev.clutch.event.impl.EventTick;
import dev.clutch.event.impl.EventTrace;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.BooleanSetting;

@ModuleAnnotation(name = "Spawner Finder", category = Category.PLAYER, desc = "Finds loaded spawners and marks them with a beam")
@Environment(EnvType.CLIENT)
public class SpawnerFinder extends Module {
   private static final Color BEAM_COLOR = new Color(255, 18, 18);
   private static final long SOUND_COOLDOWN_MS = 350L;
   private static final long TOAST_COOLDOWN_MS = 900L;
   private static final Set<BlockPos> FOUND_SPAWNERS = ConcurrentHashMap.newKeySet();
   private static final BufferAllocator BUFFERS = new BufferAllocator(262144);
   private static RenderPipeline fillPipeline;
   private static RenderPipeline linePipeline;
   private static RenderLayer fillLayer;
   private static RenderLayer lineLayer;

   public static SpawnerFinder INSTANCE;

   public final BooleanSetting sound = new BooleanSetting(this, "Discovery Sound", true);

   private final Map<Long, Set<BlockPos>> chunkSpawners = new HashMap<>();
   private Object scannedWorld;
   private long lastSoundAtMs;
   private long lastToastAtMs;

   public SpawnerFinder() {
      super();
      INSTANCE = this;
   }

   public static SpawnerFinder getInstance() {
      return INSTANCE;
   }

   public static Set<BlockPos> getFoundSpawners() {
      return FOUND_SPAWNERS;
   }

   /** Kept for callers that want a list view of the tracked spawners. */
   public List<BlockPos> getSpawners() {
      return new ArrayList<>(FOUND_SPAWNERS);
   }

   @Override
   protected void onEnable() {
      this.clearState();
      this.scannedWorld = EventItemUse.world;
      this.scanNearbyLoadedChunks();
      super.onEnable();
   }

   @Override
   protected void onDisable() {
      this.clearState();
      this.scannedWorld = null;
      super.onDisable();
   }

   private void clearState() {
      FOUND_SPAWNERS.clear();
      this.chunkSpawners.clear();
   }

   @EventTarget
   public void onTick(EventTick event) {
      if (EventItemUse.world == null || EventItemUse.player == null) {
         this.clearState();
         this.scannedWorld = null;
         return;
      }
      if (this.scannedWorld != EventItemUse.world) {
         this.clearState();
         this.scannedWorld = EventItemUse.world;
         this.scanNearbyLoadedChunks();
      }
   }

   @EventTarget
   public void onChunkData(EventChunkData event) {
      this.scanChunk(event.getChunk());
   }

   @EventTarget
   public void onChunkUnload(EventChunkUnload event) {
      long key = event.getPos().toLong();
      Set<BlockPos> positions = this.chunkSpawners.remove(key);
      if (positions != null) {
         FOUND_SPAWNERS.removeAll(positions);
      }
   }

   @EventTarget
   public void onBlockUpdate(EventBlockUpdate event) {
      BlockPos pos = event.getPos();
      if (pos == null || event.getNewState() == null) return;
      if (event.getNewState().isOf(Blocks.SPAWNER)) {
         this.addSpawner(pos);
      } else if (event.getOldState() != null && event.getOldState().isOf(Blocks.SPAWNER)) {
         this.removeSpawner(pos);
      }
   }

   private void scanNearbyLoadedChunks() {
      if (EventItemUse.world == null || EventItemUse.player == null || EventItemUse.options == null) return;
      int radius = Math.max(2, EventItemUse.options.getViewDistance().getValue()) + 3;
      ChunkPos center = EventItemUse.player.getChunkPos();
      for (int x = center.x - radius; x <= center.x + radius; x++) {
         for (int z = center.z - radius; z <= center.z + radius; z++) {
            if (!EventItemUse.world.getChunkManager().isChunkLoaded(x, z)) continue;
            WorldChunk chunk = EventItemUse.world.getChunkManager().getChunk(x, z, ChunkStatus.FULL, false);
            if (chunk == null) continue;
            this.scanChunk(chunk);
         }
      }
   }

   private void scanChunk(WorldChunk chunk) {
      if (chunk == null) return;
      long key = chunk.getPos().toLong();
      HashSet<BlockPos> found = new HashSet<>();
      for (Map.Entry<BlockPos, ?> entry : chunk.getBlockEntities().entrySet()) {
         if (entry.getValue() != null && entry.getValue() instanceof net.minecraft.block.entity.BlockEntity be
               && be.getCachedState().isOf(Blocks.SPAWNER)) {
            found.add(entry.getKey().toImmutable());
         }
      }
      Set<BlockPos> previous = this.chunkSpawners.put(key, found);
      if (previous != null) {
         for (BlockPos oldPos : previous) {
            if (!found.contains(oldPos)) {
               FOUND_SPAWNERS.remove(oldPos);
            }
         }
      }
      for (BlockPos pos : found) {
         this.addSpawner(pos);
      }
   }

   private void addSpawner(BlockPos pos) {
      BlockPos immutable = pos.toImmutable();
      if (!FOUND_SPAWNERS.add(immutable)) return;
      this.chunkSpawners.computeIfAbsent(ChunkPos.toLong(pos.getX() >> 4, pos.getZ() >> 4), key -> new HashSet<>()).add(immutable);
      long now = System.currentTimeMillis();
      if (now - this.lastToastAtMs >= TOAST_COOLDOWN_MS) {
         SystemToast.show(EventItemUse.getToastManager(), SystemToast.Type.PERIODIC_NOTIFICATION,
            Text.literal("Spawner Located"),
            Text.literal("X: " + pos.getX() + " Y: " + pos.getY() + " Z: " + pos.getZ()));
         this.lastToastAtMs = now;
      }
      if (this.sound.getValue() && EventItemUse.player != null && now - this.lastSoundAtMs >= SOUND_COOLDOWN_MS) {
         EventItemUse.player.playSound(SoundEvents.BLOCK_NOTE_BLOCK_PLING.value(), 0.9F, 1.15F);
         this.lastSoundAtMs = now;
      }
   }

   private void removeSpawner(BlockPos pos) {
      BlockPos immutable = pos.toImmutable();
      FOUND_SPAWNERS.remove(immutable);
      Set<BlockPos> positions = this.chunkSpawners.get(ChunkPos.toLong(pos.getX() >> 4, pos.getZ() >> 4));
      if (positions != null) {
         positions.remove(immutable);
      }
   }

   @EventTarget
   public void onRender3D(EventTrace event) {
      if (FOUND_SPAWNERS.isEmpty() || EventItemUse.world == null) return;
      Vec3d camera = event.getCameraPos();
      if (camera == null && EventItemUse.gameRenderer != null && EventItemUse.gameRenderer.getCamera() != null) {
         camera = EventItemUse.gameRenderer.getCamera().getCameraPos();
      }
      if (camera == null) return;
      ensureLayers();
      Matrix4f matrix = event.getMatrixStack().peek().getPositionMatrix();
      Immediate fillBuffers = VertexConsumerProvider.immediate(BUFFERS);
      VertexConsumer fill = fillBuffers.getBuffer(fillLayer);
      for (BlockPos pos : FOUND_SPAWNERS) {
         if (!EventItemUse.world.getChunkManager().isChunkLoaded(pos.getX() >> 4, pos.getZ() >> 4)) continue;
         double pulse = (Math.sin(System.currentTimeMillis() / 220.0) + 1.0) * 0.025;
         float bottom = (float) (EventItemUse.world.getBottomY() - camera.y);
         float top = (float) (EventItemUse.world.getTopYInclusive() + 1.0 - camera.y);
         drawPrism(fill, matrix,
            pos.getX() + 0.08 - pulse - camera.x, bottom, pos.getZ() + 0.08 - pulse - camera.z,
            pos.getX() + 0.92 + pulse - camera.x, top, pos.getZ() + 0.92 + pulse - camera.z, 32);
         drawPrism(fill, matrix,
            pos.getX() + 0.38 - camera.x, bottom, pos.getZ() + 0.38 - camera.z,
            pos.getX() + 0.62 - camera.x, top, pos.getZ() + 0.62 - camera.z, 205);
         drawPrism(fill, matrix,
            pos.getX() - camera.x, pos.getY() - camera.y, pos.getZ() - camera.z,
            pos.getX() + 1.0 - camera.x, pos.getY() + 1.0 - camera.y, pos.getZ() + 1.0 - camera.z, 50);
      }
      fillBuffers.draw(fillLayer);

      Immediate lineBuffers = VertexConsumerProvider.immediate(BUFFERS);
      VertexConsumer lines = lineBuffers.getBuffer(lineLayer);
      MatrixStack.Entry outlineEntry = event.getMatrixStack().peek();
      for (BlockPos pos : FOUND_SPAWNERS) {
         if (!EventItemUse.world.getChunkManager().isChunkLoaded(pos.getX() >> 4, pos.getZ() >> 4)) continue;
         drawOutline(lines, outlineEntry,
            pos.getX() - camera.x, pos.getY() - camera.y, pos.getZ() - camera.z,
            pos.getX() + 1.0 - camera.x, pos.getY() + 1.0 - camera.y, pos.getZ() + 1.0 - camera.z, 255);
         drawOutline(lines, outlineEntry,
            pos.getX() + 0.38 - camera.x, EventItemUse.world.getBottomY() - camera.y, pos.getZ() + 0.38 - camera.z,
            pos.getX() + 0.62 - camera.x, EventItemUse.world.getTopYInclusive() + 1.0 - camera.y, pos.getZ() + 0.62 - camera.z, 230);
      }
      lineBuffers.draw(lineLayer);
   }

   private static void ensureLayers() {
      if (fillLayer == null) {
         fillPipeline = RenderPipelines.register(
            RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET})
               .withLocation(Identifier.of("clutch", "spawner_finder_fill"))
               .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
               .withCull(false)
               .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
               .withDepthWrite(false)
               .withBlend(BlendFunction.TRANSLUCENT)
               .build()
         );
         fillLayer = RenderLayer.of("spawner_finder_fill",
            RenderSetup.builder(fillPipeline).expectedBufferSize(262144).build());
      }
      if (lineLayer == null) {
         linePipeline = RenderPipelines.register(
            RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET})
               .withLocation(Identifier.of("clutch", "spawner_finder_lines"))
               .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.DEBUG_LINES)
               .withCull(false)
               .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
               .withDepthWrite(false)
               .withBlend(BlendFunction.TRANSLUCENT)
               .build()
         );
         lineLayer = RenderLayer.of("spawner_finder_lines",
            RenderSetup.builder(linePipeline).expectedBufferSize(65536).build());
      }
   }

   private static void drawPrism(VertexConsumer out, Matrix4f matrix,
                                 double x0, double y0, double z0, double x1, double y1, double z1, int alpha) {
      int r = BEAM_COLOR.getRed();
      int g = BEAM_COLOR.getGreen();
      int b = BEAM_COLOR.getBlue();
      face(out, matrix, x0, y0, z0, x1, y0, z0, x1, y1, z0, x0, y1, z0, r, g, b, alpha);
      face(out, matrix, x1, y0, z0, x1, y0, z1, x1, y1, z1, x1, y1, z0, r, g, b, alpha);
      face(out, matrix, x1, y0, z1, x0, y0, z1, x0, y1, z1, x1, y1, z1, r, g, b, alpha);
      face(out, matrix, x0, y0, z1, x0, y0, z0, x0, y1, z0, x0, y1, z1, r, g, b, alpha);
      face(out, matrix, x0, y0, z0, x0, y0, z1, x1, y0, z1, x1, y0, z0, r, g, b, alpha);
      face(out, matrix, x0, y1, z0, x1, y1, z0, x1, y1, z1, x0, y1, z1, r, g, b, alpha);
   }

   private static void drawOutline(VertexConsumer out, MatrixStack.Entry matrix,
                                   double x0, double y0, double z0, double x1, double y1, double z1, int alpha) {
      edge(out, matrix, x0, y0, z0, x1, y0, z0, alpha);
      edge(out, matrix, x1, y0, z0, x1, y0, z1, alpha);
      edge(out, matrix, x1, y0, z1, x0, y0, z1, alpha);
      edge(out, matrix, x0, y0, z1, x0, y0, z0, alpha);
      edge(out, matrix, x0, y1, z0, x1, y1, z0, alpha);
      edge(out, matrix, x1, y1, z0, x1, y1, z1, alpha);
      edge(out, matrix, x1, y1, z1, x0, y1, z1, alpha);
      edge(out, matrix, x0, y1, z1, x0, y1, z0, alpha);
      edge(out, matrix, x0, y0, z0, x0, y1, z0, alpha);
      edge(out, matrix, x1, y0, z0, x1, y1, z0, alpha);
      edge(out, matrix, x1, y0, z1, x1, y1, z1, alpha);
      edge(out, matrix, x0, y0, z1, x0, y1, z1, alpha);
   }

   private static void edge(VertexConsumer out, MatrixStack.Entry matrix,
                            double x0, double y0, double z0, double x1, double y1, double z1, int alpha) {
      out.vertex(matrix, (float) x0, (float) y0, (float) z0).color(255, 22, 22, alpha).lineWidth(1.5F);
      out.vertex(matrix, (float) x1, (float) y1, (float) z1).color(255, 22, 22, alpha).lineWidth(1.5F);
   }

   private static void face(VertexConsumer out, Matrix4f matrix,
                            double x0, double y0, double z0, double x1, double y1, double z1,
                            double x2, double y2, double z2, double x3, double y3, double z3,
                            int r, int g, int b, int a) {
      out.vertex(matrix, (float) x0, (float) y0, (float) z0).color(r, g, b, a);
      out.vertex(matrix, (float) x1, (float) y1, (float) z1).color(r, g, b, a);
      out.vertex(matrix, (float) x2, (float) y2, (float) z2).color(r, g, b, a);
      out.vertex(matrix, (float) x3, (float) y3, (float) z3).color(r, g, b, a);
   }
}
