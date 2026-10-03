package dev.clutch.module.impl.misc;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import dev.clutch.event.EventTarget;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.event.impl.EventRenderModel;

import dev.clutch.command.Command;
@ModuleAnnotation(
   name = "Auto Resell",
   desc = "Made by Akar; may only work by sheer luck",
   category = Category.OTHER
)
@Environment(EnvType.CLIENT)
public class AutoResell extends Module {
   private static final int OPEN_TIMEOUT_TICKS = 100;
   private AutoResell.zl state = AutoResell.zl.IDLE;
   private int f938;
   private static final int TICK_DELAY = 6;
   private int f937;
   private int f939;
   private static final int PERIOD_TICKS = 1200;

   private String m1207(ItemStack stack) {
      StringBuilder v2 = new StringBuilder(this.m1208(stack.getName().getString()));
      LoreComponent v3 = (LoreComponent)stack.getComponents().get(DataComponentTypes.LORE);
      if (v3 != null) {
         for (Text v5 : v3.lines()) {

            v2.append((char)(32)).append(this.m1208(v5.getString()));
         }
      }

      return v2.toString();
   }

   @Override
   protected void onDisable() {
      this.state = AutoResell.zl.IDLE;
      this.f937 = 0;

      this.f938 = 0;
      this.f939 = 0;
   }

   private void m1202() {
      if (EventItemUse.currentScreen instanceof GenericContainerScreen v1) {
         GenericContainerScreenHandler v5 = (GenericContainerScreenHandler)v1.getScreenHandler();
         int v3 = this.m1205(v5);

         if (v3 < 0) {
            this.f938 = 6;
         } else {
            EventItemUse.interactionManager.clickSlot(v5.syncId, v3, 0, SlotActionType.PICKUP, EventItemUse.player);
            this.state = AutoResell.zl.CLOSE;
            this.f938 = 6;
         }
      } else {
         this.state = AutoResell.zl.OPEN_AH;
         this.f938 = 6;
      }
   }

   @Override
   protected void onEnable() {
      this.m1199();
      
   }

   private void m1209(String command) {
      ClientPlayNetworkHandler result = EventItemUse.player.networkHandler;
      String temp1;
      if (command.startsWith("/")) {

         temp1 = command.substring(1);
      } else {
         temp1 = command;
      }

      result.sendChatCommand(temp1);
   }

   private int m1205(GenericContainerScreenHandler handler) {
      int v2 = handler.getRows() * (9);
      int v3 = 0;

      while (true) {

         if (v3 >= v2) {
            return this.m1206(handler, "relist items");
         }

         Slot v4 = handler.getSlot(v3);
         if (v4.hasStack()) {
            ItemStack v5 = v4.getStack();
            String v6 = this.m1207(v5);
            if (v5.getItem() == Items.CLOCK && v6.contains("relist")) {
               return v3;
            }
         }

         v3++;
      }
   }

   private int m1206(GenericContainerScreenHandler handler, String needle) {
      int v3 = handler.getRows() * (9);

      for (int v4 = 0; v4 < v3; v4++) {

         Slot result = handler.getSlot(v4);

         Slot v5 = result;
         if (v5.hasStack() && this.m1207(v5.getStack()).contains(needle)) {
            return v4;
         }
      }

      return -1;
   }

   private String m1208(String text) {
      String result;
      if (text == null) {
         result = "";
      } else {
         result = text.replaceAll("§.", "");

         result = result.trim().toLowerCase();
      }

      return result;
   }

   private void m1199() {
      if (EventItemUse.player == null) {

         this.state = AutoResell.zl.IDLE;
      } else {
         if (EventItemUse.currentScreen != null) {
            EventItemUse.player.closeHandledScreen();
            
         }

         this.m1209("ah");
         this.state = AutoResell.zl.OPEN_AH;
         this.f939 = 0;
         this.f938 = 20;
      }
   }

   private void m1203() {
      if (EventItemUse.currentScreen != null) {

         EventItemUse.player.closeHandledScreen();
      }

      this.state = AutoResell.zl.IDLE;
      this.f937 = 1200;
      this.f938 = 0;
      this.f939 = 0;
   }

   private int m1204(GenericContainerScreenHandler handler) {
      int v2 = handler.getRows() * (9);

      for (int v3 = 0; v3 < v2; v3++) {

         Slot v4 = handler.getSlot(v3);
         if (v4.hasStack() && v4.getStack().getItem() == Items.ENDER_CHEST) {
            return v3;
         }
      }

      return this.m1206(handler, "storage");
   }

   private void m1201() {
      if (EventItemUse.currentScreen instanceof GenericContainerScreen v1) {
         GenericContainerScreenHandler v7 = (GenericContainerScreenHandler)v1.getScreenHandler();

         if (this.m1205(v7) >= 0) {
            this.state = AutoResell.zl.CLICK_RELIST;
            this.f938 = 2;
         } else {
            int v3 = this.m1204(v7);
            if (v3 < 0) {
               this.f938 = 6;
            } else {
               EventItemUse.interactionManager.clickSlot(v7.syncId, v3, 0, SlotActionType.PICKUP, EventItemUse.player);
               this.state = AutoResell.zl.CLICK_RELIST;
               this.f938 = 8;
            }
         }
      } else {
         this.state = AutoResell.zl.OPEN_AH;
         this.f938 = 6;
      }
   }

   private void m1198() {
      if (this.f937 > 0) {
         int temp1 = this.f937 - 1;

         this.f937 = temp1;
      } else {
         this.m1199();
      }
   }

   @EventTarget
   public void onTick(EventRenderModel event) {
      if (EventItemUse.player != null && EventItemUse.world != null && EventItemUse.interactionManager != null) {
         if (this.f938 > 0) {
            this.f938--;
         } else {
            switch (this.state) {
               case CLICK_STORAGE:
                  this.m1198();
                  break;
               case CLICK_RELIST:
                  this.m1200();
                  break;
               case IDLE:
                  this.m1201();
                  break;
               case OPEN_AH:
                  this.m1202();
                  break;
               case CLOSE:
                  this.m1203();
            }
         }
      }
   }

   private void m1200() {
      if (EventItemUse.currentScreen instanceof GenericContainerScreen) {
         this.f939 = 0;
         this.state = AutoResell.zl.CLICK_STORAGE;
         this.f938 = 2;
      } else if (++this.f939 >= 100) {
         this.m1209("ah");

         this.f939 = 0;
         this.f938 = 20;
      } else {
         this.f938 = 6;
      }
   }

   @Environment(EnvType.CLIENT)
   private static enum zl {
      CLICK_STORAGE,
      CLICK_RELIST,
      IDLE,
      OPEN_AH,
      CLOSE;
   }
}
