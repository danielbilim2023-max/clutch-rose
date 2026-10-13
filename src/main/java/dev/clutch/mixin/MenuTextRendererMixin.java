package dev.clutch.mixin;

import dev.clutch.ui.menu.MenuTheme;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(TextRenderer.class)
public abstract class MenuTextRendererMixin {
    @ModifyVariable(
        method = "draw(Lnet/minecraft/text/Text;FFIZLorg/joml/Matrix4f;Lnet/minecraft/client/render/VertexConsumerProvider;Lnet/minecraft/client/font/TextRenderer$TextLayerType;II)V",
        at = @At("HEAD"), argsOnly = true
    )
    private Text clutch$menuText(Text text) {
        return MenuTheme.active() ? MenuTheme.menuFont(text) : text;
    }

    @ModifyVariable(
        method = "draw(Lnet/minecraft/text/OrderedText;FFIZLorg/joml/Matrix4f;Lnet/minecraft/client/render/VertexConsumerProvider;Lnet/minecraft/client/font/TextRenderer$TextLayerType;II)V",
        at = @At("HEAD"), argsOnly = true
    )
    private OrderedText clutch$menuOrderedText(OrderedText text) {
        return MenuTheme.active() ? MenuTheme.menuFont(text) : text;
    }

    @ModifyVariable(
        method = "drawWithOutline(Lnet/minecraft/text/OrderedText;FFIILorg/joml/Matrix4f;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
        at = @At("HEAD"), argsOnly = true
    )
    private OrderedText clutch$menuOutlinedText(OrderedText text) {
        return MenuTheme.active() ? MenuTheme.menuFont(text) : text;
    }
}
