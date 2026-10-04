/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_572
 *  net.minecraft.class_630
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package dev.krypton.mixin;

import net.minecraft.class_572;
import net.minecraft.class_630;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={class_572.class})
public interface BipedPartsAccessor {
    @Accessor(value="field_3398")
    public class_630 krypton$getHead();

    @Accessor(value="field_3391")
    public class_630 krypton$getBody();

    @Accessor(value="field_3401")
    public class_630 krypton$getRightArm();

    @Accessor(value="field_27433")
    public class_630 krypton$getLeftArm();

    @Accessor(value="field_3392")
    public class_630 krypton$getRightLeg();

    @Accessor(value="field_3397")
    public class_630 krypton$getLeftLeg();
}

