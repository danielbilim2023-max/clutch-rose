package dev.clutch.event.impl;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.world.chunk.WorldChunk;
import dev.clutch.utils.misc.Rc;

@Environment(EnvType.CLIENT)
public class EventChunkData extends Rc {
   private final WorldChunk chunk;
   private final int chunkX;
   private final int chunkZ;

   public EventChunkData(WorldChunk chunk, int chunkX, int chunkZ) {
      this.chunk = chunk;
      this.chunkX = chunkX;
      this.chunkZ = chunkZ;
   }

   public WorldChunk getChunk() {
      return this.chunk;
   }

   public int getChunkX() {
      return this.chunkX;
   }

   public int getChunkZ() {
      return this.chunkZ;
   }
}
