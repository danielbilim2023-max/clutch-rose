package dev.clutch.module.impl.player;

import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventChunkData;
import dev.clutch.event.impl.EventChunkUnload;
import dev.clutch.event.impl.EventTick;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.utils.render.Render3DUtils;
import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BarrelBlockEntity;
import net.minecraft.block.entity.BlastFurnaceBlockEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.block.entity.EnchantingTableBlockEntity;
import net.minecraft.block.entity.EnderChestBlockEntity;
import net.minecraft.block.entity.FurnaceBlockEntity;
import net.minecraft.block.entity.HopperBlockEntity;
import net.minecraft.block.entity.MobSpawnerBlockEntity;
import net.minecraft.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.block.entity.SmokerBlockEntity;
import net.minecraft.block.entity.TrappedChestBlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.WorldChunk;

@ModuleAnnotation(name = "Storage ESP", category = Category.RENDER, desc = "Highlights loaded storage blocks")
@Environment(EnvType.CLIENT)
public class StorageESP extends Module {
   public static StorageESP INSTANCE;
   public final BooleanSetting chests = new BooleanSetting(this, "Chests", true);
   public final BooleanSetting enderChests = new BooleanSetting(this, "Ender Chest", true);
   public final BooleanSetting shulkers = new BooleanSetting(this, "Shulker Box", true);
   public final BooleanSetting shulkerDye = new BooleanSetting(this, "Shulker Dyes", false);
   public final BooleanSetting spawners = new BooleanSetting(this, "Spawner", true);
   public final BooleanSetting furnaces = new BooleanSetting(this, "Furnace", true);
   public final BooleanSetting barrels = new BooleanSetting(this, "Barrel", true);
   public final BooleanSetting enchanting = new BooleanSetting(this, "Enchanting Table", true);
   public final BooleanSetting hoppers = new BooleanSetting(this, "Hopper", true);
   public final BooleanSetting tracers = new BooleanSetting(this, "Tracers", false);
   public final SliderSetting tracerWidth = new SliderSetting(this, "Tracer Weight", 1.5F, 0.1F, 5.0F, 0.1F);
   public final SliderSetting fillAlpha = new SliderSetting(this, "Fill Alpha", 125.0F, 0.0F, 255.0F, 1.0F);
   private final ConcurrentHashMap<BlockPos, Color> blockColors = new ConcurrentHashMap<>();
   private volatile List<BlockPos> targetSnapshot = List.of();
   private volatile int[][] renderSnapshot = new int[0][];
   private int snapshotSize = -1;
   private int snapshotAlpha = -1;
   private final ExecutorService scanner = Executors.newSingleThreadExecutor(task -> {
      Thread thread = new Thread(task, "storageESP-scan");
      thread.setDaemon(true);
      return thread;
   });
   private final AtomicBoolean isScanning = new AtomicBoolean(false);
   private volatile int lastScannedBlockEntities;
   private volatile int lastMatchedTargets;
   private int lastKnownX = Integer.MIN_VALUE;
   private int lastKnownZ;
   private int scanTick;

   public StorageESP() {
      INSTANCE = this;
   }

   @Override
   protected void onEnable() {
      this.clearPositions();
      this.lastKnownX = Integer.MIN_VALUE;
      this.scanTick = 0;
      super.onEnable();
   }

   @Override
   protected void onDisable() {
      this.clearPositions();
      super.onDisable();
   }

   public void clearPositions() {
      this.blockColors.clear();
      this.targetSnapshot = List.of();
      this.lastScannedBlockEntities = 0;
      this.lastMatchedTargets = 0;
      this.scanTick = 0;
      this.renderSnapshot = new int[0][];
      this.snapshotSize = -1;
   }

