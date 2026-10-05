package dev.clutch.module.impl.render;

import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

/**
 * Procedural knife meshes in item-local space. Blade points +Y, origin at the
 * grip. Each triangle is {x1,y1,z1, x2,y2,z2, x3,y3,z3, r,g,b}.
 */
@Environment(EnvType.CLIENT)
public final class KnifeMeshes {
   private KnifeMeshes() {
   }

   public static float[][] box(float x0, float y0, float z0, float x1, float y1, float z1) {
      List<float[]> out = new ArrayList<>();
      quad(out, new float[]{x0, y0, z0}, new float[]{x1, y0, z0}, new float[]{x1, y0, z1}, new float[]{x0, y0, z1}, 255, 255, 255);
      quad(out, new float[]{x0, y1, z0}, new float[]{x0, y1, z1}, new float[]{x1, y1, z1}, new float[]{x1, y1, z0}, 255, 255, 255);
      quad(out, new float[]{x0, y0, z0}, new float[]{x0, y1, z0}, new float[]{x1, y1, z0}, new float[]{x1, y0, z0}, 255, 255, 255);
      quad(out, new float[]{x0, y0, z1}, new float[]{x1, y0, z1}, new float[]{x1, y1, z1}, new float[]{x0, y1, z1}, 255, 255, 255);
      quad(out, new float[]{x0, y0, z0}, new float[]{x0, y0, z1}, new float[]{x0, y1, z1}, new float[]{x0, y1, z0}, 255, 255, 255);
      quad(out, new float[]{x1, y0, z0}, new float[]{x1, y1, z0}, new float[]{x1, y1, z1}, new float[]{x1, y0, z1}, 255, 255, 255);
      return out.toArray(new float[0][]);
   }

   public static final float[][] ARM_SLEEVE = box(-0.20F, -1.10F, -0.20F, 0.20F, 0.10F, 0.20F);

   private static void quad(List<float[]> out, float[] a, float[] b, float[] c, float[] d, int r, int g, int bl) {
      out.add(new float[]{a[0], a[1], a[2], b[0], b[1], b[2], c[0], c[1], c[2], r, g, bl});
      out.add(new float[]{a[0], a[1], a[2], c[0], c[1], c[2], d[0], d[1], d[2], r, g, bl});
   }

   public static final float[][] KARAMBIT = buildKarambit();

   // Butterfly parts in pivot-local space (pivot = origin). Blade extends +Y.
   public static final float[][] BF_BLADE = buildBfBlade();
   public static final float[][] BF_HANDLE_A = buildBfHandle(false);
   public static final float[][] BF_HANDLE_B = buildBfHandle(true);
   public static final float[][] BF_LATCH = buildBfLatch();

