package dev.clutch.ui.mac;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.DrawContext;

/**
 * Desktop right-click menu. macOS puts window/desktop actions here, so this is
 * where the actions the old menu bar carried live now: wallpaper control,
 * appearance, settings, language, accessibility and quit.
 */
public final class MacContextMenu extends MacItem {
    public record Entry(String label, String shortcut, Runnable action, boolean enabled, boolean separator) {
        public static Entry item(String label, Runnable action) {
            return new Entry(label, null, action, true, false);
        }

        public static Entry item(String label, String shortcut, Runnable action) {
            return new Entry(label, shortcut, action, true, false);
        }

        public static Entry divider() {
            return new Entry(null, null, null, false, true);
        }
    }

    private final List<Entry> entries = new ArrayList<>();
    private final MacMotion reveal = new MacMotion(0.0F);
    private final List<float[]> rowHits = new ArrayList<>();
    private boolean open;
    private float originX;
    private float originY;
    private float panelX;
    private float panelY;
    private float panelW;
    private float panelH;
    private int hovered = -1;

    public void setEntries(List<Entry> value) {
        entries.clear();
        entries.addAll(value);
    }

    public boolean isOpen() {
        return open;
    }

    public void openAt(float x, float y) {
        this.open = true;
        this.originX = x;
        this.originY = y;
        reveal.jump(0.0F);
        MacSound.open();
    }

    public void close() {
        if (open) {
            open = false;
            MacSound.close();
        }
    }

    @Override
    public boolean modal() {
        return open;
    }

    public boolean containsPoint(double mouseX, double mouseY) {
        return open && mouseX >= panelX && mouseX <= panelX + panelW && mouseY >= panelY && mouseY <= panelY + panelH;
    }

    public void render(DrawContext ctx, float mouseX, float mouseY, float alpha) {
        reveal.approach(open ? 1.0F : 0.0F, 20.0F);
        float e = MacStyle.clamp01(reveal.value());
        if (e <= 0.02F) {
            if (!open) hovered = -1;
            return;
        }
        float eased = MacStyle.easeOutCubic(e);

        // Measure.
        float pad = 6.0F * scale;
        float rowH = 20.0F * scale;
        float shortcutW = 0.0F;
        float labelW = 0.0F;
        for (Entry entry : entries) {
            if (entry.separator()) continue;
            labelW = Math.max(labelW, MacCanvas.textWidth(entry.label(), MacStyle.FONT_BODY * scale, false));
            if (entry.shortcut() != null) {
                shortcutW = Math.max(shortcutW, MacCanvas.textWidth(entry.shortcut(), MacStyle.FONT_TINY * scale, false));
            }
        }
        this.panelW = Math.max(150.0F * scale, pad * 2.0F + labelW + 18.0F * scale + shortcutW);
        this.panelH = pad * 2.0F;
        for (Entry entry : entries) panelH += entry.separator() ? 7.0F * scale : rowH;

        this.panelX = originX;
        this.panelY = originY;
        float scrW = w;
        float scrH = h;
        if (panelX + panelW > scrW - 6.0F * scale) panelX = scrW - 6.0F * scale - panelW;
        if (panelY + panelH > scrH - 6.0F * scale) panelY = scrH - 6.0F * scale - panelH;

        float ax = panelX + panelW * 0.5F;
        float ay = panelY + panelH * 0.5F;
        float k = 0.96F + 0.04F * eased;
        float px = ax - panelW * k * 0.5F;
        float py = ay - panelH * k * 0.5F + (1.0F - eased) * -8.0F * scale;
        float pw = panelW * k;
        float ph = panelH * k;
        float a = alpha * eased;

        MacCanvas.glass(ctx, px, py, pw, ph, MacStyle.RADIUS_TILE * scale, MacStyle.GLASS_RAISED, a * 0.98F, true);

        rowHits.clear();
        float cx = px + pad;
        float cy = py + pad;
        hovered = -1;
        for (int i = 0; i < entries.size(); i++) {
            Entry entry = entries.get(i);
            if (entry.separator()) {
                MacCanvas.fill(ctx, cx, cy + 3.0F * scale, pw - pad * 2.0F, 1.0F, MacStyle.alpha(0x24FFFFFF, a));
                cy += 7.0F * scale;
                rowHits.add(null);
                continue;
            }
            boolean over = entry.enabled() && mouseX >= cx && mouseX <= cx + pw - pad * 2.0F
                && mouseY >= cy && mouseY <= cy + rowH;
            if (over) hovered = i;
            if (over) {
                MacCanvas.roundRect(ctx, cx - 2.0F * scale, cy, pw - pad * 2.0F + 4.0F * scale, rowH,
                    6.0F * scale, MacStyle.alpha(MacStyle.ACCENT, a));
            }
            int color = entry.enabled() ? MacStyle.alpha(MacStyle.TEXT, a) : MacStyle.alpha(MacStyle.TEXT_QUATERNARY, a);
            MacCanvas.text(ctx, entry.label(), cx + 6.0F * scale, cy + rowH * 0.5F - MacStyle.FONT_BODY * 0.62F * scale,
                MacStyle.FONT_BODY * scale, color, false);
            if (entry.shortcut() != null) {
                MacCanvas.textRight(ctx, entry.shortcut(), px + pw - pad - 6.0F * scale,
                    cy + rowH * 0.5F - MacStyle.FONT_TINY * 0.62F * scale, MacStyle.FONT_TINY * scale,
                    MacStyle.alpha(MacStyle.TEXT_TERTIARY, a), false);
            }
            rowHits.add(new float[]{cx, cy, pw - pad * 2.0F, rowH});
            cy += rowH;
        }
    }

    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (!open) return false;
        for (int i = 0; i < rowHits.size(); i++) {
            float[] hit = rowHits.get(i);
            if (hit == null) continue;
            if (mouseX >= hit[0] && mouseX <= hit[0] + hit[2] && mouseY >= hit[1] && mouseY <= hit[1] + hit[3]) {
                Entry entry = entries.get(i);
                if (!entry.enabled()) {
                    MacSound.deny();
                    return true;
                }
                MacSound.click();
                open = false;
                if (entry.action() != null) entry.action().run();
                return true;
            }
        }
        // Click anywhere else dismisses.
        if (!containsPoint(mouseX, mouseY)) {
            close();
        }
        return true;
    }

    public boolean keyPressed(int keyCode) {
        if (open && keyCode == 256) {
            close();
            return true;
        }
        return open;
    }
}
