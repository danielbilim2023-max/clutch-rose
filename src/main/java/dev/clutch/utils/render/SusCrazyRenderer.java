package dev.clutch.utils.render;

import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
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
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import dev.clutch.event.impl.EventTrace;
import dev.clutch.utils.IMinecraft;

/**
 * Sus-only crazy layer drawn over flagged chunks: corner light beams, an
 * expanding ground shockwave, a spinning tilted moon circle with orbiting
 * moons and spokes, plus rising spark motes. Same no-fog, no-depth-test
 * treatment as the flag plates so it shows through walls and underwater.
 */
@Environment(EnvType.CLIENT)
public final class SusCrazyRenderer implements IMinecraft {
   private SusCrazyRenderer() {
   }

   private static RenderLayer lineLayerCache;
   private static RenderLayer LINE_LAYER() {
      if (lineLayerCache == null) {
         lineLayerCache = RenderLayer.of(
            "sus_crazy_lines",
            RenderSetup.builder(LINE_PIPELINE()).expectedBufferSize(65536).build()
         );
      }
      return lineLayerCache;
   }

   private static RenderPipeline linePipelineCache;
   private static RenderPipeline LINE_PIPELINE() {
      if (linePipelineCache == null) {
         linePipelineCache = RenderPipelines.register(
            RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET})
               .withLocation(Identifier.of("client", "sus_crazy_lines"))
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

   private static final BufferAllocator ALLOC = new BufferAllocator(131072);

   public static void render(EventTrace event, List<ChunkPos> flagged, float renderY,
         int packedRgb, int alphaVal, Frustum frustum, Vec3d cameraPos) {
      if (flagged == null || flagged.isEmpty()) return;
      if (EventItemUse.world == null || EventItemUse.player == null) return;
      int cr = packedRgb >> 16 & 255;
      int cg = packedRgb >> 8 & 255;
      int cb = packedRgb & 255;
      int alpha = Math.max(20, Math.min(255, alphaVal));
      double time = System.nanoTime() / 1.0E9;

      Immediate immediate = VertexConsumerProvider.immediate(ALLOC);
      Matrix4f matrix = event.getMatrixStack().peek().getPositionMatrix();
      VertexConsumer out = immediate.getBuffer(LINE_LAYER());

      int drawn = 0;
      for (ChunkPos pos : flagged) {
         if (pos == null) continue;
         if (drawn >= 16) break;
         double wx = pos.getStartX();
         double wz = pos.getStartZ();
         double dx = wx + 8.0 - cameraPos.x;
         double dz = wz + 8.0 - cameraPos.z;
         if (dx * dx + dz * dz > 128.0 * 128.0) continue;
         if (frustum != null && !frustum.isVisible(new Box(wx, renderY - 2.0, wz, wx + 16.0, renderY + 30.0, wz + 16.0))) continue;
         float x0 = (float) (wx - cameraPos.x);
         float z0 = (float) (wz - cameraPos.z);
         float yB = (float) (renderY - cameraPos.y);
         long seed = ((long) pos.x << 32) | (pos.z & 0xffffffffL);
         float phase = rnd(seed, 1);
         drawChunk(out, matrix, x0, yB, z0, seed, cr, cg, cb, alpha, time, phase);
         drawn++;
      }
      immediate.draw(LINE_LAYER());
   }

   private static void drawChunk(VertexConsumer out, Matrix4f m, float x0, float yB, float z0,
         long seed, int cr, int cg, int cb, int alpha, double time, float phase) {
      float cx = x0 + 8.0f;
      float cz = z0 + 8.0f;

      // 1. Corner light beams + bright core beam.
      int beamA = Math.max(20, alpha / 4);
      float top = yB + 26.0f;
      seg(out, m, x0, yB, z0, x0, top, z0, cr, cg, cb, beamA);
      seg(out, m, x0 + 16.0f, yB, z0, x0 + 16.0f, top, z0, cr, cg, cb, beamA);
      seg(out, m, x0, yB, z0 + 16.0f, x0, top, z0 + 16.0f, cr, cg, cb, beamA);
      seg(out, m, x0 + 16.0f, yB, z0 + 16.0f, x0 + 16.0f, top, z0 + 16.0f, cr, cg, cb, beamA);
      seg(out, m, cx, yB, cz, cx, top, cz, 255, 255, 255, beamA / 2);

      // 2. Expanding ground shockwave.
      float wt = (float) ((time * 0.55 + phase) % 1.0);
      float wr = 3.0f + wt * 11.0f;
      circle(out, m, cx, yB + 0.15f, cz, wr, 40, cr, cg, cb, (int) ((1.0f - wt) * alpha * 0.7f));

      // 3. Spinning moon circle: tilted outer ring + reverse white inner ring.
      float bob = (float) Math.sin(time * 1.6 + phase * 6.2832f) * 0.9f;
      float ringY = yB + 5.0f + bob;
      float spin = (float) (time * 1.1 + phase * 6.2832f);
      tiltedRing(out, m, cx, ringY, cz, 6.0f, spin, 0.3f, 44, cr, cg, cb, alpha);
      tiltedRing(out, m, cx, ringY, cz, 3.8f, -spin * 1.4f, -0.3f, 36, 255, 255, 255, alpha / 2);

      // 4. Spokes on the outer ring.
      for (int k = 0; k < 6; k++) {
         float a = spin + k * 1.0472f;
         float px = cx + (float) Math.cos(a) * 6.0f;
         float pz = cz + (float) Math.sin(a) * 6.0f;
         float py = ringY + (float) Math.sin(a) * 6.0f * 0.3f;
         seg(out, m, cx, ringY, cz, px, py, pz, 255, 255, 255, alpha / 3);
      }

      // 5. Three orbiting moons: colored shell + white core diamonds.
      for (int k = 0; k < 3; k++) {
         float a = spin + k * 2.0944f;
         float mx = cx + (float) Math.cos(a) * 6.0f;
         float mz = cz + (float) Math.sin(a) * 6.0f;
         float my = ringY + (float) Math.sin(a) * 6.0f * 0.3f;
         diamond(out, m, mx, my, mz, 0.85f, cr, cg, cb, alpha / 2);
         diamond(out, m, mx, my, mz, 0.45f, 255, 255, 255, alpha);
      }

      // 6. Rising spark motes.
      for (int i = 0; i < 10; i++) {
         float speed = 0.16f + rnd(seed, 10 + i) * 0.16f;
         float cycle = (float) ((time * speed + rnd(seed, 30 + i)) % 1.0);
         float mx = x0 + rnd(seed, 50 + i) * 16.0f;
         float mz = z0 + rnd(seed, 70 + i) * 16.0f;
         float my = yB + 0.5f + cycle * 20.0f;
         int moteA = (int) ((1.0f - cycle) * alpha * 0.85f);
         if (i % 3 == 0) {
            seg(out, m, mx, my, mz, mx, my + 0.9f, mz, 255, 255, 255, moteA);
         } else {
            seg(out, m, mx, my, mz, mx, my + 0.9f, mz, cr, cg, cb, moteA);
         }
      }
   }

   private static void seg(VertexConsumer b, Matrix4f m,
         float x1, float y1, float z1, float x2, float y2, float z2,
         int r, int g, int bl, int a) {
      b.vertex(m, x1, y1, z1).color(r, g, bl, a);
      b.vertex(m, x2, y2, z2).color(r, g, bl, a);
   }

   private static void circle(VertexConsumer b, Matrix4f m, float cx, float y, float cz,
         float radius, int steps, int r, int g, int bl, int a) {
      if (a <= 0 || radius <= 0.0f) return;
      float prevX = cx + radius;
      float prevZ = cz;
      for (int i = 1; i <= steps; i++) {
         float ang = i * 6.2832f / steps;
         float x = cx + (float) Math.cos(ang) * radius;
         float z = cz + (float) Math.sin(ang) * radius;
         seg(b, m, prevX, y, prevZ, x, y, z, r, g, bl, a);
         prevX = x;
         prevZ = z;
      }
   }

   private static void tiltedRing(VertexConsumer b, Matrix4f m, float cx, float y, float cz,
         float radius, float spin, float tilt, int steps, int r, int g, int bl, int a) {
      if (a <= 0 || radius <= 0.0f) return;
      float prevX = cx + (float) Math.cos(spin) * radius;
      float prevZ = cz + (float) Math.sin(spin) * radius;
      float prevY = y + (float) Math.sin(spin) * radius * tilt;
      for (int i = 1; i <= steps; i++) {
         float ang = spin + i * 6.2832f / steps;
         float x = cx + (float) Math.cos(ang) * radius;
         float z = cz + (float) Math.sin(ang) * radius;
         float yy = y + (float) Math.sin(ang) * radius * tilt;
         seg(b, m, prevX, prevY, prevZ, x, yy, z, r, g, bl, a);
         prevX = x;
         prevZ = z;
         prevY = yy;
      }
   }

   private static void diamond(VertexConsumer b, Matrix4f m, float x, float y, float z,
         float s, int r, int g, int bl, int a) {
      if (a <= 0) return;
      seg(b, m, x - s, y, z, x, y, z - s, r, g, bl, a);
      seg(b, m, x, y, z - s, x + s, y, z, r, g, bl, a);
      seg(b, m, x + s, y, z, x, y, z + s, r, g, bl, a);
      seg(b, m, x, y, z + s, x - s, y, z, r, g, bl, a);
      seg(b, m, x, y - s * 1.4f, z, x, y + s * 1.4f, z, r, g, bl, a);
   }

   private static long mix(long h) {
      h ^= h >>> 33;
      h *= 0xff51afd7ed558ccdL;
      h ^= h >>> 33;
      h *= 0xc4ceb9fe1a85ec53L;
      h ^= h >>> 33;
      return h;
   }

   private static float rnd(long seed, int salt) {
      long h = mix(seed + salt * 0x9E3779B97F4A7C15L);
      return ((h >>> 42) & 1023L) / 1023.0f;
   }
}
