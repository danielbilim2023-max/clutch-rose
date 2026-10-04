/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1657
 *  net.minecraft.class_1707
 *  net.minecraft.class_1713
 *  net.minecraft.class_1792
 *  net.minecraft.class_1792$class_9635
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_1836
 *  net.minecraft.class_1937
 *  net.minecraft.class_2561
 *  net.minecraft.class_437
 *  net.minecraft.class_490
 */
package kr;

import dev.krypton.nativ.Loader;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kr.EnumSetting;
import kr.EventHandler;
import kr.ItemSetting;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.ShopMode;
import kr.WorldTickEvent;
import net.minecraft.class_1657;
import net.minecraft.class_1707;
import net.minecraft.class_1713;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1836;
import net.minecraft.class_1937;
import net.minecraft.class_2561;
import net.minecraft.class_437;
import net.minecraft.class_490;

public class AutoShop
extends Module {
    public static Map tf = new LinkedHashMap();
    public static List pv = List.copyOf(tf.keySet());
    public ItemSetting mr;
    public EnumSetting fz;
    public NumberSetting qv;
    public NumberSetting wb;
    public NumberSetting iv;
    public int hb;
    public int th;
    public boolean nh;
    public boolean is;
    public boolean ho;
    public int ua;
    public int ff;

    /*
     * Enabled aggressive block sorting
     */
    public AutoShop() {
        super("", "", -1, ModuleCategory.DONUT);
        int var10001;
        int var1 = -2118235510;
        StringBuilder var10002 = new StringBuilder("\u032f\u04cf\u04d7\u049f\u0237\u03bf\u0477\u049f\u04b7");
        for (var10001 = 0; var10001 < 9; ++var10001) {
            int var32 = var10002.charAt(var10001) - 253;
            int var10005 = (var32 & 0xFFFF) >> 0;
            int var33 = (((var32 & 0xFFFF) >> 0 | var32 << 16) ^ 9) - 51;
            int var103 = ((((var32 & 0xFFFF) >> 0 | var32 << 16) ^ 9) - 51 & 0xFFF8) >> 3;
            char var34 = (char)((((var10005 | var32 << 16) ^ 9) - 51 & 0xFFF8) >> 3 | (((var32 & 0xFFFF) >> 0 | var32 << 16) ^ 9) - 51 << 13);
            var10002.setCharAt(var10001, (char)(var103 | var33 << 13));
        }
        String var5 = var10002.toString();
        StringBuilder var36 = new StringBuilder("\u83a4\ueba4\ue9a4\udfa4\udba4\uc3a4\ue9a4\ud3a4\uc7a4\uc3a4\ud9a4\ud9a4\uf3a4\u41a4\uc5a4\ueba4\uf3a4\ue7a4\u41a4\uc7a4\ud1a4\udfa4\ue7a4\ucba4\udda4\u41a4\ud3a4\ue9a4\ucba4\udba4\u41a4\ucda4\ue5a4\udfa4\udba4\u41a4\u5fa4\ue7a4\ud1a4\udfa4\ue1a4");
        for (int var18 = 0; var18 < 41; ++var18) {
            int var71 = var36.charAt(var18);
            int var10006 = (var71 & 0xFFFC) >> 2;
            int var72 = ((var71 & 0xFFFC) >> 2 | var71 << 14) ^ 0x69;
            int var125 = ((((var71 & 0xFFFC) >> 2 | var71 << 14) ^ 0x69) & 0xFFFC) >> 2;
            var71 = (((var10006 | var71 << 14) ^ 0x69) & 0xFFFC) >> 2 | (((var71 & 0xFFFC) >> 2 | var71 << 14) ^ 0x69) << 14;
            var10006 = ((var125 | var72 << 14) & 0xF000) >> 12;
            int var74 = ((var125 | var72 << 14) & 0xF000) >> 12 | var71 << 4;
            int var127 = ((((var125 | var72 << 14) & 0xF000) >> 12 | var71 << 4) & 0xFE00) >> 9;
            char var75 = (char)(((var10006 | var71 << 4) & 0xFE00) >> 9 | (((var125 | var72 << 14) & 0xF000) >> 12 | var71 << 4) << 7);
            var36.setCharAt(var18, (char)(var127 | var74 << 7));
        }
        this.name = var5;
        this.description = var36.toString();
        var10002 = new StringBuilder("\ue06d\u4073\u6071\u6072");
        for (var10001 = 0; var10001 < 4; ++var10001) {
            int var39 = var10002.charAt(var10001) - 84;
            char var42 = (char)(((((((var39 & 0xC000) >> 14 | var39 << 2) & 0xFFC0) >> 6 | ((var39 & 0xC000) >> 14 | var39 << 2) << 10) & 0xFE00) >> 9 | ((((var39 & 0xC000) >> 14 | var39 << 2) & 0xFFC0) >> 6 | ((var39 & 0xC000) >> 14 | var39 << 2) << 10) << 7) - 134);
            var10002.setCharAt(var10001, (char)(((((((var39 & 0xC000) >> 14 | var39 << 2) & 0xFFC0) >> 6 | ((var39 & 0xC000) >> 14 | var39 << 2) << 10) & 0xFE00) >> 9 | ((((var39 & 0xC000) >> 14 | var39 << 2) & 0xFFC0) >> 6 | ((var39 & 0xC000) >> 14 | var39 << 2) << 10) << 7) - 134));
        }
        this.mr = new ItemSetting(var10002.toString(), class_1802.field_8545, pv);
        var10002 = new StringBuilder("\ucf3e\udf40\u4f41\u3f41");
        for (var10001 = 0; var10001 < 4; ++var10001) {
            int var45 = var10002.charAt(var10001) + 192;
            int var111 = (var45 & 0xFFFC) >> 2;
            int var46 = (var45 & 0xFFFC) >> 2 | var45 << 14;
            int var112 = (((var45 & 0xFFFC) >> 2 | var45 << 14) & 0xFC00) >> 10;
            char var47 = (char)((((var111 | var45 << 14) & 0xFC00) >> 10 | ((var45 & 0xFFFC) >> 2 | var45 << 14) << 6) + 212 ^ 0x8D);
            var10002.setCharAt(var10001, (char)((var112 | var46 << 6) + 212 ^ 0x8D));
        }
        this.fz = new EnumSetting<ShopMode>(var10002.toString(), ShopMode.hxt, ShopMode.class);
        AutoShop var10000 = this;
        var10002 = new StringBuilder("\u0829\u05e9\u0609\u0569\u0619\u0579");
        for (var10001 = 0; var10001 < 6; ++var10001) {
            char var50 = var10002.charAt(var10001);
            char var53 = (char)(((((((var50 & 0xFFFF) >> 0 | var50 << 16) - 169 & 0xC000) >> 14 | ((var50 & 0xFFFF) >> 0 | var50 << 16) - 169 << 2) & 0xFFC0) >> 6 | ((((var50 & 0xFFFF) >> 0 | var50 << 16) - 169 & 0xC000) >> 14 | ((var50 & 0xFFFF) >> 0 | var50 << 16) - 169 << 2) << 10) ^ 0x39);
            var10002.setCharAt(var10001, (char)(((((((var50 & 0xFFFF) >> 0 | var50 << 16) - 169 & 0xC000) >> 14 | ((var50 & 0xFFFF) >> 0 | var50 << 16) - 169 << 2) & 0xFFC0) >> 6 | ((((var50 & 0xFFFF) >> 0 | var50 << 16) - 169 & 0xC000) >> 14 | ((var50 & 0xFFFF) >> 0 | var50 << 16) - 169 << 2) << 10) ^ 0x39));
        }
        NumberSetting var12 = new NumberSetting(var10002.toString(), 1.0, 36.0, 36.0, 1.0);
        int var26 = 0;
        var36 = new StringBuilder("\u0000\uffe9Q\uffb8\uffeb\ufff7\uffeaO\uffb8UT\ufff7\uffe5\uffedU\uffb8\uffe9\uffe2\uffb8\u0012\u0014\uffb8T\uffe9\uffb8\ufff6SO\uffb8\ufff6\uffe3\uffe2\uffe9\uffe6\uffe3\uffb8\uffe5\uffec\uffe3\ufff7\uffe6\uffdf\uffea\uffe1\uffb8\uffa0\uffe3\uffaa\uffe1\uffaa\uffb8\uffa6\u0010\uffb8\u001b\uffb8\u0012\u0014P\uffa6\u0010\uff9f");
        block13: while (true) {
            var1 = 268627963;
            while (true) {
                block22: {
                    block23: {
                        switch ((var1 - 1115505965 + 2115860205 + 45976818 - 1498097647 ^ 0x66B1B72D) + 2013584720) {
                            case -1134043501: {
                                var10002 = var36;
                                if (var26 < 30) {
                                    int var99 = var36.charAt(var26) + 12;
                                    int var131 = (var99 & 0xE000) >> 13;
                                    int var100 = (((var99 & 0xE000) >> 13 | var99 << 3) ^ 0xC3) + 39;
                                    int var132 = ((((var99 & 0xE000) >> 13 | var99 << 3) ^ 0xC3) + 39 & 0xFFF8) >> 3;
                                    char var101 = (char)((((var131 | var99 << 3) ^ 0xC3) + 39 & 0xFFF8) >> 3 | (((var99 & 0xE000) >> 13 | var99 << 3) ^ 0xC3) + 39 << 13);
                                    var36.setCharAt(var26, (char)(var132 | var100 << 13));
                                    ++var26;
                                    break block22;
                                } else {
                                    var1 = -812587779;
                                    break;
                                }
                            }
                            default: {
                                var10002 = var36;
                                if (var26 < 28) {
                                    int var90 = var36.charAt(var26) - 140 - 207 + 52;
                                    int var129 = (var90 & 0xFF80) >> 7;
                                    int var91 = (var90 & 0xFF80) >> 7 | var90 << 9;
                                    int var130 = (((var90 & 0xFF80) >> 7 | var90 << 9) & 0xFFFF) >> 0;
                                    char var92 = (char)(((var129 | var90 << 9) & 0xFFFF) >> 0 | ((var90 & 0xFF80) >> 7 | var90 << 9) << 16);
                                    var36.setCharAt(var26, (char)(var130 | var91 << 16));
                                    ++var26;
                                    break block23;
                                } else {
                                    var1 = 1451768646;
                                    break;
                                }
                            }
                            case 195628771: {
                                var10002 = var36;
                                if (var26 < 62) {
                                    char var86 = var36.charAt(var26);
                                    char var87 = (char)((((var86 & 0xFFFF) >> 0 | var86 << 16) + 49 + 113 ^ 0x37) - 77);
                                    var36.setCharAt(var26, (char)((((var86 & 0xFFFF) >> 0 | var86 << 16) + 49 + 113 ^ 0x37) - 77));
                                    ++var26;
                                    continue block13;
                                }
                                var1 = -639588573;
                            }
                        }
                        switch ((var1 - 643982975 - 1007463740 + 1554325232 ^ 0x23D89A51) - 1168827474 - 564045349) {
                            case -2099978260: {
                                var10000.wb = var12.oih(var10002.toString());
                                var10000 = this;
                                var10002 = new StringBuilder("\u04a6\ua4a6\u54a7\uc4a6\uc4a3\u04a6\uf4a7\u84a7\ub4a7\u34a6");
                                for (var10001 = 0; var10001 < 10; ++var10001) {
                                    char var65 = var10002.charAt(var10001);
                                    int var121 = (var65 & 0xFFE0) >> 5;
                                    int var66 = ((var65 & 0xFFE0) >> 5 | var65 << 11) + 24 - 189;
                                    int var122 = (((var65 & 0xFFE0) >> 5 | var65 << 11) + 24 - 189 & 0xFF80) >> 7;
                                    char var67 = (char)((((var121 | var65 << 11) + 24 - 189 & 0xFF80) >> 7 | ((var65 & 0xFFE0) >> 5 | var65 << 11) + 24 - 189 << 9) ^ 0x1B);
                                    var10002.setCharAt(var10001, (char)((var122 | var66 << 9) ^ 0x1B));
                                }
                                var12 = new NumberSetting(var10002.toString(), 0.0, 20.0, 1.0, 1.0);
                                var26 = 0;
                                var36 = new StringBuilder("\u2327\u33a7\u3727\u31a7\u3da7\u1127\u35a7\u3827\u1127\u3b27\u35a7\u32a7\u36a7\u3aa7\u1127\u3227\u33a7\u3b27\u3ca7\u33a7\u33a7\u3827\u1127\u3327\u3a27\u38a7\u3927\u3aa7");
                                break;
                            }
                            case -1870357102: {
                                var10000.qv = var12.oih(var10002.toString());
                                var10000 = this;
                                var10002 = new StringBuilder("\u44a1\u46b1\u4621\u46f1\u4771");
                                for (var10001 = 0; var10001 < 5; ++var10001) {
                                    int var60 = var10002.charAt(var10001) ^ 0x92 ^ 0x73;
                                    int var119 = (var60 & 0xFF80) >> 7;
                                    int var61 = ((var60 & 0xFF80) >> 7 | var60 << 9) - 128;
                                    int var120 = (((var60 & 0xFF80) >> 7 | var60 << 9) - 128 & 0xE000) >> 13;
                                    char var62 = (char)(((var119 | var60 << 9) - 128 & 0xE000) >> 13 | ((var60 & 0xFF80) >> 7 | var60 << 9) - 128 << 3);
                                    var10002.setCharAt(var10001, (char)(var120 | var61 << 3));
                                }
                                var12 = new NumberSetting(var10002.toString(), 0.0, 20.0, 2.0, 1.0);
                                var26 = 0;
                                var36 = new StringBuilder("\u401b\u406c\u4073\u4038\u4060\u3ff7\u4070\u4065\u3ff7\u406b\u4070\u403a\u4072\u406a\u3ff7\u4039\u406c\u406b\u405e\u406c\u406c\u4065\u3ff7\u4038\u403a\u406b\u4070\u4066\u4065\u406a");
                                break block22;
                            }
                            default: {
                                var10000.iv = var12.oih(var10002.toString());
                                this.hb = 0;
                                this.th = 0;
                                this.nh = false;
                                this.is = false;
                                this.ho = false;
                                this.ua = -1;
                                this.ff = -1;
                                this.iv.visible(() -> this.fz.zke(ShopMode.btf));
                                this.addSettings(this.mr, this.fz, this.qv, this.wb, this.iv);
                                return;
                            }
                        }
                    }
                    var1 = 292974777;
                    continue;
                }
                var1 = 1036001195;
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
     * Exception decompiling
     */
    @EventHandler
    public void gd(WorldTickEvent var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Unable to fully structure code
     */
    public void id(class_1792 var1) {
        var6 = 1537581221;
        if (this.fz.zke(ShopMode.btf)) {
            if (this.mc.field_1724.field_7512 instanceof class_1707) {
                this.mc.field_1724.method_7346();
                this.hb = 3;
                return;
            }
            var6 = 799451389;
        } else {
            var6 = 2145172605;
        }
        block11: while (true) {
            switch (((var6 ^ 1987482312 ^ 115012754 ^ 1404774924) - 367540129 ^ 1784695556) - 641471383) {
                case 105373687: {
                    if (this.fz.zke(ShopMode.mns)) {
                        if (this.mc.field_1724.field_7512 instanceof class_1707) {
                            this.mc.field_1724.method_7346();
                            this.hb = 5;
                            return;
                        }
                        var6 = 499535616;
                        continue block11;
                    }
                    var6 = 2139045227;
                    continue block11;
                }
                default: {
                    this.nh = false;
                    return;
                }
                case 198434621: {
                    var2 = this.iv.fzg();
                    var3 = 0;
                    block12: while (true) {
                        var6 = 412576351;
                        block13: while (true) {
                            switch (((var6 ^ 1771083836) + 145006392 - 531196495 ^ 491716176) + 1861724633 - 621722914) {
                                case -2132818660: {
                                    this.mc.method_1507(null);
                                    this.nh = false;
                                    return;
                                }
                                case -1858681389: {
                                    if (var3 >= 36) {
                                        var6 = 724330864;
                                        continue block13;
                                    }
                                    if (this.mc.field_1724.method_31548().method_5438(var3).method_31574(var1)) {
                                        if (var3 >= 9) {
                                            var6 = -892478866;
                                            continue block13;
                                        }
                                        var9 = var3 + 36;
                                        break;
                                    }
                                    ** GOTO lbl57
                                }
                                case -1411325762: {
                                    ++var3;
                                    continue block12;
                                }
                                default: {
                                    var9 = var3;
                                }
                            }
                            var4 = var9;
                            this.mc.field_1761.method_2906(0, var4, 1, class_1713.field_7795, (class_1657)this.mc.field_1724);
                            if (var2 > 0) {
                                this.hb = var2;
                                return;
                            }
lbl57:
                            // 3 sources

                            var6 = -97694382;
                        }
                        break;
                    }
                }
                case 474770714: {
                    var10000 = this.mc.method_1562();
                    var5 = var1.method_63680().getString();
                    var10001 = new StringBuilder();
                    var10002 = false;
                    var10003 = new StringBuilder("order ");
                    var10000.method_45730(var10001.append("order ").append(var5).toString());
                    this.hb = 20;
                    return;
                }
                case 1986908791: 
            }
            if (this.mc.field_1755 == null) {
                this.mc.method_1507((class_437)new class_490((class_1657)this.mc.field_1724));
                this.hb = 1;
                return;
            }
            var6 = 1296088359;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public void i(class_1707 var1, class_1792 var2) {
        int var13;
        int var9;
        block54: {
            Iterator var6;
            block53: {
                int var12;
                int var11;
                var9 = 473721203;
                if (this.mc.field_1755 == null) return;
                var9 = -1249733290;
                block29: while (true) {
                    switch (((var9 ^ 0x59E8CBA3 ^ 0x6A8EEE01) + 1761579578 ^ 0x20587C69) - 576610137 - 537804243) {
                        default: {
                            if (var1.method_17388() == 6) {
                                if (var1.field_7763 == this.ff) {
                                    this.hb = 2;
                                    return;
                                }
                                var9 = 2091961913;
                                continue block29;
                            }
                            var9 = -2088803215;
                            continue block29;
                        }
                        case -1833993639: {
                            this.mc.field_1724.method_7346();
                            this.hb = 10;
                            this.nh = false;
                            return;
                        }
                        case -1193693514: {
                            if (var1.method_17388() == 3) {
                                this.mc.field_1761.method_2906(var1.field_7763, 15, 0, class_1713.field_7790, (class_1657)this.mc.field_1724);
                                this.hb = 10;
                                this.nh = false;
                                this.ff = -1;
                                return;
                            }
                            var9 = -1088226288;
                            continue block29;
                        }
                        case -153875656: {
                            if (var1.method_17388() == 4) {
                                int var10 = var1.method_17388() * 9;
                                var11 = (var1.method_17388() + 4) * 9;
                                var12 = var10;
                                break block29;
                            }
                            var9 = 1098416371;
                            continue block29;
                        }
                        case 1445029008: {
                            class_1799 var3 = var1.method_7611(47).method_7677();
                            if (var3.method_31574(class_1802.field_8162)) {
                                this.ff = -1;
                                this.mc.field_1724.method_7346();
                                this.hb = 5;
                                this.nh = false;
                                return;
                            }
                            class_1792.class_9635 var4 = class_1792.class_9635.method_59528((class_1937)this.mc.field_1687);
                            List var5 = var3.method_7950(var4, (class_1657)this.mc.field_1724, (class_1836)class_1836.field_41070);
                            var6 = var5.iterator();
                            break block53;
                        }
                    }
                    break;
                }
                block30: while (true) {
                    var9 = 1110478000;
                    block31: while (true) {
                        switch (((var9 ^ 0xF3C45EB) + 1026131236 - 370413223 - 1405202283 ^ 0x23AC6942) + 1334610031) {
                            default: {
                                ++var12;
                                continue block30;
                            }
                            case 1398374814: {
                                if (var12 < var11) {
                                    if (var1.method_7611(var12).method_7677().method_31574(var2)) {
                                        this.mc.field_1761.method_2906(var1.field_7763, var12, 1, class_1713.field_7794, (class_1657)this.mc.field_1724);
                                        this.hb = this.wb.fzg();
                                        return;
                                    }
                                    var9 = 73232060;
                                    continue block31;
                                }
                                var9 = 1792252391;
                                continue block31;
                            }
                            case 1786532555: 
                        }
                        break;
                    }
                    break;
                }
                this.mc.field_1724.method_7346();
                this.hb = 10;
                return;
            }
            block32: while (true) {
                block57: {
                    StringBuilder var10002;
                    int var10001;
                    String var10000;
                    String var8;
                    class_2561 var7;
                    var9 = -2019562949;
                    block33: while (true) {
                        switch (var9 + 1569187487 - 1243619316 - 752833996 - 2100225041 + 2018528448 + 861511673) {
                            default: {
                                if (var6.hasNext()) {
                                    var7 = (class_2561)var6.next();
                                    var10000 = var8 = var7.toString();
                                    var10001 = 0;
                                    var10002 = new StringBuilder("\u0f98\u11b8\u11f8\u1208\u0cc8\u0f98\u11b8\u11a8\u1118\u1258\u0cc8\u0fc8\u1118\u11e8\u0cc8\u0f58\u1208\u1118\u1198");
                                    break block33;
                                }
                                var9 = 385757841;
                                continue block33;
                            }
                            case 738307096: {
                                var13 = 0;
                                break block54;
                            }
                        }
                        break;
                    }
                    block34: while (true) {
                        var9 = 2090759447;
                        while (true) {
                            block55: {
                                block56: {
                                    StringBuilder var21;
                                    switch (var9 - 1464326664 - 619723132 - 1890684362 - 1126298674 - 366170886 ^ 0x5B7F860C) {
                                        case -2141442892: {
                                            var21 = var10002;
                                            if (var10001 < 5) {
                                                int var31 = var10002.charAt(var10001) - 123 - 4 ^ 0x53 ^ 0xA8;
                                                char var32 = (char)((var31 & 0xFFE0) >> 5 | var31 << 11);
                                                var10002.setCharAt(var10001, (char)((var31 & 0xFFE0) >> 5 | var31 << 11));
                                                ++var10001;
                                                break block55;
                                            } else {
                                                var9 = -1365690512;
                                                break;
                                            }
                                        }
                                        case -932018622: {
                                            var21 = var10002;
                                            if (var10001 < 5) {
                                                var10002.setCharAt(var10001, (char)((var10002.charAt(var10001) + '\u0000' ^ 0x51) - 43 ^ 0x61 ^ 0x81));
                                                ++var10001;
                                                break block56;
                                            } else {
                                                var9 = -1332588293;
                                                break;
                                            }
                                        }
                                        default: {
                                            var21 = var10002;
                                            if (var10001 < 19) {
                                                int var25 = var10002.charAt(var10001) + 129 - 173 ^ 0xC;
                                                char var26 = (char)(((var25 & 0xFFF0) >> 4 | var25 << 12) - 169);
                                                var10002.setCharAt(var10001, (char)(((var25 & 0xFFF0) >> 4 | var25 << 12) - 169));
                                                ++var10001;
                                                continue block34;
                                            }
                                            var9 = 1944197128;
                                        }
                                    }
                                    switch ((var9 ^ 0x1BE1298E) - 488361405 - 1049399584 + 1431948460 - 1754195451 - 1875438895) {
                                        case -1990407125: {
                                            if (!var10000.contains(var21.toString())) break block34;
                                            var10000 = var7.method_10866().toString();
                                            var10001 = 0;
                                            var10002 = new StringBuilder("\u0093\u00e2\u00e5\u00ee\u00e1");
                                            break block56;
                                        }
                                        default: {
                                            if (var10000.contains(var21.toString())) break;
                                            var10000 = var8;
                                            var10001 = 0;
                                            var10002 = new StringBuilder("\u0e9a\u0e7a\u0e5a\u0efa\u0cda");
                                            break block55;
                                        }
                                        case -690898525: {
                                            if (!var10000.contains(var21.toString())) break block34;
                                        }
                                    }
                                    var9 = 760370798;
                                    break block57;
                                }
                                var9 = -655628076;
                                continue;
                            }
                            var9 = 553816894;
                        }
                        break;
                    }
                    var9 = 1420537647;
                }
                switch (((var9 ^ 0x2E226254 ^ 0x55EA5AB4) - 2138638586 ^ 0x488D7423 ^ 0xE0DF5B6) - 1027396220) {
                    case -1406321468: {
                        continue block32;
                    }
                }
                break;
            }
            this.mc.field_1761.method_2906(var1.field_7763, 47, 1, class_1713.field_7794, (class_1657)this.mc.field_1724);
            this.ff = var1.field_7763;
            this.hb = 2;
            return;
        }
        block36: while (true) {
            var9 = 1296931752;
            block37: while (true) {
                switch ((var9 ^ 0x483C0F94) + 988650997 - 833442495 - 120242405 + 1084501878 + 1099531482) {
                    case -1984638243: {
                        if (var13 < 44) {
                            if (!var1.method_7611(var13).method_7677().method_31574(var2)) {
                                var9 = 183245549;
                                continue block37;
                            }
                            var9 = -70124214;
                            continue block37;
                        }
                        var9 = -829415398;
                        continue block37;
                    }
                    default: {
                        ++var13;
                        continue block36;
                    }
                    case 183463471: {
                        this.ff = -1;
                        this.mc.field_1724.method_7346();
                        this.hb = 10;
                        this.nh = false;
                        return;
                    }
                    case 942748031: 
                }
                break;
            }
            break;
        }
        this.mc.field_1761.method_2906(var1.field_7763, var13, 1, class_1713.field_7794, (class_1657)this.mc.field_1724);
        this.ff = var1.field_7763;
        this.hb = 2;
    }

    public void vw() {
        this.hb = 0;
        this.th = 0;
        this.nh = false;
        this.is = false;
        this.ho = false;
        this.ua = -1;
        this.ff = -1;
    }

    public static native void guard();

    static {
        Loader.init(AutoShop.class);
        tf.put(class_1802.field_8466, new int[]{11, 9});
        tf.put(class_1802.field_8634, new int[]{11, 10});
        tf.put(class_1802.field_20399, new int[]{11, 11});
        tf.put(class_1802.field_8613, new int[]{11, 12});
        tf.put(class_1802.field_8056, new int[]{11, 13});
        tf.put(class_1802.field_8233, new int[]{11, 14});
        tf.put(class_1802.field_8882, new int[]{11, 15});
        tf.put(class_1802.field_8815, new int[]{11, 16});
        tf.put(class_1802.field_8545, new int[]{11, 17});
        tf.put(class_1802.field_8894, new int[]{12, 9});
        tf.put(class_1802.field_8790, new int[]{12, 10});
        tf.put(class_1802.field_8601, new int[]{12, 11});
        tf.put(class_1802.field_8135, new int[]{12, 12});
        tf.put(class_1802.field_8070, new int[]{12, 13});
        tf.put(class_1802.field_8155, new int[]{12, 14});
        tf.put(class_1802.field_8067, new int[]{12, 15});
        tf.put(class_1802.field_8354, new int[]{12, 16});
        tf.put(class_1802.field_22421, new int[]{12, 17});
        tf.put(class_1802.field_8281, new int[]{13, 9});
        tf.put(class_1802.field_8301, new int[]{13, 10});
        tf.put(class_1802.field_23141, new int[]{13, 11});
        tf.put(class_1802.field_8801, new int[]{13, 12});
        tf.put(class_1802.field_8288, new int[]{13, 13});
        tf.put(class_1802.field_8463, new int[]{13, 15});
        tf.put(class_1802.field_8287, new int[]{13, 16});
        tf.put(class_1802.field_8087, new int[]{13, 17});
        tf.put(class_1802.field_8567, new int[]{14, 9});
        tf.put(class_1802.field_16998, new int[]{14, 10});
        tf.put(class_1802.field_8497, new int[]{14, 11});
        tf.put(class_1802.field_8179, new int[]{14, 12});
        tf.put(class_1802.field_8279, new int[]{14, 13});
        tf.put(class_1802.field_8544, new int[]{14, 14});
        tf.put(class_1802.field_8176, new int[]{14, 15});
        tf.put(class_1802.field_8071, new int[]{14, 16});
        tf.put(class_1802.field_8367, new int[]{14, 17});
    }
}

