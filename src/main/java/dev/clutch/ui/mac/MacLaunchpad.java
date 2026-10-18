package dev.clutch.ui.mac;

import dev.clutch.utils.render.et;
import dev.clutch.utils.render.vs;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;

/**
 * Full-screen Launchpad: the blurred wallpaper behind a centred grid of app
 * tiles. It exposes the navigation the old menu bar used to carry (appearance,
 * settings, language, accessibility, mods, credits, worlds, quit) as tappable
 * macOS-style icons. Opened from the user stack's "more" control.
 */
public final class MacLaunchpad extends MacItem {
    public record Entry(String label, dev.clutch.ui.icon.GuiIcons.Icon icon, int tint, Runnable action) {}

    private boolean active;
    private final MacMotion open = new MacMotion(0.0F);
    private final List<Entry> entries = new ArrayList<>();
    private final List<float[]> hits = new ArrayList<>();
    private final List<Entry> hitEntries = new ArrayList<>();
    private final MacMotion searchHover = new MacMotion();
    private Runnable onDismiss;
    private MacBackdropSource backdrop;
    private final List<MacMotion> tileHover = new ArrayList<>();
    private final List<MacMotion> tileReveal = new ArrayList<>();

    /** Callback so the Launchpad can repaint the live wallpaper behind its blur. */
    public interface MacBackdropSource {
        void render(float width, float height, float mouseX, float mouseY);
    }

    public void bind(Runnable onDismiss, MacBackdropSource backdrop) {
        this.onDismiss = onDismiss;
        this.backdrop = backdrop;
    }

    public void setEntries(List<Entry> value) {
        entries.clear();
        entries.addAll(value);
        tileHover.clear();
        tileReveal.clear();
        for (int i = 0; i < entries.size(); i++) {
            tileHover.add(new MacMotion());
            tileReveal.add(new MacMotion());
        }
    }

    public void openView() {
        active = true;
    }

    public void closeView() {
        active = false;
    }

    public boolean isOpen() {
        return active || open.value() > 0.01F;
    }

    /** One icon language: app labels map onto our own vector glyphs. */
    private static int glyphFor(String label) {
        return switch (label == null ? "" : label) {
            case "Play" -> MacGlyphs.PLAY;
            case "Multiplayer" -> MacGlyphs.GLOBE;
            case "Realms" -> MacGlyphs.CROWN;
            case "Servers" -> MacGlyphs.SERVER;
            case "Modules" -> MacGlyphs.GRID;
            case "Settings" -> MacGlyphs.GEAR;
            case "Wallpaper" -> MacGlyphs.IMAGE;
            case "Spotlight" -> MacGlyphs.SEARCH;
            case "Diagnostics" -> MacGlyphs.EQUALISER;
            case "Shortcuts" -> MacGlyphs.KEYBOARD;
            case "About" -> MacGlyphs.INFO;
            case "Appearance" -> MacGlyphs.PALETTE;
            case "Language" -> MacGlyphs.GLOBE;
            case "Accessibility" -> MacGlyphs.PERSON;
            case "Credits" -> MacGlyphs.INFO;
            case "Quit" -> MacGlyphs.POWER;
            default -> MacGlyphs.HEXAGON;
        };
    }

