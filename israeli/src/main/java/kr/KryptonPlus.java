/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_3944
 *  net.minecraft.class_437
 *  net.minecraft.class_490
 */
package kr;

import kr.AnimationMode;
import kr.BooleanSetting;
import kr.ClickGuiScreen;
import kr.ColorSetting;
import kr.CustomBackground;
import kr.EnumSetting;
import kr.EventHandler;
import kr.KryptonClient;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.PacketReceiveEvent;
import net.minecraft.class_3944;
import net.minecraft.class_437;
import net.minecraft.class_490;

public class KryptonPlus
extends Module {
    public static ColorSetting duf;
    public static NumberSetting en;
    public static BooleanSetting lis;
    public static BooleanSetting uqa;
    public static BooleanSetting qw;
    public static BooleanSetting mct;
    public static NumberSetting oqr;
    public static EnumSetting sja;
    public static EnumSetting bgSetting;
    public static BooleanSetting qse;
    public BooleanSetting xpu;

    public KryptonPlus() {
        super("Krypton+", "Settings for the client", 344, ModuleCategory.CLIENT);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Krypton+");
        String var2 = "Krypton+";
        boolean var7 = false;
        StringBuilder var19 = new StringBuilder("Settings for the client");
        var10001 = false;
        var10002 = new StringBuilder("Prevent Close");
        BooleanSetting var5 = new BooleanSetting("Prevent Close", true);
        boolean var11 = false;
        var19 = new StringBuilder("For servers with freeze plugins that don't let you open the GUI");
        this.xpu = var5.aud("For servers with freeze plugins that don't let you open the GUI");
        CustomBackground.rescan();
        bgSetting = new EnumSetting<CustomBackground.Option>("Background", CustomBackground.NONE, CustomBackground.Option.class);
        CustomBackground.syncSetting();
        this.addSettings(en, qw, this.xpu, oqr, sja, bgSetting, qse, mct, duf);
    }

    @Override
    public void onEnable() {
        int var1 = -2011199206;
        KryptonClient.euq.os = this.mc.field_1755;
        if (KryptonClient.euq.eag != null) {
            this.mc.method_29970((class_437)KryptonClient.euq.eag);
            var1 = 1972213519;
        } else {
            var1 = 1438114658;
        }
        block3: while (true) {
            switch (((var1 ^ 0x7F8BB45A) + 1441537867 ^ 0x70607EC0 ^ 0x2D05ACBE) - 959140246 + 1143066296) {
                default: {
                    if (this.mc.field_1755 instanceof class_490) {
                        KryptonClient.euq.cau = true;
                    }
                    var1 = 1972213519;
                    continue block3;
                }
                case 227413504: 
            }
            break;
        }
        super.onEnable();
    }

    @Override
    public void onDisable() {
        int var1 = -1723674806;
        if (this.mc.field_1755 instanceof ClickGuiScreen) {
            KryptonClient.euq.eag.method_25419();
            this.mc.method_29970(KryptonClient.euq.os);
            KryptonClient.euq.eag.hgo();
            var1 = 873567472;
        } else {
            var1 = -1137035985;
        }
        while (true) {
            switch (var1 - 182909348 - 15715410 + 1099347152 - 1582711513 - 1803090630 + 1289734722) {
                default: {
                    super.onDisable();
                    return;
                }
                case 1962586284: 
            }
            if (this.mc.field_1755 instanceof class_490) {
                KryptonClient.euq.cau = false;
            }
            var1 = 873567472;
        }
    }

    @EventHandler
    public void wy(PacketReceiveEvent var1) {
        if (KryptonClient.euq.cau && var1.emx instanceof class_3944 && this.xpu.ax()) {
            var1.li();
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        var0 = -2097494869;
        var10001 = new StringBuilder("\u2a4c\u2b5c\u2b5c\u2b2c\u2b74\u2ba4\u2944\u2a5c\u2b7c\u2b64\u2b7c\u2bd4");
        for (var10000 = 0; var10000 < 12; ++var10000) {
            var43 = var10001.charAt(var10000) - 34 ^ 226;
            var10004 = (var43 & 65472) >> 6;
            var44 = ((var43 & 65472) >> 6 | var43 << 10) ^ 163;
            var129 = ((((var43 & 65472) >> 6 | var43 << 10) ^ 163) & 57344) >> 13;
            var45 = (char)((((var10004 | var43 << 10) ^ 163) & 57344) >> 13 | (((var43 & 65472) >> 6 | var43 << 10) ^ 163) << 3);
            var10001.setCharAt(var10000, (char)(var129 | var44 << 3));
        }
        var4 = new ColorSetting(var10001.toString(), 8, 18, 60, 255);
        var47 = new StringBuilder("\u075c\u063c\u067c\u0644\u0434\u063c\u062c\u062c\u061c\u0644\u0694\u0434\u062c\u064c\u0654\u064c\u06a4\u0434\u0604\u064c\u06a4\u0434\u0694\u0674\u061c\u0434\u070c\u079c\u077c");
        for (var23 = 0; var23 < 29; ++var23) {
            var90 = var47.charAt(var23);
            var93 = (char)((((((((var90 & 65532) >> 2 | var90 << 14) ^ 217) & 65472) >> 6 | (((var90 & 65532) >> 2 | var90 << 14) ^ 217) << 10) & 63488) >> 11 | (((((var90 & 65532) >> 2 | var90 << 14) ^ 217) & 65472) >> 6 | (((var90 & 65532) >> 2 | var90 << 14) ^ 217) << 10) << 5) ^ 202);
            var47.setCharAt(var23, (char)((((((((var90 & 65532) >> 2 | var90 << 14) ^ 217) & 65472) >> 6 | (((var90 & 65532) >> 2 | var90 << 14) ^ 217) << 10) & 63488) >> 11 | (((((var90 & 65532) >> 2 | var90 << 14) ^ 217) & 65472) >> 6 | (((var90 & 65532) >> 2 | var90 << 14) ^ 217) << 10) << 5) ^ 202));
        }
        KryptonPlus.duf = var4.qy(var47.toString());
        var10001 = new StringBuilder("\u5cac\ua4ac\ub8ac\u90ac\ubcac\udcac\u80a3\u04ac\ub0ac\uc0ac\ua0ac\u84ac");
        for (var10000 = 0; var10000 < 12; ++var10000) {
            var50 = (var10001.charAt(var10000) ^ 244) - 185 + 98;
            var133 = (var50 & 65408) >> 7;
            var51 = (var50 & 65408) >> 7 | var50 << 9;
            var134 = (((var50 & 65408) >> 7 | var50 << 9) & 65528) >> 3;
            var52 = (char)(((var133 | var50 << 9) & 65528) >> 3 | ((var50 & 65408) >> 7 | var50 << 9) << 13);
            var10001.setCharAt(var10000, (char)(var134 | var51 << 13));
        }
        KryptonPlus.en = new NumberSetting(var10001.toString(), 0.0, 255.0, 170.0, 1.0);
        var10001 = new StringBuilder("\ufabf\uffbf`\u00a0\uff9fP \uffff@");
        for (var10000 = 0; var10000 < 9; ++var10000) {
            var55 = var10001.charAt(var10000);
            var135 = (var55 & 65520) >> 4;
            var56 = ((var55 & 65520) >> 4 | var55 << 12) + 32 ^ 62;
            var136 = ((((var55 & 65520) >> 4 | var55 << 12) + 32 ^ 62) & 65535) >> 0;
            var57 = (char)(((((var135 | var55 << 12) + 32 ^ 62) & 65535) >> 0 | (((var55 & 65520) >> 4 | var55 << 12) + 32 ^ 62) << 16) + 77);
            var10001.setCharAt(var10000, (char)((var136 | var56 << 16) + 77));
        }
        var9 = new BooleanSetting(var10001.toString(), false);
        var29 = 0;
        var47 = new StringBuilder("\u0550\u0580\u05b4\u0580\u059c\u02c4\u05dc\u059c\u05a8\u05d8\u0594\u05a4\u05b8\u058c\u05a0\u02c4\u05a8\u05ac\u05ac\u05a8\u05d0\u0594\u02c4\u02a4\u0580\u058c\u05b4\u0478\u02c4\u0460\u05b8\u0594\u05a4\u02c4\u059c\u05d8\u05b8\u058c\u05dc\u0580\u0460\u02c4\u0580\u05ac\u05ac\u02b8");
        block14: while (true) {
            var0 = 1631340475;
            while (true) {
                block23: {
                    block25: {
                        block24: {
                            switch (((var0 + 793620867 ^ 420078692) - 1284575127 ^ 905658101 ^ 1846765991) + 1703551259) {
                                case -862880852: {
                                    var10001 = var47;
                                    if (var29 < 46) {
                                        var126 = var47.charAt(var29) ^ 76 ^ 216;
                                        var127 = (char)((((var126 & 65532) >> 2 | var126 << 14) ^ 127) - 203);
                                        var47.setCharAt(var29, (char)((((var126 & 65532) >> 2 | var126 << 14) ^ 127) - 203));
                                        ++var29;
                                        continue block14;
                                    }
                                    var0 = -775204508;
                                    break;
                                }
                                default: {
                                    var10001 = var47;
                                    if (var29 >= 18) ** GOTO lbl70
                                    var111 = var47.charAt(var29);
                                    var162 = (var111 & 65535) >> 0;
                                    var112 = (var111 & 65535) >> 0 | var111 << 16;
                                    var163 = (((var111 & 65535) >> 0 | var111 << 16) & 65504) >> 5;
                                    var111 = ((var162 | var111 << 16) & 65504) >> 5 | ((var111 & 65535) >> 0 | var111 << 16) << 11;
                                    var162 = ((var163 | var112 << 11) & 65520) >> 4;
                                    var114 = (((var163 | var112 << 11) & 65520) >> 4 | var111 << 12) - 38;
                                    var165 = ((((var163 | var112 << 11) & 65520) >> 4 | var111 << 12) - 38 & 65472) >> 6;
                                    var115 = (char)(((var162 | var111 << 12) - 38 & 65472) >> 6 | (((var163 | var112 << 11) & 65520) >> 4 | var111 << 12) - 38 << 10);
                                    var47.setCharAt(var29, (char)(var165 | var114 << 10));
                                    ++var29;
                                    break block23;
lbl70:
                                    // 1 sources

                                    var0 = -509319224;
                                    break;
                                }
                                case 1349698320: {
                                    var10001 = var47;
                                    if (var29 >= 39) ** GOTO lbl83
                                    var106 = var47.charAt(var29) + 71;
                                    var160 = (var106 & 65472) >> 6;
                                    var107 = (var106 & 65472) >> 6 | var106 << 10;
                                    var161 = (((var106 & 65472) >> 6 | var106 << 10) & 65472) >> 6;
                                    var108 = (char)((((var160 | var106 << 10) & 65472) >> 6 | ((var106 & 65472) >> 6 | var106 << 10) << 10) + 113 ^ 101);
                                    var47.setCharAt(var29, (char)((var161 | var107 << 10) + 113 ^ 101));
                                    ++var29;
                                    break block24;
lbl83:
                                    // 1 sources

                                    var0 = -2039562239;
                                    break;
                                }
                                case 2016957563: {
                                    var10001 = var47;
                                    if (var29 >= 100) ** GOTO lbl93
                                    var100 = var47.charAt(var29);
                                    var103 = (char)(((((((var100 & 65408) >> 7 | var100 << 9) & 65520) >> 4 | ((var100 & 65408) >> 7 | var100 << 9) << 12) & 32768) >> 15 | ((((var100 & 65408) >> 7 | var100 << 9) & 65520) >> 4 | ((var100 & 65408) >> 7 | var100 << 9) << 12) << 1) + 28 ^ 254);
                                    var47.setCharAt(var29, (char)(((((((var100 & 65408) >> 7 | var100 << 9) & 65520) >> 4 | ((var100 & 65408) >> 7 | var100 << 9) << 12) & 32768) >> 15 | ((((var100 & 65408) >> 7 | var100 << 9) & 65520) >> 4 | ((var100 & 65408) >> 7 | var100 << 9) << 12) << 1) + 28 ^ 254));
                                    ++var29;
                                    break block25;
lbl93:
                                    // 1 sources

                                    var0 = -572054100;
                                }
                            }
                            switch ((var0 - 1342073287 ^ 1539992086 ^ 452524807) - 113753224 - 953963404 ^ 1468174329) {
                                case -948842235: {
                                    KryptonPlus.uqa = var9.aud(var10001.toString());
                                    var10001 = new StringBuilder("\ua27a\u827e\uc27e\uc27f\u427f\ua270\u4270\u0271\u2270\ue27e");
                                    for (var10000 = 0; var10000 < 10; ++var10000) {
                                        var83 = var10001.charAt(var10000);
                                        var86 = (char)((((((((var83 & 65534) >> 1 | var83 << 15) & 65532) >> 2 | ((var83 & 65534) >> 1 | var83 << 15) << 14) ^ 75) & 64512) >> 10 | (((((var83 & 65534) >> 1 | var83 << 15) & 65532) >> 2 | ((var83 & 65534) >> 1 | var83 << 15) << 14) ^ 75) << 6) - 211);
                                        var10001.setCharAt(var10000, (char)((((((((var83 & 65534) >> 1 | var83 << 15) & 65532) >> 2 | ((var83 & 65534) >> 1 | var83 << 15) << 14) ^ 75) & 64512) >> 10 | (((((var83 & 65534) >> 1 | var83 << 15) & 65532) >> 2 | ((var83 & 65534) >> 1 | var83 << 15) << 14) ^ 75) << 6) - 211));
                                    }
                                    var9 = new BooleanSetting(var10001.toString(), true);
                                    var29 = 0;
                                    var47 = new StringBuilder("\u6fb5\uffb1\uafb2\u0fb2\uffb1\u6fb3\u5fb3\u4fb6\u0fb3\ucfb2\uffb1\u4fb6\u6fb2\u3fb2\u5fb2\udfb2\u1fb2\u6fb3\u9fb2\uffb2\uafb2\u0fb2\u4fb6\u9fb2\u2fb2\u4fb6\u0fb3\ucfb2\uffb1\u4fb6\u5fb4\u8fb2\ubfb2\u5fb2\udfb2\u4fb6\u1fb4\uffb2\ubfb2");
                                    break;
                                }
                                case -690427519: {
                                    KryptonPlus.lis = var9.aud(var10001.toString());
                                    var10001 = new StringBuilder("\u00ec\u00d9\u00c1\u00d8\u00dc\u00db\u00c3");
                                    for (var10000 = 0; var10000 < 7; ++var10000) {
                                        var10001.setCharAt(var10000, (char)(((var10001.charAt(var10000) ^ 105) + 69 ^ 188) - 2 ^ 38));
                                    }
                                    var9 = new BooleanSetting(var10001.toString(), false);
                                    var29 = 0;
                                    var47 = new StringBuilder("\ucc22\u4c37\ucc30\u4c31\u4c36\ucc32\ucc39\u4c10\u4c26\ucc23\u4c21\u4c2a\ucc28\u4c10\ucc36\ucc37\u4c32\ucc32");
                                    break block23;
                                }
                                case -625699559: {
                                    KryptonPlus.qse = var9.aud(var10001.toString());
                                    break block14;
                                }
                                default: {
                                    KryptonPlus.qw = var9.aud(var10001.toString());
                                    var10001 = new StringBuilder("\ufb04\u6b06\u7b06\u8306\u5b06\u2b06\ue303\uf304\u5b06\u3306\u8306");
                                    for (var10000 = 0; var10000 < 11; ++var10000) {
                                        var65 = var10001.charAt(var10000);
                                        var146 = (var65 & 65504) >> 5;
                                        var66 = ((var65 & 65504) >> 5 | var65 << 11) + 210 ^ 170;
                                        var147 = ((((var65 & 65504) >> 5 | var65 << 11) + 210 ^ 170) & 65472) >> 6;
                                        var67 = (char)(((((var146 | var65 << 11) + 210 ^ 170) & 65472) >> 6 | (((var65 & 65504) >> 5 | var65 << 11) + 210 ^ 170) << 10) - 93);
                                        var10001.setCharAt(var10000, (char)((var147 | var66 << 10) - 93));
                                    }
                                    KryptonPlus.mct = new BooleanSetting(var10001.toString(), true);
                                    var10001 = new StringBuilder("\u7ff6\u8004\u8007\u0004\u7fff\u0004\uffff\u8006\u8006");
                                    for (var10000 = 0; var10000 < 9; ++var10000) {
                                        var70 = var10001.charAt(var10000);
                                        var148 = (var70 & 32768) >> 15;
                                        var71 = ((var70 & 32768) >> 15 | var70 << 1) + 194 + 36 - 128;
                                        var149 = (((var70 & 32768) >> 15 | var70 << 1) + 194 + 36 - 128 & 0) >> 16;
                                        var72 = (char)(((var148 | var70 << 1) + 194 + 36 - 128 & 0) >> 16 | ((var70 & 32768) >> 15 | var70 << 1) + 194 + 36 - 128 << 0);
                                        var10001.setCharAt(var10000, (char)(var149 | var71 << 0));
                                    }
                                    KryptonPlus.oqr = new NumberSetting(var10001.toString(), 1.0, 10.0, 5.0, 1.0);
                                    var10001 = new StringBuilder("\uf60d\uf4bd\uf38d\uf4cd\uf40d\uf45d\uf38d\uf52d\uf4bd\uf46d");
                                    for (var10000 = 0; var10000 < 10; ++var10000) {
                                        var75 = var10001.charAt(var10000) + 208 ^ 114;
                                        var76 = (char)((((var75 & 65520) >> 4 | var75 << 12) ^ 172) + 123);
                                        var10001.setCharAt(var10000, (char)((((var75 & 65520) >> 4 | var75 << 12) ^ 172) + 123));
                                    }
                                    KryptonPlus.sja = new EnumSetting<AnimationMode>(var10001.toString(), AnimationMode.crv, AnimationMode.class);
                                    var10001 = new StringBuilder("\u00ac\u00ae\u0080\u0080");
                                    for (var10000 = 0; var10000 < 4; ++var10000) {
                                        var10001.setCharAt(var10000, (char)((var10001.charAt(var10000) - 249 ^ 26) + 40 + 108 + 16));
                                    }
                                    var9 = new BooleanSetting(var10001.toString(), true);
                                    var29 = 0;
                                    var47 = new StringBuilder("\u8c02\ud001\ub801\uec01\u0803\u8c02\ud801\uec01\u0c02\uc401\uec01\ud001\uf401\u0803\u9801\u0803\u3802\ue801\uec01\uc401\u0803\u0402\u0c02\ud001\u0803\uec01\udc01\uc801\u0c02\u0402\ub801\u0803\uc801\ufc01\uc001\uf001\ud401\uc001\udc01\u0c02\ud001\u0402\ufc01\u0803\uec01\uf001\u0803\uac01\ud401\ubc01\uf402\uc001\ufc01\u0803\ubc01\uc401\uec01\ud001\uf401\u0803\ub801\uc001\u0c02\u0402\ufc01\uc001\uc401\u0803\u0002\ubc01\ub801\u0803\uf401\uec01\ub001\ufc01\uc401\u0803\ub801\ue801\ufc01\udc01\u0803\u0c02\u0803\uc401\udc01\ud401\ud401\ub801\ue801\ufc01\uc001\u0803\ud801\ud401\ud401\ue401\u0803\u9801");
                                    break block25;
                                }
                            }
                        }
                        var0 = -1253166889;
                        continue;
                    }
                    var0 = 1569777194;
                    continue;
                }
                var0 = -876263605;
            }
            break;
        }
    }
}

