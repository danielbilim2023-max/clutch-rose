package dev.clutch.mixin;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import net.minecraft.world.chunk.ChunkNibbleArray;
import net.minecraft.world.chunk.ChunkToNibbleArrayMap;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/**
 * Exposes {@link ChunkToNibbleArrayMap}'s protected {@code arrays} — the section-key
 * to light nibble array map. Field verified against 1.21.11 Yarn:
 * {@code protected final Long2ObjectOpenHashMap<ChunkNibbleArray> arrays}.
 */
@Mixin(ChunkToNibbleArrayMap.class)
public interface ChunkToNibbleArrayMapAccessor {
   @Accessor("arrays")
   Long2ObjectOpenHashMap<ChunkNibbleArray> clutch$arrays();
}
