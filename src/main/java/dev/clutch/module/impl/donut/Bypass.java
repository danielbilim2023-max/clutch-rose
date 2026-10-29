package dev.clutch.module.impl.donut;

import io.netty.buffer.Unpooled;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.block.entity.MobSpawnerBlockEntity;
import net.minecraft.client.toast.SystemToast;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtString;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkData;
import net.minecraft.network.packet.s2c.play.ChunkDataS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.PalettesFactory;
import net.minecraft.world.chunk.WorldChunk;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventBlockUpdate;
import dev.clutch.event.impl.EventChunkData;
import dev.clutch.event.impl.EventStep;
import dev.clutch.event.impl.EventSync;
import dev.clutch.event.impl.EventTick;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.utils.render.Render3DUtils;

/**
 * Packet-level mob spawner ESP.
 *
 * <p>The primary path runs from the raw {@link ChunkDataS2CPacket}, before the client world
 * applies it. Block entities are read straight out of the packet's spawner list, and the section
 * payload is parsed on a worker for spawner block states. That means a spawner can be marked and
 * beamed before its chunk is loaded, which is exactly the window where a client-side anti-ESP or
 * a state-scrambling anti-xray layer would normally hide it.</p>
 *
 * <p>When a section palette claims a spawner but the packet's readable states do not contain one,
 * the module adds a <b>prediction</b> hit at the section centre and draws a section-sized red
 * outline. That covers the common anti-xray case where the palette keeps the real block type but
 * the state array is obfuscated. Live block updates and block-entity updates are also queried, so
 * a spawner revealed after the initial chunk payload is picked up immediately.</p>
 *
 * <p>Rendering is one batched {@link Render3DUtils} pass. Hits survive chunk unload for the
 * configured retention time so the beam does not vanish when the server unloads the chunk behind
 * you.</p>
 */
@ModuleAnnotation(name = "Bypass", category = Category.PLAYER,
   desc = "Packet-level spawner ESP that predicts spawners before the chunk loads")
@Environment(EnvType.CLIENT)
public final class Bypass extends Module {
   private static final int RED = 0xFF2020;
   private static final long PRUNE_INTERVAL_MS = 1000L;
   private static final double SNAPSHOT_MOVE_SQ = 64.0;

   public static Bypass INSTANCE;

   public final BooleanSetting packetScan = new BooleanSetting(this, "Packet Scan", true);
   public final BooleanSetting sectionScan = new BooleanSetting(this, "Section Scan", true);
   public final BooleanSetting palettePrediction = new BooleanSetting(this, "Palette Prediction", true);
   public final BooleanSetting dungeonPrediction = new BooleanSetting(this, "Dungeon Prediction", true);
   public final SliderSetting dungeonMinConfidence = new SliderSetting(this, "Dungeon Confidence", 55.0F, 30.0F, 95.0F, 1.0F)
      .setVisible(this.dungeonPrediction::getValue);
   public final BooleanSetting roomBoxes = new BooleanSetting(this, "Room Boxes", true)
      .setVisible(this.dungeonPrediction::getValue);
   public final BooleanSetting renderUnloaded = new BooleanSetting(this, "Render Unloaded", true);
   public final ModeSetting beamMode = new ModeSetting(this, "Beam", "Full", "Column", "Box");
   public final BooleanSetting tracers = new BooleanSetting(this, "Tracers", false);
   public final SliderSetting tracerWidth = new SliderSetting(this, "Tracer Width", 1.5F, 0.5F, 4.0F, 0.1F)
      .setVisible(this.tracers::getValue);
   public final SliderSetting retentionSeconds = new SliderSetting(this, "Retention Seconds", 90.0F, 5.0F, 600.0F, 5.0F);
   public final SliderSetting maxShown = new SliderSetting(this, "Max Shown", 200.0F, 1.0F, 1000.0F, 1.0F);
   public final BooleanSetting sound = new BooleanSetting(this, "Sound", true);
   public final BooleanSetting toast = new BooleanSetting(this, "Toast", true);
   public final BooleanSetting chat = new BooleanSetting(this, "Chat Coords", false);

   private final ConcurrentHashMap<Long, SpawnerHit> hits = new ConcurrentHashMap<>();
   private final java.util.Set<Long> queuedSections = ConcurrentHashMap.newKeySet();
   private final AtomicInteger revision = new AtomicInteger();
   private volatile ExecutorService worker;
   private volatile List<SpawnerHit> snapshot = List.of();
   private volatile int snapshotRevision = -1;
   private volatile int snapshotCap = -1;
   private volatile double snapshotX;
   private volatile double snapshotY;
   private volatile double snapshotZ;
   private Object lastWorld;
   private long lastPrune;
   private long lastSoundAt;
   private long lastToastAt;
   private long lastChatAt;

   public Bypass() {
      super();
      INSTANCE = this;
   }

