package dev.clutch.mixin;

import net.minecraft.world.chunk.light.ChunkLightProvider;
import net.minecraft.world.chunk.light.LightStorage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/**
 * Exposes {@link ChunkLightProvider}'s protected {@code lightStorage} so the Light
 * Finder module can walk the block-light section array. Field verified against
 * 1.21.11 Yarn: {@code protected final S lightStorage}.
 */
@Mixin(ChunkLightProvider.class)
public interface ChunkLightProviderAccessor {
   @Accessor("lightStorage")
   LightStorage<?> clutch$lightStorage();
}
