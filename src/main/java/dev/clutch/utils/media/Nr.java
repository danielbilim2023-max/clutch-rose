package dev.clutch.utils.media;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.ChunkStatus;
import dev.clutch.auth.StrDec;

@Environment(EnvType.CLIENT)
public final class Nr {
   private static Entity f1308;

   public static boolean validate() {
      if (f1308 == null) {
         return false;
      } else {
         MinecraftClient v0 = MinecraftClient.getInstance();
         label35:
         if (v0.player != null && v0.world != null && !f1308.isRemoved() && f1308.getEntityWorld() == v0.world) {
            if (f1308 instanceof LivingEntity v1 && !v1.isAlive()) {
               break label35;
            }

            if (v0.getCameraEntity() != f1308) {
               v0.setCameraEntity(f1308);
            }

            return false;
         }

         stop();
         return true;
      }
   }

   public static Entity getTarget() {

      int v0 = -565463346;

      return f1308;
   }

   public static int chunksInSquare(int radius) {
      int v1 = radius * 2 + 1;

      return v1 * v1;
   }

   public static int loadedChunksAround(Entity entity, int radius) {
      MinecraftClient v2 = MinecraftClient.getInstance();

      if (entity != null && v2.world != null) {
         ChunkPos v3 = entity.getChunkPos();
         int v4 = 0;

         for (int v5 = -radius; v5 <= radius; v5++) {
            for (int v6 = -radius; v6 <= radius; v6++) {
               if (v2.world.getChunkManager().getChunk(v3.x + v5, v3.z + v6, ChunkStatus.FULL, false) != null) {
                  v4++;
               }
            }
         }

         return v4;
      } else {
         return 0;
      }
   }

   private Nr() {
   }

   public static boolean isActive() {
      boolean v4;
      if (f1308 != null) {

         v4 = true;
      } else {
         v4 = false;
      }

      return v4;
   }

   public static boolean start(Entity entity) {
      MinecraftClient v1 = MinecraftClient.getInstance();
      if (entity == null || v1.player == null || v1.world == null) {
         return false;
      } else if (entity != v1.player && !entity.isRemoved()) {
         f1308 = entity;

         v1.setCameraEntity(entity);
         if (v1.worldRenderer != null) {
            v1.worldRenderer.scheduleTerrainUpdate();
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean isTerrainLoaded(Entity entity) {
      MinecraftClient v1 = MinecraftClient.getInstance();

      if (entity != null && v1.world != null) {
         ChunkPos v2 = entity.getChunkPos();
         return v1.world.getChunkManager().getChunk(v2.x, v2.z, ChunkStatus.FULL, false) != null;
      } else {
         return false;
      }
   }

   public static void stop() {
      MinecraftClient v0 = MinecraftClient.getInstance();
      f1308 = null;

      if (v0.player != null) {
         v0.setCameraEntity(v0.player);
      }
   }

   public static void reset() {
      f1308 = null;
   }

   
}
