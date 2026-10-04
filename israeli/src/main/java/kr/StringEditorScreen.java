/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11905
 *  net.minecraft.class_11908
 *  net.minecraft.class_11909
 *  net.minecraft.class_437
 */
package kr;

import kr.KryptonClient;
import kr.KryptonColor;
import kr.KryptonScreen;
import kr.MathUtil;
import kr.RenderContext;
import kr.StringSetting;
import kr.StringWidget;
import kr.TextField;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_437;

public class StringEditorScreen
extends KryptonScreen {
    protected StringWidget px;
    public StringSetting mza;
    public TextField st;

    public StringEditorScreen(StringWidget var1, StringSetting var2) {
        super(var2.getName());
        this.px = var1;
        this.mza = var2;
        this.st = new TextField(var2.kk(), 200);
    }

    @Override
    public int rvj() {
        double var1 = RenderContext.wca.yuj(this.st.tl());
        return (int)MathUtil.vwr(var1 + 80.0, 600.0, this.px.lr.method_22683().method_4489() - 100);
    }

    @Override
    public int hc() {
        return 120;
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public void pn(RenderContext var1, int var2, int var3, int var4, int var5, int var6, int var7, float var8) {
        int var18 = -412312123;
        int var9 = var2 + 20;
        int var10 = var3 + 19;
        int var11 = var4 - 40;
        int var12 = 30;
        this.st.nv(var1, var9, var10, var11, var12);
        int var13 = this.hiqd + this.hc() - 30;
        int var14 = 80;
        int var15 = 25;
        int var16 = this.jld + this.rvj() - var14 - 20;
        int var17 = var16 - var14 - 10;
        StringEditorScreen var10000 = this;
        RenderContext var10001 = var1;
        int var10002 = 0;
        StringBuilder var10003 = new StringBuilder("\u03fe\u27fe\u79fe\u5ffe");
        block6: while (true) {
            var18 = 1625091394;
            while (true) {
                block11: {
                    StringBuilder var23;
                    switch ((var18 + 1238117388 ^ 0x7C02B5DF) - 1870980174 - 1742846691 - 1391182992 - 1582831329) {
                        case -1237488652: {
                            var23 = var10003;
                            if (var10002 < 6) {
                                int var41 = var10003.charAt(var10002) + 112 - 241;
                                int var50 = (var41 & 0xFFFC) >> 2;
                                int var42 = ((var41 & 0xFFFC) >> 2 | var41 << 14) - 58;
                                int var51 = (((var41 & 0xFFFC) >> 2 | var41 << 14) - 58 & 0x8000) >> 15;
                                char var43 = (char)(((var50 | var41 << 14) - 58 & 0x8000) >> 15 | ((var41 & 0xFFFC) >> 2 | var41 << 14) - 58 << 1);
                                var10003.setCharAt(var10002, (char)(var51 | var42 << 1));
                                ++var10002;
                                break block11;
                            } else {
                                var18 = 1541650556;
                                break;
                            }
                        }
                        default: {
                            var23 = var10003;
                            if (var10002 < 4) {
                                char var34 = var10003.charAt(var10002);
                                char var35 = (char)((((var34 & 0xFE00) >> 9 | var34 << 7) ^ 0x30 ^ 0x7E) + 166 + 94);
                                var10003.setCharAt(var10002, (char)((((var34 & 0xFE00) >> 9 | var34 << 7) ^ 0x30 ^ 0x7E) + 166 + 94));
                                ++var10002;
                                continue block6;
                            }
                            var18 = -876794049;
                        }
                    }
                    switch (((var18 ^ 0x3242653B ^ 0x51AA2BB3) - 1523970057 + 833952520 ^ 0x59B28264) + 518883762) {
                        case 1165203588: {
                            var10000.soa(var10001, var23.toString(), this.zep(), var16, var13, var14, var15);
                            var10000 = this;
                            var10001 = var1;
                            var10002 = 0;
                            var10003 = new StringBuilder("\u01ef\u022b\u0245\u022f\u0233\u0241");
                            break;
                        }
                        default: {
                            var10000.soa(var10001, var23.toString(), KryptonScreen.wce, var17, var13, var14, var15);
                            boolean var21 = false;
                            StringBuilder var24 = new StringBuilder("Press Escape to save and close");
                            var1.gh("Press Escape to save and close", this.jld + 20, this.hiqd + this.hc() - 20, new KryptonColor(150, 150, 150, 200));
                            return;
                        }
                    }
                }
                var18 = -115792067;
            }
            break;
        }
    }

    public void method_16014(double var1, double var3) {
        super.method_16014(var1, var3);
        this.st.rsit();
    }

    public boolean method_25402(class_11909 var1, boolean var2) {
        int var12 = 1146164623;
        int var3 = this.rpx(var1.comp_4798());
        int var4 = this.rpx(var1.comp_4799());
        int var5 = this.rvj();
        int var6 = this.hc();
        int var7 = this.hiqd + var6 - 30;
        int var8 = 80;
        int var9 = 25;
        int var10 = this.jld + var5 - var8 - 20;
        int var11 = var10 - var8 - 10;
        if (this.dgj(var3, var4, var10, var7, var8, var9)) {
            this.mza.zd(this.st.tl().trim());
            this.px.lr.method_1507((class_437)KryptonClient.euq.eag);
            return true;
        }
        var12 = -986142165;
        block3: while (true) {
            switch ((var12 - 1447950562 - 1625547281 ^ 0x3E1298D5) + 1577658470 - 730921497 ^ 0x3782BC64) {
                case 1426995806: {
                    if (this.dgj(var3, var4, var11, var7, var8, var9)) {
                        this.px.lr.method_1507((class_437)KryptonClient.euq.eag);
                        return true;
                    }
                    var12 = -697602106;
                    continue block3;
                }
            }
            break;
        }
        return super.method_25402(var1, var2);
    }

    public boolean method_25404(class_11908 var1) {
        int var2 = -688720124;
        var2 = var1.method_74228() != 256 && var1.method_74228() != 257 ? 333624918 : 1327648035;
        switch (((var2 ^ 0x59ABEF61) + 1970596649 ^ 0x80385D3) - 141415604 + 5487691 + 95810374) {
            default: {
                this.mza.zd(this.st.tl().trim());
                this.px.lr.method_1507((class_437)KryptonClient.euq.eag);
                return true;
            }
            case -1252418416: 
        }
        return this.st.dg(var1);
    }

    public boolean method_25400(class_11905 var1) {
        return this.st.wto(var1);
    }
}

