/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_10055
 *  net.minecraft.class_1306
 *  net.minecraft.class_4587
 *  net.minecraft.class_591
 *  net.minecraft.class_630
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.krypton.mixin;

import dev.krypton.mixin.BipedPartsAccessor;
import kr.MagicCarpet;
import net.minecraft.class_10055;
import net.minecraft.class_1306;
import net.minecraft.class_4587;
import net.minecraft.class_591;
import net.minecraft.class_630;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_591.class})
public class PlayerModelSitMixin {
    private static boolean sitFor(class_10055 var1) {
        if (var1 == null) {
            return false;
        }
        try {
            return MagicCarpet.sitActive() && MagicCarpet.isSelf(var1.field_53528);
        }
        catch (Throwable ignored) {
            return false;
        }
    }

    private static BipedPartsAccessor parts(Object var0) {
        return (BipedPartsAccessor)var0;
    }

    private void applySitPose(BipedPartsAccessor var0) {
        class_630 var1 = var0.krypton$getRightLeg();
        class_630 var2 = var0.krypton$getLeftLeg();
        class_630 var3 = var0.krypton$getBody();
        class_630 var4 = var0.krypton$getRightArm();
        class_630 var5 = var0.krypton$getLeftArm();
        var1.field_3654 = -1.45f;
        var1.field_3675 = 0.08f;
        var1.field_3674 = 0.0f;
        var2.field_3654 = -1.45f;
        var2.field_3675 = -0.08f;
        var2.field_3674 = 0.0f;
        var3.field_3654 = 0.0f;
        var4.field_3654 = -0.3f;
        var4.field_3675 = -0.12f;
        var4.field_3674 = 0.0f;
        var5.field_3654 = -0.3f;
        var5.field_3675 = 0.12f;
        var5.field_3674 = 0.0f;
    }

    @Inject(method={"method_62110"}, at={@At(value="TAIL")})
    private void krypton$sitPose(class_10055 var1, CallbackInfo var2) {
        if (PlayerModelSitMixin.sitFor(var1)) {
            this.applySitPose(PlayerModelSitMixin.parts(this));
        }
    }

    @Inject(method={"method_72859"}, at={@At(value="TAIL")})
    private void krypton$sitArms(class_10055 var1, class_1306 var2, class_4587 var3, CallbackInfo var4) {
        if (PlayerModelSitMixin.sitFor(var1)) {
            this.applySitPose(PlayerModelSitMixin.parts(this));
        }
    }
}

