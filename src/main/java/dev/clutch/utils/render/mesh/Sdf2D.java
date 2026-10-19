package dev.clutch.utils.render.mesh;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

/**
 * 2D signed-distance shapes (ported from the Krispy mesh core).
 *
 * <p>Every shape exposes {@link #distance(float, float)} plus an analytic bounding
 * box. Shapes compose through the instance methods ({@code move}, {@code rotate},
 * {@code scale}, {@code union}, {@code subtract}, {@code intersect}, {@code inflate},
 * {@code outline}, {@code mirrorX}) and the smoothing parameter {@code k} on the
 * boolean/union operators. Typical use: {@code Sdf2D.circle(0,0,10).outline(2).move(x,y)}
 * then rasterise or extrude it.</p>
 */
@Environment(EnvType.CLIENT)
public abstract class Sdf2D {
   static final float FAR = 100000.0F;
   float minX = -100000.0F;
   float minY = -100000.0F;
   float maxX = 100000.0F;
   float maxY = 100000.0F;

   protected Sdf2D() {
   }

   public abstract float distance(float x, float y);

   protected final void bounds(float x0, float y0, float x1, float y1) {
      this.minX = Math.min(x0, x1);
      this.minY = Math.min(y0, y1);
      this.maxX = Math.max(x0, x1);
      this.maxY = Math.max(y0, y1);
   }

   public final float minX() {
      return this.minX;
   }

   public final float minY() {
      return this.minY;
   }

   public final float maxX() {
      return this.maxX;
   }

   public final float maxY() {
      return this.maxY;
   }

   // --- Factories -----------------------------------------------------------

   public static Sdf2D circle(float cx, float cy, float radius) {
      return new CircleSdf2D(cx, cy, radius);
   }

   public static Sdf2D ellipse(float cx, float cy, float rx, float ry) {
      return new EllipseSdf2D(cx, cy, rx, ry);
   }

   public static Sdf2D box(float cx, float cy, float halfWidth, float halfHeight, float radius) {
      return new RoundedBoxSdf2D(cx, cy, halfWidth, halfHeight, radius);
   }

   public static Sdf2D line(float ax, float ay, float bx, float by, float thickness) {
      return new TaperedLineSdf2D(ax, ay, thickness * 0.5F, bx, by, thickness * 0.5F);
   }

   public static Sdf2D taper(float ax, float ay, float startThickness, float bx, float by, float endThickness) {
      return new TaperedLineSdf2D(ax, ay, startThickness * 0.5F, bx, by, endThickness * 0.5F);
   }

   public static Sdf2D curve(float x0, float y0, float x1, float y1, float x2, float y2,
                             float startThickness, float endThickness) {
      return new PathSdf2D(new float[]{x0, y0, x1, y1, x2, y2}, startThickness * 0.5F,
         endThickness * 0.5F, true);
   }

   public static Sdf2D path(float startThickness, float endThickness, float... points) {
      return new PathSdf2D(points, startThickness * 0.5F, endThickness * 0.5F, false);
   }

   public static Sdf2D polygon(float... points) {
      return new PolygonSdf2D(points);
   }

   public static Sdf2D arc(float cx, float cy, float radius, float startDegrees, float endDegrees, float thickness) {
      int steps = Math.max(3, (int) Math.ceil(Math.abs(endDegrees - startDegrees) / 20.0F) + 1);
      float[] points = new float[(steps + 1) * 2];
      for (int i = 0; i <= steps; i++) {
         double angle = Math.toRadians(startDegrees + (endDegrees - startDegrees) * i / (float) steps);
         points[i * 2] = cx + radius * (float) Math.cos(angle);
         points[i * 2 + 1] = cy + radius * (float) Math.sin(angle);
      }
      return new PathSdf2D(points, thickness * 0.5F, thickness * 0.5F, false);
   }

   public static Sdf2D star(float cx, float cy, float outerRadius, float innerRadius, int points) {
      float[] vertices = new float[points * 4];
      for (int i = 0; i < points * 2; i++) {
         double angle = Math.PI * i / points - Math.PI / 2.0;
         float radius = (i & 1) == 0 ? outerRadius : innerRadius;
         vertices[i * 2] = cx + radius * (float) Math.cos(angle);
         vertices[i * 2 + 1] = cy + radius * (float) Math.sin(angle);
      }
      return new PolygonSdf2D(vertices);
   }

