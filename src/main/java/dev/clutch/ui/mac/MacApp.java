package dev.clutch.ui.mac;

import dev.clutch.ui.icon.GuiIcons;
import net.minecraft.client.gui.DrawContext;

/** A launcher entry surfaced by the dock and the menu-bar menus. */
public final class MacApp {
    public final String label;
    public final String subtitle;
    public final GuiIcons.Icon icon;
    public final int tint;
    public final Runnable action;
    public final boolean primary;
    private float bounce;

    public MacApp(String label, String subtitle, GuiIcons.Icon icon, int tint, Runnable action, boolean primary) {
        this.label = label;
        this.subtitle = subtitle;
        this.icon = icon;
        this.tint = tint;
        this.action = action;
        this.primary = primary;
    }

    public void run() {
        bounce = 1.0F;
        if (action != null) action.run();
    }

    /** Dock bounce animation; returns vertical offset in pixels. */
    public float tickBounce() {
        if (bounce <= 0.0F) return 0.0F;
        bounce = Math.max(0.0F, bounce - 0.045F);
        double t = 1.0 - bounce;
        return (float) (Math.sin(t * Math.PI) * -9.0);
    }

    public void draw(DrawContext ctx, float cx, float cy, float size, float alpha) {
        MacCanvas.circle(ctx, cx, cy, size * 0.5F, MacStyle.alpha(tint, alpha));
        // Soft top-lit sheen so the squircle reads as a three-dimensional icon.
        MacCanvas.circleSheen(ctx, cx, cy, size * 0.5F,
            MacStyle.alpha(0x38FFFFFF, alpha), MacStyle.alpha(0x00000000, 0.0F));
        GuiIcons.drawStill(icon, cx - size * 0.27F, cy - size * 0.27F, size * 0.54F,
            MacStyle.alpha(0xFFFFFFFF, alpha));
    }
}
