package dev.clutch.event.impl;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import dev.clutch.utils.misc.Rc;

@Environment(EnvType.CLIENT)
public class EventBlockUpdate extends Rc {
   private final BlockPos pos;
   private final BlockState oldState;
   private final BlockState newState;

   public EventBlockUpdate(BlockPos pos, BlockState oldState, BlockState newState) {
      this.pos = pos;
      this.oldState = oldState;
      this.newState = newState;
   }

   public BlockPos getPos() {
      return this.pos;
   }

   public BlockState getOldState() {
      return this.oldState;
   }

   public BlockState getNewState() {
      return this.newState;
   }
}
