package dev.clutch.ui.mac;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;

/**
 * Procedural animated wallpapers, drawn entirely with the desktop's immediate
 * engine (gradients, soft glow blobs, noise fields and polygons) so they cost
 * nothing to ship and animate forever. Modes range from calm mesh gradients to
 * aurora ribbons, starfields, oceans and a grid horizon.
 */
@Environment(EnvType.CLIENT)
public final class MacWallpaper {
    private MacWallpaper() {}

    public enum Mode {
        MESH("Mesh Gradient"),
        AURORA("Aurora"),
        RIBBONS("Aurora Ribbons"),
        NEBULA("Nebula"),
        STARFIELD("Starfield"),
        DEEP_SPACE("Deep Space"),
        WAVES("Ocean Waves"),
        SILK("Silk"),
        PLASMA("Plasma"),
        BOKEH("Bokeh"),
        RAIN("Rainfall"),
        GRID("Grid Horizon"),
        MOUNTAINS("Mountain Mist"),
        LAVA("Ember"),
        FOREST("Forest Dusk"),
        SUNSET("Sunset"),
        CITY("City Glow"),
        CANDY("Candy"),
        MATRIX("Cascade"),
        VORONOI("Crystal"),
        DESERT("Desert Dunes"),
        VAPORWAVE("Vaporwave"),
        DEEP_SEA("Deep Sea"),
        SANDSTORM("Sandstorm"),
        LOFI("Lo-Fi Room"),
        SUPERNOVA("Supernova");

        private final String title;

        Mode(String title) {
            this.title = title;
        }

        public String title() {
            return title;
        }
    }

    public static final Mode[] MODES = Mode.values();

    public static Mode byIndex(int index) {
        if (MODES.length == 0) return Mode.MESH;
        return MODES[Math.floorMod(index, MODES.length)];
    }

    public static int indexOf(Mode mode) {
        for (int i = 0; i < MODES.length; i++) {
            if (MODES[i] == mode) return i;
        }
        return 0;
    }

    /** Seconds since the client started, used to drive every mode. */
    public static float time() {
        return System.nanoTime() / 1_000_000_000.0F;
    }

    // --- Helpers -------------------------------------------------------------

    private static void fillGradient(DrawContext ctx, float x, float y, float w, float h, int top, int bottom) {
        MacCanvas.verticalGradient(ctx, x, y, w, h, top, bottom);
    }

    /** Soft radial light blob built from the glow pipeline. */
    private static void blob(DrawContext ctx, float cx, float cy, float radius, int color) {
        if (radius <= 0.5F || (color >>> 24) == 0) return;
        MacCanvas.shadow(ctx, cx - radius, cy - radius, radius * 2.0F, radius * 2.0F, radius * 0.5F,
            radius * 1.25F, color);
    }

    private static void star(DrawContext ctx, float x, float y, float r, float alpha, int tint) {
        MacCanvas.circle(ctx, x, y, r, MacStyle.alpha(tint, alpha));
    }

    private static void softLine(DrawContext ctx, float x1, float y1, float x2, float y2, float th, int color) {
        MacIcons.line(ctx, x1, y1, x2, y2, th, color);
    }

    private static int mix(int a, int b, float t) {
        return MacStyle.blend(a, b, t);
    }

    // --- Entry ---------------------------------------------------------------

    /** Draws the requested wallpaper filling {@code w x h}. */
    public static void draw(DrawContext ctx, Mode mode, float w, float h, float alpha) {
        if (w <= 1.0F || h <= 1.0F) return;
        float t = time();
        switch (mode) {
            case MESH -> mesh(ctx, w, h, alpha, t);
            case AURORA -> aurora(ctx, w, h, alpha, t);
            case RIBBONS -> ribbons(ctx, w, h, alpha, t);
            case NEBULA -> nebula(ctx, w, h, alpha, t);
            case STARFIELD -> starfield(ctx, w, h, alpha, t);
            case DEEP_SPACE -> deepSpace(ctx, w, h, alpha, t);
            case WAVES -> waves(ctx, w, h, alpha, t);
            case SILK -> silk(ctx, w, h, alpha, t);
            case PLASMA -> plasma(ctx, w, h, alpha, t);
            case BOKEH -> bokeh(ctx, w, h, alpha, t);
            case RAIN -> rain(ctx, w, h, alpha, t);
            case GRID -> gridHorizon(ctx, w, h, alpha, t);
            case MOUNTAINS -> mountains(ctx, w, h, alpha, t);
            case LAVA -> ember(ctx, w, h, alpha, t);
            case FOREST -> forest(ctx, w, h, alpha, t);
            case SUNSET -> sunset(ctx, w, h, alpha, t);
            case CITY -> city(ctx, w, h, alpha, t);
            case CANDY -> candy(ctx, w, h, alpha, t);
            case MATRIX -> cascade(ctx, w, h, alpha, t);
            case VORONOI -> crystal(ctx, w, h, alpha, t);
            case DESERT -> desert(ctx, w, h, alpha, t);
            case VAPORWAVE -> vaporwave(ctx, w, h, alpha, t);
            case DEEP_SEA -> deepSea(ctx, w, h, alpha, t);
            case SANDSTORM -> sandstorm(ctx, w, h, alpha, t);
            case LOFI -> lofi(ctx, w, h, alpha, t);
            case SUPERNOVA -> supernova(ctx, w, h, alpha, t);
        }
    }

