package dev.clutch.module.impl.player;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.BubbleColumnBlock;
import net.minecraft.util.math.BlockPos;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.utils.misc.Uq;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.event.impl.EventMove;

import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "No Push",
   desc = "Prevents players and water from pushing you",
   category = Category.PLAYER
)
@Environment(EnvType.CLIENT)
public class NoPush extends Module {
   public BooleanSetting block = new BooleanSetting(this, "Blocks", true);
   public BooleanSetting xyiOblamova;
   public BooleanSetting entity = new BooleanSetting(this, "Entities", true);

   public NoPush() {
      this.xyiOblamova = new BooleanSetting(this, "Water [bubbles]", false);
   }

   @EventTarget
   public void onEvent(EventMove event) {
      if (EventItemUse.player != null && EventItemUse.world != null && EventItemUse.player.isSubmergedInWater() && this.xyiOblamova.getValue()) {
         BlockPos v2 = EventItemUse.player.getBlockPos();
         BlockState v3 = EventItemUse.world.getBlockState(v2);
         boolean v4 = v3.getBlock() == Blocks.BUBBLE_COLUMN && !(Boolean)v3.get(BubbleColumnBlock.DRAG);

         if (v4) {
            EventItemUse.player.setVelocity(EventItemUse.player.getVelocity().x, 0.0, EventItemUse.player.getVelocity().z);
            boolean v5 = EventItemUse.options.sneakKey.isPressed();
            boolean v6 = EventItemUse.options.jumpKey.isPressed();
            float v7 = 0.6F;
            if (v5) {
               EventItemUse.player.setVelocity(EventItemUse.player.getVelocity().x, (double)(-v7), EventItemUse.player.getVelocity().z);
            } else if (v6) {
               double temp2 = (double)v7;

               EventItemUse.player.setVelocity(EventItemUse.player.getVelocity().x, temp2, EventItemUse.player.getVelocity().z);
            }
         }
      }
   }

   public static NoPush get() {
      Module result = Uq.get(NoPush.class);

      return (NoPush)result;
   }

   
}
