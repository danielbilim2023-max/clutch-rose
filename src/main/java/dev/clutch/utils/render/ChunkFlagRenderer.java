package dev.clutch.utils.render;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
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
import dev.clutch.event.impl.EventTrace;
import dev.clutch.utils.IMinecraft;

/**
 * Aespirah-style animated chunk flag renderer, shared by every chunk finder.
 * Each finder owns one instance, feeds it its flagged chunk rects every
 * world-render frame with its own color/opacity/height, and the boxes ease
 * toward their targets exactly like the original Aespirah plates.
 */
@Environment(EnvType.CLIENT)
public final class ChunkFlagRenderer implements IMinecraft {
   private static final double ANIM_SPEED = 4.0;

   private final BufferAllocator bufferAllocator = new BufferAllocator(262144);
   private final List<AnimatedBox> boxes = new ArrayList<>();
   private long lastFrameTime;

   // Dedicated layer: no fog snippet (water fog can't fade the plates out)
   // and no depth test (flags stay visible through terrain, like the other ESPs).
   private static RenderLayer flagLayerCache;
   private static RenderLayer FLAG_LAYER() {
      if (flagLayerCache == null) {
         flagLayerCache = RenderLayer.of(
            "clutch_flag_chunk",
            RenderSetup.builder(FLAG_PIPELINE()).expectedBufferSize(131072).build()
         );
      }
      return flagLayerCache;
   }

   private static RenderPipeline flagPipelineCache;
   private static RenderPipeline FLAG_PIPELINE() {
      if (flagPipelineCache == null) {
         flagPipelineCache = RenderPipelines.register(
            RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET})
               .withLocation(Identifier.of("client", "clutch_flag_chunk"))
               .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
               .withCull(false)
               .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
               .withDepthWrite(false)
               .withBlend(BlendFunction.LIGHTNING)
               .build()
         );
      }
      return flagPipelineCache;
   }

   public record ChunkRect(double x0, double z0, double x1, double z1) {
   }

   public void render(EventTrace event, List<ChunkRect> rects, int packedRgb, float opacity01, double y0, double y1) {
      if (EventItemUse.world == null || EventItemUse.player == null) return;
      if (EventItemUse.gameRenderer == null || EventItemUse.gameRenderer.getCamera() == null) return;

      long now = System.nanoTime();
      double delta = this.lastFrameTime == 0L ? 0.016 : Math.min(0.1, (now - this.lastFrameTime) / 1.0E9);
      this.lastFrameTime = now;
      this.sync(rects);

      Immediate immediate = VertexConsumerProvider.immediate(this.bufferAllocator);
      Matrix4f matrix = event.getMatrixStack().peek().getPositionMatrix();
      Vec3d cameraPos = EventItemUse.gameRenderer.getCamera().getCameraPos();
      VertexConsumer consumer = immediate.getBuffer(FLAG_LAYER());
      int r = packedRgb >> 16 & 255;
      int g = packedRgb >> 8 & 255;
      int b = packedRgb & 255;
      float opacity = Math.max(0.0f, Math.min(1.0f, opacity01));

      Iterator<AnimatedBox> it = this.boxes.iterator();
      while (it.hasNext()) {
         AnimatedBox box = it.next();
         box.update(delta);
         if (box.dead) {
            it.remove();
            continue;
         }
         int a = (int) (Math.max(0.0, Math.min(1.0, box.alpha)) * opacity * 255.0);
         drawBoxFaces(consumer, matrix,
            (float) (box.currX1 - cameraPos.x), (float) (y0 - cameraPos.y), (float) (box.currZ1 - cameraPos.z),
            (float) (box.currX2 - cameraPos.x), (float) (y1 - cameraPos.y), (float) (box.currZ2 - cameraPos.z),
            r, g, b, a);
      }
      immediate.draw(FLAG_LAYER());
   }

   public void clear() {
      this.boxes.clear();
      this.lastFrameTime = 0L;
   }

   private void sync(List<ChunkRect> rects) {
      for (AnimatedBox box : this.boxes) {
         box.targetAlpha = 0.0;
      }
      for (ChunkRect region : rects) {
         double x1 = region.x0();
         double z1 = region.z0();
         double x2 = region.x1();
         double z2 = region.z1();
         AnimatedBox bestBox = null;
         double minSqDist = Double.MAX_VALUE;
         for (AnimatedBox box : this.boxes) {
            if (box.targetAlpha > 0.0) continue;
            double dx = (box.targetX1 + box.targetX2) / 2.0 - (x1 + x2) / 2.0;
            double dz = (box.targetZ1 + box.targetZ2) / 2.0 - (z1 + z2) / 2.0;
            double sqDist = dx * dx + dz * dz;
            if (sqDist >= minSqDist) continue;
            minSqDist = sqDist;
            bestBox = box;
         }
         if (bestBox != null && minSqDist < 10000.0) {
            bestBox.targetX1 = x1;
            bestBox.targetZ1 = z1;
            bestBox.targetX2 = x2;
            bestBox.targetZ2 = z2;
            bestBox.targetAlpha = 1.0;
            continue;
         }
         AnimatedBox newBox = new AnimatedBox(x1, z1, x2, z2);
         newBox.targetAlpha = 1.0;
         this.boxes.add(newBox);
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

   private static final class AnimatedBox {
      double currX1, currZ1, currX2, currZ2;
      double targetX1, targetZ1, targetX2, targetZ2;
      double alpha = 0.0;
      double targetAlpha = 1.0;
      boolean dead = false;

      AnimatedBox(double x1, double z1, double x2, double z2) {
         this.currX1 = x1;
         this.currZ1 = z1;
         this.currX2 = x2;
         this.currZ2 = z2;
         this.targetX1 = x1;
         this.targetZ1 = z1;
         this.targetX2 = x2;
         this.targetZ2 = z2;
      }

      void update(double dt) {
         double factor = 1.0 - Math.exp(-ANIM_SPEED * dt);
         this.currX1 += (this.targetX1 - this.currX1) * factor;
         this.currZ1 += (this.targetZ1 - this.currZ1) * factor;
         this.currX2 += (this.targetX2 - this.currX2) * factor;
         this.currZ2 += (this.targetZ2 - this.currZ2) * factor;
         this.alpha += (this.targetAlpha - this.alpha) * factor;
         if (this.targetAlpha == 0.0 && this.alpha < 0.01) {
            this.dead = true;
         }
      }
   }
}
