package dev.clutch.module.impl.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import java.io.InputStream;

/** Baked CS:GO karambit, loaded from assets/clutch/karambit.bin. */
@Environment(EnvType.CLIENT)
public final class KarambitMesh {
   private KarambitMesh() {}

   private static float[][] cache;

   public static float[][] get() {
      if (cache != null) return cache;
      try (InputStream in = KarambitMesh.class.getResourceAsStream("/assets/clutch/karambit.bin")) {
         if (in == null) {
            // log output disabled
            return KnifeMeshes.KARAMBIT_REAL;
         }
         byte[] head = in.readNBytes(4);
         if (head.length < 4) {
            // log output disabled
            return KnifeMeshes.KARAMBIT_REAL;
         }
         int n = (head[0] & 255) | ((head[1] & 255) << 8) | ((head[2] & 255) << 16) | ((head[3] & 255) << 24);
         if (n <= 0 || n > 20000) {
            // log output disabled
            return KnifeMeshes.KARAMBIT_REAL;
         }
         byte[] buf = in.readNBytes(n * 39);
         if (buf.length < n * 39) {
            // log output disabled
            return KnifeMeshes.KARAMBIT_REAL;
         }
         float[][] out = new float[n][];
         int o = 0;
         for (int i = 0; i < n; i++) {
            float x1 = bits(buf, o); float y1 = bits(buf, o + 4); float z1 = bits(buf, o + 8);
            float x2 = bits(buf, o + 12); float y2 = bits(buf, o + 16); float z2 = bits(buf, o + 20);
            float x3 = bits(buf, o + 24); float y3 = bits(buf, o + 28); float z3 = bits(buf, o + 32);
            int r = buf[o + 36] & 255; int g = buf[o + 37] & 255; int b = buf[o + 38] & 255;
            out[i] = new float[]{x1, y1, z1, x2, y2, z2, x3, y3, z3, r, g, b};
            o += 39;
         }
         // log output disabled
         cache = out;
         return out;
      } catch (Throwable e) {
         // log output disabled
         return KnifeMeshes.KARAMBIT_REAL;
      }
   }

   private static float bits(byte[] buf, int o) {
      int v = (buf[o] & 255) | ((buf[o + 1] & 255) << 8) | ((buf[o + 2] & 255) << 16) | ((buf[o + 3] & 255) << 24);
      return Float.intBitsToFloat(v);
   }
}
