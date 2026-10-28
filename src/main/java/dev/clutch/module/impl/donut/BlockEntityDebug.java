package dev.clutch.module.impl.player;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventBlockUpdate;
import dev.clutch.event.impl.EventChunkUnload;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.utils.render.Render3DUtils;

@ModuleAnnotation(name = "Block Entity Debug", category = Category.PLAYER, desc = "Highlights suspicious blocks below Y -10")
@Environment(EnvType.CLIENT)
public class BlockEntityDebug extends Module {
   private static final int MIN_Y = -10;
   private static final Set<Block> SUSPICIOUS = Set.of(
      Blocks.SPAWNER, Blocks.OBSERVER, Blocks.REDSTONE_WIRE, Blocks.REPEATER,
      Blocks.COMPARATOR, Blocks.REDSTONE_TORCH, Blocks.REDSTONE_WALL_TORCH,
      Blocks.REDSTONE_LAMP, Blocks.STICKY_PISTON, Blocks.PISTON, Blocks.DETECTOR_RAIL,
      Blocks.ACTIVATOR_RAIL, Blocks.CHEST, Blocks.TRAPPED_CHEST, Blocks.ENDER_CHEST,
      Blocks.HOPPER, Blocks.BARREL, Blocks.DROPPER, Blocks.DISPENSER, Blocks.SMOKER,
      Blocks.BLAST_FURNACE, Blocks.FURNACE, Blocks.ENCHANTING_TABLE, Blocks.BEACON,
      Blocks.GILDED_BLACKSTONE, Blocks.NETHERITE_BLOCK,
      Blocks.SHULKER_BOX, Blocks.WHITE_SHULKER_BOX, Blocks.ORANGE_SHULKER_BOX,
      Blocks.MAGENTA_SHULKER_BOX, Blocks.LIGHT_BLUE_SHULKER_BOX, Blocks.YELLOW_SHULKER_BOX,
      Blocks.LIME_SHULKER_BOX, Blocks.PINK_SHULKER_BOX, Blocks.GRAY_SHULKER_BOX,
      Blocks.LIGHT_GRAY_SHULKER_BOX, Blocks.CYAN_SHULKER_BOX, Blocks.PURPLE_SHULKER_BOX,
      Blocks.BLUE_SHULKER_BOX, Blocks.BROWN_SHULKER_BOX, Blocks.GREEN_SHULKER_BOX,
      Blocks.RED_SHULKER_BOX, Blocks.BLACK_SHULKER_BOX,
      Blocks.COPPER_CHEST, Blocks.EXPOSED_COPPER_CHEST, Blocks.WEATHERED_COPPER_CHEST,
      Blocks.OXIDIZED_COPPER_CHEST, Blocks.WAXED_COPPER_CHEST, Blocks.WAXED_EXPOSED_COPPER_CHEST,
      Blocks.WAXED_WEATHERED_COPPER_CHEST, Blocks.WAXED_OXIDIZED_COPPER_CHEST,
      Blocks.ANCIENT_DEBRIS, Blocks.TNT, Blocks.NETHER_PORTAL, Blocks.END_PORTAL_FRAME,
      Blocks.GLASS, Blocks.TINTED_GLASS,
      Blocks.WHITE_STAINED_GLASS, Blocks.ORANGE_STAINED_GLASS, Blocks.MAGENTA_STAINED_GLASS,
      Blocks.LIGHT_BLUE_STAINED_GLASS, Blocks.YELLOW_STAINED_GLASS, Blocks.LIME_STAINED_GLASS,
      Blocks.PINK_STAINED_GLASS, Blocks.GRAY_STAINED_GLASS, Blocks.LIGHT_GRAY_STAINED_GLASS,
      Blocks.CYAN_STAINED_GLASS, Blocks.PURPLE_STAINED_GLASS, Blocks.BLUE_STAINED_GLASS,
      Blocks.BROWN_STAINED_GLASS, Blocks.GREEN_STAINED_GLASS, Blocks.RED_STAINED_GLASS,
      Blocks.BLACK_STAINED_GLASS
   );

   public static BlockEntityDebug INSTANCE;