   private static float[][] buildBfBlade() {
      List<float[]> out = new ArrayList<>();
      int hiR = 226, hiG = 230, hiB = 238;
      int midR = 160, midG = 168, midB = 184;
      int darkR = 96, darkG = 102, darkB = 118;
      // Clip-point blade: spine straight at x=-0.045, edge sweeps to a clip.
      float[][] spine = {{-0.045F, 0.0F}, {-0.045F, 0.30F}, {-0.045F, 0.55F}, {-0.030F, 0.72F}};
      float[][] edge = {{0.055F, 0.0F}, {0.052F, 0.30F}, {0.030F, 0.55F}, {-0.030F, 0.72F}};
      float th = 0.026F;
      for (int s = 0; s < 3; s++) {
         float shade = 1.0F - 0.12F * (float) s;
         int fr = (int) (hiR * shade), fg = (int) (hiG * shade), fb = (int) (hiB * shade);
         float[] s0 = spine[s], s1 = spine[s + 1], e0 = edge[s], e1 = edge[s + 1];
         quad(out,
            new float[]{s0[0], s0[1], th}, new float[]{e0[0], e0[1], th},
            new float[]{e1[0], e1[1], th}, new float[]{s1[0], s1[1], th}, fr, fg, fb);
         quad(out,
            new float[]{e0[0], e0[1], -th}, new float[]{s0[0], s0[1], -th},
            new float[]{s1[0], s1[1], -th}, new float[]{e1[0], e1[1], -th}, midR, midG, midB);
         quad(out,
            new float[]{e0[0], e0[1], -th}, new float[]{e0[0], e0[1], th},
            new float[]{e1[0], e1[1], th}, new float[]{e1[0], e1[1], -th}, hiR, hiG, hiB);
         quad(out,
            new float[]{s0[0], s0[1], th}, new float[]{s0[0], s0[1], -th},
            new float[]{s1[0], s1[1], -th}, new float[]{s1[0], s1[1], th}, darkR, darkG, darkB);
      }
      // Tang block between the pivots.
      quad(out, new float[]{-0.055F, -0.06F, th}, new float[]{0.055F, -0.06F, th},
         new float[]{0.055F, 0.02F, th}, new float[]{-0.055F, 0.02F, th}, midR, midG, midB);
      quad(out, new float[]{0.055F, -0.06F, -th}, new float[]{-0.055F, -0.06F, -th},
         new float[]{-0.055F, 0.02F, -th}, new float[]{0.055F, 0.02F, -th}, darkR, darkG, darkB);
      return out.toArray(new float[0][]);
   }

   private static void bfPivotDisc(List<float[]> out, float cx, float cy, float r, float z, int cr, int cg, int cb) {
      float[] px = new float[8];
      float[] py = new float[8];
      for (int k = 0; k < 8; k++) {
         double a = Math.PI * 2.0 * (double) k / 8.0;
         px[k] = cx + r * (float) Math.cos(a);
         py[k] = cy + r * (float) Math.sin(a);
      }
      for (int k = 0; k < 8; k++) {
         int n = (k + 1) % 8;
         out.add(new float[]{cx, cy, z, px[k], py[k], z, px[n], py[n], z, cr, cg, cb});
      }
   }

   private static float[][] buildBfHandle(boolean bite) {
      List<float[]> out = new ArrayList<>();
      int railR = 40, railG = 42, railB = 52;
      int rungR = 70, rungG = 74, rungB = 90;
      int screwR = 200, screwG = 204, screwB = 214;
      // Skeletonized handle: two rails + three rungs, extends -Y from pivot.
      float len = 0.55F, w = 0.075F, railW = 0.022F, th = 0.020F;
      quad(out, new float[]{-w, 0.0F, th}, new float[]{-w + railW, 0.0F, th},
         new float[]{-w + railW, -len, th}, new float[]{-w, -len, th}, railR, railG, railB);
      quad(out, new float[]{w - railW, 0.0F, th}, new float[]{w, 0.0F, th},
         new float[]{w, -len, th}, new float[]{w - railW, -len, th}, railR, railG, railB);
      quad(out, new float[]{-w, 0.0F, -th}, new float[]{-w, -len, -th},
         new float[]{-w + railW, -len, -th}, new float[]{-w + railW, 0.0F, -th}, railR, railG, railB);
      quad(out, new float[]{w, 0.0F, -th}, new float[]{w, -len, -th},
         new float[]{w - railW, -len, -th}, new float[]{w - railW, 0.0F, -th}, railR, railG, railB);
      float[] rungs = {-0.12F, -0.30F, -0.48F};
      for (float ry : rungs) {
         quad(out, new float[]{-w + railW, ry + 0.025F, th}, new float[]{w - railW, ry + 0.025F, th},
            new float[]{w - railW, ry - 0.025F, th}, new float[]{-w + railW, ry - 0.025F, th}, rungR, rungG, rungB);
         quad(out, new float[]{w - railW, ry + 0.025F, -th}, new float[]{-w + railW, ry + 0.025F, -th},
            new float[]{-w + railW, ry - 0.025F, -th}, new float[]{w - railW, ry - 0.025F, -th}, rungR, rungG, rungB);
      }
      // Pivot screws at both ends (front face).
      bfPivotDisc(out, 0.0F, 0.0F, 0.030F, th + 0.001F, screwR, screwG, screwB);
      bfPivotDisc(out, 0.0F, -len, 0.026F, th + 0.001F, screwR, screwG, screwB);
      // Spacer pin mid-handle.
      bfPivotDisc(out, 0.0F, -0.30F, 0.016F, th + 0.001F, rungR, rungG, rungB);
      if (bite) {
         // Latch stub at the free end.
         quad(out, new float[]{-0.018F, -len, th}, new float[]{0.018F, -len, th},
            new float[]{0.018F, -len - 0.09F, th}, new float[]{-0.018F, -len - 0.09F, th}, rungR, rungG, rungB);
      }
      return out.toArray(new float[0][]);
   }

