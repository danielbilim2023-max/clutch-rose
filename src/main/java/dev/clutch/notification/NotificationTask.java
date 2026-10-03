package dev.clutch.notification;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.auth.StrDec;
import dev.clutch.screen.GuiSettingElement;
import dev.clutch.screen.GuiCheckBox;
import dev.clutch.screen.GuiColorPicker;
import dev.clutch.screen.GuiKeybind;

import dev.clutch.screen.Ro;
@Environment(EnvType.CLIENT)
public final class NotificationTask {
   private static final Ro[] ALL = new Ro[]{GuiCheckBox.getInstance(), GuiColorPicker.getInstance(), GuiSettingElement.getInstance(), GuiKeybind.getInstance()};

   public static void closeAll() {
      Ro[] v0 = all();

      for (Ro v3 : v0) {
         if (v3.isActive()) {

            v3.closeFromMenuRemoval();
         }
      }
   }

   public static Ro[] all() {

      return ALL;
   }

   public static boolean anyActive() {
      Ro result = active();

      return result != null;
   }

   public static Ro active() {
      Ro[] v0 = ALL;

      int v1 = v0.length;
      int v2 = 0;

      while (v2 < v1) {
         Ro v3 = v0[v2];
         if (v3.isActive()) {
            return v3;
         }

         v2++;
         
      }

      return null;
   }

   private NotificationTask() {
   }

   
}
