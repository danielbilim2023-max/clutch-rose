package dev.clutch.ui.mac;

import dev.clutch.Client;
import dev.clutch.module.Module;
import dev.clutch.ui.media.MenuMedia;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

/**
 * Spotlight-style command palette: fuzzy-search every module, screen, action
 * and wallpaper and run it from the keyboard. Opened from the desktop with
 * Ctrl+Space (or the app popover) and closed with Escape.
 */
@Environment(EnvType.CLIENT)
public final class MacSpotlight extends MacGlassScreen {
    private record Item(String title, String subtitle, String kind, int glyph, int tint, Runnable action) {}

    private final Screen parent;
    private final List<Item> all = new ArrayList<>();
    private final List<Item> results = new ArrayList<>();
    private final List<MacAnim.Channel> hovers = new ArrayList<>();
    private String query = "";
    private int selected;
    private float scroll;
    private boolean built;

    public MacSpotlight(Screen parent) {
        super(Text.literal("Spotlight"));
        this.parent = parent;
        setWallpaperMode(MacWallpaper.Mode.SILK);
    }

    @Override
    protected float windowWidth(float s) {
        return 620.0F * s;
    }

    @Override
    protected float windowHeight(float s) {
        return 430.0F * s;
    }

    private void build() {
        if (built) return;
        built = true;
        MacDesktop desktop = MacDesktop.get();
        all.add(new Item("Settings", "Wallpaper, motion, audio, account", "Screen", MacGlyphs.GEAR, MacStyle.GRAY,
            () -> openScreen(desktop::openSettings)));
        all.add(new Item("Modules", "Browse and toggle every module", "Screen", MacGlyphs.GRID,
            MacStyle.ORANGE, () -> openScreen(desktop::openModules)));
        all.add(new Item("Servers", "Saved multiplayer servers", "Screen", MacGlyphs.SERVER, MacStyle.ACCENT,
            () -> openScreen(desktop::openServers)));
        all.add(new Item("Wallpaper Gallery", "Procedural and photographic wallpapers", "Screen", MacGlyphs.IMAGE,
            MacStyle.PINK, () -> MinecraftClient.getInstance().setScreen(new MacGalleryScreen())));
        all.add(new Item("About Clutch", "Build, runtime and credits", "Screen", MacGlyphs.INFO, MacStyle.TEAL,
            () -> MinecraftClient.getInstance().setScreen(new MacAboutScreen())));
        all.add(new Item("Next Wallpaper", "Cycle the current family", "Action", MacGlyphs.CHEVRON_RIGHT,
            MacStyle.ACCENT, () -> MacBackdrop.cycleWithinFamily(true)));
        all.add(new Item("Previous Wallpaper", "Cycle the current family", "Action", MacGlyphs.CHEVRON_LEFT,
            MacStyle.ACCENT, () -> MacBackdrop.cycleWithinFamily(false)));
        all.add(new Item("Procedural Wallpapers", "Swap to the animated family", "Action", MacGlyphs.SPARKLE,
            MacStyle.PURPLE, () -> MacBackdrop.setProcedural(MacWallpaper.Mode.MESH)));
        all.add(new Item("Photographs", "Swap to the photo family", "Action", MacGlyphs.CAMERA,
            MacStyle.ORANGE, () -> MacBackdrop.setProcedural(null)));

        for (Module module : Client.get().moduleManager().values()) {
            if (module.isHidden()) continue;
            String name = String.valueOf(module.getName());
            String desc = module.getDesc() == null ? "Module" : module.getDesc();
            all.add(new Item(name, desc, "Module", MacGlyphs.HEXAGON, MacStyle.ACCENT, () -> {
                module.setEnabled(!module.isEnabled(), false);
                MacSound.toggle(module.isEnabled());
            }));
        }
        for (MacWallpaper.Mode mode : MacWallpaper.MODES) {
            all.add(new Item(mode.title(), "Procedural wallpaper", "Wallpaper", MacGlyphs.SPARKLE,
                MacStyle.PURPLE, () -> MacBackdrop.setProcedural(mode)));
        }
        for (MenuMedia.Wallpaper wallpaper : MenuMedia.wallpapers()) {
            all.add(new Item(wallpaper.title(), "Photograph \u00B7 " + wallpaper.credit(), "Photo",
                MacGlyphs.CAMERA, MacStyle.TEAL, () -> {
                    MacBackdrop.setProcedural(null);
                    MacBackdrop.select(indexOfWallpaper(wallpaper.id()));
                }));
        }
    }

