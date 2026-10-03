package dev.clutch.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import dev.clutch.utils.media.Jr;

@Environment(EnvType.CLIENT)
@Mixin(RenderTickCounter.Dynamic.class)
public class RenderTickCounterDynamicMixin implements Jr {
   @Unique
   private float speed = 1.0F;
   @Shadow
   private float dynamicDeltaTicks;

   @Override
   public float getSpeed() {
      return this.speed;
   }

   @Override
   public void setSpeed(float speed) {
      this.speed = speed;
   }

   @Inject(
      method = {"method_60639"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/class_9779$class_9781;field_51962:J",
         shift = Shift.AFTER
      )}
   )
   private void applySpeedToDelta(long timeMillis, CallbackInfoReturnable<Integer> cir) {
      this.dynamicDeltaTicks = this.dynamicDeltaTicks * this.speed;
   }
}
