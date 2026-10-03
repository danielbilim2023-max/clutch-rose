package dev.clutch.utils;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.auth.StrDec;

@Environment(EnvType.CLIENT)
public class Cq {
   public static <T extends Number> T lerp(T input, T target, double step) {
      double v4 = input.doubleValue();
      double v6 = target.doubleValue();
      double temp1 = step * (v6 - v4);

      double v8 = v4 + temp1;
      if (input instanceof Integer) {
         long result = Math.round(v8);

         return (T)Integer.valueOf((int)result);
      } else if (input instanceof Double) {
         return (T)Double.valueOf(v8);
      } else if (input instanceof Float) {
         return (T)Float.valueOf((float)v8);
      } else if (input instanceof Long) {
         return (T)Long.valueOf(Math.round(v8));
      } else if (input instanceof Short) {
         return (T)Short.valueOf((short)((int)Math.round(v8)));
      } else if (input instanceof Byte) {
         return (T)Byte.valueOf((byte)((int)Math.round(v8)));
      } else {
         String v10 = input.getClass().getSimpleName();
         throw new IllegalArgumentException("Unsupported type: " + v10);
      }
   }

   
}
