package dev.clutch.ui.mac;

import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;

/**
 * The desktop's component library: every control and container the screens are
 * built from, so glass, spacing, radii, hover behaviour and typography stay
 * identical everywhere. Each draw method is pure (state lives in the caller),
 * which keeps the screens declarative and easy to animate.
 */
@Environment(EnvType.CLIENT)
public final class MacGlassKit {
    private MacGlassKit() {}

    /** Immutable rectangle used for layout and hit-testing. */
    public record Rect(float x, float y, float w, float h) {
        public boolean contains(double mx, double my) {
            return mx >= x && mx <= x + w && my >= y && my <= y + h;
        }

        public float right() {
            return x + w;
        }

        public float bottom() {
            return y + h;
        }

        public float cx() {
            return x + w * 0.5F;
        }

        public float cy() {
            return y + h * 0.5F;
        }

        public Rect inset(float amount) {
            return new Rect(x + amount, y + amount, Math.max(0.0F, w - amount * 2.0F),
                Math.max(0.0F, h - amount * 2.0F));
        }

        public Rect offset(float dx, float dy) {
            return new Rect(x + dx, y + dy, w, h);
        }
    }

    // --- Containers ----------------------------------------------------------

    /** Panel material variants: all glass in the desktop resolves to these. */
    public static final int MATERIAL_PANEL = 0;
    public static final int MATERIAL_CARD = 1;
    public static final int MATERIAL_POPOVER = 2;
    /** Single source of truth for every frosted surface. */
    public static void material(DrawContext ctx, Rect r, float scale, int variant, float alpha, boolean border) {
        float radius = (variant == MATERIAL_PANEL ? MacStyle.RADIUS_PANEL : MacStyle.RADIUS_CARD) * scale;
        int base = switch (variant) {
            case MATERIAL_POPOVER -> MacStyle.GLASS_POPOVER;
            case MATERIAL_CARD -> MacStyle.GLASS_CARD;
            default -> MacStyle.GLASS_PANEL;
        };
        MacCanvas.glass(ctx, r.x(), r.y(), r.w(), r.h(), radius, base, alpha, false,
            border || variant == MATERIAL_POPOVER);
    }

    public static void panel(DrawContext ctx, Rect r, float scale, float alpha, boolean border) {
        material(ctx, r, scale, MATERIAL_PANEL, alpha, border);
    }

    public static void card(DrawContext ctx, Rect r, float scale, float alpha, boolean border) {
        material(ctx, r, scale, MATERIAL_CARD, alpha, border);
    }

    public static void popover(DrawContext ctx, Rect r, float scale, float alpha) {
        material(ctx, r, scale, MATERIAL_POPOVER, alpha, true);
    }

    public static void inset(DrawContext ctx, Rect r, float scale, int color) {
        MacCanvas.roundRect(ctx, r.x(), r.y(), r.w(), r.h(), MacStyle.RADIUS_SMALL * scale, color);
    }

    public static void divider(DrawContext ctx, float x, float y, float w, float alpha) {
        MacCanvas.fill(ctx, x, y, w, 1.0F, MacStyle.alpha(0x12FFFFFF, alpha));
    }

    public static void verticalDivider(DrawContext ctx, float x, float y, float h, float alpha) {
        MacCanvas.fill(ctx, x, y, 1.0F, h, MacStyle.alpha(0x14FFFFFF, alpha));
    }

    /** Window/section header with a tinted glyph tile, title and subtitle. */
    public static float header(DrawContext ctx, float x, float y, float scale, float alpha, int glyph, int tint,
                               String title, String subtitle, MacType.Role titleRole) {
        float tile = 30.0F * scale;
        MacCanvas.roundRect(ctx, x, y, tile, tile, MacStyle.RADIUS_BUTTON * scale, MacStyle.alpha(tint, alpha));
        MacGlyphs.draw(ctx, glyph, x + tile * 0.5F, y + tile * 0.5F, 18.0F * scale,
            MacStyle.alpha(0xFFFFFFFF, alpha));
        float textX = x + tile + 12.0F * scale;
        MacType.draw(ctx, titleRole, title, textX, y + 1.0F * scale, scale, MacStyle.alpha(MacStyle.TEXT, alpha));
        if (subtitle != null && !subtitle.isBlank()) {
            MacType.draw(ctx, MacType.Role.CAPTION, subtitle, textX, y + tile - 13.0F * scale, scale,
                MacStyle.alpha(MacStyle.TEXT_50, alpha));
        }
        return y + tile + 14.0F * scale;
    }

