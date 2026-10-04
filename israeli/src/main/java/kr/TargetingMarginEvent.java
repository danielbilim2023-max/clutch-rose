/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package kr;

import kr.Event;
import net.minecraft.class_1297;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public class TargetingMarginEvent
implements Event {
    public class_1297 wzr;
    public CallbackInfoReturnable de;

    public TargetingMarginEvent(class_1297 var1, CallbackInfoReturnable var2) {
        this.wzr = var1;
        this.de = var2;
    }
}

