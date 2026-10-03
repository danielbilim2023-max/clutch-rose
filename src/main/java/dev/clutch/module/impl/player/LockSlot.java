package dev.clutch.module.impl.player;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.utils.misc.Uq;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.ItemUtil;

import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "Lock Slot",
   desc = "Locks hotbar slot and protects items from dropping",
   category = Category.PLAYER
)
@Environment(EnvType.CLIENT)
public class LockSlot extends Module {
   public final BooleanSetting slot4;
   public final BooleanSetting slot1 = new BooleanSetting(this, "Slot 1", false);
   public final BooleanSetting slot3;
   public final BooleanSetting slot2 = new BooleanSetting(this, "Slot 2", false);
   public final BooleanSetting swords;
   private final BooleanSetting[] slots;
   public final BooleanSetting slot9;
   public final BooleanSetting slot8;
   public final BooleanSetting slot5;
   public final BooleanSetting mace;
   public final BooleanSetting shulkers;
   public final BooleanSetting onlyPvp;
   public final BooleanSetting slot7;
   public final BooleanSetting slot6;

   public boolean isDropProtected(ItemStack stack, int inventorySlot) {
      if (!this.isEnabled() || stack == null || stack.isEmpty()) {
         return false;
      } else if (this.onlyPvp.getValue() && !ItemUtil.isPvp()) {
         return false;
      } else if (this.m626(stack)) {

         return this.shulkers.getValue();
      } else {
         return inventorySlot >= 0 && inventorySlot <= 8
            ? this.swords.getValue() && this.m627(stack) || this.mace.getValue() && stack.isOf(Items.MACE)
            : false;
      }
   }

   public LockSlot() {
      this.slot3 = new BooleanSetting(this, "Slot 3", false);
      this.slot4 = new BooleanSetting(this, "Slot 4", false);
      this.slot5 = new BooleanSetting(this, "Slot 5", false);
      this.slot6 = new BooleanSetting(this, "Slot 6", false);
      this.slot7 = new BooleanSetting(this, "Slot 7", false);
      this.slot8 = new BooleanSetting(this, "Slot 8", false);
      this.slot9 = new BooleanSetting(this, "Slot 9", false);
      this.onlyPvp = new BooleanSetting(this, "PvP only", true);
      this.swords = new BooleanSetting(this, "Swords", false);
      this.mace = new BooleanSetting(this, "Mace", false);
      this.shulkers = new BooleanSetting(this, "Shulkers", false);
      BooleanSetting[] temp1 = new BooleanSetting[9];
      temp1[0] = this.slot1;
      temp1[1] = this.slot2;
      temp1[2] = this.slot3;
      temp1[3] = this.slot4;
      temp1[4] = this.slot5;
      temp1[5] = this.slot6;
      temp1[6] = this.slot7;
      temp1[7] = this.slot8;
      temp1[8] = this.slot9;
      this.slots = temp1;
   }

   public boolean isSlotLocked(int slot) {
      if (slot >= 0 && slot <= 8) {
         BooleanSetting result = this.slots[slot];

         return result.getValue();
      } else {
         return false;
      }
   }

   public static LockSlot get() {
      return Uq.get(LockSlot.class);
   }

   private boolean m627(ItemStack stack) {

      Identifier result = Registries.ITEM.getId(stack.getItem());

      return result.getPath().endsWith("_sword");
   }

   private boolean m626(ItemStack stack) {
      if (stack.getItem() instanceof BlockItem v2) {

         if (v2.getBlock() instanceof ShulkerBoxBlock) {
            return true;
         }
      }

      return false;
   }

   
}