   @Override
   protected void onEnable() {
      this.clearState();
      this.lastWorld = EventItemUse.world;
      this.lastPrune = 0L;
      ExecutorService current = this.worker;
      if (current == null || current.isShutdown()) {
         this.worker = Executors.newSingleThreadExecutor(task -> {
            Thread thread = new Thread(task, "clutch-bypass-packet-scan");
            thread.setDaemon(true);
            thread.setPriority(Thread.MIN_PRIORITY);
            return thread;
         });
      }
      this.scanLoadedChunks();
      super.onEnable();
   }

   @Override
   protected void onDisable() {
      ExecutorService current = this.worker;
      this.worker = null;
      if (current != null) current.shutdownNow();
      this.clearState();
      this.lastWorld = null;
      super.onDisable();
   }

   private void clearState() {
      this.hits.clear();
      this.queuedSections.clear();
      this.snapshot = List.of();
      this.snapshotRevision = -1;
      this.snapshotCap = -1;
      this.revision.incrementAndGet();
   }

   /** A new ClientWorld is being constructed: everything from the old dimension is stale. */
   @EventTarget
   public void onSync(EventSync event) {
      this.clearState();
      this.lastWorld = null;
   }

   @EventTarget
   public void onTick(EventTick event) {
      if (EventItemUse.world == null) return;
      if (this.lastWorld != EventItemUse.world) {
         this.lastWorld = EventItemUse.world;
         this.clearState();
         this.scanLoadedChunks();
         return;
      }
      if (EventItemUse.player == null) return;
      long now = System.currentTimeMillis();
      if (now - this.lastPrune >= PRUNE_INTERVAL_MS) {
         this.lastPrune = now;
         this.prune(now);
      }
   }

   @EventTarget
   public void onChunkData(EventChunkData event) {
      if (event.getChunk() != null) this.scanWorldChunk(event.getChunk());
   }

   @EventTarget
   public void onBlockUpdate(EventBlockUpdate event) {
      BlockPos pos = event.getPos();
      if (pos == null) return;
      if (event.getNewState() != null && event.getNewState().isOf(Blocks.SPAWNER)) {
         this.add(pos, Source.WORLD_STATE, "");
      } else if (event.getOldState() != null && event.getOldState().isOf(Blocks.SPAWNER)) {
         this.remove(pos);
      }
   }

   /**
    * Runs before the packet is applied to the client. Block entities are cheap enough to walk on
    * this thread; the section payload is copied and handed to the worker.
    */
   @EventTarget
   public void onPacket(EventStep event) {
      if (event.isSend() || !this.isEnabled()) return;
      Packet<?> packet = event.getPacket();
      if (packet instanceof ChunkDataS2CPacket chunkPacket) {
         this.handleChunkPacket(chunkPacket);
         return;
      }
      if (packet instanceof BlockEntityUpdateS2CPacket entityPacket) {
         if (entityPacket.getBlockEntityType() == BlockEntityType.MOB_SPAWNER) {
            this.add(entityPacket.getPos(), Source.PACKET_UPDATE, mobType(entityPacket.getNbt()));
         }
         return;
      }
      if (packet instanceof BlockUpdateS2CPacket blockPacket) {
         if (blockPacket.getState().isOf(Blocks.SPAWNER)) {
            this.add(blockPacket.getPos(), Source.PACKET_UPDATE, "");
         }
         return;
      }
      if (packet instanceof ChunkDeltaUpdateS2CPacket deltaPacket) {
         deltaPacket.visitUpdates((pos, state) -> {
            if (state != null && state.isOf(Blocks.SPAWNER)) {
               this.add(pos, Source.PACKET_UPDATE, "");
            }
         });
      }
   }

   private void handleChunkPacket(ChunkDataS2CPacket packet) {
      ChunkData data = packet.getChunkData();
      int chunkX = packet.getChunkX();
      int chunkZ = packet.getChunkZ();

      if (this.packetScan.getValue()) {
         data.getBlockEntities(chunkX, chunkZ).accept((pos, type, nbt) -> {
            if (type == BlockEntityType.MOB_SPAWNER) {
               this.add(pos, Source.PACKET_BE, mobType(nbt));
            }
         });
      }

      if (!this.sectionScan.getValue()) return;
      World world = EventItemUse.world;
      if (world == null) return;

      PacketByteBuf raw = data.getSectionsDataBuf();
      int readable = raw.readableBytes();
      if (readable <= 0) return;
      byte[] copy = new byte[readable];
      raw.getBytes(raw.readerIndex(), copy);

      int sections = world.countVerticalSections();
      int bottom = world.getBottomSectionCoord();
      DynamicRegistryManager registries = world.getRegistryManager();
      boolean predict = this.palettePrediction.getValue();
      boolean dungeons = this.dungeonPrediction.getValue();
      int minConfidence = Math.round(this.dungeonMinConfidence.getValue());
      boolean rooms = this.roomBoxes.getValue();
      this.submitSectionScan(copy, sections, bottom, chunkX, chunkZ, world, registries,
         predict, dungeons, minConfidence, rooms);
   }

