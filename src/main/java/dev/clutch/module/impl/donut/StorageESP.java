package dev.clutch.module.impl.player;

import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventBlockUpdate;
import dev.clutch.event.impl.EventChunkData;
import dev.clutch.event.impl.EventChunkUnload;
import dev.clutch.event.impl.EventSync;
import dev.clutch.event.impl.EventTick;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.BlockSelectionSetting;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.utils.render.Render3DUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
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
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;

/**
 * Storage ESP using the ChestVisualiser discovery method: scan the block-state palette of every
 * loaded chunk and keep the result indexed by chunk. Storage is therefore found even when the
 * client-side block-entity list is absent/not yet populated, and block updates synchronously patch
 * the index.
 *
 * <p>The module is passive: it reads already-received chunk data and block updates only. It never
 * requests chunks, interacts with containers, writes packets or forces a reconnect.</p>
 */
@ModuleAnnotation(name = "Storage ESP", category = Category.RENDER,
   desc = "Block-state storage scanner with per-block colours, shapes and tracers")
@Environment(EnvType.CLIENT)
public class StorageESP extends Module {
   private static final Map<Block, Integer> DEFAULT_COLORS = new LinkedHashMap<>();

   static {
      DEFAULT_COLORS.put(Blocks.CHEST, 0x9C5B00);
      DEFAULT_COLORS.put(Blocks.TRAPPED_CHEST, 0xC85B00);
      DEFAULT_COLORS.put(Blocks.ENDER_CHEST, 0x7500FF);
      DEFAULT_COLORS.put(Blocks.SPAWNER, 0x8A7EA6);
      DEFAULT_COLORS.put(Blocks.SHULKER_BOX, 0x86009E);
      DEFAULT_COLORS.put(Blocks.FURNACE, 0x7D7D7D);
      DEFAULT_COLORS.put(Blocks.BLAST_FURNACE, 0x7D7D7D);
      DEFAULT_COLORS.put(Blocks.SMOKER, 0x7D7D7D);
      DEFAULT_COLORS.put(Blocks.BARREL, 0xFF8C8C);
      DEFAULT_COLORS.put(Blocks.ENCHANTING_TABLE, 0x5050FF);
      DEFAULT_COLORS.put(Blocks.HOPPER, 0xFFFFFF);
      DEFAULT_COLORS.put(Blocks.COPPER_CHEST, 0xC77B4A);
      DEFAULT_COLORS.put(Blocks.EXPOSED_COPPER_CHEST, 0xB8734D);
      DEFAULT_COLORS.put(Blocks.WEATHERED_COPPER_CHEST, 0x8D7C68);
      DEFAULT_COLORS.put(Blocks.OXIDIZED_COPPER_CHEST, 0x6F9683);
      DEFAULT_COLORS.put(Blocks.WAXED_COPPER_CHEST, 0xC77B4A);
      DEFAULT_COLORS.put(Blocks.WAXED_EXPOSED_COPPER_CHEST, 0xB8734D);
      DEFAULT_COLORS.put(Blocks.WAXED_WEATHERED_COPPER_CHEST, 0x8D7C68);
      DEFAULT_COLORS.put(Blocks.WAXED_OXIDIZED_COPPER_CHEST, 0x6F9683);
      for (Block block : List.of(Blocks.WHITE_SHULKER_BOX, Blocks.ORANGE_SHULKER_BOX,
         Blocks.MAGENTA_SHULKER_BOX, Blocks.LIGHT_BLUE_SHULKER_BOX, Blocks.YELLOW_SHULKER_BOX,
         Blocks.LIME_SHULKER_BOX, Blocks.PINK_SHULKER_BOX, Blocks.GRAY_SHULKER_BOX,
         Blocks.LIGHT_GRAY_SHULKER_BOX, Blocks.CYAN_SHULKER_BOX, Blocks.PURPLE_SHULKER_BOX,
         Blocks.BLUE_SHULKER_BOX, Blocks.BROWN_SHULKER_BOX, Blocks.GREEN_SHULKER_BOX,
         Blocks.RED_SHULKER_BOX, Blocks.BLACK_SHULKER_BOX)) {
         DEFAULT_COLORS.put(block, 0x86009E);
      }
   }

   public static StorageESP INSTANCE;

