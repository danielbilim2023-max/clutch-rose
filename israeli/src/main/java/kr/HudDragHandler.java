/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_310
 *  net.minecraft.class_332
 *  net.minecraft.class_408
 *  org.lwjgl.glfw.GLFW
 */
package kr;

import java.util.Map;
import kr.HudRegistry;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_408;
import org.lwjgl.glfw.GLFW;

public class HudDragHandler {
    public static String dg = null;
    public static int ps = 0;
    public static int kyr = 0;
    public static boolean ay = false;

    public static boolean ti() {
        class_310 var0 = class_310.method_1551();
        return var0.field_1755 instanceof class_408;
    }

    public static void ao(class_332 var0) {
        int var17 = 725995276;
        class_310 var1 = class_310.method_1551();
        if (HudDragHandler.ti()) {
            int var2 = var1.method_22683().method_4486();
            int var3 = var1.method_22683().method_4502();
            double var4 = var1.field_1729.method_1603() / (double)var1.method_22683().method_4495();
            double var6 = var1.field_1729.method_1604() / (double)var1.method_22683().method_4495();
            boolean var8 = GLFW.glfwGetMouseButton((long)var1.method_22683().method_4490(), (int)0) == 1;
            Map var9 = HudRegistry.nf();
            Map var10 = HudRegistry.kkt();
            if (var8 && !ay && dg == null) {
                block8: for (String var12 : var9.keySet()) {
                    int[] var13 = (int[])var9.get(var12);
                    int[] var14 = (int[])var10.get(var12);
                    if (var13 == null || var14 == null) continue;
                    var17 = -1415060294;
                    block9: while (true) {
                        switch ((var17 ^ 0x238BAE65) + 358970826 + 1132748360 - 677655528 + 996339428 - 2123636397) {
                            default: {
                                if (var4 >= (double)var13[0] && var4 < (double)(var13[0] + var14[0]) && var6 >= (double)var13[1] && var6 < (double)(var13[1] + var14[1])) {
                                    dg = var12;
                                    ps = (int)(var4 - (double)var13[0]);
                                    kyr = (int)(var6 - (double)var13[1]);
                                    break block8;
                                }
                                var17 = -1419158128;
                                continue block9;
                            }
                            case 1983341654: {
                                break block9;
                            }
                        }
                        break;
                    }
                }
            }
            var17 = -200450524;
            block10: while (true) {
                switch (var17 - 872993886 + 365316428 + 1649192014 + 1808356901 + 729507598 - 914459852) {
                    case -1895294761: {
                        if (dg != null && var8) {
                            int[] var19 = (int[])var10.get(dg);
                            int var21 = var19 != null ? var19[0] : 50;
                            int var23 = var19 != null ? var19[1] : 30;
                            int var25 = Math.max(0, Math.min(var2 - var21, (int)(var4 - (double)ps)));
                            int var26 = Math.max(0, Math.min(var3 - var23, (int)(var6 - (double)kyr)));
                            HudRegistry.mi(dg, var25, var26);
                        }
                        var17 = 350985053;
                        continue block10;
                    }
                    default: {
                        if (!var8) {
                            dg = null;
                        }
                        var17 = -365246668;
                        continue block10;
                    }
                    case -1413133490: {
                        return;
                    }
                    case -1179063040: 
                }
                ay = var8;
                if (dg != null) {
                    int[] var18 = (int[])var9.get(dg);
                    int[] var20 = (int[])var10.get(dg);
                    if (var18 != null && var20 != null) {
                        int var22 = var18[0];
                        int var24 = var18[1];
                        int var15 = var20[0];
                        int var16 = var20[1];
                        var0.method_25294(var22, var24, var22 + var15, var24 + 1, -2130706433);
                        var0.method_25294(var22, var24 + var16 - 1, var22 + var15, var24 + var16, -2130706433);
                        var0.method_25294(var22, var24, var22 + 1, var24 + var16, -2130706433);
                        var0.method_25294(var22 + var15 - 1, var24, var22 + var15, var24 + var16, -2130706433);
                    }
                }
                var17 = 116914603;
            }
        }
        dg = null;
    }
}