   public final BooleanSetting showNBT = new BooleanSetting(this, "Show NBT", true);
   public final BooleanSetting deduplicate = new BooleanSetting(this, "Deduplicate", true);
   public final BooleanSetting tracers = new BooleanSetting(this, "Tracers", true);
   public final SliderSetting alpha = new SliderSetting(this, "Alpha", 125.0F, 0.0F, 255.0F, 5.0F);

   private final ConcurrentHashMap<Long, Set<Long>> chunkBlocks = new ConcurrentHashMap<>();
   private final ConcurrentHashMap<BlockPos, String> allBlocks = new ConcurrentHashMap<>();
   private volatile int[][] renderSnapshot = new int[0][];
   private volatile int snapshotSize = -1;
   private volatile int snapshotAlpha = -1;
   private volatile ExecutorService worker = newWorker();

   public BlockEntityDebug() {
      super();
      INSTANCE = this;
   }

   private static ExecutorService newWorker() {
      return Executors.newSingleThreadExecutor(task -> {
         Thread thread = new Thread(task, "bed-scan");
         thread.setDaemon(true);
         return thread;
      });
   }

   @Override
   protected void onEnable() {
      ExecutorService current = this.worker;
      if (current.isShutdown()) this.worker = newWorker();
      this.allBlocks.clear();
      this.chunkBlocks.clear();
      this.renderSnapshot = new int[0][];
      this.snapshotSize = -1;

      if (EventItemUse.world != null && EventItemUse.player != null) {
         int distance = EventItemUse.options.getClampedViewDistance();
         ChunkPos center = EventItemUse.player.getChunkPos();
         for (int dx = -distance; dx <= distance; dx++) {
            for (int dz = -distance; dz <= distance; dz++) {
               this.submitScan(center.x + dx, center.z + dz);
            }
         }
      }
      super.onEnable();
   }

   @Override
   protected void onDisable() {
      this.worker.shutdownNow();
      this.allBlocks.clear();
      this.chunkBlocks.clear();
      this.renderSnapshot = new int[0][];
      this.snapshotSize = -1;
      super.onDisable();
   }

   public void onBlockEntityUpdate(BlockEntityUpdateS2CPacket packet) {
      BlockPos pos = packet.getPos();
      if (pos.getY() >= MIN_Y) return;
      Identifier type = Registries.BLOCK_ENTITY_TYPE.getId(packet.getBlockEntityType());
      String typeId = type == null ? "unknown" : type.toString();
      boolean added = this.allBlocks.putIfAbsent(pos.toImmutable(), typeId) == null;
      if (added) {
         long chunkKey = ChunkPos.toLong(pos.getX() >> 4, pos.getZ() >> 4);
         this.chunkBlocks.computeIfAbsent(chunkKey, ignored -> ConcurrentHashMap.newKeySet()).add(pos.asLong());
         this.snapshotSize = -1;
         if (this.showNBT.getValue()) {
            String message = typeId + " (" + pos.getX() + ", " + pos.getY() + ", " + pos.getZ() + ")";
            MinecraftClient.getInstance().execute(() -> this.report(message));
         }
      }
   }

   public void onChunkDataPost(int chunkX, int chunkZ) {
      this.submitScan(chunkX, chunkZ);
   }

   @EventTarget
   public void onBlockUpdate(EventBlockUpdate event) {
      if (event.getPos() == null) return;
      if (event.getOldState() != null && SUSPICIOUS.contains(event.getOldState().getBlock())
         || event.getNewState() != null && SUSPICIOUS.contains(event.getNewState().getBlock())) {
         this.submitScan(event.getPos().getX() >> 4, event.getPos().getZ() >> 4);
      }
   }

   /** Drop everything in a chunk once it leaves render distance so nothing lingers in the distance. */
   @EventTarget
   public void onChunkUnload(EventChunkUnload event) {
      Set<Long> positions = this.chunkBlocks.remove(event.getPos().toLong());
      if (positions != null) {
         for (long packedPos : positions) {
            this.allBlocks.remove(BlockPos.fromLong(packedPos));
         }
         this.snapshotSize = -1;
      }
   }

   private void submitScan(int chunkX, int chunkZ) {
      ClientWorld world = EventItemUse.world;
      if (world == null) return;
      WorldChunk chunk = world.getChunkManager().getWorldChunk(chunkX, chunkZ, false);
      if (chunk == null) return;
      ExecutorService current = this.worker;
      if (current.isShutdown()) return;
      current.submit(() -> this.scanChunk(chunk, chunkX, chunkZ));
   }

