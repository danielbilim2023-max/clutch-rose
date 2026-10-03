package dev.clutch.utils.misc;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.auth.StrDec;
import dev.clutch.Client;

@Environment(EnvType.CLIENT)
public class Rc {
   public String getName() {
      return this.getClass().getSimpleName().toLowerCase();
   }

   public void hook() {
      Client.eventHandler().post(this);
   }

   
}
