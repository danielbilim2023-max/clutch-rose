package dev.clutch.mixin;

import com.mojang.blaze3d.buffers.GpuBuffer;
import dev.clutch.utils.render.FogHelper;
import net.minecraft.client.render.fog.FogRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FogRenderer.class)
public class MixinFogRenderer {
   @Shadow private GpuBuffer emptyBuffer;

   @Inject(method = "<init>", at = @At("RETURN"), require = 0)
   private void clutch$captureNoFogBuffer(CallbackInfo info) {
      FogHelper.emptyFogBuffer = this.emptyBuffer;
   }
}
