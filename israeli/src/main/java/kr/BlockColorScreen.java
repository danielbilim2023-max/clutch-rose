/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11905
 *  net.minecraft.class_11908
 *  net.minecraft.class_11909
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_1935
 *  net.minecraft.class_2246
 *  net.minecraft.class_2248
 *  net.minecraft.class_437
 *  net.minecraft.class_7923
 */
package kr;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.stream.Collectors;
import kr.BlockColorEditScreen;
import kr.BlockColorSetting;
import kr.BlockColorWidget;
import kr.ColorUtil;
import kr.KryptonClient;
import kr.KryptonColor;
import kr.KryptonScreen;
import kr.RenderContext;
import kr.TextField;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1935;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_437;
import net.minecraft.class_7923;

public class BlockColorScreen
extends KryptonScreen {
    public BlockColorSetting zzk;
    public List hen;
    public int egl;
    public int zhe;
    public Map loh;
    public int nxa;
    public int dzx;
    public TextField af;
    public List kdr;
    public int yyo;
    public int czyr;
    public int ywf;
    public BlockColorWidget bkf;

    public BlockColorScreen(BlockColorWidget var1, BlockColorSetting var2) {
        super("Block Colors");
        int var4 = 413657184;
        this.bkf = var1;
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Block Colors");
        this.egl = 11;
        this.zhe = 6;
        this.nxa = 40;
        this.dzx = 8;
        this.af = new TextField();
        this.yyo = 0;
        this.czyr = 0;
        this.ywf = 0;
        this.zzk = var2;
        this.loh = new HashMap(var2.gwo());
        this.hen = new ArrayList();
        List var3 = var2.dsl();
        if (var3 != null) {
            this.hen.addAll(var3);
            var4 = 697232212;
        } else {
            var4 = -1955981094;
        }
        block3: while (true) {
            switch (((var4 ^ 0x785C6F7A) + 1245570105 - 241201892 ^ 0x256AD5A7) - 392962133 - 948341770) {
                case -1165586189: {
                    class_7923.field_41175.forEach(this::rax);
                    var4 = 697232212;
                    continue block3;
                }
            }
            break;
        }
        this.kdr = new ArrayList(this.hen);
        TextField var10000 = this.af;
        var10001 = false;
        var10002 = new StringBuilder("Search...");
        var10000.klq("Search...");
        this.af.jvn(this::olt);
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public String rnw() {
        int var3 = 244146014;
        String var10000 = this.zzk.getName().toUpperCase();
        int var2 = this.loh.size();
        String var1 = var10000;
        StringBuilder var6 = new StringBuilder();
        int var10001 = 0;
        StringBuilder var10002 = new StringBuilder("\u01b0\u0c30\u0cf0\u09f0\u0bf0\uf96f\u01f0\u0cf0\u0c30\u0cf0\u0db0\u0df0\uffef\uf96f");
        block8: while (true) {
            var3 = -1312100633;
            while (true) {
                block15: {
                    block16: {
                        StringBuilder var7;
                        switch ((var3 + 485054617 ^ 0x4F6D2E26 ^ 0x4B93555C) + 644858070 - 1541331851 + 1686605801) {
                            default: {
                                var7 = var10002;
                                if (var10001 < 8) {
                                    var10002.setCharAt(var10001, (char)(var10002.charAt(var10001) - 145 - 138 - 226 - 222 ^ 0x10));
                                    ++var10001;
                                    break block15;
                                } else {
                                    var3 = 1722398648;
                                    break;
                                }
                            }
                            case -270903236: {
                                var7 = var10002;
                                if (var10001 < 2) {
                                    int var15 = (var10002.charAt(var10001) ^ 0x8F) - 203 - 21 ^ 0x9A;
                                    char var16 = (char)((var15 & 0xC000) >> 14 | var15 << 2);
                                    var10002.setCharAt(var10001, (char)((var15 & 0xC000) >> 14 | var15 << 2));
                                    ++var10001;
                                    break block16;
                                } else {
                                    var3 = -358353657;
                                    break;
                                }
                            }
                            case -110972370: {
                                var7 = var10002;
                                if (var10001 < 14) {
                                    int var11 = var10002.charAt(var10001) + 50 - 162;
                                    char var12 = (char)(((var11 & 0xFFC0) >> 6 | var11 << 10) + 124 - 63);
                                    var10002.setCharAt(var10001, (char)(((var11 & 0xFFC0) >> 6 | var11 << 10) + 124 - 63));
                                    ++var10001;
                                    continue block8;
                                }
                                var3 = -674645245;
                            }
                        }
                        switch (var3 + 515421849 + 991325502 - 93705446 - 1803526705 ^ 0x8F6EFA0 ^ 0x5652B12D) {
                            case -1912996022: {
                                var6 = var6.append(var7.toString()).append(var2);
                                var10001 = 0;
                                var10002 = new StringBuilder("\u030b\u034d\u0357\u035a\u034e\u0356\u033e\u0314");
                                break block15;
                            }
                            default: {
                                var6 = var6.append(var7.toString()).append(var1);
                                var10001 = 0;
                                var10002 = new StringBuilder("\u01fd\u01ff");
                                break;
                            }
                            case 298269429: {
                                return var6.append(var7.toString()).toString();
                            }
                        }
                    }
                    var3 = -1487519783;
                    continue;
                }
                var3 = -1708641907;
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
        return 460;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void pn(RenderContext var1, int var2, int var3, int var4, int var5, int var6, int var7, float var8) {
        block49: {
            var49 = -230719081;
            var9 = var3 + 9;
            var10 = 150;
            var11 = 30;
            var12 = var2 + 20;
            var13 = var12 + var10 + 10;
            var14 = this.czyr == 0 ? ColorUtil.ruo(255, 1) : new KryptonColor(50, 50, 55, 255);
            var1.ncd(var14, var12, var9, var12 + var10, var9 + var11, 5.0, 5.0, 5.0, 5.0);
            var15 = new KryptonColor(245, 245, 245, 255);
            var10002 = new StringBuilder("\u6bcc\ud7cc\ud7cc\ue7cd\u5fcc\ud7cc\ud3cc\ue3cc\uc3cc\ua3cc");
            for (var10001 = 0; var10001 < 10; ++var10001) {
                var102 = var10002.charAt(var10001) - 60 + 152 ^ 43;
                var103 = (char)(((var102 & 64512) >> 10 | var102 << 6) ^ 154);
                var10002.setCharAt(var10001, (char)(((var102 & 64512) >> 10 | var102 << 6) ^ 154));
            }
            var16 = var1.yuj(var10002.toString());
            var10002 = new StringBuilder("\u1378\u1918\u1918\u0f98\u1458\u1918\u19b8\u1838\u1938\u1a38");
            for (var10001 = 0; var10001 < 10; ++var10001) {
                var106 = var10002.charAt(var10001) - 253 + 149 ^ 112;
                var107 = (char)(((var106 & 65504) >> 5 | var106 << 11) - 90);
                var10002.setCharAt(var10001, (char)(((var106 & 65504) >> 5 | var106 << 11) - 90));
            }
            var1.gh(var10002.toString(), (double)(var12 + var10 / 2) - var16 / 2.0, var9 + 8, var15);
            var18 = this.czyr == 1 ? ColorUtil.ruo(255, 1) : new KryptonColor(50, 50, 55, 255);
            var1.ncd(var18, var13, var9, var13 + var10, var9 + var11, 5.0, 5.0, 5.0, 5.0);
            var48 = this.loh.size();
            var10000 = new StringBuilder();
            var10002 = new StringBuilder("\u9729\u2728\u5f28\u2728\u1728\u9f28\u2728\u1f28\uff2a\u3f2a");
            for (var10001 = 0; var10001 < 10; ++var10001) {
                var110 = (var10002.charAt(var10001) ^ 11) + 151 + 54 + 19;
                var111 = (char)((var110 & 63488) >> 11 | var110 << 5);
                var10002.setCharAt(var10001, (char)((var110 & 63488) >> 11 | var110 << 5));
            }
            var19 = var10000.append(var10002.toString()).append(var48).append(")").toString();
            var20 = var1.yuj(var19);
            var1.gh(var19, (double)(var13 + var10 / 2) - var20 / 2.0, var9 + 8, var15);
            var22 = var2 + 20;
            var23 = var9 + var11 + 10;
            var24 = var4 - 40;
            var25 = 30;
            if (this.czyr == 0) {
                this.af.nv(var1, var22, var23, var24, var25);
            }
            var26 = var2 + 20;
            var27 = this.czyr == 0 ? var23 + var25 + 15 : var23 + 15;
            var28 = var4 - 40;
            var29 = this.hc();
            var30 = var29 - (var27 - this.hiqd) - 75;
            var1.ncd(new KryptonColor(25, 25, 30, 255), var26, var27, var26 + var28, var27 + var30, 5.0, 5.0, 5.0, 5.0);
            var31 = this.czyr == 0 ? this.kdr : new ArrayList<K>(this.loh.keySet());
            var32 = this.czyr == 0 ? this.yyo : this.ywf;
            var33 = (int)Math.ceil((double)var31.size() / 11.0);
            var34 = 48;
            var35 = Math.max(0, var33 - 6);
            if (this.czyr == 0) {
                var32 = this.yyo = Math.min(this.yyo, var35);
                var49 = -1629737387;
            } else {
                var49 = 1292427476;
            }
            block30: while (true) {
                block50: {
                    switch (var49 + 875640301 - 158766345 - 1302489876 + 173644580 + 328965707 - 262651124) {
                        default: {
                            if (var33 <= 6) break block50;
                            var36 = 6;
                            var37 = var26 + var28 - var36 - 5;
                            var38 = var27 + 5;
                            var39 = var30 - 10;
                            var1.ncd(new KryptonColor(20, 20, 25, 150), var37, var38, var37 + var36, var38 + var39, 3.0, 3.0, 3.0, 3.0);
                            if (var35 <= 0) ** GOTO lbl76
                            var55 = (float)var32 / (float)var35;
                            var59 = Math.max(40.0f, (float)var39 * (6.0f / (float)var33));
                            var62 = var38 + (int)(((float)var39 - var59) * var55);
                            var1.ncd(ColorUtil.ruo(255, 1), var37, var62, var37 + var36, (float)var62 + var59, 3.0, 3.0, 3.0, 3.0);
                            break block50;
lbl76:
                            // 1 sources

                            var49 = 2028810086;
                            break;
                        }
                        case 946770719: {
                            var32 = this.ywf = Math.min(this.ywf, var35);
                            var49 = -1629737387;
                            continue block30;
                        }
                        case 1292120396: {
                            var36 = Math.min(var31.size(), 66);
                            var37 = var32 * 11;
                            var38 = Math.min(var37 + var36, var31.size());
                            var39 = var37;
                            var49 = -227941805;
                        }
                    }
                    block31: while (true) {
                        switch ((var49 ^ 1834505012) + 1751711369 - 1532736035 - 261170043 + 1567276249 ^ 1086349273) {
                            case -1346172708: {
                                if (var31.isEmpty()) {
                                    if (this.czyr != 0) {
                                        var49 = 1869697729;
                                        continue block31;
                                    }
                                    var73 = 0;
                                    var82 = new StringBuilder("\u00b8\u00d9\u008a\u00cc\u00d6\u00d9\u00cd\u00d5\u00dd\u008a\u00d0\u00d9\u00df\u00d8\u00ce");
                                    var49 = 1855843610;
                                    break block31;
                                }
                                break block49;
                            }
                            case -1160197902: {
                                if (var39 >= var38) {
                                    var49 = -112975243;
                                    continue block31;
                                }
                                var52 = (var39 - var37) / 11;
                                var56 = (var39 - var37) % 11;
                                var60 = var26 + 5 + var56 * var34;
                                var43 = var27 + 5 + var52 * var34;
                                var44 = (class_2248)var31.get(var39);
                                var45 = this.loh.containsKey(var44);
                                if (var45) {
                                    var47 = (KryptonColor)this.loh.get(var44);
                                    var46 = new KryptonColor(var47.kfl, var47.smq, var47.gx, 150);
                                } else {
                                    var46 = new KryptonColor(35, 35, 40, 255);
                                }
                                var49 = 1863071951;
                                block32: while (true) {
                                    switch (((var49 ^ 1529123413) - 1502199168 - 1465927672 ^ 579637794) + 223233174 + 1301486329) {
                                        case -456468329: {
                                            ++var39;
                                            var49 = -227941805;
                                            continue block31;
                                        }
                                        default: {
                                            var1.ncd(var46, var60, var43, var60 + 40, var43 + 40, 4.0, 4.0, 4.0, 4.0);
                                            var1.wah(new class_1799((class_1935)var44.method_8389()), var60, var43, 40, 2.0f);
                                            if (var6 >= var60 && var6 <= var60 + 40 && var7 >= var43 && var7 <= var43 + 40) {
                                                var1.fzq(ColorUtil.ruo(200, 1), var60, var43, var60 + 40, var43 + 40, 4.0, 4.0, 4.0, 4.0, 1.0);
                                            }
                                            var49 = 1680090604;
                                            continue block32;
                                        }
                                        case 125534194: 
                                    }
                                    if (var45) {
                                        var65 = (KryptonColor)this.loh.get(var44);
                                        var1.ncd(new KryptonColor(0, 0, 0, 200), var60 + 40 - 14, var43 + 2, var60 + 40 - 2, var43 + 14, 3.0, 3.0, 3.0, 3.0);
                                        var1.ncd(new KryptonColor(var65.kfl, var65.smq, var65.gx), var60 + 40 - 13, var43 + 3, var60 + 40 - 3, var43 + 13, 2.0, 2.0, 2.0, 2.0);
                                    }
                                    var49 = 124478199;
                                }
                            }
                            case 500152416: {
                                var73 = 0;
                                var82 = new StringBuilder("\ufe07\ufe8b\ufdaf\ufeb7\ufe7f\ufe8b\ufebb\ufedb\ufe7b\ufdaf\ufe7b\ufee3\ufe7f\ufee3\ufebb\ufe9f\ufee3\ufedf");
                                var49 = 894359910;
                                break block31;
                            }
                            default: {
                                var40 = 0.0f;
                                var41 = Math.max(40.0f, (float)var39 * (6.0f / (float)var33));
                                var42 = var38 + (int)(((float)var39 - var41) * var40);
                                var1.ncd(ColorUtil.ruo(255, 1), var37, var42, var37 + var36, (float)var42 + var41, 3.0, 3.0, 3.0, 3.0);
                                break block50;
                            }
                        }
                        break;
                    }
                    while (true) {
                        switch (var49 + 1639642085 - 1875536291 + 952662467 + 856398748 - 1902743674 ^ 1769309842) {
                            default: {
                                var10000 = var82;
                                if (var73 >= 15) {
                                    var49 = -764720537;
                                    break block30;
                                }
                                var96 = var82.charAt(var73);
                                var123 = (var96 & 65528) >> 3;
                                var97 = (var96 & 65528) >> 3 | var96 << 13;
                                var124 = (((var96 & 65528) >> 3 | var96 << 13) & 57344) >> 13;
                                var98 = (char)((((var123 | var96 << 13) & 57344) >> 13 | ((var96 & 65528) >> 3 | var96 << 13) << 3) - 94 - 105 + 93);
                                var82.setCharAt(var73, (char)((var124 | var97 << 3) - 94 - 105 + 93));
                                ++var73;
                                var49 = 1855843610;
                                break;
                            }
                            case 1222405663: {
                                var10000 = var82;
                                if (var73 >= 18) {
                                    var49 = -1404474044;
                                    break block30;
                                }
                                var92 = var82.charAt(var73);
                                var93 = (char)((((var92 & 65532) >> 2 | var92 << 14) + 94 - 185 ^ 148) + 156);
                                var82.setCharAt(var73, (char)((((var92 & 65532) >> 2 | var92 << 14) + 94 - 185 ^ 148) + 156));
                                ++var73;
                                var49 = 894359910;
                                break;
                            }
                        }
                    }
                }
                var49 = 1637777153;
            }
            switch (((var49 - 69223972 ^ 584880799) + 1693013416 ^ 1872061544) - 1491997920 ^ 1112589299) {
                default: {
                    v0 = var10000.toString();
                    break;
                }
                case 1695324636: {
                    v0 = var10000.toString();
                }
            }
            var50 = v0;
            var53 = new KryptonColor(150, 150, 150, 200);
            var57 = var1.yuj(var50);
            var1.gh(var50, (double)(var26 + var28 / 2) - var57 / 2.0, var27 + var30 / 2 - 10, var53);
        }
        var51 = this.hiqd + var29 - 40;
        var54 = 100;
        var58 = 30;
        var61 = var2 + var4 - var54 - 20;
        var63 = var61 - var54 - 10;
        var64 = var63 - var54 - 10;
        var76 = this;
        var85 = var1;
        var100 = 0;
        var116 = new StringBuilder("\u7ffe\u4000\ue002\uc000");
        block34: while (true) {
            var49 = 350647482;
            while (true) {
                block52: {
                    block51: {
                        switch ((var49 - 131771957 - 463214976 - 551329558 ^ 1689333800) - 1692958258 - 1886850044) {
                            default: {
                                var10002 = var116;
                                if (var100 < 4) {
                                    var135 = var116.charAt(var100) + 43;
                                    var148 = (var135 & 65535) >> 0;
                                    var136 = (var135 & 65535) >> 0 | var135 << 16;
                                    var149 = (((var135 & 65535) >> 0 | var135 << 16) & 57344) >> 13;
                                    var137 = (char)((((var148 | var135 << 16) & 57344) >> 13 | ((var135 & 65535) >> 0 | var135 << 16) << 3) - 121 - 128);
                                    var116.setCharAt(var100, (char)((var149 | var136 << 3) - 121 - 128));
                                    ++var100;
                                    continue block34;
                                }
                                var49 = 1463054138;
                                break;
                            }
                            case -438814357: {
                                var10002 = var116;
                                if (var100 >= 9) ** GOTO lbl228
                                var130 = var116.charAt(var100);
                                var146 = (var130 & 61440) >> 12;
                                var131 = (var130 & 61440) >> 12 | var130 << 4;
                                var147 = (((var130 & 61440) >> 12 | var130 << 4) & 65472) >> 6;
                                var130 = (char)(((((var146 | var130 << 4) & 65472) >> 6 | ((var130 & 61440) >> 12 | var130 << 4) << 10) - 206 ^ 129) - 167);
                                var116.setCharAt(var100, (char)(((var147 | var131 << 10) - 206 ^ 129) - 167));
                                ++var100;
                                break block51;
lbl228:
                                // 1 sources

                                var49 = -1613656915;
                                break;
                            }
                            case 1639786427: {
                                var10002 = var116;
                                if (var100 >= 6) ** GOTO lbl238
                                var126 = var116.charAt(var100) + 75;
                                var127 = (char)((((var126 & 65024) >> 9 | var126 << 7) ^ 187) + 193 + 116);
                                var116.setCharAt(var100, (char)((((var126 & 65024) >> 9 | var126 << 7) ^ 187) + 193 + 116));
                                ++var100;
                                break block52;
lbl238:
                                // 1 sources

                                var49 = -608468438;
                            }
                        }
                        switch (((var49 - 1440148530 ^ 1574489419 ^ 2038660100) + 1030643174 ^ 1872407991) - 347307644) {
                            case -1677479762: {
                                var76.soa(var85, var10002.toString(), KryptonScreen.wce, var63, var51, var54, var58);
                                var76 = this;
                                var85 = var1;
                                var100 = 0;
                                var116 = new StringBuilder("\u04e4\u0980\u096c\u095c\u0998\u0450\u04dc\u0980\u0980");
                                break;
                            }
                            default: {
                                var76.soa(var85, var10002.toString(), new KryptonColor(70, 40, 40, 255), var64, var51, var54, var58);
                                return;
                            }
                            case -113590498: {
                                var76.soa(var85, var10002.toString(), this.zep(), var61, var51, var54, var58);
                                var76 = this;
                                var85 = var1;
                                var100 = 0;
                                var116 = new StringBuilder("\u6bb4\u2fb4\u05b4\u2bb4\u17b4\u19b4");
                                break block52;
                            }
                        }
                    }
                    var49 = 601512572;
                    continue;
                }
                var49 = -1744770932;
            }
            break;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean method_25402(class_11909 var1, boolean var2) {
        class_2248 var33;
        int var37;
        block40: {
            ArrayList var10000;
            int var21;
            int var20;
            var37 = -92913449;
            int var3 = this.rpx(var1.comp_4798());
            int var4 = this.rpx(var1.comp_4799());
            int var5 = this.rvj();
            int var6 = this.hc();
            int var7 = this.yfv();
            int var8 = this.hiqd + var7 + 1 + 9;
            int var9 = 150;
            int var10 = 30;
            int var11 = this.jld + 20;
            int var12 = var11 + var9 + 10;
            if (this.dgj(var3, var4, var11, var8, var9, var10)) {
                this.czyr = 0;
                return true;
            }
            var37 = -1223318121;
            block23: while (true) {
                switch ((var37 + 373941340 ^ 0x522D71ED) + 1924529311 + 1447466421 + 1774027604 - 56951594) {
                    default: {
                        if (this.dgj(var3, var4, var12, var8, var9, var10)) {
                            this.czyr = 1;
                            return true;
                        }
                        var37 = -1716745830;
                        continue block23;
                    }
                    case 758132377: 
                }
                break;
            }
            int var13 = this.hiqd + var6 - 40;
            int var14 = 100;
            int var15 = 30;
            int var16 = this.jld + var5 - var14 - 20;
            int var17 = var16 - var14 - 10;
            int var18 = var17 - var14 - 10;
            if (this.dgj(var3, var4, var16, var13, var14, var15)) {
                this.zzk.xt(new HashMap(this.loh));
                try {
                    KryptonClient.euq.qn.saveCurrent();
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
                this.bkf.lr.method_1507((class_437)KryptonClient.euq.eag);
                return true;
            }
            var37 = -2001666035;
            block24: while (true) {
                switch ((var37 + 591766234 ^ 0x40B5E079 ^ 0x4385F91C) - 1917610459 + 1984909143 - 1638912027) {
                    case -1636998276: {
                        if (this.dgj(var3, var4, var18, var13, var14, var15)) {
                            this.loh.clear();
                            return true;
                        }
                        var37 = -475381422;
                        continue block24;
                    }
                    default: {
                        int var19 = var8 + var10 + 10;
                        var20 = this.jld + 20;
                        var21 = this.czyr == 0 ? var19 + 30 + 15 : var19 + 15;
                        int var22 = var5 - 40;
                        int var23 = var6 - (var21 - this.hiqd) - 75;
                        if (this.dgj(var3, var4, var20, var21, var22, var23)) {
                            if (this.czyr == 0) {
                                var10000 = this.kdr;
                                break block24;
                            }
                            var37 = -420103419;
                            switch (var37 + 680869606 + 707175419 - 636834419 - 1263262314 ^ 0x16ABE463 ^ 0x4C2867E6) {
                                case -1829506420: {
                                    var10000 = new ArrayList(this.loh.keySet());
                                    break block24;
                                }
                            }
                            return super.method_25402(var1, var2);
                        }
                        var37 = 766119044;
                        switch (var37 + 680869606 + 707175419 - 636834419 - 1263262314 ^ 0x16ABE463 ^ 0x4C2867E6) {
                            case -1829506420: {
                                var10000 = new ArrayList(this.loh.keySet());
                                break block24;
                            }
                        }
                        return super.method_25402(var1, var2);
                    }
                    case 1259983075: {
                        if (this.dgj(var3, var4, var17, var13, var14, var15)) {
                            this.bkf.lr.method_1507((class_437)KryptonClient.euq.eag);
                            return true;
                        }
                        var37 = -605768540;
                        continue block24;
                    }
                }
                break;
            }
            block25: while (true) {
                int var32;
                ArrayList var24 = var10000;
                int var25 = this.czyr == 0 ? this.yyo : this.ywf;
                int var26 = 48;
                int var27 = var25 * 11;
                int var28 = var3 - var20 - 5;
                int var29 = var4 - var21 - 5;
                int var30 = var28 / var26;
                int var31 = var29 / var26;
                if (var30 >= 0 && var30 < 11 && (var32 = var27 + var31 * 11 + var30) >= 0 && var32 < var24.size()) {
                    var33 = (class_2248)var24.get(var32);
                    if (var1.method_74245() == 0) {
                        if (this.loh.containsKey(var33)) {
                            this.loh.remove(var33);
                            var37 = 740833644;
                            break block40;
                        } else {
                            var37 = 786594202;
                        }
                        break block40;
                    }
                    var37 = 640428791;
                    break block40;
                }
                var37 = 766119044;
                switch (var37 + 680869606 + 707175419 - 636834419 - 1263262314 ^ 0x16ABE463 ^ 0x4C2867E6) {
                    case -1829506420: {
                        var10000 = new ArrayList(this.loh.keySet());
                        continue block25;
                    }
                }
                break;
            }
            return super.method_25402(var1, var2);
        }
        block26: while (true) {
            switch (((var37 ^ 0x10988961) + 1168136921 ^ 0x54F68483 ^ 0x1914CC6B) + 816513807 + 709073874) {
                case -1935321752: {
                    if (var1.method_74245() != 1) break;
                    if (!this.loh.containsKey(var33)) {
                        KryptonColor var39 = this.qla(var33);
                        this.loh.put(var33, var39);
                    }
                    var37 = -530665697;
                    continue block26;
                }
                case -697079648: {
                    KryptonColor var38 = (KryptonColor)this.loh.get(var33);
                    String var35 = var33.method_9518().getString();
                    if (var35.length() <= 20) {
                        this.bkf.lr.method_1507((class_437)new BlockColorEditScreen(var35, var38, var2x -> this.loh.put(var33, var2x), this));
                        var37 = 740833644;
                        continue block26;
                    }
                    String var36 = var35.substring(0, 17);
                    StringBuilder var47 = new StringBuilder().append(var36);
                    boolean var10001 = false;
                    StringBuilder var10002 = new StringBuilder("...");
                    var35 = var47.append("...").toString();
                    this.bkf.lr.method_1507((class_437)new BlockColorEditScreen(var35, var38, var2x -> this.loh.put(var33, var2x), this));
                    break;
                }
                default: {
                    KryptonColor var34 = this.qla(var33);
                    this.loh.put(var33, var34);
                    var37 = 740833644;
                    continue block26;
                }
                case 715251951: {
                    return true;
                }
            }
            var37 = 740833644;
        }
    }

    public KryptonColor qla(class_2248 var1) {
        int var2 = class_7923.field_41175.method_10221((Object)var1).hashCode();
        Random var3 = new Random(var2);
        int var4 = 100 + var3.nextInt(156);
        int var5 = 100 + var3.nextInt(156);
        int var6 = 100 + var3.nextInt(156);
        return new KryptonColor(var4, var5, var6, 255);
    }

    public boolean method_25401(double var1, double var3, double var5, double var7) {
        int var25;
        ArrayList var10000;
        block16: {
            int var21;
            block17: {
                block14: {
                    block15: {
                        int var17;
                        int var16;
                        var21 = 1006444288;
                        var1 = this.rpx(var1);
                        var3 = this.rpx(var3);
                        int var9 = this.rvj();
                        int var10 = this.hc();
                        int var11 = this.yfv();
                        int var12 = this.hiqd + var11 + 1 + 9;
                        int var13 = var12 + 30 + 10;
                        int var14 = this.jld + 20;
                        int var15 = this.czyr == 0 ? var13 + 30 + 15 : var13 + 15;
                        if (!this.dgj(var1, var3, var14, var15, var16 = var9 - 40, var17 = var10 - (var15 - this.hiqd) - 75)) break block14;
                        if (this.czyr != 0) break block15;
                        var10000 = this.kdr;
                        break block16;
                    }
                    var21 = -363860328;
                    break block17;
                }
                var21 = 1716290951;
            }
            switch (((var21 ^ 0x2DA725CC) + 1241707002 ^ 0x59C31317) - 157567875 + 745121021 - 654709392) {
                case -936589252: {
                    return super.method_25401(var1, var3, var5, var7);
                }
            }
            var10000 = new ArrayList(this.loh.keySet());
        }
        ArrayList var18 = var10000;
        int var19 = (int)Math.ceil((double)var18.size() / 11.0);
        int var20 = Math.max(0, var19 - 6);
        if (this.czyr == 0) {
            if (var7 > 0.0) {
                this.yyo = Math.max(0, this.yyo - 1);
                var25 = 706675475;
            } else {
                var25 = -1119837265;
            }
        } else {
            var25 = -324868429;
        }
        block8: while (true) {
            switch ((var25 - 815093200 + 1559653375 - 2074223312 ^ 0x2DEFE201) - 1127142467 - 1249506937) {
                case -1301829037: {
                    if (!(var7 < 0.0)) break;
                    this.yyo = Math.min(var20, this.yyo + 1);
                    break;
                }
                case 585461079: {
                    if (var7 > 0.0) {
                        this.ywf = Math.max(0, this.ywf - 1);
                        var25 = 706675475;
                        continue block8;
                    }
                    var25 = 720602399;
                    continue block8;
                }
                default: {
                    if (!(var7 < 0.0)) break;
                    this.ywf = Math.min(var20, this.ywf + 1);
                    break;
                }
                case 1770604983: {
                    return true;
                }
            }
            var25 = 706675475;
        }
    }

    public boolean method_25404(class_11908 var1) {
        int var2 = -317643543;
        if (var1.method_74228() == 256) {
            this.zzk.xt(new HashMap(this.loh));
            try {
                KryptonClient.euq.qn.saveCurrent();
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            this.bkf.lr.method_1507((class_437)KryptonClient.euq.eag);
            return true;
        }
        var2 = -382906242;
        block8: while (true) {
            switch (((var2 ^ 0x1AECD595) - 318076408 ^ 0x20B47830 ^ 0x43B3AB0F ^ 0xB9DA0F6) - 1629887316) {
                case 657481958: {
                    if (this.czyr == 0 && this.af.dg(var1)) {
                        return true;
                    }
                    var2 = 386536097;
                    continue block8;
                }
                default: {
                    if (var1.method_74228() == 257) {
                        this.zzk.xt(new HashMap(this.loh));
                        try {
                            KryptonClient.euq.qn.saveCurrent();
                        }
                        catch (Throwable throwable) {
                            // empty catch block
                        }
                        this.bkf.lr.method_1507((class_437)KryptonClient.euq.eag);
                        return true;
                    }
                    var2 = 332580682;
                    continue block8;
                }
                case 1034736602: 
            }
            break;
        }
        return super.method_25404(var1);
    }

    public boolean method_25400(class_11905 var1) {
        return this.czyr == 0 ? this.af.wto(var1) : true;
    }

    public void olt() {
        if (this.af.tl().isEmpty()) {
            this.kdr = new ArrayList(this.hen);
        } else {
            String var1 = this.af.tl().toLowerCase();
            this.kdr = this.hen.stream().filter(var1x -> BlockColorScreen.coe(var1, var1x)).collect(Collectors.toList());
        }
        this.yyo = 0;
    }

    public static boolean coe(String var0, class_2248 var1) {
        return var1.method_9518().getString().toLowerCase().contains(var0);
    }

    public void rax(class_2248 var1) {
        if (var1 == class_2246.field_10124 || var1 == class_2246.field_10543 || var1 == class_2246.field_10243 || var1 == class_2246.field_10499 || var1 == class_2246.field_10369 || var1 == class_2246.field_31037 || var1.method_9564().method_26215()) {
            return;
        }
        try {
            if (var1.method_8389() != null && var1.method_8389().method_7854().method_7909() != class_1802.field_8162) {
                this.hen.add(var1);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }
}

