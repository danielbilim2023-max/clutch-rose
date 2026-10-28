package dev.clutch.module.impl.donut;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import dev.clutch.event.impl.EventTrace;
import dev.clutch.utils.IMinecraft;

/** Arbitrary world-space boxes used by the ported zv3 chunk finder. */
@Environment(EnvType.CLIENT)
public final class AmethystFlagRenderer implements IMinecraft {
   public record Box(double x0, double y0, double z0, double x1, double y1, double z1,
                     int red, int green, int blue, int fillAlpha, int lineAlpha) {
   }

   private final BufferAllocator buffers = new BufferAllocator(262144);
   private static RenderLayer fillLayer;
   private static RenderPipeline fillPipeline;
   private static RenderLayer lineLayer;
   private static RenderPipeline linePipeline;

   public void render(EventTrace event, List<Box> boxes) {
      if (boxes.isEmpty() || EventItemUse.world == null || EventItemUse.player == null) return;
      if (EventItemUse.gameRenderer == null || EventItemUse.gameRenderer.getCamera() == null) return;
      Vec3d camera = event.getCameraPos();
      if (camera == null) camera = EventItemUse.gameRenderer.getCamera().getCameraPos();
      if (camera == null) return;
      ensureLayers();

      Matrix4f matrix = event.getMatrixStack().peek().getPositionMatrix();
      VertexConsumerProvider.Immediate fillImmediate = VertexConsumerProvider.immediate(this.buffers);
      VertexConsumer fill = fillImmediate.getBuffer(fillLayer);
      boolean anyFill = false;
      for (Box box : boxes) {
         int alpha = clamp(box.fillAlpha());
         if (alpha <= 0) continue;
         anyFill = true;
         faces(fill, matrix,
            box.x0() - camera.x, box.y0() - camera.y, box.z0() - camera.z,
            box.x1() - camera.x, box.y1() - camera.y, box.z1() - camera.z,
            box.red(), box.green(), box.blue(), alpha);
      }
      if (anyFill) fillImmediate.draw(fillLayer);

      VertexConsumerProvider.Immediate lineImmediate = VertexConsumerProvider.immediate(this.buffers);
      VertexConsumer lines = lineImmediate.getBuffer(lineLayer);
      boolean anyLine = false;
      for (Box box : boxes) {
         int alpha = clamp(box.lineAlpha());
         if (alpha <= 0) continue;
         anyLine = true;
         edges(lines, matrix,
            box.x0() - camera.x, box.y0() - camera.y, box.z0() - camera.z,
            box.x1() - camera.x, box.y1() - camera.y, box.z1() - camera.z,
            box.red(), box.green(), box.blue(), alpha);
      }
      if (anyLine) lineImmediate.draw(lineLayer);
   }

   private static int clamp(int value) {
      return Math.max(0, Math.min(255, value));
   }

   private static void ensureLayers() {
      if (fillLayer == null) {
         fillPipeline = RenderPipelines.register(
            RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET})
               .withLocation(Identifier.of("client", "amethyst_flag_fill"))
               .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
               .withCull(false)
               .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
               .withDepthWrite(false)
               .withBlend(BlendFunction.TRANSLUCENT)
               .build()
         );
         fillLayer = RenderLayer.of("amethyst_flag_fill",
            RenderSetup.builder(fillPipeline).expectedBufferSize(262144).build());
      }
      if (lineLayer == null) {
         linePipeline = RenderPipelines.register(
            RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET})
               .withLocation(Identifier.of("client", "amethyst_flag_lines"))
               .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.DEBUG_LINES)
               .withCull(false)
               .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
               .withDepthWrite(false)
               .withBlend(BlendFunction.TRANSLUCENT)
               .build()
         );
         lineLayer = RenderLayer.of("amethyst_flag_lines",
            RenderSetup.builder(linePipeline).expectedBufferSize(131072).build());
      }
   }

   private static void faces(VertexConsumer out, Matrix4f matrix,
                             double x0, double y0, double z0,
                             double x1, double y1, double z1,
                             int r, int g, int b, int a) {
      face(out, matrix, x0, y0, z0, x1, y0, z0, x1, y0, z1, x0, y0, z1, r, g, b, a);
      face(out, matrix, x0, y1, z0, x0, y1, z1, x1, y1, z1, x1, y1, z0, r, g, b, a);
      face(out, matrix, x0, y0, z0, x0, y1, z0, x1, y1, z0, x1, y0, z0, r, g, b, a);
      face(out, matrix, x1, y0, z1, x1, y1, z1, x0, y1, z1, x0, y0, z1, r, g, b, a);
      face(out, matrix, x0, y0, z0, x0, y0, z1, x0, y1, z1, x0, y1, z0, r, g, b, a);
      face(out, matrix, x1, y0, z0, x1, y1, z0, x1, y1, z1, x1, y0, z1, r, g, b, a);
   }

   private static void face(VertexConsumer out, Matrix4f matrix,
                            double x0, double y0, double z0,
                            double x1, double y1, double z1,
                            double x2, double y2, double z2,
                            double x3, double y3, double z3,
                            int r, int g, int b, int a) {
      out.vertex(matrix, (float) x0, (float) y0, (float) z0).color(r, g, b, a);
      out.vertex(matrix, (float) x1, (float) y1, (float) z1).color(r, g, b, a);
      out.vertex(matrix, (float) x2, (float) y2, (float) z2).color(r, g, b, a);
      out.vertex(matrix, (float) x3, (float) y3, (float) z3).color(r, g, b, a);
   }

   private static void edges(VertexConsumer out, Matrix4f matrix,
                             double x0, double y0, double z0,
                             double x1, double y1, double z1,
                             int r, int g, int b, int a) {
      edge(out, matrix, x0, y0, z0, x1, y0, z0, r, g, b, a);
      edge(out, matrix, x1, y0, z0, x1, y0, z1, r, g, b, a);
      edge(out, matrix, x1, y0, z1, x0, y0, z1, r, g, b, a);
      edge(out, matrix, x0, y0, z1, x0, y0, z0, r, g, b, a);
      edge(out, matrix, x0, y1, z0, x1, y1, z0, r, g, b, a);
      edge(out, matrix, x1, y1, z0, x1, y1, z1, r, g, b, a);
      edge(out, matrix, x1, y1, z1, x0, y1, z1, r, g, b, a);
      edge(out, matrix, x0, y1, z1, x0, y1, z0, r, g, b, a);
      edge(out, matrix, x0, y0, z0, x0, y1, z0, r, g, b, a);
      edge(out, matrix, x1, y0, z0, x1, y1, z0, r, g, b, a);
      edge(out, matrix, x1, y0, z1, x1, y1, z1, r, g, b, a);
      edge(out, matrix, x0, y0, z1, x0, y1, z1, r, g, b, a);
   }

   private static void edge(VertexConsumer out, Matrix4f matrix,
                            double x0, double y0, double z0,
                            double x1, double y1, double z1,
                            int r, int g, int b, int a) {
      out.vertex(matrix, (float) x0, (float) y0, (float) z0).color(r, g, b, a).lineWidth(2.0F);
      out.vertex(matrix, (float) x1, (float) y1, (float) z1).color(r, g, b, a).lineWidth(2.0F);
   }
}
