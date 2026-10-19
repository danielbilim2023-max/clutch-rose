package dev.clutch.utils.render.mesh;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

/**
 * Surface paint chain for SDF geometry (ported from the Krispy mesh core).
 *
 * <p>A paint samples a point in space and writes a {@link SurfaceMaterialSample}.
 * Paints compose: every modifier wraps the paint it decorates, so
 * {@code SurfacePaint.of(argb).noise(...).glow(1.0F)} evaluates base colour, then
 * noise, then marks the sample emissive. Same maths and same defaults as the
 * original.</p>
 */
@Environment(EnvType.CLIENT)
public abstract class SurfacePaint {
   static final SurfacePaint DEFAULT = of(0xFFB4B4B4);

   public abstract void apply(float x, float y, float z, SurfaceMaterialSample sample);

   // --- Static factories ----------------------------------------------------

   public static SurfacePaint of(int argb) {
      return new SolidPaint(argb);
   }

   public static SurfacePaint gradient(int from, float ax, float ay, float az, int to, float bx, float by, float bz) {
      return new GradientPaint(from, ax, ay, az, to, bx, by, bz);
   }

   public static SurfacePaint vertical(int from, float bottom, int to, float top) {
      return new GradientPaint(from, 0.0F, bottom, 0.0F, to, 0.0F, top, 0.0F);
   }

   public static SurfacePaint radial(int inner, float cx, float cy, float cz, float radius, int outer) {
      return new RadialPaint(inner, cx, cy, cz, radius, outer);
   }

   public static SurfacePaint wood(int light, int dark, float ax, float ay, float az,
                                   float dx, float dy, float dz, float spacing) {
      return new WoodGrainPaint(light, dark, ax, ay, az, dx, dy, dz, spacing);
   }

   public static SurfacePaint field(ColorField3D field) {
      return new FunctionPaint(field);
   }

   // --- Composable modifiers -----------------------------------------------

   public SurfacePaint noise(int other, float frequency, float amount) {
      return new NoisePaint(this, other, frequency, amount);
   }

   public SurfacePaint grain(float frequency, float amount) {
      return new GrainPaint(this, frequency, amount);
   }

   public SurfacePaint band(int argb, float px, float py, float pz, float nx, float ny, float nz,
                            float halfWidth, float softness) {
      return new ColorBandPaint(this, argb, px, py, pz, nx, ny, nz, halfWidth, softness);
   }

   public SurfacePaint glow() {
      return this.glow(1.0F);
   }

   public SurfacePaint glow(float amount) {
      return new EmissivePaint(this, amount);
   }

   public SurfacePaint flatLight(float amount) {
      return new LightingPaint(this, clamp01(amount), Float.NaN);
   }

   public SurfacePaint occlusion(float amount) {
      return new LightingPaint(this, Float.NaN, clamp01(amount));
   }

   static float smooth(float edge0, float edge1, float value) {
      float t = (value - edge0) / (edge1 - edge0);
      t = t < 0.0F ? 0.0F : Math.min(t, 1.0F);
      return t * t * (3.0F - 2.0F * t);
   }

   private static float clamp01(float value) {
      return Math.max(0.0F, Math.min(1.0F, value));
   }

   /** Per-point colour function used by {@link #field}. */
   @FunctionalInterface
   public interface ColorField3D {
      int argb(float x, float y, float z);
   }

   // --- Implementations ----------------------------------------------------

   @Environment(EnvType.CLIENT)
   private static final class SolidPaint extends SurfacePaint {
      private final int argb;

      SolidPaint(int argb) {
         this.argb = argb;
      }

      @Override
      public void apply(float x, float y, float z, SurfaceMaterialSample sample) {
         sample.set(this.argb);
      }
   }

   @Environment(EnvType.CLIENT)
   private static final class GradientPaint extends SurfacePaint {
      private final int from;
      private final int to;
      private final float ax;
      private final float ay;
      private final float az;
      private final float dx;
      private final float dy;
      private final float dz;
      private final float inverseLengthSq;

      GradientPaint(int from, float ax, float ay, float az, int to, float bx, float by, float bz) {
         this.from = from;
         this.to = to;
         this.ax = ax;
         this.ay = ay;
         this.az = az;
         this.dx = bx - ax;
         this.dy = by - ay;
         this.dz = bz - az;
         float lengthSq = this.dx * this.dx + this.dy * this.dy + this.dz * this.dz;
         this.inverseLengthSq = lengthSq < 1.0E-8F ? 0.0F : 1.0F / lengthSq;
      }