   public static Sdf2D heart(float cx, float cy, float size) {
      return new HeartSdf2D(cx, cy, size);
   }

   public static Sdf2D field(DistanceField2D field, float minX, float minY, float maxX, float maxY) {
      return new FunctionSdf2D(field, minX, minY, maxX, maxY);
   }

   public static Sdf2D union(Sdf2D... shapes) {
      return shapes.length == 1 ? shapes[0] : new UnionSdf2D(0.0F, shapes);
   }

   public static Sdf2D blend(float k, Sdf2D... shapes) {
      return shapes.length == 1 ? shapes[0] : new UnionSdf2D(k, shapes);
   }

   // --- Combinators ---------------------------------------------------------

   public Sdf2D union(Sdf2D other) {
      return new UnionSdf2D(0.0F, new Sdf2D[]{this, other});
   }

   public Sdf2D blend(float k, Sdf2D other) {
      return new UnionSdf2D(k, new Sdf2D[]{this, other});
   }

   public Sdf2D subtract(Sdf2D other) {
      return new BooleanSdf2D(this, other, 1, 0.0F);
   }

   public Sdf2D subtract(float k, Sdf2D other) {
      return new BooleanSdf2D(this, other, 1, k);
   }

   public Sdf2D intersect(Sdf2D other) {
      return new BooleanSdf2D(this, other, 2, 0.0F);
   }

   public Sdf2D intersect(float k, Sdf2D other) {
      return new BooleanSdf2D(this, other, 2, k);
   }

   public Sdf2D inflate(float amount) {
      return new ExpandedSdf2D(this, amount, false);
   }

   public Sdf2D outline(float thickness) {
      return new ExpandedSdf2D(this, thickness * 0.5F, true);
   }

   public Sdf2D move(float dx, float dy) {
      return new TransformedSdf2D(this, 1.0F, 0.0F, dx, dy, 0.0F, 0.0F, 1.0F);
   }

   public Sdf2D rotate(float degrees, float cx, float cy) {
      double radians = Math.toRadians(degrees);
      return new TransformedSdf2D(this, (float) Math.cos(radians), (float) Math.sin(radians), 0.0F, 0.0F,
         cx, cy, 1.0F);
   }

   public Sdf2D scale(float scale, float cx, float cy) {
      return new TransformedSdf2D(this, 1.0F, 0.0F, 0.0F, 0.0F, cx, cy, scale);
   }

   public Sdf2D mirrorX(float axis) {
      return new MirroredSdf2D(this, axis);
   }

   static float clamp01(float value) {
      return value < 0.0F ? 0.0F : Math.min(value, 1.0F);
   }

   // --- Implementations ----------------------------------------------------

   @Environment(EnvType.CLIENT)
   static final class CircleSdf2D extends Sdf2D {
      private final float cx;
      private final float cy;
      private final float r;

      CircleSdf2D(float cx, float cy, float r) {
         this.cx = cx;
         this.cy = cy;
         this.r = r;
         this.bounds(cx - r, cy - r, cx + r, cy + r);
      }

      @Override
      public float distance(float x, float y) {
         float dx = x - this.cx;
         float dy = y - this.cy;
         return (float) Math.sqrt(dx * dx + dy * dy) - this.r;
      }
   }

   @Environment(EnvType.CLIENT)
   static final class RoundedBoxSdf2D extends Sdf2D {
      private final float cx;
      private final float cy;
      private final float hx;
      private final float hy;
      private final float r;

      RoundedBoxSdf2D(float cx, float cy, float halfWidth, float halfHeight, float radius) {
         this.cx = cx;
         this.cy = cy;
         this.r = Math.max(0.0F, Math.min(radius, Math.min(halfWidth, halfHeight)));
         this.hx = halfWidth - this.r;
         this.hy = halfHeight - this.r;
         this.bounds(cx - halfWidth, cy - halfHeight, cx + halfWidth, cy + halfHeight);
      }

