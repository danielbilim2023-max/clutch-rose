package dev.clutch.utils.misc;

import java.util.function.Supplier;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.module.Module;
import dev.clutch.auth.StrDec;
import dev.clutch.module.setting.Setting;

import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.SettingVisibility;
@Environment(EnvType.CLIENT)
public class Rf extends Setting<Boolean> {
   private Boolean f216;

   public Rf set(Boolean value) {
      Rf v2 = (Rf)super.set(value);
      this.f216 = (Boolean)super.getValue() && this.getVisible().get();

      return v2;
   }

   public Rf(String name, Boolean value) {
      super(name, value);
      this.f216 = value;
   }

   public Boolean getValue() {
      if (this.f216 == null) {
         this.f216 = (Boolean)super.getValue();
      }

      if (this.f216) {

         if (this.getVisible().get()) {
            return true;
         }
      }

      return false;
   }

   public Rf(Module parent, String name, Boolean value) {
      super(parent, name, value);
      this.f216 = value;
   }

   public static Rf SettingVisibility(String name, Boolean value) {
      Rf result = new Rf(name, value);
      return result;
   }

   public BooleanSetting onSetVisible(Runnable action) {

      Setting result = super.onSetVisible(action);

      BooleanSetting v5 = (BooleanSetting)result;

      return v5;
   }

   public Rf onAction(Runnable action) {
      Runnable temp1 = () -> {
         boolean v4x;
         label16: {
            action.run();
            if ((Boolean)super.getValue()) {
               Boolean var10001x = this.getVisible().get();

               if (var10001x) {
                  v4x = true;
                  break label16;
               }
            }

            v4x = false;
         }

         this.f216 = v4x;
      };

      Rf result = (Rf)super.onAction(temp1);

      return result;
   }

   public Rf setVisible(Supplier<Boolean> value) {
      Setting result = super.setVisible(value);
      int v2 = -787370392;

      return (Rf)result;
   }

   
}
