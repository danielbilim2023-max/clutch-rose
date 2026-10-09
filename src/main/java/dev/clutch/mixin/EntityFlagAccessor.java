package dev.clutch.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Environment(EnvType.CLIENT)
@Mixin({Entity.class})
public interface EntityFlagAccessor {
   @Invoker("setFlag")
   void clutch$setFlag(int index, boolean value);

   @Invoker("getFlag")
   boolean clutch$getFlag(int index);
}
