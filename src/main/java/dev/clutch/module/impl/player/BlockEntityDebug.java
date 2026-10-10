package dev.clutch.module.impl.player;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDataS2CPacket;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventBlockUpdate;
import dev.clutch.event.impl.EventStep;
import dev.clutch.event.impl.EventSync;
import dev.clutch.event.impl.EventTick;
import dev.clutch.event.impl.EventTrace;
import dev.clutch.event.impl.EventReceivePacket;
import dev.clutch.utils.render.EspTracerRenderer;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.impl.render.Optimization;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.SliderSetting;

@ModuleAnnotation(
   name = "Block Entity Debug",
   category = Category.PLAYER,
   desc = "Renders every block entity seen in packets"
)
@Environment(EnvType.CLIENT)
public class BlockEntityDebug extends Module {
   public static BlockEntityDebug INSTANCE;

   public final SliderSetting alpha = new SliderSetting(this, "Alpha", 125.0F, 1.0F, 255.0F, 1.0F);
   public final BooleanSetting tracers = new BooleanSetting(this, "Tracers", false);

   private final Map<BlockPos, String> tracked = new ConcurrentHashMap<>();
   private int pruneCooldown = 0;

   private final BufferAllocator bufferAllocator = new BufferAllocator(262144);

   private static RenderLayer boxLayerCache;
   private static RenderLayer BOX_LAYER() {
      if (boxLayerCache == null) {
         boxLayerCache = RenderLayer.of(
            "block_entity_debug_box",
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
               .withLocation(Identifier.of("client", "block_entity_debug_box"))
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
            "block_entity_debug_line",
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
               .withLocation(Identifier.of("client", "block_entity_debug_line"))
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

   public BlockEntityDebug() {
      super();
      INSTANCE = this;
   }

   private static String beTypePath(BlockEntityType<?> type) {
      try {
         if (type == null) return "";
         Identifier id = Registries.BLOCK_ENTITY_TYPE.getId(type);
         return id == null ? "" : id.getPath();
      } catch (Exception e) {
         return "";
      }
   }

   private static Color colorForType(String path, int alpha) {
      Color base;
      switch (path) {
         case "chest":
            base = new Color(255, 130, 0);
            break;
         case "trapped_chest":
            base = new Color(255, 50, 0);
            break;
         case "ender_chest":
            base = new Color(160, 0, 255);
            break;
         case "mob_spawner":
            base = new Color(255, 0, 0);
            break;
         case "shulker_box":
            base = new Color(134, 0, 158);
            break;
         case "furnace":
         case "blast_furnace":
         case "smoker":
            base = new Color(255, 200, 50);
            break;
         case "barrel":
            base = new Color(255, 100, 0);
            break;
         case "enchanting_table":
            base = new Color(255, 0, 200);
            break;
         case "hopper":
            base = new Color(50, 255, 50);
            break;
         default:
            base = new Color(200, 200, 200);
            break;
      }
      return new Color(base.getRed(), base.getGreen(), base.getBlue(), alpha);
   }

   private void trackType(BlockPos pos, BlockEntityType<?> type) {
      if (pos == null || type == null) return;
      String path = beTypePath(type);
      // Sculk is NEVER rendered (permanent exclusion, no toggle).
      if (path.isEmpty() || path.contains("sculk")) return;
      try {
         this.tracked.put(pos.toImmutable(), path);
      } catch (Exception ignored) {
      }
   }

   @EventTarget
   public void onPacket(EventStep event) {
      if (event.isSend()) return;
      Object packet = event.getPacket();
      if (packet instanceof BlockEntityUpdateS2CPacket be) {
         try {
            this.trackType(be.getPos(), be.getBlockEntityType());
         } catch (Exception ignored) {
         }
      } else if (packet instanceof ChunkDataS2CPacket chunk) {
         try {
            chunk.getChunkData().getBlockEntities(chunk.getChunkX(), chunk.getChunkZ()).accept(
               (pos, type, nbt) -> this.trackType(pos, type));
         } catch (Exception ignored) {
         }
      }
   }

   @EventTarget
   public void onBlockUpdate(EventBlockUpdate event) {
      if (event.getPos() == null || event.getNewState() == null) return;
      try {
         if (!event.getNewState().hasBlockEntity()) {
            String removed = this.tracked.remove(event.getPos());
            if (removed == null) {
               this.tracked.remove(event.getPos().toImmutable());
            }
         }
      } catch (Exception ignored) {
      }
   }

   @EventTarget
   public void onTick(EventTick event) {
      if (EventItemUse.world == null || EventItemUse.player == null) {
         this.tracked.clear();
         return;
      }
      if (++this.pruneCooldown < 20) return;
      this.pruneCooldown = 0;
      try {
         this.tracked.keySet().removeIf(bp -> !EventItemUse.world.getChunkManager().isChunkLoaded(bp.getX() >> 4, bp.getZ() >> 4));
      } catch (Exception ignored) {
      }
   }

   @Override
   protected void onDisable() {
      super.onDisable();
      this.tracked.clear();
   }

   @EventTarget
   public void onWorldSync(EventSync event) {
      this.tracked.clear();
   }

   @EventTarget
   public void onRender3D(EventTrace event) {
      if (EventItemUse.world == null || EventItemUse.player == null) return;
      if (EventItemUse.gameRenderer == null || EventItemUse.gameRenderer.getCamera() == null) return;
      if (this.tracked.isEmpty()) return;

      int alphaVal = Math.max(1, Math.min(255, Math.round(this.alpha.getValue())));
      Frustum frustum = Optimization.optFrustum ? Optimization.buildFrustum() : null;
      ChunkPos playerChunk = EventItemUse.player.getChunkPos();
      int viewDist = 8;
      try {
         viewDist = EventItemUse.options.getViewDistance().getValue();
      } catch (Exception ignored) {
      }

      Matrix4f matrix = event.getMatrixStack().peek().getPositionMatrix();
      Vec3d cameraPos = EventItemUse.gameRenderer.getCamera().getCameraPos();
      double cx = cameraPos.x;
      double cy = cameraPos.y;
      double cz = cameraPos.z;

      List<Map.Entry<BlockPos, String>> snapshot;
      try {
         snapshot = new ArrayList<>(this.tracked.entrySet());
      } catch (Exception e) {
         return;
      }

      // Pass 1: filled boxes.
      Immediate immediate = VertexConsumerProvider.immediate(this.bufferAllocator);
      VertexConsumer boxConsumer = immediate.getBuffer(BOX_LAYER());
      for (Map.Entry<BlockPos, String> entry : snapshot) {
         BlockPos pos = entry.getKey();
         if (Math.abs((pos.getX() >> 4) - playerChunk.x) > viewDist
            || Math.abs((pos.getZ() >> 4) - playerChunk.z) > viewDist) continue;
         if (frustum != null && !frustum.isVisible(new Box(pos))) continue;
         Color col = colorForType(entry.getValue(), alphaVal);
         float x0 = (float) ((double) pos.getX() - cx);
         float y0 = (float) ((double) pos.getY() - cy);
         float z0 = (float) ((double) pos.getZ() - cz);
         float x1 = x0 + 1.0F;
         float y1 = y0 + 1.0F;
         float z1 = z0 + 1.0F;
         drawBoxFaces(boxConsumer, matrix, x0, y0, z0, x1, y1, z1,
            col.getRed(), col.getGreen(), col.getBlue(), col.getAlpha());
      }
      immediate.draw();

      // Pass 2: outlines + tracers.
      immediate = VertexConsumerProvider.immediate(this.bufferAllocator);
      VertexConsumer lineConsumer = immediate.getBuffer(LINE_LAYER());
      for (Map.Entry<BlockPos, String> entry : snapshot) {
         BlockPos pos = entry.getKey();
         if (Math.abs((pos.getX() >> 4) - playerChunk.x) > viewDist
            || Math.abs((pos.getZ() >> 4) - playerChunk.z) > viewDist) continue;
         if (frustum != null && !frustum.isVisible(new Box(pos))) continue;
         Color col = colorForType(entry.getValue(), alphaVal);
         float x0 = (float) ((double) pos.getX() - cx);
         float y0 = (float) ((double) pos.getY() - cy);
         float z0 = (float) ((double) pos.getZ() - cz);
         float x1 = x0 + 1.0F;
         float y1 = y0 + 1.0F;
         float z1 = z0 + 1.0F;
         drawBoxEdges(lineConsumer, matrix, x0, y0, z0, x1, y1, z1,
            col.getRed(), col.getGreen(), col.getBlue(), col.getAlpha());

      }
      immediate.draw();
   }

   @EventTarget
   public void onRenderTracers(EventReceivePacket event) {
      if (!this.tracers.getValue() || EventItemUse.world == null || EventItemUse.player == null) return;
      int alphaVal = Math.max(1, Math.min(255, Math.round(this.alpha.getValue())));
      ChunkPos playerChunk = EventItemUse.player.getChunkPos();
      int viewDist = Math.max(1, EventItemUse.options.getViewDistance().getValue());
      for (Map.Entry<BlockPos, String> entry : this.tracked.entrySet()) {
         BlockPos pos = entry.getKey();
         if (Math.abs((pos.getX() >> 4) - playerChunk.x) > viewDist
            || Math.abs((pos.getZ() >> 4) - playerChunk.z) > viewDist) continue;
         Color color = colorForType(entry.getValue(), alphaVal);
         EspTracerRenderer.draw(event.getDrawContext(),
            new Vec3d(pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D), color.getRGB(), color.getAlpha());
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
