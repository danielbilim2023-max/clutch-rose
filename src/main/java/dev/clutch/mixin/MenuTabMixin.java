package dev.clutch.mixin;

import dev.clutch.ui.menu.MenuTheme;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.TabButtonWidget;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TabButtonWidget.class)
public abstract class MenuTabMixin extends ClickableWidget {
    @Shadow public abstract boolean isCurrentTab();
    protected MenuTabMixin(int x, int y, int width, int height, Text message) { super(x, y, width, height, message); }

    @Inject(method = "renderWidget", at = @At("HEAD"), cancellable = true)
    private void clutch$tab(DrawContext context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        if (!MenuTheme.active()) return;
        MenuTheme.button(context, this, this.isCurrentTab());
        this.drawTextWithMargin(context.getHoverListener(this, DrawContext.HoverType.NONE), this.getMessage(), 5);
        if (this.isCurrentTab()) MenuTheme.roundRect(context, this.getX() + 12, this.getBottom() - 3,
            Math.max(0, this.width - 24), 2, 1, MenuTheme.alpha(0xFFD8E8FF, this.alpha));
        this.setCursor(context);
        ci.cancel();
    }
}