    public static void eyebrow(DrawContext ctx, String text, float x, float y, float scale, float alpha) {
        MacType.draw(ctx, MacType.Role.FOOTNOTE, MacType.eyebrow(text), x, y, scale,
            MacStyle.alpha(MacStyle.TEXT_40, alpha));
    }

    // --- Buttons -------------------------------------------------------------

    public static void button(DrawContext ctx, Rect r, float scale, float alpha, String label, boolean primary,
                              float hover, int glyph) {
        float radius = r.h() * 0.5F;
        if (primary) {
            MacCanvas.glassButton(ctx, r.x(), r.y(), r.w(), r.h(), radius,
                MacStyle.blend(0x2EFFFFFF, 0x42FFFFFF, hover), alpha);
        } else {
            if (hover > 0.01F) {
                MacCanvas.wash(ctx, r.x(), r.y(), r.w(), r.h(), radius,
                    MacStyle.alpha(MacStyle.FILL_SUBTLE_HOVER, alpha * hover));
            }
            MacCanvas.stroke(ctx, r.x() + 0.5F, r.y() + 0.5F, r.w() - 1.0F, r.h() - 1.0F, radius, 1.0F,
                MacStyle.alpha(MacStyle.BORDER_BUTTON_2, alpha));
        }
        float textW = MacType.width(MacType.Role.LABEL, label, scale);
        float total = textW + (glyph >= 0 ? 18.0F * scale : 0.0F);
        float startX = r.cx() - total * 0.5F;
        if (glyph >= 0) {
            MacGlyphs.draw(ctx, glyph, startX + 7.0F * scale, r.cy(), 13.0F * scale,
                MacStyle.alpha(MacStyle.TEXT, alpha));
            startX += 18.0F * scale;
        }
        MacType.draw(ctx, MacType.Role.LABEL, label, startX, r.cy() - MacStyle.FONT_LABEL * scale * 0.58F, scale,
            MacStyle.alpha(primary ? MacStyle.TEXT : MacStyle.TEXT_80, alpha));
    }

    public static void iconButton(DrawContext ctx, Rect r, float scale, float alpha, int glyph, float hover,
                                  int tint) {
        float radius = Math.min(r.w(), r.h()) * 0.5F;
        MacCanvas.glassButton(ctx, r.x(), r.y(), r.w(), r.h(), radius,
            MacStyle.blend(0x1FFFFFFF, 0x3AFFFFFF, hover), alpha);
        MacGlyphs.draw(ctx, glyph, r.cx(), r.cy(), Math.min(r.w(), r.h()) * 0.52F,
            MacStyle.alpha(tint == 0 ? MacStyle.TEXT : tint, alpha));
    }

    public static void keycap(DrawContext ctx, String label, Rect r, float scale, float alpha) {
        MacCanvas.roundRect(ctx, r.x(), r.y(), r.w(), r.h(), MacStyle.RADIUS_SMALL * scale,
            MacStyle.alpha(0x26FFFFFF, alpha));
        MacCanvas.stroke(ctx, r.x() + 0.5F, r.y() + 0.5F, r.w() - 1.0F, r.h() - 1.0F,
            MacStyle.RADIUS_SMALL * scale, 1.0F, MacStyle.alpha(0x1FFFFFFF, alpha));
        MacType.drawCentered(ctx, MacType.Role.FOOTNOTE, label, r.cx(), r.cy() - 5.0F * scale, scale,
            MacStyle.alpha(MacStyle.TEXT_80, alpha));
    }

