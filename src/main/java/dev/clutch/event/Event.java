package dev.clutch.event;

import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.Entity;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.misc.Qc;

@Environment(EnvType.CLIENT)
public class Event extends Qc {
   private Entity f59;

   @Generated
   public Event(Entity target) {
      this.f59 = target;
   }

   @Generated
   public void setTarget(Entity target) {
      this.f59 = target;

      
   }

   @Generated
   public Entity getTarget() {

      return this.f59;
   }

   
}