      @Override
      public float distance(float x, float y) {
         float qx = Math.abs(x - this.cx) - this.hx;
         float qy = Math.abs(y - this.cy) - this.hy;
         float mx = Math.max(qx, 0.0F);
         float my = Math.max(qy, 0.0F);
         return (float) Math.sqrt(mx * mx + my * my) + Math.min(Math.max(qx, qy), 0.0F) - this.r;
      }
   }

   @Environment(EnvType.CLIENT)
   static final class FunctionSdf2D extends Sdf2D {
      private final DistanceField2D field;

      FunctionSdf2D(DistanceField2D field, float minX, float minY, float maxX, float maxY) {
         this.field = field;
         this.bounds(minX, minY, maxX, maxY);
      }

      @Override
      public float distance(float x, float y) {
         return this.field.distance(x, y);
      }
   }

   @Environment(EnvType.CLIENT)
   static final class EllipseSdf2D extends Sdf2D {
      private final float cx;
      private final float cy;
      private final float ix;
      private final float iy;
      private final float iix;
      private final float iiy;
      private final float rmin;

      EllipseSdf2D(float cx, float cy, float rx, float ry) {
         this.cx = cx;
         this.cy = cy;
         this.ix = 1.0F / rx;
         this.iy = 1.0F / ry;
         this.iix = this.ix * this.ix;
         this.iiy = this.iy * this.iy;
         this.rmin = Math.min(rx, ry);
         this.bounds(cx - rx, cy - ry, cx + rx, cy + ry);
      }

      @Override
      public float distance(float x, float y) {
         float dx = x - this.cx;
         float dy = y - this.cy;
         float px = dx * this.ix;
         float py = dy * this.iy;
         float norm = (float) Math.sqrt(px * px + py * py);
         float gx = dx * this.iix;
         float gy = dy * this.iiy;
         float grad = (float) Math.sqrt(gx * gx + gy * gy);
         return grad < 1.0E-9F ? -this.rmin : norm * (norm - 1.0F) / grad;
      }
   }

   @Environment(EnvType.CLIENT)
   public interface DistanceField2D {
      float distance(float x, float y);
   }

   @Environment(EnvType.CLIENT)
   static final class MirroredSdf2D extends Sdf2D {
      private final Sdf2D child;
      private final float axis;

      MirroredSdf2D(Sdf2D child, float axis) {
         this.child = child;
         this.axis = axis;
         this.bounds(2.0F * axis - child.maxX, child.minY, 2.0F * axis - child.minX, child.maxY);
      }

      @Override
      public float distance(float x, float y) {
         return this.child.distance(2.0F * this.axis - x, y);
      }
   }

   @Environment(EnvType.CLIENT)
   static final class HeartSdf2D extends Sdf2D {
      private final float cx;
      private final float cy;
      private final float size;

      HeartSdf2D(float cx, float cy, float size) {
         this.cx = cx;
         this.cy = cy;
         this.size = size;
         this.bounds(cx - size * 0.7F, cy - size * 0.35F, cx + size * 0.7F, cy + size * 0.8F);
      }

      @Override
      public float distance(float x, float y) {
         float px = Math.abs(x - this.cx) / this.size;
         float py = (this.cy + this.size * 0.75F - y) / this.size;
         if (px + py > 1.0F) {
            float dx = px - 0.25F;
            float dy = py - 0.75F;
            return ((float) Math.sqrt(dx * dx + dy * dy) - 0.35355338F) * this.size;
         }
         float dy = py - 1.0F;
         float mid = Math.max(px + py, 0.0F) * 0.5F;
         float qx = px - mid;
         float qy = py - mid;
         return (float) Math.sqrt(Math.min(px * px + dy * dy, qx * qx + qy * qy))
            * Math.signum(px - py) * this.size;
      }
   }

   @Environment(EnvType.CLIENT)
   static final class ExpandedSdf2D extends Sdf2D {
      private final Sdf2D child;
      private final float r;
      private final boolean ring;

      ExpandedSdf2D(Sdf2D child, float r, boolean ring) {
         this.child = child;
         this.r = r;
         this.ring = ring;
         float pad = Math.abs(r);
         this.bounds(child.minX - pad, child.minY - pad, child.maxX + pad, child.maxY + pad);
      }

      @Override
      public float distance(float x, float y) {
         float d = this.child.distance(x, y);
         return this.ring ? Math.abs(d) - this.r : d - this.r;
      }
   }

