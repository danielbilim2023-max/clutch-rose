package dev.clutch.utils.media;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.auth.StrDec;

import dev.clutch.module.impl.render.InterFace;
@Environment(EnvType.CLIENT)
public interface Jr {
   void setSpeed(float v1);

   default void resetSpeed() {
      this.setSpeed(1.0F);
      int v1 = -1200704428;

      
   }

   float getSpeed();
}