   private void scanChunk(WorldChunk chunk, int chunkX, int chunkZ) {
      long chunkKey = ChunkPos.toLong(chunkX, chunkZ);
      Set<Long> found = ConcurrentHashMap.newKeySet();
      ChunkSection[] sections = chunk.getSectionArray();
      int bottomSectionY = chunk.getBottomSectionCoord();

      for (int sectionIndex = 0; sectionIndex < sections.length; sectionIndex++) {
         ChunkSection section = sections[sectionIndex];
         if (section == null || section.isEmpty()) continue;
         int sectionY = (bottomSectionY + sectionIndex) << 4;
         if (sectionY > MIN_Y) break;
         int maxLocalY = Math.min(15, MIN_Y - 1 - sectionY);
         for (int localX = 0; localX < 16; localX++) {
            for (int localZ = 0; localZ < 16; localZ++) {
               for (int localY = 0; localY <= maxLocalY; localY++) {
                  BlockState state = section.getBlockState(localX, localY, localZ);
                  Block block = state.getBlock();
                  if (state.isAir() || !SUSPICIOUS.contains(block)) continue;
                  BlockPos pos = new BlockPos((chunkX << 4) + localX, sectionY + localY, (chunkZ << 4) + localZ);
                  String typeId = Registries.BLOCK.getId(block).toString();
                  found.add(pos.asLong());
                  if (this.allBlocks.putIfAbsent(pos, typeId) == null && this.showNBT.getValue()) {
                     String message = typeId + " (" + pos.getX() + ", " + pos.getY() + ", " + pos.getZ() + ")";
                     MinecraftClient.getInstance().execute(() -> this.report(message));
                  }
               }
            }
         }
      }

      Set<Long> previous = this.chunkBlocks.put(chunkKey, found);
      if (previous != null) {
         for (long packedPos : previous) {
            if (!found.contains(packedPos)) {
               BlockPos stale = BlockPos.fromLong(packedPos);
               this.allBlocks.remove(stale);
            }
         }
      }
      this.snapshotSize = -1;
   }

   private void report(String message) {
      MinecraftClient client = MinecraftClient.getInstance();
      if (client.player == null) return;
      client.player.sendMessage(Text.literal(message), false);
   }

   public Map<BlockPos, String> getTargetSnapshot() {
      return this.allBlocks;
   }

   /** True when this position is currently tracked (and therefore drawn) by Block Entity Debug. */
   public boolean isTracked(BlockPos pos) {
      return this.allBlocks.containsKey(pos);
   }

   public int getFillAlpha() {
      return Math.round(this.alpha.getValue());
   }

   private void rebuildSnapshot(int alphaValue) {
      ArrayList<int[]> snapshot = new ArrayList<>(this.allBlocks.size());
      BlockPos.Mutable mutable = new BlockPos.Mutable();
      for (Map.Entry<BlockPos, String> entry : this.allBlocks.entrySet()) {
         BlockPos pos = entry.getKey();
         int neighborMask = 0;
         mutable.set(pos.getX(), pos.getY() - 1, pos.getZ());
         if (this.allBlocks.containsKey(mutable)) neighborMask |= 1;
         mutable.set(pos.getX(), pos.getY() + 1, pos.getZ());
         if (this.allBlocks.containsKey(mutable)) neighborMask |= 2;
         mutable.set(pos.getX(), pos.getY(), pos.getZ() - 1);
         if (this.allBlocks.containsKey(mutable)) neighborMask |= 4;
         mutable.set(pos.getX(), pos.getY(), pos.getZ() + 1);
         if (this.allBlocks.containsKey(mutable)) neighborMask |= 8;
         mutable.set(pos.getX() - 1, pos.getY(), pos.getZ());
         if (this.allBlocks.containsKey(mutable)) neighborMask |= 16;
         mutable.set(pos.getX() + 1, pos.getY(), pos.getZ());
         if (this.allBlocks.containsKey(mutable)) neighborMask |= 32;
         int rgb = accentRgb(entry.getValue());
         int fillArgb = ((alphaValue & 0xFF) << 24) | rgb;
         int tracerArgb = 0xFF000000 | rgb;
         snapshot.add(new int[]{pos.getX(), pos.getY(), pos.getZ(), fillArgb, tracerArgb, neighborMask});
      }
      this.renderSnapshot = snapshot.toArray(int[][]::new);
      this.snapshotSize = this.allBlocks.size();
      this.snapshotAlpha = alphaValue;
   }

