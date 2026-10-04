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
 */
package kr;

import dev.krypton.nativ.Loader;
import java.util.ArrayList;
import kr.BooleanSetting;
import kr.EnumSetting;
import kr.EventHandler;
import kr.InventoryUtil;
import kr.ItemSetting;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.SellMode;
import kr.StringSetting;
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

public class AutoSell
extends Module {
    public EnumSetting jw;
    public ItemSetting hi;
    public StringSetting ni;
    public NumberSetting wb;
    public BooleanSetting jc;
    public int hb;
    public boolean su;

    public AutoSell() {
        super("Auto Sell", "Automatically Sells Chosen Item", -1, ModuleCategory.DONUT);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Auto Sell");
        String var2 = "Auto Sell";
        boolean var16 = false;
        StringBuilder var35 = new StringBuilder("Automatically Sells Chosen Item");
        var10001 = false;
        var10002 = new StringBuilder("Mode");
        this.jw = new EnumSetting<SellMode>("Mode", SellMode.obg, SellMode.class);
        var10001 = false;
        var10002 = new StringBuilder("Item");
        this.hi = new ItemSetting("Item", class_1802.field_17498);
        var10001 = false;
        var10002 = new StringBuilder("Who To Sell");
        this.ni = new StringSetting("Who To Sell", "");
        var10001 = false;
        var10002 = new StringBuilder("Delay");
        NumberSetting var11 = new NumberSetting("Delay", 0.0, 20.0, 2.0, 1.0);
        boolean var26 = false;
        var35 = new StringBuilder("What should be delay in ticks");
        this.wb = var11.oih("What should be delay in ticks");
        var10001 = false;
        var10002 = new StringBuilder("Quick Deliver");
        BooleanSetting var14 = new BooleanSetting("Quick Deliver", true);
        boolean var30 = false;
        var35 = new StringBuilder("Move all matching items at once using vanilla shift-double-click pattern");
        this.jc = var14.aud("Move all matching items at once using vanilla shift-double-click pattern");
        this.addSettings(this.jw, this.hi, this.ni, this.wb, this.jc);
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
        block105: {
            block104: {
                var12 = 1092682497;
                var2xx = null;
                if (this.mc.field_1724 == null) break block105;
                var12 = 1454250968;
                block57: while (true) {
                    switch (((var12 ^ 1568470980) - 195202992 ^ 275987746 ^ 224155885) - 21969108 - 966955713) {
                        default: {
                            if (!this.jw.ew().equals(SellMode.obg)) {
                                var12 = -1340868354;
                                continue block57;
                            }
                            if (this.mc.field_1724.field_7512 instanceof class_1707 && (var2xx = (class_1707)this.mc.field_1724.field_7512).method_17388() == 4) {
                                var12 = -1550714764;
                                break block104;
                            }
                            var12 = 46234222;
                            break block57;
                        }
                        case -1041150288: {
                            if (this.mc.field_1724.field_7512 instanceof class_1707 && (var2xx = (class_1707)this.mc.field_1724.field_7512) != null) {
                                var12 = -347409154;
                                break block104;
                            }
                            var12 = -273143063;
                            break block57;
                        }
                        case -500339186: {
                            if (this.hb > 0) {
                                --this.hb;
                                return;
                            }
                            var12 = -1936415896;
                            continue block57;
                        }
                    }
                    break;
                }
                switch (var12 - 11624331 + 1294559555 - 1801928039 + 160941946 + 1827775233 + 672422734) {
                    default: {
                        var54 = this.mc.method_1562();
                        var58 = false;
                        var67 = new StringBuilder("sell");
                        var54.method_45730("sell");
                        this.hb = 20;
                        return;
                    }
                    case 1869004035: 
                }
                var14 = this.oy();
                var10001 = false;
                var10002 = new StringBuilder("Air");
                if (var14.equals("Air")) {
                    this.hb = 20;
                    return;
                }
                var12 = -98350283;
                block58: while (true) {
                    switch ((var12 - 628384939 ^ 411811101) + 829894887 + 1605362434 ^ 1668507448 ^ 593169590) {
                        case 493093902: {
                            if (!this.ni.kk().isEmpty()) {
                                var38 = this.ni.kk();
                                var10 = var14;
                                var14 = var10 + " " + var38;
                            }
                            var12 = 583593395;
                            continue block58;
                        }
                    }
                    break;
                }
                var10000 = this.mc.method_1562();
                var11 = var14;
                var57 = new StringBuilder();
                var65 = false;
                var79 = new StringBuilder("order ");
                var10000.method_45730(var57.append("order ").append(var11).toString());
                this.hb = 20;
                return;
            }
            block59: while (true) {
                switch (((var12 + 463707812 ^ 1766571334) - 120545293 ^ 1048626500) + 1673176486 + 776077916) {
                    default: {
                        if (InventoryUtil.kv(class_1802.field_8162) > 0) {
                            var17 = this.hi.lpw();
                            var19 = this.mc.field_1724.field_7512.field_7763;
                            var21 = new ArrayList<Integer>();
                            var24 = class_1799.field_8037;
                            var26 = 36;
                            block60: while (true) {
                                var12 = 335056218;
                                block61: while (true) {
                                    switch ((var12 + 457099382 - 866991803 - 469849499 ^ 682861792) - 2093329580 - 413057867) {
                                        case 620627567: {
                                            this.hb = 10;
                                            return;
                                        }
                                        case 903447996: {
                                            if (var21.isEmpty()) {
                                                var12 = -952000922;
                                                continue block61;
                                            }
                                            if (!this.jc.ax() || var21.size() <= 1) {
                                                var12 = 1568610183;
                                                continue block61;
                                            }
                                            var26 = (Integer)var21.get(0);
                                            this.mc.field_1761.method_2906(var19, var26, 0, class_1713.field_7790, (class_1657)this.mc.field_1724);
                                            var34 = 1;
                                            block62: while (true) {
                                                var12 = 1434407793;
                                                block63: while (true) {
                                                    switch ((var12 - 685267461 + 1361280674 - 1900540135 ^ 1049017607) - 1474893890 - 565997776) {
                                                        case -1201753842: {
                                                            if (var34 < var21.size()) {
                                                                this.mc.field_1761.method_2906(var19, ((Integer)var21.get(var34)).intValue(), 0, class_1713.field_7794, (class_1657)this.mc.field_1724);
                                                                ++var34;
                                                                continue block62;
                                                            }
                                                            var12 = -712245839;
                                                            continue block63;
                                                        }
                                                    }
                                                    break;
                                                }
                                                break;
                                            }
                                            this.mc.field_1761.method_2906(var19, var26, 0, class_1713.field_7790, (class_1657)this.mc.field_1724);
                                            this.mc.field_1761.method_2906(var19, var26, 0, class_1713.field_7794, (class_1657)this.mc.field_1724);
                                            break block60;
                                        }
                                        default: {
                                            if (var26 <= 71) {
                                                var33 = (class_1799)this.mc.field_1724.field_7512.method_7602().get(var26);
                                                var12 = !var33.method_7960() ? (var33.method_7909() != var17 ? 634015792 : -722750125) : 634015792;
                                                block64: while (true) {
                                                    switch ((var12 + 1026534104 - 911950884 ^ 408494592 ^ 656939584) - 1649944004 - 1399704436) {
                                                        default: {
                                                            if (!class_1799.method_31577((class_1799)var24, (class_1799)var33)) break;
                                                            var21.add(var26);
                                                            break;
                                                        }
                                                        case 787165967: {
                                                            if (!var24.method_7960()) {
                                                                var12 = -4706455;
                                                                continue block64;
                                                            }
                                                            var24 = var33;
                                                            var21.add(var26);
                                                            break;
                                                        }
                                                        case 1579785580: {
                                                            ++var26;
                                                            continue block60;
                                                        }
                                                    }
                                                    var12 = 634015792;
                                                }
                                            }
                                            var12 = 402529587;
                                            continue block61;
                                        }
                                        case 1817739088: {
                                            var27 = var21.iterator();
                                            while (var27.hasNext()) {
                                                var32 = (Integer)var27.next();
                                                this.mc.field_1761.method_2906(var19, var32, 1, class_1713.field_7794, (class_1657)this.mc.field_1724);
                                                this.hb = this.wb.fzg();
                                                if (this.wb.fzg() == 0) continue;
                                                return;
                                            }
                                            break block60;
                                        }
                                    }
                                    break;
                                }
                                break;
                            }
                            this.hb = 5;
                            return;
                        }
                        var12 = 1762026854;
                        continue block59;
                    }
                    case -905646424: {
                        if (var2xx.method_17388() != 3) break;
                        this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, 15, 1, class_1713.field_7794, (class_1657)this.mc.field_1724);
                        this.hb = 10;
                        this.su = true;
                        return;
                    }
                    case -701055022: {
                        this.hb = 20;
                        return;
                    }
                    case -691268421: {
                        if (var2xx.method_17388() != 4) ** GOTO lbl239
                        var16 = InventoryUtil.kv(class_1802.field_8162);
                        if (var16 > 0) {
                            if (this.su && var16 == 36) {
                                this.su = false;
                                this.mc.field_1724.method_7346();
                                return;
                            }
                            var12 = -572462071;
                        } else {
                            var12 = -1312726405;
                        }
                        block66: while (true) {
                            switch (var12 - 1233498706 - 1405282380 + 1819893088 - 734799578 + 592763572 - 1749220071) {
                                default: {
                                    this.mc.field_1724.method_7346();
                                    this.hb = 10;
                                    return;
                                }
                                case 1012361150: 
                            }
                            var18 = this.hi.lpw();
                            var20 = this.mc.field_1724.field_7512.field_7763;
                            var23 = new ArrayList<Integer>();
                            var25 = class_1799.field_8037;
                            var29 = 36;
                            block67: while (true) {
                                var12 = 989595480;
                                block68: while (true) {
                                    switch (var12 - 526534446 + 461790062 - 493161800 - 81995475 + 1119771790 - 458038975) {
                                        default: {
                                            if (var23.isEmpty()) {
                                                var12 = -1312726405;
                                                continue block66;
                                            }
                                            if (!this.jc.ax() || var23.size() <= 1) ** GOTO lbl199
                                            var29 = (Integer)var23.get(0);
                                            this.mc.field_1761.method_2906(var20, var29, 0, class_1713.field_7790, (class_1657)this.mc.field_1724);
                                            var37 = 1;
                                            block69: while (true) {
                                                var12 = 1926639092;
                                                block70: while (true) {
                                                    switch (((var12 ^ 1915692274) - 296541084 - 337128105 ^ 1868151903) - 193682034 ^ 2124365508) {
                                                        default: {
                                                            if (var37 < var23.size()) {
                                                                this.mc.field_1761.method_2906(var20, ((Integer)var23.get(var37)).intValue(), 0, class_1713.field_7794, (class_1657)this.mc.field_1724);
                                                                ++var37;
                                                                continue block69;
                                                            }
                                                            var12 = 570349930;
                                                            continue block70;
                                                        }
                                                        case 1263980126: 
                                                    }
                                                    break;
                                                }
                                                break;
                                            }
                                            this.mc.field_1761.method_2906(var20, var29, 0, class_1713.field_7790, (class_1657)this.mc.field_1724);
                                            this.mc.field_1761.method_2906(var20, var29, 0, class_1713.field_7794, (class_1657)this.mc.field_1724);
                                            ** GOTO lbl237
lbl199:
                                            // 1 sources

                                            var12 = 1684586704;
                                            continue block68;
                                        }
                                        case 1011426636: {
                                            if (var29 < 72) {
                                                var36 = (class_1799)this.mc.field_1724.field_7512.method_7602().get(var29);
                                                var12 = !var36.method_7960() ? (var36.method_7909() != var18 ? -1552743031 : 74416433) : -1552743031;
                                                block71: while (true) {
                                                    switch (((var12 ^ 225114317) - 274142527 - 1286895685 + 1568690040 ^ 1723693291) - 811692648) {
                                                        case -1747823253: {
                                                            ++var29;
                                                            continue block67;
                                                        }
                                                        default: {
                                                            if (var25.method_7960()) {
                                                                var25 = var36;
                                                                var23.add(var29);
                                                                var12 = -1552743031;
                                                                continue block71;
                                                            }
                                                            var12 = 485116038;
                                                            continue block71;
                                                        }
                                                        case 1189517420: 
                                                    }
                                                    if (class_1799.method_31577((class_1799)var25, (class_1799)var36)) {
                                                        var23.add(var29);
                                                    }
                                                    var12 = -1552743031;
                                                }
                                            }
                                            var12 = 826638829;
                                            continue block68;
                                        }
                                        case 1706417860: {
                                            var30 = var23.iterator();
lbl229:
                                            // 2 sources

                                            while (var30.hasNext()) {
                                                var35 = (Integer)var30.next();
                                                this.mc.field_1761.method_2906(var20, var35, 1, class_1713.field_7794, (class_1657)this.mc.field_1724);
                                                this.hb = this.wb.fzg();
                                                if (this.wb.fzg() == 0) continue;
                                                return;
                                            }
                                            ** GOTO lbl237
                                        }
                                    }
                                    break;
                                }
                                break;
                            }
                            break;
                        }
                        ** GOTO lbl229
lbl237:
                        // 2 sources

                        this.hb = 5;
                        return;
lbl239:
                        // 1 sources

                        var12 = 1230553093;
                        continue block59;
                    }
                    case -386813035: {
                        if (var2xx.method_17388() != 6) ** GOTO lbl336
                        var15 = var2xx.method_7611(47).method_7677();
                        if (var15.method_31574(class_1802.field_8162)) {
                            this.hb = 2;
                            this.mc.field_1724.method_7346();
                            return;
                        }
                        var4 = class_1792.class_9635.method_59528((class_1937)this.mc.field_1687);
                        var5 = var15.method_7950(var4, (class_1657)this.mc.field_1724, (class_1836)class_1836.field_41070);
                        var6 = var5.iterator();
                        block73: while (true) {
                            var12 = 1650471364;
                            while (true) {
                                switch (var12 + 1580879728 + 1685822843 - 1457276337 + 1746083598 - 729941427 ^ 649539344) {
                                    case -1953948435: {
                                        var22 = 0;
                                        block75: while (true) {
                                            var12 = 767057092;
                                            while (true) {
                                                switch ((var12 - 2011751410 + 555293538 - 1470446603 ^ 381080107) - 924563515 - 361020253) {
                                                    case -1173947947: {
                                                        this.hb = 40;
                                                        this.mc.field_1724.method_7346();
                                                        return;
                                                    }
                                                    default: {
                                                        this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, var22, 1, class_1713.field_7794, (class_1657)this.mc.field_1724);
                                                        this.hb = 10;
                                                        return;
                                                    }
                                                    case 345844556: {
                                                        ++var22;
                                                        continue block75;
                                                    }
                                                    case 492115562: 
                                                }
                                                if (var22 < 44) {
                                                    if (!var2xx.method_7611(var22).method_7677().method_31574(this.hi.lpw())) {
                                                        var12 = 637555050;
                                                        continue;
                                                    }
                                                    var12 = -1138623641;
                                                    continue;
                                                }
                                                var12 = -1098464287;
                                            }
                                            break;
                                        }
                                    }
                                }
                                if (!var6.hasNext()) ** GOTO lbl331
                                var7 = (class_2561)var6.next();
                                var8 = var7.toString();
                                var69 = new StringBuilder("\u629c\ua69c\uae9c\ub09c\u089c\u629c\ua69c\ua49c\u929c\uba9c\u089c\u689c\u929c\uac9c\u089c\u5a9c\ub09c\u929c\ua29c");
                                for (var60 = 0; var60 < 19; ++var60) {
                                    var87 = var69.charAt(var60) - 152;
                                    var110 = (var87 & 65528) >> 3;
                                    var88 = (var87 & 65528) >> 3 | var87 << 13;
                                    var111 = (((var87 & 65528) >> 3 | var87 << 13) & 65472) >> 6;
                                    var89 = (char)((((var110 | var87 << 13) & 65472) >> 6 | ((var87 & 65528) >> 3 | var87 << 13) << 10) - 242 - 242);
                                    var69.setCharAt(var60, (char)((var111 | var88 << 10) - 242 - 242));
                                }
                                if (!var8.contains(var69.toString())) continue block73;
                                var55 = var9 = var7.method_10866().toString();
                                var60 = 0;
                                var69 = new StringBuilder("\u0332\u034e\u034a\u033e\u037a");
                                block78: while (true) {
                                    var12 = 1724024487;
                                    while (true) {
                                        switch ((var12 + 194892868 - 1777593543 ^ 971825474) - 1517526073 - 1347354964 ^ 1566154471) {
                                            default: {
                                                var63 = var69;
                                                if (var60 < 5) {
                                                    var94 = var69.charAt(var60) ^ 148 ^ 92 ^ 30;
                                                    var95 = (char)(((var94 & 65532) >> 2 | var94 << 14) ^ 142);
                                                    var69.setCharAt(var60, (char)(((var94 & 65532) >> 2 | var94 << 14) ^ 142));
                                                    ++var60;
                                                    continue block78;
                                                }
                                                var12 = -1688204049;
                                                break;
                                            }
                                            case 1331991287: {
                                                var63 = var69;
                                                if (var60 >= 5) ** GOTO lbl317
                                                var69.setCharAt(var60, (char)((var69.charAt(var60) ^ 249) + 42 + 172 - 240 + 102));
                                                ++var60;
                                                ** GOTO lbl329
lbl317:
                                                // 1 sources

                                                var12 = 914565169;
                                            }
                                        }
                                        switch ((var12 - 1775430519 - 529816980 ^ 952462762) - 1834534530 - 1240167543 + 1413103091) {
                                            default: {
                                                if (var55.contains(var63.toString())) break block73;
                                                var55 = var8;
                                                var60 = 0;
                                                var69 = new StringBuilder("\u00d2\u00e5\u00e4\u00d1\u00e0");
                                                break;
                                            }
                                            case 852800902: {
                                                if (var55.contains(var63.toString())) ** break;
                                                continue block73;
                                                break block73;
                                            }
                                        }
lbl329:
                                        // 2 sources

                                        var12 = -479633054;
                                    }
                                    break;
                                }
lbl331:
                                // 1 sources

                                var12 = 80966504;
                            }
                            break;
                        }
                        this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, 47, 1, class_1713.field_7794, (class_1657)this.mc.field_1724);
                        this.hb = 5;
                        return;
lbl336:
                        // 1 sources

                        var12 = -862906200;
                        continue block59;
                    }
                    case 1781482621: {
                        this.mc.field_1724.method_7346();
                    }
                }
                var12 = -855772861;
            }
        }
    }

    public String oy() {
        class_1792 var1 = this.hi.lpw();
        if (!var1.equals(class_1802.field_8606)) {
            return var1.method_63680().getString();
        }
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("Bones");
        return "Bones";
    }

    public static native void guard();

    static {
        Loader.init(AutoSell.class);
    }
}

