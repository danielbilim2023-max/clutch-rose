/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1044
 *  net.minecraft.class_1047
 *  net.minecraft.class_1058
 *  net.minecraft.class_10799
 *  net.minecraft.class_1109
 *  net.minecraft.class_1113
 *  net.minecraft.class_1291
 *  net.minecraft.class_1293
 *  net.minecraft.class_1297
 *  net.minecraft.class_1657
 *  net.minecraft.class_1799
 *  net.minecraft.class_243
 *  net.minecraft.class_2561
 *  net.minecraft.class_2960
 *  net.minecraft.class_332
 *  net.minecraft.class_3414
 *  net.minecraft.class_3417
 *  net.minecraft.class_4722
 *  net.minecraft.class_4730
 *  net.minecraft.class_640
 *  org.joml.Matrix3x2fStack
 *  org.lwjgl.glfw.GLFW
 */
package kr;

import java.lang.invoke.LambdaMetafactory;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.UUID;
import java.util.function.BiConsumer;
import java.util.function.Function;
import kr.BooleanSetting;
import kr.BoundsSetting;
import kr.ClientTickEvent;
import kr.ColorSetting;
import kr.ColorUtil;
import kr.DrawHelper;
import kr.EnumSetting;
import kr.EventHandler;
import kr.FontBaker;
import kr.FontRenderer;
import kr.GlBatch;
import kr.HudCorner;
import kr.HudEntry;
import kr.HudRegistry;
import kr.HudRenderEvent;
import kr.HudSortMode;
import kr.KryptonClient;
import kr.KryptonColor;
import kr.MathUtil;
import kr.Module;
import kr.ModuleCategory;
import kr.MouseEvent;
import kr.NotificationType;
import kr.NumberSetting;
import kr.PlayerHudData;
import kr.RenderState;
import kr.Setting;
import kr.Vec2;
import net.minecraft.class_1044;
import net.minecraft.class_1047;
import net.minecraft.class_1058;
import net.minecraft.class_10799;
import net.minecraft.class_1109;
import net.minecraft.class_1113;
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_4722;
import net.minecraft.class_4730;
import net.minecraft.class_640;
import org.joml.Matrix3x2fStack;
import org.lwjgl.glfw.GLFW;