   private static float[][] buildBfLatch() {
      List<float[]> out = new ArrayList<>();
      quad(out, new float[]{-0.016F, 0.0F, 0.018F}, new float[]{0.016F, 0.0F, 0.018F},
         new float[]{0.016F, -0.07F, 0.018F}, new float[]{-0.016F, -0.07F, 0.018F}, 120, 124, 140);
      return out.toArray(new float[0][]);
   }


   private static float[][] buildKarambit() {
      List<float[]> out = new ArrayList<>();
      int steelLightR = 208, steelLightG = 214, steelLightB = 226;
      int steelMidR = 148, steelMidG = 156, steelMidB = 174;
      int steelDarkR = 88, steelDarkG = 94, steelDarkB = 110;
      int edgeR = 238, edgeG = 243, edgeB = 252;
      int gripR = 22, gripG = 22, gripB = 28;
      int accentR = 246, accentG = 124, accentB = 180;

      // Curved tapered blade: 6 swept stations.
      int segs = 6;
      float[] xs = new float[segs + 1];
      float[] ys = new float[segs + 1];
      float[] ws = new float[segs + 1];
      float[] hs = new float[segs + 1];
      for (int s = 0; s <= segs; s++) {
         float t = (float) s / (float) segs;
         xs[s] = 0.30F * t * t;
         ys[s] = 0.02F + 0.70F * t;
         ws[s] = 0.055F * (1.0F - t * 0.85F);
         hs[s] = 0.030F * (1.0F - t * 0.5F);
      }
      for (int s = 0; s < segs; s++) {
         float shade = 1.0F - 0.25F * ((float) s / (float) segs);
         int fr = (int) (steelLightR * shade);
         int fg = (int) (steelLightG * shade);
         int fb = (int) (steelLightB * shade);
         // Front (+Z) and back (-Z) faces.
         quad(out,
            new float[]{xs[s] - ws[s], ys[s], hs[s]},
            new float[]{xs[s] + ws[s], ys[s], hs[s]},
            new float[]{xs[s + 1] + ws[s + 1], ys[s + 1], hs[s + 1]},
            new float[]{xs[s + 1] - ws[s + 1], ys[s + 1], hs[s + 1]}, fr, fg, fb);
         quad(out,
            new float[]{xs[s] + ws[s], ys[s], -hs[s]},
            new float[]{xs[s] - ws[s], ys[s], -hs[s]},
            new float[]{xs[s + 1] - ws[s + 1], ys[s + 1], -hs[s + 1]},
            new float[]{xs[s + 1] + ws[s + 1], ys[s + 1], -hs[s + 1]},
            steelMidR, steelMidG, steelMidB);
         // Outer (cutting) edge.
         quad(out,
            new float[]{xs[s] + ws[s], ys[s], -hs[s]},
            new float[]{xs[s] + ws[s], ys[s], hs[s]},
            new float[]{xs[s + 1] + ws[s + 1], ys[s + 1], hs[s + 1]},
            new float[]{xs[s + 1] + ws[s + 1], ys[s + 1], -hs[s + 1]}, edgeR, edgeG, edgeB);
         // Inner (spine) edge with accent.
         quad(out,
            new float[]{xs[s] - ws[s], ys[s], hs[s]},
            new float[]{xs[s] - ws[s], ys[s], -hs[s]},
            new float[]{xs[s + 1] - ws[s + 1], ys[s + 1], -hs[s + 1]},
            new float[]{xs[s + 1] - ws[s + 1], ys[s + 1], hs[s + 1]}, accentR, accentG, accentB);
      }
      // Tip cap.
      int tip = segs;
      quad(out,
         new float[]{xs[tip] - ws[tip], ys[tip], -hs[tip]},
         new float[]{xs[tip] - ws[tip], ys[tip], hs[tip]},
         new float[]{xs[tip] + 0.012F, ys[tip] + 0.05F, 0.0F},
         new float[]{xs[tip] + 0.012F, ys[tip] + 0.05F, 0.0F}, edgeR, edgeG, edgeB);

      // Handle box.
      float hx0 = -0.045F, hx1 = 0.045F, hy0 = -0.32F, hy1 = -0.02F, hz0 = -0.035F, hz1 = 0.035F;
      quad(out, new float[]{hx0, hy0, hz1}, new float[]{hx1, hy0, hz1}, new float[]{hx1, hy1, hz1}, new float[]{hx0, hy1, hz1}, gripR, gripG, gripB);
      quad(out, new float[]{hx1, hy0, hz0}, new float[]{hx0, hy0, hz0}, new float[]{hx0, hy1, hz0}, new float[]{hx1, hy1, hz0}, gripR, gripG, gripB);
      quad(out, new float[]{hx0, hy0, hz0}, new float[]{hx0, hy0, hz1}, new float[]{hx0, hy1, hz1}, new float[]{hx0, hy1, hz0}, gripR, gripG, gripB);
      quad(out, new float[]{hx1, hy0, hz1}, new float[]{hx1, hy0, hz0}, new float[]{hx1, hy1, hz0}, new float[]{hx1, hy1, hz1}, gripR, gripG, gripB);
      quad(out, new float[]{hx0, hy1, hz1}, new float[]{hx1, hy1, hz1}, new float[]{hx1, hy1 + 0.03F, hz1 - 0.01F}, new float[]{hx0, hy1 + 0.03F, hz1 - 0.01F}, steelDarkR, steelDarkG, steelDarkB);
      // Pommel cap.
      quad(out, new float[]{hx0, hy0, hz1}, new float[]{hx1, hy0, hz1}, new float[]{hx1, hy0, hz0}, new float[]{hx0, hy0, hz0}, steelDarkR, steelDarkG, steelDarkB);

      // Finger ring: flat octagonal annulus below the handle.
      float rcx = 0.0F, rcy = -0.40F, ro = 0.093F, ri = 0.057F, rt = 0.018F;
      for (int k = 0; k < 8; k++) {
         double a0 = Math.PI * 2.0 * (double) k / 8.0;
         double a1 = Math.PI * 2.0 * (double) (k + 1) / 8.0;
         float ox0 = rcx + ro * (float) Math.cos(a0), oy0 = rcy + ro * (float) Math.sin(a0);
         float ox1 = rcx + ro * (float) Math.cos(a1), oy1 = rcy + ro * (float) Math.sin(a1);
         float ix0 = rcx + ri * (float) Math.cos(a0), iy0 = rcy + ri * (float) Math.sin(a0);
         float ix1 = rcx + ri * (float) Math.cos(a1), iy1 = rcy + ri * (float) Math.sin(a1);
         quad(out, new float[]{ox0, oy0, rt}, new float[]{ox1, oy1, rt}, new float[]{ix1, iy1, rt}, new float[]{ix0, iy0, rt},
            steelDarkR, steelDarkG, steelDarkB);
         quad(out, new float[]{ox1, oy1, -rt}, new float[]{ox0, oy0, -rt}, new float[]{ix0, iy0, -rt}, new float[]{ix1, iy1, -rt},
            steelDarkR, steelDarkG, steelDarkB);
      }

      return out.toArray(new float[0][]);
   }
}
