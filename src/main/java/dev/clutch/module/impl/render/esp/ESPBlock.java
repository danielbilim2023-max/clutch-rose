package dev.clutch.module.impl.render.esp;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.client.render.VertexConsumer;
import org.joml.Matrix4f;
import dev.clutch.module.impl.render.BlockESP;
import dev.clutch.utils.IMinecraft;

@Environment(EnvType.CLIENT)
public class ESPBlock implements IMinecraft {
   public static final int FO = 2;
   public static final int FO_RI = 4;
   public static final int RI = 8;
   public static final int BA_RI = 16;
   public static final int BA = 32;
   public static final int BA_LE = 64;
   public static final int LE = 128;
   public static final int FO_LE = 256;
   public static final int TO = 512;
   public static final int TO_FO = 1024;
   public static final int TO_BA = 2048;
   public static final int TO_RI = 4096;
   public static final int TO_LE = 8192;
   public static final int BO = 16384;
   public static final int BO_FO = 32768;
   public static final int BO_BA = 65536;
   public static final int BO_RI = 131072;
   public static final int BO_LE = 262144;
   public static final int[] SIDES = new int[]{FO, BA, LE, RI, TO, BO};
   public final int x;
   public final int y;
   public final int z;
   private BlockState state;
   public int neighbours;
   public ESPGroup group;
   public boolean loaded = true;

   public ESPBlock(int x, int y, int z) {
      this.x = x;
      this.y = y;
      this.z = z;
   }

   public ESPBlock getSideBlock(int side) {
      BlockESP esp = BlockESP.getInstance();
      if (esp == null) return null;
      switch (side) {
         case FO:
            return esp.getBlock(this.x, this.y, this.z + 1);
         case RI:
            return esp.getBlock(this.x + 1, this.y, this.z);
         case BA:
            return esp.getBlock(this.x, this.y, this.z - 1);
         case LE:
            return esp.getBlock(this.x - 1, this.y, this.z);
         case TO:
            return esp.getBlock(this.x, this.y + 1, this.z);
         case BO:
            return esp.getBlock(this.x, this.y - 1, this.z);
         default:
            return null;
      }
   }

   private void assignGroup() {
      BlockESP esp = BlockESP.getInstance();
      if (esp == null || this.state == null) return;
      ESPGroup firstGroup = null;
      for (int side : SIDES) {
         if ((this.neighbours & side) == side) {
            ESPBlock neighbour = this.getSideBlock(side);
            if (neighbour != null && neighbour.group != null) {
               if (firstGroup == null) {
                  firstGroup = neighbour.group;
               } else if (firstGroup != neighbour.group) {
                  firstGroup.merge(neighbour.group);
               }
            }
         }
      }
      if (firstGroup == null) {
         firstGroup = esp.newGroup(this.state.getBlock());
      }
      firstGroup.add(this);
   }

   public void update() {
      if (EventItemUse.world == null) return;
      BlockPos.Mutable cursor = new BlockPos.Mutable();
      this.state = EventItemUse.world.getBlockState(cursor.set(this.x, this.y, this.z));
      this.neighbours = 0;
      if (this.isNeighbour(cursor, Direction.SOUTH)) this.neighbours |= FO;
      if (this.isNeighbourDiagonal(cursor, 1, 0, 1)) this.neighbours |= FO_RI;
      if (this.isNeighbour(cursor, Direction.EAST)) this.neighbours |= RI;
      if (this.isNeighbourDiagonal(cursor, 1, 0, -1)) this.neighbours |= BA_RI;
      if (this.isNeighbour(cursor, Direction.NORTH)) this.neighbours |= BA;
      if (this.isNeighbourDiagonal(cursor, -1, 0, -1)) this.neighbours |= BA_LE;
      if (this.isNeighbour(cursor, Direction.WEST)) this.neighbours |= LE;
      if (this.isNeighbourDiagonal(cursor, -1, 0, 1)) this.neighbours |= FO_LE;
      if (this.isNeighbour(cursor, Direction.UP)) this.neighbours |= TO;
      if (this.isNeighbourDiagonal(cursor, 0, 1, 1)) this.neighbours |= TO_FO;
      if (this.isNeighbourDiagonal(cursor, 0, 1, -1)) this.neighbours |= TO_BA;
      if (this.isNeighbourDiagonal(cursor, 1, 1, 0)) this.neighbours |= TO_RI;
      if (this.isNeighbourDiagonal(cursor, -1, 1, 0)) this.neighbours |= TO_LE;
      if (this.isNeighbour(cursor, Direction.DOWN)) this.neighbours |= BO;
      if (this.isNeighbourDiagonal(cursor, 0, -1, 1)) this.neighbours |= BO_FO;
      if (this.isNeighbourDiagonal(cursor, 0, -1, -1)) this.neighbours |= BO_BA;
      if (this.isNeighbourDiagonal(cursor, 1, -1, 0)) this.neighbours |= BO_RI;
      if (this.isNeighbourDiagonal(cursor, -1, -1, 0)) this.neighbours |= BO_LE;
      if (this.group == null) {
         this.assignGroup();
      }
   }

