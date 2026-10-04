/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_5223
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.ModifyArg
 */
package dev.krypton.mixin;

import kr.KryptonClient;
import kr.NameProtect;
import net.minecraft.class_5223;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(value={class_5223.class})
public class TextVisitFactoryMixin {
    @ModifyArg(at=@At(value="INVOKE", target="Lnet/minecraft/class_5223;method_27473(Ljava/lang/String;ILnet/minecraft/class_2583;Lnet/minecraft/class_2583;Lnet/minecraft/class_5224;)Z", ordinal=0), method={"method_27472(Ljava/lang/String;ILnet/minecraft/class_2583;Lnet/minecraft/class_5224;)Z"}, index=0)
    private static String adjustText(String var0) {
        if (KryptonClient.euq == null) {
            return var0;
        }
        NameProtect var1 = (NameProtect)KryptonClient.euq.xp().is(NameProtect.class);
        if (var1 != null && var1.isEnabled()) {
            String var2 = KryptonClient.lr.method_1548().method_1676();
            return var0.contains(var2) ? var0.replace(var2, var1.bw()) : var0;
        }
        return var0;
    }
}