   /** {@code mode} 1 = subtract, 2 = intersect; {@code k} > 0 smooths the seam. */
   @Environment(EnvType.CLIENT)
   static final class BooleanSdf2D extends Sdf2D {
      private final Sdf2D a;
      private final Sdf2D b;
      private final int mode;
      private final float k;

      BooleanSdf2D(Sdf2D a, Sdf2D b, int mode, float k) {
         this.a = a;
         this.b = b;
         this.mode = mode;
         this.k = Math.max(0.0F, k);
         if (mode == 2) {
            this.bounds(Math.max(a.minX, b.minX), Math.max(a.minY, b.minY),
               Math.min(a.maxX, b.maxX), Math.min(a.maxY, b.maxY));
         } else {
            this.bounds(a.minX, a.minY, a.maxX, a.maxY);
         }
      }

      @Override
      public float distance(float x, float y) {
         float da = this.a.distance(x, y);
         float db = this.b.distance(x, y);
         if (this.mode == 1) {
            if (this.k <= 0.0F) {
               return Math.max(da, -db);
            }
            float h = clamp01(0.5F - 0.5F * (da + db) / this.k);
            return da + (-db - da) * h + this.k * h * (1.0F - h);
         }
         if (this.k <= 0.0F) {
            return Math.max(da, db);
         }
         float h = clamp01(0.5F - 0.5F * (db - da) / this.k);
         return db + (da - db) * h + this.k * h * (1.0F - h);
      }
   }

   /**
    * Polyline / quadratic path with a thickness that tapers along its length.
    * Curved mode treats the input as quadratic control polygons and solves the
    * closest point analytically per segment.
    */
   @Environment(EnvType.CLIENT)
   static final class PathSdf2D extends Sdf2D {
      private final float[] seg;
      private final int count;

      PathSdf2D(float[] points, float startRadius, float endRadius, boolean curved) {
         if (points.length < 4 || points.length % 2 != 0) {
            throw new IllegalArgumentException("path needs at least two points given as x,y pairs");
         }
         int pointCount = points.length / 2;
         float[] arc = new float[pointCount];
         for (int i = 1; i < pointCount; i++) {
            float dx = points[i * 2] - points[i * 2 - 2];
            float dy = points[i * 2 + 1] - points[i * 2 - 1];
            arc[i] = arc[i - 1] + (float) Math.sqrt(dx * dx + dy * dy);
         }
         float total = Math.max(1.0E-6F, arc[pointCount - 1]);
         float[] radiusAt = new float[pointCount];
         for (int i = 0; i < pointCount; i++) {
            radiusAt[i] = startRadius + (endRadius - startRadius) * arc[i] / total;
         }

         if (!curved && pointCount != 2) {
            this.count = pointCount - 2;
            this.seg = new float[this.count * 12];
            for (int i = 1; i <= this.count; i++) {
               float ax = i == 1 ? points[0] : (points[i * 2 - 2] + points[i * 2]) * 0.5F;
               float ay = i == 1 ? points[1] : (points[i * 2 - 1] + points[i * 2 + 1]) * 0.5F;
               float ar = i == 1 ? radiusAt[0] : (radiusAt[i - 1] + radiusAt[i]) * 0.5F;
               float bx = i == this.count ? points[i * 2 + 2] : (points[i * 2] + points[i * 2 + 2]) * 0.5F;
               float by = i == this.count ? points[i * 2 + 3] : (points[i * 2 + 1] + points[i * 2 + 3]) * 0.5F;
               float br = i == this.count ? radiusAt[i + 1] : (radiusAt[i] + radiusAt[i + 1]) * 0.5F;
               fill(this.seg, (i - 1) * 12, ax, ay, ar, points[i * 2], points[i * 2 + 1], radiusAt[i], bx, by, br);
            }
         } else {
            this.count = 1;
            this.seg = new float[12];
            if (pointCount == 2) {
               fill(this.seg, 0, points[0], points[1], radiusAt[0],
                  (points[0] + points[2]) * 0.5F, (points[1] + points[3]) * 0.5F,
                  (radiusAt[0] + radiusAt[1]) * 0.5F, points[2], points[3], radiusAt[1]);
            } else {
               fill(this.seg, 0, points[0], points[1], startRadius, points[2], points[3],
                  (startRadius + endRadius) * 0.5F, points[4], points[5], endRadius);
            }
         }

         float boxMinX = 100000.0F;
         float boxMinY = 100000.0F;
         float boxMaxX = -100000.0F;
         float boxMaxY = -100000.0F;
         for (int i = 0; i < this.count; i++) {
            int base = i * 12;
            boxMinX = Math.min(boxMinX, this.seg[base + 8]);
            boxMinY = Math.min(boxMinY, this.seg[base + 9]);
            boxMaxX = Math.max(boxMaxX, this.seg[base + 10]);
            boxMaxY = Math.max(boxMaxY, this.seg[base + 11]);
         }
         this.bounds(boxMinX, boxMinY, boxMaxX, boxMaxY);
      }

