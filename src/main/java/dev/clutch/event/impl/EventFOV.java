package dev.clutch.event.impl;

import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.misc.Qc;

@Environment(EnvType.CLIENT)
public class EventFOV extends Qc {
   private float f102;

   @Generated
   public void setAnimation(float animation) {
      this.f102 = animation;

      
   }

   @Generated
   public float getAnimation() {
      return this.f102;
   }

   
}
