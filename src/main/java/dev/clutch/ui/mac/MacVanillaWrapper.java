package dev.clutch.ui.mac;

import dev.clutch.utils.render.et;
import dev.clutch.utils.render.us;
import dev.clutch.utils.render.vr;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Drawable;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;

/**
 * Reskins a vanilla screen inside the macOS glass window <em>without</em>
 * re-scaling it. Vanilla widgets clip and lay out in GUI space, so the only
 * correct approach is to render them at their native coordinates and draw our
 * chrome at the matching scale (desktop space = GUI space &times; k). Input is
 * forwarded unchanged.
 *
 * <p>Screens whose content lives in their own {@code render} (containers, the
 * disconnect screen, chat) are asked to draw themselves, which also renders
 * their container backgrounds correctly.</p>
 */
@Environment(EnvType.CLIENT)
public class MacVanillaWrapper extends MacGlassScreen {
    private final Screen original;
    private final List<Element> forwarded = new ArrayList<>();
    private boolean fullRender;
    private float k = 1.0F;
    private float guiW;
    private float guiH;
    private float panelX;
    private float panelY;
    private float panelW;
    private float panelH;
    private float titleScale = 1.0F;
    private final MacAnim.Channel[] lightHover = {
        new MacAnim.Channel(0.0F), new MacAnim.Channel(0.0F), new MacAnim.Channel(0.0F)
    };
    private boolean cursorDown;

    public MacVanillaWrapper(Screen original) {
        super(original.getTitle());
        this.original = original;
    }

    public Screen original() {
        return original;
    }

    /** When true the original draws itself (container slots, chat history...). */
    public MacVanillaWrapper fullRender(boolean value) {
        this.fullRender = value;
        return this;
    }

    @Override
    protected void init() {
        super.init();
        forwarded.clear();
        // Guarantee the vanilla screen's widgets exist even if its own init was
        // skipped or interrupted.
        try {
            if (original.children().isEmpty() && original.width > 0 && original.height > 0) {
                original.init(original.width, original.height);
            }
        } catch (Throwable error) { MacLog.once("MacVanillaWrapper", error); }
        for (Element element : original.children()) {
            forwarded.add(element);
        }
    }

    @Override
    public void renderFrame(DrawContext ctx, float mouseX, float mouseY, float delta, int width, int height) {
        boolean began = false;
        try {
            us.beginOverlay();
            began = true;
            renderShell(ctx, mouseX, mouseY, delta, width, height);
        } catch (Throwable error) {
            org.slf4j.LoggerFactory.getLogger("clutch-desktop").error("Glass screen render failed", error);
        } finally {
            if (began) {
                try {
                    us.endOverlay();
                } catch (Throwable error) { MacLog.once("MacVanillaWrapper", error); }
            }
        }
    }

    private void renderShell(DrawContext ctx, float mouseX, float mouseY, float delta, int width, int height) {
        entrance.update();
        float e = MacAnim.clamp(entrance.value());
        float eased = MacAnim.outCubic(e);
        if (eased <= 0.004F) return;

        this.k = MacDesktop.spaceScale();
        this.guiW = original.width;
        this.guiH = original.height;
        this.scale = MacStyle.clamp(Math.min(width / 1180.0F, height / 660.0F), 0.42F, 2.4F);
        this.titleScale = Math.max(0.75F, k);

        // Animated wallpaper + real frosted capture, exactly like our own screens.
        MacWallpaper.draw(ctx, wallpaperMode(), width, height, 1.0F);
        et.capture(2);
        vr.glassFull(0.0F, 0.0F, width, height, 0.45F, 0.0F, 0.0F, 0.0F, 0.0F, 0,
            0.0F, 0.0F, 0.0F, 0.0F);
        vr.glassFull(-8.0F, -8.0F, 1.0F, 1.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0,
            0.0F, 0.0F, 0.0F, 0.0F);
        MacCanvas.vignette(ctx, width, height, 1.0F);
        MacCanvas.fill(ctx, 0.0F, 0.0F, width, height, MacStyle.alpha(0x4D000000, eased));

        // Chrome in GREETING space: desktop = GUI * k, so the frame matches the
        // vanilla layout exactly and every vanilla scissor stays correct.
        float margin = 10.0F * k;
        float titleH = MacStyle.TITLEBAR_HEIGHT * k;
        this.panelX = margin;
        this.panelY = margin;
        this.panelW = Math.max(80.0F, guiW * k - margin * 2.0F);
        this.panelH = Math.max(60.0F, guiH * k - margin * 2.0F);

        MacCanvas.glass(ctx, panelX, panelY, panelW, panelH, MacStyle.RADIUS_PANEL * k,
            MacStyle.GLASS_PANEL, eased * 0.92F, false, true);
        drawChrome(ctx, mouseX, mouseY, eased, titleH, margin);

        // Native-space content.
        MacGlassKit.Rect inner = new MacGlassKit.Rect(panelX + 1.0F, panelY + titleH,
            panelW - 2.0F, panelH - titleH - 1.0F);
        ctx.enableScissor(Math.round(inner.x()), Math.round(inner.y()),
            Math.round(inner.right()), Math.round(inner.bottom()));
        try {
            int localX = Math.round(mouseX / Math.max(0.01F, k));
            int localY = Math.round(mouseY / Math.max(0.01F, k));
            if (fullRender) {
                original.render(ctx, localX, localY, delta);
            } else {
                for (Element element : forwarded) {
                    if (element instanceof Drawable drawable) {
                        drawable.render(ctx, localX, localY, delta);
                    }
                }
            }
        } finally {
            ctx.disableScissor();
        }

        MacCursor.setKind(cursorKind(mouseX, mouseY));
        MacCursor.draw(ctx, mouseX, mouseY, 1.0F, cursorDown);
    }

