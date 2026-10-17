package dev.clutch.utils.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.awt.Color;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;
import org.joml.Vector3f;
import org.lwjgl.opengl.GL11;

/** Shared per-frame world overlay buffers matching the supplied backup renderer. */
public final class Render3DUtils {
   public static final int FACE_DOWN = 1;
   public static final int FACE_UP = 1 << 1;
   public static final int FACE_NORTH = 1 << 2;
   public static final int FACE_SOUTH = 1 << 3;
   public static final int FACE_WEST = 1 << 4;
   public static final int FACE_EAST = 1 << 5;

   private static Render3DUtils frame;
   private static RenderLayer storageFilledBoxLayer;
   private static RenderLayer storageLineLayer;

   private static RenderLayer storageFilledBoxLayer() {
      if (storageFilledBoxLayer == null) {
         RenderPipeline pipeline = RenderPipelines.register(
            RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET})
               .withLocation(Identifier.of("clutch", "storage_esp_filled"))
               .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
               .withCull(false)
               .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
               .withDepthWrite(false)
               .withBlend(BlendFunction.TRANSLUCENT)
               .build()
         );
         storageFilledBoxLayer = RenderLayer.of("clutch_storage_esp_filled",
            RenderSetup.builder(pipeline).expectedBufferSize(131072).build());
      }
      return storageFilledBoxLayer;
   }

   private static RenderLayer storageLineLayer() {
      if (storageLineLayer == null) {
         RenderPipeline pipeline = RenderPipelines.register(
            RenderPipeline.builder(new Snippet[]{RenderPipelines.RENDERTYPE_LINES_SNIPPET})
               .withLocation(Identifier.of("clutch", "storage_esp_lines"))
               .withCull(false)
               .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
               .withDepthWrite(false)
               .build()
         );
         storageLineLayer = RenderLayer.of("clutch_storage_esp_lines",
            RenderSetup.builder(pipeline).expectedBufferSize(131072).build());
      }
      return storageLineLayer;
   }

   public static Render3DUtils frameBegin(MatrixStack matrices) {
      frame = new Render3DUtils(matrices);
      return frame;
   }

   public static void frameEnd() {
      if (frame != null) {
         frame.flush();
         frame = null;
      }
   }

   public static Render3DUtils getFrame() {
      return frame;
   }

   private final MatrixStack matrices;
   private final BufferAllocator fillAllocator;
   private final VertexConsumerProvider.Immediate fillImmediate;
   private final BufferAllocator lineAllocator;
   private final VertexConsumerProvider.Immediate lineImmediate;
   private boolean hasFill;
   private boolean hasLines;
   private boolean closed;

   public Render3DUtils(MatrixStack matrices) {
      this.matrices = matrices;
      this.fillAllocator = new BufferAllocator(1 << 20);
      this.fillImmediate = VertexConsumerProvider.immediate(this.fillAllocator);
      this.lineAllocator = new BufferAllocator(1 << 20);
      this.lineImmediate = VertexConsumerProvider.immediate(this.lineAllocator);
   }

   public void renderFilledBox(double x1, double y1, double z1,
                               double x2, double y2, double z2, int argb) {
      this.renderFilledBox(x1, y1, z1, x2, y2, z2, argb, RenderLayers.debugFilledBox());
   }

   public void renderStorageFilledBox(double x1, double y1, double z1,
                                      double x2, double y2, double z2, int argb) {
      this.renderFilledBox(x1, y1, z1, x2, y2, z2, argb, storageFilledBoxLayer());
   }

   public void renderStorageFilledBox(double x1, double y1, double z1,
                                      double x2, double y2, double z2, int argb, int skipFaces) {
      this.renderFilledBox(x1, y1, z1, x2, y2, z2, argb, skipFaces, storageFilledBoxLayer());
   }

   private void renderFilledBox(double x1, double y1, double z1,
                               double x2, double y2, double z2, int argb, RenderLayer layer) {
      MatrixStack.Entry entry = this.matrices.peek();
      VertexConsumer buffer = this.fillImmediate.getBuffer(layer);
      float fx1 = (float) x1, fy1 = (float) y1, fz1 = (float) z1;
      float fx2 = (float) x2, fy2 = (float) y2, fz2 = (float) z2;

      buffer.vertex(entry, fx1, fy1, fz1).color(argb);
      buffer.vertex(entry, fx2, fy1, fz1).color(argb);
      buffer.vertex(entry, fx2, fy1, fz2).color(argb);
      buffer.vertex(entry, fx1, fy1, fz2).color(argb);
      buffer.vertex(entry, fx1, fy2, fz1).color(argb);
      buffer.vertex(entry, fx1, fy2, fz2).color(argb);
      buffer.vertex(entry, fx2, fy2, fz2).color(argb);
      buffer.vertex(entry, fx2, fy2, fz1).color(argb);
      buffer.vertex(entry, fx1, fy1, fz1).color(argb);
      buffer.vertex(entry, fx1, fy2, fz1).color(argb);
      buffer.vertex(entry, fx2, fy2, fz1).color(argb);
      buffer.vertex(entry, fx2, fy1, fz1).color(argb);
      buffer.vertex(entry, fx2, fy1, fz2).color(argb);
      buffer.vertex(entry, fx2, fy2, fz2).color(argb);
      buffer.vertex(entry, fx1, fy2, fz2).color(argb);
      buffer.vertex(entry, fx1, fy1, fz2).color(argb);
      buffer.vertex(entry, fx1, fy1, fz2).color(argb);
      buffer.vertex(entry, fx1, fy2, fz2).color(argb);
      buffer.vertex(entry, fx1, fy2, fz1).color(argb);
      buffer.vertex(entry, fx1, fy1, fz1).color(argb);
      buffer.vertex(entry, fx2, fy1, fz1).color(argb);
      buffer.vertex(entry, fx2, fy2, fz1).color(argb);
      buffer.vertex(entry, fx2, fy2, fz2).color(argb);
      buffer.vertex(entry, fx2, fy1, fz2).color(argb);
      this.hasFill = true;
   }

   public void renderFilledBox(double x1, double y1, double z1,
                               double x2, double y2, double z2, int argb, int skipFaces) {
      this.renderFilledBox(x1, y1, z1, x2, y2, z2, argb, skipFaces, RenderLayers.debugFilledBox());
   }

   private void renderFilledBox(double x1, double y1, double z1,
                                double x2, double y2, double z2, int argb, int skipFaces, RenderLayer layer) {
      if (skipFaces == 0b111111) return;
      MatrixStack.Entry entry = this.matrices.peek();
      VertexConsumer buffer = this.fillImmediate.getBuffer(layer);
      float fx1 = (float) x1, fy1 = (float) y1, fz1 = (float) z1;
      float fx2 = (float) x2, fy2 = (float) y2, fz2 = (float) z2;
      if ((skipFaces & FACE_DOWN) == 0) {
         buffer.vertex(entry, fx1, fy1, fz1).color(argb);
         buffer.vertex(entry, fx2, fy1, fz1).color(argb);
         buffer.vertex(entry, fx2, fy1, fz2).color(argb);
         buffer.vertex(entry, fx1, fy1, fz2).color(argb);
      }
      if ((skipFaces & FACE_UP) == 0) {
         buffer.vertex(entry, fx1, fy2, fz1).color(argb);
         buffer.vertex(entry, fx1, fy2, fz2).color(argb);
         buffer.vertex(entry, fx2, fy2, fz2).color(argb);
         buffer.vertex(entry, fx2, fy2, fz1).color(argb);
      }
      if ((skipFaces & FACE_NORTH) == 0) {
         buffer.vertex(entry, fx1, fy1, fz1).color(argb);
         buffer.vertex(entry, fx1, fy2, fz1).color(argb);
         buffer.vertex(entry, fx2, fy2, fz1).color(argb);
         buffer.vertex(entry, fx2, fy1, fz1).color(argb);
      }
      if ((skipFaces & FACE_SOUTH) == 0) {
         buffer.vertex(entry, fx2, fy1, fz2).color(argb);
         buffer.vertex(entry, fx2, fy2, fz2).color(argb);
         buffer.vertex(entry, fx1, fy2, fz2).color(argb);
         buffer.vertex(entry, fx1, fy1, fz2).color(argb);
      }
      if ((skipFaces & FACE_WEST) == 0) {
         buffer.vertex(entry, fx1, fy1, fz2).color(argb);
         buffer.vertex(entry, fx1, fy2, fz2).color(argb);
         buffer.vertex(entry, fx1, fy2, fz1).color(argb);
         buffer.vertex(entry, fx1, fy1, fz1).color(argb);
      }
      if ((skipFaces & FACE_EAST) == 0) {
         buffer.vertex(entry, fx2, fy1, fz1).color(argb);
         buffer.vertex(entry, fx2, fy2, fz1).color(argb);
         buffer.vertex(entry, fx2, fy2, fz2).color(argb);
         buffer.vertex(entry, fx2, fy1, fz2).color(argb);
      }
      this.hasFill = true;
   }

   public void renderLine(int argb, double fx, double fy, double fz,
                          double tx, double ty, double tz, float width) {
      this.renderLine(argb, fx, fy, fz, tx, ty, tz, width, RenderLayers.lines());
   }

   public void renderStorageLine(int argb, double fx, double fy, double fz,
                                 double tx, double ty, double tz, float width) {
      this.renderLine(argb, fx, fy, fz, tx, ty, tz, width, storageLineLayer());
   }

   private void renderLine(int argb, double fx, double fy, double fz,
                           double tx, double ty, double tz, float width, RenderLayer layer) {
      // Let homogeneous clipping trim the segment instead of dropping targets behind the camera.
      MatrixStack.Entry entry = this.matrices.peek();
      VertexConsumer consumer = this.lineImmediate.getBuffer(layer);
      Vector3f direction = new Vector3f((float) (tx - fx), (float) (ty - fy), (float) (tz - fz)).normalize();
      float lineWidth = Math.max(1.0F, width);
      consumer.vertex(entry, (float) fx, (float) fy, (float) fz).color(argb).normal(entry, direction).lineWidth(lineWidth);
      consumer.vertex(entry, (float) tx, (float) ty, (float) tz).color(argb).normal(entry, direction).lineWidth(lineWidth);
      this.hasLines = true;
   }

   public void renderLine(Color color, Vec3d from, Vec3d to, float width) {
      int argb = (color.getAlpha() << 24) | (color.getRed() << 16) | (color.getGreen() << 8) | color.getBlue();
      MatrixStack.Entry entry = this.matrices.peek();
      VertexConsumer consumer = this.lineImmediate.getBuffer(RenderLayers.lines());
      Vector3f direction = new Vector3f((float) (to.x - from.x), (float) (to.y - from.y),
         (float) (to.z - from.z)).normalize();
      float lineWidth = Math.max(1.0F, width);
      consumer.vertex(entry, (float) from.x, (float) from.y, (float) from.z)
         .color(argb).normal(entry, direction).lineWidth(lineWidth);
      consumer.vertex(entry, (float) to.x, (float) to.y, (float) to.z)
         .color(argb).normal(entry, direction).lineWidth(lineWidth);
      this.hasLines = true;
   }

   public void flush() {
      if (this.closed) return;
      boolean wasBlend = GL11.glIsEnabled(GL11.GL_BLEND);
      boolean wasDepth = GL11.glIsEnabled(GL11.GL_DEPTH_TEST);
      boolean wasDepthMask = GL11.glGetBoolean(GL11.GL_DEPTH_WRITEMASK);
      GpuBufferSlice oldFog = null;
      try {
         GpuBuffer emptyBuffer = FogHelper.emptyFogBuffer;
         if (emptyBuffer != null && !emptyBuffer.isClosed()) {
            oldFog = RenderSystem.getShaderFog();
            RenderSystem.setShaderFog(emptyBuffer.slice(0L, emptyBuffer.size()));
         }
      } catch (RuntimeException ignored) {
      }

      try {
         GL11.glEnable(GL11.GL_BLEND);
         GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);
         GL11.glDisable(GL11.GL_DEPTH_TEST);
         GL11.glDepthMask(false);
         if (this.hasFill) this.fillImmediate.draw();
         if (this.hasLines) this.lineImmediate.draw();
      } finally {
         if (oldFog != null) {
            try {
               RenderSystem.setShaderFog(oldFog);
            } catch (RuntimeException ignored) {
            }
         }
         GL11.glDepthMask(wasDepthMask);
         if (wasDepth) GL11.glEnable(GL11.GL_DEPTH_TEST);
         else GL11.glDisable(GL11.GL_DEPTH_TEST);
         if (wasBlend) GL11.glEnable(GL11.GL_BLEND);
         else GL11.glDisable(GL11.GL_BLEND);
         this.fillAllocator.close();
         this.lineAllocator.close();
         this.closed = true;
      }
   }
}
