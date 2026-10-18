package dev.clutch.ui.menu;

import dev.clutch.ui.media.MenuMedia;
import dev.clutch.utils.misc.Tq;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Style;
import net.minecraft.text.StyleSpriteSource;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

/** Extraction-safe glass primitives shared by actual Minecraft menu controls. */
public final class MenuTheme {
    public static final int TEXT = 0xFFF4F6FA;
    public static final int SECONDARY = 0xFFB9C0CC;
    public static final int MUTED = 0xFF8993A5;
    public static final StyleSpriteSource.Font FONT = new StyleSpriteSource.Font(Identifier.of("client", "menu"));
    public static final StyleSpriteSource.Font BOLD_FONT = new StyleSpriteSource.Font(Identifier.of("client", "menu_bold"));
    private static final Style MENU_DEFAULT_STYLE = Style.EMPTY.withFont(FONT).withoutShadow();
    private static final Identifier ROUNDED_CORNERS = Identifier.of("client", "textures/gui/round_corners.png");
    private static final int CORNER_TEXEL_SIZE = 64;
    private static final Map<ClickableWidget, MenuMotion> CONTROL_MOTION = new WeakHashMap<>();
    private static final Map<Screen, Long> OPENED = new WeakHashMap<>();
    private static Screen previousScreen;
    private static long previousSound;
    private static long lastControlSound;

