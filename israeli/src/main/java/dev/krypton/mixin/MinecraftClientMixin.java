/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1041
 *  net.minecraft.class_1297
 *  net.minecraft.class_1657
 *  net.minecraft.class_239
 *  net.minecraft.class_310
 *  net.minecraft.class_3966
 *  net.minecraft.class_437
 *  net.minecraft.class_638
 *  org.jetbrains.annotations.Nullable
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.krypton.mixin;

import kr.AttackEvent;
import kr.BlockBreakingEvent;
import kr.ClientTickEvent;
import kr.EventBus;
import kr.Friends;
import kr.ItemUseEvent;
import kr.ItemUseReturnEvent;
import kr.KryptonClient;
import kr.ScreenOpenEvent;
import kr.WindowResizeEvent;
import kr.WorldTickEvent;
import net.minecraft.class_1041;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_239;
import net.minecraft.class_310;
import net.minecraft.class_3966;
import net.minecraft.class_437;
import net.minecraft.class_638;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_310.class})
public class MinecraftClientMixin {
    @Shadow
    @Nullable
    public class_638 field_1687;
    @Shadow
    @Final
    private class_1041 field_1704;
    @Shadow
    private int field_1752;

    @Inject(method={"method_1574"}, at={@At(value="HEAD")})
    private void onTick(CallbackInfo var1) {
        ClientTickEvent var2 = new ClientTickEvent();
        EventBus.ae(var2);
        if (this.field_1687 != null) {
            WorldTickEvent var3 = new WorldTickEvent();
            EventBus.ae(var3);
        }
    }

    @Inject(method={"method_15993"}, at={@At(value="HEAD")})
    private void onResolutionChanged(CallbackInfo var1) {
        EventBus.ae(new WindowResizeEvent(this.field_1704));
    }

    @Inject(method={"method_1583"}, at={@At(value="RETURN")}, cancellable=true)
    private void onItemUseReturn(CallbackInfo var1) {
        ItemUseReturnEvent var2 = new ItemUseReturnEvent(this.field_1752);
        EventBus.ae(var2);
        if (var2.ay()) {
            var1.cancel();
        }
        this.field_1752 = var2.yrb;
    }

    @Inject(method={"method_1583"}, at={@At(value="HEAD")}, cancellable=true)
    private void onItemUseHead(CallbackInfo var1) {
        ItemUseEvent var2 = new ItemUseEvent(this.field_1752);
        EventBus.ae(var2);
        if (var2.ay()) {
            var1.cancel();
        }
        this.field_1752 = var2.yrb;
    }

    @Inject(method={"method_1536"}, at={@At(value="HEAD")}, cancellable=true)
    private void onAttack(CallbackInfoReturnable<Boolean> var1) {
        AttackEvent var2 = new AttackEvent();
        EventBus.ae(var2);
        if (var2.ay()) {
            var1.cancel();
            var1.setReturnValue((Object)false);
        } else {
            class_1657 var7;
            class_3966 var4;
            class_1297 class_12972;
            class_239 class_2392;
            Friends var3 = (Friends)KryptonClient.euq.bs.is(Friends.class);
            if (var3.kd.ax() && KryptonClient.lr.field_1724 != null && KryptonClient.lr.field_1755 == null && (class_2392 = KryptonClient.lr.field_1765) instanceof class_3966 && (class_12972 = (var4 = (class_3966)class_2392).method_17782()) instanceof class_1657 && var3.vo(var7 = (class_1657)class_12972)) {
                var2.li();
            }
        }
    }

    @Inject(method={"method_1590"}, at={@At(value="HEAD")}, cancellable=true)
    private void onBlockBreaking(boolean var1, CallbackInfo var2) {
        BlockBreakingEvent var3 = new BlockBreakingEvent();
        EventBus.ae(var3);
        if (var3.ay()) {
            var2.cancel();
        }
    }

    @Inject(method={"method_1507"}, at={@At(value="HEAD")}, cancellable=true)
    private void onSetScreen(class_437 var1, CallbackInfo var2) {
        ScreenOpenEvent var3 = new ScreenOpenEvent(var1);
        EventBus.ae(var3);
        if (var3.ay()) {
            var2.cancel();
        }
    }

    @Inject(method={"<init>"}, at={@At(value="TAIL")})
    private void onInit(CallbackInfo var1) {
        KryptonClient.euq.ouo();
    }
}

