/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1268
 *  net.minecraft.class_1269
 *  net.minecraft.class_1297
 *  net.minecraft.class_1309
 *  net.minecraft.class_1542
 *  net.minecraft.class_1657
 *  net.minecraft.class_1937
 *  net.minecraft.class_2246
 *  net.minecraft.class_2248
 *  net.minecraft.class_2338
 *  net.minecraft.class_2350
 *  net.minecraft.class_238
 *  net.minecraft.class_239$class_240
 *  net.minecraft.class_243
 *  net.minecraft.class_2769
 *  net.minecraft.class_2818
 *  net.minecraft.class_3532
 *  net.minecraft.class_3965
 *  net.minecraft.class_4969
 */
package kr;

import dev.krypton.mixin.MinecraftClientAccessor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kr.KryptonClient;
import kr.YawPitch;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1542;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_2769;
import net.minecraft.class_2818;
import net.minecraft.class_3532;
import net.minecraft.class_3965;
import net.minecraft.class_4969;

public class WorldHelper {
    private static final Object zoLock = new Object();
    private static List zoCache;
    private static int zoChunkX;
    private static int zoChunkZ;
    private static int zoViewDist;
    private static class_1937 zoWorld;
    private static long zoStamp;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static List zo() {
        if (KryptonClient.lr == null || KryptonClient.lr.field_1687 == null || KryptonClient.lr.field_1724 == null) {
            return Collections.emptyList();
        }
        int var0 = Math.max(2, KryptonClient.lr.field_1690.method_38521()) + 3;
        int var3 = KryptonClient.lr.field_1724.method_31476().field_9181;
        int var4 = KryptonClient.lr.field_1724.method_31476().field_9180;
        long var5 = System.currentTimeMillis();
        Object object = zoLock;
        synchronized (object) {
            List var1 = zoCache;
            if (var1 != null && var3 == zoChunkX && var4 == zoChunkZ && var0 == zoViewDist && KryptonClient.lr.field_1687 == zoWorld && var5 >= zoStamp && var5 - zoStamp < 500L) {
                return var1;
            }
            ArrayList<class_2818> var2 = new ArrayList<class_2818>();
            int var6 = var3 - var0;
            int var7 = var3 + var0;
            int var8 = var4 - var0;
            int var9 = var4 + var0;
            for (int var10 = var6; var10 <= var7; ++var10) {
                for (int var11 = var8; var11 <= var9; ++var11) {
                    class_2818 var12;
                    if (!KryptonClient.lr.field_1687.method_8393(var10, var11) || (var12 = KryptonClient.lr.field_1687.method_8497(var10, var11)) == null) continue;
                    var2.add(var12);
                }
            }
            zoCache = var2;
            zoChunkX = var3;
            zoChunkZ = var4;
            zoViewDist = var0;
            zoWorld = KryptonClient.lr.field_1687;
            zoStamp = var5;
            return var2;
        }
    }

    public static boolean wb() {
        return KryptonClient.lr.field_1687.method_18456().parallelStream().filter(var0 -> var0 != KryptonClient.lr.field_1724).filter(var0 -> var0.method_5858((class_1297)KryptonClient.lr.field_1724) <= 36.0).anyMatch(class_1309::method_29504);
    }

    public static boolean zz(class_2338 var0, class_2248 var1) {
        return KryptonClient.lr.field_1687.method_8320(var0).method_26204() == var1;
    }

    public static boolean gor(class_2338 var0) {
        int var1 = -1960627863;
        if (WorldHelper.zz(var0, class_2246.field_23152)) {
            if ((Integer)KryptonClient.lr.field_1687.method_8320(var0).method_11654((class_2769)class_4969.field_23153) != 0) {
                return true;
            }
            var1 = 1733067738;
        } else {
            var1 = 218665848;
        }
        switch ((var1 + 403460574 - 998651988 + 1111484221 ^ 0x1DD69A5C ^ 0x37B7DF2B) + 336718454) {
            case -1064981428: {
                return false;
            }
        }
        return false;
    }

    public static boolean jy(class_2338 var0) {
        int var1 = 548047316;
        if (WorldHelper.zz(var0, class_2246.field_23152)) {
            if ((Integer)KryptonClient.lr.field_1687.method_8320(var0).method_11654((class_2769)class_4969.field_23153) == 0) {
                return true;
            }
            var1 = 303716354;
        } else {
            var1 = -1960671553;
        }
        switch ((var1 ^ 0xB97D62E) + 706934140 + 423461034 - 1036229536 + 2138646169 - 1495776853) {
            default: {
                return false;
            }
            case 1165742326: 
        }
        return false;
    }

