package dev.clutch.ui.mac;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.text.Text;

/**
 * Custom glass death screen: the score, the cause and a pair of large actions
 * (respawn / quit to title) inside the macOS window, replacing the vanilla one.
 */
@Environment(EnvType.CLIENT)
public final class MacDeathScreen extends MacGlassScreen {
    private final Text cause;
    private final boolean hardcore;
    private final MacAnim.Channel respawnHover = new MacAnim.Channel(0.0F).preset(MacAnim.Preset.SNAPPY);
    private final MacAnim.Channel quitHover = new MacAnim.Channel(0.0F).preset(MacAnim.Preset.SNAPPY);
    private final MacAnim.Channel pulse = new MacAnim.Channel(0.0F);
    private MacGlassKit.Rect respawnRect;
    private MacGlassKit.Rect quitRect;
    private float time;

    public MacDeathScreen(Text cause, boolean hardcore) {
        super(Text.literal("You Died"));
        this.cause = cause;
        this.hardcore = hardcore;
    }

    @Override
    protected float windowWidth(float s) {
        return 620.0F * s;
    }

    @Override
    protected float windowHeight(float s) {
        return 360.0F * s;
    }

    @Override
    protected void renderContent(DrawContext ctx, float mouseX, float mouseY, float delta, float a) {
        time += delta;
        pulse.update();
        pulse.to(1.0F, false);
        float beat = 0.5F + 0.5F * (float) Math.sin(time * 1.6F);
        MacGlassKit.Rect content = contentRect(24.0F);
        MinecraftClient client = MinecraftClient.getInstance();

        MacGlassKit.Rect full = new MacGlassKit.Rect(winX, winY, winW, winH);
        MacCanvas.wash(ctx, full.x(), full.y(), full.w(), full.h(), MacStyle.RADIUS_PANEL * scale,
            MacStyle.alpha(hardcore ? 0x66000000 : 0x4DFF2A2A, a * (0.20F + 0.08F * beat)));

        MacPaths.outlineCircle(ctx, content.cx(), content.y() + 34.0F * scale, 26.0F * scale,
            Math.max(2.0F, 3.0F * scale), MacStyle.alpha(0xFF7A1A1A, a));
        MacGlyphs.draw(ctx, MacGlyphs.CROSSHAIR, content.cx(), content.y() + 34.0F * scale, 30.0F * scale,
            MacStyle.alpha(0xFFFF6A5A, a));
        MacType.drawCenteredShadow(ctx, MacType.Role.DISPLAY, "You Died",
            content.cx(), content.y() + 74.0F * scale, scale, MacStyle.alpha(0xFFFFFFFF, a));

        if (cause != null) {
            MacType.drawCentered(ctx, MacType.Role.BODY,
                MacType.elide(MacType.Role.BODY, cause.getString(), content.w(), scale),
                content.cx(), content.y() + 118.0F * scale, scale, MacStyle.alpha(MacStyle.TEXT_70, a));
        }
        String score = client.player != null ? "Score " + client.player.getScore() : "";
        MacType.drawCentered(ctx, MacType.Role.CAPTION, score, content.cx(), content.y() + 140.0F * scale,
            scale, MacStyle.alpha(MacStyle.TEXT_50, a));

        float bh = 44.0F * scale;
        float bw = 190.0F * scale;
        float gap = 12.0F * scale;
        float by = content.bottom() - bh - 20.0F * scale;
        respawnRect = new MacGlassKit.Rect(content.cx() - bw - gap * 0.5F, by, bw, bh);
        quitRect = new MacGlassKit.Rect(content.cx() + gap * 0.5F, by, bw, bh);

        boolean respawnHot = respawnRect.contains(mouseX, mouseY);
        boolean quitHot = quitRect.contains(mouseX, mouseY);
        respawnHover.update();
        respawnHover.to(respawnHot ? 1.0F : 0.0F, false);
        quitHover.update();
        quitHover.to(quitHot ? 1.0F : 0.0F, false);

        MacCanvas.glassButton(ctx, respawnRect.x(), respawnRect.y(), bw, bh, bh * 0.5F,
            MacStyle.blend(0xD93A3A3E, 0xFF1F9B4C, respawnHover.value()), a);
        MacGlyphs.draw(ctx, MacGlyphs.PLAY, respawnRect.x() + 30.0F * scale, bh * 0.5F + by, 15.0F * scale,
            MacStyle.alpha(0xFFFFFFFF, a));
        MacType.drawCentered(ctx, MacType.Role.LABEL, "Respawn",
            respawnRect.cx() + 10.0F * scale, by + bh * 0.5F - MacStyle.FONT_LABEL * scale * 0.58F, scale,
            MacStyle.alpha(0xFFFFFFFF, a));

        if (quitHover.value() > 0.01F) {
            MacCanvas.wash(ctx, quitRect.x(), quitRect.y(), bw, bh, bh * 0.5F,
                MacStyle.alpha(MacStyle.FILL_SUBTLE_HOVER, a * quitHover.value()));
        }
        MacCanvas.stroke(ctx, quitRect.x() + 0.5F, quitRect.y() + 0.5F, bw - 1.0F, bh - 1.0F, bh * 0.5F, 1.0F,
            MacStyle.alpha(MacStyle.BORDER_BUTTON_2, a));
        MacType.drawCentered(ctx, MacType.Role.LABEL, "Quit to Title", quitRect.cx(),
            by + bh * 0.5F - MacStyle.FONT_LABEL * scale * 0.58F, scale, MacStyle.alpha(MacStyle.TEXT_80, a));

        if (respawnHot) MacSound.hover("death:respawn");
        if (quitHot) MacSound.hover("death:quit");
    }

    @Override
    public boolean mouseClicked(net.minecraft.client.gui.Click click, boolean doubled) {
        if (super.mouseClicked(click, doubled)) {
            MinecraftClient client = MinecraftClient.getInstance();
            if (respawnRect != null && respawnRect.contains(click.x(), click.y())) {
                MacSound.success();
                if (client.player != null) client.player.requestRespawn();
                client.setScreen(null);
                return true;
            }
            if (quitRect != null && quitRect.contains(click.x(), click.y())) {
                MacSound.page();
                client.setScreen(new TitleScreen());
                return true;
            }
        }
        return true;
    }

    @Override
    protected int cursorKind(float mouseX, float mouseY) {
        if (respawnRect != null && respawnRect.contains(mouseX, mouseY)) return MacCursor.HAND;
        if (quitRect != null && quitRect.contains(mouseX, mouseY)) return MacCursor.HAND;
        return MacCursor.ARROW;
    }
}
