package dev.clutch.ui.mac;

import net.minecraft.client.gui.DrawContext;

/**
 * Shared base for the desktop's navigable screens (Settings, Modules, Servers).
 * Provides the macOS window frame — dim scrim, centred frosted window, traffic
 * lights, centred title — plus the 220ms push/fade transition and the reusable
 * animated toggle switch.
 */
public abstract class MacScreen extends MacItem {
    protected boolean active;
    protected final MacMotion open = new MacMotion(0.0F);
    private Runnable onDismiss;

    protected float winX;
    protected float winY;
    protected float winWidth;
    protected float winHeight;

    private final MacMotion[] lightHover = {new MacMotion(), new MacMotion(), new MacMotion()};

    public void bind(Runnable onDismiss) {
        this.onDismiss = onDismiss;
    }

    public void openScreen() {
        active = true;
    }

    public void closeScreen() {
        active = false;
    }

    public boolean isOpen() {
        return active || open.value() > 0.01F;
    }

    public boolean isActive() {
        return active;
    }

    protected void dismiss() {
        if (onDismiss != null) onDismiss.run();
    }

    /** Eased 0..1 transition progress (220ms push/fade). */
    protected float progress() {
        open.spring(active ? 1.0F : 0.0F, 150.0F, 18.0F);
        return MacStyle.easeOutCubic(MacStyle.clamp01(open.value()));
    }

    /**
     * Draws the shared window chrome and returns the effective alpha (already
     * multiplied by the transition progress). Returns 0 when the screen is
     * fully dismissed, in which case the caller should not draw content.
     */
    protected float frame(DrawContext ctx, float mouseX, float mouseY, float alpha,
                          float winWidth, float winHeight, String title) {
        float e = progress();
        if (e <= 0.004F) return 0.0F;
        float a = alpha * e;

        MacCanvas.fill(ctx, 0.0F, 0.0F, w, h, MacStyle.alpha(0x59000000, e));
        this.winWidth = winWidth;
        this.winHeight = winHeight;
        this.winX = (w - winWidth) * 0.5F;
        this.winY = (h - winHeight) * 0.5F + (1.0F - e) * -16.0F * scale;
        MacGlassKit.material(ctx, new MacGlassKit.Rect(winX, winY, winWidth, winHeight), scale,
            MacGlassKit.MATERIAL_PANEL, a, true);
        trafficLights(ctx, mouseX, mouseY, a);
        MacCanvas.textCentered(ctx, title, winX + winWidth * 0.5F, winY + 9.0F * scale,
            MacStyle.FONT_WINDOW_TITLE * scale, MacStyle.alpha(MacStyle.TEXT_60, a), false);
        return a;
    }

    private void trafficLights(DrawContext ctx, float mouseX, float mouseY, float alpha) {
        float d = MacStyle.LIGHT_DIAMETER * scale;
        float gap = MacStyle.LIGHT_GAP * scale;
        float cy = winY + (MacStyle.LIGHT_TOP + MacStyle.LIGHT_DIAMETER * 0.5F) * scale;
        float cx = winX + MacStyle.LIGHT_LEFT * scale + d * 0.5F;
        int[] colors = {MacStyle.LIGHT_RED, MacStyle.LIGHT_YELLOW, MacStyle.LIGHT_GREEN};
        for (int i = 0; i < 3; i++) {
            float x = cx + i * (d + gap);
            boolean hot = Math.hypot(mouseX - x, mouseY - cy) <= d * 0.62F;
            lightHover[i].towards(hot);
            MacCanvas.circle(ctx, x, cy, d * 0.5F, MacStyle.alpha(colors[i], alpha));
            if (lightHover[i].value() > 0.05F) {
                MacIcons.windowGlyph(ctx, i, x, cy, d * 0.62F,
                    MacStyle.alpha(0x66000000, alpha * lightHover[i].value()));
            }
        }
    }

    /** Animated macOS toggle switch; delegates to the single kit implementation. */
    protected float toggle(DrawContext ctx, float x, float y, boolean on, float alpha, MacMotion motion) {
        MacGlassKit.toggleSwitch(ctx, x, y, scale, alpha, on, motion);
        return 40.0F * scale;
    }
    public boolean keyPressed(int keyCode) {
        if (active && keyCode == 256) {
            dismiss();
            return true;
        }
        return active;
    }

    /** Routed by the desktop for the traffic-light buttons. */
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (!active) return false;
        float d = MacStyle.LIGHT_DIAMETER * scale;
        float gap = MacStyle.LIGHT_GAP * scale;
        float cy = winY + (MacStyle.LIGHT_TOP + MacStyle.LIGHT_DIAMETER * 0.5F) * scale;
        float cx = winX + MacStyle.LIGHT_LEFT * scale + d * 0.5F;
        for (int i = 0; i < 3; i++) {
            float x = cx + i * (d + gap);
            if (Math.hypot(mouseX - x, mouseY - cy) <= d * 0.62F + 2.0F * scale) {
                MacSound.click();
                if (i == 0) dismiss();
                else if (i == 1) MacWindow.minimize();
                else MacWindow.zoom();
                return true;
            }
        }
        return true;
    }
}
