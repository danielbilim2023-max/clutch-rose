/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.channel.ChannelHandler
 *  io.netty.channel.ChannelPipeline
 *  net.minecraft.class_2535
 *  net.minecraft.class_2547
 *  net.minecraft.class_2596
 *  net.minecraft.class_2598
 *  net.minecraft.class_8762
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.krypton.mixin;

import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelPipeline;
import java.net.InetSocketAddress;
import kr.EventBus;
import kr.PacketReceiveEvent;
import kr.PacketSendEvent;
import kr.Proxy;
import kr.Socks4ProxyHandler;
import kr.Socks5ProxyHandler;
import kr.SocksVersion;
import net.minecraft.class_2535;
import net.minecraft.class_2547;
import net.minecraft.class_2596;
import net.minecraft.class_2598;
import net.minecraft.class_8762;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_2535.class})
public class ClientConnectionMixin {
    @Inject(method={"method_10759"}, at={@At(value="HEAD")}, cancellable=true)
    private static <T extends class_2547> void onPacketReceive(class_2596<T> var0, class_2547 var1, CallbackInfo var2) {
        PacketReceiveEvent var3 = new PacketReceiveEvent(var0);
        EventBus.ae(var3);
        if (var3.ay()) {
            var2.cancel();
        }
    }

    @Inject(method={"method_10743(Lnet/minecraft/class_2596;)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void onPacketSend(class_2596<?> var1, CallbackInfo var2) {
        PacketSendEvent var3 = new PacketSendEvent(var1);
        EventBus.ae(var3);
        if (var3.ay()) {
            var2.cancel();
        }
    }

    @Inject(method={"method_48311"}, at={@At(value="RETURN")}, require=0)
    private static void injectProxy(ChannelPipeline var0, class_2598 var1, boolean var2, class_8762 var3, CallbackInfo var4) {
        Proxy var5;
        if (var1 == class_2598.field_11942 && !var2 && (var5 = Proxy.wep()) != null && var5.isEnabled() && !var5.kxe.kk().isBlank()) {
            int var6;
            try {
                var6 = Integer.parseInt(var5.mto.kk().trim());
            }
            catch (NumberFormatException var10) {
                return;
            }
            if (var6 >= 1 && var6 <= 65535) {
                InetSocketAddress var7 = new InetSocketAddress(var5.kxe.kk(), var6);
                String var8 = var5.erd.kk();
                String var9 = var5.eph.kk();
                if (var5.uhu.zke(SocksVersion.ktd)) {
                    var0.addFirst("socks-proxy", (ChannelHandler)(var8.isBlank() ? new Socks4ProxyHandler(var7) : new Socks4ProxyHandler(var7, var8)));
                } else {
                    var0.addFirst("socks-proxy", (ChannelHandler)(var8.isBlank() ? new Socks5ProxyHandler(var7) : new Socks5ProxyHandler(var7, var8, var9)));
                }
            }
        }
    }
}

