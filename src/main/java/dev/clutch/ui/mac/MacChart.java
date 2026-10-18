package dev.clutch.ui.mac;

import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;

/**
 * Chart primitives for the desktop's dashboards: bar strips, line/area series,
 * heat maps, ring distributions and histograms. All drawn with the shared
 * palette and immediate engine, so charts sit inside frosted cards cleanly.
 */
@Environment(EnvType.CLIENT)
public final class MacChart {
    private MacChart() {}

    /** A single series with a tint and a label. */
    public record Series(String label, float[] values, int tint) {}

    public static void axes(DrawContext ctx, MacGlassKit.Rect r, float scale, float alpha, int divisions) {
        for (int i = 0; i <= divisions; i++) {
            float y = r.y() + r.h() * (i / (float) divisions);
            MacCanvas.fill(ctx, r.x(), y, r.w(), 1.0F, MacStyle.alpha(i == divisions ? 0x1FFFFFFF : 0x0FFFFFFF, alpha));
        }
    }

    /** Vertical bar chart with animated heights. */
    public static void bars(DrawContext ctx, MacGlassKit.Rect r, float scale, float alpha, float[] values,
                            int tint, float progress) {
        if (values == null || values.length == 0) return;
        float max = 0.0001F;
        for (float v : values) max = Math.max(max, v);
        float gap = values.length > 24 ? 1.0F : 3.0F;
        float barW = Math.max(1.5F, (r.w() - gap * (values.length - 1)) / values.length);
        for (int i = 0; i < values.length; i++) {
            float h = r.h() * (values[i] / max) * MacAnim.clamp(progress);
            float x = r.x() + i * (barW + gap);
            int color = values[i] >= max * 0.85F ? MacStyle.alpha(MacStyle.ERROR, alpha)
                : values[i] >= max * 0.6F ? MacStyle.alpha(MacStyle.WARNING, alpha) : MacStyle.alpha(tint, alpha);
            MacCanvas.roundRect(ctx, x, r.bottom() - h, barW, Math.max(1.5F, h), Math.min(2.0F, barW * 0.3F), color);
        }
    }

    /** Horizontal histogram used for latency distribution. */
    public static void histogram(DrawContext ctx, MacGlassKit.Rect r, float scale, float alpha, int[] buckets,
                                 int tint) {
        if (buckets == null || buckets.length == 0) return;
        int max = 1;
        for (int b : buckets) max = Math.max(max, b);
        float rowH = r.h() / buckets.length;
        for (int i = 0; i < buckets.length; i++) {
            float w = r.w() * (buckets[i] / (float) max);
            MacCanvas.roundRect(ctx, r.x(), r.y() + i * rowH, Math.max(2.0F, w), rowH - 2.0F, 2.0F,
                MacStyle.alpha(tint, alpha * (0.35F + 0.65F * (buckets[i] / (float) max))));
        }
    }

    /** Line chart with an optional filled area underneath. */
    public static void line(DrawContext ctx, MacGlassKit.Rect r, float scale, float alpha, Series series,
                            boolean filled) {
        if (series == null || series.values() == null || series.values().length < 2) return;
        float min = Float.MAX_VALUE;
        float max = -Float.MAX_VALUE;
        for (float v : series.values()) {
            min = Math.min(min, v);
            max = Math.max(max, v);
        }
        float span = Math.max(0.0001F, max - min);
        float stepX = r.w() / (series.values().length - 1);
        float prevX = r.x();
        float prevY = r.bottom() - (series.values()[0] - min) / span * r.h();
        for (int i = 1; i < series.values().length; i++) {
            float x = r.x() + i * stepX;
            float y = r.bottom() - (series.values()[i] - min) / span * r.h();
            if (filled) {
                MacPaths.fill(ctx, prevX, prevY, 1.0F, new float[]{0.0F, 0.0F, 1.0F, 0.0F, 1.0F, 1.0F, 0.0F, 1.0F},
                    0);
                float bandTop = Math.min(prevY, y);
                MacCanvas.fill(ctx, prevX, bandTop, Math.max(1.0F, x - prevX), r.bottom() - bandTop,
                    MacStyle.alpha(series.tint(), alpha * 0.14F));
            }
            MacIcons.line(ctx, prevX, prevY, x, y, Math.max(1.2F, 1.6F * scale),
                MacStyle.alpha(series.tint(), alpha));
            prevX = x;
            prevY = y;
        }
        MacCanvas.circle(ctx, prevX, prevY, 2.6F * scale, MacStyle.alpha(series.tint(), alpha));
    }

