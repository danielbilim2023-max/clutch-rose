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

import java.util.function.Consumer;
import kr.KryptonClient;
import kr.KryptonColor;
import kr.KryptonScreen;
import kr.RenderContext;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_3532;
import net.minecraft.class_437;

public class BlockColorEditScreen
extends KryptonScreen {
    public static KryptonColor xj = new KryptonColor(150, 150, 150, 255);
    public KryptonColor pg;
    public Consumer iai;
    public class_437 vjrq;
    public int yqz;
    public int ti;
    public int laq;
    public int zp;
    public int ixp;
    public int[] zgv;
    public boolean ikn;
    public boolean nz;
    public double dc;
    public double jpk;
    public double qlj;
    public double gek;
    public int[] uik;

    public BlockColorEditScreen(String var1, KryptonColor var2, Consumer var3, class_437 var4) {
        super("Color: " + var1.toUpperCase());
        int var11 = -1088276528;
        String var10 = var1.toUpperCase();
        StringBuilder var10001 = new StringBuilder();
        boolean var10002 = false;
        StringBuilder var10003 = new StringBuilder("Color: ");
        this.yqz = 20;
        this.ti = 200;
        this.laq = 20;
        this.zp = 15;
        this.ixp = 4;
        this.ikn = false;
        this.nz = false;
        this.gek = -1.0;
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
            var11 = 676056844;
            block4: while (true) {
                switch (((var11 - 1660526751 ^ 0x150C67AC) - 639382574 + 18049531 ^ 0x3CDFFC41) - 223720744) {
                    case -1976250713: {
                        if (var7 < var6) {
                            double var8 = (double)var7 / (double)var6 * 360.0;
                            this.zgv[var7] = KryptonColor.ppe(var8, 1.0, 1.0).jrs();
                            ++var7;
                            continue block3;
                        }
                        var11 = -1502063267;
                        continue block4;
                    }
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
        int var3 = var1 * 2 + var2;
        int var4 = var3 + 40;
        int var5 = 275;
        return Math.max(var4, var5);
    }

    @Override
    public int hc() {
        return 370;
    }

    public KryptonColor rc() {
        KryptonColor var1 = KryptonColor.ppe(this.dc, this.jpk, this.qlj);
        var1.qg = 255;
        return var1;
    }

    public void yeu() {
        int var8 = -1740105639;
        if (!(Math.abs(this.gek - this.dc) < 0.01)) {
            this.gek = this.dc;
            int var1 = 50;
            this.uik = new int[var1 * var1];
            int var2 = 0;
            block6: while (true) {
                var8 = 700969648;
                while (true) {
                    switch ((var8 + 250117323 - 1452249333 ^ 0x19D77D4B) + 143860661 - 1970726556 ^ 0x760E0C9C) {
                        default: {
                            return;
                        }
                        case -115479430: 
                    }
                    if (var2 < var1) {
                        int var3 = 0;
                        block8: while (true) {
                            var8 = -656030634;
                            while (true) {
                                switch ((var8 ^ 0xFA41522) - 519234537 + 322260500 + 573715909 - 1643590838 + 1453707947) {
                                    default: {
                                        ++var2;
                                        continue block6;
                                    }
                                    case -496693415: 
                                }
                                if (var3 < var1) {
                                    double var4 = (double)var3 / (double)var1;
                                    double var6 = 1.0 - (double)var2 / (double)var1;
                                    this.uik[var2 * var1 + var3] = KryptonColor.ppe(this.dc, var4, var6).jrs();
                                    ++var3;
                                    continue block8;
                                }
                                var8 = -959747385;
                            }
                            break;
                        }
                    }
                    var8 = 783733499;
                }
                break;
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void pn(RenderContext var1, int var2, int var3, int var4, int var5, int var6, int var7, float var8) {
        var29 = 1621064898;
        var9 = this.rvj();
        var10 = var2 + 20;
        var11 = var3 + 14;
        this.yeu();
        this.nl(var1, var10, var11, 200, 200);
        var12 = var10 + 200 + 15;
        var13 = var11;
        this.avv(var1, var12, var13, 20, 200);
        var14 = var11 + 200 + 15;
        var15 = (var9 - 40 - 15) / 2;
        var16 = 30;
        var1.ncd(new KryptonColor(50, 50, 55), var10 - 1, var14 - 1, var10 + var15 + 1, var14 + var16 + 1, 4.0, 4.0, 4.0, 4.0);
        var1.ncd(new KryptonColor(this.pg.kfl, this.pg.smq, this.pg.gx), var10, var14, var10 + var15, var14 + var16, 3.0, 3.0, 3.0, 3.0);
        var10002 = new StringBuilder("\u4c02\ud002\uf402\uec02\uf402\uc002\u9402\uf802");
        for (var10001 = 0; var10001 < 8; ++var10001) {
            var49 = var10002.charAt(var10001);
            var50 = (char)((((var49 & 64512) >> 10 | var49 << 6) ^ 201) + 36 - 192 + 145);
            var10002.setCharAt(var10001, (char)((((var49 & 64512) >> 10 | var49 << 6) ^ 201) + 36 - 192 + 145));
        }
        var17 = var1.yuj(var10002.toString());
        var10002 = new StringBuilder("\u4033<\uc039\u4039\uc039;\uc037\u803a");
        for (var10001 = 0; var10001 < 8; ++var10001) {
            var53 = var10002.charAt(var10001);
            var89 = (var53 & 49152) >> 14;
            var54 = (var53 & 49152) >> 14 | var53 << 2;
            var90 = (((var53 & 49152) >> 14 | var53 << 2) & 32768) >> 15;
            var53 = (((var89 | var53 << 2) & 32768) >> 15 | ((var53 & 49152) >> 14 | var53 << 2) << 1) - 252;
            var89 = ((var90 | var54 << 1) - 252 & 0) >> 16;
            var56 = ((var90 | var54 << 1) - 252 & 0) >> 16 | var53 << 0;
            var92 = ((((var90 | var54 << 1) - 252 & 0) >> 16 | var53 << 0) & 65534) >> 1;
            var57 = (char)(((var89 | var53 << 0) & 65534) >> 1 | (((var90 | var54 << 1) - 252 & 0) >> 16 | var53 << 0) << 15);
            var10002.setCharAt(var10001, (char)(var92 | var56 << 15));
        }
        var1.gh(var10002.toString(), (double)(var10 + var15 / 2) - var17 / 2.0, var14 + var16 + 5, BlockColorEditScreen.xj);
        var19 = this.rc();
        var20 = var10 + var15 + 15;
        var1.ncd(new KryptonColor(50, 50, 55), var20 - 1, var14 - 1, var20 + var15 + 1, var14 + var16 + 1, 4.0, 4.0, 4.0, 4.0);
        var1.ncd(new KryptonColor(var19.kfl, var19.smq, var19.gx), var20, var14, var20 + var15, var14 + var16, 3.0, 3.0, 3.0, 3.0);
        var10002 = new StringBuilder("\uffb8\ubfbd\u3f86");
        for (var10001 = 0; var10001 < 3; ++var10001) {
            var60 = (var10002.charAt(var10001) ^ 98) + 111;
            var61 = (char)(((var60 & 49152) >> 14 | var60 << 2) - 2 - 212);
            var10002.setCharAt(var10001, (char)(((var60 & 49152) >> 14 | var60 << 2) - 2 - 212));
        }
        var21 = var1.yuj(var10002.toString());
        var10002 = new StringBuilder("\u470b\u670e\ua710");
        for (var10001 = 0; var10001 < 3; ++var10001) {
            var64 = var10002.charAt(var10001);
            var67 = (char)((((((((var64 & 65532) >> 2 | var64 << 14) & 65504) >> 5 | ((var64 & 65532) >> 2 | var64 << 14) << 11) ^ 78) & 65472) >> 6 | (((((var64 & 65532) >> 2 | var64 << 14) & 65504) >> 5 | ((var64 & 65532) >> 2 | var64 << 14) << 11) ^ 78) << 10) - 13);
            var10002.setCharAt(var10001, (char)((((((((var64 & 65532) >> 2 | var64 << 14) & 65504) >> 5 | ((var64 & 65532) >> 2 | var64 << 14) << 11) ^ 78) & 65472) >> 6 | (((((var64 & 65532) >> 2 | var64 << 14) & 65504) >> 5 | ((var64 & 65532) >> 2 | var64 << 14) << 11) ^ 78) << 10) - 13));
        }
        var1.gh(var10002.toString(), (double)(var20 + var15 / 2) - var21 / 2.0, var14 + var16 + 5, BlockColorEditScreen.xj);
        var23 = 70;
        var24 = 8;
        var25 = this.hiqd + this.hc() - 45;
        var26 = 30;
        var27 = var2 + var9 - var23 - 20;
        var28 = var27 - var23 - var24;
        var10000 = this;
        var39 = var1;
        var47 = 0;
        var69 = new StringBuilder("\ub464\ua464");
        block10: while (true) {
            var29 = 35361622;
            while (true) {
                block13: {
                    switch ((var29 - 261407728 + 1243529476 ^ 470114747) + 620100358 - 2004120567 - 35513987) {
                        default: {
                            var10002 = var69;
                            if (var47 < 2) {
                                var86 = var69.charAt(var47) - 64 - 33;
                                var87 = (char)(((var86 & 64512) >> 10 | var86 << 6) ^ 65 ^ 227);
                                var69.setCharAt(var47, (char)(((var86 & 64512) >> 10 | var86 << 6) ^ 65 ^ 227));
                                ++var47;
                                continue block10;
                            }
                            var29 = -1768052062;
                            break;
                        }
                        case 789530501: {
                            var10002 = var69;
                            if (var47 >= 6) ** GOTO lbl91
                            var81 = var69.charAt(var47);
                            var10006 = (var81 & 65528) >> 3;
                            var82 = (((var81 & 65528) >> 3 | var81 << 13) ^ 33) + 92 - 94;
                            var100 = ((((var81 & 65528) >> 3 | var81 << 13) ^ 33) + 92 - 94 & 57344) >> 13;
                            var81 = (char)((((var10006 | var81 << 13) ^ 33) + 92 - 94 & 57344) >> 13 | (((var81 & 65528) >> 3 | var81 << 13) ^ 33) + 92 - 94 << 3);
                            var69.setCharAt(var47, (char)(var100 | var82 << 3));
                            ++var47;
                            break block13;
lbl91:
                            // 1 sources

                            var29 = -164616727;
                        }
                    }
                    switch ((var29 - 324337774 ^ 46215284) - 1234873506 - 1753234859 ^ 171650879 ^ 1231482880) {
                        case -1942785844: {
                            var10000.soa(var39, var10002.toString(), this.zep(), var27, var25, var23, var26);
                            var10000 = this;
                            var39 = var1;
                            var47 = 0;
                            var69 = new StringBuilder("\u015b\u0179\u0176\u017b\u017d\u0174");
                            break;
                        }
                        default: {
                            var10000.soa(var39, var10002.toString(), KryptonScreen.wce, var28, var25, var23, var26);
                            return;
                        }
                    }
                }
                var29 = 1696909870;
            }
            break;
        }
    }

    public void nl(RenderContext var1, int var2, int var3, int var4, int var5) {
        int var11 = -1699201106;
        int var6 = var4 / 4;
        int var7 = 0;
        block6: while (true) {
            var11 = -927798634;
            while (true) {
                switch (((var11 ^ 0x47CBC753) - 791217356 ^ 0x381147CE ^ 0x5F747351) - 1267456209 + 1511457550) {
                    default: {
                        var1.fzq(new KryptonColor(50, 50, 55), var2 - 1, var3 - 1, var2 + var4 + 1, var3 + var5 + 1, 2.0, 2.0, 2.0, 2.0, 1.0);
                        var7 = var2 + (int)(this.jpk * (double)var4);
                        int var13 = var3 + (int)((1.0 - this.qlj) * (double)var5);
                        var1.hkp(new KryptonColor(0, 0, 0, 200), var7, var13, 6.0);
                        var1.hkp(new KryptonColor(255, 255, 255), var7, var13, 5.0);
                        KryptonColor var14 = this.rc();
                        var1.hkp(new KryptonColor(var14.kfl, var14.smq, var14.gx), var7, var13, 4.0);
                        return;
                    }
                    case 364922531: 
                }
                if (var7 < var6) {
                    int var8 = 0;
                    block8: while (true) {
                        var11 = -167776580;
                        block9: while (true) {
                            switch ((var11 + 1069970206 ^ 0x68090EC3) + 302735861 + 2033286086 - 901744775 + 86982855) {
                                case -1199831788: {
                                    if (var8 < var6) {
                                        int var9 = this.uik[var7 * var6 + var8];
                                        KryptonColor var10 = new KryptonColor(var9);
                                        var1.nat(var2 + var8 * 4, var3 + var7 * 4, 4.0, 4.0, var10);
                                        ++var8;
                                        continue block8;
                                    }
                                    var11 = 1357897217;
                                    continue block9;
                                }
                            }
                            break;
                        }
                        break;
                    }
                    ++var7;
                    continue block6;
                }
                var11 = -4901698;
            }
            break;
        }
    }

    public void avv(RenderContext var1, int var2, int var3, int var4, int var5) {
        int var10 = 1635191621;
        int var6 = var5 / 4;
        int var7 = 0;
        block3: while (true) {
            var10 = 1674167833;
            block4: while (true) {
                switch ((var10 ^ 0x3FDD411B ^ 0x5A9C23D1 ^ 0x31ECF540 ^ 0x5397F481 ^ 0x65745B1E) - 1138396266) {
                    case -1112706654: {
                        if (var7 < var6) {
                            int var8 = this.zgv[var7];
                            KryptonColor var9 = new KryptonColor(var8);
                            var1.nat(var2, var3 + var7 * 4, var4, 4.0, var9);
                            ++var7;
                            continue block3;
                        }
                        var10 = 1344533762;
                        continue block4;
                    }
                }
                break;
            }
            break;
        }
        var1.fzq(new KryptonColor(50, 50, 55), var2 - 1, var3 - 1, var2 + var4 + 1, var3 + var5 + 1, 2.0, 2.0, 2.0, 2.0, 1.0);
        var7 = var3 + (int)(this.dc / 360.0 * (double)var5);
        var1.ncd(new KryptonColor(0, 0, 0, 180), var2 - 2, var7 - 2, var2 + var4 + 2, var7 + 2, 2.0, 2.0, 2.0, 2.0);
        var1.ncd(new KryptonColor(255, 255, 255), var2 - 1, var7 - 1, var2 + var4 + 1, var7 + 1, 1.0, 1.0, 1.0, 1.0);
    }

    public boolean method_25402(class_11909 var1, boolean var2) {
        int var18 = -513280308;
        int var3 = this.rpx(var1.comp_4798());
        int var4 = this.rpx(var1.comp_4799());
        int var5 = 70;
        int var6 = 8;
        int var7 = this.rvj();
        int var8 = this.hc();
        int var10 = this.jld + 20;
        int var9 = this.hiqd + this.yfv() + 1 + 14;
        int var11 = var9;
        if (this.dgj(var3, var4, var10, var11, 200, 200)) {
            this.nz = true;
            this.pgf(var3, var4, var10, var11, 200, 200);
            return true;
        }
        int var12 = var10 + 200 + 15;
        int var13 = var11;
        if (this.dgj(var3, var4, var12, var13, 20, 200)) {
            this.ikn = true;
            this.ljn(var4, var13, 200);
            return true;
        }
        int var14 = this.hiqd + var8 - 45;
        int var15 = 30;
        int var16 = this.jld + var7 - var5 - 20;
        int var17 = var16 - var5 - var6;
        if (this.dgj(var3, var4, var16, var14, var5, var15)) {
            this.iai.accept(this.rc());
            KryptonClient.lr.method_1507(this.vjrq);
            return true;
        }
        var18 = 1094106287;
        block3: while (true) {
            switch ((var18 - 30701264 ^ 0x317FEEED) + 335217427 - 1260295817 - 390447622 - 131580824) {
                default: {
                    if (this.dgj(var3, var4, var17, var14, var5, var15)) {
                        KryptonClient.lr.method_1507(this.vjrq);
                        return true;
                    }
                    var18 = 1480253542;
                    continue block3;
                }
                case 282619495: 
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
        int var11 = -1519938674;
        int var6 = this.rpx(var1.comp_4798());
        int var7 = this.rpx(var1.comp_4799());
        int var8 = this.hiqd + this.yfv() + 1 + 14;
        int var9 = this.jld + 20;
        int var10 = var8;
        if (this.nz) {
            this.pgf(var6, var7, var9, var10, 200, 200);
            return true;
        }
        var11 = 1449443425;
        block3: while (true) {
            switch (((var11 ^ 0x588F6104) - 2018459348 + 2050563853 ^ 0x2E021314 ^ 0x3677FD6) - 876415541) {
                case 158589735: {
                    if (this.ikn) {
                        this.ljn(var7, var10, 200);
                        return true;
                    }
                    var11 = -1015673361;
                    continue block3;
                }
            }
            break;
        }
        return false;
    }

    public void pgf(double var1, double var3, int var5, int var6, int var7, int var8) {
        this.jpk = class_3532.method_15350((double)((var1 - (double)var5) / (double)var7), (double)0.0, (double)1.0);
        this.qlj = class_3532.method_15350((double)(1.0 - (var3 - (double)var6) / (double)var8), (double)0.0, (double)1.0);
    }

    public void ljn(double var1, int var3, int var4) {
        this.dc = class_3532.method_15350((double)((var1 - (double)var3) / (double)var4 * 360.0), (double)0.0, (double)359.99);
    }

    public boolean method_25404(class_11908 var1) {
        int var2 = -1616559951;
        if (var1.method_74228() == 256) {
            KryptonClient.lr.method_1507(this.vjrq);
            return true;
        }
        var2 = -82278918;
        block3: while (true) {
            switch (var2 + 1541002603 - 811473439 + 1389013325 + 832281602 - 614952840 ^ 0x37227FD1) {
                default: {
                    if (var1.method_74228() == 257) {
                        this.iai.accept(this.rc());
                        KryptonClient.lr.method_1507(this.vjrq);
                        return true;
                    }
                    var2 = 1529461624;
                    continue block3;
                }
                case -783928486: 
            }
            break;
        }
        return false;
    }
}

