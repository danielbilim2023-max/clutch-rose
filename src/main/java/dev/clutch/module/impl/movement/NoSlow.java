package dev.clutch.module.impl.movement;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.network.SequencedPacketCreator;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.consume.UseAction;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec2f;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.EntityUtil;
import dev.clutch.event.impl.EventBlockBreak;
import dev.clutch.event.impl.EventRenderModel;

import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "No Slow",
   category = Category.MOVEMENT,
   desc = "Lets you use items without slowdown"
)
@Environment(EnvType.CLIENT)
public class NoSlow extends Module {
   private int f555;
   private int f557;
   public ModeSetting type = new ModeSetting(this, "Mode", "FunTime", "Grim", "Ticks", "Normal");
   private boolean f560;
   private int f562;
   private boolean f563;
   private int f554 = 0;
   private final EntityUtil f559;
   private boolean f561;
   private boolean f558;
   private boolean f556;

   @EventTarget
   public void onSlow(EventBlockBreak e) {
      Hand v2 = EventItemUse.player.getActiveHand();
      Hand v3 = v2.equals(Hand.MAIN_HAND) ? Hand.OFF_HAND : Hand.MAIN_HAND;
      switch (e.getType()) {
         case 1:
            if (this.type.is("Normal")) {
               e.cancel();
            }

            if (this.type.is("Ticks")) {
               int[] v4 = new int[]{2, 2, 2};
               int v5 = v4[this.f555 % 2];
               if (this.f554 >= v5) {
                  e.cancel();
                  this.f554 = 0;
                  this.f555++;
               }
            }

            if (this.type.is("FunTime") && (float)this.f554 > 0.0F) {

               if ((float)EventItemUse.player.getItemUseTime() > 1.0F) {
                  boolean v12 = EventItemUse.player.getMainHandStack().getItem() instanceof CrossbowItem;
                  boolean v13 = EventItemUse.player.getOffHandStack().getItem() instanceof CrossbowItem;
                  BlockPos v6 = new BlockPos(
                     (int)Math.floor(EventItemUse.player.getX()),
                     (int)Math.floor(EventItemUse.player.getY()),
                     (int)Math.floor(EventItemUse.player.getZ())
                  );
                  BlockState v7 = EventItemUse.world.getBlockState(v6);
                  Block v8 = v7.getBlock();
                  if (v8 == Blocks.SNOW && EventItemUse.player.isOnGround()) {

                     e.cancel();
                  }

                  if (v12 || v13) {
                     e.cancel();
                  }
               }
            }

            if (this.type.is("Grim")
               && (
                  EventItemUse.player.getOffHandStack().getUseAction().equals(UseAction.NONE)
                     || EventItemUse.player.getMainHandStack().getUseAction().equals(UseAction.NONE)
               )) {
               this.interactItem(v2);
               this.interactItem(v3);
               e.cancel();
            }
      }
   }

   public void interactItem(Hand hand, Vec2f angle) {
      this.sendSequencedPacket(i -> {
         PlayerInteractItemC2SPacket var10000x = new PlayerInteractItemC2SPacket(hand, i, angle.x, angle.y);
         return var10000x;
      });

      
   }

   public void interactItem(Hand hand) {
      this.interactItem(hand, new Vec2f(EventItemUse.player.getYaw(), EventItemUse.player.getPitch()));
   }

   @Override
   public void onDisable() {
      if (this.f556 && EventItemUse.player != null) {
         this.m520(this.f557);

         EventItemUse.player.networkHandler.sendPacket(new CloseHandledScreenC2SPacket(EventItemUse.player.currentScreenHandler.syncId));
         
      }

      this.m521(true);
      this.f556 = false;
      this.f557 = -1;
      this.f558 = false;
      this.f560 = false;
      this.f561 = false;
      this.f562 = -1;
   }

   private void m521(boolean state) {
      KeyBinding[] result = new KeyBinding[]{EventItemUse.options.forwardKey, EventItemUse.options.backKey, EventItemUse.options.leftKey, null, null};

      result[3] = EventItemUse.options.rightKey;
      result[4] = EventItemUse.options.jumpKey;
      KeyBinding[] v2 = result;

      for (KeyBinding v6 : v2) {

         boolean v7 = state && InputUtil.isKeyPressed(EventItemUse.getWindow(), v6.getDefaultKey().getCode());
         v6.setPressed(v7);
      }
   }

   private void m522(int slot, boolean isRestore) {
      this.f562 = slot;
      this.f563 = isRestore;

      this.f560 = true;

      this.f561 = false;
      this.m521(false);
      this.f559.reset();
   }

   public void sendSequencedPacket(SequencedPacketCreator packetCreator) {

      EventItemUse.interactionManager.sendSequencedPacket(EventItemUse.world, packetCreator);
   }

   public NoSlow() {
      this.f555 = 0;
      this.f556 = false;
      this.f557 = -1;
      this.f558 = false;
      this.f559 = new EntityUtil();
      this.f560 = false;
      this.f561 = false;
      this.f562 = -1;
      this.f563 = false;
   }

   @EventTarget
   public void onUpdate(EventRenderModel event) {
      if (!EventItemUse.player.isUsingRiptide()) {
         if (EventItemUse.player.isUsingItem()) {

            this.f554++;
         } else {
            this.f554 = 0;
            this.f555 = 0;
         }
      }

      if (this.type.is("FunTime")) {
      }
   }

   private int m519() {
      int v1 = 0;

      while (true) {
         int temp1 = 9;

         if (v1 >= temp1) {
            for (int v5 = 9; v5 < 36; v5++) {
               if (((ItemStack)EventItemUse.player.getInventory().getMainStacks().get(v5)).getItem() instanceof CrossbowItem) {
                  return v5;
               }
            }

            return -1;
         }

         boolean result = ((ItemStack)EventItemUse.player.getInventory().getMainStacks().get(v1)).getItem() instanceof CrossbowItem;

         if (result) {
            return v1;
         }

         v1++;
      }
   }

   private void m520(int inventoryMainSlot) {

      int v2 = inventoryMainSlot < 9 ? 36 + inventoryMainSlot : inventoryMainSlot;
      if (!EventItemUse.player.isSprinting()) {

         EventItemUse.interactionManager.clickSlot(EventItemUse.player.playerScreenHandler.syncId, v2, 40, SlotActionType.SWAP, EventItemUse.player);
      }
   }

   
}
