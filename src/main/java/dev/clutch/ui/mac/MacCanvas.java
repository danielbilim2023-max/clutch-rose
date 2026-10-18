package dev.clutch.ui.mac;

import dev.clutch.utils.render.vr;
import dev.clutch.utils.render.vs;
import dev.clutch.utils.system.Hu;
import dev.clutch.utils.system.Yt;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;

/**
 * Drawing canvas for the desktop menu, built on Clutch's immediate 2D engine
 * (the same {@code vs}/{@code vr} SDF pipelines the ClickGUI uses). That gives
 * true anti-aliased rounded rectangles, perfect circles, real frosted glass
 * (a blurred sample of the framebuffer) and crisply scaled MSDF text at any
 * size.
 *
 * <p>The engine is immediate, so nothing here is clipped by {@link DrawContext}
 * scissors: callers use {@link #fit} / {@link #textFitted} to truncate instead.
 * All coordinates are in the desktop's own space (framebuffer pixels / 2).</p>
 */
@Environment(EnvType.CLIENT)
public final class MacCanvas {
    /** Kept for callers that still convert point sizes; the MSDF fonts are size independent. */
    public static final float BASE_FONT = 9.0F;

    private MacCanvas() {}

    // --- Primitives ----------------------------------------------------------

    public static void fill(DrawContext ctx, float x, float y, float w, float h, int color) {
        if (w <= 0.0F || h <= 0.0F || (color >>> 24) == 0) return;
        vs.ys.rect(x, y, w, h, color);
    }

    /** Anti-aliased rounded rectangle with a uniform corner radius. */
    public static void roundRect(DrawContext ctx, float x, float y, float w, float h, float radius, int color) {
        if (w <= 0.0F || h <= 0.0F || (color >>> 24) == 0) return;
        vs.ys.rect(x, y, w, h, color, Math.max(0.0F, radius));
    }

    /** Anti-aliased rounded rectangle with per-corner radii (tl, tr, br, bl). */
    public static void roundRect(DrawContext ctx, float x, float y, float w, float h, int color,
                                 float tl, float tr, float br, float bl) {
        if (w <= 0.0F || h <= 0.0F || (color >>> 24) == 0) return;
        vs.ys.rect(x, y, w, h, color, tl, tr, br, bl);
    }

    /** A mathematically round circle (SDF, so the edge is smooth at any radius). */
    public static void circle(DrawContext ctx, float cx, float cy, float radius, int color) {
        if (radius <= 0.0F || (color >>> 24) == 0) return;
        vs.ys.rect(cx - radius, cy - radius, radius * 2.0F, radius * 2.0F, color, radius);
    }

    public static void pill(DrawContext ctx, float x, float y, float w, float h, int color) {
        roundRect(ctx, x, y, w, h, h * 0.5F, color);
    }

    public static void verticalGradient(DrawContext ctx, float x, float y, float w, float h, int top, int bottom) {
        verticalGradient(ctx, x, y, w, h, 0.0F, top, bottom);
    }

    public static void verticalGradient(DrawContext ctx, float x, float y, float w, float h, float radius,
                                        int top, int bottom) {
        if (w <= 0.0F || h <= 0.0F) return;
        if ((top >>> 24) == 0 && (bottom >>> 24) == 0) return;
        vs.ys.gradientRect(x, y, w, h, new int[]{top, top, bottom, bottom}, Math.max(0.0F, radius));
    }

    /** Top-lit sheen over a circle: solid at the top fading to transparent at the bottom. */
    public static void circleSheen(DrawContext ctx, float cx, float cy, float radius, int top, int bottom) {
        if (radius <= 0.0F) return;
        vs.ys.gradientRect(cx - radius, cy - radius, radius * 2.0F, radius * 2.0F,
            new int[]{top, top, bottom, bottom}, radius);
    }

    /** Top-lit sheen over a rounded rectangle (used on artwork tiles). */
    public static void glassSheen(DrawContext ctx, float x, float y, float w, float h, float radius, float alpha) {
        if (w <= 0.0F || h <= 0.0F || alpha <= 0.004F) return;
        vs.ys.gradientRect(x, y, w, h, new int[]{
            MacStyle.alpha(0x2EFFFFFF, alpha),
            MacStyle.alpha(0x00000000, 0.0F),
            MacStyle.alpha(0x00000000, 0.0F),
            MacStyle.alpha(0x1A000000, alpha)
        }, Math.max(0.0F, radius));
    }

