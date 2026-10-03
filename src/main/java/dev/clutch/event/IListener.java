package dev.clutch.event;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.auth.StrDec;

import dev.clutch.module.impl.render.InterFace;
@Environment(EnvType.CLIENT)
public interface IListener {
   boolean isCancelled();

   default void cancel() {
      this.setCancelled(true);


      
   }

   void setCancelled(boolean v1);
}