   private void submitSectionScan(byte[] data, int sections, int bottom, int chunkX, int chunkZ,
                                  World world, DynamicRegistryManager registries, boolean predict,
                                  boolean dungeons, int minConfidence, boolean rooms) {
      ExecutorService current = this.worker;
      if (current == null || current.isShutdown()) return;
      long key = ChunkPos.toLong(chunkX, chunkZ);
      if (!this.queuedSections.add(key)) return;
      try {
         current.execute(() -> {
            try {
               this.scanPacketSections(data, sections, bottom, chunkX, chunkZ,
                  world, registries, predict, dungeons, minConfidence, rooms);
            } finally {
               this.queuedSections.remove(key);
            }
         });
      } catch (RuntimeException ignored) {
         this.queuedSections.remove(key);
      }
   }

   /** Off-thread replay of the chunk's serialized sections. */
   private void scanPacketSections(byte[] data, int sections, int bottom, int chunkX, int chunkZ,
                                   World world, DynamicRegistryManager registries, boolean predict,
                                   boolean dungeons, int minConfidence, boolean rooms) {
      if (!this.isEnabled() || EventItemUse.world != world) return;
      PacketByteBuf buf = new PacketByteBuf(Unpooled.wrappedBuffer(data));
      PalettesFactory factory;
      try {
         factory = PalettesFactory.fromRegistryManager(registries);
      } catch (Throwable ignored) {
         return;
      }

      ChunkSection[] parsed = new ChunkSection[sections];
      for (int index = 0; index < sections; index++) {
         if (!buf.isReadable()) break;
         if (EventItemUse.world != world) return;
         try {
            ChunkSection section = new ChunkSection(factory);
            section.readDataPacket(buf);
            parsed[index] = section;
         } catch (Throwable ignored) {
            break;
         }
      }

      int startX = chunkX << 4;
      int startZ = chunkZ << 4;
      ChunkGrid grid = ChunkGrid.fromSections(parsed, bottom, startX, startZ);
      this.analyzeGrid(grid, Source.PACKET_STATE, paletteFlags(parsed), predict, dungeons,
         minConfidence, rooms);
   }

   private void scanLoadedChunks() {
      if (EventItemUse.world == null || EventItemUse.player == null) return;
      int distance = EventItemUse.options == null ? 8 : EventItemUse.options.getClampedViewDistance();
      ChunkPos center = EventItemUse.player.getChunkPos();
      for (int dx = -distance; dx <= distance; dx++) {
         for (int dz = -distance; dz <= distance; dz++) {
            WorldChunk chunk = EventItemUse.world.getChunkManager()
               .getWorldChunk(center.x + dx, center.z + dz, false);
            if (chunk != null) this.scanWorldChunk(chunk);
         }
      }
   }

   private void scanWorldChunk(WorldChunk chunk) {
      for (BlockEntity blockEntity : chunk.getBlockEntities().values()) {
         if (blockEntity instanceof MobSpawnerBlockEntity spawner) {
            this.add(spawner.getPos(), Source.WORLD_BE, mobType(spawner));
         }
      }

      if (!this.sectionScan.getValue()) return;
      World world = EventItemUse.world;
      if (world == null) return;
      ExecutorService current = this.worker;
      if (current == null || current.isShutdown()) return;
      long key = chunk.getPos().toLong();
      if (!this.queuedSections.add(key)) return;

      boolean predict = this.palettePrediction.getValue();
      boolean dungeons = this.dungeonPrediction.getValue();
      int minConfidence = Math.round(this.dungeonMinConfidence.getValue());
      boolean rooms = this.roomBoxes.getValue();
      try {
         current.execute(() -> {
            try {
               if (!this.isEnabled() || EventItemUse.world != world) return;
               if (!world.getChunkManager().isChunkLoaded(chunk.getPos().x, chunk.getPos().z)) return;
               ChunkSection[] sections = chunk.getSectionArray();
               ChunkGrid grid = ChunkGrid.fromSections(sections, chunk.getBottomSectionCoord(),
                  chunk.getPos().getStartX(), chunk.getPos().getStartZ());
               this.analyzeGrid(grid, Source.WORLD_STATE, paletteFlags(sections), predict, dungeons,
                  minConfidence, rooms);
            } finally {
               this.queuedSections.remove(key);
            }
         });
      } catch (RuntimeException ignored) {
         this.queuedSections.remove(key);
      }
   }

   private static boolean[] paletteFlags(ChunkSection[] sections) {
      boolean[] flags = new boolean[sections.length];
      for (int i = 0; i < sections.length; i++) {
         ChunkSection section = sections[i];
         flags[i] = section != null && section.hasAny(state -> state.isOf(Blocks.SPAWNER));
      }
      return flags;
   }