    // --- Modes ---------------------------------------------------------------

    private static void mesh(DrawContext ctx, float w, float h, float a, float t) {
        fillGradient(ctx, 0, 0, w, h, MacStyle.alpha(0xFF0E1230, a), MacStyle.alpha(0xFF2A1440, a));
        int[] tints = {0xFF4C6FFF, 0xFF9E4CFF, 0xFF2FD4C8, 0xFFFF5FA2};
        for (int i = 0; i < 6; i++) {
            float px = (0.5F + 0.42F * (float) Math.sin(t * 0.13F + i * 1.7F)) * w;
            float py = (0.5F + 0.40F * (float) Math.cos(t * 0.11F + i * 2.1F)) * h;
            float r = (0.26F + 0.10F * (float) Math.sin(t * 0.21F + i)) * Math.max(w, h);
            blob(ctx, px, py, r, MacStyle.alpha(0xCCFFFFFF & mix(tints[i % 4], tints[(i + 1) % 4], 0.5F), a * 0.30F));
        }
        fillGradient(ctx, 0, 0, w, h, MacStyle.alpha(0x22000000, a), MacStyle.alpha(0x88101018, a));
    }

    private static void aurora(DrawContext ctx, float w, float h, float a, float t) {
        fillGradient(ctx, 0, 0, w, h, MacStyle.alpha(0xFF040A1C, a), MacStyle.alpha(0xFF0A1430, a));
        for (int i = 0; i < 5; i++) {
            float y = h * (0.20F + i * 0.11F);
            float wobble = 0.06F * (float) Math.sin(t * 0.35F + i * 1.3F);
            int color = i % 2 == 0 ? 0xFF36F2B0 : 0xFF74C8FF;
            for (int cx = 0; cx < 34; cx++) {
                float u = cx / 33.0F;
                float px = u * w;
                float py = y + (float) Math.sin(u * 5.0F + t * 0.6F + i) * h * wobble
                    + MacNoise.perlin(u * 3.0F + i, t * 0.25F) * h * 0.05F;
                blob(ctx, px, py, w * 0.075F, MacStyle.alpha(color, a * 0.10F));
            }
        }
        // Stars behind the aurora.
        for (int i = 0; i < 90; i++) {
            float sx = MacNoise.hash(i * 7 + 3) * w;
            float sy = MacNoise.hash(i * 13 + 11) * h * 0.55F;
            float tw = 0.4F + 0.6F * (0.5F + 0.5F * (float) Math.sin(t * 1.6F + i));
            star(ctx, sx, sy, 0.9F + MacNoise.hash(i) * 1.2F, a * tw * 0.8F, 0xFFFFFF);
        }
    }

    private static void ribbons(DrawContext ctx, float w, float h, float a, float t) {
        fillGradient(ctx, 0, 0, w, h, MacStyle.alpha(0xFF05030F, a), MacStyle.alpha(0xFF140A26, a));
        int[] palette = {0xFF7A5CFF, 0xFF36E0C0, 0xFFFF6FB5, 0xFF5CA8FF};
        for (int band = 0; band < 4; band++) {
            int color = palette[band % palette.length];
            for (int step = 0; step < 40; step++) {
                float u = step / 39.0F;
                float px = u * w;
                float py = h * (0.28F + band * 0.14F)
                    + (float) Math.sin(u * 6.2F + t * 0.5F + band * 1.1F) * h * 0.10F
                    + MacNoise.fbm(u * 4.0F + band * 3.0F, t * 0.2F, 3, 2.0F, 0.5F) * h * 0.07F;
                blob(ctx, px, py, w * 0.06F, MacStyle.alpha(color, a * 0.12F));
            }
        }
    }

    private static void nebula(DrawContext ctx, float w, float h, float a, float t) {
        fillGradient(ctx, 0, 0, w, h, MacStyle.alpha(0xFF05060E, a), MacStyle.alpha(0xFF0B0A1A, a));
        int[] clouds = {0xFF6C4CFF, 0xFFFF4C9E, 0xFF2FA8FF, 0xFF8CFFDA};
        for (int i = 0; i < 7; i++) {
            float px = (0.15F + 0.7F * MacNoise.value(i * 3.1F, t * 0.03F)) * w;
            float py = (0.15F + 0.7F * MacNoise.value(i * 5.7F + 40.0F, t * 0.025F)) * h;
            float r = (0.18F + 0.12F * MacNoise.value(i * 1.7F, t * 0.02F)) * Math.max(w, h);
            blob(ctx, px, py, r, MacStyle.alpha(clouds[i % clouds.length], a * 0.16F));
        }
        for (int i = 0; i < 140; i++) {
            float sx = MacNoise.hash(i * 31 + 5) * w;
            float sy = MacNoise.hash(i * 17 + 29) * h;
            star(ctx, sx, sy, 0.8F + MacNoise.hash(i * 3) * 1.4F,
                a * (0.25F + 0.55F * MacNoise.hash(i * 11)), 0xEAF2FF);
        }
    }

