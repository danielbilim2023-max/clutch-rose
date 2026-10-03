package dev.clutch.event.impl;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.misc.Rc;

@Environment(EnvType.CLIENT)
public class EventRaytrace extends Rc {
   public float pitch;
   public float partialTicks;
   public float yaw;

   public void setYaw(float yaw) {
      this.yaw = yaw;
   }

   public float getPartialTicks() {

      return this.partialTicks;
   }

   public void setPitch(float pitch) {

      this.pitch = pitch;
   }

   public void setPartialTicks(float partialTicks) {

      this.partialTicks = partialTicks;
   }

   public float getYaw() {


      return this.yaw;
   }

   public EventRaytrace(float yaw, float pitch, float partialTicks) {
      this.yaw = yaw;
      this.pitch = pitch;
      this.partialTicks = partialTicks;
   }

   public float getPitch() {
      return this.pitch;
   }

   
}
