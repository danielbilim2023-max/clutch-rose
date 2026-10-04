/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1802
 *  net.minecraft.class_1923
 *  net.minecraft.class_2246
 *  net.minecraft.class_2248
 *  net.minecraft.class_2338
 *  net.minecraft.class_2561
 *  net.minecraft.class_2818
 *  net.minecraft.class_368
 *  net.minecraft.class_5819
 *  net.minecraft.class_6574
 *  net.minecraft.class_746
 */
package kr;

import dev.krypton.nativ.Loader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kr.ChunkBlockCache;
import kr.ChunkDataEvent;
import kr.EspStyle;
import kr.EventHandler;
import kr.GameJoinEvent;
import kr.KryptonColor;
import kr.Module;
import kr.ModuleCategory;
import kr.ToastBuilder;
import kr.WorldHelper;
import kr.WorldRenderEvent;
import net.minecraft.class_1802;
import net.minecraft.class_1923;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2561;
import net.minecraft.class_2818;
import net.minecraft.class_368;
import net.minecraft.class_5819;
import net.minecraft.class_6574;
import net.minecraft.class_746;

public class ChunkFinder
extends Module {
    public double[] do_;
    public class_6574 tr;
    public ExecutorService hmv;
    public HashSet snf;
    public int tqf;
    public int pcf;
    public volatile boolean rbj;
    public volatile boolean iem;

    private static <T extends Throwable> void sneakyThrow(Throwable t2) throws T {
        throw t2;
    }

    public ChunkFinder() {
        super("", "", -1, ModuleCategory.DONUT);
        StringBuilder var10002 = new StringBuilder("\uc0c8\uca08\ucd48\ucb88\ucac8\ub808\uc188\uca48\ucb88\uc908\uc948\ucc88");
        for (int var10001 = 0; var10001 < 12; ++var10001) {
            char var6 = var10002.charAt(var10001);
            char var9 = (char)((((((var6 & 0xF000) >> 12 | var6 << 4) + 90 - 229 & 0xFC00) >> 10 | ((var6 & 0xF000) >> 12 | var6 << 4) + 90 - 229 << 6) & 0) >> 16 | ((((var6 & 0xF000) >> 12 | var6 << 4) + 90 - 229 & 0xFC00) >> 10 | ((var6 & 0xF000) >> 12 | var6 << 4) + 90 - 229 << 6) << 0);
            var10002.setCharAt(var10001, (char)((((((var6 & 0xF000) >> 12 | var6 << 4) + 90 - 229 & 0xFC00) >> 10 | ((var6 & 0xF000) >> 12 | var6 << 4) + 90 - 229 << 6) & 0) >> 16 | ((((var6 & 0xF000) >> 12 | var6 << 4) + 90 - 229 & 0xFC00) >> 10 | ((var6 & 0xF000) >> 12 | var6 << 4) + 90 - 229 << 6) << 0));
        }
        String var2 = var10002.toString();
        StringBuilder var11 = new StringBuilder("\ufa54\ufb6c\ufb94\ufb44\ufbbc\uf924\ufabc\ufbcc\ufbbc\ufba4\ufb6c\ufb3c\ufb6c\ufb9c\ufbcc\ufbbc\uf924\ufb3c\ufb64\ufbcc\ufb94\ufb7c\ufbbc\uf924\ufb2c\ufbc4\uf924\ufb34\ufb4c\ufb44\ufbb4\ufb9c\ufb3c\ufb7c\uf924\ufb84\ufb4c\ufbd4\ufb4c\ufb84\uf924\uf964\ufa44\ufb9c\ufb94\ufbcc\ufbc4\ufabc\ufa8c\ufaa4\uf924\ufb9c\ufb94\ufb84\ufbec\uf96c");
        for (int var4 = 0; var4 < 56; ++var4) {
            char var16 = var11.charAt(var4);
            int var10006 = (var16 & 0xF000) >> 12;
            int var17 = ((var16 & 0xF000) >> 12 | var16 << 4) - 72 + 120;
            int var24 = (((var16 & 0xF000) >> 12 | var16 << 4) - 72 + 120 & 0xFF80) >> 7;
            var16 = (char)((((var10006 | var16 << 4) - 72 + 120 & 0xFF80) >> 7 | ((var16 & 0xF000) >> 12 | var16 << 4) - 72 + 120 << 9) + 252);
            var11.setCharAt(var4, (char)((var24 | var17 << 9) + 252));
        }
        this.name = var2;
        this.description = var11.toString();
        this.do_ = new double[]{1.0, 0.875, 0.75, 0.625, 0.5, 0.375, 0.25, 0.125};
    }

    @Override
    public native void onEnable();

    @Override
    public void onDisable() {
        if (this.hmv != null && !this.hmv.isShutdown()) {
            this.hmv.shutdownNow();
        }
        this.onDisable();
    }

    public boolean ujo() {
        int var12 = -1586355558;
        var12 = this.mc.field_1687 != null && this.mc.field_1724 != null ? -630889113 : -879526604;
        switch (((var12 ^ 0x197959CA) + 1321337443 + 1287961591 ^ 0x46FBFF6) - 598315729 ^ 0xF1CDC76) {
            case 943681110: {
                ChunkBlockCache var1 = new ChunkBlockCache();
                Iterator var2 = WorldHelper.zo().iterator();
                block16: while (true) {
                    var12 = -1879965730;
                    while (true) {
                        switch (((var12 ^ 0x2651138C) - 650425047 ^ 0x4BDEECC5) - 867650878 - 888506572 ^ 0xE54ECB0) {
                            case -321163726: {
                                return false;
                            }
                        }
                        if (var2.hasNext()) {
                            class_2818 var3 = (class_2818)var2.next();
                            class_1923 var4 = var3.method_12004();
                            int var5 = var4.method_8326();
                            int var6 = var4.method_8328();
                            boolean var7 = true;
                            int var8 = var5;
                            block18: while (true) {
                                var12 = -1498537641;
                                block19: while (true) {
                                    switch ((var12 - 871296138 - 2039222554 ^ 0x76D79F53) + 1483773681 + 2090749919 ^ 0x8CB0258) {
                                        case 1407607737: {
                                            if (var7) {
                                                return true;
                                            }
                                            var12 = -1882537509;
                                            continue block19;
                                        }
                                        default: {
                                            continue block16;
                                        }
                                        case 1815650792: 
                                    }
                                    if (var8 < var5 + 16) {
                                        int var9 = var6;
                                        block20: while (true) {
                                            var12 = 582139729;
                                            block21: while (true) {
                                                switch ((var12 + 1876111068 + 1435283255 + 2109819483 ^ 0x2F17626A) - 6783059 ^ 0x5A7FAF6F) {
                                                    default: {
                                                        if (var9 < var6 + 16) {
                                                            int var10 = 0;
                                                            block22: while (true) {
                                                                var12 = 582580160;
                                                                block23: while (true) {
                                                                    switch ((var12 ^ 0x186D6DE2 ^ 0xB53E6F3) - 1871874619 ^ 0x4C801827 ^ 0x68976248 ^ 0x7D648D4B) {
                                                                        default: {
                                                                            if (var10 < 10) {
                                                                                class_2248 var11 = var1.ux(var8, var10, var9).method_26204();
                                                                                if (var11 != class_2246.field_28888) {
                                                                                    var7 = false;
                                                                                    break block20;
                                                                                }
                                                                                ++var10;
                                                                                continue block22;
                                                                            }
                                                                            var12 = -807609135;
                                                                            continue block23;
                                                                        }
                                                                        case 876362401: 
                                                                    }
                                                                    break;
                                                                }
                                                                break;
                                                            }
                                                            var9 += 4;
                                                            continue block20;
                                                        }
                                                        var12 = 454340986;
                                                        continue block21;
                                                    }
                                                    case 717526080: {
                                                        var8 += 4;
                                                        continue block18;
                                                    }
                                                }
                                                break;
                                            }
                                            break;
                                        }
                                    }
                                    var12 = -1639652890;
                                }
                                break;
                            }
                        }
                        var12 = 32928940;
                    }
                    break;
                }
            }
        }
        return false;
    }

    @EventHandler
    public void aw(GameJoinEvent var1) {
        this.rbj = true;
        this.snf.clear();
    }

    @EventHandler
    public void lg(ChunkDataEvent var1) {
        class_2818 var2 = this.mc.field_1687.method_8497(var1.jn.method_11523(), var1.jn.method_11524());
        this.su(var2);
    }

    @EventHandler
    public void jw(WorldRenderEvent var1) {
        int var13 = 1593240646;
        Iterator var2 = this.snf.iterator();
        block3: while (true) {
            var13 = 1639839014;
            block4: while (true) {
                switch ((var13 + 1247216564 + 873780803 + 1012244590 ^ 0x59837038) - 1520554939 - 1501459698) {
                    default: {
                        if (var2.hasNext()) {
                            class_1923 var3 = (class_1923)var2.next();
                            if (!this.mc.field_1687.method_8393(var3.field_9181, var3.field_9180)) {
                                var2.remove();
                                continue block3;
                            }
                            double var4 = var3.method_8326();
                            double var6 = var3.method_8328();
                            double var8 = var4 + 16.0;
                            double var10 = var6 + 16.0;
                            KryptonColor var12 = new KryptonColor(0, 255, 0, 100);
                            var1.xhi.vqo(var4, 63.0, var6, var8, 63.1f, var10, var12, var12, EspStyle.kg, 0);
                            continue block3;
                        }
                        var13 = -918663983;
                        continue block4;
                    }
                    case 643591777: 
                }
                break;
            }
            break;
        }
    }

    public void izp() {
        if (this.rbj && !this.iem) {
            this.iem = true;
            this.hmv.submit(() -> {
                Throwable var10000;
                block11: {
                    int var2 = -1837666782;
                    try {
                        var2 = -190316834;
                    }
                    catch (Throwable var14) {
                        var10000 = var14;
                        boolean var10001 = false;
                        break block11;
                    }
                    block10: while (true) {
                        switch ((var2 + 1100433658 - 1067376753 + 1978698597 ^ 0x4574CD35 ^ 0x5FBF0FC2) - 2139233299) {
                            case -153545688: {
                                try {
                                    this.oso();
                                }
                                catch (Throwable var13) {
                                    var10000 = var13;
                                    boolean var17 = false;
                                    break block10;
                                }
                                var2 = 1417720466;
                                continue block10;
                            }
                            default: {
                                return;
                            }
                            case 1461733476: {
                                try {
                                    this.iem = false;
                                    this.rbj = false;
                                    this.nox();
                                }
                                catch (Throwable var12) {
                                    var10000 = var12;
                                    boolean var16 = false;
                                    break block10;
                                }
                                var2 = 578645904;
                                continue block10;
                            }
                        }
                        break;
                    }
                }
                Throwable var1 = var10000;
                this.iem = false;
                this.rbj = false;
                this.nox();
                ChunkFinder.sneakyThrow(var1);
            });
        }
    }

    public void nox() {
        int var3 = -407511769;
        Iterator var1 = WorldHelper.zo().iterator();
        block3: while (true) {
            var3 = 1630878097;
            block4: while (true) {
                switch (var3 + 1457635519 + 1187767232 + 1472142730 + 1139730940 + 1123233158 ^ 0x6E36CEAA) {
                    default: {
                        if (var1.hasNext()) {
                            class_2818 var2 = (class_2818)var1.next();
                            this.su(var2);
                            continue block3;
                        }
                        var3 = 133570077;
                        continue block4;
                    }
                    case -361613054: 
                }
                break;
            }
            break;
        }
    }

    public void su(class_2818 var1) {
        int var2 = -1774832974;
        if (!this.iem) {
            var2 = 1940030984;
            block3: while (true) {
                switch ((var2 ^ 0x6CC870E1) + 699960057 + 380680774 + 856816470 + 659942464 - 646937933) {
                    default: {
                        if (this.rbj) {
                            this.izp();
                            return;
                        }
                        var2 = -490757556;
                        continue block3;
                    }
                    case 45711925: 
                }
                break;
            }
            this.hmv.submit(() -> {
                int var14 = -752485521;
                class_1923 var2x = var1.method_12004();
                int var3x = var2x.method_8326();
                int var4 = var2x.method_8328();
                ChunkBlockCache var5 = new ChunkBlockCache();
                int var6 = 0;
                int var7 = var3x;
                block27: while (true) {
                    var14 = -1437171736;
                    block28: while (true) {
                        block45: {
                            int var8;
                            switch (((var14 ^ 0x42DF67E3 ^ 0x9E63C11) + 663422838 ^ 0x3D82302B) + 1450143450 + 752544263) {
                                case -1225001152: {
                                    return;
                                }
                                case -1195215716: {
                                    if (var7 >= var3x + 16) {
                                        var14 = 264300301;
                                        continue block28;
                                    }
                                    var8 = var4;
                                    var14 = -1090459742;
                                    break;
                                }
                                case -732869313: {
                                    if (var6 > 1000) {
                                        return;
                                    }
                                    var14 = -636476431;
                                    continue block28;
                                }
                                default: {
                                    var7 = var3x;
                                    break block45;
                                }
                                case 889022986: {
                                    if (var7 >= var3x + 16) {
                                        var14 = -1382941428;
                                        continue block28;
                                    }
                                    var8 = var4;
                                    var14 = -1921023269;
                                }
                            }
                            block29: while (true) {
                                int var9;
                                switch ((var14 - 1139008594 - 851624282 + 465546037 ^ 0x421EF8CF) - 608513326 ^ 0x2638BA29) {
                                    default: {
                                        ++var7;
                                        continue block27;
                                    }
                                    case 670651039: {
                                        if (var8 >= var4 + 16) {
                                            var14 = -1158326174;
                                            continue block29;
                                        }
                                        var9 = 1;
                                        var14 = 787390547;
                                        break;
                                    }
                                    case 1786378580: {
                                        if (var8 >= var4 + 16) {
                                            var14 = 477170359;
                                            continue block29;
                                        }
                                        var9 = 1;
                                        var14 = -1947003666;
                                        break;
                                    }
                                    case 2037842248: {
                                        ++var7;
                                        break block29;
                                    }
                                }
                                block30: while (true) {
                                    switch ((var14 ^ 0x6EEFFF33) + 1901309149 + 929829922 - 1890070591 - 1864802044 - 1356592720) {
                                        default: {
                                            if (var9 < 7) {
                                                if (var5.ux(var7, var9, var8).method_26204() == class_2246.field_28888) {
                                                    ++var6;
                                                }
                                                var14 = -1641117087;
                                                continue block30;
                                            }
                                            var14 = -1520600725;
                                            continue block30;
                                        }
                                        case 308839681: {
                                            ++var8;
                                            var14 = -1921023269;
                                            continue block29;
                                        }
                                        case 1137148364: {
                                            ++var8;
                                            var14 = -1090459742;
                                            continue block29;
                                        }
                                        case 1563551569: {
                                            if (var9 >= 7) {
                                                var14 = -188975426;
                                                continue block30;
                                            }
                                            class_2248 var10 = var5.ux(var7, var9, var8).method_26204();
                                            var14 = !this.dv(var7, var9, var8) && var10 == class_2246.field_28888 ? -161785478 : 1741270727;
                                            while (true) {
                                                switch ((var14 + 1485976901 + 407908264 ^ 0x6F83E14 ^ 0x1B6C50D5 ^ 0x56159FC7) + 389569503) {
                                                    case -1436139887: {
                                                        ++var9;
                                                        var14 = -1947003666;
                                                        continue block30;
                                                    }
                                                    case 147700586: {
                                                        return;
                                                    }
                                                }
                                                if (this.snf.add(var2x)) {
                                                    StringBuilder var28;
                                                    StringBuilder var10001 = new StringBuilder("\u0001&3,)\u0004',\"#0");
                                                    for (int var10000 = 0; var10000 < 11; ++var10000) {
                                                        int var24 = var10001.charAt(var10000) - 8 + 117;
                                                        char var25 = (char)(((var24 & 0xFFFF) >> 0 | var24 << 16) + 85 - 128);
                                                        var10001.setCharAt(var10000, (char)(((var24 & 0xFFFF) >> 0 | var24 << 16) + 85 - 128));
                                                    }
                                                    ToastBuilder var11 = new ToastBuilder(var10001.toString());
                                                    var11.faw(class_1802.field_8106);
                                                    int var12 = var3x;
                                                    var10001 = new StringBuilder();
                                                    int var27 = 0;
                                                    StringBuilder var29 = new StringBuilder("\u8029\u8058\u8045");
                                                    var14 = 311802404;
                                                    block33: while (true) {
                                                        switch (var14 - 1397484458 + 228171531 - 472098424 + 1441750408 ^ 0x1C36418E ^ 0x33C37AB0) {
                                                            case 693772203: {
                                                                var28 = var29;
                                                                if (var27 < 3) {
                                                                    char var33 = var29.charAt(var27);
                                                                    char var36 = (char)((((((((var33 & 0xFC00) >> 10 | var33 << 6) & 0xC000) >> 14 | ((var33 & 0xFC00) >> 10 | var33 << 6) << 2) & 0xFF80) >> 7 | ((((var33 & 0xFC00) >> 10 | var33 << 6) & 0xC000) >> 14 | ((var33 & 0xFC00) >> 10 | var33 << 6) << 2) << 9) ^ 0xDB) - 48);
                                                                    var29.setCharAt(var27, (char)((((((((var33 & 0xFC00) >> 10 | var33 << 6) & 0xC000) >> 14 | ((var33 & 0xFC00) >> 10 | var33 << 6) << 2) & 0xFF80) >> 7 | ((((var33 & 0xFC00) >> 10 | var33 << 6) & 0xC000) >> 14 | ((var33 & 0xFC00) >> 10 | var33 << 6) << 2) << 9) ^ 0xDB) - 48));
                                                                    ++var27;
                                                                    var14 = 311802404;
                                                                    continue block33;
                                                                }
                                                                var14 = -16975067;
                                                                break;
                                                            }
                                                            default: {
                                                                var28 = var29;
                                                                if (var27 < 4) {
                                                                    var29.setCharAt(var27, (char)(((var29.charAt(var27) - 33 ^ 0x40) - 212 ^ 0x7A) - 22));
                                                                    ++var27;
                                                                    var14 = 624213726;
                                                                    continue block33;
                                                                }
                                                                var14 = -644102609;
                                                            }
                                                        }
                                                        switch ((var14 - 2122838934 + 792064231 - 142145172 ^ 0x47732096 ^ 0x3703670F) + 648726684) {
                                                            case -34795753: {
                                                                var10001 = var10001.append(var28.toString()).append(var12);
                                                                var27 = 0;
                                                                var29 = new StringBuilder("\u0181\u00bf\u00df\u0181");
                                                                var14 = 624213726;
                                                                continue block33;
                                                            }
                                                        }
                                                        break;
                                                    }
                                                    var11.kq(var10001.append(var28.toString()).append(var4).toString());
                                                    this.mc.method_1566().method_1999((class_368)var11.cwc());
                                                    var14 = 1228032416;
                                                    continue;
                                                }
                                                var14 = 1228032416;
                                            }
                                        }
                                        case 1758884038: 
                                    }
                                    ++var9;
                                    var14 = 787390547;
                                }
                                break;
                            }
                        }
                        var14 = 798966398;
                    }
                    break;
                }
            });
            return;
        }
    }

    public void oso() {
        int var9 = -1265790326;
        class_1923 var1 = this.mc.field_1724.method_31476();
        ChunkBlockCache var2 = new ChunkBlockCache();
        int var3 = 16;
        ArrayList<class_2338> var4 = new ArrayList<class_2338>();
        int var5 = var1.method_8326();
        block16: while (true) {
            var9 = -507900236;
            block17: while (true) {
                switch (var9 - 652666763 - 64731061 + 1705703068 - 1310104052 + 871505283 ^ 0x73C6FFFE) {
                    case -1805819088: {
                        if (var4.size() < 20) {
                            this.mc.execute(() -> {
                                int var1x = -2102480647;
                                var1x = this.mc.field_1724 == null && this.mc.field_1687 == null ? 1138198224 : -138828414;
                                while (true) {
                                    switch (var1x - 1181545697 + 1702938833 - 793172769 + 891823884 - 1278627460 ^ 0x69B97A7C) {
                                        default: {
                                            class_746 var10000 = this.mc.field_1724;
                                            StringBuilder var10002 = new StringBuilder("\u10a1\u12c1\u1331\u1221\u0dd1\u1311\u12c1\u0dd1\u1211\u1261\u1231\u1231\u1221\u12f1\u1221\u12b1\u1311\u0dd1\u1201\u1251\u1321\u12b1\u1281");
                                            for (int var10001 = 0; var10001 < 23; ++var10001) {
                                                int var5x = var10002.charAt(var10001) + 239;
                                                char var6x = (char)(((var5x & 0xFFF0) >> 4 | var5x << 12) - 202 - 227 + 225);
                                                var10002.setCharAt(var10001, (char)(((var5x & 0xFFF0) >> 4 | var5x << 12) - 202 - 227 + 225));
                                            }
                                            var10000.method_7353(class_2561.method_30163((String)var10002.toString()), false);
                                            this.setEnabled(false);
                                            break;
                                        }
                                        case 835401144: {
                                            return;
                                        }
                                        case 1966023259: {
                                            this.setEnabled(false);
                                        }
                                    }
                                    var1x = 2142469741;
                                }
                            });
                            return;
                        }
                        var9 = 1267103619;
                        continue block17;
                    }
                    default: {
                        boolean var10 = true;
                        Iterator var11 = var4.iterator();
                        block18: while (true) {
                            var9 = -1338050945;
                            block19: while (true) {
                                switch (((var9 + 2091988759 ^ 0x3C51264B) - 338827015 ^ 0x2E2FF9C5) - 2016389327 - 682229678) {
                                    default: {
                                        this.mc.execute(() -> {
                                            class_746 var10000 = this.mc.field_1724;
                                            StringBuilder var10002 = new StringBuilder("\u0142\u0178\u0174\u0161\u0172\u016b\u016c\u016d\u0176\u012d\u012d\u012d");
                                            for (int var10001 = 0; var10001 < 12; ++var10001) {
                                                int var3x = (var10002.charAt(var10001) ^ 0x1F) - 135 ^ 0x85;
                                                int var10005 = (var3x & 0xFF80) >> 7;
                                                int var4x = (var3x & 0xFF80) >> 7 | var3x << 9;
                                                int var8x = (((var3x & 0xFF80) >> 7 | var3x << 9) & 0xFE00) >> 9;
                                                char var5x = (char)(((var10005 | var3x << 9) & 0xFE00) >> 9 | ((var3x & 0xFF80) >> 7 | var3x << 9) << 7);
                                                var10002.setCharAt(var10001, (char)(var8x | var4x << 7));
                                            }
                                            var10000.method_7353(class_2561.method_30163((String)var10002.toString()), true);
                                        });
                                        break;
                                    }
                                    case -1502132918: {
                                        this.qib(var4, var1, var3);
                                        return;
                                    }
                                    case -1298984361: {
                                        if (var10) {
                                            this.tqf = 0;
                                            this.pcf = 0;
                                            return;
                                        }
                                        var9 = -1917566966;
                                        continue block19;
                                    }
                                    case 828859542: {
                                        if (var11.hasNext()) {
                                            class_2338 var12 = (class_2338)var11.next();
                                            if (this.mro(var12.method_10263(), var12.method_10264(), var12.method_10260())) continue block18;
                                            var10 = false;
                                        }
                                        var9 = 812860732;
                                        continue block19;
                                    }
                                    case 1800674089: {
                                        if (this.mc.field_1724 == null && this.mc.field_1687 == null) break;
                                        var9 = -970684577;
                                        continue block19;
                                    }
                                }
                                var9 = -986786261;
                            }
                            break;
                        }
                    }
                    case 1908086369: 
                }
                if (var5 < var1.method_8326() + var3) {
                    int var6 = var1.method_8328();
                    block20: while (true) {
                        var9 = 862145002;
                        while (true) {
                            switch (((var9 - 118156129 - 1188572595 ^ 0x65DF5061) + 564752088 ^ 0x276B9E21) - 1629760187) {
                                case 193140532: {
                                    ++var5;
                                    continue block16;
                                }
                            }
                            if (var6 < var1.method_8328() + var3) {
                                int var7 = 7;
                                block22: while (true) {
                                    var9 = -1367246321;
                                    block23: while (true) {
                                        switch (var9 - 1884126314 - 666922015 - 1558769438 - 672178922 + 1555128109 - 764803866) {
                                            case -1063951471: {
                                                if (var7 >= 1) {
                                                    class_2248 var8 = var2.ux(var5, var7, var6).method_26204();
                                                    if (var8 == class_2246.field_28888) {
                                                        var4.add(new class_2338(var5, var7, var6));
                                                    }
                                                    --var7;
                                                    continue block22;
                                                }
                                                var9 = -158398084;
                                                continue block23;
                                            }
                                        }
                                        break;
                                    }
                                    break;
                                }
                                ++var6;
                                continue block20;
                            }
                            var9 = -1646315093;
                        }
                        break;
                    }
                }
                var9 = -958938653;
            }
            break;
        }
    }

    public void qib(ArrayList var1, class_1923 var2, int var3) {
        int var4 = 280000;
        int var5 = -var4;
        int var7 = var4 - var5;
        int var8 = var7 / var3 + 1;
        long var9 = (long)var8 * (long)var8;
        AtomicLong var11 = new AtomicLong(0L);
        AtomicBoolean var12 = new AtomicBoolean(false);
        int var13 = Runtime.getRuntime().availableProcessors();
        ExecutorService var14 = Executors.newFixedThreadPool(var13);
        long var15 = System.currentTimeMillis();
        Thread var17 = new Thread(() -> {
            try {
                while (!var12.get() && !Thread.currentThread().isInterrupted()) {
                    Thread.sleep(3000L);
                    long var7x = var11.get();
                    long var9x = System.currentTimeMillis() - var15;
                    long var11x = var7x * 1000L / Math.max(var9x, 1L);
                    long var13x = (var9 - var7x) / Math.max(var11x, 1L);
                    this.mc.execute(() -> {
                        if (this.mc.field_1724 == null && this.mc.field_1687 == null) {
                            this.setEnabled(false);
                        } else {
                            this.mc.field_1724.method_7353(class_2561.method_30163((String)String.format("ETA: %,ds", var13x)), true);
                        }
                    });
                }
            }
            catch (InterruptedException var15x) {
                Thread.currentThread().interrupt();
            }
        });
        var17.start();
        ArrayList<CompletableFuture<Void>> var18 = new ArrayList<CompletableFuture<Void>>();
        int var19 = var8 / var13;
        int var20 = var8 % var13;
        for (int var21 = 0; var21 < var13; ++var21) {
            int var22 = var21 * var19 + Math.min(var21, var20);
            int var23 = var22 + var19 + (var21 < var20 ? 1 : 0);
            CompletableFuture<Void> var24 = CompletableFuture.runAsync(() -> {
                block0: for (int var12x = var22; var12x < var23 && !var12.get(); ++var12x) {
                    int var13x = var5 + var12x * var3;
                    for (int var14x = 0; var14x < var8 && !var12.get(); ++var14x) {
                        int var15x = var5 + var14x * var3;
                        var11.incrementAndGet();
                        boolean var16 = true;
                        for (Object var18xo : var1) {
                            class_2338 var18x = (class_2338)var18xo;
                            int var19x = var18x.method_10263() - var2.method_8326();
                            int var20x = var18x.method_10260() - var2.method_8328();
                            int var21x = var13x + var19x;
                            int var22x = var15x + var20x;
                            int var23x = var18x.method_10264();
                            if (this.mro(var21x, var23x, var22x)) continue;
                            var16 = false;
                            break;
                        }
                        if (!var16) continue;
                        var12.set(true);
                        int var24x = var13x - var2.method_8326();
                        int var25x = var15x - var2.method_8328();
                        this.tqf = var24x;
                        this.pcf = var25x;
                        long var26 = System.currentTimeMillis() - var15;
                        this.mc.execute(() -> {
                            if (this.mc.field_1724 != null || this.mc.field_1687 != null) {
                                this.mc.field_1724.method_7353(class_2561.method_30163((String)("Finished in (" + var26 / 1000L + "s)")), false);
                            }
                        });
                        continue block0;
                    }
                }
            }, var14);
            var18.add(var24);
        }
        try {
            CompletableFuture.allOf(var18.toArray(new CompletableFuture[0])).join();
        }
        catch (Exception exception) {
            // empty catch block
        }
        var17.interrupt();
        var14.shutdown();
        if (!var12.get()) {
            this.mc.execute(() -> {
                if (this.mc.field_1724 != null || this.mc.field_1687 != null) {
                    this.mc.field_1724.method_7353(class_2561.method_30163((String)"No offset found. Try different location."), false);
                }
            });
        }
    }

    public boolean mro(int var1, int var2, int var3) {
        int var7 = 186443899;
        if (var2 >= 8) {
            return false;
        }
        var7 = -2019858194;
        while (true) {
            switch (((var7 - 742050781 ^ 0x57A4251 ^ 0x65AADC3A) + 1948087461 ^ 0x32E33356) - 1402192086) {
                default: {
                    double var4 = this.do_[var2];
                    class_5819 var6 = this.tr.method_38418(var1, var2, var3);
                    return (double)var6.method_43057() < var4;
                }
                case 1234864755: 
            }
            if (var2 <= 0) {
                return true;
            }
            var7 = 693493467;
        }
    }

    public boolean dv(int var1, int var2, int var3) {
        int var7 = 530032979;
        if (var2 >= 8) {
            return false;
        }
        var7 = 478118365;
        block3: while (true) {
            switch (var7 - 998403362 + 509455201 + 712820412 - 864824210 + 596127919 ^ 0x7CCDD49B) {
                default: {
                    if (var2 <= 0) {
                        return true;
                    }
                    var7 = 280543914;
                    continue block3;
                }
                case 1925257305: 
            }
            break;
        }
        double var4 = this.do_[var2];
        class_5819 var6 = this.tr.method_38418(var1 + this.tqf, var2, var3 + this.pcf);
        return (double)var6.method_43057() < var4;
    }

    public static native void guard();

    public void ard() {
        int var2_1 = -1837666782;
        try {
            var2_1 = -190316834;
        }
        catch (Throwable var1_2) {
            this.iem = false;
            this.rbj = false;
            this.nox();
            throw var1_2;
        }
        boolean first_ard = true;
        block6: while (true) {
            if (!first_ard) {
                var2_1 = 578645904;
            }
            first_ard = false;
            block7: while (true) {
                switch ((var2_1 + 1100433658 - 1067376753 + 1978698597 ^ 0x4574CD35 ^ 0x5FBF0FC2) - 2139233299) {
                    case 1461733476: {
                        this.iem = false;
                        this.rbj = false;
                        this.nox();
                        continue block6;
                    }
                    case -153545688: {
                        this.oso();
                        var2_1 = 1417720466;
                        continue block7;
                    }
                }
                break;
            }
            break;
        }
    }

    public void fcyp() {
        class_746 object = this.mc.field_1724;
        StringBuilder stringBuilder = new StringBuilder("\u0142\u0178\u0174\u0161\u0172\u016b\u016c\u016d\u0176\u012d\u012d\u012d");
        for (int n2 = 0; n2 < 12; ++n2) {
            int n3 = (stringBuilder.charAt(n2) ^ 0x1F) - 135 ^ 0x85;
            int n4 = (n3 & 0xFF80) >> 7 | n3 << 9;
            stringBuilder.setCharAt(n2, (char)((n4 & 0xFE00) >> 9 | n4 << 7));
        }
        object.method_7353(class_2561.method_30163((String)stringBuilder.toString()), true);
    }

    public void mgj() {
        int var1_1 = -2102480647;
        var1_1 = this.mc.field_1724 != null || this.mc.field_1687 != null ? -138828414 : 1138198224;
        block4: while (true) {
            switch (var1_1 - 1181545697 + 1702938833 - 793172769 + 891823884 - 1278627460 ^ 0x69B97A7C) {
                default: {
                    class_746 v0 = this.mc.field_1724;
                    StringBuilder v1 = new StringBuilder("\u1121\u12c1\u1331\u1221\u0dd1\u1311\u12c1\u0dd1\u1211\u1261\u1231\u1231\u1221\u12f1\u1221\u12b1\u1311\u0dd1\u1201\u1251\u1321\u12b1\u1281");
                    for (int v2 = 0; v2 < 23; ++v2) {
                        int v3 = v1.charAt(v2) + 239;
                        v1.setCharAt(v2, (char)(((v3 & 0xFFF0) >> 4 | v3 << 12) - 202 - 227 + 225));
                    }
                    v0.method_7353(class_2561.method_30163((String)v1.toString()), false);
                    this.setEnabled(false);
                    var1_1 = 2142469741;
                    continue block4;
                }
                case 1966023259: {
                    this.setEnabled(false);
                    var1_1 = 2142469741;
                    continue block4;
                }
                case 835401144: 
            }
            break;
        }
    }

    public void ygh(class_2818 var1_1) {
        class_1923 l2 = var1_1.method_12004();
        int l3 = l2.method_8326();
        int l4 = l2.method_8328();
        ChunkBlockCache l5 = new ChunkBlockCache();
        int l6 = 0;
        int l7 = l3;
        int l14 = -1437171736;
        int l8 = l4;
        int l9 = 0;
        class_2248 l10 = null;
        ToastBuilder l11 = null;
        int l12 = 0;
        boolean l13 = false;
        StringBuilder sbDec = new StringBuilder();
        StringBuilder sbAcc = new StringBuilder();
        int idxD = 0;
        l14 = -1437171736;
        boolean go19 = false;
        boolean go335 = false;
        boolean go602 = false;
        boolean go937 = false;
        boolean go1008 = false;
        boolean go1196 = false;
        go1008 = true;
        block28: while (true) {
            if (go19) {
                go19 = false;
                switch ((l14 ^ 0x6EEFFF33) + 1901309149 + 929829922 - 1890070591 - 1864802044 - 1356592720) {
                    case -1206494508: {
                        if (l9 >= 7) {
                            l14 = -1520600725;
                            go19 = true;
                            continue block28;
                        }
                        ++l9;
                        go19 = true;
                        continue block28;
                    }
                    case 308839681: {
                        ++l8;
                        l14 = -1921023269;
                        go1196 = true;
                        continue block28;
                    }
                    case 1137148364: {
                        ++l8;
                        l14 = -1090459742;
                        go1196 = true;
                        continue block28;
                    }
                    case 1563551569: {
                        if (l9 >= 7) {
                            l14 = -592572290;
                            go19 = true;
                            continue block28;
                        }
                        if (this.dv(l7, l9, l8)) {
                            l14 = 1741270727;
                            go602 = true;
                            continue block28;
                        }
                        l10 = l5.ux(l7, l9, l8).method_26204();
                        if (l10 == class_2246.field_28888) {
                            l14 = -161785478;
                            go602 = true;
                            continue block28;
                        }
                        l14 = 1741270727;
                        go602 = true;
                        continue block28;
                    }
                    case 1758884038: {
                        ++l9;
                        l14 = 1290773075;
                        go19 = true;
                        continue block28;
                    }
                }
                continue;
            }
            if (go335) {
                go335 = false;
                switch (l14 - 1397484458 + 228171531 - 472098424 + 1441750408 ^ 0x1C36418E ^ 0x33C37AB0) {
                    case 693772203: {
                        if (idxD >= 3) {
                            l14 = -16975067;
                            go937 = true;
                            continue block28;
                        }
                        sbDec.setCharAt(++idxD, '\u0000');
                        go335 = true;
                        continue block28;
                    }
                }
                if (idxD >= 4) {
                    l14 = -644102609;
                    go937 = true;
                    continue;
                }
                sbDec.setCharAt(++idxD, '\u0000');
                go335 = true;
                continue;
            }
            if (go602) {
                go602 = false;
                switch ((l14 + 1485976901 + 407908264 ^ 0x6F83E14 ^ 0x1B6C50D5 ^ 0x56159FC7) + 389569503) {
                    case -1436139887: {
                        ++l9;
                        l14 = -1947003666;
                        go19 = true;
                        continue block28;
                    }
                    case 147700586: {
                        return;
                    }
                }
                if (this.snf.add(l2)) {
                    l14 = 1228032416;
                    go602 = true;
                    continue;
                }
                l14 = 1228032416;
                go602 = true;
                continue;
            }
            if (go937) {
                go937 = false;
                switch ((l14 - 2122838934 + 792064231 - 142145172 ^ 0x47732096 ^ 0x3703670F) + 648726684) {
                    case -34795753: {
                        l11.kq(sbAcc.append(sbDec.toString()).append(l12).toString());
                        this.mc.method_1566().method_1999((class_368)l11.cwc());
                        l14 = 1228032416;
                        go602 = true;
                        continue block28;
                    }
                }
                sbAcc.append(sbDec.toString()).append(l12);
                l14 = 624213726;
                go335 = true;
                continue;
            }
            if (go1008) {
                go1008 = false;
                switch (((l14 ^ 0x42DF67E3 ^ 0x9E63C11) + 663422838 ^ 0x3D82302B) + 1450143450 + 752544263) {
                    case -1225001152: {
                        return;
                    }
                    case -1195215716: {
                        if (l7 >= l3 + 16) {
                            l14 = -636476431;
                            go1008 = true;
                            continue block28;
                        }
                        l8 = l4;
                        l14 = -1090459742;
                        go1196 = true;
                        continue block28;
                    }
                    case -732869313: {
                        if (l6 > 1000) {
                            return;
                        }
                        ++l6;
                        go1008 = true;
                        continue block28;
                    }
                    case 142649395: {
                        l7 = l3;
                        l14 = 798966398;
                        go1008 = true;
                        continue block28;
                    }
                }
                if (l7 >= l3 + 16) {
                    l14 = -1382941428;
                    go1008 = true;
                    continue;
                }
                l8 = l4;
                l14 = -1090459742;
                go1196 = true;
                continue;
            }
            if (!go1196) break;
            go1196 = false;
            switch ((l14 - 1139008594 - 851624282 + 465546037 ^ 0x421EF8CF) - 608513326 ^ 0x2638BA29) {
                case -604779041: {
                    ++l7;
                    l14 = -1437171736;
                    go1008 = true;
                    continue block28;
                }
                case 670651039: {
                    if (l8 >= l4 + 16) {
                        l14 = -1158326174;
                        go1196 = true;
                        continue block28;
                    }
                    l9 = 1;
                    l14 = 1290773075;
                    go19 = true;
                    continue block28;
                }
                case 1786378580: {
                    if (l8 >= l4 + 16) {
                        l14 = 477170359;
                        go1196 = true;
                        continue block28;
                    }
                    l14 = -752485521;
                    l2 = var1_1.method_12004();
                    l3 = l2.method_8326();
                    l4 = l2.method_8328();
                    l5 = new ChunkBlockCache();
                    l6 = 0;
                    l7 = l3;
                    l14 = -1437171736;
                    go1008 = true;
                    continue block28;
                }
            }
            ++l7;
            l14 = 798966398;
            go1008 = true;
        }
    }

    static {
        Loader.init(ChunkFinder.class);
    }
}

