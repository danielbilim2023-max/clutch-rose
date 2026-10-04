/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1041
 *  net.minecraft.class_304
 *  net.minecraft.class_3675
 *  net.minecraft.class_3675$class_306
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 */
package dev.krypton.mixin;

import kr.KeyBindingExt;
import kr.KryptonClient;
import net.minecraft.class_1041;
import net.minecraft.class_304;
import net.minecraft.class_3675;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(value={class_304.class})
public abstract class KeyBindingMixin
implements KeyBindingExt {
    @Shadow
    private class_3675.class_306 field_1655;

    @Override
    public boolean yrn() {
        class_1041 var1 = KryptonClient.lr.method_22683();
        int var2 = this.field_1655.method_1444();
        return class_3675.method_15987((class_1041)var1, (int)var2);
    }

    @Override
    public void wlr() {
        this.method_23481(this.yrn());
    }

    @Shadow
    public abstract void method_23481(boolean var1);
}

