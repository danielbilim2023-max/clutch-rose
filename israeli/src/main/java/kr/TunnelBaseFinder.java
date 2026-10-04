/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1268
 *  net.minecraft.class_1269
 *  net.minecraft.class_1657
 *  net.minecraft.class_1661
 *  net.minecraft.class_1703
 *  net.minecraft.class_1707
 *  net.minecraft.class_1713
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_1893
 *  net.minecraft.class_2189
 *  net.minecraft.class_2246
 *  net.minecraft.class_2248
 *  net.minecraft.class_2338
 *  net.minecraft.class_2350
 *  net.minecraft.class_2384
 *  net.minecraft.class_243
 *  net.minecraft.class_2561
 *  net.minecraft.class_2596
 *  net.minecraft.class_2636
 *  net.minecraft.class_2661
 *  net.minecraft.class_2818
 *  net.minecraft.class_2846
 *  net.minecraft.class_2846$class_2847
 *  net.minecraft.class_310
 *  net.minecraft.class_3532
 *  net.minecraft.class_4050
 *  net.minecraft.class_5250
 *  net.minecraft.class_634
 */
package kr;

import dev.krypton.mixin.MobSpawnerLogicAccessor;
import dev.krypton.nativ.Loader;
import java.lang.invoke.LambdaMetafactory;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.Random;
import java.util.Set;
import java.util.function.Supplier;
import kr.AttackKeyHandler;
import kr.AutoEat;
import kr.AutoTotem;
import kr.BlockSetSetting;
import kr.BooleanSetting;
import kr.ColorUtil;
import kr.CompassDirection;
import kr.DiscordWebhook;
import kr.EnchantmentUtil;
import kr.EventHandler;
import kr.GridLruCache;
import kr.GridPos;
import kr.InventoryUtil;
import kr.KryptonClient;
import kr.KryptonColor;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.PathNode;
import kr.Setting;
import kr.StorageBlocks;
import kr.StringSetting;
import kr.WalkMode;
import kr.Waypoint;
import kr.WorldHelper;
import kr.WorldRenderEvent;
import kr.WorldTickEvent;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1703;
import net.minecraft.class_1707;
import net.minecraft.class_1713;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1893;
import net.minecraft.class_2189;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2384;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2596;
import net.minecraft.class_2636;
import net.minecraft.class_2661;
import net.minecraft.class_2818;
import net.minecraft.class_2846;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4050;
import net.minecraft.class_5250;
import net.minecraft.class_634;

