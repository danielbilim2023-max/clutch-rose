package dev.clutch.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import dev.clutch.ui.menu.MenuTheme;

@Environment(EnvType.CLIENT)
@Mixin({Screen.class})
public abstract class ScreenMixin {
   // Styling never transforms controls independently of their mouse hitboxes.
   @Inject(method = "renderBackground", at = @At("HEAD"), cancellable = true)
   private void clutch$menuBackground(DrawContext context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
      Screen screen = (Screen)(Object)this;
      if (MenuTheme.isThemed(screen)) {
         MenuTheme.background(context, screen, false);
         ci.cancel();
      }
   }

   @Inject(method = "init(II)V", at = @At("RETURN"))
   private void clutch$screenOpened(int width, int height, CallbackInfo ci) {
      MenuTheme.opened((Screen)(Object)this);
   }
}