   /**
    * Turns the chunk into state hits, palette-only predictions, and dungeon-room predictions.
    * The dungeon pass is the expensive part, so it only runs when a section actually contains
    * cobblestone or mossy cobblestone.
    */
   private void analyzeGrid(ChunkGrid grid, Source stateSource, boolean[] paletteSpawner,
                            boolean palettePredict, boolean dungeons, int minConfidence,
                            boolean showRooms) {
      int sectionCount = grid.height >> 4;
      int[] exactPerSection = new int[sectionCount];
      int dungeonShellCount = 0;

      for (int y = 0; y < grid.height; y++) {
         for (int z = 0; z < 16; z++) {
            for (int x = 0; x < 16; x++) {
               BlockState state = grid.get(x, y, z);
               if (state == null) continue;
               if (state.isOf(Blocks.SPAWNER)) {
                  this.add(new BlockPos(grid.startX + x, grid.worldY(y), grid.startZ + z),
                     stateSource, "", 100, null);
                  exactPerSection[y >> 4]++;
               } else if (isDungeonShell(state)) {
                  dungeonShellCount++;
               }
            }
         }
      }

      if (palettePredict) {
         for (int index = 0; index < paletteSpawner.length && index < sectionCount; index++) {
            if (paletteSpawner[index] && exactPerSection[index] == 0) {
               this.add(new BlockPos(grid.startX + 8, grid.worldY(index * 16 + 8), grid.startZ + 8),
                  Source.PREDICTED, "", 45, null);
            }
         }
      }

      // Villages and cobble builds can produce a handful of shell blocks; a dungeon room has a
      // real cluster. The threshold keeps the expensive flood fill off most chunks.
      if (dungeons && dungeonShellCount >= 12) {
         this.detectDungeons(grid, minConfidence, showRooms);
      }
   }

   /**
    * Dungeon-room heuristic. A vanilla monster room is a compact, roughly rectangular air pocket
    * wrapped in cobblestone/mossy cobblestone, with a solid floor and ceiling. Obfuscation usually
    * keeps those room blocks visible even when it hides the spawner itself, so the room centre is a
    * much better prediction than a whole-section marker.
    */
   private void detectDungeons(ChunkGrid grid, int minConfidence, boolean showRooms) {
      boolean[] visited = new boolean[grid.states.length];
      int[] queue = new int[grid.states.length];
      int rooms = 0;
      int components = 0;

      for (int sy = 0; sy < grid.height; sy++) {
         for (int sz = 0; sz < 16; sz++) {
            for (int sx = 0; sx < 16; sx++) {
               int start = grid.index(sx, sy, sz);
               if (visited[start]) continue;
               BlockState startState = grid.states[start];
               if (startState == null || !startState.isAir()) continue;

               int head = 0;
               int tail = 0;
               int volume = 0;
               int minX = 15;
               int maxX = 0;
               int minY = grid.height - 1;
               int maxY = 0;
               int minZ = 15;
               int maxZ = 0;

               visited[start] = true;
               queue[tail++] = start;
               while (head < tail) {
                  int index = queue[head++];
                  int x = index & 15;
                  int z = (index >> 4) & 15;
                  int y = index >> 8;
                  if (!grid.isAir(x, y, z)) continue;

                  volume++;
                  if (x < minX) minX = x;
                  if (x > maxX) maxX = x;
                  if (y < minY) minY = y;
                  if (y > maxY) maxY = y;
                  if (z < minZ) minZ = z;
                  if (z > maxZ) maxZ = z;

                  tail = enqueueAir(grid, visited, queue, tail, x, y - 1, z);
                  tail = enqueueAir(grid, visited, queue, tail, x, y + 1, z);
                  tail = enqueueAir(grid, visited, queue, tail, x - 1, y, z);
                  tail = enqueueAir(grid, visited, queue, tail, x + 1, y, z);
                  tail = enqueueAir(grid, visited, queue, tail, x, y, z - 1);
                  tail = enqueueAir(grid, visited, queue, tail, x, y, z + 1);
               }

               if (++components > 512) return;
               if (volume < 24 || volume > 512) continue;
               int width = maxX - minX + 1;
               int height = maxY - minY + 1;
               int depth = maxZ - minZ + 1;
               if (width < 4 || width > 11 || depth < 4 || depth > 11 || height < 2 || height > 8) {
                  continue;
               }

               double fill = volume / (double) (width * height * depth);
               if (fill < 0.32) continue;

               int shell = 0;
               int shellKnown = 0;
               int ox1 = minX - 1;
               int ox2 = maxX + 1;
               int oy1 = minY - 1;
               int oy2 = maxY + 1;
               int oz1 = minZ - 1;
               int oz2 = maxZ + 1;
               for (int y = oy1; y <= oy2; y++) {
                  for (int z = oz1; z <= oz2; z++) {
                     for (int x = ox1; x <= ox2; x++) {
                        boolean onShell = x == ox1 || x == ox2 || y == oy1 || y == oy2
                           || z == oz1 || z == oz2;
                        if (!onShell) continue;
                        BlockState state = grid.get(x, y, z);
                        if (state == null) continue;
                        shellKnown++;
                        if (isDungeonShell(state)) shell++;
                     }
                  }
               }
               double shellRatio = shellKnown == 0 ? 0.0 : shell / (double) shellKnown;
               int footprint = width * depth;
               if (shellKnown < footprint || shellRatio < 0.12) continue;

               int floorSolid = 0;
               int floorKnown = 0;
               int ceilingSolid = 0;
               int ceilingKnown = 0;
               for (int z = minZ; z <= maxZ; z++) {
                  for (int x = minX; x <= maxX; x++) {
                     BlockState below = grid.get(x, minY - 1, z);
                     if (below != null) {
                        floorKnown++;
                        if (below.isOpaque()) floorSolid++;
                     }
                     BlockState above = grid.get(x, maxY + 1, z);
                     if (above != null) {
                        ceilingKnown++;
                        if (above.isOpaque()) ceilingSolid++;
                     }
                  }
               }
               double floorRatio = floorKnown == 0 ? 0.0 : floorSolid / (double) floorKnown;
               double ceilingRatio = ceilingKnown == 0 ? 0.0 : ceilingSolid / (double) ceilingKnown;
               if (floorKnown < footprint / 2 || ceilingKnown < footprint / 2) continue;
               if (floorRatio < 0.45 || ceilingRatio < 0.45) continue;

               int worldSpawnerY = grid.worldY(minY);
               int confidence = (int) (fill * 25.0 + shellRatio * 40.0
                  + floorRatio * 15.0 + ceilingRatio * 15.0);
               if (width >= 5 && width <= 9 && depth >= 5 && depth <= 9) confidence += 5;
               if (height >= 3 && height <= 5) confidence += 5;
               if (worldSpawnerY < 40) confidence += 5;
               if (worldSpawnerY > 100) confidence -= 5;
               confidence = Math.max(0, Math.min(100, confidence));
               if (confidence < minConfidence) continue;

               int centerX = (minX + maxX) / 2;
               int centerZ = (minZ + maxZ) / 2;
               BlockPos spawner = new BlockPos(grid.startX + centerX, grid.worldY(minY),
                  grid.startZ + centerZ);
               RoomBox room = showRooms
                  ? new RoomBox(grid.startX + minX, grid.worldY(minY), grid.startZ + minZ,
                     grid.startX + maxX + 1, grid.worldY(maxY) + 1, grid.startZ + maxZ + 1)
                  : null;
               this.add(spawner, Source.DUNGEON, "", confidence, room);
               if (++rooms >= 6) return;
            }
         }
      }
   }

