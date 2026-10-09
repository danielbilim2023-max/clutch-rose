package dev.clutch.module.impl.combat;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.TntEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.TridentEntity;
import net.minecraft.entity.vehicle.TntMinecartEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.MaceItem;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.screen.slot.SlotActionType;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventTick;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.setting.SliderSetting;

@ModuleAnnotation(
   name = "Auto Totem Plus",
   desc = "Danger-aware totem swap: health, fall, crystal, TNT, trident, mace",
   category = Category.COMBAT
)
@Environment(EnvType.CLIENT)
public class AutoTotemPlus extends Module {
   public final ModeSetting hand = new ModeSetting(this, "Hand", "Offhand", "Main hand");
   public final SliderSetting health = new SliderSetting(this, "Health", 5.0F, 0.0F, 20.0F, 0.5F);
   public final BooleanSetting absorption = new BooleanSetting(this, "Count absorption", true);
   public final BooleanSetting elytra = new BooleanSetting(this, "Elytra mode", false);
   public final SliderSetting elytraHealth = new SliderSetting(this, "Elytra health", 10.0F, 0.0F, 20.0F, 0.5F);
   public final BooleanSetting crystal = new BooleanSetting(this, "Crystal danger", true);
   public final SliderSetting crystalRange = new SliderSetting(this, "Crystal range", 5.0F, 1.0F, 12.0F, 0.5F);
   public final BooleanSetting tnt = new BooleanSetting(this, "TNT danger", true);
   public final SliderSetting tntRange = new SliderSetting(this, "TNT range", 8.0F, 1.0F, 16.0F, 0.5F);
   public final BooleanSetting trident = new BooleanSetting(this, "Trident danger", true);
   public final BooleanSetting falling = new BooleanSetting(this, "Fall danger", false);
   public final BooleanSetting mace = new BooleanSetting(this, "Mace danger", true);
   public final SliderSetting maceRange = new SliderSetting(this, "Mace range", 5.0F, 1.0F, 16.0F, 0.5F);
   public final SliderSetting maceHeight = new SliderSetting(this, "Mace height", 6.0F, 1.0F, 12.0F, 0.5F);
   public final BooleanSetting swapBack = new BooleanSetting(this, "Swap back", true);
   public final BooleanSetting noSwapWhileEating = new BooleanSetting(this, "No swap while eating", true);

   private static final long ACTION_DELAY_MS = 400L;
   private long lastAction = 0L;
   private int savedSlot = -1;
   private ItemStack savedOffhand = ItemStack.EMPTY;
   private int savedSelected = -1;

   public AutoTotemPlus() {
      super();
   }

   @Override
   protected void onDisable() {
      super.onDisable();
      this.savedSlot = -1;
      this.savedOffhand = ItemStack.EMPTY;
      this.savedSelected = -1;
      this.lastAction = 0L;
   }

   private double effectiveHealth() {
      double absorption = this.absorption.getValue() ? EventItemUse.player.getAbsorptionAmount() : 0.0D;
      return EventItemUse.player.getHealth() + absorption;
   }

   private boolean healthDanger() {
      if (this.elytra.getValue()
         && EventItemUse.player.getEquippedStack(EquipmentSlot.CHEST).getItem() == Items.ELYTRA) {
         return this.effectiveHealth() <= this.elytraHealth.getValue();
      }
      return this.effectiveHealth() <= this.health.getValue();
   }

   private boolean fallDanger() {
      if (!this.falling.getValue()) return false;
      return !EventItemUse.player.isOnGround() && EventItemUse.player.fallDistance > 3.0F;
   }

   private boolean crystalDanger() {
      if (!this.crystal.getValue()) return false;
      for (Entity e : EventItemUse.world.getEntities()) {
         if (e instanceof EndCrystalEntity && EventItemUse.player.distanceTo(e) <= this.crystalRange.getValue()) {
            return true;
         }
      }
      return false;
   }

   private boolean tntDanger() {
      if (!this.tnt.getValue()) return false;
      for (Entity e : EventItemUse.world.getEntities()) {
         if ((e instanceof TntEntity || e instanceof TntMinecartEntity)
            && EventItemUse.player.distanceTo(e) <= this.tntRange.getValue()) {
            return true;
         }
      }
      return false;
   }

   private boolean tridentDanger() {
      if (!this.trident.getValue()) return false;
      for (Entity e : EventItemUse.world.getEntities()) {
         if (e instanceof TridentEntity && EventItemUse.player.distanceTo(e) <= 6.0F) {
            return true;
         }
      }
      return false;
   }

