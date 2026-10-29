package dev.clutch.module.impl.donut;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.ChunkDataS2CPacket;
import net.minecraft.network.packet.s2c.play.GameJoinS2CPacket;
import net.minecraft.network.packet.s2c.play.LightUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerRespawnS2CPacket;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.LightType;
import net.minecraft.world.chunk.ChunkNibbleArray;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.ChunkToNibbleArrayMap;
import net.minecraft.world.chunk.WorldChunk;
import net.minecraft.world.chunk.light.LightStorage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventBlockUpdate;
import dev.clutch.event.impl.EventChunkData;
import dev.clutch.event.impl.EventStep;
import dev.clutch.event.impl.EventSync;
import dev.clutch.Client;
import dev.clutch.mixin.ChunkLightProviderAccessor;
import dev.clutch.mixin.ChunkToNibbleArrayMapAccessor;
import dev.clutch.mixin.LightStorageAccessor;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.utils.render.mesh.CachedQuadMesh;

/**
 * Renders below-Y0 block light sourced from the server's own light packets.
 *
 * <p>{@link PacketLightStore} captures every {@code LightUpdateS2CPacket} and
 * {@code ChunkDataS2CPacket} light payload and merges it per nibble with {@code max}. That makes
 * the result independent of the client light engine: a later zeroed or darkened section cannot
 * remove a leak that was already sent, which is the part anti-xray layers rely on. The engine is
 * only used once to seed sections that loaded before the module was enabled.</p>
 *
 * <p>Geometry is rebuilt only when the packet store version changes or every 1.5 s, then baked
 * into one persistent GPU mesh, so the per-frame cost is a single draw call.</p>
 */
@ModuleAnnotation(name = "Light Finder", category = Category.PLAYER, desc = "Packet-based light leak finder for base finding")
@Environment(EnvType.CLIENT)
public class LightFinder extends Module {
   private static final Logger LOGGER = LoggerFactory.getLogger("client/LightFinder");
   private static final float ALPHA = 0.3F;
   private static final float BLUE = 0.2F;
   private static final long REFRESH_MS = 1500L;
   private static final long MIN_INTERVAL_MS = 250L;
   private static final long SEED_RETRY_MS = 1000L;
   private static final long PRUNE_EVERY_MS = 10000L;
   private static final long LOG_EVERY_MS = 5000L;
   private static final long SOURCE_REFRESH_MS = 5000L;

   public static LightFinder INSTANCE;

   public final BooleanSetting deepSources = new BooleanSetting(this, "Deep Light Sources", true);
   public final BooleanSetting debugLogs = new BooleanSetting(this, "Debug Logs", true);
   public final BooleanSetting showAbove = new BooleanSetting(this, "Show Above Y0", false);
   public final BooleanSetting keepUnloaded = new BooleanSetting(this, "Keep Unloaded", true);
   public final SliderSetting sourceRadius = new SliderSetting(this, "Source Radius", 8.0F, 2.0F, 24.0F, 1.0F);
   public final SliderSetting retention = new SliderSetting(this, "Retention", 32.0F, 8.0F, 128.0F, 8.0F)
      .setVisible(() -> !this.keepUnloaded.getValue());
   public final dev.clutch.utils.misc.Sf clearCache = new dev.clutch.utils.misc.Sf(this, "Clear Light Cache", () -> {
      Path file = this.cacheFile(this.cacheKey);
      if (file != null) {
         try {
            Files.deleteIfExists(file);
         } catch (Throwable ignored) {
         }
      }
      this.store.clear();
      this.sources.clear();
      this.sourceCount = 0;
      this.boxCount = 0;
      this.built = false;
      this.lastVersion = -1L;
   });

   private static final int CACHE_MAGIC = 0x4C46494E;
   private static final int CACHE_VERSION = 1;
   private static final long SAVE_EVERY_MS = 30000L;
   private static final long CACHE_CHECK_MS = 500L;

