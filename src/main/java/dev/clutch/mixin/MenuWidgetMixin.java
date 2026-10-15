package dev.clutch.mixin;

import dev.clutch.ui.menu.MenuPreferences;
import dev.clutch.ui.menu.MenuTheme;
import dev.clutch.utils.misc.Tq;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.sound.SoundManager;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClickableWidget.class)
public abstract class MenuWidgetMixin {
    @ModifyVariable(method = "drawTextWithMargin", at = @At("HEAD"), argsOnly = true)
    private Text clutch$menuTypography(Text text) {
        return MenuTheme.active() ? MenuTheme.menuFont(text) : text;
    }

    @Inject(method = "playDownSound", at = @At("HEAD"), cancellable = true)
    private void clutch$menuFeedback(SoundManager soundManager, CallbackInfo ci) {
        if (MenuTheme.active()) {
            MenuTheme.controlFeedback();
            if (MenuPreferences.sounds()) Tq.button();
            ci.cancel();
        }
    }
}
