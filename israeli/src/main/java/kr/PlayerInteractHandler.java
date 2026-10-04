/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1268
 *  net.minecraft.class_1297
 *  net.minecraft.class_1657
 *  net.minecraft.class_239$class_240
 *  net.minecraft.class_243
 *  net.minecraft.class_2824$class_5908
 *  net.minecraft.class_3966
 */
package kr;

import kr.TargetHud;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_2824;
import net.minecraft.class_3966;

public class PlayerInteractHandler
implements class_2824.class_5908 {
    protected TargetHud aam;

    public PlayerInteractHandler(TargetHud var1) {
        this.aam = var1;
    }

    public void method_34219(class_1268 var1) {
    }

    public void method_34220(class_1268 var1, class_243 var2) {
    }

    public void method_34218() {
        if (TargetHud.uv((TargetHud)this.aam).field_1765 != null && TargetHud.fr((TargetHud)this.aam).field_1765.method_17783() == class_239.class_240.field_1331) {
            class_3966 var5 = (class_3966)TargetHud.cz((TargetHud)this.aam).field_1765;
            class_1297 class_12972 = var5.method_17782();
            if (class_12972 instanceof class_1657) {
                class_1657 var3 = (class_1657)class_12972;
                this.aam.ub(var3);
            }
        } else {
            class_1297 class_12973 = TargetHud.sj((TargetHud)this.aam).field_1692;
            if (class_12973 instanceof class_1657) {
                class_1657 var1 = (class_1657)class_12973;
                this.aam.ub(var1);
            }
        }
    }
}

