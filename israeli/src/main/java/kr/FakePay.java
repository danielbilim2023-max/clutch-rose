/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_124
 *  net.minecraft.class_2561
 *  net.minecraft.class_2583
 *  net.minecraft.class_5250
 *  net.minecraft.class_5251
 */
package kr;

import dev.krypton.nativ.Loader;
import kr.BooleanSetting;
import kr.EventHandler;
import kr.FakeStats;
import kr.InputUtil;
import kr.KeybindSetting;
import kr.KryptonClient;
import kr.MathUtil;
import kr.Module;
import kr.ModuleCategory;
import kr.StringSetting;
import kr.WorldTickEvent;
import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_5250;
import net.minecraft.class_5251;

public class FakePay
extends Module {
    public StringSetting xfp;
    public StringSetting fbv;
    public KeybindSetting rd;
    public BooleanSetting qjf;
    public static class_2583 xju = class_2583.field_24360.method_10982(Boolean.valueOf(false)).method_10978(Boolean.valueOf(false)).method_30938(Boolean.valueOf(false)).method_36140(Boolean.valueOf(false)).method_36141(Boolean.valueOf(false));
    public boolean clp;

    /*
     * Enabled aggressive block sorting
     */
    public FakePay() {
        super("", "", -1, ModuleCategory.DONUT);
        int var10001;
        int var1 = 289218399;
        StringBuilder var10002 = new StringBuilder("\u03fe\u49fe\u5dfe\u41fe\ucffe\u2ffe\u49fe\u79fe");
        for (var10001 = 0; var10001 < 8; ++var10001) {
            char var31 = var10002.charAt(var10001);
            int var10005 = (var31 & 0xF800) >> 11;
            int var32 = (((var31 & 0xF800) >> 11 | var31 << 5) ^ 0x35 ^ 4) + 32;
            int var84 = ((((var31 & 0xF800) >> 11 | var31 << 5) ^ 0x35 ^ 4) + 32 & 0xC000) >> 14;
            var31 = (char)((((var10005 | var31 << 5) ^ 0x35 ^ 4) + 32 & 0xC000) >> 14 | (((var31 & 0xF800) >> 11 | var31 << 5) ^ 0x35 ^ 4) + 32 << 2);
            var10002.setCharAt(var10001, (char)(var84 | var32 << 2));
        }
        String var5 = var10002.toString();
        StringBuilder var35 = new StringBuilder("\u3a3c\u213c\u24bc\u21bc\u2a3c\u03bc\u233c\u03bc\u20bc\u233c\u263c\u213c\u03bc\u2bbc\u233c\u2f3c\u03bc\u253c\u213c\u2a3c\u2a3c\u233c\u203c\u213c\u03bc\u273c\u24bc\u03bc\u223c\u27bc\u233c\u29bc");
        for (int var17 = 0; var17 < 32; ++var17) {
            int var61 = (var35.charAt(var17) ^ 9) - 52 ^ 1;
            char var62 = (char)(((var61 & 0xFF80) >> 7 | var61 << 9) ^ 0x27);
            var35.setCharAt(var17, (char)(((var61 & 0xFF80) >> 7 | var61 << 9) ^ 0x27));
        }
        this.name = var5;
        this.description = var35.toString();
        FakePay var10000 = this;
        var10002 = new StringBuilder("\ud052\ud06e\ud063\ud07b\ud067\ud070");
        for (var10001 = 0; var10001 < 6; ++var10001) {
            char var38 = var10002.charAt(var10001);
            int var86 = (var38 & 0xF000) >> 12;
            int var39 = (((var38 & 0xF000) >> 12 | var38 << 4) ^ 2 ^ 0x2B) - 4;
            int var87 = ((((var38 & 0xF000) >> 12 | var38 << 4) ^ 2 ^ 0x2B) - 4 & 0xFFF0) >> 4;
            char var40 = (char)((((var86 | var38 << 4) ^ 2 ^ 0x2B) - 4 & 0xFFF0) >> 4 | (((var38 & 0xF000) >> 12 | var38 << 4) ^ 2 ^ 0x2B) - 4 << 12);
            var10002.setCharAt(var10001, (char)(var87 | var39 << 12));
        }
        StringSetting var8 = new StringSetting(var10002.toString(), "");
        int var21 = 0;
        var35 = new StringBuilder("\u3f40\u3440\u3480\u0240\u3640\u3540\u3380\u2980\u3480\u37c0\u0240\u36c0\u3380\u3680\u3480\u0240\u3740\u3600\u0240\u34c0\u3380\u3500\u3480\u0240\u3640\u3380\u2980");
        block9: while (true) {
            var1 = 1254464092;
            while (true) {
                block19: {
                    switch ((var1 + 932586188 ^ 0x4F0394B6 ^ 0x5AADEA9F) + 204919115 - 1767139472 ^ 0x9153681) {
                        case 744007756: {
                            var10002 = var35;
                            if (var21 < 22) {
                                int var81 = (var35.charAt(var21) ^ 0xE5) - 65 - 141;
                                char var82 = (char)(((var81 & 0x8000) >> 15 | var81 << 1) - 172);
                                var35.setCharAt(var21, (char)(((var81 & 0x8000) >> 15 | var81 << 1) - 172));
                                ++var21;
                                break block19;
                            } else {
                                var1 = 1954806969;
                                break;
                            }
                        }
                        default: {
                            var10002 = var35;
                            if (var21 < 27) {
                                char var67 = var35.charAt(var21);
                                char var70 = (char)((((((((var67 & 0xFFC0) >> 6 | var67 << 10) & 0xFFFE) >> 1 | ((var67 & 0xFFC0) >> 6 | var67 << 10) << 15) ^ 0x31) & 0x8000) >> 15 | (((((var67 & 0xFFC0) >> 6 | var67 << 10) & 0xFFFE) >> 1 | ((var67 & 0xFFC0) >> 6 | var67 << 10) << 15) ^ 0x31) << 1) - 75);
                                var35.setCharAt(var21, (char)((((((((var67 & 0xFFC0) >> 6 | var67 << 10) & 0xFFFE) >> 1 | ((var67 & 0xFFC0) >> 6 | var67 << 10) << 15) ^ 0x31) & 0x8000) >> 15 | (((((var67 & 0xFFC0) >> 6 | var67 << 10) & 0xFFFE) >> 1 | ((var67 & 0xFFC0) >> 6 | var67 << 10) << 15) ^ 0x31) << 1) - 75));
                                ++var21;
                                continue block9;
                            }
                            var1 = -1859386614;
                        }
                    }
                    switch (var1 + 1739342620 + 1055978754 ^ 0x38481F97 ^ 0x70C2A9CB ^ 0x7C9DF053 ^ 0x732B9828) {
                        case 1545464560: {
                            var10000.fbv = var8.ql(var10002.toString());
                            var10002 = new StringBuilder("\u0141\u0105\u012b\u0111\u012f\u0101\u012b\u0109\u0183\u0155\u0109\u0131");
                            for (var10001 = 0; var10001 < 12; ++var10001) {
                                int var51 = var10002.charAt(var10001) ^ 0xA2;
                                int var93 = (var51 & 0) >> 16;
                                int var52 = ((var51 & 0) >> 16 | var51 << 0) ^ 0x67;
                                int var94 = ((((var51 & 0) >> 16 | var51 << 0) ^ 0x67) & 0xFFFE) >> 1;
                                char var53 = (char)(((((var93 | var51 << 0) ^ 0x67) & 0xFFFE) >> 1 | (((var51 & 0) >> 16 | var51 << 0) ^ 0x67) << 15) ^ 0x83);
                                var10002.setCharAt(var10001, (char)((var94 | var52 << 15) ^ 0x83));
                            }
                            this.rd = new KeybindSetting(var10002.toString(), -1, false);
                            var10002 = new StringBuilder("8\u0011\u000b\u0015#\u0086\u0011\u0086\u0083\uffd23\u000f\r\u0082\u0011\u0086");
                            for (var10001 = 0; var10001 < 16; ++var10001) {
                                var10002.setCharAt(var10001, (char)((var10002.charAt(var10001) + 117 ^ 0x3F) + 159 - 241 ^ 6));
                            }
                            BooleanSetting var15 = new BooleanSetting(var10002.toString(), false);
                            int var29 = 0;
                            var35 = new StringBuilder("\uffe9\u7ff9\ufff9\u7ff1\u7ff6\ufff1\uffd7\uffef\u7ff7\u7feb\uffd7\u7ff7\u7ff5\u7ff4\u7ff1\ufff4\ufff1\uffd7\ufff8\uffee\u7ff4\u7ff5\uffd7\uffe8\u7ff7\u7ff2\u7ff9\u7fde\ufff1\u7ff7\ufff1\u7fee\uffd7\u7ff5\u7ff4\ufff4\u7ff9\u7feb");
                            while (true) {
                                if (var29 >= 38) {
                                    this.qjf = var15.aud(var35.toString());
                                    this.addSettings(this.xfp, this.fbv, this.rd, this.qjf);
                                    return;
                                }
                                int var78 = (var35.charAt(var29) ^ 0x41) + 107 + 219 ^ 0xCC;
                                char var79 = (char)((var78 & 0x8000) >> 15 | var78 << 1);
                                var35.setCharAt(var29, (char)((var78 & 0x8000) >> 15 | var78 << 1));
                                ++var29;
                            }
                        }
                    }
                    var10000.xfp = var8.ql(var10002.toString());
                    var10000 = this;
                    var10002 = new StringBuilder("\u1000\u5001\u7001\ud002\u6001\uc002");
                    for (var10001 = 0; var10001 < 6; ++var10001) {
                        char var46 = var10002.charAt(var10001);
                        int var91 = (var46 & 0xF800) >> 11;
                        int var47 = (((var46 & 0xF800) >> 11 | var46 << 5) ^ 0xFB) - 153 ^ 0xE2;
                        int var92 = (((((var46 & 0xF800) >> 11 | var46 << 5) ^ 0xFB) - 153 ^ 0xE2) & 0xFFFE) >> 1;
                        char var48 = (char)(((((var91 | var46 << 5) ^ 0xFB) - 153 ^ 0xE2) & 0xFFFE) >> 1 | ((((var46 & 0xF800) >> 11 | var46 << 5) ^ 0xFB) - 153 ^ 0xE2) << 15);
                        var10002.setCharAt(var10001, (char)(var92 | var47 << 15));
                    }
                    var8 = new StringSetting(var10002.toString(), "1");
                    var21 = 0;
                    var35 = new StringBuilder("\u01ab\u01bd\u81b3\u01d1\u81b1\u81bf\u81be\u81bb\u01be\u01bb\u01d1\u01bb\u81be\u01d1\u01b2\u81b1\u81bc\u81b3\u01d1\u01b9\u81b1\u8185");
                }
                var1 = 1613702511;
            }
            break;
        }
    }

    @EventHandler
    public void gd(WorldTickEvent var1) {
        int var2 = -1318027849;
        if (this.mc.field_1724 != null) {
            var2 = 922087034;
            block4: while (true) {
                switch (((var2 ^ 0x3D914730 ^ 0x3F9C917B) + 1352693012 ^ 0x7BC84967) - 1652302949 - 1626173686) {
                    case 29245588: {
                        this.clp = false;
                        break;
                    }
                    default: {
                        return;
                    }
                    case 988237511: {
                        if (!InputUtil.mc(this.rd.fh())) {
                            var2 = 1816326463;
                            continue block4;
                        }
                        if (this.clp) break;
                        this.clp = true;
                        this.frb();
                    }
                }
                var2 = 1572749693;
            }
        }
    }

    public void frb() {
        String var1 = this.xfp.kk().trim();
        String var2 = this.fbv.kk().trim().toUpperCase();
        if (!var1.isEmpty()) {
            FakeStats var3 = (FakeStats)KryptonClient.euq.xp().is(FakeStats.class);
            if (this.qjf.ax() && var3 != null && var3.isEnabled()) {
                double var4 = MathUtil.dns(var2);
                double var6 = MathUtil.dns(var3.mrm().kk());
                if (var4 > 0.0 && var6 > 0.0) {
                    double var8 = Math.max(0.0, var6 - var4);
                    var3.mrm().zd(this.eye(var8));
                }
            }
            class_5250 var10000 = class_2561.method_43473();
            boolean var10001 = false;
            StringBuilder var10002 = new StringBuilder("You paid ");
            var10000 = var10000.method_10852((class_2561)class_2561.method_43470((String)"You paid ").method_10862(xju.method_10977(class_124.field_1080)));
            String var10 = var1;
            var10000 = var10000.method_10852((class_2561)class_2561.method_43470((String)(var10 + " ")).method_10862(xju.method_27703(class_5251.method_27717((int)42751))));
            String var11 = var2;
            class_5250 var12 = var10000.method_10852((class_2561)class_2561.method_43470((String)("$" + var11)).method_10862(xju.method_27703(class_5251.method_27717((int)65280)))).method_10852((class_2561)class_2561.method_43470((String)".").method_10862(class_2583.field_24360.method_10977(class_124.field_1080).method_10978(Boolean.valueOf(false))));
            this.mc.field_1724.method_7353((class_2561)var12, false);
        }
    }

    public String eye(double var1) {
        String var14;
        int var10;
        block63: {
            String var142;
            block70: {
                block68: {
                    block69: {
                        block67: {
                            double var3;
                            block62: {
                                StringBuilder var18;
                                int var13;
                                block61: {
                                    StringBuilder var182;
                                    int var10000;
                                    block60: {
                                        block66: {
                                            block64: {
                                                block65: {
                                                    var10 = -2093692158;
                                                    if (!(var1 >= 1.0E12)) break block64;
                                                    var3 = var1 / 1.0E12;
                                                    if (var3 != (double)((long)var3)) break block65;
                                                    var10000 = 0;
                                                    var182 = new StringBuilder("\u7fa1\u3fb1\u3fad");
                                                    var10 = 912567544;
                                                    break block60;
                                                }
                                                var10 = 1210965021;
                                                break block66;
                                            }
                                            var10 = -86436732;
                                            block40: while (true) {
                                                switch ((var10 + 1315620322 - 1914946508 ^ 0x2FD52C84) - 862007018 - 42116261 - 490293252) {
                                                    case -1512563061: {
                                                        if (var1 >= 1.0E9) {
                                                            var3 = var1 / 1.0E9;
                                                            if (var3 == (double)((long)var3)) {
                                                                var10000 = 0;
                                                                var182 = new StringBuilder("\u4a6d\uc86d\u846d");
                                                                var10 = -454456586;
                                                                break block60;
                                                            }
                                                            var10 = 212998994;
                                                            break block40;
                                                        }
                                                        var10 = -784131850;
                                                        continue block40;
                                                    }
                                                    case -1178699880: {
                                                        if (var1 >= 1000.0) {
                                                            var3 = var1 / 1000.0;
                                                            if (var3 == (double)((long)var3)) {
                                                                var10000 = 0;
                                                                var182 = new StringBuilder("\u0094\u0190\u012c");
                                                                var10 = 730304587;
                                                                break block60;
                                                            }
                                                            var10 = -1876332272;
                                                            break block40;
                                                        }
                                                        var10 = 1104217089;
                                                        continue block40;
                                                    }
                                                    case -977234152: {
                                                        var13 = 0;
                                                        var18 = new StringBuilder("\u0378\u0408\u0438\u0788");
                                                        var10 = -642279823;
                                                        break block61;
                                                    }
                                                    case -558887168: {
                                                        if (var1 == (double)((long)var1)) {
                                                            var13 = 0;
                                                            var18 = new StringBuilder("\uec96\uf086");
                                                            var10 = -1003279125;
                                                            break block61;
                                                        }
                                                        var10 = 1522637849;
                                                        continue block40;
                                                    }
                                                    default: {
                                                        if (var1 >= 1000000.0) {
                                                            var3 = var1 / 1000000.0;
                                                            if (var3 == (double)((long)var3)) {
                                                                var10000 = 0;
                                                                var182 = new StringBuilder("\u018f\u00d0\u00c7");
                                                                var10 = 1342339352;
                                                                break block60;
                                                            }
                                                            var10 = 441345876;
                                                            break block40;
                                                        }
                                                        var10 = 1187495321;
                                                        continue block40;
                                                    }
                                                }
                                                break;
                                            }
                                        }
                                        switch ((var10 ^ 0x1D24902E ^ 0x6579CE4C ^ 0x526D12D1 ^ 0x6D208815 ^ 0x14D83BF1) - 1655078237) {
                                            case -1187076627: {
                                                var10000 = 0;
                                                var182 = new StringBuilder("\ub28f\ub70f\ub88f\u930f\u8a0f");
                                                var10 = 663532277;
                                                break;
                                            }
                                            default: {
                                                var10000 = 0;
                                                var182 = new StringBuilder("\ufe82\ufeac\ufeaa\ufe3c\ufe72");
                                                var10 = 1420550364;
                                                break;
                                            }
                                            case -53188952: {
                                                var10000 = 0;
                                                var182 = new StringBuilder("\u0ab2\u0a9e\u0ae2\u0bbe\u0b2e");
                                                var10 = -1061395468;
                                                break;
                                            }
                                            case 1631260906: {
                                                var10000 = 0;
                                                var182 = new StringBuilder("\u05b0\u0710\u0730\u0e10\u0a70");
                                                var10 = -612432398;
                                            }
                                        }
                                    }
                                    while (true) {
                                        switch (((var10 ^ 0xCC1C00D) + 61300453 - 1609257701 + 639920466 ^ 0x5B2E3EB3) - 859819629) {
                                            case -1708107381: {
                                                var142 = var182.toString();
                                                if (var10000 >= 5) {
                                                    var10 = 1432253119;
                                                    break block62;
                                                }
                                                int var78 = var182.charAt(var10000) ^ 0x47 ^ 0x71;
                                                int var126 = (var78 & 0xFFF0) >> 4;
                                                int var79 = ((var78 & 0xFFF0) >> 4 | var78 << 12) ^ 0xA1;
                                                int var127 = ((((var78 & 0xFFF0) >> 4 | var78 << 12) ^ 0xA1) & 0xC000) >> 14;
                                                char var80 = (char)((((var126 | var78 << 12) ^ 0xA1) & 0xC000) >> 14 | (((var78 & 0xFFF0) >> 4 | var78 << 12) ^ 0xA1) << 2);
                                                var182.setCharAt(var10000, (char)(var127 | var79 << 2));
                                                ++var10000;
                                                var10 = -1061395468;
                                                break;
                                            }
                                            case -1243139951: {
                                                var142 = var182.toString();
                                                if (var10000 >= 3) {
                                                    var10 = 1948277632;
                                                    break block62;
                                                }
                                                int var73 = (var182.charAt(var10000) - 162 ^ 0xF3) + 200;
                                                int var124 = (var73 & 0xFFFF) >> 0;
                                                int var74 = (var73 & 0xFFFF) >> 0 | var73 << 16;
                                                int var125 = (((var73 & 0xFFFF) >> 0 | var73 << 16) & 0xFE00) >> 9;
                                                char var75 = (char)(((var124 | var73 << 16) & 0xFE00) >> 9 | ((var73 & 0xFFFF) >> 0 | var73 << 16) << 7);
                                                var182.setCharAt(var10000, (char)(var125 | var74 << 7));
                                                ++var10000;
                                                var10 = -454456586;
                                                break;
                                            }
                                            case -948881547: {
                                                var142 = var182.toString();
                                                if (var10000 >= 5) {
                                                    var10 = -1602085000;
                                                    break block62;
                                                }
                                                int var69 = var182.charAt(var10000) - 229 - 176 + 123 ^ 0x36;
                                                char var70 = (char)((var69 & 0xFFE0) >> 5 | var69 << 11);
                                                var182.setCharAt(var10000, (char)((var69 & 0xFFE0) >> 5 | var69 << 11));
                                                ++var10000;
                                                var10 = -612432398;
                                                break;
                                            }
                                            case 745279111: {
                                                var142 = var182.toString();
                                                if (var10000 >= 3) {
                                                    var10 = 1661421917;
                                                    break block62;
                                                }
                                                char var64 = var182.charAt(var10000);
                                                int var121 = (var64 & 0xC000) >> 14;
                                                int var65 = ((var64 & 0xC000) >> 14 | var64 << 2) + 212;
                                                int var122 = (((var64 & 0xC000) >> 14 | var64 << 2) + 212 & 0xFFFF) >> 0;
                                                var64 = (char)((((var121 | var64 << 2) + 212 & 0xFFFF) >> 0 | ((var64 & 0xC000) >> 14 | var64 << 2) + 212 << 16) - 19 + 223);
                                                var182.setCharAt(var10000, (char)((var122 | var65 << 16) - 19 + 223));
                                                ++var10000;
                                                var10 = 912567544;
                                                break;
                                            }
                                            case 1176820259: {
                                                var142 = var182.toString();
                                                if (var10000 >= 5) {
                                                    var10 = -1262810864;
                                                    break block62;
                                                }
                                                char var59 = var182.charAt(var10000);
                                                int var119 = (var59 & '\u0000') >> 16;
                                                int var60 = (((var59 & '\u0000') >> 16 | var59 << 0) ^ 0xDC) + 155;
                                                int var120 = ((((var59 & '\u0000') >> 16 | var59 << 0) ^ 0xDC) + 155 & 0xFFFE) >> 1;
                                                var59 = (char)(((((var119 | var59 << 0) ^ 0xDC) + 155 & 0xFFFE) >> 1 | (((var59 & '\u0000') >> 16 | var59 << 0) ^ 0xDC) + 155 << 15) + 169);
                                                var182.setCharAt(var10000, (char)((var120 | var60 << 15) + 169));
                                                ++var10000;
                                                var10 = 1420550364;
                                                break;
                                            }
                                            case 1246380647: {
                                                var142 = var182.toString();
                                                if (var10000 >= 3) {
                                                    var10 = 1799313460;
                                                    break block62;
                                                }
                                                char var55 = var182.charAt(var10000);
                                                char var56 = (char)((((var55 & 0xFFFF) >> 0 | var55 << 16) - 225 + 37 ^ 0x8F) - 55);
                                                var182.setCharAt(var10000, (char)((((var55 & 0xFFFF) >> 0 | var55 << 16) - 225 + 37 ^ 0x8F) - 55));
                                                ++var10000;
                                                var10 = 1342339352;
                                                break;
                                            }
                                            case 1992895678: {
                                                var142 = var182.toString();
                                                if (var10000 >= 3) {
                                                    var10 = -1128401815;
                                                    break block62;
                                                }
                                                char var47 = var182.charAt(var10000);
                                                char var52 = (char)((((((((((var47 & 0xC000) >> 14 | var47 << 2) & 0xFFF8) >> 3 | ((var47 & 0xC000) >> 14 | var47 << 2) << 13) & 0xF800) >> 11 | ((((var47 & 0xC000) >> 14 | var47 << 2) & 0xFFF8) >> 3 | ((var47 & 0xC000) >> 14 | var47 << 2) << 13) << 5) & 0xFE00) >> 9 | ((((((var47 & 0xC000) >> 14 | var47 << 2) & 0xFFF8) >> 3 | ((var47 & 0xC000) >> 14 | var47 << 2) << 13) & 0xF800) >> 11 | ((((var47 & 0xC000) >> 14 | var47 << 2) & 0xFFF8) >> 3 | ((var47 & 0xC000) >> 14 | var47 << 2) << 13) << 5) << 7) & 0xE000) >> 13 | ((((((((var47 & 0xC000) >> 14 | var47 << 2) & 0xFFF8) >> 3 | ((var47 & 0xC000) >> 14 | var47 << 2) << 13) & 0xF800) >> 11 | ((((var47 & 0xC000) >> 14 | var47 << 2) & 0xFFF8) >> 3 | ((var47 & 0xC000) >> 14 | var47 << 2) << 13) << 5) & 0xFE00) >> 9 | ((((((var47 & 0xC000) >> 14 | var47 << 2) & 0xFFF8) >> 3 | ((var47 & 0xC000) >> 14 | var47 << 2) << 13) & 0xF800) >> 11 | ((((var47 & 0xC000) >> 14 | var47 << 2) & 0xFFF8) >> 3 | ((var47 & 0xC000) >> 14 | var47 << 2) << 13) << 5) << 7) << 3);
                                                var182.setCharAt(var10000, (char)((((((((((var47 & 0xC000) >> 14 | var47 << 2) & 0xFFF8) >> 3 | ((var47 & 0xC000) >> 14 | var47 << 2) << 13) & 0xF800) >> 11 | ((((var47 & 0xC000) >> 14 | var47 << 2) & 0xFFF8) >> 3 | ((var47 & 0xC000) >> 14 | var47 << 2) << 13) << 5) & 0xFE00) >> 9 | ((((((var47 & 0xC000) >> 14 | var47 << 2) & 0xFFF8) >> 3 | ((var47 & 0xC000) >> 14 | var47 << 2) << 13) & 0xF800) >> 11 | ((((var47 & 0xC000) >> 14 | var47 << 2) & 0xFFF8) >> 3 | ((var47 & 0xC000) >> 14 | var47 << 2) << 13) << 5) << 7) & 0xE000) >> 13 | ((((((((var47 & 0xC000) >> 14 | var47 << 2) & 0xFFF8) >> 3 | ((var47 & 0xC000) >> 14 | var47 << 2) << 13) & 0xF800) >> 11 | ((((var47 & 0xC000) >> 14 | var47 << 2) & 0xFFF8) >> 3 | ((var47 & 0xC000) >> 14 | var47 << 2) << 13) << 5) & 0xFE00) >> 9 | ((((((var47 & 0xC000) >> 14 | var47 << 2) & 0xFFF8) >> 3 | ((var47 & 0xC000) >> 14 | var47 << 2) << 13) & 0xF800) >> 11 | ((((var47 & 0xC000) >> 14 | var47 << 2) & 0xFFF8) >> 3 | ((var47 & 0xC000) >> 14 | var47 << 2) << 13) << 5) << 7) << 3));
                                                ++var10000;
                                                var10 = 730304587;
                                                break;
                                            }
                                            default: {
                                                var142 = var182.toString();
                                                if (var10000 >= 5) {
                                                    var10 = -697869009;
                                                    break block62;
                                                }
                                                int var40 = var182.charAt(var10000);
                                                int var109 = (var40 & 0xFFFE) >> 1;
                                                int var41 = (var40 & 0xFFFE) >> 1 | var40 << 15;
                                                int var110 = (((var40 & 0xFFFE) >> 1 | var40 << 15) & 0xFE00) >> 9;
                                                var40 = ((var109 | var40 << 15) & 0xFE00) >> 9 | ((var40 & 0xFFFE) >> 1 | var40 << 15) << 7;
                                                var109 = ((var110 | var41 << 7) & 0xFFFC) >> 2;
                                                int var43 = (((var110 | var41 << 7) & 0xFFFC) >> 2 | var40 << 14) ^ 0xFA;
                                                int var112 = (((((var110 | var41 << 7) & 0xFFFC) >> 2 | var40 << 14) ^ 0xFA) & 0xF800) >> 11;
                                                char var44 = (char)((((var109 | var40 << 14) ^ 0xFA) & 0xF800) >> 11 | ((((var110 | var41 << 7) & 0xFFFC) >> 2 | var40 << 14) ^ 0xFA) << 5);
                                                var182.setCharAt(var10000, (char)(var112 | var43 << 5));
                                                ++var10000;
                                                var10 = 663532277;
                                                break;
                                            }
                                        }
                                    }
                                }
                                while (true) {
                                    switch ((var10 - 894078572 + 888133999 + 1175855216 ^ 0x4C8428C6) - 1552570255 ^ 0x2B69C053) {
                                        default: {
                                            var14 = var18.toString();
                                            if (var13 >= 2) {
                                                var10 = 260283609;
                                                break block63;
                                            }
                                            int var34 = var18.charAt(var13) ^ 0xB9;
                                            char var37 = (char)((((((var34 & 0xFFE0) >> 5 | var34 << 11) + 177 & 0) >> 16 | ((var34 & 0xFFE0) >> 5 | var34 << 11) + 177 << 0) & 0x8000) >> 15 | ((((var34 & 0xFFE0) >> 5 | var34 << 11) + 177 & 0) >> 16 | ((var34 & 0xFFE0) >> 5 | var34 << 11) + 177 << 0) << 1);
                                            var18.setCharAt(var13, (char)((((((var34 & 0xFFE0) >> 5 | var34 << 11) + 177 & 0) >> 16 | ((var34 & 0xFFE0) >> 5 | var34 << 11) + 177 << 0) & 0x8000) >> 15 | ((((var34 & 0xFFE0) >> 5 | var34 << 11) + 177 & 0) >> 16 | ((var34 & 0xFFE0) >> 5 | var34 << 11) + 177 << 0) << 1));
                                            ++var13;
                                            var10 = -1003279125;
                                            break;
                                        }
                                        case -603647552: {
                                            var14 = var18.toString();
                                            if (var13 >= 4) {
                                                var10 = -1918779898;
                                                break block63;
                                            }
                                            int var29 = var18.charAt(var13) + 2 - 86;
                                            int var10004 = (var29 & 0xFFFF) >> 0;
                                            int var30 = ((var29 & 0xFFFF) >> 0 | var29 << 16) - 212;
                                            int var105 = (((var29 & 0xFFFF) >> 0 | var29 << 16) - 212 & 0xFFF0) >> 4;
                                            char var31 = (char)(((var10004 | var29 << 16) - 212 & 0xFFF0) >> 4 | ((var29 & 0xFFFF) >> 0 | var29 << 16) - 212 << 12);
                                            var18.setCharAt(var13, (char)(var105 | var30 << 12));
                                            ++var13;
                                            var10 = -642279823;
                                            break;
                                        }
                                    }
                                }
                            }
                            switch (var10 + 502501348 + 1668203705 + 490112873 - 513665451 + 1942500585 - 1955288987) {
                                case -728350104: {
                                    var142 = String.format(var142.toString(), var3);
                                    break block67;
                                }
                                case -499181306: {
                                    var142 = String.format(var142.toString(), (long)var3);
                                    break block68;
                                }
                                case -361289763: {
                                    var142 = String.format(var142.toString(), (long)var3);
                                    break block69;
                                }
                                default: {
                                    var142 = String.format(var142.toString(), (long)var3);
                                    break block67;
                                }
                                case 532279073: {
                                    var142 = String.format(var142.toString(), var3);
                                    break;
                                }
                                case 871553209: {
                                    var142 = String.format(var142.toString(), var3);
                                    break block69;
                                }
                                case 1005962258: {
                                    var142 = String.format(var142.toString(), (long)var3);
                                    break;
                                }
                                case 1436495064: {
                                    var142 = String.format(var142.toString(), var3);
                                    break block68;
                                }
                            }
                            var10 = -1643227394;
                            break block70;
                        }
                        var10 = 1386931616;
                        break block70;
                    }
                    var10 = -569684941;
                    break block70;
                }
                var10 = 360312898;
            }
            switch (var10 + 698916993 + 1340471005 + 1731984592 - 352301521 - 923738439 + 1437428188) {
                case -2005433872: {
                    return var142;
                }
                default: {
                    return var142;
                }
                case -1893580: {
                    return var142;
                }
                case 1024725138: 
            }
            return var142;
        }
        return switch ((var10 + 258267279 + 779341023 ^ 0xD320111 ^ 0x1128DBE9) + 48877856 + 604359770) {
            case -28289274 -> String.format(var14.toString(), var1);
            default -> String.format(var14.toString(), (long)var1);
        };
    }

    public static native void guard();

    static {
        Loader.init(FakePay.class);
    }
}