    public static void badge(DrawContext ctx, String label, float centerX, float y, float scale, float alpha,
                             int tint) {
        float w = MacType.width(MacType.Role.FOOTNOTE, label, scale) + 14.0F * scale;
        float h = 17.0F * scale;
        MacCanvas.roundRect(ctx, centerX - w * 0.5F, y, w, h, h * 0.5F, MacStyle.alpha(tint, alpha * 0.9F));
        MacType.drawCentered(ctx, MacType.Role.FOOTNOTE, label, centerX, y + h * 0.5F - 5.0F * scale, scale,
            MacStyle.alpha(0xFFFFFFFF, alpha));
    }

    public static void chip(DrawContext ctx, Rect r, float scale, float alpha, String label, boolean selected,
                            int tint, float hover) {
        float radius = r.h() * 0.5F;
        if (selected) {
            MacCanvas.roundRect(ctx, r.x(), r.y(), r.w(), r.h(), radius, MacStyle.alpha(tint, alpha * 0.85F));
        } else {
            MacCanvas.roundRect(ctx, r.x(), r.y(), r.w(), r.h(), radius,
                MacStyle.alpha(MacStyle.FILL_TOGGLE_OFF, alpha));
            if (hover > 0.01F) {
                MacCanvas.wash(ctx, r.x(), r.y(), r.w(), r.h(), radius,
                    MacStyle.alpha(MacStyle.FILL_SUBTLE_HOVER, alpha * hover));
            }
        }
        MacType.drawCentered(ctx, MacType.Role.CALLOUT, label, r.cx(), r.cy() - 6.0F * scale, scale,
            MacStyle.alpha(selected ? MacStyle.TEXT : MacStyle.TEXT_70, alpha));
    }

    // --- Rows ----------------------------------------------------------------

    /** A list row: leading glyph tile, title, subtitle, trailing text + chevron. */
    public static void row(DrawContext ctx, Rect r, float scale, float alpha, int glyph, int tint, String title,
                           String subtitle, String trailing, boolean hover, boolean chevron, boolean enabled) {
        if (hover) {
            MacCanvas.wash(ctx, r.x(), r.y(), r.w(), r.h(), MacStyle.RADIUS_CARD * scale,
                MacStyle.alpha(MacStyle.FILL_ROW_HOVER, alpha));
        }
        float textX = r.x() + 12.0F * scale;
        if (glyph >= 0) {
            float tile = 26.0F * scale;
            float tileY = r.cy() - tile * 0.5F;
            MacCanvas.roundRect(ctx, r.x() + 12.0F * scale, tileY, tile, tile, 7.0F * scale,
                MacStyle.alpha(tint == 0 ? MacStyle.GRAY : tint, alpha * 0.92F));
            MacGlyphs.draw(ctx, glyph, r.x() + 12.0F * scale + tile * 0.5F, r.cy(), 15.0F * scale,
                MacStyle.alpha(0xFFFFFFFF, alpha));
            textX = r.x() + 12.0F * scale + tile + 10.0F * scale;
        }
        float reserve = (trailing != null ? 92.0F : 0.0F) + (chevron ? 18.0F : 0.0F);
        float textW = r.right() - 14.0F * scale - reserve - textX;
        int titleColor = enabled ? MacStyle.TEXT : MacStyle.TEXT_40;
        if (subtitle == null || subtitle.isBlank()) {
            MacType.draw(ctx, MacType.Role.BODY, MacType.elide(MacType.Role.BODY, title, textW, scale),
                textX, r.cy() - MacStyle.FONT_BODY * scale * 0.60F, scale, MacStyle.alpha(titleColor, alpha));
        } else {
            MacType.draw(ctx, MacType.Role.BODY, MacType.elide(MacType.Role.BODY, title, textW, scale),
                textX, r.y() + r.h() * 0.5F - 17.0F * scale, scale, MacStyle.alpha(titleColor, alpha));
            MacType.draw(ctx, MacType.Role.CAPTION, MacType.elide(MacType.Role.CAPTION, subtitle, textW, scale),
                textX, r.y() + r.h() * 0.5F + 2.0F * scale, scale,
                MacStyle.alpha(enabled ? MacStyle.TEXT_50 : MacStyle.TEXT_30, alpha));
        }
        if (trailing != null && !trailing.isBlank()) {
            MacType.drawRight(ctx, MacType.Role.CAPTION, trailing, r.right() - 14.0F * scale,
                r.cy() - MacStyle.FONT_CAPTION * scale * 0.58F, scale,
                MacStyle.alpha(enabled ? MacStyle.TEXT_50 : MacStyle.TEXT_30, alpha));
        }
        if (chevron) {
            MacGlyphs.draw(ctx, MacGlyphs.CHEVRON_RIGHT, r.right() - 12.0F * scale, r.cy(), 13.0F * scale,
                MacStyle.alpha(MacStyle.TEXT_40, alpha));
        }
    }