   private final CachedQuadMesh mesh = new CachedQuadMesh("clutch_light_finder");
   private final PacketLightStore store = new PacketLightStore();
   private final ConcurrentHashMap<Long, Integer> sources = new ConcurrentHashMap<>();
   private final Set<Long> sourceQueued = ConcurrentHashMap.newKeySet();
   private final Set<Long> meteredChunks = ConcurrentHashMap.newKeySet();
   private final AtomicInteger deepBlockSections = new AtomicInteger();
   private final AtomicInteger litSectionsAnyY = new AtomicInteger();
   private final ExecutorService storage = Executors.newSingleThreadExecutor(task -> {
      Thread thread = new Thread(task, "lightfinder-store");
      thread.setDaemon(true);
      thread.setPriority(Thread.MIN_PRIORITY);
      return thread;
   });
   private final ExecutorService sourceScanner = Executors.newSingleThreadExecutor(task -> {
      Thread thread = new Thread(task, "lightfinder-sources");
      thread.setDaemon(true);
      thread.setPriority(Thread.MIN_PRIORITY);
      return thread;
   });
   private volatile String cacheKey;
   private volatile int cacheGeneration;
   private volatile long serverSeed;
   private volatile boolean hasServerSeed;
   private long lastSave;
   private long lastCacheCheck;
   private long lastLog;
   private long lastSourceScan;
   private int packetCount;
   private int lightPacketCount;
   private int chunkPacketCount;
   private int engineSectionCount;
   private int sourceCount;
   private int lastMinBoxY = Integer.MAX_VALUE;
   private int lastMaxBoxY = Integer.MIN_VALUE;

   /** Packed boxes: x, y, z, argb per entry. */
   private int[] boxes = new int[0];
   private int boxCount;
   private double originX;
   private double originY;
   private double originZ;
   private boolean built;
   private long lastVersion = -1L;
   private long lastBuild;
   private long lastSeed;
   private long lastPrune;

   public LightFinder() {
      super();
      INSTANCE = this;
   }

   @Override
   protected void onEnable() {
      super.onEnable();
      this.store.clear();
      this.sources.clear();
      this.cacheKey = null;
      this.cacheGeneration++;
      this.built = false;
      this.lastVersion = -1L;
      this.lastSeed = System.currentTimeMillis();
      this.lastPrune = 0L;
      this.lastSourceScan = 0L;
      this.lastCacheCheck = 0L;
      this.packetCount = 0;
      this.lightPacketCount = 0;
      this.chunkPacketCount = 0;
      this.engineSectionCount = 0;
      this.sourceCount = 0;
      this.meteredChunks.clear();
      this.deepBlockSections.set(0);
      this.litSectionsAnyY.set(0);
      this.scanNearbySources();
      this.seedFromEngine();
      this.logState("enabled");
   }

   @Override
   protected void onDisable() {
      super.onDisable();
      this.saveAsync(this.cacheKey);
      this.cacheKey = null;
      this.cacheGeneration++;
      this.store.clear();
      this.sources.clear();
      this.mesh.close();
      this.built = false;
      this.lastVersion = -1L;
      this.boxCount = 0;
      this.logState("disabled");
   }

   /** World change: the previous dimension's packet light is meaningless. */
   @EventTarget
   public void onWorldLoad(EventSync event) {
      this.saveAsync(this.cacheKey);
      this.cacheKey = null;
      this.cacheGeneration++;
      this.store.clear();
      this.sources.clear();
      this.built = false;
      this.lastVersion = -1L;
      this.boxCount = 0;
      this.lastSourceScan = 0L;
      this.meteredChunks.clear();
      this.deepBlockSections.set(0);
      this.litSectionsAnyY.set(0);
      this.scanNearbySources();
      this.logState("world change");
   }

   /** Server light payloads: this is the data anti-xray cannot retract once sent. */
   @EventTarget
   public void onPacket(EventStep event) {
      Packet<?> packet = event.getPacket();
      if (!event.isSend()) {
         if (packet instanceof GameJoinS2CPacket join) {
            this.updateServerSeed(join.commonPlayerSpawnInfo() == null ? 0L : join.commonPlayerSpawnInfo().seed());
            return;
         }
         if (packet instanceof PlayerRespawnS2CPacket respawn) {
            this.updateServerSeed(respawn.commonPlayerSpawnInfo() == null ? 0L : respawn.commonPlayerSpawnInfo().seed());
            return;
         }
      }
      if (event.isSend() || EventItemUse.world == null) return;
      if (!this.isEnabled()) return;
      int bottomSectionY = EventItemUse.world.getBottomY() >> 4;

      if (packet instanceof LightUpdateS2CPacket light) {
         this.packetCount++;
         this.lightPacketCount++;
         this.store.ingest(light.getChunkX(), light.getChunkZ(), bottomSectionY, light.getData());
      } else if (packet instanceof ChunkDataS2CPacket chunk) {
         this.packetCount++;
         this.chunkPacketCount++;
         this.store.ingest(chunk.getChunkX(), chunk.getChunkZ(), bottomSectionY, chunk.getLightData());
         this.scanSourcesAsync(chunk.getChunkX(), chunk.getChunkZ());
      }
   }

