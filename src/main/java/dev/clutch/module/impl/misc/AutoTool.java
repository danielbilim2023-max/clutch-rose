package dev.clutch.module.impl.misc;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.item.ItemStack;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventStartMining;
import dev.clutch.event.impl.EventStopMining;
import dev.clutch.event.impl.EventTick;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.BooleanSetting;

/** Selects the fastest usable hotbar item when block mining starts. */
@ModuleAnnotation(
   name = "Auto Tool",
   category = Category.OTHER,
   desc = "Automatically equips the best tool when you start mining a block"
)
@Environment(EnvType.CLIENT)
public final class AutoTool extends Module {
   private final BooleanSetting returnSlot = new BooleanSetting(this, "Return slot", true);
   private int previousSlot = -1;

   @EventTarget
   public void onTick(EventTick event) {
      if (EventItemUse.player == null || EventItemUse.world == null || EventItemUse.currentScreen != null
         || !EventItemUse.options.attackKey.isPressed()) {
         restoreSlot();
      }
   }

   @EventTarget
   public void onStartMining(EventStartMining event) {
      if (EventItemUse.player == null || EventItemUse.world == null || EventItemUse.currentScreen != null) {
         return;
      }

      BlockState state = EventItemUse.world.getBlockState(event.getPos());
      int bestSlot = findBestSlot(state);
      if (bestSlot >= 0 && bestSlot != EventItemUse.player.getInventory().getSelectedSlot()) {
         if (previousSlot < 0) {
            previousSlot = EventItemUse.player.getInventory().getSelectedSlot();
         }
         EventItemUse.player.getInventory().setSelectedSlot(bestSlot);
      }
   }

   @EventTarget
   public void onStopMining(EventStopMining event) {
      restoreSlot();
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
