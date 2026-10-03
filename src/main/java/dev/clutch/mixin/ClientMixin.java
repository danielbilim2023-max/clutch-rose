package dev.clutch.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import dev.clutch.Client;
import dev.clutch.utils.Aq;
import dev.clutch.event.impl.EventRenderModel;

import dev.clutch.module.impl.player.AutoTool;
@Environment(EnvType.CLIENT)
@Mixin({MinecraftClient.class})
public class ClientMixin {
   @Inject(
      method = {"method_15993"},
      at = {@At("TAIL")}
   )
   private void applyDarkMode(CallbackInfo AutoTool) {
      MinecraftClient client = MinecraftClient.getInstance();
      Aq.enableImmersiveDarkMode(client.getWindow().getHandle());
   }

   @Inject(
      method = {"method_1574"},
      at = {@At("TAIL")}
   )
   private void publishClientTick(CallbackInfo AutoTool) {
      MinecraftClient client = (MinecraftClient)(Object)this;
      if (!client.isPaused()) {
         ClientPlayerEntity player = client.player;
         ClientWorld world = client.world;
         if (player != null && world != null) {
            Client.eventHandler().post(new EventRenderModel());
         }
      }
   }

   @Inject(
      method = {"method_24287"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void getWindowTitle(CallbackInfoReturnable<String> cir) {
      cir.setReturnValue("Minecraft 1.21.11");
   }
}
