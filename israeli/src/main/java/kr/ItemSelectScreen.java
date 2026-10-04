/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11905
 *  net.minecraft.class_11908
 *  net.minecraft.class_11909
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_1935
 *  net.minecraft.class_437
 *  net.minecraft.class_7923
 */
package kr;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import kr.ColorUtil;
import kr.ItemSetting;
import kr.KryptonClient;
import kr.KryptonColor;
import kr.KryptonScreen;
import kr.RenderContext;
import kr.TextField;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1935;
import net.minecraft.class_437;
import net.minecraft.class_7923;

public class ItemSelectScreen
extends KryptonScreen {
    public ItemSetting fda;
    public List<class_1792> vkq;
    public int egl;
    public int zhe;
    public int nxa;
    public int dzx;
    public TextField af;
    public List<class_1792> qsk;
    public int yyo;
    public int xzd;

    public ItemSelectScreen(ItemSetting var1) {
        super("Select Item: " + var1.getName());
        int var4 = -1370933939;
        String var3 = var1.getName();
        StringBuilder var10001 = new StringBuilder();
        boolean var10002 = false;
        StringBuilder var10003 = new StringBuilder("Select Item: ");
        this.egl = 11;
        this.zhe = 6;
        this.nxa = 40;
        this.dzx = 8;
        this.af = new TextField();
        this.yyo = 0;
        this.xzd = -1;
        this.fda = var1;
        this.vkq = new ArrayList<class_1792>();
        class_7923.field_41178.forEach(var1x -> {
            if (var1x != class_1802.field_8162) {
                this.vkq.add((class_1792)var1x);
            }
        });
        this.qsk = new ArrayList<class_1792>(this.vkq);
        TextField var10000 = this.af;
        boolean var6 = false;
        StringBuilder var9 = new StringBuilder("Search...");
        var10000.klq("Search...");
        this.af.jvn(this::ljp);
        if (var1.lpw() != null && var1.lpw() != class_1802.field_8162) {
            int var2 = 0;
            block3: while (true) {
                var4 = -1383045763;
                while (true) {
                    switch ((var4 + 1772008517 - 850376847 ^ 0x75B2CFB1) - 1541742901 - 90591147 + 357415754) {
                        default: {
                            ++var2;
                            continue block3;
                        }
                        case 1171257580: 
                    }
                    if (var2 >= this.qsk.size()) {
                        return;
                    }
                    if (this.qsk.get(var2) == var1.lpw()) {
                        this.xzd = var2;
                        return;
                    }
                    var4 = 1905554665;
                }
                break;
            }
        }
    }

    @Override
    public int rvj() {
        return 580;
    }

    @Override
    public int hc() {
        return 450;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void pn(RenderContext var1, int var2, int var3, int var4, int var5, int var6, int var7, float var8) {
        var32 = -1239377994;
        var9 = this.rvj();
        var10 = this.hc();
        var11 = this.jld + 20;
        var12 = var3 + 19;
        var13 = var9 - 40;
        var14 = 30;
        this.af.nv(var1, var11, var12, var13, var14);
        var15 = this.jld + 20;
        var16 = var12 + var14 + 15;
        var17 = var9 - 40;
        var18 = var10 - (var16 - this.hiqd) - 60;
        var1.ncd(new KryptonColor(25, 25, 30, 255), var15, var16, var15 + var17, var16 + var18, 5.0, 5.0, 5.0, 5.0);
        var19 = (int)Math.ceil((double)this.qsk.size() / 11.0);
        var20 = 48;
        var21 = Math.max(0, var19 - 6);
        this.yyo = Math.min(this.yyo, var21);
        if (var19 > 6) {
            var22 = 6;
            var23 = var15 + var17 - var22 - 5;
            var24 = var16 + 5;
            var25 = var18 - 10;
            var1.ncd(new KryptonColor(20, 20, 25, 150), var23, var24, var23 + var22, var24 + var25, 3.0, 3.0, 3.0, 3.0);
            var26 = (float)this.yyo / (float)var21;
            var27 = Math.max(40.0f, (float)var25 * (6.0f / (float)var19));
            var28 = var24 + (int)(((float)var25 - var27) * var26);
            var1.ncd(ColorUtil.ruo(255, 1), var23, var28, var23 + var22, (float)var28 + var27, 3.0, 3.0, 3.0, 3.0);
        }
        var33 = Math.min(this.qsk.size(), 66);
        var34 = this.yyo * 11;
        var35 = Math.min(var34 + var33, this.qsk.size());
        var36 = var34;
        block11: while (true) {
            var32 = -1953515381;
            block12: while (true) {
                switch (((var32 ^ 1919996496 ^ 1816214965) + 1332649999 ^ 792054802) + 171484551 - 1400469282) {
                    default: {
                        if (var36 < var35) {
                            var40 = (var36 - var34) / 11;
                            var42 = (var36 - var34) % 11;
                            var44 = var15 + 5 + var42 * var20;
                            var45 = var16 + 5 + var40 * var20;
                            var46 = var36 == this.xzd ? ColorUtil.ruo(100, 1) : new KryptonColor(35, 35, 40, 255);
                            var1.ncd(var46, var44, var45, var44 + 40, var45 + 40, 4.0, 4.0, 4.0, 4.0);
                            var31 = this.qsk.get(var36);
                            var1.wah(new class_1799((class_1935)var31), var44, var45, 40, 2.0f);
                            if (var6 >= var44 && var6 <= var44 + 40 && var7 >= var45 && var7 <= var45 + 40) {
                                var1.fzq(ColorUtil.ruo(200, 1), var44, var45, var44 + 40, var45 + 40, 4.0, 4.0, 4.0, 4.0, 1.0);
                            }
                            ++var36;
                            continue block11;
                        }
                        var32 = 760149133;
                        continue block12;
                    }
                    case 1687659978: 
                }
                break;
            }
            break;
        }
        if (this.qsk.isEmpty()) {
            var10001 = false;
            var10002 = new StringBuilder("No items found");
            var37 = var1.yuj("No items found");
            var10001 = false;
            var10002 = new StringBuilder("No items found");
            var1.gh("No items found", (double)(var15 + var17 / 2) - var37 / 2.0, var16 + var18 / 2 - 10, new KryptonColor(150, 150, 150, 200));
        }
        var36 = this.hiqd + var10 - 45;
        var39 = 80;
        var41 = 30;
        var43 = this.jld + var9 - var39 - 20;
        var29 = var43 - var39 - 10;
        var30 = var29 - var39 - 10;
        var10000 = this;
        var53 = var1;
        var57 = 0;
        var65 = new StringBuilder("\uf117\u611a\u0919\u811a");
        block13: while (true) {
            var32 = 1578984469;
            while (true) {
                block20: {
                    block21: {
                        switch ((var32 - 1966453427 + 1793577983 + 438133946 ^ 1164546233 ^ 750243183) - 324829257) {
                            case -986326149: {
                                var58 = var65;
                                if (var57 >= 6) ** GOTO lbl83
                                var77 = var65.charAt(var57);
                                var78 = (char)(((var77 & 63488) >> 11 | var77 << 5) + 46 - 250 - 208 + 40);
                                var65.setCharAt(var57, (char)(((var77 & 63488) >> 11 | var77 << 5) + 46 - 250 - 208 + 40));
                                ++var57;
                                break block20;
lbl83:
                                // 1 sources

                                var32 = 365433168;
                                break;
                            }
                            case -254396540: {
                                var58 = var65;
                                if (var57 < 4) {
                                    var73 = var65.charAt(var57) + 81 - 120 ^ 241;
                                    var74 = (char)(((var73 & 63488) >> 11 | var73 << 5) + 21);
                                    var65.setCharAt(var57, (char)(((var73 & 63488) >> 11 | var73 << 5) + 21));
                                    ++var57;
                                    continue block13;
                                }
                                var32 = -1875252119;
                                break;
                            }
                            default: {
                                var58 = var65;
                                if (var57 >= 5) ** GOTO lbl101
                                var65.setCharAt(var57, (char)((var65.charAt(var57) + 216 - 9 ^ 144) + 27 ^ 18));
                                ++var57;
                                break block21;
lbl101:
                                // 1 sources

                                var32 = 1975044571;
                            }
                        }
                        switch (((var32 ^ 590791015) + 1707949150 - 1765735996 ^ 1876450419 ^ 2142111425) - 1728537672) {
                            default: {
                                var10000.soa(var53, var58.toString(), KryptonScreen.wce, var29, var36, var39, var41);
                                var10000 = this;
                                var53 = var1;
                                var57 = 0;
                                var65 = new StringBuilder("\uffe6\ufffd\u0007\ufffd\f");
                                break;
                            }
                            case -597510108: {
                                var10000.soa(var53, var58.toString(), new KryptonColor(70, 40, 40, 255), var30, var36, var39, var41);
                                return;
                            }
                            case 1491324218: {
                                var10000.soa(var53, var58.toString(), this.zep(), var43, var36, var39, var41);
                                var10000 = this;
                                var53 = var1;
                                var57 = 0;
                                var65 = new StringBuilder("\ub80d\ua80e\u100f\ub80e\uc80e\u000f");
                                break block20;
                            }
                        }
                    }
                    var32 = 1671620953;
                    continue;
                }
                var32 = -1585676276;
            }
            break;
        }
    }

    public boolean method_25402(class_11909 var1, boolean var2) {
        int var24 = 1071594313;
        int var3 = this.rpx(var1.comp_4798());
        int var4 = this.rpx(var1.comp_4799());
        int var5 = this.rvj();
        int var6 = this.hc();
        int var7 = this.hiqd + var6 - 45;
        int var8 = 80;
        int var9 = 30;
        int var10 = this.jld + var5 - var8 - 20;
        int var11 = var10 - var8 - 10;
        int var12 = var11 - var8 - 10;
        if (this.dgj(var3, var4, var10, var7, var8, var9)) {
            if (this.xzd >= 0 && this.xzd < this.qsk.size()) {
                this.fda.bpr(this.qsk.get(this.xzd));
            }
            var24 = 856087564;
        } else {
            var24 = -1475584972;
        }
        block9: while (true) {
            switch (var24 - 1381873617 + 24634731 + 1216586791 + 1330266204 + 2138468930 ^ 0x3E0EF45) {
                case -1587079878: {
                    if (this.dgj(var3, var4, var12, var7, var8, var9)) {
                        this.fda.bpr(this.fda.rlg());
                        this.xzd = -1;
                        int var25 = 0;
                        while (true) {
                            var24 = 987984210;
                            block11: while (true) {
                                switch ((var24 - 984390397 ^ 0x413F592 ^ 0x69F1ADDC) + 285623168 ^ 0x2243DB3D ^ 0x419B834F) {
                                    default: {
                                        if (var25 < this.qsk.size()) {
                                            if (this.qsk.get(var25) != this.fda.rlg()) {
                                                var24 = -818954405;
                                                continue block11;
                                            }
                                            this.xzd = var25;
                                        }
                                        var24 = 993203907;
                                        continue block11;
                                    }
                                    case 498220922: {
                                        return true;
                                    }
                                    case 1774184418: 
                                }
                                break;
                            }
                            ++var25;
                        }
                    }
                    var24 = 917567390;
                    continue block9;
                }
                case -91910354: {
                    KryptonClient.lr.method_1507((class_437)KryptonClient.euq.eag);
                    return true;
                }
                case -17853256: {
                    int var13 = this.jld + 20;
                    int var14 = this.hiqd + 50 + 30 + 15;
                    int var15 = var5 - 40;
                    int var16 = var6 - (var14 - this.hiqd) - 60;
                    if (this.dgj(var3, var4, var13, var14, var15, var16)) {
                        int var23;
                        int var17 = 48;
                        int var18 = this.yyo * 11;
                        int var19 = var3 - var13 - 5;
                        int var20 = var4 - var14 - 5;
                        int var21 = var19 / var17;
                        int var22 = var20 / var17;
                        if (var21 >= 0 && var21 < 11 && (var23 = var18 + var22 * 11 + var21) >= 0 && var23 < this.qsk.size()) {
                            this.xzd = var23;
                            return true;
                        }
                    }
                    return super.method_25402(var1, var2);
                }
            }
            if (this.dgj(var3, var4, var11, var7, var8, var9)) {
                KryptonClient.lr.method_1507((class_437)KryptonClient.euq.eag);
                return true;
            }
            var24 = -601262560;
        }
    }

    public boolean method_25401(double var1, double var3, double var5, double var7) {
        int var10;
        int var14;
        int var9;
        int var13;
        int var12;
        int var11;
        int var17 = 766684103;
        if (!this.dgj(var1 *= (double)KryptonClient.lr.method_22683().method_4495(), var3 *= (double)KryptonClient.lr.method_22683().method_4495(), var11 = this.jld + 20, var12 = this.hiqd + 50 + 30 + 15, var13 = (var9 = this.rvj()) - 40, var14 = (var10 = this.hc()) - (var12 - this.hiqd) - 60)) {
            return super.method_25401(var1, var3, var5, var7);
        }
        int var15 = (int)Math.ceil((double)this.qsk.size() / 11.0);
        int var16 = Math.max(0, var15 - 6);
        if (var7 > 0.0) {
            this.yyo = Math.max(0, this.yyo - 1);
            var17 = 33582507;
        } else {
            var17 = 1790708905;
        }
        block3: while (true) {
            switch ((var17 ^ 0x17C0C138 ^ 0x354B744B) + 1136438025 - 747731368 + 1562014482 ^ 0x672F4964) {
                default: {
                    if (var7 < 0.0) {
                        this.yyo = Math.min(var16, this.yyo + 1);
                    }
                    var17 = 33582507;
                    continue block3;
                }
                case -201444305: 
            }
            break;
        }
        return true;
    }

    public boolean method_25404(class_11908 var1) {
        int var2 = 805635896;
        if (var1.method_74228() == 256) {
            if (this.xzd >= 0 && this.xzd < this.qsk.size()) {
                this.fda.bpr(this.qsk.get(this.xzd));
            }
            var2 = 1987804210;
        } else {
            var2 = 119670937;
        }
        block14: while (true) {
            switch (var2 - 575371123 - 828139261 - 1785121646 - 1122945575 + 1772168642 ^ 0x57CF6242) {
                case -1999614035: {
                    KryptonClient.lr.method_1507((class_437)KryptonClient.euq.eag);
                    return true;
                }
                case -1854133968: {
                    return true;
                }
                case -1817887255: {
                    return true;
                }
                case -1448935666: {
                    return super.method_25404(var1);
                }
                case -1417881737: {
                    if (var1.method_74228() == 257) {
                        if (this.xzd >= 0 && this.xzd < this.qsk.size()) {
                            this.fda.bpr(this.qsk.get(this.xzd));
                            KryptonClient.lr.method_1507((class_437)KryptonClient.euq.eag);
                        }
                        var2 = 581381821;
                        continue block14;
                    }
                    var2 = -1781929073;
                    continue block14;
                }
                case -595230152: {
                    return true;
                }
                case -274078661: {
                    return true;
                }
                case 597996224: {
                    if (var1.method_74228() == 264) {
                        if (this.xzd + 11 < this.qsk.size()) {
                            this.xzd += 11;
                            this.rvu();
                        }
                        var2 = 1539747310;
                        continue block14;
                    }
                    var2 = -1566029663;
                    continue block14;
                }
                default: {
                    if (var1.method_74228() == 265) {
                        if (this.xzd >= 11) {
                            this.xzd -= 11;
                            this.rvu();
                        }
                        var2 = 1338168508;
                        continue block14;
                    }
                    var2 = 197664453;
                    continue block14;
                }
                case 940234772: {
                    if (this.af.dg(var1)) {
                        return true;
                    }
                    var2 = 357603740;
                    continue block14;
                }
                case 1070639705: {
                    return true;
                }
                case 1268464574: {
                    if (var1.method_74228() == 262) {
                        if (this.xzd < this.qsk.size() - 1) {
                            ++this.xzd;
                            this.rvu();
                        }
                        var2 = -8645026;
                        continue block14;
                    }
                    var2 = -1810889864;
                    continue block14;
                }
                case 1552193564: 
            }
            if (var1.method_74228() == 263) {
                if (this.xzd > 0) {
                    --this.xzd;
                    this.rvu();
                }
                var2 = 1578080693;
                continue;
            }
            var2 = -1280268225;
        }
    }

    public boolean method_25400(class_11905 var1) {
        return this.af.wto(var1);
    }

    public void ljp() {
        int var3 = 1095313131;
        if (this.af.tl().isEmpty()) {
            this.qsk = new ArrayList<class_1792>(this.vkq);
        } else {
            String var1 = this.af.tl().toLowerCase();
            this.qsk = this.vkq.stream().filter(var1x -> var1x.method_63680().getString().toLowerCase().contains(var1)).collect(Collectors.toList());
        }
        this.yyo = 0;
        this.xzd = -1;
        class_1792 var4 = this.fda.lpw();
        if (var4 != null) {
            int var2 = 0;
            block3: while (true) {
                var3 = -1582751861;
                while (true) {
                    switch (((var3 ^ 0x72872B4D) - 1060795628 + 434390283 ^ 0x3D7416E1) + 509245 ^ 0x7F5BC064) {
                        case -1595193097: {
                            ++var2;
                            continue block3;
                        }
                    }
                    if (var2 >= this.qsk.size()) {
                        return;
                    }
                    if (this.qsk.get(var2) == var4) {
                        this.xzd = var2;
                        return;
                    }
                    var3 = 2058628821;
                }
                break;
            }
        }
    }

    public void rvu() {
        int var2 = -1381922425;
        if (this.xzd >= 0) {
            int var1 = this.xzd / 11;
            if (var1 < this.yyo) {
                this.yyo = var1;
                var2 = -1578586163;
            } else {
                var2 = -2034761152;
            }
            block3: while (true) {
                switch ((var2 - 1928955015 - 18291718 - 1129168485 ^ 0x1380FE34) + 1258611634 - 1195465804) {
                    case -526588704: {
                        if (var1 >= this.yyo + 6) {
                            this.yyo = var1 - 6 + 1;
                        }
                        var2 = -1578586163;
                        continue block3;
                    }
                }
                break;
            }
            return;
        }
    }
}

