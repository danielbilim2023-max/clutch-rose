/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1268
 *  net.minecraft.class_1297
 *  net.minecraft.class_1309
 *  net.minecraft.class_1657
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_2338
 *  net.minecraft.class_238
 *  net.minecraft.class_239$class_240
 *  net.minecraft.class_243
 *  net.minecraft.class_3532
 *  net.minecraft.class_3959
 *  net.minecraft.class_3959$class_242
 *  net.minecraft.class_3959$class_3960
 *  net.minecraft.class_3965
 */
package kr;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import kr.BooleanSetting;
import kr.ColorSetting;
import kr.ColorUtil;
import kr.EspStyle;
import kr.EventHandler;
import kr.KryptonColor;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.Setting;
import kr.WorldRenderEvent;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;

public class PearlTrajectory
extends Module {
    public static double fm = 0.03;
    public static double gy = 0.99;
    public static double uu = 1.5;
    public static int eq = 300;
    public ColorSetting qo;
    public ColorSetting ylq;
    public BooleanSetting gxt;
    public BooleanSetting ha;
    public BooleanSetting ovf;
    public BooleanSetting tgx;
    public NumberSetting ydr;
    public BooleanSetting zjf;
    public BooleanSetting zui;
    public BooleanSetting owc;

    /*
     * Unable to fully structure code
     */
    public PearlTrajectory() {
        super("", "", -1, ModuleCategory.RENDER);
        var1 = -310941262;
        var10002 = new StringBuilder("\u00a0v~dh\u0000\u0098d~tv\u0082XjdN");
        for (var10001 = 0; var10001 < 16; ++var10001) {
            var52 = var10002.charAt(var10001) + 59 ^ 112 ^ 181;
            var53 = (char)(((var52 & 65534) >> 1 | var52 << 15) ^ 95);
            var10002.setCharAt(var10001, (char)(((var52 & 65534) >> 1 | var52 << 15) ^ 95));
        }
        var5 = var10002.toString();
        var55 = new StringBuilder("\u7f15\u8f16\u2716\u1f16\u4716\u1716\u9f16\u9716\uff14\u7f16\u8f16\u7716\u4f16\u2716\u1716\u9f16\u4716\u5f16\u2716\uff14\u9f16\u8f16\u0716\u4f16\u2716\u1716\u9f16\u7716\u8f16\uc716\uff14\ub716\u4716\u9f16\u3f16\uff14\u5f16\u0716\u6f16\u1f16\u4716\u6f16\u3716\uff14\u4716\u6f16\u1f16\u4716\u1716\u0716\u9f16\u7716\u8f16");
        for (var28 = 0; var28 < 53; ++var28) {
            var112 = (var55.charAt(var28) ^ 64) + 173;
            var115 = (char)((((((var112 & 65408) >> 7 | var112 << 9) & 64512) >> 10 | ((var112 & 65408) >> 7 | var112 << 9) << 6) & 64512) >> 10 | ((((var112 & 65408) >> 7 | var112 << 9) & 64512) >> 10 | ((var112 & 65408) >> 7 | var112 << 9) << 6) << 6);
            var55.setCharAt(var28, (char)((((((var112 & 65408) >> 7 | var112 << 9) & 64512) >> 10 | ((var112 & 65408) >> 7 | var112 << 9) << 6) & 64512) >> 10 | ((((var112 & 65408) >> 7 | var112 << 9) & 64512) >> 10 | ((var112 & 65408) >> 7 | var112 << 9) << 6) << 6));
        }
        this.name = var5;
        this.description = var55.toString();
        var10002 = new StringBuilder("\u01f1\u022f\u0235\u0227\u0099\u00e3\u023b\u0231\u023b\u023d");
        for (var10001 = 0; var10001 < 10; ++var10001) {
            var58 = (var10002.charAt(var10001) - 112 ^ 130) - 150 + 43;
            var59 = (char)((var58 & 65534) >> 1 | var58 << 15);
            var10002.setCharAt(var10001, (char)((var58 & 65534) >> 1 | var58 << 15));
        }
        this.qo = new ColorSetting(var10002.toString(), 130, 100, 255, 220);
        var10002 = new StringBuilder("\uffbc\u3fb6\u7fb5\uffb6\u3fb4\u7fb5\ubfb7\uff89\ubfbe\ubfb5\uffb4\ubfb5\u7fb2");
        for (var10001 = 0; var10001 < 13; ++var10001) {
            var62 = var10002.charAt(var10001) ^ 94;
            var65 = (char)(((((((var62 & 49152) >> 14 | var62 << 2) & 65472) >> 6 | ((var62 & 49152) >> 14 | var62 << 2) << 10) & 64512) >> 10 | ((((var62 & 49152) >> 14 | var62 << 2) & 65472) >> 6 | ((var62 & 49152) >> 14 | var62 << 2) << 10) << 6) + 193);
            var10002.setCharAt(var10001, (char)(((((((var62 & 49152) >> 14 | var62 << 2) & 65472) >> 6 | ((var62 & 49152) >> 14 | var62 << 2) << 10) & 64512) >> 10 | ((((var62 & 49152) >> 14 | var62 << 2) & 65472) >> 6 | ((var62 & 49152) >> 14 | var62 << 2) << 10) << 6) + 193));
        }
        this.ylq = new ColorSetting(var10002.toString(), 130, 100, 255, 60);
        var10000 = this;
        var10002 = new StringBuilder("\ucc12\u1011\u1011\u1411\u2611\u3211\u8a12\ud012\u2811\u2211\u2811\u2e11");
        for (var10001 = 0; var10001 < 12; ++var10001) {
            var68 = var10002.charAt(var10001) ^ 19;
            var71 = (char)((((((var68 & 64512) >> 10 | var68 << 6) & 32768) >> 15 | ((var68 & 64512) >> 10 | var68 << 6) << 1) - 165 & 0) >> 16 | ((((var68 & 64512) >> 10 | var68 << 6) & 32768) >> 15 | ((var68 & 64512) >> 10 | var68 << 6) << 1) - 165 << 0);
            var10002.setCharAt(var10001, (char)((((((var68 & 64512) >> 10 | var68 << 6) & 32768) >> 15 | ((var68 & 64512) >> 10 | var68 << 6) << 1) - 165 & 0) >> 16 | ((((var68 & 64512) >> 10 | var68 << 6) & 32768) >> 15 | ((var68 & 64512) >> 10 | var68 << 6) << 1) - 165 << 0));
        }
        var12 = new BooleanSetting(var10002.toString(), false);
        var36 = 0;
        var55 = new StringBuilder("sUC\u0006RNC\u0006EJOCHR\u0006GEECHR\u0006EIJIT\u0006OHURCGB");
        block21: while (true) {
            var1 = 454061380;
            while (true) {
                block31: {
                    block33: {
                        block32: {
                            block34: {
                                block35: {
                                    block36: {
                                        switch (((var1 ^ 1522321853) + 86560016 + 481423253 ^ 557218851 ^ 633836249) - 1844316942) {
                                            case -1480228557: {
                                                var10002 = var55;
                                                if (var36 >= 37) ** GOTO lbl54
                                                var161 = var55.charAt(var36);
                                                var164 = (char)(((((((var161 & 65520) >> 4 | var161 << 12) ^ 224 ^ 107) & 65535) >> 0 | (((var161 & 65520) >> 4 | var161 << 12) ^ 224 ^ 107) << 16) & 65535) >> 0 | (((((var161 & 65520) >> 4 | var161 << 12) ^ 224 ^ 107) & 65535) >> 0 | (((var161 & 65520) >> 4 | var161 << 12) ^ 224 ^ 107) << 16) << 16);
                                                var55.setCharAt(var36, (char)(((((((var161 & 65520) >> 4 | var161 << 12) ^ 224 ^ 107) & 65535) >> 0 | (((var161 & 65520) >> 4 | var161 << 12) ^ 224 ^ 107) << 16) & 65535) >> 0 | (((((var161 & 65520) >> 4 | var161 << 12) ^ 224 ^ 107) & 65535) >> 0 | (((var161 & 65520) >> 4 | var161 << 12) ^ 224 ^ 107) << 16) << 16));
                                                ++var36;
                                                break block31;
lbl54:
                                                // 1 sources

                                                var1 = -1756083571;
                                                break;
                                            }
                                            case -382005120: {
                                                var10002 = var55;
                                                if (var36 >= 54) ** GOTO lbl64
                                                var147 = (var55.charAt(var36) ^ 110 ^ 83) + 0;
                                                var148 = (char)(((var147 & 57344) >> 13 | var147 << 3) - 71);
                                                var55.setCharAt(var36, (char)(((var147 & 57344) >> 13 | var147 << 3) - 71));
                                                ++var36;
                                                break block32;
lbl64:
                                                // 1 sources

                                                var1 = 1507875547;
                                                break;
                                            }
                                            case -108493738: {
                                                var10002 = var55;
                                                if (var36 < 35) {
                                                    var142 = var55.charAt(var36) ^ 14 ^ 75;
                                                    var206 = (var142 & 65520) >> 4;
                                                    var143 = (var142 & 65520) >> 4 | var142 << 12;
                                                    var207 = (((var142 & 65520) >> 4 | var142 << 12) & 61440) >> 12;
                                                    var144 = (char)((((var206 | var142 << 12) & 61440) >> 12 | ((var142 & 65520) >> 4 | var142 << 12) << 4) ^ 99);
                                                    var55.setCharAt(var36, (char)((var207 | var143 << 4) ^ 99));
                                                    ++var36;
                                                    continue block21;
                                                }
                                                var1 = 411008943;
                                                break;
                                            }
                                            default: {
                                                var10002 = var55;
                                                if (var36 >= 42) ** GOTO lbl87
                                                var138 = var55.charAt(var36);
                                                var139 = (char)((((var138 & 64512) >> 10 | var138 << 6) ^ 86) + 95 - 22 - 181);
                                                var55.setCharAt(var36, (char)((((var138 & 64512) >> 10 | var138 << 6) ^ 86) + 95 - 22 - 181));
                                                ++var36;
                                                break block33;
lbl87:
                                                // 1 sources

                                                var1 = -1722729998;
                                                break;
                                            }
                                            case 901953589: {
                                                var10002 = var55;
                                                if (var36 >= 38) ** GOTO lbl95
                                                var55.setCharAt(var36, (char)(var55.charAt(var36) + 222 - 20 ^ 49 ^ 34 ^ 133));
                                                ++var36;
                                                break block34;
lbl95:
                                                // 1 sources

                                                var1 = 1566436758;
                                                break;
                                            }
                                            case 1211045718: {
                                                var10002 = var55;
                                                if (var36 >= 46) ** GOTO lbl112
                                                var129 = var55.charAt(var36);
                                                var201 = (var129 & 65504) >> 5;
                                                var130 = (var129 & 65504) >> 5 | var129 << 11;
                                                var202 = (((var129 & 65504) >> 5 | var129 << 11) & 57344) >> 13;
                                                var129 = ((var201 | var129 << 11) & 57344) >> 13 | ((var129 & 65504) >> 5 | var129 << 11) << 3;
                                                var201 = ((var202 | var130 << 3) & 65528) >> 3;
                                                var132 = ((var202 | var130 << 3) & 65528) >> 3 | var129 << 13;
                                                var204 = ((((var202 | var130 << 3) & 65528) >> 3 | var129 << 13) & 65408) >> 7;
                                                var133 = (char)((((var201 | var129 << 13) & 65408) >> 7 | (((var202 | var130 << 3) & 65528) >> 3 | var129 << 13) << 9) ^ 83);
                                                var55.setCharAt(var36, (char)((var204 | var132 << 9) ^ 83));
                                                ++var36;
                                                break block35;
lbl112:
                                                // 1 sources

                                                var1 = -1137302962;
                                                break;
                                            }
                                            case 1402152791: {
                                                var10002 = var55;
                                                if (var36 >= 32) ** GOTO lbl122
                                                var125 = var55.charAt(var36) + 143 + 110;
                                                var126 = (char)((((var125 & 65532) >> 2 | var125 << 14) ^ 213) + 156);
                                                var55.setCharAt(var36, (char)((((var125 & 65532) >> 2 | var125 << 14) ^ 213) + 156));
                                                ++var36;
                                                break block36;
lbl122:
                                                // 1 sources

                                                var1 = -1893431179;
                                            }
                                        }
                                        switch (((var1 ^ 72912744) + 1812428825 - 504636409 ^ 1179240588) + 1721561187 ^ 59659036) {
                                            case -1855901742: {
                                                var10000.gxt = var12.aud(var10002.toString());
                                                var10000 = this;
                                                var10002 = new StringBuilder("\u007f\u00d3\u0107\u00df\u00f3\u0107\u00eb\uffcfW\u010b\u012f");
                                                for (var10001 = 0; var10001 < 11; ++var10001) {
                                                    var106 = var10002.charAt(var10001) + 74 + 103;
                                                    var109 = (char)((((((var106 & 65532) >> 2 | var106 << 14) & 0) >> 16 | ((var106 & 65532) >> 2 | var106 << 14) << 0) & 0) >> 16 | ((((var106 & 65532) >> 2 | var106 << 14) & 0) >> 16 | ((var106 & 65532) >> 2 | var106 << 14) << 0) << 0);
                                                    var10002.setCharAt(var10001, (char)((((((var106 & 65532) >> 2 | var106 << 14) & 0) >> 16 | ((var106 & 65532) >> 2 | var106 << 14) << 0) & 0) >> 16 | ((((var106 & 65532) >> 2 | var106 << 14) & 0) >> 16 | ((var106 & 65532) >> 2 | var106 << 14) << 0) << 0));
                                                }
                                                var12 = new BooleanSetting(var10002.toString(), true);
                                                var36 = 0;
                                                var55 = new StringBuilder("\ub001\ua003\u4003\ub003\uf003\ua003\u4003\ub003\u7002\u3007\u7002\ub003\u6003\u3007\u1003\uf003\uc003\u0003\u8003\u3007\u4002\ub003\u6003\u1002\u6003\u3007\u7002\ub003\u6003\u3007\u3002\u1002\uc003\u9003\u6003\u0003\u7002\ua003\uf003\u6003\u3007\uf003\u2003\ud003\u7003\u0002");
                                                break block35;
                                            }
                                            case -1522079439: {
                                                var10000.ha = var12.aud(var10002.toString());
                                                var10000 = this;
                                                var10002 = new StringBuilder("\u05ff\u43ff\u3dff\ua5ff\ua5ff\u4fff\u61ff\u51ff\u43ff");
                                                for (var10001 = 0; var10001 < 9; ++var10001) {
                                                    var102 = var10002.charAt(var10001);
                                                    var103 = (char)((((var102 & 65024) >> 9 | var102 << 7) + 1 - 27 ^ 24) + 211);
                                                    var10002.setCharAt(var10001, (char)((((var102 & 65024) >> 9 | var102 << 7) + 1 - 27 ^ 24) + 211));
                                                }
                                                var12 = new BooleanSetting(var10002.toString(), true);
                                                var36 = 0;
                                                var55 = new StringBuilder("\uffdb\b\uffec+\u001a/\u001b\u001b4-5\u001a\uffec-\u0018\uffec\u00184)\uffec)$-+\u0018\uffec51\u001c-+\u0018\uffec\u001c/5.\u0018");
                                                break block34;
                                            }
                                            default: {
                                                var10000.zui = var12.aud(var10002.toString());
                                                var10000 = this;
                                                var10002 = new StringBuilder("\ufbd5\ufc71\ufca1\ufcad\ufc49\ufb81\ufbc1\ufc51\ufc7d\ufc5d\ufcad\ufc49\ufc45");
                                                for (var10001 = 0; var10001 < 13; ++var10001) {
                                                    var98 = var10002.charAt(var10001) + 198;
                                                    var99 = (char)((((var98 & 65532) >> 2 | var98 << 14) ^ 48 ^ 165) + 156);
                                                    var10002.setCharAt(var10001, (char)((((var98 & 65532) >> 2 | var98 << 14) ^ 48 ^ 165) + 156));
                                                }
                                                var12 = new BooleanSetting(var10002.toString(), false);
                                                var36 = 0;
                                                var55 = new StringBuilder("\u402e\ue028\uc02b\uc02a\ue031\u602a\u202a(\u202b\u8028\u4028\u602a\uc02b\u202a+\u8028\u402a\ue031\ua028\uc02b\u202a\ue031\uc02b\u602a\ue028\u8028\u202a\ue031\ue02b\u602b(%\u8028\u202a\u402a\ue031\ue028\uc02b\u602b\u6028+\ua02b\uc028\ue031\u602a\ue028\u202a\uc02b\uc02a(\u2028\u602b\u8028\u402a");
                                                break block32;
                                            }
                                            case 241734128: {
                                                var10000.tgx = var12.aud(var10002.toString());
                                                var10002 = new StringBuilder("\u0497\u052b\u051b\u054b\u041f\u04bf\u052b\u053b\u0523\u053f\u056f");
                                                for (var10001 = 0; var10001 < 11; ++var10001) {
                                                    var91 = (var10002.charAt(var10001) ^ 13) - 106;
                                                    var188 = (var91 & 0) >> 16;
                                                    var92 = (var91 & 0) >> 16 | var91 << 0;
                                                    var189 = (((var91 & 0) >> 16 | var91 << 0) & 65532) >> 2;
                                                    var93 = (char)((((var188 | var91 << 0) & 65532) >> 2 | ((var91 & 0) >> 16 | var91 << 0) << 14) - 202);
                                                    var10002.setCharAt(var10001, (char)((var189 | var92 << 14) - 202));
                                                }
                                                this.ydr = new NumberSetting(var10002.toString(), 1.0, 20.0, 6.0, 1.0);
                                                var10000 = this;
                                                var10002 = new StringBuilder("yL_ZW[PJ");
                                                for (var10001 = 0; var10001 < 8; ++var10001) {
                                                    var10002.setCharAt(var10001, (char)(var10002.charAt(var10001) ^ 168 ^ 213 ^ 228 ^ 193 ^ 102));
                                                }
                                                var12 = new BooleanSetting(var10002.toString(), true);
                                                var36 = 0;
                                                var55 = new StringBuilder("\u9003\u6c02\u1802\u1c02\u6803\ud802\u0802\u1c02\u6803\ud802\u2002\u6c02\u0002\u1c02\u6402\ud802\u3402\u2002\ucc02\u6803\u3402\u2802\u6c02\u6402\u0c02\ud802\ucc02\u6803\u6c02\u3802\u3402\u3002\u1402\u6803\ud802\u0802\u1c02\u6803\u2802\u6c02\ud802\u0802");
                                                break block33;
                                            }
                                            case 283107717: {
                                                var10000.zjf = var12.aud(var10002.toString());
                                                var10000 = this;
                                                var10002 = new StringBuilder("\u7d11\u2112\u3912\u0d12\u3912\u4d12\ue910\u7911\ufd11\u3912\ufd11\uf511\u3912\u0d12\u2512\u2112");
                                                for (var10001 = 0; var10001 < 16; ++var10001) {
                                                    var87 = var10002.charAt(var10001) - 69 + 23 - 229;
                                                    var88 = (char)(((var87 & 64512) >> 10 | var87 << 6) + 167);
                                                    var10002.setCharAt(var10001, (char)(((var87 & 64512) >> 10 | var87 << 6) + 167));
                                                }
                                                var12 = new BooleanSetting(var10002.toString(), true);
                                                var36 = 0;
                                                var55 = new StringBuilder("\ufcfa\ufb76\ufb3a\ufb76\ufb4e\ufb3a\ufc4a\ufb46\ufb22\ufb7a\ufc4a\ufb6a\ufb66\ufb7e\ufb6a\ufb1a\ufb66\ufb7e\ufb6a\ufb3a\ufc4a\ufb76\ufb22\ufb3a\ufb66\ufb3a\ufb26\ufc4a\ufb6a\ufb66\ufb3a\ufb0e");
                                                break;
                                            }
                                            case 1153449193: {
                                                var10000.ovf = var12.aud(var10002.toString());
                                                var10000 = this;
                                                var10002 = new StringBuilder("\u0923\u0d83\u0d03\u0e83");
                                                for (var10001 = 0; var10001 < 4; ++var10001) {
                                                    var82 = var10002.charAt(var10001) - 212 - 87 + 72;
                                                    var185 = (var82 & 32768) >> 15;
                                                    var83 = (var82 & 32768) >> 15 | var82 << 1;
                                                    var186 = (((var82 & 32768) >> 15 | var82 << 1) & 65472) >> 6;
                                                    var84 = (char)(((var185 | var82 << 1) & 65472) >> 6 | ((var82 & 32768) >> 15 | var82 << 1) << 10);
                                                    var10002.setCharAt(var10001, (char)(var186 | var83 << 10));
                                                }
                                                var12 = new BooleanSetting(var10002.toString(), true);
                                                var36 = 0;
                                                var55 = new StringBuilder("\u0dd0\u0ee0\u0f90\u0ff0\u0e20\u0e80\u0ea0\u0e70\u0ab0\u0e90\u0ee0\u0ea0\u0e60\u0ab0\u0ea0\u0ff0\u0ab0\u0ff0\u0e30\u0ee0\u0ab0\u0e70\u0ea0\u0e50\u0ef0\u0e20\u0e50\u0ec0\u0ab0\u0fb0\u0e40\u0f80\u0e20\u0ff0\u0e20\u0e40\u0e50");
                                                break block31;
                                            }
                                            case 1460437726: {
                                                var10000.owc = var12.aud(var10002.toString());
                                                this.addSettings(new Setting[]{this.qo, this.ylq, this.gxt, this.ha, this.ovf, this.tgx, this.ydr, this.zjf, this.zui, this.owc});
                                                return;
                                            }
                                        }
                                    }
                                    var1 = -114633145;
                                    continue;
                                }
                                var1 = -877738428;
                                continue;
                            }
                            var1 = -539314007;
                            continue;
                        }
                        var1 = 1799549298;
                        continue;
                    }
                    var1 = 19161894;
                    continue;
                }
                var1 = -1243910229;
            }
            break;
        }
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
    public void jw(WorldRenderEvent var1) {
        int var4 = -1735142789;
        var4 = this.mc.field_1724 != null && this.mc.field_1687 != null ? 1490397891 : -1695633234;
        block4: while (true) {
            switch ((var4 - 1676621744 - 1662145398 ^ 0x106B13BD) - 1604019862 + 80058129 - 1455817248) {
                case -1353686238: {
                    return;
                }
                default: {
                    this.fn((class_1657)this.mc.field_1724, var1);
                    if (this.owc.ax()) {
                        for (class_1657 var3 : this.mc.field_1687.method_18456()) {
                            if (var3 == this.mc.field_1724) continue;
                            this.fn(var3, var1);
                        }
                    }
                    var4 = 931705504;
                    continue block4;
                }
                case 300573840: 
            }
            break;
        }
    }

    public void fn(class_1657 var1, WorldRenderEvent var2) {
        class_1799 var3 = var1.method_5998(class_1268.field_5808);
        class_1799 var4 = var1.method_5998(class_1268.field_5810);
        if (this.dt(var3) || this.dt(var4)) {
            this.ttp(var1, var2);
        }
    }

    public boolean dt(class_1799 var1) {
        int var2 = -1884465593;
        if (var1.method_7960()) {
            return false;
        }
        var2 = -876887443;
        while (true) {
            switch (var2 - 799359393 - 1134691869 + 1424580763 - 1440451452 + 602333087 - 917567604) {
                case -2113149611: {
                    return false;
                }
                case 294227200: {
                    return true;
                }
            }
            if (var1.method_7909() != class_1802.field_8634 && var1.method_7909() != class_1802.field_8543 && var1.method_7909() != class_1802.field_8803) {
                var2 = 152006857;
                continue;
            }
            var2 = -1735583628;
        }
    }

    public void ttp(class_1657 var1, WorldRenderEvent var2) {
        KryptonColor var56;
        KryptonColor var10000;
        int var25;
        int var51 = 1700321876;
        float var3 = var2.vl;
        float var4 = var1.method_36455();
        float var5 = var1.method_36454();
        float var6 = (float)Math.toRadians(var4);
        float var7 = (float)Math.toRadians(var5);
        double var8 = -Math.sin(var7) * Math.cos(var6) * 1.5;
        double var10 = -Math.sin(var6) * 1.5;
        double var12 = Math.cos(var7) * Math.cos(var6) * 1.5;
        double var14 = var1.method_23320() - var1.method_23318();
        double var16 = class_3532.method_16436((double)var3, (double)var1.field_6038, (double)var1.method_23317());
        double var18 = class_3532.method_16436((double)var3, (double)var1.field_5971, (double)var1.method_23318()) + var14 - 0.1;
        double var20 = class_3532.method_16436((double)var3, (double)var1.field_5989, (double)var1.method_23321());
        ArrayList<class_243> var22 = new ArrayList<class_243>();
        var22.add(new class_243(var16, var18, var20));
        class_243 var23 = null;
        class_2338 var24 = null;
        for (var25 = 0; var25 < 300; ++var25) {
            double var52 = var10 - 0.03;
            var10 = var52 * 0.99;
            double var26 = var16 + (var8 *= 0.99);
            double var28 = var18 + var10;
            double var30 = var20 + (var12 *= 0.99);
            if (var28 < (double)(this.mc.field_1687.method_31607() - 64)) break;
            class_3965 var32 = this.mc.field_1687.method_17742(new class_3959(new class_243(var16, var18, var20), new class_243(var26, var28, var30), class_3959.class_3960.field_17558, class_3959.class_242.field_1348, (class_1297)var1));
            if (var32.method_17783() == class_239.class_240.field_1332) {
                var22.add(var32.method_17784());
                var23 = var32.method_17784();
                var24 = var32.method_17777();
                break;
            }
            var16 = var26;
            var18 = var28;
            var20 = var30;
            var22.add(new class_243(var16, var18, var20));
        }
        var51 = 1923780917;
        block25: while (true) {
            switch ((var51 + 585599552 + 225092862 ^ 0x5B817E22) + 1960700357 - 1536962761 + 96911523) {
                case -945375873: {
                    var10000 = this.qo.hh();
                    break block25;
                }
                case -542649563: {
                    if (this.gxt.ax()) {
                        var10000 = ColorUtil.ruo(this.qo.t(), 1);
                        break block25;
                    }
                    var51 = -1026746748;
                    continue block25;
                }
                default: {
                    var25 = 0;
                    if (this.zui.ax() && var22.size() >= 2) {
                        double var53 = Double.MAX_VALUE;
                        double var55 = Double.MAX_VALUE;
                        double var57 = Double.MAX_VALUE;
                        double var61 = -1.7976931348623157E308;
                        double var34 = -1.7976931348623157E308;
                        double var36 = -1.7976931348623157E308;
                        Iterator var38 = var22.iterator();
                        block26: while (true) {
                            var51 = -2051687509;
                            block27: while (true) {
                                switch ((var51 ^ 0x229327D3) - 902024781 - 12953192 + 636089854 - 1015638149 ^ 0x211FDDDB) {
                                    case -1875776993: {
                                        List var62 = this.mc.field_1687.method_8333((class_1297)var1, new class_238(var53 - 1.0, var55 - 1.0, var57 - 1.0, var61 + 1.0, var34 + 1.0, var36 + 1.0), var0 -> var0 instanceof class_1309);
                                        if (var62.isEmpty()) break block26;
                                        for (int var63 = 0; var63 < var22.size() - 1; ++var63) {
                                            class_243 var40 = (class_243)var22.get(var63);
                                            class_243 var41 = (class_243)var22.get(var63 + 1);
                                            double var42 = Double.MAX_VALUE;
                                            class_243 var44 = null;
                                            Iterator var45 = var62.iterator();
                                            block29: while (true) {
                                                var51 = -512756392;
                                                block30: while (true) {
                                                    switch (((var51 ^ 0x77F60446 ^ 0x7EA7380B) - 1934813529 - 309648424 ^ 0x71BF015C) - 2106535675) {
                                                        default: {
                                                            if (var45.hasNext()) {
                                                                double var49;
                                                                class_1297 var46 = (class_1297)var45.next();
                                                                class_238 var47 = var46.method_5829().method_1014(0.3);
                                                                Optional var48 = var47.method_992(var40, var41);
                                                                if (!var48.isPresent() || !((var49 = var40.method_1025((class_243)var48.get())) < var42)) continue block29;
                                                                var42 = var49;
                                                                var44 = (class_243)var48.get();
                                                                continue block29;
                                                            }
                                                            var51 = -980518522;
                                                            continue block30;
                                                        }
                                                        case -1189522917: {
                                                            if (var44 != null) {
                                                                ArrayList<class_243> var64 = new ArrayList<class_243>(var22.subList(0, var63 + 1));
                                                                var64.add(var44);
                                                                var22 = var64;
                                                                var23 = var44;
                                                                var24 = null;
                                                                var25 = 1;
                                                                break block26;
                                                            }
                                                            var51 = 1380902973;
                                                            continue block30;
                                                        }
                                                        case 660070584: 
                                                    }
                                                    break;
                                                }
                                                break;
                                            }
                                        }
                                        break block26;
                                    }
                                    default: {
                                        if (var38.hasNext()) {
                                            class_243 var39 = (class_243)var38.next();
                                            var53 = Math.min(var53, var39.field_1352);
                                            var55 = Math.min(var55, var39.field_1351);
                                            var57 = Math.min(var57, var39.field_1350);
                                            var61 = Math.max(var61, var39.field_1352);
                                            var34 = Math.max(var34, var39.field_1351);
                                            var36 = Math.max(var36, var39.field_1350);
                                            continue block26;
                                        }
                                        var51 = -591120173;
                                        continue block27;
                                    }
                                }
                                break;
                            }
                            break;
                        }
                    }
                    var51 = 1791752294;
                    continue block25;
                }
            }
            break;
        }
        KryptonColor var54 = var10000;
        KryptonColor var27 = this.gxt.ax() ? new KryptonColor(ColorUtil.ruo(this.ylq.t(), 1)) : this.ylq.hh();
        this.qyq(var22, var54, var25 != 0, var2);
        if (var23 != null) {
            if (var25 != 0) {
                var56 = new KryptonColor(255, 70, 70, 255);
                var10000 = var25 != 0 ? new KryptonColor(255, 60, 60, 120) : new KryptonColor(var54.kfl, var54.smq, var54.gx, 80);
            } else {
                var51 = 634842612;
                switch (var51 - 113745893 + 995724950 - 948710535 - 1066587793 + 2016642744 ^ 0xF28F87E) {
                    default: {
                        return;
                    }
                    case 1431672891: 
                }
                var56 = new KryptonColor(var54.kfl, var54.smq, var54.gx, 255);
                var10000 = var25 != 0 ? new KryptonColor(255, 60, 60, 120) : new KryptonColor(var54.kfl, var54.smq, var54.gx, 80);
            }
        } else {
            var51 = -860966726;
            switch (var51 - 113745893 + 995724950 - 948710535 - 1066587793 + 2016642744 ^ 0xF28F87E) {
                default: {
                    return;
                }
                case 1431672891: 
            }
            var56 = new KryptonColor(var54.kfl, var54.smq, var54.gx, 255);
            var10000 = var25 != 0 ? new KryptonColor(255, 60, 60, 120) : new KryptonColor(var54.kfl, var54.smq, var54.gx, 80);
        }
        while (true) {
            KryptonColor var29 = var10000;
            if (this.ha.ax()) {
                if (var24 != null) {
                    if (var25 != 0) {
                        KryptonColor var58 = new KryptonColor(255, 60, 60, var27.qg);
                        KryptonColor var31 = var25 != 0 ? new KryptonColor(255, 80, 80, Math.min(var27.qg + 120, 255)) : new KryptonColor(var27.kfl, var27.smq, var27.gx, Math.min(var27.qg + 120, 255));
                        var2.xhi.sqd(var24, var58, var31, EspStyle.mko, 0);
                        var51 = -789715490;
                    } else {
                        var51 = -1035057768;
                    }
                } else {
                    var51 = -789715490;
                }
            } else {
                var51 = -789715490;
            }
            block32: while (true) {
                switch ((var51 - 1470058106 + 869347858 ^ 0x63D289A5 ^ 0x252D7640) - 679005085 ^ 0x5EB83B58) {
                    case -1646308946: {
                        if (this.ovf.ax()) {
                            this.enh(var23, var56, var2);
                        }
                        var51 = 782668092;
                        continue block32;
                    }
                    default: {
                        KryptonColor var59 = var27;
                        KryptonColor var60 = var25 != 0 ? new KryptonColor(255, 80, 80, Math.min(var27.qg + 120, 255)) : new KryptonColor(var27.kfl, var27.smq, var27.gx, Math.min(var27.qg + 120, 255));
                        var2.xhi.sqd(var24, var59, var60, EspStyle.mko, 0);
                        var51 = -789715490;
                        continue block32;
                    }
                    case 2098627788: 
                }
                break;
            }
            if (this.tgx.ax()) {
                this.rh(var23, var29, var2);
            }
            var51 = -860966726;
            switch (var51 - 113745893 + 995724950 - 948710535 - 1066587793 + 2016642744 ^ 0xF28F87E) {
                default: {
                    return;
                }
                case 1431672891: 
            }
            var56 = new KryptonColor(var54.kfl, var54.smq, var54.gx, 255);
            var10000 = var25 != 0 ? new KryptonColor(255, 60, 60, 120) : new KryptonColor(var54.kfl, var54.smq, var54.gx, 80);
        }
    }

    public void qyq(List var1, KryptonColor var2, boolean var3, WorldRenderEvent var4) {
        int var16 = 1800611121;
        if (var1.size() >= 2) {
            int var5 = var1.size() - 1;
            KryptonColor var6 = new KryptonColor(255, 60, 60, var2.qg);
            int var7 = 0;
            block6: while (true) {
                var16 = -2108817056;
                while (true) {
                    switch (((var16 + 141316796 ^ 0x3F791A1) + 2146187389 ^ 0x4B20B283 ^ 0x394AE968) - 1083029221) {
                        case -1392576368: {
                            return;
                        }
                    }
                    if (var7 < var5) {
                        KryptonColor var13;
                        KryptonColor var12;
                        class_243 var8 = (class_243)var1.get(var7);
                        class_243 var9 = (class_243)var1.get(var7 + 1);
                        float var10 = (float)var7 / (float)var5;
                        float var11 = (float)(var7 + 1) / (float)var5;
                        if (this.zjf.ax()) {
                            float var14 = 1.0f - var10 * 0.75f;
                            float var15 = 1.0f - var11 * 0.75f;
                            if (var3) {
                                var12 = this.lss(var2, var6, var10, var14);
                                var13 = this.lss(var2, var6, var11, var15);
                            } else {
                                var12 = new KryptonColor((float)var2.kfl, (float)var2.smq, (float)var2.gx, (float)var2.qg * var14);
                                var13 = new KryptonColor((float)var2.kfl, (float)var2.smq, (float)var2.gx, (float)var2.qg * var15);
                            }
                        } else {
                            var16 = -1012233835;
                            block8: while (true) {
                                switch ((var16 + 1168241527 ^ 0x18E8177 ^ 0x108A13C8 ^ 0x575CB70E) - 158185038 - 300075330) {
                                    case 868473133: {
                                        if (var3) {
                                            var12 = this.lss(var2, var6, var10, 1.0f);
                                            var13 = this.lss(var2, var6, var11, 1.0f);
                                            break block8;
                                        }
                                        var16 = -341522854;
                                        continue block8;
                                    }
                                    default: {
                                        var12 = var2;
                                        var13 = var2;
                                        break block8;
                                    }
                                }
                                break;
                            }
                        }
                        var4.xhi.fzs(var8.field_1352, var8.field_1351, var8.field_1350, var9.field_1352, var9.field_1351, var9.field_1350, var12, var13);
                        ++var7;
                        continue block6;
                    }
                    var16 = 329308868;
                }
                break;
            }
        }
    }

    public KryptonColor lss(KryptonColor var1, KryptonColor var2, float var3, float var4) {
        return new KryptonColor((float)var1.kfl + (float)(var2.kfl - var1.kfl) * var3, (float)var1.smq + (float)(var2.smq - var1.smq) * var3, (float)var1.gx + (float)(var2.gx - var1.gx) * var3, ((float)var1.qg + (float)(var2.qg - var1.qg) * var3) * var4);
    }

    public void enh(class_243 var1, KryptonColor var2, WorldRenderEvent var3) {
        double var4 = 0.25;
        var3.xhi.aen(var1.field_1352 - var4, var1.field_1351, var1.field_1350, var1.field_1352 + var4, var1.field_1351, var1.field_1350, var2);
        var3.xhi.aen(var1.field_1352, var1.field_1351 - var4, var1.field_1350, var1.field_1352, var1.field_1351 + var4, var1.field_1350, var2);
        var3.xhi.aen(var1.field_1352, var1.field_1351, var1.field_1350 - var4, var1.field_1352, var1.field_1351, var1.field_1350 + var4, var2);
    }

    public void rh(class_243 var1, KryptonColor var2, WorldRenderEvent var3) {
        int var4 = this.ydr.fzg();
        KryptonColor var5 = new KryptonColor(var2.kfl, var2.smq, var2.gx, 0);
        var3.xhi.fzs(var1.field_1352, var1.field_1351, var1.field_1350, var1.field_1352, var1.field_1351 + (double)var4, var1.field_1350, var2, var5);
    }
}

