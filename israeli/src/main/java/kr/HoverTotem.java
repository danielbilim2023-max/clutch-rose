/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1657
 *  net.minecraft.class_1713
 *  net.minecraft.class_1723
 *  net.minecraft.class_1735
 *  net.minecraft.class_1802
 *  net.minecraft.class_437
 *  net.minecraft.class_490
 */
package kr;

import dev.krypton.mixin.HandledScreenMixin;
import java.util.Objects;
import kr.BooleanSetting;
import kr.EventHandler;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.WorldTickEvent;
import net.minecraft.class_1657;
import net.minecraft.class_1713;
import net.minecraft.class_1723;
import net.minecraft.class_1735;
import net.minecraft.class_1802;
import net.minecraft.class_437;
import net.minecraft.class_490;

public class HoverTotem
extends Module {
    public NumberSetting ol;
    public BooleanSetting yp;
    public NumberSetting xp;
    public BooleanSetting xyy;
    public int vjc;

    /*
     * Enabled aggressive block sorting
     */
    public HoverTotem() {
        super("", "", -1, ModuleCategory.COMBAT);
        int var10001;
        int var1 = 887461299;
        StringBuilder var10002 = new StringBuilder("\u00e0\ue0ec\uc0ed\ua0eb\u40ed\u00e3\u80e1\ue0ec\u80ed\ua0eb\ua0ec");
        for (var10001 = 0; var10001 < 11; ++var10001) {
            int var38 = ((var10002.charAt(var10001) ^ 0xA9) - 110 ^ 0xBD) + 163;
            char var39 = (char)((var38 & 0xE000) >> 13 | var38 << 3);
            var10002.setCharAt(var10001, (char)((var38 & 0xE000) >> 13 | var38 << 3));
        }
        String var10 = var10002.toString();
        StringBuilder var41 = new StringBuilder("\u4006\uc1ff\u4000\uc002\ue1ff\u0000\ue009\uc001\ue009\u6000\u8003\u6000\u4002\u4003\ue009\uc002\ua003\ue009\u8003\ua002\ua002\ue002\uc001\ua003\u6002\ue009\uc001\ua003\u6002\ue009\u8003\ue1ff\u6000\uc002\u8003\ua003\uc001\u6003\u6003\uc000\ue009\ue002\u8003\u6000\u2002\uc001\u2000\ue009\u8000\ue002\u4002\ua003\ue009\ue002\u8003\ua000\u4002\u2000\uc002\ua003\u8002\ue009\u8003\ua000\u4002\u2000\ue009\u8003\ua003\u4002\ue009\uc002\ua003\ue009\uc002\ua003\ua000\u4002\ua003\u6000\u8003\u2000\uc000");
        for (int var24 = 0; var24 < 83; ++var24) {
            char var71 = var41.charAt(var24);
            int var10006 = (var71 & 0xFE00) >> 9;
            int var72 = ((var71 & 0xFE00) >> 9 | var71 << 7) + 224 - 192;
            int var127 = (((var71 & 0xFE00) >> 9 | var71 << 7) + 224 - 192 & 0xFFF0) >> 4;
            var71 = (char)((((var10006 | var71 << 7) + 224 - 192 & 0xFFF0) >> 4 | ((var71 & 0xFE00) >> 9 | var71 << 7) + 224 - 192 << 12) ^ 0x71);
            var41.setCharAt(var24, (char)((var127 | var72 << 12) ^ 0x71));
        }
        this.name = var10;
        this.description = var41.toString();
        HoverTotem var10000 = this;
        var10002 = new StringBuilder("\uc023\u6026\ua025\ua026\u401d\uc021\ue025\uc026\u6025\u6028");
        for (var10001 = 0; var10001 < 10; ++var10001) {
            char var44 = var10002.charAt(var10001);
            int var108 = (var44 & 0x8000) >> 15;
            int var45 = ((var44 & 0x8000) >> 15 | var44 << 1) - 203 + 109;
            int var109 = (((var44 & 0x8000) >> 15 | var44 << 1) - 203 + 109 & 0xC000) >> 14;
            char var46 = (char)((((var108 | var44 << 1) - 203 + 109 & 0xC000) >> 14 | ((var44 & 0x8000) >> 15 | var44 << 1) - 203 + 109 << 2) + 175);
            var10002.setCharAt(var10001, (char)((var109 | var45 << 2) + 175));
        }
        NumberSetting var13 = new NumberSetting(var10002.toString(), 0.0, 20.0, 0.0, 1.0);
        int var28 = 0;
        var41 = new StringBuilder("\u4000\u000f\u800d\u800f\u8009\u401d\u4008\u800e\u401d\u8008\r\u000f\u4008\u401d\uc00d\f\u4008\u8008\f\f\uc00e\u401d\u800e\u4009\f\uc009\r\u4008\u000f\u800e\uc00e\u8009");
        block15: while (true) {
            var1 = -226146994;
            while (true) {
                block26: {
                    int var32;
                    BooleanSetting var16;
                    switch ((var1 ^ 0xE92DEB5) - 1608573698 + 2142083417 + 85632252 - 1838885962 + 568898681) {
                        default: {
                            var10002 = var41;
                            if (var28 < 42) {
                                int var103 = (var41.charAt(var28) ^ 0xC5) + 182 ^ 0xB5 ^ 0xE0;
                                char var104 = (char)((var103 & 0xE000) >> 13 | var103 << 3);
                                var41.setCharAt(var28, (char)((var103 & 0xE000) >> 13 | var103 << 3));
                                ++var28;
                                break block26;
                            } else {
                                var1 = 969389243;
                                break;
                            }
                        }
                        case -716406915: {
                            var10002 = var41;
                            if (var28 < 32) {
                                int var78 = var41.charAt(var28);
                                int var128 = (var78 & 0xFC00) >> 10;
                                int var79 = (var78 & 0xFC00) >> 10 | var78 << 6;
                                int var129 = (((var78 & 0xFC00) >> 10 | var78 << 6) & 0xFFF0) >> 4;
                                var78 = ((var128 | var78 << 6) & 0xFFF0) >> 4 | ((var78 & 0xFC00) >> 10 | var78 << 6) << 12;
                                var128 = ((var129 | var79 << 12) & 0xFC00) >> 10;
                                int var81 = ((var129 | var79 << 12) & 0xFC00) >> 10 | var78 << 6;
                                int var131 = ((((var129 | var79 << 12) & 0xFC00) >> 10 | var78 << 6) & 0xFFC0) >> 6;
                                char var82 = (char)((((var128 | var78 << 6) & 0xFFC0) >> 6 | (((var129 | var79 << 12) & 0xFC00) >> 10 | var78 << 6) << 10) ^ 0x55);
                                var41.setCharAt(var28, (char)((var131 | var81 << 10) ^ 0x55));
                                ++var28;
                                continue block15;
                            }
                            var1 = 1772651078;
                        }
                    }
                    switch ((var1 - 1366936284 + 299917425 + 449152542 ^ 0x1B29FD3D) - 1380014893 - 820030050) {
                        case -1934088252: {
                            var10000.xp = var13.oih(var10002.toString());
                            var10000 = this;
                            var10002 = new StringBuilder("\u0315\u0655\u0645\u05f5\u0105\u0435\u0675\u0595\u0645\u0535\u0585\u0105\u0445\u05f5\u0105\u0445\u05f5\u0645\u0555\u05d5");
                            for (var10001 = 0; var10001 < 20; ++var10001) {
                                int var58 = var10002.charAt(var10001) + 53 + 198;
                                char var61 = (char)((((((var58 & 0xFFFF) >> 0 | var58 << 16) & 0xE000) >> 13 | ((var58 & 0xFFFF) >> 0 | var58 << 16) << 3) & 0xFF80) >> 7 | ((((var58 & 0xFFFF) >> 0 | var58 << 16) & 0xE000) >> 13 | ((var58 & 0xFFFF) >> 0 | var58 << 16) << 3) << 9);
                                var10002.setCharAt(var10001, (char)((((((var58 & 0xFFFF) >> 0 | var58 << 16) & 0xE000) >> 13 | ((var58 & 0xFFFF) >> 0 | var58 << 16) << 3) & 0xFF80) >> 7 | ((((var58 & 0xFFFF) >> 0 | var58 << 16) & 0xE000) >> 13 | ((var58 & 0xFFFF) >> 0 | var58 << 16) << 3) << 9));
                            }
                            var16 = new BooleanSetting(var10002.toString(), false);
                            var32 = 0;
                            var41 = new StringBuilder("\u7faf\u7fc9\uffc9\u7fc6\u7fc5\u7fbf\uffc9\u7fc3\u7fc0\u7fbf\uffc5\uffc5\u7fcb\uff9f\u7fc8\u7fca\u7fc3\uffc9\u7fc0\uffc3\u7fc1\u7fc8\uff9f\uffc9\u7fc6\uff9f\uffc9\u7fc6\uffc9\u7fc1\u7fc5\uff9f\u7fc8\uffc5\u7fc6\uffc9\uff9f\u7fca\uffc3\u7fc1\uffc6\uff9f\u7fc3\uffc6\uffca\u7fc1\uffc6\uffc9\u7fc6\uffc8\u7fcb\uff9f\u7fc3\u7fc8\uff9f\u7fc6\uffc7\u7fc1\uffc6\u7fc1\uffc1");
                            var1 = -1037796279;
                            break;
                        }
                        default: {
                            var10000.ol = var13.oih(var10002.toString());
                            var10000 = this;
                            var10002 = new StringBuilder("\u02a9\u0282\u02ad\u02bf\u0280\u02af\u02c1\u02cd\u0282\u02ad\u02bc\u0284");
                            for (var10001 = 0; var10001 < 12; ++var10001) {
                                char var52 = var10002.charAt(var10001);
                                int var114 = (var52 & 0xFFE0) >> 5;
                                int var53 = ((var52 & 0xFFE0) >> 5 | var52 << 11) ^ 0x17;
                                int var115 = ((((var52 & 0xFFE0) >> 5 | var52 << 11) ^ 0x17) & 0xF800) >> 11;
                                char var54 = (char)(((((var114 | var52 << 11) ^ 0x17) & 0xF800) >> 11 | (((var52 & 0xFFE0) >> 5 | var52 << 11) ^ 0x17) << 5) + 22 ^ 0x17);
                                var10002.setCharAt(var10001, (char)((var115 | var53 << 5) + 22 ^ 0x17));
                            }
                            var16 = new BooleanSetting(var10002.toString(), true);
                            var32 = 0;
                            var41 = new StringBuilder("\uc006\u8011\u4012\u4011\ubffe\u8012\u8011\uc00e\u400e\uc00f\u4012\ubffe\uc00e\ubffe\u8013\u4011\u8013\uc00f\uc011\ubffe\uc010\u0011\ubffe\uc014\u4011\uc013\u0012\ubffe\u8012\u0012\uc00f\u000f\uc00f\u0012\u0012\uc00f\u800f\ubffe\u8010\u4011\u8013\u000e\uc00e\u0012\ubffe\u4012\u8011\u4011\u8013");
                            var1 = -100095997;
                        }
                    }
                    block19: while (true) {
                        switch (((var1 ^ 0x47F634D2 ^ 0x55B980C6) + 624664347 + 542619480 ^ 0x5BF870AE) + 1654420069) {
                            case -1331437341: {
                                var10002 = var41;
                                if (var32 >= 61) {
                                    var1 = 295321740;
                                    break block19;
                                }
                                int var97 = var41.charAt(var32) - 213 + 189 + 137;
                                int var135 = (var97 & 0xF000) >> 12;
                                int var98 = (var97 & 0xF000) >> 12 | var97 << 4;
                                int var136 = (((var97 & 0xF000) >> 12 | var97 << 4) & 0xFFF8) >> 3;
                                char var99 = (char)(((var135 | var97 << 4) & 0xFFF8) >> 3 | ((var97 & 0xF000) >> 12 | var97 << 4) << 13);
                                var41.setCharAt(var32, (char)(var136 | var98 << 13));
                                ++var32;
                                var1 = -1037796279;
                                continue block19;
                            }
                            default: {
                                var10002 = var41;
                                if (var32 >= 49) {
                                    var1 = -2132827419;
                                    break block19;
                                }
                                char var91 = var41.charAt(var32);
                                char var94 = (char)((((((((var91 & 0xFFC0) >> 6 | var91 << 10) & 0x8000) >> 15 | ((var91 & 0xFFC0) >> 6 | var91 << 10) << 1) & 0xFE00) >> 9 | ((((var91 & 0xFFC0) >> 6 | var91 << 10) & 0x8000) >> 15 | ((var91 & 0xFFC0) >> 6 | var91 << 10) << 1) << 7) ^ 2) + 40);
                                var41.setCharAt(var32, (char)((((((((var91 & 0xFFC0) >> 6 | var91 << 10) & 0x8000) >> 15 | ((var91 & 0xFFC0) >> 6 | var91 << 10) << 1) & 0xFE00) >> 9 | ((((var91 & 0xFFC0) >> 6 | var91 << 10) & 0x8000) >> 15 | ((var91 & 0xFFC0) >> 6 | var91 << 10) << 1) << 7) ^ 2) + 40));
                                ++var32;
                                var1 = -100095997;
                                continue block19;
                            }
                        }
                        break;
                    }
                    switch ((var1 ^ 0x2089B597 ^ 0x1C58D675) + 733897562 - 1748919649 + 815870848 + 1149505327) {
                        case -189529681: {
                            var10000.yp = var16.aud(var10002.toString());
                            var10000 = this;
                            var10002 = new StringBuilder("\u0c95\u1f15\u2295\u1995\u1815\u2195\uf892\u1115\u1e95\u1f15\u2295");
                            for (var10001 = 0; var10001 < 11; ++var10001) {
                                int var66 = var10002.charAt(var10001) ^ 0x7E ^ 0xEF;
                                int var124 = (var66 & 0xF800) >> 11;
                                int var67 = ((var66 & 0xF800) >> 11 | var66 << 5) - 125;
                                int var125 = (((var66 & 0xF800) >> 11 | var66 << 5) - 125 & 0xF000) >> 12;
                                char var68 = (char)(((var124 | var66 << 5) - 125 & 0xF000) >> 12 | ((var66 & 0xF800) >> 11 | var66 << 5) - 125 << 4);
                                var10002.setCharAt(var10001, (char)(var125 | var67 << 4));
                            }
                            var13 = new NumberSetting(var10002.toString(), 1.0, 9.0, 1.0, 1.0);
                            var28 = 0;
                            var41 = new StringBuilder("\u1f6d\udf67\u9f60\u3f60\uff5e\uff60\u3f60\u9f66\ubf66\u9f66\u3f60\u3f60\u9f66\u7f66\uff5e\uff67\udf67\u7f60\u3f66\u1f66\u3f60\uff5e\u5f60\u7f67\udf67\u7f60\uff5e\ubf66\udf67\u3f60\uff5e\u7f60\udf67\u7f60\u9f66\u9f67\uff5e\uff5f\u1f58\u9f5f\u1f59\u1f5f");
                            break;
                        }
                        default: {
                            var10000.xyy = var16.aud(var10002.toString());
                            NumberSetting var7 = this.xp;
                            BooleanSetting var19 = this.yp;
                            Objects.requireNonNull(var19);
                            var7.visible(var19::ax);
                            BooleanSetting var8 = this.xyy;
                            BooleanSetting var20 = this.yp;
                            Objects.requireNonNull(var20);
                            var8.visible(var20::ax);
                            this.addSettings(this.ol, this.yp, this.xp, this.xyy);
                            return;
                        }
                    }
                }
                var1 = -721738282;
            }
            break;
        }
    }

    @Override
    public void onEnable() {
        this.wr();
        super.onEnable();
    }

    @EventHandler
    public void gd(WorldTickEvent var1) {
        int var7 = 667745498;
        if (this.mc.field_1724 != null) {
            class_437 class_4372 = this.mc.field_1755;
            if (!(class_4372 instanceof class_490)) {
                this.wr();
            } else {
                class_490 var2 = (class_490)class_4372;
                class_1735 var8 = ((HandledScreenMixin)var2).getFocusedSlot();
                var7 = var8 != null && var8.method_34266() <= 35 ? 931979903 : -1023043646;
                block9: while (true) {
                    switch ((var7 + 92082354 ^ 0x40B4D4CE) - 703728267 + 1402293311 + 234601643 - 13113001) {
                        case -1265365067: {
                            if (this.xyy.ax()) {
                                this.mc.field_1724.method_31548().method_61496(this.xp.fzg() - 1);
                            }
                            var7 = 1878090735;
                            continue block9;
                        }
                        case -1089641360: {
                            return;
                        }
                        default: {
                            if (this.vjc > 0) {
                                --this.vjc;
                                return;
                            }
                            var7 = -1665038650;
                            continue block9;
                        }
                        case 425798508: {
                            int var4 = var8.method_34266();
                            int var5 = ((class_1723)var2.method_17577()).field_7763;
                            if (!this.mc.field_1724.method_6079().method_31574(class_1802.field_8288)) {
                                this.wlt(var5, var4);
                                return;
                            }
                            var7 = 1460748201;
                            while (true) {
                                switch ((var7 ^ 0x1B04C3CD) - 176148787 + 1391418339 + 1858659002 + 654413335 ^ 0xC22243E) {
                                    case -105486202: {
                                        return;
                                    }
                                }
                                if (this.yp.ax()) {
                                    int var6 = this.xp.fzg() - 1;
                                    if (!this.mc.field_1724.method_31548().method_5438(var6).method_31574(class_1802.field_8288)) {
                                        this.bkk(var5, var4, var6);
                                    }
                                }
                                var7 = 207524602;
                            }
                        }
                        case 1823574053: 
                    }
                    if (var8.method_7677().method_7909() != class_1802.field_8288) {
                        return;
                    }
                    var7 = -686931128;
                }
            }
        }
    }

    public void wlt(int var1, int var2) {
        this.mc.field_1761.method_2906(var1, var2, 40, class_1713.field_7791, (class_1657)this.mc.field_1724);
        this.wr();
    }

    public void bkk(int var1, int var2, int var3) {
        this.mc.field_1761.method_2906(var1, var2, var3, class_1713.field_7791, (class_1657)this.mc.field_1724);
        this.wr();
    }

    public void wr() {
        this.vjc = this.ol.fzg();
    }
}

