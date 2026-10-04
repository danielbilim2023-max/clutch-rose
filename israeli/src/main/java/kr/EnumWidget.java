/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11908
 *  net.minecraft.class_11909
 */
package kr;

import kr.EnumSetting;
import kr.KryptonColor;
import kr.MathUtil;
import kr.ModuleButton;
import kr.RenderContext;
import kr.Setting;
import kr.SettingWidget;
import net.minecraft.class_11908;
import net.minecraft.class_11909;

public class EnumWidget
extends SettingWidget {
    public EnumSetting ojf;
    public KryptonColor gm = new KryptonColor(40, 40, 45);
    public float km = 4.0f;
    public float zmv = 2.0f;
    public float qze = 0.15f;
    public float fx = 0.0f;
    public float xc = 0.0f;
    public boolean bd = false;

    public EnumWidget(ModuleButton var1, Setting var2, int var3) {
        super(var1, var2, var3);
        this.ojf = (EnumSetting)var2;
    }

    @Override
    public void vk(RenderContext var1, int var2, int var3, float var4) {
        float var19;
        float var17;
        int var24 = -732761938;
        float var5 = var4 * 0.05f;
        if (this.fx > 0.01f) {
            this.fx = (float)MathUtil.wvk(this.fx, 0.0, 0.15f, var5);
            if (this.fx < 0.01f) {
                this.xc = 0.99f;
            }
        }
        var24 = -1822062592;
        block9: while (true) {
            switch ((var24 - 1430512685 - 1066439369 + 1804577837 ^ 0x2E924922) - 1568161989 ^ 0x61F987A7) {
                case -2034027273: {
                    if (this.xc > 0.01f) {
                        this.xc = (float)MathUtil.wvk(this.xc, 0.0, 0.15f, var5);
                    }
                    var24 = 897330689;
                    continue block9;
                }
            }
            break;
        }
        int var6 = this.ojf.fo().indexOf(this.ojf.ew());
        int var7 = this.ojf.fo().size();
        float var8 = (float)this.jh() / (float)var7;
        String var22 = this.ojf.getName();
        String var9 = var22 + ":";
        int var10 = this.qrn() + this.mmf() + this.krs + 9;
        var1.gh(var9, this.xpx() + 5, var10, SettingWidget.ka);
        double var10000 = this.xpx();
        String var23 = this.ojf.getName();
        StringBuilder var10002 = new StringBuilder().append(var23);
        boolean var10003 = false;
        StringBuilder var10004 = new StringBuilder(": ");
        double var11 = var10000 + var1.yuj(var10002.append(": ").toString()) + 8.0;
        var1.gh(this.ojf.ew().name(), var11, var10, this.kvk);
        int var13 = this.qrn() + this.krs + this.mmf() + 25;
        int var14 = this.xpx() + 5;
        int var15 = this.jh() - 10;
        var1.ncd(this.gm, var14, var13, var14 + var15, (float)var13 + 4.0f, 2.0, 2.0, 2.0, 2.0);
        float var16 = var6 - 1;
        if (var16 < 0.0f) {
            var16 = var7 - 1;
        }
        if ((var17 = (float)(var6 + 1)) >= (float)var7) {
            var17 = 0.0f;
        }
        float var18 = var15 / var7;
        if (this.xc > 0.01f) {
            float var20 = (float)var14 + var16 * var18;
            float var21 = (float)var14 + (float)var6 * var18;
            var19 = (float)MathUtil.bfd(var20, var21, 1.0f - this.xc);
        } else {
            var24 = 853159218;
            block10: while (true) {
                switch ((((var24 ^ 0x3B5CCA59) - 1490527859 ^ 0x63044D17) - 1984407604 ^ 0x1004131B) + 1587228105) {
                    default: {
                        if (this.fx > 0.01f) {
                            float var25 = (float)var14 + (float)var6 * var18;
                            float var26 = (float)var14 + var17 * var18;
                            var19 = (float)MathUtil.bfd(var25, var26, this.fx);
                            break block10;
                        }
                        var24 = 1520081817;
                        continue block10;
                    }
                    case 1145199366: {
                        var19 = (float)var14 + (float)var6 * var18;
                        break block10;
                    }
                }
                break;
            }
        }
        var24 = -1197683488;
        block11: while (true) {
            switch ((var24 - 1452839695 ^ 0x4B05705B ^ 0x51E5330E ^ 0x564FE0EE ^ 0x7AFF96FD) - 1488713584) {
                default: {
                    var1.ncd(this.kvk, var19, var13, var19 + var18, (float)var13 + 4.0f, 2.0, 2.0, 2.0, 2.0);
                    if (this.bd) {
                        this.bd = false;
                        this.xc = 0.0f;
                        this.fx = 0.01f;
                    }
                    var24 = -526025148;
                    continue block11;
                }
                case 1671489283: 
            }
            break;
        }
    }

    @Override
    public void yz(class_11908 var1) {
        int var2 = -725819691;
        if (this.zhk) {
            if (this.luu.zo) {
                if (var1.method_74228() == 259) {
                    this.ojf.gpf(this.ojf.bse());
                    var2 = 940100461;
                } else {
                    var2 = -666250021;
                }
            } else {
                var2 = 940100461;
            }
        } else {
            var2 = 940100461;
        }
        block4: while (true) {
            switch ((var2 + 1664307542 - 1177974326 ^ 0x75FD823) - 323107848 + 630537433 - 788386106) {
                case -714168465: {
                    if (var1.method_74228() == 262) {
                        this.pe();
                        var2 = 940100461;
                        continue block4;
                    }
                    var2 = -270130310;
                    continue block4;
                }
                case -284010928: {
                    if (var1.method_74228() == 263) {
                        this.ntb();
                    }
                    var2 = 940100461;
                    continue block4;
                }
            }
            break;
        }
        super.yz(var1);
    }

    public void pe() {
        this.ojf.fui();
        this.bd = true;
    }

    public void ntb() {
        this.ojf.uti();
        this.bd = true;
    }

    @Override
    public void yr(class_11909 var1, boolean var2) {
        int var3 = -954054402;
        if (this.gxu(var1.comp_4798(), var1.comp_4799())) {
            if (var1.method_74245() == 0) {
                this.pe();
                var3 = -613927610;
            } else {
                var3 = 2137358412;
            }
        } else {
            var3 = -613927610;
        }
        block4: while (true) {
            switch ((var3 + 877810858 ^ 0x227F2ECB) - 292338783 - 1889828523 + 1902503375 + 1918656212) {
                case -1888046892: {
                    super.yr(var1, var2);
                    return;
                }
                default: {
                    if (var1.method_74245() == 1) {
                        this.ntb();
                        var3 = -613927610;
                        continue block4;
                    }
                    var3 = 1465345792;
                    continue block4;
                }
                case 193437434: 
            }
            if (var1.method_74245() == 2) {
                this.ojf.gpf(this.ojf.bse());
            }
            var3 = -613927610;
        }
    }

    @Override
    public void zxs() {
        this.fx = 0.0f;
        this.xc = 0.0f;
        super.zxs();
    }
}

