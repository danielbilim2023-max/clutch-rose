package dev.clutch.module.impl.donut;

import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventChunkData;
import dev.clutch.event.impl.EventChunkUnload;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.utils.render.Render3DUtils;

/**
 * Finds enclosed surface shafts — 1x1 or 3x1 air columns walled in on every side —
 * and fills them with solid white boxes.
 *
 * <p>Three rules matter, and they are what make this useful rather than noisy:</p>
 * <ul>
 *   <li><b>Depth &gt; 2.</b> A run must be at least three blocks tall to count.</li>
 *   <li><b>Must reach the surface.</b> Nothing solid may sit anywhere above the run, so
 *       it is open to the sky. A random pocket buried in a cave, with rock overhead,
 *       is rejected.</li>
 *   <li><b>Fully enclosed sides.</b> Every side block of every level of the run must be
 *       solid, so open cave floor does not qualify.</li>
 * </ul>
 *
 * <p><b>When it updates.</b> Results are cached per chunk and only refreshed when they
 * can actually have changed: when a chunk is (re)loaded, when a chunk unloads, and on
 * a world change / relog (everything is dropped and the loaded chunks are re-queued).
 * There is no continuous re-scan, so the boxes hold steady and cost nothing while you
 * just stand there.</p>
 *
 * <p><b>Cost per scan.</b> Each chunk resolves its columns once into a PASSABLE/SOLID
 * grid (the source re-ran {@code getCollisionShape} dozens of times per block), empty
 * sections fill in O(1), and the grid buffers are reused across chunks. Scanning runs
 * on one daemon thread.</p>
 */
@ModuleAnnotation(name = "Hole ESP", category = Category.PLAYER, desc = "Shows surface holes to check if someone has already found the base")
@Environment(EnvType.CLIENT)
public class HoleESP extends Module {
   /** 16x16 chunk plus a one-block ring so neighbour probes stay in bounds. */
   private static final int GRID = 18;
   private static final int RING = 1;
   private static final byte PASSABLE = 1;
   private static final byte SOLID = 2;
   private static final int NONE = Integer.MIN_VALUE;
   private static final int WHITE = 0xFFFFFF;

   public static HoleESP INSTANCE;

   public final SliderSetting minDepth = new SliderSetting(this, "Min Depth", 3.0F, 3.0F, 20.0F, 1.0F);
   public final BooleanSetting holes1x1 = new BooleanSetting(this, "1x1 Holes", true);
   public final BooleanSetting holes3x1 = new BooleanSetting(this, "3x1 Holes", true);
   public final SliderSetting alpha = new SliderSetting(this, "Alpha", 255.0F, 0.0F, 255.0F, 5.0F);

   private final ConcurrentHashMap<Long, ChunkHoles> holes = new ConcurrentHashMap<>();

   private volatile ExecutorService executor;
   private ClientWorld lastWorld;

   // Worker-thread confined scratch state (single-threaded executor).
   private ClientWorld scanWorld;
   private byte[] grid;
   private int[] topSolid;
   private int gridMinY;
   private int gridHeight;
   private int scanChunkX;
   private int scanChunkZ;

   public HoleESP() {
      super();
      INSTANCE = this;
   }

   @Override
   protected void onEnable() {
      this.startExecutor();
      this.refresh(EventItemUse.world);
      super.onEnable();
   }

   @Override
   protected void onDisable() {
      ExecutorService current = this.executor;
      if (current != null) {
         current.shutdownNow();
         this.executor = null;
      }
      this.holes.clear();
      this.lastWorld = null;
      super.onDisable();
   }

   /** A fresh chunk arrived: scan it. */
   @EventTarget
   public void onChunkData(EventChunkData event) {
      WorldChunk chunk = event.getChunk();
      if (chunk == null) return;
      this.submit(EventItemUse.world, chunk, event.getChunkX(), event.getChunkZ());
   }

   /** A chunk left: forget everything it told us. */
   @EventTarget
   public void onChunkUnload(EventChunkUnload event) {
      this.holes.remove(event.getPos().toLong());
   }

