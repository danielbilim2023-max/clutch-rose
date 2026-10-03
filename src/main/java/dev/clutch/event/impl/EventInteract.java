package dev.clutch.event.impl;

import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.misc.Qc;

@Environment(EnvType.CLIENT)
public class EventInteract extends Qc {
   private float yaw;
   private float f103;
   private float pitch;

   @Generated
   public float getPitch() {

      return this.pitch;
   }

   @Generated
   public void setBodyaw(float bodyaw) {
      this.f103 = bodyaw;
      
   }

   @Generated
   public void setYaw(float yaw) {
      this.yaw = yaw;
   }

   @Generated
   public void setPitch(float pitch) {

      this.pitch = pitch;
   }

   @Generated
   public float getYaw() {
      return this.yaw;
   }

   @Generated
   public EventInteract(float yaw, float pitch, float bodyaw) {
      this.yaw = yaw;
      this.pitch = pitch;
      this.f103 = bodyaw;
   }

   @Generated
   public float getBodyaw() {
      return this.f103;
   }

   
}
