/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_124
 *  net.minecraft.class_243
 *  net.minecraft.class_2487
 *  net.minecraft.class_2583
 *  net.minecraft.class_5251
 *  org.joml.Vector3f
 *  org.joml.Vector4f
 */
package kr;

import net.minecraft.class_124;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2583;
import net.minecraft.class_5251;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class KryptonColor {
    public static KryptonColor olz = new KryptonColor(255, 255, 255);
    public static KryptonColor iig = new KryptonColor(192, 192, 192);
    public static KryptonColor qpu = new KryptonColor(128, 128, 128);
    public static KryptonColor ixb = new KryptonColor(64, 64, 64);
    public static KryptonColor vdw = new KryptonColor(0, 0, 0);
    public static KryptonColor qnj = new KryptonColor(255, 0, 0);
    public static KryptonColor hip = new KryptonColor(255, 175, 175);
    public static KryptonColor nzx = new KryptonColor(255, 200, 0);
    public static KryptonColor sgs = new KryptonColor(255, 255, 0);
    public static KryptonColor ojp = new KryptonColor(0, 255, 0);
    public static KryptonColor enh = new KryptonColor(255, 0, 255);
    public static KryptonColor wdi = new KryptonColor(0, 255, 255);
    public static KryptonColor pfw = new KryptonColor(0, 0, 255);
    public int kfl;
    public int smq;
    public int gx;
    public int qg;

    public KryptonColor() {
        this(255, 255, 255, 255);
    }

    public KryptonColor(int var1, int var2, int var3) {
        this.kfl = var1;
        this.smq = var2;
        this.gx = var3;
        this.qg = 255;
        this.fpuo();
    }

    public KryptonColor(int var1, int var2, int var3, int var4) {
        this.kfl = var1;
        this.smq = var2;
        this.gx = var3;
        this.qg = var4;
        this.fpuo();
    }

    public KryptonColor(float var1, float var2, float var3, float var4) {
        this.kfl = (int)var1;
        this.smq = (int)var2;
        this.gx = (int)var3;
        this.qg = (int)var4;
        this.fpuo();
    }

    public KryptonColor(int var1) {
        this.kfl = KryptonColor.bdn(var1);
        this.smq = KryptonColor.xsw(var1);
        this.gx = KryptonColor.xd(var1);
        this.qg = KryptonColor.moq(var1);
    }

    public KryptonColor(KryptonColor var1) {
        this.kfl = var1.kfl;
        this.smq = var1.smq;
        this.gx = var1.gx;
        this.qg = var1.qg;
    }

    public KryptonColor(class_124 var1) {
        if (var1.method_543()) {
            this.kfl = KryptonColor.bdn(var1.method_532());
            this.smq = KryptonColor.xsw(var1.method_532());
            this.gx = KryptonColor.xd(var1.method_532());
            this.qg = KryptonColor.moq(var1.method_532());
        } else {
            this.kfl = 255;
            this.smq = 255;
            this.gx = 255;
            this.qg = 255;
        }
    }

    public KryptonColor(class_5251 var1) {
        this.kfl = KryptonColor.bdn(var1.method_27716());
        this.smq = KryptonColor.xsw(var1.method_27716());
        this.gx = KryptonColor.xd(var1.method_27716());
        this.qg = KryptonColor.moq(var1.method_27716());
    }

    public KryptonColor(class_2583 var1) {
        class_5251 var2 = var1.method_10973();
        if (var2 == null) {
            this.kfl = 255;
            this.smq = 255;
            this.gx = 255;
            this.qg = 255;
        } else {
            this.kfl = KryptonColor.bdn(var2.method_27716());
            this.smq = KryptonColor.xsw(var2.method_27716());
            this.gx = KryptonColor.xd(var2.method_27716());
            this.qg = KryptonColor.moq(var2.method_27716());
        }
    }

    public static int fam(int var0, int var1, int var2, int var3) {
        return (var0 << 16) + (var1 << 8) + var2 + (var3 << 24);
    }

    public static int bdn(int var0) {
        return var0 >> 16 & 0xFF;
    }

    public static int xsw(int var0) {
        return var0 >> 8 & 0xFF;
    }

    public static int xd(int var0) {
        return var0 & 0xFF;
    }

    public static int moq(int var0) {
        return var0 >> 24 & 0xFF;
    }

    public static KryptonColor ppe(double var0, double var2, double var4) {
        double var19;
        double var17;
        if (var2 <= 0.0) {
            double var24 = var4;
            double var25 = var4;
            double var26 = var4;
            return new KryptonColor((int)(var24 * 255.0), (int)(var25 * 255.0), (int)(var26 * 255.0), 255);
        }
        double var6 = var0;
        if (var6 >= 360.0) {
            var6 = 0.0;
        }
        int var16 = (int)(var6 /= 60.0);
        double var14 = var6 - (double)var16;
        double var8 = var4 * (1.0 - var2);
        double var10 = var4 * (1.0 - var2 * var14);
        double var12 = var4 * (1.0 - var2 * (1.0 - var14));
        return new KryptonColor((int)(var17 * 255.0), (int)(var19 * 255.0), (int)((switch (var16) {
            case 0 -> {
                var17 = var4;
                var19 = var12;
                yield var8;
            }
            case 1 -> {
                var17 = var10;
                var19 = var4;
                yield var8;
            }
            case 2 -> {
                var17 = var8;
                var19 = var4;
                yield var12;
            }
            case 3 -> {
                var17 = var8;
                var19 = var10;
                yield var4;
            }
            case 4 -> {
                var17 = var12;
                var19 = var8;
                yield var4;
            }
            default -> {
                var17 = var4;
                var19 = var8;
                yield var10;
            }
        }) * 255.0), 255);
    }

    public static float[] xxy(int var0, int var1, int var2, float[] var3) {
        float var8;
        if (var3 == null) {
            var3 = new float[3];
        }
        int var4 = Math.max(var0, Math.max(var1, var2));
        int var5 = Math.min(var0, Math.min(var1, var2));
        float var6 = (float)var4 / 255.0f;
        float var7 = var4 != 0 ? (float)(var4 - var5) / (float)var4 : 0.0f;
        if (var7 == 0.0f) {
            var8 = 0.0f;
        } else {
            float var9 = (float)(var4 - var0) / (float)(var4 - var5);
            float var10 = (float)(var4 - var1) / (float)(var4 - var5);
            float var11 = (float)(var4 - var2) / (float)(var4 - var5);
            var8 = var0 == var4 ? var11 - var10 : (var1 == var4 ? 2.0f + var9 - var11 : 4.0f + var10 - var9);
            if ((var8 /= 6.0f) < 0.0f) {
                var8 += 1.0f;
            }
        }
        var3[0] = var8;
        var3[1] = var7;
        var3[2] = var6;
        return var3;
    }

    public static int dag(float var0, float var1, float var2) {
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        if (var1 == 0.0f) {
            var4 = var5 = (int)(var2 * 255.0f + 0.5f);
            var3 = var5;
        } else {
            float var6 = (var0 - (float)Math.floor(var0)) * 6.0f;
            float var7 = var6 - (float)Math.floor(var6);
            float var8 = var2 * (1.0f - var1);
            float var9 = var2 * (1.0f - var1 * var7);
            float var10 = var2 * (1.0f - var1 * (1.0f - var7));
            switch ((int)var6) {
                case 0: {
                    var3 = (int)(var2 * 255.0f + 0.5f);
                    var4 = (int)(var10 * 255.0f + 0.5f);
                    var5 = (int)(var8 * 255.0f + 0.5f);
                    break;
                }
                case 1: {
                    var3 = (int)(var9 * 255.0f + 0.5f);
                    var4 = (int)(var2 * 255.0f + 0.5f);
                    var5 = (int)(var8 * 255.0f + 0.5f);
                    break;
                }
                case 2: {
                    var3 = (int)(var8 * 255.0f + 0.5f);
                    var4 = (int)(var2 * 255.0f + 0.5f);
                    var5 = (int)(var10 * 255.0f + 0.5f);
                    break;
                }
                case 3: {
                    var3 = (int)(var8 * 255.0f + 0.5f);
                    var4 = (int)(var9 * 255.0f + 0.5f);
                    var5 = (int)(var2 * 255.0f + 0.5f);
                    break;
                }
                case 4: {
                    var3 = (int)(var10 * 255.0f + 0.5f);
                    var4 = (int)(var8 * 255.0f + 0.5f);
                    var5 = (int)(var2 * 255.0f + 0.5f);
                    break;
                }
                case 5: {
                    var3 = (int)(var2 * 255.0f + 0.5f);
                    var4 = (int)(var8 * 255.0f + 0.5f);
                    var5 = (int)(var9 * 255.0f + 0.5f);
                }
            }
        }
        return 0xFF000000 | var3 << 16 | var4 << 8 | var5;
    }

    public static KryptonColor rqtv(float var0, float var1, float var2) {
        int var3 = KryptonColor.dag(var0, var1, var2);
        return new KryptonColor(var3 >> 16 & 0xFF, var3 >> 8 & 0xFF, var3 & 0xFF, 255);
    }

    public KryptonColor ojk(int var1, int var2, int var3, int var4) {
        this.kfl = var1;
        this.smq = var2;
        this.gx = var3;
        this.qg = var4;
        this.fpuo();
        return this;
    }

    public KryptonColor kbs(int var1) {
        this.kfl = var1;
        this.fpuo();
        return this;
    }

    public KryptonColor ocm(int var1) {
        this.smq = var1;
        this.fpuo();
        return this;
    }

    public KryptonColor hoh(int var1) {
        this.gx = var1;
        this.fpuo();
        return this;
    }

    public KryptonColor pd(int var1) {
        this.qg = var1;
        this.fpuo();
        return this;
    }

    public KryptonColor tu(KryptonColor var1) {
        this.kfl = var1.kfl;
        this.smq = var1.smq;
        this.gx = var1.gx;
        this.qg = var1.qg;
        this.fpuo();
        return this;
    }

    public boolean tbw(String var1) {
        String[] var2 = var1.split(",");
        if (var2.length != 3 && var2.length != 4) {
            return false;
        }
        try {
            int var3 = Integer.parseInt(var2[0]);
            int var4 = Integer.parseInt(var2[1]);
            int var5 = Integer.parseInt(var2[2]);
            int var6 = var2.length == 4 ? Integer.parseInt(var2[3]) : this.qg;
            this.kfl = var3;
            this.smq = var4;
            this.gx = var5;
            this.qg = var6;
            return true;
        }
        catch (NumberFormatException var7) {
            return false;
        }
    }

    public KryptonColor cbaa() {
        return new KryptonColor(this.kfl, this.smq, this.gx, this.qg);
    }

    public class_5251 zgo() {
        return class_5251.method_27717((int)this.jrs());
    }

    public class_2583 ezy() {
        return class_2583.field_24360.method_27703(this.zgo());
    }

    public class_2583 ivf(class_2583 var1) {
        return var1.method_27703(this.zgo());
    }

    public int jtr() {
        return this.kfl;
    }

    public int kj() {
        return this.smq;
    }

    public int lgv() {
        return this.gx;
    }

    public int ly() {
        return this.qg;
    }

    public int lil() {
        return this.jrs();
    }

    public KryptonColor rhj() {
        int var1 = 3;
        int var2 = this.kfl;
        int var3 = this.smq;
        int var4 = this.gx;
        if (var2 == 0 && var3 == 0 && var4 == 0) {
            return new KryptonColor(var1, var1, var1, this.qg);
        }
        if (var2 > 0 && var2 < var1) {
            var2 = var1;
        }
        if (var3 > 0 && var3 < var1) {
            var3 = var1;
        }
        if (var4 > 0 && var4 < var1) {
            var4 = var1;
        }
        return new KryptonColor(Math.min((int)((double)var2 / 0.7), 255), Math.min((int)((double)var3 / 0.7), 255), Math.min((int)((double)var4 / 0.7), 255), this.qg);
    }

    public KryptonColor iz() {
        return new KryptonColor(Math.max((int)((double)this.kfl * 0.7), 0), Math.max((int)((double)this.smq * 0.7), 0), Math.max((int)((double)this.gx * 0.7), 0), this.qg);
    }

    public void fpuo() {
        if (this.kfl < 0) {
            this.kfl = 0;
        } else if (this.kfl > 255) {
            this.kfl = 255;
        }
        if (this.smq < 0) {
            this.smq = 0;
        } else if (this.smq > 255) {
            this.smq = 255;
        }
        if (this.gx < 0) {
            this.gx = 0;
        } else if (this.gx > 255) {
            this.gx = 255;
        }
        if (this.qg < 0) {
            this.qg = 0;
        } else if (this.qg > 255) {
            this.qg = 255;
        }
    }

    public class_243 vsn() {
        return new class_243((double)this.kfl / 255.0, (double)this.smq / 255.0, (double)this.gx / 255.0);
    }

    public Vector3f yzi() {
        return new Vector3f((float)this.kfl / 255.0f, (float)this.smq / 255.0f, (float)this.gx / 255.0f);
    }

    public Vector4f gava() {
        return new Vector4f((float)this.kfl / 255.0f, (float)this.smq / 255.0f, (float)this.gx / 255.0f, (float)this.qg / 255.0f);
    }

    public int jrs() {
        return KryptonColor.fam(this.kfl, this.smq, this.gx, this.qg);
    }

    public class_2487 cbx() {
        class_2487 var1 = new class_2487();
        var1.method_10569("r", this.kfl);
        var1.method_10569("g", this.smq);
        var1.method_10569("b", this.gx);
        var1.method_10569("a", this.qg);
        return var1;
    }

    public KryptonColor wwr(class_2487 var1) {
        this.kfl = var1.method_68083("r", 0);
        this.smq = var1.method_68083("g", 0);
        this.gx = var1.method_68083("b", 0);
        this.qg = var1.method_68083("a", 0);
        this.fpuo();
        return this;
    }

    public String toString() {
        int var4 = this.qg;
        int var3 = this.gx;
        int var2 = this.smq;
        int var1 = this.kfl;
        return var1 + " " + var2 + " " + var3 + " " + var4;
    }

    public boolean equals(Object var1) {
        if (this == var1) {
            return true;
        }
        if (var1 != null && this.getClass() == var1.getClass()) {
            KryptonColor var2 = (KryptonColor)var1;
            return this.kfl == var2.kfl && this.smq == var2.smq && this.gx == var2.gx && this.qg == var2.qg;
        }
        return false;
    }

    public int hashCode() {
        int var1 = this.kfl;
        var1 = 31 * var1 + this.smq;
        var1 = 31 * var1 + this.gx;
        return 31 * var1 + this.qg;
    }
}

