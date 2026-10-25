package dev.clutch.module.impl.misc;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.screen.slot.SlotActionType;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventTick;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.setting.SliderSetting;

/** Replaces depleted hotbar stacks from the player's main inventory. */
@ModuleAnnotation(
   name = "Auto Replenish",
   category = Category.OTHER,
   desc = "Refills depleted hotbar slots from your inventory"
)
@Environment(EnvType.CLIENT)
public final class AutoReplenish extends Module {
   private final SliderSetting refillAt = new SliderSetting(this, "Refill at count", 0.0F, 0.0F, 16.0F, 1.0F);
   private final SliderSetting delay = new SliderSetting(this, "Delay (ticks)", 1.0F, 1.0F, 10.0F, 1.0F);
   private final ModeSetting fallback = new ModeSetting(this, "Fallback", "Smart", "Off");

   private final ItemStack[] preferredItems = new ItemStack[9];
   private long ticks;
   private long lastRefillTick;
   private boolean hasRefilled;

   @Override
   protected void onEnable() {
      for (int slot = 0; slot < this.preferredItems.length; slot++) {
         ItemStack stack = EventItemUse.player == null
            ? ItemStack.EMPTY
            : EventItemUse.player.getInventory().getStack(slot);
         this.preferredItems[slot] = stack.isEmpty() ? ItemStack.EMPTY : stack.copy();
      }
      this.ticks = 0L;
      this.lastRefillTick = 0L;
      this.hasRefilled = false;
      super.onEnable();
   }

   @EventTarget
   public void onTick(EventTick event) {
      this.ticks++;
      if (EventItemUse.player == null || EventItemUse.world == null) {
         this.clearPreferredItems();
         this.hasRefilled = false;
         return;
      }
      if (EventItemUse.interactionManager == null || EventItemUse.currentScreen != null
         || EventItemUse.player.currentScreenHandler != EventItemUse.player.playerScreenHandler
         || EventItemUse.player.getAbilities().creativeMode || EventItemUse.player.isSpectator()
         || EventItemUse.player.isUsingItem()) {
         return;
      }

      int selectedSlot = EventItemUse.player.getInventory().getSelectedSlot();
      for (int offset = 0; offset < 9; offset++) {
         int hotbarSlot = (selectedSlot + offset) % 9;
         ItemStack current = EventItemUse.player.getInventory().getStack(hotbarSlot);
         this.rememberManualSlotChange(hotbarSlot, current);
         ItemStack preferred = this.preferredItems[hotbarSlot];
         if (preferred == null || preferred.isEmpty() || !this.isDepleted(current)) {
            continue;
         }

         int sourceSlot = this.findMatchingSource(preferred);
         if (sourceSlot == -1 && this.fallback.is("Smart")) {
            sourceSlot = this.findFallbackSource(preferred);
         }
         if (sourceSlot == -1 || this.hasRefilled
            && this.ticks - this.lastRefillTick < Math.max(1, this.delay.getValue().intValue())) {
            continue;
         }

         EventItemUse.interactionManager.clickSlot(
            EventItemUse.player.playerScreenHandler.syncId,
            sourceSlot,
            hotbarSlot,
            SlotActionType.SWAP,
            EventItemUse.player
         );
         this.lastRefillTick = this.ticks;
         this.hasRefilled = true;
         break;
      }
   }

   private void rememberManualSlotChange(int slot, ItemStack current) {
      if (current.isEmpty()) {
         return;
      }
      ItemStack preferred = this.preferredItems[slot];
      if (preferred == null || preferred.isEmpty() || !this.isSamePreferredItem(preferred, current)) {
         this.preferredItems[slot] = current.copy();
      }
   }

   private boolean isDepleted(ItemStack stack) {
      if (stack.isEmpty()) {
         return true;
      }
      int threshold = Math.max(0, Math.min(16, this.refillAt.getValue().intValue()));
      return stack.getMaxCount() > 1 && stack.getCount() <= threshold;
   }

   private int findMatchingSource(ItemStack preferred) {
      int bestSlot = -1;
      int largestStack = -1;
      for (int inventorySlot = 9; inventorySlot < 36; inventorySlot++) {
         ItemStack candidate = EventItemUse.player.getInventory().getStack(inventorySlot);
         if (this.isSamePreferredItem(preferred, candidate) && candidate.getCount() > largestStack) {
            bestSlot = inventorySlot;
            largestStack = candidate.getCount();
         }
      }
      return bestSlot;
   }

   private int findFallbackSource(ItemStack preferred) {
      int family = this.itemFamily(preferred);
      if (family == 0) {
         return -1;
      }

      int bestSlot = -1;
      int largestStack = -1;
      for (int inventorySlot = 9; inventorySlot < 36; inventorySlot++) {
         ItemStack candidate = EventItemUse.player.getInventory().getStack(inventorySlot);
         if (this.itemFamily(candidate) == family && candidate.getCount() > largestStack) {
            bestSlot = inventorySlot;
            largestStack = candidate.getCount();
         }
      }
      return bestSlot;
   }

   private boolean isSamePreferredItem(ItemStack preferred, ItemStack candidate) {
      if (candidate.isEmpty() || preferred.getItem() != candidate.getItem()) {
         return false;
      }
      if (preferred.getMaxDamage() > 0) {
         return true;
      }
      return ItemStack.areItemsAndComponentsEqual(preferred, candidate);
   }

   private int itemFamily(ItemStack stack) {
      if (stack.isEmpty()) {
         return 0;
      }
      if (stack.getItem() instanceof BlockItem) {
         return 1;
      }
      if (stack.contains(DataComponentTypes.FOOD)) {
         return 2;
      }
      String path = Registries.ITEM.getId(stack.getItem()).getPath();
      if (path.endsWith("_pickaxe")) {
         return 3;
      }
      if (path.endsWith("_axe")) {
         return 4;
      }
      if (path.endsWith("_shovel")) {
         return 5;
      }
      if (path.endsWith("_hoe")) {
         return 6;
      }
      if (path.endsWith("_sword")) {
         return 7;
      }
      return 0;
   }

   private void clearPreferredItems() {
      for (int slot = 0; slot < this.preferredItems.length; slot++) {
         this.preferredItems[slot] = ItemStack.EMPTY;
      }
   }

   @Override
   protected void onDisable() {
      this.clearPreferredItems();
      this.hasRefilled = false;
      super.onDisable();
   }
}
