/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11908
 *  net.minecraft.class_11909
 *  net.minecraft.class_3532
 */
package kr;

import kr.KryptonColor;
import kr.MathUtil;
import kr.ModuleButton;
import kr.NumberSetting;
import kr.RenderContext;
import kr.Setting;
import kr.SettingWidget;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_3532;

public class NumberWidget
extends SettingWidget {
    public NumberSetting lo;
    public KryptonColor yc = new KryptonColor(60, 60, 65);
    public float um = 4.0f;
    public float lt = 2.0f;
    public boolean hw;
    public double fhb;
    public double rl = 0.0;

    public NumberWidget(ModuleButton var1, Setting var2, int var3) {
        super(var1, var2, var3);
        this.lo = (NumberSetting)var2;
    }

    @Override
    public void vk(RenderContext var1, int var2, int var3, float var4) {
        this.fhb = (this.lo.apn() - this.lo.xk()) / (this.lo.la() - this.lo.xk()) * (double)this.jh();
        this.rl = MathUtil.vep((float)(0.5 * (double)var4), this.rl, this.fhb);
        int var5 = this.qrn() + this.krs + this.mmf() + 25;
        int var6 = this.xpx() + 5;
        int var7 = this.jh() - 10;
        var1.ncd(this.yc, var6, var5, var6 + var7, (float)var5 + 4.0f, 2.0, 2.0, 2.0, 2.0);
        if (this.rl > 2.5) {
            var1.ncd(this.kvk, var6, var5, (double)var6 + Math.max(this.rl - 5.0, 0.0), (float)var5 + 4.0f, 2.0, 2.0, 2.0, 2.0);
        }
        String var8 = this.ca();
        int var9 = this.qrn() + this.mmf() + this.krs + 9;
        var1.gh(this.lo.getName(), this.xpx() + 5, var9, SettingWidget.ka);
        double var10 = var1.yuj(var8);
        int var12 = (int)((double)(this.xpx() + this.jh()) - var10 - 5.0);
        var1.gh(var8, var12, var9, this.kvk);
    }

    public String ca() {
        StringBuilder var9;
        StringBuilder var10001;
        int var10000;
        int var5 = 1663293335;
        double var1 = this.lo.apn();
        double var3 = this.lo.th();
        if (var3 >= 1.0) {
            var10000 = 0;
            var10001 = new StringBuilder("\u0100\u01c8\u01d8\u0708");
            var5 = 327728355;
        } else {
            var5 = -481281862;
            block18: while (true) {
                switch ((var5 + 71905439 + 1605242076 - 1924393816 ^ 0x4A9922C) - 122260754 + 1350874953) {
                    case -1709936061: {
                        if (var3 >= 1.0E-4) {
                            var10000 = 0;
                            var10001 = new StringBuilder("\u44a2\u45c2\u4682\u4cc2");
                            var5 = -2022637154;
                            break block18;
                        }
                        var5 = -1481074612;
                        continue block18;
                    }
                    case -913959327: {
                        if (var3 >= 0.001) {
                            var10000 = 0;
                            var10001 = new StringBuilder("\uc001\u6002\u1fff\u7ff9");
                            var5 = 1992359843;
                            break block18;
                        }
                        var5 = 1663928317;
                        continue block18;
                    }
                    case -443702662: {
                        return String.valueOf(var1);
                    }
                    default: {
                        if (var3 >= 0.1) {
                            var10000 = 0;
                            var10001 = new StringBuilder("\u25ea\u2eea\u31ea\u66ea");
                            var5 = -328787271;
                            break block18;
                        }
                        var5 = -513347512;
                        continue block18;
                    }
                    case 524221054: {
                        if (var3 >= 0.01) {
                            var10000 = 0;
                            var10001 = new StringBuilder("\u0181\u8184\u817a\u8160");
                            var5 = 13110636;
                            break block18;
                        }
                        var5 = -1818219549;
                        continue block18;
                    }
                }
                break;
            }
        }
        block19: while (true) {
            switch (((var5 ^ 0x4FDAE9C1) + 1237024252 + 455884814 ^ 0x703D400E) - 2106477952 ^ 0x2806922A) {
                default: {
                    var9 = var10001;
                    if (var10000 >= 4) {
                        var5 = -761393504;
                        break block19;
                    }
                    char var34 = var10001.charAt(var10000);
                    char var37 = (char)((((((var34 & 0xFFFC) >> 2 | var34 << 14) & 0xFC00) >> 10 | ((var34 & 0xFFFC) >> 2 | var34 << 14) << 6) + 17 - 53 & 0xFE00) >> 9 | ((((var34 & 0xFFFC) >> 2 | var34 << 14) & 0xFC00) >> 10 | ((var34 & 0xFFFC) >> 2 | var34 << 14) << 6) + 17 - 53 << 7);
                    var10001.setCharAt(var10000, (char)((((((var34 & 0xFFFC) >> 2 | var34 << 14) & 0xFC00) >> 10 | ((var34 & 0xFFFC) >> 2 | var34 << 14) << 6) + 17 - 53 & 0xFE00) >> 9 | ((((var34 & 0xFFFC) >> 2 | var34 << 14) & 0xFC00) >> 10 | ((var34 & 0xFFFC) >> 2 | var34 << 14) << 6) + 17 - 53 << 7));
                    ++var10000;
                    var5 = -2022637154;
                    continue block19;
                }
                case -754174426: {
                    var9 = var10001;
                    if (var10000 >= 4) {
                        var5 = 920669368;
                        break block19;
                    }
                    int var28 = var10001.charAt(var10000) ^ 0xCB ^ 0x21;
                    char var31 = (char)((((((var28 & 0xFF80) >> 7 | var28 << 9) & 0xFF80) >> 7 | ((var28 & 0xFF80) >> 7 | var28 << 9) << 9) & 0xFC00) >> 10 | ((((var28 & 0xFF80) >> 7 | var28 << 9) & 0xFF80) >> 7 | ((var28 & 0xFF80) >> 7 | var28 << 9) << 9) << 6);
                    var10001.setCharAt(var10000, (char)((((((var28 & 0xFF80) >> 7 | var28 << 9) & 0xFF80) >> 7 | ((var28 & 0xFF80) >> 7 | var28 << 9) << 9) & 0xFC00) >> 10 | ((((var28 & 0xFF80) >> 7 | var28 << 9) & 0xFF80) >> 7 | ((var28 & 0xFF80) >> 7 | var28 << 9) << 9) << 6));
                    ++var10000;
                    var5 = -328787271;
                    continue block19;
                }
                case 461346696: {
                    var9 = var10001;
                    if (var10000 >= 4) {
                        var5 = -1166061966;
                        break block19;
                    }
                    char var24 = var10001.charAt(var10000);
                    char var25 = (char)((((var24 & 0xFFF8) >> 3 | var24 << 13) ^ 0x68) + 93 - 218 + 90);
                    var10001.setCharAt(var10000, (char)((((var24 & 0xFFF8) >> 3 | var24 << 13) ^ 0x68) + 93 - 218 + 90));
                    ++var10000;
                    var5 = 327728355;
                    continue block19;
                }
                case 1487459528: {
                    var9 = var10001;
                    if (var10000 >= 4) {
                        var5 = -1301576299;
                        break block19;
                    }
                    char var19 = var10001.charAt(var10000);
                    int var48 = (var19 & 0xFFC0) >> 6;
                    int var20 = (var19 & 0xFFC0) >> 6 | var19 << 10;
                    int var49 = (((var19 & 0xFFC0) >> 6 | var19 << 10) & 0xFF80) >> 7;
                    var19 = (char)((((var48 | var19 << 10) & 0xFF80) >> 7 | ((var19 & 0xFFC0) >> 6 | var19 << 10) << 9) + 222 - 21 ^ 0xF2);
                    var10001.setCharAt(var10000, (char)((var49 | var20 << 9) + 222 - 21 ^ 0xF2));
                    ++var10000;
                    var5 = 1992359843;
                    continue block19;
                }
                case 1849624339: {
                    var9 = var10001;
                    if (var10000 >= 4) {
                        var5 = -1407704352;
                        break block19;
                    }
                    int var15 = var10001.charAt(var10000) - 245 + 29 ^ 0xCC;
                    char var16 = (char)(((var15 & 0x8000) >> 15 | var15 << 1) ^ 0xEF);
                    var10001.setCharAt(var10000, (char)(((var15 & 0x8000) >> 15 | var15 << 1) ^ 0xEF));
                    ++var10000;
                    var5 = 13110636;
                    continue block19;
                }
            }
            break;
        }
        switch (((var5 ^ 0x5755FA71 ^ 0x67C409E7) + 1843792834 ^ 0x6552A50) + 295290809 ^ 0x3BFBDF4C) {
            case -1201178859: {
                return String.format(((Object)var9).toString(), var1);
            }
            case 640639085: {
                return String.format(((Object)var9).toString(), var1);
            }
            case 736130275: {
                return String.format(((Object)var9).toString(), var1);
            }
            default: {
                return String.format(((Object)var9).toString(), var1);
            }
            case 1623668013: 
        }
        return String.format(((Object)var9).toString(), var1);
    }

    public void zb(double var1) {
        double var3 = var1 - (double)(this.xpx() + 5);
        double var5 = class_3532.method_15350((double)(var3 / (double)(this.jh() - 10)), (double)0.0, (double)1.0);
        this.lo.yzh(MathUtil.mte(var5 * (this.lo.la() - this.lo.xk()) + this.lo.xk(), this.lo.th()));
    }

    @Override
    public void yz(class_11908 var1) {
        if (this.zhk && this.luu.zo && var1.method_74228() == 259) {
            this.lo.yzh(this.lo.ajp());
        }
        super.yz(var1);
    }

    @Override
    public void yr(class_11909 var1, boolean var2) {
        if (this.gxu(var1.comp_4798(), var1.comp_4799()) && var1.method_74245() == 0) {
            this.hw = true;
            this.zb(var1.comp_4798());
        }
        super.yr(var1, var2);
    }

    @Override
    public void blk(class_11909 var1) {
        if (this.hw && var1.method_74245() == 0) {
            this.hw = false;
        }
        super.blk(var1);
    }

    @Override
    public void oh(class_11909 var1, double var2, double var4) {
        if (this.hw) {
            this.zb(var1.comp_4798());
        }
        super.oh(var1, var2, var4);
    }
}

