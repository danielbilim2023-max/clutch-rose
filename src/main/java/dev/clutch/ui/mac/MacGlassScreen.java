package dev.clutch.ui.mac;

import dev.clutch.utils.render.et;
import dev.clutch.utils.render.us;
import dev.clutch.utils.render.vr;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

/**
 * Base class for the custom screens that stand in for Minecraft's own. It draws
 * the animated wallpaper, captures the framebuffer for real frosted glass, adds
 * the macOS window chrome (traffic lights + centred title) and an entrance
 * animation, then hands the interior to {@link #renderContent}.
 *
 * <p>Input plumbing for the traffic lights, Escape handling, scrolling and the
 * software cursor is shared here so subclasses only describe their content.</p>
 */
@Environment(EnvType.CLIENT)
public abstract class MacGlassScreen extends Screen implements MacRenderable {
    /** Wallpaper used behind custom screens; set once by the desktop. */
    private static MacWallpaper.Mode wallpaperMode = MacWallpaper.Mode.MESH;

    protected final MacAnim.Channel entrance = new MacAnim.Channel(0.0F)
        .preset(MacAnim.Preset.SMOOTH).duration(0.30F);

    protected final float[] scaleBox = new float[1];
    protected float winX;
    protected float winY;
    protected float winW;
    protected float winH;
    protected float scale = 1.0F;
    protected float alpha = 1.0F;
    protected float lastMouseX;
    protected float lastMouseY;
    protected float contentTop;

    private final MacAnim.Channel[] lightHover = {
        new MacAnim.Channel(0.0F), new MacAnim.Channel(0.0F), new MacAnim.Channel(0.0F)
    };
    private final MacAnim.Channel pressChannel = new MacAnim.Channel(0.0F);
    private boolean cursorDown;

    protected MacGlassScreen(Text title) {
        super(title);
    }

    public static void setWallpaperMode(MacWallpaper.Mode mode) {
        if (mode != null) wallpaperMode = mode;
    }

    public static MacWallpaper.Mode wallpaperMode() {
        return wallpaperMode;
    }

    // --- Vanilla plumbing ----------------------------------------------------

    @Override
    protected void init() {
        entrance.jump(0.0F);
        entrance.to(1.0F);
    }

