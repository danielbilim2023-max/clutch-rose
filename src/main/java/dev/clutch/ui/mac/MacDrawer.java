package dev.clutch.ui.mac;

import dev.clutch.ui.menu.MenuPreferences;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.DrawContext;

/**
 * Right-edge circular disclosure that springs in a macOS Control Center:
 * animated toggles for the desktop's own preferences, a wallpaper switcher and
 * a shortcut to the full appearance screen. It becomes modal while open and the
 * chevron rotates as it opens.
 */
public final class MacDrawer extends MacItem {
    private boolean open;
    private final MacMotion slide = new MacMotion();
    private final MacMotion spin = new MacMotion();
    private final MacMotion[] toggleMotions = {
        new MacMotion(), new MacMotion(), new MacMotion(), new MacMotion()
    };
    private Runnable onAppearance;
    private final List<float[]> toggleHits = new ArrayList<>();
    private final List<Integer> toggleIds = new ArrayList<>();
    private float panelX;
    private float panelY;
    private float panelW;
    private float panelH;
    private float wallpaperY;
    private float shuffleY;
    private float appearanceY;

    public void setAppearanceAction(Runnable action) {
        this.onAppearance = action;
    }

    public boolean isOpen() {
        return open;
    }

    public void openDrawer() {
        if (!open) {
            open = true;
            MacSound.open();
        }
    }

    public void closeDrawer() {
        if (open) {
            open = false;
            MacSound.close();
        }
    }

    /** Silently returns the drawer to its closed state (used on screen re-entry). */
    public void reset() {
        open = false;
        slide.jump(0.0F);
        spin.jump(0.0F);
    }

    @Override
    public boolean modal() {
        return slide.value() > 0.05F;
    }

    public void render(DrawContext ctx, float mouseX, float mouseY, float alpha) {
        slide.approach(open ? 1.0F : 0.0F, 15.0F);
        spin.approach(open ? 1.0F : 0.0F, 16.0F);
        alpha *= applyReveal();
        float ease = MacStyle.easeOutCubic(slide.value());
        boolean hot = contains(mouseX, mouseY);

        // Circular tab.
        float r = Math.min(w, h) * 0.5F;
        float cx = x + w * 0.5F;
        float cy = y + h * 0.5F;
        MacCanvas.glass(ctx, cx - r, cy - r, r * 2.0F, r * 2.0F, r, MacStyle.GLASS_RAISED,
            alpha * (hot ? 0.98F : 0.82F), false);
        // Rotating chevron: down when closed, up when open.
        float flip = spin.value();
        float sign = 1.0F - 2.0F * flip;
        MacIcons.chevron(ctx, cx, cy, 11.0F * scale, 1.8F * scale,
            MacStyle.alpha(MacStyle.TEXT, alpha), sign > 0);
        if (ease <= 0.01F) return;

        float margin = 16.0F * scale;
        this.panelW = 232.0F * scale;
        this.panelH = 272.0F * scale;
        this.panelX = x - panelW - margin + (1.0F - ease) * (panelW + margin);
        this.panelY = (y + h * 0.5F) - panelH * 0.5F;

        MacCanvas.glass(ctx, panelX, panelY, panelW, panelH, MacStyle.RADIUS_CARD * scale,
            MacStyle.GLASS_RAISED, alpha * ease, true);
        drawPanel(ctx, alpha * ease);
    }