    private static void starfield(DrawContext ctx, float w, float h, float a, float t) {
        fillGradient(ctx, 0, 0, w, h, MacStyle.alpha(0xFF02040C, a), MacStyle.alpha(0xFF0A0E22, a));
        for (int i = 0; i < 220; i++) {
            float depth = 0.3F + MacNoise.hash(i * 5) * 0.7F;
            float sx = MacNoise.hash(i * 37 + 7) * w;
            float sy = (MacNoise.hash(i * 53 + 13) * h + t * 6.0F * depth) % h;
            float r = 0.6F + depth * 1.6F;
            float tw = 0.6F + 0.4F * (float) Math.sin(t * (0.8F + depth) + i);
            star(ctx, sx, sy, r, a * tw * depth, i % 9 == 0 ? 0xBFD8FF : 0xFFFFFF);
        }
        blob(ctx, w * 0.78F, h * 0.24F, w * 0.20F, MacStyle.alpha(0xFF3A5CFF, a * 0.18F));
        blob(ctx, w * 0.18F, h * 0.72F, w * 0.26F, MacStyle.alpha(0xFF7A3AFF, a * 0.14F));
    }

    private static void deepSpace(DrawContext ctx, float w, float h, float a, float t) {
        fillGradient(ctx, 0, 0, w, h, MacStyle.alpha(0xFF01030A, a), MacStyle.alpha(0xFF060A18, a));
        // Slow rotating galaxy core.
        float cx = w * (0.5F + 0.05F * (float) Math.sin(t * 0.05F));
        float cy = h * 0.52F;
        for (int arm = 0; arm < 2; arm++) {
            for (int i = 0; i < 46; i++) {
                float u = i / 45.0F;
                double ang = u * 5.2 + arm * Math.PI + t * 0.05;
                float rad = u * Math.min(w, h) * 0.46F;
                float px = cx + (float) Math.cos(ang) * rad;
                float py = cy + (float) Math.sin(ang) * rad * 0.42F;
                blob(ctx, px, py, w * 0.045F * (1.0F - u * 0.5F),
                    MacStyle.alpha(u < 0.4F ? 0xFFFFE9C0 : 0xFF8FB8FF, a * 0.16F * (1.0F - u * 0.6F)));
            }
        }
        blob(ctx, cx, cy, Math.min(w, h) * 0.16F, MacStyle.alpha(0xFFFFF0D0, a * 0.30F));
        for (int i = 0; i < 160; i++) {
            star(ctx, MacNoise.hash(i * 23) * w, MacNoise.hash(i * 41 + 9) * h,
                0.7F + MacNoise.hash(i * 7) * 1.3F, a * (0.3F + 0.5F * MacNoise.hash(i)), 0xFFFFFF);
        }
    }

    private static void waves(DrawContext ctx, float w, float h, float a, float t) {
        fillGradient(ctx, 0, 0, w, h, MacStyle.alpha(0xFF04203A, a), MacStyle.alpha(0xFF0A1030, a));
        int[] tint = {0xFF0E4C7A, 0xFF1166A0, 0xFF2E8FD0, 0xFF64B6E8};
        for (int band = 0; band < 5; band++) {
            int color = tint[band % tint.length];
            float baseY = h * (0.42F + band * 0.11F);
            for (int seg = 0; seg < 40; seg++) {
                float u = seg / 39.0F;
                float px = u * w;
                float py = baseY + (float) Math.sin(u * 7.0F + t * (0.7F + band * 0.12F) + band) * h * 0.028F
                    + MacNoise.perlin(u * 3.0F + band * 4.0F, t * 0.35F) * h * 0.02F;
                MacCanvas.circle(ctx, px, py, 8.0F, MacStyle.alpha(color, a * 0.55F));
            }
        }
        blob(ctx, w * 0.5F, h * 0.10F, w * 0.40F, MacStyle.alpha(0xFFFFE0A0, a * 0.20F));
    }

    private static void silk(DrawContext ctx, float w, float h, float a, float t) {
        fillGradient(ctx, 0, 0, w, h, MacStyle.alpha(0xFF160B2E, a), MacStyle.alpha(0xFF2B0F3A, a));
        for (int i = 0; i < 26; i++) {
            float u = i / 25.0F;
            float y = h * (0.06F + u * 0.9F);
            for (int seg = 0; seg < 18; seg++) {
                float v = seg / 17.0F;
                float x = v * w;
                float amp = MacNoise.perlin(v * 2.4F + i * 0.3F, t * 0.22F) * h * 0.045F;
                blob(ctx, x, y + amp, w * 0.055F,
                    MacStyle.alpha(i % 3 == 0 ? 0xFFFF8AD8 : 0xFF8AA8FF, a * 0.045F));
            }
        }
    }

    private static void plasma(DrawContext ctx, float w, float h, float a, float t) {
        fillGradient(ctx, 0, 0, w, h, MacStyle.alpha(0xFF0A0618, a), MacStyle.alpha(0xFF1A0A28, a));
        for (int i = 0; i < 12; i++) {
            float px = (0.5F + 0.46F * (float) Math.sin(t * 0.18F + i * 1.9F)) * w;
            float py = (0.5F + 0.44F * (float) Math.cos(t * 0.15F + i * 2.4F)) * h;
            float r = (0.10F + 0.08F * (float) Math.sin(t * 0.3F + i * 1.1F)) * Math.max(w, h);
            int c = i % 3 == 0 ? 0xFFFF4C88 : i % 3 == 1 ? 0xFF4CFFC6 : 0xFF6C8CFF;
            blob(ctx, px, py, Math.max(8.0F, r), MacStyle.alpha(c, a * 0.22F));
        }
    }