   public final BlockSelectionSetting blocks = new BlockSelectionSetting(this, "Blocks", defaultSelection());
   public final SliderSetting opacity = new SliderSetting(this, "Opacity", 255.0F, 0.0F, 255.0F, 1.0F);
   public final BooleanSetting tracers = new BooleanSetting(this, "Tracers", false);
   public final SliderSetting tracerWidth = new SliderSetting(this, "Tracer Width", 1.5F, 0.5F, 4.0F, 0.1F);
   public final ModeSetting shapeMode = new ModeSetting(this, "Shape", "Both", "Sides", "Lines");
   public final SliderSetting rescanSeconds = new SliderSetting(this, "Rescan Seconds", 5.0F, 1.0F, 15.0F, 1.0F);

   private volatile Map<Block, Integer> targets = Map.of();
   private final ConcurrentHashMap<Long, Set<BlockPos>> found = new ConcurrentHashMap<>();
   private volatile List<BlockPos> targetSnapshot = List.of();
   private volatile int[][] renderSnapshot = new int[0][];
   private volatile int snapshotSize = -1;
   private volatile int snapshotAlpha = -1;
   private volatile String snapshotShape = "";
   private volatile ExecutorService worker = newWorker();
   private volatile int lastMatchedTargets;
   private long lastFullScan;
   private int tickCounter;

   public StorageESP() {
      super();
      INSTANCE = this;
      this.rebuildTargets();
      this.blocks.onAction(() -> {
         this.rebuildTargets();
         this.rescan();
      });
      this.shapeMode.onAction(this::invalidateSnapshot);
      this.opacity.onAction(this::invalidateSnapshot);
   }

   private static ExecutorService newWorker() {
      return Executors.newSingleThreadExecutor(task -> {
         Thread thread = new Thread(task, "chest-visualiser-scan");
         thread.setDaemon(true);
         thread.setPriority(Thread.MIN_PRIORITY);
         return thread;
      });
   }

   private static String defaultSelection() {
      StringBuilder builder = new StringBuilder();
      for (Map.Entry<Block, Integer> entry : DEFAULT_COLORS.entrySet()) {
         if (builder.length() > 0) builder.append(',');
         builder.append(Registries.BLOCK.getId(entry.getKey())).append('=')
            .append(String.format(Locale.ROOT, "%06X", entry.getValue() & 0xFFFFFF));
      }
      return builder.toString();
   }

   private void rebuildTargets() {
      Map<Block, Integer> next = new HashMap<>();
      for (Map.Entry<String, Integer> entry : this.blocks.entries().entrySet()) {
         Identifier id = Identifier.tryParse(entry.getKey());
         if (id == null) continue;
         Block block = Registries.BLOCK.get(id);
         if (block == Blocks.AIR) continue;
         next.put(block, entry.getValue() & 0xFFFFFF);
      }
      this.targets = Map.copyOf(next);
      this.invalidateSnapshot();
   }

   private void invalidateSnapshot() {
      this.snapshotSize = -1;
      this.snapshotAlpha = -1;
      this.snapshotShape = "";
   }

   @Override
   protected void onEnable() {
      ExecutorService current = this.worker;
      if (current.isShutdown()) this.worker = newWorker();
      this.found.clear();
      this.targetSnapshot = List.of();
      this.invalidateSnapshot();
      this.rebuildTargets();
      this.rescan();
      this.lastFullScan = System.currentTimeMillis();
      super.onEnable();
   }

   @Override
   protected void onDisable() {
      this.worker.shutdownNow();
      this.found.clear();
      this.targetSnapshot = List.of();
      this.invalidateSnapshot();
      super.onDisable();
   }

   @EventTarget
   public void onSync(EventSync event) {
      this.found.clear();
      this.targetSnapshot = List.of();
      this.invalidateSnapshot();
      this.rescan();
   }

   @EventTarget
   public void onTick(EventTick event) {
      if (EventItemUse.world == null || EventItemUse.player == null) return;
      this.tickCounter++;
      long now = System.currentTimeMillis();
      long interval = Math.max(1000L, Math.round(this.rescanSeconds.getValue() * 1000.0F));
      if (now - this.lastFullScan >= interval) {
         this.lastFullScan = now;
         this.rescan();
      }
   }

   @EventTarget
   public void onChunkData(EventChunkData event) {
      WorldChunk chunk = event.getChunk();
      if (chunk != null) this.scanAsync(chunk);
   }

   @EventTarget
   public void onChunkUnload(EventChunkUnload event) {
      this.found.remove(event.getPos().toLong());
      this.rebuildTargetList();
   }

