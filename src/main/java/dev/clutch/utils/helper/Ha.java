package dev.clutch.utils.helper;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import java.util.Map.Entry;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.auth.StrDec;

@Environment(EnvType.CLIENT)
public final class Ha {
   private final String displayName;
   private final boolean f11;
   private final float beginTick;
   private final String id;
   private final float stopTick;
   private final Map<Oa, Map<Fa, NavigableMap<Float, Ha.Ja>>> f12;
   private final float endTick;

   public boolean loop() {
      int v1 = -41066547;

      return this.f11;
   }

   public String displayName() {
      int v1 = -2132942944;

      return this.displayName;
   }

   public EnumMap<Oa, float[]> sample(float tick) {
      EnumMap<Oa, float[]> v2 = new EnumMap<>(Oa.class);

      for (Entry<Oa, Map<Fa, NavigableMap<Float, Ha.Ja>>> v4 : this.f12.entrySet()) {
         float[] v5 = new float[Fa.values().length];
         Arrays.fill(v5, Float.NaN);
         boolean v6 = false;

         for (Entry<Fa, NavigableMap<Float, Ha.Ja>> v8 : v4.getValue().entrySet()) {

            float v9 = m69((NavigableMap<Float, Ha.Ja>)v8.getValue(), tick);
            if (!Float.isNaN(v9)) {
               v5[((Fa)v8.getKey()).ordinal()] = v9;
               v6 = true;
               
            }
         }

         if (v6) {
            v2.put((Oa)v4.getKey(), v5);
         }
      }

      return v2;
   }

   public float stopTick() {

      return this.stopTick;
   }

   public float beginTick() {
      return this.beginTick;
   }

   public String id() {

      return this.id;
   }

   public float durationTicks() {
      int v1 = -1192280453;
      int temp1 = v1 * (v1 + 1);
      int v2 = 510922596;

      return this.stopTick;
   }

   public float endTick() {

      return this.endTick;
   }

   Ha(String id, String displayName, float beginTick, float endTick, float stopTick, boolean loop, Map<Oa, Map<Fa, NavigableMap<Float, Ha.Ja>>> channels) {
      this.id = id;
      this.displayName = displayName;
      this.beginTick = beginTick;
      this.endTick = Math.max(endTick, beginTick + 1.0F);
      this.stopTick = Math.max(stopTick, this.endTick);
      this.f11 = loop;
      this.f12 = channels;
   }

   private static float m69(NavigableMap<Float, Ha.Ja> channel, float tick) {
      if (channel.isEmpty()) {
         return Float.NaN;
      } else {
         Entry v2 = channel.floorEntry(tick);
         Entry v3 = channel.ceilingEntry(tick);
         if (v2 == null) {
            return ((Ha.Ja)v3.getValue()).value();
         } else if (v3 != null && !((Float)v3.getKey()).equals(v2.getKey())) {
            Ha.Ja v4 = (Ha.Ja)v2.getValue();
            Ha.Ja v5 = (Ha.Ja)v3.getValue();
            float v6 = v5.tick() - v4.tick();
            if (v6 <= 1.0E-4F) {
               return v5.value();
            } else {
               float v7 = (tick - v4.tick()) / v6;
               float v8 = v5.easingIn().apply(v7);
               float result = v4.value();
               float temp1 = v5.value() - v4.value();

               return result + temp1 * v8;
            }
         } else {
            return ((Ha.Ja)v2.getValue()).value();
         }
      }
   }

   @Environment(EnvType.CLIENT)
   static final class Ia {
      private final Map<Oa, Map<Fa, TreeMap<Float, Ha.Ja>>> f9 = new EnumMap<>(Oa.class);

      void put(Oa part, Fa axis, float tick, float value, Ga easingIn) {

         this.f9.computeIfAbsent(part, ignored -> new EnumMap<>(Fa.class)).computeIfAbsent(axis, ignored -> {
            TreeMap result = new TreeMap();
            int v1 = -937866060;

            return result;
         }).put(tick, new Ha.Ja(tick, value, easingIn));
      }

      Map<Oa, Map<Fa, NavigableMap<Float, Ha.Ja>>> build() {
         EnumMap v1 = new EnumMap<>(Oa.class);
         Iterator v2 = this.f9.entrySet().iterator();

         while (v2.hasNext()) {

            Entry v3 = (Entry)v2.next();
            EnumMap v4 = new EnumMap<>(Fa.class);
            v4.putAll((Map)v3.getValue());
            v1.put((Oa)v3.getKey(), v4);
         }

         return v1;
      }

      
   }

   @Environment(EnvType.CLIENT)
   public static record Ja(float tick, float value, Ga easingIn) {      

      

      public Ga easingIn() {
         int v1 = 892597678;
         return this.easingIn;
      }

      public float value() {
         int v1 = 1577130551;

         return this.value;
      }

      public float tick() {

         return this.tick;
      }

      @Override
      public final String toString() {
         String result = "[" + "tick=" + this.tick + ", " + "value=" + this.value + ", " + "easingIn=" + this.easingIn + "]";

         return result;
      }

      
   }
}
