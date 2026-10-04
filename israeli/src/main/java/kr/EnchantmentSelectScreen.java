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

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import kr.ColorUtil;
import kr.ItemRegistry;
import kr.KryptonClient;
import kr.KryptonColor;
import kr.KryptonScreen;
import kr.MultiSelectSetting;
import kr.MultiSelectWidget;
import kr.RenderContext;
import kr.SelectOption;
import kr.TextField;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_437;

public class EnchantmentSelectScreen
extends KryptonScreen {
    protected MultiSelectWidget otv;
    public MultiSelectSetting zcpg;
    public int wwa;
    public int zhe;
    public int jna;
    public int oiw;
    public int pif;
    public TextField af;
    public List<SelectOption> kda;
    public int yyo;

    public EnchantmentSelectScreen(MultiSelectWidget var1, MultiSelectSetting var2) {
        super("Select Enchantments");
        this.otv = var1;
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Select Enchantments");
        this.wwa = 3;
        this.zhe = 10;
        this.jna = 190;
        this.oiw = 30;
        this.pif = 10;
        this.af = new TextField();
        this.yyo = 0;
        this.zcpg = var2;
        this.kda = new ArrayList<SelectOption>(ItemRegistry.ifg);
        TextField var10000 = this.af;
        var10001 = false;
        var10002 = new StringBuilder("Search...");
        var10000.klq("Search...");
        this.af.jvn(this::pxv);
    }

    @Override
    public int rvj() {
        return 650;
    }

    @Override
    public int hc() {
        return 550;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void pn(RenderContext var1, int var2, int var3, int var4, int var5, int var6, int var7, float var8) {
        var34 = -548838083;
        var9 = var2 + 20;
        var10 = var3 + 19;
        var11 = var4 - 40;
        var12 = 30;
        this.af.nv(var1, var9, var10, var11, var12);
        var13 = var2 + 20;
        var14 = var10 + var12 + 15;
        var15 = var4 - 40;
        var16 = var5 - (var14 - var3) - 60;
        var1.ncd(new KryptonColor(25, 25, 30, 255), var13, var14, var13 + var15, var14 + var16, 5.0, 5.0, 5.0, 5.0);
        var17 = (int)Math.ceil((double)this.kda.size() / 3.0);
        var18 = Math.max(0, var17 - 10);
        this.yyo = Math.min(this.yyo, var18);
        if (var17 > 10) {
            var19 = 6;
            var20 = var13 + var15 - var19 - 5;
            var21 = var14 + 5;
            var22 = var16 - 10;
            var1.ncd(new KryptonColor(20, 20, 25, 150), var20, var21, var20 + var19, var21 + var22, 3.0, 3.0, 3.0, 3.0);
            var23 = (float)this.yyo / (float)var18;
            var24 = Math.max(40.0f, (float)var22 * (10.0f / (float)var17));
            var25 = var21 + (int)(((float)var22 - var24) * var23);
            var1.ncd(this.zep(), var20, var25, var20 + var19, (float)var25 + var24, 3.0, 3.0, 3.0, 3.0);
        }
        var35 = Math.min(this.kda.size(), 30);
        var36 = this.yyo * 3;
        var37 = Math.min(var36 + var35, this.kda.size());
        var38 = var36;
        block16: while (true) {
            var34 = 698825369;
            while (true) {
                switch ((var34 + 2108924356 ^ 1656384291) - 1133714332 + 2065018246 + 440232097 ^ 245246419) {
                    default: {
                        if (this.kda.isEmpty()) {
                            var39 = new KryptonColor(150, 150, 150, 200);
                            var10001 = false;
                            var10002 = new StringBuilder("No enchantments found");
                            var42 = var1.yuj("No enchantments found");
                            var10001 = false;
                            var10002 = new StringBuilder("No enchantments found");
                            var1.gh("No enchantments found", (double)(var13 + var15 / 2) - var42 / 2.0, var14 + var16 / 2 - 10, var39);
                        }
                        var38 = var3 + var5 - 45;
                        var43 = 80;
                        var45 = 30;
                        var47 = var2 + var4 - var43 - 20;
                        var48 = var47 - var43 - 10;
                        var49 = var48 - var43 - 10;
                        var50 = var49 - var43 - 10;
                        var10000 = this;
                        var58 = var1;
                        var62 = 0;
                        var71 = new StringBuilder("\u60f2\u20f4\uc0f6\ua0f4");
                        block18: while (true) {
                            var34 = 1855017782;
                            while (true) {
                                switch (((var34 ^ 234463729 ^ 2111369083 ^ 1666563559) + 297785541 ^ 1522806504) - 472377466) {
                                    case -2082928114: {
                                        var63 = var71;
                                        if (var62 >= 5) ** GOTO lbl69
                                        var95 = var71.charAt(var62) + 129;
                                        var117 = (var95 & 65532) >> 2;
                                        var96 = (((var95 & 65532) >> 2 | var95 << 14) ^ 231) - 131;
                                        var118 = ((((var95 & 65532) >> 2 | var95 << 14) ^ 231) - 131 & 32768) >> 15;
                                        var97 = (char)((((var117 | var95 << 14) ^ 231) - 131 & 32768) >> 15 | (((var95 & 65532) >> 2 | var95 << 14) ^ 231) - 131 << 1);
                                        var71.setCharAt(var62, (char)(var118 | var96 << 1));
                                        ++var62;
                                        ** GOTO lbl130
lbl69:
                                        // 1 sources

                                        var34 = 532723841;
                                        break;
                                    }
                                    case -1187418290: {
                                        var63 = var71;
                                        if (var62 < 4) {
                                            var89 = var71.charAt(var62);
                                            var92 = (char)(((((((var89 & 65532) >> 2 | var89 << 14) ^ 234) - 212 & 65520) >> 4 | (((var89 & 65532) >> 2 | var89 << 14) ^ 234) - 212 << 12) & 65408) >> 7 | (((((var89 & 65532) >> 2 | var89 << 14) ^ 234) - 212 & 65520) >> 4 | (((var89 & 65532) >> 2 | var89 << 14) ^ 234) - 212 << 12) << 9);
                                            var71.setCharAt(var62, (char)(((((((var89 & 65532) >> 2 | var89 << 14) ^ 234) - 212 & 65520) >> 4 | (((var89 & 65532) >> 2 | var89 << 14) ^ 234) - 212 << 12) & 65408) >> 7 | (((((var89 & 65532) >> 2 | var89 << 14) ^ 234) - 212 & 65520) >> 4 | (((var89 & 65532) >> 2 | var89 << 14) ^ 234) - 212 << 12) << 9));
                                            ++var62;
                                            continue block18;
                                        }
                                        var34 = -1886814596;
                                        break;
                                    }
                                    case 129314132: {
                                        var63 = var71;
                                        if (var62 >= 6) ** GOTO lbl89
                                        var83 = var71.charAt(var62) - 111;
                                        var86 = (char)(((((((var83 & 65520) >> 4 | var83 << 12) & 32768) >> 15 | ((var83 & 65520) >> 4 | var83 << 12) << 1) & 65520) >> 4 | ((((var83 & 65520) >> 4 | var83 << 12) & 32768) >> 15 | ((var83 & 65520) >> 4 | var83 << 12) << 1) << 12) - 85);
                                        var71.setCharAt(var62, (char)(((((((var83 & 65520) >> 4 | var83 << 12) & 32768) >> 15 | ((var83 & 65520) >> 4 | var83 << 12) << 1) & 65520) >> 4 | ((((var83 & 65520) >> 4 | var83 << 12) & 32768) >> 15 | ((var83 & 65520) >> 4 | var83 << 12) << 1) << 12) - 85));
                                        ++var62;
                                        ** GOTO lbl132
lbl89:
                                        // 1 sources

                                        var34 = -338837107;
                                        break;
                                    }
                                    default: {
                                        var63 = var71;
                                        if (var62 >= 5) ** GOTO lbl102
                                        var78 = var71.charAt(var62);
                                        var10006 = (var78 & 65504) >> 5;
                                        var79 = (((var78 & 65504) >> 5 | var78 << 11) + 174 ^ 140) - 92;
                                        var110 = ((((var78 & 65504) >> 5 | var78 << 11) + 174 ^ 140) - 92 & 64512) >> 10;
                                        var78 = (char)((((var10006 | var78 << 11) + 174 ^ 140) - 92 & 64512) >> 10 | (((var78 & 65504) >> 5 | var78 << 11) + 174 ^ 140) - 92 << 6);
                                        var71.setCharAt(var62, (char)(var110 | var79 << 6));
                                        ++var62;
                                        ** GOTO lbl128
lbl102:
                                        // 1 sources

                                        var34 = -1512057400;
                                    }
                                }
                                switch (((var34 + 1861663425 ^ 13328587) - 1398821540 - 652636025 ^ 1384930673) + 1372228454) {
                                    default: {
                                        var10000.soa(var58, var63.toString(), new KryptonColor(70, 40, 40, 255), var49, var38, var43, var45);
                                        var10000 = this;
                                        var58 = var1;
                                        var62 = 0;
                                        var71 = new StringBuilder("\u8461\u0476\u8472\u8470\u0479");
                                        break;
                                    }
                                    case -552693121: {
                                        var10000.soa(var58, var63.toString(), KryptonScreen.wce, var48, var38, var43, var45);
                                        var10000 = this;
                                        var58 = var1;
                                        var62 = 0;
                                        var71 = new StringBuilder("\u00ab\u00c9\u00ed\u00c9\u00e7");
                                        ** GOTO lbl130
                                    }
                                    case 489029306: {
                                        var10000.soa(var58, var63.toString(), new KryptonColor(40, 40, 70, 255), var50, var38, var43, var45);
                                        return;
                                    }
                                    case 676550158: {
                                        var10000.soa(var58, var63.toString(), this.zep(), var47, var38, var43, var45);
                                        var10000 = this;
                                        var58 = var1;
                                        var62 = 0;
                                        var71 = new StringBuilder("\u4c6f\u5b6f\u61ef\u5c6f\u5d6f\u60ef");
                                        ** GOTO lbl132
                                    }
                                }
lbl128:
                                // 2 sources

                                var34 = 186649538;
                                continue;
lbl130:
                                // 2 sources

                                var34 = -93196042;
                                continue;
lbl132:
                                // 2 sources

                                var34 = 1949143308;
                            }
                            break;
                        }
                    }
                    case 423533530: 
                }
                if (var38 < var37) {
                    var41 = (var38 - var36) / 3;
                    var44 = (var38 - var36) % 3;
                    var46 = var13 + 5 + var44 * 200;
                    var26 = var14 + 5 + var41 * 40;
                    var27 = this.kda.get(var38);
                    var28 = this.zcpg.yi(var27);
                    var29 = var28 != false ? ColorUtil.ruo(100, 1) : new KryptonColor(35, 35, 40, 255);
                    var1.ncd(var29, var46, var26, var46 + 190, var26 + 30, 4.0, 4.0, 4.0, 4.0);
                    var30 = var27.ojq();
                    var31 = new KryptonColor(245, 245, 245, 255);
                    var32 = var1.yuj(var30);
                    var1.gh(var30, (double)(var46 + 95) - var32 / 2.0, var26 + 8, var31);
                    if (var28) {
                        var1.ncd(new KryptonColor(100, 255, 100, 80), var46 + 2, var26 + 2, var46 + 190 - 2, var26 + 30 - 2, 4.0, 4.0, 4.0, 4.0);
                    }
                    var34 = 302221092;
                    block20: while (true) {
                        switch (((var34 - 423425492 ^ 1321977058) + 1190019184 ^ 573062902) - 1893462243 ^ 1830432370) {
                            default: {
                                if (var6 >= var46 && var6 <= var46 + 190 && var7 >= var26 && var7 <= var26 + 30) {
                                    var1.fzq(ColorUtil.ruo(200, 1), var46, var26, var46 + 190, var26 + 30, 4.0, 4.0, 4.0, 4.0, 1.0);
                                }
                                var34 = 1098820784;
                                continue block20;
                            }
                            case 1936635143: 
                        }
                        break;
                    }
                    ++var38;
                    continue block16;
                }
                var34 = -721909209;
            }
            break;
        }
    }

    public boolean method_25402(class_11909 var1, boolean var2) {
        int var30 = 724088354;
        int var3 = this.rpx(var1.comp_4798());
        int var4 = this.rpx(var1.comp_4799());
        int var5 = this.rvj();
        int var6 = this.hc();
        int var7 = this.yfv();
        int var8 = this.hiqd + var7 + 1;
        int var9 = var6 - var7 - 1;
        int var10 = var8 + var9 - 45;
        int var11 = 80;
        int var12 = 30;
        int var13 = this.jld + var5 - var11 - 20;
        int var14 = var13 - var11 - 10;
        int var15 = var14 - var11 - 10;
        int var16 = var15 - var11 - 10;
        if (this.dgj(var3, var4, var13, var10, var11, var12)) {
            this.otv.lr.method_1507((class_437)KryptonClient.euq.eag);
            return true;
        }
        var30 = -1768579834;
        block5: while (true) {
            switch ((var30 ^ 0x2BA58B36) - 671228958 + 1950856246 + 1486648177 - 598573542 - 895392729) {
                case 151387130: {
                    if (this.dgj(var3, var4, var14, var10, var11, var12)) {
                        this.otv.lr.method_1507((class_437)KryptonClient.euq.eag);
                        return true;
                    }
                    var30 = 666616043;
                    continue block5;
                }
                case 1232881517: {
                    if (this.dgj(var3, var4, var16, var10, var11, var12)) {
                        this.zcpg.he().clear();
                        return true;
                    }
                    var30 = 13441704;
                    continue block5;
                }
                default: {
                    if (this.dgj(var3, var4, var15, var10, var11, var12)) {
                        this.zcpg.l();
                        return true;
                    }
                    var30 = -704386411;
                    continue block5;
                }
                case 2000582504: 
            }
            break;
        }
        int var17 = this.jld + 20;
        int var18 = var8 + 19;
        int var19 = var18 + 30 + 15;
        int var20 = var5 - 40;
        int var21 = var9 - (var19 - var8) - 60;
        if (this.dgj(var3, var4, var17, var19, var20, var21)) {
            int var27;
            int var22 = this.yyo * 3;
            int var23 = var3 - var17 - 5;
            int var24 = var4 - var19 - 5;
            int var25 = var23 / 200;
            int var26 = var24 / 40;
            if (var25 >= 0 && var25 < 3 && (var27 = var22 + var26 * 3 + var25) >= 0 && var27 < this.kda.size()) {
                int var28 = var25 * 200;
                int var29 = var26 * 40;
                if (var23 >= var28 && var23 <= var28 + 190 && var24 >= var29 && var24 <= var29 + 30) {
                    this.zcpg.ap(this.kda.get(var27));
                    return true;
                }
            }
        }
        return super.method_25402(var1, var2);
    }

    public boolean method_25401(double var1, double var3, double var5, double var7) {
        int var13;
        int var18;
        int var17;
        int var21 = -1327717200;
        var1 = this.rpx(var1);
        var3 = this.rpx(var3);
        int var9 = this.rvj();
        int var10 = this.hc();
        int var15 = this.jld + 20;
        int var11 = this.yfv();
        int var12 = this.hiqd + var11 + 1;
        int var14 = var12 + 19;
        int var16 = var14 + 30 + 15;
        if (!this.dgj(var1, var3, var15, var16, var17 = var9 - 40, var18 = (var13 = var10 - var11 - 1) - (var16 - var12) - 60)) {
            return super.method_25401(var1, var3, var5, var7);
        }
        int var19 = (int)Math.ceil((double)this.kda.size() / 3.0);
        int var20 = Math.max(0, var19 - 10);
        if (var7 > 0.0) {
            this.yyo = Math.max(0, this.yyo - 1);
            var21 = 96993875;
        } else {
            var21 = 1218447145;
        }
        while (true) {
            switch ((var21 - 354107973 ^ 0x60124183 ^ 0x212789C ^ 0x464BC68) + 1364452412 ^ 0x5AC6E776) {
                default: {
                    return true;
                }
                case -34422087: 
            }
            if (var7 < 0.0) {
                this.yyo = Math.min(var20, this.yyo + 1);
            }
            var21 = 96993875;
        }
    }

    public boolean method_25404(class_11908 var1) {
        int var2 = 437610678;
        if (var1.method_74228() == 256) {
            this.otv.lr.method_1507((class_437)KryptonClient.euq.eag);
            return true;
        }
        var2 = -704819262;
        block4: while (true) {
            switch ((var2 + 1390026262 + 805053284 ^ 0x33520E18 ^ 0x1AE0BFB5) - 500076755 ^ 0x504B8A99) {
                case 64554279: {
                    if (this.af.dg(var1)) {
                        return true;
                    }
                    var2 = 600525319;
                    continue block4;
                }
                default: {
                    if (var1.method_74228() == 257) {
                        this.otv.lr.method_1507((class_437)KryptonClient.euq.eag);
                        return true;
                    }
                    var2 = 1016546818;
                    continue block4;
                }
                case 693841767: 
            }
            break;
        }
        return super.method_25404(var1);
    }

    public boolean method_25400(class_11905 var1) {
        return this.af.wto(var1);
    }

    public void pxv() {
        if (this.af.tl().isEmpty()) {
            this.kda = new ArrayList<SelectOption>(ItemRegistry.ifg);
        } else {
            String var1 = this.af.tl().toLowerCase();
            this.kda = ItemRegistry.ifg.stream().filter(var1x -> var1x.ojq().toLowerCase().contains(var1)).collect(Collectors.toList());
        }
        this.yyo = 0;
    }
}

