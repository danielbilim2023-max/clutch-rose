package dev.clutch.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.session.Session;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

import dev.clutch.module.impl.render.InterFace;
@Environment(EnvType.CLIENT)
@Mixin({MinecraftClient.class})
public interface MinecraftClientAccessor {
   @Mutable
   @Accessor("field_1726")
   void setSession(Session v1);

   @Accessor("field_1730")
   boolean clutch$getChunkCullingEnabled();

   @Accessor("field_1730")
   void clutch$setChunkCullingEnabled(boolean v1);
}