   /** The join/respawn packet carries the server's stable hashed world seed. */
   private void updateServerSeed(long seed) {
      if (this.hasServerSeed && this.serverSeed != seed) {
         this.cacheKey = null;
      }
      this.serverSeed = seed;
      this.hasServerSeed = true;
      if (this.debugLogs.getValue()) {
         LOGGER.info("[LightFinder] server seed fingerprint {}", seed);
      }
   }

   @EventTarget
   public void onChunkData(EventChunkData event) {
      if (event.getChunk() == null) return;
      this.scanSourcesAsync(event.getChunk());
   }

   @EventTarget
   public void onBlockUpdate(EventBlockUpdate event) {
      if (event.getPos() == null) return;
      BlockPos pos = event.getPos();
      BlockState state = event.getNewState();
      if (state == null || state.isAir()) {
         this.sources.remove(pos.asLong());
         return;
      }
      int light = this.sourceLight(state);
      if (light > 0) {
         this.sources.put(pos.toImmutable().asLong(), light);
         this.sourceCount = this.sources.size();
      } else {
         this.sources.remove(pos.asLong());
      }
   }

   public void render(MatrixStack matrices, Vec3d camera) {
      if (EventItemUse.world == null || EventItemUse.player == null) return;

      try {
         long now = System.currentTimeMillis();
         this.ensureCache(now);
         // Keep merging the client light engine as deeper sections become initialised. The packet
         // store can be non-empty from the surface while the -50 sections are still empty, so the
         // old "only seed when the store is empty" path never picked the deeper sections up.
         if (now - this.lastSeed >= SEED_RETRY_MS) {
            this.lastSeed = now;
            this.seedFromEngine();
         }

         long version = this.store.version();
         boolean stale = !this.built || version != this.lastVersion || now - this.lastBuild >= REFRESH_MS;
         if (stale && now - this.lastBuild >= MIN_INTERVAL_MS) {
            this.lastBuild = now;
            this.rebuild(this.store.snapshot(), camera);
            this.built = true;
            this.lastVersion = version;
         }

         if (now - this.lastSourceScan >= SOURCE_REFRESH_MS) {
            this.lastSourceScan = now;
            this.scanNearbySources();
         }

         if (now - this.lastPrune >= PRUNE_EVERY_MS && !this.keepUnloaded.getValue()) {
            this.lastPrune = now;
            int pcx = EventItemUse.player.getChunkPos().x;
            int pcz = EventItemUse.player.getChunkPos().z;
            int retentionRadius = Math.max(8, Math.round(this.retention.getValue()));
            this.store.prune(pcx, pcz, retentionRadius);
            this.sources.keySet().removeIf(key -> {
               int x = BlockPos.unpackLongX(key);
               int z = BlockPos.unpackLongZ(key);
               return Math.abs((x >> 4) - pcx) > retentionRadius || Math.abs((z >> 4) - pcz) > retentionRadius;
            });
            this.meteredChunks.removeIf(key -> {
               int x = ChunkPos.getPackedX(key);
               int z = ChunkPos.getPackedZ(key);
               return Math.abs(x - pcx) > retentionRadius || Math.abs(z - pcz) > retentionRadius;
            });
         }

         if (this.cacheKey != null && now - this.lastSave >= SAVE_EVERY_MS) {
            this.lastSave = now;
            this.saveAsync(this.cacheKey);
         }

         if (now - this.lastLog >= LOG_EVERY_MS) {
            this.lastLog = now;
            this.logState("periodic");
         }

         if (this.boxCount > 0) {
            this.drawMesh(matrices, camera);
         }
      } catch (Exception e) {
         e.printStackTrace();
      }
   }