   @EventTarget
   public void onTick(EventTick event) {
      MinecraftClient client = MinecraftClient.getInstance();
      ClientWorld world = client.world;
      if (world == null || client.player == null) {
         this.blockColors.clear();
         this.targetSnapshot = List.of();
         this.lastScannedBlockEntities = 0;
         this.lastMatchedTargets = 0;
         return;
      }
      int currentX = client.player.getBlockX();
      int currentZ = client.player.getBlockZ();
      if (this.lastKnownX != Integer.MIN_VALUE) {
         int dx = currentX - this.lastKnownX;
         int dz = currentZ - this.lastKnownZ;
         if ((long) dx * (long) dx + (long) dz * (long) dz > 65536L) {
            this.blockColors.clear();
            this.targetSnapshot = List.of();
            this.scanTick = 0;
         }
      }
      this.lastKnownX = currentX;
      this.lastKnownZ = currentZ;
      if (++this.scanTick < 8 || !this.isScanning.compareAndSet(false, true)) {
         return;
      }
      this.scanTick = 0;
      BlockPos center = client.player.getBlockPos();
      int playerChunkX = center.getX() >> 4;
      int playerChunkZ = center.getZ() >> 4;
      ArrayList<WorldChunk> chunks = new ArrayList<>();
      HashSet<Long> scannedChunkKeys = new HashSet<>();
      try {
         for (int dx = -6; dx <= 6; dx++) {
            for (int dz = -6; dz <= 6; dz++) {
               int chunkX = playerChunkX + dx;
               int chunkZ = playerChunkZ + dz;
               WorldChunk chunk = world.getChunkManager().getWorldChunk(chunkX, chunkZ, false);
               if (chunk == null) continue;
               chunks.add(chunk);
               scannedChunkKeys.add(ChunkPos.toLong(chunkX, chunkZ));
            }
         }
      } catch (RuntimeException exception) {
         this.isScanning.set(false);
         return;
      }
      this.scanner.execute(() -> {
         try {
            HashMap<BlockPos, Color> found = new HashMap<>();
            int rawBlockEntities = 0;
            for (WorldChunk chunk : chunks) {
               try {
                  HashMap<BlockPos, BlockEntity> entities = new HashMap<>(chunk.getBlockEntities());
                  rawBlockEntities += entities.size();
                  for (Map.Entry<BlockPos, BlockEntity> entry : entities.entrySet()) {
                     BlockEntity entity = entry.getValue();
                     if (entity == null || !this.isTargetValid(entity)) continue;
                     found.put(entry.getKey().toImmutable(), this.getColor(entity));
                  }
               } catch (RuntimeException ignored) {
               }
            }
            this.blockColors.keySet().removeIf(pos -> {
               long key = ChunkPos.toLong(pos.getX() >> 4, pos.getZ() >> 4);
               return scannedChunkKeys.contains(key) && !found.containsKey(pos);
            });
            this.blockColors.putAll(found);
            this.targetSnapshot = List.copyOf(this.blockColors.keySet());
            this.lastScannedBlockEntities = rawBlockEntities;
            this.lastMatchedTargets = this.blockColors.size();
         } finally {
            this.isScanning.set(false);
         }
      });
   }

   /**
    * Scans every chunk as it loads so storages are tracked at any distance, not
    * just inside the periodic near-player rescan window.
    */
   @EventTarget
   public void onChunkData(EventChunkData event) {
      WorldChunk chunk = event.getChunk();
      if (chunk == null) return;
      ExecutorService current = this.scanner;
      if (current.isShutdown()) return;
      current.execute(() -> {
         try {
            HashMap<BlockPos, BlockEntity> entities = new HashMap<>(chunk.getBlockEntities());
            for (Map.Entry<BlockPos, BlockEntity> entry : entities.entrySet()) {
               BlockEntity entity = entry.getValue();
               if (entity == null || !this.isTargetValid(entity)) continue;
               this.blockColors.put(entry.getKey().toImmutable(), this.getColor(entity));
            }
            this.targetSnapshot = List.copyOf(this.blockColors.keySet());
            this.snapshotSize = -1;
         } catch (RuntimeException ignored) {
         }
      });
   }

   /** Drop every storage in a chunk once it leaves render distance. */
   @EventTarget
   public void onChunkUnload(EventChunkUnload event) {
      int chunkX = event.getPos().x;
      int chunkZ = event.getPos().z;
      this.blockColors.keySet().removeIf(pos -> (pos.getX() >> 4) == chunkX && (pos.getZ() >> 4) == chunkZ);
      this.targetSnapshot = List.copyOf(this.blockColors.keySet());
      this.snapshotSize = -1;
   }

