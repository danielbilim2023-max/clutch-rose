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
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import kr.BlockSetSetting;
import kr.BlockSetWidget;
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

public class BlockSelectScreen
extends KryptonScreen {
    public BlockSetSetting zsq;
    public List hen;
    public int egl;
    public int zhe;
    public Set uao;
    public int nxa;
    public int dzx;
    public TextField af;
    public List kdr;
    public int yyo;
    public int czyr;
    public int ywf;
    public BlockSetWidget wuu;

    public BlockSelectScreen(BlockSetWidget var1, BlockSetSetting var2) {
        super("Select Blocks");
        this.wuu = var1;
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Select Blocks");
        this.egl = 11;
        this.zhe = 6;
        this.nxa = 40;
        this.dzx = 8;
        this.af = new TextField();
        this.yyo = 0;
        this.czyr = 0;
        this.ywf = 0;
        this.zsq = var2;
        this.uao = new HashSet(var2.he());
        this.hen = new ArrayList();
        class_7923.field_41175.forEach(this::rax);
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
        int var3 = 891160840;
        String var10000 = this.zsq.getName().toUpperCase();
        int var2 = this.uao.size();
        String var1 = var10000;
        StringBuilder var6 = new StringBuilder();
        int var10001 = 0;
        StringBuilder var10002 = new StringBuilder("\u0287\u0317\u03cf\u0317\u0307\u038f\u012f\u023f\u03cf\u03a7\u0307\u03c7\u0387\u027f\u012f");
        block8: while (true) {
            var3 = -406550383;
            while (true) {
                block16: {
                    block15: {
                        StringBuilder var7;
                        switch ((var3 - 1219526340 + 1409487290 - 61290126 ^ 0x4B6C520F) + 804553193 + 1995311014) {
                            case -1909165447: {
                                var7 = var10002;
                                if (var10001 < 10) {
                                    char var21 = var10002.charAt(var10001);
                                    int var33 = (var21 & 0xC000) >> 14;
                                    int var22 = (var21 & 0xC000) >> 14 | var21 << 2;
                                    int var34 = (((var21 & 0xC000) >> 14 | var21 << 2) & 0x8000) >> 15;
                                    var21 = (char)(((((var33 | var21 << 2) & 0x8000) >> 15 | ((var21 & 0xC000) >> 14 | var21 << 2) << 1) ^ 0x8D ^ 0x9C) + 217);
                                    var10002.setCharAt(var10001, (char)(((var34 | var22 << 1) ^ 0x8D ^ 0x9C) + 217));
                                    ++var10001;
                                    break block15;
                                } else {
                                    var3 = -11294359;
                                    break;
                                }
                            }
                            default: {
                                var7 = var10002;
                                if (var10001 < 2) {
                                    int var17 = var10002.charAt(var10001) + 175 - 17 - 176 ^ 0xDC;
                                    char var18 = (char)((var17 & 0xC000) >> 14 | var17 << 2);
                                    var10002.setCharAt(var10001, (char)((var17 & 0xC000) >> 14 | var17 << 2));
                                    ++var10001;
                                    break block16;
                                } else {
                                    var3 = 217146301;
                                    break;
                                }
                            }
                            case 1256603781: {
                                var7 = var10002;
                                if (var10001 < 15) {
                                    int var11 = (var10002.charAt(var10001) ^ 0x60) - 79;
                                    char var14 = (char)((((((var11 & 0) >> 16 | var11 << 0) & 0xE000) >> 13 | ((var11 & 0) >> 16 | var11 << 0) << 3) & 0xFFC0) >> 6 | ((((var11 & 0) >> 16 | var11 << 0) & 0xE000) >> 13 | ((var11 & 0) >> 16 | var11 << 0) << 3) << 10);
                                    var10002.setCharAt(var10001, (char)((((((var11 & 0) >> 16 | var11 << 0) & 0xE000) >> 13 | ((var11 & 0) >> 16 | var11 << 0) << 3) & 0xFFC0) >> 6 | ((((var11 & 0) >> 16 | var11 << 0) & 0xE000) >> 13 | ((var11 & 0) >> 16 | var11 << 0) << 3) << 10));
                                    ++var10001;
                                    continue block8;
                                }
                                var3 = 447571522;
                            }
                        }
                        switch (((var3 ^ 0x732AD032) - 357652855 ^ 0x71103C9D ^ 0x33C0E2F8) - 741076385 - 960743802) {
                            case -1317614719: {
                                var6 = var6.append(var7.toString()).append(var1);
                                var10001 = 0;
                                var10002 = new StringBuilder("\u00e6\u00e8");
                                break block16;
                            }
                            default: {
                                var6 = var6.append(var7.toString()).append(var2);
                                var10001 = 0;
                                var10002 = new StringBuilder("\udfea\u7ff1\ubff3\u5ff0\ubff3\u7ff3\u5ff1\ubff3\u5ff3\u3fe8");
                                break;
                            }
                            case -796325274: {
                                return var6.append(var7.toString()).toString();
                            }
                        }
                    }
                    var3 = -1533911427;
                    continue;
                }
                var3 = 1344929387;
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
        block47: {
            var48 = 437006584;
            var67 = 0.0f;
            var9 = this.rvj();
            var10 = this.hc();
            var11 = var3 + 9;
            var12 = 150;
            var13 = 30;
            var14 = this.jld + 20;
            var15 = var14 + var12 + 10;
            var16 = this.czyr == 0 ? ColorUtil.ruo(255, 1) : new KryptonColor(50, 50, 55, 255);
            var1.ncd(var16, var14, var11, var14 + var12, var11 + var13, 5.0, 5.0, 5.0, 5.0);
            var10002 = new StringBuilder("\u02a3\u02c9\u02c9\u0261\u02a5\u02c9\u02cf\u02e7\u02f7\u02c7");
            for (var10001 = 0; var10001 < 10; ++var10001) {
                var99 = (var10002.charAt(var10001) ^ 40) - 31;
                var10005 = (var99 & 63488) >> 11;
                var100 = (var99 & 63488) >> 11 | var99 << 5;
                var150 = (((var99 & 63488) >> 11 | var99 << 5) & 65472) >> 6;
                var101 = (char)((((var10005 | var99 << 5) & 65472) >> 6 | ((var99 & 63488) >> 11 | var99 << 5) << 10) - 245);
                var10002.setCharAt(var10001, (char)((var150 | var100 << 10) - 245));
            }
            var17 = var1.yuj(var10002.toString());
            var10002 = new StringBuilder("\ud805\ub004\ub004\ud006\uc005\ub004\ua804\uc804\u8804\u4804");
            for (var10001 = 0; var10001 < 10; ++var10001) {
                var104 = var10002.charAt(var10001);
                var151 = (var104 & 65024) >> 9;
                var105 = (var104 & 65024) >> 9 | var104 << 7;
                var152 = (((var104 & 65024) >> 9 | var104 << 7) & 57344) >> 13;
                var104 = ((var151 | var104 << 7) & 57344) >> 13 | ((var104 & 65024) >> 9 | var104 << 7) << 3;
                var151 = ((var152 | var105 << 3) & 32768) >> 15;
                var107 = ((var152 | var105 << 3) & 32768) >> 15 | var104 << 1;
                var154 = ((((var152 | var105 << 3) & 32768) >> 15 | var104 << 1) & 65472) >> 6;
                var108 = (char)((((var151 | var104 << 1) & 65472) >> 6 | (((var152 | var105 << 3) & 32768) >> 15 | var104 << 1) << 10) ^ 250);
                var10002.setCharAt(var10001, (char)((var154 | var107 << 10) ^ 250));
            }
            var1.gh(var10002.toString(), (double)(var14 + var12 / 2) - var17 / 2.0, var11 + 8, new KryptonColor(245, 245, 245, 255));
            var19 = this.czyr == 1 ? ColorUtil.ruo(255, 1) : new KryptonColor(50, 50, 55, 255);
            var1.ncd(var19, var15, var11, var15 + var12, var11 + var13, 5.0, 5.0, 5.0, 5.0);
            var47 = this.uao.size();
            var10000 = new StringBuilder();
            var10002 = new StringBuilder("\u04ac\u060c\u067c\u060c\u05ac\u06fc\u060c\u05fc\u01bc\u023c");
            for (var10001 = 0; var10001 < 10; ++var10001) {
                var111 = (var10002.charAt(var10001) + 243 ^ 122) - 121 ^ 92;
                var112 = (char)((var111 & 65520) >> 4 | var111 << 12);
                var10002.setCharAt(var10001, (char)((var111 & 65520) >> 4 | var111 << 12));
            }
            var20 = var10000.append(var10002.toString()).append(var47).append(")").toString();
            var21 = var1.yuj(var20);
            var1.gh(var20, (double)(var15 + var12 / 2) - var21 / 2.0, var11 + 8, new KryptonColor(245, 245, 245, 255));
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
            var31 = this.czyr == 0 ? this.kdr : new ArrayList<E>(this.uao);
            var32 = this.czyr == 0 ? this.yyo : this.ywf;
            var33 = (int)Math.ceil((double)var31.size() / 11.0);
            var34 = 48;
            var35 = Math.max(0, var33 - 6);
            if (this.czyr == 0) {
                var32 = this.yyo = Math.min(this.yyo, var35);
                var48 = 868764778;
            } else {
                var48 = 182086591;
            }
            block29: while (true) {
                block48: {
                    switch (var48 - 683754636 - 1142565216 + 1028953147 - 2102924882 + 819428555 - 1217038305) {
                        case -41124905: {
                            var36 = Math.min(var31.size(), 66);
                            var37 = var32 * 11;
                            var38 = Math.min(var37 + var36, var31.size());
                            var39 = var37;
                            var48 = 980489811;
                            break;
                        }
                        case 1179152550: {
                            var32 = this.ywf = Math.min(this.ywf, var35);
                            var48 = 868764778;
                            continue block29;
                        }
                        default: {
                            if (var33 <= 6) {
                                var48 = -1038190864;
                                continue block29;
                            }
                            var36 = 6;
                            var37 = var27 + var29 - var36 - 5;
                            var38 = var28 + 5;
                            var39 = var30 - 10;
                            var1.ncd(new KryptonColor(20, 20, 25, 150), var37, var38, var37 + var36, var38 + var39, 3.0, 3.0, 3.0, 3.0);
                            if (var35 <= 0) ** GOTO lbl97
                            var67 = (float)var32 / (float)var35;
                            break block48;
lbl97:
                            // 1 sources

                            var48 = 1845546777;
                        }
                    }
                    block30: while (true) {
                        switch (var48 - 1891651835 - 1853842579 + 733021212 - 1167788769 - 1293992660 ^ 1463769437) {
                            case -1558589839: {
                                if (var39 >= var38) {
                                    var48 = -2104283581;
                                    continue block30;
                                }
                                var53 = (var39 - var37) / 11;
                                var55 = (var39 - var37) % 11;
                                var57 = var27 + 5 + var55 * var34;
                                var58 = var28 + 5 + var53 * var34;
                                var59 = (class_2248)var31.get(var39);
                                var45 = this.uao.contains(var59);
                                var46 = var45 != false ? ColorUtil.ruo(100, 1) : new KryptonColor(35, 35, 40, 255);
                                var1.ncd(var46, var57, var58, var57 + 40, var58 + 40, 4.0, 4.0, 4.0, 4.0);
                                var1.wah(new class_1799((class_1935)var59.method_8389()), var57, var58, 40, 2.0f);
                                if (var6 >= var57 && var6 <= var57 + 40 && var7 >= var58 && var7 <= var58 + 40) {
                                    var1.fzq(ColorUtil.ruo(200, 1), var57, var58, var57 + 40, var58 + 40, 4.0, 4.0, 4.0, 4.0, 1.0);
                                }
                                var48 = -669830345;
                                block31: while (true) {
                                    switch ((var48 ^ 270893944 ^ 1955362858) + 200534601 + 799406664 + 498973998 - 2047499438) {
                                        default: {
                                            if (var45) {
                                                var1.gh("\u2713", var57 + 40 - 12, var58 + 2, new KryptonColor(0, 255, 0, 255));
                                            }
                                            var48 = -1661627604;
                                            continue block31;
                                        }
                                        case -676745841: 
                                    }
                                    break;
                                }
                                ++var39;
                                var48 = 980489811;
                                continue block30;
                            }
                            default: {
                                var68 = 0;
                                var77 = new StringBuilder("\udffd\uefff\ufffb\u1fff\ubfff\uefff\u2fff\uafff\u3000\ufffb\u3000\u4fff\ubfff\u4fff\u2fff\u4000\u4fff\u3fff");
                                var48 = -1683842394;
                                break block30;
                            }
                            case 1803023937: {
                                if (var31.isEmpty()) {
                                    if (this.czyr != 0) {
                                        var48 = 775149794;
                                        continue block30;
                                    }
                                    var68 = 0;
                                    var77 = new StringBuilder("\u1d00\u3e00\uefff\u3100\u3b00\u3e00\u3200\u3a00\u4200\uefff\u3500\u3e00\u4400\u3d00\u3300");
                                    var48 = -579758257;
                                    break block30;
                                }
                                break block47;
                            }
                            case 1888032431: {
                                var67 = 0.0f;
                                break block48;
                            }
                        }
                        break;
                    }
                    while (true) {
                        switch ((((var48 ^ 562313970) + 735442767 ^ 1440052076) + 468423434 ^ 1380935351) - 360227185) {
                            case -1998491651: {
                                var10000 = var77;
                                if (var68 >= 18) {
                                    var48 = -1436084819;
                                    break block29;
                                }
                                var92 = var77.charAt(var68) + 11;
                                var95 = (char)(((((((var92 & 64512) >> 10 | var92 << 6) & 65024) >> 9 | ((var92 & 64512) >> 10 | var92 << 6) << 7) & 65024) >> 9 | ((((var92 & 64512) >> 10 | var92 << 6) & 65024) >> 9 | ((var92 & 64512) >> 10 | var92 << 6) << 7) << 7) - 64);
                                var77.setCharAt(var68, (char)(((((((var92 & 64512) >> 10 | var92 << 6) & 65024) >> 9 | ((var92 & 64512) >> 10 | var92 << 6) << 7) & 65024) >> 9 | ((((var92 & 64512) >> 10 | var92 << 6) & 65024) >> 9 | ((var92 & 64512) >> 10 | var92 << 6) << 7) << 7) - 64));
                                ++var68;
                                var48 = -1683842394;
                                break;
                            }
                            default: {
                                var10000 = var77;
                                if (var68 >= 15) {
                                    var48 = -1910804291;
                                    break block29;
                                }
                                var87 = var77.charAt(var68);
                                var129 = (var87 & 65472) >> 6;
                                var88 = (var87 & 65472) >> 6 | var87 << 10;
                                var130 = (((var87 & 65472) >> 6 | var87 << 10) & 65532) >> 2;
                                var89 = (char)((((var129 | var87 << 10) & 65532) >> 2 | ((var87 & 65472) >> 6 | var87 << 10) << 14) + 221 - 229 + 57);
                                var77.setCharAt(var68, (char)((var130 | var88 << 14) + 221 - 229 + 57));
                                ++var68;
                                var48 = -579758257;
                                break;
                            }
                        }
                    }
                }
                var40 = var67;
                var41 = Math.max(40.0f, (float)var39 * (6.0f / (float)var33));
                var42 = var38 + (int)(((float)var39 - var41) * var40);
                var1.ncd(ColorUtil.ruo(255, 1), var37, var42, var37 + var36, (float)var42 + var41, 3.0, 3.0, 3.0, 3.0);
                var48 = -1038190864;
            }
            switch ((var48 ^ 1455679375 ^ 935374485 ^ 928953782) - 840427602 - 430871596 - 1853211497) {
                default: {
                    v0 = var10000.toString();
                    break;
                }
                case 1107208474: {
                    v0 = var10000.toString();
                }
            }
            var49 = v0;
            var51 = var1.yuj(var49);
            var1.gh(var49, (double)(var27 + var29 / 2) - var51 / 2.0, var28 + var30 / 2 - 10, new KryptonColor(150, 150, 150, 200));
        }
        var50 = this.hiqd + var10 - 40;
        var52 = 100;
        var54 = 30;
        var56 = this.jld + var9 - var52 - 20;
        var43 = var56 - var52 - 10;
        var44 = var43 - var52 - 10;
        var71 = this;
        var80 = var1;
        var97 = 0;
        var119 = new StringBuilder("\u001c8b@");
        block33: while (true) {
            var48 = -1746778219;
            while (true) {
                block50: {
                    block49: {
                        switch ((var48 - 196576613 + 2006172636 - 1970622333 ^ 204934732) + 710801539 + 518659473) {
                            default: {
                                var10002 = var119;
                                if (var97 >= 6) ** GOTO lbl217
                                var146 = var119.charAt(var97) + 153 - 248;
                                var167 = (var146 & 65534) >> 1;
                                var147 = ((var146 & 65534) >> 1 | var146 << 15) - 14;
                                var168 = (((var146 & 65534) >> 1 | var146 << 15) - 14 & 65532) >> 2;
                                var148 = (char)(((var167 | var146 << 15) - 14 & 65532) >> 2 | ((var146 & 65534) >> 1 | var146 << 15) - 14 << 14);
                                var119.setCharAt(var97, (char)(var168 | var147 << 14));
                                ++var97;
                                break block49;
lbl217:
                                // 1 sources

                                var48 = 612151373;
                                break;
                            }
                            case -876196137: {
                                var10002 = var119;
                                if (var97 < 4) {
                                    var141 = var119.charAt(var97) + 193;
                                    var165 = (var141 & 65535) >> 0;
                                    var142 = ((var141 & 65535) >> 0 | var141 << 16) - 2 - 53;
                                    var166 = (((var141 & 65535) >> 0 | var141 << 16) - 2 - 53 & 65534) >> 1;
                                    var143 = (char)(((var165 | var141 << 16) - 2 - 53 & 65534) >> 1 | ((var141 & 65535) >> 0 | var141 << 16) - 2 - 53 << 15);
                                    var119.setCharAt(var97, (char)(var166 | var142 << 15));
                                    ++var97;
                                    continue block33;
                                }
                                var48 = -167577034;
                                break;
                            }
                            case 1851303670: {
                                var10002 = var119;
                                if (var97 >= 9) ** GOTO lbl240
                                var135 = var119.charAt(var97);
                                var138 = (char)(((((((var135 & '\u0000') >> 16 | var135 << 0) - 202 ^ 142) & 57344) >> 13 | (((var135 & '\u0000') >> 16 | var135 << 0) - 202 ^ 142) << 3) & 61440) >> 12 | (((((var135 & '\u0000') >> 16 | var135 << 0) - 202 ^ 142) & 57344) >> 13 | (((var135 & '\u0000') >> 16 | var135 << 0) - 202 ^ 142) << 3) << 4);
                                var119.setCharAt(var97, (char)(((((((var135 & '\u0000') >> 16 | var135 << 0) - 202 ^ 142) & 57344) >> 13 | (((var135 & '\u0000') >> 16 | var135 << 0) - 202 ^ 142) << 3) & 61440) >> 12 | (((((var135 & '\u0000') >> 16 | var135 << 0) - 202 ^ 142) & 57344) >> 13 | (((var135 & '\u0000') >> 16 | var135 << 0) - 202 ^ 142) << 3) << 4));
                                ++var97;
                                break block50;
lbl240:
                                // 1 sources

                                var48 = 1478328778;
                            }
                        }
                        switch (((var48 + 2057017780 + 645050093 ^ 519861396) + 908638984 ^ 1478542404) - 129272993) {
                            default: {
                                var71.soa(var80, var10002.toString(), ColorUtil.ruo(255, 1), var56, var50, var52, var54);
                                var71 = this;
                                var80 = var1;
                                var97 = 0;
                                var119 = new StringBuilder("\u0293\u0383\u03eb\u0393\u03a3\u03db");
                                break;
                            }
                            case 1047277986: {
                                var71.soa(var80, var10002.toString(), new KryptonColor(70, 40, 40, 255), var44, var50, var52, var54);
                                return;
                            }
                            case 1108014885: {
                                var71.soa(var80, var10002.toString(), KryptonScreen.wce, var43, var50, var52, var54);
                                var71 = this;
                                var80 = var1;
                                var97 = 0;
                                var119 = new StringBuilder("\u8758\ud958\ucb58\uc358\ue558\u4158\u8358\ud958\ud958");
                                break block50;
                            }
                        }
                    }
                    var48 = 1157375322;
                    continue;
                }
                var48 = 851488692;
            }
            break;
        }
    }

    public boolean method_25402(class_11909 var1, boolean var2) {
        ArrayList var10000;
        int var20;
        int var19;
        int var4;
        int var3;
        int var33;
        block33: {
            block31: {
                block32: {
                    var33 = -1616219539;
                    var3 = this.rpx(var1.comp_4798());
                    var4 = this.rpx(var1.comp_4799());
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
                    var33 = 1117358953;
                    block19: while (true) {
                        switch ((var33 - 468671097 ^ 0x2310A4E3 ^ 0x43712812 ^ 0x3F5E5058 ^ 0x577EB42F) - 1422257946) {
                            default: {
                                if (this.dgj(var3, var4, var11, var7, var8, var9)) {
                                    this.czyr = 1;
                                    return true;
                                }
                                var33 = -557459522;
                                continue block19;
                            }
                            case 1976641193: 
                        }
                        break;
                    }
                    int var12 = this.hiqd + var6 - 40;
                    int var13 = 100;
                    int var14 = 30;
                    int var15 = this.jld + var5 - var13 - 20;
                    int var16 = var15 - var13 - 10;
                    int var17 = var16 - var13 - 10;
                    if (this.dgj(var3, var4, var15, var12, var13, var14)) {
                        this.zsq.fwk(new HashSet(this.uao));
                        this.wuu.lr.method_1507((class_437)KryptonClient.euq.eag);
                        return true;
                    }
                    var33 = -2054445253;
                    block20: while (true) {
                        switch ((var33 + 551742447 + 524001793 - 1796518488 ^ 0x744169F7) + 1298544517 + 965234301) {
                            case -1245482714: {
                                if (this.dgj(var3, var4, var16, var12, var13, var14)) {
                                    this.wuu.lr.method_1507((class_437)KryptonClient.euq.eag);
                                    return true;
                                }
                                var33 = 1057158046;
                                continue block20;
                            }
                            case -415486781: {
                                if (this.dgj(var3, var4, var17, var12, var13, var14)) {
                                    this.uao.clear();
                                    return true;
                                }
                                var33 = 671322850;
                                continue block20;
                            }
                        }
                        break;
                    }
                    int var18 = var7 + var9 + 10;
                    var19 = this.jld + 20;
                    var20 = this.czyr == 0 ? var18 + 30 + 15 : var18 + 15;
                    int var21 = var5 - 40;
                    int var22 = var6 - (var20 - this.hiqd) - 75;
                    if (!this.dgj(var3, var4, var19, var20, var21, var22)) break block31;
                    if (this.czyr != 0) break block32;
                    var10000 = this.kdr;
                    break block33;
                }
                var33 = -1494944529;
                switch ((var33 ^ 0x78A27312) + 1404093649 + 1895719092 + 1122778529 + 257432119 ^ 0x46B7DC05) {
                    default: {
                        var10000 = new ArrayList(this.uao);
                        break block33;
                    }
                    case -969918035: {
                        return super.method_25402(var1, var2);
                    }
                }
            }
            var33 = 288758617;
            switch ((var33 ^ 0x78A27312) + 1404093649 + 1895719092 + 1122778529 + 257432119 ^ 0x46B7DC05) {
                default: {
                    var10000 = new ArrayList(this.uao);
                    break;
                }
                case -969918035: {
                    return super.method_25402(var1, var2);
                }
            }
        }
        block21: while (true) {
            int var31;
            ArrayList var23 = var10000;
            int var24 = this.czyr == 0 ? this.yyo : this.ywf;
            int var25 = 48;
            int var26 = var24 * 11;
            int var27 = var3 - var19 - 5;
            int var28 = var4 - var20 - 5;
            int var29 = var27 / var25;
            int var30 = var28 / var25;
            if (var29 >= 0 && var29 < 11 && (var31 = var26 + var30 * 11 + var29) >= 0 && var31 < var23.size()) {
                class_2248 var32 = (class_2248)var23.get(var31);
                if (this.uao.contains(var32)) {
                    this.uao.remove(var32);
                    var33 = 1289625223;
                } else {
                    var33 = 1179107699;
                }
                while (true) {
                    switch (((var33 - 357402249 ^ 0x569D8F86 ^ 0xA205144) + 272810175 ^ 0x49FA91CF) + 881904534) {
                        default: {
                            return true;
                        }
                        case 1778450622: 
                    }
                    this.uao.add(var32);
                    var33 = 1289625223;
                }
            }
            var33 = 288758617;
            switch ((var33 ^ 0x78A27312) + 1404093649 + 1895719092 + 1122778529 + 257432119 ^ 0x46B7DC05) {
                default: {
                    var10000 = new ArrayList(this.uao);
                    continue block21;
                }
                case -969918035: 
            }
            break;
        }
        return super.method_25402(var1, var2);
    }

    public boolean method_25401(double var1, double var3, double var5, double var7) {
        int var24;
        ArrayList var10000;
        block16: {
            int var20;
            block17: {
                block14: {
                    block15: {
                        int var16;
                        int var15;
                        var20 = 1336557965;
                        var1 = this.rpx(var1);
                        var3 = this.rpx(var3);
                        int var9 = this.rvj();
                        int var10 = this.hc();
                        int var11 = this.hiqd + 40;
                        int var12 = var11 + 30 + 10;
                        int var13 = this.jld + 20;
                        int var14 = this.czyr == 0 ? var12 + 30 + 15 : var12 + 15;
                        if (!this.dgj(var1, var3, var13, var14, var15 = var9 - 40, var16 = var10 - (var14 - this.hiqd) - 75)) break block14;
                        if (this.czyr != 0) break block15;
                        var10000 = this.kdr;
                        break block16;
                    }
                    var20 = -1154644469;
                    break block17;
                }
                var20 = 1435547699;
            }
            switch ((var20 + 1433223546 + 2110310566 ^ 0x347DE9E4) + 1344154015 ^ 0x1C871B81 ^ 0x5564540) {
                default: {
                    var10000 = new ArrayList(this.uao);
                    break;
                }
                case 1963461527: {
                    return super.method_25401(var1, var3, var5, var7);
                }
            }
        }
        ArrayList var17 = var10000;
        int var18 = (int)Math.ceil((double)var17.size() / 11.0);
        int var19 = Math.max(0, var18 - 6);
        if (this.czyr == 0) {
            if (var7 > 0.0) {
                this.yyo = Math.max(0, this.yyo - 1);
                var24 = 687879079;
            } else {
                var24 = -929918268;
            }
        } else {
            var24 = -808538241;
        }
        block8: while (true) {
            switch (var24 - 1691896579 - 533936304 - 469138685 + 1632382688 + 1015011650 + 116309370) {
                case -861186128: {
                    if (!(var7 < 0.0)) break;
                    this.yyo = Math.min(var19, this.yyo + 1);
                    break;
                }
                default: {
                    if (var7 > 0.0) {
                        this.ywf = Math.max(0, this.ywf - 1);
                        break;
                    }
                    var24 = 1746588615;
                    continue block8;
                }
                case 756611219: {
                    return true;
                }
                case 1815320755: {
                    if (!(var7 < 0.0)) break;
                    this.ywf = Math.min(var19, this.ywf + 1);
                }
            }
            var24 = 687879079;
        }
    }

    public boolean method_25404(class_11908 var1) {
        int var2 = -74719673;
        if (var1.method_74228() == 256) {
            this.zsq.fwk(new HashSet(this.uao));
            this.wuu.lr.method_1507((class_437)KryptonClient.euq.eag);
            return true;
        }
        var2 = 1666061989;
        block4: while (true) {
            switch ((var2 + 327416568 - 1663155905 + 1729108431 ^ 0x7CB993AF ^ 0x3CABA472) + 391804633) {
                case -2010378861: {
                    if (var1.method_74228() == 257) {
                        this.zsq.fwk(new HashSet(this.uao));
                        this.wuu.lr.method_1507((class_437)KryptonClient.euq.eag);
                        return true;
                    }
                    var2 = 723496375;
                    continue block4;
                }
                case 433761081: {
                    return super.method_25404(var1);
                }
            }
            if (this.czyr == 0 && this.af.dg(var1)) {
                return true;
            }
            var2 = 424758113;
        }
    }

    public boolean method_25400(class_11905 var1) {
        return this.czyr == 0 ? this.af.wto(var1) : true;
    }

    public void olt() {
        if (this.af.tl().isEmpty()) {
            this.kdr = new ArrayList(this.hen);
        } else {
            String var1 = this.af.tl().toLowerCase();
            this.kdr = this.hen.stream().filter(var1x -> BlockSelectScreen.ajk(var1, var1x)).collect(Collectors.toList());
        }
        this.yyo = 0;
    }

    public static boolean ajk(String var0, class_2248 var1) {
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

