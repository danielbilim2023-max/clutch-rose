package dev.clutch.module.impl.render.esp;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.util.math.Vec3d;
import dev.clutch.module.impl.render.BlockESP;

@Environment(EnvType.CLIENT)
public class ESPGroup {
   private final BlockESP blockEsp;
   private final Block block;
   public final List<ESPBlock> blocks = new ArrayList<>();
   private double sumX;
   private double sumY;
   private double sumZ;

   public ESPGroup(BlockESP blockEsp, Block block) {
      this.blockEsp = blockEsp;
      this.block = block;
   }

   public Block getBlock() {
      return this.block;
   }

   public List<ESPBlock> getBlocks() {
      return this.blocks;
   }

   public double centroidX() {
      return this.blocks.isEmpty() ? 0.0D : this.sumX / (double) this.blocks.size() + 0.5D;
   }

   public double centroidY() {
      return this.blocks.isEmpty() ? 0.0D : this.sumY / (double) this.blocks.size() + 0.5D;
   }

   public double centroidZ() {
      return this.blocks.isEmpty() ? 0.0D : this.sumZ / (double) this.blocks.size() + 0.5D;
   }

   public void add(ESPBlock block, boolean removeFromOld, boolean splitGroup) {
      this.blocks.add(block);
      this.sumX += (double) block.x;
      this.sumY += (double) block.y;
      this.sumZ += (double) block.z;
      if (block.group != null && removeFromOld) {
         block.group.remove(block, splitGroup);
      }
      block.group = this;
   }

   public void add(ESPBlock block) {
      this.add(block, true, true);
   }

   public void remove(ESPBlock block, boolean splitGroup) {
      this.blocks.remove(block);
      this.sumX -= (double) block.x;
      this.sumY -= (double) block.y;
      this.sumZ -= (double) block.z;
      if (this.blocks.isEmpty()) {
         this.blockEsp.removeGroup(block.group);
      } else if (splitGroup) {
         this.trySplit(block);
      }
   }

   public void remove(ESPBlock block) {
      this.remove(block, true);
   }

   private void trySplit(ESPBlock block) {
      Set<ESPBlock> neighbours = new HashSet<>(6);
      for (int side : ESPBlock.SIDES) {
         if ((block.neighbours & side) == side) {
            ESPBlock b = block.getSideBlock(side);
            if (b != null) neighbours.add(b);
         }
      }
      if (neighbours.size() > 1) {
         Set<ESPBlock> remainingBlocks = new HashSet<>(this.blocks);
         Queue<ESPBlock> blocksToCheck = new ArrayDeque<>();
         blocksToCheck.offer(this.blocks.get(0));
         remainingBlocks.remove(this.blocks.get(0));
         neighbours.remove(this.blocks.get(0));
         label:
         while (!blocksToCheck.isEmpty()) {
            ESPBlock b = blocksToCheck.poll();
            for (int side : ESPBlock.SIDES) {
               if ((b.neighbours & side) == side) {
                  ESPBlock neighbour = b.getSideBlock(side);
                  if (neighbour != null && remainingBlocks.contains(neighbour)) {
                     blocksToCheck.offer(neighbour);
                     remainingBlocks.remove(neighbour);
                     neighbours.remove(neighbour);
                     if (neighbours.isEmpty()) break label;
                  }
               }
            }
         }
         if (!neighbours.isEmpty()) {
            ESPGroup group = this.blockEsp.newGroup(this.block);
            for (Iterator<ESPBlock> it = remainingBlocks.iterator(); it.hasNext();) {
               ESPBlock b = it.next();
               group.add(b, false, false);
               this.sumX -= (double) b.x;
               this.sumY -= (double) b.y;
               this.sumZ -= (double) b.z;
            }
            this.blocks.removeIf(remainingBlocks::contains);
            if (neighbours.size() > 1) {
               block.neighbours = 0;
               for (ESPBlock b : neighbours) {
                  int x = b.x - block.x;
                  if (x == 1) block.neighbours |= ESPBlock.RI;
                  else if (x == -1) block.neighbours |= ESPBlock.LE;
                  int y = b.y - block.y;
                  if (y == 1) block.neighbours |= ESPBlock.TO;
                  else if (y == -1) block.neighbours |= ESPBlock.BO;
                  int z = b.z - block.z;
                  if (z == 1) block.neighbours |= ESPBlock.FO;
                  else if (z == -1) block.neighbours |= ESPBlock.BA;
               }
               group.trySplit(block);
            }
         }
      }
   }

   public double distanceSq(Vec3d eye) {
      int count = this.blocks.size();
      if (count == 0) return 0.0D;
      double dx = this.sumX / (double) count + 0.5D - eye.x;
      double dy = this.sumY / (double) count + 0.5D - eye.y;
      double dz = this.sumZ / (double) count + 0.5D - eye.z;
      return dx * dx + dy * dy + dz * dz;
   }

   public void merge(ESPGroup group) {
      for (ESPBlock block : group.blocks) {
         this.add(block, false, false);
      }
      this.blockEsp.removeGroup(group);
   }
}