   private boolean isNeighbour(BlockPos.Mutable cursor, Direction dir) {
      cursor.set(this.x + dir.getOffsetX(), this.y + dir.getOffsetY(), this.z + dir.getOffsetZ());
      BlockState neighbourState = EventItemUse.world.getBlockState(cursor);
      if (neighbourState.getBlock() != this.state.getBlock()) return false;
      VoxelShape full = VoxelShapes.fullCube();
      VoxelShape shape = this.state.getOutlineShape(EventItemUse.world, cursor);
      VoxelShape neighbourShape = neighbourState.getOutlineShape(EventItemUse.world, cursor);
      if (shape.isEmpty()) shape = full;
      if (neighbourShape.isEmpty()) neighbourShape = full;
      switch (dir) {
         case SOUTH:
            return shape.getMax(Direction.Axis.Z) == 1.0D && neighbourShape.getMin(Direction.Axis.Z) == 0.0D;
         case NORTH:
            return shape.getMin(Direction.Axis.Z) == 0.0D && neighbourShape.getMax(Direction.Axis.Z) == 1.0D;
         case EAST:
            return shape.getMax(Direction.Axis.X) == 1.0D && neighbourShape.getMin(Direction.Axis.X) == 0.0D;
         case WEST:
            return shape.getMin(Direction.Axis.X) == 0.0D && neighbourShape.getMax(Direction.Axis.X) == 1.0D;
         case UP:
            return shape.getMax(Direction.Axis.Y) == 1.0D && neighbourShape.getMin(Direction.Axis.Y) == 0.0D;
         case DOWN:
            return shape.getMin(Direction.Axis.Y) == 0.0D && neighbourShape.getMax(Direction.Axis.Y) == 1.0D;
         default:
            return false;
      }
   }

   private boolean isNeighbourDiagonal(BlockPos.Mutable cursor, int ox, int oy, int oz) {
      cursor.set(this.x + ox, this.y + oy, this.z + oz);
      return this.state.getBlock() == EventItemUse.world.getBlockState(cursor).getBlock();
   }

   public double distanceSq(Vec3d eye) {
      double dx = (double) this.x + 0.5D - eye.x;
      double dy = (double) this.y + 0.5D - eye.y;
      double dz = (double) this.z + 0.5D - eye.z;
      return dx * dx + dy * dy + dz * dz;
   }

   public void render(Matrix4f matrix, Vec3d cam, VertexConsumer fill, VertexConsumer lines) {
      BlockESP esp = BlockESP.getInstance();
      if (esp == null || this.state == null) return;
      if (esp.hiddenByY(this.y)) return;
      double half = esp.boxScale() / 2.0D;
      float x1 = (float) ((double) this.x + 0.5D - half - cam.x);
      float y1 = (float) ((double) this.y + 0.5D - half - cam.y);
      float z1 = (float) ((double) this.z + 0.5D - half - cam.z);
      float x2 = (float) ((double) this.x + 0.5D + half - cam.x);
      float y2 = (float) ((double) this.y + 0.5D + half - cam.y);
      float z2 = (float) ((double) this.z + 0.5D + half - cam.z);
      ESPBlockData data = esp.getBlockData(this.state.getBlock());
      boolean sides = !data.shapeMode.equalsIgnoreCase("Lines");
      boolean edges = !data.shapeMode.equalsIgnoreCase("Sides");
      if (sides) {
         int[] c = ESPBlock.rgba(data.sideRgb, esp.sideAlphaEff());
         drawFaces(fill, matrix, x1, y1, z1, x2, y2, z2, c[0], c[1], c[2], c[3]);
      }
      if (edges) {
         int[] c = ESPBlock.rgba(data.lineRgb, esp.lineAlphaEff());
         drawEdges(lines, matrix, x1, y1, z1, x2, y2, z2, c[0], c[1], c[2], c[3]);
      }
   }