   private void ensureCache(long now) {
      if (now - this.lastCacheCheck < CACHE_CHECK_MS) {
         return;
      }
      this.lastCacheCheck = now;
      String key = this.currentCacheKey();
      if (Objects.equals(key, this.cacheKey)) {
         return;
      }

      this.saveAsync(this.cacheKey);
      this.cacheKey = key;
      int generation = ++this.cacheGeneration;
      this.store.clear();
      this.sources.clear();
      this.meteredChunks.clear();
      this.deepBlockSections.set(0);
      this.litSectionsAnyY.set(0);
      this.sourceCount = 0;
      this.boxCount = 0;
      this.built = false;
      this.lastVersion = -1L;
      this.lastMinBoxY = Integer.MAX_VALUE;
      this.lastMaxBoxY = Integer.MIN_VALUE;
      this.lastSeed = 0L;
      this.mesh.close();

      if (key != null) {
         this.loadAsync(key, generation);
         if (this.debugLogs.getValue()) {
            LOGGER.info("[LightFinder] cache key {}", key);
         }
      }
   }

   /** Singleplayer is keyed by the actual world seed; multiplayer by server address. */
   private String currentCacheKey() {
      if (EventItemUse.world == null) {
         return null;
      }
      String dimension = EventItemUse.world.getRegistryKey().getValue().toString();
      try {
         if (EventItemUse.isInSingleplayer() && EventItemUse.getServer() != null) {
            long seed = EventItemUse.getServer().getOverworld().getSeed();
            return "singleplayer-" + seed + "-" + dimension;
         }
      } catch (Throwable ignored) {
         // The integrated server can still be starting; fall through to the server key.
      }
      if (!this.hasServerSeed) {
         String address = EventItemUse.getCurrentServerEntry() == null
            ? "unknown" : EventItemUse.getCurrentServerEntry().address;
         return "server-" + address + "-" + dimension;
      }
      return "seed-" + this.serverSeed + "-" + dimension;
   }

   private Path cacheFile(String key) {
      try {
         Path directory = Client.get().configManager().getConfigDir().resolve("lightfinder");
         Files.createDirectories(directory);
         String safe = key.replaceAll("[^A-Za-z0-9._-]", "_");
         return directory.resolve(safe + ".lft.gz");
      } catch (Throwable ignored) {
         return null;
      }
   }

   private void saveAsync(String key) {
      if (key == null) {
         return;
      }
      List<Entry<Long, byte[]>> sections = this.store.snapshot();
      HashMap<Long, Integer> sourceCopy = new HashMap<>(this.sources);
      if (sections.isEmpty() && sourceCopy.isEmpty()) {
         return;
      }

      this.storage.submit(() -> {
         Path file = this.cacheFile(key);
         if (file == null) {
            return;
         }
         Path temporary = file.resolveSibling(file.getFileName() + ".tmp");
         try (DataOutputStream out = new DataOutputStream(new GZIPOutputStream(
            new BufferedOutputStream(Files.newOutputStream(temporary))))) {
            out.writeInt(CACHE_MAGIC);
            out.writeInt(CACHE_VERSION);
            out.writeInt(sections.size());
            for (Entry<Long, byte[]> entry : sections) {
               byte[] bytes = entry.getValue();
               if (bytes == null || bytes.length == 0) {
                  out.writeLong(entry.getKey());
                  out.writeInt(0);
                  continue;
               }
               out.writeLong(entry.getKey());
               out.writeInt(bytes.length);
               out.write(bytes);
            }
            out.writeInt(sourceCopy.size());
            for (Entry<Long, Integer> entry : sourceCopy.entrySet()) {
               out.writeLong(entry.getKey());
               out.writeInt(entry.getValue());
            }
         } catch (Throwable ignored) {
            return;
         }

         try {
            Files.move(temporary, file, StandardCopyOption.REPLACE_EXISTING,
               StandardCopyOption.ATOMIC_MOVE);
         } catch (Throwable ignored) {
            try {
               Files.move(temporary, file, StandardCopyOption.REPLACE_EXISTING);
            } catch (Throwable ignoredAgain) {
               // A failed save must never affect rendering.
            }
         }
      });
   }