    public static void hairline(DrawContext ctx, float x, float y, float length, float thickness, int color, boolean vertical) {
        if (vertical) fill(ctx, x, y, thickness, length, color);
        else fill(ctx, x, y, length, thickness, color);
    }

    /** Real soft drop shadow (SDF glow), offset slightly downward like macOS. */
    public static void shadow(DrawContext ctx, float x, float y, float w, float h, float radius, float spread, int color) {
        if ((color >>> 24) == 0 || spread <= 0.0F) return;
        vs.ys.glow(x, y + spread * 0.30F, w, h, color, radius, spread, 1.0F, 1.0F);
    }

    /** Anti-aliased stroke that follows the rounded outline exactly. */
    public static void stroke(DrawContext ctx, float x, float y, float w, float h, float radius, float thickness, int color) {
        if ((color >>> 24) == 0 || thickness <= 0.0F || w <= 0.0F || h <= 0.0F) return;
        vs.ys.outline(x, y, w, h, thickness, color, Math.max(0.0F, radius));
    }

    /** Draws a whole texture stretched into the box, optionally with rounded corners. */
    public static void texture(DrawContext ctx, Identifier id, float x, float y, float w, float h, int color) {
        if (w <= 0.0F || h <= 0.0F || id == null || (color >>> 24) == 0) return;
        vs.xs.texture(id, x, y, w, h, color);
    }

    public static void textureRounded(DrawContext ctx, Identifier id, float x, float y, float w, float h,
                                      float radius, int color) {
        if (w <= 0.0F || h <= 0.0F || id == null || (color >>> 24) == 0) return;
        vs.xs.texture(id, x, y, w, h, 1.0F, Math.max(0.0F, radius), color);
    }

    /** Draws a cropped sub-region of a texture (used for cover-fit wallpapers). */
    public static void textureCrop(DrawContext ctx, Identifier id, float x, float y, float w, float h,
                                   float u0, float v0, float u1, float v1, int color) {
        if (w <= 0.0F || h <= 0.0F || id == null || (color >>> 24) == 0) return;
        vs.xs.texture(id, x, y, w, h, u0, v0, u1, v1, color);
    }

    /** Real backdrop blur of the captured framebuffer within the given region. */
    public static void blurRegion(float x, float y, float w, float h, float radius, float strength) {
        if (w <= 0.0F || h <= 0.0F || strength <= 0.0F) return;
        vs.ws.blur(x, y, w, h, strength, Math.max(0.0F, radius), 0);
    }

    // --- Glass materials -----------------------------------------------------

    /**
     * A macOS vibrancy panel: {@code rgba(30,30,30,0.45)} tint over a blurred
     * sample of the wallpaper, a subtle lens/rim refraction and a 1px
     * {@code rgba(255,255,255,0.12)} border. No flat fills anywhere.
     */
    public static void glass(DrawContext ctx, float x, float y, float w, float h, float radius,
                             int base, float opacity, boolean shadow) {
        glass(ctx, x, y, w, h, radius, base, opacity, shadow, true);
    }

    public static void glass(DrawContext ctx, float x, float y, float w, float h, float radius,
                             int base, float opacity, boolean shadow, boolean border) {
        opacity = MacStyle.clamp01(opacity);
        if (opacity <= 0.002F || w <= 0.0F || h <= 0.0F) return;
        float r = Math.max(0.0F, radius);
        if (dev.clutch.ui.menu.MenuPreferences.blur()) {
            vr.glassFull(x, y, w, h, opacity, r, r, r, r, MacStyle.alpha(base, opacity),
                MacStyle.GLASS_REFRACTION, MacStyle.GLASS_WAVE, 0.0F, 0.0F);
        } else {
            // Blur disabled: a flat translucent material instead of vibrancy.
            roundRect(ctx, x, y, w, h, r, MacStyle.alpha(base, opacity * 0.92F));
        }
        if (border) {
            stroke(ctx, x + 0.5F, y + 0.5F, Math.max(0.0F, w - 1.0F), Math.max(0.0F, h - 1.0F),
                Math.max(0.0F, r - 0.5F), 1.0F, MacStyle.alpha(MacStyle.BORDER, opacity));
        }
    }

