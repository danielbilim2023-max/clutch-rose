/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1657
 */
package kr;

import kr.BooleanSetting;
import kr.Module;
import kr.ModuleCategory;
import kr.Setting;
import kr.StringListSetting;
import net.minecraft.class_1657;

public class Friends
extends Module {
    public StringListSetting vbs;
    public BooleanSetting kd;
    public BooleanSetting ew;
    public BooleanSetting xo;

    /*
     * Unable to fully structure code
     */
    public Friends() {
        super("", "", -1, ModuleCategory.CLIENT);
        var1 = 261454181;
        var10002 = new StringBuilder("\u1257\u1d57\u1b17\u1a17\u1c57\u19d7\u1d97");
        for (var10001 = 0; var10001 < 7; ++var10001) {
            var28 = var10002.charAt(var10001) - 160 ^ 185 ^ 142;
            var10005 = (var28 & 65472) >> 6;
            var29 = (var28 & 65472) >> 6 | var28 << 10;
            var75 = (((var28 & 65472) >> 6 | var28 << 10) & 65535) >> 0;
            var30 = (char)(((var10005 | var28 << 10) & 65535) >> 0 | ((var28 & 65472) >> 6 | var28 << 10) << 16);
            var10002.setCharAt(var10001, (char)(var75 | var29 << 16));
        }
        var5 = var10002.toString();
        var32 = new StringBuilder("\udff1\u900c\u600d\uc00c\u1ff5\u200c\f\ud00c\uaff3\u500c\ua00c\u1ff5\u200c\ueff1\u400d\ua00c\uc00c\u1ff5\u600d\udff3\u1ff5\uc00c\f\u1ff5\u600c\f\uaff3\u1ff5\ucff1\ueff1\u300c\u8ff0\udff3\u1ff5\ud00c\f\u1ff5\ucff1\ua00c\uf00c\udff3\ueff1\u600d\u300c\u1ff5\uc00c\udff3\uaff3\ub00c\ub00c\u1ff5\u600d\ub00c\u1ff5\u600c\f\uaff3\u1ff5\u900c\ueff1\ubff3\ua00c\u1ff5\ueff1\u1ff5\u100c\u500c\ueff1\u600c\ua00c\uf00c\u1ff5\ub00c\uf00c\u600d\ua00c\u300c\ud00c\ua00c\ud00c\ueff5");
        for (var16 = 0; var16 < 81; ++var16) {
            var57 = var32.charAt(var16);
            var58 = (char)(((((var57 & 61440) >> 12 | var57 << 4) ^ 198) + 141 ^ 24) - 28);
            var32.setCharAt(var16, (char)(((((var57 & 61440) >> 12 | var57 << 4) ^ 198) + 141 ^ 24) - 28));
        }
        this.name = var5;
        this.description = var32.toString();
        var10002 = new StringBuilder("\u8680\u4683\ud682\u9682\u0683\ua682\u3683");
        for (var10001 = 0; var10001 < 7; ++var10001) {
            var35 = var10002.charAt(var10001);
            var77 = (var35 & 65472) >> 6;
            var36 = ((var35 & 65472) >> 6 | var35 << 10) - 159 ^ 59;
            var78 = ((((var35 & 65472) >> 6 | var35 << 10) - 159 ^ 59) & 65472) >> 6;
            var37 = (char)(((((var77 | var35 << 10) - 159 ^ 59) & 65472) >> 6 | (((var35 & 65472) >> 6 | var35 << 10) - 159 ^ 59) << 10) ^ 67);
            var10002.setCharAt(var10001, (char)((var78 | var36 << 10) ^ 67));
        }
        this.vbs = new StringListSetting(var10002.toString(), new String[0]).hjo();
        var10000 = this;
        var10002 = new StringBuilder("\u1f90\u3610\u3910\u3390\u0f10\u1f90\u3910\u3910\u2f90\u3090\u3490");
        for (var10001 = 0; var10001 < 11; ++var10001) {
            var40 = (var10002.charAt(var10001) ^ 33) + 207;
            var43 = (char)((((((var40 & 32768) >> 15 | var40 << 1) & 61440) >> 12 | ((var40 & 32768) >> 15 | var40 << 1) << 4) & 61440) >> 12 | ((((var40 & 32768) >> 15 | var40 << 1) & 61440) >> 12 | ((var40 & 32768) >> 15 | var40 << 1) << 4) << 4);
            var10002.setCharAt(var10001, (char)((((((var40 & 32768) >> 15 | var40 << 1) & 61440) >> 12 | ((var40 & 32768) >> 15 | var40 << 1) << 4) & 61440) >> 12 | ((((var40 & 32768) >> 15 | var40 << 1) & 61440) >> 12 | ((var40 & 32768) >> 15 | var40 << 1) << 4) << 4));
        }
        var10 = new BooleanSetting(var10002.toString(), true);
        var22 = 0;
        var32 = new StringBuilder("\u0458\u02c0\u0350\u02e0\u02c8\u0580\u02d8\u0538\u0398\u0350\u02d8\u0538\u02f0\u02c0\u02d0\u0538\u0378\u0370\u02d8\u0538\u0388\u02e8\u0370\u0350\u02c8\u0358\u02e0");
        block10: while (true) {
            var1 = 846311655;
            while (true) {
                block15: {
                    switch ((var1 - 1660044052 + 1975721473 ^ 914042532) - 664668996 - 826263707 + 574746843) {
                        default: {
                            var10002 = var32;
                            if (var22 < 27) {
                                var72 = var32.charAt(var22);
                                var73 = (char)((((var72 & 65528) >> 3 | var72 << 13) - 223 + 137 ^ 115) - 2);
                                var32.setCharAt(var22, (char)((((var72 & 65528) >> 3 | var72 << 13) - 223 + 137 ^ 115) - 2));
                                ++var22;
                                continue block10;
                            }
                            var1 = -1145919382;
                            break;
                        }
                        case 1866145536: {
                            var10002 = var32;
                            if (var22 >= 31) ** GOTO lbl63
                            var66 = (var32.charAt(var22) ^ 190) - 143 + 112;
                            var67 = (char)(((var66 & 49152) >> 14 | var66 << 2) - 18);
                            var32.setCharAt(var22, (char)(((var66 & 49152) >> 14 | var66 << 2) - 18));
                            ++var22;
                            break block15;
lbl63:
                            // 1 sources

                            var1 = 207383699;
                        }
                    }
                    switch (var1 - 1853519388 - 1181709552 + 1273976681 + 1184332089 ^ 391312598 ^ 1522447904) {
                        case -1542123297: {
                            var10000.ew = var10.aud(var10002.toString());
                            var10002 = new StringBuilder("U\u00e2\u00f7\u00f7\u00ee4L\u00eb\u00e8R\u00ed\u00dc");
                            for (var10001 = 0; var10001 < 12; ++var10001) {
                                var10002.setCharAt(var10001, (char)((var10002.charAt(var10001) - 25 ^ 168) + 87 - 55 ^ 243));
                            }
                            this.xo = new BooleanSetting(var10002.toString(), true);
                            this.addSettings(new Setting[]{this.vbs, this.kd, this.ew, this.xo});
                            this.setKeybind(-1);
                            return;
                        }
                    }
                    var10000.kd = var10.aud(var10002.toString());
                    var10000 = this;
                    var10002 = new StringBuilder("\u0779\u07b9\u0a39\u0979\uff78\u0239\u0ab9\u0979\u0df9\u0df9\u0e79\u0ab9\uff78\u06b9\u07f9\u0a39");
                    for (var10001 = 0; var10001 < 16; ++var10001) {
                        var49 = var10002.charAt(var10001) + 71;
                        var83 = (var49 & 65408) >> 7;
                        var50 = ((var49 & 65408) >> 7 | var49 << 9) ^ 11;
                        var84 = ((((var49 & 65408) >> 7 | var49 << 9) ^ 11) & 32768) >> 15;
                        var51 = (char)(((((var83 | var49 << 9) ^ 11) & 32768) >> 15 | (((var49 & 65408) >> 7 | var49 << 9) ^ 11) << 1) + 56);
                        var10002.setCharAt(var10001, (char)((var84 | var50 << 1) + 56));
                    }
                    var10 = new BooleanSetting(var10002.toString(), true);
                    var22 = 0;
                    var32 = new StringBuilder("\u808a\uc083\u40fe\uc085\u0082\u8080\uc082\u40fe\u8095\uc085\uc083\uc080\u8095\uc085\u40fe\u40fe\uc083\u40fe\u80fe\u8095\u0083\u4081\u00fe\u8095\u0083\u00fe\uc083\uc082\u0081\u8082\u40fe");
                }
                var1 = -2133110349;
            }
            break;
        }
    }

    @Override
    public void onEnable() {
        super.onEnable();
        this.setEnabled(false);
    }

    @Override
    public void onDisable() {
        super.onDisable();
    }

    public boolean vo(class_1657 var1) {
        String var2 = var1.method_5477().getString();
        return this.vbs.jk().stream().anyMatch(var1x -> ((String)var1x).equalsIgnoreCase(var2));
    }
}