   @EventTarget
   public void onBlockUpdate(EventBlockUpdate event) {
      BlockPos pos = event.getPos();
      if (pos == null) return;
      long key = ChunkPos.toLong(pos.getX() >> 4, pos.getZ() >> 4);
      boolean was = event.getOldState() != null && this.targets.containsKey(event.getOldState().getBlock());
      boolean now = event.getNewState() != null && this.targets.containsKey(event.getNewState().getBlock());
      if (now) {
         this.found.computeIfAbsent(key, ignored -> ConcurrentHashMap.newKeySet()).add(pos.toImmutable());
         this.rebuildTargetList();
      } else if (was) {
         Set<BlockPos> set = this.found.get(key);
         if (set != null) {
            set.remove(pos);
            if (set.isEmpty()) this.found.remove(key);
            this.rebuildTargetList();
         }
      }
   }

   private void rescan() {
      MinecraftClient mc = MinecraftClient.getInstance();
      ClientWorld world = mc.world;
      if (world == null || mc.player == null) return;
      ExecutorService current = this.worker;
      if (current.isShutdown()) return;
      int radius = Math.max(2, EventItemUse.options.getClampedViewDistance() + 2);
      ChunkPos center = mc.player.getChunkPos();
      for (int dx = -radius; dx <= radius; dx++) {
         for (int dz = -radius; dz <= radius; dz++) {
            int cx = center.x + dx;
            int cz = center.z + dz;
            WorldChunk chunk = world.getChunkManager().getWorldChunk(cx, cz, false);
            if (chunk != null) this.scanAsync(chunk);
         }
      }
   }

   private void scanAsync(WorldChunk chunk) {
      ExecutorService current = this.worker;
      if (current.isShutdown()) return;
      try {
         current.execute(() -> this.scanChunk(chunk));
      } catch (RuntimeException ignored) {
      }
   }

   private void scanChunk(WorldChunk chunk) {
      Map<Block, Integer> targetSnapshot = this.targets;
      Set<BlockPos> result = ConcurrentHashMap.newKeySet();
      ChunkSection[] sections = chunk.getSectionArray();
      int bottom = chunk.getBottomSectionCoord();
      int startX = chunk.getPos().getStartX();
      int startZ = chunk.getPos().getStartZ();
      for (int index = 0; index < sections.length; index++) {
         ChunkSection section = sections[index];
         if (section == null || section.isEmpty()
            || !section.hasAny(state -> targetSnapshot.containsKey(state.getBlock()))) continue;
         int baseY = (bottom + index) << 4;
         for (int x = 0; x < 16; x++) {
            for (int y = 0; y < 16; y++) {
               for (int z = 0; z < 16; z++) {
                  BlockState state = section.getBlockState(x, y, z);
                  if (state.isAir() || !targetSnapshot.containsKey(state.getBlock())) continue;
                  result.add(new BlockPos(startX + x, baseY + y, startZ + z));
               }
            }
         }
      }
      long key = chunk.getPos().toLong();
      if (result.isEmpty()) this.found.remove(key);
      else this.found.put(key, result);
      this.rebuildTargetList();
   }

   private void rebuildTargetList() {
      ArrayList<BlockPos> list = new ArrayList<>();
      for (Set<BlockPos> set : this.found.values()) list.addAll(set);
      this.targetSnapshot = List.copyOf(list);
      this.lastMatchedTargets = list.size();
      this.invalidateSnapshot();
   }

   /** Kept for the disconnect/game-left hook. */
   public void clearPositions() {
      this.found.clear();
      this.targetSnapshot = List.of();
      this.lastMatchedTargets = 0;
      this.invalidateSnapshot();
   }

   public List<BlockPos> getTargetSnapshot() {
      return this.targetSnapshot;
   }

   public java.awt.Color getTargetColor(BlockPos pos) {
      ClientWorld world = EventItemUse.world;
      if (world == null) return null;
      BlockState state = world.getBlockState(pos);
      Integer color = this.targets.get(state.getBlock());
      return color == null ? null : new java.awt.Color(color);
   }

   public java.awt.Color configuredColor(Block block) {
      Integer color = this.targets.get(block);
      return color == null ? null : new java.awt.Color(color);
   }

   public boolean isTracked(BlockPos pos) {
      Set<BlockPos> set = this.found.get(ChunkPos.toLong(pos.getX() >> 4, pos.getZ() >> 4));
      return set != null && set.contains(pos);
   }

   public int getFillAlpha() {
      return Math.max(0, Math.min(255, Math.round(this.opacity.getValue())));
   }

   public int getTracerAlpha() {
      return 255;
   }

   public int getLastMatchedTargets() {
      return this.lastMatchedTargets;
   }

   public int getLastScannedBlockEntities() {
      return this.lastMatchedTargets;
   }

