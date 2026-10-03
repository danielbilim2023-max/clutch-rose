package dev.clutch.module.impl.player;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import dev.clutch.event.EventTarget;
import dev.clutch.utils.misc.Of;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.Client;
import dev.clutch.module.impl.render.SwingAnimation;
import dev.clutch.utils.MathUtil;
import dev.clutch.utils.ItemUtil;
import dev.clutch.utils.BlockUtil;
import dev.clutch.utils.TimerUtil;
import dev.clutch.event.impl.EventPostMotion;
import dev.clutch.event.impl.EventTick;

import dev.clutch.module.setting.SettingVisibility;
import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "Elytra Helper",
   desc = "Elytra helper: auto-swap and flight",
   category = Category.PLAYER
)
@Environment(EnvType.CLIENT)
public class ElytraHelper extends Module {
   private ElytraHelper.gi f612;
   private long f620;
   public final SettingVisibility use;
   private final BlockUtil f613;
   private final BlockUtil f616;
   private boolean f618;
   public final BooleanSetting autoPvpSwap;
   public final BooleanSetting autoFly;
   private int f621;
   public final SettingVisibility swapChestKey = new SettingVisibility(this, "Swap");
   private int f622;
   public static TimerUtil stopWatch = new TimerUtil();
   private boolean f619;
   private ItemStack f614;
   private ElytraHelper.hi f623;
   private Item f617;
   private boolean f615;
   private final BlockUtil f624;

   private void m615(boolean state) {
      KeyBinding[] v2 = new KeyBinding[]{
         EventItemUse.options.forwardKey, EventItemUse.options.backKey, EventItemUse.options.leftKey, EventItemUse.options.rightKey, EventItemUse.options.jumpKey
      };
      long v3 = EventItemUse.getWindow().getHandle();

      for (KeyBinding result : v2) {

         KeyBinding v8 = result;
         boolean v9 = state && InputUtil.isKeyPressed(EventItemUse.getWindow(), v8.getDefaultKey().getCode());

         v8.setPressed(v9);
      }
   }

   public void clearPvpEnded() {

      this.f619 = false;
   }

   @EventTarget
   private void onUpdate(EventTick e) {
      ItemStack v2 = EventItemUse.player.getEquippedStack(EquipmentSlot.CHEST);
      Item v3 = v2.getItem();
      if (v3 == Items.ELYTRA && this.f617 != Items.ELYTRA && this.autoFly.getValue()) {
         this.f615 = true;
         this.f616.reset();
      }

      this.f617 = v3;
      boolean v4 = ItemUtil.isPvp();
      if (this.f618 && !v4) {
         this.f619 = true;
         this.f620 = System.currentTimeMillis();
      }

      this.f618 = v4;
      if (this.autoPvpSwap.getValue() && this.f612 == ElytraHelper.gi.IDLE && EventItemUse.player.getEquippedStack(EquipmentSlot.CHEST).getItem() == Items.ELYTRA) {
         boolean v5 = false;
         if (ItemUtil.isPvp()) {
            v5 = true;
         }

         if (!v5) {

            for (PlayerEntity v7 : EventItemUse.world.getPlayers()) {
               if (v7 != EventItemUse.player && v7.isAlive() && !Client.get().friendManager().isFriend(v7.getName().getString())) {
                  double v8 = (double)EventItemUse.player.distanceTo(v7);
                  if (v8 <= 5.0) {
                     v5 = true;
                     break;
                  }
               }
            }
         }

         if (v5) {
            int v13 = this.m613();
            if (v13 >= 0 && (!EventItemUse.player.isUsingItem() || EventItemUse.player.getOffHandStack().getItem() == Items.SHIELD)) {
               this.f612 = ElytraHelper.gi.SWAPPING;
               this.f614 = EventItemUse.player.getEquippedStack(EquipmentSlot.CHEST);
               this.f613.reset();
               stopWatch.reset();
            }
         }
      }

      this.m611();
      if (this.f615 && this.f616.hasTimePassed(7421712324069244980L + -7421712324069244580L)) {
         if (this.autoFly.getValue()) {
            EventItemUse.player.networkHandler.sendChatCommand("fly");
         }

         this.f615 = false;
      }

      if (EventItemUse.interactionManager != null && this.f623 != ElytraHelper.hi.IDLE) {
         this.m615(false);
         switch (this.f623) {
            case SWAP:
               long temp1 = -5470509953116746459L + 5470509953116746509L;

               if (this.f624.hasTimePassed(temp1)) {
                  this.f624.reset();
                  this.f623 = ElytraHelper.hi.SWAP;
               }
               break;
            case PREPARE:
               if (this.f621 < 9) {
                  EventItemUse.player.getInventory().setSelectedSlot(this.f621);
                  EventItemUse.interactionManager.syncSelectedSlot();
               } else if (!EventItemUse.player.isSprinting()) {
                  EventItemUse.interactionManager.clickSlot(EventItemUse.player.playerScreenHandler.syncId, this.f621, this.f622, SlotActionType.SWAP, EventItemUse.player);
               }

               if (this.f624.hasTimePassed(-6345421856758076036L + 6345421856758076066L)) {
                  this.f624.reset();

                  this.f623 = ElytraHelper.hi.THROW;
               }
               break;
            case COOLDOWN:
               SwingAnimation.interactItem(Hand.MAIN_HAND);
               if (this.f624.hasTimePassed(-3278134184523531126L + 3278134184523531156L)) {
                  this.f624.reset();
                  this.f623 = ElytraHelper.hi.RESTORE;
               }
               break;
            case IDLE:
               if (this.f621 < 9) {
                  EventItemUse.player.getInventory().setSelectedSlot(this.f622);
                  EventItemUse.interactionManager.syncSelectedSlot();
               } else {
                  if (!EventItemUse.player.isSprinting()) {
                     EventItemUse.interactionManager.clickSlot(EventItemUse.player.playerScreenHandler.syncId, this.f621, this.f622, SlotActionType.SWAP, EventItemUse.player);
                  }

                  EventItemUse.player.networkHandler.sendPacket(new CloseHandledScreenC2SPacket(EventItemUse.player.playerScreenHandler.syncId));
               }

               this.f624.reset();
               this.f623 = ElytraHelper.hi.COOLDOWN;
               break;
            case THROW:
               if (this.f624.hasTimePassed(-2494657331957394759L + 2494657331957394829L)) {
                  this.m615(true);
                  this.f623 = ElytraHelper.hi.IDLE;
               }
         }
      }
   }