public class TunnelBaseFinder
extends Module {
    public static float rzy = 1.6f;
    public static float yzh = 1.2f;
    public BlockSetSetting squ;
    public NumberSetting jx;
    public BooleanSetting fk;
    public BooleanSetting abf;
    public NumberSetting mt;
    public BooleanSetting ikf;
    public NumberSetting cn;
    public BooleanSetting eog;
    public StringSetting tq;
    public BooleanSetting dlx;
    public BooleanSetting gvp;
    public NumberSetting hp;
    public int pa;
    public int upyt;
    public Map<GridPos, Boolean> ooo;
    public Random pze;
    public CompassDirection dfg;
    public WalkMode sf;
    public int hb;
    public int uaj;
    public Set<GridPos> kqx;
    public GridPos tth;
    public ArrayList sjr;
    public int ofe;
    public class_2338 wmc;
    public boolean zz;
    public boolean sh;
    public boolean ipl;
    public int cpr;
    public int hl;
    public int edk;
    public int idqx;
    public float ojm;
    public float nnu;
    public int pjo;
    public int uuo;
    public boolean csc;
    public int ace;
    public int jtr;
    public float arv;
    public float ux;

    /*
     * Unable to fully structure code
     */
    public TunnelBaseFinder() {
        super("", "", -1, ModuleCategory.DONUT);
        var1 = -513694614;
        var10002 = new StringBuilder("\u0150\u01d4\u01b8\u01b8\u0194\u01b0\u0080\u0108\u0184\u01cc\u0194\u0080\u0118\u01a4\u01b8\u0190\u0194\u01c8");
        for (var10001 = 0; var10001 < 18; ++var10001) {
            var68 = var10002.charAt(var10001);
            var73 = (char)((((((((((var68 & 64512) >> 10 | var68 << 6) & 65532) >> 2 | ((var68 & 64512) >> 10 | var68 << 6) << 14) & 49152) >> 14 | ((((var68 & 64512) >> 10 | var68 << 6) & 65532) >> 2 | ((var68 & 64512) >> 10 | var68 << 6) << 14) << 2) & 65472) >> 6 | ((((((var68 & 64512) >> 10 | var68 << 6) & 65532) >> 2 | ((var68 & 64512) >> 10 | var68 << 6) << 14) & 49152) >> 14 | ((((var68 & 64512) >> 10 | var68 << 6) & 65532) >> 2 | ((var68 & 64512) >> 10 | var68 << 6) << 14) << 2) << 10) & 65532) >> 2 | ((((((((var68 & 64512) >> 10 | var68 << 6) & 65532) >> 2 | ((var68 & 64512) >> 10 | var68 << 6) << 14) & 49152) >> 14 | ((((var68 & 64512) >> 10 | var68 << 6) & 65532) >> 2 | ((var68 & 64512) >> 10 | var68 << 6) << 14) << 2) & 65472) >> 6 | ((((((var68 & 64512) >> 10 | var68 << 6) & 65532) >> 2 | ((var68 & 64512) >> 10 | var68 << 6) << 14) & 49152) >> 14 | ((((var68 & 64512) >> 10 | var68 << 6) & 65532) >> 2 | ((var68 & 64512) >> 10 | var68 << 6) << 14) << 2) << 10) << 14);
            var10002.setCharAt(var10001, (char)((((((((((var68 & 64512) >> 10 | var68 << 6) & 65532) >> 2 | ((var68 & 64512) >> 10 | var68 << 6) << 14) & 49152) >> 14 | ((((var68 & 64512) >> 10 | var68 << 6) & 65532) >> 2 | ((var68 & 64512) >> 10 | var68 << 6) << 14) << 2) & 65472) >> 6 | ((((((var68 & 64512) >> 10 | var68 << 6) & 65532) >> 2 | ((var68 & 64512) >> 10 | var68 << 6) << 14) & 49152) >> 14 | ((((var68 & 64512) >> 10 | var68 << 6) & 65532) >> 2 | ((var68 & 64512) >> 10 | var68 << 6) << 14) << 2) << 10) & 65532) >> 2 | ((((((((var68 & 64512) >> 10 | var68 << 6) & 65532) >> 2 | ((var68 & 64512) >> 10 | var68 << 6) << 14) & 49152) >> 14 | ((((var68 & 64512) >> 10 | var68 << 6) & 65532) >> 2 | ((var68 & 64512) >> 10 | var68 << 6) << 14) << 2) & 65472) >> 6 | ((((((var68 & 64512) >> 10 | var68 << 6) & 65532) >> 2 | ((var68 & 64512) >> 10 | var68 << 6) << 14) & 49152) >> 14 | ((((var68 & 64512) >> 10 | var68 << 6) & 65532) >> 2 | ((var68 & 64512) >> 10 | var68 << 6) << 14) << 2) << 10) << 14));
        }
        var9 = var10002.toString();
        var75 = new StringBuilder("\u8700\u9e80\u9b00\u9800\u9180\u7a00\u9900\u9a80\u9180\u9880\u9180\u7a00\u9800\u9e80\u9780\u9780\u9e80\u9b00\u9780\u7a00\u9000\u9080\u9b00\u9b00\u9880\u9c00");
        for (var40 = 0; var40 < 26; ++var40) {
            var143 = var75.charAt(var40);
            var144 = (char)(((var143 & 65408) >> 7 | var143 << 9) - 190 ^ 118 ^ 169 ^ 201);
            var75.setCharAt(var40, (char)(((var143 & 65408) >> 7 | var143 << 9) - 190 ^ 118 ^ 169 ^ 201));
        }
        this.name = var9;
        this.description = var75.toString();
        var10002 = new StringBuilder("\ufbff\uf43f\ueeff\uf3bf\uef7f\uf0ff\uf07f\uff3f\uf7bf\uee3f\ueeff\uefff\uedff\uf3ff");
        for (var10001 = 0; var10001 < 14; ++var10001) {
            var78 = var10002.charAt(var10001);
            var79 = (char)(((var78 & 65472) >> 6 | var78 << 10) + 170 + 34 ^ 104 ^ 128);
            var10002.setCharAt(var10001, (char)(((var78 & 65472) >> 6 | var78 << 10) + 170 + 34 ^ 104 ^ 128));
        }
        this.squ = new BlockSetSetting(var10002.toString(), new StorageBlocks(this));
        var10002 = new StringBuilder("\u0199\u01b5\u01ba\u01b5\u01b9\u01c1\u01b9\u016c\u019f\u01c0\u01bb\u01be\u01ad\u01b3\u01b1");
        for (var10001 = 0; var10001 < 15; ++var10001) {
            var82 = var10002.charAt(var10001) + 100 - 185 - 247;
            var182 = (var82 & 64512) >> 10;
            var83 = (var82 & 64512) >> 10 | var82 << 6;
            var183 = (((var82 & 64512) >> 10 | var82 << 6) & 65472) >> 6;
            var84 = (char)(((var182 | var82 << 6) & 65472) >> 6 | ((var82 & 64512) >> 10 | var82 << 6) << 10);
            var10002.setCharAt(var10001, (char)(var183 | var83 << 10));
        }
        this.jx = new NumberSetting(var10002.toString(), 1.0, 500.0, 100.0, 1.0);
        var10002 = new StringBuilder("\ufed8\ufef5\ufee6\ufefc\ufef3\ufeea\ufef7\ufef8");
        for (var10001 = 0; var10001 < 8; ++var10001) {
            var87 = var10002.charAt(var10001) - 75;
            var88 = (char)(((var87 & 0) >> 16 | var87 << 0) + 168 + 70 + 216);
            var10002.setCharAt(var10001, (char)(((var87 & 0) >> 16 | var87 << 0) + 168 + 70 + 216));
        }
        this.fk = new BooleanSetting(var10002.toString(), true);
        var10002 = new StringBuilder("\u7202\u4602\u4502\u5c02\u1102\u6502\u5c02\u4502\u5602\u5e02\u1102\u6f02\u4602\u4a02");
        for (var10001 = 0; var10001 < 14; ++var10001) {
            var91 = var10002.charAt(var10001);
            var94 = (char)(((((((var91 & 65535) >> 0 | var91 << 16) + 254 & 63488) >> 11 | ((var91 & 65535) >> 0 | var91 << 16) + 254 << 5) & 57344) >> 13 | ((((var91 & 65535) >> 0 | var91 << 16) + 254 & 63488) >> 11 | ((var91 & 65535) >> 0 | var91 << 16) + 254 << 5) << 3) ^ 50);
            var10002.setCharAt(var10001, (char)(((((((var91 & 65535) >> 0 | var91 << 16) + 254 & 63488) >> 11 | ((var91 & 65535) >> 0 | var91 << 16) + 254 << 5) & 57344) >> 13 | ((((var91 & 65535) >> 0 | var91 << 16) + 254 & 63488) >> 11 | ((var91 & 65535) >> 0 | var91 << 16) + 254 << 5) << 3) ^ 50));
        }
        this.abf = new BooleanSetting(var10002.toString(), true);
        var10002 = new StringBuilder("\ub6a6\u16aa\ub6aa\ud6a8\ud6a9\u36a0\u96a6\ub6a9\u16aa\ub6aa");
        for (var10001 = 0; var10001 < 10; ++var10001) {
            var97 = var10002.charAt(var10001);
            var100 = (char)(((((((var97 & 63488) >> 11 | var97 << 5) & 63488) >> 11 | ((var97 & 63488) >> 11 | var97 << 5) << 5) - 90 & 65408) >> 7 | ((((var97 & 63488) >> 11 | var97 << 5) & 63488) >> 11 | ((var97 & 63488) >> 11 | var97 << 5) << 5) - 90 << 9) - 225);
            var10002.setCharAt(var10001, (char)(((((((var97 & 63488) >> 11 | var97 << 5) & 63488) >> 11 | ((var97 & 63488) >> 11 | var97 << 5) << 5) - 90 & 65408) >> 7 | ((((var97 & 63488) >> 11 | var97 << 5) & 63488) >> 11 | ((var97 & 63488) >> 11 | var97 << 5) << 5) - 90 << 9) - 225));
        }
        this.mt = new NumberSetting(var10002.toString(), 1.0, 9.0, 8.0, 1.0);
        var10000 = this;
        var10002 = new StringBuilder("\u3f21\u3f0e\uff0d\ubf0c\ufef8\u3f24\u3f0a\u7f0c\uff09");
        for (var10001 = 0; var10001 < 9; ++var10001) {
            var103 = var10002.charAt(var10001) + 215 ^ 6 ^ 22;
            var104 = (char)(((var103 & 49152) >> 14 | var103 << 2) + 161);
            var10002.setCharAt(var10001, (char)(((var103 & 49152) >> 14 | var103 << 2) + 161));
        }
        var22 = new BooleanSetting(var10002.toString(), true);
        var54 = 0;
        var75 = new StringBuilder("\u9e1f\u061c\u041c\ufa1f\uf61f\ude1f\u041c\uee1f\ue21f\ude1f\uf41f\uf41f\u0e1c\u5c1f\u001c\ue61f\ufc1f\ude1f\uee1f\u001c\u021c\u5c1f\ufc1f\uee1f\ue21f\uf21f\ude1f\u0c1c\ue61f\u781f");
        block14: while (true) {
            var1 = -179337288;
            while (true) {
                block23: {
                    switch ((var1 + 164222195 ^ 2046825023 ^ 2046137171 ^ 1809056772) - 103597857 ^ 1154544979) {
                        default: {
                            var10002 = var75;
                            if (var54 < 30) {
                                var173 = (var75.charAt(var54) ^ 86) - 72;
                                var174 = (char)(((var173 & 65024) >> 9 | var173 << 7) - 178 + 36);
                                var75.setCharAt(var54, (char)(((var173 & 65024) >> 9 | var173 << 7) - 178 + 36));
                                ++var54;
                                continue block14;
                            }
                            var1 = 1936655700;
                            break;
                        }
                        case 1015634375: {
                            var10002 = var75;
                            if (var54 >= 45) ** GOTO lbl88
                            var158 = (var75.charAt(var54) ^ 250) - 111 ^ 122;
                            var159 = (char)(((var158 & 0) >> 16 | var158 << 0) + 23);
                            var75.setCharAt(var54, (char)(((var158 & 0) >> 16 | var158 << 0) + 23));
                            ++var54;
                            break block23;
lbl88:
                            // 1 sources

                            var1 = 637740697;
                        }
                    }
                    switch (var1 - 1412644523 + 536276917 - 1729874225 - 1066706553 - 1793920147 + 1581768778) {
                        case -1948444053: {
                            var10000.ikf = var22.aud(var10002.toString());
                            var10002 = new StringBuilder("\u1651\u1451\u0851\u10d1\u1b91\u1d51\u1d51\u1b51\u1911\u0851\u1491\u1b51\u1b91\u1d51");
                            for (var10001 = 0; var10001 < 14; ++var10001) {
                                var114 = var10002.charAt(var10001) ^ 136 ^ 217;
                                var117 = (char)((((((var114 & 49152) >> 14 | var114 << 2) & 65528) >> 3 | ((var114 & 49152) >> 14 | var114 << 2) << 13) & 65504) >> 5 | ((((var114 & 49152) >> 14 | var114 << 2) & 65528) >> 3 | ((var114 & 49152) >> 14 | var114 << 2) << 13) << 11);
                                var10002.setCharAt(var10001, (char)((((((var114 & 49152) >> 14 | var114 << 2) & 65528) >> 3 | ((var114 & 49152) >> 14 | var114 << 2) << 13) & 65504) >> 5 | ((((var114 & 49152) >> 14 | var114 << 2) & 65528) >> 3 | ((var114 & 49152) >> 14 | var114 << 2) << 13) << 11));
                            }
                            this.cn = new NumberSetting(var10002.toString(), 1.0, 9.0, 9.0, 1.0);
                            var10002 = new StringBuilder("\n%\u001f/# *\uffee\u0004#\u001a%,%/-\u001a%#$");
                            for (var10001 = 0; var10001 < 20; ++var10001) {
                                var120 = (var10002.charAt(var10001) - 230 + 181 ^ 29) + 128;
                                var121 = (char)((var120 & 0) >> 16 | var120 << 0);
                                var10002.setCharAt(var10001, (char)((var120 & 0) >> 16 | var120 << 0));
                            }
                            this.eog = new BooleanSetting(var10002.toString(), false);
                            var10002 = new StringBuilder("\u0143\u0127\u0129\u013d\u0133\u0133\u013b");
                            for (var10001 = 0; var10001 < 7; ++var10001) {
                                var124 = var10002.charAt(var10001) ^ 229;
                                var127 = (char)(((((((var124 & 65534) >> 1 | var124 << 15) ^ 132) & 65532) >> 2 | (((var124 & 65534) >> 1 | var124 << 15) ^ 132) << 14) & 49152) >> 14 | (((((var124 & 65534) >> 1 | var124 << 15) ^ 132) & 65532) >> 2 | (((var124 & 65534) >> 1 | var124 << 15) ^ 132) << 14) << 2);
                                var10002.setCharAt(var10001, (char)(((((((var124 & 65534) >> 1 | var124 << 15) ^ 132) & 65532) >> 2 | (((var124 & 65534) >> 1 | var124 << 15) ^ 132) << 14) & 49152) >> 14 | (((((var124 & 65534) >> 1 | var124 << 15) ^ 132) & 65532) >> 2 | (((var124 & 65534) >> 1 | var124 << 15) ^ 132) << 14) << 2));
                            }
                            this.tq = new StringSetting(var10002.toString(), "").eu();
                            var10002 = new StringBuilder("\u7ea1\ufeaf\u7eb1\ufeaa\ufeae\u7e87\ufe99\u7eab\ufeaa\ufea9\ufead");
                            for (var10001 = 0; var10001 < 11; ++var10001) {
                                var130 = var10002.charAt(var10001) + 29 + 209 + 153;
                                var131 = (char)(((var130 & 32768) >> 15 | var130 << 1) + 3);
                                var10002.setCharAt(var10001, (char)(((var130 & 32768) >> 15 | var130 << 1) + 3));
                            }
                            this.dlx = new BooleanSetting(var10002.toString(), true);
                            var10000 = this;
                            var10002 = new StringBuilder("\ubfa4\u3fab\u1fab\u7faa\u9fa0\uffa7\u3fa9\u1faa\u1faa");
                            for (var10001 = 0; var10001 < 9; ++var10001) {
                                var134 = var10002.charAt(var10001) + 142;
                                var202 = (var134 & 49152) >> 14;
                                var135 = ((var134 & 49152) >> 14 | var134 << 2) - 179;
                                var203 = (((var134 & 49152) >> 14 | var134 << 2) - 179 & 32768) >> 15;
                                var136 = (char)((((var202 | var134 << 2) - 179 & 32768) >> 15 | ((var134 & 49152) >> 14 | var134 << 2) - 179 << 1) + 17);
                                var10002.setCharAt(var10001, (char)((var203 | var135 << 1) + 17));
                            }
                            var22 = new BooleanSetting(var10002.toString(), false);
                            var54 = 0;
                            var75 = new StringBuilder("Eilkaelm_edd}\u0018oYddo\u0018YnYj}l`mfc\u0018Yp_Yhl\u0018`klZej&");
                            break;
                        }
                        default: {
                            var10000.gvp = var22.aud(var10002.toString());
                            var10002 = new StringBuilder("\uf981\u0400\u0460\u0640\u0340\ufe01\ufba1\u07e0\u0640\u0780\u0480\ufe01\uf981\u07c0\u0340\u0640");
                            for (var10001 = 0; var10001 < 16; ++var10001) {
                                var110 = (var10002.charAt(var10001) ^ 133) + 91;
                                var111 = (char)((((var110 & 65504) >> 5 | var110 << 11) ^ 51) + 91);
                                var10002.setCharAt(var10001, (char)((((var110 & 65504) >> 5 | var110 << 11) ^ 51) + 91));
                            }
                            this.hp = new NumberSetting(var10002.toString(), 1.0, 120.0, 20.0, 1.0);
                            this.pa = 60;
                            this.upyt = 3;
                            this.ooo = new GridLruCache(this, 16, 0.75f, true);
                            this.pze = new Random();
                            this.sf = WalkMode.js;
                            this.ofe = 0;
                            this.zz = false;
                            this.sh = false;
                            this.ipl = false;
                            this.cpr = 0;
                            this.hl = 0;
                            this.edk = 0;
                            this.idqx = 0;
                            this.ojm = 0.0f;
                            this.nnu = 0.0f;
                            this.pjo = 0;
                            this.uuo = 0;
                            this.csc = true;
                            this.ace = 0;
                            this.jtr = 0;
                            this.arv = 0.0f;
                            this.ux = 0.0f;
                            var4 = this.mt;
                            var25 = this.abf;
                            Objects.requireNonNull(var25);
                            var4.visible((Supplier<Object>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, ax(), ()Ljava/lang/Object;)((BooleanSetting)var25));
                            var5 = this.cn;
                            var26 = this.ikf;
                            Objects.requireNonNull(var26);
                            var5.visible((Supplier<Object>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, ax(), ()Ljava/lang/Object;)((BooleanSetting)var26));
                            var6 = this.tq;
                            var27 = this.eog;
                            Objects.requireNonNull(var27);
                            var6.visible((Supplier<Object>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, ax(), ()Ljava/lang/Object;)((BooleanSetting)var27));
                            var7 = this.hp;
                            var28 = this.dlx;
                            Objects.requireNonNull(var28);
                            var7.visible((Supplier<Object>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, ax(), ()Ljava/lang/Object;)((BooleanSetting)var28));
                            this.addSettings(new Setting[]{this.squ, this.jx, this.fk, this.abf, this.mt, this.ikf, this.cn, this.eog, this.tq, this.dlx, this.gvp, this.hp});
                            return;
                        }
                    }
                }
                var1 = 215884266;
            }
            break;
        }
    }

    @Override
    public native void onEnable();

    @Override
    public void onDisable() {
        if (this.mc.field_1724 != null) {
            super.onDisable();
            this.mc.field_1690.field_1894.method_23481(false);
            AttackKeyHandler.hzy.qdx();
        }
    }

    @EventHandler
    public void gd(WorldTickEvent var1) {
        int var12 = 1220454578;
        var12 = this.mc.field_1724 != null && this.mc.field_1687 != null ? -1506774604 : -1210038963;
        block50: while (true) {
            switch (((var12 ^ 0x7560298F) + 1708452224 ^ 0x519E1E21 ^ 0x6C9DFC86) - 1496048816 + 500065740) {
                case -926342088: {
                    if (this.idqx <= 0) {
                        this.yqt();
                        this.eey(this.dfg);
                        this.idqx = 50;
                    }
                    var12 = 568930836;
                    continue block50;
                }
                case -637979135: {
                    return;
                }
            }
            break;
        }
        --this.idqx;
        int var2 = this.tth.la * 3 + 1;
        int var3 = this.tth.ioi * 3 + 1;
        this.wmc = new class_2338(var2, (int)this.mc.field_1724.method_23318(), var3);
        if (this.dfg == null) {
            return;
        }
        AutoEat var4 = (AutoEat)KryptonClient.euq.bs.is(AutoEat.class);
        if (var4.isEnabled() && var4.kzi()) {
            this.sbo(true);
            return;
        }
        var12 = -126312912;
        block51: while (true) {
            switch ((var12 + 34038625 - 339880914 + 1140809986 ^ 0x63AFAB73) + 1275331412 + 541608666) {
                case -1243681824: {
                    if (this.hb > 0) {
                        this.sbo(true);
                        --this.hb;
                        return;
                    }
                    var12 = 220574994;
                    continue block51;
                }
                case -913165058: {
                    this.hnq();
                    if (this.abf.ax()) {
                        int var18 = this.mt.fzg() - 1;
                        if (!this.mc.field_1724.method_31548().method_5438(var18).method_31574(class_1802.field_8288)) {
                            if (this.hl < 30 && !this.sh) {
                                ++this.hl;
                                return;
                            }
                            var12 = -858546986;
                        } else {
                            var12 = 1790701150;
                        }
                        block52: while (true) {
                            switch ((var12 ^ 0x61BAA9A5) + 364719934 - 111274830 + 1313623157 - 1367176843 + 277484443) {
                                default: {
                                    class_1707 var24;
                                    class_1703 class_17032 = this.mc.field_1724.field_7512;
                                    if (class_17032 instanceof class_1707 && (var24 = (class_1707)class_17032).method_17388() == 3) {
                                        var12 = -1702911034;
                                        block53: while (true) {
                                            switch ((var12 - 174641907 - 1427248309 ^ 0x516F1A2B ^ 0x202FF86C) + 728077148 - 1523832684) {
                                                case -2002456848: {
                                                    if (var24.method_7611(16).method_7677().method_31574(class_1802.field_8287)) {
                                                        this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, 13, 0, class_1713.field_7790, (class_1657)this.mc.field_1724);
                                                        this.hb = 10;
                                                        return;
                                                    }
                                                    var12 = 725953203;
                                                    continue block53;
                                                }
                                                default: {
                                                    this.mc.field_1724.field_3944.method_52787((class_2596)new class_2846(class_2846.class_2847.field_12970, class_2338.field_10980, class_2350.field_11033));
                                                    if (var24.method_7611(23).method_7677().method_31574(class_1802.field_8581)) {
                                                        this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, 23, 0, class_1713.field_7790, (class_1657)this.mc.field_1724);
                                                        this.hb = 10;
                                                        return;
                                                    }
                                                    var12 = 1924749317;
                                                    continue block53;
                                                }
                                                case 450239049: {
                                                    if (var24.method_7611(11).method_7677().method_31574(class_1802.field_20399)) {
                                                        this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, 13, 0, class_1713.field_7790, (class_1657)this.mc.field_1724);
                                                        this.hb = 10;
                                                        return;
                                                    }
                                                    var12 = 684636399;
                                                    continue block53;
                                                }
                                                case 856706570: 
                                            }
                                            break;
                                        }
                                        class_634 var44 = this.mc.method_1562();
                                        boolean var54 = false;
                                        StringBuilder var65 = new StringBuilder("shop");
                                        var44.method_45730("shop");
                                        this.hb = 10;
                                        return;
                                    }
                                    class_634 var43 = this.mc.method_1562();
                                    boolean var52 = false;
                                    StringBuilder var63 = new StringBuilder("shop");
                                    var43.method_45730("shop");
                                    this.hb = 10;
                                    return;
                                }
                                case -908238104: {
                                    this.hl = 0;
                                    this.sh = true;
                                    if (this.mc.field_1724.method_31548().method_67532() != var18) {
                                        InventoryUtil.vtj(var18);
                                    }
                                    var12 = -494339247;
                                    continue block52;
                                }
                                case 662009200: {
                                    if (!this.sh) break block52;
                                    if (this.mc.field_1755 != null) {
                                        this.mc.field_1724.method_7346();
                                        this.hb = 20;
                                    }
                                    var12 = 1784655165;
                                    continue block52;
                                }
                                case 676934157: {
                                    this.sh = false;
                                    this.hl = 0;
                                    break block52;
                                }
                            }
                            break;
                        }
                    }
                    var12 = 1481960732;
                    continue block51;
                }
                case -401236045: {
                    if (this.dlx.ax()) {
                        boolean var17 = this.mc.field_1724.method_6079().method_7909().equals(class_1802.field_8288);
                        AutoTotem var23 = (AutoTotem)KryptonClient.euq.bs.is(AutoTotem.class);
                        if (var17) {
                            this.edk = 0;
                            var12 = 1604606038;
                        } else {
                            var12 = -1850172971;
                        }
                        block54: while (true) {
                            switch (((var12 ^ 0xF3D39EC) + 1295385504 - 771842384 ^ 0x2D73DD6C ^ 0x39A9921) + 1057251237) {
                                default: {
                                    if (!((double)this.edk > this.hp.apn())) break block54;
                                    boolean var50 = false;
                                    StringBuilder var61 = new StringBuilder("Your totem exploded");
                                    this.wn("Your totem exploded", (int)this.mc.field_1724.method_23317(), (int)this.mc.field_1724.method_23318(), (int)this.mc.field_1724.method_23321());
                                    return;
                                }
                                case -766024087: {
                                    if (var23.isEnabled()) {
                                        if (var23.pds(class_1802.field_8288) != -1) {
                                            this.edk = 0;
                                            var12 = 1604606038;
                                            continue block54;
                                        }
                                        var12 = 489704206;
                                        continue block54;
                                    }
                                    var12 = 489704206;
                                    continue block54;
                                }
                                case 1588572452: {
                                    ++this.edk;
                                    var12 = 1604606038;
                                    continue block54;
                                }
                            }
                            break;
                        }
                    }
                    var12 = 1641417021;
                    continue block51;
                }
                case -352698488: {
                    class_1799 var16;
                    if (this.ikf.ax() && EnchantmentUtil.cb(var16 = this.mc.field_1724.method_6047(), class_1893.field_9101) && var16.method_7936() - var16.method_7919() < 100) {
                        this.zz = true;
                        this.cpr = this.mc.field_1724.method_31548().method_67532();
                    }
                    var12 = -425565595;
                    continue block51;
                }
                case 1443003660: {
                    if (this.zz) {
                        int var15 = this.cn.fzg() - 1;
                        class_1799 var22 = this.mc.field_1724.method_31548().method_5438(var15);
                        if (this.mc.field_1724.method_31548().method_67532() != var15) {
                            InventoryUtil.vtj(var15);
                        }
                        var12 = -436784182;
                        block55: while (true) {
                            switch ((var12 ^ 0x6625B34D) - 1132885120 - 194845531 + 336588411 - 948092363 ^ 0x48C23DCE) {
                                case -1493010363: {
                                    if (this.mc.field_1755 != null) {
                                        this.mc.field_1724.method_7346();
                                        this.hb = 20;
                                        return;
                                    }
                                    var12 = 1125449616;
                                    continue block55;
                                }
                                default: {
                                    if (this.mc.field_1724.method_6079().method_7919() > 0) {
                                        class_1269 var28 = this.mc.field_1761.method_2919((class_1657)this.mc.field_1724, class_1268.field_5808);
                                        if (var28.method_23665() && var28.method_23665()) {
                                            this.mc.field_1724.method_6104(class_1268.field_5808);
                                        }
                                        this.hb = 1;
                                        return;
                                    }
                                    var12 = -119502334;
                                    continue block55;
                                }
                                case -111619972: {
                                    if (!EnchantmentUtil.cb(this.mc.field_1724.method_6079(), class_1893.field_9101)) {
                                        this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, 36 + this.cpr, 40, class_1713.field_7791, (class_1657)this.mc.field_1724);
                                        this.hb = 20;
                                        return;
                                    }
                                    var12 = 1905951615;
                                    continue block55;
                                }
                                case 1493048466: {
                                    if (!var22.method_31574(class_1802.field_8287)) {
                                        class_1707 var27;
                                        class_1703 var61 = this.mc.field_1724.field_7512;
                                        if (var61 instanceof class_1707 && (var27 = (class_1707)var61).method_17388() == 3) {
                                            var12 = -242822680;
                                            block56: while (true) {
                                                switch ((var12 ^ 0x3119CBA) + 1253779326 - 457388675 - 962598604 - 793985667 + 1403065769) {
                                                    case -2019994523: {
                                                        this.mc.field_1724.field_3944.method_52787((class_2596)new class_2846(class_2846.class_2847.field_12970, class_2338.field_10980, class_2350.field_11033));
                                                        if (var27.method_7611(23).method_7677().method_31574(class_1802.field_8581)) {
                                                            this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, 23, 0, class_1713.field_7790, (class_1657)this.mc.field_1724);
                                                            this.hb = 10;
                                                            return;
                                                        }
                                                        var12 = 1023199226;
                                                        continue block56;
                                                    }
                                                    case 114700785: {
                                                        if (var27.method_7611(17).method_7677().method_31574(class_1802.field_8581)) {
                                                            this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, 17, 0, class_1713.field_7790, (class_1657)this.mc.field_1724);
                                                            this.hb = 10;
                                                            return;
                                                        }
                                                        var12 = 1847738282;
                                                        continue block56;
                                                    }
                                                    case 217906855: {
                                                        if (var27.method_7611(11).method_7677().method_31574(class_1802.field_20399)) {
                                                            this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, 13, 0, class_1713.field_7790, (class_1657)this.mc.field_1724);
                                                            this.hb = 10;
                                                            return;
                                                        }
                                                        var12 = -113321976;
                                                        continue block56;
                                                    }
                                                    default: {
                                                        if (var27.method_7611(16).method_7677().method_31574(class_1802.field_8287)) {
                                                            this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, 16, 0, class_1713.field_7790, (class_1657)this.mc.field_1724);
                                                            this.hb = 10;
                                                            return;
                                                        }
                                                        var12 = -278848474;
                                                        continue block56;
                                                    }
                                                    case 1515392149: 
                                                }
                                                break;
                                            }
                                            class_634 var42 = this.mc.method_1562();
                                            boolean var48 = false;
                                            StringBuilder var59 = new StringBuilder("shop");
                                            var42.method_45730("shop");
                                            this.hb = 10;
                                            return;
                                        }
                                        class_634 var41 = this.mc.method_1562();
                                        boolean var46 = false;
                                        StringBuilder var57 = new StringBuilder("shop");
                                        var41.method_45730("shop");
                                        this.hb = 10;
                                        return;
                                    }
                                    var12 = 91428859;
                                    continue block55;
                                }
                                case 1676470250: 
                            }
                            break;
                        }
                        this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, 36 + this.cpr, 40, class_1713.field_7791, (class_1657)this.mc.field_1724);
                        this.zz = false;
                        return;
                    }
                    var12 = -348274280;
                    continue block51;
                }
                default: {
                    CompassDirection var14 = this.vjw();
                    if (var14 == null) {
                        this.sbo(true);
                        return;
                    }
                    this.pzb();
                    float var21 = this.npz(var14);
                    float var26 = var21 + this.ojm;
                    float var8 = this.qup(this.mc.field_1724.method_36454(), var26, 12.0f);
                    float var9 = 2.0f;
                    float var10 = var9 + this.nnu;
                    float var11 = class_3532.method_16439((float)0.25f, (float)this.mc.field_1724.method_36455(), (float)var10);
                    this.mc.field_1724.method_36456(var8);
                    this.mc.field_1724.method_36457(var11);
                    this.sbo(false);
                    return;
                }
                case 1551980779: {
                    if (this.ipl) {
                        class_1707 var13;
                        class_1703 class_17033 = this.mc.field_1724.field_7512;
                        if (class_17033 instanceof class_1707 && (var13 = (class_1707)class_17033).method_17388() == 4) {
                            var12 = -1203428890;
                            block57: while (true) {
                                switch ((var12 - 1817482262 ^ 0x7B8B75F1 ^ 0x5F4FB14E ^ 0x26C5E5F2 ^ 0x216F8BE6) + 1508594206) {
                                    case -1031177831: {
                                        if (!this.mc.field_1724.method_31548().method_5438(34).method_31574(class_1802.field_8162)) {
                                            int var20 = 36;
                                            block58: while (true) {
                                                var12 = 1162170569;
                                                block59: while (true) {
                                                    switch (var12 + 1021320218 - 782261848 - 709315288 ^ 0x23A8284 ^ 0x76477434 ^ 0x4962D172) {
                                                        case 337831025: {
                                                            if (var20 <= 62) {
                                                                class_1792 var25 = var13.method_7611(var20).method_7677().method_7909();
                                                                if (var25 != class_1802.field_8162) {
                                                                    this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, var20, 1, class_1713.field_7794, (class_1657)this.mc.field_1724);
                                                                    this.hb = 1;
                                                                    return;
                                                                }
                                                                ++var20;
                                                                continue block58;
                                                            }
                                                            var12 = 1628576783;
                                                            continue block59;
                                                        }
                                                    }
                                                    break;
                                                }
                                                break;
                                            }
                                            this.hb = 10;
                                            return;
                                        }
                                        var12 = 134717383;
                                        continue block57;
                                    }
                                }
                                break;
                            }
                            this.mc.field_1724.method_7346();
                            this.ipl = false;
                            return;
                        }
                        class_634 var10000 = this.mc.method_1562();
                        boolean var10001 = false;
                        StringBuilder var10002 = new StringBuilder("sell");
                        var10000.method_45730("sell");
                        this.hb = 20;
                        return;
                    }
                    var12 = 792363192;
                    continue block51;
                }
                case 1872560232: 
            }
            if (this.gvp.ax()) {
                class_1661 var5 = this.mc.field_1724.method_31548();
                boolean var6 = false;
                int var7 = 9;
                block60: while (true) {
                    var12 = -644360949;
                    block61: while (true) {
                        switch (var12 - 1999647448 + 1567081009 - 493440920 - 83811699 - 1754188629 + 346859612) {
                            default: {
                                ++var7;
                                continue block60;
                            }
                            case 90088109: {
                                if (var6) break block60;
                                this.ipl = true;
                                return;
                            }
                            case 721106318: {
                                var6 = true;
                                break;
                            }
                            case 1233458272: {
                                if (var7 >= 35) break;
                                if (!var5.method_5438(var7).method_31574(class_1802.field_8162)) {
                                    var12 = 1171044027;
                                    continue block61;
                                }
                                var12 = -1156712903;
                                continue block61;
                            }
                        }
                        var12 = -1787731112;
                    }
                    break;
                }
            }
            var12 = 1576267939;
        }
    }

    @EventHandler
    public void jw(WorldRenderEvent var1) {
        this.sti(this.sjr, var1);
        this.wqf(var1);
    }

    /*
     * Unable to fully structure code
     */
    public void yqt() {
        var32 = -321645393;
        var32 = this.mc.field_1724 != null && this.mc.field_1687 != null ? 905493266 : -623032598;
        switch ((var32 + 850151775 + 236953692 ^ 551051128 ^ 889753471 ^ 1714083181) - 216224369) {
            default: {
                var1 = this.mc.field_1687;
                var2 = this.mc.field_1724.method_24515();
                var3 = Math.floorDiv(var2.method_10263(), 3);
                var4 = Math.floorDiv(var2.method_10260(), 3);
                this.tth = new GridPos(var3, var4);
                var5 = var3 * 3 + 1;
                var6 = var4 * 3 + 1;
                var7 = var2.method_10264();
                this.wmc = new class_2338(var5, var7, var6);
                var8 = 90;
                var9 = var5 - var8 - 1;
                var10 = var6 - var8 - 1;
                var11 = var7;
                var12 = new byte[60][60];
                var13 = 0;
                block44: while (true) {
                    var32 = 1431338596;
                    block45: while (true) {
                        switch ((var32 ^ 1248431619) + 380433595 - 1308326878 + 415248455 - 1712556067 - 374400532) {
                            case -2081583297: {
                                var13 = 0;
                                ** GOTO lbl222
                            }
                            case -2075710636: {
                                if (var13 >= 60) {
                                    var32 = -752274395;
                                    continue block45;
                                }
                                var14 = 0;
                                var32 = 1685802173;
                                break;
                            }
                            case -1301077894: {
                                if (var13 >= 60) {
                                    var32 = -1443751313;
                                    continue block45;
                                }
                                var14 = 0;
                                var32 = 381110153;
                                break;
                            }
                            default: {
                                var13 = 0;
                                ** GOTO lbl224
                            }
                            case 167828956: {
                                if (var13 >= 60) {
                                    var32 = 1418320465;
                                    continue block45;
                                }
                                var14 = 0;
                                var32 = -456338923;
                                break;
                            }
                            case 1219022681: {
                                return;
                            }
                        }
                        block46: while (true) {
                            switch (var32 - 1685722123 - 1585461130 - 244512349 - 1989459129 - 1605700803 - 531101090) {
                                case -2131505869: {
                                    ++var14;
                                    var32 = 381110153;
                                    continue block46;
                                }
                                case -1661187155: {
                                    if (var14 >= 60) {
                                        var32 = 1688252329;
                                        continue block46;
                                    }
                                    var34 = 0;
                                    var36 = var9 + var13 * 3;
                                    var37 = var10 + var14 * 3;
                                    var38 = var1.method_8320(new class_2338(var36, -64, var37));
                                    if (var38.method_26204() != class_2246.field_9987) {
                                        ++var14;
                                    } else {
                                        var39 = 0;
                                        var32 = 671026421;
                                        block47: while (true) {
                                            switch ((var32 + 1067514470 ^ 1010212661) + 1153895717 - 286411454 ^ 1690652946 ^ 201595076) {
                                                case -410381565: {
                                                    if (var39 < 3) {
                                                        var40 = var9 + var13 * 3 + var39;
                                                        var21 = 0;
                                                        var32 = -1543400686;
                                                        block48: while (true) {
                                                            switch ((var32 - 1720845330 - 485235850 + 1745609562 - 834091808 ^ 1322702787) + 1755989865) {
                                                                default: {
                                                                    if (var21 < 3) {
                                                                        var22 = var10 + var14 * 3 + var21;
                                                                        var23 = var1.method_8320(new class_2338(var40, var11 - 1, var22));
                                                                        if (var23.method_26204() instanceof class_2189) {
                                                                            var34 = 1;
                                                                            break block48;
                                                                        }
                                                                        var32 = -386754535;
                                                                        while (true) {
                                                                            switch ((var32 ^ 1622382458 ^ 1088300867) + 657872571 + 1931643161 ^ 1724184685 ^ 294015189) {
                                                                                default: {
                                                                                    var24 = var1.method_8320(new class_2338(var40, var11 + 3, var22));
                                                                                    if (this.fx(var24.method_26204())) {
                                                                                        var34 = 2;
                                                                                        break block48;
                                                                                    }
                                                                                    var32 = 275996383;
                                                                                    while (true) {
                                                                                        switch ((var32 + 1975650503 - 1281980028 - 299775112 + 803035679 ^ 998862178) + 1081302017) {
                                                                                            case -1700159049: {
                                                                                                var25 = var1.method_8320(new class_2338(var40, var11 + 1, var22));
                                                                                                var26 = var1.method_8320(new class_2338(var40, var11, var22));
                                                                                                var32 = var25.method_26204() instanceof class_2189 ? (!this.mc.field_1724.method_41328(class_4050.field_18079) ? (!(var26.method_26204() instanceof class_2189) ? -1810912643 : -1460792655) : -1810912643) : -1460792655;
                                                                                                switch (((var32 ^ 1080162635) + 718486758 - 1596232208 + 861832033 ^ 1340768274) + 356890890) {
                                                                                                    default: {
                                                                                                        var34 = 1;
                                                                                                        break block48;
                                                                                                    }
                                                                                                    case -1111665875: 
                                                                                                }
                                                                                                var27 = 0;
                                                                                                var32 = 750852492;
                                                                                                block51: while (true) {
                                                                                                    switch ((((var32 ^ 738559212) + 1471939038 ^ 1651280976) - 916796321 ^ 168046491) - 1577457037) {
                                                                                                        default: {
                                                                                                            if (var27 < 3) {
                                                                                                                var28 = var11 + var27;
                                                                                                                var29 = new class_2338(var40, var28, var22);
                                                                                                                var30 = var1.method_8320(var29);
                                                                                                                var31 = var30.method_26204();
                                                                                                                var32 = !this.fx(var31) ? (var31 instanceof class_2384 ? 244398286 : -838051174) : 244398286;
                                                                                                                while (true) {
                                                                                                                    switch ((var32 ^ 2045225943 ^ 976451067) - 328517074 - 785222795 + 1436559991 - 865323543) {
                                                                                                                        case -480252656: {
                                                                                                                            ++var27;
                                                                                                                            var32 = 750852492;
                                                                                                                            continue block51;
                                                                                                                        }
                                                                                                                        default: {
                                                                                                                            var34 = 2;
                                                                                                                            break block48;
                                                                                                                        }
                                                                                                                        case 1837273785: 
                                                                                                                    }
                                                                                                                    if (this.mc.field_1724.method_41328(class_4050.field_18079)) {
                                                                                                                        if (var31 == class_2246.field_10255) {
                                                                                                                            var34 = 1;
                                                                                                                            break block48;
                                                                                                                        }
                                                                                                                        var32 = 1080099105;
                                                                                                                        continue;
                                                                                                                    }
                                                                                                                    var32 = 1080099105;
                                                                                                                }
                                                                                                            }
                                                                                                            var32 = -1188028215;
                                                                                                            continue block51;
                                                                                                        }
                                                                                                        case -1195108: 
                                                                                                    }
                                                                                                    break;
                                                                                                }
                                                                                                ++var21;
                                                                                                var32 = -1543400686;
                                                                                                continue block48;
                                                                                            }
                                                                                        }
                                                                                        if (var24.method_26204() == class_2246.field_10255) {
                                                                                            var34 = 1;
                                                                                            break block48;
                                                                                        }
                                                                                        var32 = 442986738;
                                                                                    }
                                                                                }
                                                                                case 364556108: 
                                                                            }
                                                                            if (this.fx(var23.method_26204())) {
                                                                                var34 = 2;
                                                                                break block48;
                                                                            }
                                                                            var32 = 54460481;
                                                                        }
                                                                    }
                                                                    var32 = 628456859;
                                                                    continue block48;
                                                                }
                                                                case -12248477: {
                                                                    ++var39;
                                                                    var32 = 671026421;
                                                                    continue block47;
                                                                }
                                                            }
                                                            break;
                                                        }
                                                    }
                                                    var32 = -475002519;
                                                    continue block47;
                                                }
                                            }
                                            break;
                                        }
                                        var12[var13][var14] = var34;
                                        ++var14;
                                    }
                                    var32 = 1685802173;
                                    continue block46;
                                }
                                default: {
                                    ++var13;
                                    continue block44;
                                }
                                case -613786011: {
                                    ++var13;
                                    break block46;
                                }
                                case 491639045: {
                                    if (var14 < 60) {
                                        var33 = this.tth.la + (var13 - 30);
                                        var35 = this.tth.ioi + (var14 - 30);
                                        this.ooo.put(new GridPos(var33, var35), var12[var13][var14] == 0);
                                        ++var14;
                                        var32 = -456338923;
                                        continue block46;
                                    }
                                    var32 = 799723417;
                                    continue block46;
                                }
                                case 1329088121: {
                                    if (var14 < 60) {
                                        if (var12[var13][var14] == 2) {
                                            block53: for (var15 = -1; var15 <= 1; ++var15) {
                                                var16 = -1;
                                                block54: while (true) {
                                                    var32 = 2108901259;
                                                    block55: while (true) {
                                                        switch (((var32 ^ 1414304432) + 1634386733 + 2064834424 ^ 1564342784) + 1328627397 - 857080558) {
                                                            case -2001588795: {
                                                                var17 = var13 + var15;
                                                                var18 = var14 + var16;
                                                                if (var17 >= 0 && var17 < 60 && var18 >= 0 && var18 < 60) {
                                                                    var19 = this.tth.la + (var17 - 30);
                                                                    var20 = this.tth.ioi + (var18 - 30);
                                                                    this.ooo.put(new GridPos(var19, var20), false);
                                                                }
                                                                ++var16;
                                                                continue block54;
                                                            }
                                                            default: {
                                                                continue block53;
                                                            }
                                                            case 2002504119: {
                                                                if (var16 <= 1) {
                                                                    if (Math.abs(var15) + Math.abs(var16) > 1) {
                                                                        ++var16;
                                                                        continue block54;
                                                                    }
                                                                    var32 = 23198713;
                                                                    continue block55;
                                                                }
                                                                var32 = -15683248;
                                                                continue block55;
                                                            }
                                                        }
                                                        break;
                                                    }
                                                    break;
                                                }
                                            }
                                            var32 = 1215483459;
                                            continue block46;
                                        }
                                        var32 = 1215483459;
                                        continue block46;
                                    }
                                    var32 = -1561763979;
                                    continue block46;
                                }
                                case 1747701385: {
                                    ++var13;
                                    ** GOTO lbl224
                                }
                            }
                            break;
                        }
lbl222:
                        // 2 sources

                        var32 = 118254478;
                        continue;
lbl224:
                        // 2 sources

                        var32 = -291885844;
                    }
                    break;
                }
            }
            case 1534059358: 
        }
    }

    public void eey(CompassDirection var1) {
        GridPos var2 = this.tth;
        ArrayList var3 = this.njs(var2, var1);
        if (var3 != null) {
            this.sjr = var3;
            this.ofe = 0;
        }
    }

    public ArrayList njs(GridPos var1, CompassDirection var2) {
        int var8 = -1521429366;
        ArrayList<CompassDirection> var3 = new ArrayList<CompassDirection>();
        var3.add(var2);
        var3.add(var2.ngq());
        var3.add(var2.ef());
        this.cv(var1);
        Iterator var4 = var3.iterator();
        block6: while (true) {
            var8 = 917643072;
            while (true) {
                switch ((var8 - 1589947210 ^ 0x21AF148A ^ 0x4B73CD74) - 1545928918 - 495537578 + 390637572) {
                    case -1220546733: {
                        return null;
                    }
                }
                if (var4.hasNext()) {
                    GridPos var10000;
                    CompassDirection var5 = (CompassDirection)var4.next();
                    ArrayList var6 = this.ks(var1, var5);
                    if (var6.size() > 5) {
                        return var6;
                    }
                    var8 = 2041475772;
                    block8: while (true) {
                        switch ((var8 + 540027050 ^ 0x1095C24F) - 373887407 + 1240564573 - 159240901 - 1544460035) {
                            case 1466392847: {
                                if (!var6.isEmpty()) {
                                    var10000 = (GridPos)var6.getLast();
                                    break block8;
                                }
                                var8 = 1786723565;
                                continue block8;
                            }
                            default: {
                                var10000 = var1;
                                break block8;
                            }
                        }
                        break;
                    }
                    GridPos var7 = var10000;
                    this.cdp(var7);
                    continue block6;
                }
                var8 = -767690885;
            }
            break;
        }
    }

    public void cdp(GridPos var1) {
        int var4 = 1539239997;
        int var2 = -3;
        block6: while (true) {
            var4 = 1771786344;
            block7: while (true) {
                switch (((var4 - 406744311 ^ 0x5569056E) - 1298732708 ^ 0x76AFED70) - 897648546 + 260099679) {
                    default: {
                        if (var2 <= 3) {
                            int var3 = -3;
                            block8: while (true) {
                                var4 = -530775403;
                                block9: while (true) {
                                    switch ((var4 + 560037534 + 1498923508 + 2130671365 ^ 0x7B89B81D) - 952388827 + 854559898) {
                                        case -1681440272: {
                                            if (var3 <= 3) {
                                                this.kqx.add(new GridPos(var1.la + var2, var1.ioi + var3));
                                                ++var3;
                                                continue block8;
                                            }
                                            var4 = -782556815;
                                            continue block9;
                                        }
                                    }
                                    break;
                                }
                                break;
                            }
                            ++var2;
                            continue block6;
                        }
                        var4 = -705495642;
                        continue block7;
                    }
                    case -941926102: 
                }
                break;
            }
            break;
        }
    }

    public void cv(GridPos var1) {
        this.kqx.removeIf(var2 -> this.ktdl(var1, (GridPos)var2));
    }

    public boolean ktdl(GridPos var1, GridPos var2) {
        boolean var10000;
        int var4 = -1394543745;
        int var3 = 10;
        var4 = switch ((this.dfg.ordinal() - 2011819428 ^ 0xD81461E ^ 0x6F9768A9 ^ 0x11AB1C2A) - 634226131 ^ 0x1D89AEAD) {
            case -934005696, -934005375, -934005370 -> -452634833;
            case -934005694 -> -1704768152;
            case -934005693, -934005372, -934005369 -> 1277498888;
            case -934005667 -> 293030147;
            default -> 95667585;
        };
        block16: while (true) {
            switch ((var4 ^ 0x17D985B7) + 310864016 - 777520962 + 1936936542 + 1268790392 ^ 0x63139FFE) {
                case -2050894026: {
                    var10000 = false;
                    break block16;
                }
                case -1674778595: {
                    if (var1.ioi >= var2.ioi - var3) {
                        var4 = 1414979859;
                        continue block16;
                    }
                    var10000 = true;
                    break block16;
                }
                case -1223655012: {
                    var10000 = false;
                    break block16;
                }
                default: {
                    if (var1.la <= var2.la + var3) {
                        var4 = 655998857;
                        continue block16;
                    }
                    var10000 = true;
                    break block16;
                }
                case -875212688: {
                    var10000 = false;
                    break block16;
                }
                case -692143196: {
                    throw new MatchException(null, null);
                }
                case -183752382: {
                    if (var1.ioi <= var2.ioi + var3) {
                        var4 = -485032503;
                        continue block16;
                    }
                    var10000 = true;
                    break block16;
                }
                case -83770532: {
                    var10000 = false;
                    break block16;
                }
                case 1408119549: {
                    if (var1.la >= var2.la - var3) {
                        var4 = 307916509;
                        continue block16;
                    }
                    var10000 = true;
                }
            }
            break;
        }
        return var10000;
    }

    public boolean nir(GridPos var1) {
        return this.kqx.contains(var1);
    }

    public ArrayList ks(GridPos var1, CompassDirection var2) {
        int var19 = -2106411205;
        PriorityQueue<PathNode> var3 = new PriorityQueue<PathNode>(Comparator.comparingInt(var0 -> var0.xbx));
        HashSet<GridPos> var4 = new HashSet<GridPos>();
        PathNode var5 = new PathNode(var1, null, 0, 0);
        var3.offer(var5);
        PathNode var6 = var5;
        int var7 = 0;
        int[] var8 = new int[]{0, -1, 1, 0, -1, 1, -1, 1};
        int[] var9 = new int[]{-1, 0, 0, 1, -1, -1, 1, 1};
        block10: while (true) {
            var19 = 11079259;
            while (true) {
                switch (((var19 - 164332718 ^ 0xC7627F6) - 820650528 + 1310611462 ^ 0x1A97F399) + 122160195) {
                    case -1027388179: {
                        return this.qdu(var6);
                    }
                }
                if (!var3.isEmpty()) {
                    PathNode var10 = var3.poll();
                    if (var4.contains(var10.bbk)) continue block10;
                    var4.add(var10.bbk);
                    int var11 = this.on(var1, var10.bbk, var2);
                    if (var11 > var7) {
                        var7 = var11;
                        var6 = var10;
                    }
                    int var12 = 0;
                    block12: while (true) {
                        var19 = -1915198294;
                        while (true) {
                            switch ((var19 ^ 0x3FAC4A74 ^ 0x3D6853F8) - 1206979809 + 538799016 - 1945986600 ^ 0x1101F82) {
                                default: {
                                    continue block10;
                                }
                                case -228890041: 
                            }
                            if (var12 < var8.length) {
                                int var13 = var10.bbk.la + var8[var12];
                                int var14 = var10.bbk.ioi + var9[var12];
                                GridPos var15 = new GridPos(var13, var14);
                                if (this.ooo.getOrDefault(var15, false).booleanValue()) {
                                    var19 = 403594295;
                                    block14: while (true) {
                                        switch (((var19 + 1148822050 ^ 0x35AA5F96) - 367078276 + 1762859655 ^ 0x42B9AEB4) - 1189603453) {
                                            case -1675049881: {
                                                if (this.nir(var15)) break block14;
                                                var19 = -1293312172;
                                                continue block14;
                                            }
                                            case -1208068631: {
                                                if (var4.contains(var15)) break block14;
                                                var19 = 929278649;
                                                continue block14;
                                            }
                                            default: {
                                                int var16 = var10.auu + 1;
                                                int var17 = this.rtz(var15, var1, var2);
                                                PathNode var18 = new PathNode(var15, var10, var16, var17);
                                                var3.offer(var18);
                                                break block14;
                                            }
                                        }
                                        break;
                                    }
                                }
                                ++var12;
                                continue block12;
                            }
                            var19 = 826527091;
                        }
                        break;
                    }
                }
                var19 = -1835391127;
            }
            break;
        }
    }

    public int on(GridPos var1, GridPos var2, CompassDirection var3) {
        int var4 = -2002551813;
        return switch ((switch (var3.ordinal() + 666135994 + 785066244 - 104815237 + 134543632 + 791737710 ^ 0x4E739C12) {
            case -922372443 -> -2124925606;
            case -922372440 -> -682858195;
            case -922372439 -> -971461693;
            case -922372438 -> -851767641;
            case -922372437 -> 1836624464;
            case -922372436 -> -530264284;
            case -922372434 -> -476013301;
            case -922372433 -> 1314796621;
            default -> 1933358891;
        }) - 65815455 + 280491412 - 115774941 - 1537670193 ^ 0x54041A3F ^ 0x42AA7C4) {
            case -1464669745 -> var2.ioi - var1.ioi + (var2.la - var1.la);
            case -777767697 -> var1.la - var2.la;
            case -628337936 -> var2.ioi - var1.ioi + (var1.la - var2.la);
            default -> var1.ioi - var2.ioi + (var1.la - var2.la);
            case 544765521 -> var1.ioi - var2.ioi + (var2.la - var1.la);
            case 660050805 -> var2.ioi - var1.ioi;
            case 1201174476 -> var2.la - var1.la;
            case 1297378025 -> throw new MatchException(null, null);
            case 2075715770 -> var1.ioi - var2.ioi;
        };
    }

    public CompassDirection pkp(GridPos var1, GridPos var2) {
        int var5 = -799809625;
        int var3 = var2.la - var1.la;
        int var4 = var2.ioi - var1.ioi;
        if (var3 == 0 && var4 < 0) {
            return CompassDirection.wkt;
        }
        var5 = 264793248;
        block9: while (true) {
            switch (var5 - 411254101 - 706738467 - 807593513 - 1628387400 + 407964092 ^ 0x66CD7ABF) {
                case -1343184494: {
                    if (var3 < 0 && var4 < 0) {
                        return CompassDirection.gra;
                    }
                    var5 = -334483702;
                    continue block9;
                }
                default: {
                    if (var3 > 0 && var4 < 0) {
                        return CompassDirection.ner;
                    }
                    var5 = -2067650982;
                    continue block9;
                }
                case -185987035: {
                    if (var3 > 0 && var4 == 0) {
                        return CompassDirection.dmx;
                    }
                    var5 = -1934307565;
                    continue block9;
                }
                case 474396377: {
                    if (var3 < 0 && var4 > 0) {
                        return CompassDirection.zwf;
                    }
                    var5 = 246838987;
                    continue block9;
                }
                case 847862732: {
                    if (var3 == 0 && var4 > 0) {
                        return CompassDirection.yem;
                    }
                    var5 = -630003158;
                    continue block9;
                }
                case 905924897: {
                    return CompassDirection.wkt;
                }
                case 1447467362: {
                    if (var3 > 0 && var4 > 0) {
                        return CompassDirection.haf;
                    }
                    var5 = 907024275;
                    continue block9;
                }
                case 2015618114: 
            }
            if (var3 < 0 && var4 == 0) {
                return CompassDirection.ysq;
            }
            var5 = 1303098823;
        }
    }

    public int rtz(GridPos var1, GridPos var2, CompassDirection var3) {
        int var6 = 2106775606;
        int var4 = var1.la - var2.la;
        int var5 = var1.ioi - var2.ioi;
        return switch (((switch ((var3.ordinal() - 1623542139 ^ 0x653E3310) - 2102867961 - 1342073847 + 1151434899 ^ 0x728892B4) {
            case 64549000 -> 1591719512;
            case 64549001 -> -1627383466;
            case 64549002 -> 1686764394;
            case 64549003 -> 281373983;
            case 64549004 -> -1731385034;
            case 64549005 -> -767810711;
            case 64549006 -> -33560871;
            case 64549007 -> 1823952861;
            default -> 778576739;
        }) - 1774603683 ^ 0x5EAD11D8) + 1827563048 + 1920926702 + 336259942 ^ 0xA6C9562) {
            case -2014737162 -> throw new MatchException(null, null);
            case -1790944373 -> var5 - var4 + Math.abs(var5 + var4);
            case -1651800839 -> -var5 - var4 + Math.abs(-var5 + var4);
            case -1268757752 -> -var4 + Math.abs(var5) * 2;
            default -> -var5 + var4 + Math.abs(-var5 - var4);
            case 540904696 -> -var5 + Math.abs(var4) * 2;
            case 1169751100 -> var4 + Math.abs(var5) * 2;
            case 1432468101 -> var5 + var4 + Math.abs(var5 - var4);
            case 1867025061 -> var5 + Math.abs(var4) * 2;
        };
    }

    public ArrayList qdu(PathNode var1) {
        int var4 = -162615049;
        ArrayList<GridPos> var2 = new ArrayList<GridPos>();
        PathNode var3 = var1;
        block3: while (true) {
            var4 = 1914571474;
            block4: while (true) {
                switch (((var4 ^ 0x4A6921DA) + 1283842290 - 1257154018 ^ 0x4605F114) + 375986816 + 978993776) {
                    default: {
                        if (var3 != null) {
                            var2.addFirst(var3.bbk);
                            var3 = var3.nd;
                            continue block3;
                        }
                        var4 = 525148563;
                        continue block4;
                    }
                    case 1635919677: 
                }
                break;
            }
            break;
        }
        return var2;
    }

    public void wqf(WorldRenderEvent var1) {
        int var10 = -2012222339;
        var10 = this.mc.field_1724 != null && this.mc.field_1687 != null && this.tth != null ? 638411661 : 777841030;
        switch (((var10 ^ 0x7CC78F75) + 1458395088 ^ 0x5159BF2D) - 1197240449 + 1068770971 ^ 0x617A5759) {
            case -1873612975: {
                return;
            }
        }
        int var2 = 30;
        double var3 = this.mc.field_1724.method_23318() + 0.03;
        KryptonColor var5 = new KryptonColor(255, 0, 0, 160);
        int var6 = this.tth.la - var2;
        block12: while (true) {
            var10 = -844523779;
            block13: while (true) {
                switch (((var10 ^ 0x4C3FA25F) - 456278799 + 1852356571 + 1087311319 ^ 0x28B95E55) - 1940312765) {
                    default: {
                        if (var6 <= this.tth.la + var2) {
                            int var7 = this.tth.ioi - var2;
                            block14: while (true) {
                                var10 = -2030899954;
                                while (true) {
                                    switch ((var10 ^ 0x4AF2D59D ^ 0x58577300 ^ 0x3A30975D) + 1621957085 + 138102528 ^ 0x7AC24B5A) {
                                        case -1248918462: {
                                            ++var6;
                                            continue block12;
                                        }
                                    }
                                    if (var7 <= this.tth.ioi + var2) {
                                        GridPos var8 = new GridPos(var6, var7);
                                        Boolean var9 = this.ooo.get(var8);
                                        var10 = var9 != null ? (var9.booleanValue() ? 720470286 : 927098455) : 720470286;
                                        block16: while (true) {
                                            switch ((var10 + 1386976365 ^ 0x7EC14783) + 1022750944 + 570287459 - 1060424935 ^ 0x1C98B534) {
                                                default: {
                                                    this.qyc(var1, var6, var7, var3, var5);
                                                    var10 = 720470286;
                                                    continue block16;
                                                }
                                                case 1065609568: 
                                            }
                                            break;
                                        }
                                        ++var7;
                                        continue block14;
                                    }
                                    var10 = 1324474363;
                                }
                                break;
                            }
                        }
                        var10 = -1920376050;
                        continue block13;
                    }
                    case 157174500: 
                }
                break;
            }
            break;
        }
    }

    public void qyc(WorldRenderEvent var1, int var2, int var3, double var4, KryptonColor var6) {
        double var7 = var2 * 3;
        double var9 = var3 * 3;
        double var11 = var7 + 3.0;
        double var13 = var9 + 3.0;
        var1.xhi.aen(var7, var4, var9, var11, var4, var9, var6);
        var1.xhi.aen(var11, var4, var9, var11, var4, var13, var6);
        var1.xhi.aen(var11, var4, var13, var7, var4, var13, var6);
        var1.xhi.aen(var7, var4, var13, var7, var4, var9, var6);
    }

    public void sti(ArrayList var1, WorldRenderEvent var2) {
        int var20 = 384600682;
        var20 = this.mc.field_1724 != null && this.mc.field_1687 != null && var1 != null && var1.size() >= 2 && this.wmc != null ? -403452401 : 563621380;
        switch (var20 - 14492984 - 1022089423 - 718597980 - 255773573 - 137019028 + 1026080800) {
            default: {
                int var3 = 0;
                block6: while (true) {
                    var20 = -2114660504;
                    while (true) {
                        switch ((var20 ^ 0x965B453 ^ 0x1EA24E10 ^ 0x45F4736A ^ 0x50BC5A2E) + 2027765802 - 320406677) {
                            default: {
                                return;
                            }
                            case -381730812: 
                        }
                        if (var3 < var1.size() - 1) {
                            GridPos var4 = (GridPos)var1.get(var3);
                            GridPos var5 = (GridPos)var1.get(var3 + 1);
                            double var6 = (double)(var4.la * 3) + 1.5;
                            double var8 = this.mc.field_1724.method_23318();
                            double var10 = (double)(var4.ioi * 3) + 1.5;
                            double var12 = (double)(var5.la * 3) + 1.5;
                            double var14 = this.mc.field_1724.method_23318();
                            double var16 = (double)(var5.ioi * 3) + 1.5;
                            class_243 var18 = new class_243(var6, var8, var10);
                            class_243 var19 = new class_243(var12, var14, var16);
                            var2.xhi.aen(var18.field_1352, var18.field_1351, var18.field_1350, var19.field_1352, var19.field_1351, var19.field_1350, new KryptonColor(ColorUtil.ruo(255, 1)));
                            ++var3;
                            continue block6;
                        }
                        var20 = 1684777087;
                    }
                    break;
                }
            }
            case -558270808: 
        }
    }

    public CompassDirection vjw() {
        int var6 = -263974694;
        var6 = this.sjr != null && !this.sjr.isEmpty() && this.ofe < this.sjr.size() && this.mc.field_1724 != null ? 1472424371 : 78232;
        switch ((var6 ^ 0x455FFF47) - 651726456 - 2145795301 + 755601385 - 276915690 - 23532800) {
            default: {
                class_2338 var1 = this.mc.field_1724.method_24515();
                int var2 = Math.floorDiv(var1.method_10263(), 3);
                int var3 = Math.floorDiv(var1.method_10260(), 3);
                GridPos var4 = new GridPos(var2, var3);
                GridPos var5 = (GridPos)this.sjr.get(this.ofe);
                if (var4.equals(var5)) {
                    ++this.ofe;
                    if (this.ofe >= this.sjr.size()) {
                        return null;
                    }
                    var6 = 54669759;
                } else {
                    var6 = 1497755733;
                }
                while (true) {
                    switch (((var6 ^ 0x363D8184) + 1240469546 ^ 0x2EEE272 ^ 0x16A8F332) + 920363210 ^ 0x753180F8) {
                        default: {
                            return this.pkp(var4, var5);
                        }
                        case -684396265: 
                    }
                    var5 = (GridPos)this.sjr.get(this.ofe);
                    var6 = 1497755733;
                }
            }
            case -1178527615: 
        }
        return null;
    }

    public float npz(CompassDirection var1) {
        int var16 = -1373055508;
        var16 = this.sjr != null && this.ofe < this.sjr.size() && this.mc.field_1724 != null ? 1539222989 : 178977540;
        switch ((var16 + 260890385 - 1813515465 + 1078023450 - 823201404 ^ 0x44232547) - 436697280) {
            case -546587155: {
                return this.tlmg(var1);
            }
        }
        GridPos var2 = (GridPos)this.sjr.get(this.ofe);
        double var3 = (double)(var2.la * 3) + 1.5;
        double var5 = (double)(var2.ioi * 3) + 1.5;
        double var7 = this.mc.field_1724.method_23317();
        double var9 = this.mc.field_1724.method_23321();
        double var11 = var3 - var7;
        double var13 = var5 - var9;
        return Math.abs(var11) < 0.1 && Math.abs(var13) < 0.1 ? this.tlmg(var1) : (float)Math.toDegrees(Math.atan2(-var11, var13));
    }

    public float tlmg(CompassDirection var1) {
        int var2 = 456981986;
        return switch (((switch (var1.ordinal() - 1099204308 - 1737358975 + 2058627948 - 843598987 - 267431291 + 1509748562) {
            case -379217051 -> -819187878;
            case -379217050 -> -996933298;
            case -379217049 -> 2009175923;
            case -379217048 -> -1404958043;
            case -379217047 -> -358710501;
            case -379217046 -> 395242789;
            case -379217045 -> -1677431689;
            case -379217044 -> 311058309;
            default -> 2022163420;
        }) - 2102130904 - 1255827181 ^ 0x4A019305 ^ 0x4E129C77) + 479216974 ^ 0x5AD55836) {
            case -1948784507 -> throw new MatchException(null, null);
            case -1832049124 -> -90.0f;
            case -1504857386 -> 90.0f;
            case -1366814408 -> -45.0f;
            case 405678404 -> -135.0f;
            case 836005430 -> 45.0f;
            case 853450582 -> 135.0f;
            default -> 180.0f;
            case 1339796607 -> 0.0f;
        };
    }

    public float qup(float var1, float var2, float var3) {
        float var4 = this.izt(var2 - var1);
        var4 = class_3532.method_15363((float)var4, (float)(-var3), (float)var3);
        return var1 + var4;
    }

    public float izt(float var1) {
        int var2 = -1593720890;
        if ((var1 %= 360.0f) >= 180.0f) {
            var1 -= 360.0f;
        }
        var2 = 330184019;
        while (true) {
            switch (var2 ^ 0x3456389C ^ 0x4E15E2D6 ^ 0x7EDFD547 ^ 0x52DB3936 ^ 0x7BE9F580 ^ 0x6368515B) {
                case -2120732638: {
                    return var1;
                }
            }
            if (var1 < -180.0f) {
                var1 += 360.0f;
            }
            var2 = -815881534;
        }
    }

    public void pzb() {
        int var2 = -1179851347;
        int var10002 = this.ace;
        this.ace = var10002 - 1;
        if (var10002 <= 0) {
            this.jtr = 3 + this.pze.nextInt(7);
            this.arv = (this.pze.nextFloat() * 2.0f - 1.0f) * 0.35f;
            this.ux = (this.pze.nextFloat() * 2.0f - 1.0f) * 0.25f;
            this.ace = 6 + this.pze.nextInt(19);
        }
        var2 = -415779569;
        block4: while (true) {
            switch (((var2 ^ 0x3F19447B ^ 0x20E8E314) - 932230315 + 202368670 ^ 0x40B7D08) - 382656837) {
                default: {
                    this.ojm *= 0.92f;
                    this.nnu *= 0.92f;
                    this.ojm += (this.pze.nextFloat() - 0.5f) * 0.02f;
                    this.nnu += (this.pze.nextFloat() - 0.5f) * 0.015f;
                    break;
                }
                case -1300277226: {
                    if (this.jtr <= 0) {
                        var2 = -1061620190;
                        continue block4;
                    }
                    --this.jtr;
                    float var1 = 0.85f + this.pze.nextFloat() * 0.3f;
                    this.ojm += this.arv * var1;
                    this.nnu += this.ux * var1;
                    this.arv *= 0.65f + this.pze.nextFloat() * 0.1f;
                    this.ux *= 0.65f + this.pze.nextFloat() * 0.1f;
                    break;
                }
                case -716191250: {
                    this.ojm = class_3532.method_15363((float)this.ojm, (float)-1.6f, (float)1.6f);
                    this.nnu = class_3532.method_15363((float)this.nnu, (float)-1.2f, (float)1.2f);
                    return;
                }
            }
            var2 = 208077607;
        }
    }

    public void sex() {
        int var2;
        block16: {
            var2 = 1797008235;
            if (this.pjo <= 0) {
                int var1 = this.pze.nextInt(3);
                var2 = switch (var1 - 1888732523 + 1629291617 + 2114504827 + 959690589 + 667983614 - 2053516306) {
                    case 1429221818 -> 1060285503;
                    case 1429221819 -> 1022243784;
                    case 1429221820 -> 2117531998;
                    default -> 581630237;
                };
                while (true) {
                    switch (((var2 ^ 0x86DCFA1) - 1172891403 - 405718491 + 1196832349 ^ 0x549274CC) - 437776965) {
                        case -252460427: {
                            this.sf = WalkMode.vfm;
                            break;
                        }
                        case 645907130: {
                            this.pjo = 100 + this.pze.nextInt(50);
                            var2 = -1535750127;
                            break block16;
                        }
                        case 792264423: {
                            this.sf = WalkMode.js;
                            break;
                        }
                        default: {
                            this.sf = WalkMode.nva;
                        }
                    }
                    var2 = 581630237;
                }
            }
            var2 = 1574165262;
        }
        while (true) {
            switch (((var2 + 555769915 ^ 0x60E8A49E) + 1111088360 ^ 0xF75FBF6) + 118596733 ^ 0x538EFB87) {
                case -1134734002: {
                    return;
                }
            }
            --this.pjo;
            var2 = -1535750127;
        }
    }

    public void tmn() {
        int var1 = -40211134;
        if (this.uuo > 0) {
            --this.uuo;
        } else {
            var1 = 177616033;
            block13: while (true) {
                switch ((var1 ^ 0x1EF9D19B) - 274158438 - 878465776 - 953705413 + 1873895161 ^ 0x18801D52) {
                    default: {
                        if (!(this.pze.nextFloat() < 0.15f)) {
                            var1 = 1776228120;
                            continue block13;
                        }
                        this.csc = false;
                        this.uuo = 10 + this.pze.nextInt(30);
                        break;
                    }
                    case -122957776: {
                        return;
                    }
                    case -23485976: {
                        this.csc = true;
                        this.uuo = 80 + this.pze.nextInt(200);
                        break;
                    }
                    case 484140740: {
                        this.uuo = 5 + this.pze.nextInt(20);
                        break;
                    }
                    case 504702794: {
                        switch (((this.sf.ordinal() ^ 0x4AFAC40 ^ 0x2D6C78B7) + 1694546272 ^ 0x4D690095 ^ 0x63A3D39E) - 775026566) {
                            case 1910269398: {
                                var1 = -317868473;
                                continue block13;
                            }
                            case 1910269399: {
                                var1 = 439976688;
                                continue block13;
                            }
                            case 1910269400: {
                                var1 = 717093843;
                                continue block13;
                            }
                        }
                        break;
                    }
                    case 1055482484: {
                        boolean bl = this.csc = !this.csc;
                        if (!this.csc) {
                            var1 = 214955811;
                            continue block13;
                        }
                        this.uuo = 5 + this.pze.nextInt(20);
                        break;
                    }
                    case 1909196339: {
                        this.csc = true;
                        this.uuo = 10 + this.pze.nextInt(30);
                    }
                }
                var1 = -251680481;
            }
        }
    }

    public void sbo(boolean var1) {
        if (var1) {
            this.mc.field_1690.field_1894.method_23481(false);
        } else {
            this.sex();
            this.tmn();
            this.mc.field_1690.field_1894.method_23481(this.csc);
        }
    }

    public boolean fx(class_2248 var1) {
        int var2 = 638539807;
        var2 = var1 != class_2246.field_10164 && var1 != class_2246.field_10382 ? 1760610070 : 1197773806;
        return switch (var2 + 528941237 - 1457858770 - 1278992281 - 1203527186 - 2129601686 ^ 0x53E85AA3) {
            default -> true;
            case 1296262683 -> false;
        };
    }

    public CompassDirection ex() {
        int var2 = 1998080007;
        float var1 = this.mc.field_1724.method_36454() % 360.0f;
        if (var1 < 0.0f) {
            var1 += 360.0f;
        }
        var2 = 339580782;
        block9: while (true) {
            switch (((var2 ^ 0x2D521B95) - 1806909727 ^ 0x88A5FB9) + 586792259 + 28921708 ^ 0x42C00669) {
                case -2140105633: {
                    return CompassDirection.yem;
                }
                case -1843299265: {
                    if ((double)var1 >= 157.5 && (double)var1 < 202.5) {
                        return CompassDirection.wkt;
                    }
                    var2 = 1540962771;
                    continue block9;
                }
                case -1423366275: {
                    if ((double)var1 >= 22.5 && (double)var1 < 67.5) {
                        return CompassDirection.zwf;
                    }
                    var2 = -1456345472;
                    continue block9;
                }
                case -322061083: {
                    if ((double)var1 >= 247.5 && (double)var1 < 292.5) {
                        return CompassDirection.dmx;
                    }
                    var2 = -1699456220;
                    continue block9;
                }
                case 732670643: {
                    if ((double)var1 >= 292.5 && (double)var1 < 337.5) {
                        return CompassDirection.haf;
                    }
                    var2 = 746127560;
                    continue block9;
                }
                default: {
                    if ((double)var1 >= 112.5 && (double)var1 < 157.5) {
                        return CompassDirection.gra;
                    }
                    var2 = 1023764648;
                    continue block9;
                }
                case 1708182820: {
                    if ((double)var1 >= 202.5 && (double)var1 < 247.5) {
                        return CompassDirection.ner;
                    }
                    var2 = -1059706858;
                    continue block9;
                }
                case 1982725783: 
            }
            if ((double)var1 >= 67.5 && (double)var1 < 112.5) {
                return CompassDirection.ysq;
            }
            var2 = 1644348950;
        }
    }

    /*
     * Unable to fully structure code
     */
    public void hnq() {
        var15 = 1169542225;
        var1 = 0;
        var2 = 0;
        var3 = null;
        var4 = this.squ.he();
        var5 = WorldHelper.zo().iterator();
        block25: while (true) {
            var15 = 994369086;
            block26: while (true) {
                block39: {
                    block40: {
                        block41: {
                            switch ((var15 - 1735200848 - 602311347 + 1484686979 ^ 2070558771) - 1871887013 + 712465149) {
                                case -862876468: {
                                    return;
                                }
                                case -647711166: {
                                    if (this.uaj > 10) {
                                        var10000 = this;
                                        var10001 = 0;
                                        var10002 = new StringBuilder("\uf629\ub628\u7629\ud622\u9627\ub628\u7629\u9628\u5627\ud622\u3629\ud628\uf626\ub629\u9628\u7627\u1629");
                                        var15 = -391929331;
                                        break;
                                    }
                                    break block39;
                                }
                                case 215684420: {
                                    this.uaj = 0;
                                    break block40;
                                }
                                case 770347493: {
                                    if (!var5.hasNext()) ** GOTO lbl102
                                    var6 = (class_2818)var5.next();
                                    var7 = var6.method_12021().iterator();
                                    block27: while (true) {
                                        var15 = -176889852;
                                        block28: while (true) {
                                            switch (((var15 - 1849998926 ^ 1628210320) - 2043693164 - 1224732980 ^ 1922180918) - 1631167056) {
                                                case -255546784: {
                                                    if (!var7.hasNext()) ** GOTO lbl95
                                                    var8 = (class_2338)var7.next();
                                                    if (!this.fk.ax() || !((var14_18 = this.mc.field_1687.method_8321(var8)) instanceof class_2636)) break block28;
                                                    var10 = (class_2636)var14_18;
                                                    var11 = var10.method_11390();
                                                    var12 = ((MobSpawnerLogicAccessor)var11).getSpawnEntry();
                                                    var13 = var12.method_38093();
                                                    var10002 = new StringBuilder("E\u2044");
                                                    for (var10001 = 0; var10001 < 2; ++var10001) {
                                                        var38 = var10002.charAt(var10001) - 88;
                                                        var39 = (char)((((var38 & 57344) >> 13 | var38 << 3) ^ 245) - 3 + 210);
                                                        var10002.setCharAt(var10001, (char)((((var38 & 57344) >> 13 | var38 << 3) ^ 245) - 3 + 210));
                                                    }
                                                    var14 = var13.method_10558(var10002.toString());
                                                    if (var14.isEmpty()) continue block27;
                                                    var24 = (String)var14.get();
                                                    var10001 = 0;
                                                    var10002 = new StringBuilder("\ua806\uc806\uc006\ue806\u1807\ua006\u0807\u0007\u7006\u6004\u1807\u0807\u8006\ue806\u3807\u9806\u9006\uc806\uf006\ue806\ua006");
                                                    block30: while (true) {
                                                        var15 = -2099887918;
                                                        while (true) {
                                                            switch (((var15 ^ 1938102768) + 1059976297 ^ 555730744) - 1186815582 + 1948047561 + 720139405) {
                                                                case -2002346539: {
                                                                    var28 = var10002;
                                                                    if (var10001 >= 16) ** GOTO lbl70
                                                                    var46 = var10002.charAt(var10001) + 137;
                                                                    var74 = (var46 & 64512) >> 10;
                                                                    var47 = (var46 & 64512) >> 10 | var46 << 6;
                                                                    var75 = (((var46 & 64512) >> 10 | var46 << 6) & 49152) >> 14;
                                                                    var46 = ((var74 | var46 << 6) & 49152) >> 14 | ((var46 & 64512) >> 10 | var46 << 6) << 2;
                                                                    var74 = ((var75 | var47 << 2) & 65532) >> 2;
                                                                    var49 = ((var75 | var47 << 2) & 65532) >> 2 | var46 << 14;
                                                                    var77 = ((((var75 | var47 << 2) & 65532) >> 2 | var46 << 14) & 65472) >> 6;
                                                                    var50 = (char)(((var74 | var46 << 14) & 65472) >> 6 | (((var75 | var47 << 2) & 65532) >> 2 | var46 << 14) << 10);
                                                                    var10002.setCharAt(var10001, (char)(var77 | var49 << 10));
                                                                    ++var10001;
                                                                    ** GOTO lbl93
lbl70:
                                                                    // 1 sources

                                                                    var15 = -831362912;
                                                                    break;
                                                                }
                                                                default: {
                                                                    var28 = var10002;
                                                                    if (var10001 < 21) {
                                                                        var42 = var10002.charAt(var10001);
                                                                        var43 = (char)(((var42 & 63488) >> 11 | var42 << 5) - 21 + 16 ^ 143 ^ 50);
                                                                        var10002.setCharAt(var10001, (char)(((var42 & 63488) >> 11 | var42 << 5) - 21 + 16 ^ 143 ^ 50));
                                                                        ++var10001;
                                                                        continue block30;
                                                                    }
                                                                    var15 = -558410928;
                                                                }
                                                            }
                                                            switch (((var15 ^ 1344868675) - 10770977 ^ 753728157 ^ 1832737222) - 1938684944 + 760312985) {
                                                                case -2048148174: {
                                                                    if (var24.equals(var28.toString())) break block28;
                                                                    var24 = (String)var14.get();
                                                                    var10001 = 0;
                                                                    var10002 = new StringBuilder("\uffe4\uffe0\uffe5\uffdc\uffda\uffe9\uffd8\uffdd\uffeb\uffb1\uffea\uffe7\uffe0\uffdb\uffdc\uffe9");
                                                                    break;
                                                                }
                                                                default: {
                                                                    if (var24.equals(var28.toString())) break block28;
                                                                    ++var2;
                                                                    var3 = var8;
                                                                    break block28;
                                                                }
                                                            }
lbl93:
                                                            // 2 sources

                                                            var15 = -1584239476;
                                                        }
                                                        break;
                                                    }
lbl95:
                                                    // 1 sources

                                                    var15 = 767867419;
                                                    continue block28;
                                                }
                                                default: {
                                                    continue block25;
                                                }
                                            }
                                            break;
                                        }
                                        if (!var4.contains(var16 = this.mc.field_1687.method_8320(var8).method_26204())) continue;
                                        ++var1;
                                    }
lbl102:
                                    // 1 sources

                                    var15 = -59495336;
                                    continue block26;
                                }
                                default: {
                                    if (var1 > this.jx.fzg()) {
                                        var10000 = this;
                                        var10001 = 0;
                                        var10002 = new StringBuilder("\ue445\ubc45\ud445D\u9845\ubc45\ud445\ub845\u9045D\u8845\u8445\ucc45\u9445");
                                        var15 = 424957543;
                                        break;
                                    }
                                    break block41;
                                }
                                case 1842991171: {
                                    if (var2 <= 0) {
                                        var15 = 1567711583;
                                        continue block26;
                                    }
                                    ++this.uaj;
                                    break block40;
                                }
                            }
                            block32: while (true) {
                                switch ((var15 ^ 1409015078) - 1567646681 + 1137333216 - 244805769 - 701016940 - 540813878) {
                                    default: {
                                        if (var10001 >= 14) {
                                            var15 = -777689987;
                                            switch ((var15 + 1987086423 ^ 1249989878) - 74344732 - 79736826 + 737813997 ^ 523120549) {
                                                case -912358869: {
                                                    var10000.qc(var10002.toString(), var3.method_10263(), var3.method_10264(), var3.method_10260(), false);
                                                    this.uaj = 0;
                                                    break block39;
                                                }
                                                default: {
                                                    var10000.qc(var10002.toString(), (int)this.mc.field_1724.method_73189().field_1352, (int)this.mc.field_1724.method_73189().field_1351, (int)this.mc.field_1724.method_73189().field_1350, true);
                                                    break;
                                                }
                                            }
                                            break block32;
                                        }
                                        var59 = var10002.charAt(var10001) ^ 66;
                                        var81 = (var59 & 49152) >> 14;
                                        var60 = ((var59 & 49152) >> 14 | var59 << 2) ^ 57 ^ 35;
                                        var82 = ((((var59 & 49152) >> 14 | var59 << 2) ^ 57 ^ 35) & 61440) >> 12;
                                        var61 = (char)((((var81 | var59 << 2) ^ 57 ^ 35) & 61440) >> 12 | (((var59 & 49152) >> 14 | var59 << 2) ^ 57 ^ 35) << 4);
                                        var10002.setCharAt(var10001, (char)(var82 | var60 << 4));
                                        ++var10001;
                                        var15 = 424957543;
                                        continue block32;
                                    }
                                    case 1226189063: {
                                        if (var10001 >= 17) {
                                            var15 = -2097910806;
                                            switch ((var15 + 1987086423 ^ 1249989878) - 74344732 - 79736826 + 737813997 ^ 523120549) {
                                                case -912358869: {
                                                    var10000.qc(var10002.toString(), var3.method_10263(), var3.method_10264(), var3.method_10260(), false);
                                                    this.uaj = 0;
                                                    break block39;
                                                }
                                                default: {
                                                    var10000.qc(var10002.toString(), (int)this.mc.field_1724.method_73189().field_1352, (int)this.mc.field_1724.method_73189().field_1351, (int)this.mc.field_1724.method_73189().field_1350, true);
                                                    break;
                                                }
                                            }
                                            break block32;
                                        }
                                        var53 = var10002.charAt(var10001);
                                        var56 = (char)(((((((var53 & 63488) >> 11 | var53 << 5) & 61440) >> 12 | ((var53 & 63488) >> 11 | var53 << 5) << 4) - 44 & 65472) >> 6 | ((((var53 & 63488) >> 11 | var53 << 5) & 61440) >> 12 | ((var53 & 63488) >> 11 | var53 << 5) << 4) - 44 << 10) - 246);
                                        var10002.setCharAt(var10001, (char)(((((((var53 & 63488) >> 11 | var53 << 5) & 61440) >> 12 | ((var53 & 63488) >> 11 | var53 << 5) << 4) - 44 & 65472) >> 6 | ((((var53 & 63488) >> 11 | var53 << 5) & 61440) >> 12 | ((var53 & 63488) >> 11 | var53 << 5) << 4) - 44 << 10) - 246));
                                        ++var10001;
                                        var15 = -391929331;
                                        continue block32;
                                    }
                                }
                                break;
                            }
                        }
                        var15 = -1650726713;
                        continue;
                    }
                    var15 = -1732296103;
                    continue;
                }
                var15 = 827980990;
            }
            break;
        }
    }

    /*
     * Unable to fully structure code
     */
    public void wn(String var1, int var2, int var3, int var4) {
        block32: {
            var13 = 1649550827;
            if (!this.eog.ax()) break block32;
            var5 = new DiscordWebhook(this.tq.ko);
            var6 = new Waypoint();
            var10002 = new StringBuilder("\u9f4e\u788d\ua08d\u288d\u688d\uff4f\u274e\uc08d\u808d\u608d\u788d\u208d\u288d\u208d");
            for (var10001 = 0; var10001 < 14; ++var10001) {
                var38 = (var10002.charAt(var10001) + 18 ^ 159) - 111 + 114;
                var39 = (char)((var38 & 63488) >> 11 | var38 << 5);
                var10002.setCharAt(var10001, (char)((var38 & 63488) >> 11 | var38 << 5));
            }
            var6.hhx(var10002.toString());
            var8 = String.valueOf(class_310.method_1551().method_1548().method_44717());
            var22 = new StringBuilder();
            var29 = 0;
            var41 = new StringBuilder("\b\u0006\u0006\u0004\u8007\u00e3\u80e5\u80e5\u0007\u800e\u0005\u000e\u800e\u0007\u00e5\u800f\u0007\u800c\t\u0006\u8000\u00e5\u8009\u8009\u80e5\u80e7\u000e\u80e5\u000f\u8006\u8007\u0006\u80e5");
            block22: while (true) {
                var13 = 1283248402;
                while (true) {
                    block33: {
                        switch ((var13 - 330203548 ^ 233307585 ^ 461507119) - 1387557775 + 826451234 ^ 1546555604) {
                            case -1598136667: {
                                var10002 = var41;
                                if (var29 >= 12) ** GOTO lbl32
                                var71 = var41.charAt(var29);
                                var101 = (var71 & 61440) >> 12;
                                var72 = ((var71 & 61440) >> 12 | var71 << 4) - 215 - 70 + 183;
                                var102 = (((var71 & 61440) >> 12 | var71 << 4) - 215 - 70 + 183 & 65528) >> 3;
                                var71 = (char)(((var101 | var71 << 4) - 215 - 70 + 183 & 65528) >> 3 | ((var71 & 61440) >> 12 | var71 << 4) - 215 - 70 + 183 << 13);
                                var41.setCharAt(var29, (char)(var102 | var72 << 13));
                                ++var29;
                                break block33;
lbl32:
                                // 1 sources

                                var13 = -473762416;
                                break;
                            }
                            default: {
                                var10002 = var41;
                                if (var29 < 33) {
                                    var53 = var41.charAt(var29) ^ 157;
                                    var54 = (char)(((var53 & 32768) >> 15 | var53 << 1) + 11 - 175 - 30);
                                    var41.setCharAt(var29, (char)(((var53 & 32768) >> 15 | var53 << 1) + 11 - 175 - 30));
                                    ++var29;
                                    continue block22;
                                }
                                var13 = -323737857;
                            }
                        }
                        switch (((var13 + 1356500213 ^ 1608063935) + 1788275265 - 1472701492 ^ 401822595) - 725694549) {
                            default: {
                                var22 = var22.append(var10002.toString()).append(var8);
                                var29 = 0;
                                var41 = new StringBuilder("\ue025\u6039\ue03d\u603f\ue03c\ue036\u6040\ue024\ue041\ue038\u6037\u603e");
                                break;
                            }
                            case 1050629231: {
                                var6.hoq(var22.append(var10002.toString()).toString());
                                var9 = class_310.method_1551().method_1548().method_1676();
                                var23 = new StringBuilder();
                                var41 = new StringBuilder("\u0d44\u1004\u0fc4\u0fa4\u0664\u0be4\u1004\u0fe4\u0dc4\u0ec4\u0664\u09c4\u1164\u1064\u0ee4\u1004\u0de4\u0dc4\u0de4\u0664\u06c4\u0664");
                                for (var31 = 0; var31 < 22; ++var31) {
                                    var58 = (var41.charAt(var31) - 174 - 189 ^ 179) - 74;
                                    var59 = (char)((var58 & 65504) >> 5 | var58 << 11);
                                    var41.setCharAt(var31, (char)((var58 & 65504) >> 5 | var58 << 11));
                                }
                                var6.njv(var23.append(var41.toString()).append(var9).toString());
                                var6.ahy(KryptonColor.olz);
                                var24 = LocalTime.now();
                                var41 = new StringBuilder("\u1f4e\u1f4e\ue74d\ub34e\ub34e");
                                for (var33 = 0; var33 < 5; ++var33) {
                                    var62 = var41.charAt(var33) + 96 + 83;
                                    var65 = (char)((((((var62 & 64512) >> 10 | var62 << 6) & 32768) >> 15 | ((var62 & 64512) >> 10 | var62 << 6) << 1) & 65534) >> 1 | ((((var62 & 64512) >> 10 | var62 << 6) & 32768) >> 15 | ((var62 & 64512) >> 10 | var62 << 6) << 1) << 15);
                                    var41.setCharAt(var33, (char)((((((var62 & 64512) >> 10 | var62 << 6) & 32768) >> 15 | ((var62 & 64512) >> 10 | var62 << 6) << 1) & 65534) >> 1 | ((((var62 & 64512) >> 10 | var62 << 6) & 32768) >> 15 | ((var62 & 64512) >> 10 | var62 << 6) << 1) << 15));
                                }
                                var6.mpx(var24.format(DateTimeFormatter.ofPattern(var41.toString())), null);
                                var10002 = new StringBuilder("\ufee8\ufec9\ufebd\ufebb\ufed0\ufec3\ufec9\ufeca");
                                for (var10001 = 0; var10001 < 8; ++var10001) {
                                    var10002.setCharAt(var10001, (char)(var10002.charAt(var10001) + 195 - 2 + 169 + 91 ^ 225));
                                }
                                var27 = var10002.toString();
                                var12 = var4;
                                var11 = var3;
                                var10 = var2;
                                var10002 = new StringBuilder();
                                var50 = 0;
                                var67 = new StringBuilder("\uf15f\ue99f\ue65f");
                                block27: while (true) {
                                    var13 = -1442395185;
                                    while (true) {
                                        switch ((var13 - 701945250 ^ 1213173411 ^ 551534804) + 180383672 + 961334 ^ 1858228213) {
                                            case -1655923523: {
                                                var41 = var67;
                                                if (var50 < 3) {
                                                    var89 = var67.charAt(var50);
                                                    var90 = (char)(((var89 & 65504) >> 5 | var89 << 11) + 93 - 79 + 128 + 96);
                                                    var67.setCharAt(var50, (char)(((var89 & 65504) >> 5 | var89 << 11) + 93 - 79 + 128 + 96));
                                                    ++var50;
                                                    continue block27;
                                                }
                                                var13 = -1498912410;
                                                break;
                                            }
                                            case -1047463272: {
                                                var41 = var67;
                                                if (var50 >= 4) ** GOTO lbl106
                                                var85 = var67.charAt(var50) + 164;
                                                var86 = (char)(((var85 & 64512) >> 10 | var85 << 6) - 130 - 92 ^ 224);
                                                var67.setCharAt(var50, (char)(((var85 & 64512) >> 10 | var85 << 6) - 130 - 92 ^ 224));
                                                ++var50;
                                                ** GOTO lbl154
lbl106:
                                                // 1 sources

                                                var13 = -1832761517;
                                                break;
                                            }
                                            default: {
                                                var41 = var67;
                                                if (var50 >= 4) ** GOTO lbl116
                                                var81 = (var67.charAt(var50) - 106 ^ 179) - 100;
                                                var82 = (char)(((var81 & 65528) >> 3 | var81 << 13) + 102);
                                                var67.setCharAt(var50, (char)(((var81 & 65528) >> 3 | var81 << 13) + 102));
                                                ++var50;
                                                ** GOTO lbl152
lbl116:
                                                // 1 sources

                                                var13 = 1597141108;
                                            }
                                        }
                                        switch ((var13 - 913460223 + 630180543 ^ 858441108) - 152625036 ^ 789945150 ^ 1082995571) {
                                            case -968586314: {
                                                var10002 = var10002.append(var41.toString()).append(var11);
                                                var50 = 0;
                                                var67 = new StringBuilder("\ufef2\u0221\"\ufef2");
                                                break;
                                            }
                                            case -229710229: {
                                                var10002 = var10002.append(var41.toString()).append(var10);
                                                var50 = 0;
                                                var67 = new StringBuilder("\u7762\udb61\udf62\u7762");
                                                ** GOTO lbl154
                                            }
                                            default: {
                                                var6.ypf(var27, var10002.append(var41.toString()).append(var12).toString(), true);
                                                var5.ym(var6);
                                                try {
                                                    var13 = -1254124428;
                                                }
                                                catch (Exception var15) {
                                                    var15.printStackTrace();
                                                    break block22;
                                                }
                                                while (true) {
                                                    switch (((var13 ^ 1510161800 ^ 1442536297) - 664883214 ^ 1658612476) + 391782977 ^ 140080344) {
                                                        default: {
                                                            break block22;
                                                        }
                                                        case 17669732: {
                                                            try {
                                                                var5.po();
                                                            }
                                                            catch (Exception var14) {
                                                                var14.printStackTrace();
                                                                break block22;
                                                            }
                                                            var13 = -551650275;
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                        }
lbl152:
                                        // 2 sources

                                        var13 = 1618750764;
                                        continue;
lbl154:
                                        // 2 sources

                                        var13 = -169170518;
                                    }
                                    break;
                                }
                            }
                        }
                    }
                    var13 = 471198924;
                }
                break;
            }
        }
        this.gr(class_2561.method_30163((String)var1));
    }

    /*
     * Unable to fully structure code
     */
    public void qc(String var1, int var2, int var3, int var4, boolean var5) {
        block49: {
            var16 = 1640725725;
            if (var5) {
                var10000 = 0;
                var10001 = new StringBuilder("\u031b\u0397\u03df\u03a7");
                var16 = -104107135;
            } else {
                var10000 = 0;
                var10001 = new StringBuilder("\uff8e\uff6b\uff40\uff32\uff6d\uff64\uff51");
                var16 = 1438823290;
            }
            block33: while (true) {
                switch ((var16 - 1286629295 + 1220853095 - 527673115 + 1141776873 ^ 267904192) - 998041127) {
                    default: {
                        var28 = var10001;
                        if (var10000 >= 4) {
                            var16 = -463450017;
                            break block33;
                        }
                        var39 = var10001.charAt(var10000) + 83 + 16 - 182;
                        var40 = (char)(((var39 & 65532) >> 2 | var39 << 14) - 112);
                        var10001.setCharAt(var10000, (char)(((var39 & 65532) >> 2 | var39 << 14) - 112));
                        ++var10000;
                        var16 = -104107135;
                        continue block33;
                    }
                    case 1040808601: {
                        var28 = var10001;
                        if (var10000 >= 7) {
                            var16 = -1749854684;
                            break block33;
                        }
                        var10001.setCharAt(var10000, (char)(((var10001.charAt(var10000) ^ 14) + 194 - 208 ^ 236) + 181));
                        ++var10000;
                        var16 = 1438823290;
                        continue block33;
                    }
                }
                break;
            }
            switch ((var16 ^ 399469882 ^ 1404561080) + 873415308 - 668311054 + 1627968326 - 2119136328) {
                default: {
                    v0 = var28.toString();
                    break;
                }
                case -1027677918: {
                    v0 = var6 = var28.toString();
                }
            }
            if (!this.eog.ax()) break block49;
            var7 = new DiscordWebhook(this.tq.ko);
            var8 = new Waypoint();
            var8.hhx(var6);
            var10 = String.valueOf(class_310.method_1551().method_1548().method_44717());
            var10001 = new StringBuilder();
            var42 = 0;
            var49 = new StringBuilder("\uff2d\uff7d\uff7d\uff8d\uff91u!!\uff95\uff39\uff25\uff3d\uff39\uff95%\uff51\uff95\uff49\uff45\uff7d\uff69%\uff41\uff41!\u0091\uff3d!\uff55\uff79\uff91\uff7d!");
            block34: while (true) {
                var16 = 1162147417;
                while (true) {
                    block50: {
                        switch ((var16 + 1125182282 + 328491729 ^ 682025823) - 497166171 - 32344636 + 814329729) {
                            case -1002003179: {
                                var43 = var49;
                                if (var42 < 33) {
                                    var84 = var49.charAt(var42) + 232 ^ 141 ^ 176;
                                    var85 = (char)(((var84 & 65532) >> 2 | var84 << 14) ^ 98);
                                    var49.setCharAt(var42, (char)(((var84 & 65532) >> 2 | var84 << 14) ^ 98));
                                    ++var42;
                                    continue block34;
                                }
                                var16 = -1220144448;
                                break;
                            }
                            default: {
                                var43 = var49;
                                if (var42 >= 12) ** GOTO lbl76
                                var60 = var49.charAt(var42);
                                var10006 = (var60 & 65472) >> 6;
                                var61 = (var60 & 65472) >> 6 | var60 << 10;
                                var111 = (((var60 & 65472) >> 6 | var60 << 10) & 64512) >> 10;
                                var60 = ((var10006 | var60 << 10) & 64512) >> 10 | ((var60 & 65472) >> 6 | var60 << 10) << 6;
                                var10006 = ((var111 | var61 << 6) & 49152) >> 14;
                                var63 = (((var111 | var61 << 6) & 49152) >> 14 | var60 << 2) + 201;
                                var113 = ((((var111 | var61 << 6) & 49152) >> 14 | var60 << 2) + 201 & 65520) >> 4;
                                var64 = (char)(((var10006 | var60 << 2) + 201 & 65520) >> 4 | (((var111 | var61 << 6) & 49152) >> 14 | var60 << 2) + 201 << 12);
                                var49.setCharAt(var42, (char)(var113 | var63 << 12));
                                ++var42;
                                break block50;
lbl76:
                                // 1 sources

                                var16 = -460001487;
                            }
                        }
                        switch ((var16 + 1447339101 ^ 888868964) + 1096298448 + 755291945 + 1095987209 + 1759902452) {
                            case 649655776: {
                                var8.hoq(var10001.append(var43.toString()).toString());
                                var30 = var8;
                                var12 = class_310.method_1551().method_1548().method_1676();
                                var11 = var6;
                                var10001 = new StringBuilder().append(var11);
                                var42 = 0;
                                var49 = new StringBuilder("\u7fa1\u7fb4\uffc8\uffcb\u7fc8\u7fc3\u7fa1\uffa7\u7fa1");
                                block36: while (true) {
                                    var16 = 749929295;
                                    while (true) {
                                        switch (var16 + 942926143 + 1439984017 - 314565221 - 1328426184 - 2143549241 ^ 202490611) {
                                            default: {
                                                var45 = var49;
                                                if (var42 >= 8) ** GOTO lbl102
                                                var80 = var49.charAt(var42) - 57;
                                                var123 = (var80 & 65472) >> 6;
                                                var81 = ((var80 & 65472) >> 6 | var80 << 10) + 154;
                                                var124 = (((var80 & 65472) >> 6 | var80 << 10) + 154 & 0) >> 16;
                                                var82 = (char)((((var123 | var80 << 10) + 154 & 0) >> 16 | ((var80 & 65472) >> 6 | var80 << 10) + 154 << 0) ^ 161);
                                                var49.setCharAt(var42, (char)((var124 | var81 << 0) ^ 161));
                                                ++var42;
                                                ** GOTO lbl220
lbl102:
                                                // 1 sources

                                                var16 = 1402358987;
                                                break;
                                            }
                                            case -719811254: {
                                                var45 = var49;
                                                if (var42 < 9) {
                                                    var68 = var49.charAt(var42) - 96 - 4 + 117;
                                                    var69 = (char)(((var68 & 32768) >> 15 | var68 << 1) + 188);
                                                    var49.setCharAt(var42, (char)(((var68 & 32768) >> 15 | var68 << 1) + 188));
                                                    ++var42;
                                                    continue block36;
                                                }
                                                var16 = -720835521;
                                            }
                                        }
                                        switch ((var16 - 2097978806 + 124123246 + 788176772 + 834214112 ^ 1054686531) - 1215645655) {
                                            default: {
                                                var30.njv(var10001.append(var45.toString()).append(var12).toString());
                                                var8.ahy(KryptonColor.olz);
                                                var36 = LocalTime.now();
                                                var49 = new StringBuilder("\uffab\uffab\uff3d\uff86\uff86");
                                                for (var42 = 0; var42 < 5; ++var42) {
                                                    var77 = var49.charAt(var42) + 59;
                                                    var78 = (char)(((var77 & 65535) >> 0 | var77 << 16) + 81 + 62 ^ 61);
                                                    var49.setCharAt(var42, (char)(((var77 & 65535) >> 0 | var77 << 16) + 81 + 62 ^ 61));
                                                }
                                                var8.mpx(var36.format(DateTimeFormatter.ofPattern(var49.toString())), null);
                                                var30 = var8;
                                                var12 = var6;
                                                var10001 = new StringBuilder().append(var12);
                                                var42 = 0;
                                                var49 = new StringBuilder("\u1379\u0d39\u0eb9\u0d79\u0af9\ufa38\u09b9\u0ef9");
                                                break;
                                            }
                                            case -1207362867: {
                                                var35 = var10001.append(var45.toString()).toString();
                                                var15 = var4;
                                                var14 = var3;
                                                var13 = var2;
                                                var46 = new StringBuilder();
                                                var55 = 0;
                                                var72 = new StringBuilder("\uefb0\u73b0\u3fb0");
                                                block39: while (true) {
                                                    var16 = 155033614;
                                                    while (true) {
                                                        switch (((var16 - 1677405380 ^ 741701395) - 480591998 ^ 1448838982 ^ 1121214800) + 1459858594) {
                                                            case -815672721: {
                                                                var49 = var72;
                                                                if (var55 < 3) {
                                                                    var103 = var72.charAt(var55);
                                                                    var130 = (var103 & 65532) >> 2;
                                                                    var104 = ((var103 & 65532) >> 2 | var103 << 14) - 20 - 114 + 154;
                                                                    var131 = (((var103 & 65532) >> 2 | var103 << 14) - 20 - 114 + 154 & 65408) >> 7;
                                                                    var103 = (char)(((var130 | var103 << 14) - 20 - 114 + 154 & 65408) >> 7 | ((var103 & 65532) >> 2 | var103 << 14) - 20 - 114 + 154 << 9);
                                                                    var72.setCharAt(var55, (char)(var131 | var104 << 9));
                                                                    ++var55;
                                                                    continue block39;
                                                                }
                                                                var16 = 137026300;
                                                                break;
                                                            }
                                                            case -549155500: {
                                                                var49 = var72;
                                                                if (var55 >= 4) ** GOTO lbl170
                                                                var98 = var72.charAt(var55) + 10;
                                                                var128 = (var98 & 32768) >> 15;
                                                                var99 = (var98 & 32768) >> 15 | var98 << 1;
                                                                var129 = (((var98 & 32768) >> 15 | var98 << 1) & 65528) >> 3;
                                                                var100 = (char)((((var128 | var98 << 1) & 65528) >> 3 | ((var98 & 32768) >> 15 | var98 << 1) << 13) - 174 ^ 97);
                                                                var72.setCharAt(var55, (char)((var129 | var99 << 13) - 174 ^ 97));
                                                                ++var55;
                                                                ** GOTO lbl218
lbl170:
                                                                // 1 sources

                                                                var16 = 1560194560;
                                                                break;
                                                            }
                                                            default: {
                                                                var49 = var72;
                                                                if (var55 >= 4) ** GOTO lbl180
                                                                var92 = var72.charAt(var55);
                                                                var95 = (char)(((((((var92 & 65472) >> 6 | var92 << 10) & 65472) >> 6 | ((var92 & 65472) >> 6 | var92 << 10) << 10) & 64512) >> 10 | ((((var92 & 65472) >> 6 | var92 << 10) & 65472) >> 6 | ((var92 & 65472) >> 6 | var92 << 10) << 10) << 6) - 20 ^ 178);
                                                                var72.setCharAt(var55, (char)(((((((var92 & 65472) >> 6 | var92 << 10) & 65472) >> 6 | ((var92 & 65472) >> 6 | var92 << 10) << 10) & 64512) >> 10 | ((((var92 & 65472) >> 6 | var92 << 10) & 65472) >> 6 | ((var92 & 65472) >> 6 | var92 << 10) << 10) << 6) - 20 ^ 178));
                                                                ++var55;
                                                                ** GOTO lbl216
lbl180:
                                                                // 1 sources

                                                                var16 = 335860470;
                                                            }
                                                        }
                                                        switch (((var16 ^ 553519277) - 924452579 + 260027708 ^ 186946493) + 1072039139 ^ 1519654492) {
                                                            default: {
                                                                var46 = var46.append(var49.toString()).append(var14);
                                                                var55 = 0;
                                                                var72 = new StringBuilder("\u2980\u3700\u2700\u2980");
                                                                break;
                                                            }
                                                            case 277873062: {
                                                                var46 = var46.append(var49.toString()).append(var13);
                                                                var55 = 0;
                                                                var72 = new StringBuilder("\u03b2\u030e\u041a\u03b2");
                                                                ** GOTO lbl218
                                                            }
                                                            case 482216368: {
                                                                var30.ypf(var35, var46.append(var49.toString()).append(var15).toString(), true);
                                                                var7.ym(var8);
                                                                try {
                                                                    var16 = -8334849;
                                                                }
                                                                catch (Exception var18) {
                                                                    var18.printStackTrace();
                                                                    break block34;
                                                                }
                                                                while (true) {
                                                                    switch (((var16 - 2078051894 ^ 938172675 ^ 1947483051) + 1813775223 ^ 2047485209) - 1180954618) {
                                                                        default: {
                                                                            break block34;
                                                                        }
                                                                        case 270092743: {
                                                                            try {
                                                                                var7.po();
                                                                            }
                                                                            catch (Exception var17) {
                                                                                var17.printStackTrace();
                                                                                break block34;
                                                                            }
                                                                            var16 = -242014049;
                                                                            break;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
lbl216:
                                                        // 2 sources

                                                        var16 = 1528803982;
                                                        continue;
lbl218:
                                                        // 2 sources

                                                        var16 = -113484555;
                                                    }
                                                    break;
                                                }
                                            }
                                        }
lbl220:
                                        // 2 sources

                                        var16 = 368695975;
                                    }
                                    break;
                                }
                            }
                            default: {
                                var10001 = var10001.append(var43.toString()).append(var10);
                                var42 = 0;
                                var49 = new StringBuilder("\uc0c9\uc165\uc189\uc195\uc181\uc151\uc19d\uc0c1\uc1a9\uc161\uc155\uc18d");
                            }
                        }
                    }
                    var16 = -1748914881;
                }
                break;
            }
        }
        this.gr(class_2561.method_30163((String)var1));
    }

    public void gr(class_2561 var1) {
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("[TunnelBaseFinder] ");
        class_5250 var2 = class_2561.method_43470((String)"[TunnelBaseFinder] ");
        var2.method_10852(var1);
        this.setEnabled(false);
        this.mc.field_1724.field_3944.method_52781(new class_2661((class_2561)var2));
    }

    public void vw() {
        this.hb = 0;
        this.uaj = 0;
        this.zz = false;
        this.sh = false;
        this.ipl = false;
        this.cpr = 0;
        this.hl = 0;
        this.edk = 0;
        this.sjr = null;
        this.kqx = new HashSet<GridPos>();
    }

    public boolean nr() {
        return this.zz;
    }

    public static native void guard();

    static {
        Loader.init(TunnelBaseFinder.class);
    }
}

