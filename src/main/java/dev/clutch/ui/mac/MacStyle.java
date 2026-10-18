package dev.clutch.ui.mac;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

/**
 * The desktop design system: Apple-HIG-aligned metrics, typography, materials
 * and motion. Everything is expressed in desktop-space pixels (framebuffer
 * pixels / 2) so it lays out once and scales anywhere. Spacing follows an 8px
 * grid; corner radii follow the panel/card/button tiers; glass materials match
 * {@code rgba(30,30,30,0.45) + blur + 1px rgba(255,255,255,0.12)}.
 */
@Environment(EnvType.CLIENT)
public final class MacStyle {
    private MacStyle() {}

    // --- Corner radii --------------------------------------------------------
    /** Large sheets, menus, popovers. */
    public static final float RADIUS_PANEL = 16.0F;
    /** Cards and tiles. */
    public static final float RADIUS_CARD = 12.0F;
    /** Small elements (chips, thumbs). */
    public static final float RADIUS_SMALL = 6.0F;
    /** Rectangular buttons / inputs. */
    public static final float RADIUS_BUTTON = 8.0F;
    /** Pill buttons (effectively full-radius). */
    public static final float RADIUS_PILL = 980.0F;
    public static final float HAIRLINE = 1.0F;
    /** Legacy alias. */
    public static final float RADIUS_TILE = RADIUS_CARD;

    // --- Spacing (8px grid) --------------------------------------------------
    public static final float SPACE_1 = 4.0F;
    public static final float SPACE_2 = 8.0F;
    public static final float SPACE_3 = 12.0F;
    public static final float SPACE_4 = 16.0F;
    public static final float SPACE_5 = 24.0F;
    public static final float SPACE_6 = 32.0F;
    /** Apple HIG minimum click target. */
    public static final float TARGET_MIN = 44.0F;

    // --- Typography (px) -----------------------------------------------------
    public static final float FONT_WINDOW_TITLE = 13.0F;
    public static final float FONT_CLOCK     = 62.0F;
    public static final float FONT_DATE      = 14.5F;
    public static final float FONT_PANEL_TITLE = 20.0F;
    public static final float FONT_NAME      = 18.0F;
    public static final float FONT_HEADLINE  = 17.0F;
    public static final float FONT_DISPLAY   = 34.0F;
    public static final float FONT_LABEL     = 14.0F;
    public static final float FONT_BODY      = 13.0F;
    public static final float FONT_CAPTION   = 12.0F;
    public static final float FONT_TINY      = 11.0F;
    /** Legacy alias used by a few widgets for sub-headings. */
    public static final float FONT_TITLE     = 13.0F;
    /** Kept for legacy callers that converted point sizes. */
    public static final float BASE_FONT      = 13.0F;

    // --- Text colours (white at macOS opacities) -----------------------------
    public static final int TEXT            = 0xFFFFFFFF;
    public static final int TEXT_80         = 0xCCFFFFFF;
    public static final int TEXT_70         = 0xB3FFFFFF;
    public static final int TEXT_60         = 0x99FFFFFF;
    public static final int TEXT_50         = 0x80FFFFFF;
    public static final int TEXT_40         = 0x66FFFFFF;
    public static final int TEXT_30         = 0x4DFFFFFF;
    public static final int TEXT_SECONDARY  = TEXT_60;
    public static final int TEXT_TERTIARY   = TEXT_50;
    public static final int TEXT_QUATERNARY = TEXT_40;

    // --- Accents (macOS system colours) --------------------------------------
    public static final int ACCENT          = 0xFF0A84FF;
    public static final int ACCENT_FILL     = 0xD90A84FF;
    public static final int ACCENT_SOFT     = 0x4D0A84FF;
    public static final int SUCCESS         = 0xFF30D158;
    public static final int WARNING         = 0xFFFFD60A;
    public static final int ERROR           = 0xFFFF453A;
    public static final int PURPLE          = 0xFFBF5AF2;
    public static final int ORANGE          = 0xFFFF9F0A;
    public static final int PINK            = 0xFFFF375F;
    public static final int TEAL            = 0xFF40C8E0;
    public static final int GRAY            = 0xFF8E8E93;

