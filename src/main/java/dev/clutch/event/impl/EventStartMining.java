package dev.clutch.event.impl;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.math.BlockPos;
import dev.clutch.utils.misc.Rc;

@Environment(EnvType.CLIENT)
public final class EventStartMining extends Rc {
   private final BlockPos pos;

   public EventStartMining(BlockPos pos) {
      this.pos = pos.toImmutable();
   }

   public BlockPos getPos() {
      return this.pos;
   }
}