   private boolean isTargetValid(BlockEntity entity) {
      if (entity instanceof TrappedChestBlockEntity && this.chests.getValue()) return true;
      if (entity instanceof ChestBlockEntity && this.chests.getValue()) return true;
      if (entity instanceof EnderChestBlockEntity && this.enderChests.getValue()) return true;
      if (entity instanceof MobSpawnerBlockEntity && this.spawners.getValue()) return true;
      if (entity instanceof ShulkerBoxBlockEntity && this.shulkers.getValue()) return true;
      if (entity instanceof FurnaceBlockEntity && this.furnaces.getValue()) return true;
      if (entity instanceof BlastFurnaceBlockEntity && this.furnaces.getValue()) return true;
      if (entity instanceof SmokerBlockEntity && this.furnaces.getValue()) return true;
      if (entity instanceof BarrelBlockEntity && this.barrels.getValue()) return true;
      if (entity instanceof EnchantingTableBlockEntity && this.enchanting.getValue()) return true;
      return entity instanceof HopperBlockEntity && this.hoppers.getValue();
   }

   private Color getColor(BlockEntity entity) {
      if (entity instanceof ShulkerBoxBlockEntity && this.shulkers.getValue()) {
         if (this.shulkerDye.getValue()) {
            Color dye = this.getShulkerDyeColor(entity);
            if (dye != null) return dye;
         }
         return new Color(134, 0, 158);
      }
      if (entity instanceof TrappedChestBlockEntity) return new Color(200, 91, 0);
      if (entity instanceof ChestBlockEntity) return new Color(156, 91, 0);
      if (entity instanceof EnderChestBlockEntity) return new Color(117, 0, 255);
      if (entity instanceof MobSpawnerBlockEntity) return new Color(138, 126, 166);
      if (entity instanceof FurnaceBlockEntity || entity instanceof BlastFurnaceBlockEntity || entity instanceof SmokerBlockEntity) {
         return new Color(125, 125, 125);
      }
      if (entity instanceof BarrelBlockEntity) return new Color(255, 140, 140);
      if (entity instanceof EnchantingTableBlockEntity) return new Color(80, 80, 255);
      if (entity instanceof HopperBlockEntity) return new Color(255, 255, 255);
      return new Color(255, 255, 255);
   }

   private Color getShulkerDyeColor(BlockEntity entity) {
      Block block = entity.getCachedState().getBlock();
      if (block == Blocks.WHITE_SHULKER_BOX) return new Color(16052459);
      if (block == Blocks.ORANGE_SHULKER_BOX) return new Color(16098851);
      if (block == Blocks.MAGENTA_SHULKER_BOX) return new Color(13061821);
      if (block == Blocks.LIGHT_BLUE_SHULKER_BOX) return new Color(4043473);
      if (block == Blocks.YELLOW_SHULKER_BOX) return new Color(16369177);
      if (block == Blocks.LIME_SHULKER_BOX) return new Color(7648811);
      if (block == Blocks.PINK_SHULKER_BOX) return new Color(15760568);
      if (block == Blocks.GRAY_SHULKER_BOX) return new Color(4869970);
      if (block == Blocks.LIGHT_GRAY_SHULKER_BOX) return new Color(10396579);
      if (block == Blocks.CYAN_SHULKER_BOX) return new Color(2461326);
      if (block == Blocks.PURPLE_SHULKER_BOX) return new Color(8339380);
      if (block == Blocks.BLUE_SHULKER_BOX) return new Color(2964907);
      if (block == Blocks.BROWN_SHULKER_BOX) return new Color(8343857);
      if (block == Blocks.GREEN_SHULKER_BOX) return new Color(5268771);
      if (block == Blocks.RED_SHULKER_BOX) return new Color(10495778);
      if (block == Blocks.BLACK_SHULKER_BOX) return new Color(1842212);
      return null;
   }

   public List<BlockPos> getTargetSnapshot() {
      return this.targetSnapshot;
   }

   public Color getTargetColor(BlockPos pos) {
      return this.blockColors.get(pos);
   }

