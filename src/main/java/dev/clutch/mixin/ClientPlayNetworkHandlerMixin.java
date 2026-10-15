package dev.clutch.mixin;

import dev.clutch.Client;
import dev.clutch.module.impl.player.BlockEntityDebug;
import dev.clutch.module.impl.player.StorageESP;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDataS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerRespawnS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Environment(EnvType.CLIENT)
@Mixin(ClientPlayNetworkHandler.class)
public abstract class ClientPlayNetworkHandlerMixin {
   @Inject(method = "onPlayerRespawn", at = @At("HEAD"), require = 0)
   private void clutch$clearStoragePositions(PlayerRespawnS2CPacket packet, CallbackInfo ci) {
      if (Client.get() == null || Client.get().moduleManager() == null) return;
      StorageESP storage = Client.get().moduleManager().get(StorageESP.class);
      if (storage != null && storage.isEnabled()) storage.clearPositions();
   }

   @Inject(method = "onBlockEntityUpdate", at = @At("HEAD"), require = 0)
   private void clutch$trackSuspiciousBlockEntity(BlockEntityUpdateS2CPacket packet, CallbackInfo ci) {
      BlockEntityDebug debug = getDebug();
      if (debug != null && debug.isEnabled()) debug.onBlockEntityUpdate(packet);
   }

   @Inject(method = "onChunkData", at = @At("RETURN"), require = 0)
   private void clutch$scanChunkData(ChunkDataS2CPacket packet, CallbackInfo ci) {
      BlockEntityDebug debug = getDebug();
      if (debug != null && debug.isEnabled()) {
         debug.onChunkDataPost(packet.getChunkX(), packet.getChunkZ());
      }
   }

   private static BlockEntityDebug getDebug() {
      if (Client.get() == null || Client.get().moduleManager() == null) return null;
      return Client.get().moduleManager().get(BlockEntityDebug.class);
   }
}
