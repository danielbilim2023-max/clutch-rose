package dev.clutch.module.impl.player;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.WorldChunk;
import org.joml.Matrix4f;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventTrace;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.SliderSetting;

@ModuleAnnotation(
   name = "StorageESP",
   category = Category.PLAYER,
   desc = "Renders storage blocks through walls"
)
@Environment(EnvType.CLIENT)
public class StorageESP extends Module {
   public static StorageESP INSTANCE;

   public final SliderSetting alpha = new SliderSetting(this, "Alpha", 125.0F, 1.0F, 255.0F, 1.0F);
   public final BooleanSetting tracers = new BooleanSetting(this, "Tracers", false);

   private static final Map<Block, Color> DEFAULT_COLORS = new HashMap<>();
   static {
      DEFAULT_COLORS.put(Blocks.CHEST, new Color(156, 91, 0));
      DEFAULT_COLORS.put(Blocks.TRAPPED_CHEST, new Color(200, 91, 0));
      DEFAULT_COLORS.put(Blocks.ENDER_CHEST, new Color(117, 0, 255));
      DEFAULT_COLORS.put(Blocks.SPAWNER, new Color(138, 126, 166));
      DEFAULT_COLORS.put(Blocks.SHULKER_BOX, new Color(134, 0, 158));
      DEFAULT_COLORS.put(Blocks.FURNACE, new Color(125, 125, 125));
      DEFAULT_COLORS.put(Blocks.BARREL, new Color(255, 140, 140));
      DEFAULT_COLORS.put(Blocks.ENCHANTING_TABLE, new Color(80, 80, 255));
      DEFAULT_COLORS.put(Blocks.PISTON, new Color(35, 226, 0));
   }

   private final BufferAllocator bufferAllocator = new BufferAllocator(262144);

   private static RenderLayer boxLayerCache;
   private static RenderLayer BOX_LAYER() {
      if (boxLayerCache == null) {
         boxLayerCache = RenderLayer.of(
            "storage_esp_box",
            RenderSetup.builder(BOX_PIPELINE()).expectedBufferSize(131072).build()
         );
      }
      return boxLayerCache;
   }

