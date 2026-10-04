/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11908
 *  net.minecraft.class_11909
 *  net.minecraft.class_3532
 *  net.minecraft.class_437
 */
package kr;

import kr.ColorSetting;
import kr.ColorUtil;
import kr.ColorWidget;
import kr.KryptonClient;
import kr.KryptonColor;
import kr.KryptonScreen;
import kr.RenderContext;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_3532;
import net.minecraft.class_437;

public class ColorPickerScreen
extends KryptonScreen {
    public ColorWidget hc;
    public ColorSetting tsk;
    public int yqz;
    public int ti;
    public int laq;
    public int zp;
    public int ixp;
    public KryptonColor pg;
    public int[] zgv;
    public boolean ikn;
    public boolean nz;
    public double dc;
    public double jpk;
    public double qlj;
    public double gek;
    public int[] uik;

    public ColorPickerScreen(ColorWidget var1, ColorSetting var2) {
        super("Color Picker: " + var2.getName().toUpperCase());
        int var10 = -918545011;
        this.hc = var1;
        String var9 = var2.getName().toUpperCase();
        StringBuilder var10001 = new StringBuilder();
        boolean var10002 = false;
        StringBuilder var10003 = new StringBuilder("Color Picker: ");
        this.yqz = 20;
        this.ti = 200;
        this.laq = 20;
        this.zp = 15;
        this.ixp = 4;
        this.ikn = false;
        this.nz = false;
        this.gek = -1.0;
        this.tsk = var2;
        this.pg = var2.m().cbaa();
        KryptonColor var3 = var2.m();
        float[] var4 = KryptonColor.xxy(var3.kfl, var3.smq, var3.gx, null);
        this.dc = var2.k();
        this.jpk = var4[1];
        this.qlj = var4[2];
        int var5 = 50;
        this.zgv = new int[var5];
        int var6 = 0;
        block3: while (true) {
            var10 = 1113045154;
            block4: while (true) {
                switch (var10 + 1642957501 + 594018579 - 343987803 + 1826037022 - 1635269134 ^ 0x44587E3F) {
                    default: {
                        if (var6 < var5) {
                            double var7 = (double)var6 / (double)var5 * 360.0;
                            this.zgv[var6] = KryptonColor.ppe(var7, 1.0, 1.0).jrs();
                            ++var6;
                            continue block3;
                        }
                        var10 = -450861796;
                        continue block4;
                    }
                    case 621511582: 
                }
                break;
            }
            break;
        }
    }

    @Override
    public int rvj() {
        int var1 = 70;
        int var2 = 8;
        int var3 = var1 * 3 + var2 * 2;
        int var4 = var3 + 40;
        int var5 = 275;
        return Math.max(var4, var5);
    }

    @Override
    public int hc() {
        return 370;
    }

    public void sz() {
        KryptonColor var1 = KryptonColor.ppe(this.dc, this.jpk, this.qlj);
        var1.qg = 255;
        this.tsk.o(var1);
        this.tsk.si(this.dc);
    }

    public void yeu() {
        int var8 = -1446730639;
        if (!(Math.abs(this.gek - this.dc) < 0.01)) {
            this.gek = this.dc;
            int var1 = 50;
            this.uik = new int[var1 * var1];
            int var2 = 0;
            block6: while (true) {
                var8 = -1206563396;
                block7: while (true) {
                    switch ((var8 ^ 0x43610A3B ^ 0x2E5100E) - 1876666374 + 780308064 - 879226409 + 1045855475) {
                        default: {
                            if (var2 < var1) {
                                int var3 = 0;
                                block8: while (true) {
                                    var8 = 1914451897;
                                    block9: while (true) {
                                        switch ((var8 ^ 0x45D492AB ^ 0x5EEAC2B0) - 2096623232 + 1864409706 - 849824389 - 593551747) {
                                            case 88272772: {
                                                if (var3 < var1) {
                                                    double var4 = (double)var3 / (double)var1;
                                                    double var6 = 1.0 - (double)var2 / (double)var1;
                                                    this.uik[var2 * var1 + var3] = KryptonColor.ppe(this.dc, var4, var6).jrs();
                                                    ++var3;
                                                    continue block8;
                                                }
                                                var8 = -699387974;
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
                            var8 = -312203884;
                            continue block7;
                        }
                        case 1970648261: 
                    }
                    break;
                }
                break;
            }
            return;
        }
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void pn(RenderContext var1, int var2, int var3, int var4, int var5, int var6, int var7, float var8) {
        var38 = -910580188;
        var9 = var3 + 14;
        var10 = var2 + 20;
        var11 = var9;
        this.yeu();
        this.nl(var1, var10, var11, 200, 200);
        var12 = var10 + 200 + 15;
        var13 = var11;
        this.avv(var1, var12, var13, 20, 200);
        var14 = var11 + 200 + 15;
        var15 = (var4 - 40 - 15) / 2;
        var16 = 30;
        var1.ncd(new KryptonColor(50, 50, 55), var10 - 1, var14 - 1, var10 + var15 + 1, var14 + var16 + 1, 4.0, 4.0, 4.0, 4.0);
        var1.ncd(new KryptonColor(this.pg.kfl, this.pg.smq, this.pg.gx), var10, var14, var10 + var15, var14 + var16, 3.0, 3.0, 3.0, 3.0);
        var17 = new KryptonColor(150, 150, 150, 255);
        var10002 = new StringBuilder("\u264a\u38ca\u334a\u324a\u334a\u36ca\u2f4a\u35ca");
        for (var10001 = 0; var10001 < 8; ++var10001) {
            var76 = ((var10002.charAt(var10001) ^ 244) + 87 ^ 42) + 65;
            var77 = (char)((var76 & 65408) >> 7 | var76 << 9);
            var10002.setCharAt(var10001, (char)((var76 & 65408) >> 7 | var76 << 9));
        }
        var18 = var1.yuj(var10002.toString());
        var10002 = new StringBuilder("\u80ec\u90ea\u20ea\u00eb\u20ea\u50ea\ua0eb\ub0ea");
        for (var10001 = 0; var10001 < 8; ++var10001) {
            var80 = var10002.charAt(var10001) - 250;
            var81 = (char)((((var80 & 61440) >> 12 | var80 << 4) ^ 18) + 247 ^ 99);
            var10002.setCharAt(var10001, (char)((((var80 & 61440) >> 12 | var80 << 4) ^ 18) + 247 ^ 99));
        }
        var1.gh(var10002.toString(), (double)(var10 + var15 / 2) - var18 / 2.0, var14 + var16 + 5, var17);
        var20 = this.tsk.m();
        var21 = var10 + var15 + 15;
        var1.ncd(new KryptonColor(50, 50, 55), var21 - 1, var14 - 1, var21 + var15 + 1, var14 + var16 + 1, 4.0, 4.0, 4.0, 4.0);
        var1.ncd(new KryptonColor(var20.kfl, var20.smq, var20.gx), var21, var14, var21 + var15, var14 + var16, 3.0, 3.0, 3.0, 3.0);
        var10002 = new StringBuilder("\u4f7c\u453c\u39bc");
        for (var10001 = 0; var10001 < 3; ++var10001) {
            var84 = var10002.charAt(var10001);
            var149 = (var84 & 65024) >> 9;
            var85 = (((var84 & 65024) >> 9 | var84 << 7) ^ 188) + 228 + 138;
            var150 = ((((var84 & 65024) >> 9 | var84 << 7) ^ 188) + 228 + 138 & 57344) >> 13;
            var84 = (char)((((var149 | var84 << 7) ^ 188) + 228 + 138 & 57344) >> 13 | (((var84 & 65024) >> 9 | var84 << 7) ^ 188) + 228 + 138 << 3);
            var10002.setCharAt(var10001, (char)(var150 | var85 << 3));
        }
        var22 = var1.yuj(var10002.toString());
        var10002 = new StringBuilder("\ud17f\udcff\ue5ff");
        for (var10001 = 0; var10001 < 3; ++var10001) {
            var89 = var10002.charAt(var10001);
            var92 = (char)(((((((var89 & '\u0000') >> 16 | var89 << 0) & 64512) >> 10 | ((var89 & '\u0000') >> 16 | var89 << 0) << 6) & 57344) >> 13 | ((((var89 & '\u0000') >> 16 | var89 << 0) & 64512) >> 10 | ((var89 & '\u0000') >> 16 | var89 << 0) << 6) << 3) + 176 - 4);
            var10002.setCharAt(var10001, (char)(((((((var89 & '\u0000') >> 16 | var89 << 0) & 64512) >> 10 | ((var89 & '\u0000') >> 16 | var89 << 0) << 6) & 57344) >> 13 | ((((var89 & '\u0000') >> 16 | var89 << 0) & 64512) >> 10 | ((var89 & '\u0000') >> 16 | var89 << 0) << 6) << 3) + 176 - 4));
        }
        var1.gh(var10002.toString(), (double)(var21 + var15 / 2) - var22 / 2.0, var14 + var16 + 5, var17);
        var24 = 70;
        var25 = 8;
        var26 = this.hiqd + this.hc() - 45;
        var27 = 30;
        var28 = var2 + var4 - var24 - 20;
        var29 = var28 - var24 - var25;
        var30 = var29 - var24 - var25;
        var31 = new KryptonColor(245, 245, 245, 255);
        var1.ncd(ColorUtil.ruo(255, 1), var28, var26, var28 + var24, var26 + var27, 5.0, 5.0, 5.0, 5.0);
        var10002 = new StringBuilder("\u551c\u631c\u761c\u671c");
        for (var10001 = 0; var10001 < 4; ++var10001) {
            var95 = var10002.charAt(var10001);
            var98 = (char)(((((((var95 & 64512) >> 10 | var95 << 6) & 65408) >> 7 | ((var95 & 64512) >> 10 | var95 << 6) << 9) ^ 184) - 182 & 65408) >> 7 | (((((var95 & 64512) >> 10 | var95 << 6) & 65408) >> 7 | ((var95 & 64512) >> 10 | var95 << 6) << 9) ^ 184) - 182 << 9);
            var10002.setCharAt(var10001, (char)(((((((var95 & 64512) >> 10 | var95 << 6) & 65408) >> 7 | ((var95 & 64512) >> 10 | var95 << 6) << 9) ^ 184) - 182 & 65408) >> 7 | (((((var95 & 64512) >> 10 | var95 << 6) & 65408) >> 7 | ((var95 & 64512) >> 10 | var95 << 6) << 9) ^ 184) - 182 << 9));
        }
        var32 = var1.yuj(var10002.toString());
        var10000 = var1;
        var10001 = 0;
        var10002 = new StringBuilder("\ua7ed\uc3ed\ueded\ucbed");
        block17: while (true) {
            var38 = 463177888;
            while (true) {
                block24: {
                    switch ((var38 - 1486567159 ^ 1816634646) + 1959161280 + 47464655 + 227626577 ^ 1328670615) {
                        case -146662585: {
                            var54 = var10002;
                            if (var10001 >= 6) ** GOTO lbl84
                            var124 = (var10002.charAt(var10001) - 44 ^ 93) - 91;
                            var125 = (char)(((var124 & 49152) >> 14 | var124 << 2) ^ 240);
                            var10002.setCharAt(var10001, (char)(((var124 & 49152) >> 14 | var124 << 2) ^ 240));
                            ++var10001;
                            break block24;
lbl84:
                            // 1 sources

                            var38 = -1924935854;
                            break;
                        }
                        default: {
                            var54 = var10002;
                            if (var10001 < 4) {
                                var101 = var10002.charAt(var10001) + 91;
                                var157 = (var101 & 65532) >> 2;
                                var102 = ((var101 & 65532) >> 2 | var101 << 14) + 57 - 203;
                                var158 = (((var101 & 65532) >> 2 | var101 << 14) + 57 - 203 & 65408) >> 7;
                                var103 = (char)(((var157 | var101 << 14) + 57 - 203 & 65408) >> 7 | ((var101 & 65532) >> 2 | var101 << 14) + 57 - 203 << 9);
                                var10002.setCharAt(var10001, (char)(var158 | var102 << 9));
                                ++var10001;
                                continue block17;
                            }
                            var38 = -906673219;
                        }
                    }
                    switch (((var38 ^ 1586640046) - 1610543780 + 1612016298 - 1408524415 ^ 1230948610) - 281508520) {
                        default: {
                            var10000.gh(var54.toString(), (double)(var28 + var24 / 2) - var32 / 2.0, var26 + 8, var31);
                            var1.ncd(new KryptonColor(60, 60, 65, 255), var29, var26, var29 + var24, var26 + var27, 5.0, 5.0, 5.0, 5.0);
                            var10000 = var1;
                            var10001 = 0;
                            var10002 = new StringBuilder("\uc106\u404e\u810b\uc04e\u4109\u010b");
                            break;
                        }
                        case 635658201: {
                            var34 = var10000.yuj(var54.toString());
                            var10000 = var1;
                            var10001 = 0;
                            var10002 = new StringBuilder("\ua3ff\u5080\u4900\u5380\u5280\u5600");
                            block19: while (true) {
                                var38 = 1255313212;
                                while (true) {
                                    switch (var38 - 67861355 - 910957597 - 290688759 - 320263443 ^ 858876779 ^ 803918121) {
                                        case -255120920: {
                                            var56 = var10002;
                                            if (var10001 < 6) {
                                                var119 = var10002.charAt(var10001);
                                                var122 = (char)((((((((var119 & 57344) >> 13 | var119 << 3) & 65472) >> 6 | ((var119 & 57344) >> 13 | var119 << 3) << 10) & 65520) >> 4 | ((((var119 & 57344) >> 13 | var119 << 3) & 65472) >> 6 | ((var119 & 57344) >> 13 | var119 << 3) << 10) << 12) ^ 178) + 78);
                                                var10002.setCharAt(var10001, (char)((((((((var119 & 57344) >> 13 | var119 << 3) & 65472) >> 6 | ((var119 & 57344) >> 13 | var119 << 3) << 10) & 65520) >> 4 | ((((var119 & 57344) >> 13 | var119 << 3) & 65472) >> 6 | ((var119 & 57344) >> 13 | var119 << 3) << 10) << 12) ^ 178) + 78));
                                                ++var10001;
                                                continue block19;
                                            }
                                            var38 = 457198067;
                                            break;
                                        }
                                        default: {
                                            var56 = var10002;
                                            if (var10001 >= 5) ** GOTO lbl141
                                            var107 = var10002.charAt(var10001);
                                            var159 = (var107 & 49152) >> 14;
                                            var108 = (var107 & 49152) >> 14 | var107 << 2;
                                            var160 = (((var107 & 49152) >> 14 | var107 << 2) & 61440) >> 12;
                                            var107 = ((var159 | var107 << 2) & 61440) >> 12 | ((var107 & 49152) >> 14 | var107 << 2) << 4;
                                            var159 = ((var160 | var108 << 4) & 65534) >> 1;
                                            var110 = (((var160 | var108 << 4) & 65534) >> 1 | var107 << 15) + 62;
                                            var162 = ((((var160 | var108 << 4) & 65534) >> 1 | var107 << 15) + 62 & 65472) >> 6;
                                            var111 = (char)(((var159 | var107 << 15) + 62 & 65472) >> 6 | (((var160 | var108 << 4) & 65534) >> 1 | var107 << 15) + 62 << 10);
                                            var10002.setCharAt(var10001, (char)(var162 | var110 << 10));
                                            ++var10001;
                                            ** GOTO lbl164
lbl141:
                                            // 1 sources

                                            var38 = -1445008132;
                                        }
                                    }
                                    switch (var38 - 1345096797 - 2000604312 + 250874103 - 698034003 - 1759070212 - 1665753161) {
                                        default: {
                                            var36 = var10000.yuj(var56.toString());
                                            var10002 = new StringBuilder("\u6552\u6565\u6573\u6565\u6574");
                                            for (var10001 = 0; var10001 < 5; ++var10001) {
                                                var115 = var10002.charAt(var10001);
                                                var163 = (var115 & 65472) >> 6;
                                                var116 = ((var115 & 65472) >> 6 | var115 << 10) - 189 - 133 - 82;
                                                var164 = (((var115 & 65472) >> 6 | var115 << 10) - 189 - 133 - 82 & 64512) >> 10;
                                                var115 = (char)(((var163 | var115 << 10) - 189 - 133 - 82 & 64512) >> 10 | ((var115 & 65472) >> 6 | var115 << 10) - 189 - 133 - 82 << 6);
                                                var10002.setCharAt(var10001, (char)(var164 | var116 << 6));
                                            }
                                            var1.gh(var10002.toString(), (double)(var30 + var24 / 2) - var36 / 2.0, var26 + 8, var31);
                                            return;
                                        }
                                        case 1829448277: 
                                    }
                                    var10000.gh(var56.toString(), (double)(var29 + var24 / 2) - var34 / 2.0, var26 + 8, var31);
                                    var1.ncd(new KryptonColor(70, 50, 40, 255), var30, var26, var30 + var24, var26 + var27, 5.0, 5.0, 5.0, 5.0);
                                    var10000 = var1;
                                    var10001 = 0;
                                    var10002 = new StringBuilder("\u10a2\u10c8\u10e4\u10c8\u10e6");
lbl164:
                                    // 2 sources

                                    var38 = -1680200131;
                                }
                                break;
                            }
                        }
                    }
                }
                var38 = -1214541347;
            }
            break;
        }
    }

    public void nl(RenderContext var1, int var2, int var3, int var4, int var5) {
        int var11 = -380013470;
        int var6 = var4 / 4;
        int var7 = 0;
        block6: while (true) {
            var11 = 771035632;
            while (true) {
                switch ((var11 - 633472097 + 1469021723 ^ 0x57F134E7 ^ 0x4467EF3A) - 1205951035 + 611098347) {
                    default: {
                        var1.fzq(new KryptonColor(50, 50, 55), var2 - 1, var3 - 1, var2 + var4 + 1, var3 + var5 + 1, 2.0, 2.0, 2.0, 2.0, 1.0);
                        var7 = var2 + (int)(this.jpk * (double)var4);
                        int var13 = var3 + (int)((1.0 - this.qlj) * (double)var5);
                        var1.hkp(new KryptonColor(0, 0, 0, 200), var7, var13, 6.0);
                        var1.hkp(new KryptonColor(255, 255, 255), var7, var13, 5.0);
                        KryptonColor var14 = this.tsk.m();
                        var1.hkp(new KryptonColor(var14.kfl, var14.smq, var14.gx), var7, var13, 4.0);
                        return;
                    }
                    case 685741351: 
                }
                if (var7 < var6) {
                    int var8 = 0;
                    block8: while (true) {
                        var11 = 1709268574;
                        block9: while (true) {
                            switch (((var11 ^ 0x7D57254) - 1977137421 ^ 0x54EA1E0B) + 1311036249 - 1519018611 ^ 0x2D2D68A1) {
                                default: {
                                    if (var8 < var6) {
                                        int var9 = this.uik[var7 * var6 + var8];
                                        KryptonColor var10 = new KryptonColor(var9);
                                        var1.nat(var2 + var8 * 4, var3 + var7 * 4, 4.0, 4.0, var10);
                                        ++var8;
                                        continue block8;
                                    }
                                    var11 = 380680832;
                                    continue block9;
                                }
                                case -299046381: 
                            }
                            break;
                        }
                        break;
                    }
                    ++var7;
                    continue block6;
                }
                var11 = -319287722;
            }
            break;
        }
    }

    public void avv(RenderContext var1, int var2, int var3, int var4, int var5) {
        int var10 = -808510454;
        int var6 = var5 / 4;
        int var7 = 0;
        block3: while (true) {
            var10 = 1487917883;
            while (true) {
                switch (((var10 - 1408194267 ^ 0x78A645A5) - 29520140 ^ 0x3CF9F60) - 1478711117 ^ 0x243F7A1B) {
                    case -750674527: {
                        var1.fzq(new KryptonColor(50, 50, 55), var2 - 1, var3 - 1, var2 + var4 + 1, var3 + var5 + 1, 2.0, 2.0, 2.0, 2.0, 1.0);
                        var7 = var3 + (int)(this.dc / 360.0 * (double)var5);
                        var1.ncd(new KryptonColor(0, 0, 0, 180), var2 - 2, var7 - 2, var2 + var4 + 2, var7 + 2, 2.0, 2.0, 2.0, 2.0);
                        var1.ncd(new KryptonColor(255, 255, 255), var2 - 1, var7 - 1, var2 + var4 + 1, var7 + 1, 1.0, 1.0, 1.0, 1.0);
                        return;
                    }
                }
                if (var7 < var6) {
                    int var8 = this.zgv[var7];
                    KryptonColor var9 = new KryptonColor(var8);
                    var1.nat(var2, var3 + var7 * 4, var4, 4.0, var9);
                    ++var7;
                    continue block3;
                }
                var10 = -1970951247;
            }
            break;
        }
    }

    public boolean method_25402(class_11909 var1, boolean var2) {
        int var21 = 708455362;
        int var3 = this.rpx(var1.comp_4798());
        int var4 = this.rpx(var1.comp_4799());
        int var5 = this.rvj();
        int var6 = this.hc();
        int var8 = this.jld + 20;
        int var7 = this.hiqd + 45;
        int var9 = var7;
        if (this.dgj(var3, var4, var8, var9, 200, 200)) {
            this.nz = true;
            this.pgf(var3, var4, var8, var9, 200, 200);
            return true;
        }
        int var10 = var8 + 200 + 15;
        int var11 = var9;
        if (this.dgj(var3, var4, var10, var11, 20, 200)) {
            this.ikn = true;
            this.ljn(var4, var11, 200);
            return true;
        }
        int var12 = 70;
        int var13 = 8;
        int var14 = this.hiqd + var6 - 45;
        int var15 = 30;
        int var16 = this.jld + var5 - var12 - 20;
        int var17 = var16 - var12 - var13;
        int var18 = var17 - var12 - var13;
        if (this.dgj(var3, var4, var16, var14, var12, var15)) {
            this.hc.lr.method_1507((class_437)KryptonClient.euq.eag);
            return true;
        }
        var21 = -34255585;
        block4: while (true) {
            switch (((var21 ^ 0x3FDE3ECA) + 999749930 ^ 0x19FCDA3E ^ 0x72C1D713) + 874196096 ^ 0x4A8B884E) {
                default: {
                    if (this.dgj(var3, var4, var17, var14, var12, var15)) {
                        this.tsk.o(this.pg);
                        this.hc.lr.method_1507((class_437)KryptonClient.euq.eag);
                        return true;
                    }
                    var21 = -1781328480;
                    continue block4;
                }
                case -2009080201: {
                    if (this.dgj(var3, var4, var18, var14, var12, var15)) {
                        KryptonColor var19 = this.tsk.j();
                        this.tsk.o(var19);
                        float[] var20 = KryptonColor.xxy(var19.kfl, var19.smq, var19.gx, null);
                        this.dc = var20[0] * 360.0f;
                        this.jpk = var20[1];
                        this.qlj = var20[2];
                        this.tsk.si(this.dc);
                        this.gek = -1.0;
                        return true;
                    }
                    var21 = -769728227;
                    continue block4;
                }
                case 1007519970: 
            }
            break;
        }
        return super.method_25402(var1, var2);
    }

    public boolean method_25406(class_11909 var1) {
        this.ikn = false;
        this.nz = false;
        return super.method_25406(var1);
    }

    public boolean method_25403(class_11909 var1, double var2, double var4) {
        int var11 = 557596277;
        int var6 = this.rpx(var1.comp_4798());
        int var7 = this.rpx(var1.comp_4799());
        int var8 = this.hiqd + 45;
        int var9 = this.jld + 20;
        int var10 = var8;
        if (this.nz) {
            this.pgf(var6, var7, var9, var10, 200, 200);
            return true;
        }
        var11 = 2045639761;
        block3: while (true) {
            switch ((var11 ^ 0x5F03ED16 ^ 0x2A58F3B5 ^ 0x6C37E9F5 ^ 0x47FD6B52) + 1356963762 ^ 0x73A80C07) {
                case 200674304: {
                    if (this.ikn) {
                        this.ljn(var7, var10, 200);
                        return true;
                    }
                    var11 = 1413332476;
                    continue block3;
                }
            }
            break;
        }
        return super.method_25403(var1, var2, var4);
    }

    public void pgf(double var1, double var3, int var5, int var6, int var7, int var8) {
        this.jpk = class_3532.method_15350((double)((var1 - (double)var5) / (double)var7), (double)0.0, (double)1.0);
        this.qlj = class_3532.method_15350((double)(1.0 - (var3 - (double)var6) / (double)var8), (double)0.0, (double)1.0);
        this.sz();
    }

    public void ljn(double var1, int var3, int var4) {
        this.dc = class_3532.method_15350((double)((var1 - (double)var3) / (double)var4 * 360.0), (double)0.0, (double)359.99);
        this.sz();
    }

    public boolean method_25404(class_11908 var1) {
        int var2 = 219081844;
        if (var1.method_74228() == 256) {
            this.tsk.o(this.pg);
            this.hc.lr.method_1507((class_437)KryptonClient.euq.eag);
            return true;
        }
        var2 = 1554371626;
        block3: while (true) {
            switch (((var2 ^ 0x34C27C6D ^ 0x32065F1) + 973238003 + 474715199 ^ 0x2985E25C) - 1427045151) {
                default: {
                    if (var1.method_74228() == 257) {
                        this.hc.lr.method_1507((class_437)KryptonClient.euq.eag);
                        return true;
                    }
                    var2 = 278697493;
                    continue block3;
                }
                case -12945976: 
            }
            break;
        }
        return super.method_25404(var1);
    }
}