    @Override
    public void renderBackground(DrawContext context, int mouseX, int mouseY, float delta) {
        // The wallpaper and glass are drawn from the overlay pass.
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        // Collection pass intentionally empty.
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    // --- Overlay pass --------------------------------------------------------

    @Override
    public void renderFrame(DrawContext ctx, float mouseX, float mouseY, float delta, int width, int height) {
        boolean began = false;
        try {
            us.beginOverlay();
            began = true;
            renderGlass(ctx, mouseX, mouseY, delta, width, height);
        } catch (Throwable error) {
            org.slf4j.LoggerFactory.getLogger("clutch-desktop").error("Glass screen render failed", error);
        } finally {
            if (began) {
                try {
                    us.endOverlay();
                } catch (Throwable error) { MacLog.once("MacGlassScreen", error); }
            }
        }
    }

    private void renderGlass(DrawContext ctx, float mouseX, float mouseY, float delta, int width, int height) {
        lastMouseX = mouseX;
        lastMouseY = mouseY;
        entrance.update();
        float e = MacAnim.clamp(entrance.value());
        float eased = MacAnim.outCubic(e);
        if (eased <= 0.004F) return;

        float s = MacStyle.clamp(Math.min(width / 1180.0F, height / 660.0F), 0.42F, 2.4F);
        this.scale = s;
        this.alpha = eased;

        // 1. Animated wallpaper + real frosted capture.
        MacWallpaper.draw(ctx, wallpaperMode, width, height, 1.0F);
        et.capture(2);
        vr.glassFull(0.0F, 0.0F, width, height, 0.45F, 0.0F, 0.0F, 0.0F, 0.0F, 0,
            0.0F, 0.0F, 0.0F, 0.0F);
        vr.glassFull(-8.0F, -8.0F, 1.0F, 1.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0,
            0.0F, 0.0F, 0.0F, 0.0F);
        MacCanvas.vignette(ctx, width, height, 1.0F);

        // 2. Dim, then the window.
        MacCanvas.fill(ctx, 0.0F, 0.0F, width, height, MacStyle.alpha(0x4D000000, eased));

        float boxW = Math.min(width - 44.0F * s, windowWidth(s));
        float boxH = Math.min(height - 44.0F * s, windowHeight(s));
        this.winW = boxW;
        this.winH = boxH;
        this.winX = (width - boxW) * 0.5F;
        this.winY = (height - boxH) * 0.5F + (1.0F - eased) * 18.0F * s;

        drawChrome(ctx, mouseX, mouseY, width, s, eased);
        this.alpha = eased;
        renderContent(ctx, mouseX, mouseY, delta, eased);

        MacCursor.setKind(cursorKind(mouseX, mouseY));
        MacCursor.draw(ctx, mouseX, mouseY, 1.0F, cursorDown);
    }

    private void drawChrome(DrawContext ctx, float mouseX, float mouseY, float width, float s, float eased) {
        // Outer softened backdrop so the wallpaper doesn't fight the window.
        MacCanvas.glass(ctx, winX - 6.0F * s, winY - 6.0F * s, winW + 12.0F * s, winH + 12.0F * s,
            (MacStyle.RADIUS_PANEL + 6.0F) * s, MacStyle.GLASS_PANEL, eased * 0.35F, false, false);
        MacGlassKit.panel(ctx, new MacGlassKit.Rect(winX, winY, winW, winH), s, eased, true);

        float d = MacStyle.LIGHT_DIAMETER * s;
        float gap = MacStyle.LIGHT_GAP * s;
        float cy = winY + (MacStyle.LIGHT_TOP + MacStyle.LIGHT_DIAMETER * 0.5F) * s;
        float cx = winX + MacStyle.LIGHT_LEFT * s + d * 0.5F;
        int[] colors = {MacStyle.LIGHT_RED, MacStyle.LIGHT_YELLOW, MacStyle.LIGHT_GREEN};
        for (int i = 0; i < 3; i++) {
            float x = cx + i * (d + gap);
            boolean hot = Math.hypot(mouseX - x, mouseY - cy) <= d * 0.72F;
            lightHover[i].update();
            lightHover[i].to(hot ? 1.0F : 0.0F, false);
            MacIcons.trafficLight(ctx, x, cy, d, colors[i], eased * 0.96F);
            if (lightHover[i].value() > 0.05F) {
                MacGlyphs.draw(ctx, i == 0 ? MacGlyphs.CLOSE : i == 1 ? MacGlyphs.MINIMISE : MacGlyphs.MAXIMISE,
                    x, cy, d * 0.62F, MacStyle.alpha(0x77000000, eased * lightHover[i].value()));
            }
        }
        MacType.drawCentered(ctx, MacType.Role.FOOTNOTE, getTitle().getString(), winX + winW * 0.5F,
            winY + (MacStyle.TITLEBAR_HEIGHT * 0.5F - 7.0F) * s, s,
            MacStyle.alpha(MacStyle.TEXT_60, eased));

        MacGlassKit.divider(ctx, winX + 1.0F, winY + MacStyle.TITLEBAR_HEIGHT * s, winW - 2.0F, eased * 0.8F);
    }

    /** Interior drawing hook; the window rect and {@link #contentTop} are set. */
    protected abstract void renderContent(DrawContext ctx, float mouseX, float mouseY, float delta, float alpha);

    /** Window width for the current screen before clamping. */
    protected float windowWidth(float s) {
        return 780.0F * s;
    }

    protected float windowHeight(float s) {
        return 490.0F * s;
    }

    /** Interior rect below the title bar. */
    protected MacGlassKit.Rect contentRect(float pad) {
        float s = scale;
        float top = winY + MacStyle.TITLEBAR_HEIGHT * s + pad * s;
        return new MacGlassKit.Rect(winX + pad * s, top, winW - pad * 2.0F * s,
            Math.max(0.0F, winY + winH - top - pad * s));
    }

    protected int cursorKind(float mouseX, float mouseY) {
        return MacCursor.HAND;
    }

    // --- Input ---------------------------------------------------------------

    private boolean overTrafficLight(float mouseX, float mouseY, int[] outIndex) {
        float d = MacStyle.LIGHT_DIAMETER * scale;
        float gap = MacStyle.LIGHT_GAP * scale;
        float cy = winY + (MacStyle.LIGHT_TOP + MacStyle.LIGHT_DIAMETER * 0.5F) * scale;
        float cx = winX + MacStyle.LIGHT_LEFT * scale + d * 0.5F;
        for (int i = 0; i < 3; i++) {
            float x = cx + i * (d + gap);
            if (Math.hypot(mouseX - x, mouseY - cy) <= d * 0.75F) {
                if (outIndex != null) outIndex[0] = i;
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean mouseClicked(net.minecraft.client.gui.Click click, boolean doubled) {
        cursorDown = true;
        float mx = (float) click.x();
        float my = (float) click.y();
        int[] index = new int[]{-1};
        if (overTrafficLight(mx, my, index)) {
            MacSound.click();
            switch (index[0]) {
                case 0 -> MacSoundBank.notifyTone();
                case 1 -> {
                    MacSound.minimise();
                    MacWindow.minimize();
                }
                default -> {
                    MacSound.maximise();
                    MacWindow.zoom();
                }
            }
            if (index[0] == 0) {
                onTrafficClose();
            }
            return true;
        }
        return super.mouseClicked(click, doubled);
    }

    /** Red traffic light: go back by default. */
    protected void onTrafficClose() {
        close();
    }

    @Override
    public boolean mouseReleased(net.minecraft.client.gui.Click click) {
        cursorDown = false;
        return super.mouseReleased(click);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontal, double vertical) {
        return super.mouseScrolled(mouseX, mouseY, horizontal, vertical);
    }

    @Override
    public boolean keyPressed(net.minecraft.client.input.KeyInput input) {
        if (input.key() == 256) {
            onEscape();
            return true;
        }
        return super.keyPressed(input);
    }

    protected void onEscape() {
        close();
    }

    /** Called when the screen is replaced; restores OS chrome state. */
    @Override
    public void removed() {
        MacCursor.reset();
    }
}
