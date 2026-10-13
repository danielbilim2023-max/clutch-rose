package dev.clutch.mixin;

import dev.clutch.ui.menu.MenuTheme;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.cursor.StandardCursors;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.SliderWidget;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SliderWidget.class)
public abstract class MenuSliderMixin extends ClickableWidget {
    @Shadow protected double value;
    @Shadow private boolean dragging;
    protected MenuSliderMixin(int x, int y, int width, int height, Text message) { super(x, y, width, height, message); }

    @Inject(method = "renderWidget", at = @At("HEAD"), cancellable = true)
    private void clutch$glassSlider(DrawContext context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        if (!MenuTheme.active()) return;
        MenuTheme.button(context, this, false);
        int trackY = this.getBottom() - 4;
        int fillWidth = (int)Math.round((this.getWidth() - 8) * Math.max(0, Math.min(1, this.value)));
        MenuTheme.roundRect(context, this.getX() + 4, trackY, this.getWidth() - 8, 2, 1, MenuTheme.alpha(0x50324057, this.alpha));
        MenuTheme.roundRect(context, this.getX() + 4, trackY, fillWidth, 2, 1, MenuTheme.alpha(this.active ? 0xFFD2E2FF : 0x60677A97, this.alpha));
        // Exact native slider coordinate: its 8-pixel handle covers value*(width-8).
        int handleX = this.getX() + (int)(this.value * (this.getWidth() - 8));
        MenuTheme.roundRect(context, handleX + 2, this.getY() + 3, 4, Math.max(1, this.getHeight() - 6), 2,
            MenuTheme.alpha(this.active ? 0x8ADBE8FF : 0x403C485D, this.alpha));
        this.drawTextWithMargin(context.getHoverListener(this, DrawContext.HoverType.NONE), this.getMessage(), 9);
        if (this.isHovered() && this.active) context.setCursor(this.dragging ? StandardCursors.RESIZE_EW : StandardCursors.POINTING_HAND);
        ci.cancel();
    }
}
