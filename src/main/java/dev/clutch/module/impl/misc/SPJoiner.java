package dev.clutch.module.impl.misc;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import dev.clutch.event.EventTarget;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.event.impl.EventTick;

@ModuleAnnotation(
   name = "SP Joiner",
   desc = "Automatically joins SpookyTime duels",
   category = Category.OTHER
)
@Environment(EnvType.CLIENT)
public class SPJoiner extends Module {
   @EventTarget
   public void onEvent(EventTick event) {
      MinecraftClient v2 = MinecraftClient.getInstance();
      if (v2.player != null) {
         Screen v3 = v2.currentScreen;
         if (v2.player.getInventory().getSelectedSlot() == 0 && v2.player.getMainHandStack().getItem() == Items.COMPASS) {
            this.toggle();
         } else {
            if (v3 instanceof HandledScreen v4) {
               ScreenHandler v5 = v4.getScreenHandler();

               for (int v6 = 0; v6 < v5.slots.size(); v6++) {
                  Object result = v5.slots.get(v6);

                  Slot v7 = (Slot)result;
                  ItemStack v8 = v7.getStack();
                  if (v8.isOf(Items.NETHERITE_SWORD)) {
                     v2.interactionManager.clickSlot(v5.syncId, v6, 0, SlotActionType.PICKUP, v2.player);
                     return;
                  }
               }
            } else {
               selectCompass();
            }
         }
      }
   }

   public static void selectCompass() {
      MinecraftClient v0 = MinecraftClient.getInstance();
      if (v0.player != null) {
         PlayerInventory v1 = v0.player.getInventory();
         int v2 = -1;

         for (int v3 = 0; v3 < 9; v3++) {
            if (v1.getStack(v3).isOf(Items.COMPASS)) {
               v2 = v3;
               break;
            }
         }

         if (v2 == -1) {
            
         } else {
            v1.setSelectedSlot(v2);
            v0.getNetworkHandler().sendPacket(new UpdateSelectedSlotC2SPacket(v2));
            v0.interactionManager.interactItem(v0.player, Hand.MAIN_HAND);
         }
      }
   }

   
}
