package dev.clutch.module.impl.misc;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import dev.clutch.event.EventTarget;
import dev.clutch.utils.misc.Of;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.PacketUtil;
import dev.clutch.utils.BlockUtil;
import dev.clutch.event.impl.EventPostMotion;
import dev.clutch.event.impl.EventRenderModel;

import dev.clutch.module.setting.SettingVisibility;
import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "Auto Storage",
   desc = "Made by Akar, so it may be unstable",
   category = Category.OTHER
)
@Environment(EnvType.CLIENT)
public class AutoStorage extends Module {
   private long f941;
   public final SettingVisibility bind = new SettingVisibility(this, "Bind", -1);
   private final BlockUtil f940;
   public final ModeSetting mode = new ModeSetting(
      this,
      "Mode",
      "Valuables only",
      "All items"
   );
   public boolean triggeredByChestStealer;
   private AutoStorage.bm state = AutoStorage.bm.IDLE;

   @EventTarget
   public void onTick(EventRenderModel e) {
      if (EventItemUse.player != null && EventItemUse.world != null) {
         switch (this.state) {
            case CLOSING:
               if (EventItemUse.currentScreen instanceof GenericContainerScreen) {
                  this.state = AutoStorage.bm.MOVING_ITEMS;
                  this.f940.reset();
                  this.f941 = 0L;
               } else if (this.f940.hasTimePassed(-1764634201466110185L + 1764634201466115185L)) {
                  this.state = AutoStorage.bm.IDLE;
                  if (this.triggeredByChestStealer) {
                     this.triggeredByChestStealer = false;
                  }
               }
               break;
            case IDLE:
               if (!(EventItemUse.currentScreen instanceof GenericContainerScreen v2)) {
                  this.state = AutoStorage.bm.IDLE;
                  return;
               }

               if (!this.f940.hasTimePassed(this.f941)) {
                  return;
               }

               this.m1211(v2);
               break;
            case WAITING_FOR_OPEN:
               if (EventItemUse.currentScreen != null) {
                  EventItemUse.currentScreen.close();
                  EventItemUse.setScreen(null);
               }

               this.state = AutoStorage.bm.IDLE;
               if (this.triggeredByChestStealer) {
                  this.triggeredByChestStealer = false;
               }
         }
      } else {
         this.state = AutoStorage.bm.IDLE;
      }
   }

   @Override
   public void onDisable() {
      this.state = AutoStorage.bm.IDLE;

      super.onDisable();
   }

   @EventTarget
   public void onKey(EventPostMotion e) {
      if (EventItemUse.player != null) {
         if (EventItemUse.world != null) {
            if (e.getKey() == this.bind.get()) {
               this.trigger();
            }

            return;
         }

         
      }
   }

   private void m1211(GenericContainerScreen screen) {
      int result = ((GenericContainerScreenHandler)screen.getScreenHandler()).getRows();

      int v2 = result;
      int v3 = v2 * (9);
      int v4 = ((GenericContainerScreenHandler)screen.getScreenHandler()).slots.size();
      boolean v5 = false;

      for (int v6 = v3; v6 < v4; v6++) {
         Slot v7 = ((GenericContainerScreenHandler)screen.getScreenHandler()).getSlot(v6);
         if (v7.hasStack()) {
            boolean v8 = this.mode.is("All items") || this.isValuableItem(v7.getStack());
            if (v8) {
               EventItemUse.interactionManager.clickSlot(((GenericContainerScreenHandler)screen.getScreenHandler()).syncId, v6, 0, SlotActionType.QUICK_MOVE, EventItemUse.player);
               this.f941 = (long)PacketUtil.random(120.0, 150.0);
               this.f940.reset();
               v5 = true;
               return;
            }
         }
      }

      if (!v5) {
         this.state = AutoStorage.bm.CLOSING;
      }
   }

   public boolean isWorking() {
      boolean v5;
      if (this.state != AutoStorage.bm.IDLE) {

         v5 = true;
      } else {
         v5 = false;
      }

      return v5;
   }

   public AutoStorage() {
      this.f940 = new BlockUtil();
      this.triggeredByChestStealer = false;
      this.f941 = 0L;
   }

   public boolean isValuableItem(ItemStack stack) {
      if (stack.getName().getString().contains("★") && stack != Items.ARROW.getDefaultStack()) {
         return true;
      } else {
         Item v2 = stack.getItem();
         if (v2 != Items.SPLASH_POTION
            && v2 != Items.DRAGON_HEAD
            && v2 != Items.VILLAGER_SPAWN_EGG
            && v2 != Items.ZOMBIE_VILLAGER_SPAWN_EGG
            && v2 != Items.DIAMOND
            && v2 != Items.NETHERITE_SCRAP
            && v2 != Items.NETHERITE_INGOT
            && v2 != Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE
            && v2 != Items.ENCHANTED_GOLDEN_APPLE
            && v2 != Items.EMERALD_ORE
            && v2 != Items.ENDER_EYE
            && v2 != Items.TNT
            && v2 != Items.NETHER_STAR
            && v2 != Items.GOLDEN_APPLE
            && v2 != Items.WITHER_SKELETON_SKULL) {

            if (v2 != Items.DIAMOND_BLOCK
               && v2 != Items.NETHERITE_SWORD
               && v2 != Items.NETHERITE_HELMET
               && v2 != Items.NETHERITE_LEGGINGS
               && v2 != Items.NETHERITE_CHESTPLATE
               && v2 != Items.NETHERITE_BOOTS
               && v2 != Items.TRIPWIRE_HOOK
               && v2 != Items.BEACON
               && v2 != Items.SNOWBALL
               && v2 != Items.IRON_NUGGET
               && v2 != Items.TOTEM_OF_UNDYING
               && v2 != Items.ELYTRA
               && v2 != Items.REINFORCED_DEEPSLATE) {
               return false;
            }
         }

         return true;
      }
   }

   public void trigger() {

      if (EventItemUse.player != null) {
         if (this.state == AutoStorage.bm.IDLE) {
            EventItemUse.player.networkHandler.sendChatCommand("clan storage");
            this.state = AutoStorage.bm.WAITING_FOR_OPEN;

            this.f940.reset();
            this.triggeredByChestStealer = false;
         }
      }
   }

   @Environment(EnvType.CLIENT)
   private static enum bm {
      MOVING_ITEMS,
      CLOSING,
      IDLE,
      WAITING_FOR_OPEN;
   }
}