   private static int enqueueAir(ChunkGrid grid, boolean[] visited, int[] queue, int tail,
                                 int x, int y, int z) {
      if (x < 0 || x > 15 || z < 0 || z > 15 || y < 0 || y >= grid.height) return tail;
      int index = grid.index(x, y, z);
      if (visited[index]) return tail;
      BlockState state = grid.states[index];
      if (state == null || !state.isAir()) return tail;
      visited[index] = true;
      queue[tail] = index;
      return tail + 1;
   }

   private static boolean isDungeonShell(BlockState state) {
      return state.isOf(Blocks.COBBLESTONE) || state.isOf(Blocks.MOSSY_COBBLESTONE);
   }

   private void add(BlockPos pos, Source source, String mob) {
      this.add(pos, source, mob, source.exact ? 100 : 45, null);
   }

   private void add(BlockPos pos, Source source, String mob, int confidence, RoomBox room) {
      BlockPos immutable = pos.toImmutable();
      long key = immutable.asLong();
      long now = System.currentTimeMillis();
      SpawnerHit next = new SpawnerHit(immutable, source, mob == null ? "" : mob, now,
         source == Source.PREDICTED, Math.max(0, Math.min(100, confidence)), room);
      SpawnerHit existing = this.hits.putIfAbsent(key, next);
      if (existing == null) {
         this.revision.incrementAndGet();
         this.notifyFoundAsync(next);
         return;
      }
      if (existing.upgrade(source, mob, now, confidence, room)) {
         this.revision.incrementAndGet();
      }
   }

   private void remove(BlockPos pos) {
      if (this.hits.remove(pos.toImmutable().asLong()) != null) {
         this.revision.incrementAndGet();
      }
   }

   private void prune(long now) {
      long retention = Math.max(5L, Math.round(this.retentionSeconds.getValue())) * 1000L;
      World world = EventItemUse.world;
      this.hits.entrySet().removeIf(entry -> {
         SpawnerHit hit = entry.getValue();
         boolean loaded = world != null
            && world.getChunkManager().isChunkLoaded(hit.pos.getX() >> 4, hit.pos.getZ() >> 4);
         return !loaded && now - hit.lastSeen > retention;
      });
   }

