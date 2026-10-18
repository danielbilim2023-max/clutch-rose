package dev.clutch.ui.mac;

import java.lang.management.ManagementFactory;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;

/**
 * About / system information sheet: build details, live runtime figures, the
 * design-language credits and a gallery of the shipped wallpapers — all inside
 * the macOS window with a live animated backdrop.
 */
@Environment(EnvType.CLIENT)
public final class MacAboutScreen extends MacGlassScreen {
    private final MacAnim.Channel buttonHover = new MacAnim.Channel(0.0F).preset(MacAnim.Preset.SNAPPY);
    private MacGlassKit.Rect galleryRect;

    public MacAboutScreen() {
        super(Text.literal("About Clutch"));
        setWallpaperMode(MacWallpaper.Mode.RIBBONS);
    }

    @Override
    protected float windowWidth(float s) {
        return 720.0F * s;
    }

    @Override
    protected float windowHeight(float s) {
        return 470.0F * s;
    }

    private record Info(String label, String value) {}

    @Override
    protected void renderContent(DrawContext ctx, float mouseX, float mouseY, float delta, float a) {
        MacGlassKit.Rect content = contentRect(22.0F);
        MinecraftClient client = MinecraftClient.getInstance();

        MacCanvas.roundRect(ctx, content.x(), content.y(), 62.0F * scale, 62.0F * scale, 16.0F * scale,
            MacStyle.alpha(MacStyle.ACCENT, a * 0.92F));
        MacGlyphs.draw(ctx, MacGlyphs.CUBE, content.x() + 31.0F * scale, content.y() + 31.0F * scale,
            34.0F * scale, MacStyle.alpha(0xFFFFFFFF, a));
        MacType.draw(ctx, MacType.Role.DISPLAY, "Clutch Client", content.x() + 76.0F * scale,
            content.y() + 4.0F * scale, scale, MacStyle.alpha(MacStyle.TEXT, a));
        MacType.draw(ctx, MacType.Role.CAPTION, "macOS Sonoma design language \u00B7 Fabric 1.21.11",
            content.x() + 76.0F * scale, content.y() + 42.0F * scale, scale,
            MacStyle.alpha(MacStyle.TEXT_50, a));

        Runtime runtime = Runtime.getRuntime();
        long uptime = ManagementFactory.getRuntimeMXBean().getUptime() / 1000L;
        List<Info> info = List.of(
            new Info("Client version", "1.0.0"),
            new Info("Minecraft", "1.21.11"),
            new Info("Loader", "Fabric"),
            new Info("Account", client.getSession() == null ? "\u2014" : client.getSession().getUsername()),
            new Info("Java", System.getProperty("java.version", "\u2014")),
            new Info("Heap", Math.round((runtime.totalMemory() - runtime.freeMemory()) / 1_048_576.0F) + " MB used"),
            new Info("Session uptime", String.format("%02d:%02d:%02d", uptime / 3600, (uptime / 60) % 60, uptime % 60)),
            new Info("Local time", LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"))),
            new Info("Screens reskinned", MacScreens.replacedCount() + " since launch"),
            new Info("Wallpapers", MacBackdrop.count() + " photos \u00B7 " + MacWallpaper.MODES.length + " procedural"),
            new Info("Icons", MacGlyphs.COUNT + " vector glyphs"),
            new Info("Sounds", MacSoundBank.ALL.length + " system tones")
        );

        float columnTop = content.y() + 92.0F * scale;
        float columnW = (content.w() - 16.0F * scale) * 0.5F;
        float rowH = 26.0F * scale;
        for (int i = 0; i < info.size(); i++) {
            int col = i % 2;
            int row = i / 2;
            float rx = content.x() + col * (columnW + 16.0F * scale);
            float ry = columnTop + row * rowH;
            MacType.draw(ctx, MacType.Role.CALLOUT, info.get(i).label(), rx, ry, scale,
                MacStyle.alpha(MacStyle.TEXT_50, a));
            MacType.drawRight(ctx, MacType.Role.CALLOUT,
                MacType.elide(MacType.Role.CALLOUT, info.get(i).value(), columnW * 0.62F, scale),
                rx + columnW, ry, scale, MacStyle.alpha(MacStyle.TEXT, a));
            MacGlassKit.divider(ctx, rx, ry + rowH - 7.0F * scale, columnW, a * 0.7F);
        }

        // Wallpaper strip.
        float stripY = columnTop + ((info.size() + 1) / 2) * rowH + 18.0F * scale;
        MacGlassKit.eyebrow(ctx, "Bundled wallpapers", content.x(), stripY, scale, a);
        int shown = Math.min(8, MacBackdrop.count());
        float gap = 8.0F * scale;
        float tile = (content.w() - gap * (shown - 1)) / shown;
        for (int i = 0; i < shown; i++) {
            var wallpaper = dev.clutch.ui.media.MenuMedia.wallpapers().get(i);
            float tx = content.x() + i * (tile + gap);
            MacCanvas.textureRounded(ctx, wallpaper.thumbnail(), tx, stripY + 14.0F * scale, tile,
                46.0F * scale, 7.0F * scale, MacStyle.alpha(0xFFFFFFFF, a));
        }

        galleryRect = new MacGlassKit.Rect(content.x(), content.bottom() - 40.0F * scale, 176.0F * scale,
            34.0F * scale);
        buttonHover.update();
        buttonHover.to(galleryRect.contains(mouseX, mouseY) ? 1.0F : 0.0F, false);
        MacGlassKit.button(ctx, galleryRect, scale, a, "Wallpaper Gallery", true, buttonHover.value(),
            MacGlyphs.IMAGE);
        MacType.drawRight(ctx, MacType.Role.FOOTNOTE,
            "Wallpapers: NASA \u00B7 Wikimedia Commons  |  Icons drawn in-house", content.right(),
            content.bottom() - 24.0F * scale, scale, MacStyle.alpha(MacStyle.TEXT_40, a));
    }

    @Override
    public boolean mouseClicked(net.minecraft.client.gui.Click click, boolean doubled) {
        if (super.mouseClicked(click, doubled)) {
            MinecraftClient client = MinecraftClient.getInstance();
            if (galleryRect != null && galleryRect.contains(click.x(), click.y())) {
                MacSound.open();
                client.setScreen(new MacGalleryScreen());
                return true;
            }
        }
        return true;
    }

    @Override
    protected int cursorKind(float mouseX, float mouseY) {
        if (galleryRect != null && galleryRect.contains(mouseX, mouseY)) return MacCursor.HAND;
        return MacCursor.ARROW;
    }
}
