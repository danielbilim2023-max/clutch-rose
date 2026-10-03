package dev.clutch.event.impl;

import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.misc.Qc;

@Environment(EnvType.CLIENT)
public class EventRender3D extends Qc {
   private int f74;
   private boolean f75;
   private boolean f76;

   @Generated
   public void setModifySensitivity(boolean modifySensitivity) {

      this.f76 = modifySensitivity;
      
   }

   @Generated
   public void setFov(int fov) {
      this.f74 = fov;
   }

   @Generated
   public boolean isModifySensitivity() {

      return this.f76;
   }

   @Generated
   public void setOverrideSprint(boolean overrideSprint) {

      this.f75 = overrideSprint;
   }

   @Generated
   public boolean isOverrideSprint() {
      return this.f75;
   }

   @Generated
   public int getFov() {
      return this.f74;
   }

   
}