   private void rebuildSnapshot(int cap, double px, double py, double pz) {
      ArrayList<SpawnerHit> list = new ArrayList<>(this.hits.values());
      World world = EventItemUse.world;
      boolean showUnloaded = this.renderUnloaded.getValue();
      if (world != null && !showUnloaded) {
         list.removeIf(hit -> !world.getChunkManager()
            .isChunkLoaded(hit.pos.getX() >> 4, hit.pos.getZ() >> 4));
      }
      list.sort(Comparator
         .<SpawnerHit>comparingInt(hit -> hit.source.exact ? 0 : 1)
         .thenComparingInt(hit -> -hit.confidence)
         .thenComparingDouble(hit -> hit.distanceSq(px, py, pz)));
      if (list.size() > cap) list = new ArrayList<>(list.subList(0, cap));
      this.snapshot = List.copyOf(list);
      this.snapshotRevision = this.revision.get();
      this.snapshotCap = cap;
      this.snapshotX = px;
      this.snapshotY = py;
      this.snapshotZ = pz;
   }

   public void render(MatrixStack matrices, Vec3d camera) {
      this.render(matrices, camera, Vec3d.ZERO);
   }

   public void render(MatrixStack matrices, Vec3d camera, Vec3d tracerOrigin) {
      if (EventItemUse.world == null || EventItemUse.player == null || camera == null) return;

      int cap = Math.max(1, Math.round(this.maxShown.getValue()));
      double px = EventItemUse.player.getX();
      double py = EventItemUse.player.getY();
      double pz = EventItemUse.player.getZ();
      double movedX = px - this.snapshotX;
      double movedY = py - this.snapshotY;
      double movedZ = pz - this.snapshotZ;
      boolean moved = movedX * movedX + movedY * movedY + movedZ * movedZ > SNAPSHOT_MOVE_SQ;
      if (this.snapshotRevision != this.revision.get() || this.snapshotCap != cap || moved) {
         this.rebuildSnapshot(cap, px, py, pz);
      }

      List<SpawnerHit> visible = this.snapshot;
      if (visible.isEmpty()) return;

      long now = System.currentTimeMillis();
      double pulse = (Math.sin(now / 160.0) + 1.0) * 0.5;
      int beamAlpha = 18 + (int) (30.0 * pulse);
      int coreAlpha = 100 + (int) (80.0 * pulse);
      int boxAlpha = 60 + (int) (70.0 * pulse);
      int lineArgb = 0xFF000000 | RED;
      int tracerArgb = 0xFF000000 | RED;
      String mode = this.beamMode.getValue();
      boolean drawBeam = !"Box".equalsIgnoreCase(mode);
      boolean fullBeam = !"Column".equalsIgnoreCase(mode);
      double worldBottom = EventItemUse.world.getBottomY() - camera.y;
      double worldTop = EventItemUse.world.getTopYInclusive() + 1.0 - camera.y;
      boolean drawTracers = this.tracers.getValue();
      boolean showRooms = this.roomBoxes.getValue();
      float tracerWidth = Math.max(0.5F, this.tracerWidth.getValue());
      Vec3d origin = tracerOrigin == null ? Vec3d.ZERO : tracerOrigin;

      Render3DUtils renderer = Render3DUtils.getFrame();
      boolean localRenderer = renderer == null;
      if (localRenderer) renderer = new Render3DUtils(matrices);

      for (SpawnerHit hit : visible) {
         double x = hit.pos.getX() - camera.x;
         double y = hit.pos.getY() - camera.y;
         double z = hit.pos.getZ() - camera.z;
         int confidence = Math.max(10, hit.confidence);
         int hitBeamAlpha = Math.max(8, beamAlpha * confidence / 100);
         int hitCoreAlpha = Math.max(20, coreAlpha * confidence / 100);
         int hitBoxAlpha = Math.max(20, boxAlpha * confidence / 100);
         int hitBeamArgb = (hitBeamAlpha << 24) | RED;
         int hitCoreArgb = (hitCoreAlpha << 24) | RED;
         int hitBoxArgb = (hitBoxAlpha << 24) | RED;

         if (drawBeam) {
            double bottom = fullBeam ? worldBottom : y - 12.0;
            double top = fullBeam ? worldTop : y + 12.0;
            renderer.renderStorageFilledBox(x + 0.36, bottom, z + 0.36,
               x + 0.64, top, z + 0.64, hitBeamArgb, 0);
            renderer.renderStorageFilledBox(x + 0.46, bottom, z + 0.46,
               x + 0.54, top, z + 0.54, hitCoreArgb, 0);
         }

         RoomBox room = hit.room;
         if (room != null && showRooms) {
            // Dungeon prediction: show the inferred room and the likely spawner cell.
            double rx1 = room.x1 - camera.x;
            double ry1 = room.y1 - camera.y;
            double rz1 = room.z1 - camera.z;
            double rx2 = room.x2 - camera.x;
            double ry2 = room.y2 - camera.y;
            double rz2 = room.z2 - camera.z;
            drawOutline(renderer, lineArgb, rx1, ry1, rz1, rx2, ry2, rz2);
            int roomAlpha = Math.max(6, boxAlpha * confidence / 600);
            renderer.renderStorageFilledBox(rx1, ry1, rz1, rx2, ry2, rz2,
               (roomAlpha << 24) | RED, 0);
            renderer.renderStorageFilledBox(x - 0.3, y - 0.3, z - 0.3,
               x + 0.3, y + 0.3, z + 0.3, hitBoxArgb, 0);
         } else if (hit.section) {
            // Palette prediction: the spawner is somewhere inside this section.
            drawOutline(renderer, lineArgb, x - 8.0, y - 8.0, z - 8.0,
               x + 8.0, y + 8.0, z + 8.0);
            renderer.renderStorageFilledBox(x - 0.3, y - 0.3, z - 0.3,
               x + 0.3, y + 0.3, z + 0.3, hitBoxArgb, 0);
         } else {
            renderer.renderStorageFilledBox(x + 0.05, y + 0.05, z + 0.05,
               x + 0.95, y + 0.95, z + 0.95, hitBoxArgb, 0);
            drawOutline(renderer, lineArgb, x, y, z, x + 1.0, y + 1.0, z + 1.0);
         }

         if (drawTracers) {
            renderer.renderStorageLine(tracerArgb, origin.x, origin.y, origin.z,
               x + 0.5, y + 0.5, z + 0.5, tracerWidth);
         }
      }

      if (localRenderer) renderer.flush();
   }

