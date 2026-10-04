/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 *  net.minecraft.class_1661
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_1922
 *  net.minecraft.class_2246
 *  net.minecraft.class_2338
 *  net.minecraft.class_2350
 *  net.minecraft.class_238
 *  net.minecraft.class_239
 *  net.minecraft.class_243
 *  net.minecraft.class_265
 *  net.minecraft.class_2680
 *  net.minecraft.class_3959
 *  net.minecraft.class_3959$class_242
 *  net.minecraft.class_3959$class_3960
 *  net.minecraft.class_3965
 */
package kr;

import kr.BooleanSetting;
import kr.EnumSetting;
import kr.EventHandler;
import kr.InputUtil;
import kr.InventoryUtil;
import kr.KeybindSetting;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.SafeAnchorBlock;
import kr.WorldHelper;
import kr.WorldTickEvent;
import kr.bp;
import net.minecraft.class_1297;
import net.minecraft.class_1661;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1922;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3959;
import net.minecraft.class_3965;

public class SafeAnchor
extends Module {
    public KeybindSetting vi;
    public EnumSetting jw;
    public BooleanSetting zc;
    public NumberSetting duo;
    public NumberSetting mt;
    public int ut;
    public int sc;
    public boolean ku;
    public class_2338 uc;

    public SafeAnchor() {
        super("Safe Anchor", "Automatically Places Safe Anchor", -1, ModuleCategory.COMBAT);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Safe Anchor");
        String var2 = "Safe Anchor";
        boolean var16 = false;
        StringBuilder var35 = new StringBuilder("Automatically Places Safe Anchor");
        var10001 = false;
        var10002 = new StringBuilder("Activate Key");
        KeybindSetting var5 = new KeybindSetting("Activate Key", 86, false);
        boolean var20 = false;
        var35 = new StringBuilder("Key that starts double anchoring");
        this.vi = var5.cs("Key that starts double anchoring");
        var10001 = false;
        var10002 = new StringBuilder("Mode");
        this.jw = new EnumSetting<SafeAnchorBlock>("Mode", SafeAnchorBlock.q, SafeAnchorBlock.class);
        var10001 = false;
        var10002 = new StringBuilder("Switch Delay");
        BooleanSetting var10 = new BooleanSetting("Switch Delay", true);
        boolean var26 = false;
        var35 = new StringBuilder("Will explode anchor if disabled");
        this.zc = var10.aud("Will explode anchor if disabled");
        var10001 = false;
        var10002 = new StringBuilder("Switch Delay");
        this.duo = new NumberSetting("Switch Delay", 0.0, 20.0, 0.0, 1.0);
        var10001 = false;
        var10002 = new StringBuilder("Totem Slot");
        this.mt = new NumberSetting("Totem Slot", 1.0, 9.0, 1.0, 1.0);
        this.ut = 0;
        this.sc = 0;
        this.ku = false;
        this.uc = null;
        this.addSettings(this.jw, this.zc, this.duo, this.mt, this.vi);
    }

    @Override
    public void onEnable() {
        super.onEnable();
    }

    @Override
    public void onDisable() {
        super.onDisable();
    }

    @EventHandler
    public void gd(WorldTickEvent var1) {
        int var5 = -291514365;
        if (this.mc.field_1755 == null) {
            var5 = -864166787;
            block26: while (true) {
                switch (((var5 - 895613603 - 147335200 ^ 0x77BAF871) + 1602294066 ^ 0xC85882F) - 668138876) {
                    case -1841135448: {
                        if (!this.qki()) {
                            return;
                        }
                        var5 = -614761424;
                        continue block26;
                    }
                    case -1036795845: {
                        class_3965 var2;
                        class_239 class_2392 = this.mc.field_1765;
                        if (class_2392 instanceof class_3965 && !WorldHelper.zz((var2 = (class_3965)class_2392).method_17777(), class_2246.field_10124)) {
                            var5 = -811492780;
                            block27: while (true) {
                                switch ((var5 + 315074733 + 1037652255 ^ 0x10BE736D) - 706979607 - 1403369182 + 1558453401) {
                                    case -1738674844: {
                                        if (this.sc != 4) {
                                            var5 = 1944400989;
                                            continue block27;
                                        }
                                        InventoryUtil.vtj(this.mt.fzg() - 1);
                                        var5 = 1250976871;
                                        break block27;
                                    }
                                    case -1286399000: {
                                        if (this.sc != 5) {
                                            var5 = 2126689397;
                                            continue block27;
                                        }
                                        if (this.uc == null || WorldHelper.zz(var2.method_17777(), class_2246.field_23152)) {
                                            var5 = -131795091;
                                            continue block27;
                                        }
                                        class_3965 var8 = this.le(this.uc, class_2350.field_11036);
                                        WorldHelper.cy(var8, true);
                                        var5 = 1250976871;
                                        break block27;
                                    }
                                    case -1091003440: {
                                        if (this.sc == 6) {
                                            this.ku = false;
                                            this.sc = 0;
                                            this.uc = null;
                                            this.nz();
                                            return;
                                        }
                                        var5 = 1250976871;
                                        break block27;
                                    }
                                    case -896768659: {
                                        if (this.sc != 2) {
                                            var5 = 1219433382;
                                            continue block27;
                                        }
                                        if (this.uc == null || WorldHelper.zz(var2.method_17777(), class_2246.field_23152)) {
                                            var5 = 83580926;
                                            continue block27;
                                        }
                                        class_2350 var7 = this.mc.field_1724.method_5735();
                                        if (this.mc.field_1724.method_36455() > 45.0f) {
                                            var7 = class_2350.field_11033;
                                            var5 = -1518328167;
                                        } else {
                                            var5 = 1749702632;
                                        }
                                        while (true) {
                                            switch (((var5 ^ 0x33EF40C2) - 1458852218 + 117339006 ^ 0x30CFB209) - 2113510284 + 1216407211) {
                                                case 99079750: {
                                                    if (!(this.mc.field_1724.method_36455() < -45.0f)) break;
                                                    var7 = class_2350.field_11036;
                                                    break;
                                                }
                                                default: {
                                                    class_3965 var4 = this.le(this.uc, var7);
                                                    WorldHelper.cy(var4, true);
                                                    var5 = -647205494;
                                                    break block27;
                                                }
                                            }
                                            var5 = -1518328167;
                                        }
                                    }
                                    default: {
                                        if (this.ut < this.duo.fzg()) {
                                            ++this.ut;
                                            return;
                                        }
                                        var5 = 508935932;
                                        continue block27;
                                    }
                                    case 607969611: {
                                        WorldHelper.cy(var2, true);
                                        var5 = -647205494;
                                        break block27;
                                    }
                                    case 932593912: {
                                        WorldHelper.cy(var2, true);
                                        var5 = 1250976871;
                                        break block27;
                                    }
                                    case 1293421055: {
                                        if (this.sc != 1) {
                                            var5 = -1422992424;
                                            continue block27;
                                        }
                                        class_2338 var6 = var2.method_17777();
                                        if (this.mc.field_1687.method_8320(var6).method_45474()) {
                                            this.uc = var6;
                                            var5 = -1607656247;
                                        } else {
                                            var5 = 1440544243;
                                        }
                                        block29: while (true) {
                                            switch (((var5 - 2067692976 ^ 0x45C4E190) - 1096736644 ^ 0x1AE9303D ^ 0x4151224F) - 884639977) {
                                                case -779542700: {
                                                    this.uc = var6.method_10093(var2.method_17780());
                                                    var5 = -1607656247;
                                                    continue block29;
                                                }
                                            }
                                            break;
                                        }
                                        WorldHelper.cy(var2, true);
                                        InventoryUtil.vzb(class_1802.field_8801);
                                        var5 = 1250976871;
                                        break block27;
                                    }
                                    case 1566804553: {
                                        if (this.sc != 0) {
                                            var5 = 748830314;
                                            continue block27;
                                        }
                                        InventoryUtil.vzb(class_1802.field_23141);
                                        var5 = 1250976871;
                                        break block27;
                                    }
                                    case 1762213059: {
                                        if (this.sc != 3) {
                                            var5 = 1499227105;
                                            continue block27;
                                        }
                                        this.js();
                                        var5 = 1250976871;
                                    }
                                }
                                break;
                            }
                            block30: while (true) {
                                switch ((var5 ^ 0x291B7E66) - 1900968371 + 118791663 - 945481293 + 531165384 + 330342227) {
                                    case -2126781962: {
                                        if (this.jw.zke(SafeAnchorBlock.q)) {
                                            InventoryUtil.vzb(class_1802.field_8801);
                                            break;
                                        }
                                        var5 = 1040718309;
                                        continue block30;
                                    }
                                    case -1479002739: {
                                        InventoryUtil.vzb(class_1802.field_8281);
                                        break;
                                    }
                                    default: {
                                        ++this.sc;
                                        return;
                                    }
                                }
                                var5 = 1250976871;
                            }
                        }
                        this.ku = false;
                        this.nz();
                        return;
                    }
                    case 515259621: {
                        if (!this.ku && !this.ej()) {
                            return;
                        }
                        var5 = 786628314;
                        continue block26;
                    }
                }
                if (this.mc.field_1724 == null) {
                    return;
                }
                var5 = 1591689067;
            }
        }
    }

    public void js() {
    }

    public boolean qki() {
        int var7 = -736926501;
        class_1661 var1 = this.mc.field_1724.method_31548();
        boolean var2 = false;
        boolean var3 = false;
        boolean var4 = false;
        int var5 = 0;
        block9: while (true) {
            var7 = -1405590403;
            block10: while (true) {
                switch (var7 - 143706341 + 855834059 - 399901430 ^ 0xF660D7C ^ 0x16F9454C ^ 0xE11E496) {
                    default: {
                        if (var5 < 9) {
                            class_1799 var6 = var1.method_5438(var5);
                            if (var6.method_7909().equals(class_1802.field_23141)) {
                                var2 = true;
                            }
                            var7 = -1534119367;
                            block11: while (true) {
                                switch (((var7 ^ 0x3AF27CC5) - 1267744397 ^ 0x7868ECA0) - 1661268253 - 625923089 - 701671813) {
                                    case -1420257259: {
                                        ++var5;
                                        continue block9;
                                    }
                                    case -956060815: {
                                        var4 = true;
                                        break;
                                    }
                                    case -323759976: {
                                        if (!this.jw.zke(SafeAnchorBlock.pj) && !var6.method_7909().equals(class_1802.field_8281)) break;
                                        var7 = 1981893076;
                                        continue block11;
                                    }
                                    default: {
                                        if (var6.method_7909().equals(class_1802.field_8801)) {
                                            var3 = true;
                                        }
                                        var7 = 145845949;
                                        continue block11;
                                    }
                                }
                                var7 = 1247433776;
                            }
                        }
                        var7 = 1391634422;
                        continue block10;
                    }
                    case -1428323374: {
                        return false;
                    }
                    case 1912632640: 
                }
                if (var2 && var3 && var4) {
                    return true;
                }
                var7 = -1430848124;
            }
            break;
        }
    }

    public boolean ej() {
        int var2 = -168563;
        int var1 = this.vi.fh();
        var2 = var1 != -1 && InputUtil.mc(var1) ? 1591346720 : -1682544040;
        switch (var2 - 1833490665 - 1895096866 - 2015255618 - 1299900243 + 26353897 ^ 0x4EACBAD0) {
            default: {
                this.nz();
                return false;
            }
            case -231107911: 
        }
        this.ku = true;
        return true;
    }

    public void nz() {
        this.ut = 0;
    }

    public class_3965 le(class_2338 var1, class_2350 var2) {
        int var31 = 1026005814;
        class_243 var3 = this.mc.field_1724.method_33571();
        float var4 = this.mc.field_1724.method_36454();
        float var5 = this.mc.field_1724.method_36455();
        class_2680 var6 = this.mc.field_1687.method_8320(var1);
        class_265 var7 = var6.method_26218((class_1922)this.mc.field_1687, var1);
        class_238 var8 = var7.method_1110() ? new class_238(var1) : var7.method_1107().method_996(var1);
        class_243 var9 = switch (((switch ((bp.cuj[var2.ordinal()] - 733037103 - 851552456 ^ 0x6802971A ^ 0x6D8DB747) + 700271723 - 1671947121) {
            case 1779932746 -> 676521324;
            case 1779932747 -> 793633854;
            case 1779932748 -> 228671674;
            case 1779932749 -> 1590446570;
            case 1779932752 -> 1605441467;
            case 1779932753 -> 912073223;
            default -> 1591398393;
        }) ^ 0x2D512DF6) - 251163138 - 491643680 + 1108622480 + 664804710 ^ 0x7400BEBB) {
            case -1001487974 -> new class_243(var8.method_1005().field_1352, var8.field_1322, var8.method_1005().field_1350);
            case -990291880 -> var8.method_1005();
            case -989079989 -> new class_243(var8.field_1323, var8.method_1005().field_1351, var8.method_1005().field_1350);
            case 710855835 -> new class_243(var8.field_1320, var8.method_1005().field_1351, var8.method_1005().field_1350);
            case 746236542 -> new class_243(var8.method_1005().field_1352, var8.field_1325, var8.method_1005().field_1350);
            default -> new class_243(var8.method_1005().field_1352, var8.method_1005().field_1351, var8.field_1324);
            case 1267363879 -> new class_243(var8.method_1005().field_1352, var8.method_1005().field_1351, var8.field_1321);
        };
        class_243 var10 = var9.method_1020(var3);
        float var11 = (float)Math.toDegrees(Math.atan2(var10.field_1350, var10.field_1352)) - 90.0f;
        float var12 = (float)(-Math.toDegrees(Math.atan2(var10.field_1351, Math.sqrt(var10.field_1352 * var10.field_1352 + var10.field_1350 * var10.field_1350))));
        float var13 = var4;
        float var14 = var5;
        int var15 = 0;
        int var16 = 0;
        block23: while (true) {
            var31 = -2117471431;
            while (true) {
                switch ((var31 + 1015692416 + 162334050 ^ 0x2A1940A0) + 1675882699 + 140502529 ^ 0x251B7615) {
                    default: {
                        class_243 var33 = var9;
                        return new class_3965(var33, var2, var1, false);
                    }
                    case 1799830162: 
                }
                if (var16 < 10000) {
                    float var17 = var11 - var13;
                    float var18 = var12 - var14;
                    block25: while (true) {
                        var31 = -995960971;
                        block26: while (true) {
                            switch ((var31 + 669247992 ^ 0x42EE2940 ^ 0x53C92F67) + 1157836913 ^ 0x726F0808 ^ 0x765610DE) {
                                case -658113036: {
                                    if (!(var17 < -180.0f)) {
                                        var31 = 1662868547;
                                        continue block26;
                                    }
                                    var17 += 360.0f;
                                    break;
                                }
                                case -619681701: {
                                    float var19 = (float)Math.sqrt(var17 * var17 + var18 * var18);
                                    float var20 = Math.max(0.01f, var19 * 0.05f);
                                    float var21 = var20 + (float)(Math.random() * (double)var20 * 0.5);
                                    float var22 = var20 + (float)(Math.random() * (double)var20 * 0.5);
                                    float var32 = var14 + Math.signum(var18) * Math.min(Math.abs(var18), var22);
                                    var14 = Math.max(-90.0f, Math.min(90.0f, var32));
                                    double var23 = Math.toRadians((var13 += Math.signum(var17) * Math.min(Math.abs(var17), var21)) + 90.0f);
                                    double var25 = Math.toRadians(var14);
                                    class_243 var27 = new class_243(Math.cos(var25) * Math.cos(var23), -Math.sin(var25), Math.cos(var25) * Math.sin(var23));
                                    class_243 var28 = var3.method_1019(var27.method_1021(10.0));
                                    class_3965 var29 = this.mc.field_1687.method_17742(new class_3959(var3, var28, class_3959.class_3960.field_17559, class_3959.class_242.field_1348, (class_1297)this.mc.field_1724));
                                    if (var29 != null && var29.method_17777().equals((Object)var1) && ++var15 > 5 && Math.random() < 0.2) {
                                        class_243 var30 = var29.method_17784();
                                        return new class_3965(var30, var2, var1, false);
                                    }
                                    ++var16;
                                    continue block23;
                                }
                                default: {
                                    if (!(var17 > 180.0f)) break;
                                    var17 -= 360.0f;
                                    continue block25;
                                }
                            }
                            var31 = 1593493662;
                        }
                        break;
                    }
                }
                var31 = -927869251;
            }
            break;
        }
    }
}

