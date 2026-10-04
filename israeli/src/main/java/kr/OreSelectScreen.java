/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11905
 *  net.minecraft.class_11908
 *  net.minecraft.class_11909
 *  net.minecraft.class_1799
 *  net.minecraft.class_1935
 *  net.minecraft.class_437
 */
package kr;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import kr.BlockEntry;
import kr.BlockEntrySetSetting;
import kr.BlockEntryWidget;
import kr.ColorUtil;
import kr.KryptonClient;
import kr.KryptonColor;
import kr.KryptonScreen;
import kr.OreFeature;
import kr.RenderContext;
import kr.TextField;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_1799;
import net.minecraft.class_1935;
import net.minecraft.class_437;

public class OreSelectScreen
extends KryptonScreen {
    protected BlockEntryWidget usm;
    public BlockEntrySetSetting nrn;
    public TextField af;
    public List<BlockEntry> fqk;
    public int egl;
    public int zhe;
    public Set qkj;
    public int nxa;
    public int dzx;
    public List<BlockEntry> aey;
    public int yyo;
    public int czyr;
    public int ywf;

    public OreSelectScreen(BlockEntryWidget var1, BlockEntrySetSetting var2) {
        super("Select Ores");
        this.usm = var1;
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Select Ores");
        this.af = new TextField();
        this.egl = 11;
        this.zhe = 6;
        this.nxa = 40;
        this.dzx = 8;
        this.yyo = 0;
        this.czyr = 0;
        this.ywf = 0;
        this.nrn = var2;
        this.qkj = new HashSet(var2.he());
        this.fqk = new ArrayList<BlockEntry>(OreFeature.ncd);
        this.aey = new ArrayList<BlockEntry>(this.fqk);
        TextField var10000 = this.af;
        var10001 = false;
        var10002 = new StringBuilder("Search...");
        var10000.klq("Search...");
        this.af.jvn(this::zchs);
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
     * Enabled aggressive block sorting
     */
    @Override
    public String rnw() {
        int var2 = 2093242619;
        int var1 = this.qkj.size();
        StringBuilder var10000 = new StringBuilder();
        int var10001 = 0;
        StringBuilder var10002 = new StringBuilder("\uff59\uff4f\uff46\uff4f\uff49\uff3e\ufe8a\uff65\uff38\uff4f\uff39\ufe8a\ufe82");
        block6: while (true) {
            var2 = -339852279;
            while (true) {
                block11: {
                    StringBuilder var5;
                    switch ((var2 - 802261891 - 471613225 ^ 0x70B1BA1F ^ 0x21AAFE74) - 1333428867 + 1202401226) {
                        case -1160700780: {
                            var5 = var10002;
                            if (var10001 < 10) {
                                int var10 = var10002.charAt(var10001) ^ 0x38 ^ 0x74;
                                int var10005 = (var10 & 0xFFFC) >> 2;
                                int var11 = ((var10 & 0xFFFC) >> 2 | var10 << 14) - 7;
                                int var15 = (((var10 & 0xFFFC) >> 2 | var10 << 14) - 7 & 0xFF80) >> 7;
                                char var12 = (char)(((var10005 | var10 << 14) - 7 & 0xFF80) >> 7 | ((var10 & 0xFFFC) >> 2 | var10 << 14) - 7 << 9);
                                var10002.setCharAt(var10001, (char)(var15 | var11 << 9));
                                ++var10001;
                                break block11;
                            } else {
                                var2 = -1339425357;
                                break;
                            }
                        }
                        default: {
                            var5 = var10002;
                            if (var10001 < 13) {
                                var10002.setCharAt(var10001, (char)((var10002.charAt(var10001) ^ 0x7A) + 63 + 252 + 113 - 124));
                                ++var10001;
                                continue block6;
                            }
                            var2 = -1961194405;
                        }
                    }
                    switch ((var2 - 1307963916 ^ 0x543F31B3 ^ 0xB624E64) - 955573165 ^ 0x5BC44CCE ^ 0x4380A764) {
                        default: {
                            return var10000.append(var5.toString()).toString();
                        }
                        case 834792001: 
                    }
                    var10000 = var10000.append(var5.toString()).append(var1);
                    var10001 = 0;
                    var10002 = new StringBuilder("\u4050\ue650\uca50\ud850\uca50\uc650\ue850\uca50\uc850\u5250");
                }
                var2 = -542575150;
            }
            break;
        }
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void pn(RenderContext var1, int var2, int var3, int var4, int var5, int var6, int var7, float var8) {
        block47: {
            var51 = 14025268;
            var70 = 0.0f;
            var71 = 0;
            var80 = new StringBuilder();
            var9 = this.rvj();
            var10 = this.hc();
            var11 = this.jld;
            var12 = this.hiqd;
            var13 = var12 + 40;
            var14 = 150;
            var15 = 30;
            var16 = var11 + 20;
            var17 = var16 + var14 + 10;
            var18 = this.czyr == 0 ? this.zep() : new KryptonColor(50, 50, 55, 255);
            var1.ncd(var18, var16, var13, var16 + var14, var13 + var15, 5.0, 5.0, 5.0, 5.0);
            var19 = new KryptonColor(245, 245, 245, 255);
            var10002 = new StringBuilder("\u1000\u1ac0\u1ac0\u07c0\u1380\u1c40\u1900\u1c80");
            for (var10001 = 0; var10001 < 8; ++var10001) {
                var101 = var10002.charAt(var10001);
                var104 = (char)(((((((var101 & 65024) >> 9 | var101 << 7) & 57344) >> 13 | ((var101 & 65024) >> 9 | var101 << 7) << 3) + 6 & 0) >> 16 | ((((var101 & 65024) >> 9 | var101 << 7) & 57344) >> 13 | ((var101 & 65024) >> 9 | var101 << 7) << 3) + 6 << 0) - 5);
                var10002.setCharAt(var10001, (char)(((((((var101 & 65024) >> 9 | var101 << 7) & 57344) >> 13 | ((var101 & 65024) >> 9 | var101 << 7) << 3) + 6 & 0) >> 16 | ((((var101 & 65024) >> 9 | var101 << 7) & 57344) >> 13 | ((var101 & 65024) >> 9 | var101 << 7) << 3) + 6 << 0) - 5));
            }
            var20 = var1.yuj(var10002.toString());
            var10002 = new StringBuilder("\ufc81\u01c2\u01c2\uf861\ufe41\u0282\u00e2\u02a2");
            for (var10001 = 0; var10001 < 8; ++var10001) {
                var107 = var10002.charAt(var10001);
                var110 = (char)(((((((var107 & 65534) >> 1 | var107 << 15) + 175 & 65408) >> 7 | ((var107 & 65534) >> 1 | var107 << 15) + 175 << 9) & 57344) >> 13 | ((((var107 & 65534) >> 1 | var107 << 15) + 175 & 65408) >> 7 | ((var107 & 65534) >> 1 | var107 << 15) + 175 << 9) << 3) + 83);
                var10002.setCharAt(var10001, (char)(((((((var107 & 65534) >> 1 | var107 << 15) + 175 & 65408) >> 7 | ((var107 & 65534) >> 1 | var107 << 15) + 175 << 9) & 57344) >> 13 | ((((var107 & 65534) >> 1 | var107 << 15) + 175 & 65408) >> 7 | ((var107 & 65534) >> 1 | var107 << 15) + 175 << 9) << 3) + 83));
            }
            var1.gh(var10002.toString(), (double)(var16 + var14 / 2) - var20 / 2.0, var13 + 8, var19);
            var22 = this.czyr == 1 ? this.zep() : new KryptonColor(50, 50, 55, 255);
            var1.ncd(var22, var17, var13, var17 + var14, var13 + var15, 5.0, 5.0, 5.0, 5.0);
            var50 = this.qkj.size();
            var10000 = new StringBuilder();
            var10002 = new StringBuilder("\ua63b\uca3b\ud83b\uca3b\uc63b\ue83b\uca3b\uc83b\u403b\u503b");
            for (var10001 = 0; var10001 < 10; ++var10001) {
                var113 = var10002.charAt(var10001) - 132 + 175 - 74 - 28;
                var114 = (char)((var113 & 65024) >> 9 | var113 << 7);
                var10002.setCharAt(var10001, (char)((var113 & 65024) >> 9 | var113 << 7));
            }
            var23 = var10000.append(var10002.toString()).append(var50).append(")").toString();
            var24 = var1.yuj(var23);
            var1.gh(var23, (double)(var17 + var14 / 2) - var24 / 2.0, var13 + 8, var19);
            var26 = var11 + 20;
            var27 = var13 + var15 + 10;
            var28 = var9 - 40;
            var29 = 30;
            if (this.czyr == 0) {
                this.af.nv(var1, var26, var27, var28, var29);
            }
            var30 = var11 + 20;
            var31 = this.czyr == 0 ? var27 + var29 + 15 : var27 + 15;
            var32 = var9 - 40;
            var33 = var10 - (var31 - var12) - 75;
            var1.ncd(new KryptonColor(25, 25, 30, 255), var30, var31, var30 + var32, var31 + var33, 5.0, 5.0, 5.0, 5.0);
            var34 = this.czyr == 0 ? this.aey : new ArrayList<E>(this.qkj);
            var35 = this.czyr == 0 ? this.yyo : this.ywf;
            var36 = (int)Math.ceil((double)var34.size() / 11.0);
            var37 = 48;
            var38 = Math.max(0, var36 - 6);
            if (this.czyr == 0) {
                var35 = this.yyo = Math.min(this.yyo, var38);
                var51 = -296899894;
            } else {
                var51 = -1596578860;
            }
            block29: while (true) {
                block48: {
                    switch ((var51 + 1244204905 + 229895005 ^ 160842591) + 1271880057 + 1326390261 - 1858123301) {
                        case 407010712: {
                            var39 = Math.min(var34.size(), 66);
                            var40 = var35 * 11;
                            var41 = Math.min(var40 + var39, var34.size());
                            var42 = var40;
                            var51 = 86369738;
                            break;
                        }
                        case 490937614: {
                            var35 = this.ywf = Math.min(this.ywf, var38);
                            var51 = -296899894;
                            continue block29;
                        }
                        default: {
                            if (var36 <= 6) {
                                var51 = -1915354550;
                                continue block29;
                            }
                            var39 = 6;
                            var40 = var30 + var32 - var39 - 5;
                            var41 = var31 + 5;
                            var42 = var33 - 10;
                            var1.ncd(new KryptonColor(20, 20, 25, 150), var40, var41, var40 + var39, var41 + var42, 3.0, 3.0, 3.0, 3.0);
                            if (var38 <= 0) ** GOTO lbl92
                            var70 = (float)var35 / (float)var38;
                            break block48;
lbl92:
                            // 1 sources

                            var51 = 1910600095;
                        }
                    }
                    block30: while (true) {
                        switch ((var51 + 1920350211 ^ 499570754) - 413916821 + 65762991 - 919020832 - 1213663382) {
                            case -1333868842: {
                                var71 = 0;
                                var80 = new StringBuilder("\uf27a\u137b\uc47a\u137b\u167b\u097b\u177b\uc47a\u177b\u097b\u107b\u097b\u077b\u187b\u097b\u087b");
                                var51 = 170605714;
                                break block29;
                            }
                            case -696504333: {
                                if (var42 >= var41) {
                                    var51 = 704899655;
                                    continue block30;
                                }
                                var54 = (var42 - var40) / 11;
                                var57 = (var42 - var40) % 11;
                                var59 = var30 + 5 + var57 * var37;
                                var46 = var31 + 5 + var54 * var37;
                                var47 = (BlockEntry)var34.get(var42);
                                var48 = this.qkj.contains(var47);
                                var49 = var48 != false ? ColorUtil.ruo(100, 1) : new KryptonColor(35, 35, 40, 255);
                                var1.ncd(var49, var59, var46, var59 + 40, var46 + 40, 4.0, 4.0, 4.0, 4.0);
                                var1.wah(new class_1799((class_1935)var47.mzv().method_8389()), var59, var46, 40, 2.0f);
                                if (var6 >= var59 && var6 <= var59 + 40 && var7 >= var46 && var7 <= var46 + 40) {
                                    var1.fzq(ColorUtil.ruo(200, 1), var59, var46, var59 + 40, var46 + 40, 4.0, 4.0, 4.0, 4.0, 1.0);
                                }
                                var51 = -340964410;
                                while (true) {
                                    switch (((var51 ^ 17173291 ^ 332547885) - 1726138210 ^ 669916469 ^ 1309718536) + 2005186220) {
                                        default: {
                                            ++var42;
                                            var51 = 86369738;
                                            continue block30;
                                        }
                                        case 1928174607: 
                                    }
                                    if (var48) {
                                        var1.gh("\u2713", var59 + 40 - 12, var46 + 2, new KryptonColor(0, 255, 0, 255));
                                    }
                                    var51 = -887460972;
                                }
                            }
                            default: {
                                if (var34.isEmpty()) {
                                    if (this.czyr == 0) {
                                        var71 = 0;
                                        var80 = new StringBuilder("\u01a6\u81b1\u0199\u81b1\u01b0\u81ba\u81b3\u0199\u01ba\u81b1\u81b2\u01b6\u01bb");
                                        var51 = 1392474824;
                                        break block29;
                                    }
                                    var51 = -416986067;
                                    continue block30;
                                }
                                break block47;
                            }
                            case 1706220612: {
                                var70 = 0.0f;
                                break block30;
                            }
                        }
                        break;
                    }
                }
                var43 = var70;
                var44 = Math.max(40.0f, (float)var42 * (6.0f / (float)var36));
                var45 = var41 + (int)(((float)var42 - var44) * var43);
                var1.ncd(this.zep(), var40, var45, var40 + var39, (float)var45 + var44, 3.0, 3.0, 3.0, 3.0);
                var51 = -1915354550;
            }
            block32: while (true) {
                switch ((var51 - 1471066986 - 1718380751 ^ 1874786051) - 1821203960 - 1143917384 - 1680450932) {
                    case -428549416: {
                        var10000 = var80;
                        if (var71 >= 13) {
                            var51 = 260390800;
                            break block32;
                        }
                        var95 = var80.charAt(var71);
                        var132 = (var95 & 65534) >> 1;
                        var96 = ((var95 & 65534) >> 1 | var95 << 15) ^ 224;
                        var133 = ((((var95 & 65534) >> 1 | var95 << 15) ^ 224) & 49152) >> 14;
                        var97 = (char)((((((var132 | var95 << 15) ^ 224) & 49152) >> 14 | (((var95 & 65534) >> 1 | var95 << 15) ^ 224) << 2) ^ 155) - 9);
                        var80.setCharAt(var71, (char)(((var133 | var96 << 2) ^ 155) - 9));
                        ++var71;
                        var51 = 1392474824;
                        continue block32;
                    }
                    default: {
                        var10000 = var80;
                        if (var71 >= 16) {
                            var51 = -666327664;
                            break block32;
                        }
                        var90 = var80.charAt(var71) + 190;
                        var130 = (var90 & 32768) >> 15;
                        var91 = ((var90 & 32768) >> 15 | var90 << 1) - 112;
                        var131 = (((var90 & 32768) >> 15 | var90 << 1) - 112 & 65024) >> 9;
                        var92 = (char)((((var130 | var90 << 1) - 112 & 65024) >> 9 | ((var90 & 32768) >> 15 | var90 << 1) - 112 << 7) - 165);
                        var80.setCharAt(var71, (char)((var131 | var91 << 7) - 165));
                        ++var71;
                        var51 = 170605714;
                        continue block32;
                    }
                }
                break;
            }
            switch ((var51 - 538825302 ^ 948980441 ^ 969127937) + 775826683 + 1137777657 ^ 1971796221) {
                case 365219883: {
                    v0 = var10000.toString();
                    break;
                }
                default: {
                    v0 = var10000.toString();
                }
            }
            var52 = v0;
            var55 = var1.yuj(var52);
            var1.gh(var52, (double)(var30 + var32 / 2) - var55 / 2.0, var31 + var33 / 2 - 10, new KryptonColor(150, 150, 150, 200));
        }
        var53 = var12 + var10 - 40;
        var56 = 100;
        var58 = 30;
        var60 = var11 + var9 - var56 - 20;
        var61 = var60 - var56 - 10;
        var62 = var61 - var56 - 10;
        var74 = this;
        var83 = var1;
        var99 = 0;
        var120 = new StringBuilder("\u7f9e\u769e\u6e1e\u749e");
        block33: while (true) {
            var51 = -352076646;
            while (true) {
                block50: {
                    block49: {
                        switch ((var51 - 1234892146 ^ 1127583036) + 317995589 + 154215176 ^ 1855786204 ^ 1507846833) {
                            default: {
                                var10002 = var120;
                                if (var99 < 4) {
                                    var147 = var120.charAt(var99) - 154 + 124;
                                    var148 = (char)(((var147 & 65408) >> 7 | var147 << 9) - 89 ^ 245);
                                    var120.setCharAt(var99, (char)(((var147 & 65408) >> 7 | var147 << 9) - 89 ^ 245));
                                    ++var99;
                                    continue block33;
                                }
                                var51 = -1586091186;
                                break;
                            }
                            case -435725511: {
                                var10002 = var120;
                                if (var99 >= 6) ** GOTO lbl224
                                var142 = var120.charAt(var99);
                                var166 = (var142 & 64512) >> 10;
                                var143 = ((var142 & 64512) >> 10 | var142 << 6) - 55;
                                var167 = (((var142 & 64512) >> 10 | var142 << 6) - 55 & 61440) >> 12;
                                var142 = (char)(((((var166 | var142 << 6) - 55 & 61440) >> 12 | ((var142 & 64512) >> 10 | var142 << 6) - 55 << 4) ^ 141) + 102);
                                var120.setCharAt(var99, (char)(((var167 | var143 << 4) ^ 141) + 102));
                                ++var99;
                                break block49;
lbl224:
                                // 1 sources

                                var51 = -1044214251;
                                break;
                            }
                            case 553956676: {
                                var10002 = var120;
                                if (var99 >= 9) ** GOTO lbl241
                                var135 = var120.charAt(var99);
                                var10006 = (var135 & 65408) >> 7;
                                var136 = (var135 & 65408) >> 7 | var135 << 9;
                                var163 = (((var135 & 65408) >> 7 | var135 << 9) & 65532) >> 2;
                                var135 = ((var10006 | var135 << 9) & 65532) >> 2 | ((var135 & 65408) >> 7 | var135 << 9) << 14;
                                var10006 = ((var163 | var136 << 14) & 65024) >> 9;
                                var138 = ((var163 | var136 << 14) & 65024) >> 9 | var135 << 7;
                                var165 = ((((var163 | var136 << 14) & 65024) >> 9 | var135 << 7) & 61440) >> 12;
                                var139 = (char)((((var10006 | var135 << 7) & 61440) >> 12 | (((var163 | var136 << 14) & 65024) >> 9 | var135 << 7) << 4) - 237);
                                var120.setCharAt(var99, (char)((var165 | var138 << 4) - 237));
                                ++var99;
                                break block50;
lbl241:
                                // 1 sources

                                var51 = -2084241415;
                            }
                        }
                        switch (((var51 + 1974691936 ^ 1043505338) + 1681993036 ^ 1824504605) - 2116587330 - 1381830633) {
                            case 291388498: {
                                var74.soa(var83, var10002.toString(), this.zep(), var60, var53, var56, var58);
                                var74 = this;
                                var83 = var1;
                                var99 = 0;
                                var120 = new StringBuilder("\ub040\ub9c0\ufd40\ub840\ub8c0\ufec0");
                                break;
                            }
                            case 816947163: {
                                var74.soa(var83, var10002.toString(), KryptonScreen.wce, var61, var53, var56, var58);
                                var74 = this;
                                var83 = var1;
                                var99 = 0;
                                var120 = new StringBuilder("L\u4056\u8054\u8053\uc057\u4043\u804b\u4056\u4056");
                                break block50;
                            }
                            default: {
                                var74.soa(var83, var10002.toString(), new KryptonColor(70, 40, 40, 255), var62, var53, var56, var58);
                                return;
                            }
                        }
                    }
                    var51 = 1068556973;
                    continue;
                }
                var51 = 45117010;
            }
            break;
        }
    }

    public boolean method_25402(class_11909 var1, boolean var2) {
        int var35 = -2105572639;
        int var3 = this.rpx(var1.comp_4798());
        int var4 = this.rpx(var1.comp_4799());
        int var5 = this.rvj();
        int var6 = this.hc();
        int var7 = this.jld;
        int var8 = this.hiqd;
        int var9 = var8 + 40;
        int var10 = 150;
        int var11 = 30;
        int var12 = var7 + 20;
        int var13 = var12 + var10 + 10;
        if (this.dgj(var3, var4, var12, var9, var10, var11)) {
            this.czyr = 0;
            return true;
        }
        var35 = -567389880;
        block19: while (true) {
            switch ((var35 ^ 0x6290E7C3 ^ 0x1B34962D) - 2133453482 - 462157937 - 79666871 - 1728374623) {
                case -1592805515: {
                    if (this.dgj(var3, var4, var13, var9, var10, var11)) {
                        this.czyr = 1;
                        return true;
                    }
                    var35 = -1152875923;
                    continue block19;
                }
            }
            break;
        }
        int var14 = var8 + var6 - 40;
        int var15 = 100;
        int var16 = 30;
        int var17 = var7 + var5 - var15 - 20;
        int var18 = var17 - var15 - 10;
        int var19 = var18 - var15 - 10;
        if (this.dgj(var3, var4, var17, var14, var15, var16)) {
            this.nrn.fwk(new HashSet(this.qkj));
            this.usm.lr.method_1507((class_437)KryptonClient.euq.eag);
            return true;
        }
        var35 = 468770618;
        block20: while (true) {
            switch (var35 + 1423438201 + 2017921261 - 2014608196 - 1273616222 ^ 0x44AD3FF0 ^ 0x21C69FF3) {
                case -1626372315: {
                    if (this.dgj(var3, var4, var19, var14, var15, var16)) {
                        this.qkj.clear();
                        return true;
                    }
                    var35 = -1378956498;
                    continue block20;
                }
                case -746269967: {
                    List<BlockEntry> var10000;
                    int var20 = var9 + var11 + 10;
                    int var21 = var7 + 20;
                    int var22 = this.czyr == 0 ? var20 + 30 + 15 : var20 + 15;
                    int var23 = var5 - 40;
                    int var24 = var6 - (var22 - var8) - 75;
                    if (this.dgj(var3, var4, var21, var22, var23, var24)) {
                        if (this.czyr == 0) {
                            var10000 = this.aey;
                        } else {
                            var35 = -1948643229;
                            switch (((var35 + 314974423 + 1319025375 ^ 0x6172316) + 1360472032 ^ 0x23E4F1E0) - 437251025) {
                                default: {
                                    return super.method_25402(var1, var2);
                                }
                                case 93592382: 
                            }
                            var10000 = new ArrayList<BlockEntry>(this.qkj);
                        }
                    } else {
                        var35 = 1130691058;
                        switch (((var35 + 314974423 + 1319025375 ^ 0x6172316) + 1360472032 ^ 0x23E4F1E0) - 437251025) {
                            default: {
                                return super.method_25402(var1, var2);
                            }
                            case 93592382: 
                        }
                        var10000 = new ArrayList<BlockEntry>(this.qkj);
                    }
                    while (true) {
                        int var33;
                        List<BlockEntry> var25 = var10000;
                        int var26 = this.czyr == 0 ? this.yyo : this.ywf;
                        int var27 = 48;
                        int var28 = var26 * 11;
                        int var29 = var3 - var21 - 5;
                        int var30 = var4 - var22 - 5;
                        int var31 = var29 / var27;
                        int var32 = var30 / var27;
                        if (var31 >= 0 && var31 < 11 && (var33 = var28 + var32 * 11 + var31) >= 0 && var33 < var25.size()) {
                            BlockEntry var34 = var25.get(var33);
                            if (this.qkj.contains(var34)) {
                                this.qkj.remove(var34);
                                var35 = 24053713;
                            } else {
                                var35 = 1037134247;
                            }
                            while (true) {
                                switch (((var35 ^ 0x71C2BFC4 ^ 0x7CDC668A) - 1263392912 ^ 0x8599A54) - 1592298525 + 1722507506) {
                                    default: {
                                        return true;
                                    }
                                    case -174385438: 
                                }
                                this.qkj.add(var34);
                                var35 = 24053713;
                            }
                        }
                        var35 = 1130691058;
                        switch (((var35 + 314974423 + 1319025375 ^ 0x6172316) + 1360472032 ^ 0x23E4F1E0) - 437251025) {
                            default: {
                                return super.method_25402(var1, var2);
                            }
                            case 93592382: 
                        }
                        var10000 = new ArrayList<BlockEntry>(this.qkj);
                    }
                }
            }
            if (this.dgj(var3, var4, var18, var14, var15, var16)) {
                this.usm.lr.method_1507((class_437)KryptonClient.euq.eag);
                return true;
            }
            var35 = -247234718;
        }
    }

    public boolean method_25401(double var1, double var3, double var5, double var7) {
        int var26;
        List<BlockEntry> var10000;
        block16: {
            int var22;
            block17: {
                block14: {
                    block15: {
                        int var18;
                        int var17;
                        var22 = 1416546366;
                        var1 = this.rpx(var1);
                        var3 = this.rpx(var3);
                        int var9 = this.rvj();
                        int var10 = this.hc();
                        int var11 = this.jld;
                        int var12 = this.hiqd;
                        int var13 = var12 + 40;
                        int var14 = var13 + 30 + 10;
                        int var15 = var11 + 20;
                        int var16 = this.czyr == 0 ? var14 + 30 + 15 : var14 + 15;
                        if (!this.dgj(var1, var3, var15, var16, var17 = var9 - 40, var18 = var10 - (var16 - var12) - 75)) break block14;
                        if (this.czyr != 0) break block15;
                        var10000 = this.aey;
                        break block16;
                    }
                    var22 = 556153069;
                    break block17;
                }
                var22 = -382401615;
            }
            switch ((var22 + 177962077 ^ 0x347086F9) - 2095006829 ^ 0x36FC4947 ^ 0x7FD11823 ^ 0x465AFD7A) {
                default: {
                    var10000 = new ArrayList<BlockEntry>(this.qkj);
                    break;
                }
                case 1169649300: {
                    return super.method_25401(var1, var3, var5, var7);
                }
            }
        }
        List<BlockEntry> var19 = var10000;
        int var20 = (int)Math.ceil((double)var19.size() / 11.0);
        int var21 = Math.max(0, var20 - 6);
        if (this.czyr == 0) {
            if (var7 > 0.0) {
                this.yyo = Math.max(0, this.yyo - 1);
                var26 = 495585336;
            } else {
                var26 = 1097647441;
            }
        } else {
            var26 = 1520200807;
        }
        block8: while (true) {
            switch ((var26 + 1350350662 ^ 0xF74F95C) - 1692831684 + 1676851750 - 2091311107 + 2109925633) {
                case -1631209173: {
                    if (!(var7 < 0.0)) break;
                    this.yyo = Math.min(var21, this.yyo + 1);
                    break;
                }
                case -1533669807: {
                    if (!(var7 > 0.0)) {
                        var26 = 248603047;
                        continue block8;
                    }
                    this.ywf = Math.max(0, this.ywf - 1);
                    break;
                }
                default: {
                    if (!(var7 < 0.0)) break;
                    this.ywf = Math.min(var21, this.ywf + 1);
                    break;
                }
                case 1637513602: {
                    return true;
                }
            }
            var26 = 495585336;
        }
    }

    public boolean method_25404(class_11908 var1) {
        int var2 = 253787771;
        if (var1.method_74228() == 256) {
            this.nrn.fwk(new HashSet(this.qkj));
            this.usm.lr.method_1507((class_437)KryptonClient.euq.eag);
            return true;
        }
        var2 = 1656288712;
        block4: while (true) {
            switch ((var2 - 731818713 - 408794783 + 1966736330 - 395491764 ^ 0x358935B1) + 1625802945) {
                case -2120781373: {
                    return super.method_25404(var1);
                }
                default: {
                    if (var1.method_74228() == 257) {
                        this.nrn.fwk(new HashSet(this.qkj));
                        this.usm.lr.method_1507((class_437)KryptonClient.euq.eag);
                        return true;
                    }
                    var2 = -75779051;
                    continue block4;
                }
                case -1429031784: 
            }
            if (this.czyr == 0 && this.af.dg(var1)) {
                return true;
            }
            var2 = -206401282;
        }
    }

    public boolean method_25400(class_11905 var1) {
        return this.czyr == 0 ? this.af.wto(var1) : true;
    }

    public void zchs() {
        if (this.af.tl().isEmpty()) {
            this.aey = new ArrayList<BlockEntry>(this.fqk);
        } else {
            String var1 = this.af.tl().toLowerCase();
            this.aey = this.fqk.stream().filter(var1x -> var1x.ddb().toLowerCase().contains(var1)).collect(Collectors.toList());
        }
        this.yyo = 0;
    }
}