      private static void fill(float[] out, int at, float ax, float ay, float ar,
                               float cx, float cy, float cr, float bx, float by, float br) {
         out[at] = ax;
         out[at + 1] = ay;
         out[at + 2] = cx;
         out[at + 3] = cy;
         out[at + 4] = bx;
         out[at + 5] = by;
         out[at + 6] = ar;
         out[at + 7] = br;
         float pad = Math.max(ar, Math.max(cr, br));
         out[at + 8] = Math.min(ax, Math.min(cx, bx)) - pad;
         out[at + 9] = Math.min(ay, Math.min(cy, by)) - pad;
         out[at + 10] = Math.max(ax, Math.max(cx, bx)) + pad;
         out[at + 11] = Math.max(ay, Math.max(cy, by)) + pad;
      }

      @Override
      public float distance(float x, float y) {
         float best = Float.MAX_VALUE;
         for (int i = 0; i < this.count; i++) {
            int base = i * 12;
            float ddx = x < this.seg[base + 8] ? this.seg[base + 8] - x
               : (x > this.seg[base + 10] ? x - this.seg[base + 10] : 0.0F);
            float ddy = y < this.seg[base + 9] ? this.seg[base + 9] - y
               : (y > this.seg[base + 11] ? y - this.seg[base + 11] : 0.0F);
            if (best > 0.0F && best != Float.MAX_VALUE && ddx * ddx + ddy * ddy >= best * best) {
               continue;
            }
            float d = this.segment(base, x, y);
            if (d < best) {
               best = d;
            }
         }
         return best;
      }

      private float segment(int base, float x, float y) {
         float ax = this.seg[base];
         float ay = this.seg[base + 1];
         float cx = this.seg[base + 2];
         float cy = this.seg[base + 3];
         float bx = this.seg[base + 4];
         float by = this.seg[base + 5];
         float dax = cx - ax;
         float day = cy - ay;
         float qa = ax - 2.0F * cx + bx;
         float qb = ay - 2.0F * cy + by;
         float qq = qa * qa + qb * qb;
         float px = ax - x;
         float py = ay - y;
         float bax = bx - ax;
         float bay = by - ay;
         float bb = bax * bax + bay * bay;
         float t;
         if (qq < 1.0E-5F * Math.max(bb, 1.0E-6F)) {
            t = bb > 1.0E-12F ? clamp01(((x - ax) * bax + (y - ay) * bay) / bb) : 0.0F;
         } else {
            float inv = 1.0F / qq;
            float p = inv * (dax * qa + day * qb);
            float q = inv * (2.0F * (dax * dax + day * day) + px * qa + py * qb) / 3.0F;
            float r = inv * (px * dax + py * day);
            float disc = q - p * p;
            float disc3 = disc * disc * disc;
            float h = p * (2.0F * p * p - 3.0F * q) + r;
            float det = h * h + 4.0F * disc3;
            if (det >= 0.0F) {
               float sqrt = (float) Math.sqrt(det);
               t = clamp01((float) (Math.cbrt((sqrt - h) * 0.5F) + Math.cbrt((-sqrt - h) * 0.5F)) - p);
            } else {
               float s = (float) Math.sqrt(-disc);
               float cos = h / (disc * s * 2.0F);
               cos = cos < -1.0F ? -1.0F : Math.min(cos, 1.0F);
               float angle = (float) Math.acos(cos) / 3.0F;
               float c = (float) Math.cos(angle);
               float sn = (float) Math.sin(angle) * 1.7320508F;
               float t1 = clamp01((c + c) * s - p);
               float t2 = clamp01((-sn - c) * s - p);
               float p1x = px + (2.0F * dax + qa * t1) * t1;
               float p1y = py + (2.0F * day + qb * t1) * t1;
               float p2x = px + (2.0F * dax + qa * t2) * t2;
               float p2y = py + (2.0F * day + qb * t2) * t2;
               t = p1x * p1x + p1y * p1y <= p2x * p2x + p2y * p2y ? t1 : t2;
            }
         }
         float rx = px + (2.0F * dax + qa * t) * t;
         float ry = py + (2.0F * day + qb * t) * t;
         float radius = this.seg[base + 6] + (this.seg[base + 7] - this.seg[base + 6]) * t;
         return (float) Math.sqrt(rx * rx + ry * ry) - radius;
      }
   }