    private static void bokeh(DrawContext ctx, float w, float h, float a, float t) {
        fillGradient(ctx, 0, 0, w, h, MacStyle.alpha(0xFF100A1E, a), MacStyle.alpha(0xFF241436, a));
        for (int i = 0; i < 30; i++) {
            float depth = 0.35F + MacNoise.hash(i * 9) * 0.65F;
            float px = (MacNoise.hash(i * 29) * w + t * 5.0F * depth) % w;
            float py = (MacNoise.hash(i * 43 + 5) * h + t * 3.0F * depth) % h;
            float r = (6.0F + depth * 26.0F);
            int tint = i % 4 == 0 ? 0xFFFFD8A0 : i % 4 == 1 ? 0xFFA0D8FF : i % 4 == 2 ? 0xFFFFA0D8 : 0xFFD8FFA0;
            MacPaths.outlineCircle(ctx, px, py, r, Math.max(1.0F, r * 0.16F), MacStyle.alpha(tint, a * 0.22F));
            blob(ctx, px, py, r * 1.1F, MacStyle.alpha(tint, a * 0.06F));
        }
        MacCanvas.vignette(ctx, w, h, a * 0.6F);
    }

    private static void rain(DrawContext ctx, float w, float h, float a, float t) {
        fillGradient(ctx, 0, 0, w, h, MacStyle.alpha(0xFF0A1220, a), MacStyle.alpha(0xFF141C2C, a));
        blob(ctx, w * 0.30F, h * 0.26F, w * 0.34F, MacStyle.alpha(0xFF5C7CB8, a * 0.18F));
        for (int i = 0; i < 120; i++) {
            float speed = 240.0F + MacNoise.hash(i * 5) * 260.0F;
            float x = MacNoise.hash(i * 17) * w;
            float y = (MacNoise.hash(i * 23 + 7) * h + t * speed) % h;
            float len = 12.0F + MacNoise.hash(i * 31) * 22.0F;
            softLine(ctx, x, y, x - len * 0.22F, y + len, 1.2F, MacStyle.alpha(0xC8D8FF, a * 0.30F));
        }
        for (int i = 0; i < 6; i++) {
            float x = MacNoise.hash(i * 71) * w;
            float phase = (t * 0.6F + i) % 1.0F;
            MacPaths.outlineCircle(ctx, x, h * (0.55F + phase * 0.4F), 8.0F + phase * 18.0F,
                1.4F, MacStyle.alpha(0xA8C8FF, a * (1.0F - phase) * 0.35F));
        }
    }

    private static void gridHorizon(DrawContext ctx, float w, float h, float a, float t) {
        fillGradient(ctx, 0, 0, w, h, MacStyle.alpha(0xFF07020E, a), MacStyle.alpha(0xFF1A0440, a));
        float horizon = h * 0.62F;
        blob(ctx, w * 0.5F, horizon, w * 0.55F, MacStyle.alpha(0xFFB14CFF, a * 0.30F));
        blob(ctx, w * 0.5F, horizon, w * 0.26F, MacStyle.alpha(0xFFFF66C8, a * 0.30F));
        // Perspective grid below the horizon.
        for (int i = -12; i <= 12; i++) {
            float x0 = w * 0.5F + i * w * 0.055F;
            softLine(ctx, w * 0.5F, horizon, x0, h, 1.1F, MacStyle.alpha(0xFF8C4CFF, a * 0.35F));
        }
        for (int row = 0; row < 14; row++) {
            float u = row / 13.0F;
            float y = horizon + (float) Math.pow(u, 1.8F) * (h - horizon);
            softLine(ctx, 0, y, w, y, 1.0F, MacStyle.alpha(0xFF8C4CFF, a * 0.22F * (1.0F - u * 0.4F)));
        }
        for (int i = 0; i < 60; i++) {
            star(ctx, MacNoise.hash(i * 13) * w, MacNoise.hash(i * 19) * horizon * 0.9F,
                0.8F + MacNoise.hash(i) * 1.2F, a * (0.3F + 0.5F * MacNoise.hash(i * 3)), 0xE0D0FF);
        }
        softLine(ctx, 0, horizon, w, horizon, 1.6F, MacStyle.alpha(0xFFE0B0FF, a * 0.55F));
    }

    private static void mountains(DrawContext ctx, float w, float h, float a, float t) {
        fillGradient(ctx, 0, 0, w, h, MacStyle.alpha(0xFF0E1A28, a), MacStyle.alpha(0xFF2A3A4C, a));
        blob(ctx, w * 0.62F, h * 0.34F, w * 0.30F, MacStyle.alpha(0xFFFFE6B0, a * 0.30F));
        for (int layer = 0; layer < 4; layer++) {
            float base = h * (0.52F + layer * 0.12F);
            int tint = MacStyle.blend(0xFF4C6A88, 0xFF0E1620, layer / 3.0F);
            int segments = 22;
            float[] pts = new float[(segments + 2) * 2];
            pts[0] = 0.0F;
            pts[1] = 1.0F;
            for (int i = 0; i <= segments; i++) {
                float u = i / (float) segments;
                float ridged = MacNoise.ridged(u * (2.4F + layer) + layer * 7.0F, t * 0.02F, 3);
                pts[(i + 1) * 2] = u;
                pts[(i + 1) * 2 + 1] = (base + (0.30F - ridged * 0.22F) * h) / h;
            }
            pts[(segments + 2) * 2 - 2] = 1.0F;
            pts[(segments + 2) * 2 - 1] = 1.0F;
            MacPaths.fill(ctx, 0, 0, h, pts, MacStyle.alpha(tint, a * 0.9F));
        }
        for (int i = 0; i < 5; i++) {
            float x = (MacNoise.hash(i * 31) * w + t * 8.0F) % w;
            blob(ctx, x, h * (0.60F + i * 0.06F), w * 0.10F, MacStyle.alpha(0xE8F0FF, a * 0.10F));
        }
    }