   private void loadAsync(String key, int generation) {
      this.storage.submit(() -> {
         Path file = this.cacheFile(key);
         if (file == null || !Files.isRegularFile(file)) {
            return;
         }
         try (DataInputStream in = new DataInputStream(new GZIPInputStream(
            new BufferedInputStream(Files.newInputStream(file))))) {
            if (in.readInt() != CACHE_MAGIC || in.readInt() != CACHE_VERSION) {
               return;
            }
            int sectionCount = in.readInt();
            if (sectionCount < 0 || sectionCount > 1_000_000) {
               return;
            }
            for (int i = 0; i < sectionCount; i++) {
               if (this.cacheGeneration != generation) {
                  return;
               }
               long section = in.readLong();
               int length = in.readInt();
               if (length < 0 || length > 4096) {
                  return;
               }
               byte[] bytes = new byte[length];
               in.readFully(bytes);
               if (length > 0) {
                  this.store.seed(section, bytes);
               }
            }
            int sourceCount = in.readInt();
            if (sourceCount < 0 || sourceCount > 10_000_000) {
               return;
            }
            for (int i = 0; i < sourceCount; i++) {
               if (this.cacheGeneration != generation) {
                  return;
               }
               this.sources.put(in.readLong(), in.readInt());
            }
            this.sourceCount = this.sources.size();
            this.built = false;
            this.lastVersion = -1L;
            if (this.debugLogs.getValue()) {
               LOGGER.info("[LightFinder] cache restored {} sections, {} sources",
                  this.store.size(), this.sources.size());
            }
         } catch (IOException ignored) {
            // Corrupt or partial caches are simply ignored.
         } catch (Throwable ignored) {
            // Never let cache IO affect the client.
         }
      });
   }

   private void logState(String phase) {
      if (!this.debugLogs.getValue()) return;
      LOGGER.info("[LightFinder] {} packets={} lightPkts={} chunkPkts={} sections={} sources={} boxes={} boxY=[{},{}] playerY={} deepInited={} deepZero={} deepUninit={} deepBlocks={} litAnyY={}",
         phase, this.packetCount, this.lightPacketCount, this.chunkPacketCount, this.store.size(),
         this.sourceCount, this.boxCount, this.lastMinBoxY, this.lastMaxBoxY,
         EventItemUse.player == null ? "?" : String.format("%.1f", EventItemUse.player.getY()),
         this.store.deepInited(), this.store.deepZero(), this.store.deepUninited(),
         this.deepBlockSections.get(), this.litSectionsAnyY.get());
   }

   private void scanNearbySources() {
      if (!this.deepSources.getValue() || EventItemUse.world == null || EventItemUse.player == null) return;
      int radius = Math.max(12, Math.round(this.sourceRadius.getValue()));
      ChunkPos center = EventItemUse.player.getChunkPos();
      for (int dx = -radius; dx <= radius; dx++) {
         for (int dz = -radius; dz <= radius; dz++) {
            int cx = center.x + dx;
            int cz = center.z + dz;
            WorldChunk chunk = EventItemUse.world.getChunkManager().getWorldChunk(cx, cz, false);
            if (chunk != null) this.scanSourcesAsync(chunk);
         }
      }
   }

   private void scanSourcesAsync(int chunkX, int chunkZ) {
      if (EventItemUse.world == null) return;
      WorldChunk chunk = EventItemUse.world.getChunkManager().getWorldChunk(chunkX, chunkZ, false);
      if (chunk != null) this.scanSourcesAsync(chunk);
   }

   private void scanSourcesAsync(WorldChunk chunk) {
      if (!this.deepSources.getValue() || !this.isEnabled()) return;
      long key = chunk.getPos().toLong();
      if (!this.sourceQueued.add(key)) return;
      try {
         this.sourceScanner.execute(() -> {
            try {
               this.scanChunkSources(chunk);
            } catch (Throwable ignored) {
            } finally {
               this.sourceQueued.remove(key);
            }
         });
      } catch (RuntimeException exception) {
         this.sourceQueued.remove(key);
      }
   }

