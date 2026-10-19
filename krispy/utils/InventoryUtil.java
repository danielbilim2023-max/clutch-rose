package krispy.utils;

import java.util.function.Predicate;
import krispy.Krispy;
import krispy.mixin.ClientPlayerInteractionManagerAccessor;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public final class InventoryUtil {
   public static void swap(int selectedSlot) {
      if (selectedSlot >= 0 && selectedSlot <= 8) {
         Krispy.mc.player.getInventory().setSelectedSlot(selectedSlot);
         ((ClientPlayerInteractionManagerAccessor)Krispy.mc.interactionManager).syncSlot();
      }
   }

   public static boolean swapStack(Predicate<ItemStack> predicate) {
      PlayerInventory getInventory = Krispy.mc.player.getInventory();

      for (int i = 0; i < 9; i++) {
         if (predicate.test(getInventory.getStack(i))) {
            getInventory.setSelectedSlot(i);
            return true;
         }
      }

      return false;
   }

   public static boolean swapItem(Predicate<Item> predicate) {
      PlayerInventory getInventory = Krispy.mc.player.getInventory();

      for (int i = 0; i < 9; i++) {
         if (predicate.test(getInventory.getStack(i).getItem())) {
            getInventory.setSelectedSlot(i);
            return true;
         }
      }

      return false;
   }

   public static boolean swap(Item item) {
      return swapItem(item2 -> item2 == item);
   }

   public static int getSlot(Item obj) {
      ScreenHandler currentScreenHandler = Krispy.mc.player.currentScreenHandler;
      if (Krispy.mc.player.currentScreenHandler instanceof GenericContainerScreenHandler) {
         int n = 0;

         for (int i = 0; i < ((GenericContainerScreenHandler)Krispy.mc.player.currentScreenHandler).getRows() * 9; i++) {
            if (currentScreenHandler.getSlot(i).getStack().getItem().equals(obj)) {
               n++;
            }
         }

         return n;
      } else {
         return 0;
      }
   }
}