    private void drawPanel(DrawContext ctx, float alpha) {
        float pad = 16.0F * scale;
        float cx = panelX + pad;
        float width = panelW - pad * 2.0F;
        float cy = panelY + pad;
        MacCanvas.text(ctx, "Control Center", cx, cy, MacStyle.FONT_TITLE * scale + 2.0F * scale,
            MacStyle.alpha(MacStyle.TEXT, alpha), true);
        cy += 26.0F * scale;

        toggleHits.clear();
        toggleIds.clear();
        cy = drawToggle(ctx, cx, cy, width, "Shader sky", "\u2600", MenuPreferences.shaderSky(), 0, alpha);
        cy = drawToggle(ctx, cx, cy, width, "Ambient motion", "\u273A", MenuPreferences.ambientMotion(), 1, alpha);
        cy = drawToggle(ctx, cx, cy, width, "Interface sounds", "\u266B", MenuPreferences.sounds(), 2, alpha);
        cy = drawToggle(ctx, cx, cy, width, "Background blur", "\u25CE", MenuPreferences.blur(), 3, alpha);

        cy += 8.0F * scale;
        MacCanvas.text(ctx, "WALLPAPER", cx, cy, MacStyle.FONT_TINY * scale,
            MacStyle.alpha(MacStyle.TEXT_TERTIARY, alpha), true);
        cy += 13.0F * scale;
        this.wallpaperY = cy;
        float arrow = 22.0F * scale;
        MacCanvas.materialTile(ctx, cx, cy, arrow, arrow, 7.0F * scale, 0x1FFFFFFF, alpha);
        MacIcons.chevronHorizontal(ctx, cx + arrow * 0.5F, cy + arrow * 0.5F, 10.0F * scale, 1.6F * scale,
            MacStyle.alpha(MacStyle.TEXT, alpha), false);
        MacCanvas.materialTile(ctx, cx + width - arrow, cy, arrow, arrow, 7.0F * scale, 0x1FFFFFFF, alpha);
        MacIcons.chevronHorizontal(ctx, cx + width - arrow * 0.5F, cy + arrow * 0.5F, 10.0F * scale, 1.6F * scale,
            MacStyle.alpha(MacStyle.TEXT, alpha), true);
        MacCanvas.textCenteredFitted(ctx, MacBackdrop.title(), cx + width * 0.5F, cy + arrow * 0.5F - 5.0F * scale,
            width - arrow * 2.0F - 12.0F * scale, MacStyle.FONT_BODY * scale, MacStyle.alpha(MacStyle.TEXT, alpha), false);
        cy += arrow + 8.0F * scale;

        this.shuffleY = cy;
        MacCanvas.roundRect(ctx, cx, cy, width, 24.0F * scale, 7.0F * scale, MacStyle.alpha(0x1FFFFFFF, alpha));
        MacCanvas.textCentered(ctx, "Shuffle wallpaper", cx + width * 0.5F, cy + 8.0F * scale,
            MacStyle.FONT_CAPTION * scale, MacStyle.alpha(MacStyle.TEXT, alpha), false);
        cy += 32.0F * scale;

        this.appearanceY = cy;
        MacCanvas.roundRect(ctx, cx, cy, width, 26.0F * scale, 8.0F * scale, MacStyle.alpha(MacStyle.ACCENT, alpha));
        MacCanvas.verticalGradient(ctx, cx, cy, width, 26.0F * scale, 8.0F * scale,
            MacStyle.alpha(0x33FFFFFF, alpha), MacStyle.alpha(0x00FFFFFF, 0.0F));
        MacCanvas.textCentered(ctx, "Appearance\u2026", cx + width * 0.5F, cy + 9.0F * scale,
            MacStyle.FONT_BODY * scale, MacStyle.alpha(0xFFFFFFFF, alpha), true);

        MacCanvas.textCentered(ctx, "Minecraft 1.21.11  \u00B7  Clutch", panelX + panelW * 0.5F,
            panelY + panelH - pad - 8.0F * scale, MacStyle.FONT_TINY * scale,
            MacStyle.alpha(MacStyle.TEXT_QUATERNARY, alpha), false);
    }