   private void scanChunkSources(WorldChunk chunk) {
      if (!this.deepSources.getValue() || !this.isEnabled()) return;
      ChunkSection[] sections = chunk.getSectionArray();
      int bottom = chunk.getBottomSectionCoord();
      int startX = chunk.getPos().getStartX();
      int startZ = chunk.getPos().getStartZ();
      // Block content of a loaded chunk is static; block changes arrive via EventBlockUpdate. So a
      // chunk only needs one palette pass per session, which lets us cover the full view distance.
      if (!this.meteredChunks.add(chunk.getPos().toLong())) return;
      for (int index = 0; index < sections.length; index++) {
         ChunkSection section = sections[index];
         if (section == null || section.isEmpty()) continue;
         int baseY = (bottom + index) << 4;
         boolean lit = section.hasAny(state -> !state.isAir() && this.sourceLight(state) > 0);
         if (lit) this.litSectionsAnyY.incrementAndGet();
         if (baseY < 0) this.deepBlockSections.incrementAndGet();
         if (!lit) continue;
         for (int x = 0; x < 16; x++) {
            for (int y = 0; y < 16; y++) {
               int worldY = baseY + y;
               for (int z = 0; z < 16; z++) {
                  BlockState state = section.getBlockState(x, y, z);
                  if (state.isAir()) continue;
                  int light = this.sourceLight(state);
                  if (light <= 0) continue;
                  this.sources.put(BlockPos.asLong(startX + x, worldY, startZ + z), light);
               }
            }
         }
      }
      this.sourceCount = this.sources.size();
   }

   private int sourceLight(BlockState state) {
      return state.getLuminance();
   }

   /** One-time fallback for chunks that were already loaded before the module was enabled. */
   private void seedFromEngine() {
      try {
         Long2ObjectOpenHashMap<ChunkNibbleArray> arrays = this.blockLightArrays();
         if (arrays == null) return;

         int seeded = 0;
         ObjectIterator<it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry<ChunkNibbleArray>> iterator = arrays.long2ObjectEntrySet().iterator();
         while (iterator.hasNext()) {
            it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry<ChunkNibbleArray> entry = iterator.next();
            ChunkNibbleArray array = entry.getValue();
            if (array == null || array.isArrayUninitialized()) continue;
            if (ChunkSectionPos.unpackY(entry.getLongKey()) >= 0) continue;
            this.store.seed(entry.getLongKey(), array.copy().asByteArray());
            seeded++;
         }
         this.engineSectionCount = seeded;
      } catch (Throwable exception) {
         if (this.debugLogs.getValue()) LOGGER.warn("[LightFinder] engine seed failed: {}", exception.toString());
      }
   }

   private Long2ObjectOpenHashMap<ChunkNibbleArray> blockLightArrays() {
      LightStorage<?> storage = ((ChunkLightProviderAccessor)
         EventItemUse.world.getLightingProvider().get(LightType.BLOCK)).clutch$lightStorage();
      ChunkToNibbleArrayMap<?> sectionMap = ((LightStorageAccessor) storage).clutch$storage();
      return ((ChunkToNibbleArrayMapAccessor) sectionMap).clutch$arrays();
   }

