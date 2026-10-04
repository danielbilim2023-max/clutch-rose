/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1268
 *  net.minecraft.class_1297$class_5529
 *  net.minecraft.class_1511
 *  net.minecraft.class_239
 *  net.minecraft.class_239$class_240
 *  net.minecraft.class_243
 *  net.minecraft.class_2824$class_5908
 *  net.minecraft.class_3966
 */
package kr;

import kr.CrystalOptimizer;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1511;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_2824;
import net.minecraft.class_3966;

public class EntityInteractHandler
implements class_2824.class_5908 {
    protected CrystalOptimizer via;

    public EntityInteractHandler(CrystalOptimizer var1) {
        this.via = var1;
    }

    public void method_34219(class_1268 var1) {
    }

    public void method_34220(class_1268 var1, class_243 var2) {
    }

    public void method_34218() {
        int var3 = -1852003684;
        if (CrystalOptimizer.xtg((CrystalOptimizer)this.via).field_1765 != null) {
            var3 = -2046230778;
            while (true) {
                class_3966 var1;
                class_239 class_2392;
                switch (var3 + 1597316928 - 1213124191 - 87511053 - 371970301 - 1334370228 ^ 0x5466968A) {
                    case 194462350: {
                        return;
                    }
                }
                if (CrystalOptimizer.uo((CrystalOptimizer)this.via).field_1765.method_17783() == class_239.class_240.field_1331 && (class_2392 = CrystalOptimizer.yus((CrystalOptimizer)this.via).field_1765) instanceof class_3966 && (var1 = (class_3966)class_2392).method_17782() instanceof class_1511) {
                    var1.method_17782().method_5650(class_1297.class_5529.field_26998);
                    var1.method_17782().method_31745(class_1297.class_5529.field_26998);
                    var1.method_17782().method_36209();
                }
                var3 = -1275624479;
            }
        }
    }
}

