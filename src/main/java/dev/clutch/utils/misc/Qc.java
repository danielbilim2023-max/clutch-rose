package dev.clutch.utils.misc;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.event.IListener;
import dev.clutch.auth.StrDec;

@Environment(EnvType.CLIENT)
public class Qc extends Rc implements IListener {
   private boolean f104;

   @Override
   public boolean isCancelled() {
      return this.f104;
   }

   @Override
   public void cancel() {
      IListener.super.cancel();
   }

   @Override
   public void setCancelled(boolean cancelled) {
      this.f104 = cancelled;

      
   }

   
}
