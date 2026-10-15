package dev.clutch.mixin;

import dev.clutch.ui.menu.MenuTheme;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(DrawContext.class)
public abstract class MenuDrawContextMixin {
    @ModifyVariable(
        method = "drawCenteredTextWithShadow(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/text/Text;III)V",
        at = @At("HEAD"),
        argsOnly = true
    )
    private Text clutch$centeredMenuTypography(Text text) {
        return MenuTheme.active() ? MenuTheme.menuFont(text) : text;
    }

    @ModifyVariable(
        method = "drawCenteredTextWithShadow(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/text/OrderedText;III)V",
        at = @At("HEAD"),
        argsOnly = true
    )
    private OrderedText clutch$centeredMenuOrderedTypography(OrderedText text) {
        return MenuTheme.active() ? MenuTheme.menuFont(text) : text;
    }

    @ModifyVariable(
        method = "drawText(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/text/Text;IIIZ)V",
        at = @At("HEAD"),
        argsOnly = true
    )
    private Text clutch$menuTypography(Text text) {
        return MenuTheme.active() ? MenuTheme.menuFont(text) : text;
    }

    @ModifyVariable(
        method = "drawText(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/text/OrderedText;IIIZ)V",
        at = @At("HEAD"),
        argsOnly = true,
        require = 1
    )
    private OrderedText clutch$menuOrderedTypography(OrderedText text) {
        return MenuTheme.active() ? MenuTheme.menuFont(text) : text;
    }
}