   public static int[] rgba(int packed, int alpha) {
      return new int[]{packed >> 16 & 255, packed >> 8 & 255, packed & 255, Math.max(0, Math.min(255, alpha))};
   }

   public static long getKey(int x, int y, int z) {
      return (long) y << 16 | (long) (z & 15) << 8 | (long) (x & 15);
   }

   public static long getKey(BlockPos pos) {
      return getKey(pos.getX(), pos.getY(), pos.getZ());
   }

   private static void drawFaces(VertexConsumer b, Matrix4f m, float x0, float y0, float z0, float x1, float y1, float z1, int r, int g, int bCol, int a) {
      b.vertex(m, x0, y0, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y0, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y0, z1).color(r, g, bCol, a);
      b.vertex(m, x0, y0, z1).color(r, g, bCol, a);

      b.vertex(m, x0, y1, z0).color(r, g, bCol, a);
      b.vertex(m, x0, y1, z1).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z1).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z0).color(r, g, bCol, a);

      b.vertex(m, x0, y0, z0).color(r, g, bCol, a);
      b.vertex(m, x0, y1, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y0, z0).color(r, g, bCol, a);

      b.vertex(m, x0, y0, z1).color(r, g, bCol, a);
      b.vertex(m, x1, y0, z1).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z1).color(r, g, bCol, a);
      b.vertex(m, x0, y1, z1).color(r, g, bCol, a);

      b.vertex(m, x0, y0, z0).color(r, g, bCol, a);
      b.vertex(m, x0, y0, z1).color(r, g, bCol, a);
      b.vertex(m, x0, y1, z1).color(r, g, bCol, a);
      b.vertex(m, x0, y1, z0).color(r, g, bCol, a);

      b.vertex(m, x1, y0, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z1).color(r, g, bCol, a);
      b.vertex(m, x1, y0, z1).color(r, g, bCol, a);
   }

   private static void drawEdges(VertexConsumer b, Matrix4f m, float x0, float y0, float z0, float x1, float y1, float z1, int r, int g, int bCol, int a) {
      edge(b, m, x0, y0, z0, x1, y0, z0, r, g, bCol, a);
      edge(b, m, x1, y0, z0, x1, y0, z1, r, g, bCol, a);
      edge(b, m, x1, y0, z1, x0, y0, z1, r, g, bCol, a);
      edge(b, m, x0, y0, z1, x0, y0, z0, r, g, bCol, a);
      edge(b, m, x0, y1, z0, x1, y1, z0, r, g, bCol, a);
      edge(b, m, x1, y1, z0, x1, y1, z1, r, g, bCol, a);
      edge(b, m, x1, y1, z1, x0, y1, z1, r, g, bCol, a);
      edge(b, m, x0, y1, z1, x0, y1, z0, r, g, bCol, a);
      edge(b, m, x0, y0, z0, x0, y1, z0, r, g, bCol, a);
      edge(b, m, x1, y0, z0, x1, y1, z0, r, g, bCol, a);
      edge(b, m, x1, y0, z1, x1, y1, z1, r, g, bCol, a);
      edge(b, m, x0, y0, z1, x0, y1, z1, r, g, bCol, a);
   }

   private static void edge(VertexConsumer b, Matrix4f m, float x0, float y0, float z0, float x1, float y1, float z1, int r, int g, int bCol, int a) {
      b.vertex(m, x0, y0, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z1).color(r, g, bCol, a);
   }
}
