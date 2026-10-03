package dev.clutch.utils.helper;

import java.util.EnumMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.auth.StrDec;

@Environment(EnvType.CLIENT)
public final class La {
   private static final float TICKS_PER_SECOND = 20.0F;
   private final Map<UUID, La.Ma> active = new ConcurrentHashMap<>();
   public static final La INSTANCE = new La();

   public void stop(UUID entity) {
      if (entity != null) {

         this.active.remove(entity);
      }
   }

   public EnumMap<Oa, float[]> poseFor(UUID entity) {
      if (entity == null) {
         return null;
      } else {
         La.Ma v2 = this.active.get(entity);
         if (v2 == null) {

            return null;
         } else {
            Ha v3 = v2.animation();
            float v4 = (float)(System.nanoTime() - v2.startNanos()) / 1.0E9F * 20.0F;
            float v5 = v3.beginTick() + v4;
            if (v5 >= v3.stopTick()) {
               if (v3.loop() && v3.endTick() > v3.beginTick()) {
                  float v6 = v3.endTick() - v3.beginTick();
                  float v7 = v3.beginTick() + (v5 - v3.beginTick()) % v6;
                  return v3.sample(v7);
               } else {
                  this.active.remove(entity);
                  return null;
               }
            } else {
               return v3.sample(v5);
            }
         }
      }
   }

   public boolean isPlaying(UUID entity) {

      return entity != null && this.active.containsKey(entity);
   }

   public void play(UUID entity, Ka definition) {
      if (entity != null && definition != null) {
         Map result = this.active;
         La.Ma temp2;
         Ha temp4 = definition.animation();

         long v5 = System.nanoTime();

         temp2 = new La.Ma(temp4, v5);
         result.put(entity, temp2);
      }
   }

   private La() {
   }

   @Environment(EnvType.CLIENT)
   private static record Ma(Ha animation, long startNanos) {      

      

      @Override
      public final String toString() {

         return "[" + "animation=" + this.animation + ", " + "startNanos=" + this.startNanos + "]";
      }

      @Override
      public final boolean equals(Object o) {
         boolean result = this == o || (o != null && this.getClass() == o.getClass() && java.util.Objects.equals(this.animation, ((La.Ma)o).animation) && java.util.Objects.equals(this.startNanos, ((La.Ma)o).startNanos));

         return result;
      }

      public Ha animation() {
         int v1 = -1455560140;
         return this.animation;
      }

      public long startNanos() {

         return this.startNanos;
      }

      
   }
}
