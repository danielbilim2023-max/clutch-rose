package dev.clutch.ui.mac;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

/**
 * Bottom-centre user tile: one frosted panel holding a monogram avatar, the
 * player name and status, and the primary actions as borderless frosted pills
 * (Play) and a ghost pill (Multiplayer). The overflow control is a bare
 * three-dot glyph that reveals a frosted popover on hover. No password prompt.
 */
public final class MacLaunchPanel extends MacItem {
    /** An entry in the "..." popover. */
    public record Option(String label, Runnable action) {}

    private MacApp primary;
    private MacApp secondary;
    private final List<Option> options = new ArrayList<>();
    private String name = "Player";
    private String subtitle = "Ready to play";

    private float playX;
    private float playY;
    private float playW;
    private float playH;
    private float secX;
    private float secY;
    private float secW;
    private float secH;
    private float moreX;
    private float moreY;
    private float moreHit;
    private float avatarCx;
    private float avatarCy;
    private float avatarRadius;
    private long moreOpenUntil;
    private final List<float[]> optionHits = new ArrayList<>();

    private final MacMotion primaryHover = new MacMotion();
    private final MacMotion secondaryHover = new MacMotion();
    private final MacMotion moreHover = new MacMotion();
    private final MacMotion popover = new MacMotion();

    public MacLaunchPanel() {
        setDraggable(true);
    }

    public void setActions(MacApp primary, MacApp secondary) {
        this.primary = primary;
        this.secondary = secondary;
    }

    public void setOptions(List<Option> value) {
        options.clear();
        options.addAll(value);
    }

    public void refresh() {
        try {
            var session = MinecraftClient.getInstance().getSession();
            if (session != null && session.getUsername() != null && !session.getUsername().isBlank()) {
                name = session.getUsername();
            }
        } catch (RuntimeException error) { MacLog.once("MacLaunchPanel", error); }
    }

