package dev.clutch.ui.mac;

import dev.clutch.ui.icon.GuiIcons;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;

/**
 * Icon vocabulary for the desktop. Generic glyphs come from the animated
 * {@link GuiIcons} atlas; the macOS status-bar / transport glyphs are drawn as
 * vector shapes through {@link MacCanvas} so they stay crisp at any size and
 * match the system weight.
 */
@Environment(EnvType.CLIENT)
public final class MacIcons {
    private MacIcons() {}

    public static void atlas(DrawContext ctx, GuiIcons.Icon icon, float x, float y, float size, int color) {
        // Immediate-engine atlas draw so icons sit in the custom render batch
        // (under text, above panels) instead of on top via the DrawContext.
        GuiIcons.drawStill(icon, x, y, size, color);
    }

    public static void atlasCentered(DrawContext ctx, GuiIcons.Icon icon, float cx, float cy, float size, int color) {
        atlas(ctx, icon, cx - size * 0.5F, cy - size * 0.5F, size, color);
    }

    // --- Vector glyphs -------------------------------------------------------

    public static void chevron(DrawContext ctx, float cx, float cy, float size, float thickness, int color, boolean down) {
        float halfW = size * 0.5F;
        float halfH = size * 0.32F * (down ? 1.0F : -1.0F);
        line(ctx, cx - halfW, cy - halfH, cx, cy + halfH, thickness, color);
        line(ctx, cx, cy + halfH, cx + halfW, cy - halfH, thickness, color);
    }

    /** Horizontal disclosure chevron: {@code >} when {@code right}, otherwise {@code <}. */
    public static void chevronHorizontal(DrawContext ctx, float cx, float cy, float size, float thickness,
                                         int color, boolean right) {
        float halfH = size * 0.5F;
        float halfW = size * 0.32F * (right ? 1.0F : -1.0F);
        line(ctx, cx - halfW, cy - halfH, cx + halfW, cy, thickness, color);
        line(ctx, cx + halfW, cy, cx - halfW, cy + halfH, thickness, color);
    }

    /** Stroked segment: exact anti-aliased capsule, no dot chaining. */
    public static void line(DrawContext ctx, float x1, float y1, float x2, float y2, float thickness, int color) {
        MacPaths.capsuleAA(ctx, x1, y1, x2, y2, thickness, color);
    }

    /**
     * macOS traffic-light button: a dark rim, the saturated body and a soft top
     * sheen so it reads as a physical, three-dimensional control.
     */
    public static void trafficLight(DrawContext ctx, float cx, float cy, float diameter, int color, float alpha) {
        float r = diameter * 0.5F;
        float rim = Math.max(0.5F, diameter * 0.05F);
        MacCanvas.circle(ctx, cx, cy, r, MacStyle.alpha(0x66000000, alpha));
        MacCanvas.circle(ctx, cx, cy, r - rim, MacStyle.alpha(color, alpha));
        MacCanvas.circleSheen(ctx, cx, cy, r - rim, MacStyle.alpha(0x40FFFFFF, alpha),
            MacStyle.alpha(0x00000000, 0.0F));
        MacCanvas.circleSheen(ctx, cx, cy - r * 0.06F, r - rim * 2.2F, MacStyle.alpha(0x00000000, 0.0F),
            MacStyle.alpha(0x33000000, alpha));
    }

    public static void play(DrawContext ctx, float cx, float cy, float size, int color) {
        // A filled right-pointing triangle, drawn as dense horizontal slices.
        int rows = Math.max(6, Math.round(size * 1.25F));
        float halfW = size * 0.46F;
        for (int i = 0; i < rows; i++) {
            float t = i / (float) (rows - 1);
            float rowWidth = halfW * (1.0F - Math.abs(t - 0.5F) * 2.0F);
            float rowY = cy - size * 0.5F + t * size;
            MacCanvas.fill(ctx, cx - halfW * 0.42F, rowY, Math.max(0.8F, rowWidth * 2.0F),
                Math.max(1.0F, size / rows + 0.7F), color);
        }
    }