    private MenuTheme() {}
    public static boolean isThemed(Screen screen) {
        if (screen == null || screen instanceof HandledScreen<?> || screen instanceof ChatScreen) return false;
        String name = screen.getClass().getName();
        return name.startsWith("net.minecraft.client.gui.screen.")
            || name.startsWith("net.minecraft.client.realms.gui.screen.")
            || name.startsWith("dev.clutch.ui.menu.")
            || name.startsWith("dev.clutch.ui.mac.");
    }
    public static boolean active() { return isThemed(MinecraftClient.getInstance().currentScreen); }
    public static Text text(String text) { return Text.literal(text).styled(style -> style.withFont(FONT).withoutShadow()); }
    public static Text bold(String text) { return Text.literal(text).styled(style -> style.withFont(BOLD_FONT).withoutShadow()); }
    public static Text font(Text text) { return text.copy().styled(style -> style.withFont(FONT).withoutShadow()); }
    public static Text menuFont(Text text) {
        var font = text.getStyle().getFont();
        return font != null && !font.equals(StyleSpriteSource.DEFAULT) ? text : font(text);
    }
    public static OrderedText menuFont(OrderedText text) {
        return visitor -> text.accept((index, style, codePoint) -> visitor.accept(index, menuFont(style), codePoint));
    }
    public static Style menuFont(Style style) {
        if (style == Style.EMPTY) return MENU_DEFAULT_STYLE;
        var font = style.getFont();
        return font != null && !font.equals(StyleSpriteSource.DEFAULT) ? style : style.withFont(FONT).withoutShadow();
    }
    public static void opened(Screen screen) {
        if (isThemed(screen)) OPENED.put(screen, System.nanoTime());
    }
    public static void screenChanged(Screen screen) {
        if (screen == previousScreen) return;
        Screen old = previousScreen;
        previousScreen = screen;
        if (screen != null) opened(screen);
        long now = System.nanoTime();
        // No startup sound; only navigation following an already open menu.
        if (old != null && isThemed(old) && isThemed(screen) && MenuPreferences.sounds()
            && now - previousSound > 100_000_000L && now - lastControlSound > 180_000_000L) {
            previousSound = now;
            Tq.category(0, 1);
        }
    }
    public static void controlFeedback() { lastControlSound = System.nanoTime(); }
    public static float progress(Screen screen) {
        if (MenuPreferences.reducedMotion()) return 1;
        Long start = OPENED.get(screen);
        if (start == null) { opened(screen); return 0; }
        float t = Math.min(1, (System.nanoTime() - start) / 260_000_000F);
        return 1 - (1 - t) * (1 - t) * (1 - t);
    }
    public static void background(DrawContext context, Screen screen, boolean title) {
        int width = context.getScaledWindowWidth();
        int height = context.getScaledWindowHeight();
        MinecraftClient client = MinecraftClient.getInstance();
        boolean world = client.world != null && !(screen instanceof TitleScreen);
        if (!world && (!MenuPreferences.shaderSky() || !MenuSkyRenderer.render(width, height))) {
            MenuMedia.drawCover(context, width, height, 1);
        }
        if (world && MenuPreferences.blur() && client.options.getMenuBackgroundBlurrinessValue() >= 1) context.applyBlur();
        context.fillGradient(0, 0, width, height, title ? 0x12080B14 : 0x3C080B12, title ? 0x4C080B12 : 0x68080B12);
        if (title) {
            context.fillGradient(0, 0, Math.min(width, 420), height, 0x1808101E, 0x5208101E);
        } else {
            int inset = width < 400 ? 10 : 22;
            glass(context, inset, 10, width - inset * 2, height - 20, 15, 0.68F + progress(screen) * 0.32F);
        }
        client.inGameHud.renderDeferredSubtitles();
    }
    public static void glass(DrawContext context, int x, int y, int width, int height, int radius, float alpha) {
        if (width <= 0 || height <= 0 || alpha <= 0) return;
        roundRect(context, x, y + 4, width, height, radius + 1, alpha(0x25000000, alpha));
        roundRect(context, x, y, width, height, radius, alpha(0x5A171D29, alpha));
        roundRect(context, x, y, width, height, radius, alpha(0x52D9E9F8, alpha));
        roundRect(context, x + 1, y + 1, width - 2, height - 2, Math.max(0, radius - 1), alpha(0x8E151B28, alpha));
        roundRect(context, x + 2, y + 2, width - 4, Math.min(3, height - 4), 1, alpha(0x22FFFFFF, alpha));
    }
    public static float hover(ClickableWidget widget) {
        return CONTROL_MOTION.computeIfAbsent(widget, ignored -> new MenuMotion()).towards(widget.active && widget.isSelected());
    }
    public static void button(DrawContext context, ClickableWidget widget, boolean primary) {
        float hover = hover(widget);
        float opacity = widget.getAlpha();
        int x = widget.getX(), y = widget.getY(), width = widget.getWidth(), height = widget.getHeight();
        int edge = widget.active ? blend(0x3ECCD6EA, 0xA5E8EFFC, hover) : 0x20CCD6EA;
        int fill = widget.active ? blend(primary ? 0xAF566D96 : 0x902A3344, primary ? 0xD16C87B6 : 0xC14A5A74, hover) : 0x60202835;
        roundRect(context, x, y, width, height, Math.min(8, height / 2), alpha(edge, opacity));
        roundRect(context, x + 1, y + 1, width - 2, height - 2, Math.min(7, (height - 2) / 2), alpha(fill, opacity));
        if (widget.active && widget.isFocused()) roundRect(context, x + 2, y + 2, width - 4, 1, 0, alpha(0xB0FFFFFF, opacity));
        else if (widget.active) roundRect(context, x + 3, y + 1, width - 6, 1, 0, alpha(0x25FFFFFF, opacity));
    }
    public static void field(DrawContext context, ClickableWidget widget) {
        int edge = widget.isFocused() ? 0xA8C5D8FB : widget.isHovered() ? 0x68CAD6E8 : 0x3CCAD6E8;
        roundRect(context, widget.getX(), widget.getY(), widget.getWidth(), widget.getHeight(), 6, alpha(edge, widget.getAlpha()));
        roundRect(context, widget.getX() + 1, widget.getY() + 1, widget.getWidth() - 2, widget.getHeight() - 2, 5, alpha(0xCF101723, widget.getAlpha()));
    }
    public static void progressBar(DrawContext context, int x, int y, int width, int height, float value) {
        int h = Math.max(4, height);
        roundRect(context, x, y, width, h, h / 2, 0x603B4558);
        int fill = Math.round(width * Math.max(0, Math.min(1, value)));
        if (fill > 0) roundRect(context, x, y, fill, h, h / 2, 0xFFD3E3FF);
    }
    public static void spinner(DrawContext context, int centerX, int centerY, int radius) {
        double time = MenuPreferences.reducedMotion() ? 0 : System.nanoTime() / 180_000_000.0;
        for (int i = 0; i < 10; i++) {
            double a = i * Math.PI / 5;
            int x = centerX + (int)Math.round(Math.cos(a) * radius);
            int y = centerY + (int)Math.round(Math.sin(a) * radius);
            float opacity = (float)(0.25 + 0.75 * (0.5 + 0.5 * Math.cos(a - time)));
            roundRect(context, x - 1, y - 1, 3, 3, 1, alpha(0xFFDCE7F9, opacity));
        }
    }
    /** Rounded geometry uses native GUI states, without immediate GL or per-control textures. */
    public static void roundRect(DrawContext context, int x, int y, int width, int height, int radius, int color) {
        if (width <= 0 || height <= 0 || (color >>> 24) == 0) return;
        int r = Math.max(0, Math.min(radius, Math.min(width, height) / 2));
        if (r == 0) { context.fill(x, y, x + width, y + height, color); return; }
        context.fill(x + r, y, x + width - r, y + height, color);
        context.fill(x, y + r, x + r, y + height - r, color);
        context.fill(x + width - r, y + r, x + width, y + height - r, color);
        drawCorner(context, x, y, r, 0, 0, color);
        drawCorner(context, x + width - r, y, r, CORNER_TEXEL_SIZE, 0, color);
        drawCorner(context, x, y + height - r, r, 0, CORNER_TEXEL_SIZE, color);
        drawCorner(context, x + width - r, y + height - r, r, CORNER_TEXEL_SIZE, CORNER_TEXEL_SIZE, color);
    }

    private static void drawCorner(DrawContext context, int x, int y, int size, int u, int v, int color) {
        context.drawTexture(RenderPipelines.GUI_TEXTURED, ROUNDED_CORNERS, x, y, u, v,
            size, size, CORNER_TEXEL_SIZE, CORNER_TEXEL_SIZE, CORNER_TEXEL_SIZE * 2, CORNER_TEXEL_SIZE * 2, color);
    }
    public static int alpha(int color, float multiplier) {
        return (Math.round((color >>> 24) * Math.max(0, Math.min(1, multiplier))) << 24) | (color & 0xFFFFFF);
    }
    public static int blend(int first, int second, float amount) {
        float t = Math.max(0, Math.min(1, amount));
        int result = 0;
        for (int shift = 0; shift <= 24; shift += 8) result |= Math.round(((first >>> shift) & 255) + (((second >>> shift) & 255) - ((first >>> shift) & 255)) * t) << shift;
        return result;
    }
}
