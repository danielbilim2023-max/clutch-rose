package dev.clutch.mixin;

import net.minecraft.world.chunk.ChunkToNibbleArrayMap;
import net.minecraft.world.chunk.light.LightStorage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/**
 * Exposes {@link LightStorage}'s protected {@code storage} (the live section array
 * map, as opposed to the transient {@code uncachedStorage}). Field verified against
 * 1.21.11 Yarn: {@code protected final M storage}.
 */
@Mixin(LightStorage.class)
public interface LightStorageAccessor {
   @Accessor("storage")
   ChunkToNibbleArrayMap<?> clutch$storage();
}