    public static void pause(DrawContext ctx, float cx, float cy, float size, int color) {
        float bar = Math.max(1.4F, size * 0.16F);
        float h = size * 1.02F;
        MacCanvas.roundRect(ctx, cx - size * 0.30F - bar * 0.5F, cy - h * 0.5F, bar, h, bar * 0.45F, color);
        MacCanvas.roundRect(ctx, cx + size * 0.30F - bar * 0.5F, cy - h * 0.5F, bar, h, bar * 0.45F, color);
    }

    /** Three centred dots — the macOS "more" affordance. */
    public static void dotsHorizontal(DrawContext ctx, float cx, float cy, float size, int color) {
        float r = Math.max(1.2F, size * 0.09F);
        float gap = size * 0.32F;
        MacCanvas.circle(ctx, cx - gap, cy, r, color);
        MacCanvas.circle(ctx, cx, cy, r, color);
        MacCanvas.circle(ctx, cx + gap, cy, r, color);
    }

    /** Traffic-light glyph shown inside a window button on hover. */
    public static void windowGlyph(DrawContext ctx, int kind, float cx, float cy, float size, int color) {
        float th = Math.max(1.1F, size * 0.14F);
        float arm = size * 0.32F;
        switch (kind) {
            case 0 -> { // close: ×
                line(ctx, cx - arm, cy - arm, cx + arm, cy + arm, th, color);
                line(ctx, cx - arm, cy + arm, cx + arm, cy - arm, th, color);
            }
            case 1 -> // minimize: −
                MacCanvas.roundRect(ctx, cx - arm, cy - th * 0.5F, arm * 2.0F, th, th * 0.5F, color);
            default -> { // zoom: ⤢ two diagonal stubs
                line(ctx, cx + arm * 0.15F, cy - arm * 0.15F, cx + arm, cy - arm, th, color);
                line(ctx, cx + arm * 0.75F, cy - arm, cx + arm, cy - arm, th, color);
                line(ctx, cx + arm, cy - arm * 0.75F, cx + arm, cy - arm, th, color);
                line(ctx, cx - arm, cy + arm * 0.15F, cx - arm * 0.15F, cy + arm, th, color);
                line(ctx, cx - arm, cy + arm * 0.75F, cx - arm, cy + arm, th, color);
                line(ctx, cx - arm * 0.75F, cy + arm, cx - arm, cy + arm, th, color);
            }
        }
    }

    // --- Custom cursor glyphs ------------------------------------------------

    /** Scanline-filled arrow head with the classic vertical left edge. */
    private static void fillArrowHead(DrawContext ctx, float x, float y, float w, float h, int color) {
        int rows = Math.max(9, Math.round(h));
        float knee = h * 0.60F;
        float step = h / rows;
        for (int i = 0; i < rows; i++) {
            float ry = i * step;
            float xr = ry <= knee ? w * (ry / Math.max(0.001F, knee))
                : w * (1.0F - (ry - knee) / Math.max(0.001F, h - knee));
            if (xr <= 0.4F) continue;
            MacCanvas.fill(ctx, x, y + ry, xr, step + 0.9F, color);
        }
    }

    /** macOS pointer: black arrow with a white outline and tail. */
    public static void cursorArrow(DrawContext ctx, float x, float y, float size, int body, int outline) {
        float w = size * 0.58F;
        float h = size;
        float tailTh = Math.max(2.2F, size * 0.19F);
        float ox = Math.max(1.0F, size * 0.09F);
        fillArrowHead(ctx, x - ox * 0.5F, y - ox * 0.5F, w + ox * 1.6F, h + ox * 1.2F, outline);
        line(ctx, x + w * 0.34F, y + h * 0.68F, x + w * 0.68F, y + h * 1.30F, tailTh + ox * 1.4F, outline);
        fillArrowHead(ctx, x, y, w, h, body);
        line(ctx, x + w * 0.34F, y + h * 0.68F, x + w * 0.68F, y + h * 1.26F, tailTh * 0.62F, body);
    }

