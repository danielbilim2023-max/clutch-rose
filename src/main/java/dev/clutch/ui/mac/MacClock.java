package dev.clutch.ui.mac;

import net.minecraft.client.gui.DrawContext;

/**
 * macOS lock-screen clock. There is deliberately no panel: the date sits in
 * quiet white and the digits themselves are the glass — translucent frosted
 * glyphs with a lit upper edge and a whisper of shadow, so the wallpaper reads
 * through the numbers. The digits cross-fade when the minute rolls over, the
 * block can be dragged, and clicking toggles 12/24-hour time.
 */
public final class MacClock extends MacItem {
    private static boolean use24Hour = true;
    private static long nextUpdate;
    private static String time = "";
    private static String date = "";

    private String shownTime = "\u0000";
    private final MacMotion fade = new MacMotion(1.0F);

    public MacClock() {
        setDraggable(true);
    }

    public void render(DrawContext ctx, float mouseX, float mouseY, float alpha) {
        update();
        alpha *= applyReveal();
        if (alpha <= 0.004F) return;

        if (!time.equals(shownTime)) {
            shownTime = time;
            fade.jump(0.0F);
        }
        fade.approach(1.0F, 13.0F);
        float f = MacStyle.clamp01(fade.value());
        float lift = liftValue();

        float centerX = x + w * 0.5F;
        float top = y - lift * 2.0F * scale;
        float timeSize = MacStyle.FONT_CLOCK * scale;

        // Date line.
        MacType.drawCentered(ctx, MacType.Role.BODY, date, centerX, top + 2.0F * scale, scale,
            MacStyle.alpha(0xE6FFFFFF, alpha));

        // The digits ARE the glass: translucent frosted white glyphs with a lit
        // upper edge (<=1px offsets, so no smearing) and a thin dark shadow.
        float timeY = top + 22.0F * scale;
        float bodyAlpha = alpha * f;
        MacCanvas.textCenteredTracked(ctx, shownTime, centerX, timeY + 1.4F * scale, timeSize,
            MacStyle.alpha(0x33000000, bodyAlpha), false, -2.5F * scale);
        MacCanvas.textCenteredTracked(ctx, shownTime, centerX, timeY, timeSize,
            MacStyle.alpha(0xD9FFFFFF, bodyAlpha), false, -2.5F * scale);
        MacCanvas.textCenteredTracked(ctx, shownTime, centerX, timeY - 0.8F * scale, timeSize,
            MacStyle.alpha(0x38FFFFFF, bodyAlpha), false, -2.5F * scale);
    }

    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (beginDrag(mouseX, mouseY)) {
            MacSound.click();
            return true;
        }
        return false;
    }

    private static void update() {
        long now = System.currentTimeMillis();
        if (now < nextUpdate) return;
        nextUpdate = now + 1000L;
        var current = java.time.LocalDateTime.now();
        time = current.format(java.time.format.DateTimeFormatter.ofPattern(use24Hour ? "HH:mm" : "h:mm"));
        date = current.format(java.time.format.DateTimeFormatter.ofPattern("EEEE, MMMM d"));
    }
}
