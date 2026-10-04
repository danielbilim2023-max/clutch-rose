package dev.clutch.event.impl;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.math.ChunkPos;
import dev.clutch.utils.misc.Rc;

@Environment(EnvType.CLIENT)
public class EventChunkUnload extends Rc {
   private final ChunkPos pos;

   public EventChunkUnload(ChunkPos pos) {
      this.pos = pos;
   }

   public ChunkPos getPos() {
      return this.pos;
   }
}
