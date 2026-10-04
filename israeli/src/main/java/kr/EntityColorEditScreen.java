/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11908
 *  net.minecraft.class_11909
 *  net.minecraft.class_2561
 *  net.minecraft.class_332
 *  net.minecraft.class_3532
 *  net.minecraft.class_437
 */
package kr;

import java.util.function.Consumer;
import kr.ColorUtil;
import kr.DrawHelper;
import kr.FontRenderer;
import kr.GlBatch;
import kr.KryptonClient;
import kr.KryptonColor;
import kr.KryptonPlus;
import kr.ModScreen;
import kr.RenderState;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_437;

public class EntityColorEditScreen
extends class_437
implements ModScreen {
    public String dqv;
    public KryptonColor pg;
    public Consumer iai;
    public class_437 vjrq;
    public int yqz;
    public int ti;
    public int laq;
    public int zp;
    public int ixp;
    public static KryptonColor uq = new KryptonColor(0, 0, 0, 0);
    public boolean ikn;
    public boolean nz;
    public double dc;
    public double jpk;
    public double qlj;
    public double gek;
    public int[] uik;
    public int[] zgv;

    public EntityColorEditScreen(String var1, KryptonColor var2, Consumer var3, class_437 var4) {
        super((class_2561)class_2561.method_43473());
        int var10 = -1458806610;
        this.yqz = 20;
        this.ti = 200;
        this.laq = 20;
        this.zp = 15;
        this.ixp = 4;
        this.ikn = false;
        this.nz = false;
        this.gek = -1.0;
        this.dqv = var1;
        this.pg = var2.cbaa();
        this.iai = var3;
        this.vjrq = var4;
        float[] var5 = KryptonColor.xxy(var2.kfl, var2.smq, var2.gx, null);
        this.dc = var5[0] * 360.0f;
        this.jpk = var5[1];
        this.qlj = var5[2];
        int var6 = 50;
        this.zgv = new int[var6];
        int var7 = 0;
        block3: while (true) {
            var10 = -1171055876;
            block4: while (true) {
                switch (var10 - 2124361793 - 1269696691 + 190511015 - 315308980 ^ 0xB5E2876 ^ 0x40003DC8) {
                    case -1557428155: {
                        if (var7 < var6) {
                            double var8 = (double)var7 / (double)var6 * 360.0;
                            this.zgv[var7] = KryptonColor.ppe(var8, 1.0, 1.0).jrs();
                            ++var7;
                            continue block3;
                        }
                        var10 = 276950278;
                        continue block4;
                    }
                }
                break;
            }
            break;
        }
    }

    public KryptonColor rc() {
        KryptonColor var1 = KryptonColor.ppe(this.dc, this.jpk, this.qlj);
        var1.qg = 255;
        return var1;
    }

    public void yeu() {
        int var8 = 1452789913;
        if (!(Math.abs(this.gek - this.dc) < 0.01)) {
            this.gek = this.dc;
            int var1 = 50;
            this.uik = new int[var1 * var1];
            int var2 = 0;
            block6: while (true) {
                var8 = 1664850867;
                while (true) {
                    switch ((var8 ^ 0x59D815F2 ^ 0x7B71E5CA) + 666294256 - 951990226 + 1498511748 - 1816964714) {
                        default: {
                            return;
                        }
                        case 495965891: 
                    }
                    if (var2 < var1) {
                        int var3 = 0;
                        block8: while (true) {
                            var8 = -27179987;
                            block9: while (true) {
                                switch ((var8 - 210698451 ^ 0x600FF73F) - 896755137 + 1984337052 + 182697839 ^ 0x4150EB10) {
                                    case -1664857665: {
                                        if (var3 < var1) {
                                            double var4 = (double)var3 / (double)var1;
                                            double var6 = 1.0 - (double)var2 / (double)var1;
                                            this.uik[var2 * var1 + var3] = KryptonColor.ppe(this.dc, var4, var6).jrs();
                                            ++var3;
                                            continue block8;
                                        }
                                        var8 = -1787115461;
                                        continue block9;
                                    }
                                }
                                break;
                            }
                            break;
                        }
                        ++var2;
                        continue block6;
                    }
                    var8 = -1884454685;
                }
                break;
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    public void method_25394(class_332 var1, int var2, int var3, float var4) {
        var32 = -598907689;
        RenderState.sf();
        super.method_25394(var1, var2 *= KryptonClient.lr.method_22683().method_4495(), var3 *= KryptonClient.lr.method_22683().method_4495(), var4);
        GlBatch.scl(0.0, 0.0, KryptonClient.lr.method_22683().method_4489(), KryptonClient.lr.method_22683().method_4506(), new KryptonColor(0, 0, 0, KryptonPlus.qw.ax() != false ? 180 : 0).lil());
        var5 = KryptonClient.lr.method_22683().method_4489();
        var6 = KryptonClient.lr.method_22683().method_4506();
        var7 = 70;
        var8 = 8;
        var9 = var7 * 2 + var8;
        var10 = var9 + 40;
        var11 = 275;
        var12 = Math.max(var10, var11);
        var13 = 370;
        var14 = (var5 - var12) / 2;
        var15 = (var6 - var13) / 2;
        DrawHelper.vrx(var1, var14, var15, var14 + var12, var15 + var13, 0.0, 0.0, 8.0, 8.0, new KryptonColor(30, 30, 35, 240), EntityColorEditScreen.uq, EntityColorEditScreen.uq, 0.0, false);
        DrawHelper.vrx(var1, var14, var15, var14 + var12, var15 + 30, 0.0, 0.0, 0.0, 0.0, new KryptonColor(40, 40, 45, 255), EntityColorEditScreen.uq, EntityColorEditScreen.uq, 0.0, false);
        GlBatch.scl(var14, var15 + 30, var14 + var12, var15 + 31, ColorUtil.ruo(255, 1).lil());
        var10000 = FontRenderer.nkq();
        var30 = this.dqv.toUpperCase();
        var10001 = new StringBuilder();
        var10003 = new StringBuilder("\u07e1\u0941\u0929\u0941\u0959\u0799\u06c9");
        for (var10002 = 0; var10002 < 7; ++var10002) {
            var90 = var10003.charAt(var10002) - 125 - 36;
            var10006 = (var90 & 65024) >> 9;
            var91 = (var90 & 65024) >> 9 | var90 << 7;
            var129 = (((var90 & 65024) >> 9 | var90 << 7) & 64512) >> 10;
            var92 = (char)((((var10006 | var90 << 7) & 64512) >> 10 | ((var90 & 65024) >> 9 | var90 << 7) << 6) - 165);
            var10003.setCharAt(var10002, (char)((var129 | var91 << 6) - 165));
        }
        var42 = var10001.append(var10003.toString()).append(var30).toString();
        var53 = var14 + var12 / 2;
        var65 = FontRenderer.nkq();
        var31 = this.dqv.toUpperCase();
        var94 = new StringBuilder();
        var130 = new StringBuilder("\u4262\u47e2\u4742\u47e2\u4782\u4082\u3dc2");
        for (var111 = 0; var111 < 7; ++var111) {
            var152 = var130.charAt(var111) ^ 98;
            var10009 = (var152 & 65535) >> 0;
            var153 = (var152 & 65535) >> 0 | var152 << 16;
            var175 = (((var152 & 65535) >> 0 | var152 << 16) & 65504) >> 5;
            var154 = (char)((((var10009 | var152 << 16) & 65504) >> 5 | ((var152 & 65535) >> 0 | var152 << 16) << 11) - 243 - 218);
            var130.setCharAt(var111, (char)((var175 | var153 << 11) - 243 - 218));
        }
        var10000.jq(var42, var53 - var65.vzf(var94.append(var130.toString()).append(var31).toString()) / 2.0, var15 + 8, new KryptonColor(245, 245, 245, 255), false);
        var16 = var15 + 45;
        var17 = var14 + 20;
        var18 = var16;
        this.yeu();
        this.miw(var1, var17, var18, 200, 200);
        var19 = var17 + 200 + 15;
        var20 = var18;
        this.htv(var1, var19, var20, 20, 200);
        var21 = var18 + 200 + 15;
        var22 = (var12 - 40 - 15) / 2;
        var23 = 30;
        DrawHelper.vrx(var1, var17, var21, var17 + var22, var21 + var23, 4.0, 4.0, 4.0, 4.0, new KryptonColor(this.pg.kfl, this.pg.smq, this.pg.gx), EntityColorEditScreen.uq, EntityColorEditScreen.uq, 0.0, false);
        var10000 = FontRenderer.nkq();
        var54 = new StringBuilder("\u027f\u028b\u02e7\u02df\u02e7\u02fb\u02c7\u02f3");
        for (var43 = 0; var43 < 8; ++var43) {
            var67 = var54.charAt(var43) ^ 93 ^ 94;
            var68 = (char)(((var67 & 65532) >> 2 | var67 << 14) ^ 92 ^ 140);
            var54.setCharAt(var43, (char)(((var67 & 65532) >> 2 | var67 << 14) ^ 92 ^ 140));
        }
        var45 = var54.toString();
        var56 = var17 + var22 / 2;
        var70 = FontRenderer.nkq();
        var114 = new StringBuilder("\u5f00\u7080\u6c00\u6b00\u6c00\u6e80\u6800\u6d80");
        for (var96 = 0; var96 < 8; ++var96) {
            var133 = var114.charAt(var96);
            var166 = (var133 & '\u0000') >> 16;
            var134 = (var133 & '\u0000') >> 16 | var133 << 0;
            var167 = (((var133 & '\u0000') >> 16 | var133 << 0) & 65535) >> 0;
            var135 = ((var166 | var133 << 0) & 65535) >> 0 | ((var133 & '\u0000') >> 16 | var133 << 0) << 16;
            var166 = ((var167 | var134 << 16) & 63488) >> 11;
            var136 = ((var167 | var134 << 16) & 63488) >> 11 | var135 << 5;
            var169 = ((((var167 | var134 << 16) & 63488) >> 11 | var135 << 5) & 61440) >> 12;
            var137 = (char)((((var166 | var135 << 5) & 61440) >> 12 | (((var167 | var134 << 16) & 63488) >> 11 | var135 << 5) << 4) - 111);
            var114.setCharAt(var96, (char)((var169 | var136 << 4) - 111));
        }
        var10000.jq(var45, var56 - var70.vzf(var114.toString()) / 2.0, var21 + var23 + 5, new KryptonColor(150, 150, 150, 255), false);
        var24 = this.rc();
        var25 = var17 + var22 + 15;
        DrawHelper.vrx(var1, var25, var21, var25 + var22, var21 + var23, 4.0, 4.0, 4.0, 4.0, new KryptonColor(var24.kfl, var24.smq, var24.gx), EntityColorEditScreen.uq, EntityColorEditScreen.uq, 0.0, false);
        var10000 = FontRenderer.nkq();
        var57 = new StringBuilder("\u01c8\u0164\u012c");
        for (var46 = 0; var46 < 3; ++var46) {
            var72 = var57.charAt(var46);
            var111 = (var72 & '\u0000') >> 16;
            var73 = ((var72 & '\u0000') >> 16 | var72 << 0) ^ 240;
            var117 = ((((var72 & '\u0000') >> 16 | var72 << 0) ^ 240) & 65024) >> 9;
            var74 = (((var111 | var72 << 0) ^ 240) & 65024) >> 9 | (((var72 & '\u0000') >> 16 | var72 << 0) ^ 240) << 7;
            var111 = ((var117 | var73 << 7) & 65535) >> 0;
            var75 = ((var117 | var73 << 7) & 65535) >> 0 | var74 << 16;
            var119 = ((((var117 | var73 << 7) & 65535) >> 0 | var74 << 16) & 65024) >> 9;
            var76 = (char)(((var111 | var74 << 16) & 65024) >> 9 | (((var117 | var73 << 7) & 65535) >> 0 | var74 << 16) << 7);
            var57.setCharAt(var46, (char)(var119 | var75 << 7));
        }
        var48 = var57.toString();
        var59 = var25 + var22 / 2;
        var78 = FontRenderer.nkq();
        var120 = new StringBuilder("\uffce\uff75\uff57");
        for (var102 = 0; var102 < 3; ++var102) {
            var140 = var120.charAt(var102) + 233;
            var141 = (char)((((var140 & 65535) >> 0 | var140 << 16) + 0 ^ 216) - 33);
            var120.setCharAt(var102, (char)((((var140 & 65535) >> 0 | var140 << 16) + 0 ^ 216) - 33));
        }
        var10000.jq(var48, var59 - var78.vzf(var120.toString()) / 2.0, var21 + var23 + 5, new KryptonColor(150, 150, 150, 255), false);
        var26 = var15 + var13 - 45;
        var27 = 30;
        var28 = var14 + var12 - var7 - 20;
        var29 = var28 - var7 - var8;
        DrawHelper.vrx(var1, var28, var26, var28 + var7, var26 + var27, 5.0, 5.0, 5.0, 5.0, ColorUtil.ruo(255, 1), EntityColorEditScreen.uq, EntityColorEditScreen.uq, 0.0, false);
        var10000 = FontRenderer.nkq();
        var49 = 0;
        var60 = new StringBuilder("\u23b7\u23a7");
        block18: while (true) {
            var32 = -1233602486;
            while (true) {
                block24: {
                    switch ((var32 - 653590461 ^ 843286117 ^ 783334988 ^ 936932014) + 1828162916 ^ 478358504) {
                        default: {
                            var10001 = var60;
                            if (var49 < 2) {
                                var85 = var60.charAt(var49) + 69;
                                var88 = (char)((((((var85 & 65535) >> 0 | var85 << 16) & 65472) >> 6 | ((var85 & 65535) >> 0 | var85 << 16) << 10) - 139 & 61440) >> 12 | ((((var85 & 65535) >> 0 | var85 << 16) & 65472) >> 6 | ((var85 & 65535) >> 0 | var85 << 16) << 10) - 139 << 4);
                                var60.setCharAt(var49, (char)((((((var85 & 65535) >> 0 | var85 << 16) & 65472) >> 6 | ((var85 & 65535) >> 0 | var85 << 16) << 10) - 139 & 61440) >> 12 | ((((var85 & 65535) >> 0 | var85 << 16) & 65472) >> 6 | ((var85 & 65535) >> 0 | var85 << 16) << 10) - 139 << 4));
                                ++var49;
                                continue block18;
                            }
                            var32 = 431810388;
                            break;
                        }
                        case 454575622: {
                            var10001 = var60;
                            if (var49 >= 6) ** GOTO lbl142
                            var80 = var60.charAt(var49) + 97 + 214 - 89 - 123;
                            var81 = (char)((var80 & 65520) >> 4 | var80 << 12);
                            var60.setCharAt(var49, (char)((var80 & 65520) >> 4 | var80 << 12));
                            ++var49;
                            break block24;
lbl142:
                            // 1 sources

                            var32 = -1586889763;
                        }
                    }
                    switch (((var32 ^ 1190849030) - 1975094835 ^ 1266713929) - 157770090 + 30568785 ^ 2077757359) {
                        default: {
                            var51 = var10001.toString();
                            var63 = var28 + var7 / 2;
                            var84 = FontRenderer.nkq();
                            var105 = 0;
                            var123 = new StringBuilder("\uff0d\uff41");
                            var32 = 2021435404;
                            break;
                        }
                        case 1226578279: {
                            var51 = var10001.toString();
                            var63 = var29 + var7 / 2;
                            var84 = FontRenderer.nkq();
                            var105 = 0;
                            var123 = new StringBuilder("0\u0120\u0188\u0130\u0140\u0178");
                            var32 = 551358189;
                        }
                    }
                    block20: while (true) {
                        switch ((var32 + 90318931 - 661909598 ^ 859736760 ^ 1463633615) - 1993672392 - 1765103060) {
                            case -1161941511: {
                                var94 = var123;
                                if (var105 >= 6) {
                                    var32 = -867051055;
                                    break block20;
                                }
                                var146 = var123.charAt(var105);
                                var171 = (var146 & 65408) >> 7;
                                var147 = (var146 & 65408) >> 7 | var146 << 9;
                                var172 = (((var146 & 65408) >> 7 | var146 << 9) & 65024) >> 9;
                                var148 = ((var171 | var146 << 9) & 65024) >> 9 | ((var146 & 65408) >> 7 | var146 << 9) << 7;
                                var171 = ((var172 | var147 << 7) & 65520) >> 4;
                                var149 = ((var172 | var147 << 7) & 65520) >> 4 | var148 << 12;
                                var174 = ((((var172 | var147 << 7) & 65520) >> 4 | var148 << 12) & 32768) >> 15;
                                var150 = (char)((((var171 | var148 << 12) & 32768) >> 15 | (((var172 | var147 << 7) & 65520) >> 4 | var148 << 12) << 1) + 61);
                                var123.setCharAt(var105, (char)((var174 | var149 << 1) + 61));
                                ++var105;
                                var32 = 551358189;
                                continue block20;
                            }
                            default: {
                                var94 = var123;
                                if (var105 >= 2) {
                                    var32 = 872670380;
                                    break block20;
                                }
                                var123.setCharAt(var105, (char)((var123.charAt(var105) + 57 ^ 141 ^ 40) + 66 ^ 106));
                                ++var105;
                                var32 = 2021435404;
                                continue block20;
                            }
                        }
                        break;
                    }
                    switch ((var32 ^ 148516005) + 309423461 + 39263512 - 536009111 - 1164338038 + 176739992) {
                        default: {
                            var10000.jq(var51, var63 - var84.vzf(var94.toString()) / 2.0, var26 + 8, new KryptonColor(245, 245, 245, 255), false);
                            DrawHelper.vrx(var1, var29, var26, var29 + var7, var26 + var27, 5.0, 5.0, 5.0, 5.0, new KryptonColor(60, 60, 65, 255), EntityColorEditScreen.uq, EntityColorEditScreen.uq, 0.0, false);
                            var10000 = FontRenderer.nkq();
                            var49 = 0;
                            var60 = new StringBuilder("\u03cd\u05ad\u067d\u05cd\u05ed\u065d");
                            break;
                        }
                        case 2122586492: {
                            var10000.jq(var51, var63 - var84.vzf(var94.toString()) / 2.0, var26 + 8, new KryptonColor(245, 245, 245, 255), false);
                            RenderState.win();
                            return;
                        }
                    }
                }
                var32 = -662853174;
            }
            break;
        }
    }

    public void miw(class_332 var1, int var2, int var3, int var4, int var5) {
        int var11 = -740135797;
        int var6 = var4 / 4;
        GlBatch.so.mxl();
        int var7 = 0;
        block6: while (true) {
            var11 = 1975019589;
            while (true) {
                switch (((var11 ^ 0xD60DABE) - 583909272 + 1855797865 ^ 0x1CCA5AE3) + 789806231 + 994935660) {
                    default: {
                        GlBatch.so.svl();
                        GlBatch.rty(var1, new KryptonColor(50, 50, 55), var2 - 1, var3 - 1, var2 + var4 + 1, var3 + var5 + 1, 2.0, 2.0, 2.0, 2.0, 1.0);
                        var7 = var2 + (int)(this.jpk * (double)var4);
                        int var13 = var3 + (int)((1.0 - this.qlj) * (double)var5);
                        GlBatch.chs(var1, new KryptonColor(0, 0, 0, 200), var7, var13, 6.0);
                        GlBatch.chs(var1, new KryptonColor(255, 255, 255), var7, var13, 5.0);
                        KryptonColor var14 = this.rc();
                        GlBatch.chs(var1, new KryptonColor(var14.kfl, var14.smq, var14.gx), var7, var13, 4.0);
                        return;
                    }
                    case 1120106290: 
                }
                if (var7 < var6) {
                    int var8 = 0;
                    block8: while (true) {
                        var11 = -1615568636;
                        while (true) {
                            switch ((var11 ^ 0x4E5D1CC9 ^ 0x492BF7BA) - 1202225457 ^ 0x1DCBD561 ^ 0x39DA7588 ^ 0x42D33F23) {
                                default: {
                                    ++var7;
                                    continue block6;
                                }
                                case 936941196: 
                            }
                            if (var8 < var6) {
                                int var9 = this.uik[var7 * var6 + var8];
                                KryptonColor var10 = new KryptonColor(var9);
                                GlBatch.so.ejsz(var2 + var8 * 4, var3 + var7 * 4, 4.0, 4.0, var10);
                                ++var8;
                                continue block8;
                            }
                            var11 = 733130155;
                        }
                        break;
                    }
                }
                var11 = -155347879;
            }
            break;
        }
    }

    public void htv(class_332 var1, int var2, int var3, int var4, int var5) {
        int var10 = -1059634076;
        int var6 = var5 / 4;
        GlBatch.so.mxl();
        int var7 = 0;
        block3: while (true) {
            var10 = -865681817;
            while (true) {
                switch (((var10 + 2023220971 ^ 0x847D7A1) - 352140355 + 1673141980 ^ 0x7A995B54) + 2002849117) {
                    case 875870715: {
                        GlBatch.so.svl();
                        GlBatch.rty(var1, new KryptonColor(50, 50, 55), var2 - 1, var3 - 1, var2 + var4 + 1, var3 + var5 + 1, 2.0, 2.0, 2.0, 2.0, 1.0);
                        var7 = var3 + (int)(this.dc / 360.0 * (double)var5);
                        GlBatch.vsp(var1, new KryptonColor(0, 0, 0, 180), var2 - 2, var7 - 2, var2 + var4 + 2, var7 + 2, 2.0, 2.0, 2.0, 2.0);
                        GlBatch.vsp(var1, new KryptonColor(255, 255, 255), var2 - 1, var7 - 1, var2 + var4 + 1, var7 + 1, 1.0, 1.0, 1.0, 1.0);
                        return;
                    }
                }
                if (var7 < var6) {
                    int var8 = this.zgv[var7];
                    KryptonColor var9 = new KryptonColor(var8);
                    GlBatch.so.ejsz(var2, var3 + var7 * 4, var4, 4.0, var9);
                    ++var7;
                    continue block3;
                }
                var10 = 120708005;
            }
            break;
        }
    }

    public boolean method_25402(class_11909 var1, boolean var2) {
        int var13;
        int var15;
        int var16;
        int var18;
        int var25 = 498849256;
        int var3 = (int)(var1.comp_4798() * (double)KryptonClient.lr.method_22683().method_4495());
        int var4 = (int)(var1.comp_4799() * (double)KryptonClient.lr.method_22683().method_4495());
        int var5 = KryptonClient.lr.method_22683().method_4489();
        int var6 = KryptonClient.lr.method_22683().method_4506();
        int var7 = 70;
        int var8 = 8;
        int var9 = var7 * 2 + var8;
        int var10 = var9 + 40;
        int var11 = 275;
        int var12 = Math.max(var10, var11);
        int var14 = (var5 - var12) / 2;
        int var17 = var14 + 20;
        if (this.dgj(var3, var4, var17, var18 = (var16 = (var15 = (var6 - (var13 = 370)) / 2) + 45), 200, 200)) {
            this.nz = true;
            this.pgf(var3, var4, var17, var18, 200, 200);
            return true;
        }
        int var19 = var17 + 200 + 15;
        int var20 = var18;
        if (this.dgj(var3, var4, var19, var20, 20, 200)) {
            this.ikn = true;
            this.ljn(var4, var20, 200);
            return true;
        }
        int var21 = var15 + var13 - 45;
        int var22 = 30;
        int var23 = var14 + var12 - var7 - 20;
        int var24 = var23 - var7 - var8;
        if (this.dgj(var3, var4, var23, var21, var7, var22)) {
            this.iai.accept(this.rc());
            KryptonClient.lr.method_1507(this.vjrq);
            return true;
        }
        var25 = 699022409;
        block3: while (true) {
            switch ((var25 - 97584000 - 874376093 + 580890285 ^ 0x21077FF6) - 1501965529 - 598423190) {
                case -1238622016: {
                    if (this.dgj(var3, var4, var24, var21, var7, var22)) {
                        KryptonClient.lr.method_1507(this.vjrq);
                        return true;
                    }
                    var25 = -2041641213;
                    continue block3;
                }
            }
            break;
        }
        return false;
    }

    public boolean method_25406(class_11909 var1) {
        this.ikn = false;
        this.nz = false;
        return false;
    }

    public boolean method_25403(class_11909 var1, double var2, double var4) {
        int var22 = -1101780658;
        int var6 = (int)(var1.comp_4798() * (double)KryptonClient.lr.method_22683().method_4495());
        int var7 = (int)(var1.comp_4799() * (double)KryptonClient.lr.method_22683().method_4495());
        int var8 = KryptonClient.lr.method_22683().method_4489();
        int var9 = KryptonClient.lr.method_22683().method_4506();
        int var10 = 70;
        int var11 = 8;
        int var12 = var10 * 2 + var11;
        int var13 = var12 + 40;
        int var14 = 275;
        int var15 = Math.max(var13, var14);
        int var16 = 370;
        int var17 = (var8 - var15) / 2;
        int var18 = (var9 - var16) / 2;
        int var19 = var18 + 45;
        int var20 = var17 + 20;
        int var21 = var19;
        if (this.nz) {
            this.pgf(var6, var7, var20, var21, 200, 200);
            return true;
        }
        var22 = -1833074068;
        while (true) {
            switch ((var22 ^ 0x3F1C027 ^ 0x3A5938F8) - 1016990988 + 205953636 + 1863809739 + 2100757472) {
                default: {
                    return false;
                }
                case 1728874166: 
            }
            if (this.ikn) {
                this.ljn(var7, var21, 200);
                return true;
            }
            var22 = -625591002;
        }
    }

    public void pgf(double var1, double var3, int var5, int var6, int var7, int var8) {
        this.jpk = class_3532.method_15350((double)((var1 - (double)var5) / (double)var7), (double)0.0, (double)1.0);
        this.qlj = class_3532.method_15350((double)(1.0 - (var3 - (double)var6) / (double)var8), (double)0.0, (double)1.0);
    }

    public void ljn(double var1, int var3, int var4) {
        this.dc = class_3532.method_15350((double)((var1 - (double)var3) / (double)var4 * 360.0), (double)0.0, (double)359.99);
    }

    public boolean method_25404(class_11908 var1) {
        int var2 = 1245803353;
        if (var1.method_74228() == 256) {
            KryptonClient.lr.method_1507(this.vjrq);
            return true;
        }
        var2 = -112663195;
        block3: while (true) {
            switch ((var2 + 1786462932 ^ 0x5601E99A) - 1394897238 - 1406664650 + 20845942 - 1786750990) {
                case 629652971: {
                    if (var1.method_74228() == 257) {
                        this.iai.accept(this.rc());
                        KryptonClient.lr.method_1507(this.vjrq);
                        return true;
                    }
                    var2 = -863938707;
                    continue block3;
                }
            }
            break;
        }
        return false;
    }

    public boolean dgj(double var1, double var3, int var5, int var6, int var7, int var8) {
        return var1 >= (double)var5 && var1 <= (double)(var5 + var7) && var3 >= (double)var6 && var3 <= (double)(var6 + var8);
    }

    public void method_25420(class_332 var1, int var2, int var3, float var4) {
    }

    public boolean method_25422() {
        return false;
    }
}