   private static RenderPipeline boxPipelineCache;
   private static RenderPipeline BOX_PIPELINE() {
      if (boxPipelineCache == null) {
         boxPipelineCache = RenderPipelines.register(
            RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET})
               .withLocation(Identifier.of("client", "storage_esp_box"))
               .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
               .withCull(false)
               .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
               .withDepthWrite(false)
               .withBlend(BlendFunction.LIGHTNING)
               .build()
         );
      }
      return boxPipelineCache;
   }

   private static RenderLayer lineLayerCache;
   private static RenderLayer LINE_LAYER() {
      if (lineLayerCache == null) {
         lineLayerCache = RenderLayer.of(
            "storage_esp_line",
            RenderSetup.builder(LINE_PIPELINE()).expectedBufferSize(131072).build()
         );
      }
      return lineLayerCache;
   }

   private static RenderPipeline linePipelineCache;
   private static RenderPipeline LINE_PIPELINE() {
      if (linePipelineCache == null) {
         linePipelineCache = RenderPipelines.register(
            RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET})
               .withLocation(Identifier.of("client", "storage_esp_line"))
               .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.DEBUG_LINES)
               .withCull(false)
               .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
               .withDepthWrite(false)
               .withBlend(BlendFunction.LIGHTNING)
               .build()
         );
      }
      return linePipelineCache;
   }

   public StorageESP() {
      super();
      INSTANCE = this;
   }

   public Color resolveColor(BlockEntity be, int alpha) {
      Block block = be.getCachedState().getBlock();
      Color base;
      if (be instanceof ShulkerBoxBlockEntity) {
         base = DEFAULT_COLORS.get(block);
         if (base == null) {
            base = DEFAULT_COLORS.get(Blocks.SHULKER_BOX);
         }
      } else {
         base = DEFAULT_COLORS.get(block);
      }
      if (base == null) {
         return null;
      }
      return new Color(base.getRed(), base.getGreen(), base.getBlue(), alpha);
   }

   @EventTarget
   public void onRender3D(EventTrace event) {
      if (EventItemUse.world == null || EventItemUse.player == null) return;
      if (EventItemUse.gameRenderer == null || EventItemUse.gameRenderer.getCamera() == null) return;

      int alphaVal = Math.max(1, Math.min(255, Math.round(this.alpha.getValue())));
      boolean doTracers = this.tracers.getValue();

      ChunkPos playerChunk = EventItemUse.player.getChunkPos();
      int viewDist = 8;
      try {
         viewDist = EventItemUse.options.getViewDistance().getValue();
      } catch (Exception ignored) {
      }
      int radius = viewDist + 1;

      Immediate immediate = VertexConsumerProvider.immediate(this.bufferAllocator);
      Matrix4f matrix = event.getMatrixStack().peek().getPositionMatrix();
      Vec3d cameraPos = EventItemUse.gameRenderer.getCamera().getCameraPos();
      double cx = cameraPos.x;
      double cy = cameraPos.y;
      double cz = cameraPos.z;

      VertexConsumer boxConsumer = immediate.getBuffer(BOX_LAYER());
      VertexConsumer lineConsumer = immediate.getBuffer(LINE_LAYER());
      boolean drewAny = false;

      for (int dx = -radius; dx <= radius; dx++) {
         for (int dz = -radius; dz <= radius; dz++) {
            int ccx = playerChunk.x + dx;
            int ccz = playerChunk.z + dz;
            if (!EventItemUse.world.getChunkManager().isChunkLoaded(ccx, ccz)) continue;
            WorldChunk chunk;
            try {
               chunk = EventItemUse.world.getChunk(ccx, ccz);
            } catch (Exception e) {
               continue;
            }
            if (chunk == null || chunk.isEmpty()) continue;

            Set<BlockPos> positions;
            try {
               positions = chunk.getBlockEntityPositions();
            } catch (Exception e) {
               continue;
            }
            for (BlockPos pos : positions) {
               BlockEntity be;
               try {
                  be = EventItemUse.world.getBlockEntity(pos);
               } catch (Exception e) {
                  continue;
               }
               if (be == null) continue;
               Color col = this.resolveColor(be, alphaVal);
               if (col == null) continue;

               float x0 = (float) ((double) pos.getX() + 0.1D - cx);
               float y0 = (float) ((double) pos.getY() + 0.05D - cy);
               float z0 = (float) ((double) pos.getZ() + 0.1D - cz);
               float x1 = (float) ((double) pos.getX() + 0.9D - cx);
               float y1 = (float) ((double) pos.getY() + 0.85D - cy);
               float z1 = (float) ((double) pos.getZ() + 0.9D - cz);
               drawBoxFaces(boxConsumer, matrix, x0, y0, z0, x1, y1, z1,
                  col.getRed(), col.getGreen(), col.getBlue(), col.getAlpha());
               drawBoxEdges(lineConsumer, matrix, x0, y0, z0, x1, y1, z1,
                  col.getRed(), col.getGreen(), col.getBlue(), col.getAlpha());
               drewAny = true;

               if (doTracers) {
                  Color full = this.resolveColor(be, 255);
                  if (full == null) continue;
                  float tx = (float) ((double) pos.getX() + 0.5D - cx);
                  float ty = (float) ((double) pos.getY() + 0.45D - cy);
                  float tz = (float) ((double) pos.getZ() + 0.5D - cz);
                  lineConsumer.vertex(matrix, 0.0F, 0.0F, 0.0F)
                     .color(full.getRed(), full.getGreen(), full.getBlue(), 255);
                  lineConsumer.vertex(matrix, tx, ty, tz)
                     .color(full.getRed(), full.getGreen(), full.getBlue(), 255);
               }
            }
         }
      }

      // NOTE: tracer origin is the camera (0,0,0 in view space), matching the
      // reference which draws lines from the camera position.
      if (drewAny) {
         immediate.draw(BOX_LAYER());
         immediate.draw(LINE_LAYER());
      }
   }

   private static void drawBoxFaces(VertexConsumer b, Matrix4f m, float x0, float y0, float z0, float x1, float y1, float z1, int r, int g, int bCol, int a) {
      // Bottom
      b.vertex(m, x0, y0, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y0, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y0, z1).color(r, g, bCol, a);
      b.vertex(m, x0, y0, z1).color(r, g, bCol, a);

      // Top
      b.vertex(m, x0, y1, z0).color(r, g, bCol, a);
      b.vertex(m, x0, y1, z1).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z1).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z0).color(r, g, bCol, a);

      // North
      b.vertex(m, x0, y0, z0).color(r, g, bCol, a);
      b.vertex(m, x0, y1, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y0, z0).color(r, g, bCol, a);

      // South
      b.vertex(m, x0, y0, z1).color(r, g, bCol, a);
      b.vertex(m, x1, y0, z1).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z1).color(r, g, bCol, a);
      b.vertex(m, x0, y1, z1).color(r, g, bCol, a);

      // West
      b.vertex(m, x0, y0, z0).color(r, g, bCol, a);
      b.vertex(m, x0, y0, z1).color(r, g, bCol, a);
      b.vertex(m, x0, y1, z1).color(r, g, bCol, a);
      b.vertex(m, x0, y1, z0).color(r, g, bCol, a);

      // East
      b.vertex(m, x1, y0, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z1).color(r, g, bCol, a);
      b.vertex(m, x1, y0, z1).color(r, g, bCol, a);
   }

   private static void drawBoxEdges(VertexConsumer b, Matrix4f m, float x0, float y0, float z0, float x1, float y1, float z1, int r, int g, int bCol, int a) {
      // Bottom edges
      edge(b, m, x0, y0, z0, x1, y0, z0, r, g, bCol, a);
      edge(b, m, x1, y0, z0, x1, y0, z1, r, g, bCol, a);
      edge(b, m, x1, y0, z1, x0, y0, z1, r, g, bCol, a);
      edge(b, m, x0, y0, z1, x0, y0, z0, r, g, bCol, a);
      // Top edges
      edge(b, m, x0, y1, z0, x1, y1, z0, r, g, bCol, a);
      edge(b, m, x1, y1, z0, x1, y1, z1, r, g, bCol, a);
      edge(b, m, x1, y1, z1, x0, y1, z1, r, g, bCol, a);
      edge(b, m, x0, y1, z1, x0, y1, z0, r, g, bCol, a);
      // Verticals
      edge(b, m, x0, y0, z0, x0, y1, z0, r, g, bCol, a);
      edge(b, m, x1, y0, z0, x1, y1, z0, r, g, bCol, a);
      edge(b, m, x1, y0, z1, x1, y1, z1, r, g, bCol, a);
      edge(b, m, x0, y0, z1, x0, y1, z1, r, g, bCol, a);
   }

   private static void edge(VertexConsumer b, Matrix4f m, float x0, float y0, float z0, float x1, float y1, float z1, int r, int g, int bCol, int a) {
      b.vertex(m, x0, y0, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z1).color(r, g, bCol, a);
   }
}
