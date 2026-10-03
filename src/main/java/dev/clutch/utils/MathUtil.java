package dev.clutch.utils;

import java.util.stream.IntStream;
import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.IMinecraft;

@Environment(EnvType.CLIENT)
public final class MathUtil implements IMinecraft {
   public static void inventorySwapClick(Item item, boolean rotation) {
      if (EventItemUse.player != null && EventItemUse.interactionManager != null) {
         int v2 = getItemIndex(item);
         if (v2 != -1) {
            int v3 = EventItemUse.player.getInventory().getSelectedSlot();
            if (v2 < 9) {
               if (v2 != v3) {
                  EventItemUse.player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(v2));
               }

               EventItemUse.player
                  .networkHandler
                  .sendPacket(new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, 0, EventItemUse.player.getYaw(), EventItemUse.player.getPitch()));
               if (v2 != v3) {
                  EventItemUse.player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(v3));
               }
            } else {
               EventItemUse.interactionManager.clickSlot(EventItemUse.player.currentScreenHandler.syncId, v2, v3, SlotActionType.SWAP, EventItemUse.player);
               EventItemUse.player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(v3));
               EventItemUse.player
                  .networkHandler
                  .sendPacket(new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, 0, EventItemUse.player.getYaw(), EventItemUse.player.getPitch()));
               EventItemUse.player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(v3));

               EventItemUse.interactionManager.clickSlot(EventItemUse.player.currentScreenHandler.syncId, v2, v3, SlotActionType.SWAP, EventItemUse.player);
            }
         }
      }
   }

   public static void addTaskWithLock(Runnable task, long delayMs) {
      if (EventItemUse.player != null) {

         m1590(false);
         new Thread(() -> {
            try {
               Thread.sleep(-9137304614631527004L + 9137304614631527034L);

               EventItemUse.execute(() -> {
                  if (task != null) {

                     task.run();
                     int v2 = -1670196287;

                     
                  }
               });
               Thread.sleep(delayMs);
               EventItemUse.execute(() -> {
                  m1590(true);
                  
               });
            } catch (InterruptedException v7) {
               v7.printStackTrace();
               EventItemUse.execute(() -> {
                  m1590(true);
                  
               });
            }
         }).start();
      }
   }

   @Generated
   private MathUtil() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   public static int find(Item item) {
      int v1 = -1;

      for (int v2 = 0; v2 < 36; v2++) {
         ItemStack v3 = EventItemUse.player.getInventory().getStack(v2);
         if (!v3.isEmpty() && v3.getItem() == item) {

            v1 = v2;
            break;
         }
      }

      if (v1 < 9 && v1 != -1) {
         v1 += 36;
      }

      return v1;
   }

   public static boolean doesHotbarHaveItem(Item item) {
      if (EventItemUse.player == null) {
         return false;
      } else {
         int v2 = -1991707122;
         for (int v1 = 0; v1 < 9; v1++) {
            if (EventItemUse.player.getInventory().getStack(v1).getItem() == item) {

               return true;
            }
         }

         return false;
      }
   }

   public static int getItemIndex(Item item) {
      if (EventItemUse.player == null) {
         return -1;
      } else {
         for (int v1 = 0; v1 < EventItemUse.player.getInventory().size(); v1++) {

            if (EventItemUse.player.getInventory().getStack(v1).getItem() == item) {
               return v1;
            }
         }

         return -1;
      }
   }

   private static void m1590(boolean state) {
      KeyBinding[] result = new KeyBinding[6];
      result[0] = EventItemUse.options.forwardKey;

      result[1] = EventItemUse.options.backKey;
      result[2] = EventItemUse.options.leftKey;
      result[3] = EventItemUse.options.rightKey;

      result[4] = EventItemUse.options.jumpKey;
      result[5] = EventItemUse.options.sprintKey;
      KeyBinding[] v1 = result;
      long v2 = EventItemUse.getWindow().getHandle();

      for (KeyBinding v7 : v1) {
         boolean v12;
         if (state && InputUtil.isKeyPressed(EventItemUse.getWindow(), v7.getDefaultKey().getCode())) {
            v12 = true;
         } else {
            v12 = false;
            
         }

         boolean v8 = v12;
         v7.setPressed(v8);
      }
   }

   public static int find(Item item, boolean ignoreEnchanted, boolean onlyEnchanted) {
      int v3 = -1;
      if (onlyEnchanted) {
         for (int v4 = 0; v4 < 36; v4++) {
            PlayerInventory result = EventItemUse.player.getInventory();

            ItemStack v5 = result.getStack(v4);
            if (!v5.isEmpty() && v5.getItem() == item && v5.hasEnchantments()) {
               v3 = v4;
               break;
            }
         }
      } else {

         for (int v9 = 0; v9 < 36; v9++) {
            ItemStack v11 = EventItemUse.player.getInventory().getStack(v9);
            if (!v11.isEmpty() && v11.getItem() == item && !v11.hasEnchantments()) {
               v3 = v9;
               break;
            }
         }

         if (v3 == -1 && !ignoreEnchanted) {
            for (int v10 = 0; v10 < 36; v10++) {
               ItemStack v12 = EventItemUse.player.getInventory().getStack(v10);
               if (!v12.isEmpty()) {

                  if (v12.getItem() == item) {
                     v3 = v10;
                     break;
                  }
               }
            }
         }
      }

      if (v3 < 9 && v3 != -1) {
         v3 += 36;
      }

      return v3;
   }

   public static int find(Item item, boolean ignoreEnchanted) {

      return find(item, ignoreEnchanted, false);
   }

   public static int getItemInHotBar(Item item) {
      return IntStream.range(0, 9).filter(i -> {
         Item result = EventItemUse.player.getInventory().getStack(i).getItem();

         return result.equals(item);
      }).findFirst().orElse(-1);
   }

   
}