   public boolean isPvpJustEnded() {
      if (this.f619 && System.currentTimeMillis() - this.f620 < 7375849742843066373L + -7375849742843063373L) {
         return true;
      } else {
         this.f619 = false;
         return false;
      }
   }

   @Override
   public void onDisable() {
      label19: {
         stopWatch.reset();
         if (this.f623 == ElytraHelper.hi.IDLE) {

            if (this.f612 == ElytraHelper.gi.IDLE) {
               break label19;
            }
         }

         this.m615(true);
      }

      this.f623 = ElytraHelper.hi.IDLE;

      this.f612 = ElytraHelper.gi.IDLE;
      super.onDisable();
   }

   private int m614(Item input) {

      return MathUtil.find(input);
   }

   private int m613() {
      if (EventItemUse.player == null) {
         return -1;
      } else {
         Item[] result = new Item[6];
         result[0] = Items.NETHERITE_CHESTPLATE;
         result[1] = Items.DIAMOND_CHESTPLATE;
         result[2] = Items.CHAINMAIL_CHESTPLATE;
         result[3] = Items.GOLDEN_CHESTPLATE;
         result[4] = Items.IRON_CHESTPLATE;
         result[5] = Items.LEATHER_CHESTPLATE;
         Item[] v1 = result;

         for (Item v5 : v1) {
            for (int v6 = 0; v6 < 36; v6++) {

               Item v7 = EventItemUse.player.getInventory().getStack(v6).getItem();
               if (v7 == v5) {
                  return v6 < 9 ? v6 + 36 : v6;
               }
            }
         }

         return -1;
      }
   }

   private void m610() {
      if (EventItemUse.player != null) {
         this.f621 = -1;

         for (int v1 = 0; v1 < 36; v1++) {
            ItemStack v2 = EventItemUse.player.getInventory().getStack(v1);
            if (v2.getItem() == Items.FIREWORK_ROCKET) {

               this.f621 = v1;
               
               break;
            }
         }

         if (this.f621 == -1) {
            EventItemUse.player
               .sendMessage(
                  Text.literal("Pearl not found!").formatted(Formatting.RED), true
               );
         } else {
            this.f622 = EventItemUse.player.getInventory().getSelectedSlot();
            this.f624.reset();
            this.f623 = ElytraHelper.hi.PREPARE;
         }
      }
   }