   @Environment(EnvType.CLIENT)
   static final class PolygonSdf2D extends Sdf2D {
      private final float[] v;
      private final int n;

      PolygonSdf2D(float[] points) {
         if (points.length < 6 || points.length % 2 != 0) {
            throw new IllegalArgumentException("polygon needs at least three points given as x,y pairs");
         }
         this.v = points.clone();
         this.n = points.length / 2;
         float minX = 100000.0F;
         float minY = 100000.0F;
         float maxX = -100000.0F;
         float maxY = -100000.0F;
         for (int i = 0; i < this.n; i++) {
            minX = Math.min(minX, this.v[i * 2]);
            minY = Math.min(minY, this.v[i * 2 + 1]);
            maxX = Math.max(maxX, this.v[i * 2]);
            maxY = Math.max(maxY, this.v[i * 2 + 1]);
         }
         this.bounds(minX, minY, maxX, maxY);
      }

      @Override
      public float distance(float x, float y) {
         float dx0 = x - this.v[0];
         float dy0 = y - this.v[1];
         float best = dx0 * dx0 + dy0 * dy0;
         float sign = 1.0F;
         int j = 0;
         for (int i = this.n - 1; j < this.n; i = j++) {
            float ex = this.v[i * 2] - this.v[j * 2];
            float ey = this.v[i * 2 + 1] - this.v[j * 2 + 1];
            float px = x - this.v[j * 2];
            float py = y - this.v[j * 2 + 1];
            float len2 = ex * ex + ey * ey;
            float t = len2 > 1.0E-12F ? clamp01((px * ex + py * ey) / len2) : 0.0F;
            float qx = px - ex * t;
            float qy = py - ey * t;
            best = Math.min(best, qx * qx + qy * qy);
            boolean c1 = y >= this.v[j * 2 + 1];
            boolean c2 = y < this.v[i * 2 + 1];
            boolean c3 = ex * py > ey * px;
            if ((c1 && c2 && c3) || (!c1 && !c2 && !c3)) {
               sign = -sign;
            }
         }
         return sign * (float) Math.sqrt(best);
      }
   }

   @Environment(EnvType.CLIENT)
   static final class TaperedLineSdf2D extends Sdf2D {
      private final float ax;
      private final float ay;
      private final float bax;
      private final float bay;
      private final float ra;
      private final float rb;
      private final float l2;
      private final float rr;
      private final float a2;
      private final float il2;
      private final boolean circle;
      private final float sx;
      private final float sy;
      private final float sr;

      TaperedLineSdf2D(float ax, float ay, float ra, float bx, float by, float rb) {
         this.ax = ax;
         this.ay = ay;
         this.ra = ra;
         this.rb = rb;
         this.bax = bx - ax;
         this.bay = by - ay;
         this.l2 = this.bax * this.bax + this.bay * this.bay;
         this.rr = ra - rb;
         this.a2 = this.l2 - this.rr * this.rr;
         this.il2 = this.l2 > 1.0E-12F ? 1.0F / this.l2 : 0.0F;
         this.circle = this.a2 <= 1.0E-6F;
         boolean aBigger = ra >= rb;
         this.sx = aBigger ? ax : bx;
         this.sy = aBigger ? ay : by;
         this.sr = Math.max(ra, rb);
         this.bounds(Math.min(ax - ra, bx - rb), Math.min(ay - ra, by - rb),
            Math.max(ax + ra, bx + rb), Math.max(ay + ra, by + rb));
      }

