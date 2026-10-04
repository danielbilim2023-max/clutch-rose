/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11905
 *  net.minecraft.class_11908
 *  net.minecraft.class_11909
 *  net.minecraft.class_1299
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_1826
 *  net.minecraft.class_1935
 *  net.minecraft.class_437
 *  net.minecraft.class_7923
 */
package kr;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.stream.Collectors;
import kr.ColorUtil;
import kr.EntityColorEditScreen;
import kr.EntityColorSetting;
import kr.KryptonClient;
import kr.KryptonColor;
import kr.KryptonScreen;
import kr.MobEntry;
import kr.RenderContext;
import kr.TextField;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_1299;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1826;
import net.minecraft.class_1935;
import net.minecraft.class_437;
import net.minecraft.class_7923;

public class MobColorScreen
extends KryptonScreen {
    public EntityColorSetting edw;
    public List<MobEntry> qnh;
    public int egl;
    public int zhe;
    public Map vxv;
    public int nxa;
    public int dzx;
    public TextField af;
    public List orp;
    public int yyo;
    public int czyr;
    public int ywf;

    public MobColorScreen(EntityColorSetting var1) {
        super("Mob Colors: " + var1.getName().toUpperCase());
        String var2 = var1.getName().toUpperCase();
        StringBuilder var10001 = new StringBuilder();
        boolean var10002 = false;
        StringBuilder var10003 = new StringBuilder("Mob Colors: ");
        this.egl = 11;
        this.zhe = 6;
        this.nxa = 40;
        this.dzx = 8;
        this.af = new TextField();
        this.yyo = 0;
        this.czyr = 0;
        this.ywf = 0;
        this.edw = var1;
        this.vxv = new HashMap(var1.gwo());
        this.qnh = new ArrayList<MobEntry>();
        class_7923.field_41178.forEach(var1x -> {
            class_1826 var2x;
            class_1299 var3x;
            if (var1x instanceof class_1826 && (var3x = (var2x = (class_1826)var1x).method_8015(var1x.method_7854())) != null) {
                this.qnh.add(new MobEntry(var3x, (class_1792)var1x));
            }
        });
        this.qnh.sort(Comparator.comparing(var0 -> var0.nb));
        this.orp = new ArrayList<MobEntry>(this.qnh);
        TextField var10000 = this.af;
        boolean var3 = false;
        StringBuilder var6 = new StringBuilder("Search...");
        var10000.klq("Search...");
        this.af.jvn(this::gke);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public String rnw() {
        var3 = -1460810017;
        var10000 = this.edw.getName().toUpperCase();
        var2 = this.vxv.size();
        var1 = var10000;
        var6 = new StringBuilder();
        var10001 = 0;
        var10002 = new StringBuilder("\ud449\u144e\u744c\u3444\u9448\u144e\ub44d\u144e\u744e\u944e\u7447\u3444");
        block8: while (true) {
            var3 = 369598500;
            while (true) {
                block11: {
                    block12: {
                        switch (var3 + 281643011 - 1713987455 - 1506817470 + 1691502904 - 653946369 + 1502204894) {
                            case -29801985: {
                                var7 = var10002;
                                if (var10001 < 12) {
                                    var26 = var10002.charAt(var10001);
                                    var48 = (var26 & 65472) >> 6;
                                    var27 = ((var26 & 65472) >> 6 | var26 << 10) + 179 - 250 - 138;
                                    var49 = (((var26 & 65472) >> 6 | var26 << 10) + 179 - 250 - 138 & 65408) >> 7;
                                    var26 = (char)(((var48 | var26 << 10) + 179 - 250 - 138 & 65408) >> 7 | ((var26 & 65472) >> 6 | var26 << 10) + 179 - 250 - 138 << 9);
                                    var10002.setCharAt(var10001, (char)(var49 | var27 << 9));
                                    ++var10001;
                                    continue block8;
                                }
                                var3 = 1359253909;
                                break;
                            }
                            default: {
                                var7 = var10002;
                                if (var10001 >= 6) ** GOTO lbl33
                                var18 = var10002.charAt(var10001);
                                var23 = (char)((((((((((var18 & 65520) >> 4 | var18 << 12) & 64512) >> 10 | ((var18 & 65520) >> 4 | var18 << 12) << 6) & 57344) >> 13 | ((((var18 & 65520) >> 4 | var18 << 12) & 64512) >> 10 | ((var18 & 65520) >> 4 | var18 << 12) << 6) << 3) & 65535) >> 0 | ((((((var18 & 65520) >> 4 | var18 << 12) & 64512) >> 10 | ((var18 & 65520) >> 4 | var18 << 12) << 6) & 57344) >> 13 | ((((var18 & 65520) >> 4 | var18 << 12) & 64512) >> 10 | ((var18 & 65520) >> 4 | var18 << 12) << 6) << 3) << 16) & 65408) >> 7 | ((((((((var18 & 65520) >> 4 | var18 << 12) & 64512) >> 10 | ((var18 & 65520) >> 4 | var18 << 12) << 6) & 57344) >> 13 | ((((var18 & 65520) >> 4 | var18 << 12) & 64512) >> 10 | ((var18 & 65520) >> 4 | var18 << 12) << 6) << 3) & 65535) >> 0 | ((((((var18 & 65520) >> 4 | var18 << 12) & 64512) >> 10 | ((var18 & 65520) >> 4 | var18 << 12) << 6) & 57344) >> 13 | ((((var18 & 65520) >> 4 | var18 << 12) & 64512) >> 10 | ((var18 & 65520) >> 4 | var18 << 12) << 6) << 3) << 16) << 9);
                                var10002.setCharAt(var10001, (char)((((((((((var18 & 65520) >> 4 | var18 << 12) & 64512) >> 10 | ((var18 & 65520) >> 4 | var18 << 12) << 6) & 57344) >> 13 | ((((var18 & 65520) >> 4 | var18 << 12) & 64512) >> 10 | ((var18 & 65520) >> 4 | var18 << 12) << 6) << 3) & 65535) >> 0 | ((((((var18 & 65520) >> 4 | var18 << 12) & 64512) >> 10 | ((var18 & 65520) >> 4 | var18 << 12) << 6) & 57344) >> 13 | ((((var18 & 65520) >> 4 | var18 << 12) & 64512) >> 10 | ((var18 & 65520) >> 4 | var18 << 12) << 6) << 3) << 16) & 65408) >> 7 | ((((((((var18 & 65520) >> 4 | var18 << 12) & 64512) >> 10 | ((var18 & 65520) >> 4 | var18 << 12) << 6) & 57344) >> 13 | ((((var18 & 65520) >> 4 | var18 << 12) & 64512) >> 10 | ((var18 & 65520) >> 4 | var18 << 12) << 6) << 3) & 65535) >> 0 | ((((((var18 & 65520) >> 4 | var18 << 12) & 64512) >> 10 | ((var18 & 65520) >> 4 | var18 << 12) << 6) & 57344) >> 13 | ((((var18 & 65520) >> 4 | var18 << 12) & 64512) >> 10 | ((var18 & 65520) >> 4 | var18 << 12) << 6) << 3) << 16) << 9));
                                ++var10001;
                                break block11;
lbl33:
                                // 1 sources

                                var3 = -1764666500;
                                break;
                            }
                            case 450434883: {
                                var7 = var10002;
                                if (var10001 >= 2) ** GOTO lbl50
                                var11 = var10002.charAt(var10001);
                                var10005 = (var11 & 65024) >> 9;
                                var12 = (var11 & 65024) >> 9 | var11 << 7;
                                var40 = (((var11 & 65024) >> 9 | var11 << 7) & 0) >> 16;
                                var11 = ((var10005 | var11 << 7) & 0) >> 16 | ((var11 & 65024) >> 9 | var11 << 7) << 0;
                                var10005 = ((var40 | var12 << 0) & 32768) >> 15;
                                var14 = ((var40 | var12 << 0) & 32768) >> 15 | var11 << 1;
                                var42 = ((((var40 | var12 << 0) & 32768) >> 15 | var11 << 1) & 49152) >> 14;
                                var15 = (char)((((var10005 | var11 << 1) & 49152) >> 14 | (((var40 | var12 << 0) & 32768) >> 15 | var11 << 1) << 2) - 156);
                                var10002.setCharAt(var10001, (char)((var42 | var14 << 2) - 156));
                                ++var10001;
                                break block12;
lbl50:
                                // 1 sources

                                var3 = -1798222806;
                            }
                        }
                        switch (((var3 ^ 1934315644) - 56937474 - 1254658764 + 754559252 ^ 1124218886) + 1745927090) {
                            default: {
                                var6 = var6.append(var7.toString()).append(var1);
                                var10001 = 0;
                                var10002 = new StringBuilder("\u2f00\u3100");
                                break;
                            }
                            case -311092660: {
                                var6 = var6.append(var7.toString()).append(var2);
                                var10001 = 0;
                                var10002 = new StringBuilder("\u0080\u01b4\u01bc\u0188\u01cc\u00a4");
                                break block11;
                            }
                            case -277532430: {
                                return var6.append(var7.toString()).toString();
                            }
                        }
                    }
                    var3 = 849835368;
                    continue;
                }
                var3 = 405365131;
            }
            break;
        }
    }

    @Override
    public int rvj() {
        return 580;
    }

    @Override
    public int hc() {
        return 500;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void pn(RenderContext var1, int var2, int var3, int var4, int var5, int var6, int var7, float var8) {
        block50: {
            var49 = -569339460;
            var9 = this.rvj();
            var10 = this.hc();
            var11 = this.hiqd + 40;
            var12 = 150;
            var13 = 30;
            var14 = this.jld + 20;
            var15 = var14 + var12 + 10;
            var16 = this.czyr == 0 ? this.zep() : new KryptonColor(50, 50, 55, 255);
            var1.ncd(var16, var14, var11, var14 + var12, var11 + var13, 5.0, 5.0, 5.0, 5.0);
            var10002 = new StringBuilder("\u0170\u01c4\u01c4\u00f4\u0140\u01c8\u01fc\u01b8");
            for (var10001 = 0; var10001 < 8; ++var10001) {
                var103 = var10002.charAt(var10001) ^ 44;
                var10005 = (var103 & 0) >> 16;
                var104 = ((var103 & 0) >> 16 | var103 << 0) ^ 192 ^ 152;
                var147 = ((((var103 & 0) >> 16 | var103 << 0) ^ 192 ^ 152) & 65532) >> 2;
                var105 = (char)((((var10005 | var103 << 0) ^ 192 ^ 152) & 65532) >> 2 | (((var103 & 0) >> 16 | var103 << 0) ^ 192 ^ 152) << 14);
                var10002.setCharAt(var10001, (char)(var147 | var104 << 14));
            }
            var17 = var1.yuj(var10002.toString());
            var10002 = new StringBuilder("\uf18f\ueedf\ueedf\uf39f\uf0cf\ueeef\uefbf\ueeaf");
            for (var10001 = 0; var10001 < 8; ++var10001) {
                var108 = var10002.charAt(var10001);
                var109 = (char)((((var108 & 65520) >> 4 | var108 << 12) + 96 ^ 245) + 222 - 42);
                var10002.setCharAt(var10001, (char)((((var108 & 65520) >> 4 | var108 << 12) + 96 ^ 245) + 222 - 42));
            }
            var1.gh(var10002.toString(), (double)(var14 + var12 / 2) - var17 / 2.0, var11 + 8, KryptonScreen.syn);
            var19 = this.czyr == 1 ? this.zep() : new KryptonColor(50, 50, 55, 255);
            var1.ncd(var19, var15, var11, var15 + var12, var11 + var13, 5.0, 5.0, 5.0, 5.0);
            var48 = this.vxv.size();
            var10000 = new StringBuilder();
            var10002 = new StringBuilder("|\u0010\u0002\u0010\u001c2\u0010\u0012\u009a\u008a");
            for (var10001 = 0; var10001 < 10; ++var10001) {
                var112 = var10002.charAt(var10001);
                var115 = (char)(((((((var112 & 32768) >> 15 | var112 << 1) & 65535) >> 0 | ((var112 & 32768) >> 15 | var112 << 1) << 16) & 65532) >> 2 | ((((var112 & 32768) >> 15 | var112 << 1) & 65535) >> 0 | ((var112 & 32768) >> 15 | var112 << 1) << 16) << 14) ^ 21 ^ 120);
                var10002.setCharAt(var10001, (char)(((((((var112 & 32768) >> 15 | var112 << 1) & 65535) >> 0 | ((var112 & 32768) >> 15 | var112 << 1) << 16) & 65532) >> 2 | ((((var112 & 32768) >> 15 | var112 << 1) & 65535) >> 0 | ((var112 & 32768) >> 15 | var112 << 1) << 16) << 14) ^ 21 ^ 120));
            }
            var20 = var10000.append(var10002.toString()).append(var48).append(")").toString();
            var21 = var1.yuj(var20);
            var1.gh(var20, (double)(var15 + var12 / 2) - var21 / 2.0, var11 + 8, KryptonScreen.syn);
            var23 = this.jld + 20;
            var24 = var11 + var13 + 10;
            var25 = var9 - 40;
            var26 = 30;
            if (this.czyr == 0) {
                this.af.nv(var1, var23, var24, var25, var26);
            }
            var27 = this.jld + 20;
            var28 = this.czyr == 0 ? var24 + var26 + 15 : var24 + 15;
            var29 = var9 - 40;
            var30 = var10 - (var28 - this.hiqd) - 75;
            var1.ncd(new KryptonColor(25, 25, 30, 255), var27, var28, var27 + var29, var28 + var30, 5.0, 5.0, 5.0, 5.0);
            var31 = this.czyr == 0 ? this.orp : this.php();
            var32 = this.czyr == 0 ? this.yyo : this.ywf;
            var33 = (int)Math.ceil((double)var31.size() / 11.0);
            var34 = 48;
            var35 = Math.max(0, var33 - 6);
            if (this.czyr == 0) {
                var32 = this.yyo = Math.min(this.yyo, var35);
                var49 = -662081126;
            } else {
                var49 = -837314794;
            }
            block30: while (true) {
                block49: {
                    switch (((var49 ^ 2071261386) + 1816519162 ^ 1399831213) - 86837693 - 82158384 + 1522117615) {
                        default: {
                            if (var33 <= 6) break block49;
                            var36 = 6;
                            var37 = var27 + var29 - var36 - 5;
                            var38 = var28 + 5;
                            var39 = var30 - 10;
                            var1.ncd(new KryptonColor(20, 20, 25, 150), var37, var38, var37 + var36, var38 + var39, 3.0, 3.0, 3.0, 3.0);
                            if (var35 <= 0) ** GOTO lbl79
                            var55 = (float)var32 / (float)var35;
                            var58 = Math.max(40.0f, (float)var39 * (6.0f / (float)var33));
                            var61 = var38 + (int)(((float)var39 - var58) * var55);
                            var1.ncd(this.zep(), var37, var61, var37 + var36, (float)var61 + var58, 3.0, 3.0, 3.0, 3.0);
                            break block49;
lbl79:
                            // 1 sources

                            var49 = 547130743;
                            break;
                        }
                        case -1016204675: {
                            var32 = this.ywf = Math.min(this.ywf, var35);
                            var49 = -662081126;
                            continue block30;
                        }
                        case 127487572: {
                            var36 = Math.min(var31.size(), 66);
                            var37 = var32 * 11;
                            var38 = Math.min(var37 + var36, var31.size());
                            var39 = var37;
                            var49 = 1112548883;
                        }
                    }
                    block31: while (true) {
                        switch (var49 - 204917093 - 747504934 + 474207098 + 515725873 - 1598173039 ^ 1359336811) {
                            case -1835833277: {
                                var54 = 0.0f;
                                var57 = Math.max(40.0f, (float)var39 * (6.0f / (float)var33));
                                var60 = var38 + (int)(((float)var39 - var57) * var54);
                                var1.ncd(this.zep(), var37, var60, var37 + var36, (float)var60 + var57, 3.0, 3.0, 3.0, 3.0);
                                break block49;
                            }
                            case -1269858129: {
                                if (var39 >= var38) {
                                    var49 = -766343390;
                                    continue block31;
                                }
                                var53 = (var39 - var37) / 11;
                                var56 = (var39 - var37) % 11;
                                var59 = var27 + 5 + var56 * var34;
                                var62 = var28 + 5 + var53 * var34;
                                var63 = (MobEntry)var31.get(var39);
                                var45 = this.vxv.containsKey(var63.rn);
                                if (var45) {
                                    var47 = (KryptonColor)this.vxv.get(var63.rn);
                                    var46 = new KryptonColor(var47.kfl, var47.smq, var47.gx, 150);
                                } else {
                                    var46 = new KryptonColor(35, 35, 40, 255);
                                }
                                var49 = 934302029;
                                block32: while (true) {
                                    switch ((var49 - 1643582253 ^ 1687582659 ^ 447900643) - 1292363935 - 1012145607 + 1476411245) {
                                        case -411373950: {
                                            ++var39;
                                            var49 = 1112548883;
                                            continue block31;
                                        }
                                        case 1791074886: {
                                            if (var45) {
                                                var64 = (KryptonColor)this.vxv.get(var63.rn);
                                                var1.ncd(new KryptonColor(0, 0, 0, 200), var59 + 40 - 14, var62 + 2, var59 + 40 - 2, var62 + 14, 3.0, 3.0, 3.0, 3.0);
                                                var1.ncd(new KryptonColor(var64.kfl, var64.smq, var64.gx), var59 + 40 - 13, var62 + 3, var59 + 40 - 3, var62 + 13, 2.0, 2.0, 2.0, 2.0);
                                            }
                                            var49 = -924205944;
                                            continue block32;
                                        }
                                    }
                                    var1.ncd(var46, var59, var62, var59 + 40, var62 + 40, 4.0, 4.0, 4.0, 4.0);
                                    var1.wah(new class_1799((class_1935)var63.dr), var59, var62, 40, 2.0f);
                                    if (var6 >= var59 && var6 <= var59 + 40 && var7 >= var62 && var7 <= var62 + 40) {
                                        var1.fzq(ColorUtil.ruo(200, 1), var59, var62, var59 + 40, var62 + 40, 4.0, 4.0, 4.0, 4.0, 1.0);
                                    }
                                    var49 = 1144031308;
                                }
                            }
                            case 608789432: {
                                if (var31.isEmpty()) {
                                    if (this.czyr != 0) {
                                        var49 = -2099795462;
                                        continue block31;
                                    }
                                    var72 = 0;
                                    var81 = new StringBuilder("\u6b84\uad84\u0f84\ua984\uad84\u9384\ub584\u0f84\u9b84\uad84\ub984\uab84\u9784");
                                    var49 = 1597866358;
                                    break block31;
                                }
                                break block50;
                            }
                            default: {
                                var72 = 0;
                                var81 = new StringBuilder("\u800e\u6002\u4008\ua002\u6002\u0000\ue003\u4008\ue003\ua001\uc002\ua001\ue001\uc003\ua001\uc001");
                                var49 = 1398407733;
                            }
                        }
                        break;
                    }
                    while (true) {
                        switch (((var49 ^ 425424325) + 2053877463 ^ 836547731 ^ 1944231954) - 1016625021 + 1458907257) {
                            default: {
                                var10000 = var81;
                                if (var72 >= 13) {
                                    var49 = 994532244;
                                    break block30;
                                }
                                var97 = var81.charAt(var72) - 125 + 249;
                                var134 = (var97 & 65520) >> 4;
                                var98 = (var97 & 65520) >> 4 | var97 << 12;
                                var135 = (((var97 & 65520) >> 4 | var97 << 12) & 65504) >> 5;
                                var99 = (char)((((var134 | var97 << 12) & 65504) >> 5 | ((var97 & 65520) >> 4 | var97 << 12) << 11) + 24);
                                var81.setCharAt(var72, (char)((var135 | var98 << 11) + 24));
                                ++var72;
                                var49 = 1597866358;
                                break;
                            }
                            case -1599085758: {
                                var10000 = var81;
                                if (var72 >= 16) {
                                    var49 = 1388616035;
                                    break block30;
                                }
                                var91 = var81.charAt(var72);
                                var94 = (char)((((((((var91 & 65408) >> 7 | var91 << 9) & 57344) >> 13 | ((var91 & 65408) >> 7 | var91 << 9) << 3) & 65024) >> 9 | ((((var91 & 65408) >> 7 | var91 << 9) & 57344) >> 13 | ((var91 & 65408) >> 7 | var91 << 9) << 3) << 7) ^ 199) - 101);
                                var81.setCharAt(var72, (char)((((((((var91 & 65408) >> 7 | var91 << 9) & 57344) >> 13 | ((var91 & 65408) >> 7 | var91 << 9) << 3) & 65024) >> 9 | ((((var91 & 65408) >> 7 | var91 << 9) & 57344) >> 13 | ((var91 & 65408) >> 7 | var91 << 9) << 3) << 7) ^ 199) - 101));
                                ++var72;
                                var49 = 1398407733;
                                break;
                            }
                        }
                    }
                }
                var49 = 36496591;
            }
            switch ((var49 + 63334716 ^ 868640493 ^ 1479689486) + 723554907 - 505282257 + 874478956) {
                default: {
                    v0 = var10000.toString();
                    break;
                }
                case 2124493426: {
                    v0 = var10000.toString();
                }
            }
            var50 = v0;
            var40 = var1.yuj(var50);
            var1.gh(var50, (double)(var27 + var29 / 2) - var40 / 2.0, var28 + var30 / 2 - 10, new KryptonColor(150, 150, 150, 200));
        }
        var51 = this.hiqd + var10 - 45;
        var52 = 100;
        var41 = 30;
        var42 = this.jld + var9 - var52 - 20;
        var43 = var42 - var52 - 10;
        var44 = var43 - var52 - 10;
        var75 = this;
        var84 = var1;
        var101 = 0;
        var122 = new StringBuilder("\u03ac\u0380\u03b6\u0388");
        block34: while (true) {
            var49 = 908658363;
            while (true) {
                block51: {
                    block52: {
                        switch (((var49 ^ 1036661301) + 1886525365 ^ 282561640) + 1114922698 ^ 880916284 ^ 1349565349) {
                            default: {
                                var10002 = var122;
                                if (var101 >= 9) ** GOTO lbl210
                                var122.setCharAt(var101, (char)(((var122.charAt(var101) ^ 197) - 186 + 120 ^ 250) + 22));
                                ++var101;
                                break block51;
lbl210:
                                // 1 sources

                                var49 = 1097649456;
                                break;
                            }
                            case -905571732: {
                                var10002 = var122;
                                if (var101 < 4) {
                                    var142 = var122.charAt(var101);
                                    var143 = (char)((((var142 & 65534) >> 1 | var142 << 15) - 198 - 50 ^ 83) - 58);
                                    var122.setCharAt(var101, (char)((((var142 & 65534) >> 1 | var142 << 15) - 198 - 50 ^ 83) - 58));
                                    ++var101;
                                    continue block34;
                                }
                                var49 = 1528875857;
                                break;
                            }
                            case 2051320746: {
                                var10002 = var122;
                                if (var101 >= 6) ** GOTO lbl233
                                var137 = var122.charAt(var101) - 241 + 231 ^ 95;
                                var10006 = (var137 & 65535) >> 0;
                                var138 = (var137 & 65535) >> 0 | var137 << 16;
                                var155 = (((var137 & 65535) >> 0 | var137 << 16) & 65408) >> 7;
                                var139 = (char)(((var10006 | var137 << 16) & 65408) >> 7 | ((var137 & 65535) >> 0 | var137 << 16) << 9);
                                var122.setCharAt(var101, (char)(var155 | var138 << 9));
                                ++var101;
                                break block52;
lbl233:
                                // 1 sources

                                var49 = 758284004;
                            }
                        }
                        switch (var49 + 11995038 - 1430179396 - 2024221465 + 896181806 ^ 1741988463 ^ 508073951) {
                            case -1161803152: {
                                var75.soa(var84, var10002.toString(), this.zep(), var42, var51, var52, var41);
                                var75 = this;
                                var84 = var1;
                                var101 = 0;
                                var122 = new StringBuilder("\u21e9\u30e9\u3769\u31e9\u32e9\u3669");
                                break;
                            }
                            default: {
                                var75.soa(var84, var10002.toString(), new KryptonColor(70, 40, 40, 255), var44, var51, var52, var41);
                                return;
                            }
                            case -319682845: {
                                var75.soa(var84, var10002.toString(), KryptonScreen.wce, var43, var51, var52, var41);
                                var75 = this;
                                var84 = var1;
                                var101 = 0;
                                var122 = new StringBuilder("\u01dc+26-\u01f7\u01d6++");
                                break block51;
                            }
                        }
                    }
                    var49 = 1643028089;
                    continue;
                }
                var49 = 1042705153;
            }
            break;
        }
    }

    public List php() {
        int var4 = 450373390;
        ArrayList<MobEntry> var1 = new ArrayList<MobEntry>();
        Iterator<MobEntry> var2 = this.qnh.iterator();
        block3: while (true) {
            var4 = 748053594;
            while (true) {
                switch (((var4 - 1433190838 ^ 0x515D9167) + 1647435143 ^ 0x1D3095D1) - 123853209 ^ 0x61E2F64E) {
                    default: {
                        return var1;
                    }
                    case -1881776820: 
                }
                if (var2.hasNext()) {
                    MobEntry var3 = var2.next();
                    if (!this.vxv.containsKey(var3.rn)) continue block3;
                    var1.add(var3);
                    continue block3;
                }
                var4 = 374640070;
            }
            break;
        }
    }

    public boolean method_25402(class_11909 var1, boolean var2) {
        int var36 = 1579417912;
        int var3 = this.rpx(var1.comp_4798());
        int var4 = this.rpx(var1.comp_4799());
        int var5 = this.rvj();
        int var6 = this.hc();
        int var7 = this.hiqd + 40;
        int var8 = 150;
        int var9 = 30;
        int var10 = this.jld + 20;
        int var11 = var10 + var8 + 10;
        if (this.dgj(var3, var4, var10, var7, var8, var9)) {
            this.czyr = 0;
            return true;
        }
        var36 = 1903250024;
        block23: while (true) {
            switch ((var36 ^ 0x35F09D64) + 613731341 + 1919202741 - 1139413661 + 897346473 ^ 0x10676B11) {
                default: {
                    if (this.dgj(var3, var4, var11, var7, var8, var9)) {
                        this.czyr = 1;
                        return true;
                    }
                    var36 = -1185150906;
                    continue block23;
                }
                case 90113249: 
            }
            break;
        }
        int var12 = this.hiqd + var6 - 45;
        int var13 = 100;
        int var14 = 30;
        int var15 = this.jld + var5 - var13 - 20;
        int var16 = var15 - var13 - 10;
        int var17 = var16 - var13 - 10;
        if (this.dgj(var3, var4, var15, var12, var13, var14)) {
            this.edw.xt(new HashMap(this.vxv));
            try {
                KryptonClient.euq.qn.saveCurrent();
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            KryptonClient.lr.method_1507((class_437)KryptonClient.euq.eag);
            return true;
        }
        var36 = 472860382;
        block24: while (true) {
            switch ((var36 + 1806100763 + 1497895283 + 641332988 ^ 0x2D407862) + 2066069616 ^ 0x2BA9BD94) {
                case -1902885394: {
                    if (this.dgj(var3, var4, var16, var12, var13, var14)) {
                        KryptonClient.lr.method_1507((class_437)KryptonClient.euq.eag);
                        return true;
                    }
                    var36 = -1769561730;
                    continue block24;
                }
                case -1892592267: {
                    List var10000;
                    int var18 = var7 + var9 + 10;
                    int var19 = this.jld + 20;
                    int var20 = this.czyr == 0 ? var18 + 30 + 15 : var18 + 15;
                    int var21 = var5 - 40;
                    int var22 = var6 - (var20 - this.hiqd) - 75;
                    if (this.dgj(var3, var4, var19, var20, var21, var22)) {
                        if (this.czyr == 0) {
                            var10000 = this.orp;
                        } else {
                            var36 = -835361052;
                            switch ((var36 + 1052636168 ^ 0x4A8CAC9F) - 1302904618 + 341659382 - 1041427533 + 1079442304) {
                                default: {
                                    return super.method_25402(var1, var2);
                                }
                                case 259560818: 
                            }
                            var10000 = this.php();
                        }
                    } else {
                        var36 = 1467280497;
                        switch ((var36 + 1052636168 ^ 0x4A8CAC9F) - 1302904618 + 341659382 - 1041427533 + 1079442304) {
                            default: {
                                return super.method_25402(var1, var2);
                            }
                            case 259560818: 
                        }
                        var10000 = this.php();
                    }
                    while (true) {
                        int var31;
                        List var23 = var10000;
                        int var24 = this.czyr == 0 ? this.yyo : this.ywf;
                        int var25 = 48;
                        int var26 = var24 * 11;
                        int var27 = var3 - var19 - 5;
                        int var28 = var4 - var20 - 5;
                        int var29 = var27 / var25;
                        int var30 = var28 / var25;
                        if (var29 >= 0 && var29 < 11 && (var31 = var26 + var30 * 11 + var29) >= 0 && var31 < var23.size()) {
                            MobEntry var32 = (MobEntry)var23.get(var31);
                            if (var1.method_74245() == 0) {
                                if (this.vxv.containsKey(var32.rn)) {
                                    this.vxv.remove(var32.rn);
                                    var36 = -10881298;
                                } else {
                                    var36 = 1211203524;
                                }
                            } else {
                                var36 = -1418040343;
                            }
                            block26: while (true) {
                                switch (((var36 - 399178005 + 2042934555 ^ 0x2385C8E2) - 883400767 ^ 0x29E247D4) - 1098997471) {
                                    case -1842959813: {
                                        if (var1.method_74245() != 1) break;
                                        if (!this.vxv.containsKey(var32.rn)) {
                                            KryptonColor var38 = this.mjq(var32.rn);
                                            this.vxv.put(var32.rn, var38);
                                        }
                                        var36 = -1965247995;
                                        continue block26;
                                    }
                                    default: {
                                        return true;
                                    }
                                    case 996390494: {
                                        KryptonColor var37 = this.mjq(var32.rn);
                                        this.vxv.put(var32.rn, var37);
                                        var36 = -10881298;
                                        continue block26;
                                    }
                                    case 1909252767: {
                                        KryptonColor var33 = (KryptonColor)this.vxv.get(var32.rn);
                                        String var34 = var32.nb;
                                        if (var34.length() > 20) {
                                            String var35 = var34.substring(0, 17);
                                            StringBuilder var46 = new StringBuilder().append(var35);
                                            boolean var10001 = false;
                                            StringBuilder var10002 = new StringBuilder("...");
                                            var34 = var46.append("...").toString();
                                            KryptonClient.lr.method_1507((class_437)new EntityColorEditScreen(var34, var33, var2x -> this.vxv.put(var32.rn, var2x), this));
                                            break;
                                        }
                                        KryptonClient.lr.method_1507((class_437)new EntityColorEditScreen(var34, var33, var2x -> this.vxv.put(var32.rn, var2x), this));
                                    }
                                }
                                var36 = -10881298;
                            }
                        }
                        var36 = 1467280497;
                        switch ((var36 + 1052636168 ^ 0x4A8CAC9F) - 1302904618 + 341659382 - 1041427533 + 1079442304) {
                            default: {
                                return super.method_25402(var1, var2);
                            }
                            case 259560818: 
                        }
                        var10000 = this.php();
                    }
                }
            }
            if (this.dgj(var3, var4, var17, var12, var13, var14)) {
                this.vxv.clear();
                return true;
            }
            var36 = 420107913;
        }
    }

    public KryptonColor mjq(class_1299 var1) {
        int var2 = class_7923.field_41177.method_10221((Object)var1).hashCode();
        Random var3 = new Random(var2);
        int var4 = 100 + var3.nextInt(156);
        int var5 = 100 + var3.nextInt(156);
        int var6 = 100 + var3.nextInt(156);
        return new KryptonColor(var4, var5, var6, 255);
    }

    public boolean method_25401(double var1, double var3, double var5, double var7) {
        int var24;
        List var10000;
        block16: {
            int var20;
            block17: {
                block14: {
                    block15: {
                        int var16;
                        int var15;
                        var20 = 1059719487;
                        var1 *= (double)KryptonClient.lr.method_22683().method_4495();
                        var3 *= (double)KryptonClient.lr.method_22683().method_4495();
                        int var9 = this.rvj();
                        int var10 = this.hc();
                        int var11 = this.hiqd + 40;
                        int var12 = var11 + 30 + 10;
                        int var13 = this.jld + 20;
                        int var14 = this.czyr == 0 ? var12 + 30 + 15 : var12 + 15;
                        if (!this.dgj(var1, var3, var13, var14, var15 = var9 - 40, var16 = var10 - (var14 - this.hiqd) - 75)) break block14;
                        if (this.czyr != 0) break block15;
                        var10000 = this.orp;
                        break block16;
                    }
                    var20 = -162133645;
                    break block17;
                }
                var20 = -1687483246;
            }
            switch (((var20 ^ 0x6D043936) + 1341270286 + 387279167 + 1432224105 ^ 0x4892F69E) - 625195774) {
                case -721255226: {
                    return super.method_25401(var1, var3, var5, var7);
                }
            }
            var10000 = this.php();
        }
        List var17 = var10000;
        int var18 = (int)Math.ceil((double)var17.size() / 11.0);
        int var19 = Math.max(0, var18 - 6);
        if (this.czyr == 0) {
            if (var7 > 0.0) {
                this.yyo = Math.max(0, this.yyo - 1);
                var24 = 558244167;
            } else {
                var24 = -1393369889;
            }
        } else {
            var24 = 1479955831;
        }
        block8: while (true) {
            switch ((var24 + 1986232373 - 1079856502 ^ 0x40EF8C5A ^ 0x2F61EF1) + 1379743349 - 283014430) {
                case -499163508: {
                    if (!(var7 < 0.0)) break;
                    this.yyo = Math.min(var19, this.yyo + 1);
                    break;
                }
                default: {
                    if (!(var7 < 0.0)) break;
                    this.ywf = Math.min(var19, this.ywf + 1);
                    break;
                }
                case 226745332: {
                    if (var7 > 0.0) {
                        this.ywf = Math.max(0, this.ywf - 1);
                        var24 = 558244167;
                        continue block8;
                    }
                    var24 = 1430003479;
                    continue block8;
                }
                case 1454671876: {
                    return true;
                }
            }
            var24 = 558244167;
        }
    }

    public boolean method_25404(class_11908 var1) {
        int var2 = 698616262;
        if (var1.method_74228() == 256) {
            this.edw.xt(new HashMap(this.vxv));
            try {
                KryptonClient.euq.qn.saveCurrent();
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            KryptonClient.lr.method_1507((class_437)KryptonClient.euq.eag);
            return true;
        }
        var2 = 1795212469;
        block8: while (true) {
            switch (var2 - 332865796 + 762848527 + 127428350 - 1044434693 - 754800980 - 675251146) {
                default: {
                    if (this.czyr == 0 && this.af.dg(var1)) {
                        return true;
                    }
                    var2 = -908928057;
                    continue block8;
                }
                case 811520623: {
                    return super.method_25404(var1);
                }
                case 1468963501: 
            }
            if (var1.method_74228() == 257) {
                this.edw.xt(new HashMap(this.vxv));
                try {
                    KryptonClient.euq.qn.saveCurrent();
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
                KryptonClient.lr.method_1507((class_437)KryptonClient.euq.eag);
                return true;
            }
            var2 = -1566370935;
        }
    }

    public boolean method_25400(class_11905 var1) {
        return this.czyr == 0 ? this.af.wto(var1) : true;
    }

    public void gke() {
        if (this.af.tl().isEmpty()) {
            this.orp = new ArrayList<MobEntry>(this.qnh);
        } else {
            String var1 = this.af.tl().toLowerCase();
            this.orp = this.qnh.stream().filter(var1x -> var1x.nb.toLowerCase().contains(var1)).collect(Collectors.toList());
        }
        this.yyo = 0;
    }
}

