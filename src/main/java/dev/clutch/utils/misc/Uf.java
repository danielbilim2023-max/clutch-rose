package dev.clutch.utils.misc;

import java.util.function.Supplier;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.module.Module;
import dev.clutch.auth.StrDec;
import dev.clutch.module.setting.Setting;

@Environment(EnvType.CLIENT)
public class Uf extends Setting<String> {
   public String getValue() {

      String result = (String)super.getValue();

      return result;
   }

   public Uf onSetVisible(Runnable action) {
      return (Uf)super.onSetVisible(action);
   }

   public Uf onAction(Runnable action) {
      Uf result = (Uf)super.onAction(action);

      return result;
   }

   public Uf setVisible(Supplier<Boolean> value) {

      return (Uf)super.setVisible(value);
   }

   public Uf(Module parent, String name) {
      super(parent, name, "");
   }

   
}
