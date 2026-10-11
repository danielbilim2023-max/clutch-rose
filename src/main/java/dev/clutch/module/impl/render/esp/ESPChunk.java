package dev.clutch.module.impl.render.esp;

import java.util.HashMap;
import java.util.Map;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Heightmap;
import net.minecraft.world.chunk.WorldChunk;
import net.minecraft.client.render.VertexConsumer;
import org.joml.Matrix4f;
import dev.clutch.utils.IMinecraft;
import java.util.Set;

@Environment(EnvType.CLIENT)
public class ESPChunk implements IMinecraft {
   private final int x;
   private final int z;
   public Map<Long, ESPBlock> blocks;

   public ESPChunk(int x, int z) {
      this.x = x;
      this.z = z;
   }

   public ESPBlock get(int x, int y, int z) {
      return this.blocks == null ? null : this.blocks.get(ESPBlock.getKey(x, y, z));
   }

   public void add(BlockPos pos, boolean update) {
      ESPBlock block = new ESPBlock(pos.getX(), pos.getY(), pos.getZ());
      if (this.blocks == null) {
         this.blocks = new HashMap<>(64);
      }
      this.blocks.put(ESPBlock.getKey(pos), block);
      if (update) {
         block.update();
      }
   }

   public void add(BlockPos pos) {
      this.add(pos, true);
   }

   public void remove(BlockPos pos) {
      if (this.blocks != null) {
         ESPBlock block = this.blocks.remove(ESPBlock.getKey(pos));
         if (block != null && block.group != null) {
            block.group.remove(block);
         }
      }
   }

   public void update() {
      if (this.blocks != null) {
         for (ESPBlock block : this.blocks.values()) {
            block.update();
         }
      }
   }

   public void update(int x, int y, int z) {
      if (this.blocks != null) {
         ESPBlock block = this.blocks.get(ESPBlock.getKey(x, y, z));
         if (block != null) {
            block.update();
         }
      }
   }

   public int size() {
      return this.blocks == null ? 0 : this.blocks.size();
   }

   public boolean shouldBeDeleted(ChunkPos center, int viewDist) {
      return this.x > center.x + viewDist || this.x < center.x - viewDist
         || this.z > center.z + viewDist || this.z < center.z - viewDist;
   }

   public void render(Matrix4f matrix, Vec3d cam, VertexConsumer fill, VertexConsumer lines) {
      if (this.blocks != null) {
         for (ESPBlock block : this.blocks.values()) {
            block.render(matrix, cam, fill, lines);
         }
      }
   }

   public double distanceSq(Vec3d eye) {
      double dx = (double) ((this.x << 4) + 8) - eye.x;
      double dz = (double) ((this.z << 4) + 8) - eye.z;
      return dx * dx + dz * dz;
   }

   public static ESPChunk searchChunk(WorldChunk chunk, Set<Block> wanted, int bottomY) {
      ESPChunk schunk = new ESPChunk(chunk.getPos().x, chunk.getPos().z);
      if (wanted == null || wanted.isEmpty()) return schunk;
      BlockPos.Mutable cursor = new BlockPos.Mutable();
      int startX = chunk.getPos().getStartX();
      int startZ = chunk.getPos().getStartZ();
      for (int x = 0; x < 16; x++) {
         for (int z = 0; z < 16; z++) {
            int height = chunk.getHeightmap(Heightmap.Type.MOTION_BLOCKING).get(x, z);
            for (int y = bottomY; y < height; y++) {
               cursor.set(startX + x, y, startZ + z);
               BlockState bs = chunk.getBlockState(cursor);
               if (wanted.contains(bs.getBlock())) {
                  schunk.add(cursor, false);
               }
            }
         }
      }
      return schunk;
   }
}
