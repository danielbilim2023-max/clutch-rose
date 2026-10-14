package dev.clutch.module.impl.donut;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.WorldChunk;
import org.joml.Matrix4f;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventReceivePacket;
import dev.clutch.event.impl.EventTrace;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.impl.render.Optimization;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.utils.misc.Tf;
import dev.clutch.utils.render.EspTracerRenderer;
import java.awt.Color;

@ModuleAnnotation(
   name = "Spawner Finder",
   category = Category.PLAYER,
   desc = "Finds mob spawners through walls"
)
@Environment(EnvType.CLIENT)
public class SpawnerFinder extends Module {
   public static SpawnerFinder INSTANCE;

   public final SliderSetting alpha = new SliderSetting(this, "Alpha", 125.0F, 1.0F, 255.0F, 1.0F);
   public final Tf spawnerColor = new Tf(this, "Spawner Color", new Color(138, 126, 166).getRGB());
   public final BooleanSetting tracers = new BooleanSetting(this, "Tracers", false);

   private final BufferAllocator bufferAllocator = new BufferAllocator(262144);
   private final List<BlockPos> spawners = new CopyOnWriteArrayList<>();

   private static RenderLayer boxLayerCache;
   private static RenderLayer BOX_LAYER() {
      if (boxLayerCache == null) {
         boxLayerCache = RenderLayer.of(
            "spawner_finder_box",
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
               .withLocation(Identifier.of("client", "spawner_finder_box"))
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
            "spawner_finder_line",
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
               .withLocation(Identifier.of("client", "spawner_finder_line"))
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

   public SpawnerFinder() {
      super();
      INSTANCE = this;
   }

   public static SpawnerFinder getInstance() {
      return INSTANCE;
   }

   public List<BlockPos> getSpawners() {
      return this.spawners;
   }

   private int viewDist() {
      try {
         return Math.max(1, EventItemUse.options.getViewDistance().getValue());
      } catch (Exception ignored) {
         return 8;
      }
   }

   @Override
   protected void onDisable() {
      super.onDisable();
      this.spawners.clear();
   }

   @EventTarget
   public void onRender3D(EventTrace event) {
      if (EventItemUse.world == null || EventItemUse.player == null) return;
      if (EventItemUse.gameRenderer == null || EventItemUse.gameRenderer.getCamera() == null) return;

      int alphaVal = Math.max(1, Math.min(255, Math.round(this.alpha.getValue())));
      int packed = this.spawnerColor.getValue();
      int cr = packed >> 16 & 255;
      int cg = packed >> 8 & 255;
      int cb = packed & 255;
      Frustum frustum = Optimization.optFrustum ? Optimization.buildFrustum() : null;
      ChunkPos playerChunk = EventItemUse.player.getChunkPos();
      int viewDist = this.viewDist();

      Matrix4f matrix = event.getMatrixStack().peek().getPositionMatrix();
      Vec3d cameraPos = EventItemUse.gameRenderer.getCamera().getCameraPos();
      List<BlockPos> found = new ArrayList<>();

      Immediate immediate = VertexConsumerProvider.immediate(this.bufferAllocator);
      VertexConsumer boxConsumer = immediate.getBuffer(BOX_LAYER());
      VertexConsumer lineConsumer = immediate.getBuffer(LINE_LAYER());
      for (int dx = -viewDist; dx <= viewDist; dx++) {
         for (int dz = -viewDist; dz <= viewDist; dz++) {
            WorldChunk chunk;
            try {
               chunk = EventItemUse.world.getChunk(playerChunk.x + dx, playerChunk.z + dz);
            } catch (Exception e) {
               continue;
            }
            if (chunk == null || chunk.isEmpty()) continue;
            for (BlockEntity be : chunk.getBlockEntities().values()) {
               if (be == null || be.getType() != BlockEntityType.MOB_SPAWNER) continue;
               BlockPos pos = be.getPos();
               if (frustum != null && !frustum.isVisible(new Box(pos))) continue;
               found.add(pos.toImmutable());
               float x0 = (float) ((double) pos.getX() - cameraPos.x);
               float y0 = (float) ((double) pos.getY() - cameraPos.y);
               float z0 = (float) ((double) pos.getZ() - cameraPos.z);
               drawBoxFaces(boxConsumer, matrix, x0, y0, z0, x0 + 1.0F, y0 + 1.0F, z0 + 1.0F, cr, cg, cb, alphaVal);
               drawBoxEdges(lineConsumer, matrix, x0, y0, z0, x0 + 1.0F, y0 + 1.0F, z0 + 1.0F, cr, cg, cb, alphaVal);
            }
         }
      }
      immediate.draw();
      this.spawners.clear();
      this.spawners.addAll(found);
   }

   @EventTarget
   public void onRenderTracers(EventReceivePacket event) {
      if (!this.tracers.getValue() || EventItemUse.world == null || EventItemUse.player == null) return;
      int alphaVal = Math.max(1, Math.min(255, Math.round(this.alpha.getValue())));
      int packed = this.spawnerColor.getValue();
      int rgb = packed & 16777215;
      for (BlockPos pos : this.spawners) {
         EspTracerRenderer.draw(event.getDrawContext(),
            new Vec3d((double) pos.getX() + 0.5D, (double) pos.getY() + 0.5D, (double) pos.getZ() + 0.5D), rgb, alphaVal);
      }
   }

   private static void drawBoxFaces(VertexConsumer b, Matrix4f m, float x0, float y0, float z0, float x1, float y1, float z1, int r, int g, int bCol, int a) {
      b.vertex(m, x0, y0, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y0, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y0, z1).color(r, g, bCol, a);
      b.vertex(m, x0, y0, z1).color(r, g, bCol, a);

      b.vertex(m, x0, y1, z0).color(r, g, bCol, a);
      b.vertex(m, x0, y1, z1).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z1).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z0).color(r, g, bCol, a);

      b.vertex(m, x0, y0, z0).color(r, g, bCol, a);
      b.vertex(m, x0, y1, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y0, z0).color(r, g, bCol, a);

      b.vertex(m, x0, y0, z1).color(r, g, bCol, a);
      b.vertex(m, x1, y0, z1).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z1).color(r, g, bCol, a);
      b.vertex(m, x0, y1, z1).color(r, g, bCol, a);

      b.vertex(m, x0, y0, z0).color(r, g, bCol, a);
      b.vertex(m, x0, y0, z1).color(r, g, bCol, a);
      b.vertex(m, x0, y1, z1).color(r, g, bCol, a);
      b.vertex(m, x0, y1, z0).color(r, g, bCol, a);

      b.vertex(m, x1, y0, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z1).color(r, g, bCol, a);
      b.vertex(m, x1, y0, z1).color(r, g, bCol, a);
   }

   private static void drawBoxEdges(VertexConsumer b, Matrix4f m, float x0, float y0, float z0, float x1, float y1, float z1, int r, int g, int bCol, int a) {
      edge(b, m, x0, y0, z0, x1, y0, z0, r, g, bCol, a);
      edge(b, m, x1, y0, z0, x1, y0, z1, r, g, bCol, a);
      edge(b, m, x1, y0, z1, x0, y0, z1, r, g, bCol, a);
      edge(b, m, x0, y0, z1, x0, y0, z0, r, g, bCol, a);
      edge(b, m, x0, y1, z0, x1, y1, z0, r, g, bCol, a);
      edge(b, m, x1, y1, z0, x1, y1, z1, r, g, bCol, a);
      edge(b, m, x1, y1, z1, x0, y1, z1, r, g, bCol, a);
      edge(b, m, x0, y1, z1, x0, y1, z0, r, g, bCol, a);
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
