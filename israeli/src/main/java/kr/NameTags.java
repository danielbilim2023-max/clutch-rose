/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 *  net.minecraft.class_1304
 *  net.minecraft.class_1542
 *  net.minecraft.class_1657
 *  net.minecraft.class_1799
 *  net.minecraft.class_243
 *  net.minecraft.class_332
 *  net.minecraft.class_3532
 *  org.joml.Matrix3x2fStack
 *  org.joml.Vector3f
 */
package kr;

import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.ToDoubleFunction;
import kr.BooleanSetting;
import kr.EventHandler;
import kr.Freecam;
import kr.Friends;
import kr.GlBatch;
import kr.HudRenderEvent;
import kr.KryptonClient;
import kr.KryptonColor;
import kr.Module;
import kr.ModuleCategory;
import kr.NameProtect;
import kr.NumberSetting;
import kr.RenderState;
import kr.Setting;
import kr.WorldTickEvent;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_1542;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_243;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import org.joml.Matrix3x2fStack;
import org.joml.Vector3f;

public class NameTags
extends Module {
    public static int iw = -1513240;
    public static int s = -43691;
    public static int dt = -17613;
    public static int x = -11141291;
    public static int h = -1525469;
    public static int w = -6250336;
    public static int e = -16725761;
    public static KryptonColor f = new KryptonColor(12, 12, 18, 170);
    public static KryptonColor p = new KryptonColor(0, 0, 0, 50);
    public static KryptonColor qi = new KryptonColor(255, 255, 255, 18);
    public static KryptonColor n = new KryptonColor(0, 0, 0, 80);
    public static double g = 3.0;
    public static int m = 4;
    public static int o = 2;
    public static int lf = 1;
    public BooleanSetting hm;
    public BooleanSetting zq;
    public NumberSetting y;
    public BooleanSetting vh;
    public BooleanSetting xd;
    public NumberSetting k;
    public BooleanSetting ic;
    public BooleanSetting vlz;
    public BooleanSetting pm;
    public BooleanSetting c;
    public List<class_1297> ys;

    /*
     * Unable to fully structure code
     */
    public NameTags() {
        super("", "", -1, ModuleCategory.RENDER);
        var1 = -1953474247;
        var10002 = new StringBuilder("\udea0\u0ea2\ucea2\u4ea2\ufea6\u3e9f\u0ea2\u6ea2\u2ea1");
        for (var10001 = 0; var10001 < 9; ++var10001) {
            var58 = var10002.charAt(var10001) + 248 + 30 + 187 ^ 117;
            var59 = (char)((var58 & 61440) >> 12 | var58 << 4);
            var10002.setCharAt(var10001, (char)((var58 & 61440) >> 12 | var58 << 4));
        }
        var8 = var10002.toString();
        var61 = new StringBuilder("\u7fe3\b\u0012\u000f\u000b\u0000\u0018\u0012\u7fbf\u0002\u0014\u0012\u0013\u000e\f\b\u0019\u0000\u0001\u000b\u0004\u7fbf\r\u0000\f\u0004\u0013\u0000\u0006\u0012\u7fbf\u0000\u0001\u000e\u0015\u0004\u7fbf\u000f\u000b\u0000\u0018\u0004\u0011\u0012\u7fbf\u0000\r\u0003\u7fbf\b\u0013\u0004\f\u0012");
        for (var32 = 0; var32 < 54; ++var32) {
            var131 = var61.charAt(var32);
            var134 = (char)((((((var131 & '\u0000') >> 16 | var131 << 0) & 32768) >> 15 | ((var131 & '\u0000') >> 16 | var131 << 0) << 1) + 46 + 148 & 65534) >> 1 | ((((var131 & '\u0000') >> 16 | var131 << 0) & 32768) >> 15 | ((var131 & '\u0000') >> 16 | var131 << 0) << 1) + 46 + 148 << 15);
            var61.setCharAt(var32, (char)((((((var131 & '\u0000') >> 16 | var131 << 0) & 32768) >> 15 | ((var131 & '\u0000') >> 16 | var131 << 0) << 1) + 46 + 148 & 65534) >> 1 | ((((var131 & '\u0000') >> 16 | var131 << 0) & 32768) >> 15 | ((var131 & '\u0000') >> 16 | var131 << 0) << 1) + 46 + 148 << 15));
        }
        this.name = var8;
        this.description = var61.toString();
        var10000 = this;
        var10002 = new StringBuilder("\u00ba*~\u001eN26");
        for (var10001 = 0; var10001 < 7; ++var10001) {
            var64 = (var10002.charAt(var10001) ^ 232) + 238;
            var67 = (char)((((((var64 & 65024) >> 9 | var64 << 7) & 63488) >> 11 | ((var64 & 65024) >> 9 | var64 << 7) << 5) & 49152) >> 14 | ((((var64 & 65024) >> 9 | var64 << 7) & 63488) >> 11 | ((var64 & 65024) >> 9 | var64 << 7) << 5) << 2);
            var10002.setCharAt(var10001, (char)((((((var64 & 65024) >> 9 | var64 << 7) & 63488) >> 11 | ((var64 & 65024) >> 9 | var64 << 7) << 5) & 49152) >> 14 | ((((var64 & 65024) >> 9 | var64 << 7) & 63488) >> 11 | ((var64 & 65024) >> 9 | var64 << 7) << 5) << 2));
        }
        var11 = new BooleanSetting(var10002.toString(), true);
        var36 = 0;
        var61 = new StringBuilder("\ue9fa\u39fc\ua9fc\u29fd\ub9f7\u99fc\uc9fb\u89fc\u09fc\uf9fc\uc9fb\u29fc\ue9fc\ub9f7\ua9fc\u99fc\ub9f7\ub9fc\u79fc\uc9fb\u49fd\u09fc\ud9fc\ue9fc");
        block27: while (true) {
            var1 = -448364540;
            while (true) {
                block46: {
                    block45: {
                        block42: {
                            block47: {
                                block44: {
                                    block43: {
                                        block48: {
                                            switch ((var1 + 1622098222 + 837654041 - 1720697353 + 681392811 ^ 1460842540) - 533329061) {
                                                case -902683018: {
                                                    var10002 = var61;
                                                    if (var36 >= 25) ** GOTO lbl47
                                                    var203 = var61.charAt(var36) ^ 242;
                                                    var275 = (var203 & 65504) >> 5;
                                                    var204 = (var203 & 65504) >> 5 | var203 << 11;
                                                    var276 = (((var203 & 65504) >> 5 | var203 << 11) & 65528) >> 3;
                                                    var203 = ((var275 | var203 << 11) & 65528) >> 3 | ((var203 & 65504) >> 5 | var203 << 11) << 13;
                                                    var275 = ((var276 | var204 << 13) & 65535) >> 0;
                                                    var206 = ((var276 | var204 << 13) & 65535) >> 0 | var203 << 16;
                                                    var278 = ((((var276 | var204 << 13) & 65535) >> 0 | var203 << 16) & 0) >> 16;
                                                    var207 = (char)(((var275 | var203 << 16) & 0) >> 16 | (((var276 | var204 << 13) & 65535) >> 0 | var203 << 16) << 0);
                                                    var61.setCharAt(var36, (char)(var278 | var206 << 0));
                                                    ++var36;
                                                    break block42;
lbl47:
                                                    // 1 sources

                                                    var1 = -1515277784;
                                                    break;
                                                }
                                                case 167909427: {
                                                    var10002 = var61;
                                                    if (var36 >= 28) ** GOTO lbl55
                                                    var61.setCharAt(var36, (char)((var61.charAt(var36) ^ 234 ^ 54) + 28 + 108 + 199));
                                                    ++var36;
                                                    break block43;
lbl55:
                                                    // 1 sources

                                                    var1 = -1735233641;
                                                    break;
                                                }
                                                case 453067010: {
                                                    var10002 = var61;
                                                    if (var36 >= 18) ** GOTO lbl68
                                                    var168 = var61.charAt(var36);
                                                    var272 = (var168 & 65528) >> 3;
                                                    var169 = (var168 & 65528) >> 3 | var168 << 13;
                                                    var273 = (((var168 & 65528) >> 3 | var168 << 13) & 65534) >> 1;
                                                    var168 = (char)(((((var272 | var168 << 13) & 65534) >> 1 | ((var168 & 65528) >> 3 | var168 << 13) << 15) - 56 ^ 169) - 146);
                                                    var61.setCharAt(var36, (char)(((var273 | var169 << 15) - 56 ^ 169) - 146));
                                                    ++var36;
                                                    break block44;
lbl68:
                                                    // 1 sources

                                                    var1 = -711416885;
                                                    break;
                                                }
                                                case 559834388: {
                                                    var10002 = var61;
                                                    if (var36 >= 30) ** GOTO lbl78
                                                    var162 = var61.charAt(var36) - 112;
                                                    var165 = (char)((((((var162 & 65532) >> 2 | var162 << 14) & 64512) >> 10 | ((var162 & 65532) >> 2 | var162 << 14) << 6) + 200 & 32768) >> 15 | ((((var162 & 65532) >> 2 | var162 << 14) & 64512) >> 10 | ((var162 & 65532) >> 2 | var162 << 14) << 6) + 200 << 1);
                                                    var61.setCharAt(var36, (char)((((((var162 & 65532) >> 2 | var162 << 14) & 64512) >> 10 | ((var162 & 65532) >> 2 | var162 << 14) << 6) + 200 & 32768) >> 15 | ((((var162 & 65532) >> 2 | var162 << 14) & 64512) >> 10 | ((var162 & 65532) >> 2 | var162 << 14) << 6) + 200 << 1));
                                                    ++var36;
                                                    break block45;
lbl78:
                                                    // 1 sources

                                                    var1 = -734940854;
                                                    break;
                                                }
                                                case 1327008540: {
                                                    var10002 = var61;
                                                    if (var36 < 24) {
                                                        var156 = var61.charAt(var36) - 118;
                                                        var159 = (char)((((((var156 & 65408) >> 7 | var156 << 9) + 141 & 61440) >> 12 | ((var156 & 65408) >> 7 | var156 << 9) + 141 << 4) & 65024) >> 9 | ((((var156 & 65408) >> 7 | var156 << 9) + 141 & 61440) >> 12 | ((var156 & 65408) >> 7 | var156 << 9) + 141 << 4) << 7);
                                                        var61.setCharAt(var36, (char)((((((var156 & 65408) >> 7 | var156 << 9) + 141 & 61440) >> 12 | ((var156 & 65408) >> 7 | var156 << 9) + 141 << 4) & 65024) >> 9 | ((((var156 & 65408) >> 7 | var156 << 9) + 141 & 61440) >> 12 | ((var156 & 65408) >> 7 | var156 << 9) + 141 << 4) << 7));
                                                        ++var36;
                                                        continue block27;
                                                    }
                                                    var1 = 196061253;
                                                    break;
                                                }
                                                case 1516634288: {
                                                    var10002 = var61;
                                                    if (var36 >= 23) ** GOTO lbl101
                                                    var151 = var61.charAt(var36) ^ 237;
                                                    var264 = (var151 & 65535) >> 0;
                                                    var152 = (var151 & 65535) >> 0 | var151 << 16;
                                                    var265 = (((var151 & 65535) >> 0 | var151 << 16) & 32768) >> 15;
                                                    var153 = (char)((((var264 | var151 << 16) & 32768) >> 15 | ((var151 & 65535) >> 0 | var151 << 16) << 1) - 114 + 154);
                                                    var61.setCharAt(var36, (char)((var265 | var152 << 1) - 114 + 154));
                                                    ++var36;
                                                    break block46;
lbl101:
                                                    // 1 sources

                                                    var1 = 1779002062;
                                                    break;
                                                }
                                                case 1646558225: {
                                                    var10002 = var61;
                                                    if (var36 >= 16) ** GOTO lbl118
                                                    var144 = var61.charAt(var36);
                                                    var260 = (var144 & 65528) >> 3;
                                                    var145 = ((var144 & 65528) >> 3 | var144 << 13) - 108;
                                                    var261 = (((var144 & 65528) >> 3 | var144 << 13) - 108 & 64512) >> 10;
                                                    var144 = ((var260 | var144 << 13) - 108 & 64512) >> 10 | ((var144 & 65528) >> 3 | var144 << 13) - 108 << 6;
                                                    var260 = ((var261 | var145 << 6) & 65534) >> 1;
                                                    var147 = ((var261 | var145 << 6) & 65534) >> 1 | var144 << 15;
                                                    var263 = ((((var261 | var145 << 6) & 65534) >> 1 | var144 << 15) & 65535) >> 0;
                                                    var148 = (char)(((var260 | var144 << 15) & 65535) >> 0 | (((var261 | var145 << 6) & 65534) >> 1 | var144 << 15) << 16);
                                                    var61.setCharAt(var36, (char)(var263 | var147 << 16));
                                                    ++var36;
                                                    break block47;
lbl118:
                                                    // 1 sources

                                                    var1 = -65729436;
                                                    break;
                                                }
                                                default: {
                                                    var10002 = var61;
                                                    if (var36 >= 29) ** GOTO lbl128
                                                    var140 = var61.charAt(var36) + 135 ^ 128;
                                                    var141 = (char)(((var140 & 65534) >> 1 | var140 << 15) - 21 ^ 76);
                                                    var61.setCharAt(var36, (char)(((var140 & 65534) >> 1 | var140 << 15) - 21 ^ 76));
                                                    ++var36;
                                                    break block48;
lbl128:
                                                    // 1 sources

                                                    var1 = -1796138826;
                                                }
                                            }
                                            switch ((var1 ^ 1336026860) - 395841859 - 1085295606 + 1250355027 - 1125413149 + 420757217) {
                                                case -1620139687: {
                                                    var10000.xd = var11.aud(var10002.toString());
                                                    var10000 = this;
                                                    var10002 = new StringBuilder("\u4ce5\u60e5\u77e5\u1fe5\u51e5\u60e5\u6de5\u66e5\u64e5");
                                                    for (var10001 = 0; var10001 < 9; ++var10001) {
                                                        var114 = var10002.charAt(var10001) + 27 ^ 0;
                                                        var117 = (char)((((((var114 & 61440) >> 12 | var114 << 4) & 61440) >> 12 | ((var114 & 61440) >> 12 | var114 << 4) << 4) & 65535) >> 0 | ((((var114 & 61440) >> 12 | var114 << 4) & 61440) >> 12 | ((var114 & 61440) >> 12 | var114 << 4) << 4) << 16);
                                                        var10002.setCharAt(var10001, (char)((((((var114 & 61440) >> 12 | var114 << 4) & 61440) >> 12 | ((var114 & 61440) >> 12 | var114 << 4) << 4) & 65535) >> 0 | ((((var114 & 61440) >> 12 | var114 << 4) & 61440) >> 12 | ((var114 & 61440) >> 12 | var114 << 4) << 4) << 16));
                                                    }
                                                    var16 = new NumberSetting(var10002.toString(), 10.0, 500.0, 200.0, 10.0);
                                                    var42 = 0;
                                                    var61 = new StringBuilder("\ue035\u8032\u4832\uc032\ue032\u2032\ue032\u8834\u1832\ua032\uf832\ua832\ua032\u1832\u8834\ua832\uc032\u1032\u2832\u8032\uf832\u9032\ua032");
                                                    var1 = 445583668;
                                                    break;
                                                }
                                                case -1550739912: {
                                                    var10000.vh = var11.aud(var10002.toString());
                                                    var10000 = this;
                                                    var10002 = new StringBuilder("\u4400\ubc00\ud800\udc00\ue800\ub400\ua3ff\u3800\ue800\uc400\ub400\ud800\ub000\uec00");
                                                    for (var10001 = 0; var10001 < 14; ++var10001) {
                                                        var108 = var10002.charAt(var10001);
                                                        var111 = (char)(((((((var108 & 65472) >> 6 | var108 << 10) & 65520) >> 4 | ((var108 & 65472) >> 6 | var108 << 10) << 12) & 65535) >> 0 | ((((var108 & 65472) >> 6 | var108 << 10) & 65520) >> 4 | ((var108 & 65472) >> 6 | var108 << 10) << 12) << 16) + 147 - 91);
                                                        var10002.setCharAt(var10001, (char)(((((((var108 & 65472) >> 6 | var108 << 10) & 65520) >> 4 | ((var108 & 65472) >> 6 | var108 << 10) << 12) & 65535) >> 0 | ((((var108 & 65472) >> 6 | var108 << 10) & 65520) >> 4 | ((var108 & 65472) >> 6 | var108 << 10) << 12) << 16) + 147 - 91));
                                                    }
                                                    var11 = new BooleanSetting(var10002.toString(), false);
                                                    var36 = 0;
                                                    var61 = new StringBuilder("\ufe29\ufffc\uffc3\ufe04\ufff9\ufe0d\uffff\uffca\uffc3\uffc9\uffca\uffff\ufe0d\uffcb\uffff\uffc6\uffca\uffc3\uffc9\ufe0d\uffc3\uffce\uffc2\uffca\ufff9\uffce\uffc4\ufff8");
                                                    break block43;
                                                }
                                                case -1303712606: {
                                                    var10000.c = var11.aud(var10002.toString());
                                                    this.ys = new ArrayList<class_1297>();
                                                    this.addSettings(new Setting[]{this.hm, this.zq, this.y, this.vh, this.xd, this.k, this.ic, this.vlz, this.pm, this.c});
                                                    return;
                                                }
                                                case -303455232: {
                                                    var10000.pm = var11.aud(var10002.toString());
                                                    var10000 = this;
                                                    var10002 = new StringBuilder("\u500d\ua001\u100e\u700e\ua001");
                                                    for (var10001 = 0; var10001 < 5; ++var10001) {
                                                        var102 = var10002.charAt(var10001);
                                                        var105 = (char)((((((((var102 & 57344) >> 13 | var102 << 3) & 63488) >> 11 | ((var102 & 57344) >> 13 | var102 << 3) << 5) & 65520) >> 4 | ((((var102 & 57344) >> 13 | var102 << 3) & 63488) >> 11 | ((var102 & 57344) >> 13 | var102 << 3) << 5) << 12) ^ 154) - 14);
                                                        var10002.setCharAt(var10001, (char)((((((((var102 & 57344) >> 13 | var102 << 3) & 63488) >> 11 | ((var102 & 57344) >> 13 | var102 << 3) << 5) & 65520) >> 4 | ((((var102 & 57344) >> 13 | var102 << 3) & 63488) >> 11 | ((var102 & 57344) >> 13 | var102 << 3) << 5) << 12) ^ 154) - 14));
                                                    }
                                                    var11 = new BooleanSetting(var10002.toString(), true);
                                                    var36 = 0;
                                                    var61 = new StringBuilder("\u53f2\u68f2\u6ff2\u77f2\u20f2\u61f2\u72f2\u6df2\u6ff2\u72f2\u20f2\u61f2\u6ef2\u64f2\u20f2\u68f2\u65f2\u6cf2\u64f2\u20f2\u69f2\u74f2\u65f2\u6df2\u73f2");
                                                    break block42;
                                                }
                                                default: {
                                                    var10000.hm = var11.aud(var10002.toString());
                                                    var10000 = this;
                                                    var10002 = new StringBuilder("\uf807\uf9db\uf997\uf9f7\uf9ef");
                                                    for (var10001 = 0; var10001 < 5; ++var10001) {
                                                        var96 = var10002.charAt(var10001) ^ 180;
                                                        var99 = (char)((((((var96 & 65472) >> 6 | var96 << 10) & 49152) >> 14 | ((var96 & 65472) >> 6 | var96 << 10) << 2) + 135 & 49152) >> 14 | ((((var96 & 65472) >> 6 | var96 << 10) & 49152) >> 14 | ((var96 & 65472) >> 6 | var96 << 10) << 2) + 135 << 2);
                                                        var10002.setCharAt(var10001, (char)((((((var96 & 65472) >> 6 | var96 << 10) & 49152) >> 14 | ((var96 & 65472) >> 6 | var96 << 10) << 2) + 135 & 49152) >> 14 | ((((var96 & 65472) >> 6 | var96 << 10) & 49152) >> 14 | ((var96 & 65472) >> 6 | var96 << 10) << 2) + 135 << 2));
                                                    }
                                                    var11 = new BooleanSetting(var10002.toString(), false);
                                                    var36 = 0;
                                                    var61 = new StringBuilder("\u1866\ud066\uf866\u3867\u9064f\u8866\ue866\ua866\u3067\u8866\ub866\u1867\u9064\uf866f\u9064\ub066\u2067\uf866\u1067\u1067\ua866\ub066\u9064\uc866\u3067\ua866\ue866\u1867");
                                                    break block45;
                                                }
                                                case 1652088069: {
                                                    var10000.ic = var11.aud(var10002.toString());
                                                    var10000 = this;
                                                    var10002 = new StringBuilder("g\u206a\uc06a\ue069");
                                                    for (var10001 = 0; var10001 < 4; ++var10001) {
                                                        var92 = var10002.charAt(var10001) - 76 + 139 - 156 ^ 0;
                                                        var93 = (char)((var92 & 57344) >> 13 | var92 << 3);
                                                        var10002.setCharAt(var10001, (char)((var92 & 57344) >> 13 | var92 << 3));
                                                    }
                                                    var11 = new BooleanSetting(var10002.toString(), true);
                                                    var36 = 0;
                                                    var61 = new StringBuilder("\uc374\u037a\uc37b\uc37d\u0368\u037c\u037b\u4378\u437e\u4379\u837c\u0368\u037c\u437a\u837b\uc379");
                                                    break block47;
                                                }
                                                case 1674702724: {
                                                    var10000.zq = var11.aud(var10002.toString());
                                                    var10000 = this;
                                                    var10002 = new StringBuilder("\uc0d0\uc0dc\u40dc\u00df\u40dd");
                                                    for (var10001 = 0; var10001 < 5; ++var10001) {
                                                        var85 = var10002.charAt(var10001) ^ 10 ^ 206;
                                                        var88 = (char)((((((var85 & 65520) >> 4 | var85 << 12) & 64512) >> 10 | ((var85 & 65520) >> 4 | var85 << 12) << 6) & 0) >> 16 | ((((var85 & 65520) >> 4 | var85 << 12) & 64512) >> 10 | ((var85 & 65520) >> 4 | var85 << 12) << 6) << 0);
                                                        var10002.setCharAt(var10001, (char)((((((var85 & 65520) >> 4 | var85 << 12) & 64512) >> 10 | ((var85 & 65520) >> 4 | var85 << 12) << 6) & 0) >> 16 | ((((var85 & 65520) >> 4 | var85 << 12) & 64512) >> 10 | ((var85 & 65520) >> 4 | var85 << 12) << 6) << 0));
                                                    }
                                                    var16 = new NumberSetting(var10002.toString(), 0.5, 3.0, 1.0, 0.1);
                                                    var42 = 0;
                                                    var61 = new StringBuilder("\u0168\u0178\u0176\u0181\u017a\u0135\u0184\u017b\u0135\u0189\u017d\u017a\u0135\u0183\u0176\u0182\u017a\u0189\u0176\u017c");
                                                    var1 = -50423770;
                                                    break;
                                                }
                                                case 2079687270: {
                                                    var10000.vlz = var11.aud(var10002.toString());
                                                    var10000 = this;
                                                    var10002 = new StringBuilder("\ue00f\u8014\uc015\ue015\u8013\u2015\uc013\u0014");
                                                    for (var10001 = 0; var10001 < 8; ++var10001) {
                                                        var79 = var10002.charAt(var10001);
                                                        var82 = (char)(((((((var79 & 61440) >> 12 | var79 << 4) + 116 & 63488) >> 11 | ((var79 & 61440) >> 12 | var79 << 4) + 116 << 5) & 65472) >> 6 | ((((var79 & 61440) >> 12 | var79 << 4) + 116 & 63488) >> 11 | ((var79 & 61440) >> 12 | var79 << 4) + 116 << 5) << 10) - 117);
                                                        var10002.setCharAt(var10001, (char)(((((((var79 & 61440) >> 12 | var79 << 4) + 116 & 63488) >> 11 | ((var79 & 61440) >> 12 | var79 << 4) + 116 << 5) & 65472) >> 6 | ((((var79 & 61440) >> 12 | var79 << 4) + 116 & 63488) >> 11 | ((var79 & 61440) >> 12 | var79 << 4) + 116 << 5) << 10) - 117));
                                                    }
                                                    var11 = new BooleanSetting(var10002.toString(), false);
                                                    var36 = 0;
                                                    var61 = new StringBuilder("\u80f8\u00cd\u80ce\u80ca\u7f11\u00f3\u80cd\u80c8\u00cb\u80f1\u00ce\u80f0\u80f3\u7f11\u00cb\u80ce\u7f11\u00c9\u00cf\u80f1\u80c5\u80f3\u00c8");
                                                    break block46;
                                                }
                                            }
                                            block36: while (true) {
                                                switch ((var1 + 517752714 - 1360172892 + 1844678539 ^ 1131048521) + 631688454 ^ 1724045060) {
                                                    case -944090728: {
                                                        var10002 = var61;
                                                        if (var42 >= 20) {
                                                            var1 = -1371913786;
                                                            break block36;
                                                        }
                                                        var61.setCharAt(var42, (char)(var61.charAt(var42) - 10 - 134 - 128 - 81 + 76));
                                                        ++var42;
                                                        var1 = -50423770;
                                                        continue block36;
                                                    }
                                                    default: {
                                                        var10002 = var61;
                                                        if (var42 >= 23) {
                                                            var1 = 774235915;
                                                            break block36;
                                                        }
                                                        var195 = var61.charAt(var42) ^ 58;
                                                        var196 = (char)((((var195 & 63488) >> 11 | var195 << 5) ^ 145) - 203 - 85);
                                                        var61.setCharAt(var42, (char)((((var195 & 63488) >> 11 | var195 << 5) ^ 145) - 203 - 85));
                                                        ++var42;
                                                        var1 = 445583668;
                                                        continue block36;
                                                    }
                                                }
                                                break;
                                            }
                                            switch (((var1 + 579674970 + 512231460 ^ 1983247393) - 278415739 ^ 939996489) + 1437517663) {
                                                default: {
                                                    var10000.k = var16.oih(var10002.toString());
                                                    var10000 = this;
                                                    var10002 = new StringBuilder("\u8017\u5011\u1011\uc011\u4016\u8011");
                                                    for (var10001 = 0; var10001 < 6; ++var10001) {
                                                        var126 = (var10002.charAt(var10001) ^ 149) - 117;
                                                        var251 = (var126 & 65528) >> 3;
                                                        var127 = (var126 & 65528) >> 3 | var126 << 13;
                                                        var252 = (((var126 & 65528) >> 3 | var126 << 13) & 65024) >> 9;
                                                        var128 = (char)((((var251 | var126 << 13) & 65024) >> 9 | ((var126 & 65528) >> 3 | var126 << 13) << 7) ^ 144);
                                                        var10002.setCharAt(var10001, (char)((var252 | var127 << 7) ^ 144));
                                                    }
                                                    var11 = new BooleanSetting(var10002.toString(), true);
                                                    var36 = 0;
                                                    var61 = new StringBuilder("\u0840\u08b0\u1e00\u1d80\u0530\u1e30\u08f0\u0920\u1da0\u0960\u1e50\u0530\u08b0\u0960\u0920\u08f0\u1e70\u08b0");
                                                    break block44;
                                                }
                                                case 110379522: {
                                                    var10000.y = var16.oih(var10002.toString());
                                                    var10000 = this;
                                                    var10002 = new StringBuilder("\u4066\uc07d\u807b\uc07b\u807c\u407d\u0090\uc064\u407d{\u807d");
                                                    for (var10001 = 0; var10001 < 11; ++var10001) {
                                                        var122 = ((var10002.charAt(var10001) ^ 16) - 11 ^ 94) - 35;
                                                        var123 = (char)((var122 & 49152) >> 14 | var122 << 2);
                                                        var10002.setCharAt(var10001, (char)((var122 & 49152) >> 14 | var122 << 2));
                                                    }
                                                    var11 = new BooleanSetting(var10002.toString(), true);
                                                    var36 = 0;
                                                    var61 = new StringBuilder("3ig\u00f9\uff93\u00fb\uff9fugsu\uff9f\u00fb\uff8di\uff95\uff9f\u00fbi\uff99g\u00fbg\uff7deu\uff93\uff7d\uff79");
                                                }
                                            }
                                        }
                                        var1 = 1842402433;
                                        continue;
                                    }
                                    var1 = 708078859;
                                    continue;
                                }
                                var1 = 422524322;
                                continue;
                            }
                            var1 = -2108526415;
                            continue;
                        }
                        var1 = 1782864718;
                        continue;
                    }
                    var1 = -1047488084;
                    continue;
                }
                var1 = -661457520;
            }
            break;
        }
    }

    /*
     * Unable to fully structure code
     */
    @EventHandler
    public void gd(WorldTickEvent var1) {
        var10 = -545165622;
        var10 = this.mc.field_1687 != null && this.mc.field_1724 != null ? -739717579 : -1481022961;
        switch ((var10 + 461028530 + 1757712428 + 1991010892 ^ 623992708) + 1836637047 - 14146454) {
            default: {
                return;
            }
            case 1485232828: 
        }
        this.ys.clear();
        var2 = this.mc.field_1773.method_19418().method_71156();
        var3 = this.k.apn() * this.k.apn();
        var5 = (Friends)KryptonClient.euq.xp().is(Friends.class);
        var6 = KryptonClient.euq.xp().is(Freecam.class).isEnabled();
        var7 = this.mc.field_1687.method_18112().iterator();
        block13: while (true) {
            var10 = 1779413781;
            while (true) {
                switch (var10 - 582746095 - 1670236908 - 1965232186 - 1879118476 - 381130804 ^ 1412727199) {
                    default: {
                        this.ys.sort(Comparator.comparingDouble((ToDoubleFunction<class_1297>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)D, lambda$gd$0(net.minecraft.class_243 net.minecraft.class_1297 ), (Lnet/minecraft/class_1297;)D)((class_243)var2)));
                        return;
                    }
                    case -1277252385: 
                }
                if (var7.hasNext()) {
                    var8 = (class_1297)var7.next();
                    if (var8.method_5707(var2) > var3) continue block13;
                    var10 = -1883211151;
                    block15: while (true) {
                        block6 : switch ((var10 - 995394548 - 1458482223 ^ 141865450 ^ 311109844) - 1666684779 ^ 1304824011) {
                            default: {
                                this.ys.add(var8);
                                continue block13;
                            }
                            case -1706730936: {
                                if (var8 instanceof class_1542 && this.zq.ax()) break;
                                continue block13;
                            }
                            case -907201330: {
                                if (!(var8 instanceof class_1657)) {
                                    var10 = -1301765901;
                                    continue block15;
                                }
                                var9 = (class_1657)var8;
                                if (!this.hm.ax()) continue block13;
                                var10 = -1588766845;
                                block16: while (true) {
                                    switch (((var10 ^ 77168819) + 1165379379 ^ 1281215759) - 1541245692 - 107942598 ^ 1679885140) {
                                        default: {
                                            if (!this.xd.ax() || var5 == null || !var5.vo(var9)) break block6;
                                            continue block13;
                                        }
                                        case 552285950: {
                                            if (this.vh.ax() && var9.method_5667().equals(this.mc.field_1724.method_5667())) ** break;
                                            var10 = 696087887;
                                            continue block16;
                                        }
                                    }
                                    break;
                                }
                            }
                        }
                        var10 = -1116209499;
                    }
                }
                var10 = 2077754944;
            }
            break;
        }
    }

    @EventHandler
    public void g(HudRenderEvent var1) {
        int var22 = -1054796080;
        var22 = this.mc.field_1687 != null && this.mc.field_1724 != null && !this.ys.isEmpty() ? -404924594 : 1290164268;
        switch (((var22 ^ 0x64F9C2A) + 1509555619 ^ 0x6D5BEF56 ^ 0x2C2A81DD) - 1514254566 - 30791324) {
            case -1984223328: {
                return;
            }
        }
        class_332 var2 = var1.sqx;
        float var3 = var1.qtc;
        class_243 var4 = this.mc.field_1773.method_19418().method_71156();
        Iterator<class_1297> var5 = this.ys.iterator();
        block9: while (true) {
            var22 = -1472649677;
            while (true) {
                switch (var22 + 1711458180 - 349354486 + 1586408238 + 937544127 - 1516914245 ^ 0x363F2633) {
                    default: {
                        return;
                    }
                    case 55592026: 
                }
                if (var5.hasNext()) {
                    double cdz;
                    double cdy;
                    class_1297 var6 = var5.next();
                    double cdx = var6.method_23317() - var4.field_1352;
                    double cdistSq = cdx * cdx + (cdy = var6.method_23318() - var4.field_1351) * cdy + (cdz = var6.method_23321() - var4.field_1350) * cdz;
                    if (cdistSq > 16384.0) {
                        var22 = -1840242314;
                        continue;
                    }
                    double var7 = class_3532.method_16436((double)var3, (double)var6.field_6038, (double)var6.method_23317());
                    double var9 = class_3532.method_16436((double)var3, (double)var6.field_5971, (double)var6.method_23318());
                    double var11 = class_3532.method_16436((double)var3, (double)var6.field_5989, (double)var6.method_23321());
                    double var13 = var9 + (double)var6.method_17682() + (var6 instanceof class_1542 ? 0.25 : 0.5);
                    Vector3f var15 = RenderState.myky(var7, var13, var11);
                    if (var15 == null) continue block9;
                    double var16 = Math.sqrt((var7 - var4.field_1352) * (var7 - var4.field_1352) + (var13 - var4.field_1351) * (var13 - var4.field_1351) + (var11 - var4.field_1350) * (var11 - var4.field_1350));
                    float var18 = (float)class_3532.method_15350((double)(1.0 - var16 * 0.01), (double)0.5, (double)2.147483647E9);
                    float var19 = (float)this.y.apn() * var18;
                    if (var6 instanceof class_1657) {
                        class_1657 var20 = (class_1657)var6;
                        this.ys(var2, var20, var15.x, var15.y, var19);
                        var22 = -1840242314;
                    } else {
                        var22 = 87094456;
                    }
                    while (true) {
                        switch (((var22 + 1310834724 + 1329793095 ^ 0x68D56C0F) + 30455071 ^ 0x7BF29C8C) + 100946873) {
                            default: {
                                if (!(var6 instanceof class_1542)) break;
                                class_1542 var21 = (class_1542)var6;
                                this.b(var2, var21, var15.x, var15.y, var19);
                                break;
                            }
                            case 952433466: {
                                continue block9;
                            }
                        }
                        var22 = -1840242314;
                    }
                }
                var22 = 1734090234;
            }
            break;
        }
    }

    private static double ntm(float var0, float var1, double var2) {
        return var2;
    }

    /*
     * Unable to fully structure code
     */
    public void ys(class_332 var1, class_1657 var2, float var3, float var4, float var5) {
        block131: {
            block129: {
                block130: {
                    var42 = 1268802744;
                    var6 = (Friends)KryptonClient.euq.xp().is(Friends.class);
                    var7 = var6 != null && var6.vo(var2) != false;
                    var8 = (NameProtect)KryptonClient.euq.xp().is(NameProtect.class);
                    var9 = var8 != null && var8.isEnabled() != false && var2 == this.mc.field_1724 ? var8.bw() : var2.method_5477().getString();
                    var10 = var2.method_6067();
                    var11 = var2.method_6032() + var10;
                    var12 = var2.method_6063() + var10;
                    var13 = var12 > 0.0f ? var11 / var12 : 0.0f;
                    var14 = Math.round(var11);
                    if (var13 <= 0.33f) {
                        var10000 = -43691;
                    } else {
                        var42 = 1565920401;
                        block78: while (true) {
                            switch (((var42 - 724782665 ^ 34685459) + 441741189 ^ 676763486 ^ 15843225) - 1412621734) {
                                case 234642817: {
                                    if (var13 <= 0.66f) {
                                        var10000 = -17613;
                                        break block78;
                                    }
                                    var42 = -1753061121;
                                    continue block78;
                                }
                                default: {
                                    var10000 = -11141291;
                                    break block78;
                                }
                            }
                            break;
                        }
                    }
                    var15 = var10000;
                    var16 = this.ic.ax() != false ? String.valueOf(var14) : "";
                    var17 = "";
                    var18 = -11141291;
                    if (!this.vlz.ax()) break block129;
                    if (this.mc.method_1562() == null) break block130;
                    var19 = this.mc.method_1562().method_2871(var2.method_5667());
                    var39 = var20 = var19 != null ? var19.method_2959() : 0;
                    var129 = new StringBuilder().append(var39);
                    var10001 = 0;
                    var10002 = new StringBuilder("\u6c75\u7275");
                    break block131;
                }
                var42 = -1158027735;
                switch ((var42 - 657277588 ^ 906256499 ^ 1626761695 ^ 692500031) + 341673369 - 1206661430) {
                    case -1895325935: {
                        var46 = "";
                        if (this.pm.ax()) {
                            var40 = var51 = (double)Math.round((double)var2.method_5739((class_1297)this.mc.field_1724) * 10.0) / 10.0;
                            var46 = var40 + "m";
                        }
                        Objects.requireNonNull(this.mc.field_1772);
                        var52 = 9;
                        var21 = this.mc.field_1772.method_1727(var9);
                        var22 = 0;
                        if (!var16.isEmpty()) {
                            var22 += this.mc.field_1772.method_1727(var16);
                        }
                        var42 = 1578668621;
                        while (true) {
                            switch ((var42 - 240435276 ^ 629485137 ^ 867398882) + 1430773438 + 357110665 ^ 846297847) {
                                default: {
                                    if (var17.isEmpty()) ** GOTO lbl178
                                    var10000 = var22;
                                    if (var22 <= 0) ** GOTO lbl62
                                    var10001 = 4;
                                    ** GOTO lbl90
lbl62:
                                    // 1 sources

                                    var42 = -1460722213;
                                    break;
                                }
                                case 433628618: {
                                    if (var46.isEmpty()) ** GOTO lbl180
                                    var10000 = var22;
                                    if (var22 <= 0) ** GOTO lbl70
                                    var10001 = 4;
                                    ** GOTO lbl88
lbl70:
                                    // 1 sources

                                    var42 = 835519369;
                                    break;
                                }
                                case 1026349430: {
                                    var10000 = 4 + var21;
                                    if (var22 <= 0) ** GOTO lbl77
                                    var10001 = 4 + var22;
                                    ** GOTO lbl92
lbl77:
                                    // 1 sources

                                    var42 = 883971308;
                                }
                            }
                            switch ((var42 + 433923639 + 1623799585 ^ 16970503 ^ 605571946) - 762893770 ^ 857647733) {
                                case -368521247: {
                                    var10001 = 0;
                                    ** GOTO lbl90
                                }
                                case 1760536759: {
                                    var10001 = 0;
                                    break;
                                }
                                default: {
                                    var10001 = 0;
                                    ** GOTO lbl92
                                }
                            }
lbl88:
                            // 2 sources

                            var42 = 545650437;
                            ** GOTO lbl93
lbl90:
                            // 2 sources

                            var42 = 1824538515;
                            ** GOTO lbl93
lbl92:
                            // 2 sources

                            var42 = 1483203287;
lbl93:
                            // 3 sources

                            switch ((var42 - 791331292 - 2138972630 - 1917884007 ^ 273125319) + 660740575 ^ 1773808099) {
                                default: {
                                    var22 = var10000 + var10001 + this.mc.field_1772.method_1727(var17);
                                    break;
                                }
                                case 657860795: {
                                    var23 = var10000 + var10001 + 4;
                                    var24 = 4 + var52 + 4;
                                    var25 = var24 + (this.ic.ax() != false ? 3 : 0);
                                    var26 = var1.method_51448();
                                    var26.pushMatrix();
                                    var26.translate(var3, var4);
                                    var26.scale(var5, var5);
                                    var26.translate(-var3, -var4);
                                    var27 = (double)var3 - (double)var23 / 2.0;
                                    var29 = var4 - (float)var25;
                                    GlBatch.amr(var1, NameTags.p, NameTags.ntm(var3, var5, var27 + 1.0), NameTags.ntm(var4, var5, var29 + 1.0), NameTags.ntm(var3, var5, var27 + (double)var23 + 1.0), NameTags.ntm(var4, var5, var29 + (double)var25 + 1.0), 3.0 * (double)var5);
                                    GlBatch.amr(var1, NameTags.f, NameTags.ntm(var3, var5, var27), NameTags.ntm(var4, var5, var29), NameTags.ntm(var3, var5, var27 + (double)var23), NameTags.ntm(var4, var5, var29 + (double)var25), 3.0 * (double)var5);
                                    GlBatch.rty(var1, NameTags.qi, NameTags.ntm(var3, var5, var27), NameTags.ntm(var4, var5, var29), NameTags.ntm(var3, var5, var27 + (double)var23), NameTags.ntm(var4, var5, var29 + (double)var25), 3.0 * (double)var5, 3.0 * (double)var5, 3.0 * (double)var5, 3.0 * (double)var5, var5);
                                    var31 = (int)var29 + 4;
                                    var32 = (int)var27 + 4;
                                    var1.method_51433(this.mc.field_1772, var9, var32, var31, var7 != false ? -16725761 : -1513240, true);
                                    var33 = (int)var27 + var23 - 4;
                                    if (!var46.isEmpty()) {
                                        var34 = this.mc.field_1772.method_1727(var46);
                                        var1.method_51433(this.mc.field_1772, var46, var33 -= var34, var31, -6250336, true);
                                        var33 -= 4;
                                    }
                                    var42 = 282589154;
                                    block80: while (true) {
                                        switch ((var42 - 1583567313 + 75448395 ^ 2140557982) + 309895133 + 164364555 ^ 984552967) {
                                            case -2093592833: {
                                                if (this.c.ax()) {
                                                    this.n(var1, var2, var3, (int)var29);
                                                }
                                                var42 = -132979474;
                                                continue block80;
                                            }
                                            case -950913831: {
                                                var26.popMatrix();
                                                return;
                                            }
                                            default: {
                                                if (this.ic.ax()) {
                                                    var87 = (int)var27 + 2;
                                                    var35 = (int)var29 + var24;
                                                    var36 = var23 - 4;
                                                    if (var13 <= 0.33f) {
                                                        var131 = new KryptonColor(255, 85, 85, 200);
                                                    } else {
                                                        var42 = 1484650416;
                                                        block81: while (true) {
                                                            switch (var42 - 654327725 + 2093878037 - 738617331 - 19118044 + 537087941 + 1090262311) {
                                                                default: {
                                                                    if (var13 <= 0.66f) {
                                                                        var131 = new KryptonColor(255, 187, 51, 200);
                                                                        break block81;
                                                                    }
                                                                    var42 = -218888854;
                                                                    continue block81;
                                                                }
                                                                case 2090276335: {
                                                                    var131 = new KryptonColor(85, 255, 85, 200);
                                                                    break block81;
                                                                }
                                                            }
                                                            break;
                                                        }
                                                    }
                                                    var37 = var131;
                                                    GlBatch.amr(var1, NameTags.n, NameTags.ntm(var3, var5, var87), NameTags.ntm(var4, var5, var35), NameTags.ntm(var3, var5, var87 + var36), NameTags.ntm(var4, var5, var35 + 2), var5);
                                                    var38 = (int)((float)var36 * Math.min(1.0f, var13));
                                                    if (var38 > 1) {
                                                        GlBatch.amr(var1, var37, NameTags.ntm(var3, var5, var87), NameTags.ntm(var4, var5, var35), NameTags.ntm(var3, var5, var87 + var38), NameTags.ntm(var4, var5, var35 + 2), var5);
                                                    }
                                                }
                                                var42 = 1017576468;
                                                continue block80;
                                            }
                                            case -553303123: {
                                                if (!var17.isEmpty()) {
                                                    var86 = this.mc.field_1772.method_1727(var17);
                                                    var1.method_51433(this.mc.field_1772, var17, var33 -= var86, var31, var18, true);
                                                    var33 -= 4;
                                                }
                                                var42 = 598055859;
                                                continue block80;
                                            }
                                            case -399282276: 
                                        }
                                        if (!var16.isEmpty()) {
                                            var85 = this.mc.field_1772.method_1727(var16);
                                            var1.method_51433(this.mc.field_1772, var16, var33 -= var85, var31, var15, true);
                                        }
                                        var42 = 166395417;
                                    }
                                }
                                case 2123637993: {
                                    var22 = var10000 + var10001 + this.mc.field_1772.method_1727(var46);
                                    ** GOTO lbl180
                                }
                            }
lbl178:
                            // 2 sources

                            var42 = -444369263;
                            continue;
lbl180:
                            // 2 sources

                            var42 = -1051743275;
                        }
                    }
                }
                var45 = null;
                var104 = var20 = var45 != null ? var45.method_2959() : 0;
                var129 = new StringBuilder().append(var104);
                var10001 = 0;
                var10002 = new StringBuilder("\u6c75\u7275");
                break block131;
            }
            var42 = -464504879;
            switch ((var42 - 657277588 ^ 906256499 ^ 1626761695 ^ 692500031) + 341673369 - 1206661430) {
                case -1895325935: {
                    var50 = "";
                    if (this.pm.ax()) {
                        var108 = var55 = (double)Math.round((double)var2.method_5739((class_1297)this.mc.field_1724) * 10.0) / 10.0;
                        var50 = var108 + "m";
                    }
                    Objects.requireNonNull(this.mc.field_1772);
                    var56 = 9;
                    var58 = this.mc.field_1772.method_1727(var9);
                    var60 = 0;
                    if (!var16.isEmpty()) {
                        var60 += this.mc.field_1772.method_1727(var16);
                    }
                    var42 = 1578668621;
                    while (true) {
                        switch ((var42 - 240435276 ^ 629485137 ^ 867398882) + 1430773438 + 357110665 ^ 846297847) {
                            default: {
                                if (var17.isEmpty()) ** GOTO lbl328
                                var10000 = var60;
                                if (var60 <= 0) ** GOTO lbl212
                                var10001 = 4;
                                ** GOTO lbl240
lbl212:
                                // 1 sources

                                var42 = -1460722213;
                                break;
                            }
                            case 433628618: {
                                if (var50.isEmpty()) ** GOTO lbl330
                                var10000 = var60;
                                if (var60 <= 0) ** GOTO lbl220
                                var10001 = 4;
                                ** GOTO lbl238
lbl220:
                                // 1 sources

                                var42 = 835519369;
                                break;
                            }
                            case 1026349430: {
                                var10000 = 4 + var58;
                                if (var60 <= 0) ** GOTO lbl227
                                var10001 = 4 + var60;
                                ** GOTO lbl242
lbl227:
                                // 1 sources

                                var42 = 883971308;
                            }
                        }
                        switch ((var42 + 433923639 + 1623799585 ^ 16970503 ^ 605571946) - 762893770 ^ 857647733) {
                            case -368521247: {
                                var10001 = 0;
                                ** GOTO lbl240
                            }
                            case 1760536759: {
                                var10001 = 0;
                                break;
                            }
                            default: {
                                var10001 = 0;
                                ** GOTO lbl242
                            }
                        }
lbl238:
                        // 2 sources

                        var42 = 545650437;
                        ** GOTO lbl243
lbl240:
                        // 2 sources

                        var42 = 1824538515;
                        ** GOTO lbl243
lbl242:
                        // 2 sources

                        var42 = 1483203287;
lbl243:
                        // 3 sources

                        switch ((var42 - 791331292 - 2138972630 - 1917884007 ^ 273125319) + 660740575 ^ 1773808099) {
                            default: {
                                var60 = var10000 + var10001 + this.mc.field_1772.method_1727(var17);
                                break;
                            }
                            case 657860795: {
                                var62 = var10000 + var10001 + 4;
                                var64 = 4 + var56 + 4;
                                var66 = var64 + (this.ic.ax() != false ? 3 : 0);
                                var68 = var1.method_51448();
                                var68.pushMatrix();
                                var68.translate(var3, var4);
                                var68.scale(var5, var5);
                                var68.translate(-var3, -var4);
                                var70 = (double)var3 - (double)var62 / 2.0;
                                var72 = var4 - (float)var66;
                                GlBatch.amr(var1, NameTags.p, NameTags.ntm(var3, var5, var70 + 1.0), NameTags.ntm(var4, var5, var72 + 1.0), NameTags.ntm(var3, var5, var70 + (double)var62 + 1.0), NameTags.ntm(var4, var5, var72 + (double)var66 + 1.0), 3.0 * (double)var5);
                                GlBatch.amr(var1, NameTags.f, NameTags.ntm(var3, var5, var70), NameTags.ntm(var4, var5, var72), NameTags.ntm(var3, var5, var70 + (double)var62), NameTags.ntm(var4, var5, var72 + (double)var66), 3.0 * (double)var5);
                                GlBatch.rty(var1, NameTags.qi, NameTags.ntm(var3, var5, var70), NameTags.ntm(var4, var5, var72), NameTags.ntm(var3, var5, var70 + (double)var62), NameTags.ntm(var4, var5, var72 + (double)var66), 3.0 * (double)var5, 3.0 * (double)var5, 3.0 * (double)var5, 3.0 * (double)var5, var5);
                                var74 = (int)var72 + 4;
                                var76 = (int)var70 + 4;
                                var1.method_51433(this.mc.field_1772, var9, var76, var74, var7 != false ? -16725761 : -1513240, true);
                                var82 = (int)var70 + var62 - 4;
                                if (!var50.isEmpty()) {
                                    var92 = this.mc.field_1772.method_1727(var50);
                                    var1.method_51433(this.mc.field_1772, var50, var82 -= var92, var74, -6250336, true);
                                    var82 -= 4;
                                }
                                var42 = 282589154;
                                block83: while (true) {
                                    switch ((var42 - 1583567313 + 75448395 ^ 2140557982) + 309895133 + 164364555 ^ 984552967) {
                                        case -2093592833: {
                                            if (this.c.ax()) {
                                                this.n(var1, var2, var3, (int)var72);
                                            }
                                            var42 = -132979474;
                                            continue block83;
                                        }
                                        case -950913831: {
                                            var68.popMatrix();
                                            return;
                                        }
                                        default: {
                                            if (this.ic.ax()) {
                                                var95 = (int)var70 + 2;
                                                var97 = (int)var72 + var64;
                                                var99 = var62 - 4;
                                                if (var13 <= 0.33f) {
                                                    var135 = new KryptonColor(255, 85, 85, 200);
                                                } else {
                                                    var42 = 1484650416;
                                                    block84: while (true) {
                                                        switch (var42 - 654327725 + 2093878037 - 738617331 - 19118044 + 537087941 + 1090262311) {
                                                            default: {
                                                                if (var13 <= 0.66f) {
                                                                    var135 = new KryptonColor(255, 187, 51, 200);
                                                                    break block84;
                                                                }
                                                                var42 = -218888854;
                                                                continue block84;
                                                            }
                                                            case 2090276335: {
                                                                var135 = new KryptonColor(85, 255, 85, 200);
                                                                break block84;
                                                            }
                                                        }
                                                        break;
                                                    }
                                                }
                                                var101 = var135;
                                                GlBatch.amr(var1, NameTags.n, NameTags.ntm(var3, var5, var95), NameTags.ntm(var4, var5, var97), NameTags.ntm(var3, var5, var95 + var99), NameTags.ntm(var4, var5, var97 + 2), var5);
                                                var103 = (int)((float)var99 * Math.min(1.0f, var13));
                                                if (var103 > 1) {
                                                    GlBatch.amr(var1, var101, NameTags.ntm(var3, var5, var95), NameTags.ntm(var4, var5, var97), NameTags.ntm(var3, var5, var95 + var103), NameTags.ntm(var4, var5, var97 + 2), var5);
                                                }
                                            }
                                            var42 = 1017576468;
                                            continue block83;
                                        }
                                        case -553303123: {
                                            if (!var17.isEmpty()) {
                                                var94 = this.mc.field_1772.method_1727(var17);
                                                var1.method_51433(this.mc.field_1772, var17, var82 -= var94, var74, var18, true);
                                                var82 -= 4;
                                            }
                                            var42 = 598055859;
                                            continue block83;
                                        }
                                        case -399282276: 
                                    }
                                    if (!var16.isEmpty()) {
                                        var93 = this.mc.field_1772.method_1727(var16);
                                        var1.method_51433(this.mc.field_1772, var16, var82 -= var93, var74, var15, true);
                                    }
                                    var42 = 166395417;
                                }
                            }
                            case 2123637993: {
                                var60 = var10000 + var10001 + this.mc.field_1772.method_1727(var50);
                                ** GOTO lbl330
                            }
                        }
lbl328:
                        // 2 sources

                        var42 = -444369263;
                        continue;
lbl330:
                        // 2 sources

                        var42 = -1051743275;
                    }
                }
            }
            var47 = null;
            var105 = var20 = var47 != null ? var47.method_2959() : 0;
            var129 = new StringBuilder().append(var105);
            var10001 = 0;
            var10002 = new StringBuilder("\u6c75\u7275");
        }
        while (true) {
            block132: {
                if (var10001 < 2) break block132;
                var17 = var129.append(var10002.toString()).toString();
                if (var20 < 100) {
                    var18 = -11141291;
                    var42 = -464504879;
                } else {
                    var42 = -937055335;
                    block86: while (true) {
                        switch ((var42 - 707237479 - 1094097658 - 2060078799 ^ 1295978190) - 623042402 + 1167317627) {
                            default: {
                                if (var20 < 200) {
                                    var18 = -17613;
                                    var42 = -464504879;
                                    break block86;
                                }
                                var42 = -521459896;
                                continue block86;
                            }
                            case -663837457: {
                                var18 = -43691;
                                var42 = -464504879;
                                break block86;
                            }
                        }
                        break;
                    }
                }
                switch ((var42 - 657277588 ^ 906256499 ^ 1626761695 ^ 692500031) + 341673369 - 1206661430) {
                    case -1895325935: {
                        var49 = "";
                        if (this.pm.ax()) {
                            var107 = var53 = (double)Math.round((double)var2.method_5739((class_1297)this.mc.field_1724) * 10.0) / 10.0;
                            var49 = var107 + "m";
                        }
                        Objects.requireNonNull(this.mc.field_1772);
                        var54 = 9;
                        var57 = this.mc.field_1772.method_1727(var9);
                        var59 = 0;
                        if (!var16.isEmpty()) {
                            var59 += this.mc.field_1772.method_1727(var16);
                        }
                        var42 = 1578668621;
                        while (true) {
                            switch ((var42 - 240435276 ^ 629485137 ^ 867398882) + 1430773438 + 357110665 ^ 846297847) {
                                default: {
                                    if (var17.isEmpty()) ** GOTO lbl497
                                    var10000 = var59;
                                    if (var59 <= 0) ** GOTO lbl381
                                    var10001 = 4;
                                    ** GOTO lbl409
lbl381:
                                    // 1 sources

                                    var42 = -1460722213;
                                    break;
                                }
                                case 433628618: {
                                    if (var49.isEmpty()) ** GOTO lbl499
                                    var10000 = var59;
                                    if (var59 <= 0) ** GOTO lbl389
                                    var10001 = 4;
                                    ** GOTO lbl407
lbl389:
                                    // 1 sources

                                    var42 = 835519369;
                                    break;
                                }
                                case 1026349430: {
                                    var10000 = 4 + var57;
                                    if (var59 <= 0) ** GOTO lbl396
                                    var10001 = 4 + var59;
                                    ** GOTO lbl411
lbl396:
                                    // 1 sources

                                    var42 = 883971308;
                                }
                            }
                            switch ((var42 + 433923639 + 1623799585 ^ 16970503 ^ 605571946) - 762893770 ^ 857647733) {
                                case -368521247: {
                                    var10001 = 0;
                                    ** GOTO lbl409
                                }
                                case 1760536759: {
                                    var10001 = 0;
                                    break;
                                }
                                default: {
                                    var10001 = 0;
                                    ** GOTO lbl411
                                }
                            }
lbl407:
                            // 2 sources

                            var42 = 545650437;
                            ** GOTO lbl412
lbl409:
                            // 2 sources

                            var42 = 1824538515;
                            ** GOTO lbl412
lbl411:
                            // 2 sources

                            var42 = 1483203287;
lbl412:
                            // 3 sources

                            switch ((var42 - 791331292 - 2138972630 - 1917884007 ^ 273125319) + 660740575 ^ 1773808099) {
                                default: {
                                    var59 = var10000 + var10001 + this.mc.field_1772.method_1727(var17);
                                    break;
                                }
                                case 657860795: {
                                    var61 = var10000 + var10001 + 4;
                                    var63 = 4 + var54 + 4;
                                    var65 = var63 + (this.ic.ax() != false ? 3 : 0);
                                    var67 = var1.method_51448();
                                    var67.pushMatrix();
                                    var67.translate(var3, var4);
                                    var67.scale(var5, var5);
                                    var67.translate(-var3, -var4);
                                    var69 = (double)var3 - (double)var61 / 2.0;
                                    var71 = var4 - (float)var65;
                                    GlBatch.amr(var1, NameTags.p, NameTags.ntm(var3, var5, var69 + 1.0), NameTags.ntm(var4, var5, var71 + 1.0), NameTags.ntm(var3, var5, var69 + (double)var61 + 1.0), NameTags.ntm(var4, var5, var71 + (double)var65 + 1.0), 3.0 * (double)var5);
                                    GlBatch.amr(var1, NameTags.f, NameTags.ntm(var3, var5, var69), NameTags.ntm(var4, var5, var71), NameTags.ntm(var3, var5, var69 + (double)var61), NameTags.ntm(var4, var5, var71 + (double)var65), 3.0 * (double)var5);
                                    GlBatch.rty(var1, NameTags.qi, NameTags.ntm(var3, var5, var69), NameTags.ntm(var4, var5, var71), NameTags.ntm(var3, var5, var69 + (double)var61), NameTags.ntm(var4, var5, var71 + (double)var65), 3.0 * (double)var5, 3.0 * (double)var5, 3.0 * (double)var5, 3.0 * (double)var5, var5);
                                    var73 = (int)var71 + 4;
                                    var75 = (int)var69 + 4;
                                    var1.method_51433(this.mc.field_1772, var9, var75, var73, var7 != false ? -16725761 : -1513240, true);
                                    var79 = (int)var69 + var61 - 4;
                                    if (!var49.isEmpty()) {
                                        var88 = this.mc.field_1772.method_1727(var49);
                                        var1.method_51433(this.mc.field_1772, var49, var79 -= var88, var73, -6250336, true);
                                        var79 -= 4;
                                    }
                                    var42 = 282589154;
                                    block88: while (true) {
                                        switch ((var42 - 1583567313 + 75448395 ^ 2140557982) + 309895133 + 164364555 ^ 984552967) {
                                            case -2093592833: {
                                                if (this.c.ax()) {
                                                    this.n(var1, var2, var3, (int)var71);
                                                }
                                                var42 = -132979474;
                                                continue block88;
                                            }
                                            case -950913831: {
                                                var67.popMatrix();
                                                return;
                                            }
                                            default: {
                                                if (this.ic.ax()) {
                                                    var91 = (int)var69 + 2;
                                                    var96 = (int)var71 + var63;
                                                    var98 = var61 - 4;
                                                    if (var13 <= 0.33f) {
                                                        var133 = new KryptonColor(255, 85, 85, 200);
                                                    } else {
                                                        var42 = 1484650416;
                                                        block89: while (true) {
                                                            switch (var42 - 654327725 + 2093878037 - 738617331 - 19118044 + 537087941 + 1090262311) {
                                                                default: {
                                                                    if (var13 <= 0.66f) {
                                                                        var133 = new KryptonColor(255, 187, 51, 200);
                                                                        break block89;
                                                                    }
                                                                    var42 = -218888854;
                                                                    continue block89;
                                                                }
                                                                case 2090276335: {
                                                                    var133 = new KryptonColor(85, 255, 85, 200);
                                                                    break block89;
                                                                }
                                                            }
                                                            break;
                                                        }
                                                    }
                                                    var100 = var133;
                                                    GlBatch.amr(var1, NameTags.n, NameTags.ntm(var3, var5, var91), NameTags.ntm(var4, var5, var96), NameTags.ntm(var3, var5, var91 + var98), NameTags.ntm(var4, var5, var96 + 2), var5);
                                                    var102 = (int)((float)var98 * Math.min(1.0f, var13));
                                                    if (var102 > 1) {
                                                        GlBatch.amr(var1, var100, NameTags.ntm(var3, var5, var91), NameTags.ntm(var4, var5, var96), NameTags.ntm(var3, var5, var91 + var102), NameTags.ntm(var4, var5, var96 + 2), var5);
                                                    }
                                                }
                                                var42 = 1017576468;
                                                continue block88;
                                            }
                                            case -553303123: {
                                                if (!var17.isEmpty()) {
                                                    var90 = this.mc.field_1772.method_1727(var17);
                                                    var1.method_51433(this.mc.field_1772, var17, var79 -= var90, var73, var18, true);
                                                    var79 -= 4;
                                                }
                                                var42 = 598055859;
                                                continue block88;
                                            }
                                            case -399282276: 
                                        }
                                        if (!var16.isEmpty()) {
                                            var89 = this.mc.field_1772.method_1727(var16);
                                            var1.method_51433(this.mc.field_1772, var16, var79 -= var89, var73, var15, true);
                                        }
                                        var42 = 166395417;
                                    }
                                }
                                case 2123637993: {
                                    var59 = var10000 + var10001 + this.mc.field_1772.method_1727(var49);
                                    ** GOTO lbl499
                                }
                            }
lbl497:
                            // 2 sources

                            var42 = -444369263;
                            continue;
lbl499:
                            // 2 sources

                            var42 = -1051743275;
                        }
                    }
                }
                var48 = null;
                var106 = var20 = var48 != null ? var48.method_2959() : 0;
                var129 = new StringBuilder().append(var106);
                var10001 = 0;
                var10002 = new StringBuilder("\u6c75\u7275");
                continue;
            }
            var141 = var10002.charAt(var10001) + 139;
            var144 = (char)((((((var141 & 65520) >> 4 | var141 << 12) & 65520) >> 4 | ((var141 & 65520) >> 4 | var141 << 12) << 12) - 0 & 0) >> 16 | ((((var141 & 65520) >> 4 | var141 << 12) & 65520) >> 4 | ((var141 & 65520) >> 4 | var141 << 12) << 12) - 0 << 0);
            var10002.setCharAt(var10001, (char)((((((var141 & 65520) >> 4 | var141 << 12) & 65520) >> 4 | ((var141 & 65520) >> 4 | var141 << 12) << 12) - 0 & 0) >> 16 | ((((var141 & 65520) >> 4 | var141 << 12) & 65520) >> 4 | ((var141 & 65520) >> 4 | var141 << 12) << 12) - 0 << 0));
            ++var10001;
        }
    }

    public void n(class_332 var1, class_1657 var2, float var3, int var4) {
        int var16 = 763133302;
        class_1799[] var5 = new class_1799[]{var2.method_6047(), var2.method_6118(class_1304.field_6169), var2.method_6118(class_1304.field_6174), var2.method_6118(class_1304.field_6172), var2.method_6118(class_1304.field_6166), var2.method_6079()};
        int var6 = 0;
        class_1799[] var7 = var5;
        int var8 = var7.length;
        int var9 = 0;
        block10: while (true) {
            var16 = 653262342;
            block11: while (true) {
                switch ((var16 + 66783313 - 1346747852 - 1188348575 ^ 0x16D3DD2B) + 2042325063 ^ 0x12F3E0D2) {
                    default: {
                        if (var6 == 0) {
                            return;
                        }
                        var16 = -299409321;
                        continue block11;
                    }
                    case -713261681: {
                        int var17 = 16;
                        int var18 = 2;
                        var9 = var6 * var17 + (var6 - 1) * var18;
                        int var20 = (int)(var3 - (float)var9 / 2.0f);
                        int var11 = var4 - var17 - 2;
                        class_1799[] var12 = var5;
                        int var13 = var12.length;
                        int var14 = 0;
                        block12: while (true) {
                            var16 = 851088208;
                            while (true) {
                                switch (((var16 - 1423863347 ^ 0x744B740E) + 1969436910 ^ 0x2B79313B) + 519210967 - 1450668287) {
                                    case -2108046810: {
                                        return;
                                    }
                                }
                                if (var14 < var13) {
                                    class_1799 var15 = var12[var14];
                                    var16 = var15.method_7960() ? 1928560334 : 715950028;
                                    block14: while (true) {
                                        switch ((var16 - 1240600591 ^ 0x139DBC7C) + 2051863721 - 309170512 + 690500477 - 1854511715) {
                                            case 363186228: {
                                                var1.method_51427(var15, var20, var11);
                                                var1.method_51431(this.mc.field_1772, var15, var20, var11);
                                                var20 += var17 + var18;
                                                var16 = 1928560334;
                                                continue block14;
                                            }
                                        }
                                        break;
                                    }
                                    ++var14;
                                    continue block12;
                                }
                                var16 = -1108507716;
                            }
                            break;
                        }
                    }
                    case -330489380: 
                }
                if (var9 < var8) {
                    class_1799 var10 = var7[var9];
                    if (!var10.method_7960()) {
                        ++var6;
                    }
                    ++var9;
                    continue block10;
                }
                var16 = -1290412563;
            }
            break;
        }
    }

    public void b(class_332 var1, class_1542 var2, float var3, float var4, float var5) {
        class_1799 var6 = var2.method_6983();
        if (!var6.method_7960()) {
            String var10000;
            String var7 = var6.method_7964().getString();
            if (var6.method_7947() > 1) {
                int var21 = var6.method_7947();
                var10000 = "x" + var21;
            } else {
                var10000 = "";
            }
            String var8 = var10000;
            int var9 = this.mc.field_1772.method_1727(var7);
            int var10 = var8.isEmpty() ? 0 : 4 + this.mc.field_1772.method_1727(var8);
            int var11 = 4 + var9 + (var10 > 0 ? var10 : 0) + 4;
            Objects.requireNonNull(this.mc.field_1772);
            int var12 = 17;
            Matrix3x2fStack var13 = var1.method_51448();
            var13.pushMatrix();
            var13.translate(var3, var4);
            var13.scale(var5, var5);
            var13.translate(-var3, -var4);
            double var14 = (double)var3 - (double)var11 / 2.0;
            double var16 = var4 - (float)var12;
            GlBatch.amr(var1, p, NameTags.ntm(var3, var5, var14 + 1.0), NameTags.ntm(var4, var5, var16 + 1.0), NameTags.ntm(var3, var5, var14 + (double)var11 + 1.0), NameTags.ntm(var4, var5, var16 + (double)var12 + 1.0), 3.0 * (double)var5);
            GlBatch.amr(var1, f, NameTags.ntm(var3, var5, var14), NameTags.ntm(var4, var5, var16), NameTags.ntm(var3, var5, var14 + (double)var11), NameTags.ntm(var4, var5, var16 + (double)var12), 3.0 * (double)var5);
            GlBatch.rty(var1, qi, NameTags.ntm(var3, var5, var14), NameTags.ntm(var4, var5, var16), NameTags.ntm(var3, var5, var14 + (double)var11), NameTags.ntm(var4, var5, var16 + (double)var12), 3.0 * (double)var5, 3.0 * (double)var5, 3.0 * (double)var5, 3.0 * (double)var5, var5);
            int var18 = (int)var16 + 4;
            int var19 = (int)var14 + 4;
            var1.method_51433(this.mc.field_1772, var7, var19, var18, -1513240, true);
            if (!var8.isEmpty()) {
                int var20 = (int)var14 + var11 - 4 - this.mc.field_1772.method_1727(var8);
                var1.method_51433(this.mc.field_1772, var8, var20, var18, -1525469, true);
            }
            var13.popMatrix();
        }
    }

    private static /* synthetic */ double lambda$gd$0(class_243 var2, class_1297 var1x) {
        return -var1x.method_5707(var2);
    }
}

