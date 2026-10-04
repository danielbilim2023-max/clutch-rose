/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2561
 *  net.minecraft.class_2583
 */
package kr;

import dev.krypton.nativ.Loader;
import java.util.List;
import kr.Module;
import kr.ModuleCategory;
import kr.StringSetting;
import net.minecraft.class_2561;
import net.minecraft.class_2583;

public class FakeStats
extends Module {
    public StringSetting pmq;
    public StringSetting mk;
    public StringSetting nrr;
    public StringSetting bj;
    public StringSetting gto;
    public StringSetting rdd;

    public FakeStats() {
        super("Fake Stats", "Fake statistics on scoreboard", -1, ModuleCategory.DONUT);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Fake Stats");
        String var2 = "Fake Stats";
        boolean var22 = false;
        StringBuilder var51 = new StringBuilder("Fake statistics on scoreboard");
        var10001 = false;
        var10002 = new StringBuilder("Money");
        String var5 = "Money";
        boolean var26 = false;
        var51 = new StringBuilder("999M");
        this.pmq = new StringSetting(var5, "999M");
        var10001 = false;
        var10002 = new StringBuilder("Shards");
        String var8 = "Shards";
        boolean var30 = false;
        var51 = new StringBuilder("999M");
        this.mk = new StringSetting(var8, "999M");
        var10001 = false;
        var10002 = new StringBuilder("Kills");
        String var11 = "Kills";
        boolean var34 = false;
        var51 = new StringBuilder("999M");
        this.nrr = new StringSetting(var11, "999M");
        var10001 = false;
        var10002 = new StringBuilder("Deaths");
        String var14 = "Deaths";
        boolean var38 = false;
        var51 = new StringBuilder("999M");
        this.bj = new StringSetting(var14, "999M");
        var10001 = false;
        var10002 = new StringBuilder("Playtime");
        String var17 = "Playtime";
        boolean var42 = false;
        var51 = new StringBuilder("999d 999h");
        this.gto = new StringSetting(var17, "999d 999h");
        var10001 = false;
        var10002 = new StringBuilder("Team");
        String var20 = "Team";
        boolean var46 = false;
        var51 = new StringBuilder("TeamKrypton");
        this.rdd = new StringSetting(var20, "TeamKrypton");
        this.addSettings(this.pmq, this.mk, this.nrr, this.bj, this.gto, this.rdd);
    }

    /*
     * Unable to fully structure code
     */
    public class_2561 ln(class_2561 var1) {
        var11 = -1329559103;
        var2 = var1.getString();
        var3 = null;
        var10000 = var2;
        var10001 = 0;
        var10002 = new StringBuilder("\ucaf2\u4afb\u0afb\ucaf8\ucafd");
        block29: while (true) {
            var11 = -1161321487;
            while (true) {
                block47: {
                    block48: {
                        block49: {
                            block50: {
                                block51: {
                                    switch ((var11 - 898751428 + 1069992769 + 389933631 + 1165037235 ^ 1598765042) + 249062865) {
                                        default: {
                                            var19 = var10002;
                                            if (var10001 < 5) {
                                                var52 = var10002.charAt(var10001) + 33;
                                                var55 = (char)((((((var52 & 65504) >> 5 | var52 << 11) & 65528) >> 3 | ((var52 & 65504) >> 5 | var52 << 11) << 13) - 139 & 65472) >> 6 | ((((var52 & 65504) >> 5 | var52 << 11) & 65528) >> 3 | ((var52 & 65504) >> 5 | var52 << 11) << 13) - 139 << 10);
                                                var10002.setCharAt(var10001, (char)((((((var52 & 65504) >> 5 | var52 << 11) & 65528) >> 3 | ((var52 & 65504) >> 5 | var52 << 11) << 13) - 139 & 65472) >> 6 | ((((var52 & 65504) >> 5 | var52 << 11) & 65528) >> 3 | ((var52 & 65504) >> 5 | var52 << 11) << 13) - 139 << 10));
                                                ++var10001;
                                                continue block29;
                                            }
                                            var11 = 334201133;
                                            break;
                                        }
                                        case -1915443084: {
                                            var19 = var10002;
                                            if (var10001 >= 6) ** GOTO lbl29
                                            var46 = var10002.charAt(var10001);
                                            var49 = (char)((((((var46 & 32768) >> 15 | var46 << 1) & 32768) >> 15 | ((var46 & 32768) >> 15 | var46 << 1) << 1) - 125 + 57 & 65532) >> 2 | ((((var46 & 32768) >> 15 | var46 << 1) & 32768) >> 15 | ((var46 & 32768) >> 15 | var46 << 1) << 1) - 125 + 57 << 14);
                                            var10002.setCharAt(var10001, (char)((((((var46 & 32768) >> 15 | var46 << 1) & 32768) >> 15 | ((var46 & 32768) >> 15 | var46 << 1) << 1) - 125 + 57 & 65532) >> 2 | ((((var46 & 32768) >> 15 | var46 << 1) & 32768) >> 15 | ((var46 & 32768) >> 15 | var46 << 1) << 1) - 125 + 57 << 14));
                                            ++var10001;
                                            break block47;
lbl29:
                                            // 1 sources

                                            var11 = -152837875;
                                            break;
                                        }
                                        case -1468974244: {
                                            var19 = var10002;
                                            if (var10001 >= 6) ** GOTO lbl42
                                            var41 = var10002.charAt(var10001);
                                            var75 = (var41 & 65504) >> 5;
                                            var42 = ((var41 & 65504) >> 5 | var41 << 11) ^ 53;
                                            var76 = ((((var41 & 65504) >> 5 | var41 << 11) ^ 53) & 65535) >> 0;
                                            var41 = (char)((((((var75 | var41 << 11) ^ 53) & 65535) >> 0 | (((var41 & 65504) >> 5 | var41 << 11) ^ 53) << 16) ^ 210) - 45);
                                            var10002.setCharAt(var10001, (char)(((var76 | var42 << 16) ^ 210) - 45));
                                            ++var10001;
                                            break block48;
lbl42:
                                            // 1 sources

                                            var11 = -1792997651;
                                            break;
                                        }
                                        case -332478118: {
                                            var19 = var10002;
                                            if (var10001 >= 5) ** GOTO lbl52
                                            var35 = var10002.charAt(var10001);
                                            var38 = (char)((((((var35 & 63488) >> 11 | var35 << 5) + 185 & 65472) >> 6 | ((var35 & 63488) >> 11 | var35 << 5) + 185 << 10) + 83 & 65520) >> 4 | ((((var35 & 63488) >> 11 | var35 << 5) + 185 & 65472) >> 6 | ((var35 & 63488) >> 11 | var35 << 5) + 185 << 10) + 83 << 12);
                                            var10002.setCharAt(var10001, (char)((((((var35 & 63488) >> 11 | var35 << 5) + 185 & 65472) >> 6 | ((var35 & 63488) >> 11 | var35 << 5) + 185 << 10) + 83 & 65520) >> 4 | ((((var35 & 63488) >> 11 | var35 << 5) + 185 & 65472) >> 6 | ((var35 & 63488) >> 11 | var35 << 5) + 185 << 10) + 83 << 12));
                                            ++var10001;
                                            break block49;
lbl52:
                                            // 1 sources

                                            var11 = -146426106;
                                            break;
                                        }
                                        case 286411556: {
                                            var19 = var10002;
                                            if (var10001 >= 8) ** GOTO lbl62
                                            var31 = var10002.charAt(var10001) ^ 39 ^ 27;
                                            var32 = (char)((((var31 & 65528) >> 3 | var31 << 13) ^ 8) - 173);
                                            var10002.setCharAt(var10001, (char)((((var31 & 65528) >> 3 | var31 << 13) ^ 8) - 173));
                                            ++var10001;
                                            break block50;
lbl62:
                                            // 1 sources

                                            var11 = -682803246;
                                            break;
                                        }
                                        case 1795660171: {
                                            var19 = var10002;
                                            if (var10001 >= 4) ** GOTO lbl75
                                            var26 = var10002.charAt(var10001) + 87 + 217 + 204;
                                            var10005 = (var26 & 65532) >> 2;
                                            var27 = (var26 & 65532) >> 2 | var26 << 14;
                                            var70 = (((var26 & 65532) >> 2 | var26 << 14) & 63488) >> 11;
                                            var28 = (char)(((var10005 | var26 << 14) & 63488) >> 11 | ((var26 & 65532) >> 2 | var26 << 14) << 5);
                                            var10002.setCharAt(var10001, (char)(var70 | var27 << 5));
                                            ++var10001;
                                            break block51;
lbl75:
                                            // 1 sources

                                            var11 = 1589900252;
                                        }
                                    }
                                    switch (((var11 ^ 122873603) - 1582344612 ^ 1482183696) - 1546141923 - 265257027 - 1725497797) {
                                        case -1716868753: {
                                            if (var10000.contains(var19.toString())) {
                                                var3 = this.bj.kk();
                                                break block29;
                                            }
                                            var11 = 286564201;
                                            break;
                                        }
                                        default: {
                                            if (!var10000.contains(var19.toString())) break block29;
                                            var3 = this.rdd.kk();
                                            break block29;
                                        }
                                        case -154259578: {
                                            if (var10000.contains(var19.toString())) {
                                                var3 = this.nrr.kk();
                                                break block29;
                                            }
                                            var11 = 1391174123;
                                            break;
                                        }
                                        case -127449713: {
                                            if (var10000.contains(var19.toString())) {
                                                var3 = this.mk.kk();
                                                break block29;
                                            }
                                            var11 = -1330775854;
                                            break;
                                        }
                                        case 459285935: {
                                            if (var10000.contains(var19.toString())) {
                                                var3 = this.pmq.kk();
                                                break block29;
                                            }
                                            var11 = 433390447;
                                            break;
                                        }
                                        case 1455863890: {
                                            if (var10000.contains(var19.toString())) {
                                                var3 = this.gto.kk();
                                                break block29;
                                            }
                                            var11 = 1575474388;
                                        }
                                    }
                                    switch (((var11 ^ 1893416038) + 1404354759 ^ 2001202851) + 492292463 + 14450676 + 2071504895) {
                                        case -1855768260: {
                                            var10000 = var2;
                                            var10001 = 0;
                                            var10002 = new StringBuilder("\u7e0e\u9e10\u1e10\u9e11");
                                            break;
                                        }
                                        case -1672502695: {
                                            var10000 = var2;
                                            var10001 = 0;
                                            var10002 = new StringBuilder("\u12c0\u0ea0\u0d20\u08c0\u0e40\u08e0");
                                            break block48;
                                        }
                                        default: {
                                            var10000 = var2;
                                            var10001 = 0;
                                            var10002 = new StringBuilder("\u40b4\u4474\u44d4\u44d4\u45b4");
                                            break block49;
                                        }
                                        case 1550876375: {
                                            var10000 = var2;
                                            var10001 = 0;
                                            var10002 = new StringBuilder("\u0794\u08b4\u080c\u094c\u0974\u08cc\u08ac\u08ec");
                                            break block50;
                                        }
                                        case 1697776341: {
                                            var10000 = var2;
                                            var10001 = 0;
                                            var10002 = new StringBuilder("dyr\u0083u\u0084");
                                            break block47;
                                        }
                                    }
                                }
                                var11 = -1669325863;
                                continue;
                            }
                            var11 = -158406094;
                            continue;
                        }
                        var11 = 456748044;
                        continue;
                    }
                    var11 = 1609562634;
                    continue;
                }
                var11 = -1160540958;
            }
            break;
        }
        var11 = -1719845445;
        while (true) {
            switch ((var11 ^ 1778704202) + 209537270 + 1745425330 + 956888852 - 244784044 - 1455992301) {
                default: {
                    var4 = this.cjp(var1);
                    var5 = var1.method_10855();
                    if (var5.isEmpty()) {
                        return var1;
                    }
                    var6 = (class_2561)var5.get(0);
                    var7 = var6.method_10855();
                    if (var7.size() < 2) {
                        return var1;
                    }
                    var8 = class_2561.method_43473();
                    var9 = 0;
                    block32: while (true) {
                        var11 = -408631773;
                        block33: while (true) {
                            switch (((var11 - 1487909712 ^ 760343272) - 1950818679 + 2128183200 ^ 1783008184) + 97567539) {
                                default: {
                                    if (var9 < var7.size() - 1) {
                                        var8.method_10852((class_2561)var7.get(var9));
                                        ++var9;
                                        continue block32;
                                    }
                                    var11 = -1426679163;
                                    continue block33;
                                }
                                case -373249295: 
                            }
                            break;
                        }
                        break;
                    }
                    var8.method_10852((class_2561)class_2561.method_43470((String)var3).method_10862(var4));
                    var12 = class_2561.method_43473().method_10862(var1.method_10866());
                    var12.method_10852((class_2561)var8);
                    var10 = 1;
                    block34: while (true) {
                        var11 = 672012997;
                        while (true) {
                            switch ((((var11 ^ 1302130533) + 904358729 ^ 1869106816) - 787215594 ^ 1157472579) + 2027412245) {
                                case -230845603: {
                                    return var12;
                                }
                            }
                            if (var10 < var5.size()) {
                                var12.method_10852((class_2561)var5.get(var10));
                                ++var10;
                                continue block34;
                            }
                            var11 = -2087176375;
                        }
                        break;
                    }
                }
                case 1000959252: 
            }
            if (var3 == null) {
                return var1;
            }
            var11 = 47690471;
        }
    }

    public StringSetting mrm() {
        return this.pmq;
    }

    public class_2583 cjp(class_2561 var1) {
        List var2 = var1.method_10855();
        if (var2.isEmpty()) {
            return var1.method_10866();
        }
        class_2561 var3 = (class_2561)var2.get(0);
        List var4 = var3.method_10855();
        return !var4.isEmpty() ? ((class_2561)var4.get(var4.size() - 1)).method_10866() : var1.method_10866();
    }

    public static native void guard();

    static {
        Loader.init(FakeStats.class);
    }
}