    public static void cy(class_3965 var0, boolean var1) {
        class_1269 var2 = KryptonClient.lr.field_1761.method_2896(KryptonClient.lr.field_1724, class_1268.field_5808, var0);
        if (var2.method_23665() && var2.method_23665() && var1) {
            KryptonClient.lr.field_1724.method_6104(class_1268.field_5808);
        }
    }

    public static void rvz(boolean var0, boolean var1) {
        int var5 = -1902447965;
        if (!var0) {
            ((MinecraftClientAccessor)KryptonClient.lr).setAttackCooldown(0);
        }
        var5 = 2046510438;
        block5: while (true) {
            switch ((var5 + 182401557 ^ 0x541133D8 ^ 0x5669D1BC ^ 0x6892C1B7 ^ 0x44F8BD7F) - 2096372345) {
                case 768919390: {
                    if (!var1 && ((MinecraftClientAccessor)KryptonClient.lr).getAttackCooldown() > 0) break;
                    var5 = -1881598409;
                    continue block5;
                }
                case 890203016: {
                    KryptonClient.lr.field_1761.method_2925();
                    break;
                }
                default: {
                    class_2350 var4;
                    if (KryptonClient.lr.field_1724.method_6115()) break;
                    if (!var0 || KryptonClient.lr.field_1765 == null || KryptonClient.lr.field_1765.method_17783() != class_239.class_240.field_1332) {
                        var5 = -1859002728;
                        continue block5;
                    }
                    class_3965 var2 = (class_3965)KryptonClient.lr.field_1765;
                    class_2338 var3 = var2.method_17777();
                    if (KryptonClient.lr.field_1687.method_8320(var3).method_26215() || !KryptonClient.lr.field_1761.method_2902(var3, var4 = var2.method_17780())) break;
                    KryptonClient.lr.field_1687.method_74254(var3, var4);
                    KryptonClient.lr.field_1724.method_6104(class_1268.field_5808);
                    break;
                }
                case 962560054: {
                    return;
                }
            }
            var5 = -1922971154;
        }
    }

    public static boolean pz(class_1657 var0) {
        int var9 = 908039086;
        var9 = KryptonClient.lr.field_1724 != null && var0 != null ? -978301086 : -1779283775;
        switch (((var9 ^ 0x1D324E4E ^ 0x19E48FD1) + 2045229172 ^ 0x864155F) + 606532746 - 301456854) {
            case 362244929: {
                return false;
            }
        }
        class_243 var1 = KryptonClient.lr.field_1724.method_73189();
        class_243 var2 = var0.method_73189();
        class_243 var3 = var1.method_1020(var2).method_1029();
        float var4 = var0.method_36454();
        float var5 = var0.method_36455();
        class_243 var6 = new class_243(-Math.sin(Math.toRadians(var4)) * Math.cos(Math.toRadians(var5)), -Math.sin(Math.toRadians(var5)), Math.cos(Math.toRadians(var4)) * Math.cos(Math.toRadians(var5))).method_1029();
        double var7 = var6.method_1026(var3);
        return var7 < 0.0;
    }

    public static boolean ox(class_2338 var0) {
        class_2338 var1 = var0.method_10084();
        if (!KryptonClient.lr.field_1687.method_22347(var1)) {
            return false;
        }
        double var2 = var1.method_10263();
        double var4 = var1.method_10264();
        double var6 = var1.method_10260();
        List var8 = KryptonClient.lr.field_1687.method_8335(null, new class_238(var2, var4, var6, var2 + 1.0, var4 + 1.0, var6 + 1.0));
        var8.removeIf(var0x -> var0x instanceof class_1542);
        return var8.isEmpty();
    }

    public static void qyv(class_1297 var0, boolean var1) {
        KryptonClient.lr.field_1761.method_2918((class_1657)KryptonClient.lr.field_1724, var0);
        if (var1) {
            KryptonClient.lr.field_1724.method_6104(class_1268.field_5808);
        }
    }

    public static YawPitch em(class_1297 var0, class_243 var1) {
        double var2 = var1.field_1352 - var0.method_23317();
        double var4 = var1.field_1351 - var0.method_23320();
        double var6 = var1.field_1350 - var0.method_23321();
        double var8 = class_3532.method_15355((float)((float)(var2 * var2 + var6 * var6)));
        return new YawPitch(class_3532.method_15338((double)(Math.toDegrees(Math.atan2(var6, var2)) - 90.0)), -class_3532.method_15338((double)Math.toDegrees(Math.atan2(var4, var8))));
    }

    static {
        zoChunkX = Integer.MIN_VALUE;
        zoChunkZ = Integer.MIN_VALUE;
        zoViewDist = -1;
    }
}