   public void render(MatrixStack matrices, VertexConsumerProvider consumers, Vec3d camera, Vec3d tracerOrigin) {
      List<BlockPos> targets = this.targetSnapshot;
      if (targets.isEmpty()) return;
      int alpha = this.getFillAlpha();
      String shape = this.shapeMode.getValue();
      boolean drawSides = !shape.equalsIgnoreCase("Lines");
      boolean drawLines = !shape.equalsIgnoreCase("Sides");
      if (!drawLines && alpha <= 0 && !this.tracers.getValue()) return;
      if (this.snapshotSize != targets.size() || this.snapshotAlpha != alpha
         || !this.snapshotShape.equals(shape)) {
         ArrayList<int[]> snapshot = new ArrayList<>(targets.size());
         ClientWorld world = MinecraftClient.getInstance().world;
         if (world == null) return;
         for (BlockPos pos : targets) {
            if (!world.getChunkManager().isChunkLoaded(pos.getX() >> 4, pos.getZ() >> 4)) continue;
            BlockState state = world.getBlockState(pos);
            Integer rgb = this.targets.get(state.getBlock());
            if (rgb == null) continue;
            int fill = (alpha << 24) | rgb;
            int line = 0xFF000000 | rgb;
            int tracer = 0xFF000000 | rgb;
            snapshot.add(new int[]{pos.getX(), pos.getY(), pos.getZ(), fill, line, tracer});
         }
         this.renderSnapshot = snapshot.toArray(int[][]::new);
         this.snapshotSize = targets.size();
         this.snapshotAlpha = alpha;
         this.snapshotShape = shape;
      }
      int[][] snapshot = this.renderSnapshot;
      if (snapshot.length == 0) return;
      ClientWorld world = MinecraftClient.getInstance().world;
      if (world == null) return;
      boolean drawTracers = this.tracers.getValue();
      float width = Math.max(0.5F, this.tracerWidth.getValue());
      BlockEntityDebug debug = BlockEntityDebug.INSTANCE;
      boolean deferToDebug = debug != null && debug.isEnabled() && debug.getFillAlpha() > 0;
      BlockPos.Mutable probe = deferToDebug ? new BlockPos.Mutable() : null;
      Render3DUtils renderer = Render3DUtils.getFrame();
      boolean localRenderer = renderer == null;
      if (localRenderer) renderer = new Render3DUtils(matrices);
      for (int[] target : snapshot) {
         int x = target[0];
         int y = target[1];
         int z = target[2];
         if (!world.getChunkManager().isChunkLoaded(x >> 4, z >> 4)) continue;
         if (deferToDebug) {
            probe.set(x, y, z);
            if (debug.isTracked(probe)) continue;
         }
         if (drawSides) {
            renderer.renderStorageFilledBox(x - camera.x, y - camera.y, z - camera.z,
               x + 1.0 - camera.x, y + 1.0 - camera.y, z + 1.0 - camera.z, target[3]);
         }
         if (drawLines) {
            drawEdges(renderer, target[4], camera, x, y, z, width);
         }
         if (drawTracers) {
            renderer.renderStorageLine(target[5], tracerOrigin.x, tracerOrigin.y, tracerOrigin.z,
               x + 0.5 - camera.x, y + 0.5 - camera.y, z + 0.5 - camera.z, width);
         }
      }
      if (localRenderer) renderer.flush();
   }

   private static void drawEdges(Render3DUtils renderer, int color, Vec3d camera,
                                 int x, int y, int z, float width) {
      double x0 = x - camera.x;
      double y0 = y - camera.y;
      double z0 = z - camera.z;
      double x1 = x0 + 1.0;
      double y1 = y0 + 1.0;
      double z1 = z0 + 1.0;
      renderer.renderStorageLine(color, x0, y0, z0, x1, y0, z0, width);
      renderer.renderStorageLine(color, x1, y0, z0, x1, y0, z1, width);
      renderer.renderStorageLine(color, x1, y0, z1, x0, y0, z1, width);
      renderer.renderStorageLine(color, x0, y0, z1, x0, y0, z0, width);
      renderer.renderStorageLine(color, x0, y1, z0, x1, y1, z0, width);
      renderer.renderStorageLine(color, x1, y1, z0, x1, y1, z1, width);
      renderer.renderStorageLine(color, x1, y1, z1, x0, y1, z1, width);
      renderer.renderStorageLine(color, x0, y1, z1, x0, y1, z0, width);
      renderer.renderStorageLine(color, x0, y0, z0, x0, y1, z0, width);
      renderer.renderStorageLine(color, x1, y0, z0, x1, y1, z0, width);
      renderer.renderStorageLine(color, x1, y0, z1, x1, y1, z1, width);
      renderer.renderStorageLine(color, x0, y0, z1, x0, y1, z1, width);
   }
}