   public void render(MatrixStack matrices, Vec3d camera) {
      ClientWorld world = EventItemUse.world;
      if (world == null || EventItemUse.player == null) return;

      // World change / relog: drop the old world's knowledge and re-queue what is loaded.
      if (world != this.lastWorld) {
         this.lastWorld = world;
         this.refresh(world);
      }
      if (this.holes.isEmpty()) return;

      int alphaValue = Math.round(this.alpha.getValue());
      int argb = (alphaValue << 24) | WHITE;
      int viewDistance = EventItemUse.options.getClampedViewDistance();
      int playerChunkX = EventItemUse.player.getBlockX() >> 4;
      int playerChunkZ = EventItemUse.player.getBlockZ() >> 4;
      boolean render1x1 = this.holes1x1.getValue();
      boolean render3x1 = this.holes3x1.getValue();
      if (!render1x1 && !render3x1) return;

      Render3DUtils renderer = Render3DUtils.getFrame();
      boolean localRenderer = renderer == null;
      if (localRenderer) renderer = new Render3DUtils(matrices);

      double cameraX = camera.x;
      double cameraY = camera.y;
      double cameraZ = camera.z;

      for (ChunkHoles chunk : this.holes.values()) {
         if (Math.abs(chunk.chunkX - playerChunkX) > viewDistance
            || Math.abs(chunk.chunkZ - playerChunkZ) > viewDistance) {
            continue;
         }
         if (render1x1) {
            for (Hole hole : chunk.single) {
               fill(renderer, hole, cameraX, cameraY, cameraZ, argb);
            }
         }
         if (render3x1) {
            for (Hole hole : chunk.longHoles) {
               fill(renderer, hole, cameraX, cameraY, cameraZ, argb);
            }
         }
      }

      if (localRenderer) renderer.flush();
   }

   /** One solid box covering the entire hole. */
   private static void fill(Render3DUtils renderer, Hole hole, double cameraX, double cameraY, double cameraZ, int argb) {
      renderer.renderStorageFilledBox(
         hole.x - cameraX, hole.yStart - cameraY, hole.z - cameraZ,
         hole.x + hole.sizeX - cameraX, hole.yEnd - cameraY, hole.z + hole.sizeZ - cameraZ,
         argb, 0);
   }

   // --- scanning ------------------------------------------------------------

   private void startExecutor() {
      ExecutorService current = this.executor;
      if (current != null && !current.isShutdown()) return;
      this.executor = Executors.newSingleThreadExecutor(task -> {
         Thread thread = new Thread(task, "hole-esp-scan");
         thread.setDaemon(true);
         return thread;
      });
   }

   /** Drop all knowledge and re-queue every loaded chunk within view distance. */
   private void refresh(ClientWorld world) {
      this.holes.clear();
      if (world == null || EventItemUse.player == null) return;
      int distance = EventItemUse.options.getClampedViewDistance();
      int centerX = EventItemUse.player.getBlockX() >> 4;
      int centerZ = EventItemUse.player.getBlockZ() >> 4;
      for (int dx = -distance; dx <= distance; dx++) {
         for (int dz = -distance; dz <= distance; dz++) {
            this.submit(world, world.getChunkManager().getWorldChunk(centerX + dx, centerZ + dz, false),
               centerX + dx, centerZ + dz);
         }
      }
   }

   private void submit(ClientWorld world, WorldChunk chunk, int chunkX, int chunkZ) {
      if (world == null || chunk == null) return;
      ExecutorService current = this.executor;
      if (current == null || current.isShutdown()) return;
      current.submit(() -> {
         try {
            this.scanChunk(world, chunk, chunkX, chunkZ);
         } catch (Throwable ignored) {
            // A chunk can be mutated or dropped mid-scan; never kill the worker.
         }
      });
   }

   private void scanChunk(ClientWorld world, WorldChunk chunk, int chunkX, int chunkZ) {
      if (!this.isEnabled()) return;

      ChunkSection[] sections = chunk.getSectionArray();
      if (sections.length == 0) return;
      int bottomSectionY = chunk.getBottomSectionCoord();
      int height = sections.length << 4;
      int minY = bottomSectionY << 4;

      int cells = GRID * GRID * height;
      if (this.grid == null || this.grid.length < cells) {
         this.grid = new byte[cells];
      } else {
         Arrays.fill(this.grid, 0, cells, (byte) 0);
      }
      int columns = GRID * GRID;
      if (this.topSolid == null || this.topSolid.length < columns) {
         this.topSolid = new int[columns];
      }
      Arrays.fill(this.topSolid, 0, columns, NONE);

      this.scanWorld = world;
      this.gridMinY = minY;
      this.gridHeight = height;
      this.scanChunkX = chunkX;
      this.scanChunkZ = chunkZ;

      WorldChunk[] neighbours = new WorldChunk[9];
      for (int dx = -1; dx <= 1; dx++) {
         for (int dz = -1; dz <= 1; dz++) {
            neighbours[(dx + 1) * 3 + (dz + 1)] = world.getChunkManager().getWorldChunk(chunkX + dx, chunkZ + dz, false);
         }
      }
      int startX = chunkX << 4;
      int startZ = chunkZ << 4;
      for (int gz = 0; gz < GRID; gz++) {
         for (int gx = 0; gx < GRID; gx++) {
            this.fillColumn(neighbours, startX + gx - RING, startZ + gz - RING, gx, gz, minY, height);
         }
      }

      int requiredDepth = Math.max(3, Math.round(this.minDepth.getValue()));
      HoleList single = new HoleList();
      HoleList longHoles = new HoleList();
      for (int lx = 0; lx < 16; lx++) {
         for (int lz = 0; lz < 16; lz++) {
            if (this.holes1x1.getValue()) {
               this.check1x1(single, lx, lz, minY, height, requiredDepth);
            }
            if (this.holes3x1.getValue()) {
               if (lx <= 13) this.check3x1X(longHoles, lx, lz, minY, height, requiredDepth);
               if (lz <= 13) this.check3x1Z(longHoles, lx, lz, minY, height, requiredDepth);
            }
         }
      }

      this.holes.put(ChunkPos.toLong(chunkX, chunkZ),
         new ChunkHoles(chunkX, chunkZ, single.toArray(), longHoles.toArray()));
   }

