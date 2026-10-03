package dev.clutch.event.impl;

import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.math.Vec3d;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.misc.Rc;

@Environment(EnvType.CLIENT)
public class EventSendPacket extends Rc {
   private Vec3d f60;

   @Generated
   public Vec3d getPos() {

      return this.f60;
   }

   @Generated
   public void setPos(Vec3d pos) {

      this.f60 = pos;
   }

   @Generated
   public EventSendPacket(Vec3d pos) {
      this.f60 = pos;
   }

   
}
