/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.ModifyExpressionValue
 *  net.minecraft.class_310
 *  net.minecraft.class_3532
 *  net.minecraft.class_4076
 *  net.minecraft.class_862
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 */
package dev.krypton.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import kr.Freecam;
import kr.KryptonClient;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4076;
import net.minecraft.class_862;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value={class_862.class})
public abstract class ChunkBorderDebugRendererMixin {
    @Shadow
    @Final
    private class_310 field_4516;

    @ModifyExpressionValue(method={"method_23109"}, at={@At(value="INVOKE", target="Lnet/minecraft/class_4076;method_18682(Lnet/minecraft/class_2338;)Lnet/minecraft/class_4076;")})
    private class_4076 render$getChunkPos(class_4076 var1) {
        Freecam var2 = (Freecam)KryptonClient.euq.bs.is(Freecam.class);
        if (!var2.isEnabled()) {
            return var1;
        }
        float var3 = this.field_4516.method_61966().method_60637(true);
        return class_4076.method_18676((int)class_4076.method_18675((int)class_3532.method_15357((double)var2.lh(var3))), (int)class_4076.method_18675((int)class_3532.method_15357((double)var2.tx(var3))), (int)class_4076.method_18675((int)class_3532.method_15357((double)var2.osc(var3))));
    }
}

