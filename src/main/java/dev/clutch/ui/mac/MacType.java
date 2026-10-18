package dev.clutch.ui.mac;

import dev.clutch.utils.system.Hu;
import dev.clutch.utils.system.Yt;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;

/**
 * Typography system: named roles (display, title, body, caption, mono...), a
 * measurement cache, word wrapping, elision, tabular figures, monograms and
 * per-character alpha ramps. Every piece of text in the desktop flows through
 * here so weights, tracking and line heights stay consistent.
 */
@Environment(EnvType.CLIENT)
public final class MacType {
    private MacType() {}

    /** Font families available to the desktop. */
    public enum Family {
        /** SF Pro equivalent — light/regular UI text. */
        TEXT,
        /** SF Pro medium — labels, names, buttons. */
        MEDIUM,
        /** Semi-bold for emphasis. */
        SEMIBOLD,
        /** Bold for hero numerals. */
        BOLD,
        /** Geometric display face for large headings. */
        DISPLAY
    }

    /** Named text roles with a size, family, tracking and line height. */
    public enum Role {
        HERO(Family.BOLD, 78.0F, -2.5F),
        DISPLAY(Family.DISPLAY, 34.0F, -0.6F),
        TITLE(Family.MEDIUM, 20.0F, -0.2F),
        HEADLINE(Family.MEDIUM, 17.0F, -0.1F),
        BODY(Family.TEXT, 13.0F, 0.0F),
        LABEL(Family.MEDIUM, 14.0F, 0.0F),
        CALLOUT(Family.TEXT, 12.0F, 0.1F),
        CAPTION(Family.TEXT, 12.0F, 0.1F),
        FOOTNOTE(Family.TEXT, 11.0F, 0.2F),
        MONO(Family.SEMIBOLD, 12.0F, 0.6F);

        final Family family;
        final float size;
        final float tracking;

        Role(Family family, float size, float tracking) {
            this.family = family;
            this.size = size;
            this.tracking = tracking;
        }
    }

    private static final Yt[] FONTS = new Yt[5];

    private static Yt font(Family family) {
        int index = family.ordinal();
        Yt cached = FONTS[index];
        if (cached == null) {
            cached = switch (family) {
                case MEDIUM -> Hu.sf_medium;
                case SEMIBOLD -> Hu.inter_semibold;
                case BOLD -> Hu.sf_bold;
                case DISPLAY -> Hu.aeonik;
                default -> Hu.sf_regular;
            };
            FONTS[index] = cached;
        }
        return cached;
    }

    // --- Measurement ---------------------------------------------------------

    public static float width(Role role, String text, float scale) {
        if (text == null || text.isEmpty()) return 0.0F;
        return font(role.family).getWidth(text, role.size * scale) + role.tracking * scale * text.length();
    }

    public static float height(Role role, float scale) {
        return role.size * scale * 1.16F;
    }

    public static float lineHeight(Role role, float scale) {
        return role.size * scale * 1.38F;
    }

    /** Fixed-width rendering of digits (odometer / clock alignment). */
    public static String tabular(String value, int digits) {
        if (value == null) value = "";
        StringBuilder builder = new StringBuilder();
        int pad = digits - value.length();
        for (int i = 0; i < pad; i++) builder.append('\u2007');
        return builder.append(value).toString();
    }

    public static String initials(String name) {
        if (name == null || name.isBlank()) return "?";
        String trimmed = name.trim();
        String[] parts = trimmed.split("\\s+");
        if (parts.length >= 2) {
            return ("" + parts[0].charAt(0) + parts[1].charAt(0)).toUpperCase();
        }
        return trimmed.substring(0, 1).toUpperCase();
    }

    /** Two-letter monogram for avatars, falling back to a single letter. */
    public static String monogram(String name) {
        return initials(name);
    }

    /** Leading-cap styling used by section eyebrows. */
    public static String eyebrow(String text) {
        return text == null ? "" : text.toUpperCase();
    }

    // --- Drawing -------------------------------------------------------------

    public static void draw(DrawContext ctx, Role role, String text, float x, float y, float scale, int color) {
        if (text == null || text.isEmpty() || (color >>> 24) == 0) return;
        if (role.tracking == 0.0F) {
            font(role.family).draw(text, x, y, role.size * scale, color);
        } else {
            MacCanvas.textTracked(ctx, text, x, y, role.size * scale, color,
                role.family == Family.MEDIUM || role.family == Family.SEMIBOLD || role.family == Family.BOLD,
                role.tracking * scale);
        }
    }

