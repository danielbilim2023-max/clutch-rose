/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_10799
 *  net.minecraft.class_1109
 *  net.minecraft.class_1113
 *  net.minecraft.class_1799
 *  net.minecraft.class_2561
 *  net.minecraft.class_2960
 *  net.minecraft.class_327
 *  net.minecraft.class_332
 *  net.minecraft.class_3414
 *  net.minecraft.class_3417
 *  net.minecraft.class_368
 *  net.minecraft.class_368$class_369
 *  net.minecraft.class_374
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package kr;

import kr.KryptonClient;
import kr.KryptonColor;
import kr.ToastBuilder;
import net.minecraft.class_10799;
import net.minecraft.class_1109;
import net.minecraft.class_1113;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_368;
import net.minecraft.class_374;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class KryptonToast
implements class_368 {
    public static int qxa = KryptonColor.fam(145, 61, 226, 255);
    public static int snnm = KryptonColor.fam(220, 220, 220, 255);
    public static class_2960 dco;
    public static long mgw;
    public static class_1113 yag;
    @NotNull
    public class_2561 waf;
    @Nullable
    public class_2561 dhl;
    @Nullable
    public class_1799 jbp;
    @Nullable
    public class_1113 izt;
    public long cz;
    public boolean qal;
    public long bsa = -1L;
    public class_368.class_369 gs = class_368.class_369.field_2209;

    public KryptonToast(ToastBuilder var1) {
        this.waf = var1.waf;
        this.dhl = var1.dhl;
        this.jbp = var1.jbp;
        this.izt = var1.izt;
        this.cz = var1.cz;
    }

    public class_368.class_369 method_61988() {
        return this.gs;
    }

    public void method_61989(class_374 var1, long var2) {
        int var4 = -2106165966;
        if (this.bsa == -1L) {
            this.bsa = var2;
        }
        var4 = 494449539;
        block3: while (true) {
            switch (((var4 + 1653210131 ^ 0x3080AFE) - 2094390561 ^ 0x3B3222C1) - 587517459 + 1799490518) {
                case -2059130807: {
                    class_368.class_369 class_3692 = this.gs = var2 - this.bsa >= this.cz ? class_368.class_369.field_2209 : class_368.class_369.field_2210;
                    if (!this.qal) {
                        KryptonClient.lr.method_1483().method_4873(this.izt);
                        this.qal = true;
                    }
                    var4 = -1704476474;
                    continue block3;
                }
            }
            break;
        }
    }

    public void method_1986(class_332 var1, class_327 var2, long var3) {
        int var7 = -551235462;
        var1.method_52706(class_10799.field_56883, dco, 0, 0, this.method_29049(), this.method_29050());
        int var5 = this.jbp != null ? 28 : 12;
        int var6 = 12;
        if (this.dhl != null) {
            var1.method_51439(var2, this.dhl, var5, 18, snnm, false);
            var6 = 7;
        }
        var7 = 257239467;
        while (true) {
            switch ((var7 + 301761831 + 199319076 + 2072265800 ^ 0x6FE2DDC4 ^ 0x726522AD) - 1651299271) {
                default: {
                    return;
                }
                case 1388567184: 
            }
            var1.method_51439(var2, this.waf, var5, var6, qxa, false);
            if (this.jbp != null) {
                var1.method_51427(this.jbp, 8, 8);
            }
            var7 = 1954773550;
        }
    }

    static {
        mgw = 6000L;
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("toast/advancement");
        dco = class_2960.method_60654((String)"toast/advancement");
        yag = class_1109.method_4757((class_3414)((class_3414)class_3417.field_14725.comp_349()), (float)1.2f, (float)1.0f);
    }
}

