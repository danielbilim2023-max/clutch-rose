/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1657
 *  net.minecraft.class_1661
 *  net.minecraft.class_1703
 *  net.minecraft.class_1707
 *  net.minecraft.class_1713
 *  net.minecraft.class_1723
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_490
 */
package kr;

import dev.krypton.mixin.ClientPlayerInteractionManagerAccessor;
import java.util.ArrayList;
import java.util.function.Predicate;
import kr.KryptonClient;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1703;
import net.minecraft.class_1707;
import net.minecraft.class_1713;
import net.minecraft.class_1723;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_490;

public class InventoryUtil {
    public static void vtj(int var0) {
        int var1 = -1286138400;
        var1 = var0 >= 0 && var0 <= 8 ? -843664521 : 1078070035;
        switch ((var1 + 1984435274 + 1971598432 ^ 0x39B09902) + 311100827 + 1402342785 + 553034486) {
            case -1663663919: {
                return;
            }
        }
        KryptonClient.lr.field_1724.method_31548().method_61496(var0);
        ((ClientPlayerInteractionManagerAccessor)KryptonClient.lr.field_1761).syncSlot();
    }

    public static boolean dfs(Predicate<class_1799> var0) {
        int var4 = 702754817;
        class_1661 var1 = KryptonClient.lr.field_1724.method_31548();
        int var2 = 0;
        block6: while (true) {
            var4 = -672312291;
            while (true) {
                switch ((var4 - 2090592398 + 113283891 - 1664301704 + 1290974991 ^ 0x5933756D) + 242335121) {
                    default: {
                        return false;
                    }
                    case 559139765: 
                }
                if (var2 < 9) {
                    class_1799 var3 = var1.method_5438(var2);
                    var4 = !var0.test(var3) ? 985201484 : -878360542;
                    switch (((var4 + 980246519 ^ 0xA987209) + 612306786 - 1833002168 ^ 0x57743712) + 760662971) {
                        default: {
                            ++var2;
                            continue block6;
                        }
                        case -1038909597: 
                    }
                    var1.method_61496(var2);
                    return true;
                }
                var4 = -536126136;
            }
            break;
        }
    }

    public static boolean qzk(Predicate var0) {
        int var4 = -1263430410;
        class_1661 var1 = KryptonClient.lr.field_1724.method_31548();
        int var2 = 0;
        block6: while (true) {
            var4 = -1844412515;
            while (true) {
                switch ((((var4 ^ 0x528BA042) - 289340687 ^ 0x734796A5) + 1102649248 ^ 0x46EAE262) - 610664910) {
                    case 87772953: {
                        return false;
                    }
                }
                if (var2 < 9) {
                    class_1799 var3 = var1.method_5438(var2);
                    var4 = !var0.test(var3.method_7909()) ? -1351916759 : -1599420251;
                    switch ((var4 - 1857809021 + 2020715075 - 1967447639 ^ 0x74380E9F) + 513605683 + 689015137) {
                        case -1999491553: {
                            var1.method_61496(var2);
                            return true;
                        }
                    }
                    ++var2;
                    continue block6;
                }
                var4 = 580888845;
            }
            break;
        }
    }

    public static boolean vzb(class_1792 var0) {
        return InventoryUtil.qzk(var1 -> var1 == var0);
    }

    public static int kv(class_1792 var0) {
        int var6 = -1163782321;
        class_1703 var1 = KryptonClient.lr.field_1724.field_7512;
        if (!(var1 instanceof class_1707)) {
            return 0;
        }
        class_1707 var2 = (class_1707)var1;
        int var3 = 0;
        int var4 = var2.method_17388() * 9;
        int var5 = 0;
        block4: while (true) {
            var6 = 831440347;
            block5: while (true) {
                switch ((var6 - 737996744 ^ 0x5565296C) - 903875463 + 963543710 - 534229347 + 323455227) {
                    default: {
                        if (var5 < var4) {
                            if (var1.method_7611(var5).method_7677().method_7909().equals(var0)) {
                                ++var3;
                            }
                            var6 = 1344782467;
                            continue block5;
                        }
                        var6 = -66313478;
                        continue block5;
                    }
                    case 1749960838: {
                        ++var5;
                        continue block4;
                    }
                    case 2087217421: 
                }
                break;
            }
            break;
        }
        return var3;
    }

    public static ArrayList<Integer> iv(class_1792 var0, boolean var1) {
        int var4 = 1165952531;
        ArrayList<Integer> var2 = new ArrayList<Integer>();
        int var3 = var1 ? 0 : 9;
        while (true) {
            var4 = 1512733521;
            block5: while (true) {
                switch ((var4 - 1284778692 - 1951083894 ^ 0x928EA8E) - 496478638 - 528111207 + 1595320363) {
                    default: {
                        return var2;
                    }
                    case -1301778001: {
                        if (var3 < 36) {
                            if (KryptonClient.lr.field_1724.method_31548().method_5438(var3).method_7909() == var0) {
                                var2.add(var3);
                            }
                            var4 = 424768024;
                            continue block5;
                        }
                        var4 = 874013840;
                        continue block5;
                    }
                    case 1935645542: 
                }
                break;
            }
            ++var3;
        }
    }

    public static void lcg(class_1792 var0, class_490 var1, int var2) {
        ArrayList<Integer> var3 = InventoryUtil.iv(var0, true);
        if (!var3.isEmpty() && var3.size() > var2) {
            KryptonClient.lr.field_1761.method_2906(((class_1723)var1.method_17577()).field_7763, var3.get(0) < 9 ? var3.get(0) + 36 : var3.get(0), 1, class_1713.field_7795, (class_1657)KryptonClient.lr.field_1724);
        }
    }
}

