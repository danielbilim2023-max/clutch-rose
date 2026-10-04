/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1657
 *  net.minecraft.class_1707
 *  net.minecraft.class_1713
 *  net.minecraft.class_1792$class_9635
 *  net.minecraft.class_1802
 *  net.minecraft.class_1836
 *  net.minecraft.class_1937
 *  net.minecraft.class_2561
 *  net.minecraft.class_634
 */
package kr;

import dev.krypton.nativ.Loader;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kr.DeliveryMode;
import kr.EnumSetting;
import kr.EventHandler;
import kr.InventoryUtil;
import kr.MathUtil;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.WorldTickEvent;
import net.minecraft.class_1657;
import net.minecraft.class_1707;
import net.minecraft.class_1713;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_1836;
import net.minecraft.class_1937;
import net.minecraft.class_2561;
import net.minecraft.class_634;

public class AutoShulkerBuy
extends Module {
    public EnumSetting okd;
    public NumberSetting edj;
    public NumberSetting iv;
    public int hb;
    public boolean nh;

    /*
     * Enabled aggressive block sorting
     */
    public AutoShulkerBuy() {
        super("", "", -1, ModuleCategory.DONUT);
        int var10001;
        int var1 = 1145629774;
        StringBuilder var10002 = new StringBuilder("\u0d00\u0ea0\u0e98\u0e70\u0bf8\u0d90\u0e38\u0ea0\u0e58\u0e50\u0e20\u0e88\u0bf8\u0d08\u0ea0\u0ec0");
        for (var10001 = 0; var10001 < 16; ++var10001) {
            int var24 = var10002.charAt(var10001) + 104;
            char var27 = (char)((((((var24 & 0xFFE0) >> 5 | var24 << 11) - 91 & 0xFFFF) >> 0 | ((var24 & 0xFFE0) >> 5 | var24 << 11) - 91 << 16) & 0xC000) >> 14 | ((((var24 & 0xFFE0) >> 5 | var24 << 11) - 91 & 0xFFFF) >> 0 | ((var24 & 0xFFE0) >> 5 | var24 << 11) - 91 << 16) << 2);
            var10002.setCharAt(var10001, (char)((((((var24 & 0xFFE0) >> 5 | var24 << 11) - 91 & 0xFFFF) >> 0 | ((var24 & 0xFFE0) >> 5 | var24 << 11) - 91 << 16) & 0xC000) >> 14 | ((((var24 & 0xFFE0) >> 5 | var24 << 11) - 91 & 0xFFFF) >> 0 | ((var24 & 0xFFE0) >> 5 | var24 << 11) - 91 << 16) << 2));
        }
        String var5 = var10002.toString();
        StringBuilder var29 = new StringBuilder("\ue0e7\ue0ec\ua0e3\u60ed\u00fb\u80ed\ue0ec\u00fb\u60ed\u00ec\ue0ec\u00ed\u00fb\u40e3\ua0ed\u20ee\u60ed\u00fb\u60ed\u00ec\ua0ed\u80ec\u60ec\ua0e3\u40ed\u60ed\u00fb\u20e3\uc0ec\u80e3\u00fb\u80e3\u40ed\ue0ec\u00ed\u60ed\u00fb\u20e3\ua0ed\u80ed\ue0ec\ua0ec\u20e3\u80ed\u20ec\u60e3\u20e3\u80ec\u80ec\u20ee");
        for (int var14 = 0; var14 < 50; ++var14) {
            char var58 = var29.charAt(var14);
            char var61 = (char)(((((((var58 & '\u0000') >> 16 | var58 << 0) ^ 0xF4) - 11 & 0xFFC0) >> 6 | (((var58 & '\u0000') >> 16 | var58 << 0) ^ 0xF4) - 11 << 10) & 0xFF80) >> 7 | (((((var58 & '\u0000') >> 16 | var58 << 0) ^ 0xF4) - 11 & 0xFFC0) >> 6 | (((var58 & '\u0000') >> 16 | var58 << 0) ^ 0xF4) - 11 << 10) << 9);
            var29.setCharAt(var14, (char)(((((((var58 & '\u0000') >> 16 | var58 << 0) ^ 0xF4) - 11 & 0xFFC0) >> 6 | (((var58 & '\u0000') >> 16 | var58 << 0) ^ 0xF4) - 11 << 10) & 0xFF80) >> 7 | (((((var58 & '\u0000') >> 16 | var58 << 0) ^ 0xF4) - 11 & 0xFFC0) >> 6 | (((var58 & '\u0000') >> 16 | var58 << 0) ^ 0xF4) - 11 << 10) << 9));
        }
        this.name = var5;
        this.description = var29.toString();
        var10002 = new StringBuilder("\ud004\uf006\u4006\u5006");
        for (var10001 = 0; var10001 < 4; ++var10001) {
            char var32 = var10002.charAt(var10001);
            char var37 = (char)((((((((((var32 & 0xFFE0) >> 5 | var32 << 11) & 0xC000) >> 14 | ((var32 & 0xFFE0) >> 5 | var32 << 11) << 2) & 0xFFFF) >> 0 | ((((var32 & 0xFFE0) >> 5 | var32 << 11) & 0xC000) >> 14 | ((var32 & 0xFFE0) >> 5 | var32 << 11) << 2) << 16) & 0xFFFF) >> 0 | ((((((var32 & 0xFFE0) >> 5 | var32 << 11) & 0xC000) >> 14 | ((var32 & 0xFFE0) >> 5 | var32 << 11) << 2) & 0xFFFF) >> 0 | ((((var32 & 0xFFE0) >> 5 | var32 << 11) & 0xC000) >> 14 | ((var32 & 0xFFE0) >> 5 | var32 << 11) << 2) << 16) << 16) & 0xFE00) >> 9 | ((((((((var32 & 0xFFE0) >> 5 | var32 << 11) & 0xC000) >> 14 | ((var32 & 0xFFE0) >> 5 | var32 << 11) << 2) & 0xFFFF) >> 0 | ((((var32 & 0xFFE0) >> 5 | var32 << 11) & 0xC000) >> 14 | ((var32 & 0xFFE0) >> 5 | var32 << 11) << 2) << 16) & 0xFFFF) >> 0 | ((((((var32 & 0xFFE0) >> 5 | var32 << 11) & 0xC000) >> 14 | ((var32 & 0xFFE0) >> 5 | var32 << 11) << 2) & 0xFFFF) >> 0 | ((((var32 & 0xFFE0) >> 5 | var32 << 11) & 0xC000) >> 14 | ((var32 & 0xFFE0) >> 5 | var32 << 11) << 2) << 16) << 16) << 7);
            var10002.setCharAt(var10001, (char)((((((((((var32 & 0xFFE0) >> 5 | var32 << 11) & 0xC000) >> 14 | ((var32 & 0xFFE0) >> 5 | var32 << 11) << 2) & 0xFFFF) >> 0 | ((((var32 & 0xFFE0) >> 5 | var32 << 11) & 0xC000) >> 14 | ((var32 & 0xFFE0) >> 5 | var32 << 11) << 2) << 16) & 0xFFFF) >> 0 | ((((((var32 & 0xFFE0) >> 5 | var32 << 11) & 0xC000) >> 14 | ((var32 & 0xFFE0) >> 5 | var32 << 11) << 2) & 0xFFFF) >> 0 | ((((var32 & 0xFFE0) >> 5 | var32 << 11) & 0xC000) >> 14 | ((var32 & 0xFFE0) >> 5 | var32 << 11) << 2) << 16) << 16) & 0xFE00) >> 9 | ((((((((var32 & 0xFFE0) >> 5 | var32 << 11) & 0xC000) >> 14 | ((var32 & 0xFFE0) >> 5 | var32 << 11) << 2) & 0xFFFF) >> 0 | ((((var32 & 0xFFE0) >> 5 | var32 << 11) & 0xC000) >> 14 | ((var32 & 0xFFE0) >> 5 | var32 << 11) << 2) << 16) & 0xFFFF) >> 0 | ((((((var32 & 0xFFE0) >> 5 | var32 << 11) & 0xC000) >> 14 | ((var32 & 0xFFE0) >> 5 | var32 << 11) << 2) & 0xFFFF) >> 0 | ((((var32 & 0xFFE0) >> 5 | var32 << 11) & 0xC000) >> 14 | ((var32 & 0xFFE0) >> 5 | var32 << 11) << 2) << 16) << 16) << 7));
        }
        this.okd = new EnumSetting<DeliveryMode>(var10002.toString(), DeliveryMode.bi, DeliveryMode.class);
        AutoShulkerBuy var10000 = this;
        var10002 = new StringBuilder("\u0107\u015e\u015d\u0127\u015f\u00e2\u0106\u0159\u015e\u0125\u014d");
        for (var10001 = 0; var10001 < 11; ++var10001) {
            int var40 = var10002.charAt(var10001) ^ 0x19;
            char var43 = (char)(((((((var40 & 0xF000) >> 12 | var40 << 4) & 0xFF80) >> 7 | ((var40 & 0xF000) >> 12 | var40 << 4) << 9) & 0xE000) >> 13 | ((((var40 & 0xF000) >> 12 | var40 << 4) & 0xFF80) >> 7 | ((var40 & 0xF000) >> 12 | var40 << 4) << 9) << 3) - 219);
            var10002.setCharAt(var10001, (char)(((((((var40 & 0xF000) >> 12 | var40 << 4) & 0xFF80) >> 7 | ((var40 & 0xF000) >> 12 | var40 << 4) << 9) & 0xE000) >> 13 | ((((var40 & 0xF000) >> 12 | var40 << 4) & 0xFF80) >> 7 | ((var40 & 0xF000) >> 12 | var40 << 4) << 9) << 3) - 219));
        }
        NumberSetting var10 = new NumberSetting(var10002.toString(), 0.0, 20.0, 1.0, 1.0);
        int var20 = 0;
        var29 = new StringBuilder("\u3fb9\u7fc1\u3fc3\u7fc2\u7fc8\u3fd2\u7fc4\ubfc2\u3fd2\u3fc5\u7fc4\uffc1\uffc3\uffc5\u3fd2\ubfc1\u7fc1\u3fc5\uffc4\u7fc1\u7fc1\ubfc2\u3fd2\u7fc1\u7fc2\uffc1\u3fc4\u3fd2\ubfc1\u7fc5\u7fc8\u3fd2\uffc1\u3fc3\u7fc4\uffc1\uffc3");
        block10: while (true) {
            var1 = -797763964;
            while (true) {
                block16: {
                    switch (((var1 ^ 0x2F47A2CB) - 1379679698 ^ 0x2D8E324D) - 183196636 ^ 0x41DE7F19 ^ 0x6DE2D53) {
                        default: {
                            var10002 = var29;
                            if (var20 < 32) {
                                int var80 = var29.charAt(var20) + 22 ^ 0xA3;
                                char var81 = (char)(((var80 & 0xFFE0) >> 5 | var80 << 11) - 210 - 238);
                                var29.setCharAt(var20, (char)(((var80 & 0xFFE0) >> 5 | var80 << 11) - 210 - 238));
                                ++var20;
                                break block16;
                            } else {
                                var1 = -1930256339;
                                break;
                            }
                        }
                        case 831175198: {
                            var10002 = var29;
                            if (var20 < 37) {
                                int var72 = var29.charAt(var20) + 120 - 78;
                                char var73 = (char)(((var72 & 0xC000) >> 14 | var72 << 2) + 246 ^ 0xC6);
                                var29.setCharAt(var20, (char)(((var72 & 0xC000) >> 14 | var72 << 2) + 246 ^ 0xC6));
                                ++var20;
                                continue block10;
                            }
                            var1 = -1052858214;
                        }
                    }
                    switch ((var1 - 20192539 + 1698844634 + 344303470 - 310912598 ^ 0x3A203A0A) + 2107778250) {
                        default: {
                            var10000.edj = var10.oih(var10002.toString());
                            var10000 = this;
                            var10002 = new StringBuilder("\u00a6\u0102\u00fc\u00fe^\u00a6\u00e8\u00f6\u00e0\u0110");
                            for (var10001 = 0; var10001 < 10; ++var10001) {
                                char var49 = var10002.charAt(var10001);
                                int var97 = (var49 & 0xFFC0) >> 6;
                                int var50 = (var49 & 0xFFC0) >> 6 | var49 << 10;
                                int var98 = (((var49 & 0xFFC0) >> 6 | var49 << 10) & 0xFE00) >> 9;
                                int var51 = ((var97 | var49 << 10) & 0xFE00) >> 9 | ((var49 & 0xFFC0) >> 6 | var49 << 10) << 7;
                                var97 = ((var98 | var50 << 7) & 0) >> 16;
                                int var52 = (((var98 | var50 << 7) & 0) >> 16 | var51 << 0) - 60;
                                int var100 = ((((var98 | var50 << 7) & 0) >> 16 | var51 << 0) - 60 & 0xFFFC) >> 2;
                                char var53 = (char)(((var97 | var51 << 0) - 60 & 0xFFFC) >> 2 | (((var98 | var50 << 7) & 0) >> 16 | var51 << 0) - 60 << 14);
                                var10002.setCharAt(var10001, (char)(var100 | var52 << 14));
                            }
                            var10 = new NumberSetting(var10002.toString(), 0.0, 20.0, 1.0, 1.0);
                            var20 = 0;
                            var29 = new StringBuilder("\u400d\u43ed\u450d\u446d\u476d\u3c8d\u456d\u454d\u3c8d\u460d\u456d\u44ad\u45ad\u46ad\u3c8d\u44cd\u43ed\u460d\u462d\u43ed\u43ed\u454d\u3c8d\u43ed\u446d\u44ad\u458d\u3c8d\u440d\u46cd\u452d\u468d");
                            break;
                        }
                        case 1182831320: {
                            var10000.iv = var10.oih(var10002.toString());
                            this.hb = 0;
                            this.nh = false;
                            this.addSettings(this.okd, this.edj, this.iv);
                            return;
                        }
                    }
                }
                var1 = 767424218;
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
        block87: {
            block86: {
                var2xx = null;
                var37 = null;
                var10 = -1599544353;
                if (this.mc.field_1724 == null) break block87;
                var10 = -916083322;
                block47: while (true) {
                    switch ((var10 + 216604394 ^ 131711077) + 673715922 + 1092978206 + 940650779 - 1427332477) {
                        case -1701989532: {
                            if (this.mc.field_1724.field_7512 instanceof class_1707) {
                                var2xx = (class_1707)this.mc.field_1724.field_7512;
                                var10 = -514632935;
                                break block86;
                            }
                            var10 = 500794609;
                            break block47;
                        }
                        case -850987328: {
                            if (this.nh) {
                                if (this.okd.ew().equals(DeliveryMode.bi)) {
                                    var6_5 = this.mc.field_1724.field_7512;
                                    if (!(var6_5 instanceof class_1707)) {
                                        this.nh = false;
                                        this.hb = 10;
                                        return;
                                    }
                                    var12 = (class_1707)var6_5;
                                    var4 = (var12.method_17388() + 4) * 9;
                                    var5 = var12.method_17388() * 9;
                                    block48: while (true) {
                                        var10 = 1362125289;
                                        while (true) {
                                            switch (var10 + 1008601801 + 1474236934 - 1937402956 + 1703622834 + 1342667181 - 1891970632) {
                                                case -2122140669: {
                                                    this.nh = false;
                                                    this.hb = 20;
                                                    return;
                                                }
                                                default: {
                                                    ++var5;
                                                    continue block48;
                                                }
                                                case -1233086845: 
                                            }
                                            if (var5 < var4) {
                                                if (var12.method_7611(var5).method_7677().method_31574(class_1802.field_8545)) {
                                                    this.mc.field_1761.method_2906(var12.field_7763, var5, 1, class_1713.field_7795, (class_1657)this.mc.field_1724);
                                                    this.hb = this.iv.fzg();
                                                    return;
                                                }
                                                var10 = 1170797869;
                                                continue;
                                            }
                                            var10 = 473071465;
                                        }
                                        break;
                                    }
                                }
                                var10 = -1517110435;
                                continue block47;
                            }
                            var10 = 1018323913;
                            continue block47;
                        }
                        case 32344752: {
                            if (this.mc.field_1724.field_7512 instanceof class_1707) {
                                var2xx = (class_1707)this.mc.field_1724.field_7512;
                                var10 = -1610060896;
                                break block86;
                            }
                            var10 = 1052656437;
                            break block47;
                        }
                        default: {
                            if (this.hb > 0) {
                                --this.hb;
                                return;
                            }
                            var10 = 2050565997;
                            continue block47;
                        }
                    }
                    break;
                }
                switch ((var10 ^ 941633103 ^ 822624307) + 1344051607 - 569952151 ^ 353318762 ^ 48531391) {
                    case 1425935448: {
                        var10000 = this.mc.method_1562();
                        var10002 = new StringBuilder("\u7f52\u7df2\u7ed2\u7ef2");
                        for (var10001 = 0; var10001 < 4; ++var10001) {
                            var52 = var10002.charAt(var10001) - 236;
                            var55 = (char)((((((var52 & 57344) >> 13 | var52 << 3) & 49152) >> 14 | ((var52 & 57344) >> 13 | var52 << 3) << 2) - 206 & 64512) >> 10 | ((((var52 & 57344) >> 13 | var52 << 3) & 49152) >> 14 | ((var52 & 57344) >> 13 | var52 << 3) << 2) - 206 << 6);
                            var10002.setCharAt(var10001, (char)((((((var52 & 57344) >> 13 | var52 << 3) & 49152) >> 14 | ((var52 & 57344) >> 13 | var52 << 3) << 2) - 206 & 64512) >> 10 | ((((var52 & 57344) >> 13 | var52 << 3) & 49152) >> 14 | ((var52 & 57344) >> 13 | var52 << 3) << 2) - 206 << 6));
                        }
                        var10000.method_45730(var10002.toString());
                        this.hb = 20;
                        return;
                    }
                }
                this.exj();
                this.hb = 10;
                return;
            }
            block51: while (true) {
                block88: {
                    block89: {
                        switch (((var10 ^ 410518811) - 255924149 ^ 2145491555) + 748645965 ^ 203945210 ^ 1621174) {
                            case -1643987166: {
                                if (var2xx.method_7611(17).method_7677().method_31574(class_1802.field_8545)) {
                                    this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, 17, 0, class_1713.field_7790, (class_1657)this.mc.field_1724);
                                    this.hb = 20;
                                    return;
                                }
                                var10 = -280443714;
                                continue block51;
                            }
                            case -929896020: {
                                if (var2xx.method_7611(13).method_7677().method_31574(class_1802.field_8545)) {
                                    if (InventoryUtil.iv(class_1802.field_8162, true).isEmpty()) {
                                        this.nh = true;
                                        return;
                                    }
                                    var10 = 1541879672;
                                    continue block51;
                                }
                                break block88;
                            }
                            case -829138377: {
                                if (var2xx.method_17388() != 3) {
                                    this.mc.field_1724.method_7346();
                                    this.hb = 10;
                                    return;
                                }
                                var10 = -1967060729;
                                continue block51;
                            }
                            case -749077561: {
                                return;
                            }
                            case -600421130: {
                                var33 = this.mc.field_1755.method_25440().getString();
                                var36 = 0;
                                var43 = new StringBuilder("\u1059\u1109\u1105\u10e5\u10f1\u1115\u1101\u0fd1\u105d\u10e1\u10fd\u10f1\u1125\u10e1\u1115\u1131");
                                var10 = 2063585461;
                                break;
                            }
                            case -297951784: {
                                this.exj();
                                this.hb = 20;
                                return;
                            }
                            default: {
                                var33 = this.mc.field_1755.method_25440().getString();
                                var36 = 0;
                                var43 = new StringBuilder("\u9f02\uc102\ucd02\uc902");
                                var10 = -871716624;
                                break;
                            }
                            case 621450269: {
                                if (var2xx.method_7611(11).method_7677().method_31574(class_1802.field_20399) && var2xx.method_7611(11).method_7677().method_7947() == 1) {
                                    this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, 11, 0, class_1713.field_7790, (class_1657)this.mc.field_1724);
                                    this.hb = 20;
                                    return;
                                }
                                var10 = 834154476;
                                continue block51;
                            }
                            case 1510721900: {
                                var33 = this.mc.field_1755.method_25440().getString();
                                var36 = 0;
                                var43 = new StringBuilder("\u107d\u947d\ub07d\ua47d\ud87d\u947d\uc87d\u807c\u247d\ud07d\u947d\ub47d\ucc7d");
                                var10 = -694440819;
                                break;
                            }
                            case 1952556886: {
                                this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, 23, 0, class_1713.field_7790, (class_1657)this.mc.field_1724);
                                this.hb = this.edj.fzg();
                                break block88;
                            }
                        }
                        block52: while (true) {
                            switch (((var10 - 947387369 ^ 684402789) - 1977065649 ^ 1570564778) - 749895428 - 1697393790) {
                                default: {
                                    var37 = var43;
                                    if (var36 >= 4) {
                                        var10 = -1564858134;
                                        break block52;
                                    }
                                    var70 = (var43.charAt(var36) ^ 243) + 15;
                                    var73 = (char)((((((var70 & 65535) >> 0 | var70 << 16) & 49152) >> 14 | ((var70 & 65535) >> 0 | var70 << 16) << 2) & 63488) >> 11 | ((((var70 & 65535) >> 0 | var70 << 16) & 49152) >> 14 | ((var70 & 65535) >> 0 | var70 << 16) << 2) << 5);
                                    var43.setCharAt(var36, (char)((((((var70 & 65535) >> 0 | var70 << 16) & 49152) >> 14 | ((var70 & 65535) >> 0 | var70 << 16) << 2) & 63488) >> 11 | ((((var70 & 65535) >> 0 | var70 << 16) & 49152) >> 14 | ((var70 & 65535) >> 0 | var70 << 16) << 2) << 5));
                                    ++var36;
                                    var10 = -871716624;
                                    continue block52;
                                }
                                case -1968347336: {
                                    var37 = var43;
                                    if (var36 >= 13) {
                                        var10 = 383977194;
                                        break block52;
                                    }
                                    var64 = (var43.charAt(var36) ^ 150) - 234;
                                    var67 = (char)((((((var64 & 65472) >> 6 | var64 << 10) & 49152) >> 14 | ((var64 & 65472) >> 6 | var64 << 10) << 2) & 65472) >> 6 | ((((var64 & 65472) >> 6 | var64 << 10) & 49152) >> 14 | ((var64 & 65472) >> 6 | var64 << 10) << 2) << 10);
                                    var43.setCharAt(var36, (char)((((((var64 & 65472) >> 6 | var64 << 10) & 49152) >> 14 | ((var64 & 65472) >> 6 | var64 << 10) << 2) & 65472) >> 6 | ((((var64 & 65472) >> 6 | var64 << 10) & 49152) >> 14 | ((var64 & 65472) >> 6 | var64 << 10) << 2) << 10));
                                    ++var36;
                                    var10 = -694440819;
                                    continue block52;
                                }
                                case 403375568: {
                                    var37 = var43;
                                    if (var36 >= 16) {
                                        var10 = 1444626367;
                                        break block52;
                                    }
                                    var58 = var43.charAt(var36);
                                    var61 = (char)(((((((var58 & 65472) >> 6 | var58 << 10) & 65472) >> 6 | ((var58 & 65472) >> 6 | var58 << 10) << 10) + 47 & 65472) >> 6 | ((((var58 & 65472) >> 6 | var58 << 10) & 65472) >> 6 | ((var58 & 65472) >> 6 | var58 << 10) << 10) + 47 << 10) + 44);
                                    var43.setCharAt(var36, (char)(((((((var58 & 65472) >> 6 | var58 << 10) & 65472) >> 6 | ((var58 & 65472) >> 6 | var58 << 10) << 10) + 47 & 65472) >> 6 | ((((var58 & 65472) >> 6 | var58 << 10) & 65472) >> 6 | ((var58 & 65472) >> 6 | var58 << 10) << 10) + 47 << 10) + 44));
                                    ++var36;
                                    var10 = 2063585461;
                                    continue block52;
                                }
                            }
                            break;
                        }
                        switch (var10 + 1624703252 - 116271899 + 1177433434 + 908591132 - 941667591 - 30124894) {
                            default: {
                                if (var33.contains(var37.toString())) {
                                    var15 = (var2xx.method_17388() + 4) * 9;
                                    var17 = var2xx.method_17388() * 9;
                                    block53: while (true) {
                                        var10 = 1023983243;
                                        block54: while (true) {
                                            switch ((var10 - 1331743219 - 1754620146 + 1140852306 - 1880743896 ^ 1939193567) + 669896362) {
                                                case -72453602: {
                                                    ++var17;
                                                    continue block53;
                                                }
                                                case 1398461353: {
                                                    if (var17 < var15) {
                                                        if (var2xx.method_7611(var17).method_7677().method_31574(class_1802.field_8545)) {
                                                            this.mc.field_1761.method_2906(var2xx.field_7763, var17, 1, class_1713.field_7794, (class_1657)this.mc.field_1724);
                                                            this.hb = this.edj.fzg();
                                                            return;
                                                        }
                                                        var10 = -2073746922;
                                                        continue block54;
                                                    }
                                                    var10 = 443878663;
                                                    continue block54;
                                                }
                                            }
                                            break;
                                        }
                                        break;
                                    }
                                    this.mc.field_1724.method_7346();
                                    this.hb = 10;
                                    return;
                                }
                                var10 = -206493992;
                                continue block51;
                            }
                            case -227677495: {
                                if (var33.contains(var37.toString())) {
                                    this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, 15, 1, class_1713.field_7794, (class_1657)this.mc.field_1724);
                                    this.hb = 10;
                                    this.nh = false;
                                    return;
                                }
                                var10 = -1044639294;
                                continue block51;
                            }
                            case 1057805300: 
                        }
                        if (!var33.contains(var37.toString())) break block89;
                        var14 = var2xx.method_7611(47).method_7677();
                        if (var14.method_31574(class_1802.field_8162)) {
                            this.hb = 2;
                            this.mc.field_1724.method_7346();
                            return;
                        }
                        var16 = class_1792.class_9635.method_59528((class_1937)this.mc.field_1687);
                        var18 = var14.method_7950(var16, (class_1657)this.mc.field_1724, (class_1836)class_1836.field_41070);
                        var6 = var18.iterator();
                        block55: while (true) {
                            var10 = -286269011;
                            while (true) {
                                switch (((var10 ^ 371358798) - 1452241083 ^ 815977652 ^ 345273115 ^ 253553664) + 495558117) {
                                    default: {
                                        if (!var6.hasNext()) ** GOTO lbl272
                                        var20 = (class_2561)var6.next();
                                        var21 = var20.toString();
                                        var43 = new StringBuilder("\u0087\u00a5\u00b9\u00be\u00ea\u0087\u00a5\u00a4\u00af\u00b3\u00ea\u009a\u00af\u00b8\u00ea\u0083\u00be\u00af\u00a7");
                                        for (var36 = 0; var36 < 19; ++var36) {
                                            var43.setCharAt(var36, (char)(var43.charAt(var36) - 210 + 245 - 214 + 179 ^ 202));
                                        }
                                        if (!var21.contains(var43.toString())) continue block55;
                                        var33 = var9 = var20.method_10866().toString();
                                        var36 = 0;
                                        var43 = new StringBuilder("\udffb\ufffa\u1ffa\u7ffb\u9ff9");
                                        block58: while (true) {
                                            var10 = 913843774;
                                            while (true) {
                                                switch ((var10 - 276210867 ^ 903434794) - 882265362 + 2040661090 - 214893275 - 1485698207) {
                                                    default: {
                                                        var41 = var43;
                                                        if (var36 < 5) {
                                                            var84 = var43.charAt(var36) - 43 + 169 - 107;
                                                            var118 = (var84 & 65520) >> 4;
                                                            var85 = (var84 & 65520) >> 4 | var84 << 12;
                                                            var119 = (((var84 & 65520) >> 4 | var84 << 12) & 65024) >> 9;
                                                            var86 = (char)(((var118 | var84 << 12) & 65024) >> 9 | ((var84 & 65520) >> 4 | var84 << 12) << 7);
                                                            var43.setCharAt(var36, (char)(var119 | var85 << 7));
                                                            ++var36;
                                                            continue block58;
                                                        }
                                                        var10 = 691138574;
                                                        break;
                                                    }
                                                    case 727575528: {
                                                        var41 = var43;
                                                        if (var36 >= 5) ** GOTO lbl260
                                                        var78 = var43.charAt(var36) - 161 ^ 17;
                                                        var81 = (char)((((((var78 & 49152) >> 14 | var78 << 2) & 65535) >> 0 | ((var78 & 49152) >> 14 | var78 << 2) << 16) & 65024) >> 9 | ((((var78 & 49152) >> 14 | var78 << 2) & 65535) >> 0 | ((var78 & 49152) >> 14 | var78 << 2) << 16) << 7);
                                                        var43.setCharAt(var36, (char)((((((var78 & 49152) >> 14 | var78 << 2) & 65535) >> 0 | ((var78 & 49152) >> 14 | var78 << 2) << 16) & 65024) >> 9 | ((((var78 & 49152) >> 14 | var78 << 2) & 65535) >> 0 | ((var78 & 49152) >> 14 | var78 << 2) << 16) << 7));
                                                        ++var36;
                                                        ** GOTO lbl270
lbl260:
                                                        // 1 sources

                                                        var10 = -409097386;
                                                    }
                                                }
                                                switch ((var10 + 1288947113 ^ 1183353294 ^ 906505879) + 130599994 + 284172109 + 695834861) {
                                                    case -2027660262: {
                                                        if (!var33.contains(var41.toString())) ** break;
                                                        break block55;
                                                    }
                                                    default: {
                                                        if (var33.contains(var41.toString())) break block55;
                                                        var33 = var21;
                                                        var36 = 0;
                                                        var43 = new StringBuilder("\u3c32\u34b2\u3532\u3ab2\u3332");
                                                    }
                                                }
lbl270:
                                                // 2 sources

                                                var10 = -1897061653;
                                            }
                                            break;
                                        }
lbl272:
                                        // 1 sources

                                        var10 = -712704206;
                                        break;
                                    }
                                    case 1673983827: {
                                        var19 = 0;
                                        block60: while (true) {
                                            var10 = 1100172082;
                                            block61: while (true) {
                                                switch ((var10 - 492634616 - 457730307 - 837618841 ^ 91889680) - 1950011127 ^ 1487206507) {
                                                    case 115662076: {
                                                        if (var19 < 44) {
                                                            var7 = var2xx.method_7611(var19).method_7677();
                                                            if (var7.method_31574(class_1802.field_8545) && !((var8 = this.qk(var7.method_7950(var16, (class_1657)this.mc.field_1724, (class_1836)class_1836.field_41070))) <= 800.0)) {
                                                                this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, var19, 1, class_1713.field_7794, (class_1657)this.mc.field_1724);
                                                                this.hb = 10;
                                                                return;
                                                            }
                                                            ++var19;
                                                            continue block60;
                                                        }
                                                        var10 = 788648587;
                                                        continue block61;
                                                    }
                                                }
                                                break;
                                            }
                                            break;
                                        }
                                        this.hb = 40;
                                        this.mc.field_1724.method_7346();
                                        return;
                                    }
                                }
                            }
                            break;
                        }
                        this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, 47, 1, class_1713.field_7794, (class_1657)this.mc.field_1724);
                        this.hb = 5;
                        return;
                    }
                    var10 = 2110629246;
                    continue;
                }
                var10 = -1004539383;
            }
        }
    }

    public double qk(List var1) {
        String var8;
        Matcher var6;
        int var11 = 1843119332;
        var11 = var1 != null && !var1.isEmpty() ? -1246940002 : -1917729008;
        switch ((var11 ^ 0x7B3DD5A4 ^ 0x7592180E) - 2000681524 + 1882224892 - 1975250029 ^ 0x11FDADBB) {
            case 397357230: {
                return -1.0;
            }
        }
        Iterator var2 = var1.iterator();
        block6: while (true) {
            var11 = 0x64444886;
            while (true) {
                switch ((var11 - 1876343689 - 1080347911 + 1227565992 ^ 0x27D99BC3 ^ 0x1838297C) + 1459193725) {
                    case -1781949277: {
                        return -1.0;
                    }
                }
                if (var2.hasNext()) {
                    class_2561 var3 = (class_2561)var2.next();
                    String var4 = var3.getString().trim();
                    boolean var10000 = false;
                    StringBuilder var10001 = new StringBuilder("\\$(\\d+(?:[.,]\\d+)?)([KMBkmb]?)\\s+each");
                    Pattern var5 = Pattern.compile("\\$(\\d+(?:[.,]\\d+)?)([KMBkmb]?)\\s+each", 2);
                    var6 = var5.matcher(var4);
                    if (!var6.find()) continue block6;
                    break block6;
                }
                var11 = 1749156993;
            }
            break;
        }
        String var7 = var6.group(1).replace(",", "");
        String var10 = var8 = var6.group(2).toUpperCase();
        String var9 = var7;
        return MathUtil.dns(var9 + var10);
    }

    public void exj() {
        class_634 var10000 = this.mc.method_1562();
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("order shulker box");
        var10000.method_45730("order shulker box");
    }

    public void vw() {
        this.hb = 0;
        this.nh = false;
    }

    public static native void guard();

    static {
        Loader.init(AutoShulkerBuy.class);
    }
}