    /**
     * A borderless frosted button surface: {@code fill} blended over the blurred
     * backdrop. No outline, no drop shadow, no gradient — per the design brief.
     */
    public static void glassButton(DrawContext ctx, float x, float y, float w, float h, float radius,
                                   int fill, float opacity) {
        opacity = MacStyle.clamp01(opacity);
        if (opacity <= 0.002F || w <= 0.0F || h <= 0.0F) return;
        float r = Math.max(0.0F, radius);
        vr.glassFull(x, y, w, h, opacity, r, r, r, r, MacStyle.alpha(fill, opacity),
            MacStyle.GLASS_REFRACTION, MacStyle.GLASS_WAVE, 0.0F, 0.0F);
    }

    /** A flat translucent wash (hover states, chips) — never an opaque fill. */
    public static void wash(DrawContext ctx, float x, float y, float w, float h, float radius, int color) {
        roundRect(ctx, x, y, w, h, radius, color);
    }

    /**
     * Sonoma-style radial vignette: transparent in the centre, darkening toward
     * every edge so the UI keeps contrast without hiding the wallpaper.
     */
    public static void vignette(DrawContext ctx, float w, float h, float alpha) {
        if (w <= 0.0F || h <= 0.0F) return;
        int edge = MacStyle.alpha(MacStyle.VIGNETTE, alpha);
        int clear = MacStyle.alpha(MacStyle.VIGNETTE, 0.0F);
        float top = h * 0.30F;
        float bottom = h * 0.42F;
        float side = w * 0.22F;
        verticalGradient(ctx, 0.0F, 0.0F, w, top, edge, clear);
        verticalGradient(ctx, 0.0F, h - bottom, w, bottom, clear, edge);
        vs.ys.gradientRect(0.0F, 0.0F, side, h, new int[]{edge, clear, clear, edge}, 0.0F);
        vs.ys.gradientRect(w - side, 0.0F, side, h, new int[]{clear, edge, edge, clear}, 0.0F);
    }

    public static void materialTile(DrawContext ctx, float x, float y, float w, float h, float radius, int base, float opacity) {
        opacity = MacStyle.clamp01(opacity);
        roundRect(ctx, x, y, w, h, radius, MacStyle.alpha(base, opacity));
        roundRect(ctx, x, y, w, h, radius, MacStyle.alpha(MacStyle.GLASS_FROST, opacity * 0.6F));
        stroke(ctx, x, y, w, h, radius, MacStyle.HAIRLINE, MacStyle.alpha(MacStyle.GLASS_BORDER, opacity));
    }

    // --- Text ----------------------------------------------------------------

    private static Yt font(boolean bold) {
        // macOS body copy is weight 400; only button labels / names step up to 500.
        return bold ? Hu.sf_medium : Hu.sf_regular;
    }

    /** 0 = regular (400), 1 = medium (500), 2 = semibold (600). */
    private static Yt font(int weight) {
        return switch (weight) {
            case 2 -> Hu.inter_semibold;
            case 1 -> Hu.sf_medium;
            default -> Hu.sf_regular;
        };
    }

    public static void text(DrawContext ctx, String value, float x, float y, float size, int color, boolean bold) {
        if (value == null || value.isEmpty() || size <= 0.0F || (color >>> 24) == 0) return;
        font(bold).draw(value, x, y, size, color);
    }

    public static void textCentered(DrawContext ctx, String value, float centerX, float y, float size, int color, boolean bold) {
        text(ctx, value, centerX - textWidth(value, size, bold) * 0.5F, y, size, color, bold);
    }

    public static void textRight(DrawContext ctx, String value, float rightX, float y, float size, int color, boolean bold) {
        text(ctx, value, rightX - textWidth(value, size, bold), y, size, color, bold);
    }

    /** Text with a soft dark drop shadow, for type drawn straight on the wallpaper. */
    public static void textShadow(DrawContext ctx, String value, float x, float y, float size, int color, boolean bold) {
        if (value == null || value.isEmpty() || size <= 0.0F) return;
        text(ctx, value, x + size * 0.03F, y + Math.max(0.8F, size * 0.055F), size,
            MacStyle.alpha(MacStyle.TEXT_SHADOW, Math.min(1.0F, (color >>> 24) / 255.0F)), bold);
        text(ctx, value, x, y, size, color, bold);
    }

