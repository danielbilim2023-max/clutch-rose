package dev.clutch.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.world.ClientWorld.Properties;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import dev.clutch.module.impl.render.WorldTweaks;

@Environment(EnvType.CLIENT)
@Mixin({Properties.class})
public abstract class ClientWorldPropertiesMixin {
   @Shadow
   private long time;
   @Shadow
   private long timeOfDay;

   @ModifyReturnValue(
      method = {"method_217"},
      at = {@At("RETURN")}
   )
   private long hookGetTime(long original) {
      return WorldTweaks.get().isEnabled() && WorldTweaks.get().times.getValue() ? (long)(WorldTweaks.get().time.getValue() * 1000.0F) : this.timeOfDay;
   }
}