    private float drawToggle(DrawContext ctx, float x, float y, float width, String label, String glyph,
                             boolean on, int id, float alpha) {
        float rowH = 30.0F * scale;
        MacMotion motion = toggleMotions[id];
        // Leading glyph chip.
        float bub = 20.0F * scale;
        float bubY = y + (rowH - bub) * 0.5F;
        float t = MacStyle.clamp01(motion.value());
        MacCanvas.circle(ctx, x + bub * 0.5F, bubY + bub * 0.5F, bub * 0.5F,
            MacStyle.alpha(MacStyle.blend(0x26FFFFFF, MacStyle.ACCENT, t * 0.7F), alpha));
        MacCanvas.textCentered(ctx, glyph, x + bub * 0.5F, bubY + bub * 0.5F - 5.5F * scale, 11.0F * scale,
            MacStyle.alpha(MacStyle.TEXT, alpha), true);
        // Switch: the single kit implementation, right-aligned in the row.
        MacGlassKit.toggleSwitch(ctx, x + width - 40.0F * scale, y + (rowH - 24.0F * scale) * 0.5F,
            scale, alpha, on, motion);
        MacCanvas.text(ctx, label, x + bub + 9.0F * scale, y + rowH * 0.5F - MacStyle.FONT_BODY * 0.62F * scale,
            MacStyle.FONT_BODY * scale + 0.5F * scale, MacStyle.alpha(MacStyle.TEXT, alpha), false);
        MacCanvas.text(ctx, label, x + bub + 9.0F * scale, y + rowH * 0.5F - MacStyle.FONT_BODY * 0.62F * scale,
            MacStyle.FONT_BODY * scale + 0.5F * scale, MacStyle.alpha(MacStyle.TEXT, alpha), false);
        toggleHits.add(new float[]{x, y, width, rowH});
        toggleIds.add(id);
        return y + rowH;
    }

    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (contains(mouseX, mouseY)) {
            open = !open;
            MacSound.toggle(open);
            return true;
        }
        if (!modal()) return false;
        if (mouseX >= panelX && mouseX <= panelX + panelW && mouseY >= panelY && mouseY <= panelY + panelH) {
            for (int i = 0; i < toggleHits.size(); i++) {
                float[] hit = toggleHits.get(i);
                if (mouseX >= hit[0] && mouseX <= hit[0] + hit[2] && mouseY >= hit[1] && mouseY <= hit[1] + hit[3]) {
                    applyToggle(toggleIds.get(i));
                    return true;
                }
            }
            float pad = 16.0F * scale;
            float cx = panelX + pad;
            float width = panelW - pad * 2.0F;
            float arrow = 22.0F * scale;
            if (mouseY >= wallpaperY && mouseY <= wallpaperY + arrow) {
                if (mouseX >= cx && mouseX <= cx + arrow) {
                    MacBackdrop.select(MacBackdrop.index() - 1);
                    MacSound.select(Math.max(0, MacBackdrop.index()), Math.max(1, MacBackdrop.count()));
                    return true;
                }
                if (mouseX >= cx + width - arrow && mouseX <= cx + width) {
                    MacBackdrop.select(MacBackdrop.index() + 1);
                    MacSound.select(Math.max(0, MacBackdrop.index()), Math.max(1, MacBackdrop.count()));
                    return true;
                }
            }
            if (mouseX >= cx && mouseX <= cx + width && mouseY >= shuffleY && mouseY <= shuffleY + 24.0F * scale) {
                MacBackdrop.cycle();
                MacSound.open();
                return true;
            }
            if (mouseX >= cx && mouseX <= cx + width && mouseY >= appearanceY && mouseY <= appearanceY + 26.0F * scale) {
                MacSound.open();
                if (onAppearance != null) onAppearance.run();
                return true;
            }
            return true;
        }
        open = false;
        MacSound.close();
        return true;
    }

    private void applyToggle(int id) {
        switch (id) {
            case 0 -> MenuPreferences.setShaderSky(!MenuPreferences.shaderSky());
            case 1 -> MenuPreferences.setAmbientMotion(!MenuPreferences.ambientMotion());
            case 2 -> MenuPreferences.setSounds(!MenuPreferences.sounds());
            default -> MenuPreferences.setBlur(!MenuPreferences.blur());
        }
        MacSound.toggle(true);
    }
}
