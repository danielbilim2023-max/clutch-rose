/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_642
 */
package kr;

import java.io.PrintStream;
import kr.BooleanSetting;
import kr.DiscordIpc;
import kr.EventHandler;
import kr.Module;
import kr.ModuleCategory;
import kr.RichPresence;
import kr.WorldTickEvent;
import net.minecraft.class_642;

public class DiscordPresence
extends Module {
    public static RichPresence awl = new RichPresence();
    public BooleanSetting oi;

    public DiscordPresence() {
        super("Discord Presence", "Displays Krypton as your presence on Discord.", -1, ModuleCategory.CLIENT);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Discord Presence");
        String var2 = "Discord Presence";
        boolean var7 = false;
        StringBuilder var16 = new StringBuilder("Displays Krypton as your presence on Discord.");
        var10001 = false;
        var10002 = new StringBuilder("Show Server");
        BooleanSetting var5 = new BooleanSetting("Show Server", true);
        boolean var11 = false;
        var16 = new StringBuilder("Shows current server in presence");
        this.oi = var5.aud("Shows current server in presence");
        this.addSettings(this.oi);
        this.setKeybind(-1);
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public void onEnable() {
        int var2 = 47240538;
        super.onEnable();
        DiscordIpc.gxg(1353730467924414574L, null);
        awl.sw(System.currentTimeMillis() / 1000L);
        RichPresence var10000 = awl;
        int var10001 = 0;
        StringBuilder var10002 = new StringBuilder("\u01a7\u0155\u0203\u0151\u0209\u015f\u015d\u0199\u015f\u016f\u015f");
        block16: while (true) {
            var2 = 854001249;
            while (true) {
                block30: {
                    block29: {
                        StringBuilder var28;
                        int var14;
                        String var9;
                        StringBuilder var8;
                        switch (var2 - 1028855216 + 798065949 + 221589169 + 789335333 ^ 0x25690D50 ^ 0x38BF1D39) {
                            case -80340302: {
                                var8 = var10002;
                                if (var10001 < 7) {
                                    int var34 = var10002.charAt(var10001) + 197;
                                    char var37 = (char)(((((((var34 & 0x8000) >> 15 | var34 << 1) & 0xF000) >> 12 | ((var34 & 0x8000) >> 15 | var34 << 1) << 4) & 0xF000) >> 12 | ((((var34 & 0x8000) >> 15 | var34 << 1) & 0xF000) >> 12 | ((var34 & 0x8000) >> 15 | var34 << 1) << 4) << 4) - 211);
                                    var10002.setCharAt(var10001, (char)(((((((var34 & 0x8000) >> 15 | var34 << 1) & 0xF000) >> 12 | ((var34 & 0x8000) >> 15 | var34 << 1) << 4) & 0xF000) >> 12 | ((((var34 & 0x8000) >> 15 | var34 << 1) & 0xF000) >> 12 | ((var34 & 0x8000) >> 15 | var34 << 1) << 4) << 4) - 211));
                                    ++var10001;
                                    break block29;
                                } else {
                                    var2 = -35468348;
                                    break;
                                }
                            }
                            case 459873526: {
                                var8 = var10002;
                                if (var10001 < 7) {
                                    char var23 = var10002.charAt(var10001);
                                    int var65 = (var23 & 0xFFF8) >> 3;
                                    int var24 = (var23 & 0xFFF8) >> 3 | var23 << 13;
                                    int var66 = (((var23 & 0xFFF8) >> 3 | var23 << 13) & 0xFE00) >> 9;
                                    var23 = (char)((((var65 | var23 << 13) & 0xFE00) >> 9 | ((var23 & 0xFFF8) >> 3 | var23 << 13) << 7) - 51 ^ 0x38 ^ 0xEF);
                                    var10002.setCharAt(var10001, (char)((var66 | var24 << 7) - 51 ^ 0x38 ^ 0xEF));
                                    ++var10001;
                                    break block30;
                                } else {
                                    var2 = 169832024;
                                    break;
                                }
                            }
                            default: {
                                var8 = var10002;
                                if (var10001 < 11) {
                                    int var18 = (var10002.charAt(var10001) - 176 ^ 0x58) - 25;
                                    int var10005 = (var18 & 0xC000) >> 14;
                                    int var19 = (var18 & 0xC000) >> 14 | var18 << 2;
                                    int var64 = (((var18 & 0xC000) >> 14 | var18 << 2) & 0xFFF8) >> 3;
                                    char var20 = (char)(((var10005 | var18 << 2) & 0xFFF8) >> 3 | ((var18 & 0xC000) >> 14 | var18 << 2) << 13);
                                    var10002.setCharAt(var10001, (char)(var64 | var19 << 13));
                                    ++var10001;
                                    continue block16;
                                }
                                var2 = -2089730231;
                            }
                        }
                        switch ((var2 - 510651736 + 1076074869 + 594821529 ^ 0x181BBC15) + 1894661199 - 2010365316) {
                            default: {
                                var9 = var8.toString();
                                var14 = 0;
                                var28 = new StringBuilder("\u6845\uc044\ubc44\ucc44\uc044\u7045\u8444\u2845\ucc45\ue045\uc445\ud445\ub845\ubc45\u8444\u0845\ub445\ua045\u9045\ubc45\ud445");
                                var2 = -421971622;
                                break;
                            }
                            case 1350000358: {
                                var9 = var8.toString();
                                var14 = 0;
                                var28 = new StringBuilder("\u80a4\u80a7\u80a7\u80a6\u40a7\u0099\u4096\u4096\u80a3\uc0a4\u40a7\u40a3\u40a6\u00a7\u80a3\u0096\u40a4\u40a4\u4096\u40a5\u00a7\uc0a8\u80a6\u80a7\u40a6\u00a6\u40a3\u80a5\uc0a4\uc0a3\u00a6\u80a7");
                                var2 = -2051950894;
                                break;
                            }
                            case 1412138042: {
                                var9 = var8.toString();
                                var14 = 0;
                                var28 = new StringBuilder("\u00cc\u00fc\u00fc\u00ec\u00f8\u0194\u01e8\u01e8\u00d8\u00f4\u0090\u00ec\u00fc\u00e8\u00e4\u0138\u00dc\u00d0\u0140\u00e4\u00fc\u01e4\u00e8\u00f4\u0148\u01e8");
                                var2 = 872103315;
                            }
                        }
                        block18: while (true) {
                            switch ((var2 - 285190700 - 1294899135 ^ 0x510BD67F) + 1316580480 + 1392794398 + 1768176380) {
                                case -2123717326: {
                                    var10002 = var28;
                                    if (var14 >= 32) {
                                        var2 = -533098874;
                                        break block18;
                                    }
                                    int var53 = var28.charAt(var14) - 33;
                                    int var80 = (var53 & 0x8000) >> 15;
                                    int var54 = ((var53 & 0x8000) >> 15 | var53 << 1) - 26 - 185;
                                    int var81 = (((var53 & 0x8000) >> 15 | var53 << 1) - 26 - 185 & 0x8000) >> 15;
                                    char var55 = (char)(((var80 | var53 << 1) - 26 - 185 & 0x8000) >> 15 | ((var53 & 0x8000) >> 15 | var53 << 1) - 26 - 185 << 1);
                                    var28.setCharAt(var14, (char)(var81 | var54 << 1));
                                    ++var14;
                                    var2 = -2051950894;
                                    continue block18;
                                }
                                case -1884737423: {
                                    var10002 = var28;
                                    if (var14 >= 26) {
                                        var2 = 1428054208;
                                        break block18;
                                    }
                                    char var49 = var28.charAt(var14);
                                    char var50 = (char)((((var49 & 0xFFFC) >> 2 | var49 << 14) - 19 ^ 0x70) + 244 - 220);
                                    var28.setCharAt(var14, (char)((((var49 & 0xFFFC) >> 2 | var49 << 14) - 19 ^ 0x70) + 244 - 220));
                                    ++var14;
                                    var2 = 872103315;
                                    continue block18;
                                }
                                default: {
                                    var10002 = var28;
                                    if (var14 >= 21) {
                                        var2 = -738724876;
                                        break block18;
                                    }
                                    int var43 = var28.charAt(var14) - 20;
                                    char var46 = (char)(((((((var43 & 0xFFF0) >> 4 | var43 << 12) ^ 0x43) & 0x8000) >> 15 | (((var43 & 0xFFF0) >> 4 | var43 << 12) ^ 0x43) << 1) & 0xFF80) >> 7 | (((((var43 & 0xFFF0) >> 4 | var43 << 12) ^ 0x43) & 0x8000) >> 15 | (((var43 & 0xFFF0) >> 4 | var43 << 12) ^ 0x43) << 1) << 9);
                                    var28.setCharAt(var14, (char)(((((((var43 & 0xFFF0) >> 4 | var43 << 12) ^ 0x43) & 0x8000) >> 15 | (((var43 & 0xFFF0) >> 4 | var43 << 12) ^ 0x43) << 1) & 0xFF80) >> 7 | (((((var43 & 0xFFF0) >> 4 | var43 << 12) ^ 0x43) & 0x8000) >> 15 | (((var43 & 0xFFF0) >> 4 | var43 << 12) ^ 0x43) << 1) << 9));
                                    ++var14;
                                    var2 = -421971622;
                                    continue block18;
                                }
                            }
                            break;
                        }
                        switch ((var2 ^ 0x4DBF78F2) + 1630038152 + 1604095785 - 126007320 + 2044587669 + 1204894502) {
                            case -1819115130: {
                                var10000.el(var9, var10002.toString());
                                PrintStream var7 = System.out;
                                String var1 = awl.in().toString();
                                StringBuilder var10 = new StringBuilder();
                                int var16 = 0;
                                var28 = new StringBuilder("\u0094q\u0087wk\u0086t8\u00a6\u00a8\u00978\u008e\u00a7\u008b\u008a>8");
                                while (true) {
                                    if (var16 >= 18) {
                                        var7.println(var10.append(var28.toString()).append(var1).toString());
                                        return;
                                    }
                                    int var58 = var28.charAt(var16) + 140 - 223;
                                    char var59 = (char)(((var58 & 0xFFFF) >> 0 | var58 << 16) + 169 ^ 0xAE);
                                    var28.setCharAt(var16, (char)(((var58 & 0xFFFF) >> 0 | var58 << 16) + 169 ^ 0xAE));
                                    ++var16;
                                }
                            }
                            case 423228506: {
                                var10000.a(var9, var10002.toString());
                                var10000 = awl;
                                var10001 = 0;
                                var10002 = new StringBuilder("\u600c\u100f\u700d\u700e\ub00e\u800d\u600e");
                                break block30;
                            }
                            default: {
                                var10000.jl(var9, var10002.toString());
                                var10000 = awl;
                                var10001 = 0;
                                var10002 = new StringBuilder("\u943b\u9b3b\u99bb\ua23b\u9d3b\ua2bb\u9b3b");
                            }
                        }
                    }
                    var2 = -1201660008;
                    continue;
                }
                var2 = -666951332;
            }
            break;
        }
    }

    @Override
    public void onDisable() {
        super.onDisable();
        DiscordIpc.kt();
    }

    @EventHandler
    public void gd(WorldTickEvent var1) {
        int var3 = -1942592696;
        try {
            var3 = -1581852386;
        }
        catch (Exception var11) {
            return;
        }
        block33: while (true) {
            StringBuilder var10002;
            int var10001;
            RichPresence var10000;
            switch ((var3 ^ 0x3A4BAEF7) + 1667145909 - 2042290779 + 1257755805 - 905011925 + 1692018472) {
                default: {
                    return;
                }
                case -567691105: {
                    try {
                        var10000 = awl;
                        var10001 = 0;
                        var10002 = new StringBuilder("\uf65f\uf17f\uf93f\uf5df\uf0df\uf17f\ueedf");
                        break;
                    }
                    catch (Exception var8) {
                        return;
                    }
                }
                case -65582448: {
                    try {
                        String var2 = this.zcu();
                        awl.ps(var2);
                        DiscordIpc.se(awl);
                    }
                    catch (Exception var2) {
                        // empty catch block
                    }
                    return;
                }
                case -8270029: {
                    try {
                        if (this.mc.field_1724 == null || this.mc.field_1687 == null) {
                            var3 = 1089392546;
                            continue block33;
                        }
                    }
                    catch (Exception var12) {
                        return;
                    }
                    try {
                        var3 = -1562813007;
                        continue block33;
                    }
                    catch (Exception var5) {
                        return;
                    }
                }
            }
            block34: while (true) {
                try {
                    var3 = -1446779203;
                }
                catch (Exception var7) {
                    return;
                }
                while (true) {
                    block39: {
                        StringBuilder var18;
                        switch (var3 + 104745307 - 1141357862 + 1109006782 - 2000404251 + 402047182 - 2118110278) {
                            case -880070259: {
                                try {
                                    var18 = var10002;
                                    if (var10001 < 4) {
                                        int var27 = (var10002.charAt(var10001) ^ 0x33) - 159;
                                        char var28 = (char)(((var27 & 0xF000) >> 12 | var27 << 4) + 77 - 187);
                                        var10002.setCharAt(var10001, (char)(((var27 & 0xF000) >> 12 | var27 << 4) + 77 - 187));
                                        ++var10001;
                                        break block39;
                                    }
                                    var3 = -1740090573;
                                    break;
                                }
                                catch (Exception var14) {
                                    return;
                                }
                            }
                            default: {
                                try {
                                    var18 = var10002;
                                    if (var10001 < 7) {
                                        char var21 = var10002.charAt(var10001);
                                        char var24 = (char)(((((((var21 & 0xFFE0) >> 5 | var21 << 11) & 0xF000) >> 12 | ((var21 & 0xFFE0) >> 5 | var21 << 11) << 4) & 0xFFF0) >> 4 | ((((var21 & 0xFFE0) >> 5 | var21 << 11) & 0xF000) >> 12 | ((var21 & 0xFFE0) >> 5 | var21 << 11) << 4) << 12) + 141 ^ 0x76);
                                        var10002.setCharAt(var10001, (char)(((((((var21 & 0xFFE0) >> 5 | var21 << 11) & 0xF000) >> 12 | ((var21 & 0xFFE0) >> 5 | var21 << 11) << 4) & 0xFFF0) >> 4 | ((((var21 & 0xFFE0) >> 5 | var21 << 11) & 0xF000) >> 12 | ((var21 & 0xFFE0) >> 5 | var21 << 11) << 4) << 12) + 141 ^ 0x76));
                                        ++var10001;
                                        continue block34;
                                    }
                                    var3 = -1379570697;
                                    break;
                                }
                                catch (Exception var13) {
                                    return;
                                }
                            }
                        }
                        switch (var3 - 1809719328 + 1070350487 + 1929918102 - 1675172824 - 703913430 - 1247398766) {
                            default: {
                                try {
                                    var10000.wu(var18.toString());
                                    DiscordIpc.se(awl);
                                }
                                catch (Exception var6) {
                                    return;
                                }
                                var3 = 1519849231;
                                continue block33;
                            }
                            case 479460840: 
                        }
                        try {
                            var10000.ps(var18.toString());
                            var10000 = awl;
                            var10001 = 0;
                            var10002 = new StringBuilder("\u7099\u209f\ua09f\u309f");
                        }
                        catch (Exception var10) {
                            return;
                        }
                    }
                    try {
                        var3 = -1530964435;
                    }
                    catch (Exception var9) {
                        return;
                    }
                }
                break;
            }
            break;
        }
    }

    public String zcu() {
        StringBuilder var6;
        StringBuilder var10001;
        int var10000;
        int var2 = -1512478835;
        if (this.mc.method_1496()) {
            var10000 = 0;
            var10001 = new StringBuilder("\u8032\u8035\u0000\u80347\u802b17\u8029\u800d\u802b\u0002\uffc9\u803c\u8000\u00027+");
            var2 = -1863166200;
        } else {
            var2 = -1869202596;
            block9: while (true) {
                switch (((var2 ^ 0x63E00ACE ^ 0x157E9A58) - 1986728348 ^ 0x539CB099) - 1785265415 + 851475944) {
                    default: {
                        if (this.mc.method_1558() != null && this.oi.ax()) {
                            class_642 var1 = this.mc.method_1558();
                            return var1.field_3761;
                        }
                        var2 = -117072104;
                        continue block9;
                    }
                    case 319475276: 
                }
                break;
            }
            var10000 = 0;
            var10001 = new StringBuilder("\u869e\u469d\u8e9d\u4e9d\ua69d\u6e9d\u8e9d\ue69d\u269d\uc69d\u5e9d\uee9b\u569e\uc69d\u5e9d\u3e9d\uc69d\u5e9d");
            var2 = -1868720412;
        }
        block10: while (true) {
            switch ((var2 + 1888613399 - 759371446 + 867054818 ^ 0x5CF5F77E ^ 0x5A1857A0) - 968837052) {
                case -951877159: {
                    var6 = var10001;
                    if (var10000 >= 18) {
                        var2 = 1916890537;
                        break block10;
                    }
                    int var13 = ((var10001.charAt(var10000) ^ 0x1B) + 204 ^ 0xB7) - 25;
                    char var14 = (char)((var13 & 0x8000) >> 15 | var13 << 1);
                    var10001.setCharAt(var10000, (char)((var13 & 0x8000) >> 15 | var13 << 1));
                    ++var10000;
                    var2 = -1863166200;
                    continue block10;
                }
                default: {
                    var6 = var10001;
                    if (var10000 >= 18) {
                        var2 = -65355320;
                        break block10;
                    }
                    int var9 = var10001.charAt(var10000) + 131 + 226;
                    char var10 = (char)((((var9 & 0xF800) >> 11 | var9 << 5) ^ 0xBF) - 129);
                    var10001.setCharAt(var10000, (char)((((var9 & 0xF800) >> 11 | var9 << 5) ^ 0xBF) - 129));
                    ++var10000;
                    var2 = -1868720412;
                    continue block10;
                }
            }
            break;
        }
        switch (((var2 ^ 0x2EB68F32) + 1895841294 - 1270197983 ^ 0x197DD788 ^ 0x60575663) + 339970242) {
            default: {
                return var6.toString();
            }
            case 262961379: 
        }
        return var6.toString();
    }
}