   private void fillColumn(WorldChunk[] neighbours, int worldX, int worldZ, int gx, int gz, int minY, int height) {
      int chunkX = worldX >> 4;
      int chunkZ = worldZ >> 4;
      int index = (chunkX - this.scanChunkX + 1) * 3 + (chunkZ - this.scanChunkZ + 1);
      if (index < 0 || index >= 9) return;
      WorldChunk owner = neighbours[index];
      if (owner == null) return;

      ChunkSection[] sections = owner.getSectionArray();
      int bottomSectionY = owner.getBottomSectionCoord();
      int localX = worldX & 15;
      int localZ = worldZ & 15;
      int columnIndex = gz * GRID + gx;
      for (int sectionIndex = 0; sectionIndex < sections.length; sectionIndex++) {
         int sectionY = (bottomSectionY + sectionIndex) << 4;
         int from = Math.max(sectionY, minY);
         int to = Math.min(sectionY + 16, minY + height);
         if (from >= to) continue;
         ChunkSection section = sections[sectionIndex];
         if (section == null) continue;
         boolean empty = section.isEmpty();
         for (int y = from; y < to; y++) {
            byte value;
            if (empty) {
               value = PASSABLE;
            } else {
               value = this.passable(section.getBlockState(localX, y & 15, localZ)) ? PASSABLE : SOLID;
            }
            this.grid[((y - minY) * GRID + gz) * GRID + gx] = value;
            if (value == SOLID && y > this.topSolid[columnIndex]) {
               this.topSolid[columnIndex] = y;
            }
         }
      }
   }

   private boolean passable(BlockState state) {
      return state.getCollisionShape(this.scanWorld, BlockPos.ORIGIN).isEmpty();
   }

   private byte cell(int gx, int gz, int y) {
      int row = y - this.gridMinY;
      if (row < 0 || row >= this.gridHeight) return 0;
      return this.grid[(row * GRID + gz) * GRID + gx];
   }

   /** Nothing solid above the run means it is open to the sky. */
   private boolean reachesSurface(int gx, int gz, int endY) {
      return endY > this.topSolid[gz * GRID + gx];
   }

   private void check1x1(HoleList out, int lx, int lz, int minY, int height, int requiredDepth) {
      int gx = lx + RING;
      int gz = lz + RING;
      int run = 0;
      int startY = 0;
      boolean inRun = false;
      for (int y = minY; y < minY + height; y++) {
         boolean slot = this.cell(gx, gz, y) == PASSABLE
            && this.cell(gx - 1, gz, y) == SOLID
            && this.cell(gx + 1, gz, y) == SOLID
            && this.cell(gx, gz - 1, y) == SOLID
            && this.cell(gx, gz + 1, y) == SOLID;
         if (slot) {
            if (!inRun) {
               inRun = true;
               startY = y;
               run = 0;
            }
            run++;
         } else if (inRun) {
            this.add1x1(out, lx, lz, startY, run, requiredDepth, gx, gz);
            inRun = false;
         }
      }
      if (inRun) {
         this.add1x1(out, lx, lz, startY, run, requiredDepth, gx, gz);
      }
   }

   private void check3x1X(HoleList out, int lx, int lz, int minY, int height, int requiredDepth) {
      int gx = lx + RING;
      int gz = lz + RING;
      int run = 0;
      int startY = 0;
      boolean inRun = false;
      for (int y = minY; y < minY + height; y++) {
         boolean slot = this.cell(gx, gz, y) == PASSABLE
            && this.cell(gx + 1, gz, y) == PASSABLE
            && this.cell(gx + 2, gz, y) == PASSABLE
            && this.cell(gx - 1, gz, y) == SOLID
            && this.cell(gx + 3, gz, y) == SOLID
            && this.cell(gx, gz - 1, y) == SOLID
            && this.cell(gx, gz + 1, y) == SOLID
            && this.cell(gx + 1, gz - 1, y) == SOLID
            && this.cell(gx + 1, gz + 1, y) == SOLID
            && this.cell(gx + 2, gz - 1, y) == SOLID
            && this.cell(gx + 2, gz + 1, y) == SOLID;
         if (slot) {
            if (!inRun) {
               inRun = true;
               startY = y;
               run = 0;
            }
            run++;
         } else if (inRun) {
            this.add3x1(out, lx, lz, startY, run, requiredDepth, 3, 1, gx, gz, gx + 1, gx + 2, gz);
            inRun = false;
         }
      }
      if (inRun) {
         this.add3x1(out, lx, lz, startY, run, requiredDepth, 3, 1, gx, gz, gx + 1, gx + 2, gz);
      }
   }