    private static int indexOfWallpaper(String id) {
        List<MenuMedia.Wallpaper> list = MenuMedia.wallpapers();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).id().equals(id)) return i;
        }
        return 0;
    }

    /** Runs a desktop overlay action after closing the palette. */
    private void openScreen(Runnable action) {
        MinecraftClient client = MinecraftClient.getInstance();
        client.setScreen(parent);
        action.run();
    }

    private void refresh() {
        build();
        results.clear();
        String needle = query.trim().toLowerCase(Locale.ROOT);
        if (needle.isEmpty()) {
            results.addAll(all);
        } else {
            for (Item item : all) {
                int score = score(item.title(), needle);
                if (score <= 0) score = score(item.subtitle(), needle) / 2;
                if (score > 0) results.add(item);
            }
            results.sort(Comparator.comparingInt((Item item) -> -score(item.title(), needle))
                .thenComparing(Item::title));
        }
        if (results.size() > 60) results.subList(60, results.size()).clear();
        selected = 0;
        scroll = 0.0F;
        hovers.clear();
        for (int i = 0; i < results.size(); i++) hovers.add(new MacAnim.Channel(0.0F).preset(MacAnim.Preset.SNAPPY));
    }

    /** Subsequence scorer: higher is a better match. */
    private static int score(String text, String needle) {
        if (text == null || needle.isEmpty()) return 0;
        String haystack = text.toLowerCase(Locale.ROOT);
        int score = 0;
        int index = 0;
        int streak = 0;
        for (int i = 0; i < needle.length(); i++) {
            char c = needle.charAt(i);
            int found = haystack.indexOf(c, index);
            if (found < 0) return 0;
            streak = found == index ? streak + 1 : 1;
            score += 10 + streak * 4 - Math.min(12, found);
            index = found + 1;
        }
        if (haystack.startsWith(needle)) score += 30;
        return Math.max(1, score);
    }

    @Override
    protected void renderContent(DrawContext ctx, float mouseX, float mouseY, float delta, float a) {
        if (!built) refresh();
        MacGlassKit.Rect content = contentRect(14.0F);

        MacGlassKit.searchField(ctx,
            new MacGlassKit.Rect(content.x(), content.y(), content.w(), 38.0F * scale), scale, a, query,
            "Search modules, screens, actions\u2026", true, 1.0F);

        MacGlassKit.Rect list = new MacGlassKit.Rect(content.x(), content.y() + 48.0F * scale, content.w(),
            content.h() - 74.0F * scale);
        MacGlassKit.card(ctx, list, scale, a * 0.88F, false);
        float rowH = 42.0F * scale;
        float contentH = results.size() * rowH;
        float maxScroll = Math.max(0.0F, contentH - list.h());
        // Keep the selection visible.
        float selectionY = selected * rowH;
        if (selectionY < scroll) scroll = selectionY;
        if (selectionY + rowH > scroll + list.h()) scroll = selectionY + rowH - list.h();
        scroll = MacStyle.clamp(scroll, 0.0F, maxScroll);

        if (results.isEmpty()) {
            MacGlassKit.emptyState(ctx, content.cx(), list.y() + list.h() * 0.22F, scale, a, MacGlyphs.SEARCH,
                "No results", "Try a module name, a screen or an action");
        }

        for (int i = 0; i < results.size(); i++) {
            float y = list.y() + i * rowH - scroll;
            if (y + rowH < list.y() || y > list.bottom()) continue;
            MacGlassKit.Rect row = new MacGlassKit.Rect(list.x() + 6.0F * scale, y, list.w() - 12.0F * scale,
                rowH - 3.0F * scale);
            boolean hot = row.contains(mouseX, mouseY);
            if (hot) selected = i;
            MacAnim.Channel hover = hovers.get(i);
            hover.update();
            hover.to(hot || i == selected ? 1.0F : 0.0F, false);
            if (i == selected) {
                MacCanvas.roundRect(ctx, row.x(), row.y(), row.w(), row.h(), MacStyle.RADIUS_BUTTON * scale,
                    MacStyle.alpha(MacStyle.ACCENT_FILL, a * 0.65F));
            } else if (hover.value() > 0.01F) {
                MacCanvas.wash(ctx, row.x(), row.y(), row.w(), row.h(), MacStyle.RADIUS_BUTTON * scale,
                    MacStyle.alpha(MacStyle.FILL_ROW_HOVER, a * hover.value()));
            }
            Item item = results.get(i);
            float tile = 26.0F * scale;
            MacCanvas.roundRect(ctx, row.x() + 8.0F * scale, row.cy() - tile * 0.5F, tile, tile,
                7.0F * scale, MacStyle.alpha(item.tint(), a * 0.9F));
            MacGlyphs.draw(ctx, item.glyph(), row.x() + 8.0F * scale + tile * 0.5F, row.cy(),
                15.0F * scale, MacStyle.alpha(0xFFFFFFFF, a));
            float textX = row.x() + 8.0F * scale + tile + 10.0F * scale;
            MacType.draw(ctx, MacType.Role.BODY,
                MacType.elide(MacType.Role.BODY, item.title(), row.w() - 140.0F * scale, scale), textX,
                row.cy() - 16.0F * scale, scale, MacStyle.alpha(MacStyle.TEXT, a));
            MacType.draw(ctx, MacType.Role.CAPTION,
                MacType.elide(MacType.Role.CAPTION, item.subtitle(), row.w() - 140.0F * scale, scale), textX,
                row.cy() + 2.0F * scale, scale, MacStyle.alpha(MacStyle.TEXT_50, a));
            MacType.drawRight(ctx, MacType.Role.FOOTNOTE, item.kind(), row.right() - 12.0F * scale,
                row.cy() - 5.0F * scale, scale, MacStyle.alpha(MacStyle.TEXT_30, a));
        }

        MacGlassKit.divider(ctx, content.x(), list.bottom() + 10.0F * scale, content.w(), a);
        MacGlassKit.keyHints(ctx, content.x(), list.bottom() + 20.0F * scale, scale, a * 0.9F,
            "Enter", "Run", "Esc", "Close");
        MacType.drawRight(ctx, MacType.Role.FOOTNOTE, results.size() + " results", content.right(),
            list.bottom() + 24.0F * scale, scale, MacStyle.alpha(MacStyle.TEXT_40, a));
    }

    @Override
    public boolean charTyped(net.minecraft.client.input.CharInput input) {
        if (!input.isValidChar()) return false;
        if (query.length() < 48) {
            query += input.asString();
            MacSound.type();
            refresh();
        }
        return true;
    }

    @Override
    public boolean keyPressed(net.minecraft.client.input.KeyInput input) {
        switch (input.key()) {
            case 256 -> {
                close();
                return true;
            }
            case 259 -> {
                if (!query.isEmpty()) {
                    query = query.substring(0, query.length() - 1);
                    MacSound.type();
                    refresh();
                }
                return true;
            }
            case 264 -> {
                selected = Math.min(results.size() - 1, selected + 1);
                MacSound.scroll();
                return true;
            }
            case 265 -> {
                selected = Math.max(0, selected - 1);
                MacSound.scroll();
                return true;
            }
            case 257, 335 -> {
                runSelected();
                return true;
            }
            default -> {
                return super.keyPressed(input);
            }
        }
    }

    private void runSelected() {
        if (selected < 0 || selected >= results.size()) return;
        Item item = results.get(selected);
        MacSound.click();
        item.action().run();
    }

    @Override
    public boolean mouseClicked(net.minecraft.client.gui.Click click, boolean doubled) {
        if (super.mouseClicked(click, doubled)) {
            MacGlassKit.Rect content = contentRect(14.0F);
            MacGlassKit.Rect list = new MacGlassKit.Rect(content.x(), content.y() + 48.0F * scale, content.w(),
                content.h() - 74.0F * scale);
            float rowH = 42.0F * scale;
            for (int i = 0; i < results.size(); i++) {
                float y = list.y() + i * rowH - scroll;
                MacGlassKit.Rect row = new MacGlassKit.Rect(list.x() + 6.0F * scale, y, list.w() - 12.0F * scale,
                    rowH - 3.0F * scale);
                if (row.contains(click.x(), click.y())) {
                    selected = i;
                    runSelected();
                    return true;
                }
            }
        }
        return true;
    }

    @Override
    public void close() {
        MinecraftClient client = MinecraftClient.getInstance();
        MacSound.close();
        if (client != null) client.setScreen(parent);
    }

    @Override
    protected int cursorKind(float mouseX, float mouseY) {
        return MacCursor.IBEAM;
    }
}
