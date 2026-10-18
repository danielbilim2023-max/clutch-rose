package dev.clutch.ui.mac;

import dev.clutch.Client;
import dev.clutch.module.Module;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;

/**
 * Diagnostics dashboard: live frame-rate history, heap usage, module census and
 * the interface's own instrumentation (screens reskinned, wallpapers, tones).
 * Every number is read from the running client; the charts come from
 * {@link MacChart}.
 */
@Environment(EnvType.CLIENT)
public final class MacDiagnosticsScreen extends MacGlassScreen {
    private final MacChart.Buffer fps = new MacChart.Buffer(90);
    private final MacChart.Buffer frameTime = new MacChart.Buffer(90);
    private float sampleTimer;
    private long lastFrameNanos;
    private final MacAnim.Channel refreshHover = new MacAnim.Channel(0.0F).preset(MacAnim.Preset.SNAPPY);
    private MacGlassKit.Rect refreshRect;

    public MacDiagnosticsScreen() {
        super(Text.literal("Diagnostics"));
        setWallpaperMode(MacWallpaper.Mode.DEEP_SEA);
    }

    @Override
    protected float windowWidth(float s) {
        return 780.0F * s;
    }

    @Override
    protected float windowHeight(float s) {
        return 500.0F * s;
    }

    @Override
    protected void renderContent(DrawContext ctx, float mouseX, float mouseY, float delta, float a) {
        long now = System.nanoTime();
        float dt = lastFrameNanos == 0L ? 0.0F : (now - lastFrameNanos) / 1_000_000_000.0F;
        lastFrameNanos = now;
        sampleTimer += dt;
        if (sampleTimer >= 0.2F) {
            sampleTimer = 0.0F;
            MinecraftClient client = MinecraftClient.getInstance();
            fps.push(client.getCurrentFps());
            frameTime.push(dt * 1000.0F);
        }

        MacGlassKit.Rect content = contentRect(18.0F);
        Runtime runtime = Runtime.getRuntime();
        float usedMb = (runtime.totalMemory() - runtime.freeMemory()) / 1_048_576.0F;
        float maxMb = runtime.maxMemory() / 1_048_576.0F;
        float heap = maxMb <= 0.0F ? 0.0F : usedMb / maxMb;

        int enabled = 0;
        int total = 0;
        for (Module module : Client.get().moduleManager().values()) {
            if (module.isHidden()) continue;
            total++;
            if (module.isEnabled()) enabled++;
        }

        // Two stat tiles.
        float gap = 12.0F * scale;
        float tileW = (content.w() - gap) * 0.5F;
        float tileH = 96.0F * scale;
        MacGlassKit.Rect frames = new MacGlassKit.Rect(content.x(), content.y(), tileW, tileH);
        MacGlassKit.Rect memory = new MacGlassKit.Rect(content.x() + tileW + gap, content.y(), tileW, tileH);
        MacGlassKit.card(ctx, frames, scale, a, false);
        MacGlassKit.card(ctx, memory, scale, a, false);

        MinecraftClient client = MinecraftClient.getInstance();
        MacType.draw(ctx, MacType.Role.CAPTION, "Frames per second", frames.x() + 14.0F * scale,
            frames.y() + 12.0F * scale, scale, MacStyle.alpha(MacStyle.TEXT_50, a));
        MacType.draw(ctx, MacType.Role.DISPLAY, client.getCurrentFps() + "", frames.x() + 14.0F * scale,
            frames.y() + 28.0F * scale, scale, MacStyle.alpha(MacStyle.TEXT, a));
        float[] fpsData = fps.snapshot();
        if (fpsData.length > 1) {
            MacChart.line(ctx, new MacGlassKit.Rect(frames.x() + 14.0F * scale, frames.bottom() - 34.0F * scale,
                frames.w() - 28.0F * scale, 22.0F * scale), scale, a,
                new MacChart.Series("fps", fpsData, MacStyle.SUCCESS), true);
        } else {
            MacGlassKit.skeleton(ctx, new MacGlassKit.Rect(frames.x() + 14.0F * scale,
                frames.bottom() - 34.0F * scale, frames.w() - 28.0F * scale, 22.0F * scale), a * 0.6F);
        }

        MacType.draw(ctx, MacType.Role.CAPTION, "Heap used", memory.x() + 14.0F * scale,
            memory.y() + 12.0F * scale, scale, MacStyle.alpha(MacStyle.TEXT_50, a));
        MacType.draw(ctx, MacType.Role.DISPLAY, Math.round(usedMb) + " MB", memory.x() + 14.0F * scale,
            memory.y() + 28.0F * scale, scale, MacStyle.alpha(MacStyle.TEXT, a));
        MacGlassKit.progressBar(ctx, new MacGlassKit.Rect(memory.x() + 14.0F * scale, memory.bottom() - 22.0F * scale,
            memory.w() - 28.0F * scale, 6.0F * scale), scale, a, heap,
            heap > 0.85F ? MacStyle.ERROR : MacStyle.ACCENT, false);
        MacType.draw(ctx, MacType.Role.FOOTNOTE, "of " + Math.round(maxMb) + " MB", memory.x() + 14.0F * scale,
            memory.bottom() - 40.0F * scale, scale, MacStyle.alpha(MacStyle.TEXT_40, a));

        // Frame-time history + module census.
        float rowY = frames.bottom() + gap;
        float chartW = content.w() * 0.58F;
        MacGlassKit.Rect chart = new MacGlassKit.Rect(content.x(), rowY, chartW, 150.0F * scale);
        MacGlassKit.card(ctx, chart, scale, a, false);
        MacType.draw(ctx, MacType.Role.CAPTION, "Frame time (ms)", chart.x() + 14.0F * scale,
            chart.y() + 12.0F * scale, scale, MacStyle.alpha(MacStyle.TEXT_50, a));
        float[] frameData = frameTime.snapshot();
        MacChart.axes(ctx, new MacGlassKit.Rect(chart.x() + 14.0F * scale, chart.y() + 32.0F * scale,
            chart.w() - 28.0F * scale, chart.h() - 60.0F * scale), scale, a * 0.6F, 4);
        if (frameData.length > 1) {
            MacChart.line(ctx, new MacGlassKit.Rect(chart.x() + 14.0F * scale, chart.y() + 32.0F * scale,
                chart.w() - 28.0F * scale, chart.h() - 60.0F * scale), scale, a,
                new MacChart.Series("ms", frameData, MacStyle.WARNING), false);
            MacChart.legend(ctx, chart.x() + 14.0F * scale, chart.bottom() - 22.0F * scale, scale, a,
                MacChart.of(new MacChart.Series("frame", frameData, MacStyle.WARNING)));
        } else {
            MacGlassKit.skeleton(ctx, new MacGlassKit.Rect(chart.x() + 14.0F * scale, chart.y() + 42.0F * scale,
                chart.w() - 28.0F * scale, 60.0F * scale), a * 0.5F);
        }

        float sideX = chart.right() + gap;
        float sideW = content.right() - sideX;
        MacGlassKit.Rect census = new MacGlassKit.Rect(sideX, rowY, sideW, 150.0F * scale);
        MacGlassKit.card(ctx, census, scale, a, false);
        MacType.draw(ctx, MacType.Role.CAPTION, "Modules", census.x() + 14.0F * scale,
            census.y() + 12.0F * scale, scale, MacStyle.alpha(MacStyle.TEXT_50, a));
        MacGlassKit.gauge(ctx, census.cx(), census.y() + 76.0F * scale, 42.0F * scale, scale, a,
            total == 0 ? 0.0F : enabled / (float) total, MacStyle.ACCENT, enabled + "");
        MacType.drawCentered(ctx, MacType.Role.FOOTNOTE, "of " + total + " enabled", census.cx(),
            census.bottom() - 30.0F * scale, scale, MacStyle.alpha(MacStyle.TEXT_40, a));

        // Instrumentation strip.
        float infoY = census.bottom() + 16.0F * scale;
        MacGlassKit.divider(ctx, content.x(), infoY - 8.0F * scale, content.w(), a * 0.8F);
        List<String> facts = List.of(
            "Screens reskinned: " + MacScreens.replacedCount(),
            "Wallpapers: " + MacBackdrop.count() + " photos, " + MacWallpaper.MODES.length + " procedural",
            "Icons: " + MacGlyphs.COUNT,
            "Tones: " + MacSoundBank.ALL.length,
            "Current wallpaper: " + MacBackdrop.currentTitle()
        );
        float factX = content.x();
        float factW = content.w() / facts.size();
        for (int i = 0; i < facts.size(); i++) {
            MacType.draw(ctx, MacType.Role.FOOTNOTE,
                MacType.elide(MacType.Role.FOOTNOTE, facts.get(i), factW - 12.0F * scale, scale),
                factX, infoY + 6.0F * scale, scale, MacStyle.alpha(MacStyle.TEXT_50, a));
            factX += factW;
        }

        refreshRect = new MacGlassKit.Rect(content.right() - 132.0F * scale,
            content.bottom() - 34.0F * scale, 132.0F * scale, 30.0F * scale);
        refreshHover.update();
        refreshHover.to(refreshRect.contains(mouseX, mouseY) ? 1.0F : 0.0F, false);
        MacGlassKit.button(ctx, refreshRect, scale, a, "Reset Charts", false, refreshHover.value(),
            MacGlyphs.REFRESH);
    }

    @Override
    public boolean mouseClicked(net.minecraft.client.gui.Click click, boolean doubled) {
        if (super.mouseClicked(click, doubled)) {
            if (refreshRect != null && refreshRect.contains(click.x(), click.y())) {
                for (int i = 0; i < 90; i++) {
                    fps.push(0.0F);
                    frameTime.push(0.0F);
                }
                MacSound.check();
                return true;
            }
        }
        return true;
    }

    @Override
    protected int cursorKind(float mouseX, float mouseY) {
        if (refreshRect != null && refreshRect.contains(mouseX, mouseY)) return MacCursor.HAND;
        return MacCursor.ARROW;
    }
}
