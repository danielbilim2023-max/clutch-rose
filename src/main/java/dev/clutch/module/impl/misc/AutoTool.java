package dev.clutch.module.impl.misc;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventTick;
import dev.clutch.event.impl.EventItemUse;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.BooleanSetting;

/** Selects the fastest usable hotbar item for the block under the crosshair. */
@ModuleAnnotation(
   name = "Auto Tool",
   category = Category.OTHER,
   desc = "Automatically equips the best tool for the targeted block"
)
@Environment(EnvType.CLIENT)
public final class AutoTool extends Module {
   private final BooleanSetting returnSlot = new BooleanSetting(this, "Return slot", true);
   private int previousSlot = -1;

   @EventTarget
   public void onTick(EventTick event) {
      if (EventItemUse.player == null || EventItemUse.world == null || EventItemUse.currentScreen != null) {
         restoreSlot();
         return;
      }

      HitResult hit = EventItemUse.crosshairTarget;
      if (hit instanceof BlockHitResult blockHit) {
         BlockState state = EventItemUse.world.getBlockState(blockHit.getBlockPos());
         int bestSlot = findBestSlot(state);
         if (bestSlot >= 0 && bestSlot != EventItemUse.player.getInventory().getSelectedSlot()) {
            if (previousSlot < 0) {
               previousSlot = EventItemUse.player.getInventory().getSelectedSlot();
            }
            EventItemUse.player.getInventory().setSelectedSlot(bestSlot);
         }
      } else {
         restoreSlot();
      }
   }

   private int findBestSlot(BlockState state) {
      int bestSlot = -1;
      float bestSpeed = 1.0F;
      for (int slot = 0; slot < 9; slot++) {
         ItemStack stack = EventItemUse.player.getInventory().getStack(slot);
         if (stack.isEmpty()) {
            continue;
         }

         float speed = stack.getMiningSpeedMultiplier(state);
         if (speed > bestSpeed) {
            bestSpeed = speed;
            bestSlot = slot;
         }
      }
      return bestSlot;
   }

   private void restoreSlot() {
      if (returnSlot.getValue() && previousSlot >= 0 && EventItemUse.player != null) {
         EventItemUse.player.getInventory().setSelectedSlot(previousSlot);
      }
      previousSlot = -1;
   }

   @Override
   protected void onDisable() {
      restoreSlot();
   }
}