public class Hud
extends Module {
    public static String uod;
    public static SimpleDateFormat zb;
    public static int loz;
    private static final Set<String> loggedEffectTex;
    public BooleanSetting atgi;
    public BooleanSetting mjw;
    public BooleanSetting wnr;
    public BooleanSetting kzn;
    public BooleanSetting bx;
    public BooleanSetting vlz;
    public BooleanSetting oje;
    public BooleanSetting ywl;
    public BooleanSetting iol;
    public BooleanSetting fdc;
    public BooleanSetting pdr;
    public BooleanSetting gxa;
    public BooleanSetting dvs;
    public BooleanSetting jfh;
    public NumberSetting kn;
    public EnumSetting one;
    public BooleanSetting uqa;
    public NumberSetting aow;
    public NumberSetting ige;
    public BooleanSetting kck;
    public NumberSetting ph;
    public EnumSetting cuh;
    public BooleanSetting fn;
    public BooleanSetting lightMode;
    public BooleanSetting iconsSetting;
    public ColorSetting dcy;
    public BoundsSetting mfm;
    public BoundsSetting udf;
    public BoundsSetting ipq;
    public BoundsSetting ypn;
    public BoundsSetting xhm;
    public BoundsSetting pzk;
    public BoundsSetting mtp;
    public BoundsSetting san;
    public BoundsSetting izr;
    public BoundsSetting nwi;
    public BooleanSetting ylevelShow = new BooleanSetting("Y Level", true);
    public BoundsSetting ylevelBounds = new BoundsSetting("Y Level Position");
    public List<HudEntry> fvd;
    public Queue<HudEntry> sj;
    public Map ry;
    public Map yap;
    public boolean uxs;
    public static int ive;
    public long[] kny;
    public int yzq;
    public int qap;
    public double fvu;
    public double wxr;
    public class_243 durl;
    public static KryptonColor wyb;
    public static KryptonColor fzd;
    public static KryptonColor wybDark;
    public static KryptonColor fzdDark;
    public static float btt;
    public static float rbf;
    public static float eec;
    public static float lit;
    public static float zhc;
    public static float tvx;
    public static float pnw;
    public static float pff;
    public static float qzf;
    public float hpy;
    public float kip;
    public KryptonColor wkgo;
    public KryptonColor vts;
    public static KryptonColor bpy;
    public float[] hpl;
    public int abt;

    /*
     * Unable to fully structure code
     */
    public Hud() {
        super("", "", -1, ModuleCategory.RENDER);
        this.addSettings(new Setting[]{this.ylevelShow, this.ylevelBounds});
        HudRegistry.jkv("Y Level", (BiConsumer<Integer, Integer>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)V, lambda$new$0(java.lang.Integer java.lang.Integer ), (Ljava/lang/Integer;Ljava/lang/Integer;)V)((Hud)this));
        var1 = 737203544;
        var44 = null;
        var132 = 0;
        var10002 = new StringBuilder("\u0900\u0aa0\u0880");
        for (var10001 = 0; var10001 < 3; ++var10001) {
            var233 = var10002.charAt(var10001);
            var238 = (char)((((((((((var233 & 65408) >> 7 | var233 << 9) & 64512) >> 10 | ((var233 & 65408) >> 7 | var233 << 9) << 6) & 65528) >> 3 | ((((var233 & 65408) >> 7 | var233 << 9) & 64512) >> 10 | ((var233 & 65408) >> 7 | var233 << 9) << 6) << 13) & 65408) >> 7 | ((((((var233 & 65408) >> 7 | var233 << 9) & 64512) >> 10 | ((var233 & 65408) >> 7 | var233 << 9) << 6) & 65528) >> 3 | ((((var233 & 65408) >> 7 | var233 << 9) & 64512) >> 10 | ((var233 & 65408) >> 7 | var233 << 9) << 6) << 13) << 9) & 64512) >> 10 | ((((((((var233 & 65408) >> 7 | var233 << 9) & 64512) >> 10 | ((var233 & 65408) >> 7 | var233 << 9) << 6) & 65528) >> 3 | ((((var233 & 65408) >> 7 | var233 << 9) & 64512) >> 10 | ((var233 & 65408) >> 7 | var233 << 9) << 6) << 13) & 65408) >> 7 | ((((((var233 & 65408) >> 7 | var233 << 9) & 64512) >> 10 | ((var233 & 65408) >> 7 | var233 << 9) << 6) & 65528) >> 3 | ((((var233 & 65408) >> 7 | var233 << 9) & 64512) >> 10 | ((var233 & 65408) >> 7 | var233 << 9) << 6) << 13) << 9) << 6);
            var10002.setCharAt(var10001, (char)((((((((((var233 & 65408) >> 7 | var233 << 9) & 64512) >> 10 | ((var233 & 65408) >> 7 | var233 << 9) << 6) & 65528) >> 3 | ((((var233 & 65408) >> 7 | var233 << 9) & 64512) >> 10 | ((var233 & 65408) >> 7 | var233 << 9) << 6) << 13) & 65408) >> 7 | ((((((var233 & 65408) >> 7 | var233 << 9) & 64512) >> 10 | ((var233 & 65408) >> 7 | var233 << 9) << 6) & 65528) >> 3 | ((((var233 & 65408) >> 7 | var233 << 9) & 64512) >> 10 | ((var233 & 65408) >> 7 | var233 << 9) << 6) << 13) << 9) & 64512) >> 10 | ((((((((var233 & 65408) >> 7 | var233 << 9) & 64512) >> 10 | ((var233 & 65408) >> 7 | var233 << 9) << 6) & 65528) >> 3 | ((((var233 & 65408) >> 7 | var233 << 9) & 64512) >> 10 | ((var233 & 65408) >> 7 | var233 << 9) << 6) << 13) & 65408) >> 7 | ((((((var233 & 65408) >> 7 | var233 << 9) & 64512) >> 10 | ((var233 & 65408) >> 7 | var233 << 9) << 6) & 65528) >> 3 | ((((var233 & 65408) >> 7 | var233 << 9) & 64512) >> 10 | ((var233 & 65408) >> 7 | var233 << 9) << 6) << 13) << 9) << 6));
        }
        var15 = var10002.toString();
        var240 = new StringBuilder("\u80f6\u80ed\u80ee\u00ed\u80e0\u80e1\u80e3\u00ea\u80e7\u00e6\u00e1\u80e5\u00c7\u00f5\u80e3\u80ee\u00ef\u00e1\u80e7\u80eb\u00c7\u00e4\u80e0\u00ee\u00c7\u80e6\u00e1\u80e3\u80e5\u00e0\u00ed\u00c7\u80e3\u00e0\u00e4\u80e0\u00ee\u80e1\u80e7\u00ed\u80e3\u80e0\u00e0");
        for (var100 = 0; var100 < 43; ++var100) {
            var475 = var240.charAt(var100) ^ 234 ^ 61;
            var478 = (char)((((((var475 & 65534) >> 1 | var475 << 15) & 65534) >> 1 | ((var475 & 65534) >> 1 | var475 << 15) << 15) & 57344) >> 13 | ((((var475 & 65534) >> 1 | var475 << 15) & 65534) >> 1 | ((var475 & 65534) >> 1 | var475 << 15) << 15) << 3);
            var240.setCharAt(var100, (char)((((((var475 & 65534) >> 1 | var475 << 15) & 65534) >> 1 | ((var475 & 65534) >> 1 | var475 << 15) << 15) & 57344) >> 13 | ((((var475 & 65534) >> 1 | var475 << 15) & 65534) >> 1 | ((var475 & 65534) >> 1 | var475 << 15) << 15) << 3));
        }
        this.name = var15;
        this.description = var240.toString();
        var10000 = this;
        var10002 = new StringBuilder("\u0005\u000f\"\u0013 \u001b\u000f \u0019");
        for (var10001 = 0; var10001 < 9; ++var10001) {
            var243 = var10002.charAt(var10001);
            var707 = (var243 & 65534) >> 1;
            var244 = (var243 & 65534) >> 1 | var243 << 15;
            var708 = (((var243 & 65534) >> 1 | var243 << 15) & 0) >> 16;
            var245 = ((var707 | var243 << 15) & 0) >> 16 | ((var243 & 65534) >> 1 | var243 << 15) << 0;
            var707 = ((var708 | var244 << 0) & 63488) >> 11;
            var246 = ((var708 | var244 << 0) & 63488) >> 11 | var245 << 5;
            var710 = ((((var708 | var244 << 0) & 63488) >> 11 | var245 << 5) & 65520) >> 4;
            var247 = (char)((((var707 | var245 << 5) & 65520) >> 4 | (((var708 | var244 << 0) & 63488) >> 11 | var245 << 5) << 12) + 82);
            var10002.setCharAt(var10001, (char)((var710 | var246 << 12) + 82));
        }
        var18 = new BooleanSetting(var10002.toString(), true);
        var104 = 0;
        var240 = new StringBuilder("\u2f2e\u7f2f\uef2f\u6f2c\u2f2c\ufed3\u2f2f\ubf2f\u8f2f\u4f2f\udf2f\u3f2c\ufed3\udf2f\u0f2f\ucf2f\u4f2f\ufed3\u6f2c\u0f2f\u3f2c\u4f2f\u1f2c\ucf2f\u0f2f\u1f2c\uaf2f");
        block77: while (true) {
            var1 = 1204233243;
            while (true) {
                block135: {
                    block129: {
                        block128: {
                            block134: {
                                block137: {
                                    block136: {
                                        block131: {
                                            block125: {
                                                block127: {
                                                    block138: {
                                                        block132: {
                                                            block126: {
                                                                block139: {
                                                                    block140: {
                                                                        block130: {
                                                                            block133: {
                                                                                switch ((var1 ^ 731554011 ^ 204197663) + 2080193768 + 1462622100 ^ 1628898004 ^ 854367812) {
                                                                                    case -1993642385: {
                                                                                        var10002 = var240;
                                                                                        if (var104 >= 38) ** GOTO lbl56
                                                                                        var696 = var240.charAt(var104) - 158;
                                                                                        var880 = (var696 & 32768) >> 15;
                                                                                        var697 = ((var696 & 32768) >> 15 | var696 << 1) - 166;
                                                                                        var881 = (((var696 & 32768) >> 15 | var696 << 1) - 166 & 63488) >> 11;
                                                                                        var698 = (char)((((var880 | var696 << 1) - 166 & 63488) >> 11 | ((var696 & 32768) >> 15 | var696 << 1) - 166 << 5) ^ 149);
                                                                                        var240.setCharAt(var104, (char)((var881 | var697 << 5) ^ 149));
                                                                                        ++var104;
                                                                                        break block126;
lbl56:
                                                                                        // 1 sources

                                                                                        var1 = -125866568;
                                                                                        break;
                                                                                    }
                                                                                    case -1797610951: {
                                                                                        var10002 = var240;
                                                                                        if (var104 >= 22) ** GOTO lbl66
                                                                                        var566 = var240.charAt(var104) - 113 + 120 ^ 68;
                                                                                        var567 = (char)(((var566 & 65532) >> 2 | var566 << 14) + 134);
                                                                                        var240.setCharAt(var104, (char)(((var566 & 65532) >> 2 | var566 << 14) + 134));
                                                                                        ++var104;
                                                                                        break block127;
lbl66:
                                                                                        // 1 sources

                                                                                        var1 = 2535329;
                                                                                        break;
                                                                                    }
                                                                                    case -1248030485: {
                                                                                        var10002 = var240;
                                                                                        if (var104 >= 45) ** GOTO lbl79
                                                                                        var561 = var240.charAt(var104);
                                                                                        var867 = (var561 & 49152) >> 14;
                                                                                        var562 = ((var561 & 49152) >> 14 | var561 << 2) - 224;
                                                                                        var868 = (((var561 & 49152) >> 14 | var561 << 2) - 224 & 65534) >> 1;
                                                                                        var561 = (char)((((var867 | var561 << 2) - 224 & 65534) >> 1 | ((var561 & 49152) >> 14 | var561 << 2) - 224 << 15) ^ 218 ^ 245);
                                                                                        var240.setCharAt(var104, (char)((var868 | var562 << 15) ^ 218 ^ 245));
                                                                                        ++var104;
                                                                                        break block128;
lbl79:
                                                                                        // 1 sources

                                                                                        var1 = 664650485;
                                                                                        break;
                                                                                    }
                                                                                    case -1246360827: {
                                                                                        var10002 = var240;
                                                                                        if (var104 >= 21) ** GOTO lbl96
                                                                                        var554 = var240.charAt(var104);
                                                                                        var863 = (var554 & 65535) >> 0;
                                                                                        var555 = (var554 & 65535) >> 0 | var554 << 16;
                                                                                        var864 = (((var554 & 65535) >> 0 | var554 << 16) & 32768) >> 15;
                                                                                        var554 = ((var863 | var554 << 16) & 32768) >> 15 | ((var554 & 65535) >> 0 | var554 << 16) << 1;
                                                                                        var863 = ((var864 | var555 << 1) & 49152) >> 14;
                                                                                        var557 = (((var864 | var555 << 1) & 49152) >> 14 | var554 << 2) - 115;
                                                                                        var866 = ((((var864 | var555 << 1) & 49152) >> 14 | var554 << 2) - 115 & 65528) >> 3;
                                                                                        var558 = (char)(((var863 | var554 << 2) - 115 & 65528) >> 3 | (((var864 | var555 << 1) & 49152) >> 14 | var554 << 2) - 115 << 13);
                                                                                        var240.setCharAt(var104, (char)(var866 | var557 << 13));
                                                                                        ++var104;
                                                                                        break block129;
lbl96:
                                                                                        // 1 sources

                                                                                        var1 = 1670838093;
                                                                                        break;
                                                                                    }
                                                                                    case -976179087: {
                                                                                        var10002 = var240;
                                                                                        if (var104 >= 26) ** GOTO lbl106
                                                                                        var548 = var240.charAt(var104) ^ '\u0000';
                                                                                        var551 = (char)((((((var548 & 61440) >> 12 | var548 << 4) & 63488) >> 11 | ((var548 & 61440) >> 12 | var548 << 4) << 5) + 216 & 0) >> 16 | ((((var548 & 61440) >> 12 | var548 << 4) & 63488) >> 11 | ((var548 & 61440) >> 12 | var548 << 4) << 5) + 216 << 0);
                                                                                        var240.setCharAt(var104, (char)((((((var548 & 61440) >> 12 | var548 << 4) & 63488) >> 11 | ((var548 & 61440) >> 12 | var548 << 4) << 5) + 216 & 0) >> 16 | ((((var548 & 61440) >> 12 | var548 << 4) & 63488) >> 11 | ((var548 & 61440) >> 12 | var548 << 4) << 5) + 216 << 0));
                                                                                        ++var104;
                                                                                        break block130;
lbl106:
                                                                                        // 1 sources

                                                                                        var1 = 1316096040;
                                                                                        break;
                                                                                    }
                                                                                    case -662733114: {
                                                                                        var10002 = var240;
                                                                                        if (var104 >= 24) ** GOTO lbl119
                                                                                        var543 = var240.charAt(var104) + 212 + 150 - 113;
                                                                                        var858 = (var543 & 0) >> 16;
                                                                                        var544 = (var543 & 0) >> 16 | var543 << 0;
                                                                                        var859 = (((var543 & 0) >> 16 | var543 << 0) & 65408) >> 7;
                                                                                        var545 = (char)(((var858 | var543 << 0) & 65408) >> 7 | ((var543 & 0) >> 16 | var543 << 0) << 9);
                                                                                        var240.setCharAt(var104, (char)(var859 | var544 << 9));
                                                                                        ++var104;
                                                                                        break block131;
lbl119:
                                                                                        // 1 sources

                                                                                        var1 = 1690541157;
                                                                                        break;
                                                                                    }
                                                                                    case -569555157: {
                                                                                        var10002 = var240;
                                                                                        if (var104 >= 25) ** GOTO lbl132
                                                                                        var538 = var240.charAt(var104);
                                                                                        var856 = (var538 & '\u0000') >> 16;
                                                                                        var539 = (((var538 & '\u0000') >> 16 | var538 << 0) ^ 118 ^ 30) + 5;
                                                                                        var857 = ((((var538 & '\u0000') >> 16 | var538 << 0) ^ 118 ^ 30) + 5 & 61440) >> 12;
                                                                                        var538 = (char)((((var856 | var538 << 0) ^ 118 ^ 30) + 5 & 61440) >> 12 | (((var538 & '\u0000') >> 16 | var538 << 0) ^ 118 ^ 30) + 5 << 4);
                                                                                        var240.setCharAt(var104, (char)(var857 | var539 << 4));
                                                                                        ++var104;
                                                                                        break block132;
lbl132:
                                                                                        // 1 sources

                                                                                        var1 = 1449845927;
                                                                                        break;
                                                                                    }
                                                                                    case -326639802: {
                                                                                        var10002 = var240;
                                                                                        if (var104 >= 53) ** GOTO lbl142
                                                                                        var532 = var240.charAt(var104);
                                                                                        var535 = (char)((((((((var532 & 65472) >> 6 | var532 << 10) & 65408) >> 7 | ((var532 & 65472) >> 6 | var532 << 10) << 9) & 0) >> 16 | ((((var532 & 65472) >> 6 | var532 << 10) & 65408) >> 7 | ((var532 & 65472) >> 6 | var532 << 10) << 9) << 0) ^ 31) - 88);
                                                                                        var240.setCharAt(var104, (char)((((((((var532 & 65472) >> 6 | var532 << 10) & 65408) >> 7 | ((var532 & 65472) >> 6 | var532 << 10) << 9) & 0) >> 16 | ((((var532 & 65472) >> 6 | var532 << 10) & 65408) >> 7 | ((var532 & 65472) >> 6 | var532 << 10) << 9) << 0) ^ 31) - 88));
                                                                                        ++var104;
                                                                                        break block133;
lbl142:
                                                                                        // 1 sources

                                                                                        var1 = 535396651;
                                                                                        break;
                                                                                    }
                                                                                    case -252768106: {
                                                                                        var10002 = var240;
                                                                                        if (var104 >= 32) ** GOTO lbl155
                                                                                        var527 = var240.charAt(var104) + 3 - 196 ^ 191;
                                                                                        var851 = (var527 & 65534) >> 1;
                                                                                        var528 = (var527 & 65534) >> 1 | var527 << 15;
                                                                                        var852 = (((var527 & 65534) >> 1 | var527 << 15) & 65532) >> 2;
                                                                                        var529 = (char)(((var851 | var527 << 15) & 65532) >> 2 | ((var527 & 65534) >> 1 | var527 << 15) << 14);
                                                                                        var240.setCharAt(var104, (char)(var852 | var528 << 14));
                                                                                        ++var104;
                                                                                        break block134;
lbl155:
                                                                                        // 1 sources

                                                                                        var1 = -1015786110;
                                                                                        break;
                                                                                    }
                                                                                    case 165164848: {
                                                                                        var10002 = var240;
                                                                                        if (var104 >= 29) ** GOTO lbl165
                                                                                        var521 = var240.charAt(var104) ^ 176;
                                                                                        var524 = (char)((((((var521 & 32768) >> 15 | var521 << 1) & 49152) >> 14 | ((var521 & 32768) >> 15 | var521 << 1) << 2) + 162 & 65408) >> 7 | ((((var521 & 32768) >> 15 | var521 << 1) & 49152) >> 14 | ((var521 & 32768) >> 15 | var521 << 1) << 2) + 162 << 9);
                                                                                        var240.setCharAt(var104, (char)((((((var521 & 32768) >> 15 | var521 << 1) & 49152) >> 14 | ((var521 & 32768) >> 15 | var521 << 1) << 2) + 162 & 65408) >> 7 | ((((var521 & 32768) >> 15 | var521 << 1) & 49152) >> 14 | ((var521 & 32768) >> 15 | var521 << 1) << 2) + 162 << 9));
                                                                                        ++var104;
                                                                                        break block135;
lbl165:
                                                                                        // 1 sources

                                                                                        var1 = -850186721;
                                                                                        break;
                                                                                    }
                                                                                    case 373340594: {
                                                                                        var10002 = var240;
                                                                                        if (var104 >= 21) ** GOTO lbl178
                                                                                        var516 = var240.charAt(var104) - 191;
                                                                                        var846 = (var516 & 65534) >> 1;
                                                                                        var517 = ((var516 & 65534) >> 1 | var516 << 15) + 80;
                                                                                        var847 = (((var516 & 65534) >> 1 | var516 << 15) + 80 & 0) >> 16;
                                                                                        var518 = (char)((((var846 | var516 << 15) + 80 & 0) >> 16 | ((var516 & 65534) >> 1 | var516 << 15) + 80 << 0) ^ 76);
                                                                                        var240.setCharAt(var104, (char)((var847 | var517 << 0) ^ 76));
                                                                                        ++var104;
                                                                                        break block136;
lbl178:
                                                                                        // 1 sources

                                                                                        var1 = 1943932739;
                                                                                        break;
                                                                                    }
                                                                                    case 623515337: {
                                                                                        var10002 = var240;
                                                                                        if (var104 >= 21) ** GOTO lbl191
                                                                                        var511 = var240.charAt(var104) - 107 - 80;
                                                                                        var844 = (var511 & 65520) >> 4;
                                                                                        var512 = ((var511 & 65520) >> 4 | var511 << 12) + 181;
                                                                                        var845 = (((var511 & 65520) >> 4 | var511 << 12) + 181 & 49152) >> 14;
                                                                                        var513 = (char)(((var844 | var511 << 12) + 181 & 49152) >> 14 | ((var511 & 65520) >> 4 | var511 << 12) + 181 << 2);
                                                                                        var240.setCharAt(var104, (char)(var845 | var512 << 2));
                                                                                        ++var104;
                                                                                        break block125;
lbl191:
                                                                                        // 1 sources

                                                                                        var1 = 1515114130;
                                                                                        break;
                                                                                    }
                                                                                    case 824350316: {
                                                                                        var10002 = var240;
                                                                                        if (var104 >= 31) ** GOTO lbl204
                                                                                        var506 = var240.charAt(var104);
                                                                                        var842 = (var506 & 63488) >> 11;
                                                                                        var507 = ((var506 & 63488) >> 11 | var506 << 5) + 112;
                                                                                        var843 = (((var506 & 63488) >> 11 | var506 << 5) + 112 & 65504) >> 5;
                                                                                        var506 = (char)(((((var842 | var506 << 5) + 112 & 65504) >> 5 | ((var506 & 63488) >> 11 | var506 << 5) + 112 << 11) ^ 198) + 98);
                                                                                        var240.setCharAt(var104, (char)(((var843 | var507 << 11) ^ 198) + 98));
                                                                                        ++var104;
                                                                                        break block137;
lbl204:
                                                                                        // 1 sources

                                                                                        var1 = 1343444583;
                                                                                        break;
                                                                                    }
                                                                                    default: {
                                                                                        var10002 = var240;
                                                                                        if (var104 >= 46) ** GOTO lbl214
                                                                                        var502 = (var240.charAt(var104) ^ 174) + 192 + 47 + 102;
                                                                                        var503 = (char)((var502 & 65408) >> 7 | var502 << 9);
                                                                                        var240.setCharAt(var104, (char)((var502 & 65408) >> 7 | var502 << 9));
                                                                                        ++var104;
                                                                                        break block138;
lbl214:
                                                                                        // 1 sources

                                                                                        var1 = -1181391260;
                                                                                        break;
                                                                                    }
                                                                                    case 1616575691: {
                                                                                        var10002 = var240;
                                                                                        if (var104 < 27) {
                                                                                            var497 = var240.charAt(var104) ^ 46;
                                                                                            var839 = (var497 & 0) >> 16;
                                                                                            var498 = ((var497 & 0) >> 16 | var497 << 0) + 166 + 95;
                                                                                            var840 = (((var497 & 0) >> 16 | var497 << 0) + 166 + 95 & 61440) >> 12;
                                                                                            var499 = (char)(((var839 | var497 << 0) + 166 + 95 & 61440) >> 12 | ((var497 & 0) >> 16 | var497 << 0) + 166 + 95 << 4);
                                                                                            var240.setCharAt(var104, (char)(var840 | var498 << 4));
                                                                                            ++var104;
                                                                                            continue block77;
                                                                                        }
                                                                                        var1 = 151870150;
                                                                                        break;
                                                                                    }
                                                                                    case 1815093895: {
                                                                                        var10002 = var240;
                                                                                        if (var104 >= 27) ** GOTO lbl237
                                                                                        var491 = var240.charAt(var104) + 220;
                                                                                        var494 = (char)((((((var491 & 63488) >> 11 | var491 << 5) & 65532) >> 2 | ((var491 & 63488) >> 11 | var491 << 5) << 14) + 224 & 32768) >> 15 | ((((var491 & 63488) >> 11 | var491 << 5) & 65532) >> 2 | ((var491 & 63488) >> 11 | var491 << 5) << 14) + 224 << 1);
                                                                                        var240.setCharAt(var104, (char)((((((var491 & 63488) >> 11 | var491 << 5) & 65532) >> 2 | ((var491 & 63488) >> 11 | var491 << 5) << 14) + 224 & 32768) >> 15 | ((((var491 & 63488) >> 11 | var491 << 5) & 65532) >> 2 | ((var491 & 63488) >> 11 | var491 << 5) << 14) + 224 << 1));
                                                                                        ++var104;
                                                                                        break block139;
lbl237:
                                                                                        // 1 sources

                                                                                        var1 = 1378197115;
                                                                                        break;
                                                                                    }
                                                                                    case 1885319914: {
                                                                                        var10002 = var240;
                                                                                        if (var104 >= 32) ** GOTO lbl247
                                                                                        var485 = var240.charAt(var104);
                                                                                        var488 = (char)((((((((var485 & '\u0000') >> 16 | var485 << 0) ^ 207) & 65528) >> 3 | (((var485 & '\u0000') >> 16 | var485 << 0) ^ 207) << 13) & 65024) >> 9 | (((((var485 & '\u0000') >> 16 | var485 << 0) ^ 207) & 65528) >> 3 | (((var485 & '\u0000') >> 16 | var485 << 0) ^ 207) << 13) << 7) - 158);
                                                                                        var240.setCharAt(var104, (char)((((((((var485 & '\u0000') >> 16 | var485 << 0) ^ 207) & 65528) >> 3 | (((var485 & '\u0000') >> 16 | var485 << 0) ^ 207) << 13) & 65024) >> 9 | (((((var485 & '\u0000') >> 16 | var485 << 0) ^ 207) & 65528) >> 3 | (((var485 & '\u0000') >> 16 | var485 << 0) ^ 207) << 13) << 7) - 158));
                                                                                        ++var104;
                                                                                        break block140;
lbl247:
                                                                                        // 1 sources

                                                                                        var1 = 581005097;
                                                                                    }
                                                                                }
                                                                                switch (((var1 - 244650047 + 1758213645 ^ 1260712889) - 1079796975 ^ 1781239156) + 81030898) {
                                                                                    case -2131944064: {
                                                                                        var10000.pdr = var18.aud(var10002.toString());
                                                                                        var10000 = this;
                                                                                        var10002 = new StringBuilder("\u00ec\u010b\u0110\u0105\u010b\u010a\u010f");
                                                                                        for (var10001 = 0; var10001 < 7; ++var10001) {
                                                                                            var465 = var10002.charAt(var10001);
                                                                                            var468 = (char)(((((((var465 & 65472) >> 6 | var465 << 10) & 0) >> 16 | ((var465 & 65472) >> 6 | var465 << 10) << 0) & 64512) >> 10 | ((((var465 & 65472) >> 6 | var465 << 10) & 0) >> 16 | ((var465 & 65472) >> 6 | var465 << 10) << 0) << 6) + 84 - 240);
                                                                                            var10002.setCharAt(var10001, (char)(((((((var465 & 65472) >> 6 | var465 << 10) & 0) >> 16 | ((var465 & 65472) >> 6 | var465 << 10) << 0) & 64512) >> 10 | ((((var465 & 65472) >> 6 | var465 << 10) & 0) >> 16 | ((var465 & 65472) >> 6 | var465 << 10) << 0) << 6) + 84 - 240));
                                                                                        }
                                                                                        var18 = new BooleanSetting(var10002.toString(), true);
                                                                                        var104 = 0;
                                                                                        var240 = new StringBuilder("\u2f0d\u9f0e\uef0e\u6f0f\u2f0f\u1f0a\u0f0e\u2f0e\u5f0f\u8f0e\u7f0f\u4f0e\u1f0a\u1f0f\uef0e\u5f0f\u8f0e\uef0e\uff0e\u1f0a\u4f0e\u7f0e\u7f0e\u4f0e\u2f0e\u5f0f\u2f0f");
                                                                                        break block139;
                                                                                    }
                                                                                    case -2029784516: {
                                                                                        var10000.atgi = var18.aud(var10002.toString());
                                                                                        var10000 = this;
                                                                                        var10002 = new StringBuilder("\u3fe9\u9ff5\u9ff4\u7ff2\u5fec\u1fe8\u3ff4\u1ff2");
                                                                                        for (var10001 = 0; var10001 < 8; ++var10001) {
                                                                                            var460 = var10002.charAt(var10001);
                                                                                            var824 = (var460 & 61440) >> 12;
                                                                                            var461 = ((var460 & 61440) >> 12 | var460 << 4) ^ 48 ^ 86;
                                                                                            var825 = ((((var460 & 61440) >> 12 | var460 << 4) ^ 48 ^ 86) & 65534) >> 1;
                                                                                            var462 = (char)(((((var824 | var460 << 4) ^ 48 ^ 86) & 65534) >> 1 | (((var460 & 61440) >> 12 | var460 << 4) ^ 48 ^ 86) << 15) + 207);
                                                                                            var10002.setCharAt(var10001, (char)((var825 | var461 << 15) + 207));
                                                                                        }
                                                                                        var18 = new BooleanSetting(var10002.toString(), true);
                                                                                        var104 = 0;
                                                                                        var240 = new StringBuilder("\u2885\u3205\u3685\u3a85\u3885\u0e05\u3805\u3205\u3185\u0e05\u3085\u3685\u3585\u2f05\u3385\u3505\u3185\u3005\u0e05\u3385\u3505\u3105\u3685\u0e05\u3605\u3385\u3405\u3405\u0e05\u1205\u3605\u3405\u2f85\u3b85\u3185\u3705\u1685\u3105\u3605\u3885\u1685\u3805\u3385\u3585\u3185\u1385");
                                                                                        break block138;
                                                                                    }
                                                                                    case -1621038057: {
                                                                                        var10000.fn = var18.aud(var10002.toString());
                                                                                        var10002 = new StringBuilder("\u0146\u0102\u0102\u010e\u00fc\u0120");
                                                                                        for (var10001 = 0; var10001 < 6; ++var10001) {
                                                                                            var376 = (var10002.charAt(var10001) + 16 ^ 86) - 126;
                                                                                            var799 = (var376 & 61440) >> 12;
                                                                                            var377 = (var376 & 61440) >> 12 | var376 << 4;
                                                                                            var800 = (((var376 & 61440) >> 12 | var376 << 4) & 65504) >> 5;
                                                                                            var378 = (char)(((var799 | var376 << 4) & 65504) >> 5 | ((var376 & 61440) >> 12 | var376 << 4) << 11);
                                                                                            var10002.setCharAt(var10001, (char)(var800 | var377 << 11));
                                                                                        }
                                                                                        var63 = new ColorSetting(var10002.toString(), 155, 100, 255, 255);
                                                                                        var240 = new StringBuilder("\u0229\u0253\u024c\u0248\u0264\u0253\u027c\u0219\u0264\u0266\u0266\u0260\u0247\u0255\u0219\u0266\u024a\u024d\u024a\u0253\u0219\u0264\u0266\u0253\u024a\u0256\u0256\u0219\u0255\u0261\u0260\u0219\u0241\u0230\u0245");
                                                                                        for (var152 = 0; var152 < 35; ++var152) {
                                                                                            var240.setCharAt(var152, (char)((var240.charAt(var152) - 248 - 207 ^ 21) - 199 + 160));
                                                                                        }
                                                                                        this.dcy = var63.qy(var240.toString());
                                                                                        var10002 = new StringBuilder("\uc103\u0105\u6107\u8105\u2107\u8106\u0105\u2107\u4106\ue0fc\ue102\uc106\u4107\u0106\u6107\u0106\uc106\ua106");
                                                                                        for (var10001 = 0; var10001 < 18; ++var10001) {
                                                                                            var383 = var10002.charAt(var10001) - 150 + 147 - 227;
                                                                                            var384 = (char)(((var383 & 57344) >> 13 | var383 << 3) - 151);
                                                                                            var10002.setCharAt(var10001, (char)(((var383 & 57344) >> 13 | var383 << 3) - 151));
                                                                                        }
                                                                                        this.mfm = new BoundsSetting(var10002.toString());
                                                                                        var10002 = new StringBuilder("\u10b2\u112e\u110e\u112a\u1016\u10d6\u112a\u115a\u1132\u1146\u1132\u112a\u112e");
                                                                                        for (var10001 = 0; var10001 < 13; ++var10001) {
                                                                                            var387 = var10002.charAt(var10001);
                                                                                            var390 = (char)(((((((var387 & 65535) >> 0 | var387 << 16) ^ 22) & 65504) >> 5 | (((var387 & 65535) >> 0 | var387 << 16) ^ 22) << 11) - 124 & 57344) >> 13 | (((((var387 & 65535) >> 0 | var387 << 16) ^ 22) & 65504) >> 5 | (((var387 & 65535) >> 0 | var387 << 16) ^ 22) << 11) - 124 << 3);
                                                                                            var10002.setCharAt(var10001, (char)(((((((var387 & 65535) >> 0 | var387 << 16) ^ 22) & 65504) >> 5 | (((var387 & 65535) >> 0 | var387 << 16) ^ 22) << 11) - 124 & 57344) >> 13 | (((((var387 & 65535) >> 0 | var387 << 16) ^ 22) & 65504) >> 5 | (((var387 & 65535) >> 0 | var387 << 16) ^ 22) << 11) - 124 << 3));
                                                                                        }
                                                                                        this.udf = new BoundsSetting(var10002.toString());
                                                                                        var10002 = new StringBuilder("\u92f7\u933f\u9307\u934f\u9177\u92f7\u930f\u93ef\u933f\u93d7\u933f\u930f\u9307");
                                                                                        for (var10001 = 0; var10001 < 13; ++var10001) {
                                                                                            var393 = var10002.charAt(var10001) ^ 113;
                                                                                            var396 = (char)((((((var393 & 61440) >> 12 | var393 << 4) - 105 & 65408) >> 7 | ((var393 & 61440) >> 12 | var393 << 4) - 105 << 9) & 65535) >> 0 | ((((var393 & 61440) >> 12 | var393 << 4) - 105 & 65408) >> 7 | ((var393 & 61440) >> 12 | var393 << 4) - 105 << 9) << 16);
                                                                                            var10002.setCharAt(var10001, (char)((((((var393 & 61440) >> 12 | var393 << 4) - 105 & 65408) >> 7 | ((var393 & 61440) >> 12 | var393 << 4) - 105 << 9) & 65535) >> 0 | ((((var393 & 61440) >> 12 | var393 << 4) - 105 & 65408) >> 7 | ((var393 & 61440) >> 12 | var393 << 4) - 105 << 9) << 16));
                                                                                        }
                                                                                        this.ipq = new BoundsSetting(var10002.toString());
                                                                                        var10002 = new StringBuilder("\u6405\u4405\u5c05\uc403\u4405\u3c06\u5c06\u0c06\u6406\u0c06\u3c06\u3406");
                                                                                        for (var10001 = 0; var10001 < 12; ++var10001) {
                                                                                            var399 = var10002.charAt(var10001);
                                                                                            var402 = (char)((((((var399 & 65472) >> 6 | var399 << 10) + 240 & 65504) >> 5 | ((var399 & 65472) >> 6 | var399 << 10) + 240 << 11) - 96 & 65535) >> 0 | ((((var399 & 65472) >> 6 | var399 << 10) + 240 & 65504) >> 5 | ((var399 & 65472) >> 6 | var399 << 10) + 240 << 11) - 96 << 16);
                                                                                            var10002.setCharAt(var10001, (char)((((((var399 & 65472) >> 6 | var399 << 10) + 240 & 65504) >> 5 | ((var399 & 65472) >> 6 | var399 << 10) + 240 << 11) - 96 & 65535) >> 0 | ((((var399 & 65472) >> 6 | var399 << 10) + 240 & 65504) >> 5 | ((var399 & 65472) >> 6 | var399 << 10) + 240 << 11) - 96 << 16));
                                                                                        }
                                                                                        this.ypn = new BoundsSetting(var10002.toString());
                                                                                        var10002 = new StringBuilder("\ud86a\ud84e\ud848\ud8ae\ud84e\ud830\ud808\ud83c\ud806\ud83c\ud830\ud832");
                                                                                        for (var10001 = 0; var10001 < 12; ++var10001) {
                                                                                            var405 = var10002.charAt(var10001) ^ 239;
                                                                                            var408 = (char)(((((((var405 & 61440) >> 12 | var405 << 4) & 49152) >> 14 | ((var405 & 61440) >> 12 | var405 << 4) << 2) ^ 118) & 65408) >> 7 | (((((var405 & 61440) >> 12 | var405 << 4) & 49152) >> 14 | ((var405 & 61440) >> 12 | var405 << 4) << 2) ^ 118) << 9);
                                                                                            var10002.setCharAt(var10001, (char)(((((((var405 & 61440) >> 12 | var405 << 4) & 49152) >> 14 | ((var405 & 61440) >> 12 | var405 << 4) << 2) ^ 118) & 65408) >> 7 | (((((var405 & 61440) >> 12 | var405 << 4) & 49152) >> 14 | ((var405 & 61440) >> 12 | var405 << 4) << 2) ^ 118) << 9));
                                                                                        }
                                                                                        this.xhm = new BoundsSetting(var10002.toString());
                                                                                        var10002 = new StringBuilder("\u008b\u00a9\u00af\u00a9\u00cb'\u0087\u00c5\u00cd\u00b9\u00cf\u00b9\u00c5\u00c3");
                                                                                        for (var10001 = 0; var10001 < 14; ++var10001) {
                                                                                            var411 = var10002.charAt(var10001) + 104;
                                                                                            var414 = (char)((((((var411 & 65535) >> 0 | var411 << 16) - 79 & 65534) >> 1 | ((var411 & 65535) >> 0 | var411 << 16) - 79 << 15) & 0) >> 16 | ((((var411 & 65535) >> 0 | var411 << 16) - 79 & 65534) >> 1 | ((var411 & 65535) >> 0 | var411 << 16) - 79 << 15) << 0);
                                                                                            var10002.setCharAt(var10001, (char)((((((var411 & 65535) >> 0 | var411 << 16) - 79 & 65534) >> 1 | ((var411 & 65535) >> 0 | var411 << 16) - 79 << 15) & 0) >> 16 | ((((var411 & 65535) >> 0 | var411 << 16) - 79 & 65534) >> 1 | ((var411 & 65535) >> 0 | var411 << 16) - 79 << 15) << 0));
                                                                                        }
                                                                                        this.pzk = new BoundsSetting(var10002.toString());
                                                                                        var10002 = new StringBuilder("\uf693\ud493\udd93\uce93\ud593\ude93\uc893\u9993\ue993\ud493\uc893\ud293\ucd93\ud293\ud493\ud393");
                                                                                        for (var10001 = 0; var10001 < 16; ++var10001) {
                                                                                            var417 = var10002.charAt(var10001) + 109;
                                                                                            var420 = (char)(((((((var417 & 65504) >> 5 | var417 << 11) & 65528) >> 3 | ((var417 & 65504) >> 5 | var417 << 11) << 13) & 65535) >> 0 | ((((var417 & 65504) >> 5 | var417 << 11) & 65528) >> 3 | ((var417 & 65504) >> 5 | var417 << 11) << 13) << 16) ^ 186);
                                                                                            var10002.setCharAt(var10001, (char)(((((((var417 & 65504) >> 5 | var417 << 11) & 65528) >> 3 | ((var417 & 65504) >> 5 | var417 << 11) << 13) & 65535) >> 0 | ((((var417 & 65504) >> 5 | var417 << 11) & 65528) >> 3 | ((var417 & 65504) >> 5 | var417 << 11) << 13) << 16) ^ 186));
                                                                                        }
                                                                                        this.mtp = new BoundsSetting(var10002.toString());
                                                                                        var10002 = new StringBuilder("\u9ec5\u7ec9\u1eca\ubec8\u7ec9\u5ec9\ufecb\u9ebf\u9ec5\u7ec9\ufecb\ubec8\u1eca\ubec8\u7ec9\u5ec9");
                                                                                        for (var10001 = 0; var10001 < 16; ++var10001) {
                                                                                            var423 = var10002.charAt(var10001);
                                                                                            var820 = (var423 & 65534) >> 1;
                                                                                            var424 = ((var423 & 65534) >> 1 | var423 << 15) + 162;
                                                                                            var821 = (((var423 & 65534) >> 1 | var423 << 15) + 162 & 61440) >> 12;
                                                                                            var425 = (char)((((var820 | var423 << 15) + 162 & 61440) >> 12 | ((var423 & 65534) >> 1 | var423 << 15) + 162 << 4) + 198 - 195);
                                                                                            var10002.setCharAt(var10001, (char)((var821 | var424 << 4) + 198 - 195));
                                                                                        }
                                                                                        this.san = new BoundsSetting(var10002.toString());
                                                                                        var10002 = new StringBuilder("\uc0b4\uc082\uc082\u408c\u4087\uc08c\u40a5\u40bd\uc082\uc08c\uc081\u408f\uc081\uc082\u4082");
                                                                                        for (var10001 = 0; var10001 < 15; ++var10001) {
                                                                                            var428 = var10002.charAt(var10001) ^ 37;
                                                                                            var822 = (var428 & 63488) >> 11;
                                                                                            var429 = ((var428 & 63488) >> 11 | var428 << 5) + 88;
                                                                                            var823 = (((var428 & 63488) >> 11 | var428 << 5) + 88 & 65520) >> 4;
                                                                                            var430 = (char)((((var822 | var428 << 5) + 88 & 65520) >> 4 | ((var428 & 63488) >> 11 | var428 << 5) + 88 << 12) - 230);
                                                                                            var10002.setCharAt(var10001, (char)((var823 | var429 << 12) - 230));
                                                                                        }
                                                                                        this.izr = new BoundsSetting(var10002.toString());
                                                                                        var10002 = new StringBuilder("\u02d9\u02f8\u02cd\u02fc\u02fe\u02ca\u02f4\u02a1\u02d1\u02f8\u02f4\u02fa\u02cd\u02fa\u02f8\u02f7");
                                                                                        for (var10001 = 0; var10001 < 16; ++var10001) {
                                                                                            var10002.setCharAt(var10001, (char)(((var10002.charAt(var10001) - 33 ^ 147) - 117 ^ 159) - 225));
                                                                                        }
                                                                                        this.nwi = new BoundsSetting(var10002.toString());
                                                                                        this.fvd = new ArrayList<HudEntry>();
                                                                                        this.sj = new LinkedList<HudEntry>();
                                                                                        this.ry = new LinkedHashMap<K, V>();
                                                                                        this.yap = new HashMap<K, V>();
                                                                                        this.uxs = false;
                                                                                        this.kny = new long[20];
                                                                                        this.yzq = 0;
                                                                                        this.qap = 0;
                                                                                        this.fvu = 20.0;
                                                                                        this.wxr = 0.0;
                                                                                        this.durl = null;
                                                                                        this.hpy = 8.0f;
                                                                                        this.kip = 8.0f;
                                                                                        this.wkgo = new KryptonColor(0, 0, 0, 0);
                                                                                        this.vts = new KryptonColor(0, 0, 0, 0);
                                                                                        this.hpl = new float[20];
                                                                                        this.abt = 0;
                                                                                        this.lightMode = new BooleanSetting("Light Mode", false).aud("Light backgrounds with dark text");
                                                                                        this.iconsSetting = new BooleanSetting("Icons", true).aud("Show element icons on the HUD");
                                                                                        this.addSettings(new Setting[]{this.atgi, this.mjw, this.wnr, this.kzn, this.bx, this.vlz, this.oje, this.ywl, this.iol, this.fdc, this.pdr, this.gxa, this.dvs, this.jfh, this.kn, this.one, this.uqa, this.aow, this.ige, this.kck, this.ph, this.cuh, this.fn, this.dcy, this.lightMode, this.iconsSetting, this.mfm, this.udf, this.ipq, this.ypn, this.xhm, this.pzk, this.mtp, this.san, this.izr, this.nwi});
                                                                                        var12 = 0;
                                                                                        var84 = new StringBuilder("\uc0bc\u40b1\u00b4\u40b0\u80b5\u40b2\u40b1\u80b5\uc0b3");
                                                                                        block93: while (true) {
                                                                                            var1 = -186416892;
                                                                                            while (true) {
                                                                                                switch ((var1 - 2096119932 ^ 1448259238) + 1785651666 + 634096856 - 1719657886 ^ 731310202) {
                                                                                                    default: {
                                                                                                        var13 = var84;
                                                                                                        if (var12 >= 7) ** GOTO lbl403
                                                                                                        var224 = var84.charAt(var12);
                                                                                                        var227 = (char)(((((((var224 & 65024) >> 9 | var224 << 7) + 25 & 65024) >> 9 | ((var224 & 65024) >> 9 | var224 << 7) + 25 << 7) & 63488) >> 11 | ((((var224 & 65024) >> 9 | var224 << 7) + 25 & 65024) >> 9 | ((var224 & 65024) >> 9 | var224 << 7) + 25 << 7) << 5) - 154);
                                                                                                        var84.setCharAt(var12, (char)(((((((var224 & 65024) >> 9 | var224 << 7) + 25 & 65024) >> 9 | ((var224 & 65024) >> 9 | var224 << 7) + 25 << 7) & 63488) >> 11 | ((((var224 & 65024) >> 9 | var224 << 7) + 25 & 65024) >> 9 | ((var224 & 65024) >> 9 | var224 << 7) + 25 << 7) << 5) - 154));
                                                                                                        ++var12;
                                                                                                        ** GOTO lbl568
lbl403:
                                                                                                        // 1 sources

                                                                                                        var1 = 407722390;
                                                                                                        break;
                                                                                                    }
                                                                                                    case -1487228968: {
                                                                                                        var13 = var84;
                                                                                                        if (var12 >= 6) ** GOTO lbl416
                                                                                                        var219 = var84.charAt(var12) + 148 + 232;
                                                                                                        var686 = (var219 & 64512) >> 10;
                                                                                                        var220 = (var219 & 64512) >> 10 | var219 << 6;
                                                                                                        var687 = (((var219 & 64512) >> 10 | var219 << 6) & 65504) >> 5;
                                                                                                        var221 = (char)((((var686 | var219 << 6) & 65504) >> 5 | ((var219 & 64512) >> 10 | var219 << 6) << 11) + 200);
                                                                                                        var84.setCharAt(var12, (char)((var687 | var220 << 11) + 200));
                                                                                                        ++var12;
                                                                                                        ** GOTO lbl564
lbl416:
                                                                                                        // 1 sources

                                                                                                        var1 = 1922281597;
                                                                                                        break;
                                                                                                    }
                                                                                                    case -1172600348: {
                                                                                                        var13 = var84;
                                                                                                        if (var12 >= 4) ** GOTO lbl426
                                                                                                        var213 = var84.charAt(var12);
                                                                                                        var216 = (char)(((((((var213 & 65535) >> 0 | var213 << 16) - 165 & 65520) >> 4 | ((var213 & 65535) >> 0 | var213 << 16) - 165 << 12) & 32768) >> 15 | ((((var213 & 65535) >> 0 | var213 << 16) - 165 & 65520) >> 4 | ((var213 & 65535) >> 0 | var213 << 16) - 165 << 12) << 1) ^ 245);
                                                                                                        var84.setCharAt(var12, (char)(((((((var213 & 65535) >> 0 | var213 << 16) - 165 & 65520) >> 4 | ((var213 & 65535) >> 0 | var213 << 16) - 165 << 12) & 32768) >> 15 | ((((var213 & 65535) >> 0 | var213 << 16) - 165 & 65520) >> 4 | ((var213 & 65535) >> 0 | var213 << 16) - 165 << 12) << 1) ^ 245));
                                                                                                        ++var12;
                                                                                                        ** GOTO lbl576
lbl426:
                                                                                                        // 1 sources

                                                                                                        var1 = 380757303;
                                                                                                        break;
                                                                                                    }
                                                                                                    case -502221802: {
                                                                                                        var13 = var84;
                                                                                                        if (var12 >= 4) ** GOTO lbl439
                                                                                                        var208 = var84.charAt(var12);
                                                                                                        var681 = (var208 & 57344) >> 13;
                                                                                                        var209 = (var208 & 57344) >> 13 | var208 << 3;
                                                                                                        var682 = (((var208 & 57344) >> 13 | var208 << 3) & 61440) >> 12;
                                                                                                        var210 = (char)((((var681 | var208 << 3) & 61440) >> 12 | ((var208 & 57344) >> 13 | var208 << 3) << 4) - 188 - 198 ^ 95);
                                                                                                        var84.setCharAt(var12, (char)((var682 | var209 << 4) - 188 - 198 ^ 95));
                                                                                                        ++var12;
                                                                                                        ** GOTO lbl566
lbl439:
                                                                                                        // 1 sources

                                                                                                        var1 = -1890839993;
                                                                                                        break;
                                                                                                    }
                                                                                                    case -35623653: {
                                                                                                        var13 = var84;
                                                                                                        if (var12 >= 7) ** GOTO lbl449
                                                                                                        var202 = var84.charAt(var12) ^ 223;
                                                                                                        var205 = (char)((((((var202 & 65520) >> 4 | var202 << 12) - 212 & 63488) >> 11 | ((var202 & 65520) >> 4 | var202 << 12) - 212 << 5) & 49152) >> 14 | ((((var202 & 65520) >> 4 | var202 << 12) - 212 & 63488) >> 11 | ((var202 & 65520) >> 4 | var202 << 12) - 212 << 5) << 2);
                                                                                                        var84.setCharAt(var12, (char)((((((var202 & 65520) >> 4 | var202 << 12) - 212 & 63488) >> 11 | ((var202 & 65520) >> 4 | var202 << 12) - 212 << 5) & 49152) >> 14 | ((((var202 & 65520) >> 4 | var202 << 12) - 212 & 63488) >> 11 | ((var202 & 65520) >> 4 | var202 << 12) - 212 << 5) << 2));
                                                                                                        ++var12;
                                                                                                        ** GOTO lbl572
lbl449:
                                                                                                        // 1 sources

                                                                                                        var1 = 1413278056;
                                                                                                        break;
                                                                                                    }
                                                                                                    case 1033813783: {
                                                                                                        var13 = var84;
                                                                                                        if (var12 >= 5) ** GOTO lbl462
                                                                                                        var197 = var84.charAt(var12);
                                                                                                        var676 = (var197 & 65408) >> 7;
                                                                                                        var198 = ((var197 & 65408) >> 7 | var197 << 9) + 130;
                                                                                                        var677 = (((var197 & 65408) >> 7 | var197 << 9) + 130 & 49152) >> 14;
                                                                                                        var199 = (char)((((var676 | var197 << 9) + 130 & 49152) >> 14 | ((var197 & 65408) >> 7 | var197 << 9) + 130 << 2) + 104 ^ 244);
                                                                                                        var84.setCharAt(var12, (char)((var677 | var198 << 2) + 104 ^ 244));
                                                                                                        ++var12;
                                                                                                        ** GOTO lbl562
lbl462:
                                                                                                        // 1 sources

                                                                                                        var1 = -1496134209;
                                                                                                        break;
                                                                                                    }
                                                                                                    case 1426868033: {
                                                                                                        var13 = var84;
                                                                                                        if (var12 >= 3) ** GOTO lbl475
                                                                                                        var192 = var84.charAt(var12) - 51 - 91;
                                                                                                        var674 = (var192 & 65532) >> 2;
                                                                                                        var193 = (var192 & 65532) >> 2 | var192 << 14;
                                                                                                        var675 = (((var192 & 65532) >> 2 | var192 << 14) & 65534) >> 1;
                                                                                                        var194 = (char)((((var674 | var192 << 14) & 65534) >> 1 | ((var192 & 65532) >> 2 | var192 << 14) << 15) + 155);
                                                                                                        var84.setCharAt(var12, (char)((var675 | var193 << 15) + 155));
                                                                                                        ++var12;
                                                                                                        ** GOTO lbl574
lbl475:
                                                                                                        // 1 sources

                                                                                                        var1 = 1155081333;
                                                                                                        break;
                                                                                                    }
                                                                                                    case 1623891776: {
                                                                                                        var13 = var84;
                                                                                                        if (var12 < 9) {
                                                                                                            var186 = var84.charAt(var12) ^ 241 ^ 88;
                                                                                                            var189 = (char)((((((var186 & 65520) >> 4 | var186 << 12) & 64512) >> 10 | ((var186 & 65520) >> 4 | var186 << 12) << 6) & 65535) >> 0 | ((((var186 & 65520) >> 4 | var186 << 12) & 64512) >> 10 | ((var186 & 65520) >> 4 | var186 << 12) << 6) << 16);
                                                                                                            var84.setCharAt(var12, (char)((((((var186 & 65520) >> 4 | var186 << 12) & 64512) >> 10 | ((var186 & 65520) >> 4 | var186 << 12) << 6) & 65535) >> 0 | ((((var186 & 65520) >> 4 | var186 << 12) & 64512) >> 10 | ((var186 & 65520) >> 4 | var186 << 12) << 6) << 16));
                                                                                                            ++var12;
                                                                                                            continue block93;
                                                                                                        }
                                                                                                        var1 = 52318537;
                                                                                                        break;
                                                                                                    }
                                                                                                    case 1799519625: {
                                                                                                        var13 = var84;
                                                                                                        if (var12 >= 3) ** GOTO lbl502
                                                                                                        var179 = var84.charAt(var12);
                                                                                                        var667 = (var179 & 32768) >> 15;
                                                                                                        var180 = ((var179 & 32768) >> 15 | var179 << 1) + 23;
                                                                                                        var668 = (((var179 & 32768) >> 15 | var179 << 1) + 23 & 57344) >> 13;
                                                                                                        var181 = ((var667 | var179 << 1) + 23 & 57344) >> 13 | ((var179 & 32768) >> 15 | var179 << 1) + 23 << 3;
                                                                                                        var667 = ((var668 | var180 << 3) & 57344) >> 13;
                                                                                                        var182 = ((var668 | var180 << 3) & 57344) >> 13 | var181 << 3;
                                                                                                        var670 = ((((var668 | var180 << 3) & 57344) >> 13 | var181 << 3) & 65024) >> 9;
                                                                                                        var183 = (char)(((var667 | var181 << 3) & 65024) >> 9 | (((var668 | var180 << 3) & 57344) >> 13 | var181 << 3) << 7);
                                                                                                        var84.setCharAt(var12, (char)(var670 | var182 << 7));
                                                                                                        ++var12;
                                                                                                        ** GOTO lbl578
lbl502:
                                                                                                        // 1 sources

                                                                                                        var1 = 1855043325;
                                                                                                        break;
                                                                                                    }
                                                                                                    case 1931882668: {
                                                                                                        var13 = var84;
                                                                                                        if (var12 >= 7) ** GOTO lbl512
                                                                                                        var175 = var84.charAt(var12) - 48 + 104 + 59;
                                                                                                        var176 = (char)(((var175 & 64512) >> 10 | var175 << 6) - 161);
                                                                                                        var84.setCharAt(var12, (char)(((var175 & 64512) >> 10 | var175 << 6) - 161));
                                                                                                        ++var12;
                                                                                                        ** GOTO lbl570
lbl512:
                                                                                                        // 1 sources

                                                                                                        var1 = -377380943;
                                                                                                    }
                                                                                                }
                                                                                                switch ((var1 + 1538774555 - 715643701 ^ 1523048828) + 1994131449 + 414537642 - 1128275472) {
                                                                                                    default: {
                                                                                                        HudRegistry.jkv(var13.toString(), (BiConsumer<Integer, Integer>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)V, lambda$new$1(java.lang.Integer java.lang.Integer ), (Ljava/lang/Integer;Ljava/lang/Integer;)V)((Hud)this));
                                                                                                        return;
                                                                                                    }
                                                                                                    case -1153765658: {
                                                                                                        HudRegistry.jkv(var13.toString(), (BiConsumer<Integer, Integer>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)V, lambda$new$2(java.lang.Integer java.lang.Integer ), (Ljava/lang/Integer;Ljava/lang/Integer;)V)((Hud)this));
                                                                                                        var12 = 0;
                                                                                                        var84 = new StringBuilder("\u3003\u6603\u7603\u6403");
                                                                                                        ** GOTO lbl566
                                                                                                    }
                                                                                                    case -646550676: {
                                                                                                        HudRegistry.jkv(var13.toString(), (BiConsumer<Integer, Integer>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)V, lambda$new$3(java.lang.Integer java.lang.Integer ), (Ljava/lang/Integer;Ljava/lang/Integer;)V)((Hud)this));
                                                                                                        var12 = 0;
                                                                                                        var84 = new StringBuilder("\uae1c\uee20\u8e1f\uae21\u8e20\uae1f\u6e21");
                                                                                                        ** GOTO lbl568
                                                                                                    }
                                                                                                    case -420663836: {
                                                                                                        HudRegistry.jkv(var13.toString(), (BiConsumer<Integer, Integer>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)V, lambda$new$4(java.lang.Integer java.lang.Integer ), (Ljava/lang/Integer;Ljava/lang/Integer;)V)((Hud)this));
                                                                                                        var12 = 0;
                                                                                                        var84 = new StringBuilder("\u05cd\u0585\u057d\u0535");
                                                                                                        ** GOTO lbl576
                                                                                                    }
                                                                                                    case 297243186: {
                                                                                                        HudRegistry.jkv(var13.toString(), (BiConsumer<Integer, Integer>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)V, lambda$new$5(java.lang.Integer java.lang.Integer ), (Ljava/lang/Integer;Ljava/lang/Integer;)V)((Hud)this));
                                                                                                        var12 = 0;
                                                                                                        var84 = new StringBuilder("\uc6bf\uc49f\uc47f\uc49f\uc2bf");
                                                                                                        break;
                                                                                                    }
                                                                                                    case 735856325: {
                                                                                                        HudRegistry.jkv(var13.toString(), (BiConsumer<Integer, Integer>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)V, lambda$new$6(java.lang.Integer java.lang.Integer ), (Ljava/lang/Integer;Ljava/lang/Integer;)V)((Hud)this));
                                                                                                        var12 = 0;
                                                                                                        var84 = new StringBuilder("\ufe41\ufe57\ufe57\u7e59\u7e52\ufe59");
                                                                                                        ** GOTO lbl564
                                                                                                    }
                                                                                                    case 1169525682: {
                                                                                                        HudRegistry.jkv(var13.toString(), (BiConsumer<Integer, Integer>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)V, lambda$new$7(java.lang.Integer java.lang.Integer ), (Ljava/lang/Integer;Ljava/lang/Integer;)V)((Hud)this));
                                                                                                        var12 = 0;
                                                                                                        var84 = new StringBuilder("\ua390\u3f91\u5391\u2f91\u1791\u6791\u4f91");
                                                                                                        ** GOTO lbl570
                                                                                                    }
                                                                                                    case 1609299603: {
                                                                                                        HudRegistry.jkv(var13.toString(), (BiConsumer<Integer, Integer>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)V, lambda$new$8(java.lang.Integer java.lang.Integer ), (Ljava/lang/Integer;Ljava/lang/Integer;)V)((Hud)this));
                                                                                                        var12 = 0;
                                                                                                        var84 = new StringBuilder("\u0d95\ued92\u8d91\u2d92\ued92\ucd92\u6d91");
                                                                                                        ** GOTO lbl572
                                                                                                    }
                                                                                                    case 1767326452: {
                                                                                                        HudRegistry.jkv(var13.toString(), (BiConsumer<Integer, Integer>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)V, lambda$new$9(java.lang.Integer java.lang.Integer ), (Ljava/lang/Integer;Ljava/lang/Integer;)V)((Hud)this));
                                                                                                        var12 = 0;
                                                                                                        var84 = new StringBuilder("\ufe5d\ufe3d\ufe55");
                                                                                                        ** GOTO lbl574
                                                                                                    }
                                                                                                    case 2072002490: {
                                                                                                        HudRegistry.jkv(var13.toString(), (BiConsumer<Integer, Integer>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)V, lambda$new$10(java.lang.Integer java.lang.Integer ), (Ljava/lang/Integer;Ljava/lang/Integer;)V)((Hud)this));
                                                                                                        var12 = 0;
                                                                                                        var84 = new StringBuilder("\u80fc\u8134\u8140");
                                                                                                        ** GOTO lbl578
                                                                                                    }
                                                                                                }
lbl562:
                                                                                                // 2 sources

                                                                                                var1 = 923771203;
                                                                                                continue;
lbl564:
                                                                                                // 2 sources

                                                                                                var1 = -1305259860;
                                                                                                continue;
lbl566:
                                                                                                // 2 sources

                                                                                                var1 = 1183432258;
                                                                                                continue;
lbl568:
                                                                                                // 2 sources

                                                                                                var1 = 1325724392;
                                                                                                continue;
lbl570:
                                                                                                // 2 sources

                                                                                                var1 = -174775832;
                                                                                                continue;
lbl572:
                                                                                                // 2 sources

                                                                                                var1 = 2010747759;
                                                                                                continue;
lbl574:
                                                                                                // 2 sources

                                                                                                var1 = 2141374725;
                                                                                                continue;
lbl576:
                                                                                                // 2 sources

                                                                                                var1 = -1368344912;
                                                                                                continue;
lbl578:
                                                                                                // 2 sources

                                                                                                var1 = -1103568195;
                                                                                            }
                                                                                            break;
                                                                                        }
                                                                                    }
                                                                                    case -1570767331: {
                                                                                        var10000.vlz = var18.aud(var10002.toString());
                                                                                        var10000 = this;
                                                                                        var10002 = new StringBuilder("$ #");
                                                                                        for (var10001 = 0; var10001 < 3; ++var10001) {
                                                                                            var372 = var10002.charAt(var10001);
                                                                                            var373 = (char)(((var372 & 65535) >> 0 | var372 << 16) + 19 + 157 ^ 82 ^ 210);
                                                                                            var10002.setCharAt(var10001, (char)(((var372 & 65535) >> 0 | var372 << 16) + 19 + 157 ^ 82 ^ 210));
                                                                                        }
                                                                                        var18 = new BooleanSetting(var10002.toString(), true);
                                                                                        var104 = 0;
                                                                                        var240 = new StringBuilder("\u18f4\uf4f4\ue8f4\u88f4\u98f4\ud4f3\u98f4\uc0f4\u9cf4\u8cf4\uc0f4\u9cf4\ud4f3\u04f4\u14f4\u18f4\ud4f3\ud0f4\u98f4\ud4f3\ud0f4\ud4f3\u98f4\uc0f4\u94f4\ud0f4\u9cf4\ud0f4\u84f4\uc0f4\ud4f3\uc0f4\ue4f4\uc0f4\ue0f4\uc0f4\uecf4\u84f4");
                                                                                        break block126;
                                                                                    }
                                                                                    case -1208818410: {
                                                                                        var10000.oje = var18.aud(var10002.toString());
                                                                                        var10000 = this;
                                                                                        var10002 = new StringBuilder("\u47f6\uc7f9\u87fa");
                                                                                        for (var10001 = 0; var10001 < 3; ++var10001) {
                                                                                            var366 = var10002.charAt(var10001);
                                                                                            var369 = (char)(((((((var366 & 64512) >> 10 | var366 << 6) - 162 & 63488) >> 11 | ((var366 & 64512) >> 10 | var366 << 6) - 162 << 5) & 65024) >> 9 | ((((var366 & 64512) >> 10 | var366 << 6) - 162 & 63488) >> 11 | ((var366 & 64512) >> 10 | var366 << 6) - 162 << 5) << 7) + 116);
                                                                                            var10002.setCharAt(var10001, (char)(((((((var366 & 64512) >> 10 | var366 << 6) - 162 & 63488) >> 11 | ((var366 & 64512) >> 10 | var366 << 6) - 162 << 5) & 65024) >> 9 | ((((var366 & 64512) >> 10 | var366 << 6) - 162 & 63488) >> 11 | ((var366 & 64512) >> 10 | var366 << 6) - 162 << 5) << 7) + 116));
                                                                                        }
                                                                                        var18 = new BooleanSetting(var10002.toString(), true);
                                                                                        var104 = 0;
                                                                                        var240 = new StringBuilder("v\u805bXdf\u803f\u805e\u8059X^Zf\u803f\u8067]\u8066\u803ff]^X\u8058\u805d\u803f_f\u803f_\u803ff]\u8067_\u8066_\u8065]\u803f]\u8059]Y]\u8058\u8065");
                                                                                        break block128;
                                                                                    }
                                                                                    case -1072972923: {
                                                                                        var10000.bx = var18.aud(var10002.toString());
                                                                                        var10000 = this;
                                                                                        var10002 = new StringBuilder("\u9f58\ud158\udb58\ucd58");
                                                                                        for (var10001 = 0; var10001 < 4; ++var10001) {
                                                                                            var360 = var10002.charAt(var10001) - 15;
                                                                                            var363 = (char)((((((var360 & 65535) >> 0 | var360 << 16) + 183 & 65024) >> 9 | ((var360 & 65535) >> 0 | var360 << 16) + 183 << 7) & 0) >> 16 | ((((var360 & 65535) >> 0 | var360 << 16) + 183 & 65024) >> 9 | ((var360 & 65535) >> 0 | var360 << 16) + 183 << 7) << 0);
                                                                                            var10002.setCharAt(var10001, (char)((((((var360 & 65535) >> 0 | var360 << 16) + 183 & 65024) >> 9 | ((var360 & 65535) >> 0 | var360 << 16) + 183 << 7) & 0) >> 16 | ((((var360 & 65535) >> 0 | var360 << 16) + 183 & 65024) >> 9 | ((var360 & 65535) >> 0 | var360 << 16) + 183 << 7) << 0));
                                                                                        }
                                                                                        var18 = new BooleanSetting(var10002.toString(), true);
                                                                                        var104 = 0;
                                                                                        var240 = new StringBuilder("\u10c0\u60df\ud0df\u50de\u10de\ue0c4\ue0df\u70df\uc0df\u50df\ue0c4\uf0c0\u10de\ue0c4\uf0c0\ue0c4\u10de\u30df\ue0df\uf0c0\u00de\uf0c0\u20de\u30df\ue0c4\u30df\ua0df\u30df\ub0df\u30df\uc0df\u20de");
                                                                                        break block140;
                                                                                    }
                                                                                    case -839949562: {
                                                                                        var10000.jfh = var18.aud(var10002.toString());
                                                                                        var10000 = this;
                                                                                        var10002 = new StringBuilder("\u4000\u8008\uc004\u4005\uc006\u8009\uc00a");
                                                                                        for (var10001 = 0; var10001 < 7; ++var10001) {
                                                                                            var313 = var10002.charAt(var10001);
                                                                                            var763 = (var313 & 65535) >> 0;
                                                                                            var314 = (var313 & 65535) >> 0 | var313 << 16;
                                                                                            var764 = (((var313 & 65535) >> 0 | var313 << 16) & 49152) >> 14;
                                                                                            var315 = (((var763 | var313 << 16) & 49152) >> 14 | ((var313 & 65535) >> 0 | var313 << 16) << 2) + 78;
                                                                                            var763 = ((var764 | var314 << 2) + 78 & 49152) >> 14;
                                                                                            var316 = ((var764 | var314 << 2) + 78 & 49152) >> 14 | var315 << 2;
                                                                                            var766 = ((((var764 | var314 << 2) + 78 & 49152) >> 14 | var315 << 2) & 65532) >> 2;
                                                                                            var317 = (char)(((var763 | var315 << 2) & 65532) >> 2 | (((var764 | var314 << 2) + 78 & 49152) >> 14 | var315 << 2) << 14);
                                                                                            var10002.setCharAt(var10001, (char)(var766 | var316 << 14));
                                                                                        }
                                                                                        var33 = new NumberSetting(var10002.toString(), 0.0, 1.0, 0.75, 0.05000000074505806);
                                                                                        var120 = 0;
                                                                                        var240 = new StringBuilder("\u3f13\ubf0e\udf0e\u9f0d\u5f0d\ubf0e\u9f0e\u3f0d\u1f07\u9f0d\u1f0e\u7f0f\u1f07\ubf0e\u1f0d\uff0f\u3f0f\uff0e\u9f0d\uff0c\u1f07\ubf0e\udf0f\u1f07\u1f12\u7f11\u9f13\u1f07\u7f0f\u9f0e\u7f0f\u7f0e\u7f0f\udf0e\u9f0d\u3f0d");
                                                                                        var1 = 1452385087;
                                                                                        break;
                                                                                    }
                                                                                    case -804383013: {
                                                                                        var10000.uqa = var18.aud(var10002.toString());
                                                                                        var10000 = this;
                                                                                        var10002 = new StringBuilder("\u826d\u9c6d\ue66d\u9c6d\uc26d\u1e6d\u806d\uec6d\ud26d\ue46d");
                                                                                        for (var10001 = 0; var10001 < 10; ++var10001) {
                                                                                            var309 = var10002.charAt(var10001) ^ 109;
                                                                                            var310 = (char)((((var309 & 65024) >> 9 | var309 << 7) ^ 21 ^ 132) - 126);
                                                                                            var10002.setCharAt(var10001, (char)((((var309 & 65024) >> 9 | var309 << 7) ^ 21 ^ 132) - 126));
                                                                                        }
                                                                                        var33 = new NumberSetting(var10002.toString(), 60.0, 200.0, 120.0, 5.0);
                                                                                        var120 = 0;
                                                                                        var240 = new StringBuilder("\u0244\u0fac\u0faa\u0fb6\u0fa2\u0fac\u0fa6\u0fa4\u01fe\u0fb6\u0f8e\u0f98\u01fe\u0fa4\u0f90\u0fb2\u0f98\u01fe\u0fac\u0f9a\u01fe\u0fb6\u0f8e\u0f98\u01fe\u0fa2\u0f80\u0f96\u0f80\u0fa2");
                                                                                        var1 = -574431832;
                                                                                        break;
                                                                                    }
                                                                                    case -771437209: {
                                                                                        var10000.gxa = var18.aud(var10002.toString());
                                                                                        var10000 = this;
                                                                                        var10002 = new StringBuilder("\u19fe\u40fe\u45fe\u3cfe\u36fe\u4afe\u44fe");
                                                                                        for (var10001 = 0; var10001 < 7; ++var10001) {
                                                                                            var303 = var10002.charAt(var10001);
                                                                                            var306 = (char)(((((((var303 & 49152) >> 14 | var303 << 2) + 5 & 64512) >> 10 | ((var303 & 49152) >> 14 | var303 << 2) + 5 << 6) & 65535) >> 0 | ((((var303 & 49152) >> 14 | var303 << 2) + 5 & 64512) >> 10 | ((var303 & 49152) >> 14 | var303 << 2) + 5 << 6) << 16) + 239);
                                                                                            var10002.setCharAt(var10001, (char)(((((((var303 & 49152) >> 14 | var303 << 2) + 5 & 64512) >> 10 | ((var303 & 49152) >> 14 | var303 << 2) + 5 << 6) & 65535) >> 0 | ((((var303 & 49152) >> 14 | var303 << 2) + 5 & 64512) >> 10 | ((var303 & 49152) >> 14 | var303 << 2) + 5 << 6) << 16) + 239));
                                                                                        }
                                                                                        var18 = new BooleanSetting(var10002.toString(), true);
                                                                                        var104 = 0;
                                                                                        var240 = new StringBuilder("\u6061\u6076\u607d\u6085\u6081\u602e\u607b\u607d\u6072\u6083\u607a\u6073\u602e\u6079\u6073\u6087\u6070\u6077\u607c\u6072\u6081");
                                                                                        break block129;
                                                                                    }
                                                                                    case -707426149: {
                                                                                        var10000.iol = var18.aud(var10002.toString());
                                                                                        var10000 = this;
                                                                                        var10002 = new StringBuilder("\ube72\u1e74\u1e74\u3674\uc673\uee73\u1674\uae73\u4674\uce73\u3e74");
                                                                                        for (var10001 = 0; var10001 < 11; ++var10001) {
                                                                                            var298 = var10002.charAt(var10001) - 47 - 66;
                                                                                            var757 = (var298 & 65024) >> 9;
                                                                                            var299 = ((var298 & 65024) >> 9 | var298 << 7) + 45;
                                                                                            var758 = (((var298 & 65024) >> 9 | var298 << 7) + 45 & 65532) >> 2;
                                                                                            var300 = (char)(((var757 | var298 << 7) + 45 & 65532) >> 2 | ((var298 & 65024) >> 9 | var298 << 7) + 45 << 14);
                                                                                            var10002.setCharAt(var10001, (char)(var758 | var299 << 14));
                                                                                        }
                                                                                        var18 = new BooleanSetting(var10002.toString(), true);
                                                                                        var104 = 0;
                                                                                        var240 = new StringBuilder("\u2887\u3307\u3687\u3a87\u3887\u0f07\u3707\u3507\u2f87\u3b87\u3187\u3807\u0f07\u3087\u3687\u3687\u3807\u3107\u3387\u3607\u2f87\u3907\u3187\u3887");
                                                                                        break block131;
                                                                                    }
                                                                                    case -633102704: {
                                                                                        var10000.kck = var18.aud(var10002.toString());
                                                                                        var10000 = this;
                                                                                        var10002 = new StringBuilder("\u97fa\ud7f2\u17f4\u57f1\u97f0\u57f1\ud7ff\u57ff\u17f4\u57f1\ud7f2\u97f2\u17cf\u17f8\u57f4\u97f3\u57ff\u17f4\u57f1\ud7f2\u97f2");
                                                                                        for (var10001 = 0; var10001 < 21; ++var10001) {
                                                                                            var292 = var10002.charAt(var10001) ^ 24;
                                                                                            var755 = (var292 & 64512) >> 10;
                                                                                            var293 = ((var292 & 64512) >> 10 | var292 << 6) - 6;
                                                                                            var756 = (((var292 & 64512) >> 10 | var292 << 6) - 6 & 65520) >> 4;
                                                                                            var294 = (char)((((var755 | var292 << 6) - 6 & 65520) >> 4 | ((var292 & 64512) >> 10 | var292 << 6) - 6 << 12) + 197);
                                                                                            var10002.setCharAt(var10001, (char)((var756 | var293 << 12) + 197));
                                                                                        }
                                                                                        var33 = new NumberSetting(var10002.toString(), 1000.0, 5000.0, 2500.0, 100.0);
                                                                                        var120 = 0;
                                                                                        var240 = new StringBuilder("\ubc64\u0a65\u1a65\u6c64\u0465\u0a65\u0865\ufa64\u6c64\u0865\u0a65\u1465\ufe64\uf864\ufe64\uf264\uee64\u1465\ufe64\u0a65\u0865\u1265\u6c64\u1265\u1465\uee64\u1e65\u6c64\u1865\ufe64\u1265\ufe64\uf064\u0465\uf664\u6c64\u7c64\u0665\u1265\u7e64");
                                                                                        var1 = 1980716933;
                                                                                        break;
                                                                                    }
                                                                                    case -512134215: {
                                                                                        var10000.dvs = var18.aud(var10002.toString());
                                                                                        var10000 = this;
                                                                                        var10002 = new StringBuilder("\u0950\u0858\u0780\u0868\u0810\u0868\u0838\u0828\u0780\u0868\u0858\u0850\u07b8");
                                                                                        for (var10001 = 0; var10001 < 13; ++var10001) {
                                                                                            var286 = var10002.charAt(var10001);
                                                                                            var289 = (char)(((((((var286 & 65520) >> 4 | var286 << 12) + 40 ^ 154) & 65532) >> 2 | (((var286 & 65520) >> 4 | var286 << 12) + 40 ^ 154) << 14) & 57344) >> 13 | (((((var286 & 65520) >> 4 | var286 << 12) + 40 ^ 154) & 65532) >> 2 | (((var286 & 65520) >> 4 | var286 << 12) + 40 ^ 154) << 14) << 3);
                                                                                            var10002.setCharAt(var10001, (char)(((((((var286 & 65520) >> 4 | var286 << 12) + 40 ^ 154) & 65532) >> 2 | (((var286 & 65520) >> 4 | var286 << 12) + 40 ^ 154) << 14) & 57344) >> 13 | (((((var286 & 65520) >> 4 | var286 << 12) + 40 ^ 154) & 65532) >> 2 | (((var286 & 65520) >> 4 | var286 << 12) + 40 ^ 154) << 14) << 3));
                                                                                        }
                                                                                        var18 = new BooleanSetting(var10002.toString(), true);
                                                                                        var104 = 0;
                                                                                        var240 = new StringBuilder("\ubdff\uc87f\ucbff\ucfff\ucdff\ua47f\uce7f\ucbff\uc7ff\uc7ff\uca7f\uc6ff\ua47f\ucb7f\ucbff\uce7f\uc8ff\uc77f\uc8ff\uc5ff\uc4ff\uce7f\uc8ff\ucbff\ucb7f\ucdff");
                                                                                        break block130;
                                                                                    }
                                                                                    default: {
                                                                                        var10000.fdc = var18.aud(var10002.toString());
                                                                                        var10000 = this;
                                                                                        var10002 = new StringBuilder("\u5fe1\uffeb\u1fe8\uffeb\u5fe5");
                                                                                        for (var10001 = 0; var10001 < 5; ++var10001) {
                                                                                            var282 = var10002.charAt(var10001) ^ 27;
                                                                                            var283 = (char)((((var282 & 57344) >> 13 | var282 << 3) ^ 54) + 147 ^ 37);
                                                                                            var10002.setCharAt(var10001, (char)((((var282 & 57344) >> 13 | var282 << 3) ^ 54) + 147 ^ 37));
                                                                                        }
                                                                                        var18 = new BooleanSetting(var10002.toString(), true);
                                                                                        var104 = 0;
                                                                                        var240 = new StringBuilder("\u02e8\u04c0\u0488\u03c8\u03e8\u0280\u03f0\u0478\u0460\u0478\u03f0\u0280\u03c8\u04b8\u03e0\u04c0\u0280\u0490\u0458\u0478\u03f0\u0470\u0438\u0280\u0458\u0490\u03e0\u04b8\u03e0\u04b8\u0458\u03e8");
                                                                                        break block134;
                                                                                    }
                                                                                    case -443766031: {
                                                                                        var10000.ywl = var18.aud(var10002.toString());
                                                                                        var10000 = this;
                                                                                        var10002 = new StringBuilder("\u0d79\u08b9\u0a59\u0879\u0959\u0a79\u0839");
                                                                                        for (var10001 = 0; var10001 < 7; ++var10001) {
                                                                                            var278 = var10002.charAt(var10001) + 242 ^ 107;
                                                                                            var279 = (char)(((var278 & 65504) >> 5 | var278 << 11) + 130 ^ 191);
                                                                                            var10002.setCharAt(var10001, (char)(((var278 & 65504) >> 5 | var278 << 11) + 130 ^ 191));
                                                                                        }
                                                                                        var18 = new BooleanSetting(var10002.toString(), true);
                                                                                        var104 = 0;
                                                                                        var240 = new StringBuilder("\u2068\u5069\ue069\u4069\u5069\u206a\u306a\uff95\ud069\uf069\u4069\u506a\uc069\u5069\uff95\u1069\u206a\u206a\u1069\u906a\uff95\uc069\u9069\u306a\u406a");
                                                                                        break block132;
                                                                                    }
                                                                                    case 869489599: {
                                                                                        var10000.kzn = var18.aud(var10002.toString());
                                                                                        var10000 = this;
                                                                                        var10002 = new StringBuilder("\ufeac\u001b\u0007\u001f");
                                                                                        for (var10001 = 0; var10001 < 4; ++var10001) {
                                                                                            var10002.setCharAt(var10001, (char)((var10002.charAt(var10001) + 233 + 107 - 180 ^ 181) + 91));
                                                                                        }
                                                                                        var18 = new BooleanSetting(var10002.toString(), true);
                                                                                        var104 = 0;
                                                                                        var240 = new StringBuilder("\uff6c\uffc8\uffdc\uff7c\uffec\ufe28\ufff8\uffc4\uffd4\uff34\ufe28\uffc4\uffe0\ufe28\uffc4\uffe0\uffc0\uffdc\ufe28\uff30\uff24\ufff0");
                                                                                        break block127;
                                                                                    }
                                                                                    case 1263412483: {
                                                                                        var10000.wnr = var18.aud(var10002.toString());
                                                                                        var10000 = this;
                                                                                        var10002 = new StringBuilder("\u4f75\uef75\u1f76");
                                                                                        for (var10001 = 0; var10001 < 3; ++var10001) {
                                                                                            var272 = var10002.charAt(var10001) + 99 ^ 62;
                                                                                            var273 = (char)(((var272 & 61440) >> 12 | var272 << 4) + 239 + 243);
                                                                                            var10002.setCharAt(var10001, (char)(((var272 & 61440) >> 12 | var272 << 4) + 239 + 243));
                                                                                        }
                                                                                        var18 = new BooleanSetting(var10002.toString(), true);
                                                                                        var104 = 0;
                                                                                        var240 = new StringBuilder("^hf\u0096\u009e\u00f74X^\u00f7jd\u00f7jdtf\u00f7|z\u009c");
                                                                                        break block136;
                                                                                    }
                                                                                    case 2004616922: {
                                                                                        var10000.mjw = var18.aud(var10002.toString());
                                                                                        var10000 = this;
                                                                                        var10002 = new StringBuilder("\u2a97\u2897\u2317\u1f17\u2517\u1b97\uc2e8\u3997\u2317\u2917\u2517");
                                                                                        for (var10001 = 0; var10001 < 11; ++var10001) {
                                                                                            var268 = var10002.charAt(var10001) ^ 151;
                                                                                            var269 = (char)((((var268 & 65408) >> 7 | var268 << 9) - 4 ^ 113) + 47);
                                                                                            var10002.setCharAt(var10001, (char)((((var268 & 65408) >> 7 | var268 << 9) - 4 ^ 113) + 47));
                                                                                        }
                                                                                        var18 = new BooleanSetting(var10002.toString(), true);
                                                                                        var104 = 0;
                                                                                        var240 = new StringBuilder("\uc5ab\uc6db\uc66b\uc7eb\uc7ab\uc15b\uc65b\uc61b\uc54b\uc7cb\uc68b\uc7bb\uc15b\uc67b\uc54b\uc60b\uc68b\uc15b\uc6cb\uc67b\uc15b\uc6cb\uc67b\uc6fb\uc66b\uc15b\uc6bb\uc54b\uc7bb");
                                                                                        break block135;
                                                                                    }
                                                                                }
                                                                                block109: while (true) {
                                                                                    switch ((var1 - 751316616 ^ 753406041 ^ 1505632881) + 791450622 - 986709355 + 1528092359) {
                                                                                        case -1954379729: {
                                                                                            var10002 = var240;
                                                                                            if (var120 < 40) {
                                                                                                var628 = var240.charAt(var120) - 130 + 158;
                                                                                                var878 = (var628 & 65408) >> 7;
                                                                                                var629 = ((var628 & 65408) >> 7 | var628 << 9) - 89;
                                                                                                var879 = (((var628 & 65408) >> 7 | var628 << 9) - 89 & 65532) >> 2;
                                                                                                var630 = (char)(((var878 | var628 << 9) - 89 & 65532) >> 2 | ((var628 & 65408) >> 7 | var628 << 9) - 89 << 14);
                                                                                                var240.setCharAt(var120, (char)(var879 | var629 << 14));
                                                                                                ++var120;
                                                                                                var1 = 1980716933;
                                                                                                continue block109;
                                                                                            }
                                                                                            var1 = -1444442508;
                                                                                            break;
                                                                                        }
                                                                                        case -1408191495: {
                                                                                            var10002 = var240;
                                                                                            if (var120 < 36) {
                                                                                                var600 = var240.charAt(var120) + 252 ^ 30;
                                                                                                var874 = (var600 & 65534) >> 1;
                                                                                                var601 = (var600 & 65534) >> 1 | var600 << 15;
                                                                                                var875 = (((var600 & 65534) >> 1 | var600 << 15) & 61440) >> 12;
                                                                                                var602 = (char)((((var874 | var600 << 15) & 61440) >> 12 | ((var600 & 65534) >> 1 | var600 << 15) << 4) ^ 201);
                                                                                                var240.setCharAt(var120, (char)((var875 | var601 << 4) ^ 201));
                                                                                                ++var120;
                                                                                                var1 = 1452385087;
                                                                                                continue block109;
                                                                                            }
                                                                                            var1 = -1841905870;
                                                                                            break;
                                                                                        }
                                                                                        case -415904887: {
                                                                                            var10002 = var240;
                                                                                            if (var120 < 41) {
                                                                                                var595 = var240.charAt(var120);
                                                                                                var872 = (var595 & 65472) >> 6;
                                                                                                var596 = (var595 & 65472) >> 6 | var595 << 10;
                                                                                                var873 = (((var595 & 65472) >> 6 | var595 << 10) & 0) >> 16;
                                                                                                var595 = (char)(((((var872 | var595 << 10) & 0) >> 16 | ((var595 & 65472) >> 6 | var595 << 10) << 0) ^ 191) - 173 ^ 173);
                                                                                                var240.setCharAt(var120, (char)(((var873 | var596 << 0) ^ 191) - 173 ^ 173));
                                                                                                ++var120;
                                                                                                var1 = 257596047;
                                                                                                continue block109;
                                                                                            }
                                                                                            var1 = -1768697162;
                                                                                            break;
                                                                                        }
                                                                                        default: {
                                                                                            var10002 = var240;
                                                                                            if (var120 < 30) {
                                                                                                var590 = var240.charAt(var120) - 238;
                                                                                                var870 = (var590 & 65528) >> 3;
                                                                                                var591 = (((var590 & 65528) >> 3 | var590 << 13) ^ 209) - 235;
                                                                                                var871 = ((((var590 & 65528) >> 3 | var590 << 13) ^ 209) - 235 & 49152) >> 14;
                                                                                                var592 = (char)((((var870 | var590 << 13) ^ 209) - 235 & 49152) >> 14 | (((var590 & 65528) >> 3 | var590 << 13) ^ 209) - 235 << 2);
                                                                                                var240.setCharAt(var120, (char)(var871 | var591 << 2));
                                                                                                ++var120;
                                                                                                var1 = -574431832;
                                                                                                continue block109;
                                                                                            }
                                                                                            var1 = 1425431356;
                                                                                        }
                                                                                    }
                                                                                    switch ((var1 ^ 927661429) + 6811794 - 1155276887 + 1225659317 - 2010315000 ^ 1817638234) {
                                                                                        case -1663736805: {
                                                                                            var10000.aow = var33.oih(var10002.toString());
                                                                                            var10000 = this;
                                                                                            var10002 = new StringBuilder("\u88ac\u10ad\u38ad\u10ad\u88ad\u18ab\u88ac\u10ad\u68ad\u20ad\u30ad");
                                                                                            for (var10001 = 0; var10001 < 11; ++var10001) {
                                                                                                var354 = var10002.charAt(var10001) - 170;
                                                                                                var357 = (char)(((((((var354 & 65504) >> 5 | var354 << 11) & 57344) >> 13 | ((var354 & 65504) >> 5 | var354 << 11) << 3) & 65024) >> 9 | ((((var354 & 65504) >> 5 | var354 << 11) & 57344) >> 13 | ((var354 & 65504) >> 5 | var354 << 11) << 3) << 7) ^ 3);
                                                                                                var10002.setCharAt(var10001, (char)(((((((var354 & 65504) >> 5 | var354 << 11) & 57344) >> 13 | ((var354 & 65504) >> 5 | var354 << 11) << 3) & 65024) >> 9 | ((((var354 & 65504) >> 5 | var354 << 11) & 57344) >> 13 | ((var354 & 65504) >> 5 | var354 << 11) << 3) << 7) ^ 3));
                                                                                            }
                                                                                            var33 = new NumberSetting(var10002.toString(), 16.0, 128.0, 64.0, 8.0);
                                                                                            var120 = 0;
                                                                                            var240 = new StringBuilder("\u4900\u7400\u73c0\u4e40\u4cc0\u7400\u7440\u4d00\u6140\u4e40\u7340\u7280\u6140\u7240\u7280\u4e40\u7280\u7100\u4e40\u7380\u7400\u73c0\u6140\u4cc0\u7180\u73c0\u7200\u7280\u6140\u7400\u71c0\u6140\u4e40\u7340\u7280\u6140\u4cc0\u7180\u7240\u7180\u4cc0");
                                                                                            var1 = 257596047;
                                                                                            continue block109;
                                                                                        }
                                                                                        case 1123479521: {
                                                                                            var10000.ige = var33.oih(var10002.toString());
                                                                                            var10000 = this;
                                                                                            var10002 = new StringBuilder("\u5181\u8d81\u9981\u8d81\ud181\u8980\u4981\ub981\u8d81\ued81\u9d81\ud181\ud581");
                                                                                            for (var10001 = 0; var10001 < 13; ++var10001) {
                                                                                                var347 = var10002.charAt(var10001);
                                                                                                var783 = (var347 & 32768) >> 15;
                                                                                                var348 = (var347 & 32768) >> 15 | var347 << 1;
                                                                                                var784 = (((var347 & 32768) >> 15 | var347 << 1) & 65520) >> 4;
                                                                                                var349 = ((var783 | var347 << 1) & 65520) >> 4 | ((var347 & 32768) >> 15 | var347 << 1) << 12;
                                                                                                var783 = ((var784 | var348 << 12) & 65520) >> 4;
                                                                                                var350 = (((var784 | var348 << 12) & 65520) >> 4 | var349 << 12) - 19;
                                                                                                var786 = ((((var784 | var348 << 12) & 65520) >> 4 | var349 << 12) - 19 & 65528) >> 3;
                                                                                                var351 = (char)(((var783 | var349 << 12) - 19 & 65528) >> 3 | (((var784 | var348 << 12) & 65520) >> 4 | var349 << 12) - 19 << 13);
                                                                                                var10002.setCharAt(var10001, (char)(var786 | var350 << 13));
                                                                                            }
                                                                                            var18 = new BooleanSetting(var10002.toString(), true);
                                                                                            var104 = 0;
                                                                                            var240 = new StringBuilder("\uf6b6\uf71a\uf726\uf746\uf5fa\uf73a\uf72a\uf6ee\uf74e\uf6fe\uf732\uf736\uf5fa\uf726\uf722\uf5fa\uf732\uf6ee\uf70a\uf6ee\uf732");
                                                                                            break block125;
                                                                                        }
                                                                                        default: {
                                                                                            var10000.ph = var33.oih(var10002.toString());
                                                                                            var10000 = this;
                                                                                            var10002 = new StringBuilder("\ubf70\u7f78\u3f7e\uff78\ubf7a\uff78\u7f7b\uff7a\u3f7e\uff78\u7f78\ubf78\u3f6b\u7f73\u7f78\ubf7f\ubf78\uff79\ubf7f");
                                                                                            for (var10001 = 0; var10001 < 19; ++var10001) {
                                                                                                var331 = var10002.charAt(var10001) + 128;
                                                                                                var332 = (char)(((var331 & 49152) >> 14 | var331 << 2) + 235 - 106 ^ 13);
                                                                                                var10002.setCharAt(var10001, (char)(((var331 & 49152) >> 14 | var331 << 2) + 235 - 106 ^ 13));
                                                                                            }
                                                                                            var44 = new EnumSetting<HudCorner>(var10002.toString(), HudCorner.nx, HudCorner.class);
                                                                                            var132 = 0;
                                                                                            var240 = new StringBuilder("\u07a0\u679f\u7f9f\u5f9f\u379f\u7f9f\u0f9d\u679f\u1f9f\u0f9d\uaf9f\u4f9f\u379f\u0f9d\u879f\u079f\u7f9f\u379f\u379f\u5f9f\u0f9d\ua79f\u4f9f\u379f\u7f9f\u379f\u0f9d\u5f9f\u679f\uaf9f\u579f\u1f9f\u579f\u079f\u179f\uaf9f\u579f\u679f\u5f9f\u879f\u0f9d\u179f\u8f9f\u8f9f\u379f\u179f\u7f9f");
                                                                                            var1 = 2108515687;
                                                                                            break block109;
                                                                                        }
                                                                                        case 1578489957: {
                                                                                            var10000.kn = var33.oih(var10002.toString());
                                                                                            var10000 = this;
                                                                                            var10002 = new StringBuilder("\ue002\ua004\ud004\uf004\ubfff\u8002\ua004\uf003\u0004");
                                                                                            for (var10001 = 0; var10001 < 9; ++var10001) {
                                                                                                var324 = var10002.charAt(var10001);
                                                                                                var327 = (char)(((((((var324 & 61440) >> 12 | var324 << 4) & 57344) >> 13 | ((var324 & 61440) >> 12 | var324 << 4) << 3) & 65528) >> 3 | ((((var324 & 61440) >> 12 | var324 << 4) & 57344) >> 13 | ((var324 & 61440) >> 12 | var324 << 4) << 3) << 13) + 237 - 200);
                                                                                                var10002.setCharAt(var10001, (char)(((((((var324 & 61440) >> 12 | var324 << 4) & 57344) >> 13 | ((var324 & 61440) >> 12 | var324 << 4) << 3) & 65528) >> 3 | ((((var324 & 61440) >> 12 | var324 << 4) & 57344) >> 13 | ((var324 & 61440) >> 12 | var324 << 4) << 3) << 13) + 237 - 200));
                                                                                            }
                                                                                            var44 = new EnumSetting<HudSortMode>(var10002.toString(), HudSortMode.saa, HudSortMode.class);
                                                                                            var132 = 0;
                                                                                            var240 = new StringBuilder("\u8057\uf055\u7054Y\u4054\uf055Y\u3054\uf055\u2054\u4054Y\u4054\u8055\u5055Y\ud055\uf055\u4055\u5054\uc055\u5055Y\uc055\u9055\u3054\u4054");
                                                                                            var1 = -812795229;
                                                                                            break block109;
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                }
                                                                                block114: while (true) {
                                                                                    switch ((var1 ^ 1615613731) + 1117869097 - 310279071 + 389068741 - 2050093219 - 337511215) {
                                                                                        default: {
                                                                                            var10002 = var240;
                                                                                            if (var132 >= 47) {
                                                                                                var1 = 124872532;
                                                                                                break block114;
                                                                                            }
                                                                                            var614 = var240.charAt(var132) - 64 + 239 ^ 74;
                                                                                            var615 = (char)(((var614 & 63488) >> 11 | var614 << 5) ^ 226);
                                                                                            var240.setCharAt(var132, (char)(((var614 & 63488) >> 11 | var614 << 5) ^ 226));
                                                                                            ++var132;
                                                                                            var1 = 2108515687;
                                                                                            continue block114;
                                                                                        }
                                                                                        case 1757778429: {
                                                                                            var10002 = var240;
                                                                                            if (var132 >= 27) {
                                                                                                var1 = 1971835118;
                                                                                                break block114;
                                                                                            }
                                                                                            var610 = (var240.charAt(var132) ^ 50) + 35 - 7 ^ 133;
                                                                                            var611 = (char)((var610 & 61440) >> 12 | var610 << 4);
                                                                                            var240.setCharAt(var132, (char)((var610 & 61440) >> 12 | var610 << 4));
                                                                                            ++var132;
                                                                                            var1 = -812795229;
                                                                                            continue block114;
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                }
                                                                                switch (((var1 ^ 869539846 ^ 238306881) - 414477344 + 1684375150 ^ 920625658) + 1525158518) {
                                                                                    default: {
                                                                                        var10000.one = var44.nx(var10002.toString());
                                                                                        var10000 = this;
                                                                                        var10002 = new StringBuilder("\u7b85\u9985\ua985\ub385\u9b85\ub585\uc585");
                                                                                        for (var10001 = 0; var10001 < 7; ++var10001) {
                                                                                            var341 = var10002.charAt(var10001);
                                                                                            var344 = (char)((((((var341 & 65504) >> 5 | var341 << 11) + 196 & 65472) >> 6 | ((var341 & 65504) >> 5 | var341 << 11) + 196 << 10) - 158 & 49152) >> 14 | ((((var341 & 65504) >> 5 | var341 << 11) + 196 & 65472) >> 6 | ((var341 & 65504) >> 5 | var341 << 11) + 196 << 10) - 158 << 2);
                                                                                            var10002.setCharAt(var10001, (char)((((((var341 & 65504) >> 5 | var341 << 11) + 196 & 65472) >> 6 | ((var341 & 65504) >> 5 | var341 << 11) + 196 << 10) - 158 & 49152) >> 14 | ((((var341 & 65504) >> 5 | var341 << 11) + 196 & 65472) >> 6 | ((var341 & 65504) >> 5 | var341 << 11) + 196 << 10) - 158 << 2));
                                                                                        }
                                                                                        var18 = new BooleanSetting(var10002.toString(), false);
                                                                                        var104 = 0;
                                                                                        var240 = new StringBuilder("\u7f22\u80c6\u7f36\u80c2\u80c8\u80c1\u80d3\u7f75\u80d2\u7f36\u80bd\u80c6\u80c2\u80c7\u80cf\u7f75\u80c3\u80c7\u80c8\u80c7\u80d2\u80bd\u80c6\u80bf\u7f75\u80c1\u80be\u80be\u80c1\u80c3\u80d0");
                                                                                        break block137;
                                                                                    }
                                                                                    case 193318161: {
                                                                                        var10000.cuh = var44.nx(var10002.toString());
                                                                                        var10000 = this;
                                                                                        var10002 = new StringBuilder("\u00d1\u00b0\u00b7\u00ba\u00b9\u00ba\u00a4\u00a2\u00b7\u00ba\u00b0\u00b1\u00e3\u00d4\u00b0\u00b6\u00b1\u00a7");
                                                                                        for (var10001 = 0; var10001 < 18; ++var10001) {
                                                                                            var337 = var10002.charAt(var10001) ^ 64 ^ 169;
                                                                                            var338 = (char)(((var337 & 0) >> 16 | var337 << 0) - 195 + 217);
                                                                                            var10002.setCharAt(var10001, (char)(((var337 & 0) >> 16 | var337 << 0) - 195 + 217));
                                                                                        }
                                                                                        var18 = new BooleanSetting(var10002.toString(), false);
                                                                                        var104 = 0;
                                                                                        var240 = new StringBuilder("\ue016\u601b\uc014\uc019\ue00c\uc014\ue00c\u801a\u001b\u401a\u201b\u6014\ue00c\u001a\ue01b\u4014\u201b\ue00c\u201b\u001b\u601a\uc01b\u2014\uc01b\u8014\uc014\u601a\uc01b\u001b\u201b\u801a\ue00c\uc014\ue01a\ue01a\u4014\uc014\ua01a\ue00c\ue013\ue01a\u4014\ua01a\u4013\u801a\u4014\u201a\u4014\ua01a\uc01b\u601a\uc019\uc013");
                                                                                    }
                                                                                }
                                                                            }
                                                                            var1 = -874495842;
                                                                            continue;
                                                                        }
                                                                        var1 = -458131551;
                                                                        continue;
                                                                    }
                                                                    var1 = 2009626170;
                                                                    continue;
                                                                }
                                                                var1 = 1259456095;
                                                                continue;
                                                            }
                                                            var1 = 538227015;
                                                            continue;
                                                        }
                                                        var1 = -1652905733;
                                                        continue;
                                                    }
                                                    var1 = 499699033;
                                                    continue;
                                                }
                                                var1 = -733526551;
                                                continue;
                                            }
                                            var1 = -2078860775;
                                            continue;
                                        }
                                        var1 = -1612144098;
                                        continue;
                                    }
                                    var1 = 1428258658;
                                    continue;
                                }
                                var1 = -1474520764;
                                continue;
                            }
                            var1 = -396879794;
                            continue;
                        }
                        var1 = 881498171;
                        continue;
                    }
                    var1 = 882109661;
                    continue;
                }
                var1 = -1588987680;
            }
            break;
        }
    }

    @Override
    public void onEnable() {
        super.onEnable();
        if (!this.uxs && KryptonClient.euq.xp() != null) {
            KryptonClient.euq.xp().px().forEach(var1 -> var1.onToggle(this::sty));
            this.uxs = true;
        }
    }

    @Override
    public void onDisable() {
        super.onDisable();
    }

    public void yzfq(String var1, String var2, class_1799 var3, KryptonColor var4, long var5) {
        int var8 = -1065079529;
        var8 = this.jfh.ax() && this.isEnabled() ? -1152861416 : -758275922;
        switch (((var8 ^ 0x69CA6DC6) + 1668281539 + 471354001 - 1342948081 ^ 0x6B55D7BE) + 9710322) {
            case -2107258521: {
                return;
            }
        }
        HudEntry var7 = new HudEntry(this, var1, var2, var3, var4, var5);
        this.hou(var7);
    }

    public void gxt(NotificationType var1, String var2, String var3, class_1799 var4, long var5) {
        int var8 = -1730702746;
        var8 = this.jfh.ax() && this.isEnabled() ? -440221357 : 1847442114;
        switch (var8 + 852490300 + 1359327208 - 48441645 - 1387109787 + 1837303041 - 189251876) {
            case -23207941: {
                return;
            }
        }
        HudEntry var7 = new HudEntry(this, var1, var2, var3, var4, var5);
        this.hou(var7);
    }

    public void hou(HudEntry var1) {
        int var2 = -593652961;
        if (this.fvd.size() < 5) {
            this.fvd.add(var1);
            var2 = -52375118;
        } else {
            var2 = -12274836;
        }
        block3: while (true) {
            switch ((var2 + 640399712 + 526752471 ^ 0x643C30B5) - 264076571 + 604572361 - 779372651) {
                default: {
                    this.sj.offer(var1);
                    var2 = -52375118;
                    continue block3;
                }
                case 203774623: 
            }
            break;
        }
        this.np(var1);
    }

    public void np(HudEntry var1) {
        int var4 = 2104893360;
        if (this.fn.ax()) {
            var4 = -118484529;
            while (true) {
                switch ((var4 + 215508675 ^ 0x4536D46D) + 1263592875 - 1839536571 + 902496688 + 199850909) {
                    case -2120955549: {
                        class_3414 var3;
                        NotificationType var2 = var1.zpr();
                        class_3414 class_34142 = var3 = var2 != null ? var2.gj() : (class_3414)class_3417.field_15204.comp_349();
                        if (var3 == null) {
                            return;
                        }
                        this.mc.method_1483().method_4873((class_1113)class_1109.method_4757((class_3414)var3, (float)1.0f, (float)0.8f));
                        return;
                    }
                    case -2115247789: {
                        return;
                    }
                }
                if (this.mc != null && this.mc.method_1483() != null) {
                    var4 = 438955400;
                    continue;
                }
                var4 = 451208632;
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    public void sty(Module var1, boolean var2) {
        var6 = -1177359550;
        var3 = var1.getName().toLowerCase();
        var4 = (PlayerHudData)this.ry.computeIfAbsent(var1.getName(), (Function<Object, Object>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$sty$0(java.lang.Object ), (Ljava/lang/Object;)Ljava/lang/Object;)());
        var4.ujb = var2;
        if (var2) {
            var4.ngr = false;
        }
        var6 = -995071633;
        block17: while (true) {
            switch ((var6 ^ 383170869) + 1349992684 ^ 751352078 ^ 1083102921 ^ 1007134020 ^ 1297448214) {
                case -1352971209: {
                    if (this.jfh.ax() && this.isEnabled()) {
                        var5 = new HudEntry(this, var1.getName(), var2, var1.getCategory());
                        this.hou(var5);
                    }
                    var6 = -375342006;
                    continue block17;
                }
                case 687983800: {
                    return;
                }
                case 1070245587: {
                    var10000 = var3;
                    var10001 = 0;
                    var10002 = new StringBuilder("\u0ad4\u0b44\u0aa4");
                    block18: while (true) {
                        var6 = -1997420894;
                        while (true) {
                            switch ((var6 - 793614256 - 1983792397 + 54836519 ^ 228639873) + 493846915 - 1239915955) {
                                case -1326592022: {
                                    var10 = var10002;
                                    if (var10001 >= 8) ** GOTO lbl34
                                    var34 = var10002.charAt(var10001) - 200 ^ 184;
                                    var35 = (char)(((var34 & 65472) >> 6 | var34 << 10) - 35 - 92);
                                    var10002.setCharAt(var10001, (char)(((var34 & 65472) >> 6 | var34 << 10) - 35 - 92));
                                    ++var10001;
                                    ** GOTO lbl110
lbl34:
                                    // 1 sources

                                    var6 = -1523606183;
                                    break;
                                }
                                case -1097709731: {
                                    var10 = var10002;
                                    if (var10001 < 3) {
                                        var30 = var10002.charAt(var10001) - 175 - 197;
                                        var31 = (char)(((var30 & 65528) >> 3 | var30 << 13) - 161 ^ 236);
                                        var10002.setCharAt(var10001, (char)(((var30 & 65528) >> 3 | var30 << 13) - 161 ^ 236));
                                        ++var10001;
                                        continue block18;
                                    }
                                    var6 = -460984898;
                                    break;
                                }
                                case 1548622429: {
                                    var10 = var10002;
                                    if (var10001 >= 5) ** GOTO lbl57
                                    var25 = var10002.charAt(var10001);
                                    var45 = (var25 & 65472) >> 6;
                                    var26 = (var25 & 65472) >> 6 | var25 << 10;
                                    var46 = (((var25 & 65472) >> 6 | var25 << 10) & 65408) >> 7;
                                    var25 = (char)((((var45 | var25 << 10) & 65408) >> 7 | ((var25 & 65472) >> 6 | var25 << 10) << 9) - 160 + 12 + 161);
                                    var10002.setCharAt(var10001, (char)((var46 | var26 << 9) - 160 + 12 + 161));
                                    ++var10001;
                                    ** GOTO lbl114
lbl57:
                                    // 1 sources

                                    var6 = -1426079841;
                                    break;
                                }
                                case 1692292935: {
                                    var10 = var10002;
                                    if (var10001 >= 9) ** GOTO lbl70
                                    var20 = var10002.charAt(var10001);
                                    var43 = (var20 & 57344) >> 13;
                                    var21 = ((var20 & 57344) >> 13 | var20 << 3) - 218 + 21 - 150;
                                    var44 = (((var20 & 57344) >> 13 | var20 << 3) - 218 + 21 - 150 & 63488) >> 11;
                                    var20 = (char)(((var43 | var20 << 3) - 218 + 21 - 150 & 63488) >> 11 | ((var20 & 57344) >> 13 | var20 << 3) - 218 + 21 - 150 << 5);
                                    var10002.setCharAt(var10001, (char)(var44 | var21 << 5));
                                    ++var10001;
                                    ** GOTO lbl112
lbl70:
                                    // 1 sources

                                    var6 = -1635021074;
                                    break;
                                }
                                default: {
                                    var10 = var10002;
                                    if (var10001 >= 3) ** GOTO lbl80
                                    var16 = var10002.charAt(var10001);
                                    var17 = (char)(((var16 & 61440) >> 12 | var16 << 4) + 204 - 153 + 230 ^ 18);
                                    var10002.setCharAt(var10001, (char)(((var16 & 61440) >> 12 | var16 << 4) + 204 - 153 + 230 ^ 18));
                                    ++var10001;
                                    ** GOTO lbl116
lbl80:
                                    // 1 sources

                                    var6 = -1193418504;
                                }
                            }
                            switch ((var6 ^ 921522709) + 1203506071 + 1241742033 + 1933067234 + 1248150245 + 642392553) {
                                case 64479749: {
                                    if (var10000.contains(var10.toString())) break block18;
                                    var10000 = var3;
                                    var10001 = 0;
                                    var10002 = new StringBuilder("\uc00a\ue00b\u800b\uc00a\uc00b");
                                    ** GOTO lbl114
                                }
                                case 157941348: {
                                    if (var10000.contains(var10.toString())) break block18;
                                    var10000 = var3;
                                    var10001 = 0;
                                    var10002 = new StringBuilder("\ucb2b\ud22b\ud92b\ud02b\ud42b\ucf2b\uce2b\u802b\u8b2b");
                                    ** GOTO lbl112
                                }
                                case 297409698: {
                                    if (var10000.contains(var10.toString())) break block18;
                                    var10000 = var3;
                                    var10001 = 0;
                                    var10002 = new StringBuilder("\u3b00\u3dc0\u3f80\u3c40\u3d40\u3c00\u3cc0\u2b00");
                                    break;
                                }
                                case 504237075: {
                                    if (var10000.contains(var10.toString())) break block18;
                                    var6 = 1997407107;
                                    continue block17;
                                }
                                default: {
                                    if (var10000.contains(var10.toString())) break block18;
                                    var10000 = var3;
                                    var10001 = 0;
                                    var10002 = new StringBuilder("\u1ff6\ueff4\udff5");
                                    ** GOTO lbl116
                                }
                            }
lbl110:
                            // 2 sources

                            var6 = 1930184753;
                            continue;
lbl112:
                            // 2 sources

                            var6 = 1061017484;
                            continue;
lbl114:
                            // 2 sources

                            var6 = 665719202;
                            continue;
lbl116:
                            // 2 sources

                            var6 = 1324166231;
                        }
                        break;
                    }
                    var6 = -179797132;
                    continue block17;
                }
            }
            break;
        }
    }

    @EventHandler
    public void vvz(ClientTickEvent var1) {
        int var4;
        long var5;
        long var2;
        int var9 = -1793436711;
        this.kny[this.yzq % 20] = var2 = System.currentTimeMillis();
        ++this.yzq;
        ++this.qap;
        if (this.qap >= 20 && (var5 = var2 - this.kny[var4 = this.yzq % 20]) > 0L) {
            this.fvu = Math.min(20.0, 19000.0 / (double)var5);
        }
        var9 = 1363843149;
        block3: while (true) {
            switch (var9 - 1767223948 + 1975968182 - 1669638820 - 1498848740 + 122387468 + 1623148746) {
                case 149636037: {
                    if (this.mc.field_1724 != null) {
                        class_243 var10 = this.mc.field_1724.method_73189();
                        if (this.durl != null) {
                            double var11 = var10.field_1352 - this.durl.field_1352;
                            double var7 = var10.field_1350 - this.durl.field_1350;
                            this.wxr = Math.sqrt(var11 * var11 + var7 * var7) * 20.0;
                        }
                        this.durl = var10;
                    }
                    var9 = -1123365925;
                    continue block3;
                }
            }
            break;
        }
    }

    @EventHandler
    public void pb(HudRenderEvent var1) {
        int var5 = 752025038;
        if (this.mc.field_1755 != KryptonClient.euq.eag) {
            class_332 var2 = var1.sqx;
            RenderState.sf();
            int var3 = this.mc.method_22683().method_4489();
            int var4 = this.mc.method_22683().method_4506();
            FontRenderer.nkq().znx();
            this.hpy = 8.0f;
            this.kip = 8.0f;
            this.wkgo = this.isLightMode() ? new KryptonColor(232.0f, 233.0f, 242.0f, this.kn.ati() * 255.0f) : new KryptonColor(8.0f, 18.0f, 60.0f, this.kn.ati() * 255.0f);
            KryptonColor kryptonColor = this.vts = this.uqa.ax() ? ColorUtil.qje(2, 255) : this.dcy.hh();
            if (this.pdr.ax() && this.mc.field_1724 != null && this.mc.field_1687 != null) {
                this.lyb(var2, var3, var4);
            }
            var5 = -2017533904;
            block11: while (true) {
                switch (var5 - 1627779110 - 267170183 + 310708821 + 70955147 + 514320239 - 1754007303) {
                    case -1991807637: {
                        if (this.gxa.ax() && this.mc.field_1724 != null) {
                            this.swq(var2, var4);
                        }
                        var5 = -1388221029;
                        continue block11;
                    }
                    default: {
                        if (this.fdc.ax() && this.mc.field_1724 != null) {
                            this.fvq(var2);
                        }
                        if (this.ylevelShow != null && this.ylevelShow.ax() && this.mc.field_1724 != null) {
                            this.ylv(var2);
                        }
                        var5 = 12426741;
                        continue block11;
                    }
                    case -1250270960: {
                        this.qkr(var2, var3, var4);
                        FontRenderer.nkq().bj();
                        RenderState.win();
                        return;
                    }
                    case -1222667776: {
                        if (this.mjw.ax()) {
                            this.kwi(var2);
                        }
                        var5 = 1179500326;
                        continue block11;
                    }
                    case -910963002: {
                        if (this.oje.ax()) {
                            this.wkc(var2);
                        }
                        var5 = -1051470022;
                        continue block11;
                    }
                    case -475538997: {
                        if (this.atgi.ax()) {
                            this.jqd(var2);
                        }
                        var5 = 1530304613;
                        continue block11;
                    }
                    case 153773878: {
                        if (this.iol.ax()) {
                            this.ahp(var2, var3);
                        }
                        var5 = 1502701429;
                        continue block11;
                    }
                    case 490524885: {
                        if (this.ywl.ax()) {
                            this.nyd(var2);
                        }
                        var5 = 523890440;
                        continue block11;
                    }
                    case 1554421648: {
                        if (this.vlz.ax()) {
                            this.dly(var2);
                        }
                        var5 = 1842009387;
                        continue block11;
                    }
                    case 2065885347: 
                }
                if (this.dvs.ax()) {
                    this.nns(var2, var4);
                }
                var5 = 761164752;
            }
        }
    }

    public boolean areIconsEnabled() {
        return this.iconsSetting == null || this.iconsSetting.ax();
    }

    public void zob(String var1, float var2, float var3, float var4, KryptonColor var5) {
        if (this.areIconsEnabled()) {
            String var6 = "hud_" + var1;
            if (FontBaker.kd(var6)) {
                FontBaker.uk(var6, var2, var3 - 1.0f, var4, var5);
            } else if (FontBaker.kd(var1)) {
                FontBaker.uk(var1, var2, var3 - 1.0f, var4, var5);
            }
        }
    }

    public boolean hudIcon(String var1) {
        return this.areIconsEnabled() && (FontBaker.kd("hud_" + var1) || FontBaker.kd(var1));
    }

    public float hudIconOffset() {
        return this.hudIcon("client") ? 30.0f : 0.0f;
    }

    public void gsh(String var1, float var2, float var3, float var4, float var5) {
        double var6 = this.mc.method_22683().method_4495();
        HudRegistry.bhe(var1, (int)((double)var2 / var6), (int)((double)var3 / var6), (int)((double)var4 / var6), (int)((double)var5 / var6));
    }

    public float xox(BoundsSetting var1, float var2) {
        return var1.egw() ? (float)(var1.bd() * this.mc.method_22683().method_4495()) : var2;
    }

    public float own(BoundsSetting var1, float var2) {
        return var1.egw() ? (float)(var1.fck() * this.mc.method_22683().method_4495()) : var2;
    }

    public KryptonColor nay() {
        return this.wkgo;
    }

    public KryptonColor grf() {
        return this.vts;
    }

    public KryptonColor hdt() {
        return this.isLightMode() ? wybDark : wyb;
    }

    public KryptonColor ix() {
        return this.isLightMode() ? fzdDark : fzd;
    }

    public boolean isLightMode() {
        return this.lightMode != null && this.lightMode.ax();
    }

    public void jqd(class_332 var1) {
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("KRYPTON+");
        String var2 = "KRYPTON+";
        var10000 = false;
        var10001 = new StringBuilder("client");
        float var3 = this.hudIconOffset();
        float var4 = 10.0f + var3 + (float)((int)FontRenderer.nkq().vzf(var2)) + 10.0f;
        float var5 = this.xox(this.mfm, this.hpy);
        float var6 = this.own(this.mfm, 8.0f);
        boolean var19 = false;
        StringBuilder var37 = new StringBuilder("Watermark");
        this.gsh("Watermark", var5, var6, var4, 26.0f);
        if (!this.mfm.egw()) {
            this.hpy = var5 + var4 + 4.0f;
        }
        GlBatch.amr(var1, this.nay(), var5, var6, var5 + var4, var6 + 26.0f, 0.0);
        float var7 = var5 + 10.0f;
        float var8 = var6 + 13.0f;
        KryptonColor var9 = this.grf();
        var10000 = false;
        var10001 = new StringBuilder("client");
        if (this.hudIcon("client")) {
            boolean var23 = false;
            var37 = new StringBuilder("client");
            this.zob("client", var7, var8 - 9.0f, 18.0f, var9);
            GlBatch.scl(var7 += 23.0f, var6 + 4.0f, var7 + 2.0f, var6 + 26.0f - 4.0f, bpy.lil());
            var7 += 7.0f;
        }
        FontRenderer.nkq().jq(var2, var7, var8 - 8.0f, new KryptonColor(var9.lil()), false);
    }

    public void kwi(class_332 param1) {
    }

    public float wc(class_332 var1, float var2, float var3) {
        GlBatch.scl(var2, var3 + 4.0f, var2 + 2.0f, var3 + 26.0f - 4.0f, bpy.lil());
        return var2 + 2.0f + 5.0f;
    }

    public float fba(class_332 var1, float var2, float var3) {
        GlBatch.scl(var2 += 6.0f, var3 + 4.0f, var2 + 2.0f, var3 + 26.0f - 4.0f, bpy.lil());
        return var2 + 8.0f;
    }

    public void ud(class_332 var1, String var2, String var3, BoundsSetting var4, String var5) {
        boolean var6 = this.hudIcon(var2);
        float var7 = var6 ? 30.0f : 0.0f;
        float var8 = 10.0f + var7 + (float)((int)FontRenderer.nkq().vzf(var3)) + 10.0f;
        float var9 = this.xox(var4, this.kip);
        float var10 = this.own(var4, 42.0f);
        this.gsh(var5, var9, var10, var8, 26.0f);
        if (!var4.egw()) {
            this.kip = var9 + var8 + 4.0f;
        }
        GlBatch.amr(var1, this.nay(), var9, var10, var9 + var8, var10 + 26.0f, 3.0);
        float var11 = var9 + 10.0f;
        float var12 = var10 + 13.0f;
        if (var6) {
            this.zob(var2, var11, var12 - 9.0f, 18.0f, this.grf());
            GlBatch.scl(var11 += 23.0f, var10 + 4.0f, var11 + 2.0f, var10 + 26.0f - 4.0f, bpy.lil());
            var11 += 7.0f;
        }
        FontRenderer.nkq().jq(var3, var11, var12 - 8.0f, new KryptonColor(this.ix().lil()), false);
    }

    public void dly(class_332 var1) {
        StringBuilder var10003 = new StringBuilder("a\u4067\u8066\uc064");
        for (int var10002 = 0; var10002 < 4; ++var10002) {
            int var8 = var10003.charAt(var10002) ^ 0xD3 ^ 0xAE;
            char var11 = (char)((((((var8 & 0xFFC0) >> 6 | var8 << 10) & 0xFFF0) >> 4 | ((var8 & 0xFFC0) >> 6 | var8 << 10) << 12) & 0xFFF0) >> 4 | ((((var8 & 0xFFC0) >> 6 | var8 << 10) & 0xFFF0) >> 4 | ((var8 & 0xFFC0) >> 6 | var8 << 10) << 12) << 12);
            var10003.setCharAt(var10002, (char)((((((var8 & 0xFFC0) >> 6 | var8 << 10) & 0xFFF0) >> 4 | ((var8 & 0xFFC0) >> 6 | var8 << 10) << 12) & 0xFFF0) >> 4 | ((((var8 & 0xFFC0) >> 6 | var8 << 10) & 0xFFF0) >> 4 | ((var8 & 0xFFC0) >> 6 | var8 << 10) << 12) << 12));
        }
        String var4 = var10003.toString();
        String var2 = this.tdv();
        var10003 = new StringBuilder().append(var2);
        StringBuilder var18 = new StringBuilder("\ua05f\ud05f\ue95f\uee5f\ue75f");
        for (int var13 = 0; var13 < 5; ++var13) {
            int var25 = var18.charAt(var13);
            int var10008 = (var25 & 0x8000) >> 15;
            int var26 = (var25 & 0x8000) >> 15 | var25 << 1;
            int var40 = (((var25 & 0x8000) >> 15 | var25 << 1) & 0xFFFF) >> 0;
            var25 = (((var10008 | var25 << 1) & 0xFFFF) >> 0 | ((var25 & 0x8000) >> 15 | var25 << 1) << 16) ^ 0xBF;
            var10008 = (((var40 | var26 << 16) ^ 0xBF) & 0xFE00) >> 9;
            int var28 = (((var40 | var26 << 16) ^ 0xBF) & 0xFE00) >> 9 | var25 << 7;
            int var42 = (((((var40 | var26 << 16) ^ 0xBF) & 0xFE00) >> 9 | var25 << 7) & 0xFFFF) >> 0;
            char var29 = (char)(((var10008 | var25 << 7) & 0xFFFF) >> 0 | ((((var40 | var26 << 16) ^ 0xBF) & 0xFE00) >> 9 | var25 << 7) << 16);
            var18.setCharAt(var13, (char)(var42 | var28 << 16));
        }
        String var7 = var10003.append(var18.toString()).toString();
        BoundsSetting var15 = this.ipq;
        StringBuilder var31 = new StringBuilder("\u63fe\ub1ff\ubfff\u4dfe");
        for (int var20 = 0; var20 < 4; ++var20) {
            char var37 = var31.charAt(var20);
            char var38 = (char)((((var37 & 0xFE00) >> 9 | var37 << 7) ^ 0x85 ^ 0x62 ^ 0xBE) + 232);
            var31.setCharAt(var20, (char)((((var37 & 0xFE00) >> 9 | var37 << 7) ^ 0x85 ^ 0x62 ^ 0xBE) + 232));
        }
        this.ud(var1, var4, var7, var15, var31.toString());
    }

    public void wkc(class_332 var1) {
        boolean var10002 = false;
        StringBuilder var10003 = new StringBuilder("ticks");
        String var3 = "ticks";
        boolean var5 = false;
        StringBuilder var12 = new StringBuilder("%.1f Ticks");
        String var7 = String.format("%.1f Ticks", this.fvu);
        BoundsSetting var14 = this.ypn;
        boolean var20 = false;
        StringBuilder var24 = new StringBuilder("TPS");
        this.ud(var1, var3, var7, var14, "TPS");
    }

    public void nyd(class_332 var1) {
        boolean var10002 = false;
        StringBuilder var10003 = new StringBuilder("bps");
        String var3 = "bps";
        boolean var5 = false;
        StringBuilder var12 = new StringBuilder("%.1f Bps");
        String var7 = String.format("%.1f Bps", this.wxr);
        BoundsSetting var14 = this.xhm;
        boolean var20 = false;
        StringBuilder var24 = new StringBuilder("BPS");
        this.ud(var1, var3, var7, var14, "BPS");
    }

    public void fvq(class_332 var1) {
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("%.0f | %.0f | %.0f");
        String var2 = String.format("%.0f | %.0f | %.0f", this.mc.field_1724.method_23317(), this.mc.field_1724.method_23318(), this.mc.field_1724.method_23321());
        var10000 = false;
        var10001 = new StringBuilder("compass");
        boolean var3 = this.hudIcon("compass");
        float var4 = var3 ? 30.0f : 0.0f;
        float var5 = 10.0f + var4 + (float)((int)FontRenderer.nkq().vzf(var2)) + 10.0f;
        float var6 = this.xox(this.izr, this.kip);
        float var7 = this.own(this.izr, 42.0f);
        boolean var17 = false;
        StringBuilder var35 = new StringBuilder("Coords");
        this.gsh("Coords", var6, var7, var5, 26.0f);
        if (!this.izr.egw()) {
            this.kip = var6 + var5 + 4.0f;
        }
        GlBatch.amr(var1, this.nay(), var6, var7, var6 + var5, var7 + 26.0f, 3.0);
        float var8 = var7 + 13.0f;
        float var9 = var6 + 10.0f;
        if (var3) {
            boolean var19 = false;
            var35 = new StringBuilder("compass");
            this.zob("compass", var9, var8 - 9.0f, 18.0f, this.grf());
            GlBatch.scl(var9 += 23.0f, var7 + 4.0f, var9 + 2.0f, var7 + 26.0f - 4.0f, bpy.lil());
            var9 += 7.0f;
        }
        FontRenderer.nkq().jq(var2, var9, var8 - 8.0f, new KryptonColor(this.ix().lil()), false);
    }

    public void ylv(class_332 var1) {
        String var2 = String.format("%.0f", this.mc.field_1724.method_23318());
        boolean var3 = this.hudIcon("compass");
        float var4 = var3 ? 30.0f : 0.0f;
        float var5 = 10.0f + var4 + (float)((int)FontRenderer.nkq().vzf(var2)) + 10.0f;
        float var6 = this.xox(this.ylevelBounds, this.kip);
        float var7 = this.own(this.ylevelBounds, 76.0f);
        this.gsh("Y Level", var6, var7, var5, 26.0f);
        if (!this.ylevelBounds.egw()) {
            this.kip = var6 + var5 + 4.0f;
        }
        GlBatch.amr(var1, this.nay(), var6, var7, var6 + var5, var7 + 26.0f, 3.0);
        float var8 = var7 + 13.0f;
        float var9 = var6 + 10.0f;
        if (var3) {
            this.zob("compass", var9, var8 - 9.0f, 18.0f, this.grf());
            GlBatch.scl(var9 += 23.0f, var7 + 4.0f, var9 + 2.0f, var7 + 26.0f - 4.0f, bpy.lil());
            var9 += 7.0f;
        }
        FontRenderer.nkq().jq(var2, var9, var8 - 8.0f, new KryptonColor(this.ix().lil()), false);
    }

    public int bhy() {
        if (this.pdr.ax()) {
            float var5 = this.aow.ati();
            float var2 = this.own(this.pzk, var5 + 120.0f - var5);
            float var3 = var2 + var5 * 2.0f;
            int var4 = this.fdc.ax() ? 22 : 10;
            return (int)(var3 + (float)var4 + 30.0f);
        }
        int var1 = 94;
        if (this.fdc.ax()) {
            var1 = (byte)(var1 + 22);
        }
        return var1 + 30;
    }

    public void swq(class_332 var1, int var2) {
        int var39 = 1094181669;
        Collection var3 = this.mc.field_1724.method_6026();
        if (!var3.isEmpty()) {
            ArrayList<class_1293> var4 = new ArrayList<class_1293>(var3);
            var4.sort(Comparator.comparing(var0 -> ((class_1291)var0.method_5579().comp_349()).method_5567()));
            float var5 = this.kn.ati() * 255.0f;
            KryptonColor var6 = this.isLightMode() ? new KryptonColor(226.0f, 226.0f, 238.0f, var5) : new KryptonColor(30.0f, 30.0f, 40.0f, var5);
            KryptonColor var7 = new KryptonColor(0, 0, 0, 0);
            KryptonColor var8 = this.uqa.ax() ? ColorUtil.qje(2, 255) : this.dcy.hh();
            int var9 = 10;
            int var10 = this.bhy();
            int var11 = (int)this.xox(this.san, var9);
            int var12 = (int)this.own(this.san, var10);
            float var13 = 22.0f;
            float var14 = 8.0f;
            float var15 = 14.0f;
            float var16 = 22.0f;
            float var17 = 14.0f;
            float var18 = 28.0f;
            float var19 = 20.0f;
            boolean var10000 = false;
            StringBuilder var10001 = new StringBuilder("Active potions");
            String var20 = "Active potions";
            float var21 = var14 + var19 + 7.0f + 1.0f + 7.0f + (float)((int)FontRenderer.nkq().vzf(var20)) + var14;
            float var22 = 0.0f;
            Iterator var23 = var4.iterator();
            block9: while (true) {
                var39 = -1484789703;
                block10: while (true) {
                    switch (((var39 ^ 0x394B8B38 ^ 0x249E5A) - 1317579330 ^ 0x744E9922 ^ 0x450E15BE) - 154182529) {
                        case 1972911108: {
                            if (var23.hasNext()) {
                                class_1293 var42 = (class_1293)var23.next();
                                String var43 = this.bvh(var42);
                                String var44 = this.mgp(var42);
                                float var45 = var16 + (float)((int)FontRenderer.nkq().vzf(var43)) + var17 + (float)((int)FontRenderer.nkq().vzf(var44));
                                var22 = Math.max(var22, var45);
                                continue block9;
                            }
                            var39 = 969496939;
                            continue block10;
                        }
                    }
                    break;
                }
                break;
            }
            var22 = Math.max(var22 + var14 + var15, var21);
            float var41 = var18 + 3.0f + (float)var4.size() * var13 + var14;
            boolean var52 = false;
            StringBuilder var60 = new StringBuilder("Potions");
            this.gsh("Potions", var11, var12, var22, var41);
            DrawHelper.vrx(var1, var11, var12, (float)var11 + var22, (float)var12 + var18, 5.0, 5.0, 5.0, 5.0, var6, var7, var7, 0.0, true);
            float var24 = (float)var12 + var18 / 2.0f;
            boolean var54 = false;
            var60 = new StringBuilder("potions");
            this.zob("potions", (float)var11 + var14, var24 - var19 / 2.0f, var19, var8);
            float var25 = (float)var11 + var14 + var19 + 7.0f;
            GlBatch.scl(var25, var12 + 5, var25 + 1.0f, (float)var12 + var18 - 5.0f, (this.isLightMode() ? new KryptonColor(15, 15, 22, 40) : new KryptonColor(255, 255, 255, 40)).lil());
            FontRenderer.nkq().jq(var20, var25 + 7.0f, var24 - 8.0f, new KryptonColor(this.hdt().lil()), false);
            int var26 = (int)((float)var12 + var18 + 3.0f);
            float var27 = (float)var4.size() * var13 + var14;
            DrawHelper.vrx(var1, var11, var26, (float)var11 + var22, (float)var26 + var27, 5.0, 5.0, 5.0, 5.0, var6, var7, var7, 0.0, false);
            int var28 = 0;
            block11: while (true) {
                var39 = -1595574462;
                block12: while (true) {
                    switch (((var39 ^ 0xC43DF13) - 2045275708 ^ 0x59B0D5F3) + 1056589666 - 1973849641 + 1885523016) {
                        default: {
                            if (var28 < var4.size()) {
                                KryptonColor var46;
                                class_1293 var29 = (class_1293)var4.get(var28);
                                String var30 = this.bvh(var29);
                                String var31 = this.mgp(var29);
                                int var32 = (int)((float)var26 + var14 / 2.0f + (float)var28 * var13);
                                class_2960 var33 = this.kto(var29);
                                if (var33 != null) {
                                    this.xlp((float)var11 + var14, var32, 18.0, 18.0, var33);
                                }
                                var39 = 765913109;
                                block13: while (true) {
                                    switch ((var39 - 1455252711 - 2041753179 ^ 0x37BB07AA) + 936259858 - 1299940962 - 1293243769) {
                                        case -1235521701: {
                                            var46 = this.dcy.hh();
                                            break block13;
                                        }
                                        default: {
                                            if (this.uqa.ax()) {
                                                var46 = ColorUtil.qje(2 + var28 * 5, 255);
                                                break block13;
                                            }
                                            var39 = -15388464;
                                            continue block13;
                                        }
                                    }
                                    break;
                                }
                                FontRenderer.nkq().jq(var30, (float)var11 + var14 + var16, var32 + 5, new KryptonColor(this.hdt().lil()), false);
                                float var35 = (int)FontRenderer.nkq().vzf(var31);
                                FontRenderer.nkq().jq(var31, (float)var11 + var22 - var35 - var15, var32 + 5, new KryptonColor(var46.jtr(), var46.kj(), var46.lgv(), 180), false);
                                ++var28;
                                continue block11;
                            }
                            var39 = 879334568;
                            continue block12;
                        }
                        case 564629005: 
                    }
                    break;
                }
                break;
            }
            return;
        }
    }

    /*
     * Unable to fully structure code
     */
    public void nns(class_332 var1, int var2) {
        var31 = -1558182843;
        var3 = new ArrayList<Module>();
        var4 = KryptonClient.euq.xp().px().iterator();
        block18: while (true) {
            var31 = 907103872;
            block19: while (true) {
                switch ((var31 + 1242159523 ^ 506589876 ^ 1058785925) + 669913508 ^ 2070162244 ^ 1080156732) {
                    default: {
                        if (!var4.hasNext()) ** GOTO lbl71
                        var33 = var4.next();
                        if (var33.getKeybind() == -1) continue block18;
                        var44 = var34 = var33.getName().toLowerCase();
                        var51 = 0;
                        var60 = new StringBuilder("\uf8e7\u30e7\u68e7\u20e7\u00e7\ud8e7\ud0e7");
                        block20: while (true) {
                            var31 = -1551363530;
                            while (true) {
                                switch ((var31 + 170142157 - 738502265 ^ 870846340) + 1111364587 ^ 1233250283 ^ 57065010) {
                                    case -1297460984: {
                                        var52 = var60;
                                        if (var51 >= 5) ** GOTO lbl27
                                        var91 = var60.charAt(var51) + 165 - 224;
                                        var94 = (char)((((((var91 & 65528) >> 3 | var91 << 13) & 65534) >> 1 | ((var91 & 65528) >> 3 | var91 << 13) << 15) & 65504) >> 5 | ((((var91 & 65528) >> 3 | var91 << 13) & 65534) >> 1 | ((var91 & 65528) >> 3 | var91 << 13) << 15) << 11);
                                        var60.setCharAt(var51, (char)((((((var91 & 65528) >> 3 | var91 << 13) & 65534) >> 1 | ((var91 & 65528) >> 3 | var91 << 13) << 15) & 65504) >> 5 | ((((var91 & 65528) >> 3 | var91 << 13) & 65534) >> 1 | ((var91 & 65528) >> 3 | var91 << 13) << 15) << 11));
                                        ++var51;
                                        ** GOTO lbl67
lbl27:
                                        // 1 sources

                                        var31 = 1272885845;
                                        break;
                                    }
                                    default: {
                                        var52 = var60;
                                        if (var51 < 7) {
                                            var85 = var60.charAt(var51) - 230;
                                            var88 = (char)(((((((var85 & 32768) >> 15 | var85 << 1) & 61440) >> 12 | ((var85 & 32768) >> 15 | var85 << 1) << 4) ^ 84) & 65535) >> 0 | (((((var85 & 32768) >> 15 | var85 << 1) & 61440) >> 12 | ((var85 & 32768) >> 15 | var85 << 1) << 4) ^ 84) << 16);
                                            var60.setCharAt(var51, (char)(((((((var85 & 32768) >> 15 | var85 << 1) & 61440) >> 12 | ((var85 & 32768) >> 15 | var85 << 1) << 4) ^ 84) & 65535) >> 0 | (((((var85 & 32768) >> 15 | var85 << 1) & 61440) >> 12 | ((var85 & 32768) >> 15 | var85 << 1) << 4) ^ 84) << 16));
                                            ++var51;
                                            continue block20;
                                        }
                                        var31 = -311504832;
                                        break;
                                    }
                                    case -588690984: {
                                        var52 = var60;
                                        if (var51 >= 3) ** GOTO lbl47
                                        var81 = (var60.charAt(var51) ^ 111) + 127 - 184 ^ 107;
                                        var82 = (char)((var81 & 65528) >> 3 | var81 << 13);
                                        var60.setCharAt(var51, (char)((var81 & 65528) >> 3 | var81 << 13));
                                        ++var51;
                                        ** GOTO lbl69
lbl47:
                                        // 1 sources

                                        var31 = -817854253;
                                    }
                                }
                                switch (((var31 ^ 1583807543 ^ 1023625585) + 318569186 ^ 314599277) - 564008250 - 1023986227) {
                                    case -892238037: {
                                        if (var44.contains(var52.toString())) continue block18;
                                        var3.add(var33);
                                        continue block18;
                                    }
                                    case 1329299373: {
                                        if (var44.contains(var52.toString())) continue block18;
                                        var44 = var34;
                                        var51 = 0;
                                        var60 = new StringBuilder("\uc63b\ud83b\ud23b\uc63b\ud63b");
                                        break;
                                    }
                                    default: {
                                        if (!var44.contains(var52.toString())) ** break;
                                        continue block18;
                                        var44 = var34;
                                        var51 = 0;
                                        var60 = new StringBuilder("\u03e3\u0393\u0333");
                                        ** GOTO lbl69
                                    }
                                }
lbl67:
                                // 2 sources

                                var31 = -1480099826;
                                continue;
lbl69:
                                // 2 sources

                                var31 = -2113376194;
                            }
                            break;
                        }
lbl71:
                        // 1 sources

                        var31 = -1231148074;
                        continue block19;
                    }
                    case 57001918: {
                        var32 = this.kn.ati() * 255.0f;
                        var5 = this.isLightMode() != false ? new KryptonColor(238.0f, 233.0f, 224.0f, var32) : new KryptonColor(30.0f, 28.0f, 24.0f, var32);
                        var6 = new KryptonColor(0, 0, 0, 0);
                        var7 = this.uqa.ax() != false ? ColorUtil.qje(2, 255) : this.dcy.hh();
                        var8 = this.isLightMode() != false ? new KryptonColor(48, 44, 40, 255) : new KryptonColor(180, 175, 170, 255);
                        var9 = 12.0f;
                        var10 = 20.0f;
                        var11 = 8.0f;
                        var12 = 28.0f;
                        var13 = 22.0f;
                        var14 = 2.0f;
                        var15 = 0.0f;
                        var16 = 0.0f;
                        var17 = var3.iterator();
                        block22: while (true) {
                            var31 = 39994951;
                            while (true) {
                                switch ((var31 - 961971343 + 599264898 ^ 20224500) - 1989422220 ^ 1761167291 ^ 971240453) {
                                    default: {
                                        var10000 = var9 + var10 + var11;
                                        var10001 = FontRenderer.nkq();
                                        var10002 = false;
                                        var10003 = new StringBuilder("Hotkeys");
                                        var35 = Math.max(var10000 + (float)((int)var10001.vzf("Hotkeys")) + var9, var9 + var15 + 24.0f + var16 + var9);
                                        var36 = var12 + 3.0f + (float)var3.size() * (var13 + var14);
                                        var37 = 8.0f;
                                        var20 = (float)var2 - var36 - 40.0f;
                                        var21 = this.xox(this.nwi, var37);
                                        var22 = this.own(this.nwi, var20);
                                        var45 = false;
                                        var54 = new StringBuilder("Hotkeys");
                                        this.gsh("Hotkeys", var21, var22, var35, var36);
                                        DrawHelper.vrx(var1, var21, var22, var21 + var35, var22 + var12, 5.0, 5.0, 5.0, 5.0, var5, var6, var6, 0.0, true);
                                        var23 = var22 + var12 / 2.0f;
                                        var47 = false;
                                        var56 = new StringBuilder("keybinds");
                                        this.zob("keybinds", var21 + var9, var23 - var10 / 2.0f, var10, var7);
                                        var24 = var21 + var9 + var10 + 7.0f;
                                        GlBatch.scl(var24, var22 + 5.0f, var24 + 1.0f, var22 + var12 - 5.0f, (this.isLightMode() != false ? new KryptonColor(15, 15, 22, 40) : new KryptonColor(255, 255, 255, 40)).lil());
                                        var43 = FontRenderer.nkq();
                                        var49 = false;
                                        var58 = new StringBuilder("Hotkeys");
                                        var43.jq("Hotkeys", var24 + 7.0f, var23 - 8.0f, new KryptonColor(this.hdt().lil()), false);
                                        var25 = var22 + var12 + 3.0f;
                                        var26 = 0;
                                        block24: while (true) {
                                            var31 = -847322878;
                                            while (true) {
                                                switch ((var31 ^ 12051273 ^ 1930801020) + 1127562834 + 1987352823 - 740879380 - 44679766) {
                                                    case -1750403339: {
                                                        return;
                                                    }
                                                }
                                                if (var26 < var3.size()) {
                                                    var27 = (Module)var3.get(var26);
                                                    var28 = this.lu(var27.getKeybind());
                                                    var29 = this.isLightMode() != false ? new KryptonColor(232.0f, 226.0f, 214.0f, var32 * 0.8f) : new KryptonColor(25.0f, 23.0f, 20.0f, var32 * 0.8f);
                                                    DrawHelper.vrx(var1, var21, var25, var21 + var35, var25 + var13, 3.0, 3.0, 3.0, 3.0, var29, var6, var6, 0.0, false);
                                                    var30 = var27.isEnabled() != false ? this.hdt() : var8;
                                                    FontRenderer.nkq().jq(var27.getName(), var21 + var9, var25 + 5.0f, new KryptonColor(var30.lil()), false);
                                                    FontRenderer.nkq().jq(var28, var21 + var35 - (float)((int)FontRenderer.nkq().vzf(var28)) - var9, var25 + 5.0f, new KryptonColor(var8.lil()), false);
                                                    var25 += var13 + var14;
                                                    ++var26;
                                                    continue block24;
                                                }
                                                var31 = 2138145315;
                                            }
                                            break;
                                        }
                                    }
                                    case 645508860: 
                                }
                                if (var17.hasNext()) {
                                    var18 = (Module)var17.next();
                                    var15 = (float)Math.max((double)var15, FontRenderer.nkq().vzf(var18.getName()));
                                    var19 = this.lu(var18.getKeybind());
                                    var16 = (float)Math.max((double)var16, FontRenderer.nkq().vzf(var19));
                                    continue block22;
                                }
                                var31 = 385799549;
                            }
                            break;
                        }
                    }
                    case 1920305044: 
                }
                if (var3.isEmpty()) {
                    return;
                }
                var31 = -414061712;
            }
            break;
        }
    }

    public String lu(int var1) {
        StringBuilder var14;
        StringBuilder var10001;
        int var10000;
        int var6 = 150068847;
        if (var1 == -1) {
            boolean var16 = false;
            StringBuilder var43 = new StringBuilder("None");
            return "None";
        }
        try {
            String var2 = GLFW.glfwGetKeyName((int)var1, (int)0);
            if (var2 != null) {
                String var15 = var2.substring(0, 1).toUpperCase();
                String var8 = var2.substring(1);
                String var3 = var15;
                return var3 + var8;
            }
        }
        catch (Exception var2) {
            // empty catch block
        }
        var6 = 1298908015;
        block102: while (true) {
            switch ((var6 - 101278705 ^ 0x7B040D23 ^ 0x59ED5C4E ^ 0x7334117C ^ 0x39737E95) + 390242368) {
                case -2108591079: {
                    var10000 = 0;
                    var10001 = new StringBuilder("\u0518\u0650\u0520\u0618");
                    var6 = 1153657075;
                    break block102;
                }
                case -2069712769: {
                    var10000 = 0;
                    var10001 = new StringBuilder("\u6002\u0802\u6003\ua003");
                    var6 = 681035812;
                    break block102;
                }
                case -1700603479: {
                    int var5 = var1;
                    var14 = new StringBuilder();
                    boolean var18 = false;
                    StringBuilder var10002 = new StringBuilder("Key ");
                    return var14.append("Key ").append(var5).toString();
                }
                case -1671736661: {
                    var10000 = 0;
                    var10001 = new StringBuilder("\u02f0\u03c4\u03c8");
                    var6 = -1551647919;
                    break block102;
                }
                case -1600619404: {
                    var10000 = 0;
                    var10001 = new StringBuilder("\ue4d4\ue580\ue53c\ue590\ue54c");
                    var6 = 1784330583;
                    break block102;
                }
                case -935771398: {
                    var10000 = 0;
                    var10001 = new StringBuilder("\uff4a\uff3b\uff64\uff6a\uff6c");
                    var6 = -1726492764;
                    break block102;
                }
                case -839496866: {
                    var10000 = 0;
                    var10001 = new StringBuilder("\uffb5\uff7c\uff99\uff87");
                    var6 = -1942078540;
                    break block102;
                }
                case -656917948: {
                    var10000 = 0;
                    var10001 = new StringBuilder("\u80d6\u40de\uc0de\uc0e0\uc0da\u00da\u40de\uc0de\u40dd");
                    var6 = -305061460;
                    break block102;
                }
                case 244306056: {
                    var10000 = 0;
                    var10001 = new StringBuilder("\u05e2\u05f2\u0642\u0652\u06a2\u0782");
                    var6 = -29336199;
                    break block102;
                }
                case 466131913: {
                    var10000 = 0;
                    var10001 = new StringBuilder("\u80f2\ua0f7\uc0f7\u80f5");
                    var6 = -354690957;
                    break block102;
                }
                case 510923549: {
                    var10000 = 0;
                    var10001 = new StringBuilder("\u9605\u5005\u3205\u3605\u3a05");
                    var6 = 1501894338;
                    break block102;
                }
                case 593217183: {
                    var10000 = 0;
                    var10001 = new StringBuilder("-\u6031");
                    var6 = 1635804889;
                    break block102;
                }
                case 913593680: {
                    if (var1 >= 290 && var1 <= 314) {
                        int var4 = var1 - 290 + 1;
                        return "F" + var4;
                    }
                    var6 = -237540386;
                    continue block102;
                }
                case 982685809: {
                    var10000 = 0;
                    var10001 = new StringBuilder("\u803f\uc047\u8049\uc047\u804b\uc047");
                    var6 = -1919133411;
                    break block102;
                }
                case 1066029503: {
                    var10000 = 0;
                    var10001 = new StringBuilder("\u6343\u6a43\u7f43\u8043\u7d43\u8b43");
                    var6 = -317950713;
                    break block102;
                }
                default: {
                    switch ((var1 + 826506875 ^ 0x5A1C5C49) + 1560695690 + 841033226 + 1721334900 + 290412220) {
                        case 1919905622: {
                            var6 = -402307423;
                            continue block102;
                        }
                        case 1919905686: {
                            var6 = 1973989450;
                            continue block102;
                        }
                        case 1919905782: {
                            var6 = 359909364;
                            continue block102;
                        }
                        case 1919905784: {
                            var6 = -205524768;
                            continue block102;
                        }
                        case 1919905785: {
                            var6 = 898787710;
                            continue block102;
                        }
                        case 1919905786: {
                            var6 = 1710853207;
                            continue block102;
                        }
                        case 1919905787: {
                            var6 = -1354430351;
                            continue block102;
                        }
                        case 1919905866: {
                            var6 = 1190327276;
                            continue block102;
                        }
                        case 1919905884: {
                            var6 = 198677164;
                            continue block102;
                        }
                        case 1919905885: {
                            var6 = 1693344311;
                            continue block102;
                        }
                        case 1919905886: {
                            var6 = -1511230787;
                            continue block102;
                        }
                        case 1919905888: {
                            var6 = 898876741;
                            continue block102;
                        }
                        case 1919905889: {
                            var6 = -564002769;
                            continue block102;
                        }
                        case 1919905925: {
                            var6 = 1637330688;
                            continue block102;
                        }
                        case 1919905932: {
                            var6 = 727685497;
                            continue block102;
                        }
                        case 1919905933: {
                            var6 = 1374366374;
                            continue block102;
                        }
                        case 1919905934: {
                            var6 = 293624677;
                            continue block102;
                        }
                        case 1919905935: {
                            var6 = 1916086526;
                            continue block102;
                        }
                        case 1919905936: {
                            var6 = 162156878;
                            continue block102;
                        }
                        case 1919905937: {
                            var6 = 1790999756;
                            continue block102;
                        }
                        case 1919905938: {
                            var6 = 1471760699;
                            continue block102;
                        }
                        case 1919905939: {
                            var6 = -467207797;
                            continue block102;
                        }
                        case 1919905950: {
                            var6 = 308251190;
                            continue block102;
                        }
                    }
                    var6 = 2108223365;
                    continue block102;
                }
                case 1248007627: {
                    var10000 = 0;
                    var10001 = new StringBuilder("\u00a7\u0003;");
                    var6 = 673613952;
                    break block102;
                }
                case 1301111042: {
                    var10000 = 0;
                    var10001 = new StringBuilder("\u5e8b\u168b\u9e8a\u8e8a\u5e8a");
                    var6 = 783852861;
                    break block102;
                }
                case 1319155490: {
                    var10000 = 0;
                    var10001 = new StringBuilder("\u8668\u8790\u87b8\u8748\u87b0\u87c0");
                    var6 = -1428141034;
                    break block102;
                }
                case 1346665486: {
                    var10000 = 0;
                    var10001 = new StringBuilder("\u8011\u00e5\u00e2\u00ee");
                    var6 = 211120335;
                    break block102;
                }
                case 1583808528: {
                    var10000 = 0;
                    var10001 = new StringBuilder("\u2760\u2650\u2900\u2980");
                    var6 = 646263198;
                    break block102;
                }
                case 1583995721: {
                    var10000 = 0;
                    var10001 = new StringBuilder("\u0007\ufffc\u7ffb\u3fff\ufffb");
                    var6 = 1452985751;
                    break block102;
                }
                case 1698343756: {
                    var10000 = 0;
                    var10001 = new StringBuilder("\u600a\u400d\r\u200d\ua00e");
                    var6 = -27831171;
                    break block102;
                }
                case 2065394224: {
                    var10000 = 0;
                    var10001 = new StringBuilder("\u3d3e\u3dea\u3e0a\u3de6");
                    var6 = 554056531;
                    break block102;
                }
                case 2084223233: {
                    var10000 = 0;
                    var10001 = new StringBuilder("\u01d1\u0195\u01cb\u01b1");
                    var6 = 927883416;
                    break block102;
                }
                case 2131163847: {
                    var10000 = 0;
                    var10001 = new StringBuilder("\u00d8\u00ce\u00be");
                    var6 = -999193357;
                }
            }
            break;
        }
        block103: while (true) {
            switch ((var6 + 38229719 + 60457676 ^ 0x2460DB63 ^ 0x3C7847CC) + 1006842083 - 445404843) {
                case -1986336627: {
                    var14 = var10001;
                    if (var10000 >= 5) {
                        var6 = -1748654622;
                        break block103;
                    }
                    char var162 = var10001.charAt(var10000);
                    int var288 = (var162 & 0xF800) >> 11;
                    int var163 = ((var162 & 0xF800) >> 11 | var162 << 5) - 28;
                    int var289 = (((var162 & 0xF800) >> 11 | var162 << 5) - 28 & 0xFF80) >> 7;
                    var162 = (char)((((var288 | var162 << 5) - 28 & 0xFF80) >> 7 | ((var162 & 0xF800) >> 11 | var162 << 5) - 28 << 9) - 142 - 96);
                    var10001.setCharAt(var10000, (char)((var289 | var163 << 9) - 142 - 96));
                    ++var10000;
                    var6 = 1784330583;
                    continue block103;
                }
                case -1594771701: {
                    var14 = var10001;
                    if (var10000 >= 2) {
                        var6 = -145243530;
                        break block103;
                    }
                    int var156 = var10001.charAt(var10000) - 51;
                    char var159 = (char)(((((((var156 & 0xC000) >> 14 | var156 << 2) & 0xFC00) >> 10 | ((var156 & 0xC000) >> 14 | var156 << 2) << 6) & 0xFFE0) >> 5 | ((((var156 & 0xC000) >> 14 | var156 << 2) & 0xFC00) >> 10 | ((var156 & 0xC000) >> 14 | var156 << 2) << 6) << 11) + 126);
                    var10001.setCharAt(var10000, (char)(((((((var156 & 0xC000) >> 14 | var156 << 2) & 0xFC00) >> 10 | ((var156 & 0xC000) >> 14 | var156 << 2) << 6) & 0xFFE0) >> 5 | ((((var156 & 0xC000) >> 14 | var156 << 2) & 0xFC00) >> 10 | ((var156 & 0xC000) >> 14 | var156 << 2) << 6) << 11) + 126));
                    ++var10000;
                    var6 = 1635804889;
                    continue block103;
                }
                case -1470623712: {
                    var14 = var10001;
                    if (var10000 >= 5) {
                        var6 = -63356440;
                        break block103;
                    }
                    var10001.setCharAt(var10000, (char)((var10001.charAt(var10000) ^ 0x8C) + 170 + 136 - 76 - 90));
                    ++var10000;
                    var6 = -1726492764;
                    continue block103;
                }
                case -1414568912: {
                    var14 = var10001;
                    if (var10000 >= 4) {
                        var6 = -63620944;
                        break block103;
                    }
                    var10001.setCharAt(var10000, (char)((var10001.charAt(var10000) ^ 0xFA) + 164 + 123 + 26 ^ 0xD8));
                    ++var10000;
                    var6 = -1942078540;
                    continue block103;
                }
                case -1394767705: {
                    var14 = var10001;
                    if (var10000 >= 6) {
                        var6 = -1515899257;
                        break block103;
                    }
                    int var145 = var10001.charAt(var10000);
                    int var281 = (var145 & 0xFF80) >> 7;
                    int var146 = (var145 & 0xFF80) >> 7 | var145 << 9;
                    int var282 = (((var145 & 0xFF80) >> 7 | var145 << 9) & 0xFF80) >> 7;
                    var145 = (((var281 | var145 << 9) & 0xFF80) >> 7 | ((var145 & 0xFF80) >> 7 | var145 << 9) << 9) - 186;
                    var281 = ((var282 | var146 << 9) - 186 & 0xFFFF) >> 0;
                    int var148 = ((var282 | var146 << 9) - 186 & 0xFFFF) >> 0 | var145 << 16;
                    int var284 = ((((var282 | var146 << 9) - 186 & 0xFFFF) >> 0 | var145 << 16) & 0xFFFF) >> 0;
                    char var149 = (char)(((var281 | var145 << 16) & 0xFFFF) >> 0 | (((var282 | var146 << 9) - 186 & 0xFFFF) >> 0 | var145 << 16) << 16);
                    var10001.setCharAt(var10000, (char)(var284 | var148 << 16));
                    ++var10000;
                    var6 = -1919133411;
                    continue block103;
                }
                case -900623538: {
                    var14 = var10001;
                    if (var10000 >= 6) {
                        var6 = -156718445;
                        break block103;
                    }
                    char var139 = var10001.charAt(var10000);
                    char var142 = (char)(((((((var139 & 0xC000) >> 14 | var139 << 2) - 129 & 0xF000) >> 12 | ((var139 & 0xC000) >> 14 | var139 << 2) - 129 << 4) ^ 0x11) & 0xFE00) >> 9 | (((((var139 & 0xC000) >> 14 | var139 << 2) - 129 & 0xF000) >> 12 | ((var139 & 0xC000) >> 14 | var139 << 2) - 129 << 4) ^ 0x11) << 7);
                    var10001.setCharAt(var10000, (char)(((((((var139 & 0xC000) >> 14 | var139 << 2) - 129 & 0xF000) >> 12 | ((var139 & 0xC000) >> 14 | var139 << 2) - 129 << 4) ^ 0x11) & 0xFE00) >> 9 | (((((var139 & 0xC000) >> 14 | var139 << 2) - 129 & 0xF000) >> 12 | ((var139 & 0xC000) >> 14 | var139 << 2) - 129 << 4) ^ 0x11) << 7));
                    ++var10000;
                    var6 = -1428141034;
                    continue block103;
                }
                case -755768685: {
                    var14 = var10001;
                    if (var10000 >= 3) {
                        var6 = 1872609465;
                        break block103;
                    }
                    char var133 = var10001.charAt(var10000);
                    char var136 = (char)(((((((var133 & 0x8000) >> 15 | var133 << 1) & 0xFFFC) >> 2 | ((var133 & 0x8000) >> 15 | var133 << 1) << 14) - 120 & 0xFFFE) >> 1 | ((((var133 & 0x8000) >> 15 | var133 << 1) & 0xFFFC) >> 2 | ((var133 & 0x8000) >> 15 | var133 << 1) << 14) - 120 << 15) ^ 0xD4);
                    var10001.setCharAt(var10000, (char)(((((((var133 & 0x8000) >> 15 | var133 << 1) & 0xFFFC) >> 2 | ((var133 & 0x8000) >> 15 | var133 << 1) << 14) - 120 & 0xFFFE) >> 1 | ((((var133 & 0x8000) >> 15 | var133 << 1) & 0xFFFC) >> 2 | ((var133 & 0x8000) >> 15 | var133 << 1) << 14) - 120 << 15) ^ 0xD4));
                    ++var10000;
                    var6 = -1551647919;
                    continue block103;
                }
                case -205349775: {
                    var14 = var10001;
                    if (var10000 >= 3) {
                        var6 = -1326449816;
                        break block103;
                    }
                    int var129 = var10001.charAt(var10000) + 72 + 2 - 122;
                    char var130 = (char)(((var129 & 0) >> 16 | var129 << 0) ^ 0xED);
                    var10001.setCharAt(var10000, (char)(((var129 & 0) >> 16 | var129 << 0) ^ 0xED));
                    ++var10000;
                    var6 = -999193357;
                    continue block103;
                }
                case 169609457: {
                    var14 = var10001;
                    if (var10000 >= 4) {
                        var6 = 119715937;
                        break block103;
                    }
                    int var122 = var10001.charAt(var10000) ^ 0xFB;
                    int var270 = (var122 & 0x8000) >> 15;
                    int var123 = (var122 & 0x8000) >> 15 | var122 << 1;
                    int var271 = (((var122 & 0x8000) >> 15 | var122 << 1) & 0xFFFC) >> 2;
                    var122 = ((var270 | var122 << 1) & 0xFFFC) >> 2 | ((var122 & 0x8000) >> 15 | var122 << 1) << 14;
                    var270 = ((var271 | var123 << 14) & 0xFFFF) >> 0;
                    int var125 = ((var271 | var123 << 14) & 0xFFFF) >> 0 | var122 << 16;
                    int var273 = ((((var271 | var123 << 14) & 0xFFFF) >> 0 | var122 << 16) & 0xF000) >> 12;
                    char var126 = (char)(((var270 | var122 << 16) & 0xF000) >> 12 | (((var271 | var123 << 14) & 0xFFFF) >> 0 | var122 << 16) << 4);
                    var10001.setCharAt(var10000, (char)(var273 | var125 << 4));
                    ++var10000;
                    var6 = -354690957;
                    continue block103;
                }
                case 208514109: {
                    var14 = var10001;
                    if (var10000 >= 6) {
                        var6 = -1620404623;
                        break block103;
                    }
                    int var117 = var10001.charAt(var10000) ^ 0xBC;
                    int var268 = (var117 & 0xFF80) >> 7;
                    int var118 = (var117 & 0xFF80) >> 7 | var117 << 9;
                    int var269 = (((var117 & 0xFF80) >> 7 | var117 << 9) & 0xFFFE) >> 1;
                    char var119 = (char)((((var268 | var117 << 9) & 0xFFFE) >> 1 | ((var117 & 0xFF80) >> 7 | var117 << 9) << 15) + 252 - 19);
                    var10001.setCharAt(var10000, (char)((var269 | var118 << 15) + 252 - 19));
                    ++var10000;
                    var6 = -317950713;
                    continue block103;
                }
                case 220283416: {
                    var14 = var10001;
                    if (var10000 >= 9) {
                        var6 = -733688794;
                        break block103;
                    }
                    int var111 = var10001.charAt(var10000) - 97 ^ 0x65;
                    char var114 = (char)((((((var111 & 0xF800) >> 11 | var111 << 5) & 0xFFC0) >> 6 | ((var111 & 0xF800) >> 11 | var111 << 5) << 10) & 0xE000) >> 13 | ((((var111 & 0xF800) >> 11 | var111 << 5) & 0xFFC0) >> 6 | ((var111 & 0xF800) >> 11 | var111 << 5) << 10) << 3);
                    var10001.setCharAt(var10000, (char)((((((var111 & 0xF800) >> 11 | var111 << 5) & 0xFFC0) >> 6 | ((var111 & 0xF800) >> 11 | var111 << 5) << 10) & 0xE000) >> 13 | ((((var111 & 0xF800) >> 11 | var111 << 5) & 0xFFC0) >> 6 | ((var111 & 0xF800) >> 11 | var111 << 5) << 10) << 3));
                    ++var10000;
                    var6 = -305061460;
                    continue block103;
                }
                case 736538901: {
                    var14 = var10001;
                    if (var10000 >= 4) {
                        var6 = 967968478;
                        break block103;
                    }
                    int var107 = (var10001.charAt(var10000) ^ 0x69) + 115;
                    char var108 = (char)(((var107 & 0x8000) >> 15 | var107 << 1) - 190 - 209);
                    var10001.setCharAt(var10000, (char)(((var107 & 0x8000) >> 15 | var107 << 1) - 190 - 209));
                    ++var10000;
                    var6 = 211120335;
                    continue block103;
                }
                case 1033407687: {
                    var14 = var10001;
                    if (var10000 >= 5) {
                        var6 = -719341393;
                        break block103;
                    }
                    char var101 = var10001.charAt(var10000);
                    char var104 = (char)(((((((var101 & 0xFFE0) >> 5 | var101 << 11) & 0xFFFE) >> 1 | ((var101 & 0xFFE0) >> 5 | var101 << 11) << 15) - 108 ^ 0x14) & 0xFF80) >> 7 | (((((var101 & 0xFFE0) >> 5 | var101 << 11) & 0xFFFE) >> 1 | ((var101 & 0xFFE0) >> 5 | var101 << 11) << 15) - 108 ^ 0x14) << 9);
                    var10001.setCharAt(var10000, (char)(((((((var101 & 0xFFE0) >> 5 | var101 << 11) & 0xFFFE) >> 1 | ((var101 & 0xFFE0) >> 5 | var101 << 11) << 15) - 108 ^ 0x14) & 0xFF80) >> 7 | (((((var101 & 0xFFE0) >> 5 | var101 << 11) & 0xFFFE) >> 1 | ((var101 & 0xFFE0) >> 5 | var101 << 11) << 15) - 108 ^ 0x14) << 9));
                    ++var10000;
                    var6 = -27831171;
                    continue block103;
                }
                default: {
                    var14 = var10001;
                    if (var10000 >= 6) {
                        var6 = 349897634;
                        break block103;
                    }
                    char var96 = var10001.charAt(var10000);
                    int var259 = (var96 & 0xFFFF) >> 0;
                    int var97 = ((var96 & 0xFFFF) >> 0 | var96 << 16) ^ 0x3F ^ 0x62 ^ 0x9F;
                    int var260 = ((((var96 & 0xFFFF) >> 0 | var96 << 16) ^ 0x3F ^ 0x62 ^ 0x9F) & 0xFFF0) >> 4;
                    var96 = (char)((((var259 | var96 << 16) ^ 0x3F ^ 0x62 ^ 0x9F) & 0xFFF0) >> 4 | (((var96 & 0xFFFF) >> 0 | var96 << 16) ^ 0x3F ^ 0x62 ^ 0x9F) << 12);
                    var10001.setCharAt(var10000, (char)(var260 | var97 << 12));
                    ++var10000;
                    var6 = -29336199;
                    continue block103;
                }
                case 1184858316: {
                    var14 = var10001;
                    if (var10000 >= 4) {
                        var6 = 888560281;
                        break block103;
                    }
                    int var92 = (var10001.charAt(var10000) ^ 0xF4) + 10 ^ 0x8B;
                    char var93 = (char)(((var92 & 0xFFFE) >> 1 | var92 << 15) ^ 0x91);
                    var10001.setCharAt(var10000, (char)(((var92 & 0xFFFE) >> 1 | var92 << 15) ^ 0x91));
                    ++var10000;
                    var6 = 927883416;
                    continue block103;
                }
                case 1308212359: {
                    var14 = var10001;
                    if (var10000 >= 5) {
                        var6 = -433039483;
                        break block103;
                    }
                    int var88 = (var10001.charAt(var10000) ^ 0x7B ^ 0xC2) + 217 + 247;
                    char var89 = (char)((var88 & 0xF800) >> 11 | var88 << 5);
                    var10001.setCharAt(var10000, (char)((var88 & 0xF800) >> 11 | var88 << 5));
                    ++var10000;
                    var6 = 783852861;
                    continue block103;
                }
                case 1442214438: {
                    var14 = var10001;
                    if (var10000 >= 4) {
                        var6 = -1863981017;
                        break block103;
                    }
                    int var83 = var10001.charAt(var10000) - 64;
                    int var255 = (var83 & 0xFF80) >> 7;
                    int var84 = ((var83 & 0xFF80) >> 7 | var83 << 9) + 69 - 137;
                    int var256 = (((var83 & 0xFF80) >> 7 | var83 << 9) + 69 - 137 & 0xE000) >> 13;
                    char var85 = (char)(((var255 | var83 << 9) + 69 - 137 & 0xE000) >> 13 | ((var83 & 0xFF80) >> 7 | var83 << 9) + 69 - 137 << 3);
                    var10001.setCharAt(var10000, (char)(var256 | var84 << 3));
                    ++var10000;
                    var6 = 646263198;
                    continue block103;
                }
                case 1468520644: {
                    var14 = var10001;
                    if (var10000 >= 3) {
                        var6 = 1255838269;
                        break block103;
                    }
                    int var78 = (var10001.charAt(var10000) ^ 0xF5) + 125 + 69;
                    int var253 = (var78 & 0xC000) >> 14;
                    int var79 = (var78 & 0xC000) >> 14 | var78 << 2;
                    int var254 = (((var78 & 0xC000) >> 14 | var78 << 2) & 0xFFF0) >> 4;
                    char var80 = (char)(((var253 | var78 << 2) & 0xFFF0) >> 4 | ((var78 & 0xC000) >> 14 | var78 << 2) << 12);
                    var10001.setCharAt(var10000, (char)(var254 | var79 << 12));
                    ++var10000;
                    var6 = 673613952;
                    continue block103;
                }
                case 1473779616: {
                    var14 = var10001;
                    if (var10000 >= 4) {
                        var6 = 1372922320;
                        break block103;
                    }
                    char var70 = var10001.charAt(var10000);
                    char var75 = (char)((((((((((var70 & '\u0000') >> 16 | var70 << 0) & 0x8000) >> 15 | ((var70 & '\u0000') >> 16 | var70 << 0) << 1) & 0xFFF8) >> 3 | ((((var70 & '\u0000') >> 16 | var70 << 0) & 0x8000) >> 15 | ((var70 & '\u0000') >> 16 | var70 << 0) << 1) << 13) & 0xFE00) >> 9 | ((((((var70 & '\u0000') >> 16 | var70 << 0) & 0x8000) >> 15 | ((var70 & '\u0000') >> 16 | var70 << 0) << 1) & 0xFFF8) >> 3 | ((((var70 & '\u0000') >> 16 | var70 << 0) & 0x8000) >> 15 | ((var70 & '\u0000') >> 16 | var70 << 0) << 1) << 13) << 7) & 0) >> 16 | ((((((((var70 & '\u0000') >> 16 | var70 << 0) & 0x8000) >> 15 | ((var70 & '\u0000') >> 16 | var70 << 0) << 1) & 0xFFF8) >> 3 | ((((var70 & '\u0000') >> 16 | var70 << 0) & 0x8000) >> 15 | ((var70 & '\u0000') >> 16 | var70 << 0) << 1) << 13) & 0xFE00) >> 9 | ((((((var70 & '\u0000') >> 16 | var70 << 0) & 0x8000) >> 15 | ((var70 & '\u0000') >> 16 | var70 << 0) << 1) & 0xFFF8) >> 3 | ((((var70 & '\u0000') >> 16 | var70 << 0) & 0x8000) >> 15 | ((var70 & '\u0000') >> 16 | var70 << 0) << 1) << 13) << 7) << 0);
                    var10001.setCharAt(var10000, (char)((((((((((var70 & '\u0000') >> 16 | var70 << 0) & 0x8000) >> 15 | ((var70 & '\u0000') >> 16 | var70 << 0) << 1) & 0xFFF8) >> 3 | ((((var70 & '\u0000') >> 16 | var70 << 0) & 0x8000) >> 15 | ((var70 & '\u0000') >> 16 | var70 << 0) << 1) << 13) & 0xFE00) >> 9 | ((((((var70 & '\u0000') >> 16 | var70 << 0) & 0x8000) >> 15 | ((var70 & '\u0000') >> 16 | var70 << 0) << 1) & 0xFFF8) >> 3 | ((((var70 & '\u0000') >> 16 | var70 << 0) & 0x8000) >> 15 | ((var70 & '\u0000') >> 16 | var70 << 0) << 1) << 13) << 7) & 0) >> 16 | ((((((((var70 & '\u0000') >> 16 | var70 << 0) & 0x8000) >> 15 | ((var70 & '\u0000') >> 16 | var70 << 0) << 1) & 0xFFF8) >> 3 | ((((var70 & '\u0000') >> 16 | var70 << 0) & 0x8000) >> 15 | ((var70 & '\u0000') >> 16 | var70 << 0) << 1) << 13) & 0xFE00) >> 9 | ((((((var70 & '\u0000') >> 16 | var70 << 0) & 0x8000) >> 15 | ((var70 & '\u0000') >> 16 | var70 << 0) << 1) & 0xFFF8) >> 3 | ((((var70 & '\u0000') >> 16 | var70 << 0) & 0x8000) >> 15 | ((var70 & '\u0000') >> 16 | var70 << 0) << 1) << 13) << 7) << 0));
                    ++var10000;
                    var6 = 681035812;
                    continue block103;
                }
                case 1617388177: {
                    var14 = var10001;
                    if (var10000 >= 4) {
                        var6 = 804075871;
                        break block103;
                    }
                    int var64 = var10001.charAt(var10000) + 210;
                    char var67 = (char)((((((var64 & 0xFFFC) >> 2 | var64 << 14) & 0xFFC0) >> 6 | ((var64 & 0xFFFC) >> 2 | var64 << 14) << 10) - 61 & 0xFC00) >> 10 | ((((var64 & 0xFFFC) >> 2 | var64 << 14) & 0xFFC0) >> 6 | ((var64 & 0xFFFC) >> 2 | var64 << 14) << 10) - 61 << 6);
                    var10001.setCharAt(var10000, (char)((((((var64 & 0xFFFC) >> 2 | var64 << 14) & 0xFFC0) >> 6 | ((var64 & 0xFFFC) >> 2 | var64 << 14) << 10) - 61 & 0xFC00) >> 10 | ((((var64 & 0xFFFC) >> 2 | var64 << 14) & 0xFFC0) >> 6 | ((var64 & 0xFFFC) >> 2 | var64 << 14) << 10) - 61 << 6));
                    ++var10000;
                    var6 = 554056531;
                    continue block103;
                }
                case 1708856781: {
                    var14 = var10001;
                    if (var10000 >= 5) {
                        var6 = 1012277492;
                        break block103;
                    }
                    char var58 = var10001.charAt(var10000);
                    char var61 = (char)(((((((var58 & 0xFFFF) >> 0 | var58 << 16) & 0xFFE0) >> 5 | ((var58 & 0xFFFF) >> 0 | var58 << 16) << 11) & 0xFE00) >> 9 | ((((var58 & 0xFFFF) >> 0 | var58 << 16) & 0xFFE0) >> 5 | ((var58 & 0xFFFF) >> 0 | var58 << 16) << 11) << 7) + 94 ^ 0x3F);
                    var10001.setCharAt(var10000, (char)(((((((var58 & 0xFFFF) >> 0 | var58 << 16) & 0xFFE0) >> 5 | ((var58 & 0xFFFF) >> 0 | var58 << 16) << 11) & 0xFE00) >> 9 | ((((var58 & 0xFFFF) >> 0 | var58 << 16) & 0xFFE0) >> 5 | ((var58 & 0xFFFF) >> 0 | var58 << 16) << 11) << 7) + 94 ^ 0x3F));
                    ++var10000;
                    var6 = 1452985751;
                    continue block103;
                }
                case 1760904962: {
                    var14 = var10001;
                    if (var10000 >= 5) {
                        var6 = 251093660;
                        break block103;
                    }
                    char var53 = var10001.charAt(var10000);
                    int var240 = (var53 & 0xF800) >> 11;
                    int var54 = ((var53 & 0xF800) >> 11 | var53 << 5) - 116;
                    int var241 = (((var53 & 0xF800) >> 11 | var53 << 5) - 116 & 0xC000) >> 14;
                    var53 = (char)((((var240 | var53 << 5) - 116 & 0xC000) >> 14 | ((var53 & 0xF800) >> 11 | var53 << 5) - 116 << 2) ^ 0x74 ^ 0xDC);
                    var10001.setCharAt(var10000, (char)((var241 | var54 << 2) ^ 0x74 ^ 0xDC));
                    ++var10000;
                    var6 = 1501894338;
                    continue block103;
                }
                case 1949612145: {
                    var14 = var10001;
                    if (var10000 >= 4) {
                        var6 = 1314747142;
                        break block103;
                    }
                    char var47 = var10001.charAt(var10000);
                    char var50 = (char)(((((((var47 & 0xFFC0) >> 6 | var47 << 10) & 0xE000) >> 13 | ((var47 & 0xFFC0) >> 6 | var47 << 10) << 3) ^ 0x9A) + 23 & 0xFFFF) >> 0 | (((((var47 & 0xFFC0) >> 6 | var47 << 10) & 0xE000) >> 13 | ((var47 & 0xFFC0) >> 6 | var47 << 10) << 3) ^ 0x9A) + 23 << 16);
                    var10001.setCharAt(var10000, (char)(((((((var47 & 0xFFC0) >> 6 | var47 << 10) & 0xE000) >> 13 | ((var47 & 0xFFC0) >> 6 | var47 << 10) << 3) ^ 0x9A) + 23 & 0xFFFF) >> 0 | (((((var47 & 0xFFC0) >> 6 | var47 << 10) & 0xE000) >> 13 | ((var47 & 0xFFC0) >> 6 | var47 << 10) << 3) ^ 0x9A) + 23 << 16));
                    ++var10000;
                    var6 = 1153657075;
                    continue block103;
                }
            }
            break;
        }
        return switch ((var6 ^ 0x439172AD ^ 0x7A97A44E ^ 0x36E15E57 ^ 0x221FD9DF ^ 0x5F492931) + 475513874) {
            case -2101198838 -> var14.toString();
            case -1846836147 -> var14.toString();
            case -1734484264 -> var14.toString();
            case -1603168549 -> var14.toString();
            case -1572962754 -> var14.toString();
            case -1428421380 -> var14.toString();
            case -1428161084 -> var14.toString();
            case -1327959055 -> var14.toString();
            case -1018333042 -> var14.toString();
            case -1006205689 -> var14.toString();
            case -558479548 -> var14.toString();
            case -211021073 -> var14.toString();
            case -22260593 -> var14.toString();
            case 0x1CCA1CA -> var14.toString();
            case 171160125 -> var14.toString();
            case 964984053 -> var14.toString();
            case 1069292956 -> var14.toString();
            case 1422110329 -> var14.toString();
            case 1497616238 -> var14.toString();
            default -> var14.toString();
            case 1734034070 -> var14.toString();
            case 1799298240 -> var14.toString();
            case 2041840919 -> var14.toString();
        };
    }

    public class_2960 kto(class_1293 var1) {
        class_2960 var2 = var1.method_5579().method_40230().map(var0 -> var0.method_29177()).orElse(null);
        if (var2 == null) {
            return null;
        }
        return var2.method_45138("mob_effect/");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void xlp(double var1, double var2, double var3, double var4, class_2960 var6) {
        boolean var8;
        class_1058 var7 = null;
        try {
            var7 = this.mc.method_72703().method_73030(new class_4730(class_4722.field_61757, var6));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        boolean bl = var8 = var7 != null && var7.method_45851() != null && !class_1047.method_4539().equals((Object)var7.method_45851().method_45816());
        if (loggedEffectTex.add(var6.toString())) {
            System.err.println("[Krypton] potion icon " + String.valueOf(var6) + " atlasHit=" + var8);
        }
        if (!var8) {
            return;
        }
        boolean var9 = GlBatch.so.bsw();
        if (var9) {
            GlBatch.so.svl();
        }
        try {
            GlBatch.tug.ceb();
            Vec2 var10 = new Vec2(1.0, 1.0);
            var10.oqw = var7.method_4594();
            var10.dtj = var7.method_4593();
            var10.lpa = var7.method_4577();
            var10.xqgr = var7.method_4575();
            GlBatch.tug.rfi(var1, var2, var3, var4, var10, KryptonColor.olz);
            class_1044 var11 = this.mc.method_1531().method_4619(var7.method_45852());
            GlBatch.tug.kli(var11.method_71659(), var11.method_75484());
        }
        finally {
            if (var9) {
                GlBatch.so.mxl();
            }
        }
    }

    public String bvh(class_1293 var1) {
        String var2 = ((class_1291)var1.method_5579().comp_349()).method_5567();
        String var3 = class_2561.method_43471((String)var2).getString();
        int var4 = var1.method_5578();
        if (var4 > 0) {
            String var6 = this.gw(var4 + 1);
            String var5 = var3;
            var3 = var5 + " " + var6;
        }
        return var3;
    }

    public String mgp(class_1293 var1) {
        if (var1.method_48559()) {
            boolean var10000 = false;
            StringBuilder var9 = new StringBuilder("**:**");
            return "**:**";
        }
        int var2 = var1.method_5584();
        int var3 = var2 / 1200;
        int var4 = var2 % 1200 / 20;
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("%02d");
        String var6 = String.format("%02d", var4);
        int var5 = var3;
        return var5 + ":" + var6;
    }

    /*
     * Unable to fully structure code
     */
    public String gw(int var1) {
        var3 = 575080447;
        var3 = var1 >= 1 && var1 <= 10 ? -1962628143 : 665265227;
        switch ((var3 + 1359480221 - 1884741632 ^ 51073769) + 1775987879 + 234366818 - 869802793) {
            default: {
                var10001 = var10000 = new String[]{"I", null, null, null, null, null, null, null, null, null};
                var10002 = 1;
                var10003 = 0;
                var10004 = new StringBuilder("\u40f5\u40f5");
                block19: while (true) {
                    var3 = 1772899023;
                    while (true) {
                        switch (var3 + 107816052 - 525247040 - 1872840142 - 767038288 - 1262519393 ^ 17765107) {
                            case -1186103725: {
                                var7 = var10004;
                                if (var10003 >= 2) ** GOTO lbl21
                                var36 = var10004.charAt(var10003) ^ 169;
                                var39 = (char)(((((((var36 & 65024) >> 9 | var36 << 7) ^ 102) & 65504) >> 5 | (((var36 & 65024) >> 9 | var36 << 7) ^ 102) << 11) & 65528) >> 3 | (((((var36 & 65024) >> 9 | var36 << 7) ^ 102) & 65504) >> 5 | (((var36 & 65024) >> 9 | var36 << 7) ^ 102) << 11) << 13);
                                var10004.setCharAt(var10003, (char)(((((((var36 & 65024) >> 9 | var36 << 7) ^ 102) & 65504) >> 5 | (((var36 & 65024) >> 9 | var36 << 7) ^ 102) << 11) & 65528) >> 3 | (((((var36 & 65024) >> 9 | var36 << 7) ^ 102) & 65504) >> 5 | (((var36 & 65024) >> 9 | var36 << 7) ^ 102) << 11) << 13));
                                ++var10003;
                                ** GOTO lbl138
lbl21:
                                // 1 sources

                                var3 = -2031983910;
                                break;
                            }
                            case 126150450: {
                                var7 = var10004;
                                if (var10003 >= 2) ** GOTO lbl29
                                var10004.setCharAt(var10003, (char)(((var10004.charAt(var10003) ^ 134) - 218 ^ 140) + 186 + 72));
                                ++var10003;
                                ** GOTO lbl140
lbl29:
                                // 1 sources

                                var3 = 848990421;
                                break;
                            }
                            case 317821980: {
                                var7 = var10004;
                                if (var10003 >= 3) ** GOTO lbl39
                                var30 = var10004.charAt(var10003) - 102;
                                var31 = (char)((((var30 & 65532) >> 2 | var30 << 14) + 177 ^ 237) - 5);
                                var10004.setCharAt(var10003, (char)((((var30 & 65532) >> 2 | var30 << 14) + 177 ^ 237) - 5));
                                ++var10003;
                                ** GOTO lbl136
lbl39:
                                // 1 sources

                                var3 = -947136537;
                                break;
                            }
                            case 529505925: {
                                var7 = var10004;
                                if (var10003 >= 4) ** GOTO lbl47
                                var10004.setCharAt(var10003, (char)(((var10004.charAt(var10003) ^ 78) - 161 ^ 232) + 206 + 57));
                                ++var10003;
                                ** GOTO lbl134
lbl47:
                                // 1 sources

                                var3 = -833136720;
                                break;
                            }
                            default: {
                                var7 = var10004;
                                if (var10003 >= 2) ** GOTO lbl57
                                var24 = (var10004.charAt(var10003) ^ 41) - 84 - 207 ^ 72;
                                var25 = (char)((var24 & 65024) >> 9 | var24 << 7);
                                var10004.setCharAt(var10003, (char)((var24 & 65024) >> 9 | var24 << 7));
                                ++var10003;
                                ** GOTO lbl132
lbl57:
                                // 1 sources

                                var3 = 1621850131;
                                break;
                            }
                            case 1765801335: {
                                var7 = var10004;
                                if (var10003 < 2) {
                                    var20 = var10004.charAt(var10003) - 108 ^ 23 ^ 178;
                                    var21 = (char)(((var20 & 49152) >> 14 | var20 << 2) ^ 248);
                                    var10004.setCharAt(var10003, (char)(((var20 & 49152) >> 14 | var20 << 2) ^ 248));
                                    ++var10003;
                                    continue block19;
                                }
                                var3 = 1625825502;
                                break;
                            }
                            case 1820694086: {
                                var7 = var10004;
                                if (var10003 >= 3) ** GOTO lbl80
                                var15 = var10004.charAt(var10003);
                                var10007 = (var15 & 65520) >> 4;
                                var16 = (var15 & 65520) >> 4 | var15 << 12;
                                var48 = (((var15 & 65520) >> 4 | var15 << 12) & 65472) >> 6;
                                var15 = (char)((((var10007 | var15 << 12) & 65472) >> 6 | ((var15 & 65520) >> 4 | var15 << 12) << 10) - 227 + 19 - 93);
                                var10004.setCharAt(var10003, (char)((var48 | var16 << 10) - 227 + 19 - 93));
                                ++var10003;
                                ** GOTO lbl130
lbl80:
                                // 1 sources

                                var3 = -1142840942;
                            }
                        }
                        switch (((var3 ^ 16598411) + 1228896645 - 1168204221 ^ 441566249) + 1674151392 - 1055951343) {
                            case -1635873478: {
                                var10001[var10002] = var7.toString();
                                var10001 = var10000;
                                var10002 = 6;
                                var10003 = 0;
                                var10004 = new StringBuilder("\u0c06\ud805\ud805");
                                break;
                            }
                            case -1631865563: {
                                var10001[var10002] = var7.toString();
                                var10001 = var10000;
                                var10002 = 2;
                                var10003 = 0;
                                var10004 = new StringBuilder("111");
                                ** GOTO lbl136
                            }
                            case -1194985695: {
                                var10001[var10002] = var7.toString();
                                var10000[9] = "X";
                                var2 = var10000;
                                return var2[var1 - 1];
                            }
                            case -909886535: {
                                var10001[var10002] = var7.toString();
                                var10001 = var10000;
                                var10002 = 7;
                                var10003 = 0;
                                var10004 = new StringBuilder("\u0006\u0005\u0005\u0005");
                                ** GOTO lbl134
                            }
                            case -319624677: {
                                var10001[var10002] = var7.toString();
                                var10001 = var10000;
                                var10002 = 8;
                                var10003 = 0;
                                var10004 = new StringBuilder("\ucc3b\ucc19");
                                ** GOTO lbl138
                            }
                            case -165778930: {
                                var10001[var10002] = var7.toString();
                                var10001 = var10000;
                                var10002 = 3;
                                var10003 = 0;
                                var10004 = new StringBuilder("#4");
                                ** GOTO lbl140
                            }
                            default: {
                                var10001[var10002] = var7.toString();
                                var10000[4] = "V";
                                var10001 = var10000;
                                var10002 = 5;
                                var10003 = 0;
                                var10004 = new StringBuilder("\uad42\u9342");
                                ** GOTO lbl132
                            }
                        }
lbl130:
                        // 2 sources

                        var3 = 1862656000;
                        continue;
lbl132:
                        // 2 sources

                        var3 = 1075918635;
                        continue;
lbl134:
                        // 2 sources

                        var3 = 536602561;
                        continue;
lbl136:
                        // 2 sources

                        var3 = 360309306;
                        continue;
lbl138:
                        // 2 sources

                        var3 = -1178744853;
                        continue;
lbl140:
                        // 2 sources

                        var3 = 134697228;
                    }
                    break;
                }
            }
            case 1330547681: 
        }
        return String.valueOf(var1);
    }

    public void lyb(class_332 var1, int var2, int var3) {
        int var77 = -1027473226;
        float var4 = this.aow.ati();
        float var5 = var4 * 2.0f;
        float var6 = var4 + 20.0f;
        float var7 = var4 + 120.0f;
        float var8 = this.xox(this.pzk, var6 - var4);
        float var9 = this.own(this.pzk, var7 - var4);
        float var10 = var8 + var4;
        float var11 = var9 + var4;
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Radar");
        this.gsh("Radar", var8, var9, var5, var5);
        float var12 = this.kn.ati() * 100.0f;
        KryptonColor var13 = new KryptonColor(0, 0, 0, 0);
        KryptonColor var14 = this.uqa.ax() ? ColorUtil.qje(2, 255) : this.dcy.hh();
        KryptonColor var15 = new KryptonColor(var14.jtr(), var14.kj(), var14.lgv(), 100);
        DrawHelper.vrx(var1, var10 - var4 - 1.0f, var11 - var4 - 1.0f, var10 + var4 + 1.0f, var11 + var4 + 1.0f, var4 + 1.0f, var4 + 1.0f, var4 + 1.0f, var4 + 1.0f, var15, var13, var13, 0.0, false);
        DrawHelper.vrx(var1, var10 - var4, var11 - var4, var10 + var4, var11 + var4, var4, var4, var4, var4, new KryptonColor(20.0f, 20.0f, 30.0f, var12), var13, var13, 0.0, true);
        float var16 = var4 * 0.85f;
        KryptonColor var17 = new KryptonColor(255, 255, 255, 50);
        GlBatch.scl(var10 - var16, var11, var10 + var16, var11 + 1.0f, var17.lil());
        GlBatch.scl(var10, var11 - var16, var10 + 1.0f, var11 + var16, var17.lil());
        int var18 = 1;
        block9: while (true) {
            var77 = 1421211747;
            while (true) {
                switch ((var77 ^ 0x519317E6) - 1227831672 - 612048971 - 786217747 - 606094622 + 583002114) {
                    default: {
                        KryptonColor var10000;
                        float var22;
                        KryptonColor var78 = new KryptonColor(255, 255, 255, 100);
                        KryptonColor var79 = new KryptonColor(var14.jtr(), var14.kj(), var14.lgv(), 200);
                        float var20 = var4 - 14.0f;
                        float var21 = this.mc.field_1724.method_36454();
                        float var23 = var22 = (float)Math.toRadians(var21);
                        float var24 = var10 + (float)(Math.sin(var23) * (double)var20);
                        float var25 = var11 + (float)(Math.cos(var23) * (double)var20);
                        String var26 = "N";
                        float var27 = (int)FontRenderer.nkq().vzf(var26);
                        FontRenderer.nkq().jq(var26, var24 - var27 / 2.0f, var25 - 4.0f, new KryptonColor(var79.lil()), false);
                        float var28 = var22 + (float)Math.PI;
                        float var29 = var10 + (float)(Math.sin(var28) * (double)var20);
                        float var30 = var11 + (float)(Math.cos(var28) * (double)var20);
                        String var31 = "S";
                        float var32 = (int)FontRenderer.nkq().vzf(var31);
                        FontRenderer.nkq().jq(var31, var29 - var32 / 2.0f, var30 - 4.0f, new KryptonColor(var78.lil()), false);
                        float var33 = var22 - 1.5707964f;
                        float var34 = var10 + (float)(Math.sin(var33) * (double)var20);
                        float var35 = var11 + (float)(Math.cos(var33) * (double)var20);
                        String var36 = "E";
                        float var37 = (int)FontRenderer.nkq().vzf(var36);
                        FontRenderer.nkq().jq(var36, var34 - var37 / 2.0f, var35 - 4.0f, new KryptonColor(var78.lil()), false);
                        float var38 = var22 + 1.5707964f;
                        float var39 = var10 + (float)(Math.sin(var38) * (double)var20);
                        float var40 = var11 + (float)(Math.cos(var38) * (double)var20);
                        String var41 = "W";
                        float var42 = (int)FontRenderer.nkq().vzf(var41);
                        FontRenderer.nkq().jq(var41, var39 - var42 / 2.0f, var40 - 4.0f, new KryptonColor(var78.lil()), false);
                        HashSet<UUID> var43 = new HashSet<UUID>();
                        if (this.mc.field_1687 != null) {
                            for (class_1297 var45 : this.mc.field_1687.method_18112()) {
                                float var68;
                                float var67;
                                class_243 var48;
                                class_243 var47;
                                double var49;
                                if (var45 == this.mc.field_1724 || !(var45 instanceof class_1657)) continue;
                                class_1657 var46 = (class_1657)var45;
                                if (!this.kck.ax() || (var49 = (var47 = this.mc.field_1724.method_73189()).method_1022(var48 = var45.method_73189())) > (double)this.ige.ati()) continue;
                                double var51 = var48.field_1352 - var47.field_1352;
                                double var53 = var48.field_1350 - var47.field_1350;
                                double var55 = Math.toRadians(var21);
                                double var57 = var51 * Math.cos(var55) + var53 * Math.sin(var55);
                                double var59 = var53 * Math.cos(var55) - var51 * Math.sin(var55);
                                double var61 = (var4 - 15.0f) / this.ige.ati();
                                float var63 = (float)((double)var10 - var57 * var61);
                                float var64 = (float)((double)var11 - var59 * var61);
                                UUID var65 = var46.method_5667();
                                var43.add(var65);
                                float[] var66 = (float[])this.yap.get(var65);
                                if (var66 != null) {
                                    var67 = (float)MathUtil.bfd(0.15, var66[0], var63);
                                    var68 = (float)MathUtil.bfd(0.15, var66[1], var64);
                                } else {
                                    var67 = var63;
                                    var68 = var64;
                                }
                                this.yap.put(var65, new float[]{var67, var68});
                                float var69 = (float)Math.sqrt(Math.pow(var67 - var10, 2.0) + Math.pow(var68 - var11, 2.0));
                                if (!(var69 <= var4 - 15.0f)) continue;
                                float var70 = this.mc.method_22683().method_4495();
                                int var71 = 7;
                                float var72 = (float)var71 * var70 / 2.0f;
                                DrawHelper.vrx(var1, var67 - var72 - 2.0f, var68 - var72 - 2.0f, var67 + var72 + 2.0f, var68 + var72 + 2.0f, var72 + 2.0f, var72 + 2.0f, var72 + 2.0f, var72 + 2.0f, new KryptonColor(var14.jtr(), var14.kj(), var14.lgv(), 70), var13, var13, 0.0, false);
                                DrawHelper.vrx(var1, var67 - var72, var68 - var72, var67 + var72, var68 + var72, 2.0, 2.0, 2.0, 2.0, new KryptonColor(10, 10, 15, 220), var13, var13, 0.0, false);
                                class_640 var73 = this.mc.method_1562().method_2871(var46.method_5667());
                                if (var73 == null) continue;
                                class_2960 var74 = var73.method_52810().comp_1626().comp_3627();
                                int var75 = Math.round((var67 - var72) / var70);
                                int var76 = Math.round((var68 - var72) / var70);
                                RenderState.win();
                                var1.method_25302(class_10799.field_56883, var74, var75, var76, 8.0f, 8.0f, var71, var71, 8, 8, 64, 64);
                                var1.method_25302(class_10799.field_56883, var74, var75, var76, 40.0f, 8.0f, var71, var71, 8, 8, 64, 64);
                                RenderState.sf();
                            }
                        }
                        var77 = -1498583097;
                        block12: while (true) {
                            switch ((var77 - 1657808791 ^ 0x7115FF07 ^ 0x3D7833E4) - 527074956 - 1018530841 ^ 0x292A9593) {
                                default: {
                                    this.yap.keySet().retainAll(var43);
                                    if (this.uqa.ax()) {
                                        var10000 = ColorUtil.qje(2, 255);
                                        break block12;
                                    }
                                    var77 = -351485527;
                                    continue block12;
                                }
                                case 1092342239: {
                                    var10000 = this.dcy.hh();
                                    break block12;
                                }
                            }
                            break;
                        }
                        KryptonColor var80 = var10000;
                        KryptonColor var81 = new KryptonColor(var80.jtr(), var80.kj(), var80.lgv(), 120);
                        DrawHelper.vrx(var1, var10 - 6.0f, var11 - 6.0f, var10 + 6.0f, var11 + 6.0f, 6.0, 6.0, 6.0, 6.0, var81, var13, var13, 0.0, false);
                        DrawHelper.vrx(var1, var10 - 4.0f, var11 - 4.0f, var10 + 4.0f, var11 + 4.0f, 4.0, 4.0, 4.0, 4.0, var80, var13, var13, 0.0, false);
                        float var82 = 6.0f;
                        float var83 = var11 - var4 + 11.0f;
                        int var84 = var80.lil();
                        DrawHelper.vrx(var1, var10 - var82 - 1.0f, var83 - var82 - 2.0f, var10 + var82 + 2.0f, var83 + 2.0f, 4.0, 4.0, 4.0, 4.0, new KryptonColor(var80.jtr(), var80.kj(), var80.lgv(), 40), var13, var13, 0.0, false);
                        int var85 = 0;
                        block13: while (true) {
                            var77 = 20065669;
                            while (true) {
                                switch (((var77 + 637117737 ^ 0x117CD0BC) + 1205119825 ^ 0x758C8A57) + 687058562 ^ 0x1A3E4AF3) {
                                    case -167237765: {
                                        return;
                                    }
                                }
                                if ((float)var85 < var82) {
                                    GlBatch.scl(var10 - (float)var85, var83 - var82 + (float)var85, var10 + (float)var85 + 1.0f, var83 - var82 + (float)var85 + 1.0f, var84);
                                    ++var85;
                                    continue block13;
                                }
                                var77 = 1502328211;
                            }
                            break;
                        }
                    }
                    case 1732214163: 
                }
                if (var18 <= 2) {
                    float var19 = (var4 - 10.0f) * (float)var18 / 2.0f;
                    DrawHelper.vrx(var1, var10 - var19, var11 - var19, var10 + var19, var11 + var19, var19, var19, var19, var19, new KryptonColor(255, 255, 255, 30), var13, var13, 0.0, false);
                    ++var18;
                    continue block9;
                }
                var77 = -318455060;
            }
            break;
        }
    }

    public void ahp(class_332 var1, int var2) {
        int var33 = 528864002;
        List var3 = this.sva();
        float var4 = 8.0f;
        float var5 = 20.0f;
        float var6 = this.kn.ati() * 255.0f;
        float var7 = 10.0f;
        HashSet<String> var8 = new HashSet<String>();
        Iterator<Object> var9 = var3.iterator();
        block17: while (true) {
            var33 = 1299808830;
            block18: while (true) {
                block32: {
                    switch ((var33 + 2062611919 - 514090984 + 1199303634 ^ 0x29B29A76 ^ 0x67C7C1D9) + 1264016879) {
                        case -1245433743: {
                            if (!var9.hasNext()) {
                                var33 = 1222152795;
                                continue block18;
                            }
                            Module var36 = (Module)var9.next();
                            PlayerHudData var39 = (PlayerHudData)this.ry.computeIfAbsent(var36.getName(), var0 -> new PlayerHudData());
                            var39.ujb = true;
                            var39.ngr = false;
                            var39.wag = MathUtil.qpr(var39.wag, 1.0f, var7);
                            var39.pci = MathUtil.qpr(var39.pci, 1.0f, var7);
                            break block32;
                        }
                        case -466081611: {
                            var9 = var3.iterator();
                            break block32;
                        }
                        case -299125334: {
                            var9 = this.ry.entrySet().iterator();
                            break;
                        }
                        case 176946759: {
                            if (var9.hasNext()) {
                                Module var35 = (Module)var9.next();
                                var8.add(var35.getName());
                                continue block17;
                            }
                            var33 = 852301744;
                            continue block18;
                        }
                        case 576831589: {
                            if (!var9.hasNext()) {
                                var33 = -1655459326;
                                continue block18;
                            }
                            Map.Entry var34 = (Map.Entry)var9.next();
                            if (var8.contains(var34.getKey())) break;
                            PlayerHudData var38 = (PlayerHudData)var34.getValue();
                            var38.ujb = false;
                            var38.wag = MathUtil.qpr(var38.wag, 0.0f, var7);
                            var38.pci = MathUtil.qpr(var38.pci, 0.0f, var7);
                            if (!(var38.wag < 0.02f) || !(var38.pci < 0.02f)) break;
                            var38.ngr = true;
                            var9.remove();
                            break;
                        }
                        default: {
                            float var10000;
                            float var10 = 0.0f;
                            Iterator var11 = var3.iterator();
                            block19: while (true) {
                                var33 = 461286050;
                                block20: while (true) {
                                    switch ((var33 + 278812889 + 743547766 - 142463426 ^ 0x61AD7236) + 9363566 - 1855866299) {
                                        case -1206253462: {
                                            if (var3.isEmpty()) {
                                                var10000 = 20.0f;
                                                break block19;
                                            }
                                            var33 = -991006673;
                                            continue block20;
                                        }
                                        case -1068613172: {
                                            if (var11.hasNext()) {
                                                Module var12 = (Module)var11.next();
                                                var10 = (float)Math.max((double)var10, FontRenderer.nkq().vzf(var12.getName().toLowerCase()) + (double)(var4 * 2.0f));
                                                continue block19;
                                            }
                                            var33 = 319943924;
                                            continue block20;
                                        }
                                        default: {
                                            var10000 = (float)var3.size() * (var5 + 2.0f);
                                            break block19;
                                        }
                                    }
                                    break;
                                }
                                break;
                            }
                            float var37 = var10000;
                            float var40 = this.xox(this.mtp, (float)var2 - var10 - 8.0f);
                            float var13 = this.own(this.mtp, 8.0f);
                            boolean var10001 = false;
                            StringBuilder var10002 = new StringBuilder("Modules");
                            this.gsh("Modules", var40, var13, var10, var37);
                            float var14 = var13;
                            int var15 = 0;
                            block21: while (true) {
                                var33 = -951471639;
                                block22: while (true) {
                                    switch (((var33 ^ 0x65EE9132) - 175893494 + 236092768 ^ 0x713FEB2B) + 756864253 - 242086120) {
                                        case -172933757: {
                                            if (var15 < var3.size()) {
                                                Module var16 = (Module)var3.get(var15);
                                                String var17 = var16.getName().toLowerCase();
                                                float var18 = (int)FontRenderer.nkq().vzf(var17);
                                                PlayerHudData var19 = (PlayerHudData)this.ry.get(var16.getName());
                                                float var20 = var19 != null ? var19.wag : 1.0f;
                                                float var21 = var19 != null ? var19.pci : 1.0f;
                                                float var22 = var40 + var10;
                                                float var23 = var22 - var18 - var4 * 2.0f;
                                                float var24 = (var10 + 10.0f) * (1.0f - var20);
                                                float var25 = var23 + var24;
                                                float var26 = var22 + var24;
                                                int var27 = (int)(var6 * var21);
                                                KryptonColor var28 = new KryptonColor(30, 30, 40, var27);
                                                KryptonColor var29 = new KryptonColor(0, 0, 0, 0);
                                                DrawHelper.vrx(var1, var25, var14, var26, var14 + var5, 3.0, 3.0, 3.0, 3.0, var28, var29, var29, 0.0, false);
                                                KryptonColor var30 = this.uqa.ax() ? ColorUtil.qje(2 + var15 * 5, 255) : this.dcy.hh();
                                                int var31 = 0;
                                                block23: while (true) {
                                                    var33 = -714539191;
                                                    while (true) {
                                                        switch ((var33 - 484849640 ^ 0x91B7FF ^ 0x6FD14387) + 1184038780 - 1765111371 - 1880562167) {
                                                            case -1300486137: {
                                                                KryptonColor var41 = this.hdt();
                                                                int var32 = new KryptonColor((float)var41.kfl, (float)var41.smq, (float)var41.gx, (float)var41.qg * var21).lil();
                                                                FontRenderer.nkq().jq(var17, var25 + var4, var14 + 3.0f, new KryptonColor(var32), false);
                                                                var14 += var5 + 2.0f;
                                                                ++var15;
                                                                continue block21;
                                                            }
                                                        }
                                                        if (var31 < 3) {
                                                            GlBatch.scl(var26 - 3.0f + (float)var31, var14, var26 - 2.0f + (float)var31, var14 + var5, new KryptonColor((float)var30.jtr(), (float)var30.kj(), (float)var30.lgv(), (float)(255 - var31 * 60) * var21).lil());
                                                            ++var31;
                                                            continue block23;
                                                        }
                                                        var33 = 1197180061;
                                                    }
                                                    break;
                                                }
                                            }
                                            var33 = 1257379054;
                                            continue block22;
                                        }
                                    }
                                    break;
                                }
                                break;
                            }
                            return;
                        }
                    }
                    var33 = -172572640;
                    continue;
                }
                var33 = -2142171276;
            }
            break;
        }
    }

    public void qkr(class_332 var1, int var2, int var3) {
        int var21 = 1331829008;
        this.fvd.removeIf(var0 -> var0.yxv());
        block19: while (true) {
            var21 = 1329733274;
            block20: while (true) {
                switch (((var21 + 789480872 ^ 0x11503EE6) - 114540517 - 666974045 ^ 0x742FB3B1) - 978772252) {
                    case -493778736: {
                        float var4 = 280.0f;
                        float var5 = 65.0f;
                        float var6 = 12.0f;
                        HudCorner var7 = (HudCorner)this.cuh.ew();
                        var21 = var7 != HudCorner.gd && var7 != HudCorner.nx ? 1638519521 : -89090379;
                        boolean var8 = switch (var21 - 1672298424 - 1193278802 + 249113409 + 491879839 - 1761363646 + 1748327915) {
                            case -499100188 -> false;
                            default -> true;
                        };
                        var21 = var7 != HudCorner.co && var7 != HudCorner.nx ? -1914120668 : 309140964;
                        boolean var9 = switch ((var21 + 1783794045 - 1866238680 ^ 0x685FEF0D) - 1066997210 + 1380753737 ^ 0x1FECF3C9) {
                            case -323472134 -> false;
                            default -> true;
                        };
                        float var10 = 15.0f;
                        float var11 = var8 ? (float)var2 - var4 - var10 : var10;
                        float var12 = var9 ? (float)var3 - var5 - var10 : var10;
                        int var13 = 0;
                        Iterator<HudEntry> var14 = this.fvd.iterator();
                        block21: while (true) {
                            var21 = -292476885;
                            while (true) {
                                switch ((var21 - 40525645 + 1173275216 ^ 0x3FEB031E) + 468092283 - 974492201 - 2027758438) {
                                    default: {
                                        this.abt = var13;
                                        return;
                                    }
                                    case 1995593756: 
                                }
                                if (var14.hasNext()) {
                                    float var29;
                                    float var19;
                                    HudEntry var15 = var14.next();
                                    var15.ees();
                                    float var16 = var15.sud();
                                    if (var16 <= 0.0f) continue block21;
                                    float var17 = var15.dvo();
                                    float var18 = (var4 + var10) * (1.0f - var17);
                                    if (var15.gzgw() && var15.zpr() == null) {
                                        var19 = ((float)var2 - var4) / 2.0f;
                                    } else {
                                        var21 = -477463232;
                                        block23: while (true) {
                                            switch ((var21 - 1518626351 - 398086368 ^ 0x6AFAF3C7 ^ 0x58BDAC2A) - 1653909510 ^ 0x134D673D) {
                                                case -214264085: {
                                                    if (var8) {
                                                        var19 = var11 + var18;
                                                        break block23;
                                                    }
                                                    var21 = 469751006;
                                                    continue block23;
                                                }
                                                default: {
                                                    var19 = var11 - var18;
                                                    break block23;
                                                }
                                            }
                                            break;
                                        }
                                    }
                                    var21 = 1472538777;
                                    block24: while (true) {
                                        switch ((var21 ^ 0x363D503E) + 898804494 - 747836227 + 781585702 - 119731640 + 1579824354) {
                                            default: {
                                                if (var9) {
                                                    var29 = var12 - (float)var13 * (var5 + var6);
                                                    break block24;
                                                }
                                                var21 = 1421167972;
                                                continue block24;
                                            }
                                            case -249233035: {
                                                var29 = var12 + (float)var13 * (var5 + var6);
                                                break block24;
                                            }
                                        }
                                        break;
                                    }
                                    float var20 = var29;
                                    this.jgv(var1, var15, var19, var20, var4, var5, var16);
                                    if (var13 < 5) {
                                        this.hpl[var13 * 4] = var19;
                                        this.hpl[var13 * 4 + 1] = var20;
                                        this.hpl[var13 * 4 + 2] = var4;
                                        this.hpl[var13 * 4 + 3] = var5;
                                    }
                                    ++var13;
                                    continue block21;
                                }
                                var21 = -1285615928;
                            }
                            break;
                        }
                    }
                    default: {
                        if (this.fvd.size() < 5 && !this.sj.isEmpty()) {
                            this.fvd.add(this.sj.poll());
                            continue block19;
                        }
                        var21 = 936800050;
                        continue block20;
                    }
                    case 47808559: 
                }
                this.abt = 0;
                if (this.fvd.isEmpty()) {
                    return;
                }
                var21 = 1459513809;
            }
            break;
        }
    }

    public void jgv(class_332 var1, HudEntry var2, float var3, float var4, float var5, float var6, float var7) {
        float var8 = 8.0f;
        KryptonColor var9 = new KryptonColor(18.0f, 18.0f, 22.0f, 200.0f * var7);
        KryptonColor var10 = new KryptonColor(0, 0, 0, 0);
        DrawHelper.vrx(var1, var3, var4, var3 + var5, var4 + var6, var8, var8, var8, var8, var9, var10, var10, 0.0, true);
        float var11 = var3 + 35.0f;
        float var12 = var4 + var6 / 2.0f;
        float var13 = 18.0f;
        KryptonColor var14 = var2.tnt(var7);
        DrawHelper.vrx(var1, var11 - var13, var12 - var13, var11 + var13, var12 + var13, var13, var13, var13, var13, var14, var10, var10, 0.0, false);
        class_1799 var15 = var2.xmv();
        double var16 = this.mc.method_22683().method_4495();
        int var18 = (int)Math.round((double)var11 / var16 - 8.0);
        int var19 = (int)Math.round((double)var12 / var16 - 8.0);
        RenderState.win();
        var1.method_51427(var15, var18, var19);
        RenderState.sf();
        float var20 = var5 - 16.0f;
        float var21 = 3.0f;
        float var22 = var3 + 8.0f;
        float var23 = var4 + var6 - var21 - 4.0f;
        KryptonColor var24 = new KryptonColor(30.0f, 30.0f, 35.0f, 150.0f * var7);
        GlBatch.scl(var22, var23, var22 + var20, var23 + var21, var24.lil());
        float var25 = var2.hco();
        float var26 = var20 * var25;
        KryptonColor var27 = var2.ce(var7);
        if (var26 > 0.0f) {
            GlBatch.scl(var22, var23, var22 + var26, var23 + var21, var27.lil());
        }
        KryptonColor var28 = new KryptonColor((float)this.hdt().kfl, (float)this.hdt().smq, (float)this.hdt().gx, 255.0f * var7);
        Matrix3x2fStack var29 = var1.method_51448();
        var29.pushMatrix();
        float var30 = 1.1f;
        int var31 = (int)(var3 + 68.0f);
        int var32 = (int)(var4 + 14.0f);
        var29.translate((float)var31, (float)var32);
        var29.scale(var30, var30);
        var29.translate((float)(-var31), (float)(-var32));
        FontRenderer.nkq().jq(var2.ocu(), var31, var32, new KryptonColor(var28.lil()), false);
        var29.popMatrix();
        String var33 = var2.ily();
        KryptonColor var34 = new KryptonColor((float)this.ix().kfl, (float)this.ix().smq, (float)this.ix().gx, 220.0f * var7);
        Matrix3x2fStack var35 = var1.method_51448();
        var35.pushMatrix();
        float var36 = 0.85f;
        int var37 = (int)(var3 + 68.0f);
        int var38 = (int)(var4 + 36.0f);
        var35.translate((float)var37, (float)var38);
        var35.scale(var36, var36);
        var35.translate((float)(-var37), (float)(-var38));
        FontRenderer.nkq().jq(var33, var37, var38, new KryptonColor(var34.lil()), false);
        var35.popMatrix();
    }

    @EventHandler
    public void yj(MouseEvent var1) {
        int var12 = 1312785492;
        var12 = this.isEnabled() && this.jfh.ax() ? -550221955 : 1900248903;
        block9: while (true) {
            switch (((var12 + 445310445 ^ 0x2CEE5F03) + 1808297178 - 1802123997 ^ 0x4AACCFF8) - 1869620284) {
                case -1508732508: {
                    double var2 = this.mc.method_22683().method_4495();
                    float var4 = (float)(var1.dpy.comp_4798() * var2);
                    float var5 = (float)(var1.dpy.comp_4799() * var2);
                    int var6 = Math.min(this.abt, this.fvd.size());
                    int var7 = 0;
                    block10: while (true) {
                        var12 = -1447106770;
                        block11: while (true) {
                            switch (((var12 + 2118551743 ^ 0x5C73E5E ^ 0x7930EAB3) + 954140833 ^ 0x42989193) + 1036076456) {
                                default: {
                                    if (var7 < var6) {
                                        float var8 = this.hpl[var7 * 4];
                                        float var9 = this.hpl[var7 * 4 + 1];
                                        float var10 = this.hpl[var7 * 4 + 2];
                                        float var11 = this.hpl[var7 * 4 + 3];
                                        if (var4 >= var8 && var4 <= var8 + var10 && var5 >= var9 && var5 <= var9 + var11) {
                                            this.fvd.get(var7).bps();
                                            var1.li();
                                            return;
                                        }
                                        ++var7;
                                        continue block10;
                                    }
                                    var12 = -1722981829;
                                    continue block11;
                                }
                                case 614276307: 
                            }
                            break;
                        }
                        break;
                    }
                    return;
                }
                case 798181218: {
                    if (var1.wad != 1) {
                        return;
                    }
                    var12 = -1120917248;
                    continue block9;
                }
                case 1101998039: {
                    if (var1.dpy.method_74245() != 0) {
                        return;
                    }
                    var12 = 1828349402;
                    continue block9;
                }
                default: {
                    if (this.mc.field_1755 == KryptonClient.euq.eag) {
                        return;
                    }
                    var12 = 1471361323;
                    continue block9;
                }
                case 2120384400: 
            }
            break;
        }
    }

    public List sva() {
        int var2 = -1960580409;
        List<Module> var1 = KryptonClient.euq.xp().kx();
        return switch (((switch ((this.one.ew().ordinal() ^ 0x65BC34BD ^ 0x14282E63 ^ 0x7C3E2FDC) - 2021908759 - 603101707 + 1416681011) {
            case -979070959 -> -1537776417;
            case -979070957 -> -475062610;
            case -979070956 -> -261969595;
            default -> -697994737;
        }) + 2045801459 - 1691891914 + 518091414 ^ 0x218DD44C) + 961215753 - 1112271584) {
            case -254027525 -> var1.stream().sorted(Comparator.comparingInt(var0 -> var0.getCategory().ordinal()).thenComparing(var0 -> var0.getName())).toList();
            case -53439119 -> var1.stream().sorted(Comparator.comparing(var0 -> var0.getName())).toList();
            default -> throw new MatchException(null, null);
            case 757344842 -> var1.stream().sorted((var0, var1x) -> Integer.compare((int)FontRenderer.nkq().vzf(var1x.getName()), (int)FontRenderer.nkq().vzf(var0.getName()))).toList();
        };
    }

    public String tdv() {
        class_640 var1;
        if (this.mc != null && this.mc.field_1724 != null && this.mc.method_1562() != null && (var1 = this.mc.method_1562().method_2871(this.mc.field_1724.method_5667())) != null) {
            return String.valueOf(var1.method_2959());
        }
        return "0";
    }

    private static /* synthetic */ Object lambda$sty$0(Object var0) {
        return new PlayerHudData();
    }

    private /* synthetic */ void lambda$new$10(Integer var1x, Integer var2x) {
        this.ypn.rpo(var1x, var2x);
    }

    private /* synthetic */ void lambda$new$9(Integer var1x, Integer var2x) {
        this.ipq.rpo(var1x, var2x);
    }

    private /* synthetic */ void lambda$new$8(Integer var1x, Integer var2x) {
        this.mtp.rpo(var1x, var2x);
    }

    private /* synthetic */ void lambda$new$7(Integer var1x, Integer var2x) {
        this.izr.rpo(var1x, var2x);
    }

    private /* synthetic */ void lambda$new$6(Integer var1x, Integer var2x) {
        this.san.rpo(var1x, var2x);
    }

    private /* synthetic */ void lambda$new$5(Integer var1x, Integer var2x) {
        this.xhm.rpo(var1x, var2x);
    }

    private /* synthetic */ void lambda$new$4(Integer var1x, Integer var2x) {
        this.udf.rpo(var1x, var2x);
    }

    private /* synthetic */ void lambda$new$3(Integer var1x, Integer var2x) {
        this.pzk.rpo(var1x, var2x);
    }

    private /* synthetic */ void lambda$new$2(Integer var1x, Integer var2x) {
        this.mfm.rpo(var1x, var2x);
    }

    private /* synthetic */ void lambda$new$1(Integer var1x, Integer var2x) {
        this.nwi.rpo(var1x, var2x);
    }

    private /* synthetic */ void lambda$new$0(Integer var1x, Integer var2x) {
        this.ylevelBounds.rpo(var1x, var2x);
    }

    static {
        loz = 5;
        loggedEffectTex = new HashSet<String>();
        ive = 20;
        btt = 10.0f;
        rbf = 26.0f;
        eec = 18.0f;
        lit = 5.0f;
        zhc = 12.0f;
        tvx = 3.0f;
        pnw = 8.0f;
        pff = 42.0f;
        qzf = 4.0f;
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("KRYPTON+");
        uod = "KRYPTON+";
        var10000 = false;
        var10001 = new StringBuilder("HH:mm:ss");
        zb = new SimpleDateFormat("HH:mm:ss");
        wyb = new KryptonColor(255, 255, 255, 255);
        fzd = new KryptonColor(195, 185, 235, 255);
        wybDark = new KryptonColor(12, 12, 18, 255);
        fzdDark = new KryptonColor(88, 58, 170, 255);
        bpy = new KryptonColor(140, 90, 255, 90);
    }
}

