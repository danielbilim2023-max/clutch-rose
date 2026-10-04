package dev.clutch.mixin;

import dev.clutch.event.impl.EventChunkData;
import dev.clutch.event.impl.EventChunkUnload;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.world.ClientChunkManager;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.packet.s2c.play.ChunkData;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.Heightmap;
import net.minecraft.world.chunk.WorldChunk;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Map;
import java.util.function.Consumer;

@Environment(EnvType.CLIENT)
@Mixin(ClientChunkManager.class)
public class ClientChunkManagerMixin {

   @Inject(
      method = "loadChunkFromPacket",
      at = @At("RETURN")
   )
   private void onLoadChunkFromPacket(int x, int z, PacketByteBuf buf, Map<Heightmap.Type, long[]> heightmaps, Consumer<ChunkData.BlockEntityVisitor> consumer, CallbackInfoReturnable<WorldChunk> cir) {
      WorldChunk chunk = cir.getReturnValue();
      if (chunk != null) {
         EventChunkData event = new EventChunkData(chunk, x, z);
         event.hook();
      }
   }

   @Inject(
      method = "unload",
      at = @At("HEAD")
   )
   private void onUnload(ChunkPos pos, CallbackInfo ci) {
      EventChunkUnload event = new EventChunkUnload(pos);
      event.hook();
   }
}
