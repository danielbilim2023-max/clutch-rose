/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1937
 *  net.minecraft.class_2604
 *  net.minecraft.class_2663
 *  net.minecraft.class_2672
 *  net.minecraft.class_2678
 *  net.minecraft.class_310
 *  net.minecraft.class_5900
 *  net.minecraft.class_634
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.krypton.mixin;

import kr.ChunkDataEvent;
import kr.EntitySpawnEvent;
import kr.EventBus;
import kr.GameJoinEvent;
import kr.TeamEvent;
import kr.TotemPopEvent;
import net.minecraft.class_1937;
import net.minecraft.class_2604;
import net.minecraft.class_2663;
import net.minecraft.class_2672;
import net.minecraft.class_2678;
import net.minecraft.class_310;
import net.minecraft.class_5900;
import net.minecraft.class_634;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_634.class})
public abstract class ClientPlayNetworkHandlerMixin {
    @Inject(method={"method_11128"}, at={@At(value="TAIL")})
    private void onChunkData(class_2672 var1, CallbackInfo var2) {
        EventBus.ae(new ChunkDataEvent(var1));
    }

    @Inject(method={"method_11112"}, at={@At(value="HEAD")}, cancellable=true)
    private void onEntitySpawn(class_2604 var1, CallbackInfo var2) {
        EntitySpawnEvent var3 = new EntitySpawnEvent(var1);
        EventBus.ae(var3);
        if (var3.ay()) {
            var2.cancel();
        }
    }

    @Inject(method={"method_11099"}, at={@At(value="TAIL")})
    private void onTeam(class_5900 var1, CallbackInfo var2) {
        EventBus.ae(new TeamEvent(var1));
    }

    @Inject(method={"method_11120"}, at={@At(value="HEAD")})
    private void onJoin(class_2678 var1, CallbackInfo var2) {
        EventBus.ae(new GameJoinEvent());
    }

    @Inject(method={"method_11148"}, at={@At(value="HEAD")})
    private void onEntityStatus(class_2663 var1, CallbackInfo var2) {
        class_310 var3 = class_310.method_1551();
        if (var3.field_1724 != null && var3.field_1687 != null && var1.method_11469((class_1937)var3.field_1687) == var3.field_1724 && var1.method_11470() == 35) {
            EventBus.ae(new TotemPopEvent());
        }
    }
}