    /** Toggle row with a supporting description. */
    public static void toggleRow(DrawContext ctx, Rect r, float scale, float alpha, String label, String detail,
                                 boolean value, boolean hover, MacMotion motion) {
        if (hover) {
            MacCanvas.wash(ctx, r.x(), r.y(), r.w(), r.h(), MacStyle.RADIUS_BUTTON * scale,
                MacStyle.alpha(MacStyle.FILL_ROW_HOVER, alpha));
        }
        MacType.draw(ctx, MacType.Role.BODY, label, r.x(), r.y() + 11.0F * scale, scale,
            MacStyle.alpha(MacStyle.TEXT, alpha));
        if (detail != null && !detail.isBlank()) {
            MacType.draw(ctx, MacType.Role.CAPTION,
                MacType.elide(MacType.Role.CAPTION, detail, r.w() - 64.0F * scale, scale),
                r.x(), r.y() + 30.0F * scale, scale, MacStyle.alpha(MacStyle.TEXT_50, alpha));
        }
        toggleSwitch(ctx, r.right() - 42.0F * scale, r.cy() - 12.0F * scale, scale, alpha, value, motion);
    }

    /** macOS pill switch; animates through {@code motion}. */
    public static void toggleSwitch(DrawContext ctx, float x, float y, float scale, float alpha, boolean value,
                                    MacMotion motion) {
        motion.towards(value);
        float t = MacStyle.clamp01(motion.value());
        float trackW = 40.0F * scale;
        float trackH = 24.0F * scale;
        MacCanvas.roundRect(ctx, x, y, trackW, trackH, trackH * 0.5F,
            MacStyle.alpha(MacStyle.blend(0xF2545458, MacStyle.SUCCESS, t), alpha));
        float knob = 20.0F * scale;
        float knobX = x + 2.0F * scale + t * (trackW - knob - 4.0F * scale);
        MacCanvas.circle(ctx, knobX + knob * 0.5F, y + trackH * 0.5F, knob * 0.5F,
            MacStyle.alpha(0xFFFFFFFF, alpha));
    }

    /** Slider row; returns the track rect so callers can map drags. */
    public static Rect sliderRow(DrawContext ctx, Rect r, float scale, float alpha, String label, float value,
                                float min, float max, String display, float hover) {
        MacType.draw(ctx, MacType.Role.BODY, label, r.x(), r.y() + 9.0F * scale, scale,
            MacStyle.alpha(MacStyle.TEXT, alpha));
        if (display != null) {
            MacType.drawRight(ctx, MacType.Role.BODY, display, r.right() - 42.0F * scale, r.y() + 9.0F * scale,
                scale, MacStyle.alpha(MacStyle.TEXT_60, alpha));
        }
        float ty = r.y() + 34.0F * scale;
        MacCanvas.roundRect(ctx, r.x(), ty, r.w(), 4.0F * scale, 2.0F * scale,
            MacStyle.alpha(MacStyle.FILL_TOGGLE_OFF, alpha));
        float f = MacStyle.clamp01((value - min) / Math.max(0.0001F, max - min));
        MacCanvas.roundRect(ctx, r.x(), ty, r.w() * f, 4.0F * scale, 2.0F * scale,
            MacStyle.alpha(MacStyle.ACCENT, alpha));
        float knobR = (6.0F + 2.0F * hover) * scale;
        MacCanvas.circle(ctx, r.x() + r.w() * f, ty + 2.0F * scale, knobR, MacStyle.alpha(0xFFFFFFFF, alpha));
        return new Rect(r.x(), ty - 8.0F * scale, r.w(), 20.0F * scale);
    }

