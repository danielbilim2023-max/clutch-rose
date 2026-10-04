/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11908
 *  net.minecraft.class_11909
 *  net.minecraft.class_3532
 */
package kr;

import kr.ColorUtil;
import kr.KryptonColor;
import kr.MathUtil;
import kr.ModuleButton;
import kr.RangeSetting;
import kr.RenderContext;
import kr.Setting;
import kr.SettingWidget;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_3532;

public class RangeWidget
extends SettingWidget {
    public static KryptonColor yc = new KryptonColor(60, 60, 65);
    public static KryptonColor zrv = new KryptonColor(240, 240, 240);
    public static float um = 4.0f;
    public static float lt = 2.0f;
    public static float vwu = 8.0f;
    public RangeSetting shs;
    public double itq;
    public double qdx;
    public KryptonColor ask;
    public boolean cyt;
    public boolean kpg;
    public double vgb;
    public double hmy;

    public RangeWidget(ModuleButton var1, Setting var2, int var3) {
        super(var1, var2, var3);
        this.shs = (RangeSetting)var2;
        this.itq = this.xpx();
        this.qdx = this.xpx() + this.jh();
    }

    @Override
    public void vk(RenderContext var1, int var2, int var3, float var4) {
        this.vgb = (this.shs.ow() - this.shs.xk()) / (this.shs.la() - this.shs.xk()) * (double)(this.jh() - 10) + 5.0;
        this.hmy = (this.shs.gq() - this.shs.xk()) / (this.shs.la() - this.shs.xk()) * (double)(this.jh() - 10) + 5.0;
        this.itq = MathUtil.vep((float)(0.5 * (double)var4), this.itq, this.vgb);
        this.qdx = MathUtil.vep((float)(0.5 * (double)var4), this.qdx, this.hmy);
        int var5 = this.qrn() + this.krs + this.mmf() + 25;
        int var6 = this.xpx() + 5;
        int var7 = this.jh() - 10;
        var1.ncd(yc, var6, var5, var6 + var7, (float)var5 + 4.0f, 2.0, 2.0, 2.0, 2.0);
        if (this.qdx > this.itq) {
            var1.ncd(this.kvk, (double)var6 + this.itq - 5.0, var5, (double)var6 + this.qdx - 5.0, (float)var5 + 4.0f, 2.0, 2.0, 2.0, 2.0);
        }
        String var8 = this.ugk();
        int var9 = this.qrn() + this.mmf() + this.krs + 9;
        var1.gh(this.shs.getName(), this.xpx() + 5, var9, SettingWidget.ka);
        double var10 = var1.yuj(var8);
        int var12 = (int)((double)(this.xpx() + this.jh()) - var10 - 5.0);
        var1.gh(var8, var12, var9, this.kvk);
        float var13 = (float)var5 + 2.0f - 4.0f;
        var1.ncd(zrv, (double)var6 + this.itq - 5.0 - 4.0, var13, (double)var6 + this.itq - 5.0 + 4.0, var13 + 8.0f, 4.0, 4.0, 4.0, 4.0);
        var1.ncd(zrv, (double)var6 + this.qdx - 5.0 - 4.0, var13, (double)var6 + this.qdx - 5.0 + 4.0, var13 + 8.0f, 4.0, 4.0, 4.0, 4.0);
    }

    public String ugk() {
        String var2;
        if (this.shs.ow() == this.shs.gq()) {
            return this.ydr(this.shs.ow());
        }
        String var1 = var2 = this.ydr(this.shs.gq());
        StringBuilder var10000 = new StringBuilder().append(var1);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder(" - ");
        return var10000.append(" - ").append(var2).toString();
    }

    public String ydr(double var1) {
        StringBuilder var9;
        StringBuilder var10001;
        int var10000;
        int var5 = -481181491;
        double var3 = this.shs.th();
        if (var3 == 0.1) {
            var10000 = 0;
            var10001 = new StringBuilder("\u5071\ue071\u1072\u6075");
            var5 = 456172516;
        } else {
            var5 = -342923137;
            block15: while (true) {
                switch ((var5 ^ 0x48531BAC) + 564801204 + 2173733 + 262411500 + 2133504612 + 1386878897) {
                    case -1811360575: {
                        return String.valueOf(var1);
                    }
                    default: {
                        if (var3 == 0.01) {
                            var10000 = 0;
                            var10001 = new StringBuilder("\u0272\u0302\u0342\u0682");
                            var5 = -1722433230;
                            break block15;
                        }
                        var5 = 403457585;
                        continue block15;
                    }
                    case 1403229815: {
                        if (var3 == 0.001) {
                            var10000 = 0;
                            var10001 = new StringBuilder("\u1293\u1713\u1993\u3313");
                            var5 = 1106747786;
                            break block15;
                        }
                        var5 = 675355375;
                        continue block15;
                    }
                    case 1666595357: {
                        if (var3 >= 1.0) {
                            var10000 = 0;
                            var10001 = new StringBuilder("\ua0d2\uc0d3\u00d4\uc0da");
                            var5 = 1190114626;
                            break block15;
                        }
                        var5 = -661159861;
                        continue block15;
                    }
                }
                break;
            }
        }
        block16: while (true) {
            switch ((var5 ^ 0x2696ABE3) + 21829596 + 723743665 + 659351772 + 1488555883 ^ 0x10897772) {
                case -90932055: {
                    var9 = var10001;
                    if (var10000 >= 4) {
                        var5 = -26001164;
                        break block16;
                    }
                    int var30 = var10001.charAt(var10000) - 145;
                    char var33 = (char)((((((var30 & 0xFFFF) >> 0 | var30 << 16) + 34 & 0xFFFC) >> 2 | ((var30 & 0xFFFF) >> 0 | var30 << 16) + 34 << 14) & 0xFC00) >> 10 | ((((var30 & 0xFFFF) >> 0 | var30 << 16) + 34 & 0xFFFC) >> 2 | ((var30 & 0xFFFF) >> 0 | var30 << 16) + 34 << 14) << 6);
                    var10001.setCharAt(var10000, (char)((((((var30 & 0xFFFF) >> 0 | var30 << 16) + 34 & 0xFFFC) >> 2 | ((var30 & 0xFFFF) >> 0 | var30 << 16) + 34 << 14) & 0xFC00) >> 10 | ((((var30 & 0xFFFF) >> 0 | var30 << 16) + 34 & 0xFFFC) >> 2 | ((var30 & 0xFFFF) >> 0 | var30 << 16) + 34 << 14) << 6));
                    ++var10000;
                    var5 = 456172516;
                    continue block16;
                }
                case 55671119: {
                    var9 = var10001;
                    if (var10000 >= 4) {
                        var5 = -2026589871;
                        break block16;
                    }
                    int var25 = (var10001.charAt(var10000) ^ 0x1A) + 74 ^ 0x53;
                    int var48 = (var25 & 0xFFFC) >> 2;
                    int var26 = (var25 & 0xFFFC) >> 2 | var25 << 14;
                    int var49 = (((var25 & 0xFFFC) >> 2 | var25 << 14) & 0xFFE0) >> 5;
                    char var27 = (char)(((var48 | var25 << 14) & 0xFFE0) >> 5 | ((var25 & 0xFFFC) >> 2 | var25 << 14) << 11);
                    var10001.setCharAt(var10000, (char)(var49 | var26 << 11));
                    ++var10000;
                    var5 = 1106747786;
                    continue block16;
                }
                case 477713671: {
                    var9 = var10001;
                    if (var10000 >= 4) {
                        var5 = 1100892136;
                        break block16;
                    }
                    int var20 = var10001.charAt(var10000) - 103;
                    int var46 = (var20 & 0) >> 16;
                    int var21 = ((var20 & 0) >> 16 | var20 << 0) - 112 + 9;
                    int var47 = (((var20 & 0) >> 16 | var20 << 0) - 112 + 9 & 0xE000) >> 13;
                    char var22 = (char)(((var46 | var20 << 0) - 112 + 9 & 0xE000) >> 13 | ((var20 & 0) >> 16 | var20 << 0) - 112 + 9 << 3);
                    var10001.setCharAt(var10000, (char)(var47 | var21 << 3));
                    ++var10000;
                    var5 = 1190114626;
                    continue block16;
                }
                default: {
                    var9 = var10001;
                    if (var10000 >= 4) {
                        var5 = -95940697;
                        break block16;
                    }
                    char var14 = var10001.charAt(var10000);
                    char var17 = (char)((((((var14 & 0xC000) >> 14 | var14 << 2) - 166 + 30 & 0xFFC0) >> 6 | ((var14 & 0xC000) >> 14 | var14 << 2) - 166 + 30 << 10) & 0) >> 16 | ((((var14 & 0xC000) >> 14 | var14 << 2) - 166 + 30 & 0xFFC0) >> 6 | ((var14 & 0xC000) >> 14 | var14 << 2) - 166 + 30 << 10) << 0);
                    var10001.setCharAt(var10000, (char)((((((var14 & 0xC000) >> 14 | var14 << 2) - 166 + 30 & 0xFFC0) >> 6 | ((var14 & 0xC000) >> 14 | var14 << 2) - 166 + 30 << 10) & 0) >> 16 | ((((var14 & 0xC000) >> 14 | var14 << 2) - 166 + 30 & 0xFFC0) >> 6 | ((var14 & 0xC000) >> 14 | var14 << 2) - 166 + 30 << 10) << 0));
                    ++var10000;
                    var5 = -1722433230;
                    continue block16;
                }
            }
            break;
        }
        switch (var5 - 394756981 - 1134597283 + 685809650 - 1044805029 - 730314151 - 961752781) {
            case -1312039150: {
                return String.format(var9.toString(), var1);
            }
            case 618610024: {
                return String.format(var9.toString(), var1);
            }
            default: {
                return String.format(var9.toString(), var1);
            }
            case 1815442857: 
        }
        return String.format(var9.toString(), var1);
    }

    @Override
    public void yr(class_11909 var1, boolean var2) {
        int var3 = 426993231;
        if (var1.method_74245() == 0) {
            if (this.gxu(var1.comp_4798(), var1.comp_4799())) {
                if (this.ykz(var1.comp_4798(), var1.comp_4799())) {
                    this.cyt = true;
                    this.oar(var1.comp_4798());
                    var3 = 45844292;
                } else {
                    var3 = -362679431;
                }
            } else {
                var3 = 45844292;
            }
        } else {
            var3 = 45844292;
        }
        block7: while (true) {
            switch (((var3 + 469119968 ^ 0x374F4A76) + 1227915384 - 1768728694 ^ 0x4EDFF745) + 1368824174) {
                case -1733044353: {
                    super.yr(var1, var2);
                    return;
                }
                default: {
                    if (this.noq(var1.comp_4798(), var1.comp_4799())) {
                        this.kpg = true;
                        this.go(var1.comp_4798());
                        var3 = 45844292;
                        continue block7;
                    }
                    var3 = -1008601722;
                    continue block7;
                }
                case -669293115: {
                    if (var1.comp_4798() < (double)this.xpx() + this.vgb) {
                        this.cyt = true;
                        this.oar(var1.comp_4798());
                        var3 = 45844292;
                        continue block7;
                    }
                    var3 = -2100954072;
                    continue block7;
                }
                case -358839547: {
                    if (var1.comp_4798() - ((double)this.xpx() + this.vgb) < (double)this.xpx() + this.hmy - var1.comp_4798()) {
                        this.cyt = true;
                        this.oar(var1.comp_4798());
                        var3 = 45844292;
                        continue block7;
                    }
                    var3 = 1834758305;
                    continue block7;
                }
                case 419381043: {
                    if (var1.comp_4798() > (double)this.xpx() + this.hmy) {
                        this.kpg = true;
                        this.go(var1.comp_4798());
                        var3 = 45844292;
                        continue block7;
                    }
                    var3 = -1285345082;
                    continue block7;
                }
                case 617974570: 
            }
            this.kpg = true;
            this.go(var1.comp_4798());
            var3 = 45844292;
        }
    }

    @Override
    public void yz(class_11908 var1) {
        if (this.zhk && var1.method_74228() == 259) {
            this.shs.hf(this.shs.yy());
            this.shs.mq(this.shs.vc());
        }
        super.yz(var1);
    }

    public boolean ykz(double var1, double var3) {
        return this.gxu(var1, var3) && var1 > (double)this.xpx() + this.vgb - 8.0 && var1 < (double)this.xpx() + this.vgb + 8.0;
    }

    public boolean noq(double var1, double var3) {
        return this.gxu(var1, var3) && var1 > (double)this.xpx() + this.hmy - 8.0 && var1 < (double)this.xpx() + this.hmy + 8.0;
    }

    @Override
    public void blk(class_11909 var1) {
        if (var1.method_74245() == 0) {
            this.cyt = false;
            this.kpg = false;
        }
        super.blk(var1);
    }

    @Override
    public void oh(class_11909 var1, double var2, double var4) {
        int var6 = -1519611551;
        if (this.cyt) {
            this.oar(var1.comp_4798());
        }
        var6 = -1193310222;
        while (true) {
            switch (((var6 + 1119918294 ^ 0x292725DF) - 320464197 - 1168615795 ^ 0x3D49D844) - 1412477256) {
                default: {
                    super.oh(var1, var2, var4);
                    return;
                }
                case -262406957: 
            }
            if (this.kpg) {
                this.go(var1.comp_4798());
            }
            var6 = 1786111602;
        }
    }

    @Override
    public void zxs() {
        this.ask = null;
        super.zxs();
    }

    public void oar(double var1) {
        double var3 = var1 - (double)(this.xpx() + 5);
        double var5 = class_3532.method_15350((double)(var3 / (double)(this.jh() - 10)), (double)0.0, (double)1.0);
        double var7 = MathUtil.mte(var5 * (this.shs.la() - this.shs.xk()) + this.shs.xk(), this.shs.th());
        this.shs.mq(Math.min(var7, this.shs.gq()));
    }

    public void go(double var1) {
        double var3 = var1 - (double)(this.xpx() + 5);
        double var5 = class_3532.method_15350((double)(var3 / (double)(this.jh() - 10)), (double)0.0, (double)1.0);
        double var7 = MathUtil.mte(var5 * (this.shs.la() - this.shs.xk()) + this.shs.xk(), this.shs.th());
        this.shs.hf(Math.max(var7, this.shs.ow()));
    }

    @Override
    public void gau() {
        int var3 = 49580364;
        super.gau();
        KryptonColor var1 = ColorUtil.ruo(255, this.luu.ikj.indexOf(this) + 1);
        if (this.ask == null) {
            this.ask = new KryptonColor(var1.jtr(), var1.kj(), var1.lgv(), 0);
            var3 = -125181866;
        } else {
            var3 = 1829258345;
        }
        block3: while (true) {
            switch ((var3 + 247375087 + 2143237611 ^ 0x582A50F ^ 0x41D82914) - 292653093 ^ 0x62CFB44C) {
                default: {
                    this.ask = new KryptonColor(var1.jtr(), var1.kj(), var1.lgv(), this.ask.ly());
                    var3 = -125181866;
                    continue block3;
                }
                case -752608438: 
            }
            break;
        }
        int var2 = 255;
        if (this.ask.ly() != var2) {
            this.ask = ColorUtil.wzv(0.05f, var2, this.ask);
        }
    }
}

