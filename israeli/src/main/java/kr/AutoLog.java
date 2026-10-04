/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 *  net.minecraft.class_1657
 *  net.minecraft.class_2561
 *  net.minecraft.class_2661
 */
package kr;

import java.io.IOException;
import java.lang.invoke.LambdaMetafactory;
import java.util.concurrent.CompletableFuture;
import kr.BooleanSetting;
import kr.DiscordWebhook;
import kr.EventHandler;
import kr.Friends;
import kr.KryptonClient;
import kr.KryptonColor;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.StringSetting;
import kr.Waypoint;
import kr.WorldTickEvent;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_2561;
import net.minecraft.class_2661;

public class AutoLog
extends Module {
    public NumberSetting tmj;
    public StringSetting tq;
    public BooleanSetting xd;
    public int hb;

    public AutoLog() {
        super("Auto Log", "Automatically logs off when someone is near you", -1, ModuleCategory.MISC);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Auto Log");
        String var2 = "Auto Log";
        boolean var10 = false;
        StringBuilder var24 = new StringBuilder("Automatically logs off when someone is near you");
        var10001 = false;
        var10002 = new StringBuilder("Player Distance");
        this.tmj = new NumberSetting("Player Distance", 5.0, 360.0, 0.0, 1.0);
        var10001 = false;
        var10002 = new StringBuilder("Webhook");
        this.tq = new StringSetting("Webhook", "").eu();
        var10001 = false;
        var10002 = new StringBuilder("Ignore Friends");
        this.xd = new BooleanSetting("Ignore Friends", true);
        this.addSettings(this.xd, this.tmj, this.tq);
    }

    @Override
    public void onEnable() {
        super.onEnable();
    }

    @Override
    public void onDisable() {
        super.onDisable();
    }

    /*
     * Unable to fully structure code
     */
    @EventHandler
    public void gd(WorldTickEvent var1) {
        var20 = -979772326;
        var20 = this.mc.field_1724 != null && this.mc.field_1687 != null ? 812970652 : -308729246;
        while (true) {
            switch ((var20 - 1613903095 - 1425402455 ^ 464718403) + 1163714805 - 1318945589 + 550526117) {
                case 20637762: {
                    var2 = this.mc.field_1724.method_73189();
                    var3 = this.mc.field_1687.method_18112().iterator();
                    block41: while (true) {
                        var20 = 141134113;
                        while (true) {
                            switch (var20 - 1810780399 - 2126895825 + 533970337 - 579384695 + 621478490 - 1054024525) {
                                default: {
                                    return;
                                }
                                case 20464792: 
                            }
                            if (!var3.hasNext()) ** GOTO lbl279
                            var4 = (class_1297)var3.next();
                            if (!(var4 instanceof class_1657)) continue block41;
                            var5 = (class_1657)var4;
                            if (var4 == this.mc.field_1724) continue block41;
                            var20 = -971200295;
                            block43: while (true) {
                                switch ((var20 - 250907488 - 2117614875 ^ 1739737283 ^ 1852599071) - 1769495695 + 1099899807) {
                                    default: {
                                        var6 = var2.method_1022(var4.method_73189());
                                        if (var6 > this.tmj.apn()) continue block41;
                                        var15 = var8 = var5.method_5477().getString();
                                        var10000 = new StringBuilder();
                                        var10001 = 0;
                                        var10002 = new StringBuilder("\uff82\uff92\uffab\uffa0\uffa9\uffad\uffb6\uffb7\uff79\uff98\uffac\uffad\uffb6\uff95\uffb6\uffbe\uff84\uff79\uff89\uffb5\uffb8\uffa0\uffbc\uffab\uff79");
                                        block44: while (true) {
                                            var20 = 1365252157;
                                            while (true) {
                                                switch ((var20 + 499043490 - 458852107 + 1792527104 + 1711246726 ^ 1529401511) - 1544958230) {
                                                    case -1590523464: {
                                                        var34 = var10002;
                                                        if (var10001 >= 16) ** GOTO lbl45
                                                        var97 = var10002.charAt(var10001) - 68;
                                                        var148 = (var97 & 65520) >> 4;
                                                        var98 = ((var97 & 65520) >> 4 | var97 << 12) - 167;
                                                        var149 = (((var97 & 65520) >> 4 | var97 << 12) - 167 & 65532) >> 2;
                                                        var99 = (char)((((var148 | var97 << 12) - 167 & 65532) >> 2 | ((var97 & 65520) >> 4 | var97 << 12) - 167 << 14) + 190);
                                                        var10002.setCharAt(var10001, (char)((var149 | var98 << 14) + 190));
                                                        ++var10001;
                                                        ** GOTO lbl272
lbl45:
                                                        // 1 sources

                                                        var20 = -1622913467;
                                                        break;
                                                    }
                                                    default: {
                                                        var34 = var10002;
                                                        if (var10001 < 25) {
                                                            var10002.setCharAt(var10001, (char)(var10002.charAt(var10001) + 71 + 180 + 78 - 137 ^ 25));
                                                            ++var10001;
                                                            continue block44;
                                                        }
                                                        var20 = -965666469;
                                                    }
                                                }
                                                switch (((var20 ^ 724416660) + 87285155 ^ 2075268866) + 1835222819 - 1541615935 ^ 2027317435) {
                                                    case -1418087967: {
                                                        var9 = class_2561.method_43470((String)var10000.append(var34.toString()).toString());
                                                        this.mc.field_1724.field_3944.method_52781(new class_2661((class_2561)var9));
                                                        this.hb = 10;
                                                        var10 = this.tq.kk();
                                                        if (var10.isEmpty()) continue block41;
                                                        var11 = var5.method_24515();
                                                        var16 = var5.method_5845();
                                                        var10000 = new StringBuilder();
                                                        var10001 = 0;
                                                        var10002 = new StringBuilder("\ubc00\ua000\ua000\ua400\ua100\u6a00\u7500\u7500\ua200\uaf00\ub600\ub000\uaf00\ua200\u7600\ub100\ua200\ub300\uae00\ua000\uab00\u7600\uad00\uad00\u7500\u6100\ub000\u7500\ub200\u9f00\ua100\ua000\u7500");
                                                        block46: while (true) {
                                                            var20 = -2133308433;
                                                            while (true) {
                                                                switch ((var20 + 1365751257 + 492690764 ^ 636999253) - 1397527728 - 2084635658 + 137855104) {
                                                                    default: {
                                                                        var36 = var10002;
                                                                        if (var10001 >= 12) ** GOTO lbl81
                                                                        var93 = (var10002.charAt(var10001) ^ 158) + 104;
                                                                        var146 = (var93 & 49152) >> 14;
                                                                        var94 = ((var93 & 49152) >> 14 | var93 << 2) + 183;
                                                                        var147 = (((var93 & 49152) >> 14 | var93 << 2) + 183 & 65472) >> 6;
                                                                        var95 = (char)(((var146 | var93 << 2) + 183 & 65472) >> 6 | ((var93 & 49152) >> 14 | var93 << 2) + 183 << 10);
                                                                        var10002.setCharAt(var10001, (char)(var147 | var94 << 10));
                                                                        ++var10001;
                                                                        ** GOTO lbl267
lbl81:
                                                                        // 1 sources

                                                                        var20 = -1101656978;
                                                                        break;
                                                                    }
                                                                    case 51638535: {
                                                                        var36 = var10002;
                                                                        if (var10001 < 33) {
                                                                            var61 = var10002.charAt(var10001);
                                                                            var10005 = (var61 & 65504) >> 5;
                                                                            var62 = ((var61 & 65504) >> 5 | var61 << 11) - 243 - 242 ^ 187;
                                                                            var123 = ((((var61 & 65504) >> 5 | var61 << 11) - 243 - 242 ^ 187) & 65528) >> 3;
                                                                            var61 = (char)((((var10005 | var61 << 11) - 243 - 242 ^ 187) & 65528) >> 3 | (((var61 & 65504) >> 5 | var61 << 11) - 243 - 242 ^ 187) << 13);
                                                                            var10002.setCharAt(var10001, (char)(var123 | var62 << 13));
                                                                            ++var10001;
                                                                            continue block46;
                                                                        }
                                                                        var20 = -672123577;
                                                                    }
                                                                }
                                                                switch (var20 + 963958500 + 447028138 - 1545445740 + 1131974506 + 1648932078 + 707673492) {
                                                                    default: {
                                                                        var12 = var10000.append(var36.toString()).toString();
                                                                        var13 = new DiscordWebhook(var10);
                                                                        var10002 = new StringBuilder("\ua447\ua5e7\ua5df\ua537\ua41f\ua537\ua577\ua73f\ua45f\ua567\ua5df\ua567\ua557\ua5df\ua537\ua5cf");
                                                                        for (var10001 = 0; var10001 < 16; ++var10001) {
                                                                            var67 = var10002.charAt(var10001);
                                                                            var124 = (var67 & 57344) >> 13;
                                                                            var68 = ((var67 & 57344) >> 13 | var67 << 3) + 3;
                                                                            var125 = (((var67 & 57344) >> 13 | var67 << 3) + 3 & 65472) >> 6;
                                                                            var67 = (char)((((var124 | var67 << 3) + 3 & 65472) >> 6 | ((var67 & 57344) >> 13 | var67 << 3) + 3 << 10) ^ 122 ^ 178);
                                                                            var10002.setCharAt(var10001, (char)((var125 | var68 << 10) ^ 122 ^ 178));
                                                                        }
                                                                        var13.hcc(var10002.toString());
                                                                        var33 = var14 = new Waypoint();
                                                                        var10001 = 0;
                                                                        var10002 = new StringBuilder("\u04c3\u0423\u047b\u03bb\u041b\u03f3\u0243\u0563\u041b\u03e3\u041b\u046b\u03e3\u041b\u0463");
                                                                        block49: while (true) {
                                                                            var20 = 146521139;
                                                                            while (true) {
                                                                                switch (((var20 + 166295262 ^ 1036532817) - 916610971 ^ 507941383) + 362553057 ^ 174631100) {
                                                                                    case -556852694: {
                                                                                        var40 = var10002;
                                                                                        if (var10001 >= 8) ** GOTO lbl127
                                                                                        var89 = var10002.charAt(var10001);
                                                                                        var144 = (var89 & '\u0000') >> 16;
                                                                                        var90 = ((var89 & '\u0000') >> 16 | var89 << 0) + 33;
                                                                                        var145 = (((var89 & '\u0000') >> 16 | var89 << 0) + 33 & 65532) >> 2;
                                                                                        var89 = (char)((((var144 | var89 << 0) + 33 & 65532) >> 2 | ((var89 & '\u0000') >> 16 | var89 << 0) + 33 << 14) - 103 + 123);
                                                                                        var10002.setCharAt(var10001, (char)((var145 | var90 << 14) - 103 + 123));
                                                                                        ++var10001;
                                                                                        ** GOTO lbl259
lbl127:
                                                                                        // 1 sources

                                                                                        var20 = 535832062;
                                                                                        break;
                                                                                    }
                                                                                    case -471150710: {
                                                                                        var40 = var10002;
                                                                                        if (var10001 >= 11) ** GOTO lbl137
                                                                                        var81 = var10002.charAt(var10001) - 183;
                                                                                        var82 = (char)(((var81 & 65024) >> 9 | var81 << 7) - 148 ^ 103 ^ 215);
                                                                                        var10002.setCharAt(var10001, (char)(((var81 & 65024) >> 9 | var81 << 7) - 148 ^ 103 ^ 215));
                                                                                        ++var10001;
                                                                                        ** GOTO lbl257
lbl137:
                                                                                        // 1 sources

                                                                                        var20 = 538019736;
                                                                                        break;
                                                                                    }
                                                                                    default: {
                                                                                        var40 = var10002;
                                                                                        if (var10001 < 15) {
                                                                                            var76 = var10002.charAt(var10001);
                                                                                            var127 = (var76 & '\u0000') >> 16;
                                                                                            var77 = ((var76 & '\u0000') >> 16 | var76 << 0) ^ 35;
                                                                                            var128 = ((((var76 & '\u0000') >> 16 | var76 << 0) ^ 35) & 65528) >> 3;
                                                                                            var76 = (char)(((((var127 | var76 << 0) ^ 35) & 65528) >> 3 | (((var76 & '\u0000') >> 16 | var76 << 0) ^ 35) << 13) - 45 ^ 63);
                                                                                            var10002.setCharAt(var10001, (char)((var128 | var77 << 13) - 45 ^ 63));
                                                                                            ++var10001;
                                                                                            continue block49;
                                                                                        }
                                                                                        var20 = -1158557595;
                                                                                        break;
                                                                                    }
                                                                                    case 1801845507: {
                                                                                        var40 = var10002;
                                                                                        if (var10001 >= 11) ** GOTO lbl160
                                                                                        var72 = var10002.charAt(var10001) - 141;
                                                                                        var73 = (char)(((var72 & 49152) >> 14 | var72 << 2) + 233 + 106 - 64);
                                                                                        var10002.setCharAt(var10001, (char)(((var72 & 49152) >> 14 | var72 << 2) + 233 + 106 - 64));
                                                                                        ++var10001;
                                                                                        ** GOTO lbl261
lbl160:
                                                                                        // 1 sources

                                                                                        var20 = 1187119245;
                                                                                    }
                                                                                }
                                                                                switch (var20 + 22550077 - 842332980 - 1858950791 + 1414252609 + 1285497900 - 627073665) {
                                                                                    case -1764614445: {
                                                                                        var33.hhx(var40.toString());
                                                                                        var14.ahy(KryptonColor.olz);
                                                                                        var14.hoq(var12);
                                                                                        var33 = var14;
                                                                                        var10001 = 0;
                                                                                        var10002 = new StringBuilder("\ue8b9\ue0b9\ucab9\ubab9\ud2b9\uacb9\u48b9\u24ba\ucab9\ue2b9\ud2b9");
                                                                                        break;
                                                                                    }
                                                                                    case -70224788: {
                                                                                        var42 = var40.toString();
                                                                                        var87 = new StringBuilder("\u00fa\u00c2Z\u0302\u00d2\u02e2\u02b2\u02ca\u02ea\u02aa\u026a");
                                                                                        for (var56 = 0; var56 < 11; ++var56) {
                                                                                            var113 = var87.charAt(var56) + 239 ^ 130 ^ 67;
                                                                                            var153 = (var113 & 65528) >> 3;
                                                                                            var114 = (var113 & 65528) >> 3 | var113 << 13;
                                                                                            var154 = (((var113 & 65528) >> 3 | var113 << 13) & 65535) >> 0;
                                                                                            var115 = (char)(((var153 | var113 << 13) & 65535) >> 0 | ((var113 & 65528) >> 3 | var113 << 13) << 16);
                                                                                            var87.setCharAt(var56, (char)(var154 | var114 << 16));
                                                                                        }
                                                                                        var33.ypf(var42, String.format(var87.toString(), new Object[]{var6}), true);
                                                                                        var33 = var14;
                                                                                        var10001 = 0;
                                                                                        var10002 = new StringBuilder("\u4059\u4064\u4064d\u8061\uc062c\uc060\u8065\uc061\u4065");
                                                                                        ** GOTO lbl261
                                                                                    }
                                                                                    default: {
                                                                                        var33.ypf(var40.toString(), var8, true);
                                                                                        var33 = var14;
                                                                                        var10001 = 0;
                                                                                        var10002 = new StringBuilder("\u009f\u0133\u015b\u015f\u0113\u0147\u011b\u0123");
                                                                                        ** GOTO lbl259
                                                                                    }
                                                                                    case 581062395: {
                                                                                        var41 = var40.toString();
                                                                                        var18 = var19 = var11.method_10260();
                                                                                        var17 = var11.method_10263();
                                                                                        var10002 = new StringBuilder();
                                                                                        var85 = 0;
                                                                                        var108 = new StringBuilder("\u3310\u2210\u2710");
                                                                                        block52: while (true) {
                                                                                            var20 = 1254916720;
                                                                                            while (true) {
                                                                                                switch (var20 + 361145986 + 1247559456 + 634124477 + 1177340370 - 305247096 + 258082529) {
                                                                                                    case -63010329: {
                                                                                                        var86 = var108;
                                                                                                        if (var85 >= 5) ** GOTO lbl216
                                                                                                        var139 = var108.charAt(var85) + 169 + 21;
                                                                                                        var140 = (char)(((var139 & 65532) >> 2 | var139 << 14) + 251 + 103);
                                                                                                        var108.setCharAt(var85, (char)(((var139 & 65532) >> 2 | var139 << 14) + 251 + 103));
                                                                                                        ++var85;
                                                                                                        ** GOTO lbl253
lbl216:
                                                                                                        // 1 sources

                                                                                                        var20 = -989015363;
                                                                                                        break;
                                                                                                    }
                                                                                                    default: {
                                                                                                        var86 = var108;
                                                                                                        if (var85 < 3) {
                                                                                                            var133 = var108.charAt(var85);
                                                                                                            var136 = (char)(((((((var133 & '\u0000') >> 16 | var133 << 0) & 65520) >> 4 | ((var133 & '\u0000') >> 16 | var133 << 0) << 12) - 178 ^ 191) & 65528) >> 3 | (((((var133 & '\u0000') >> 16 | var133 << 0) & 65520) >> 4 | ((var133 & '\u0000') >> 16 | var133 << 0) << 12) - 178 ^ 191) << 13);
                                                                                                            var108.setCharAt(var85, (char)(((((((var133 & '\u0000') >> 16 | var133 << 0) & 65520) >> 4 | ((var133 & '\u0000') >> 16 | var133 << 0) << 12) - 178 ^ 191) & 65528) >> 3 | (((((var133 & '\u0000') >> 16 | var133 << 0) & 65520) >> 4 | ((var133 & '\u0000') >> 16 | var133 << 0) << 12) - 178 ^ 191) << 13));
                                                                                                            ++var85;
                                                                                                            continue block52;
                                                                                                        }
                                                                                                        var20 = -1175241709;
                                                                                                        break;
                                                                                                    }
                                                                                                    case 1166430984: {
                                                                                                        var86 = var108;
                                                                                                        if (var85 >= 5) ** GOTO lbl234
                                                                                                        var108.setCharAt(var85, (char)((var108.charAt(var85) + 209 ^ 243) + 46 - 224 + 36));
                                                                                                        ++var85;
                                                                                                        ** GOTO lbl255
lbl234:
                                                                                                        // 1 sources

                                                                                                        var20 = -1371700517;
                                                                                                    }
                                                                                                }
                                                                                                switch ((var20 - 1334675616 ^ 2127043135 ^ 1990144483) + 206171682 - 317941984 + 1738578464) {
                                                                                                    case -1209011895: {
                                                                                                        var10002 = var10002.append(var86.toString()).append(var18);
                                                                                                        var85 = 0;
                                                                                                        var108 = new StringBuilder("\ufa6d\ufa3d\ufb25\ufaa5\ufa3d");
                                                                                                        break;
                                                                                                    }
                                                                                                    case -1020676079: {
                                                                                                        var10002 = var10002.append(var86.toString()).append(var17);
                                                                                                        var85 = 0;
                                                                                                        var108 = new StringBuilder("\uff78\uff8c\uff43\uff6a\uff8c");
                                                                                                        ** GOTO lbl255
                                                                                                    }
                                                                                                    default: {
                                                                                                        var33.ypf(var41, var10002.append(var86.toString()).append(var19).toString(), false);
                                                                                                        var13.ym(var14);
                                                                                                        CompletableFuture.runAsync((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$gd$0(kr.DiscordWebhook ), ()V)((DiscordWebhook)var13));
                                                                                                        break block43;
                                                                                                    }
                                                                                                }
lbl253:
                                                                                                // 2 sources

                                                                                                var20 = 858951245;
                                                                                                continue;
lbl255:
                                                                                                // 2 sources

                                                                                                var20 = 2088392558;
                                                                                            }
                                                                                            break;
                                                                                        }
                                                                                    }
                                                                                }
lbl257:
                                                                                // 2 sources

                                                                                var20 = 799117022;
                                                                                continue;
lbl259:
                                                                                // 2 sources

                                                                                var20 = -532814274;
                                                                                continue;
lbl261:
                                                                                // 2 sources

                                                                                var20 = -1406614713;
                                                                            }
                                                                            break;
                                                                        }
                                                                    }
                                                                    case -1612969899: 
                                                                }
                                                                var10000 = var10000.append(var36.toString()).append(var16);
                                                                var10001 = 0;
                                                                var10002 = new StringBuilder("\u43c4\u4554\u46c4\u4614\u46a4\u45e4\u4634\u43a4\u4644\u4524\u4514\u46f4");
lbl267:
                                                                // 2 sources

                                                                var20 = 1186002819;
                                                            }
                                                            break;
                                                        }
                                                    }
                                                }
                                                var10000 = var10000.append(var34.toString()).append(var15);
                                                var10001 = 0;
                                                var10002 = new StringBuilder("\ue373\uf5b3\uf833\ue373\uf433\uf673\uf733\uf833\uf4b3\ue373\uf873\uf733\ue373\uf9b3\uf733\uf8b3");
lbl272:
                                                // 2 sources

                                                var20 = -752628660;
                                            }
                                            break;
                                        }
                                    }
                                    case 155749010: {
                                        if (!this.xd.ax() || !((Friends)KryptonClient.euq.bs.is(Friends.class)).vo(var5)) ** break;
                                        continue block41;
                                        var20 = 1408353840;
                                        continue block43;
                                    }
                                }
                                break;
                            }
lbl279:
                            // 2 sources

                            var20 = -775158269;
                        }
                        break;
                    }
                }
                case 995212220: {
                    return;
                }
            }
            if (this.hb > 0) {
                --this.hb;
                return;
            }
            var20 = -1488959764;
        }
    }

    private static /* synthetic */ void lambda$gd$0(DiscordWebhook var13) {
        int var2x = 48115794;
        var2x = -887661176;
        while (true) {
            switch ((var2x ^ 0x1481529F ^ 0x520A8E9D) - 2123007545 + 1068067606 ^ 0x68F55CA0 ^ 0x11760241) {
                case -324333944: {
                    return;
                }
            }
            try {
                var13.po();
            }
            catch (IOException var3x) {
                return;
            }
            var2x = -1836927090;
        }
    }
}

