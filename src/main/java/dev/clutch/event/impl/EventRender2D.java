package dev.clutch.event.impl;

import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.misc.Qc;

@Environment(EnvType.CLIENT)
public class EventRender2D extends Qc {
   private float f73;
   private int color;

   @Generated
   public float getDistance() {

      return this.f73;
   }

   @Generated
   public void setDistance(float distance) {
      this.f73 = distance;

      
   }

   @Generated
   public int getColor() {
      return this.color;
   }

   @Generated
   public void setColor(int color) {

      this.color = color;
   }

   
}
