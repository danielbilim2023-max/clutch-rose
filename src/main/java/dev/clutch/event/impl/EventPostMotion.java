package dev.clutch.event.impl;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.misc.Rc;

@Environment(EnvType.CLIENT)
public class EventPostMotion extends Rc {
   private int key;

   public int getKey() {
      return this.key;
   }

   public void setKey(int key) {


      this.key = key;
   }

   public EventPostMotion(int key) {
      this.key = key;
   }

   
}
