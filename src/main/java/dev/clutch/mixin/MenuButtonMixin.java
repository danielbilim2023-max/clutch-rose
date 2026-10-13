package dev.clutch.mixin;

import dev.clutch.ui.menu.MenuTheme;
import dev.clutch.ui.menu.TitleMenu;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.CheckboxWidget;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.PressableWidget;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PressableWidget.class)
public abstract class MenuButtonMixin extends ClickableWidget {
    protected MenuButtonMixin(int x, int y, int width, int height, Text message) { super(x, y, width, height, message); }

    @Inject(method = "drawButton", at = @At("HEAD"), cancellable = true)
    private void clutch$glassButton(DrawContext context, CallbackInfo ci) {
        if (MenuTheme.active() && !((Object)this instanceof CheckboxWidget)) {
            MenuTheme.button(context, this, false);
            ci.cancel();
        }
    }

    @Inject(method = "renderWidget", at = @At("HEAD"), cancellable = true)
    private void clutch$titleControl(DrawContext context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        if ((Object)this instanceof ButtonWidget && TitleMenu.renderControl(context, this)) {
            this.setCursor(context);
            ci.cancel();
        }
    }
}