      @Override
      public void apply(float x, float y, float z, SurfaceMaterialSample sample) {
         float t = ((x - this.ax) * this.dx + (y - this.ay) * this.dy + (z - this.az) * this.dz)
            * this.inverseLengthSq;
         t = t < 0.0F ? 0.0F : Math.min(t, 1.0F);
         sample.set(this.from);
         sample.toward(this.to, t);
      }
   }

   @Environment(EnvType.CLIENT)
   private static final class RadialPaint extends SurfacePaint {
      private final int inner;
      private final int outer;
      private final float cx;
      private final float cy;
      private final float cz;
      private final float radius;

      RadialPaint(int inner, float cx, float cy, float cz, float radius, int outer) {
         this.inner = inner;
         this.outer = outer;
         this.cx = cx;
         this.cy = cy;
         this.cz = cz;
         this.radius = Math.max(1.0E-4F, radius);
      }

      @Override
      public void apply(float x, float y, float z, SurfaceMaterialSample sample) {
         float dx = x - this.cx;
         float dy = y - this.cy;
         float dz = z - this.cz;
         float distance = (float) Math.sqrt(dx * dx + dy * dy + dz * dz) / this.radius;
         sample.set(this.inner);
         sample.toward(this.outer, distance < 0.0F ? 0.0F : Math.min(distance, 1.0F));
      }
   }

   @Environment(EnvType.CLIENT)
   private static final class WoodGrainPaint extends SurfacePaint {
      private final int light;
      private final int dark;
      private final float ax;
      private final float ay;
      private final float az;
      private final float dx;
      private final float dy;
      private final float dz;
      private final float spacing;

      WoodGrainPaint(int light, int dark, float ax, float ay, float az,
                     float dx, float dy, float dz, float spacing) {
         this.light = light;
         this.dark = dark;
         this.ax = ax;
         this.ay = ay;
         this.az = az;
         float length = (float) Math.sqrt(dx * dx + dy * dy + dz * dz);
         this.dx = length < 1.0E-6F ? 0.0F : dx / length;
         this.dy = length < 1.0E-6F ? 1.0F : dy / length;
         this.dz = length < 1.0E-6F ? 0.0F : dz / length;
         this.spacing = Math.max(0.05F, spacing);
      }

      @Override
      public void apply(float x, float y, float z, SurfaceMaterialSample sample) {
         float rx = x - this.ax;
         float ry = y - this.ay;
         float rz = z - this.az;
         float along = rx * this.dx + ry * this.dy + rz * this.dz;
         float px = rx - this.dx * along;
         float py = ry - this.dy * along;
         float pz = rz - this.dz * along;
         float radial = (float) Math.sqrt(px * px + py * py + pz * pz);
         float inverseSpacing = 1.0F / this.spacing;
         float wobble = PerlinNoise.fbm(
            px * 0.30F + along * 0.021F,
            py * 0.30F + along * 0.017F,
            pz * 0.30F + along * 0.013F, 2);
         float rings = PerlinNoise.fbm(
            px * inverseSpacing * 1.6F + wobble,
            py * inverseSpacing * 1.6F + along * 0.045F,
            pz * inverseSpacing * 1.6F - wobble, 3);
         float ring = radial * inverseSpacing + wobble * 2.2F;
         float fraction = ring - (float) Math.floor(ring);
         float vein = smooth(0.70F, 0.85F, fraction) * (1.0F - smooth(0.88F, 1.0F, fraction));
         float shade = 0.18F + rings * 0.9F + vein * 0.22F;
         sample.set(this.light);
         sample.toward(this.dark, shade < 0.0F ? 0.0F : Math.min(shade, 1.0F));
      }
   }

   @Environment(EnvType.CLIENT)
   private static final class FunctionPaint extends SurfacePaint {
      private final ColorField3D field;

      FunctionPaint(ColorField3D field) {
         this.field = field;
      }

      @Override
      public void apply(float x, float y, float z, SurfaceMaterialSample sample) {
         sample.set(this.field.argb(x, y, z));
      }
   }

   @Environment(EnvType.CLIENT)
   private static final class NoisePaint extends SurfacePaint {
      private final SurfacePaint base;
      private final int other;
      private final float frequency;
      private final float amount;

