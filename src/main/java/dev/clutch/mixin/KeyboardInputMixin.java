package dev.clutch.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.input.Input;
import net.minecraft.client.input.KeyboardInput;
import net.minecraft.client.option.GameOptions;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Vec2f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import dev.clutch.event.impl.EventKey;
import dev.clutch.event.impl.EventPlayerLook;

import dev.clutch.module.impl.player.AutoTool;
@Environment(EnvType.CLIENT)
@Mixin({KeyboardInput.class})
public abstract class KeyboardInputMixin extends Input {
   @Shadow
   @Final
   private GameOptions settings;

   @ModifyExpressionValue(
      method = {"method_3129"},
      at = {@At(
         value = "NEW",
         target = "(ZZZZZZZ)Lnet/minecraft/class_10185;"
      )}
   )
   private PlayerInput tickHook(PlayerInput original) {
      EventKey event = new EventKey(original);
      event.hook();
      return original;
   }

   @Unique
   private float abobaGetMovementMultiplier(boolean positive, boolean negative) {
      if (positive == negative) {
         return 0.0F;
      } else {
         return positive ? 1.0F : -1.0F;
      }
   }

   @Inject(
      method = {"method_3129"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/class_743;field_54155:Lnet/minecraft/class_10185;",
         ordinal = 0,
         shift = Shift.AFTER
      )},
      cancellable = true
   )
   public void injectInputEvent(CallbackInfo AutoTool) {
      EventPlayerLook event = new EventPlayerLook(
         this.playerInput,
         this.abobaGetMovementMultiplier(this.playerInput.forward(), this.playerInput.backward()),
         this.abobaGetMovementMultiplier(this.playerInput.left(), this.playerInput.right())
      );
      event.hook();
      if (!event.isCancelled()) {
         float forward = event.getForward();
         float strafe = event.getStrafe();
         this.movementVector = new Vec2f(strafe, forward).normalize();
         this.playerInput = new PlayerInput(
            forward > 0.0F,
            forward < 0.0F,
            strafe > 0.0F,
            strafe < 0.0F,
            this.settings.jumpKey.isPressed() || event.isJump(),
            this.settings.sneakKey.isPressed(),
            this.settings.sprintKey.isPressed()
         );
         AutoTool.cancel();
      }
   }
}
