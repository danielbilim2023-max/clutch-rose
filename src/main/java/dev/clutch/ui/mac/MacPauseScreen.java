package dev.clutch.ui.mac;

import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.text.Text;

/**
 * Custom glass game menu: a frosted mac window with the world/session header and
 * a grid of actions (resume, settings, statistics, appearance, save &amp; quit,
 * quit to title). Replaces vanilla's pause screen entirely.
 */
@Environment(EnvType.CLIENT)
public final class MacPauseScreen extends MacGlassScreen {
    private record Action(String label, int glyph, int tint, Runnable run) {}

    private final List<Action> actions = new ArrayList<>();
    private final List<MacAnim.Channel> hovers = new ArrayList<>();
    private final List<MacGlassKit.Rect> rects = new ArrayList<>();
    private float spin;

    public MacPauseScreen() {
        super(Text.literal("Game Menu"));
        MinecraftClient client = MinecraftClient.getInstance();
        boolean singleplayer = client.isInSingleplayer();
        actions.add(new Action("Resume", MacGlyphs.PLAY, MacStyle.SUCCESS, () -> client.setScreen(null)));
        actions.add(new Action("Settings", MacGlyphs.GEAR, MacStyle.GRAY,
            () -> client.setScreen(new MacVanillaWrapper(new OptionsScreen(this, client.options)))));
        actions.add(new Action("Appearance", MacGlyphs.PALETTE, MacStyle.PINK, () -> {
            MacWallpaper.Mode next = MacWallpaper.byIndex(MacWallpaper.indexOf(wallpaperMode()) + 1);
            setWallpaperMode(next);
            MacSound.switchControl();
        }));
        actions.add(new Action("Shell", MacGlyphs.WINDOW, MacStyle.TEAL, () -> {
            MacSound.page();
        }));
        actions.add(new Action(singleplayer ? "Save & Quit" : "Disconnect", MacGlyphs.SAVE, MacStyle.ORANGE,
            () -> client.disconnectWithSavingScreen()));
        actions.add(new Action("Quit to Title", MacGlyphs.HOME, MacStyle.ERROR, () -> {
            client.disconnectWithSavingScreen();
            client.setScreen(new TitleScreen());
        }));
        for (int i = 0; i < actions.size(); i++) {
            hovers.add(new MacAnim.Channel(0.0F).preset(MacAnim.Preset.SNAPPY));
        }
    }

    @Override
    protected float windowWidth(float s) {
        return 660.0F * s;
    }

    @Override
    protected float windowHeight(float s) {
        return 420.0F * s;
    }

