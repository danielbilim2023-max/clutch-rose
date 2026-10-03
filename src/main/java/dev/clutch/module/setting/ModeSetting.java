package dev.clutch.module.setting;

import java.util.List;
import java.util.function.Supplier;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.module.Module;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.animation.satoshi.Animation;
import dev.clutch.utils.animation.satoshi.ep;
import dev.clutch.module.setting.Setting;

@Environment(EnvType.CLIENT)
public class ModeSetting extends Setting<String> {
   public List<String> values;
   public Animation animation = new ep(300, 1.0);
   public Animation animation2 = new ep(300, 1.0);
   public boolean opened;
   public Animation animation3 = new ep(300, 1.0);
   private String f221;

   public ModeSetting(Module parent, String name, String... values) {
      super(parent, name, values[0]);
      this.values = List.of(values);
      this.set(values[0]);
      this.f221 = values[0];
   }

   public boolean is(String value) {
      if (this.getValue().equalsIgnoreCase(value)) {

         if (this.getVisible().get()) {
            return true;
         }
      }

      return false;
   }

   public String getValue() {
      if (this.f221 == null) {
         this.f221 = (String)super.getValue();
      }

      return this.f221;
   }

   public ModeSetting set(String value) {

      ModeSetting v2 = (ModeSetting)super.set(value);
      this.f221 = (String)super.getValue();
      return v2;
   }

   public ModeSetting onAction(Runnable action) {
      Setting result = super.onAction(() -> {
         action.run();

         this.f221 = (String)super.getValue();
         
      });

      return (ModeSetting)result;
   }

   public ModeSetting setVisible(Supplier<Boolean> value) {
      ModeSetting result = (ModeSetting)super.setVisible(value);


      return result;
   }

   public ModeSetting onSetVisible(Runnable action) {

      ModeSetting result = (ModeSetting)super.onSetVisible(action);

      return result;
   }

   public int getValueIndex() {
      int v1 = 0;

      for (String v3 : this.values) {
         if (v3.equalsIgnoreCase(this.getValue())) {
            return v1;
         }

         v1++;
      }

      return 0;
   }

   
}
