package dev.clutch.ui.mac;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

/**
 * Deterministic value noise used by the animated wallpaper modes. Pure maths,
 * no allocation: hash-based lattices, smooth interpolation and fractal sums.
 */
@Environment(EnvType.CLIENT)
public final class MacNoise {
    private MacNoise() {}

    private static final int[] PERM = new int[512];

    static {
        // Classic Ken Perlin reference permutation, deterministic so every launch
        // produces the same wallpaper motion.
        int[] base = {
            151, 160, 137, 91, 90, 15, 131, 13, 201, 95, 96, 53, 194, 233, 7, 225, 140, 36, 103, 30, 69, 142,
            8, 99, 37, 240, 21, 10, 23, 190, 6, 148, 247, 120, 234, 75, 0, 26, 197, 62, 94, 252, 219, 203,
            117, 35, 11, 32, 57, 177, 33, 88, 237, 149, 56, 87, 174, 20, 125, 136, 171, 168, 68, 175, 74, 165,
            71, 134, 139, 48, 27, 166, 77, 146, 158, 231, 83, 111, 229, 122, 60, 211, 133, 230, 220, 105, 92,
            41, 55, 46, 245, 40, 244, 102, 143, 54, 65, 25, 63, 161, 1, 216, 80, 73, 209, 76, 132, 187, 208, 89,
            18, 169, 200, 196, 135, 130, 116, 188, 159, 86, 164, 100, 109, 198, 173, 186, 3, 64, 52, 217, 226,
            250, 124, 123, 5, 202, 38, 147, 118, 126, 255, 82, 85, 212, 207, 206, 59, 227, 47, 16, 58, 17, 182,
            189, 28, 42, 223, 183, 170, 213, 119, 248, 152, 2, 44, 154, 163, 70, 221, 153, 101, 155, 167, 43,
            172, 9, 129, 22, 39, 253, 19, 98, 108, 110, 79, 113, 224, 232, 178, 185, 112, 104, 218, 246, 97, 228,
            251, 34, 242, 193, 238, 210, 144, 12, 191, 179, 162, 241, 81, 51, 145, 235, 249, 14, 239, 107, 49,
            192, 214, 31, 181, 199, 106, 157, 184, 84, 204, 176, 115, 121, 50, 45, 127, 4, 150, 254, 138, 236,
            205, 93, 222, 114, 67, 29, 24, 72, 243, 141, 128, 195, 78, 66, 215, 61, 156, 180
        };
        for (int i = 0; i < 256; i++) {
            PERM[i] = base[i & 255];
            PERM[i + 256] = base[i & 255];
        }
    }

    public static float fade(float t) {
        return t * t * t * (t * (t * 6.0F - 15.0F) + 10.0F);
    }

    public static float lerp(float a, float b, float t) {
        return a + (b - a) * t;
    }

    private static float grad(int hash, float x, float y) {
        int h = hash & 7;
        float u = h < 4 ? x : y;
        float v = h < 4 ? y : x;
        return ((h & 1) == 0 ? u : -u) + ((h & 2) == 0 ? v : -v);
    }

    /** Classic 2D Perlin noise in roughly [-1, 1]. */
    public static float perlin(float x, float y) {
        int xi = (int) Math.floor(x) & 255;
        int yi = (int) Math.floor(y) & 255;
        float xf = x - (float) Math.floor(x);
        float yf = y - (float) Math.floor(y);
        float u = fade(xf);
        float v = fade(yf);
        int aa = PERM[PERM[xi] + yi];
        int ab = PERM[PERM[xi] + yi + 1];
        int ba = PERM[PERM[xi + 1] + yi];
        int bb = PERM[PERM[xi + 1] + yi + 1];
        float x1 = lerp(grad(aa, xf, yf), grad(ba, xf - 1.0F, yf), u);
        float x2 = lerp(grad(ab, xf, yf - 1.0F), grad(bb, xf - 1.0F, yf - 1.0F), u);
        return lerp(x1, x2, v);
    }

    /** Simple value noise in [0, 1]. */
    public static float value(float x, float y) {
        return perlin(x, y) * 0.5F + 0.5F;
    }

    /** Fractal Brownian motion (sum of octaves). */
    public static float fbm(float x, float y, int octaves, float lacunarity, float gain) {
        float sum = 0.0F;
        float amplitude = 0.5F;
        float frequency = 1.0F;
        float norm = 0.0F;
        for (int i = 0; i < octaves; i++) {
            sum += perlin(x * frequency, y * frequency) * amplitude;
            norm += amplitude;
            frequency *= lacunarity;
            amplitude *= gain;
        }
        return norm <= 0.0F ? 0.0F : sum / norm;
    }

    /** Ridged noise, good for aurora ribbons and mountain silhouettes. */
    public static float ridged(float x, float y, int octaves) {
        float sum = 0.0F;
        float amplitude = 0.5F;
        float frequency = 1.0F;
        for (int i = 0; i < octaves; i++) {
            float n = 1.0F - Math.abs(perlin(x * frequency, y * frequency));
            sum += n * n * amplitude;
            frequency *= 2.0F;
            amplitude *= 0.5F;
        }
        return sum;
    }

    /** Cheap deterministic hash in [0, 1). */
    public static float hash(int seed) {
        int h = seed * 374761393 + 668265263;
        h = (h ^ (h >>> 13)) * 1274126177;
        return ((h ^ (h >>> 16)) & 0x7FFFFFFF) / (float) 0x7FFFFFFF;
    }

    /** Time-based 1D noise for drifting parameters. */
    public static float drift(float time, float speed, float seed) {
        return perlin(time * speed, seed);
    }

    /** Smooth step between two edges. */
    public static float smoothstep(float edge0, float edge1, float x) {
        float t = MacAnim.clamp((x - edge0) / Math.max(0.0001F, edge1 - edge0));
        return t * t * (3.0F - 2.0F * t);
    }

    /** Bilinear sample of a small float lattice (used by mesh gradients). */
    public static float lattice(float[] data, int width, int height, float u, float v) {
        if (data == null || width <= 1 || height <= 1) return 0.0F;
        float x = MacAnim.clamp(u) * (width - 1);
        float y = MacAnim.clamp(v) * (height - 1);
        int x0 = (int) x;
        int y0 = (int) y;
        int x1 = Math.min(width - 1, x0 + 1);
        int y1 = Math.min(height - 1, y0 + 1);
        float tx = x - x0;
        float ty = y - y0;
        float a = lerp(data[y0 * width + x0], data[y0 * width + x1], tx);
        float b = lerp(data[y1 * width + x0], data[y1 * width + x1], tx);
        return lerp(a, b, ty);
    }
}