    private static void ember(DrawContext ctx, float w, float h, float a, float t) {
        fillGradient(ctx, 0, 0, w, h, MacStyle.alpha(0xFF140404, a), MacStyle.alpha(0xFF2A0A04, a));
        blob(ctx, w * 0.5F, h * 0.86F, w * 0.55F, MacStyle.alpha(0xFFFF5A18, a * 0.30F));
        for (int i = 0; i < 70; i++) {
            float speed = 20.0F + MacNoise.hash(i * 7) * 60.0F;
            float x = (MacNoise.hash(i * 13) * w + (float) Math.sin(t * 0.4F + i) * 30.0F + w) % w;
            float y = h - ((MacNoise.hash(i * 19) * h + t * speed) % h);
            float r = 0.8F + MacNoise.hash(i * 23) * 2.0F;
            float life = 1.0F - y / h;
            star(ctx, x, y, r, a * (0.25F + life * 0.6F), i % 4 == 0 ? 0xFFD0C0FF : 0xFFFFB060);
        }
    }

    private static void forest(DrawContext ctx, float w, float h, float a, float t) {
        fillGradient(ctx, 0, 0, w, h, MacStyle.alpha(0xFF0A1A14, a), MacStyle.alpha(0xFF16301F, a));
        blob(ctx, w * 0.30F, h * 0.24F, w * 0.30F, MacStyle.alpha(0xFFB0E8A0, a * 0.20F));
        for (int layer = 0; layer < 5; layer++) {
            int tint = MacStyle.blend(0xFF2E5C3A, 0xFF07120C, layer / 4.0F);
            float base = h * (0.56F + layer * 0.10F);
            int count = 10 + layer * 4;
            for (int i = 0; i < count; i++) {
                float u = (i + 0.5F) / count;
                float jitter = MacNoise.perlin(u * 6.0F + layer * 5.0F, t * 0.06F) * 0.04F;
                float trunkX = (u + jitter) * w;
                float height = h * (0.16F + 0.10F * MacNoise.hash(i * 7 + layer * 31));
                MacCanvas.roundRect(ctx, trunkX - 1.2F, base - height * 0.3F, 2.4F, height * 0.9F,
                    1.0F, MacStyle.alpha(tint, a * 0.95F));
                blob(ctx, trunkX, base - height * 0.75F, w * 0.045F, MacStyle.alpha(tint, a * 0.55F));
            }
        }
        for (int i = 0; i < 4; i++) {
            float x = (MacNoise.hash(i * 29) * w + t * 10.0F) % w;
            blob(ctx, x, h * (0.62F + i * 0.05F), w * 0.14F, MacStyle.alpha(0xE0FFF0, a * 0.07F));
        }
    }

    private static void sunset(DrawContext ctx, float w, float h, float a, float t) {
        fillGradient(ctx, 0, 0, w, h, MacStyle.alpha(0xFF1A0A2E, a), MacStyle.alpha(0xFFFF6A3C, a));
        fillGradient(ctx, 0, h * 0.55F, w, h * 0.45F, MacStyle.alpha(0x99FF8A4C, a),
            MacStyle.alpha(0xFF2A0A2E, a));
        float sunY = h * (0.72F + 0.01F * (float) Math.sin(t * 0.1F));
        blob(ctx, w * 0.5F, sunY, w * 0.22F, MacStyle.alpha(0xFFFFD06A, a * 0.55F));
        MacCanvas.circle(ctx, w * 0.5F, sunY, w * 0.075F, MacStyle.alpha(0xFFFFF0C0, a * 0.85F));
        for (int i = 0; i < 5; i++) {
            float y = sunY - h * 0.02F + i * h * 0.012F;
            softLine(ctx, w * 0.5F - w * 0.30F, y, w * 0.5F + w * 0.30F, y, 1.6F,
                MacStyle.alpha(0xFF2A0A2E, a * 0.30F));
        }
        for (int i = 0; i < 3; i++) {
            float x = (MacNoise.hash(i * 37) * w + t * 6.0F) % w;
            blob(ctx, x, h * 0.30F, w * 0.10F, MacStyle.alpha(0xFFFFC0D0, a * 0.10F));
        }
    }