    // --- Window chrome -------------------------------------------------------
    public static final int LIGHT_RED       = 0xFFFF5F57;
    public static final int LIGHT_YELLOW    = 0xFFFEBC2E;
    public static final int LIGHT_GREEN     = 0xFF28C840;
    public static final float LIGHT_DIAMETER = 11.0F;
    public static final float LIGHT_GAP      = 8.0F;
    public static final float LIGHT_TOP      = 12.0F;
    public static final float LIGHT_LEFT     = 14.0F;
    public static final float TITLEBAR_HEIGHT = 28.0F;

    // --- Materials -----------------------------------------------------------
    /** Frosted panel: rgba(30,30,30,0.45). */
    public static final int GLASS_PANEL     = 0x731E1E1E;
    /** Frosted card, a touch lighter: rgba(38,38,38,0.45). */
    public static final int GLASS_CARD      = 0x73262626;
    /** Popover / menu: more opaque so rows stay legible over bright artwork. */
    public static final int GLASS_POPOVER   = 0xC41A1A1C;
    /** 1px border rgba(255,255,255,0.12). */
    public static final int BORDER          = 0x1FFFFFFF;
    /** Subtle 1px border for pill buttons. */
    public static final int BORDER_BUTTON   = 0x40FFFFFF;
    public static final int BORDER_BUTTON_2 = 0x4DFFFFFF;

    /** Hover / fill washes (no solid fills anywhere). */
    public static final int FILL_BUTTON       = 0x2EFFFFFF;
    public static final int FILL_BUTTON_HOVER = 0x42FFFFFF;
    public static final int FILL_SUBTLE_HOVER = 0x14FFFFFF;
    public static final int FILL_ROW_HOVER    = 0x0FFFFFFF;
    public static final int FILL_TOGGLE_OFF   = 0x33FFFFFF;

    /** Wallpaper vignette edge colour (rgba(0,0,0,0.35)). */
    public static final int VIGNETTE        = 0x59000000;
    public static final int SHADOW          = 0x48000000;
    public static final int TEXT_SHADOW     = 0x40000000;

    /** {@code >0} enables the shader's liquid-glass lens + rim refraction. */
    public static final float GLASS_REFRACTION = 1.0F;
    public static final float GLASS_WAVE       = 1.0F;

    // --- Legacy material aliases --------------------------------------------
    public static final int GLASS_BASE      = GLASS_PANEL;
    public static final int GLASS_RAISED    = GLASS_CARD;
    public static final int GLASS_FROST     = 0x14FFFFFF;
    public static final int GLASS_SHEEN     = 0x1FFFFFFF;
    public static final int GLASS_BORDER    = BORDER;

    // --- Motion (seconds) ----------------------------------------------------
    public static final float DUR_HOVER      = 0.12F;
    public static final float DUR_TRANSITION = 0.22F;
    public static final float DUR_ENTRANCE   = 0.30F;
    public static final float ENTRANCE_STAGGER = 0.06F;
    public static final float DUR_FAST       = 0.12F;
    public static final float DUR_MEDIUM     = 0.22F;
    public static final float DUR_SLOW       = 0.30F;

    // --- Easing --------------------------------------------------------------
    public static float easeOutBack(float t) {
        float c = 1.70158F;
        float p = t - 1.0F;
        return 1.0F + (c + 1.0F) * p * p * p + c * p * p;
    }

    public static float easeOutCubic(float t) {
        float p = 1.0F - t;
        return 1.0F - p * p * p;
    }

    public static float easeInOutCubic(float t) {
        return t < 0.5F ? 4.0F * t * t * t : 1.0F - (float) Math.pow(-2.0F * t + 2.0F, 3.0F) / 2.0F;
    }

    public static int alpha(int color, float multiplier) {
        int a = Math.round(((color >>> 24) & 0xFF) * clamp01(multiplier));
        return (a << 24) | (color & 0xFFFFFF);
    }

    public static int blend(int first, int second, float amount) {
        float t = clamp01(amount);
        int result = 0;
        for (int shift = 0; shift <= 24; shift += 8) {
            int a = (first >>> shift) & 0xFF;
            int b = (second >>> shift) & 0xFF;
            result |= Math.round(a + (b - a) * t) << shift;
        }
        return result;
    }

    public static float clamp01(float value) {
        return value < 0.0F ? 0.0F : value > 1.0F ? 1.0F : value;
    }

    public static float clamp(float value, float min, float max) {
        return value < min ? min : value > max ? max : value;
    }
}
