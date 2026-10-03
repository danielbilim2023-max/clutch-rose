package dev.clutch.event.impl;

import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.misc.Qc;

@Environment(EnvType.CLIENT)
public class EventBlockBreak extends Qc {
   byte type;

   @Generated
   public EventBlockBreak(byte type) {
      this.type = type;
   }

   @Generated
   public void setType(byte type) {
      this.type = type;
      
   }

   @Generated
   public byte getType() {

      return this.type;
   }

   
}