   private boolean maceDanger() {
      if (!this.mace.getValue()) return false;
      for (Entity e : EventItemUse.world.getEntities()) {
         if (e instanceof PlayerEntity enemy && e != EventItemUse.player && enemy.isAlive()) {
            double dx = enemy.getX() - EventItemUse.player.getX();
            double dz = enemy.getZ() - EventItemUse.player.getZ();
            double dy = enemy.getY() - EventItemUse.player.getY();
            if (dx * dx + dz * dz <= (double) this.maceRange.getValue() * (double) this.maceRange.getValue()
               && dy >= 1.0D && dy <= this.maceHeight.getValue()
               && enemy.getMainHandStack().getItem() instanceof MaceItem) {
               return true;
            }
         }
      }
      return false;
   }

   private boolean inDanger() {
      return this.healthDanger() || this.fallDanger() || this.crystalDanger()
         || this.tntDanger() || this.tridentDanger() || this.maceDanger();
   }

   private boolean offhandHasTotem() {
      return EventItemUse.player.getOffHandStack().getItem() == Items.TOTEM_OF_UNDYING;
   }

   private boolean mainHandHasTotem() {
      return EventItemUse.player.getMainHandStack().getItem() == Items.TOTEM_OF_UNDYING;
   }

   private int findTotemSlot() {
      for (int i = 0; i < 36; i++) {
         ItemStack s = EventItemUse.player.getInventory().getStack(i);
         if (s.getItem() == Items.TOTEM_OF_UNDYING && !s.hasGlint()) {
            return i < 9 ? i + 36 : i;
         }
      }
      for (int i = 0; i < 36; i++) {
         ItemStack s = EventItemUse.player.getInventory().getStack(i);
         if (s.getItem() == Items.TOTEM_OF_UNDYING) {
            return i < 9 ? i + 36 : i;
         }
      }
      return -1;
   }

   private void clickSwap(int slot) {
      EventItemUse.interactionManager.clickSlot(
         EventItemUse.player.playerScreenHandler.syncId, slot, 40, SlotActionType.SWAP, EventItemUse.player);
      EventItemUse.player.networkHandler.sendPacket(
         new CloseHandledScreenC2SPacket(EventItemUse.player.playerScreenHandler.syncId));
   }

   @EventTarget
   public void onTick(EventTick event) {
      if (EventItemUse.player == null || !EventItemUse.player.isAlive() || EventItemUse.world == null) return;
      if (this.noSwapWhileEating.getValue() && EventItemUse.player.isUsingItem()) return;
      if (EventItemUse.currentScreen != null || EventItemUse.player.isSprinting()) return;

      long now = System.currentTimeMillis();
      boolean mainHand = this.hand.is("Main hand");

      if (this.inDanger()) {
         boolean armed = mainHand ? this.mainHandHasTotem() : this.offhandHasTotem();
         if (!armed && now - this.lastAction >= ACTION_DELAY_MS) {
            if (mainHand) {
               int slot = this.findTotemSlot();
               // Hotbar totems live at screen slots 36-44; select that hotbar slot.
               int hotbar = -1;
               for (int i = 0; i < 9; i++) {
                  if (EventItemUse.player.getInventory().getStack(i).getItem() == Items.TOTEM_OF_UNDYING) {
                     hotbar = i;
                     break;
                  }
               }
               if (hotbar != -1 && hotbar != EventItemUse.player.getInventory().getSelectedSlot()) {
                  if (this.savedSelected == -1) {
                     this.savedSelected = EventItemUse.player.getInventory().getSelectedSlot();
                  }
                  EventItemUse.player.getInventory().setSelectedSlot(hotbar);
                  EventItemUse.player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(hotbar));
                  this.lastAction = now;
               } else if (hotbar == -1 && slot != -1) {
                  // No hotbar totem: pull one to the offhand as fallback.
                  this.clickSwap(slot);
                  this.lastAction = now;
               }
            } else {
               int slot = this.findTotemSlot();
               if (slot != -1) {
                  if (this.savedSlot == -1 && !EventItemUse.player.getOffHandStack().isEmpty()) {
                     this.savedOffhand = EventItemUse.player.getOffHandStack().copy();
                     this.savedSlot = slot;
                  }
                  this.clickSwap(slot);
                  this.lastAction = now;
               }
            }
         }
      } else if (this.swapBack.getValue() && now - this.lastAction >= ACTION_DELAY_MS) {
         if (!mainHand && this.savedSlot != -1 && !this.savedOffhand.isEmpty() && this.offhandHasTotem()) {
            this.clickSwap(this.savedSlot);
            this.savedSlot = -1;
            this.savedOffhand = ItemStack.EMPTY;
            this.lastAction = now;
         } else if (mainHand && this.savedSelected != -1
            && EventItemUse.player.getInventory().getSelectedSlot() != this.savedSelected) {
            int restore = this.savedSelected;
            this.savedSelected = -1;
            EventItemUse.player.getInventory().setSelectedSlot(restore);
            EventItemUse.player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(restore));
            this.lastAction = now;
         }
      }
   }
}