    /** Multi-series line chart sharing one scale. */
    public static void multiLine(DrawContext ctx, MacGlassKit.Rect r, float scale, float alpha, List<Series> series) {
        for (Series s : series) line(ctx, r, scale, alpha, s, false);
    }

    /** Heat map grid (values 0..1). */
    public static void heatmap(DrawContext ctx, MacGlassKit.Rect r, float scale, float alpha, float[][] values,
                               int tint) {
        if (values == null || values.length == 0) return;
        int rows = values.length;
        int cols = values[0].length;
        float cellW = r.w() / Math.max(1, cols);
        float cellH = r.h() / Math.max(1, rows);
        for (int y = 0; y < rows; y++) {
            for (int x = 0; x < cols; x++) {
                float v = MacAnim.clamp(values[y][x]);
                MacCanvas.roundRect(ctx, r.x() + x * cellW, r.y() + y * cellH, cellW - 1.5F, cellH - 1.5F, 2.0F,
                    MacStyle.alpha(tint, alpha * (0.10F + 0.85F * v)));
            }
        }
    }

    /** Ring distribution; slices must sum to about 1. */
    public static void donut(DrawContext ctx, float cx, float cy, float radius, float thickness, float scale,
                             float alpha, float[] slices, int[] tints) {
        float start = -90.0F;
        for (int i = 0; i < slices.length; i++) {
            float sweep = 360.0F * MacAnim.clamp(slices[i]);
            MacPaths.arc(ctx, cx, cy, radius, start, start + sweep, thickness,
                MacStyle.alpha(tints[i % tints.length], alpha));
            start += sweep;
        }
    }

    /** Compact inline bar strip (sparkline variant with columns). */
    public static void strip(DrawContext ctx, MacGlassKit.Rect r, float alpha, float[] values, int tint) {
        if (values == null || values.length == 0) return;
        float max = 0.0001F;
        for (float v : values) max = Math.max(max, v);
        float barW = r.w() / values.length;
        for (int i = 0; i < values.length; i++) {
            float h = Math.max(1.5F, r.h() * (values[i] / max));
            MacCanvas.fill(ctx, r.x() + i * barW, r.bottom() - h, Math.max(1.0F, barW - 1.0F), h,
                MacStyle.alpha(tint, alpha * (0.4F + 0.6F * (values[i] / max))));
        }
    }

    /** Legend row for multi-series charts. */
    public static void legend(DrawContext ctx, float x, float y, float scale, float alpha, List<Series> series) {
        float cursor = x;
        for (Series s : series) {
            MacCanvas.circle(ctx, cursor + 4.0F * scale, y + 6.0F * scale, 3.5F * scale,
                MacStyle.alpha(s.tint(), alpha));
            MacType.draw(ctx, MacType.Role.FOOTNOTE, s.label(), cursor + 12.0F * scale, y, scale,
                MacStyle.alpha(MacStyle.TEXT_60, alpha));
            cursor += 12.0F * scale + MacType.width(MacType.Role.FOOTNOTE, s.label(), scale) + 16.0F * scale;
        }
    }

    /** Rolling sample buffer used by live charts. */
    public static final class Buffer {
        private final float[] data;
        private int cursor;
        private int filled;

        public Buffer(int size) {
            this.data = new float[Math.max(2, size)];
        }

        public void push(float value) {
            data[cursor] = value;
            cursor = (cursor + 1) % data.length;
            filled = Math.min(data.length, filled + 1);
        }

        public float[] snapshot() {
            float[] out = new float[filled];
            int start = (cursor - filled + data.length) % data.length;
            for (int i = 0; i < filled; i++) {
                out[i] = data[(start + i) % data.length];
            }
            return out;
        }

        public int size() {
            return filled;
        }
    }

    /** Builds a synthetic series (deterministic) for demo dashboards. */
    public static float[] synthetic(int count, float base, float amplitude, int seed) {
        float[] out = new float[Math.max(2, count)];
        for (int i = 0; i < out.length; i++) {
            float noise = MacNoise.perlin(i * 0.18F + seed, seed * 0.5F);
            out[i] = base + noise * amplitude + MacNoise.hash(i * 7 + seed) * amplitude * 0.3F;
        }
        return out;
    }

    /** Buckets a list of millisecond latencies for {@link #histogram}. */
    public static int[] latencyBuckets(List<Long> samples, int buckets) {
        int[] out = new int[Math.max(1, buckets)];
        if (samples == null) return out;
        for (long sample : samples) {
            int index = (int) Math.min(out.length - 1, Math.max(0, sample / 25L));
            out[index]++;
        }
        return out;
    }

    public static List<Series> of(Series... series) {
        List<Series> list = new ArrayList<>();
        for (Series s : series) list.add(s);
        return list;
    }
}