    public static void checkbox(DrawContext ctx, Rect r, float scale, float alpha, boolean value, float hover) {
        float size = r.h();
        MacCanvas.roundRect(ctx, r.x(), r.y(), size, size, MacStyle.RADIUS_SMALL * scale,
            value ? MacStyle.alpha(MacStyle.ACCENT, alpha) : MacStyle.alpha(MacStyle.blend(0x22FFFFFF, 0x33FFFFFF, hover), alpha));
        if (value) {
            MacGlyphs.draw(ctx, MacGlyphs.CHECK, r.x() + size * 0.5F, r.y() + size * 0.5F, size * 0.72F,
                MacStyle.alpha(0xFFFFFFFF, alpha));
        }
    }

    public static void radio(DrawContext ctx, Rect r, float scale, float alpha, boolean value, float hover) {
        float size = r.h();
        MacPaths.outlineCircle(ctx, r.x() + size * 0.5F, r.y() + size * 0.5F, size * 0.44F,
            Math.max(1.2F, 1.5F * scale), MacStyle.alpha(value ? MacStyle.ACCENT : 0x55FFFFFF, alpha));
        if (value) {
            MacCanvas.circle(ctx, r.x() + size * 0.5F, r.y() + size * 0.5F, size * 0.22F,
                MacStyle.alpha(MacStyle.ACCENT, alpha));
        }
    }

    /** Segmented control; returns the index under the cursor (-1 when none). */
    public static int segmented(DrawContext ctx, Rect r, float scale, float alpha, List<String> labels, int selected,
                                double mouseX, double mouseY) {
        MacCanvas.roundRect(ctx, r.x(), r.y(), r.w(), r.h(), MacStyle.RADIUS_BUTTON * scale,
            MacStyle.alpha(0x22FFFFFF, alpha));
        int n = Math.max(1, labels.size());
        float segW = r.w() / n;
        int hovered = -1;
        for (int i = 0; i < labels.size(); i++) {
            Rect seg = new Rect(r.x() + i * segW, r.y(), segW, r.h());
            if (seg.contains(mouseX, mouseY)) hovered = i;
            if (i == selected) {
                MacCanvas.roundRect(ctx, seg.x() + 2.0F * scale, seg.y() + 2.0F * scale,
                    seg.w() - 4.0F * scale, seg.h() - 4.0F * scale, (seg.h() - 4.0F * scale) * 0.5F,
                    MacStyle.alpha(0x40FFFFFF, alpha));
            } else if (hovered == i) {
                MacCanvas.wash(ctx, seg.x() + 2.0F * scale, seg.y() + 2.0F * scale, seg.w() - 4.0F * scale,
                    seg.h() - 4.0F * scale, (seg.h() - 4.0F * scale) * 0.5F,
                    MacStyle.alpha(MacStyle.FILL_ROW_HOVER, alpha));
            }
            MacType.drawCentered(ctx, MacType.Role.CALLOUT, labels.get(i), seg.cx(),
                seg.cy() - 6.0F * scale, scale,
                MacStyle.alpha(i == selected ? MacStyle.TEXT : MacStyle.TEXT_60, alpha));
        }
        return hovered;
    }

