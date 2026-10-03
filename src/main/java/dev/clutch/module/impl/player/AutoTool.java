package dev.clutch.module.impl.player;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.Window;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import dev.clutch.event.EventTarget;
import dev.clutch.utils.misc.Uq;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.BlockUtil;
import dev.clutch.event.impl.EventTick;

import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "Auto Tool",
   desc = "Automatically selects the best tool",
   category = Category.PLAYER
)
@Environment(EnvType.CLIENT)
public class AutoTool extends Module {
   private int f591;
   private final BlockUtil f589;
   public final ModeSetting mode = new ModeSetting(this, "Mode", "Normal", "Sneaky");
   private AutoTool.di state = AutoTool.di.IDLE;
   private int f590;
   private ItemStack f592;
   private static final long SWAP_STOP_MS = 60L;

   private void m566() {
      if (EventItemUse.player != null && EventItemUse.interactionManager != null) {
         if (this.state == AutoTool.di.MINING || this.state == AutoTool.di.PREPARE_RESTORE) {
            if (this.f590 >= 9) {
               this.m560();
               this.m561();
            } else {
               this.m562();
            }
         }

         this.m567(true);
      }

      this.state = AutoTool.di.IDLE;

      this.f590 = -1;

      this.f591 = -1;
      this.f592 = null;
   }

   public static int getVisualSlot() {
      AutoTool result = getInstance();

      AutoTool v0 = result;
      if (v0 != null && isSilentActive()) {

         return v0.f591;
      } else {
         return -1;
      }
   }

   @Override
   public void onDisable() {
      this.m566();
      super.onDisable();

      
   }

   public AutoTool() {
      this.f589 = new BlockUtil();
      this.f590 = -1;
      this.f591 = -1;
      this.f592 = null;
   }

   public static AutoTool getInstance() {
      AutoTool result = Uq.get(AutoTool.class);

      return result;
   }

   private void m561() {
      ClientPlayNetworkHandler result = EventItemUse.player.networkHandler;
      CloseHandledScreenC2SPacket temp1 = new CloseHandledScreenC2SPacket(EventItemUse.player.playerScreenHandler.syncId);
      result.sendPacket(temp1);
      EventItemUse.player.closeHandledScreen();
   }

   private BlockState m563() {
      if (EventItemUse.crosshairTarget instanceof BlockHitResult result) {

         BlockHitResult v1 = result;
         if (v1.getType() == Type.BLOCK) {
            return EventItemUse.world.getBlockState(v1.getBlockPos());
         }
      }

      return null;
   }

   @EventTarget
   public void onUpdate(EventTick event) {
      if (EventItemUse.player != null && EventItemUse.world != null) {

         if (EventItemUse.interactionManager != null) {
            if (EventItemUse.currentScreen != null) {
               return;
            }

            switch (this.state) {
               case MINING:

                  this.m556();
                  break;
               case PREPARE_SWAP:
                  this.m557();
                  break;
               case PREPARE_RESTORE:
                  this.m558();
                  break;
               case IDLE:
                  this.m559();
            }

            return;
         }
      }

      this.state = AutoTool.di.IDLE;
      this.f590 = -1;
      this.f591 = -1;
   }

   private int m564(BlockState blockState) {

      int v2 = EventItemUse.player.getInventory().getSelectedSlot();
      int v3 = this.m565(EventItemUse.player.getInventory().getStack(v2)) ? v2 : -1;
      float v4 = v3 == -1 ? 1.0F : EventItemUse.player.getInventory().getStack(v3).getMiningSpeedMultiplier(blockState);
      boolean result;
      if (v3 == -1 || blockState.isToolRequired() && !EventItemUse.player.getInventory().getStack(v3).isSuitableFor(blockState)) {
         result = false;
         
      } else {
         result = true;
      }

      boolean v5 = result;

      for (int v6 = 0; v6 < 36; v6++) {
         ItemStack v7 = EventItemUse.player.getInventory().getStack(v6);
         if (this.m565(v7)) {
            float v8 = v7.getMiningSpeedMultiplier(blockState);
            boolean v9 = !blockState.isToolRequired() || v7.isSuitableFor(blockState);
            if (v9 && !v5 || v9 == v5 && v8 > v4) {
               v3 = v6;
               v4 = v8;
               v5 = v9;
            }
         }
      }

      return v3;
   }

   private void m560() {
      if (this.f590 >= 9 && this.f591 >= 0 && this.f591 <= 8) {

         EventItemUse.interactionManager.clickSlot(EventItemUse.player.playerScreenHandler.syncId, this.f590, this.f591, SlotActionType.SWAP, EventItemUse.player);
      }
   }

