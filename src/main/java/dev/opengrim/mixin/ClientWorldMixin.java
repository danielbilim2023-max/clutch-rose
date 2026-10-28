package dev.opengrim.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import dev.opengrim.event.EventBus;
import dev.opengrim.event.impl.DisconnectEvent;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.text.Text;

/**
 * Port of the original shell's {@code ClientWorldEventBridgeMixin.offline$disconnect}
 * (analysis/decompiled/bootstrap/mixin/accessors/ClientWorldEventBridgeMixin.java:53-64):
 * {@code ClientWorld.disconnect(Text)} fires the bare {@code sixtwo.gM} event
 * before the world tears down. Modules that subscribe while enabled receive it
 * in {@code @hG} registration order, as in the original.
 */
@Mixin(ClientWorld.class)
public class ClientWorldMixin {
	@Inject(method = "disconnect", at = @At("HEAD"))
	private void opengrim$disconnect(Text reason, CallbackInfo ci) {
		EventBus.get().post(new DisconnectEvent());
	}
}
