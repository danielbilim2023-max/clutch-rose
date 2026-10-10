package dev.clutch.utils.light;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.network.packet.s2c.play.LightData;
import java.util.concurrent.ConcurrentLinkedQueue;

@Environment(EnvType.CLIENT)
public final class ChunkPacketIntake {
   public static final ConcurrentLinkedQueue<PendingLight> QUEUE = new ConcurrentLinkedQueue<>();

   private ChunkPacketIntake() {
   }

   public static void offer(int chunkX, int chunkZ, LightData data) {
      if (data == null) {
         return;
      }
      QUEUE.offer(new PendingLight(chunkX, chunkZ, data, System.nanoTime()));
   }

   public record PendingLight(int chunkX, int chunkZ, LightData data, long arrivalNanos) {
   }
}