    public void render(DrawContext ctx, float mouseX, float mouseY, float alpha) {
        open.spring(active ? 1.0F : 0.0F, 150.0F, 18.0F);
        float e = MathHelper.clamp(open.value(), 0.0F, 1.0F);
        float eased = MacStyle.easeOutCubic(e);
        if (eased <= 0.004F) return;
        alpha *= eased;

        if (backdrop != null) backdrop.render(w, h, mouseX, mouseY);
        et.capture(3);
        vs.ws.blur(-8.0F, -8.0F, 1.0F, 1.0F, 1.0F, 0.0F, 0);
        MacCanvas.fill(ctx, 0.0F, 0.0F, w, h, MacStyle.alpha(0x73000000, alpha));

        // Search field (decorative, matches the reference).
        float searchW = Math.min(w * 0.36F, 340.0F * scale);
        float searchH = 32.0F * scale;
        float searchX = (w - searchW) * 0.5F;
        float searchY = h * 0.14F;
        boolean hot = mouseX >= searchX && mouseX <= searchX + searchW
            && mouseY >= searchY && mouseY <= searchY + searchH;
        searchHover.towards(hot);
        MacCanvas.glass(ctx, searchX, searchY, searchW, searchH, searchH * 0.5F, MacStyle.GLASS_RAISED,
            alpha * (0.7F + 0.22F * searchHover.value()), false);
        MacIcons.search(ctx, searchX + 20.0F * scale, searchY + searchH * 0.5F, 15.0F * scale,
            MacStyle.alpha(MacStyle.TEXT_SECONDARY, alpha));
        MacCanvas.text(ctx, "Search", searchX + 36.0F * scale, searchY + searchH * 0.5F - MacStyle.FONT_BODY * 0.6F * scale,
            MacStyle.FONT_BODY * scale, MacStyle.alpha(MacStyle.TEXT_TERTIARY, alpha), false);

        // Tile grid.
        int columns = Math.min(5, Math.max(1, entries.size()));
        int rows = (entries.size() + columns - 1) / columns;
        float tile = 62.0F * scale;
        float labelGap = 18.0F * scale;
        float colGap = 40.0F * scale;
        float rowGap = 34.0F * scale;
        float cellW = tile + colGap;
        float cellH = tile + labelGap + rowGap;
        float gridW = columns * cellW - colGap;
        float gridH = rows * cellH - rowGap;
        float startX = (w - gridW) * 0.5F;
        float startY = Math.max(searchY + searchH + 40.0F * scale, (h - gridH) * 0.5F);

        hits.clear();
        hitEntries.clear();
        for (int i = 0; i < entries.size(); i++) {
            Entry entry = entries.get(i);
            int col = i % columns;
            int row = i / columns;
            float cx = startX + col * cellW + tile * 0.5F;
            float cy = startY + row * cellH + tile * 0.5F;
            boolean tileHot = Math.hypot(mouseX - cx, mouseY - cy) <= tile * 0.62F;
            MacMotion hover = tileHover.get(i);
            hover.towards(tileHot);
            // Staggered pop-in for each tile.
            MacMotion reveal = tileReveal.get(i);
            if (reveal.value() < 0.999F) {
                reveal.spring(1.0F, 120.0F, 15.0F);
            }
            float rv = MacStyle.clamp01(reveal.value());
            float grow = (1.0F + 0.07F * hover.value()) * (0.86F + 0.14F * rv);
            float lift = hover.value() * 3.0F * scale;
            float size = tile * grow;
            float drawCy = cy - lift;
            int itemAlpha = MacStyle.alpha(0xFFFFFFFF, alpha * rv);
            MacCanvas.roundRect(ctx, cx - size * 0.5F, drawCy - size * 0.5F, size, size, size * 0.28F,
                MacStyle.alpha(entry.tint(), alpha * (0.88F + 0.12F * hover.value())));
            MacCanvas.glassSheen(ctx, cx - size * 0.5F, drawCy - size * 0.5F, size, size, size * 0.28F,
                alpha * 0.5F);
            MacGlyphs.draw(ctx, glyphFor(entry.label()), cx, drawCy, size * 0.48F, itemAlpha);
            MacCanvas.textCenteredShadowFitted(ctx, entry.label(), cx, drawCy + tile * 0.5F + 8.0F * scale,
                tile * 1.6F, MacStyle.FONT_CAPTION * scale, itemAlpha, false);
            hits.add(new float[]{cx - tile * 0.5F, cy - tile * 0.5F, tile, tile + labelGap});
            hitEntries.add(entry);
        }
    }

    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (!active) return false;
        for (int i = 0; i < hits.size(); i++) {
            float[] hit = hits.get(i);
            if (mouseX >= hit[0] && mouseX <= hit[0] + hit[2] && mouseY >= hit[1] && mouseY <= hit[1] + hit[3]) {
                Entry entry = hitEntries.get(i);
                MacSound.launch();
                if (onDismiss != null) onDismiss.run();
                if (entry.action() != null) entry.action().run();
                return true;
            }
        }
        return contains(mouseX, mouseY);
    }

    public boolean keyPressed(int keyCode) {
        if (active && keyCode == 256) {
            if (onDismiss != null) onDismiss.run();
            return true;
        }
        return active;
    }
}
