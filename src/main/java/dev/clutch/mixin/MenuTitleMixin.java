package dev.clutch.mixin;

import dev.clutch.ui.icon.GuiIcons.Icon;
import dev.clutch.ui.menu.MenuAppearanceScreen;
import dev.clutch.ui.menu.MenuTheme;
import dev.clutch.ui.menu.TitleMenu;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Drawable;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.TextIconButtonWidget;
import net.minecraft.client.gui.widget.PressableTextWidget;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TitleScreen.class)
public abstract class MenuTitleMixin extends Screen {
    @Unique private TitleMenu.Layout clutch$layout;
    protected MenuTitleMixin(Text title) { super(title); }

    @Inject(method = "init()V", at = @At("TAIL"))
    private void clutch$layoutTitle(CallbackInfo ci) {
        List<ClickableWidget> main = new ArrayList<>();
        List<ClickableWidget> secondary = new ArrayList<>();
        List<ClickableWidget> icons = new ArrayList<>();
        List<ClickableWidget> credits = new ArrayList<>();
        for (Element element : this.children()) {
            if (!(element instanceof ClickableWidget widget)) continue;
            String key = TitleMenu.key(widget.getMessage());
            if (widget instanceof PressableTextWidget && key.equals("title.credits")) credits.add(widget);
            else if (key.equals("menu.options") || key.equals("menu.quit")) secondary.add(widget);
            else if (widget instanceof TextIconButtonWidget) icons.add(widget);
            else if (widget.getWidth() >= 150 && !key.equals("title.credits")) main.add(widget);
        }
        this.clutch$layout = TitleMenu.layout(this.width, this.height, main.size());
        TitleMenu.Layout box = this.clutch$layout;
        int contentX = box.x() + 16, contentWidth = box.width() - 32;
        int y = box.y() + box.header();
        for (int i = 0; i < main.size(); i++) {
            ClickableWidget widget = main.get(i);
            widget.setDimensionsAndPosition(contentWidth, box.buttonHeight(), contentX, y);
            String key = TitleMenu.key(widget.getMessage());
            Icon icon = key.equals("menu.singleplayer") ? Icon.PLAY : key.equals("menu.multiplayer") ? Icon.SERVERS
                : key.equals("menu.online") ? Icon.REALMS : key.contains("reset") ? Icon.REFRESH : Icon.WORLD;
            TitleMenu.register(widget, icon, false, i == 0);
            y += box.buttonHeight() + box.gap();
        }
        int half = (contentWidth - 6) / 2;
        for (int i = 0; i < secondary.size(); i++) {
            ClickableWidget widget = secondary.get(i);
            widget.setDimensionsAndPosition(half, 24, contentX + i * (half + 6), y);
            TitleMenu.register(widget, TitleMenu.key(widget.getMessage()).equals("menu.quit") ? Icon.LOGOUT : Icon.SETTINGS, false, false);
        }
        y += 30;
        int iconWidth = (contentWidth - 12) / 3;
        for (int i = 0; i < icons.size(); i++) {
            ClickableWidget widget = icons.get(i);
            widget.setDimensionsAndPosition(iconWidth, 24, contentX + i * (iconWidth + 6), y);
            widget.setTooltip(Tooltip.of(widget.getMessage()));
            TitleMenu.register(widget, i == 0 ? Icon.LANGUAGE : Icon.ACCESSIBILITY, true, false);
        }
        ButtonWidget appearance = this.addDrawableChild(ButtonWidget.builder(MenuTheme.text("Appearance"),
            button -> this.client.setScreen(new MenuAppearanceScreen((Screen)(Object)this)))
            .dimensions(contentX + 2 * (iconWidth + 6), y, iconWidth, 24)
            .tooltip(Tooltip.of(MenuTheme.text("Wallpapers & interface"))).build());
        TitleMenu.register(appearance, Icon.THEMES, true, false);
        for (ClickableWidget widget : credits) {
            int creditWidth = Math.max(widget.getWidth(), Math.min(260, this.width - 28));
            int x = this.width >= 540 ? this.width - creditWidth - 14 : 14;
            int creditY = this.height >= 240 ? this.height - 34 : this.height - 16;
            widget.setDimensionsAndPosition(creditWidth, 13, x, creditY);
            TitleMenu.register(widget, Icon.INFO, false, false);
        }
    }

    @Inject(method = "renderBackground", at = @At("HEAD"), cancellable = true)
    private void clutch$titleBackground(DrawContext context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        MenuTheme.background(context, (Screen)(Object)this, true);
        ci.cancel();
    }

    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void clutch$renderTitle(DrawContext context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        if (this.clutch$layout == null) return;
        TitleMenu.render(context, (TitleScreen)(Object)this, this.clutch$layout);
        for (Element element : this.children()) {
            if (element instanceof Drawable drawable) drawable.render(context, mouseX, mouseY, delta);
        }
        ci.cancel();
    }
}