    /** Frosted search field with a focus ring and caret. */
    public static Rect searchField(DrawContext ctx, Rect r, float scale, float alpha, String query, String placeholder,
                                   boolean focused, float hover) {
        float radius = r.h() * 0.5F;
        MacCanvas.glass(ctx, r.x(), r.y(), r.w(), r.h(), radius, MacStyle.GLASS_CARD,
            alpha * (0.86F + 0.14F * hover), false);
        if (focused) {
            MacCanvas.stroke(ctx, r.x() + 0.5F, r.y() + 0.5F, r.w() - 1.0F, r.h() - 1.0F, radius, 2.0F,
                MacStyle.alpha(0x990A84FF, alpha));
        }
        MacGlyphs.draw(ctx, MacGlyphs.SEARCH, r.x() + 19.0F * scale, r.cy(), 15.0F * scale,
            MacStyle.alpha(MacStyle.TEXT_50, alpha));
        String shown = query == null || query.isEmpty() ? (placeholder == null ? "" : placeholder) : query;
        boolean empty = query == null || query.isEmpty();
        float textX = r.x() + 36.0F * scale;
        MacType.draw(ctx, MacType.Role.BODY,
            MacType.elide(MacType.Role.BODY, shown, r.w() - 54.0F * scale, scale), textX,
            r.cy() - MacStyle.FONT_BODY * scale * 0.60F, scale,
            MacStyle.alpha(empty ? MacStyle.TEXT_40 : MacStyle.TEXT, alpha));
        if (focused && (System.currentTimeMillis() / 500L) % 2 == 0) {
            float caretX = textX + MacType.width(MacType.Role.BODY, query == null ? "" : query, scale) + 1.0F;
            MacCanvas.fill(ctx, caretX, r.y() + 9.0F * scale, 1.5F, r.h() - 18.0F * scale,
                MacStyle.alpha(MacStyle.TEXT, alpha));
        }
        return r;
    }

    // --- Feedback ------------------------------------------------------------

    public static void progressBar(DrawContext ctx, Rect r, float scale, float alpha, float progress, int tint,
                                   boolean thumb) {
        MacCanvas.roundRect(ctx, r.x(), r.y(), r.w(), r.h(), r.h() * 0.5F,
            MacStyle.alpha(MacStyle.FILL_TOGGLE_OFF, alpha));
        float f = MacStyle.clamp01(progress);
        if (f > 0.002F) {
            MacCanvas.roundRect(ctx, r.x(), r.y(), r.w() * f, r.h(), r.h() * 0.5F,
                MacStyle.alpha(tint, alpha));
            if (thumb) {
                MacCanvas.circle(ctx, r.x() + r.w() * f, r.cy(), r.h() * 0.95F,
                    MacStyle.alpha(0xFFFFFFFF, alpha));
            }
        }
    }

    /** Animated spinner; {@code phase} should advance with time. */
    public static void spinner(DrawContext ctx, float cx, float cy, float radius, float scale, float alpha,
                               int tint, float phase) {
        MacPaths.outlineCircle(ctx, cx, cy, radius, Math.max(1.4F, 2.0F * scale),
            MacStyle.alpha(MacStyle.TEXT_30, alpha));
        MacPaths.arc(ctx, cx, cy, radius, phase, phase + 110.0F, Math.max(1.6F, 2.2F * scale),
            MacStyle.alpha(tint, alpha));
    }

    public static void skeleton(DrawContext ctx, Rect r, float alpha) {
        MacCanvas.roundRect(ctx, r.x(), r.y(), r.w(), r.h(), Math.min(r.h(), 6.0F) * 0.5F,
            MacStyle.alpha(0x1FFFFFFF, alpha));
    }

    public static void emptyState(DrawContext ctx, float centerX, float y, float scale, float alpha, int glyph,
                                  String title, String subtitle) {
        MacPaths.outlineCircle(ctx, centerX, y + 26.0F * scale, 24.0F * scale, 1.6F * scale,
            MacStyle.alpha(MacStyle.TEXT_30, alpha));
        MacGlyphs.draw(ctx, glyph, centerX, y + 26.0F * scale, 24.0F * scale,
            MacStyle.alpha(MacStyle.TEXT_40, alpha));
        MacType.drawCentered(ctx, MacType.Role.BODY, title, centerX, y + 62.0F * scale, scale,
            MacStyle.alpha(MacStyle.TEXT_70, alpha));
        if (subtitle != null) {
            MacType.drawCentered(ctx, MacType.Role.CAPTION, subtitle, centerX, y + 82.0F * scale, scale,
                MacStyle.alpha(MacStyle.TEXT_40, alpha));
        }
    }

