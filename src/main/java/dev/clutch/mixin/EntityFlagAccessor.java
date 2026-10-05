package dev.clutch.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Environment(EnvType.CLIENT)
@Mixin({Entity.class})
public interface EntityFlagAccessor {
   @Invoker("method_5729")
   void clutch$setFlag(int index, boolean value);

   @Invoker("method_5795")
   boolean clutch$getFlag(int index);
}