      @Override
      public float distance(float x, float y) {
         if (this.circle) {
            float dx = x - this.sx;
            float dy = y - this.sy;
            return (float) Math.sqrt(dx * dx + dy * dy) - this.sr;
         }
         float px = x - this.ax;
         float py = y - this.ay;
         float t = px * this.bax + py * this.bay;
         float e = t - this.l2;
         float qx = px * this.l2 - this.bax * t;
         float qy = py * this.l2 - this.bay * t;
         float qq = qx * qx + qy * qy;
         float tt = t * t * this.l2;
         float ee = e * e * this.l2;
         float threshold = Math.signum(this.rr) * this.rr * this.rr * qq;
         if (Math.signum(e) * this.a2 * ee > threshold) {
            return (float) Math.sqrt(qq + ee) * this.il2 - this.rb;
         }
         return Math.signum(t) * this.a2 * tt < threshold
            ? (float) Math.sqrt(qq + tt) * this.il2 - this.ra
            : ((float) Math.sqrt(qq * this.a2 * this.il2) + t * this.rr) * this.il2 - this.ra;
      }
   }

   @Environment(EnvType.CLIENT)
   static final class TransformedSdf2D extends Sdf2D {
      private final Sdf2D child;
      private final float c;
      private final float s;
      private final float dx;
      private final float dy;
      private final float cx;
      private final float cy;
      private final float k;

      TransformedSdf2D(Sdf2D child, float c, float s, float dx, float dy, float cx, float cy, float k) {
         this.child = child;
         this.c = c;
         this.s = s;
         this.dx = dx;
         this.dy = dy;
         this.cx = cx;
         this.cy = cy;
         this.k = k;
         float minX = 100000.0F;
         float minY = 100000.0F;
         float maxX = -100000.0F;
         float maxY = -100000.0F;
         for (int i = 0; i < 4; i++) {
            float px = ((i & 1) == 0 ? child.minX : child.maxX) - cx;
            float py = ((i & 2) == 0 ? child.minY : child.maxY) - cy;
            float tx = (c * px - s * py) * k + cx + dx;
            float ty = (s * px + c * py) * k + cy + dy;
            minX = Math.min(minX, tx);
            minY = Math.min(minY, ty);
            maxX = Math.max(maxX, tx);
            maxY = Math.max(maxY, ty);
         }
         this.bounds(minX, minY, maxX, maxY);
      }

      @Override
      public float distance(float x, float y) {
         float lx = (x - this.dx - this.cx) / this.k;
         float ly = (y - this.dy - this.cy) / this.k;
         return this.child.distance(this.c * lx + this.s * ly + this.cx, -this.s * lx + this.c * ly + this.cy)
            * this.k;
      }
   }

   @Environment(EnvType.CLIENT)
   static final class UnionSdf2D extends Sdf2D {
      private final Sdf2D[] kids;
      private final float k;

      UnionSdf2D(float k, Sdf2D[] kids) {
         this.kids = kids.clone();
         this.k = Math.max(0.0F, k);
         float minX = 100000.0F;
         float minY = 100000.0F;
         float maxX = -100000.0F;
         float maxY = -100000.0F;
         for (Sdf2D kid : this.kids) {
            minX = Math.min(minX, kid.minX);
            minY = Math.min(minY, kid.minY);
            maxX = Math.max(maxX, kid.maxX);
            maxY = Math.max(maxY, kid.maxY);
         }
         this.bounds(minX - this.k, minY - this.k, maxX + this.k, maxY + this.k);
      }

      @Override
      public float distance(float x, float y) {
         float d = this.kids[0].distance(x, y);
         for (int i = 1; i < this.kids.length; i++) {
            float other = this.kids[i].distance(x, y);
            if (this.k > 0.0F) {
               float h = clamp01(0.5F + 0.5F * (other - d) / this.k);
               d = other + (d - other) * h - this.k * h * (1.0F - h);
            } else if (other < d) {
               d = other;
            }
         }
         return d;
      }
   }
}
