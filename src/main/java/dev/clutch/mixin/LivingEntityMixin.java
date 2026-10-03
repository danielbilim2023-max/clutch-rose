package dev.clutch.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffectUtil;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.registry.entry.RegistryEntry;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import dev.clutch.module.impl.player.NoDelay;
import dev.clutch.utils.IMinecraft;
import dev.clutch.utils.PacketUtil;
import dev.clutch.event.impl.EventFOV;
import dev.clutch.event.impl.EventPreMotion;

import dev.clutch.module.impl.player.AutoTool;
@Environment(EnvType.CLIENT)
@Mixin({LivingEntity.class})
public abstract class LivingEntityMixin implements IMinecraft {
   @Shadow
   public abstract boolean hasStatusEffect(RegistryEntry<StatusEffect> v1);

   @Shadow
   @Nullable
   public abstract StatusEffectInstance getStatusEffect(RegistryEntry<StatusEffect> v1);

   @ModifyConstant(
      method = {"method_6007"},
      constant = {@Constant(
         intValue = 10
      )}
   )
   private int modifyJumpTicks(int original) {
      LivingEntity self = (LivingEntity)(Object)this;
      if (self instanceof ClientPlayerEntity) {
         NoDelay noDelay = NoDelay.get();
         if (noDelay != null && noDelay.isEnabled() && noDelay.jump.getValue()) {
            return PacketUtil.randomInt(0, 3);
         }
      }

      return original;
   }

   @Inject(
      method = {"method_6028"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void swingProgressHook(CallbackInfoReturnable<Integer> cir) {
      if ((LivingEntity)(Object)this == EventItemUse.player) {
         EventFOV event = new EventFOV();
         event.hook();
         if (event.isCancelled()) {
            float animation = event.getAnimation();
            if (StatusEffectUtil.hasHaste(EventItemUse.player)) {
               animation *= (float)(6 - (1 + StatusEffectUtil.getHasteAmplifier(EventItemUse.player)));
            } else {
               animation *= (float)(this.hasStatusEffect(StatusEffects.MINING_FATIGUE) ? 6 + (1 + this.getStatusEffect(StatusEffects.MINING_FATIGUE).getAmplifier()) * 2 : 6);
            }

            cir.setReturnValue((int)animation);
         }
      }
   }

   @Inject(
      method = {"method_6043"},
      at = {@At("HEAD")}
   )
   public void jumpYo(CallbackInfo ci) {
      LivingEntity self = (LivingEntity)(Object)this;
      if (self instanceof ClientPlayerEntity) {
         new EventPreMotion().hook();
      }
   }
}
