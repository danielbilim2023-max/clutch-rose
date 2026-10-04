/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2IntArrayMap
 *  it.unimi.dsi.fastutil.objects.Object2IntMap
 *  it.unimi.dsi.fastutil.objects.Object2IntMap$Entry
 *  it.unimi.dsi.fastutil.objects.ObjectIterator
 *  net.minecraft.class_10192
 *  net.minecraft.class_1304
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_5321
 *  net.minecraft.class_6880
 *  net.minecraft.class_9304
 *  net.minecraft.class_9334
 */
package kr;

import it.unimi.dsi.fastutil.objects.Object2IntArrayMap;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.Iterator;
import java.util.Set;
import net.minecraft.class_10192;
import net.minecraft.class_1304;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_5321;
import net.minecraft.class_6880;
import net.minecraft.class_9304;
import net.minecraft.class_9334;

public class EnchantmentUtil {
    public static boolean cb(class_1799 var0, class_5321 var1) {
        if (var0.method_7960()) {
            return false;
        }
        Object2IntArrayMap var2 = new Object2IntArrayMap();
        EnchantmentUtil.yl(var0, (Object2IntMap)var2);
        return EnchantmentUtil.zs((Object2IntMap)var2, var1);
    }

    public static boolean pv(class_1799 var0, class_5321 var1, int var2) {
        int var6 = 922932407;
        if (var0.method_7960()) {
            return false;
        }
        Object2IntArrayMap var3 = new Object2IntArrayMap();
        EnchantmentUtil.yl(var0, (Object2IntMap)var3);
        ObjectIterator var4 = var3.object2IntEntrySet().iterator();
        block3: while (true) {
            var6 = 828416516;
            while (true) {
                switch ((var6 + 533653594 ^ 0x587F27B5) - 1515873919 + 490269106 - 424494284 - 916134064) {
                    default: {
                        return false;
                    }
                    case 2085016482: 
                }
                if (var4.hasNext()) {
                    Object2IntMap.Entry var5 = (Object2IntMap.Entry)var4.next();
                    if (!((class_6880)var5.getKey()).method_40225(var1) || var5.getIntValue() != var2) continue block3;
                    break block3;
                }
                var6 = -122686788;
            }
            break;
        }
        return true;
    }

    public static boolean zs(Object2IntMap var0, class_5321 var1) {
        int var4 = -1558948320;
        ObjectIterator var2 = var0.keySet().iterator();
        block3: while (true) {
            var4 = 1913846886;
            block4: while (true) {
                switch (((var4 ^ 0x18F83D84) - 1932398691 + 616902637 ^ 0x2D4F58CF) - 1020487492 ^ 0x22263F6C) {
                    case -690131661: {
                        if (var2.hasNext()) {
                            class_6880 var3;
                            if (!(var3 = (class_6880)var2.next()).method_40225(var1)) continue block3;
                            break block3;
                        }
                        var4 = -191848830;
                        continue block4;
                    }
                    default: {
                        return false;
                    }
                }
                break;
            }
            break;
        }
        return true;
    }

    public static void yl(class_1799 var0, Object2IntMap var1) {
        Iterator var3;
        int var5;
        block13: {
            block11: {
                block12: {
                    var5 = 912775869;
                    var1.clear();
                    if (var0.method_7960()) break block11;
                    if (var0.method_7909() != class_1802.field_8598) break block12;
                    Set var2 = ((class_9304)var0.method_58694(class_9334.field_49643)).method_57539();
                    var3 = var2.iterator();
                    break block13;
                }
                var5 = -934737270;
                switch ((var5 ^ 0xE074443 ^ 0x610D628E) + 168397109 + 109672469 - 1001594829 - 818947127) {
                    case 1263724941: {
                        Set var6 = var0.method_58657().method_57539();
                        var3 = var6.iterator();
                        break block13;
                    }
                    default: {
                        return;
                    }
                }
            }
            var5 = -1429696292;
            switch ((var5 ^ 0xE074443 ^ 0x610D628E) + 168397109 + 109672469 - 1001594829 - 818947127) {
                case 1263724941: {
                    Set var7 = var0.method_58657().method_57539();
                    var3 = var7.iterator();
                    break;
                }
                default: {
                    return;
                }
            }
        }
        block9: while (true) {
            if (!var3.hasNext()) {
                var5 = -1429696292;
                switch ((var5 ^ 0xE074443 ^ 0x610D628E) + 168397109 + 109672469 - 1001594829 - 818947127) {
                    case 1263724941: {
                        Set var8 = var0.method_58657().method_57539();
                        var3 = var8.iterator();
                        continue block9;
                    }
                }
                return;
            }
            Object2IntMap.Entry var4 = (Object2IntMap.Entry)var3.next();
            var1.put(var4.getKey(), var4.getIntValue());
        }
    }

    public static boolean eq(class_1792 var0) {
        class_1799 var1 = var0.method_7854();
        class_10192 var2 = (class_10192)var1.method_58694(class_9334.field_54196);
        return var2 != null && var2.comp_3174() == class_1304.field_6174 && !var0.equals(class_1802.field_8833);
    }
}