   private void m612(int slot, int chestSlot) {
      if (EventItemUse.currentScreen == null) {
         int v3 = EventItemUse.player.getInventory().getSelectedSlot();
         if (slot >= 36 && slot <= 44) {
            EventItemUse.interactionManager
               .clickSlot(EventItemUse.player.playerScreenHandler.syncId, chestSlot, slot % (9), SlotActionType.SWAP, EventItemUse.player);
         } else {

            EventItemUse.interactionManager.clickSlot(EventItemUse.player.playerScreenHandler.syncId, slot, v3, SlotActionType.SWAP, EventItemUse.player);

            EventItemUse.interactionManager.clickSlot(EventItemUse.player.playerScreenHandler.syncId, chestSlot, v3, SlotActionType.SWAP, EventItemUse.player);
            EventItemUse.interactionManager.clickSlot(EventItemUse.player.playerScreenHandler.syncId, slot, v3, SlotActionType.SWAP, EventItemUse.player);
         }
      }
   }

   @EventTarget
   private void onEventKey(EventPostMotion e) {
      if (e.getKey() == this.swapChestKey.get() && (!EventItemUse.player.isUsingItem() || EventItemUse.player.getOffHandStack().getItem() == Items.SHIELD)) {
         ItemStack v2 = EventItemUse.player.getEquippedStack(EquipmentSlot.CHEST);
         Item v7 = v2.getItem();

         int v8;
         if (v7 == Items.ELYTRA) {
            v8 = this.m613();
         } else {
            v8 = this.m614(Items.ELYTRA);
            
         }

         int v3 = v8;
         if (v3 >= 0 && this.f612 == ElytraHelper.gi.IDLE) {
            this.f612 = ElytraHelper.gi.SWAPPING;
            this.f614 = v2;
            this.f613.reset();
            stopWatch.reset();
         }
      } else {
         int result = e.getKey();

         if (result == this.use.get() && !EventItemUse.player.isOnGround() && this.f623 == ElytraHelper.hi.IDLE) {
            this.m610();
         }
      }
   }

   public ElytraHelper() {
      this.use = new SettingVisibility(this, "Use firework");
      this.autoFly = new BooleanSetting(this, "AutoFly", true);
      this.autoPvpSwap = new BooleanSetting(this, "AutoPvpSwap", false);
      this.f612 = ElytraHelper.gi.IDLE;
      this.f613 = new BlockUtil();
      this.f614 = ItemStack.EMPTY;
      this.f615 = false;
      this.f616 = new BlockUtil();
      this.f617 = Items.AIR;
      this.f618 = false;
      this.f619 = false;
      this.f620 = 0L;
      this.f621 = -1;
      this.f622 = -1;
      this.f623 = ElytraHelper.hi.IDLE;
      this.f624 = new BlockUtil();
   }

   private void m611() {
      if (this.f612 != ElytraHelper.gi.IDLE) {
         if (EventItemUse.currentScreen != null) {
            this.f612 = ElytraHelper.gi.IDLE;
            this.m615(true);
         } else {
            this.m615(false);
            switch (this.f612) {
               case SWAPPING:
                  if (!this.f613.hasTimePassed(-7887610622117387957L + 7887610622117388007L)) {
                     return;
                  }

                  ItemStack v1 = EventItemUse.player.getEquippedStack(EquipmentSlot.CHEST);
                  int v2 = this.m614(Items.ELYTRA);
                  int v3 = this.m613();
                  Item result = v1.getItem();

                  if (result != Items.ELYTRA && v2 >= 0) {
                     this.m612(v2, 6);
                     this.f613.reset();
                     this.f612 = ElytraHelper.gi.CLOSING;
                  } else if (v1.getItem() == Items.ELYTRA && v3 >= 0) {
                     this.m612(v3, 6);
                     this.f613.reset();
                     this.f612 = ElytraHelper.gi.CLOSING;
                  } else {
                     this.f612 = ElytraHelper.gi.IDLE;
                     this.m615(true);
                  }
                  break;
               case SWAPPED:
                  if (!this.f613.hasTimePassed(-5520979998983689497L + 5520979998983689567L)) {
                     return;
                  }

                  EventItemUse.player.networkHandler.sendPacket(new CloseHandledScreenC2SPacket(EventItemUse.player.playerScreenHandler.syncId));
                  if (EventItemUse.player.getEquippedStack(EquipmentSlot.CHEST).getItem() == Items.ELYTRA) {
                     this.f615 = true;
                     this.f616.reset();
                  }

                  this.f612 = ElytraHelper.gi.IDLE;
                  this.m615(true);
            }
         }
      }
   }

   @Environment(EnvType.CLIENT)
   public static enum gi {
      RETURNING,
      SWAPPING,
      CLOSING,
      USING,
      IDLE,
      SWAPPED;
   }

   @Environment(EnvType.CLIENT)
   private static enum hi {
      RESTORE,
      SWAP,
      PREPARE,
      COOLDOWN,
      IDLE,
      THROW;
   }
}