   private static void drawOutline(Render3DUtils renderer, int argb,
                                   double x1, double y1, double z1,
                                   double x2, double y2, double z2) {
      renderer.renderStorageLine(argb, x1, y1, z1, x2, y1, z1, 1.5F);
      renderer.renderStorageLine(argb, x2, y1, z1, x2, y1, z2, 1.5F);
      renderer.renderStorageLine(argb, x2, y1, z2, x1, y1, z2, 1.5F);
      renderer.renderStorageLine(argb, x1, y1, z2, x1, y1, z1, 1.5F);
      renderer.renderStorageLine(argb, x1, y2, z1, x2, y2, z1, 1.5F);
      renderer.renderStorageLine(argb, x2, y2, z1, x2, y2, z2, 1.5F);
      renderer.renderStorageLine(argb, x2, y2, z2, x1, y2, z2, 1.5F);
      renderer.renderStorageLine(argb, x1, y2, z2, x1, y2, z1, 1.5F);
      renderer.renderStorageLine(argb, x1, y1, z1, x1, y2, z1, 1.5F);
      renderer.renderStorageLine(argb, x2, y1, z1, x2, y2, z1, 1.5F);
      renderer.renderStorageLine(argb, x2, y1, z2, x2, y2, z2, 1.5F);
      renderer.renderStorageLine(argb, x1, y1, z2, x1, y2, z2, 1.5F);
   }

   private void notifyFoundAsync(SpawnerHit hit) {
      if (!this.isEnabled()) return;
      if (EventItemUse.isOnThread()) {
         this.notifyFound(hit);
      } else {
         EventItemUse.execute(() -> this.notifyFound(hit));
      }
   }

   private void notifyFound(SpawnerHit hit) {
      if (EventItemUse.player == null) return;
      long now = System.currentTimeMillis();
      String coords = hit.pos.getX() + ", " + hit.pos.getY() + ", " + hit.pos.getZ();
      String mob = hit.mob == null || hit.mob.isEmpty() ? "" : " (" + hit.mob + ")";
      String kind = hit.source == Source.DUNGEON
         ? "dungeon prediction " : hit.section ? "predicted spawner " : "spawner ";
      String confidence = " [" + hit.confidence + "%]";

      if (this.sound.getValue() && now - this.lastSoundAt >= 350L) {
         EventItemUse.player.playSound(SoundEvents.BLOCK_NOTE_BLOCK_PLING.value(), 0.8F, 1.35F);
         this.lastSoundAt = now;
      }
      if (this.toast.getValue() && now - this.lastToastAt >= 900L) {
         SystemToast.show(EventItemUse.getToastManager(), SystemToast.Type.PERIODIC_NOTIFICATION,
            Text.literal("Bypass"), Text.literal(kind + coords + mob + confidence));
         this.lastToastAt = now;
      }
      if (this.chat.getValue() && now - this.lastChatAt >= 500L) {
         EventItemUse.player.sendMessage(Text.literal("[Bypass] " + kind + coords + mob + confidence), false);
         this.lastChatAt = now;
      }
   }

