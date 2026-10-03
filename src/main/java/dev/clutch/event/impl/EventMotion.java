package dev.clutch.event.impl;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.misc.Qc;

@Environment(EnvType.CLIENT)
public class EventMotion extends Qc {
   private final MatrixStack f78;
   private final float f79;
   private final EventMotion.bc f77;

   public MatrixStack getMatrices() {
      return this.f78;
   }

   public EventMotion(EventMotion.bc phase, MatrixStack matrices, float tickDelta) {
      this.f77 = phase;
      this.f78 = matrices;
      this.f79 = tickDelta;
   }

   public EventMotion.bc getPhase() {

      return this.f77;
   }

   public float getTickDelta() {

      return this.f79;
   }

   @Environment(EnvType.CLIENT)
   public static enum bc {
      POST,
      PRE;
   }
}
