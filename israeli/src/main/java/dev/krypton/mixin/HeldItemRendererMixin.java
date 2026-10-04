/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2960
 *  net.minecraft.class_759
 *  net.minecraft.class_8685
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.ModifyVariable
 */
package dev.krypton.mixin;

import kr.KryptonClient;
import kr.SkinProtect;
import net.minecraft.class_2960;
import net.minecraft.class_759;
import net.minecraft.class_8685;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(value={class_759.class})
public class HeldItemRendererMixin {
    @ModifyVariable(method={"method_3216"}, at=@At(value="STORE"), ordinal=0)
    private class_2960 modifyArmTexture(class_2960 var1) {
        return this.getOverrideSkinTexture(var1);
    }

    @ModifyVariable(method={"method_3219"}, at=@At(value="STORE"), ordinal=0)
    private class_2960 modifyArmHoldingItemTexture(class_2960 var1) {
        return this.getOverrideSkinTexture(var1);
    }

    private class_2960 getOverrideSkinTexture(class_2960 var1) {
        class_8685 var3;
        SkinProtect var2 = (SkinProtect)KryptonClient.euq.xp().is(SkinProtect.class);
        if (var2 != null && var2.isEnabled() && var2.ml() && (var3 = var2.ty()) != null) {
            return var3.comp_1626().comp_3627();
        }
        return var1;
    }
}

