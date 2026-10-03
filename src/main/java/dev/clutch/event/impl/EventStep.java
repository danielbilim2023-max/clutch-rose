package dev.clutch.event.impl;

import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.network.packet.Packet;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.misc.Qc;

@Environment(EnvType.CLIENT)
public class EventStep extends Qc {
   private EventStep.rb type;
   private Packet<?> f65;

   @Generated
   public void setPacket(Packet<?> packet) {
      this.f65 = packet;
   }

   @Generated
   public EventStep(Packet<?> packet, EventStep.rb type) {
      this.f65 = packet;
      this.type = type;
   }

   @Generated
   public Packet<?> getPacket() {

      return this.f65;
   }

   @Generated
   public void setType(EventStep.rb type) {

      this.type = type;
   }

   public boolean isSend() {

      boolean result = this.type.equals(EventStep.rb.SEND);

      return result;
   }

   @Generated
   public EventStep.rb getType() {


      return this.type;
   }

   @Environment(EnvType.CLIENT)
   public static enum rb {
      SEND,
      RECEIVE;
   }
}