   private static String mobType(NbtCompound nbt) {
      if (nbt == null) return "";
      try {
         NbtCompound spawnData = nbt.getCompoundOrEmpty("SpawnData");
         NbtElement entity = spawnData.get("entity");
         if (entity instanceof NbtString string) {
            return string.asString().orElse("");
         }
         if (entity instanceof NbtCompound compound) {
            String id = compound.getString("id", "");
            if (!id.isEmpty()) return id;
         }
         String id = spawnData.getString("id", "");
         if (!id.isEmpty()) return id;
         return nbt.getString("EntityId", "");
      } catch (Throwable ignored) {
         return "";
      }
   }

   private static String mobType(MobSpawnerBlockEntity spawner) {
      try {
         Entity entity = spawner.getLogic().getRenderedEntity(EventItemUse.world, spawner.getPos());
         if (entity != null) return entity.getType().getName().getString();
      } catch (Throwable ignored) {
      }
      return "";
   }

   private enum Source {
      PREDICTED(0, false),
      DUNGEON(1, false),
      PACKET_STATE(2, true),
      WORLD_STATE(2, true),
      PACKET_BE(3, true),
      WORLD_BE(3, true),
      PACKET_UPDATE(4, true);

      final int rank;
      final boolean exact;

      Source(int rank, boolean exact) {
         this.rank = rank;
         this.exact = exact;
      }
   }

   private static final class SpawnerHit {
      final BlockPos pos;
      volatile Source source;
      volatile String mob;
      volatile long lastSeen;
      volatile boolean section;
      volatile int confidence;
      volatile RoomBox room;

      SpawnerHit(BlockPos pos, Source source, String mob, long now, boolean section,
                 int confidence, RoomBox room) {
         this.pos = pos;
         this.source = source;
         this.mob = mob;
         this.lastSeen = now;
         this.section = section;
         this.confidence = confidence;
         this.room = room;
      }

      boolean upgrade(Source next, String nextMob, long now, int nextConfidence, RoomBox nextRoom) {
         boolean changed = false;
         int conf = Math.max(0, Math.min(100, nextConfidence));
         if (next.rank > this.source.rank || (next.rank == this.source.rank && conf > this.confidence)) {
            this.source = next;
            changed = true;
         }
         if (conf > this.confidence) {
            this.confidence = conf;
            changed = true;
         }
         if (next.exact && this.section) {
            this.section = false;
            changed = true;
         }
         if (nextMob != null && !nextMob.isEmpty() && !nextMob.equals(this.mob)) {
            this.mob = nextMob;
            changed = true;
         }
         if (nextRoom != null) {
            this.room = nextRoom;
            changed = true;
         }
         this.lastSeen = now;
         return changed;
      }

      double distanceSq(double px, double py, double pz) {
         double dx = this.pos.getX() + 0.5 - px;
         double dy = this.pos.getY() + 0.5 - py;
         double dz = this.pos.getZ() + 0.5 - pz;
         return dx * dx + dy * dy + dz * dz;
      }
   }

   private static final class RoomBox {
      final double x1;
      final double y1;
      final double z1;
      final double x2;
      final double y2;
      final double z2;

      RoomBox(double x1, double y1, double z1, double x2, double y2, double z2) {
         this.x1 = x1;
         this.y1 = y1;
         this.z1 = z1;
         this.x2 = x2;
         this.y2 = y2;
         this.z2 = z2;
      }
   }

   /** Compact 16 x height x 16 state grid for one chunk. */
   private static final class ChunkGrid {
      final BlockState[] states;
      final int height;
      final int bottomSection;
      final int startX;
      final int startZ;

      ChunkGrid(BlockState[] states, int height, int bottomSection, int startX, int startZ) {
         this.states = states;
         this.height = height;
         this.bottomSection = bottomSection;
         this.startX = startX;
         this.startZ = startZ;
      }

      static ChunkGrid fromSections(ChunkSection[] sections, int bottomSection,
                                    int startX, int startZ) {
         int height = sections.length * 16;
         BlockState[] states = new BlockState[256 * height];
         for (int sectionIndex = 0; sectionIndex < sections.length; sectionIndex++) {
            ChunkSection section = sections[sectionIndex];
            if (section == null) continue;
            int baseY = sectionIndex << 4;
            for (int y = 0; y < 16; y++) {
               for (int z = 0; z < 16; z++) {
                  for (int x = 0; x < 16; x++) {
                     states[x + (z << 4) + ((baseY + y) << 8)] =
                        section.getBlockState(x, y, z);
                  }
               }
            }
         }
         return new ChunkGrid(states, height, bottomSection, startX, startZ);
      }

      int index(int x, int y, int z) {
         return x + (z << 4) + (y << 8);
      }

      BlockState get(int x, int y, int z) {
         if (x < 0 || x > 15 || z < 0 || z > 15 || y < 0 || y >= this.height) return null;
         return this.states[x + (z << 4) + (y << 8)];
      }

      boolean isAir(int x, int y, int z) {
         BlockState state = this.get(x, y, z);
         return state != null && state.isAir();
      }

      int worldY(int localY) {
         return (this.bottomSection << 4) + localY;
      }
   }
}
