package dev.clutch.utils.render;

import java.util.concurrent.ConcurrentLinkedQueue;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import dev.clutch.Client;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventTrace;
import dev.clutch.utils.IMinecraft;

/**
 * World-space tracer queue. Modules push lines during the tick and they are
 * all drawn in one batch on the next world render, over everything.
 */
@Environment(EnvType.CLIENT)
public final class WorldTracerRenderer implements IMinecraft {
   private static final WorldTracerRenderer INSTANCE = new WorldTracerRenderer();
   private final ConcurrentLinkedQueue<TracerLine> lines = new ConcurrentLinkedQueue<>();
   private final BufferAllocator bufferAllocator = new BufferAllocator(131072);

   private static RenderLayer layerCache;
   private static RenderLayer LAYER() {
      if (layerCache == null) {
         layerCache = RenderLayer.of(
            "world_tracer_lines",
            RenderSetup.builder(PIPELINE()).expectedBufferSize(65536).build()
         );
      }
      return layerCache;
   }

   private static RenderPipeline pipelineCache;
   private static RenderPipeline PIPELINE() {
      if (pipelineCache == null) {
         pipelineCache = RenderPipelines.register(
            RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET})
               .withLocation(Identifier.of("client", "world_tracer_lines"))
               .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.DEBUG_LINES)
               .withCull(false)
               .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
               .withDepthWrite(false)
               .withBlend(BlendFunction.LIGHTNING)
               .build()
         );
      }
      return pipelineCache;
   }

   private record TracerLine(Vec3d from, Vec3d to, int rgb, int alpha) {
   }

   private WorldTracerRenderer() {
   }

   public static void register() {
      Client.eventHandler().subscribe(INSTANCE);
   }

   public static void line(Vec3d from, Vec3d to, int rgb, int alpha) {
      if (from == null || to == null) return;
      INSTANCE.lines.offer(new TracerLine(from, to, rgb, alpha));
      while (INSTANCE.lines.size() > 512) {
         INSTANCE.lines.poll();
      }
   }

   public static void tracer(Vec3d target, int rgb, int alpha) {
      try {
         if (EventItemUse.gameRenderer == null || EventItemUse.gameRenderer.getCamera() == null) return;
         line(EventItemUse.gameRenderer.getCamera().getCameraPos(), target, rgb, alpha);
      } catch (Throwable ignored) {
      }
   }

   public static void clear() {
      INSTANCE.lines.clear();
   }

   @EventTarget
   public void onRender(EventTrace event) {
      if (this.lines.isEmpty()) return;
      if (EventItemUse.world == null || EventItemUse.player == null) return;
      if (EventItemUse.gameRenderer == null || EventItemUse.gameRenderer.getCamera() == null) return;
      Immediate immediate = VertexConsumerProvider.immediate(this.bufferAllocator);
      Matrix4f matrix = event.getMatrixStack().peek().getPositionMatrix();
      Vec3d cam = EventItemUse.gameRenderer.getCamera().getCameraPos();
      VertexConsumer out = immediate.getBuffer(LAYER());
      TracerLine line;
      int drawn = 0;
      while ((line = this.lines.poll()) != null && drawn < 512) {
         int r = line.rgb >> 16 & 255;
         int g = line.rgb >> 8 & 255;
         int b = line.rgb & 255;
         int a = Math.max(0, Math.min(255, line.alpha));
         out.vertex(matrix, (float) (line.from.x - cam.x), (float) (line.from.y - cam.y), (float) (line.from.z - cam.z)).color(r, g, b, a);
         out.vertex(matrix, (float) (line.to.x - cam.x), (float) (line.to.y - cam.y), (float) (line.to.z - cam.z)).color(r, g, b, a);
         drawn++;
      }
      immediate.draw(LAYER());
   }
}