    private static void city(DrawContext ctx, float w, float h, float a, float t) {
        fillGradient(ctx, 0, 0, w, h, MacStyle.alpha(0xFF060614, a), MacStyle.alpha(0xFF241046, a));
        blob(ctx, w * 0.5F, h * 0.5F, w * 0.5F, MacStyle.alpha(0xFF6C3CFF, a * 0.20F));
        int buildings = 26;
        for (int i = 0; i < buildings; i++) {
            float u = i / (float) buildings;
            float bw = w / buildings * 0.86F;
            float x = u * w;
            float bh = h * (0.16F + 0.34F * MacNoise.hash(i * 13 + 5));
            float y = h - bh;
            MacCanvas.roundRect(ctx, x, y, bw, bh, Math.min(3.0F, bw * 0.2F),
                MacStyle.alpha(0xFF0A0A18, a * 0.95F));
            for (int wy = 0; wy < (int) (bh / 16.0F); wy++) {
                for (int wx = 0; wx < 2; wx++) {
                    float lx = x + bw * (0.22F + wx * 0.4F);
                    float ly = y + 6.0F + wy * 16.0F;
                    float flicker = MacNoise.hash(i * 31 + wy * 7 + wx);
                    boolean lit = flicker > 0.45F + 0.25F * (float) Math.sin(t * 0.6F + i + wy);
                    MacCanvas.fill(ctx, lx, ly, bw * 0.16F, 5.0F,
                        MacStyle.alpha(lit ? 0xFFFFE39A : 0x22FFFFFF, a * 0.75F));
                }
            }
        }
        for (int i = 0; i < 60; i++) {
            star(ctx, MacNoise.hash(i * 11) * w, MacNoise.hash(i * 17) * h * 0.45F,
                0.7F + MacNoise.hash(i * 3) * 1.0F, a * 0.4F, 0xD8E0FF);
        }
    }

    private static void candy(DrawContext ctx, float w, float h, float a, float t) {
        fillGradient(ctx, 0, 0, w, h, MacStyle.alpha(0xFFFFC0E0, a), MacStyle.alpha(0xFF7AC8FF, a));
        int[] tints = {0xFFFF8AC8, 0xFFFFD08A, 0xFF8AD8FF, 0xFFC88AFF, 0xFF8AFFD0};
        for (int i = 0; i < 9; i++) {
            float px = (0.5F + 0.45F * (float) Math.sin(t * 0.16F + i * 1.4F)) * w;
            float py = (0.5F + 0.42F * (float) Math.cos(t * 0.13F + i * 1.8F)) * h;
            float r = (0.12F + 0.07F * (float) Math.sin(t * 0.25F + i)) * Math.max(w, h);
            blob(ctx, px, py, Math.max(12.0F, r), MacStyle.alpha(tints[i % tints.length], a * 0.35F));
        }
        MacCanvas.vignette(ctx, w, h, a * 0.4F);
    }

    private static void cascade(DrawContext ctx, float w, float h, float a, float t) {
        fillGradient(ctx, 0, 0, w, h, MacStyle.alpha(0xFF020A04, a), MacStyle.alpha(0xFF04120A, a));
        int columns = Math.max(12, (int) (w / 26.0F));
        for (int c = 0; c < columns; c++) {
            float x = c * (w / columns);
            float speed = 40.0F + MacNoise.hash(c * 7) * 90.0F;
            float offset = MacNoise.hash(c * 13) * h;
            float head = (offset + t * speed) % (h + 160.0F) - 80.0F;
            int length = 6 + (int) (MacNoise.hash(c * 17) * 12.0F);
            for (int i = 0; i < length; i++) {
                float y = head - i * 13.0F;
                if (y < -20.0F || y > h + 20.0F) continue;
                float fade = 1.0F - i / (float) length;
                String glyph = String.valueOf((char) ('0' + (int) (MacNoise.hash(c * 31 + i * 5 + (int) (t * 6.0F)) * 10.0F)));
                MacType.draw(ctx, MacType.Role.FOOTNOTE, glyph, x, y, 1.0F,
                    MacStyle.alpha(i == 0 ? 0xFFE0FFE0 : 0xFF3CFF7A, a * fade * 0.85F));
            }
        }
        blob(ctx, w * 0.5F, h * 0.5F, w * 0.4F, MacStyle.alpha(0xFF18FF60, a * 0.06F));
    }

