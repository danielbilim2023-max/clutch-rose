/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.EQFunction;

public final class Equalizer {
    public static final float jyw = Float.NEGATIVE_INFINITY;
    public static final Equalizer tuh = new Equalizer();
    private static final int dlmm = 32;
    private final float[] dlu = new float[32];

    public Equalizer() {
    }

    public Equalizer(float[] settings) {
        this.ld(settings);
    }

    public Equalizer(EQFunction eq) {
        this.ur(eq);
    }

    public void ld(float[] eq) {
        this.rgk();
        int max = eq.length > 32 ? 32 : eq.length;
        for (int i = 0; i < max; ++i) {
            this.dlu[i] = this.kdhl(eq[i]);
        }
    }

    public void ur(EQFunction eq) {
        this.rgk();
        int max = 32;
        for (int i = 0; i < max; ++i) {
            this.dlu[i] = this.kdhl(eq.tng(i));
        }
    }

    public void bah(Equalizer eq) {
        if (eq != this) {
            this.ld(eq.dlu);
        }
    }

    public void rgk() {
        for (int i = 0; i < 32; ++i) {
            this.dlu[i] = 0.0f;
        }
    }

    public int lak() {
        return this.dlu.length;
    }

    public float utg(int band, float neweq) {
        float eq = 0.0f;
        if (band >= 0 && band < 32) {
            eq = this.dlu[band];
            this.dlu[band] = this.kdhl(neweq);
        }
        return eq;
    }

    public float bcw(int band) {
        float eq = 0.0f;
        if (band >= 0 && band < 32) {
            eq = this.dlu[band];
        }
        return eq;
    }

    private float kdhl(float eq) {
        if (eq == Float.NEGATIVE_INFINITY) {
            return eq;
        }
        if (eq > 1.0f) {
            return 1.0f;
        }
        return eq < -1.0f ? -1.0f : eq;
    }

    float[] eer() {
        float[] factors = new float[32];
        int maxCount = 32;
        for (int i = 0; i < maxCount; ++i) {
            factors[i] = this.mcfp(this.dlu[i]);
        }
        return factors;
    }

    float mcfp(float eq) {
        return eq == Float.NEGATIVE_INFINITY ? 0.0f : (float)Math.pow(2.0, eq);
    }
}

