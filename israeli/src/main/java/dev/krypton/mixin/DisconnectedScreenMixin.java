/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2561
 *  net.minecraft.class_310
 *  net.minecraft.class_412
 *  net.minecraft.class_4185
 *  net.minecraft.class_4185$class_7840
 *  net.minecraft.class_419
 *  net.minecraft.class_437
 *  net.minecraft.class_442
 *  net.minecraft.class_639
 *  net.minecraft.class_642
 *  net.minecraft.class_8021
 *  net.minecraft.class_8667
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.krypton.mixin;

import kr.AutoReconnect;
import kr.KryptonClient;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_412;
import net.minecraft.class_4185;
import net.minecraft.class_419;
import net.minecraft.class_437;
import net.minecraft.class_442;
import net.minecraft.class_639;
import net.minecraft.class_642;
import net.minecraft.class_8021;
import net.minecraft.class_8667;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_419.class})
public abstract class DisconnectedScreenMixin
extends class_437 {
    @Shadow
    @Final
    private class_8667 field_44552;
    @Unique
    private class_4185 reconnectBtn;
    @Unique
    private double time;

    protected DisconnectedScreenMixin(class_2561 var1) {
        super(var1);
    }

    @Inject(method={"method_25426"}, at={@At(value="INVOKE", target="Lnet/minecraft/class_8667;method_48222()V", shift=At.Shift.BEFORE)})
    private void addButtons(CallbackInfo var1) {
        AutoReconnect var2 = this.getAutoReconnect();
        if (var2 != null) {
            this.time = var2.xbd() * 20.0;
            if (var2.btr() != null && !var2.dyh()) {
                this.reconnectBtn = new class_4185.class_7840((class_2561)class_2561.method_43470((String)this.getText()), var1x -> this.tryConnecting()).method_46431();
                this.field_44552.method_52736((class_8021)this.reconnectBtn);
            }
        }
    }

    public void method_25393() {
        AutoReconnect var1 = this.getAutoReconnect();
        if (var1 != null && var1.isEnabled() && var1.btr() != null) {
            if (this.time <= 0.0) {
                this.tryConnecting();
            } else {
                this.time -= 1.0;
                if (this.reconnectBtn != null) {
                    this.reconnectBtn.method_25355((class_2561)class_2561.method_43470((String)this.getText()));
                }
            }
        }
    }

    @Unique
    private AutoReconnect getAutoReconnect() {
        return KryptonClient.euq != null && KryptonClient.euq.xp() != null ? (AutoReconnect)KryptonClient.euq.xp().is(AutoReconnect.class) : null;
    }

    @Unique
    private String getText() {
        AutoReconnect var1 = this.getAutoReconnect();
        Object var2 = "Reconnect";
        if (var1 != null && var1.isEnabled()) {
            var2 = (String)var2 + " " + String.format("(%.1f)", this.time / 20.0);
        }
        return var2;
    }

    @Unique
    private void tryConnecting() {
        AutoReconnect var1 = this.getAutoReconnect();
        if (var1 != null && var1.btr() != null) {
            class_412.method_36877((class_437)new class_442(), (class_310)this.field_22787, (class_639)var1.btr(), (class_642)var1.mwv(), (boolean)false, null);
        }
    }
}

