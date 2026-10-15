package dev.clutch.mixin;

import dev.clutch.module.impl.render.ShaderSky;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.SkyRendering;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.world.MoonPhase;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Environment(EnvType.CLIENT)
@Mixin(SkyRendering.class)
public abstract class SkyRenderingMixin {
   @Inject(method = "renderCelestialBodies", at = @At("HEAD"), cancellable = true)
   private void clutch$hideSunMoonAndStars(
      MatrixStack matrices, float sunAngle, float moonAngle, float starAngle,
      MoonPhase phase, float rainGradient, float starBrightness, CallbackInfo ci
   ) {
      ShaderSky module = ShaderSky.getInstance();
      if (module != null && module.isEnabled() && module.hideSunMoon.getValue()) {
         ci.cancel();
      }
   }
}
