package dev.clutch.ui.menu;

import dev.clutch.Client;
import dev.clutch.manager.DiscordManager;
import dev.clutch.ui.icon.GuiIcons;
import dev.clutch.ui.icon.GuiIcons.Icon;
import dev.clutch.ui.icon.GuiIcons.Motion;
import dev.clutch.ui.media.MenuMedia;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.PressableTextWidget;
import net.minecraft.text.Text;
import net.minecraft.text.TranslatableTextContent;

/** Title visual layout. Every play/navigation action remains Minecraft's original callback. */
public final class TitleMenu {
    private static final Map<ClickableWidget, Control> CONTROLS = new WeakHashMap<>();
    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("HH:mm");
    private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("EEEE, MMMM d");
    private static long nextClockUpdate;
    private static String clock = "";
    private static String date = "";
    private static String greeting = "";

    private record Control(Icon icon, boolean iconOnly, boolean primary, Motion motion) {}
    public record Layout(int x, int y, int width, int height, int header, int buttonHeight, int gap) {}
    private TitleMenu() {}

    public static String key(Text text) {
        return text.getContent() instanceof TranslatableTextContent translated ? translated.getKey() : "";
    }

    public static Layout layout(int screenWidth, int screenHeight, int mainRows) {
        int buttonHeight = screenHeight < 300 ? 24 : 31;
        int gap = screenHeight < 300 ? 5 : 7;
        int header = screenHeight < 300 ? 54 : 76;
        int height = header + mainRows * (buttonHeight + gap) + 64;
        int width = Math.min(268, screenWidth - 32);
        int x = screenWidth >= 700 ? Math.max(24, screenWidth / 9) : (screenWidth - width) / 2;
        int y = Math.max(10, (screenHeight - height) / 2);
        return new Layout(x, y, width, height, header, buttonHeight, gap);
    }

    public static void register(ClickableWidget widget, Icon icon, boolean iconOnly, boolean primary) {
        CONTROLS.put(widget, new Control(icon, iconOnly, primary, new Motion()));
    }

    public static boolean renderControl(DrawContext context, ClickableWidget widget) {
        if (!(MinecraftClient.getInstance().currentScreen instanceof TitleScreen)) return false;
        Control control = CONTROLS.get(widget);
        if (control == null) return false;
        if (widget instanceof PressableTextWidget) {
            boolean focused = widget.isSelected();
            Text credit = widget.getMessage().copy().styled(style -> style.withFont(MenuTheme.FONT)
                .withColor(focused ? MenuTheme.TEXT : MenuTheme.MUTED).withUnderline(focused));
            int textY = widget.getY() + (widget.getHeight() - 9) / 2;
            context.drawText(MinecraftClient.getInstance().textRenderer, credit, widget.getX(), textY,
                focused ? MenuTheme.TEXT : MenuTheme.MUTED, false);
            return true;
        }
        MenuTheme.button(context, widget, control.primary());
        int size = Math.min(19, widget.getHeight() - 8);
        int iconX = control.iconOnly() ? widget.getX() + (widget.getWidth() - size) / 2 : widget.getX() + 13;
        int color = MenuTheme.alpha(widget.active ? MenuTheme.TEXT : 0xFF778397, widget.getAlpha());
        GuiIcons.draw(context, control.icon(), iconX, widget.getY() + (widget.getHeight() - size) / 2F,
            size, color, control.motion(), widget.active && widget.isSelected(), !MenuPreferences.reducedMotion());
        if (!control.iconOnly()) {
            Text label = MenuTheme.font(widget.getMessage());
            int textX = widget.getX() + 40;
            context.enableScissor(textX, widget.getY(), widget.getRight() - 8, widget.getBottom());
            context.drawText(MinecraftClient.getInstance().textRenderer, label, textX,
                widget.getY() + (widget.getHeight() - 9) / 2, color, false);
            context.disableScissor();
        }
        return true;
    }

    public static void render(DrawContext context, TitleScreen screen, Layout layout) {
        float alpha = 0.72F + 0.28F * MenuTheme.progress(screen);
        MenuTheme.glass(context, layout.x(), layout.y(), layout.width(), layout.height(), 19, alpha);
        MinecraftClient client = MinecraftClient.getInstance();
        int x = layout.x() + 19;
        int y = layout.y() + 16;
        MenuTheme.roundRect(context, x, y, 25, 25, 8, 0x35D9E6FF);
        GuiIcons.drawStill(context, Icon.PLAY, x + 5, y + 5, 15, MenuTheme.TEXT);
        drawScaled(context, MenuTheme.bold("clutch"), x + 35, y + 1, 1.7F, MenuTheme.TEXT);
        context.drawText(client.textRenderer, MenuTheme.text("CLIENT  /  V7"), x + 36, y + 20, MenuTheme.SECONDARY, false);
        if (layout.header() > 60) {
            context.drawText(client.textRenderer, MenuTheme.text("Your next world starts here."), x, y + 41, MenuTheme.SECONDARY, false);
        }

        updateClock();
        if (screen.width >= 700) {
            int cardX = Math.min(screen.width - 235, layout.x() + layout.width() + 36);
            int cardY = Math.max(24, layout.y() + 6);
            MenuTheme.glass(context, cardX, cardY, 210, 106, 17, alpha * 0.85F);
            context.drawText(client.textRenderer, MenuTheme.text(greeting), cardX + 16, cardY + 15, MenuTheme.SECONDARY, false);
            drawScaled(context, MenuTheme.bold(clock), cardX + 14, cardY + 35, 2.9F, MenuTheme.TEXT);
            context.drawText(client.textRenderer, MenuTheme.text(date), cardX + 16, cardY + 81, MenuTheme.SECONDARY, false);
        }
        int footerY = screen.height - 18;
        context.drawText(client.textRenderer, MenuTheme.text("Minecraft 1.21.11  ·  Clutch Client v7"), 14, footerY, MenuTheme.SECONDARY, false);
        if (screen.width >= 600) {
            Text credit = MenuTheme.text(MenuMedia.selected().title() + "  /  " + MenuMedia.selected().credit());
            int creditWidth = client.textRenderer.getWidth(credit);
            context.drawText(client.textRenderer, credit, screen.width - creditWidth - 14, footerY - 30, MenuTheme.MUTED, false);
        }
    }

    private static void updateClock() {
        long now = System.currentTimeMillis();
        if (now < nextClockUpdate) return;
        nextClockUpdate = now + 1000;
        LocalDateTime current = LocalDateTime.now();
        clock = current.format(TIME);
        date = current.format(DATE);
        String name = MinecraftClient.getInstance().getSession().getUsername();
        try {
            DiscordManager discord = Client.get() == null ? null : Client.get().discordManager();
            if (discord != null && discord.getInfo() != null) {
                String username = discord.getInfo().userName();
                if (username != null && !username.isBlank() && !username.equalsIgnoreCase("unknown")) name = username;
            }
        } catch (RuntimeException ignored) {}
        int hour = current.getHour();
        String timeGreeting = hour < 12 ? "Good morning" : hour < 18 ? "Good afternoon" : "Good evening";
        if (name.length() > 18) name = name.substring(0, 17) + "…";
        greeting = timeGreeting + ", " + name;
    }

    public static void drawScaled(DrawContext context, Text text, int x, int y, float scale, int color) {
        context.getMatrices().pushMatrix();
        context.getMatrices().translate(x, y);
        context.getMatrices().scale(scale, scale);
        context.drawText(MinecraftClient.getInstance().textRenderer, text, 0, 0, color, false);
        context.getMatrices().popMatrix();
    }
}
