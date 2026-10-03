package dev.clutch.utils.misc;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.auth.StrDec;
import dev.clutch.Client;

@Environment(EnvType.CLIENT)
public abstract class Sc {
   public Sc() {
      Client.eventHandler().subscribe(this);
   }

   
}