   public Color configuredColor(Block block) {
      if (block == Blocks.TRAPPED_CHEST) return new Color(200, 91, 0);
      if (block == Blocks.CHEST) return new Color(156, 91, 0);
      if (block == Blocks.ENDER_CHEST) return new Color(117, 0, 255);
      if (block == Blocks.SPAWNER) return new Color(138, 126, 166);
      if (block == Blocks.FURNACE || block == Blocks.BLAST_FURNACE || block == Blocks.SMOKER) {
         return new Color(125, 125, 125);
      }
      if (block == Blocks.BARREL) return new Color(255, 140, 140);
      if (block == Blocks.ENCHANTING_TABLE) return new Color(80, 80, 255);
      if (block == Blocks.HOPPER) return new Color(255, 255, 255);
      if (block == Blocks.SHULKER_BOX || block == Blocks.WHITE_SHULKER_BOX || block == Blocks.ORANGE_SHULKER_BOX
         || block == Blocks.MAGENTA_SHULKER_BOX || block == Blocks.LIGHT_BLUE_SHULKER_BOX || block == Blocks.YELLOW_SHULKER_BOX
         || block == Blocks.LIME_SHULKER_BOX || block == Blocks.PINK_SHULKER_BOX || block == Blocks.GRAY_SHULKER_BOX
         || block == Blocks.LIGHT_GRAY_SHULKER_BOX || block == Blocks.CYAN_SHULKER_BOX || block == Blocks.PURPLE_SHULKER_BOX
         || block == Blocks.BLUE_SHULKER_BOX || block == Blocks.BROWN_SHULKER_BOX || block == Blocks.GREEN_SHULKER_BOX
         || block == Blocks.RED_SHULKER_BOX || block == Blocks.BLACK_SHULKER_BOX) {
         return new Color(134, 0, 158);
      }
      return null;
   }

   public int getFillAlpha() {
      return Math.max(0, Math.min(255, Math.round(this.fillAlpha.getValue())));
   }

   public int getTracerAlpha() {
      return 255;
   }

   public int getLastMatchedTargets() {
      return this.lastMatchedTargets;
   }

   public int getLastScannedBlockEntities() {
      return this.lastScannedBlockEntities;
   }

   public void render(MatrixStack matrices, VertexConsumerProvider consumers, Vec3d camera, Vec3d tracerOrigin) {
      if (this.blockColors.isEmpty()) return;
      int fillAlpha = clamp(Math.round(this.fillAlpha.getValue()));
      if (fillAlpha == 0) return;
      if (this.blockColors.size() != this.snapshotSize || fillAlpha != this.snapshotAlpha) {
         ArrayList<int[]> snapshot = new ArrayList<>(this.blockColors.size());
         for (Map.Entry<BlockPos, Color> entry : this.blockColors.entrySet()) {
            BlockPos pos = entry.getKey();
            Color color = entry.getValue();
            int rgb = color.getRed() << 16 | color.getGreen() << 8 | color.getBlue();
            int fillArgb = fillAlpha << 24 | rgb;
            int tracerArgb = 0xFF000000 | rgb;
            snapshot.add(new int[]{pos.getX(), pos.getY(), pos.getZ(), fillArgb, tracerArgb});
         }
         this.renderSnapshot = snapshot.toArray(int[][]::new);
         this.snapshotSize = this.blockColors.size();
         this.snapshotAlpha = fillAlpha;
      }
      int[][] snapshot = this.renderSnapshot;
      if (snapshot.length == 0) return;
      ClientWorld world = MinecraftClient.getInstance().world;
      if (world == null) return;
      boolean drawTracers = this.tracers.getValue();
      float width = Math.max(1.0F, this.tracerWidth.getValue());
      // When Block Entity Debug is active it owns any position it tracks, so we
      // skip those here instead of drawing a second box/tracer on top of it.
      BlockEntityDebug debug = BlockEntityDebug.INSTANCE;
      boolean deferToDebug = debug != null && debug.isEnabled() && debug.getFillAlpha() > 0;
      BlockPos.Mutable probe = deferToDebug ? new BlockPos.Mutable() : null;
      Render3DUtils renderer = Render3DUtils.getFrame();
      boolean localRenderer = renderer == null;
      if (localRenderer) renderer = new Render3DUtils(matrices);
      for (int[] target : snapshot) {
         if (!world.getChunkManager().isChunkLoaded(target[0] >> 4, target[2] >> 4)) continue;
         if (deferToDebug) {
            probe.set(target[0], target[1], target[2]);
            if (debug.isTracked(probe)) continue;
         }
         double x = target[0] - camera.x;
         double y = target[1] - camera.y;
         double z = target[2] - camera.z;
         renderer.renderStorageFilledBox(x, y, z, x + 1.0, y + 1.0, z + 1.0, target[3]);
         if (drawTracers) {
            renderer.renderStorageLine(target[4], tracerOrigin.x, tracerOrigin.y, tracerOrigin.z, x + 0.5, y + 0.5, z + 0.5, width);
         }
      }
      if (localRenderer) renderer.flush();
   }

   private static int clamp(int value) {
      return Math.max(0, Math.min(255, value));
   }
}