    private static void crystal(DrawContext ctx, float w, float h, float a, float t) {
        fillGradient(ctx, 0, 0, w, h, MacStyle.alpha(0xFF0A1024, a), MacStyle.alpha(0xFF1A1030, a));
        int cells = 7;
        for (int i = 0; i < cells; i++) {
            float cx = (MacNoise.hash(i * 23) * 0.8F + 0.1F) * w + (float) Math.sin(t * 0.1F + i) * w * 0.02F;
            float cy = (MacNoise.hash(i * 31 + 3) * 0.8F + 0.1F) * h;
            float radius = (0.10F + MacNoise.hash(i * 41) * 0.14F) * Math.min(w, h);
            int sides = 6;
            float rotation = t * 0.12F + i;
            int tint = i % 2 == 0 ? 0xFF8CD8FF : 0xFFC08CFF;
            for (int edge = 0; edge < sides; edge++) {
                double a0 = rotation + edge * (Math.PI * 2.0 / sides);
                double a1 = rotation + (edge + 1) * (Math.PI * 2.0 / sides);
                float x0 = cx + (float) Math.cos(a0) * radius;
                float y0 = cy + (float) Math.sin(a0) * radius;
                float x1 = cx + (float) Math.cos(a1) * radius;
                float y1 = cy + (float) Math.sin(a1) * radius;
                softLine(ctx, x0, y0, x1, y1, 1.6F, MacStyle.alpha(tint, a * 0.45F));
                softLine(ctx, cx, cy, x0, y0, 1.0F, MacStyle.alpha(tint, a * 0.18F));
            }
            blob(ctx, cx, cy, radius * 1.4F, MacStyle.alpha(tint, a * 0.10F));
        }
        for (int i = 0; i < 90; i++) {
            star(ctx, MacNoise.hash(i * 7) * w, MacNoise.hash(i * 19) * h,
                0.6F + MacNoise.hash(i * 3) * 1.1F, a * 0.35F, 0xC8E0FF);
        }
    }
    private static void desert(DrawContext ctx, float w, float h, float a, float t) {
        fillGradient(ctx, 0, 0, w, h, MacStyle.alpha(0xFF2A1A3A, a), MacStyle.alpha(0xFFE8A05C, a));
        blob(ctx, w * 0.5F, h * 0.72F, w * 0.34F, MacStyle.alpha(0xFFFFD8A0, a * 0.35F));
        MacCanvas.circle(ctx, w * 0.5F, h * 0.70F, w * 0.06F, MacStyle.alpha(0xFFFFF0D0, a * 0.8F));
        for (int layer = 0; layer < 5; layer++) {
            float base = h * (0.60F + layer * 0.09F);
            int tint = MacStyle.blend(0xFFD9A46A, 0xFF4A2A34, layer / 4.0F);
            int segments = 24;
            float[] pts = new float[(segments + 2) * 2];
            pts[0] = 0.0F;
            pts[1] = 1.0F;
            for (int i = 0; i <= segments; i++) {
                float u = i / (float) segments;
                float wave = MacNoise.perlin(u * (2.0F + layer * 0.8F) + layer * 5.0F, t * 0.02F);
                pts[(i + 1) * 2] = u;
                pts[(i + 1) * 2 + 1] = (base + wave * h * 0.05F) / h;
            }
            pts[(segments + 2) * 2 - 2] = 1.0F;
            pts[(segments + 2) * 2 - 1] = 1.0F;
            MacPaths.fill(ctx, 0, 0, h, pts, MacStyle.alpha(tint, a * 0.95F));
        }
        for (int i = 0; i < 40; i++) {
            float x = (MacNoise.hash(i * 13) * w + t * 14.0F) % w;
            float y = h * (0.68F + MacNoise.hash(i * 7) * 0.24F);
            star(ctx, x, y, 0.7F, a * 0.35F, 0xFFF0D8);
        }
    }

    private static void vaporwave(DrawContext ctx, float w, float h, float a, float t) {
        fillGradient(ctx, 0, 0, w, h, MacStyle.alpha(0xFF1B0B3A, a), MacStyle.alpha(0xFFFF5FA2, a));
        float sunY = h * 0.44F;
        blob(ctx, w * 0.5F, sunY, w * 0.26F, MacStyle.alpha(0xFFFFC46A, a * 0.45F));
        MacCanvas.circle(ctx, w * 0.5F, sunY, w * 0.09F, MacStyle.alpha(0xFFFFF0C0, a * 0.9F));
        for (int i = 0; i < 7; i++) {
            float y = sunY - w * 0.09F + i * w * 0.018F;
            softLine(ctx, w * 0.5F - w * 0.16F, y, w * 0.5F + w * 0.16F, y, 2.2F,
                MacStyle.alpha(0xFF1B0B3A, a * 0.35F));
        }
        float horizon = h * 0.62F;
        softLine(ctx, 0, horizon, w, horizon, 2.0F, MacStyle.alpha(0xFF6CFFE0, a * 0.7F));
        for (int i = -14; i <= 14; i++) {
            softLine(ctx, w * 0.5F, horizon, w * 0.5F + i * w * 0.05F, h, 1.2F,
                MacStyle.alpha(0xFF6CFFE0, a * 0.35F));
        }
        for (int row = 0; row < 16; row++) {
            float u = row / 15.0F;
            float y = horizon + (float) Math.pow(u, 1.7F) * (h - horizon);
            softLine(ctx, 0, y, w, y, 1.1F, MacStyle.alpha(0xFFFF5FA2, a * 0.3F));
        }
        for (int i = 0; i < 50; i++) {
            star(ctx, MacNoise.hash(i * 17) * w, MacNoise.hash(i * 23) * horizon * 0.7F, 1.0F,
                a * 0.5F, 0xFFE0C0FF);
        }
    }

    private static void deepSea(DrawContext ctx, float w, float h, float a, float t) {
        fillGradient(ctx, 0, 0, w, h, MacStyle.alpha(0xFF04263C, a), MacStyle.alpha(0xFF010A14, a));
        for (int i = 0; i < 9; i++) {
            float x = w * (0.1F + i * 0.1F) + (float) Math.sin(t * 0.1F + i) * w * 0.01F;
            for (int s = 0; s < 14; s++) {
                float u = s / 13.0F;
                blob(ctx, x + u * w * 0.06F, u * h, w * 0.05F * (1.0F - u * 0.4F),
                    MacStyle.alpha(0xFF8FE8FF, a * 0.05F));
            }
        }
        for (int i = 0; i < 44; i++) {
            float speed = 18.0F + MacNoise.hash(i * 5) * 40.0F;
            float x = MacNoise.hash(i * 11) * w + (float) Math.sin(t * 0.6F + i) * 12.0F;
            float y = h - ((MacNoise.hash(i * 19) * h + t * speed) % h);
            float r = 1.2F + MacNoise.hash(i * 29) * 3.0F;
            MacPaths.outlineCircle(ctx, x, y, r, 1.0F, MacStyle.alpha(0xBFE8FF, a * 0.45F));
        }
        for (int i = 0; i < 5; i++) {
            float x = (MacNoise.hash(i * 41) * w + t * 6.0F) % w;
            blob(ctx, x, h * (0.7F + i * 0.05F), w * 0.12F, MacStyle.alpha(0xFF2FD4C8, a * 0.08F));
        }
    }

