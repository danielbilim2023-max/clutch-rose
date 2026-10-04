/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1923
 *  net.minecraft.class_2246
 *  net.minecraft.class_2338
 *  net.minecraft.class_2338$class_2339
 *  net.minecraft.class_2818
 *  net.minecraft.class_2826
 */
package kr;

import dev.krypton.nativ.Loader;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.Predicate;
import kr.ChunkDataEvent;
import kr.EventHandler;
import kr.GameJoinEvent;
import kr.KryptonColor;
import kr.Module;
import kr.ModuleCategory;
import kr.Notifications;
import kr.WorldRenderEvent;
import kr.WorldTickEvent;
import net.minecraft.class_1923;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2818;
import net.minecraft.class_2826;

public class PlayerChunks
extends Module {
    public static int vx = 9;
    public static int uza = 16;
    public static int njd = 100;
    public static int lnk = 64;
    public static int mwd = 20;
    public Set<class_1923> sbs;
    public Set<class_1923> sa;
    public Set<class_1923> vzi;
    public Queue fht;

    public PlayerChunks() {
        super("Player Chunks", "Finds chunks where player is.", -1, ModuleCategory.DONUT);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Player Chunks");
        String var2 = "Player Chunks";
        boolean var4 = false;
        StringBuilder var11 = new StringBuilder("Finds chunks where player is.");
        this.sbs = ConcurrentHashMap.newKeySet();
        this.sa = ConcurrentHashMap.newKeySet();
        this.vzi = ConcurrentHashMap.newKeySet();
        this.fht = new ConcurrentLinkedQueue();
    }

    @Override
    public native void onEnable();

    @Override
    public void onDisable() {
        this.sbs.clear();
        this.sa.clear();
        this.vzi.clear();
        this.fht.clear();
        super.onDisable();
    }

    @EventHandler
    public void aw(GameJoinEvent var1) {
        this.sbs.clear();
        this.sa.clear();
        this.vzi.clear();
        this.fht.clear();
    }

    @EventHandler
    public void gfr(ChunkDataEvent var1) {
        this.fht.add(new long[]{var1.jn.method_11523(), var1.jn.method_11524(), 0L});
    }

    @EventHandler
    public void gd(WorldTickEvent var1) {
        int var9 = 1351931821;
        var9 = this.mc.field_1687 != null && this.mc.field_1724 != null ? 138659397 : 646170826;
        switch ((var9 - 1704883155 - 984960 ^ 0x3199AAFB) - 1566047234 + 1445929916 + 659175258) {
            default: {
                int var2 = 0;
                int var3 = this.fht.size();
                block9: while (true) {
                    var9 = -1488132339;
                    block10: while (true) {
                        switch ((var9 + 769162549 + 967739193 + 1464596993 + 284751691 ^ 0x759BBAF8) - 2127734812) {
                            default: {
                                long[] var4;
                                if (var2++ < var3 && (var4 = (long[])this.fht.poll()) != null) {
                                    int var5 = (int)var4[0];
                                    int var6 = (int)var4[1];
                                    int var7 = (int)var4[2];
                                    class_2818 var8 = this.mc.field_1687.method_2935().method_21730(var5, var6);
                                    var9 = var8 != null && !var8.method_12223() ? -1963278477 : -43137746;
                                    switch ((var9 + 1383745100 ^ 0x260993D8) - 878062532 - 1121076126 + 1442140564 - 1579821005) {
                                        default: {
                                            if (var7 >= 20) continue block9;
                                            this.fht.add(new long[]{var5, var6, var7 + 1});
                                            continue block9;
                                        }
                                        case 2082427084: 
                                    }
                                    this.tgu(var8);
                                    continue block9;
                                }
                                var9 = 2007096103;
                                continue block10;
                            }
                            case -1272724995: 
                        }
                        break;
                    }
                    break;
                }
                this.sbs.removeIf(var1x -> {
                    int var3x = 1482451172;
                    class_2818 var2x = this.mc.field_1687.method_2935().method_21730(var1x.field_9181, var1x.field_9180);
                    var3x = var2x != null && !var2x.method_12223() ? -616695098 : 75085853;
                    return switch ((var3x + 1431606523 - 1212672536 - 759568128 - 2114239688 ^ 0x5BB17ABE) + 735867110) {
                        default -> false;
                        case 1768384108 -> true;
                    };
                });
                this.sa.removeIf(var1x -> {
                    int var3x = 1482451172;
                    class_2818 var2x = this.mc.field_1687.method_2935().method_21730(var1x.field_9181, var1x.field_9180);
                    var3x = var2x != null && !var2x.method_12223() ? -616695098 : 75085853;
                    return switch ((var3x + 1431606523 - 1212672536 - 759568128 - 2114239688 ^ 0x5BB17ABE) + 735867110) {
                        default -> false;
                        case 1768384108 -> true;
                    };
                });
                this.vzi.removeIf(var1x -> {
                    int var3x = 1482451172;
                    class_2818 var2x = this.mc.field_1687.method_2935().method_21730(var1x.field_9181, var1x.field_9180);
                    var3x = var2x != null && !var2x.method_12223() ? -616695098 : 75085853;
                    return switch ((var3x + 1431606523 - 1212672536 - 759568128 - 2114239688 ^ 0x5BB17ABE) + 735867110) {
                        default -> false;
                        case 1768384108 -> true;
                    };
                });
                return;
            }
            case 292636320: 
        }
    }

    /*
     * Unable to fully structure code
     */
    public void tgu(class_2818 var1) {
        block37: {
            var12 = 1035782640;
            var2 = var1.method_12004();
            if (this.vzi.contains(var2)) break block37;
            var3 = this.mc.field_1724.method_31476().field_9181;
            var4 = this.mc.field_1724.method_31476().field_9180;
            if (Math.max(Math.abs(var2.field_9181 - var3), Math.abs(var2.field_9180 - var4)) <= 9) break block37;
            this.vzi.add(var2);
            var5 = this.rm(var1);
            if (var5.isEmpty()) break block37;
            var12 = -957405923;
            block21: while (true) {
                switch ((var12 + 1981254065 - 709582353 - 231733372 ^ 551192556) + 939438001 + 1142026753) {
                    case -1606254241: {
                        if (!this.siz(var1)) {
                            var12 = 1786851287;
                            continue block21;
                        }
                        if (!this.sbs.add(var2)) ** GOTO lbl95
                        var13 = 18;
                        var14 = false;
                        var15 = this.sbs.iterator();
                        block22: while (true) {
                            var12 = -1910990986;
                            block23: while (true) {
                                switch ((var12 - 1224750794 - 1858289894 - 1114340897 ^ 1733200746 ^ 91913333) - 1144609123) {
                                    case -1381761705: {
                                        if (var15.hasNext()) {
                                            var9 = var15.next();
                                            if (var9.equals((Object)var2)) continue block22;
                                            var12 = 1446111146;
                                            block24: while (true) {
                                                switch ((var12 + 388887991 ^ 968362634 ^ 1344464662) + 1463475643 - 190246506 + 809843966) {
                                                    default: {
                                                        if (Math.max(Math.abs(var9.field_9181 - var2.field_9181), Math.abs(var9.field_9180 - var2.field_9180)) <= var13) {
                                                            var14 = true;
                                                            break block24;
                                                        }
                                                        var12 = -1089633568;
                                                        continue block24;
                                                    }
                                                    case 1003143514: {
                                                        continue block22;
                                                    }
                                                }
                                                break;
                                            }
                                        }
                                        var12 = -882451408;
                                        continue block23;
                                    }
                                }
                                break;
                            }
                            break;
                        }
                        if (var14) ** GOTO lbl95
                        var10001 = new StringBuilder("\u40c4\ub0c4\u84c4\ue4c4\u94c4\uc8c4\u80c3\u0cc4\ua0c4\ud4c4\ub8c4\uacc4\u80c3\u18c4\ua4c4\ub8c4\u90c4\u94c4\uc8c4");
                        for (var10000 = 0; var10000 < 19; ++var10000) {
                            var26 = var10001.charAt(var10000) + 99 - 241 - 53;
                            var10004 = (var26 & 63488) >> 11;
                            var27 = (var26 & 63488) >> 11 | var26 << 5;
                            var36 = (((var26 & 63488) >> 11 | var26 << 5) & 32768) >> 15;
                            var28 = (char)(((var10004 | var26 << 5) & 32768) >> 15 | ((var26 & 63488) >> 11 | var26 << 5) << 1);
                            var10001.setCharAt(var10000, (char)(var36 | var27 << 1));
                        }
                        var23 = var10001.toString();
                        var10 = var11 = var2.field_9180 * 16 + 8;
                        var10001 = new StringBuilder();
                        var30 = 0;
                        var33 = new StringBuilder("\ucf00\uad00\ub700");
                        block26: while (true) {
                            var12 = -1267043358;
                            while (true) {
                                switch ((var12 - 865099040 + 859293825 ^ 319265298) - 616944845 + 1236719101 + 1919766931) {
                                    default: {
                                        var31 = var33;
                                        if (var30 < 3) {
                                            var43 = var33.charAt(var30);
                                            var46 = (char)(((((((var43 & 65520) >> 4 | var43 << 12) & 65504) >> 5 | ((var43 & 65520) >> 4 | var43 << 12) << 11) & 32768) >> 15 | ((((var43 & 65520) >> 4 | var43 << 12) & 65504) >> 5 | ((var43 & 65520) >> 4 | var43 << 12) << 11) << 1) ^ 191 ^ 40);
                                            var33.setCharAt(var30, (char)(((((((var43 & 65520) >> 4 | var43 << 12) & 65504) >> 5 | ((var43 & 65520) >> 4 | var43 << 12) << 11) & 32768) >> 15 | ((((var43 & 65520) >> 4 | var43 << 12) & 65504) >> 5 | ((var43 & 65520) >> 4 | var43 << 12) << 11) << 1) ^ 191 ^ 40));
                                            ++var30;
                                            continue block26;
                                        }
                                        var12 = 56683639;
                                        break;
                                    }
                                    case 1923122628: {
                                        var31 = var33;
                                        if (var30 >= 4) ** GOTO lbl83
                                        var38 = var33.charAt(var30) ^ 34;
                                        var10006 = (var38 & 61440) >> 12;
                                        var39 = ((var38 & 61440) >> 12 | var38 << 4) + 127;
                                        var52 = (((var38 & 61440) >> 12 | var38 << 4) + 127 & 65520) >> 4;
                                        var40 = (char)((((var10006 | var38 << 4) + 127 & 65520) >> 4 | ((var38 & 61440) >> 12 | var38 << 4) + 127 << 12) - 16);
                                        var33.setCharAt(var30, (char)((var52 | var39 << 12) - 16));
                                        ++var30;
                                        ** GOTO lbl93
lbl83:
                                        // 1 sources

                                        var12 = -1573635219;
                                    }
                                }
                                switch ((var12 - 1518852601 + 2012574930 ^ 87319059) + 391488689 + 816220942 ^ 2062760075) {
                                    case 386149769: {
                                        var10001 = var10001.append(var31.toString()).append(var10);
                                        var30 = 0;
                                        var33 = new StringBuilder("\u100a\u1040\u1060\u100a");
                                        break;
                                    }
                                    default: {
                                        Notifications.lyi(var23, var10001.append(var31.toString()).append(var11).toString());
                                        break block26;
                                    }
                                }
lbl93:
                                // 2 sources

                                var12 = -929153614;
                            }
                            break;
                        }
lbl95:
                        // 3 sources

                        var12 = 88719512;
                        continue block21;
                    }
                    default: {
                        var6 = false;
                        var7 = var5.iterator();
                        block28: while (true) {
                            var12 = -787703959;
                            block29: while (true) {
                                switch ((var12 + 1785456156 + 127690890 - 1437101275 ^ 1235444615) - 462516978 - 157955236) {
                                    case -688348771: {
                                        if (!var6) {
                                            return;
                                        }
                                        var12 = 199200977;
                                        continue block29;
                                    }
                                    case 1017145733: {
                                        this.sa.add(var2);
                                        return;
                                    }
                                }
                                if (var7.hasNext()) {
                                    var8 = (Integer)var7.next();
                                    if (this.xpi(var1, var8) < 100) continue block28;
                                    var6 = true;
                                }
                                var12 = -1778956055;
                            }
                            break;
                        }
                    }
                    case -542108158: {
                        this.sa.removeIf((Predicate<class_1923>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$tgu$0(net.minecraft.class_1923 net.minecraft.class_1923 ), (Lnet/minecraft/class_1923;)Z)((class_1923)var2));
                        return;
                    }
                    case 79201993: 
                }
                if (this.uts(var2)) {
                    return;
                }
                var12 = 70485563;
            }
        }
    }

    public boolean uts(class_1923 var1) {
        int var6 = 2091375138;
        int var2 = -1;
        block9: while (true) {
            var6 = -704972610;
            while (true) {
                switch (((var6 ^ 0x3AE4C8CF) - 1387253654 ^ 0x6B5AF198) - 1446387357 + 1248935859 + 1343398205) {
                    default: {
                        return false;
                    }
                    case 998396822: 
                }
                if (var2 <= 1) {
                    int var3 = -1;
                    block11: while (true) {
                        var6 = 1863073236;
                        block12: while (true) {
                            switch (var6 + 341213057 - 795985172 - 1957464351 - 1641751522 - 284567611 - 627078796) {
                                case 1192406137: {
                                    if (var3 <= 1) {
                                        class_1923 var4 = new class_1923(var1.field_9181 + var2, var1.field_9180 + var3);
                                        if (this.sbs.contains(var4)) {
                                            return true;
                                        }
                                        class_2818 var5 = this.mc.field_1687.method_2935().method_21730(var4.field_9181, var4.field_9180);
                                        var6 = var5 != null ? (var5.method_12223() ? 631696290 : 733050425) : 631696290;
                                        while (true) {
                                            switch ((var6 - 293505719 - 389817258 + 1776516131 ^ 0x15348431) + 1414580960 + 863303214) {
                                                default: {
                                                    ++var3;
                                                    continue block11;
                                                }
                                                case 28608728: 
                                            }
                                            if (this.siz(var5)) {
                                                return true;
                                            }
                                            var6 = 631696290;
                                        }
                                    }
                                    var6 = -1957165457;
                                    continue block12;
                                }
                            }
                            break;
                        }
                        break;
                    }
                    ++var2;
                    continue block9;
                }
                var6 = -455675148;
            }
            break;
        }
    }

    public List rm(class_2818 var1) {
        int var7 = 1717400715;
        ArrayList<Integer> var2 = new ArrayList<Integer>();
        class_2826[] var3 = var1.method_12006();
        int var4 = 0;
        block6: while (true) {
            var7 = -1090445765;
            block7: while (true) {
                switch (var7 - 1193967131 - 217207827 + 1918600912 + 1050955595 + 1773832007 ^ 0x23CF7A30) {
                    default: {
                        if (var4 < var3.length) {
                            class_2826 var5 = var3[var4];
                            var7 = var5 != null ? (var5.method_38292() ? 730628253 : -325263099) : 730628253;
                            while (true) {
                                switch ((var7 + 1903447779 + 476249206 - 624339414 ^ 0x11CDB93A) - 542565410 + 1095571873) {
                                    default: {
                                        ++var4;
                                        continue block6;
                                    }
                                    case 1709601073: 
                                }
                                int var6 = var1.method_31607() + var4 * 16;
                                if (var6 + 15 >= 16 && var5.method_19523(var0 -> var0.method_26204() == class_2246.field_27160)) {
                                    var2.add(var4);
                                }
                                var7 = 730628253;
                            }
                        }
                        var7 = 1502830415;
                        continue block7;
                    }
                    case 67080371: 
                }
                break;
            }
            break;
        }
        return var2;
    }

    public boolean siz(class_2818 var1) {
        int var10 = 1746700300;
        int var2 = var1.method_12004().method_8326();
        int var3 = var1.method_12004().method_8328();
        int var4 = Math.max(this.mc.field_1687.method_31607(), 16);
        int var5 = this.mc.field_1687.method_31600();
        class_2338.class_2339 var6 = new class_2338.class_2339();
        int var7 = var4;
        block10: while (true) {
            var10 = 1446373243;
            block11: while (true) {
                switch ((var10 + 1447012902 - 359525666 ^ 0x62F61AD3 ^ 0x4EDB8470) - 64014506 - 2025381286) {
                    case 1050711180: {
                        if (var7 <= var5) {
                            int var8 = 0;
                            block12: while (true) {
                                var10 = -2091654055;
                                while (true) {
                                    switch ((var10 ^ 0x7BBD2F45) - 1757417492 - 534738052 + 1792149836 - 997070787 - 705792396) {
                                        case -74909820: {
                                            ++var7;
                                            continue block10;
                                        }
                                    }
                                    if (var8 < 16) {
                                        int var9 = 0;
                                        block14: while (true) {
                                            var10 = 1469957043;
                                            while (true) {
                                                switch ((var10 - 1151300837 ^ 0x5AD8424C ^ 0x77527F44) - 567428106 ^ 0x5E1E9792 ^ 0x4709CAEA) {
                                                    case -1965110715: {
                                                        ++var9;
                                                        continue block14;
                                                    }
                                                    default: {
                                                        ++var8;
                                                        continue block12;
                                                    }
                                                    case 79000260: 
                                                }
                                                if (var9 < 16) {
                                                    var6.method_10103(var2 + var8, var7, var3 + var9);
                                                    if (var1.method_8320((class_2338)var6).method_26204() == class_2246.field_27160) {
                                                        return true;
                                                    }
                                                    var10 = -592356556;
                                                    continue;
                                                }
                                                var10 = 966709736;
                                            }
                                            break;
                                        }
                                    }
                                    var10 = 90913626;
                                }
                                break;
                            }
                        }
                        var10 = -1713341993;
                        continue block11;
                    }
                }
                break;
            }
            break;
        }
        return false;
    }

    public int xpi(class_2818 var1, int var2) {
        int var11 = 1419665266;
        int var3 = var1.method_12004().method_8326();
        int var4 = var1.method_12004().method_8328();
        int var5 = var1.method_31607() + var2 * 16;
        class_2338.class_2339 var6 = new class_2338.class_2339();
        int var7 = 0;
        int var8 = var5;
        block10: while (true) {
            var11 = 424237098;
            block11: while (true) {
                switch ((var11 ^ 0x1584EA15 ^ 0x3CC88310 ^ 0x13FD7F22) - 2147310550 + 948620609 ^ 0x189DA187) {
                    case -1005052161: {
                        if (var8 < var5 + 16) {
                            int var9 = 0;
                            block12: while (true) {
                                var11 = 28811876;
                                block13: while (true) {
                                    switch (var11 - 435424942 + 1412871505 + 1597463626 + 976674532 - 11921555 - 460613237) {
                                        default: {
                                            if (var9 < 16) {
                                                int var10 = 0;
                                                block14: while (true) {
                                                    var11 = -1913378765;
                                                    while (true) {
                                                        switch (var11 - 868292511 + 820607563 + 1187620832 - 805940183 + 974071699 + 1776444694) {
                                                            default: {
                                                                ++var9;
                                                                continue block12;
                                                            }
                                                            case 564828116: {
                                                                ++var10;
                                                                continue block14;
                                                            }
                                                            case 1171133329: 
                                                        }
                                                        if (var10 < 16) {
                                                            var6.method_10103(var3 + var9, var8, var4 + var10);
                                                            if (var1.method_8320((class_2338)var6).method_26204() == class_2246.field_27159) {
                                                                ++var7;
                                                            }
                                                            var11 = 1775283318;
                                                            continue;
                                                        }
                                                        var11 = -477884517;
                                                    }
                                                    break;
                                                }
                                            }
                                            var11 = -1169867051;
                                            continue block13;
                                        }
                                        case 1909182878: 
                                    }
                                    break;
                                }
                                break;
                            }
                            ++var8;
                            continue block10;
                        }
                        var11 = 1502255048;
                        continue block11;
                    }
                }
                break;
            }
            break;
        }
        return var7;
    }

    @EventHandler
    public void jw(WorldRenderEvent var1) {
        int var6 = 1328699862;
        var6 = this.mc.field_1687 != null && this.mc.field_1724 != null ? 951228406 : 275850694;
        switch (((var6 ^ 0x43D3094F) + 685520921 + 1632107076 - 1804554922 ^ 0xBC465C1) - 1477548135) {
            default: {
                return;
            }
            case 975209286: 
        }
        ArrayList<class_1923> var2 = new ArrayList<class_1923>(this.sbs);
        ArrayList<class_1923> var3 = new ArrayList<class_1923>(this.sa);
        Iterator var4 = this.eca(var2, 9).iterator();
        block6: while (true) {
            var6 = 1501672316;
            while (true) {
                switch (var6 + 1872903621 - 936049125 + 1566326367 + 144198813 - 716988526 + 1935044118) {
                    default: {
                        return;
                    }
                    case 1072140288: 
                }
                if (var4.hasNext()) {
                    List var5 = (List)var4.next();
                    this.com(var1, var5, var3, 9, 64);
                    continue block6;
                }
                var6 = 1246002526;
            }
            break;
        }
    }

    public List eca(List var1, int var2) {
        int var13 = 346724771;
        int var3 = 2 * var2;
        boolean[] var4 = new boolean[var1.size()];
        ArrayList var5 = new ArrayList();
        int var6 = 0;
        while (true) {
            var13 = 1961462250;
            block12: while (true) {
                switch (var13 - 1025519521 - 1123453758 + 2011250323 - 904386186 + 2098139870 ^ 0x53040595) {
                    case -1289878301: {
                        ArrayList<class_1923> var7 = new ArrayList<class_1923>();
                        ArrayDeque<Integer> var8 = new ArrayDeque<Integer>();
                        var8.push(var6);
                        block13: while (true) {
                            var13 = -1846669249;
                            while (true) {
                                switch (var13 + 1915946833 - 1811831364 + 1086343011 + 2075452092 - 1448399570 + 740456178) {
                                    case -170256395: {
                                        var5.add(var7);
                                        break block12;
                                    }
                                }
                                if (!var8.isEmpty()) {
                                    int var9 = (Integer)var8.pop();
                                    if (var4[var9]) continue block13;
                                    var4[var9] = true;
                                    class_1923 var10 = (class_1923)var1.get(var9);
                                    var7.add(var10);
                                    int var11 = 0;
                                    while (true) {
                                        var13 = 569436789;
                                        block16: while (true) {
                                            switch ((var13 + 15688584 - 140050402 ^ 0x41CC9667) - 1207566288 + 144972015 + 1190253783) {
                                                case -1979271739: {
                                                    class_1923 var12 = (class_1923)var1.get(var11);
                                                    if (Math.max(Math.abs(var10.field_9181 - var12.field_9181), Math.abs(var10.field_9180 - var12.field_9180)) > var3) break block16;
                                                    var8.push(var11);
                                                    break block16;
                                                }
                                                default: {
                                                    continue block13;
                                                }
                                                case 1659356786: {
                                                    if (var11 < var1.size()) {
                                                        if (var4[var11]) break block16;
                                                        var13 = -888148478;
                                                        continue block16;
                                                    }
                                                    var13 = -261324621;
                                                    continue block16;
                                                }
                                            }
                                            break;
                                        }
                                        ++var11;
                                    }
                                }
                                var13 = 1566743721;
                            }
                            break;
                        }
                    }
                    default: {
                        if (var6 >= var1.size()) {
                            var13 = -1011372521;
                            continue block12;
                        }
                        if (var4[var6]) break block12;
                        var13 = -1591197330;
                        continue block12;
                    }
                    case 1370319754: {
                        return var5;
                    }
                }
                break;
            }
            ++var6;
        }
    }

    public void com(WorldRenderEvent param1, List param2, List param3, int param4, int param5) {
    }

    public KryptonColor nyk(KryptonColor var1, int var2) {
        if (var2 <= 0) {
            return var1;
        }
        double var3 = Math.pow(0.6, var2);
        int var5 = (int)Math.max(0.0, (double)var1.kfl * var3);
        int var6 = (int)Math.max(0.0, (double)var1.smq * var3);
        int var7 = (int)Math.max(0.0, (double)var1.gx * var3);
        return new KryptonColor(var5, var6, var7, var1.qg);
    }

    public static native void guard();

    private static /* synthetic */ boolean lambda$tgu$0(class_1923 var2, class_1923 var1x) {
        return Math.max(Math.abs(var1x.field_9181 - var2.field_9181), Math.abs(var1x.field_9180 - var2.field_9180)) <= 1;
    }

    static {
        Loader.init(PlayerChunks.class);
    }
}

