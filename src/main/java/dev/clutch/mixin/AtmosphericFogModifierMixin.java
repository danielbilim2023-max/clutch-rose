package dev.clutch.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.fog.AtmosphericFogModifier;
import net.minecraft.client.render.fog.FogData;
import net.minecraft.client.world.ClientWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import dev.clutch.module.impl.render.WorldTweaks;

import dev.clutch.module.impl.player.AutoTool;
@Environment(EnvType.CLIENT)
@Mixin({AtmosphericFogModifier.class})
public class AtmosphericFogModifierMixin {
   @Inject(
      method = {"method_71654"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void onGetFogColor(ClientWorld world, Camera camera, int viewDistance, float tickProgress, CallbackInfoReturnable<Integer> cir) {
      WorldTweaks worldTweaks = WorldTweaks.get();
      if (worldTweaks != null && worldTweaks.isEnabled() && worldTweaks.fogs.getValue()) {
         cir.setReturnValue(worldTweaks.getColor());
      }
   }

   @Inject(
      method = {"method_42591"},
      at = {@At("RETURN")}
   )
   private void onApplyStartEnd(FogData fogData, Camera camera, ClientWorld world, float viewDistance, RenderTickCounter tickCounter, CallbackInfo AutoTool) {
      WorldTweaks worldTweaks = WorldTweaks.get();
      if (worldTweaks != null && worldTweaks.isEnabled() && worldTweaks.fogs.getValue()) {
         float end = worldTweaks.fog.getValue();
         fogData.environmentalStart = Math.min(2.0F, end * 0.25F);
         fogData.environmentalEnd = end;
         fogData.skyEnd = end;
         fogData.cloudEnd = end;
      }
   }
}