    public static void scrollbar(DrawContext ctx, Rect track, float alpha, float scroll, float maxScroll,
                                 float contentHeight, float viewHeight) {
        if (maxScroll <= 0.5F) return;
        float thumbH = Math.max(28.0F, track.h() * (viewHeight / Math.max(1.0F, contentHeight)));
        float thumbY = track.y() + (track.h() - thumbH) * (scroll / Math.max(1.0F, maxScroll));
        MacCanvas.roundRect(ctx, track.x(), track.y(), track.w(), track.h(), track.w() * 0.5F,
            MacStyle.alpha(0x1AFFFFFF, alpha));
        MacCanvas.roundRect(ctx, track.x(), thumbY, track.w(), thumbH, track.w() * 0.5F,
            MacStyle.alpha(0x59FFFFFF, alpha));
    }

    public static void tooltip(DrawContext ctx, String text, float anchorX, float anchorY, float scale,
                               float alpha) {
        float w = MacType.width(MacType.Role.CAPTION, text, scale) + 18.0F * scale;
        float h = 24.0F * scale;
        Rect box = new Rect(anchorX - w * 0.5F, anchorY - h, w, h);
        MacCanvas.glass(ctx, box.x(), box.y(), box.w(), box.h(), MacStyle.RADIUS_SMALL * scale,
            MacStyle.GLASS_POPOVER, alpha, false, true);
        MacType.drawCentered(ctx, MacType.Role.CAPTION, text, box.cx(), box.cy() - 6.0F * scale, scale,
            MacStyle.alpha(MacStyle.TEXT, alpha));
    }

    // --- Data display --------------------------------------------------------

    /** Separate circular glass button (Control-Center style). */
    public static void circleButton(DrawContext ctx, float cx, float cy, float radius, float alpha,
                                    int glyph, float hover, int tint, boolean primary) {
        float d = radius * 2.0F;
        if (primary) {
            MacCanvas.glassButton(ctx, cx - radius, cy - radius, d, d, radius,
                MacStyle.alpha(tint, 0.62F + 0.28F * hover), alpha);
        } else {
            MacCanvas.glassButton(ctx, cx - radius, cy - radius, d, d, radius,
                MacStyle.blend(0x24FFFFFF, 0x44FFFFFF, hover), alpha);
        }
        // Top sheen so the circle reads as a domed piece of glass.
        MacCanvas.glassSheen(ctx, cx - radius, cy - radius, d, d, radius, alpha * (0.5F + 0.3F * hover));
        // Rim, brightening and thickening slightly on hover.
        MacCanvas.stroke(ctx, cx - radius + 0.5F, cy - radius + 0.5F, d - 1.0F, d - 1.0F, radius,
            1.0F + 0.4F * hover,
            MacStyle.alpha(0xFFFFFFFF, alpha * (0.14F + 0.22F * hover)));
        MacGlyphs.draw(ctx, glyph, cx, cy, radius * (1.06F + 0.10F * hover),
            MacStyle.alpha(0xFFFFFFFF, alpha));
    }

    /** Labelled circular glass button with a caption underneath. */
    public static void circleButtonLabelled(DrawContext ctx, float cx, float cy, float radius, float scale,
                                            float alpha, int glyph, String label, float hover, int tint,
                                            boolean primary) {
        circleButton(ctx, cx, cy, radius, alpha, glyph, hover, tint, primary);
        if (label != null) {
            MacType.drawCentered(ctx, MacType.Role.FOOTNOTE,
                MacType.elide(MacType.Role.FOOTNOTE, label, radius * 5.0F, scale),
                cx, cy + radius + 7.0F * scale, scale,
                MacStyle.alpha(MacStyle.blend(MacStyle.TEXT_50, MacStyle.TEXT, hover), alpha));
        }
    }

    /** Small trend sparkline. */
    public static void sparkline(DrawContext ctx, Rect r, float[] values, float alpha, int tint) {
        if (values == null || values.length < 2) return;
        float min = Float.MAX_VALUE;
        float max = -Float.MAX_VALUE;
        for (float v : values) {
            min = Math.min(min, v);
            max = Math.max(max, v);
        }
        float span = Math.max(0.0001F, max - min);
        float stepX = r.w() / (values.length - 1);
        for (int i = 0; i + 1 < values.length; i++) {
            float x0 = r.x() + i * stepX;
            float x1 = r.x() + (i + 1) * stepX;
            float y0 = r.bottom() - (values[i] - min) / span * r.h();
            float y1 = r.bottom() - (values[i + 1] - min) / span * r.h();
            MacIcons.line(ctx, x0, y0, x1, y1, Math.max(1.2F, 1.6F), MacStyle.alpha(tint, alpha));
        }
    }

