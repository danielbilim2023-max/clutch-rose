/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.krypton.diddy.mixin;

import java.util.ArrayList;
import java.util.List;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets={"kr/Hud"}, priority=2000)
public abstract class VapArrayListMixin {
    @Inject(method={"sva"}, at={@At(value="RETURN")}, cancellable=true)
    private void krypton$onlyShowEnabledModules(CallbackInfoReturnable<List> var1) {
        List var2 = (List)var1.getReturnValue();
        if (var2 != null && !var2.isEmpty()) {
            ArrayList var3 = new ArrayList(var2.size());
            for (Object var5 : var2) {
                if (!VapArrayListMixin.isEnabledModule(var5)) continue;
                var3.add(var5);
            }
            var1.setReturnValue(var3);
        }
    }

    private static boolean isEnabledModule(Object var0) {
        try {
            ClassLoader var1 = VapArrayListMixin.class.getClassLoader();
            Class<?> var2 = Class.forName("kr.Module", true, var1);
            if (!var2.isInstance(var0)) {
                return false;
            }
            Object var3 = Class.forName("kr.ModuleManager", true, var1).getMethod("moduleEnabled", var2).invoke(null, var0);
            return Boolean.TRUE.equals(var3);
        }
        catch (LinkageError | ReflectiveOperationException var4) {
            return false;
        }
    }
}

