package dev.clutch.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Keyboard;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.input.CharInput;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import dev.clutch.utils.helper.Ra;
import dev.clutch.module.impl.render.Emotions;
import dev.clutch.event.impl.EventKeyInput;
import dev.clutch.event.impl.EventPostMotion;
import dev.clutch.screen.SpatialGui;

@Environment(EnvType.CLIENT)
@Mixin({Keyboard.class})
public class KeyboardMixin {
   @Shadow
   @Final
   private MinecraftClient client;

   @Inject(
      method = {"method_1466"},
      at = {@At("HEAD")}
   )
   private void onKey(long window, int action, KeyInput input, CallbackInfo ci) {
      Screen screen = this.client.currentScreen;
      int key = input.key();
      if (SpatialGui.isActive() && screen == null) {
         SpatialGui.handleModuleKey(input, action);
         return;
      }
      if (key != -1 && key != 0) {
         if (key < 0 || key > 7) {
            if (action == 1 && key == 256 && Ra.isOpen()) {
               Ra.requestCancel();
               Ra.close(this.client);
               ci.cancel();
            } else {
               Emotions emotions = Emotions.get();
               if (emotions != null && emotions.isEnabled() && screen == null && key == emotions.wheelBind.getValue()) {
                  if (action == 1) {
                     Ra.open();
                  } else if (action == 0) {
                     Ra.close(this.client);
                  }
               }

               if (action == 1 && screen == null) {
                  EventPostMotion event = new EventPostMotion(key);
                  event.hook();
               }
            }
         }
      }
   }

   @Inject(
      method = {"method_1466"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onKeyInput(long window, int action, net.minecraft.client.input.KeyInput input, CallbackInfo ci) {
      if (SpatialGui.isActive() && this.client.currentScreen == null && SpatialGui.handleKey(input, action)) {
         ci.cancel();
         return;
      }
      EventKeyInput event = new EventKeyInput(input.key(), action);
      event.hook();
      if (event.isCancelled()) {
         ci.cancel();
      }
   }

   @Inject(
      method = {"method_22677"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onCharInput(long window, CharInput input, CallbackInfo ci) {
      if (SpatialGui.isActive() && this.client.currentScreen == null && SpatialGui.handleChar(input)) {
         ci.cancel();
      }
   }
}
