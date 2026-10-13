package dev.clutch.mixin;

import dev.clutch.ui.menu.MenuTheme;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.ScrollableWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ScrollableWidget.class)
public abstract class MenuScrollbarMixin {
    @Shadow protected abstract int getScrollbarX();
    @Shadow protected abstract int getScrollbarThumbY();
    @Shadow protected abstract int getScrollbarThumbHeight();
    @Shadow protected abstract boolean overflows();

    @Inject(method = "drawScrollbar", at = @At("HEAD"), cancellable = true)
    private void clutch$scrollbar(DrawContext context, int mouseX, int mouseY, CallbackInfo ci) {
        if (!MenuTheme.active()) return;
        if (this.overflows()) {
            ScrollableWidget widget = (ScrollableWidget)(Object)this;
            int x = this.getScrollbarX();
            MenuTheme.roundRect(context, x + 2, widget.getY() + 2, 2, Math.max(0, widget.getHeight() - 4), 1, 0x30263347);
            MenuTheme.roundRect(context, x + 1, this.getScrollbarThumbY(), 4, this.getScrollbarThumbHeight(), 2, 0xA0CBD8ED);
        }
        ci.cancel();
    }
}