      NoisePaint(SurfacePaint base, int other, float frequency, float amount) {
         this.base = base;
         this.other = other;
         this.frequency = 1.0F / Math.max(0.01F, frequency);
         this.amount = amount;
      }

      @Override
      public void apply(float x, float y, float z, SurfaceMaterialSample sample) {
         this.base.apply(x, y, z, sample);
         float noise = PerlinNoise.fbm(x * this.frequency, y * this.frequency, z * this.frequency, 3) * 1.6F + 0.5F;
         float blend = (noise < 0.0F ? 0.0F : Math.min(noise, 1.0F)) * this.amount;
         float glow = sample.glow;
         sample.toward(this.other, blend);
         sample.glow = glow;
      }
   }

   @Environment(EnvType.CLIENT)
   private static final class GrainPaint extends SurfacePaint {
      private final SurfacePaint base;
      private final float frequency;
      private final float amount;

      GrainPaint(SurfacePaint base, float frequency, float amount) {
         this.base = base;
         this.frequency = 1.0F / Math.max(0.01F, frequency);
         this.amount = amount;
      }

      @Override
      public void apply(float x, float y, float z, SurfaceMaterialSample sample) {
         this.base.apply(x, y, z, sample);
         float scale = 1.0F + PerlinNoise.fbm(x * this.frequency, y * this.frequency, z * this.frequency, 2)
            * 2.0F * this.amount;
         sample.r *= scale;
         sample.g *= scale;
         sample.b *= scale;
      }
   }

   @Environment(EnvType.CLIENT)
   private static final class ColorBandPaint extends SurfacePaint {
      private final SurfacePaint base;
      private final int argb;
      private final float px;
      private final float py;
      private final float pz;
      private final float nx;
      private final float ny;
      private final float nz;
      private final float half;
      private final float soft;

      ColorBandPaint(SurfacePaint base, int argb, float px, float py, float pz,
                     float nx, float ny, float nz, float half, float soft) {
         this.base = base;
         this.argb = argb;
         this.px = px;
         this.py = py;
         this.pz = pz;
         float length = (float) Math.sqrt(nx * nx + ny * ny + nz * nz);
         this.nx = length < 1.0E-6F ? 0.0F : nx / length;
         this.ny = length < 1.0E-6F ? 1.0F : ny / length;
         this.nz = length < 1.0E-6F ? 0.0F : nz / length;
         this.half = half;
         this.soft = Math.max(0.001F, soft);
      }

      @Override
      public void apply(float x, float y, float z, SurfaceMaterialSample sample) {
         this.base.apply(x, y, z, sample);
         float distance = Math.abs((x - this.px) * this.nx + (y - this.py) * this.ny + (z - this.pz) * this.nz);
         float coverage = 1.0F - smooth(this.half, this.half + this.soft, distance);
         if (coverage > 0.0F) {
            float glow = sample.glow;
            sample.toward(this.argb, coverage * ((float) (this.argb >>> 24) / 255.0F));
            sample.glow = glow;
         }
      }
   }

   @Environment(EnvType.CLIENT)
   private static final class EmissivePaint extends SurfacePaint {
      private final SurfacePaint base;
      private final float amount;

      EmissivePaint(SurfacePaint base, float amount) {
         this.base = base;
         this.amount = amount;
      }

      @Override
      public void apply(float x, float y, float z, SurfaceMaterialSample sample) {
         this.base.apply(x, y, z, sample);
         sample.glow = this.amount;
      }
   }

   @Environment(EnvType.CLIENT)
   private static final class LightingPaint extends SurfacePaint {
      private final SurfacePaint base;
      private final float flat;
      private final float occlusion;

      LightingPaint(SurfacePaint base, float flat, float occlusion) {
         this.base = base;
         this.flat = flat;
         this.occlusion = occlusion;
      }

      @Override
      public void apply(float x, float y, float z, SurfaceMaterialSample sample) {
         this.base.apply(x, y, z, sample);
         // NaN means "leave this channel alone" (mirrors the original's sentinel).
         if (this.flat == this.flat) {
            sample.flat = this.flat;
            sample.flatWeight = 1.0F;
         }
         if (this.occlusion == this.occlusion) {
            sample.occlusion = this.occlusion;
            sample.occlusionWeight = 1.0F;
         }
      }
   }
}