    @Override
    protected void renderContent(DrawContext ctx, float mouseX, float mouseY, float delta, float a) {
        spin += delta * 2.4F;
        MinecraftClient client = MinecraftClient.getInstance();
        MacGlassKit.Rect content = contentRect(18.0F);

        // Header: session tile + world name.
        String worldName = client.isInSingleplayer() ? "Singleplayer world" : "Multiplayer server";
        try {
            if (!client.isInSingleplayer() && client.getCurrentServerEntry() != null
                && client.getCurrentServerEntry().name != null) {
                worldName = client.getCurrentServerEntry().name;
            } else if (client.player != null) {
                worldName = "Signed in as " + client.getSession().getUsername();
            }
        } catch (Throwable error) { MacLog.once("MacPauseScreen", error); }
        float headerY = content.y() + 4.0F * scale;
        MacCanvas.roundRect(ctx, content.x(), headerY, 46.0F * scale, 46.0F * scale, 13.0F * scale,
            MacStyle.alpha(MacStyle.ACCENT, a * 0.9F));
        MacGlyphs.draw(ctx, client.isInSingleplayer() ? MacGlyphs.CUBE : MacGlyphs.SERVER,
            content.x() + 23.0F * scale, headerY + 23.0F * scale, 26.0F * scale,
            MacStyle.alpha(0xFFFFFFFF, a));
        MacType.draw(ctx, MacType.Role.TITLE, "Game Menu", content.x() + 58.0F * scale,
            headerY + 2.0F * scale, scale, MacStyle.alpha(MacStyle.TEXT, a));
        MacType.draw(ctx, MacType.Role.CAPTION,
            MacType.elide(MacType.Role.CAPTION, worldName, content.w() - 70.0F * scale, scale),
            content.x() + 58.0F * scale, headerY + 27.0F * scale, scale,
            MacStyle.alpha(MacStyle.TEXT_50, a));

        // Action grid.
        int columns = 2;
        float gap = 10.0F * scale;
        float gridTop = headerY + 62.0F * scale;
        float cellW = (content.w() - gap * (columns - 1)) / columns;
        float cellH = 44.0F * scale;
        rects.clear();
        for (int i = 0; i < actions.size(); i++) {
            Action action = actions.get(i);
            int col = i % columns;
            int row = i / columns;
            MacGlassKit.Rect cell = new MacGlassKit.Rect(content.x() + col * (cellW + gap),
                gridTop + row * (cellH + gap), cellW, cellH);
            rects.add(cell);
            boolean hot = cell.contains(mouseX, mouseY);
            MacAnim.Channel hover = hovers.get(i);
            hover.update();
            hover.to(hot ? 1.0F : 0.0F, false);
            float hv = hover.value();
            MacCanvas.glass(ctx, cell.x(), cell.y(), cell.w(), cell.h(), MacStyle.RADIUS_CARD * scale,
                MacStyle.GLASS_CARD, a * (0.86F + 0.14F * hv), false, false);
            if (hv > 0.01F) {
                MacCanvas.wash(ctx, cell.x(), cell.y(), cell.w(), cell.h(), MacStyle.RADIUS_CARD * scale,
                    MacStyle.alpha(MacStyle.FILL_SUBTLE_HOVER, a * hv));
            }
            float tile = 28.0F * scale;
            MacCanvas.roundRect(ctx, cell.x() + 12.0F * scale, cell.cy() - tile * 0.5F, tile, tile,
                8.0F * scale, MacStyle.alpha(action.tint(), a * 0.92F));
            MacGlyphs.draw(ctx, action.glyph(), cell.x() + 12.0F * scale + tile * 0.5F, cell.cy(),
                16.0F * scale, MacStyle.alpha(0xFFFFFFFF, a));
            MacType.draw(ctx, MacType.Role.LABEL, action.label(), cell.x() + 12.0F * scale + tile + 12.0F * scale,
                cell.cy() - MacStyle.FONT_LABEL * scale * 0.58F, scale,
                MacStyle.alpha(MacStyle.TEXT, a));

            if (hot) MacSound.hover("pause:" + i);
        }

        // Footer.
        MacGlassKit.divider(ctx, content.x(), content.y() + content.h() - 26.0F * scale, content.w(), a);
        MacGlassKit.keyHints(ctx, content.x(), content.y() + content.h() - 18.0F * scale, scale, a * 0.9F,
            "Esc", "Resume");
        MacType.drawRight(ctx, MacType.Role.FOOTNOTE, "Minecraft 1.21.11 \u00B7 Clutch",
            content.right(), content.y() + content.h() - 16.0F * scale, scale,
            MacStyle.alpha(MacStyle.TEXT_40, a));
    }

    @Override
    protected void onEscape() {
        MinecraftClient.getInstance().setScreen(null);
    }

    @Override
    public boolean mouseClicked(net.minecraft.client.gui.Click click, boolean doubled) {
        if (super.mouseClicked(click, doubled)) {
            for (int i = 0; i < rects.size(); i++) {
                if (rects.get(i).contains(click.x(), click.y())) {
                    MacSound.click();
                    actions.get(i).run().run();
                    return true;
                }
            }
        }
        return true;
    }

    @Override
    protected int cursorKind(float mouseX, float mouseY) {
        for (MacGlassKit.Rect rect : rects) {
            if (rect.contains(mouseX, mouseY)) return MacCursor.HAND;
        }
        return MacCursor.ARROW;
    }
}