    private void drawChrome(DrawContext ctx, float mouseX, float mouseY, float eased, float titleH, float margin) {
        float d = MacStyle.LIGHT_DIAMETER * k;
        float gap = MacStyle.LIGHT_GAP * k;
        float cy = panelY + (MacStyle.LIGHT_TOP * k + d * 0.5F);
        float cx = panelX + MacStyle.LIGHT_LEFT * k + d * 0.5F;
        int[] colors = {MacStyle.LIGHT_RED, MacStyle.LIGHT_YELLOW, MacStyle.LIGHT_GREEN};
        for (int i = 0; i < 3; i++) {
            float x = cx + i * (d + gap);
            boolean hot = Math.hypot(mouseX - x, mouseY - cy) <= d * 0.8F;
            lightHover[i].update();
            lightHover[i].to(hot ? 1.0F : 0.0F, false);
            MacIcons.trafficLight(ctx, x, cy, d, colors[i], eased * 0.96F);
            if (lightHover[i].value() > 0.05F) {
                MacGlyphs.draw(ctx, i == 0 ? MacGlyphs.CLOSE : i == 1 ? MacGlyphs.MINIMISE : MacGlyphs.MAXIMISE,
                    x, cy, d * 0.62F, MacStyle.alpha(0x77000000, eased * lightHover[i].value()));
            }
        }
        MacType.drawCentered(ctx, MacType.Role.FOOTNOTE, original.getTitle().getString(),
            panelX + panelW * 0.5F, panelY + (titleH * 0.5F - 7.0F * k), Math.max(0.7F, k * 0.9F),
            MacStyle.alpha(MacStyle.TEXT_60, eased));
        MacGlassKit.divider(ctx, panelX + 1.0F, panelY + titleH, panelW - 2.0F, eased * 0.8F);
    }

    private float guiMouseX(double desktopX) {
        return (float) (desktopX / Math.max(0.01F, k));
    }

    private float guiMouseY(double desktopY) {
        return (float) (desktopY / Math.max(0.01F, k));
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        cursorDown = true;
        float gx = guiMouseX(click.x());
        float gy = guiMouseY(click.y());
        int[] index = new int[]{-1};
        if (overLight(gx, gy, index)) {
            MacSound.click();
            if (index[0] == 0) close();
            else if (index[0] == 1) {
                MacSound.minimise();
                MacWindow.minimize();
            } else {
                MacSound.maximise();
                MacWindow.zoom();
            }
            return true;
        }
        if (gy > panelY / Math.max(0.01F, k) - 10.0F) {
            return original.mouseClicked(new Click(gx, gy, click.buttonInfo()), doubled);
        }
        return true;
    }

    private boolean overLight(float guiX, float guiY, int[] outIndex) {
        float d = MacStyle.LIGHT_DIAMETER;
        float gap = MacStyle.LIGHT_GAP;
        float cy = (MacStyle.LIGHT_TOP + d * 0.5F) + 10.0F;
        float cx = 10.0F + MacStyle.LIGHT_LEFT + d * 0.5F;
        for (int i = 0; i < 3; i++) {
            float x = cx + i * (d + gap);
            if (Math.hypot(guiX - x, guiY - cy) <= d * 0.85F) {
                if (outIndex != null) outIndex[0] = i;
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean mouseReleased(Click click) {
        cursorDown = false;
        return original.mouseReleased(new Click(guiMouseX(click.x()), guiMouseY(click.y()), click.buttonInfo()));
    }

    @Override
    public boolean mouseDragged(Click click, double offsetX, double offsetY) {
        return original.mouseDragged(new Click(guiMouseX(click.x()), guiMouseY(click.y()), click.buttonInfo()),
            offsetX / Math.max(0.01F, k), offsetY / Math.max(0.01F, k));
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontal, double vertical) {
        if (original.mouseScrolled(guiMouseX(mouseX), guiMouseY(mouseY), horizontal, vertical)) {
            MacSound.scroll();
            return true;
        }
        return super.mouseScrolled(mouseX, mouseY, horizontal, vertical);
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        if (super.keyPressed(input)) return true;
        return original.keyPressed(input);
    }

    @Override
    public boolean charTyped(CharInput input) {
        if (!input.isValidChar()) return false;
        MacSound.type();
        return original.charTyped(input) || super.charTyped(input);
    }

    @Override
    public void mouseMoved(double mouseX, double mouseY) {
        original.mouseMoved(guiMouseX(mouseX), guiMouseY(mouseY));
    }

    @Override
    protected void renderContent(DrawContext ctx, float mouseX, float mouseY, float delta, float alpha) {
        // The shell renders the vanilla content itself.
    }

    @Override
    protected int cursorKind(float mouseX, float mouseY) {
        return MacCursor.HAND;
    }
}