    /** macOS pointing hand. */
    public static void cursorHand(DrawContext ctx, float x, float y, float size, int body, int outline) {
        float s = size / 18.0F;
        // Outline pass.
        MacCanvas.roundRect(ctx, x, y + 6.0F * s, 13.0F * s, 11.0F * s, 5.0F * s, outline);
        for (int i = 0; i < 3; i++) {
            MacCanvas.roundRect(ctx, x + (4.4F + i * 3.0F) * s, y - 0.6F * s, 2.9F * s, 10.0F * s, 1.5F * s, outline);
        }
        MacCanvas.roundRect(ctx, x - 2.2F * s, y + 7.0F * s, 4.6F * s, 8.0F * s, 2.3F * s, outline);
        // Body pass.
        MacCanvas.roundRect(ctx, x + 0.8F * s, y + 7.0F * s, 11.4F * s, 9.0F * s, 4.0F * s, body);
        for (int i = 0; i < 3; i++) {
            MacCanvas.roundRect(ctx, x + (5.2F + i * 3.0F) * s, y + 0.2F * s, 1.9F * s, 9.0F * s, 0.95F * s, body);
        }
        MacCanvas.roundRect(ctx, x - 1.2F * s, y + 8.0F * s, 3.4F * s, 6.6F * s, 1.7F * s, body);
    }

    /** macOS text I-beam. */
    public static void cursorIBeam(DrawContext ctx, float x, float y, float size, int body, int outline) {
        float s = size / 18.0F;
        float bar = 2.2F * s;
        MacCanvas.roundRect(ctx, x + 7.0F * s, y, bar * 0.7F, 18.0F * s, bar * 0.5F, outline);
        MacCanvas.roundRect(ctx, x + 3.0F * s, y, 8.0F * s, bar, bar * 0.5F, outline);
        MacCanvas.roundRect(ctx, x + 3.0F * s, y + 18.0F * s - bar, 8.0F * s, bar, bar * 0.5F, outline);
        MacCanvas.roundRect(ctx, x + 7.3F * s, y + 1.0F * s, bar * 0.35F, 16.0F * s, bar * 0.4F, body);
        MacCanvas.roundRect(ctx, x + 3.6F * s, y + 1.0F * s, 6.8F * s, bar * 0.5F, bar * 0.3F, body);
        MacCanvas.roundRect(ctx, x + 3.6F * s, y + 17.0F * s - bar * 0.5F, 6.8F * s, bar * 0.5F, bar * 0.3F, body);
    }

    public static void skip(DrawContext ctx, float cx, float cy, float size, int color, boolean forward) {
        play(ctx, cx - size * (forward ? 0.18F : -0.18F), cy, size * 0.66F, color);
        float bar = Math.max(1.5F, size * 0.18F);
        float x = forward ? cx + size * 0.34F : cx - size * 0.34F - bar;
        MacCanvas.roundRect(ctx, x, cy - size * 0.45F, bar, size * 0.9F, bar * 0.4F, color);
    }

    public static void wifi(DrawContext ctx, float cx, float cy, float size, int color) {
        arc(ctx, cx, cy + size * 0.30F, size * 0.30F, 215, 325, Math.max(1.2F, size * 0.11F), color);
        arc(ctx, cx, cy + size * 0.30F, size * 0.60F, 215, 325, Math.max(1.2F, size * 0.11F), color);
        arc(ctx, cx, cy + size * 0.30F, size * 0.90F, 215, 325, Math.max(1.2F, size * 0.11F), color);
        MacCanvas.circle(ctx, cx, cy + size * 0.30F, Math.max(1.0F, size * 0.075F), color);
    }

