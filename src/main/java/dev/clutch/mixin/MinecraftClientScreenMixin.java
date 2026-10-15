package dev.clutch.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import dev.clutch.event.impl.EventScreenOpen;
import dev.clutch.ui.menu.MenuTheme;

@Environment(EnvType.CLIENT)
@Mixin({MinecraftClient.class})
public class MinecraftClientScreenMixin {
   @Inject(
      method = {"method_1507"},
      at = {@At("HEAD")}
   )
   private void onSetScreen(Screen screen, CallbackInfo ci) {
      EventScreenOpen event = new EventScreenOpen(screen);
      event.hook();
   }

   @Inject(method = "setScreen", at = @At("RETURN"))
   private void clutch$menuNavigation(Screen screen, CallbackInfo ci) {
      MenuTheme.screenChanged(screen);
   }
}