    /** Ring gauge with a centred percentage. */
    public static void gauge(DrawContext ctx, float cx, float cy, float radius, float scale, float alpha,
                             float progress, int tint, String label) {
        MacPaths.ringProgress(ctx, cx, cy, radius, Math.max(2.0F, 4.0F * scale), progress,
            MacStyle.alpha(MacStyle.FILL_TOGGLE_OFF, alpha), MacStyle.alpha(tint, alpha));
        if (label != null) {
            MacType.drawCentered(ctx, MacType.Role.HEADLINE, label, cx, cy - 9.0F * scale, scale,
                MacStyle.alpha(MacStyle.TEXT, alpha));
        }
    }

    /** Stat tile used by dashboards. */
    public static void statTile(DrawContext ctx, Rect r, float scale, float alpha, int glyph, int tint,
                                String value, String caption) {
        card(ctx, r, scale, alpha, false);
        float pad = 14.0F * scale;
        MacCanvas.roundRect(ctx, r.x() + pad, r.y() + pad, 26.0F * scale, 26.0F * scale, 8.0F * scale,
            MacStyle.alpha(tint, alpha * 0.9F));
        MacGlyphs.draw(ctx, glyph, r.x() + pad + 13.0F * scale, r.y() + pad + 13.0F * scale, 15.0F * scale,
            MacStyle.alpha(0xFFFFFFFF, alpha));
        MacType.draw(ctx, MacType.Role.TITLE, value, r.x() + pad, r.y() + pad + 34.0F * scale, scale,
            MacStyle.alpha(MacStyle.TEXT, alpha));
        MacType.draw(ctx, MacType.Role.CAPTION, caption, r.x() + pad, r.y() + pad + 58.0F * scale, scale,
            MacStyle.alpha(MacStyle.TEXT_50, alpha));
    }

    /** Avatar bubble with a monogram or glyph and an optional presence dot. */
    public static void avatar(DrawContext ctx, float cx, float cy, float radius, float scale, float alpha,
                              String name, int tint, boolean online) {
        MacCanvas.circle(ctx, cx, cy, radius, MacStyle.alpha(tint, alpha));
        MacCanvas.stroke(ctx, cx - radius, cy - radius, radius * 2.0F, radius * 2.0F, radius, 1.0F,
            MacStyle.alpha(0x26FFFFFF, alpha));
        MacType.drawCenteredShadow(ctx, MacType.Role.HEADLINE, MacType.monogram(name), cx,
            cy - MacStyle.FONT_HEADLINE * scale * 0.70F, scale, MacStyle.alpha(0xFFFFFFFF, alpha));
        if (online) {
            float dot = radius * 0.30F;
            float px = cx + radius * 0.70F;
            float py = cy + radius * 0.70F;
            MacCanvas.circle(ctx, px, py, dot, MacStyle.alpha(MacStyle.GLASS_PANEL, alpha));
            MacCanvas.circle(ctx, px, py, dot * 0.72F, MacStyle.alpha(MacStyle.SUCCESS, alpha));
        }
    }

    /** Horizontal list of keybind hints. */
    public static void keyHints(DrawContext ctx, float x, float y, float scale, float alpha,
                                String... pairs) {
        float cursor = x;
        for (int i = 0; i + 1 < pairs.length; i += 2) {
            String key = pairs[i];
            String label = pairs[i + 1];
            float keyW = MacType.width(MacType.Role.FOOTNOTE, key, scale) + 10.0F * scale;
            keycap(ctx, key, new Rect(cursor, y, keyW, 18.0F * scale), scale, alpha);
            cursor += keyW + 6.0F * scale;
            MacType.draw(ctx, MacType.Role.FOOTNOTE, label, cursor, y + 4.0F * scale, scale,
                MacStyle.alpha(MacStyle.TEXT_50, alpha));
            cursor += MacType.width(MacType.Role.FOOTNOTE, label, scale) + 18.0F * scale;
        }
    }
}