    public static void textCenteredShadow(DrawContext ctx, String value, float centerX, float y, float size,
                                          int color, boolean bold) {
        textShadow(ctx, value, centerX - textWidth(value, size, bold) * 0.5F, y, size, color, bold);
    }

    public static void textCenteredShadowFitted(DrawContext ctx, String value, float centerX, float y, float maxWidth,
                                                float size, int color, boolean bold) {
        String fitted = fit(value, maxWidth, size, bold);
        textShadow(ctx, fitted, centerX - textWidth(fitted, size, bold) * 0.5F, y, size, color, bold);
    }

    /** Draws text truncated with an ellipsis so it never overflows the given width. */
    public static void textFitted(DrawContext ctx, String value, float x, float y, float maxWidth, float size, int color, boolean bold) {
        text(ctx, fit(value, maxWidth, size, bold), x, y, size, color, bold);
    }

    public static void textCenteredFitted(DrawContext ctx, String value, float centerX, float y, float maxWidth,
                                          float size, int color, boolean bold) {
        String fitted = fit(value, maxWidth, size, bold);
        text(ctx, fitted, centerX - textWidth(fitted, size, bold) * 0.5F, y, size, color, bold);
    }

    public static float textWidth(String value, float size, boolean bold) {
        if (value == null || value.isEmpty() || size <= 0.0F) return 0.0F;
        return font(bold).getWidth(value, size);
    }

    /** Letter-spaced text (macOS display type uses negative tracking on the clock). */
    public static void textTracked(DrawContext ctx, String value, float x, float y, float size, int color,
                                   boolean bold, float tracking) {
        if (value == null || value.isEmpty() || size <= 0.0F || (color >>> 24) == 0) return;
        Yt font = font(bold);
        float cursor = x;
        for (int i = 0; i < value.length(); i++) {
            String ch = String.valueOf(value.charAt(i));
            font.draw(ch, cursor, y, size, color);
            cursor += font.getWidth(ch, size) + tracking;
        }
    }

    public static float textTrackedWidth(String value, float size, boolean bold, float tracking) {
        if (value == null || value.isEmpty() || size <= 0.0F) return 0.0F;
        Yt font = font(bold);
        float total = 0.0F;
        for (int i = 0; i < value.length(); i++) {
            total += font.getWidth(String.valueOf(value.charAt(i)), size) + tracking;
        }
        return Math.max(0.0F, total - tracking);
    }

    public static void textCenteredTracked(DrawContext ctx, String value, float centerX, float y, float size,
                                           int color, boolean bold, float tracking) {
        textTracked(ctx, value, centerX - textTrackedWidth(value, size, bold, tracking) * 0.5F, y, size, color, bold, tracking);
    }

    public static void textShadowTracked(DrawContext ctx, String value, float x, float y, float size, int color,
                                         boolean bold, float tracking) {
        textTracked(ctx, value, x + size * 0.02F, y + Math.max(0.8F, size * 0.045F), size,
            MacStyle.alpha(MacStyle.TEXT_SHADOW, Math.min(1.0F, (color >>> 24) / 255.0F)), bold, tracking);
        textTracked(ctx, value, x, y, size, color, bold, tracking);
    }

    public static void textCenteredShadowTracked(DrawContext ctx, String value, float centerX, float y, float size,
                                                 int color, boolean bold, float tracking) {
        textShadowTracked(ctx, value, centerX - textTrackedWidth(value, size, bold, tracking) * 0.5F, y, size, color,
            bold, tracking);
    }

    public static float textHeight(float size) {
        return size;
    }

    /** Truncates {@code value} with an ellipsis so it fits within {@code maxWidth}. */
    public static String fit(String value, float maxWidth, float size, boolean bold) {
        if (value == null || value.isEmpty() || maxWidth <= 0.0F) return "";
        if (textWidth(value, size, bold) <= maxWidth) return value;
        String ellipsis = "\u2026";
        float ellipsisWidth = textWidth(ellipsis, size, bold);
        int lo = 0;
        int hi = value.length();
        while (lo < hi) {
            int mid = (lo + hi + 1) >>> 1;
            if (textWidth(value.substring(0, mid), size, bold) + ellipsisWidth <= maxWidth) lo = mid;
            else hi = mid - 1;
        }
        if (lo <= 0) return "";
        return value.substring(0, lo).stripTrailing() + ellipsis;
    }
}
