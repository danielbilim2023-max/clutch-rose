/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1657
 *  net.minecraft.class_1707
 *  net.minecraft.class_1713
 *  net.minecraft.class_1802
 *  net.minecraft.class_304
 *  net.minecraft.class_3675$class_306
 *  net.minecraft.class_3675$class_307
 */
package kr;

import dev.krypton.nativ.Loader;
import kr.DropperMode;
import kr.EnumSetting;
import kr.EventHandler;
import kr.ItemSetting;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.Setting;
import kr.WorldTickEvent;
import net.minecraft.class_1657;
import net.minecraft.class_1707;
import net.minecraft.class_1713;
import net.minecraft.class_1802;
import net.minecraft.class_304;
import net.minecraft.class_3675;

public class ItemDropper
extends Module {
    public EnumSetting jw;
    public ItemSetting hi;
    public NumberSetting iv;
    public NumberSetting iub;
    public NumberSetting jk;
    public int hb;
    public int nyn;
    public boolean ax;

    /*
     * Unable to fully structure code
     */
    public ItemDropper() {
        super("", "", -1, ModuleCategory.DONUT);
        var1 = 2141434171;
        var10002 = new StringBuilder("Do`h\u001b?mjkk`m");
        for (var10001 = 0; var10001 < 12; ++var10001) {
            var10002.setCharAt(var10001, (char)(var10002.charAt(var10001) - 100 + 224 - 55 + 12 - 76));
        }
        var5 = var10002.toString();
        var33 = new StringBuilder("\u868a\u8690\u0690\u869d\u869c\u869a\u0690\u869e\u869b\u869a\u069c\u069c\u8696\u067a\u0698\u0693\u869d\u0692\u8693\u067a\u869b\u069e\u869d\u8693\u8698\u069d\u067a\u869e\u0690\u8698\u869c\u8693\u067a\u0699\u0693\u869d\u869c\u067a\u8693\u0692\u869a\u8691\u069d\u8698\u0693");
        for (var18 = 0; var18 < 45; ++var18) {
            var62 = var33.charAt(var18);
            var10006 = (var62 & 65528) >> 3;
            var63 = ((var62 & 65528) >> 3 | var62 << 13) - 104 - 100;
            var110 = (((var62 & 65528) >> 3 | var62 << 13) - 104 - 100 & 61440) >> 12;
            var62 = (char)((((var10006 | var62 << 13) - 104 - 100 & 61440) >> 12 | ((var62 & 65528) >> 3 | var62 << 13) - 104 - 100 << 4) ^ 20);
            var33.setCharAt(var18, (char)((var110 | var63 << 4) ^ 20));
        }
        this.name = var5;
        this.description = var33.toString();
        var10002 = new StringBuilder("\u8031\u8020%\u8025");
        for (var10001 = 0; var10001 < 4; ++var10001) {
            var36 = var10002.charAt(var10001) ^ '\u0001';
            var39 = (char)(((((((var36 & 65472) >> 6 | var36 << 10) & 57344) >> 13 | ((var36 & 65472) >> 6 | var36 << 10) << 3) & 61440) >> 12 | ((((var36 & 65472) >> 6 | var36 << 10) & 57344) >> 13 | ((var36 & 65472) >> 6 | var36 << 10) << 3) << 4) ^ 44);
            var10002.setCharAt(var10001, (char)(((((((var36 & 65472) >> 6 | var36 << 10) & 57344) >> 13 | ((var36 & 65472) >> 6 | var36 << 10) << 3) & 61440) >> 12 | ((((var36 & 65472) >> 6 | var36 << 10) & 57344) >> 13 | ((var36 & 65472) >> 6 | var36 << 10) << 3) << 4) ^ 44));
        }
        this.jw = new EnumSetting<DropperMode>(var10002.toString(), DropperMode.ar, DropperMode.class);
        var10002 = new StringBuilder("\u03c0\u0d70\u0c00\u0d80");
        for (var10001 = 0; var10001 < 4; ++var10001) {
            var42 = var10002.charAt(var10001);
            var96 = (var42 & 65532) >> 2;
            var43 = (var42 & 65532) >> 2 | var42 << 14;
            var97 = (((var42 & 65532) >> 2 | var42 << 14) & 65532) >> 2;
            var44 = (char)(((((var96 | var42 << 14) & 65532) >> 2 | ((var42 & 65532) >> 2 | var42 << 14) << 14) ^ 76) - 140 + 101);
            var10002.setCharAt(var10001, (char)(((var97 | var43 << 14) ^ 76) - 140 + 101));
        }
        this.hi = new ItemSetting(var10002.toString(), class_1802.field_8606);
        var10000 = this;
        var10002 = new StringBuilder("\uf006\ub005\u1004\u7005\u700b\uf006\ud002\uf003\u5003\u5006");
        for (var10001 = 0; var10001 < 10; ++var10001) {
            var47 = var10002.charAt(var10001);
            var50 = (char)(((((((var47 & 65528) >> 3 | var47 << 13) & 65408) >> 7 | ((var47 & 65528) >> 3 | var47 << 13) << 9) - 180 & 65528) >> 3 | ((((var47 & 65528) >> 3 | var47 << 13) & 65408) >> 7 | ((var47 & 65528) >> 3 | var47 << 13) << 9) - 180 << 13) ^ 101);
            var10002.setCharAt(var10001, (char)(((((((var47 & 65528) >> 3 | var47 << 13) & 65408) >> 7 | ((var47 & 65528) >> 3 | var47 << 13) << 9) - 180 & 65528) >> 3 | ((((var47 & 65528) >> 3 | var47 << 13) & 65408) >> 7 | ((var47 & 65528) >> 3 | var47 << 13) << 9) - 180 << 13) ^ 101));
        }
        var12 = new NumberSetting(var10002.toString(), 0.0, 120.0, 30.0, 1.0);
        var26 = 0;
        var33 = new StringBuilder("\u4d98\u6a98\u7298\u2598\u6a98\u6398\u7198\u6098\u6b98\u2598\u6c98\u7198\u2598\u7698\u6d98\u6a98\u7098\u6998\u6198\u2598\u7698\u7198\u6498\u7798\u7198\u2598\u6198\u7798\u6a98\u7598\u7598\u6c98\u6b98\u6298\u2598\u6c98\u7198\u6098\u6898\u7698\u2598\u6c98\u6b98\u2598\u6898\u6c98\u6b98\u7098\u7198\u6098\u7698");
        block13: while (true) {
            var1 = 1805117376;
            while (true) {
                block18: {
                    block19: {
                        switch ((var1 + 1354965381 + 1025834531 - 396526183 ^ 1817693714) - 2029683714 + 1872213883) {
                            default: {
                                var10002 = var33;
                                if (var26 < 51) {
                                    var86 = var33.charAt(var26);
                                    var115 = (var86 & 65504) >> 5;
                                    var87 = (var86 & 65504) >> 5 | var86 << 11;
                                    var116 = (((var86 & 65504) >> 5 | var86 << 11) & 49152) >> 14;
                                    var86 = (((var115 | var86 << 11) & 49152) >> 14 | ((var86 & 65504) >> 5 | var86 << 11) << 2) ^ 179;
                                    var115 = (((var116 | var87 << 2) ^ 179) & 63488) >> 11;
                                    var89 = (((var116 | var87 << 2) ^ 179) & 63488) >> 11 | var86 << 5;
                                    var118 = (((((var116 | var87 << 2) ^ 179) & 63488) >> 11 | var86 << 5) & 64512) >> 10;
                                    var90 = (char)(((var115 | var86 << 5) & 64512) >> 10 | ((((var116 | var87 << 2) ^ 179) & 63488) >> 11 | var86 << 5) << 6);
                                    var33.setCharAt(var26, (char)(var118 | var89 << 6));
                                    ++var26;
                                    continue block13;
                                }
                                var1 = 257312806;
                                break;
                            }
                            case -1028526498: {
                                var10002 = var33;
                                if (var26 >= 44) ** GOTO lbl75
                                var79 = var33.charAt(var26);
                                var82 = (char)(((((((var79 & 65520) >> 4 | var79 << 12) & 32768) >> 15 | ((var79 & 65520) >> 4 | var79 << 12) << 1) & 32768) >> 15 | ((((var79 & 65520) >> 4 | var79 << 12) & 32768) >> 15 | ((var79 & 65520) >> 4 | var79 << 12) << 1) << 1) + 101 - 61);
                                var33.setCharAt(var26, (char)(((((((var79 & 65520) >> 4 | var79 << 12) & 32768) >> 15 | ((var79 & 65520) >> 4 | var79 << 12) << 1) & 32768) >> 15 | ((((var79 & 65520) >> 4 | var79 << 12) & 32768) >> 15 | ((var79 & 65520) >> 4 | var79 << 12) << 1) << 1) + 101 - 61));
                                ++var26;
                                break block18;
lbl75:
                                // 1 sources

                                var1 = -1750654793;
                                break;
                            }
                            case -297424258: {
                                var10002 = var33;
                                if (var26 >= 40) ** GOTO lbl85
                                var75 = (var33.charAt(var26) + 174 + 49 ^ 54) + 206;
                                var76 = (char)((var75 & 63488) >> 11 | var75 << 5);
                                var33.setCharAt(var26, (char)((var75 & 63488) >> 11 | var75 << 5));
                                ++var26;
                                break block19;
lbl85:
                                // 1 sources

                                var1 = 1007415606;
                            }
                        }
                        switch ((var1 + 213745867 + 368077957 ^ 480439830) + 869093574 - 495936602 ^ 2141749527) {
                            default: {
                                var10000.iub = var12.oih(var10002.toString());
                                var10000 = this;
                                var10002 = new StringBuilder("\u81fe\u6fff\u73ff\u77ff\ue1fe\u8bfe\u53ff\u7fff\u49ff\u6bff\u71ff\ue1fe\ua9fe\u77ff\u79ff\u6fff\u5fff");
                                for (var10001 = 0; var10001 < 17; ++var10001) {
                                    var59 = var10002.charAt(var10001);
                                    var60 = (char)((((var59 & 65024) >> 9 | var59 << 7) ^ 51) - 4 + 93 + 132);
                                    var10002.setCharAt(var10001, (char)((((var59 & 65024) >> 9 | var59 << 7) ^ 51) - 4 + 93 + 132));
                                }
                                var12 = new NumberSetting(var10002.toString(), 20.0, 120.0, 40.0, 1.0);
                                var26 = 0;
                                var33 = new StringBuilder("\u3e23\u7624\ub624\ufe26\u7624\u2e24\u9e24\u2624\u6e24\ufe26\u4624\u9e24\ufe26\u9624\u3e24\u7624\ua624\u5e24\u1e24\ufe26\u9624\ub624\u4624\u9e24\u1624\u3e24\ufe26\u7e24\u0624\u3624\u2624\u9624\ufe26\u4624\u6e24\ufe26\u9e24\u4624\u1624\u5624");
                                break;
                            }
                            case 670146027: {
                                var10000.jk = var12.oih(var10002.toString());
                                this.addSettings(new Setting[]{this.jw, this.hi, this.iv, this.iub, this.jk});
                                return;
                            }
                            case 994854619: {
                                var10000.iv = var12.oih(var10002.toString());
                                var10000 = this;
                                var10002 = new StringBuilder("\u0123\u0114\u010e\u0110\u00d3\u0134\u0108\u0106\u0100\u0105\u00ff");
                                for (var10001 = 0; var10001 < 11; ++var10001) {
                                    var10002.setCharAt(var10001, (char)(var10002.charAt(var10001) - 53 ^ 226 ^ 183 ^ 44 ^ 199));
                                }
                                var12 = new NumberSetting(var10002.toString(), 1.0, 10.0, 2.0, 1.0);
                                var26 = 0;
                                var33 = new StringBuilder("\u0080\u011c\u013c\uffe3\u0114\u00e4\u0118\u0144\uffe3\u0120\u00e4\u00fc\u00f4\u012c\uffe3\u012c\u0100\u011c\u0134\u0110\u00f0\uffe3\u0104\u0130\uffe3\u00f0\u0128\u011c\u0120\uffe3\u00e8\u00f4\u00f8\u011c\u0128\u00f4\uffe3\u013c\u00e4\u0104\u0130\u0104\u0118\u00fc");
                                break block18;
                            }
                        }
                    }
                    var1 = 632953814;
                    continue;
                }
                var1 = 704501686;
            }
            break;
        }
    }

    @Override
    public native void onEnable();

    @Override
    public void onDisable() {
        super.onDisable();
    }

    /*
     * Unable to fully structure code
     */
    @EventHandler
    public void gd(WorldTickEvent var1) {
        block73: {
            block72: {
                var5 = -953522705;
                if (this.hb <= 0) break block72;
                --this.hb;
                break block73;
            }
            var5 = -1078428020;
            block39: while (true) {
                switch ((var5 - 446213127 + 874894621 ^ 72059849) - 1159666702 + 737671924 + 489277372) {
                    case -518991091: {
                        if (this.mc.field_1724 == null) {
                            return;
                        }
                        var5 = 1371380703;
                        continue block39;
                    }
                    case -290850442: {
                        var6 = true;
                        var8 = 0;
                        var4 = 0;
                        block40: while (true) {
                            var5 = 1100759762;
                            block41: while (true) {
                                switch (((var5 ^ 1261251470) - 1207713669 - 1117297918 ^ 408386966) + 1785774852 ^ 1109863980) {
                                    case -2115384300: {
                                        return;
                                    }
                                    case -821409982: {
                                        ++var4;
                                        continue block40;
                                    }
                                    case -12425584: {
                                        if (var8 != 45) {
                                            var6 = false;
                                        }
                                        var5 = 452919693;
                                        continue block41;
                                    }
                                    case 201186614: {
                                        if (!var6) {
                                            var5 = -848144278;
                                            continue block41;
                                        }
                                        this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, 50, 1, class_1713.field_7795, (class_1657)this.mc.field_1724);
                                        this.ax = true;
                                        this.hb = this.jk.fzg();
                                        ++this.nyn;
                                        ** GOTO lbl76
                                    }
                                    case 204047319: {
                                        if (!this.ax) {
                                            var5 = -662458742;
                                            continue block41;
                                        }
                                        this.ax = false;
                                        this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, 53, 0, class_1713.field_7790, (class_1657)this.mc.field_1724);
                                        this.hb = 20;
                                        ** GOTO lbl76
                                    }
                                    case 966309431: {
                                        if (this.nyn != 0) {
                                            this.nyn = 0;
                                            this.hb = this.jk.fzg();
                                            return;
                                        }
                                        var5 = 1957500810;
                                        continue block41;
                                    }
                                    case 1083939455: {
                                        if (var4 < 45) {
                                            if (!this.mc.field_1724.field_7512.method_7611(var4).method_7677().method_31574(this.hi.lpw())) {
                                                var5 = 488989795;
                                                continue block41;
                                            }
                                            ++var8;
                                            break;
                                        }
                                        ** GOTO lbl74
                                    }
                                    case 1426836279: {
                                        this.mc.field_1724.method_7346();
                                        this.hb = 1200 * this.iv.fzg();
                                        ** GOTO lbl76
                                    }
                                    default: {
                                        if (this.mc.field_1724.field_7512.method_7611(var4).method_7677().method_7960()) break;
                                        var6 = false;
                                        ** GOTO lbl74
                                    }
                                }
                                var5 = -1901227023;
                                continue;
lbl74:
                                // 2 sources

                                var5 = -1642725569;
                                continue;
lbl76:
                                // 3 sources

                                var5 = -2135747413;
                            }
                            break;
                        }
                    }
                    case -23563172: {
                        if (!this.mc.field_1724.field_7512.method_7611(48).method_7677().method_31574(class_1802.field_8695)) {
                            this.mc.field_1724.method_7346();
                            this.hb = 20;
                            return;
                        }
                        var5 = -195686863;
                        continue block39;
                    }
                    case 229335856: {
                        if (this.nyn >= this.iub.fzg()) {
                            this.nyn = 0;
                            this.mc.field_1724.method_7346();
                            this.hb = 1200 * this.iv.fzg();
                            return;
                        }
                        var5 = -715149305;
                        continue block39;
                    }
                    case 914923417: {
                        var7_6 = this.mc.field_1724.field_7512;
                        if (!(var7_6 instanceof class_1707)) {
                            var15 = this.mc.method_1562();
                            var17 = false;
                            var21 = new StringBuilder("order");
                            var15.method_45730("order");
                            this.hb = 20;
                            return;
                        }
                        var2 = (class_1707)var7_6;
                        var5 = 1978698577;
                        block42: while (true) {
                            switch ((var5 + 2039250537 - 1837306596 - 533351203 ^ 1720056827) - 642528512 ^ 1677464091) {
                                case -1156251029: {
                                    var10000 = this.mc.field_1755.method_25440().getString();
                                    var10001 = 0;
                                    var10002 = new StringBuilder("\uc100\u0701\u0901\u6701\ubf00\udd00\u1b01\u0701\u0101\u1b01");
                                    var5 = -144172323;
                                    break;
                                }
                                case -1113454253: {
                                    if (var2.method_17388() == 6) {
                                        if (var2.method_7611(49).method_7677().method_31574(class_1802.field_8895)) {
                                            this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, 51, 0, class_1713.field_7790, (class_1657)this.mc.field_1724);
                                            this.hb = 20;
                                            return;
                                        }
                                        var5 = -841358333;
                                        continue block42;
                                    }
                                    var5 = 202753763;
                                    continue block42;
                                }
                                case -710092667: {
                                    var7 = 0;
                                    var5 = -1637895327;
                                    ** GOTO lbl191
                                }
                                case -457591197: {
                                    var10000 = this.mc.field_1755.method_25440().getString();
                                    var10001 = 0;
                                    var10002 = new StringBuilder("\ua955\u9355\u8d55\u8e55\ue055\ub355\u8e55\u9c55\u9d55\u8e55\u8f55");
                                    var5 = 2005339460;
                                    break;
                                }
                                case 460912037: {
                                    if (var2.method_17388() != 3) {
                                        return;
                                    }
                                    if (this.mc.field_1755 == null) {
                                        return;
                                    }
                                    var5 = -556465631;
                                    continue block42;
                                }
                                default: {
                                    this.hb = 200;
                                    return;
                                }
                                case 960278603: {
                                    if (var2.method_7611(15).method_7677().method_31574(class_1802.field_8106)) {
                                        this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, 15, 0, class_1713.field_7790, (class_1657)this.mc.field_1724);
                                        this.hb = 20;
                                        return;
                                    }
                                    ** GOTO lbl235
                                }
                            }
                            block43: while (true) {
                                switch ((var5 ^ 1754070225) - 251332149 + 1393264611 + 612915923 + 2026679869 - 1591532842) {
                                    case -1584095447: {
                                        var16 = var10002;
                                        if (var10001 < 11) {
                                            var29 = var10002.charAt(var10001) + 107;
                                            var48 = (var29 & 65528) >> 3;
                                            var30 = ((var29 & 65528) >> 3 | var29 << 13) - 88;
                                            var49 = (((var29 & 65528) >> 3 | var29 << 13) - 88 & 65504) >> 5;
                                            var31 = (char)((((var48 | var29 << 13) - 88 & 65504) >> 5 | ((var29 & 65528) >> 3 | var29 << 13) - 88 << 11) ^ 254);
                                            var10002.setCharAt(var10001, (char)((var49 | var30 << 11) ^ 254));
                                            ++var10001;
                                            var5 = 2005339460;
                                            continue block43;
                                        }
                                        var5 = -1931284367;
                                        break block43;
                                    }
                                    default: {
                                        var16 = var10002;
                                        if (var10001 < 10) {
                                            var23 = var10002.charAt(var10001);
                                            var26 = (char)(((((((var23 & 61440) >> 12 | var23 << 4) & 63488) >> 11 | ((var23 & 61440) >> 12 | var23 << 4) << 5) ^ 72) - 182 & 65532) >> 2 | (((((var23 & 61440) >> 12 | var23 << 4) & 63488) >> 11 | ((var23 & 61440) >> 12 | var23 << 4) << 5) ^ 72) - 182 << 14);
                                            var10002.setCharAt(var10001, (char)(((((((var23 & 61440) >> 12 | var23 << 4) & 63488) >> 11 | ((var23 & 61440) >> 12 | var23 << 4) << 5) ^ 72) - 182 & 65532) >> 2 | (((((var23 & 61440) >> 12 | var23 << 4) & 63488) >> 11 | ((var23 & 61440) >> 12 | var23 << 4) << 5) ^ 72) - 182 << 14));
                                            ++var10001;
                                            var5 = -144172323;
                                            continue block43;
                                        }
                                        var5 = 975033494;
                                    }
                                }
                                break;
                            }
                            switch (((var5 ^ 271518048) - 607275814 + 717007669 ^ 756686853 ^ 2116474519) + 1489886939) {
                                case -1135630478: {
                                    if (var10000.contains(var16.toString())) {
                                        if (var2.method_7611(13).method_7677().method_31574(class_1802.field_8106)) {
                                            this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, 13, 0, class_1713.field_7790, (class_1657)this.mc.field_1724);
                                            this.hb = 20;
                                            return;
                                        }
                                        var5 = -79033271;
                                        continue block42;
                                    }
                                    ** GOTO lbl235
                                }
                                default: {
                                    if (!var10000.contains(var16.toString())) {
                                        var5 = -1385062871;
                                        continue block42;
                                    }
                                    var7 = 0;
                                    var5 = 1987706766;
                                    break;
                                }
                            }
lbl191:
                            // 2 sources

                            block44: while (true) {
                                switch (((var5 - 2057942524 ^ 1947821517 ^ 2064472629) - 1476026268 ^ 1408189050) + 168643367) {
                                    case -1856672606: {
                                        if (var7 < 45) {
                                            if (var2.method_7611(var7).method_7677().method_31574(this.hi.lpw())) {
                                                this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, 52, 0, class_1713.field_7790, (class_1657)this.mc.field_1724);
                                                if (this.nyn >= this.iub.fzg()) {
                                                    this.nyn = 0;
                                                    this.hb = 1200 * this.iv.fzg();
                                                    return;
                                                }
                                                var5 = -1040403831;
                                                continue block44;
                                            }
                                            var5 = -1031911020;
                                            continue block44;
                                        }
                                        var5 = -863023521;
                                        continue block44;
                                    }
                                    case -1388946971: {
                                        ++var7;
                                        var5 = -1637895327;
                                        continue block44;
                                    }
                                    case -1380946742: {
                                        this.hb = this.jk.fzg();
                                        return;
                                    }
                                    case -650993701: {
                                        if (var7 < 26) {
                                            if (var2.method_7611(var7).method_7677().method_31574(this.hi.lpw())) {
                                                this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, var7, 0, class_1713.field_7790, (class_1657)this.mc.field_1724);
                                                this.hb = 20;
                                                return;
                                            }
                                            var5 = -2002588544;
                                            continue block44;
                                        }
                                        var5 = 510069325;
                                        continue block44;
                                    }
                                    case 53163713: {
                                        ++var7;
                                        var5 = 1987706766;
                                        continue block44;
                                    }
                                    case 290298270: {
                                        this.hb = 200;
                                        return;
                                    }
                                }
                                break;
                            }
                            this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, 53, 0, class_1713.field_7790, (class_1657)this.mc.field_1724);
                            ++this.nyn;
                            this.hb = this.jk.fzg();
                            return;
lbl235:
                            // 2 sources

                            var5 = -644981805;
                        }
                    }
                }
                if (this.jw.zke(DropperMode.ar)) {
                    if (!(this.mc.field_1724.field_7512 instanceof class_1707)) {
                        class_304.method_1420((class_3675.class_306)class_3675.class_307.field_1672.method_1447(1));
                        this.hb = 20;
                        return;
                    }
                    var5 = -447668899;
                    continue;
                }
                var5 = 490818088;
            }
        }
    }

    public static native void guard();

    static {
        Loader.init(ItemDropper.class);
    }
}

