/*
 * Decompiled with CFR 0.152.
 */
package kr;

import java.io.IOException;
import java.lang.invoke.LambdaMetafactory;
import java.util.concurrent.CompletableFuture;
import kr.DiscordWebhook;
import kr.EventHandler;
import kr.InputUtil;
import kr.KeybindSetting;
import kr.KryptonColor;
import kr.Module;
import kr.ModuleCategory;
import kr.StringSetting;
import kr.Waypoint;
import kr.WorldTickEvent;

public class CordSnapper
extends Module {
    public KeybindSetting rd;
    public StringSetting tq;
    public int hb;

    public CordSnapper() {
        super("Cord Snapper", "Sends base coordinates to a Discord webhook", -1, ModuleCategory.MISC);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Cord Snapper");
        String var2 = "Cord Snapper";
        boolean var8 = false;
        StringBuilder var17 = new StringBuilder("Sends base coordinates to a Discord webhook");
        var10001 = false;
        var10002 = new StringBuilder("Activate Key");
        this.rd = new KeybindSetting("Activate Key", -1, false);
        var10001 = false;
        var10002 = new StringBuilder("Webhook");
        this.tq = new StringSetting("Webhook", "").eu();
        this.hb = 0;
        this.addSettings(this.rd, this.tq);
    }

    /*
     * Unable to fully structure code
     */
    @EventHandler
    public void gd(WorldTickEvent var1) {
        block43: {
            var10 = -1716560254;
            if (this.mc.field_1724 == null) break block43;
            var10 = -1476922493;
            block28: while (true) {
                switch ((var10 - 268825681 ^ 1327218236) + 1731340920 - 622306560 ^ 808668393 ^ 884146441) {
                    case -1713481899: {
                        if (!InputUtil.mc(this.rd.fh())) ** GOTO lbl174
                        var2 = new DiscordWebhook(this.tq.ko);
                        var3 = (int)this.mc.field_1724.method_23317();
                        var4 = (int)this.mc.field_1724.method_23318();
                        var5 = (int)this.mc.field_1724.method_23321();
                        var10000 = new Waypoint();
                        var10001 = 0;
                        var10002 = new StringBuilder("\u849c\ub29c\ub29c\ub31c\ub41c\ub79c\ub11c\u8b9c\ubc1c\ub59c\ubc9c\u6a1c\u801c\ub29c\ub69c\ub69c\ub59c\ub41c");
                        block29: while (true) {
                            var10 = 1986180101;
                            while (true) {
                                switch (((var10 ^ 797732934) + 178313903 - 106720207 + 1065846892 ^ 854769605) + 2020463676) {
                                    default: {
                                        var24 = var10002;
                                        if (var10001 < 18) {
                                            var48 = var10002.charAt(var10001) ^ 156;
                                            var49 = (char)((((var48 & 65408) >> 7 | var48 << 9) ^ 40) - 145 - 76);
                                            var10002.setCharAt(var10001, (char)((((var48 & 65408) >> 7 | var48 << 9) ^ 40) - 145 - 76));
                                            ++var10001;
                                            continue block29;
                                        }
                                        var10 = 1616713534;
                                        break;
                                    }
                                    case 1973805930: {
                                        var24 = var10002;
                                        if (var10001 >= 12) ** GOTO lbl37
                                        var34 = var10002.charAt(var10001) - 115 ^ 96;
                                        var37 = (char)((((((var34 & 63488) >> 11 | var34 << 5) & 65472) >> 6 | ((var34 & 63488) >> 11 | var34 << 5) << 10) & 0) >> 16 | ((((var34 & 63488) >> 11 | var34 << 5) & 65472) >> 6 | ((var34 & 63488) >> 11 | var34 << 5) << 10) << 0);
                                        var10002.setCharAt(var10001, (char)((((((var34 & 63488) >> 11 | var34 << 5) & 65472) >> 6 | ((var34 & 63488) >> 11 | var34 << 5) << 10) & 0) >> 16 | ((((var34 & 63488) >> 11 | var34 << 5) & 65472) >> 6 | ((var34 & 63488) >> 11 | var34 << 5) << 10) << 0));
                                        ++var10001;
                                        ** GOTO lbl172
lbl37:
                                        // 1 sources

                                        var10 = 415616539;
                                    }
                                }
                                switch ((var10 - 1362975944 + 209709828 + 359314241 ^ 951498661 ^ 2130039750) - 1171599219) {
                                    case 829689189: {
                                        var10000 = var10000.hhx(var24.toString());
                                        var10001 = 0;
                                        var10002 = new StringBuilder("\u0159\u0131\u0131\u00f7\u011b\u0125\u012f\u0115\u00fb\u011d\u00f9\u0087");
                                        break;
                                    }
                                    default: {
                                        var10000 = var10000.njv(var24.toString());
                                        var7 = var3;
                                        var10002 = new StringBuilder();
                                        var40 = 0;
                                        var53 = new StringBuilder("\u0480\u0480");
                                        block31: while (true) {
                                            var10 = 474889631;
                                            while (true) {
                                                switch ((var10 - 36153962 ^ 1600356731 ^ 1019730222) + 1439612966 + 1834387515 - 606200337) {
                                                    default: {
                                                        var41 = var53;
                                                        if (var40 < 2) {
                                                            var88 = (var53.charAt(var40) ^ 254 ^ 207) + 143;
                                                            var109 = (var88 & 64512) >> 10;
                                                            var89 = (var88 & 64512) >> 10 | var88 << 6;
                                                            var110 = (((var88 & 64512) >> 10 | var88 << 6) & 63488) >> 11;
                                                            var90 = (char)(((var109 | var88 << 6) & 63488) >> 11 | ((var88 & 64512) >> 10 | var88 << 6) << 5);
                                                            var53.setCharAt(var40, (char)(var110 | var89 << 5));
                                                            ++var40;
                                                            continue block31;
                                                        }
                                                        var10 = 536638365;
                                                        break;
                                                    }
                                                    case 1256018122: {
                                                        var41 = var53;
                                                        if (var40 >= 2) ** GOTO lbl73
                                                        var53.setCharAt(var40, (char)(((var53.charAt(var40) ^ 191) + 2 ^ 220) - 162 - 96));
                                                        ++var40;
                                                        ** GOTO lbl170
lbl73:
                                                        // 1 sources

                                                        var10 = 1715412590;
                                                    }
                                                }
                                                switch ((var10 - 1393132997 + 1501537924 - 1356463716 ^ 307230642) + 1436613647 ^ 1897626610) {
                                                    default: {
                                                        var10000 = var10000.ypf("X", var10002.append(var41.toString()).toString(), true);
                                                        var8 = var4;
                                                        var10002 = new StringBuilder();
                                                        var40 = 0;
                                                        var53 = new StringBuilder("\u4034\u4034");
                                                        block33: while (true) {
                                                            var10 = 572241028;
                                                            while (true) {
                                                                switch (((var10 - 1531901355 ^ 1543064929) + 623281231 + 2013795463 ^ 6860592) + 1616837000) {
                                                                    case -2133119974: {
                                                                        var43 = var53;
                                                                        if (var40 >= 2) ** GOTO lbl96
                                                                        var84 = var53.charAt(var40);
                                                                        var107 = (var84 & 65504) >> 5;
                                                                        var85 = (var84 & 65504) >> 5 | var84 << 11;
                                                                        var108 = (((var84 & 65504) >> 5 | var84 << 11) & 49152) >> 14;
                                                                        var84 = (char)((((var107 | var84 << 11) & 49152) >> 14 | ((var84 & 65504) >> 5 | var84 << 11) << 2) - 252 + 40 + 25);
                                                                        var53.setCharAt(var40, (char)((var108 | var85 << 2) - 252 + 40 + 25));
                                                                        ++var40;
                                                                        ** GOTO lbl164
lbl96:
                                                                        // 1 sources

                                                                        var10 = -1178602877;
                                                                        break;
                                                                    }
                                                                    default: {
                                                                        var43 = var53;
                                                                        if (var40 < 2) {
                                                                            var69 = var53.charAt(var40);
                                                                            var72 = (char)((((((((var69 & 65535) >> 0 | var69 << 16) & 57344) >> 13 | ((var69 & 65535) >> 0 | var69 << 16) << 3) & 65534) >> 1 | ((((var69 & 65535) >> 0 | var69 << 16) & 57344) >> 13 | ((var69 & 65535) >> 0 | var69 << 16) << 3) << 15) ^ 22) - 157);
                                                                            var53.setCharAt(var40, (char)((((((((var69 & 65535) >> 0 | var69 << 16) & 57344) >> 13 | ((var69 & 65535) >> 0 | var69 << 16) << 3) & 65534) >> 1 | ((((var69 & 65535) >> 0 | var69 << 16) & 57344) >> 13 | ((var69 & 65535) >> 0 | var69 << 16) << 3) << 15) ^ 22) - 157));
                                                                            ++var40;
                                                                            continue block33;
                                                                        }
                                                                        var10 = 2022190656;
                                                                    }
                                                                }
                                                                switch (var10 + 1049884687 - 1810814711 - 780220790 + 1797706844 - 1163634385 + 1439718522) {
                                                                    default: {
                                                                        var10002 = var10002.append(var43.toString()).append(var8);
                                                                        var40 = 0;
                                                                        var53 = new StringBuilder("\u0728\u0728");
                                                                        break;
                                                                    }
                                                                    case -645962710: {
                                                                        var10000 = var10000.ypf("Y", var10002.append(var43.toString()).toString(), true);
                                                                        var9 = var5;
                                                                        var10002 = new StringBuilder();
                                                                        var40 = 0;
                                                                        var53 = new StringBuilder("nn");
                                                                        block35: while (true) {
                                                                            var10 = -1199775053;
                                                                            while (true) {
                                                                                switch ((var10 + 1457968087 + 294090537 - 1812440512 ^ 2103233405) + 1488150094 - 901068344) {
                                                                                    default: {
                                                                                        var45 = var53;
                                                                                        if (var40 >= 2) ** GOTO lbl134
                                                                                        var80 = var53.charAt(var40);
                                                                                        var105 = (var80 & 65504) >> 5;
                                                                                        var81 = (((var80 & 65504) >> 5 | var80 << 11) ^ 192) - 85;
                                                                                        var106 = ((((var80 & 65504) >> 5 | var80 << 11) ^ 192) - 85 & 57344) >> 13;
                                                                                        var80 = (char)(((((var105 | var80 << 11) ^ 192) - 85 & 57344) >> 13 | (((var80 & 65504) >> 5 | var80 << 11) ^ 192) - 85 << 3) + 150);
                                                                                        var53.setCharAt(var40, (char)((var106 | var81 << 3) + 150));
                                                                                        ++var40;
                                                                                        ** GOTO lbl162
lbl134:
                                                                                        // 1 sources

                                                                                        var10 = 35837276;
                                                                                        break;
                                                                                    }
                                                                                    case -323128156: {
                                                                                        var45 = var53;
                                                                                        if (var40 < 2) {
                                                                                            var76 = (var53.charAt(var40) ^ 165) - 48;
                                                                                            var77 = (char)((((var76 & 65535) >> 0 | var76 << 16) ^ 50) - 127);
                                                                                            var53.setCharAt(var40, (char)((((var76 & 65535) >> 0 | var76 << 16) ^ 50) - 127));
                                                                                            ++var40;
                                                                                            continue block35;
                                                                                        }
                                                                                        var10 = 520041911;
                                                                                    }
                                                                                }
                                                                                switch (((var10 ^ 1283740739) - 1094948111 - 175741141 - 2116937415 ^ 558733292) + 399410441) {
                                                                                    case -1111129951: {
                                                                                        var10000 = var10000.ypf("Z", var10002.append(var45.toString()).toString(), true).ahy(new KryptonColor(36, 123, 160));
                                                                                        var10002 = new StringBuilder("\u0098\u0131\u014a\u0133\u012f\u0134\u0135c\u0080\u0134\u0131\u011f\u0090\u0135\u0122\u0133\u0133\u011e\u0131");
                                                                                        for (var10001 = 0; var10001 < 19; ++var10001) {
                                                                                            var10002.setCharAt(var10001, (char)((var10002.charAt(var10001) + 34 ^ 112 ^ 63) - 48 - 122));
                                                                                        }
                                                                                        var6 = var10000.mpx(var10002.toString(), null);
                                                                                        var2.ym(var6);
                                                                                        CompletableFuture.runAsync((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$gd$0(kr.DiscordWebhook ), ()V)((DiscordWebhook)var2));
                                                                                        this.hb = 40;
                                                                                        break block29;
                                                                                    }
                                                                                    default: {
                                                                                        var10002 = var10002.append(var45.toString()).append(var9);
                                                                                        var40 = 0;
                                                                                        var53 = new StringBuilder("\u10f4\u10f4");
                                                                                    }
                                                                                }
lbl162:
                                                                                // 2 sources

                                                                                var10 = -1069605289;
                                                                            }
                                                                            break;
                                                                        }
                                                                    }
                                                                }
lbl164:
                                                                // 2 sources

                                                                var10 = 879640408;
                                                            }
                                                            break;
                                                        }
                                                    }
                                                    case 1818437035: {
                                                        var10002 = var10002.append(var41.toString()).append(var7);
                                                        var40 = 0;
                                                        var53 = new StringBuilder("\u0151\u0151");
                                                    }
                                                }
lbl170:
                                                // 2 sources

                                                var10 = -895132519;
                                            }
                                            break;
                                        }
                                    }
                                }
lbl172:
                                // 2 sources

                                var10 = -1535981095;
                            }
                            break;
                        }
lbl174:
                        // 2 sources

                        var10 = -860429870;
                        continue block28;
                    }
                    case 528780134: {
                        if (this.hb > 0) {
                            --this.hb;
                            return;
                        }
                        var10 = 610148178;
                        continue block28;
                    }
                }
                break;
            }
            return;
        }
    }

    private static /* synthetic */ void lambda$gd$0(DiscordWebhook var2) {
        int var2x = -158443647;
        var2x = 1920504116;
        while (true) {
            switch (((var2x ^ 0x1F94D19E) - 1757910158 - 1384548995 ^ 0x48B3B577) - 299215574 + 1082923789) {
                case -852184993: {
                    return;
                }
            }
            try {
                var2.po();
            }
            catch (IOException var3x) {
                return;
            }
            var2x = -1920416274;
        }
    }
}

