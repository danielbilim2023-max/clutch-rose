package dev.clutch.mixin;

import dev.clutch.ui.menu.MenuTheme;
import net.minecraft.text.Style;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(targets = "net.minecraft.client.font.TextRenderer$Drawer")
public abstract class MenuTextDrawerMixin {
    @ModifyVariable(
        method = "accept(ILnet/minecraft/text/Style;I)Z",
        at = @At("HEAD"), argsOnly = true, ordinal = 0
    )
    private Style clutch$menuStringStyle(Style style) {
        return MenuTheme.active() ? MenuTheme.menuFont(style) : style;
    }
}
