package dev.clutch.ui.mac;

import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;

/**
 * Keyboard shortcut reference, grouped by area. Every entry is a label plus one
 * or more keycaps, laid out in the macOS sheet style with our glass window.
 */
@Environment(EnvType.CLIENT)
public final class MacShortcutSheet extends MacGlassScreen {
    private record Shortcut(String keys, String label) {}

    private record Group(String title, int glyph, int tint, List<Shortcut> items) {}

    private final List<Group> groups = new ArrayList<>();
    private float scroll;
    private float maxScroll;

    public MacShortcutSheet() {
        super(Text.literal("Shortcuts"));
        setWallpaperMode(MacWallpaper.Mode.GRID);

        groups.add(new Group("Desktop", MacGlyphs.WINDOW, MacStyle.ACCENT, List.of(
            new Shortcut("Ctrl + Space", "Open Spotlight"),
            new Shortcut("Ctrl + N", "Notification Centre"),
            new Shortcut("Esc", "Close the topmost layer"),
            new Shortcut("Right click", "Desktop context menu"),
            new Shortcut("Drag", "Move the clock, music or user tile")
        )));
        groups.add(new Group("Media", MacGlyphs.MUSIC, MacStyle.PINK, List.of(
            new Shortcut("Click the pill", "Open the full player"),
            new Shortcut("Space", "Play or pause in the player"),
            new Shortcut("Esc", "Leave the player"),
            new Shortcut("Hover the bar", "Reveal the scrubber thumb")
        )));
        groups.add(new Group("Screens", MacGlyphs.GRID, MacStyle.PURPLE, List.of(
            new Shortcut("Type", "Filter modules in Spotlight"),
            new Shortcut("Up / Down", "Move the Spotlight selection"),
            new Shortcut("Enter", "Run the selected result"),
            new Shortcut("Red light", "Close the window")
        )));
        groups.add(new Group("Mods", MacGlyphs.HEXAGON, MacStyle.ORANGE, List.of(
            new Shortcut("Click a card", "Toggle the module"),
            new Shortcut("Chips", "Filter by category"),
            new Shortcut("Scroll", "Walk the grid"),
            new Shortcut("Esc", "Back to the desktop")
        )));
        groups.add(new Group("Launcher", MacGlyphs.PLAY, MacStyle.SUCCESS, List.of(
            new Shortcut("Play", "Singleplayer"),
            new Shortcut("Multiplayer", "Server list"),
            new Shortcut("More", "Spotlight, settings, gallery, widgets"),
            new Shortcut("Quit Clutch", "Close the game")
        )));
    }

    @Override
    protected float windowWidth(float s) {
        return 700.0F * s;
    }

    @Override
    protected float windowHeight(float s) {
        return 470.0F * s;
    }

    @Override
    protected void renderContent(DrawContext ctx, float mouseX, float mouseY, float delta, float a) {
        MacGlassKit.Rect content = contentRect(20.0F);
        MacType.draw(ctx, MacType.Role.TITLE, "Keyboard Shortcuts", content.x(), content.y(), scale,
            MacStyle.alpha(MacStyle.TEXT, a));
        MacType.draw(ctx, MacType.Role.CAPTION, "Also available from Spotlight with Ctrl + Space",
            content.x(), content.y() + 26.0F * scale, scale, MacStyle.alpha(MacStyle.TEXT_50, a));

        MacGlassKit.Rect list = new MacGlassKit.Rect(content.x(), content.y() + 46.0F * scale, content.w(),
            content.h() - 58.0F * scale);
        MacGlassKit.card(ctx, list, scale, a * 0.88F, false);

        float rowH = 30.0F * scale;
        float headerH = 26.0F * scale;
        float total = 0.0F;
        for (Group group : groups) {
            total += headerH + group.items().size() * rowH + 10.0F * scale;
        }
        maxScroll = Math.max(0.0F, total - list.h());
        scroll = MacStyle.clamp(scroll, 0.0F, maxScroll);

        float y = list.y() + 10.0F * scale - scroll;
        for (Group group : groups) {
            if (y + headerH > list.y() && y < list.bottom()) {
                MacCanvas.roundRect(ctx, list.x() + 8.0F * scale, y + 4.0F * scale, 18.0F * scale,
                    18.0F * scale, 5.0F * scale, MacStyle.alpha(group.tint(), a * 0.9F));
                MacGlyphs.draw(ctx, group.glyph(), list.x() + 17.0F * scale, y + 13.0F * scale,
                    11.0F * scale, MacStyle.alpha(0xFFFFFFFF, a));
                MacType.draw(ctx, MacType.Role.CALLOUT, group.title().toUpperCase(),
                    list.x() + 32.0F * scale, y + 6.0F * scale, scale,
                    MacStyle.alpha(MacStyle.TEXT_50, a));
            }
            y += headerH;
            for (Shortcut shortcut : group.items()) {
                if (y + rowH > list.y() && y < list.bottom()) {
                    MacType.draw(ctx, MacType.Role.BODY,
                        MacType.elide(MacType.Role.BODY, shortcut.label(), list.w() - 200.0F * scale, scale),
                        list.x() + 32.0F * scale, y + 8.0F * scale, scale,
                        MacStyle.alpha(MacStyle.TEXT, a));
                    float keyW = MacType.width(MacType.Role.FOOTNOTE, shortcut.keys(), scale) + 14.0F * scale;
                    MacGlassKit.keycap(ctx, shortcut.keys(),
                        new MacGlassKit.Rect(list.right() - 14.0F * scale - keyW, y + 5.0F * scale, keyW,
                            19.0F * scale), scale, a);
                }
                y += rowH;
            }
            y += 10.0F * scale;
        }

        if (maxScroll > 0.5F) {
            MacGlassKit.scrollbar(ctx, new MacGlassKit.Rect(list.right() + 6.0F * scale, list.y(),
                4.0F * scale, list.h()), a, scroll, maxScroll, total, list.h());
        }
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontal, double vertical) {
        if (maxScroll <= 0.5F) return false;
        scroll = MacStyle.clamp(scroll - (float) vertical * 44.0F * scale, 0.0F, maxScroll);
        MacSound.scroll();
        return true;
    }
}
