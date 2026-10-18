package dev.clutch.ui.mac;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;

/**
 * Tiny vector rasteriser used by {@link MacGlyphs}. Everything is expressed in
 * a normalised 0..1 box and mapped onto the requested square, so a single glyph
 * definition scales cleanly from 12px status dots to 96px hero art.
 *
 * <p>Only the immediate rect/circle pipelines are used, so shapes stay
 * anti-aliased and participate in the desktop's batch order.</p>
 */
@Environment(EnvType.CLIENT)
public final class MacPaths {
    private MacPaths() {}

    // --- Filled shapes -------------------------------------------------------

    /**
     * Scanline-fills a simple polygon (normalised points, x then y pairs).
     * Even-odd rule, so stars and notched shapes fill correctly. Edges are
     * anti-aliased with sub-pixel horizontal coverage, and rows are sampled at
     * their centre so diagonals stay smooth instead of stair-stepping.
     */
    public static void fill(DrawContext ctx, float ox, float oy, float size, float[] pts, int color) {
        if ((color >>> 24) == 0 || pts == null || pts.length < 6) return;
        int n = pts.length / 2;
        float minY = Float.MAX_VALUE;
        float maxY = -Float.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            float y = oy + pts[i * 2 + 1] * size;
            minY = Math.min(minY, y);
            maxY = Math.max(maxY, y);
        }
        int top = (int) Math.floor(minY);
        int bottom = (int) Math.ceil(maxY);
        if (bottom - top > 512) bottom = top + 512;
        float[] xs = new float[n];
        for (int py = top; py <= bottom; py++) {
            float scan = py + 0.5F;
            int count = 0;
            for (int i = 0; i < n; i++) {
                int j = (i + 1) % n;
                float y1 = oy + pts[i * 2 + 1] * size;
                float y2 = oy + pts[j * 2 + 1] * size;
                if ((y1 <= scan && y2 > scan) || (y2 <= scan && y1 > scan)) {
                    float t = (scan - y1) / (y2 - y1);
                    xs[count++] = ox + (pts[i * 2] + t * (pts[j * 2] - pts[i * 2])) * size;
                }
            }
            if (count < 2) continue;
            java.util.Arrays.sort(xs, 0, count);
            for (int k = 0; k + 1 < count; k += 2) {
                float xa = xs[k];
                float xb = xs[k + 1];
                if (xb - xa < 0.05F) continue;
                int leftPixel = (int) Math.floor(xa);
                int rightPixel = (int) Math.floor(xb);
                // Solid interior.
                if (rightPixel > leftPixel + 1) {
                    MacCanvas.fill(ctx, leftPixel + 1, py, rightPixel - leftPixel - 1, 1.0F, color);
                }
                // Sub-pixel edges: partial coverage keeps diagonals smooth.
                float leftCover = 1.0F - (xa - leftPixel);
                float rightCover = xb - rightPixel;
                if (rightPixel == leftPixel) {
                    MacCanvas.fill(ctx, leftPixel, py, 1.0F, 1.0F,
                        MacStyle.alpha(color, (xb - xa) / 1.0F));
                } else {
                    if (leftCover > 0.02F) {
                        MacCanvas.fill(ctx, leftPixel, py, 1.0F, 1.0F, MacStyle.alpha(color, leftCover));
                    }
                    if (rightCover > 0.02F) {
                        MacCanvas.fill(ctx, rightPixel, py, 1.0F, 1.0F, MacStyle.alpha(color, rightCover));
                    }
                }
            }
        }
    }

    /** Filled regular polygon with {@code sides} vertices, optional rotation. */
    public static void polygon(DrawContext ctx, float cx, float cy, float radius, int sides, float rotation,
                               int color) {
        float[] pts = new float[sides * 2];
        for (int i = 0; i < sides; i++) {
            double a = rotation + i * (Math.PI * 2.0 / sides);
            pts[i * 2] = 0.5F + (float) Math.cos(a) * 0.5F;
            pts[i * 2 + 1] = 0.5F + (float) Math.sin(a) * 0.5F;
        }
        fill(ctx, cx - radius, cy - radius, radius * 2.0F, pts, color);
    }

    /** Filled star (used by ratings / sparkles). */
    public static void star(DrawContext ctx, float cx, float cy, float radius, int points, float inner,
                            int color) {
        int n = points * 2;
        float[] pts = new float[n * 2];
        for (int i = 0; i < n; i++) {
            double a = -Math.PI / 2.0 + i * Math.PI / points;
            float r = (i % 2 == 0) ? radius : radius * inner;
            pts[i * 2] = 0.5F + (float) Math.cos(a) * r / (radius * 2.0F);
            pts[i * 2 + 1] = 0.5F + (float) Math.sin(a) * r / (radius * 2.0F);
        }
        fill(ctx, cx - radius, cy - radius, radius * 2.0F, pts, color);
    }

    /** Filled convex "shield" (rounded top, pointed bottom). */
    public static void shield(DrawContext ctx, float x, float y, float w, float h, int color) {
        float[] pts = {
            0.5F, 0.0F, 1.0F, 0.22F, 1.0F, 0.55F, 0.5F, 1.0F, 0.0F, 0.55F, 0.0F, 0.22F
        };
        fill(ctx, x, y, w, pts, color);
    }

    // --- Stroked shapes ------------------------------------------------------

    /** Capsule (thick round-capped segment) between two points. */
    public static void capsule(DrawContext ctx, float x1, float y1, float x2, float y2, float thickness,
                               int color) {
        capsuleAA(ctx, x1, y1, x2, y2, thickness, color);
    }

    /**
     * Exact capsule rasteriser: a stadium is convex, so each scanline is a single
     * interval (the union of the segment's perpendicular band and the two end
     * discs). Drawn with sub-pixel edge coverage, which gives genuinely smooth,
     * anti-aliased strokes instead of chains of overlapping dots.
     */
    public static void capsuleAA(DrawContext ctx, float x1, float y1, float x2, float y2, float thickness,
                                 int color) {
        if ((color >>> 24) == 0) return;
        float r = Math.max(0.5F, thickness * 0.5F);
        float dx = x2 - x1;
        float dy = y2 - y1;
        float length = (float) Math.hypot(dx, dy);
        if (length < 0.05F) {
            MacCanvas.circle(ctx, x1, y1, r, color);
            return;
        }
        int top = (int) Math.floor(Math.min(y1, y2) - r);
        int bottom = (int) Math.ceil(Math.max(y1, y2) + r);
        if (bottom - top > 512) bottom = top + 512;
        boolean bandVertical = Math.abs(dy) > 0.0001F;
        float bandHalf = bandVertical ? r * length / Math.abs(dy) : 0.0F;
        float bandLo = Math.min(y1, y2);
        float bandHi = Math.max(y1, y2);
        for (int py = top; py <= bottom; py++) {
            float scan = py + 0.5F;
            float lo = Float.MAX_VALUE;
            float hi = -Float.MAX_VALUE;
            if (bandVertical && scan >= bandLo - r && scan <= bandHi + r) {
                float t = (scan - y1) / dy;
                if (t >= 0.0F && t <= 1.0F) {
                    float xc = x1 + t * dx;
                    lo = Math.min(lo, xc - bandHalf);
                    hi = Math.max(hi, xc + bandHalf);
                }
            }
            for (int end = 0; end < 2; end++) {
                float cx = end == 0 ? x1 : x2;
                float cy = end == 0 ? y1 : y2;
                float vertical = scan - cy;
                if (Math.abs(vertical) <= r) {
                    float half = (float) Math.sqrt(Math.max(0.0F, r * r - vertical * vertical));
                    lo = Math.min(lo, cx - half);
                    hi = Math.max(hi, cx + half);
                }
            }
            if (hi <= lo) continue;
            spanRow(ctx, lo, hi, py, color);
        }
    }

    /** One anti-aliased 1px row: solid middle, partial coverage at the edges. */
    private static void spanRow(DrawContext ctx, float xa, float xb, int py, int color) {
        int leftPixel = (int) Math.floor(xa);
        int rightPixel = (int) Math.floor(xb);
        if (rightPixel == leftPixel) {
            MacCanvas.fill(ctx, leftPixel, py, 1.0F, 1.0F, MacStyle.alpha(color, xb - xa));
            return;
        }
        if (rightPixel > leftPixel + 1) {
            MacCanvas.fill(ctx, leftPixel + 1, py, rightPixel - leftPixel - 1, 1.0F, color);
        }
        float leftCover = 1.0F - (xa - leftPixel);
        float rightCover = xb - rightPixel;
        if (leftCover > 0.02F) {
            MacCanvas.fill(ctx, leftPixel, py, 1.0F, 1.0F, MacStyle.alpha(color, leftCover));
        }
        if (rightCover > 0.02F) {
            MacCanvas.fill(ctx, rightPixel, py, 1.0F, 1.0F, MacStyle.alpha(color, rightCover));
        }
    }

    /** Open polyline in normalised space. */
    public static void stroke(DrawContext ctx, float ox, float oy, float size, float[] pts, float thickness,
                              int color) {
        if (pts == null || pts.length < 4) return;
        for (int i = 0; i + 3 < pts.length; i += 2) {
            capsule(ctx, ox + pts[i] * size, oy + pts[i + 1] * size,
                ox + pts[i + 2] * size, oy + pts[i + 3] * size, thickness, color);
        }
    }

    /** Closed polyline in normalised space. */
    public static void closedStroke(DrawContext ctx, float ox, float oy, float size, float[] pts,
                                    float thickness, int color) {
        if (pts == null || pts.length < 6) return;
        stroke(ctx, ox, oy, size, pts, thickness, color);
        int n = pts.length / 2;
        capsule(ctx, ox + pts[(n - 1) * 2] * size, oy + pts[(n - 1) * 2 + 1] * size,
            ox + pts[0] * size, oy + pts[1] * size, thickness, color);
    }

    /** Stroked circle that keeps a constant ring width at any size. */
    public static void ring(DrawContext ctx, float cx, float cy, float radius, float thickness, int color) {
        outlineCircle(ctx, cx, cy, radius, thickness, color);
    }

    /** Ring built as dots so the interior stays transparent (no punch-through). */
    public static void outlineCircle(DrawContext ctx, float cx, float cy, float radius, float thickness,
                                     int color) {
        // Segments short enough to look seamless, drawn by the capsule rasteriser.
        int steps = Math.max(20, Math.round(radius * 4.0F));
        double stepAngle = Math.PI * 2.0 / steps;
        float prevX = cx + radius;
        float prevY = cy;
        for (int i = 1; i <= steps; i++) {
            double a = i * stepAngle;
            float px = cx + (float) Math.cos(a) * radius;
            float py = cy + (float) Math.sin(a) * radius;
            capsuleAA(ctx, prevX, prevY, px, py, thickness, color);
            prevX = px;
            prevY = py;
        }
    }

    /** Arc segment (degrees, 0 = +X, clockwise in screen space). */
    public static void arc(DrawContext ctx, float cx, float cy, float radius, float startDeg, float endDeg,
                           float thickness, int color) {
        float sweep = endDeg - startDeg;
        int steps = Math.max(8, Math.round(Math.abs(sweep) / 360.0F * radius * 4.0F));
        double a0 = Math.toRadians(startDeg);
        float prevX = cx + (float) Math.cos(a0) * radius;
        float prevY = cy + (float) Math.sin(a0) * radius;
        for (int i = 1; i <= steps; i++) {
            double a = Math.toRadians(startDeg + sweep * (i / (float) steps));
            float px = cx + (float) Math.cos(a) * radius;
            float py = cy + (float) Math.sin(a) * radius;
            capsuleAA(ctx, prevX, prevY, px, py, thickness, color);
            prevX = px;
            prevY = py;
        }
    }

    /** Filled bar with round ends (progress meters, equalisers). */
    public static void bar(DrawContext ctx, float x, float y, float w, float h, int color) {
        MacCanvas.roundRect(ctx, x, y, w, h, Math.min(w, h) * 0.5F, color);
    }

    /** Ring progress meter: faint track plus an accent sweep. */
    public static void ringProgress(DrawContext ctx, float cx, float cy, float radius, float thickness,
                                    float progress, int track, int accent) {
        outlineCircle(ctx, cx, cy, radius, thickness, track);
        float end = -90.0F + 360.0F * MacStyle.clamp01(progress);
        arc(ctx, cx, cy, radius, -90.0F, end, thickness, accent);
    }

    /** Chevron with rounded caps. */
    public static void chevron(DrawContext ctx, float cx, float cy, float size, float thickness, int color,
                               float directionDeg) {
        float half = size * 0.5F;
        float a = (float) Math.toRadians(directionDeg);
        float dx = (float) Math.cos(a) * half;
        float dy = (float) Math.sin(a) * half;
        capsule(ctx, cx - dx * 0.75F, cy - dy * 0.75F - half * 0.42F, cx + dx * 0.55F, cy + dy * 0.55F,
            thickness, color);
        capsule(ctx, cx + dx * 0.55F, cy + dy * 0.55F, cx - dx * 0.75F, cy - dy * 0.75F + half * 0.42F,
            thickness, color);
    }

    /** Plus / minus cross. */
    public static void cross(DrawContext ctx, float cx, float cy, float size, float thickness, int color,
                             boolean vertical, boolean horizontal) {
        if (horizontal) {
            MacCanvas.roundRect(ctx, cx - size * 0.5F, cy - thickness * 0.5F, size, thickness, thickness * 0.5F,
                color);
        }
        if (vertical) {
            MacCanvas.roundRect(ctx, cx - thickness * 0.5F, cy - size * 0.5F, thickness, size, thickness * 0.5F,
                color);
        }
    }

    // --- Helpers -------------------------------------------------------------

    /** Wifi-style concentric arcs. */
    public static void waves(DrawContext ctx, float cx, float cy, float size, float thickness, int color,
                             int count) {
        for (int i = 1; i <= count; i++) {
            float r = size * (i / (float) count) * 0.5F;
            arc(ctx, cx, cy + size * 0.22F, r, 200.0F, 340.0F, thickness, color);
        }
        MacCanvas.circle(ctx, cx, cy + size * 0.22F, Math.max(0.9F, thickness * 0.7F), color);
    }

    /** Clock hands inside an optional face ring. */
    public static void clockHands(DrawContext ctx, float cx, float cy, float radius, float thickness, int color,
                                  float hourAngle, float minuteAngle) {
        float hx = cx + (float) Math.sin(Math.toRadians(hourAngle)) * radius * 0.5F;
        float hy = cy - (float) Math.cos(Math.toRadians(hourAngle)) * radius * 0.5F;
        float mx = cx + (float) Math.sin(Math.toRadians(minuteAngle)) * radius * 0.74F;
        float my = cy - (float) Math.cos(Math.toRadians(minuteAngle)) * radius * 0.74F;
        capsule(ctx, cx, cy, hx, hy, thickness, color);
        capsule(ctx, cx, cy, mx, my, thickness, color);
    }
}
