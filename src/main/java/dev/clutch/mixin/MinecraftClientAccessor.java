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
   @Accessor("session")
   void setSession(Session v1);

   @Accessor("chunkCullingEnabled")
   boolean clutch$getChunkCullingEnabled();

   @Accessor("chunkCullingEnabled")
   void clutch$setChunkCullingEnabled(boolean v1);

   @Accessor("itemUseCooldown")
   int clutch$getItemUseCooldown();

   @Accessor("itemUseCooldown")
   void clutch$setItemUseCooldown(int cooldown);

}
