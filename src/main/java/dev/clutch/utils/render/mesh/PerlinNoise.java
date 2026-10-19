package dev.clutch.utils.render.mesh;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

/** 3D Perlin noise + fbm (ported from the Krispy mesh core). Deterministic. */
@Environment(EnvType.CLIENT)
public final class PerlinNoise {
   private static final int[] PERM = new int[512];

   private PerlinNoise() {
   }

   public static float noise(float x, float y, float z) {
      int xi = floor(x);
      int yi = floor(y);
      int zi = floor(z);
      float xf = x - (float) xi;
      float yf = y - (float) yi;
      float zf = z - (float) zi;
      int xa = xi & 255;
      int ya = yi & 255;
      int za = zi & 255;
      float u = fade(xf);
      float v = fade(yf);
      float w = fade(zf);
      int a = PERM[xa] + ya;
      int aa = PERM[a] + za;
      int ab = PERM[a + 1] + za;
      int b = PERM[xa + 1] + ya;
      int ba = PERM[b] + za;
      int bb = PERM[b + 1] + za;
      float x1 = lerp(grad(PERM[aa], xf, yf, zf), grad(PERM[ba], xf - 1.0F, yf, zf), u);
      float x2 = lerp(grad(PERM[ab], xf, yf - 1.0F, zf), grad(PERM[bb], xf - 1.0F, yf - 1.0F, zf), u);
      float y1 = lerp(x1, x2, v);
      float x3 = lerp(grad(PERM[aa + 1], xf, yf, zf - 1.0F),
         grad(PERM[ba + 1], xf - 1.0F, yf, zf - 1.0F), u);
      float x4 = lerp(grad(PERM[ab + 1], xf, yf - 1.0F, zf - 1.0F),
         grad(PERM[bb + 1], xf - 1.0F, yf - 1.0F, zf - 1.0F), u);
      float y2 = lerp(x3, x4, v);
      return lerp(y1, y2, w);
   }

   public static float noise(float x, float y) {
      return noise(x, y, 0.37F);
   }

   public static float fbm(float x, float y, float z, int octaves) {
      float sum = 0.0F;
      float amplitude = 0.5F;
      float norm = 0.0F;
      for (int i = 0; i < octaves; i++) {
         sum += amplitude * noise(x, y, z);
         norm += amplitude;
         x = x * 2.03F + 17.1F;
         y = y * 2.03F - 4.7F;
         z = z * 2.03F + 9.3F;
         amplitude *= 0.5F;
      }
      return sum / norm;
   }

   public static float fbm(float x, float y, int octaves) {
      return fbm(x, y, 0.37F, octaves);
   }

   public static float hash(int x, int y, int z) {
      int h = x * 522133279 ^ y * 1540483477 ^ z * 668265263;
      h ^= h >>> 13;
      h *= -2048144789;
      h ^= h >>> 16;
      return (float) (h & 65535) / 65535.0F;
   }

   private static int floor(float value) {
      int i = (int) value;
      return value < (float) i ? i - 1 : i;
   }

   private static float fade(float t) {
      return t * t * t * (t * (t * 6.0F - 15.0F) + 10.0F);
   }

   private static float lerp(float a, float b, float t) {
      return a + (b - a) * t;
   }

   private static float grad(int hash, float x, float y, float z) {
      int h = hash & 15;
      float u = h < 8 ? x : y;
      float v = h < 4 ? y : (h != 12 && h != 14 ? z : x);
      return ((h & 1) == 0 ? u : -u) + ((h & 2) == 0 ? v : -v);
   }

   static {
      int[] table = new int[256];
      for (int i = 0; i < 256; i++) {
         table[i] = i;
      }
      long state = 25214903917L;
      for (int i = 255; i > 0; i--) {
         state = state * 6364136223846793005L + 1442695040888963407L;
         int j = (int) ((state >>> 33) % (long) (i + 1));
         int tmp = table[i];
         table[i] = table[j];
         table[j] = tmp;
      }
      for (int i = 0; i < 512; i++) {
         PERM[i] = table[i & 255];
      }
   }
}