   private void m557() {
      if (EventItemUse.options.attackKey.isPressed() && this.m563() != null) {
         this.m567(false);
         if (this.f589.hasTimePassed(-3636455588860443051L + 3636455588860443111L)) {
            this.m567(true);

            this.m560();
            this.state = AutoTool.di.MINING;
         }
      } else {
         this.reset();
      }
   }

   private void m559() {
      this.m567(false);
      if (this.f589.hasTimePassed(274607535081480964L + -274607535081480904L)) {
         this.m560();
         this.m561();
         this.reset();

         
      }
   }

   private void m558() {
      BlockState v1 = this.m563();
      if (EventItemUse.options.attackKey.isPressed() && v1 != null) {
         if (this.f590 < 9) {
            int v2 = this.m564(v1);
            if (v2 != -1 && v2 < 9 && v2 != EventItemUse.player.getInventory().getSelectedSlot()) {
               this.f590 = v2;
               EventItemUse.player.getInventory().setSelectedSlot(v2);
               EventItemUse.interactionManager.syncSelectedSlot();
               
            }
         }
      } else {
         if (this.f590 < 9) {
            this.m562();
            this.reset();
         } else {
            this.f589.reset();
            this.state = AutoTool.di.PREPARE_RESTORE;
         }
      }
   }

   private boolean m565(ItemStack stack) {
      if (!stack.isEmpty()) {
         if (!stack.isDamageable()) {
            return true;
         }

         int result = stack.getMaxDamage();
         int temp1 = stack.getDamage();

         result -= temp1;

         if (result > 1) {
            return true;
         }
      }

      return false;
   }

   private void reset() {
      this.m567(true);
      this.state = AutoTool.di.IDLE;
      this.f590 = -1;
      this.f591 = -1;

      this.f592 = null;
   }

   public static boolean isSilentActive() {
      AutoTool v0 = getInstance();
      if (v0 != null && v0.isEnabled()) {

         if (v0.mode.is("Sneaky") && v0.state != AutoTool.di.IDLE) {
            return true;
         }
      }

      return false;
   }

   private void m562() {
      if (this.f591 >= 0 && this.f591 <= 8) {

         PlayerInventory result = EventItemUse.player.getInventory();

         result.setSelectedSlot(this.f591);
         EventItemUse.interactionManager.syncSelectedSlot();
      }
   }

   private void m556() {
      BlockState v1 = this.m563();
      if (v1 != null) {

         if (EventItemUse.options.attackKey.isPressed()) {
            int v2 = this.m564(v1);
            int v3 = EventItemUse.player.getInventory().getSelectedSlot();
            if (v2 != -1 && v2 != v3) {
               this.f590 = v2;
               this.f591 = v3;
               ItemStack v4 = EventItemUse.player.getInventory().getStack(v3);
               this.f592 = v4.isEmpty() ? ItemStack.EMPTY : v4.copy();
               if (v2 < 9) {
                  EventItemUse.player.getInventory().setSelectedSlot(v2);
                  EventItemUse.interactionManager.syncSelectedSlot();
                  this.state = AutoTool.di.MINING;
               } else {
                  this.f589.reset();
                  this.state = AutoTool.di.PREPARE_SWAP;
               }

               return;
            }

            return;
         }
      }
   }

   private void m567(boolean state) {
      KeyBinding[] result = new KeyBinding[]{EventItemUse.options.forwardKey, EventItemUse.options.backKey, null, null, null};

      result[2] = EventItemUse.options.leftKey;
      result[3] = EventItemUse.options.rightKey;
      result[4] = EventItemUse.options.jumpKey;
      KeyBinding[] v2 = result;
      boolean v12 = false;

      for (KeyBinding v6 : v2) {
         label29: {
            if (state) {
               Window v11 = EventItemUse.getWindow();

               if (InputUtil.isKeyPressed(v11, v6.getDefaultKey().getCode())) {
                  v12 = true;
                  break label29;
               }
            }

            v12 = false;
         }

         boolean v7 = v12;
         v6.setPressed(v7);
         
      }
   }

   public static ItemStack getVisualItem() {
      AutoTool v0 = getInstance();
      if (v0 != null && isSilentActive()) {

         return v0.f592;
      } else {

         return null;
      }
   }

   @Environment(EnvType.CLIENT)
   private static enum di {
      MINING,
      PREPARE_SWAP,
      PREPARE_RESTORE,
      IDLE;
   }
}
