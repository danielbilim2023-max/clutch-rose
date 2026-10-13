package dev.clutch.mixin;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import dev.clutch.ui.menu.MenuTheme;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/** Replace only the frame. Native text/cursor/selection/IME geometry is untouched. */
@Mixin(TextFieldWidget.class)
public abstract class MenuTextFieldMixin {
    @Redirect(method = "renderWidget", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/gui/DrawContext;drawGuiTexture(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/util/Identifier;IIII)V"))
    private void clutch$glassField(DrawContext context, RenderPipeline pipeline, Identifier texture, int x, int y, int width, int height) {
        if (MenuTheme.active()) MenuTheme.field(context, (TextFieldWidget)(Object)this);
        else context.drawGuiTexture(pipeline, texture, x, y, width, height);
    }
}