    public static void drawShadow(DrawContext ctx, Role role, String text, float x, float y, float scale,
                                  int color) {
        float size = role.size * scale;
        int shadow = MacStyle.alpha(MacStyle.TEXT_SHADOW, Math.min(1.0F, (color >>> 24) / 255.0F));
        draw(ctx, role, text, x + size * 0.02F, y + Math.max(0.8F, size * 0.045F), scale, shadow);
        draw(ctx, role, text, x, y, scale, color);
    }

    public static void drawCentered(DrawContext ctx, Role role, String text, float centerX, float y, float scale,
                                    int color) {
        draw(ctx, role, text, centerX - width(role, text, scale) * 0.5F, y, scale, color);
    }

    public static void drawRight(DrawContext ctx, Role role, String text, float rightX, float y, float scale,
                                 int color) {
        draw(ctx, role, text, rightX - width(role, text, scale), y, scale, color);
    }

    public static void drawCenteredShadow(DrawContext ctx, Role role, String text, float centerX, float y,
                                          float scale, int color) {
        String fitted = text;
        drawShadow(ctx, role, fitted, centerX - width(role, fitted, scale) * 0.5F, y, scale, color);
    }

    /** Draws with a left-to-right alpha ramp (used on overflowing marquees). */
    public static void drawFade(DrawContext ctx, Role role, String text, float x, float y, float scale,
                                int color, float alphaLeft, float alphaRight) {
        if (text == null || text.isEmpty()) return;
        Yt typeface = font(role.family);
        float size = role.size * scale;
        float cursor = x;
        int length = text.length();
        for (int i = 0; i < length; i++) {
            float t = length <= 1 ? 1.0F : i / (float) (length - 1);
            float a = MacAnim.lerp(alphaLeft, alphaRight, t);
            String ch = String.valueOf(text.charAt(i));
            typeface.draw(ch, cursor, y, size, MacStyle.alpha(color, a));
            cursor += typeface.getWidth(ch, size) + role.tracking * scale;
        }
    }


    // --- Layout --------------------------------------------------------------

    public static String elide(Role role, String text, float maxWidth, float scale) {
        if (text == null || text.isEmpty() || maxWidth <= 0.0F) return "";
        if (width(role, text, scale) <= maxWidth) return text;
        String ellipsis = "\u2026";
        int lo = 0;
        int hi = text.length();
        while (lo < hi) {
            int mid = (lo + hi + 1) >>> 1;
            if (width(role, text.substring(0, mid) + ellipsis, scale) <= maxWidth) lo = mid;
            else hi = mid - 1;
        }
        return lo <= 0 ? "" : text.substring(0, lo).stripTrailing() + ellipsis;
    }

    /** Greedy word wrap; returns the laid-out lines. */
    public static List<String> wrap(Role role, String text, float maxWidth, float scale, int maxLines) {
        List<String> lines = new ArrayList<>();
        if (text == null || text.isBlank()) return lines;
        String[] words = text.trim().split("\\s+");
        StringBuilder current = new StringBuilder();
        for (String word : words) {
            String candidate = current.length() == 0 ? word : current + " " + word;
            if (width(role, candidate, scale) <= maxWidth || current.length() == 0) {
                current.setLength(0);
                current.append(candidate);
            } else {
                lines.add(current.toString());
                if (maxLines > 0 && lines.size() >= maxLines) return lines;
                current.setLength(0);
                current.append(word);
            }
        }
        if (current.length() > 0) lines.add(current.toString());
        if (maxLines > 0 && lines.size() > maxLines) {
            lines = lines.subList(0, maxLines);
        }
        return lines;
    }

    /** Draws wrapped text and returns the total height consumed. */
    public static float drawWrapped(DrawContext ctx, Role role, String text, float x, float y, float maxWidth,
                                    float scale, int color, int maxLines) {
        List<String> lines = wrap(role, text, maxWidth, scale, maxLines);
        float lineHeight = lineHeight(role, scale);
        float cursor = y;
        for (String line : lines) {
            draw(ctx, role, line, x, cursor, scale, color);
            cursor += lineHeight;
        }
        return cursor - y;
    }

    /** Insets a block of text inside a box with a leading glyph column. */
    public static float drawBlock(DrawContext ctx, Role role, String text, float x, float y, float maxWidth,
                                  float scale, int color) {
        return drawWrapped(ctx, role, text, x, y, maxWidth, scale, color, 0);
    }
}