   private void check3x1Z(HoleList out, int lx, int lz, int minY, int height, int requiredDepth) {
      int gx = lx + RING;
      int gz = lz + RING;
      int run = 0;
      int startY = 0;
      boolean inRun = false;
      for (int y = minY; y < minY + height; y++) {
         boolean slot = this.cell(gx, gz, y) == PASSABLE
            && this.cell(gx, gz + 1, y) == PASSABLE
            && this.cell(gx, gz + 2, y) == PASSABLE
            && this.cell(gx, gz - 1, y) == SOLID
            && this.cell(gx, gz + 3, y) == SOLID
            && this.cell(gx - 1, gz, y) == SOLID
            && this.cell(gx + 1, gz, y) == SOLID
            && this.cell(gx - 1, gz + 1, y) == SOLID
            && this.cell(gx + 1, gz + 1, y) == SOLID
            && this.cell(gx - 1, gz + 2, y) == SOLID
            && this.cell(gx + 1, gz + 2, y) == SOLID;
         if (slot) {
            if (!inRun) {
               inRun = true;
               startY = y;
               run = 0;
            }
            run++;
         } else if (inRun) {
            this.add3x1(out, lx, lz, startY, run, requiredDepth, 1, 3, gx, gz, gx, gz + 1, gz + 2);
            inRun = false;
         }
      }
      if (inRun) {
         this.add3x1(out, lx, lz, startY, run, requiredDepth, 1, 3, gx, gz, gx, gz + 1, gz + 2);
      }
   }

   private void add1x1(HoleList out, int lx, int lz, int startY, int run, int requiredDepth, int gx, int gz) {
      if (run < requiredDepth) return;
      int endY = startY + run;
      if (!this.reachesSurface(gx, gz, endY)) return;
      out.add(new Hole((this.scanChunkX << 4) + lx, (this.scanChunkZ << 4) + lz, startY, endY, 1, 1));
   }

   private void add3x1(HoleList out, int lx, int lz, int startY, int run, int requiredDepth,
                       int sizeX, int sizeZ, int... columns) {
      if (run < requiredDepth) return;
      int endY = startY + run;
      // Every column of the span must be open to the sky.
      for (int i = 0; i + 1 < columns.length; i += 2) {
         if (!this.reachesSurface(columns[i], columns[i + 1], endY)) return;
      }
      out.add(new Hole((this.scanChunkX << 4) + lx, (this.scanChunkZ << 4) + lz, startY, endY, sizeX, sizeZ));
   }

   /** Worker-confined growable list; avoids allocating per detected hole. */
   private static final class HoleList {
      private Hole[] items = new Hole[32];
      private int size;

      void add(Hole hole) {
         if (this.size == this.items.length) {
            this.items = Arrays.copyOf(this.items, this.size * 2);
         }
         this.items[this.size++] = hole;
      }

      Hole[] toArray() {
         return this.size == 0 ? EMPTY : Arrays.copyOf(this.items, this.size);
      }
   }

   private static final Hole[] EMPTY = new Hole[0];

   /** One detected shaft: the box spans x..x+sizeX, z..z+sizeZ and yStart..yEnd. */
   private static final class Hole {
      final int x;
      final int z;
      final int yStart;
      final int yEnd;
      final int sizeX;
      final int sizeZ;

      Hole(int x, int z, int yStart, int yEnd, int sizeX, int sizeZ) {
         this.x = x;
         this.z = z;
         this.yStart = yStart;
         this.yEnd = yEnd;
         this.sizeX = sizeX;
         this.sizeZ = sizeZ;
      }
   }

   /** Immutable per-chunk result, swapped in atomically. */
   private static final class ChunkHoles {
      final int chunkX;
      final int chunkZ;
      final Hole[] single;
      final Hole[] longHoles;

      ChunkHoles(int chunkX, int chunkZ, Hole[] single, Hole[] longHoles) {
         this.chunkX = chunkX;
         this.chunkZ = chunkZ;
         this.single = single;
         this.longHoles = longHoles;
      }
   }
}