   public void render(MatrixStack matrices, Vec3d camera, Vec3d tracerOrigin) {
      int alphaValue = Math.round(this.alpha.getValue());
      if (this.allBlocks.isEmpty()) {
         this.renderSnapshot = new int[0][];
         return;
      }
      if (this.allBlocks.size() != this.snapshotSize || alphaValue != this.snapshotAlpha) {
         this.rebuildSnapshot(alphaValue);
      }

      int[][] snapshot = this.renderSnapshot;
      if (snapshot.length == 0) return;

      ClientWorld world = MinecraftClient.getInstance().world;
      if (world == null) return;

      boolean drawTracers = this.tracers.getValue();
      double cameraX = camera.x;
      double cameraY = camera.y;
      double cameraZ = camera.z;
      Render3DUtils renderer = Render3DUtils.getFrame();
      boolean localRenderer = renderer == null;
      if (localRenderer) renderer = new Render3DUtils(matrices);

      for (int[] target : snapshot) {
         if (!world.getChunkManager().isChunkLoaded(target[0] >> 4, target[2] >> 4)) continue;
         int x = target[0];
         int y = target[1];
         int z = target[2];
         double x1 = x - cameraX;
         double y1 = y - cameraY;
         double z1 = z - cameraZ;
         double x2 = x + 1.0 - cameraX;
         double y2 = y + 1.0 - cameraY;
         double z2 = z + 1.0 - cameraZ;
         renderer.renderStorageFilledBox(x1, y1, z1, x2, y2, z2, target[3], target[5]);
         if (drawTracers) {
            renderer.renderStorageLine(target[4], tracerOrigin.x, tracerOrigin.y, tracerOrigin.z,
               x + 0.5 - cameraX, y + 0.5 - cameraY, z + 0.5 - cameraZ, 1.0F);
         }
      }

      if (localRenderer) renderer.flush();
   }

   public int getFaceSkipMask(BlockPos pos) {
      int mask = 0;
      if (this.allBlocks.containsKey(pos.down())) mask |= 1;
      if (this.allBlocks.containsKey(pos.up())) mask |= 2;
      if (this.allBlocks.containsKey(pos.north())) mask |= 4;
      if (this.allBlocks.containsKey(pos.south())) mask |= 8;
      if (this.allBlocks.containsKey(pos.west())) mask |= 16;
      if (this.allBlocks.containsKey(pos.east())) mask |= 32;
      return mask;
   }

   public Color colorFor(BlockPos pos, String typeId) {
      return new Color(accentRgb(typeId), false);
   }

   /** Israeli/Krypton BED palette: blocks without an entry render white. */
   private static int accentRgb(String id) {
      return switch (id) {
         case "minecraft:chest" -> 0x9C5B00;
         case "minecraft:trapped_chest" -> 0xC85B00;
         case "minecraft:ender_chest" -> 0x7500FF;
         case "minecraft:spawner", "minecraft:mob_spawner" -> 0x8A7EA6;
         case "minecraft:shulker_box" -> 0x86009E;
         case "minecraft:furnace", "minecraft:blast_furnace", "minecraft:smoker" -> 0x7D7D7D;
         case "minecraft:barrel" -> 0xFF8C8C;
         case "minecraft:enchanting_table" -> 0x5050FF;
         case "minecraft:copper_chest", "minecraft:exposed_copper_chest",
              "minecraft:weathered_copper_chest", "minecraft:oxidized_copper_chest",
              "minecraft:waxed_copper_chest", "minecraft:waxed_exposed_copper_chest",
              "minecraft:waxed_weathered_copper_chest", "minecraft:waxed_oxidized_copper_chest" -> 0xC77B4A;
         case "minecraft:piston" -> 0x23E200;
         default -> 0xFFFFFF;
      };
   }
}