    public void render(DrawContext ctx, float mouseX, float mouseY, float alpha) {
        float reveal = applyReveal();
        alpha *= reveal;
        if (alpha <= 0.004F) return;

        float lift = liftValue();
        float top = y - lift * 3.0F * scale;

        // Intentionally no panel: the avatar, name and action circles float
        // directly on the wallpaper, each its own piece of glass.

        float cx = x + w * 0.5F;
        float padTop = 15.0F * scale;

        // Avatar: a domed glass bubble tinted from the account name, with a
        // presence halo, top sheen and a lit status dot.
        this.avatarRadius = 27.0F * scale;
        this.avatarCx = cx;
        this.avatarCy = top + padTop + avatarRadius;
        int seed = Math.floorMod(name.hashCode(), 5);
        int avatar = new int[]{MacStyle.ACCENT, MacStyle.PURPLE, MacStyle.TEAL, MacStyle.ORANGE, MacStyle.PINK}[seed];
        // Presence halo.
        MacCanvas.circle(ctx, avatarCx, avatarCy, avatarRadius + 2.5F * scale,
            MacStyle.alpha(avatar, alpha * 0.22F));
        // Tinted glass body with a vertical light falloff.
        MacCanvas.verticalGradient(ctx, avatarCx - avatarRadius, avatarCy - avatarRadius,
            avatarRadius * 2.0F, avatarRadius * 2.0F, avatarRadius,
            MacStyle.alpha(MacStyle.blend(avatar, 0xFFFFFFFF, 0.22F), alpha * 0.95F),
            MacStyle.alpha(MacStyle.blend(avatar, 0xFF000000, 0.30F), alpha * 0.95F));
        MacCanvas.circleSheen(ctx, avatarCx, avatarCy - avatarRadius * 0.06F, avatarRadius,
            MacStyle.alpha(0x4DFFFFFF, alpha), MacStyle.alpha(0x00000000, 0.0F));
        MacCanvas.stroke(ctx, avatarCx - avatarRadius, avatarCy - avatarRadius, avatarRadius * 2.0F,
            avatarRadius * 2.0F, avatarRadius, 1.0F, MacStyle.alpha(0x40FFFFFF, alpha));
        String initial = name.isEmpty() ? "?" : name.substring(0, 1).toUpperCase();
        MacCanvas.textCenteredShadow(ctx, initial, avatarCx,
            avatarCy - MacStyle.FONT_NAME * 0.80F * scale,
            MacStyle.FONT_NAME * 1.7F * scale, MacStyle.alpha(0xFFFFFFFF, alpha), true);
        // Status dot: dark ring, green core, soft bloom.
        float dotX = avatarCx + avatarRadius * 0.70F;
        float dotY = avatarCy + avatarRadius * 0.70F;
        MacCanvas.circle(ctx, dotX, dotY, 5.6F * scale, MacStyle.alpha(0x66000000, alpha));
        MacCanvas.circle(ctx, dotX, dotY, 4.2F * scale, MacStyle.alpha(MacStyle.SUCCESS, alpha));
        MacCanvas.circleSheen(ctx, dotX, dotY, 4.2F * scale, MacStyle.alpha(0x66FFFFFF, alpha),
            MacStyle.alpha(0x00000000, 0.0F));

        // Name + a quiet status line.
        float nameY = avatarCy + avatarRadius + 11.0F * scale;
        MacCanvas.textCenteredShadowFitted(ctx, name, cx, nameY, w - 32.0F * scale,
            MacStyle.FONT_NAME * scale, MacStyle.alpha(MacStyle.TEXT, alpha), true);
        String status = subtitle == null || subtitle.isBlank() ? "Ready to play" : subtitle;
        float statusW = MacCanvas.textWidth(status, MacStyle.FONT_CAPTION * scale, false);
        float pillW = statusW + 26.0F * scale;
        float pillH = 19.0F * scale;
        float pillY = nameY + 21.0F * scale;
        MacCanvas.roundRect(ctx, cx - pillW * 0.5F, pillY, pillW, pillH, pillH * 0.5F,
            MacStyle.alpha(0x1FFFFFFF, alpha));
        MacCanvas.circle(ctx, cx - pillW * 0.5F + 10.0F * scale, pillY + pillH * 0.5F, 2.6F * scale,
            MacStyle.alpha(MacStyle.SUCCESS, alpha));
        MacCanvas.text(ctx, status, cx - statusW * 0.5F + 4.0F * scale,
            pillY + pillH * 0.5F - MacStyle.FONT_CAPTION * 0.60F * scale,
            MacStyle.FONT_CAPTION * scale, MacStyle.alpha(MacStyle.TEXT_70, alpha), false);

        // Separate circular glass buttons (macOS Control-Centre style).
        float radius = 22.0F * scale;
        float spacing = radius * 4.1F;
        float rowCy = pillY + pillH + 22.0F * scale + radius;
        int count = (primary != null ? 1 : 0) + (secondary != null ? 1 : 0) + 1;
        float cursor = cx - spacing * (count - 1) * 0.5F;

        if (primary != null) {
            this.playX = cursor;
            this.playY = rowCy;
            this.playW = radius * 2.0F;
            this.playH = radius * 2.0F;
            boolean hot = Math.hypot(mouseX - playX, mouseY - playY) <= radius + 5.0F * scale;
            primaryHover.towards(hot);
            MacGlassKit.circleButtonLabelled(ctx, playX, playY, radius, scale, alpha, MacGlyphs.PLAY,
                primary.label, primaryHover.value(), MacStyle.ACCENT, true);
            cursor += spacing;
        }

        if (secondary != null) {
            this.secX = cursor;
            this.secY = rowCy;
            this.secW = radius * 2.0F;
            this.secH = radius * 2.0F;
            boolean hot = Math.hypot(mouseX - secX, mouseY - secY) <= radius + 5.0F * scale;
            secondaryHover.towards(hot);
            MacGlassKit.circleButtonLabelled(ctx, secX, secY, radius, scale, alpha, MacGlyphs.GLOBE,
                secondary.label, secondaryHover.value(), MacStyle.PURPLE, false);
            cursor += spacing;
        }

        this.moreX = cursor;
        this.moreY = rowCy;
        this.moreHit = radius + 5.0F * scale;
        boolean moreHot = Math.hypot(mouseX - moreX, mouseY - moreY) <= moreHit;
        boolean popoverHot = popoverContains(mouseX, mouseY);
        if (moreHot || popoverHot) moreOpenUntil = System.nanoTime() + 260_000_000L;
        boolean popoverOpen = System.nanoTime() < moreOpenUntil;
        moreHover.towards(moreHot);
        popover.towards(popoverOpen);
        MacGlassKit.circleButtonLabelled(ctx, moreX, moreY, radius, scale, alpha, MacGlyphs.ELLIPSIS,
            "More", moreHover.value(), MacStyle.GRAY, false);
        optionHits.clear();
        if (popover.value() > 0.02F) {
            drawPopover(ctx, mouseX, mouseY, alpha * MacStyle.clamp01(popover.value()));
        }
    }