    public static void battery(DrawContext ctx, float x, float y, float w, float h, float level, int color) {
        float nub = h * 0.36F;
        MacCanvas.stroke(ctx, x, y, w - nub, h, h * 0.32F, 1.0F, color);
        float pad = 1.5F;
        float fillW = (w - nub - pad * 2.0F) * MacStyle.clamp01(level);
        if (fillW > 0.5F) MacCanvas.roundRect(ctx, x + pad, y + pad, fillW, h - pad * 2.0F, h * 0.18F, color);
        MacCanvas.roundRect(ctx, x + w - nub + 0.5F, y + h * 0.3F, nub - 0.5F, h * 0.4F, nub * 0.35F, color);
    }

    public static void volume(DrawContext ctx, float cx, float cy, float size, int color) {
        play(ctx, cx - size * 0.18F, cy, size * 0.42F, color);
        arc(ctx, cx + size * 0.10F, cy, size * 0.30F, -55, 55, Math.max(1.1F, size * 0.10F), color);
        arc(ctx, cx + size * 0.10F, cy, size * 0.55F, -55, 55, Math.max(1.1F, size * 0.10F), color);
    }

    public static void search(DrawContext ctx, float cx, float cy, float size, int color) {
        float r = size * 0.32F;
        MacCanvas.stroke(ctx, cx - r - size * 0.06F, cy - r - size * 0.06F, r * 2.0F, r * 2.0F, r, Math.max(1.2F, size * 0.11F), color);
        // handle
        int seg = 5;
        for (int i = 0; i <= seg; i++) {
            float t = i / (float) seg;
            float px = cx + r * 0.55F + t * size * 0.28F;
            float py = cy + r * 0.55F + t * size * 0.28F;
            MacCanvas.roundRect(ctx, px, py, Math.max(1.4F, size * 0.11F), Math.max(1.4F, size * 0.11F), 1.0F, color);
        }
    }

    public static void controlCenter(DrawContext ctx, float cx, float cy, float size, int color) {
        float s = size * 0.42F;
        MacCanvas.roundRect(ctx, cx - s, cy - s, s * 2.0F, s * 2.0F, s * 0.6F, color);
    }

    public static void power(DrawContext ctx, float cx, float cy, float size, int color) {
        arc(ctx, cx, cy, size * 0.42F, -60, 240, Math.max(1.3F, size * 0.12F), color);
        MacCanvas.roundRect(ctx, cx - Math.max(0.9F, size * 0.06F), cy - size * 0.52F,
            Math.max(1.8F, size * 0.12F), size * 0.42F, size * 0.06F, color);
    }

    public static void plus(DrawContext ctx, float cx, float cy, float size, int color) {
        float th = Math.max(1.6F, size * 0.14F);
        MacCanvas.roundRect(ctx, cx - size * 0.4F, cy - th * 0.5F, size * 0.8F, th, th * 0.5F, color);
        MacCanvas.roundRect(ctx, cx - th * 0.5F, cy - size * 0.4F, th, size * 0.8F, th * 0.5F, color);
    }

    /** Small arc stroked from a set of round dots (0 degrees = +X, clockwise). */
    private static void arc(DrawContext ctx, float cx, float cy, float radius, float startDeg, float endDeg, float thickness, int color) {
        float sweep = endDeg - startDeg;
        int steps = Math.max(6, Math.round(Math.abs(sweep) / 180.0F * radius * 2.0F));
        for (int i = 0; i <= steps; i++) {
            double a = Math.toRadians(startDeg + sweep * (i / (float) steps));
            float px = cx + (float) Math.cos(a) * radius;
            float py = cy + (float) Math.sin(a) * radius;
            MacCanvas.roundRect(ctx, px - thickness * 0.5F, py - thickness * 0.5F, thickness, thickness, thickness * 0.5F, color);
        }
    }
}