    private static void sandstorm(DrawContext ctx, float w, float h, float a, float t) {
        fillGradient(ctx, 0, 0, w, h, MacStyle.alpha(0xFF4A2E1A, a), MacStyle.alpha(0xFFC08A50, a));
        blob(ctx, w * 0.5F, h * 0.4F, w * 0.5F, MacStyle.alpha(0xFFE8C088, a * 0.35F));
        for (int i = 0; i < 130; i++) {
            float depth = 0.3F + MacNoise.hash(i * 3) * 0.7F;
            float speed = 120.0F * depth + 30.0F;
            float y = MacNoise.hash(i * 13) * h;
            float len = 24.0F + MacNoise.hash(i * 7) * 90.0F * depth;
            float x = (MacNoise.hash(i * 17) * w + t * speed) % (w + len) - len;
            softLine(ctx, x, y, x + len, y, 1.0F + depth, MacStyle.alpha(0xFFF0D8B0, a * 0.16F * depth));
        }
        MacCanvas.vignette(ctx, w, h, a * 1.2F);
    }

    private static void lofi(DrawContext ctx, float w, float h, float a, float t) {
        fillGradient(ctx, 0, 0, w, h, MacStyle.alpha(0xFF2A2136, a), MacStyle.alpha(0xFF1A1420, a));
        blob(ctx, w * 0.74F, h * 0.28F, w * 0.30F, MacStyle.alpha(0xFFFFB870, a * 0.30F));
        for (int i = 0; i < 18; i++) {
            float bw = w / 18.0F;
            float x = i * bw;
            float bh = h * (0.10F + 0.22F * MacNoise.hash(i * 9 + 3));
            MacCanvas.roundRect(ctx, x, h * 0.52F - bh, bw * 0.88F, bh, 2.0F,
                MacStyle.alpha(0xFF0E0B16, a * 0.9F));
            for (int wy = 0; wy < 4; wy++) {
                float flicker = MacNoise.hash(i * 13 + wy * 5);
                boolean lit = flicker > 0.5F + 0.2F * (float) Math.sin(t * 0.5F + i + wy);
                MacCanvas.fill(ctx, x + bw * 0.2F, h * 0.52F - bh + 6.0F + wy * 12.0F, bw * 0.22F, 4.0F,
                    MacStyle.alpha(lit ? 0xFFFFE0A0 : 0x22000000, a * 0.7F));
            }
        }
        for (int i = 0; i < 60; i++) {
            float x = MacNoise.hash(i * 31) * w;
            float y = (MacNoise.hash(i * 37) * h + t * 40.0F) % h;
            softLine(ctx, x, y, x + 2.0F, y + 12.0F, 1.0F, MacStyle.alpha(0xC8D8FF, a * 0.18F));
        }
        for (int i = 0; i < 12; i++) {
            float u = i / 11.0F;
            float x = w * 0.22F + (float) Math.sin(t * 0.7F + u * 4.0F) * 14.0F;
            blob(ctx, x, h * 0.74F - u * h * 0.16F, w * 0.02F, MacStyle.alpha(0xFFFFFFFF, a * 0.06F));
        }
    }

    private static void supernova(DrawContext ctx, float w, float h, float a, float t) {
        fillGradient(ctx, 0, 0, w, h, MacStyle.alpha(0xFF07030F, a), MacStyle.alpha(0xFF120622, a));
        float cx = w * 0.5F;
        float cy = h * 0.5F;
        float pulse = 0.86F + 0.14F * (float) Math.sin(t * 1.4F);
        for (int ring = 0; ring < 4; ring++) {
            float phase = (t * 0.22F + ring * 0.25F) % 1.0F;
            float radius = phase * Math.min(w, h) * 0.62F;
            MacPaths.outlineCircle(ctx, cx, cy, radius, Math.max(1.0F, 3.0F * (1.0F - phase)),
                MacStyle.alpha(0xFFB48CFF, a * 0.35F * (1.0F - phase)));
        }
        for (int i = 0; i < 10; i++) {
            double ang = i * (Math.PI * 2.0 / 10.0) + t * 0.06;
            float len = Math.min(w, h) * (0.30F + 0.08F * MacNoise.hash(i));
            softLine(ctx, cx, cy, cx + (float) Math.cos(ang) * len, cy + (float) Math.sin(ang) * len,
                2.0F, MacStyle.alpha(i % 2 == 0 ? 0xFFFFD0FF : 0xFF8CC8FF, a * 0.28F));
        }
        blob(ctx, cx, cy, Math.min(w, h) * 0.22F * pulse, MacStyle.alpha(0xFFFFFFFF, a * 0.45F));
        MacCanvas.circle(ctx, cx, cy, Math.min(w, h) * 0.045F, MacStyle.alpha(0xFFFFFFFF, a * 0.9F));
        for (int i = 0; i < 120; i++) {
            float ang = MacNoise.hash(i * 7) * (float) (Math.PI * 2.0);
            float dist = MacNoise.hash(i * 11) * Math.min(w, h) * 0.55F;
            star(ctx, cx + (float) Math.cos(ang) * dist, cy + (float) Math.sin(ang) * dist,
                0.8F + MacNoise.hash(i * 3) * 1.4F, a * 0.5F, 0xE8D8FF);
        }
    }
}