    private void strokePill(DrawContext ctx, float x, float y, float w, float h, float alpha) {
        MacCanvas.stroke(ctx, x + 0.5F, y + 0.5F, w - 1.0F, h - 1.0F, h * 0.5F, 1.0F,
            MacStyle.alpha(MacStyle.BORDER_BUTTON_2, alpha));
    }

    private void drawPopover(DrawContext ctx, float mouseX, float mouseY, float alpha) {
        float rowH = 28.0F * scale;
        float pad = 6.0F * scale;
        float labelW = 0.0F;
        for (Option option : options) {
            labelW = Math.max(labelW, MacCanvas.textWidth(option.label(), MacStyle.FONT_BODY * scale, false));
        }
        float pw = Math.max(150.0F * scale, labelW + pad * 2.0F + 34.0F * scale);
        float ph = pad * 2.0F + rowH * options.size();
        float px = MacStyle.clamp(moreX - pw * 0.5F, 8.0F * scale, x + w - pw - 8.0F * scale);
        float py = moreY - moreHit - ph - 8.0F * scale;
        MacCanvas.glass(ctx, px, py, pw, ph, MacStyle.RADIUS_CARD * scale, MacStyle.GLASS_POPOVER, alpha, true);
        optionHits.clear();
        float oy = py + pad;
        for (Option option : options) {
            boolean hot = mouseX >= px && mouseX <= px + pw && mouseY >= oy && mouseY <= oy + rowH;
            if (hot) {
                MacCanvas.wash(ctx, px + 4.0F * scale, oy, pw - 8.0F * scale, rowH,
                    MacStyle.RADIUS_SMALL * scale, MacStyle.alpha(MacStyle.FILL_ROW_HOVER, alpha));
            }
            MacCanvas.text(ctx, option.label(), px + 14.0F * scale,
                oy + rowH * 0.5F - MacStyle.FONT_BODY * 0.60F * scale, MacStyle.FONT_BODY * scale,
                MacStyle.alpha(MacStyle.TEXT, alpha), false);
            optionHits.add(new float[]{px, oy, pw, rowH, (float) options.indexOf(option)});
            oy += rowH;
        }
    }

    private boolean popoverContains(double mouseX, double mouseY) {
        for (float[] hit : optionHits) {
            if (mouseX >= hit[0] && mouseX <= hit[0] + hit[2] && mouseY >= hit[1] && mouseY <= hit[1] + hit[3]) {
                return true;
            }
        }
        return false;
    }

    private static boolean inRect(float mx, float my, float x, float y, float w, float h) {
        return mx >= x && mx <= x + w && my >= y && my <= y + h;
    }

    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        // Popover options first (they sit above the button).
        for (float[] hit : optionHits) {
            if (mouseX >= hit[0] && mouseX <= hit[0] + hit[2] && mouseY >= hit[1] && mouseY <= hit[1] + hit[3]) {
                Option option = options.get((int) hit[4]);
                MacSound.click();
                moreOpenUntil = 0L;
                if (option.action() != null) option.action().run();
                return true;
            }
        }
        if (primary != null && Math.hypot(mouseX - playX, mouseY - playY) <= playW * 0.5F + 5.0F * scale) {
            MacSound.launch();
            primary.run();
            return true;
        }
        if (secondary != null && Math.hypot(mouseX - secX, mouseY - secY) <= secW * 0.5F + 5.0F * scale) {
            MacSound.launch();
            secondary.run();
            return true;
        }
        if (Math.hypot(mouseX - moreX, mouseY - moreY) <= moreHit) {
            MacSound.click();
            moreOpenUntil = System.nanoTime() + 1_500_000_000L;
            return true;
        }
        if (beginDrag(mouseX, mouseY)) return true;
        return false;
    }
}