   /** Rescans the packet store and bakes the box geometry into the GPU buffer. */
   private void rebuild(List<Entry<Long, byte[]>> snapshot, Vec3d camera) {
      int[] out = this.boxes;
      int n = 0;

      for (Entry<Long, byte[]> entry : snapshot) {
         byte[] bytes = entry.getValue();
         if (bytes == null || bytes.length < ChunkNibbleArray.BYTES_LENGTH) continue;

         ChunkSectionPos sectionPos = ChunkSectionPos.from(entry.getKey());
         int minY = sectionPos.getMinY();
         if (minY >= 0) continue;
         int minX = sectionPos.getMinX();
         int minZ = sectionPos.getMinZ();
         int yMax = Math.min(16, -minY);
         ChunkNibbleArray array = new ChunkNibbleArray(bytes);
         if (array.isArrayUninitialized()) continue;

         for (int x = 0; x < 16; x++) {
            for (int y = 0; y < yMax; y++) {
               int worldY = minY + y;
               for (int z = 0; z < 16; z++) {
                  int lightLevel = array.get(x, y, z);
                  if (lightLevel == 0) continue;
                  if ((n + 1) * 4 > out.length) {
                     out = Arrays.copyOf(out, Math.max(64, out.length * 2));
                  }
                  int at = n * 4;
                  out[at] = minX + x;
                  out[at + 1] = worldY;
                  out[at + 2] = minZ + z;
                  out[at + 3] = argb(lightLevel / 15.0F);
                  n++;
               }
            }
         }
      }

      if (this.deepSources.getValue()) {
         boolean above = this.showAbove.getValue();
         for (Entry<Long, Integer> entry : this.sources.entrySet()) {
            long packed = entry.getKey();
            int y = BlockPos.unpackLongY(packed);
            if (y >= 0 && !above) continue;
            if ((n + 1) * 4 > out.length) {
               out = Arrays.copyOf(out, Math.max(64, out.length * 2));
            }
            int at = n * 4;
            out[at] = BlockPos.unpackLongX(packed);
            out[at + 1] = y;
            out[at + 2] = BlockPos.unpackLongZ(packed);
            out[at + 3] = argb(Math.max(1, entry.getValue()) / 15.0F);
            n++;
         }
      }

      this.boxes = out;
      this.boxCount = n;
      this.originX = camera.x;
      this.originY = camera.y;
      this.originZ = camera.z;
      this.lastMinBoxY = Integer.MAX_VALUE;
      this.lastMaxBoxY = Integer.MIN_VALUE;
      for (int i = 0; i < n; i++) {
         int y = out[i * 4 + 1];
         this.lastMinBoxY = Math.min(this.lastMinBoxY, y);
         this.lastMaxBoxY = Math.max(this.lastMaxBoxY, y);
      }
      if (this.debugLogs.getValue()) {
         LOGGER.info("[LightFinder] rebuild boxes={} sources={} sections={} engineSections={} y=[{},{}] deepInited={} deepZero={} deepUninit={} deepBlocks={} litAnyY={}",
            n, this.sourceCount, this.store.size(), this.engineSectionCount,
            this.lastMinBoxY, this.lastMaxBoxY, this.store.deepInited(), this.store.deepZero(),
            this.store.deepUninited(), this.deepBlockSections.get(), this.litSectionsAnyY.get());
      }
      if (n == 0) return;

      BufferBuilder builder = this.mesh.begin(n * 6);
      float ox = (float) this.originX;
      float oy = (float) this.originY;
      float oz = (float) this.originZ;
      for (int i = 0; i < n; i++) {
         int at = i * 4;
         float x1 = out[at] - ox;
         float y1 = out[at + 1] - oy;
         float z1 = out[at + 2] - oz;
         emitBox(builder, x1, y1, z1, x1 + 1.0F, y1 + 1.0F, z1 + 1.0F, out[at + 3]);
      }
      this.mesh.upload(builder);
   }

   private void drawMesh(MatrixStack matrices, Vec3d camera) {
      matrices.push();
      matrices.translate(this.originX - camera.x, this.originY - camera.y, this.originZ - camera.z);
      try {
         this.mesh.draw(matrices, 1.0F);
      } finally {
         matrices.pop();
      }
   }

   private static void emitBox(BufferBuilder b, float x1, float y1, float z1,
                               float x2, float y2, float z2, int argb) {
      b.vertex(x1, y1, z1).color(argb);
      b.vertex(x2, y1, z1).color(argb);
      b.vertex(x2, y1, z2).color(argb);
      b.vertex(x1, y1, z2).color(argb);
      b.vertex(x1, y2, z1).color(argb);
      b.vertex(x1, y2, z2).color(argb);
      b.vertex(x2, y2, z2).color(argb);
      b.vertex(x2, y2, z1).color(argb);
      b.vertex(x1, y1, z1).color(argb);
      b.vertex(x1, y2, z1).color(argb);
      b.vertex(x2, y2, z1).color(argb);
      b.vertex(x2, y1, z1).color(argb);
      b.vertex(x2, y1, z2).color(argb);
      b.vertex(x2, y2, z2).color(argb);
      b.vertex(x1, y2, z2).color(argb);
      b.vertex(x1, y1, z2).color(argb);
      b.vertex(x1, y1, z2).color(argb);
      b.vertex(x1, y2, z2).color(argb);
      b.vertex(x1, y2, z1).color(argb);
      b.vertex(x1, y1, z1).color(argb);
      b.vertex(x2, y1, z1).color(argb);
      b.vertex(x2, y2, z1).color(argb);
      b.vertex(x2, y2, z2).color(argb);
      b.vertex(x2, y1, z2).color(argb);
   }

   private static int argb(float brightness) {
      int r = (int) (brightness * 255.0F) & 0xFF;
      int b = (int) (BLUE * 255.0F) & 0xFF;
      int a = (int) (ALPHA * 255.0F) & 0xFF;
      return (a << 24) | (r << 16) | (r << 8) | b;
   }
}
