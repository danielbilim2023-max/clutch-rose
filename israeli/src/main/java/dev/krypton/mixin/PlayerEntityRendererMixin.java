/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_10055
 *  net.minecraft.class_1007
 *  net.minecraft.class_11890
 *  net.minecraft.class_12079$class_12081
 *  net.minecraft.class_1304
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_2960
 *  net.minecraft.class_310
 *  net.minecraft.class_8685
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.krypton.mixin;

import kr.CustomCape;
import kr.KryptonClient;
import kr.MagicCarpet;
import kr.NameProtect;
import kr.SkinProtect;
import net.minecraft.class_10055;
import net.minecraft.class_1007;
import net.minecraft.class_11890;
import net.minecraft.class_12079;
import net.minecraft.class_1304;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_8685;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_1007.class})
public abstract class PlayerEntityRendererMixin<T extends class_11890> {
    @Inject(method={"method_62604(Lnet/minecraft/class_11890;Lnet/minecraft/class_10055;F)V"}, at={@At(value="TAIL")})
    private void onUpdateRenderState(T var1, class_10055 var2, float var3, CallbackInfo var4) {
        class_310 var5 = class_310.method_1551();
        if (var5.field_1724 != null) {
            boolean var6;
            boolean bl = var6 = var1.method_5628() == var5.field_1724.method_5628();
            if (!var6) {
                class_8685 var9;
                SkinProtect var8;
                NameProtect var7 = (NameProtect)KryptonClient.euq.xp().is(NameProtect.class);
                if (var7 != null && var7.isEnabled() && var7.uhj()) {
                    var2.field_53525 = null;
                    var2.field_53337 = null;
                }
                if ((var8 = (SkinProtect)KryptonClient.euq.xp().is(SkinProtect.class)) != null && var8.isEnabled() && var8.rw() && (var9 = var8.ty()) != null) {
                    var2.field_53520 = var9;
                }
            } else {
                class_8685 var112;
                SkinProtect var10 = (SkinProtect)KryptonClient.euq.xp().is(SkinProtect.class);
                if (var10 != null && var10.isEnabled() && var10.ml() && (var112 = var10.ty()) != null) {
                    var2.field_53520 = var112;
                }
                try {
                    if (MagicCarpet.hideElytra() && var5.field_1724.method_6128() && var2.field_53418 != null && var2.field_53418.method_31574(class_1802.field_8833)) {
                        var2.field_53418 = class_1799.field_8037;
                    }
                }
                catch (Throwable var112) {
                    // empty catch block
                }
                try {
                    class_2960 var13;
                    CustomCape var12 = (CustomCape)KryptonClient.euq.xp().is(CustomCape.class);
                    if (var12 != null && var12.isEnabled() && (var13 = CustomCape.textureId(CustomCape.current())) != null && var2.field_53520 != null) {
                        class_8685 var14 = var2.field_53520;
                        CustomCape.CapeAsset var15 = new CustomCape.CapeAsset(var13);
                        var2.field_53520 = new class_8685(var14.comp_1626(), (class_12079.class_12081)var15, (class_12079.class_12081)var15, var14.comp_1629(), var14.comp_1630());
                        if (!var5.field_1724.method_6118(class_1304.field_6174).method_31574(class_1802.field_8833)) {
                            var2.field_53532 = true;
                        }
                    }
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
        }
    }
}

