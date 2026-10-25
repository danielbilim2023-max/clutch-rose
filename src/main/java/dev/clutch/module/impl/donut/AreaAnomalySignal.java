package dev.clutch.module.impl.donut;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.AbstractMap.SimpleEntry;
import java.util.Map.Entry;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.PlaySoundFromEntityS2CPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Heightmap;
import net.minecraft.world.LightType;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.ChunkStatus;
import net.minecraft.world.chunk.WorldChunk;

import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventBlockUpdate;
import dev.clutch.event.impl.EventChunkData;
import dev.clutch.event.impl.EventStep;
import dev.clutch.event.impl.EventTick;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.utils.misc.StickyChunkSelector;
import dev.clutch.utils.misc.Tf;
import dev.clutch.utils.render.Render3DUtils;

/**
 * Unified DonutSMP base finder (hybrid).
 *
 * <p>Stage 1 fuses AC-immune heat channels into a per-chunk board: RedstoneCore automation above
 * the fake border, rim-shaft evidence, block-light watermark/drop/glow, presence sounds/edits,
 * running-farm toggles and re-send churn. Stage 2 triangulates the player-origin region by
 * intersecting simulation-distance discs of all witnesses (clique intersection).</p>
 *
 * <p>Zero packets, zero look changes, zero interactions. Mineshafts and spawn honeypots are
 * suppressed.</p>
 */
@ModuleAnnotation(
   name = "Area Anomaly Signal",
   category = Category.PLAYER,
   desc = "Fused heat-map base finder with suspect-origin triangulation"
)
@Environment(EnvType.CLIENT)
public class AreaAnomalySignal extends Module {
   public static AreaAnomalySignal INSTANCE;

   // --- board ---------------------------------------------------------------
   public final SliderSetting yThreshold = new SliderSetting(this, "y-threshold", 16.0F, -64.0F, 64.0F, 1.0F);
   public final SliderSetting scanRadius = new SliderSetting(this, "scan-radius", 10.0F, 2.0F, 32.0F, 1.0F);
   public final SliderSetting chunksPerBurst = new SliderSetting(this, "chunks-per-burst", 32.0F, 1.0F, 256.0F, 1.0F);
   public final SliderSetting scanInterval = new SliderSetting(this, "scan-interval", 4.0F, 1.0F, 60.0F, 1.0F);
   public final SliderSetting burstDurationMs = new SliderSetting(this, "burst-duration-ms", 1000.0F, 100.0F, 4000.0F, 1.0F);
   public final SliderSetting burstGapMs = new SliderSetting(this, "burst-gap-ms", 200.0F, 0.0F, 5000.0F, 1.0F);
   public final SliderSetting initialSweepMs = new SliderSetting(this, "initial-sweep-ms", 5000.0F, 0.0F, 30000.0F, 1.0F);
   public final SliderSetting rescanCooldown = new SliderSetting(this, "rescan-cooldown", 100.0F, 20.0F, 2400.0F, 1.0F);
   public final SliderSetting heatHalfLifeMs = new SliderSetting(this, "heat-half-life-ms", 120000.0F, 10000.0F, 900000.0F, 1.0F);
   public final SliderSetting heatHull = new SliderSetting(this, "heat-hull", 12.0F, 0.1F, 50.0F, 0.05F);
   public final SliderSetting hitThreshold = new SliderSetting(this, "hit-threshold", 30.0F, 1.0F, 200.0F, 1.0F);

   // --- channels ------------------------------------------------------------
   public final BooleanSetting detectAutomation = new BooleanSetting(this, "detect-automation", true);
   public final SliderSetting automationWeight = new SliderSetting(this, "automation-weight", 0.25F, 0.05F, 2.0F, 0.05F)
      .setVisible(() -> this.detectAutomation.getValue());
   public final SliderSetting automationCap = new SliderSetting(this, "automation-cap", 80.0F, 10.0F, 400.0F, 1.0F)
      .setVisible(() -> this.detectAutomation.getValue());
   public final SliderSetting editedWeight = new SliderSetting(this, "edited-weight", 0.08F, 0.01F, 1.0F, 0.01F)
      .setVisible(() -> this.detectAutomation.getValue());
   public final BooleanSetting detectRimShaft = new BooleanSetting(this, "detect-rim-shaft", true);
   public final BooleanSetting requireHumanShaft = new BooleanSetting(this, "require-human-shaft", false);
   public final BooleanSetting detectLight = new BooleanSetting(this, "detect-light", true);
   public final BooleanSetting detectPresence = new BooleanSetting(this, "detect-presence", true);
   public final SliderSetting presenceSoundDist = new SliderSetting(this, "presence-sound-dist", 4.0F, 0.0F, 16.0F, 0.5F)
      .setVisible(() -> this.detectPresence.getValue());
   public final BooleanSetting detectCyclicFarm = new BooleanSetting(this, "detect-cyclic-farm", true);
   public final SliderSetting cyclicToggles = new SliderSetting(this, "cyclic-toggles", 4.0F, 2.0F, 20.0F, 1.0F)
      .setVisible(() -> this.detectCyclicFarm.getValue());
   public final SliderSetting cyclicWindowMs = new SliderSetting(this, "cyclic-window-ms", 45000.0F, 5000.0F, 300000.0F, 1.0F)
      .setVisible(() -> this.detectCyclicFarm.getValue());
   public final SliderSetting cyclicHeat = new SliderSetting(this, "cyclic-heat", 45.0F, 5.0F, 150.0F, 1.0F)
      .setVisible(() -> this.detectCyclicFarm.getValue());
   public final SliderSetting selfFilterChunks = new SliderSetting(this, "self-filter-chunks", 1.0F, 0.0F, 8.0F, 1.0F);
   public final BooleanSetting detectReSends = new BooleanSetting(this, "detect-re-sends", true);

   // --- suppression ---------------------------------------------------------
   public final BooleanSetting suppressMineshafts = new BooleanSetting(this, "suppress-mineshafts", true);
   public final SliderSetting mineshaftPenalty = new SliderSetting(this, "mineshaft-penalty", 20.0F, 0.0F, 80.0F, 1.0F)
      .setVisible(() -> this.suppressMineshafts.getValue());
   public final BooleanSetting spawnProtection = new BooleanSetting(this, "spawn-protection", true);
   public final SliderSetting spawnRadius = new SliderSetting(this, "spawn-radius", 192.0F, 16.0F, 2048.0F, 1.0F)
      .setVisible(() -> this.spawnProtection.getValue());

   // --- suspect origin ------------------------------------------------------
   public final BooleanSetting susRegions = new BooleanSetting(this, "sus-regions", true);
   public final SliderSetting simulationDistance = new SliderSetting(this, "simulation-distance", 4.0F, 2.0F, 16.0F, 1.0F)
      .setVisible(() -> this.susRegions.getValue());
   public final SliderSetting susOpacity = new SliderSetting(this, "sus-opacity", 0.5F, 0.0F, 1.0F, 0.05F)
      .setVisible(() -> this.susRegions.getValue());
   public final SliderSetting susPlateY = new SliderSetting(this, "sus-plate-y", 63.0F, -64.0F, 320.0F, 1.0F)
      .setVisible(() -> this.susRegions.getValue());
   public final Tf susColor = new Tf(this, "sus-color", 0x96F01919)
      .setVisible(() -> this.susRegions.getValue());

   // --- render --------------------------------------------------------------
   public final ModeSetting renderMode = new ModeSetting(this, "render-mode", "Beam", "ChunkPlate", "Pillar");
   public final SliderSetting beamWidth = new SliderSetting(this, "beam-width", 4.0F, 1.0F, 16.0F, 1.0F);
   public final SliderSetting chunkPlateY = new SliderSetting(this, "chunk-plate-y", 0.0F, -64.0F, 320.0F, 1.0F);
   public final SliderSetting yMin = new SliderSetting(this, "y-min", -64.0F, -64.0F, 320.0F, 1.0F);
   public final SliderSetting yMax = new SliderSetting(this, "y-max", 320.0F, -64.0F, 320.0F, 1.0F);
   public final Tf coldColor = new Tf(this, "cold-color", 0x5A2878FF);
   public final Tf hotColor = new Tf(this, "hot-color", 0xC8FF2814);
   public final BooleanSetting highlightOnlyHottest = new BooleanSetting(this, "highlight-only-hottest", true);
   public final SliderSetting maxRenderChunks = new SliderSetting(this, "max-render-chunks", 1.0F, 0.0F, 25.0F, 1.0F);
   public final BooleanSetting coreLock = new BooleanSetting(this, "core-lock", true);
   public final SliderSetting coreLockMargin = new SliderSetting(this, "core-lock-margin", 1.25F, 1.0F, 5.0F, 0.05F);
   public final SliderSetting stabilityMargin = new SliderSetting(this, "stability-margin", 1.15F, 1.1F, 3.0F, 0.05F);
   public final BooleanSetting chatAlerts = new BooleanSetting(this, "chat-alerts", true);
   public final SliderSetting markerCooldown = new SliderSetting(this, "marker-cooldown", 60000.0F, 1000.0F, 600000.0F, 1.0F);

   // --- animations ----------------------------------------------------------
   public final BooleanSetting animations = new BooleanSetting(this, "animations", true);
   public final SliderSetting animationSpeed = new SliderSetting(this, "animation-speed", 4.0F, 1.0F, 20.0F, 0.5F);

   // --- state ---------------------------------------------------------------
   private static final long REGION_REFRESH_MS = 2000L;
   private static final long WITNESS_TTL_MS = 300000L;
   private static final Map<Block, Integer> BLOCK_KIND = new ConcurrentHashMap<>();

   private final Map<Long, Double> heat = new ConcurrentHashMap<>();
   private final Map<Long, Double> baseHeat = new ConcurrentHashMap<>();
   private final Map<Long, Double> channelHeat = new ConcurrentHashMap<>();
   private final Map<Long, Long> scannedAt = new ConcurrentHashMap<>();
   private final Map<Long, Long> resendAt = new ConcurrentHashMap<>();
   private final Set<Long> seenChunks = ConcurrentHashMap.newKeySet();
   private final Set<Long> mineshaftChunks = ConcurrentHashMap.newKeySet();
   private final Set<Long> witnesses = ConcurrentHashMap.newKeySet();
   private final Map<Long, Long> witnessAt = new ConcurrentHashMap<>();
   private final Map<Long, LightState> lightStates = new ConcurrentHashMap<>();
   private final Map<Long, Map<Long, long[]>> toggles = new ConcurrentHashMap<>();
   private final AtomicBoolean scanning = new AtomicBoolean(false);

   private volatile List<Region> regions = Collections.emptyList();
   private volatile long regionsAt;
   private volatile Long coreChunk;
   private volatile double coreHeat;
   private volatile double coreMinX;
   private volatile double coreMinZ;
   private volatile double coreMaxX;
   private volatile double coreMaxZ;
   private volatile int readErrors;

   private final StickyChunkSelector corePicker = new StickyChunkSelector();
   private double lastPlayerX;
   private double lastPlayerZ;
   private int standingTicks;
   private AnimatedBox coreBox;
   private final List<AnimatedBox> regionBoxes = new ArrayList<>();
   private long lastFrameAt;
   private double camX;
   private double camY;
   private double camZ;
   private ExecutorService executor;
   private int tickCounter;
   private long lastBurstAt;
   private long enabledAt;
   private long lastAnnounceAt;

   public AreaAnomalySignal() {
      super();
      INSTANCE = this;
   }

   @Override
   protected void onEnable() {
      super.onEnable();
      this.resetState();
      this.ensureExecutor();
   }

   @Override
   protected void onDisable() {
      super.onDisable();
      if (this.executor != null) {
         this.executor.shutdownNow();
         this.executor = null;
      }
      this.resetState();
   }

   public int getReadErrors() {
      return this.readErrors;
   }

   // --- lifecycle -----------------------------------------------------------

   private void resetState() {
      this.heat.clear();
      this.baseHeat.clear();
      this.channelHeat.clear();
      this.scannedAt.clear();
      this.resendAt.clear();
      this.seenChunks.clear();
      this.mineshaftChunks.clear();
      this.witnesses.clear();
      this.witnessAt.clear();
      this.lightStates.clear();
      this.toggles.clear();
      this.readErrors = 0;
      this.tickCounter = 0;
      this.standingTicks = 0;
      this.lastBurstAt = 0L;
      this.lastAnnounceAt = 0L;
      this.enabledAt = System.currentTimeMillis();
      this.coreChunk = null;
      this.coreHeat = 0.0;
      this.coreMinX = 0.0;
      this.coreMinZ = 0.0;
      this.coreMaxX = 0.0;
      this.coreMaxZ = 0.0;
      this.corePicker.reset();
      this.lastPlayerX = 0.0;
      this.lastPlayerZ = 0.0;
      this.coreBox = null;
      this.regionBoxes.clear();
      this.lastFrameAt = 0L;
      this.regions = Collections.emptyList();
      this.regionsAt = 0L;
   }

   private void ensureExecutor() {
      if (this.executor == null || this.executor.isShutdown()) {
         this.executor = Executors.newSingleThreadExecutor(task -> {
            Thread thread = new Thread(task, "AreaAnomaly-Worker");
            thread.setDaemon(true);
            thread.setPriority(4);
            return thread;
         });
      }
   }

   // --- heat bookkeeping ----------------------------------------------------

   private static void decay(Map<Long, Double> map, double factor, Set<Long> touched) {
      for (Iterator<Entry<Long, Double>> it = map.entrySet().iterator(); it.hasNext(); ) {
         Entry<Long, Double> entry = it.next();
         touched.add(entry.getKey());
         double value = entry.getValue() * factor - 0.01;
         if (value <= 0.05) {
            it.remove();
         } else {
            entry.setValue(value);
         }
      }
   }

   private void addChannelHeat(long key, double amount) {
      this.channelHeat.merge(key, amount, (a, b) -> Math.max(0.0, a + b));
      this.recompute(key);
   }

   private void setBaseHeat(long key, double value) {
      if (value <= 0.05) {
         this.baseHeat.remove(key);
      } else {
         this.baseHeat.put(key, value);
      }
      this.recompute(key);
   }

   private void recompute(long key) {
      double total = this.baseHeat.getOrDefault(key, 0.0) + this.channelHeat.getOrDefault(key, 0.0);
      if (total <= 0.05) {
         this.heat.remove(key);
      } else {
         this.heat.put(key, total);
      }
   }

   private void markWitness(long key) {
      this.witnesses.add(key);
      this.witnessAt.put(key, System.currentTimeMillis());
   }

   private boolean selfFiltered(MinecraftClient mc, int chunkX, int chunkZ) {
      if (mc.player == null) return false;
      int radius = Math.max(0, this.i(this.selfFilterChunks));
      ChunkPos pos = mc.player.getChunkPos();
      if (Math.abs(chunkX - pos.x) <= radius && Math.abs(chunkZ - pos.z) <= radius) {
         return this.heat.getOrDefault(ChunkPos.toLong(chunkX, chunkZ), 0.0) < this.d(this.heatHull);
      }
      return false;
   }

   // --- events --------------------------------------------------------------

   @EventTarget
   public void onTick(EventTick event) {
      MinecraftClient mc = EventItemUse;
      if (mc.player == null || mc.world == null) return;
      this.ensureExecutor();
      if (this.enabledAt == 0L) {
         this.enabledAt = System.currentTimeMillis();
      }

      double dx = mc.player.getX() - this.lastPlayerX;
      double dz = mc.player.getZ() - this.lastPlayerZ;
      if (dx * dx + dz * dz < 0.0025) {
         if (this.standingTicks < Integer.MAX_VALUE) this.standingTicks++;
      } else {
         this.standingTicks = 0;
      }
      this.lastPlayerX = mc.player.getX();
      this.lastPlayerZ = mc.player.getZ();

      double factor = Math.pow(0.5, 1.0 / Math.max(1.0, (double) this.i(this.heatHalfLifeMs) / 50.0));
      HashSet<Long> touched = new HashSet<>();
      decay(this.channelHeat, factor, touched);
      decay(this.baseHeat, factor, touched);
      for (long key : touched) {
         this.recompute(key);
      }

      long nowMs = System.currentTimeMillis();
      this.resendAt.entrySet().removeIf(entry -> nowMs - entry.getValue() > 5000L);

      for (Iterator<Entry<Long, Map<Long, long[]>>> it = this.toggles.entrySet().iterator(); it.hasNext(); ) {
         Map<Long, long[]> positions = it.next().getValue();
         positions.entrySet().removeIf(entry -> nowMs - entry.getValue()[1] > (long) this.i(this.cyclicWindowMs) * 2L);
         if (positions.isEmpty()) it.remove();
      }

      for (Iterator<Entry<Long, Long>> it = this.witnessAt.entrySet().iterator(); it.hasNext(); ) {
         Entry<Long, Long> entry = it.next();
         long key = entry.getKey();
         boolean fresh = nowMs - entry.getValue() <= WITNESS_TTL_MS;
         boolean warm = this.heat.getOrDefault(key, 0.0) >= this.d(this.heatHull) * 0.5;
         if (fresh && warm) continue;
         it.remove();
         this.witnesses.remove(key);
      }

      if (++this.tickCounter < this.i(this.scanInterval)) return;
      this.tickCounter = 0;

      long now = System.currentTimeMillis();
      boolean initial = now - this.enabledAt < this.i(this.initialSweepMs);
      if (!this.scanning.get() && (initial || now - this.lastBurstAt >= this.i(this.burstGapMs))) {
         this.lastBurstAt = now;
         this.executor.submit(() -> this.scanBurst(mc));
      }
   }

   @EventTarget
   public void onBlockUpdate(EventBlockUpdate event) {
      MinecraftClient mc = EventItemUse;
      if (mc.player == null) return;

      BlockPos pos = event.getPos();
      int chunkX = pos.getX() >> 4;
      int chunkZ = pos.getZ() >> 4;
      if (this.selfFiltered(mc, chunkX, chunkZ)) return;
      long key = ChunkPos.toLong(chunkX, chunkZ);

      if (pos.getY() < this.i(this.yThreshold) && this.detectPresence.getValue()) {
         this.addChannelHeat(key, 4.0);
         this.markWitness(key);
      }

      if (this.detectCyclicFarm.getValue()) {
         Map<Long, long[]> positions = this.toggles.computeIfAbsent(key, k -> new ConcurrentHashMap<>());
         long positionKey = pos.asLong();
         long now = System.currentTimeMillis();
         long[] record = positions.get(positionKey);
         if (record == null) {
            positions.put(positionKey, new long[]{1L, now});
         } else {
            if (now - record[1] > (long) this.i(this.cyclicWindowMs)) {
               record[0] = 1L;
            } else {
               record[0]++;
            }
            record[1] = now;
            if (record[0] >= (long) this.i(this.cyclicToggles)) {
               this.addChannelHeat(key, this.d(this.cyclicHeat));
               this.markWitness(key);
               record[0] = 0L;
            }
         }
      }
   }

   @EventTarget
   public void onChunkData(EventChunkData event) {
      if (!this.detectReSends.getValue()) return;
      MinecraftClient mc = EventItemUse;
      if (mc.player == null || mc.world == null) return;
      if (this.standingTicks < 5) return;

      WorldChunk chunk = event.getChunk();
      if (chunk == null) return;
      int chunkX = chunk.getPos().x;
      int chunkZ = chunk.getPos().z;
      long key = ChunkPos.toLong(chunkX, chunkZ);
      if (this.seenChunks.add(key)) return;
      if (this.selfFiltered(mc, chunkX, chunkZ)) return;

      long now = System.currentTimeMillis();
      Long last = this.resendAt.put(key, now);
      if (last == null || now - last >= 500L) {
         this.addChannelHeat(key, 5.0);
         this.markWitness(key);
      }
   }

   @EventTarget
   public void onPacket(EventStep event) {
      if (event.isSend() || !this.detectPresence.getValue()) return;
      Packet<?> packet = event.getPacket();

      if (packet instanceof PlaySoundS2CPacket sound) {
         this.handleSound(sound.getX(), sound.getY(), sound.getZ(), soundId(sound.getSound()));
      } else if (packet instanceof PlaySoundFromEntityS2CPacket sound) {
         // Entity lookup is not safe on the netty thread; resolve the position on the client thread.
         int entityId = sound.getEntityId();
         String id = soundId(sound.getSound());
         MinecraftClient mc = EventItemUse;
         mc.execute(() -> {
            ClientWorld world = mc.world;
            if (world == null) return;
            Entity entity = world.getEntityById(entityId);
            if (entity != null) {
               this.handleSound(entity.getX(), entity.getY(), entity.getZ(), id);
            }
         });
      }
   }

   private void handleSound(double x, double y, double z, String id) {
      MinecraftClient mc = EventItemUse;
      if (mc.player == null) return;
      if (y >= this.i(this.yThreshold)) return;

      double distance = this.d(this.presenceSoundDist);
      if (distance > 0.0) {
         double dx = x - mc.player.getX();
         double dz = z - mc.player.getZ();
         if (dx * dx + dz * dz < distance * distance) return;
      }
      if (!isPresenceSound(id)) return;

      int chunkX = (int) Math.floor(x) >> 4;
      int chunkZ = (int) Math.floor(z) >> 4;
      if (this.selfFiltered(mc, chunkX, chunkZ)) return;

      long key = ChunkPos.toLong(chunkX, chunkZ);
      this.addChannelHeat(key, 6.0);
      this.markWitness(key);
   }

   private static String soundId(RegistryEntry<SoundEvent> entry) {
      if (entry == null || entry.value() == null) return "";
      Identifier id = entry.value().id();
      return id == null ? "" : id.getPath();
   }

   // --- scan burst (worker) -------------------------------------------------

   private void scanBurst(MinecraftClient mc) {
      if (!this.scanning.compareAndSet(false, true)) return;
      long start = System.nanoTime();
      try {
         if (mc.player == null || mc.world == null) return;

         long now = System.currentTimeMillis();
         long cooldownMs = (long) this.i(this.rescanCooldown) * 50L;
         ChunkPos center = mc.player.getChunkPos();
         int radius = this.i(this.scanRadius);
         boolean initial = now - this.enabledAt < this.i(this.initialSweepMs);
         int budget = initial ? this.i(this.chunksPerBurst) * 2 : this.i(this.chunksPerBurst);
         long timeBudget = initial
            ? Math.max((long) this.i(this.burstDurationMs) * 2L, 3000L)
            : (long) this.i(this.burstDurationMs);

         List<long[]> queue = new ArrayList<>();
         for (int dx = -radius; dx <= radius; dx++) {
            for (int dz = -radius; dz <= radius; dz++) {
               int chunkX = center.x + dx;
               int chunkZ = center.z + dz;
               long key = ChunkPos.toLong(chunkX, chunkZ);
               Long last = this.scannedAt.get(key);
               if (last == null || now - last >= cooldownMs) {
                  long age = last == null ? Long.MAX_VALUE : now - last;
                  queue.add(new long[]{
                     last == null ? 0L : 1L,
                     (long) dx * (long) dx + (long) dz * (long) dz,
                     -age,
                     chunkX,
                     chunkZ
                  });
               }
            }
         }

         int done = 0;
         if (!queue.isEmpty()) {
            queue.sort((a, b) -> {
               if (a[0] != b[0]) return Long.compare(a[0], b[0]);
               return a[1] != b[1] ? Long.compare(a[1], b[1]) : Long.compare(a[2], b[2]);
            });

            for (long[] candidate : queue) {
               if (done >= budget || System.nanoTime() - start >= timeBudget * 1_000_000L) break;
               int chunkX = (int) candidate[3];
               int chunkZ = (int) candidate[4];
               long key = ChunkPos.toLong(chunkX, chunkZ);
               Chunk chunk = mc.world.getChunk(chunkX, chunkZ, ChunkStatus.FULL, false);
               if (chunk != null) {
                  this.scannedAt.put(key, now);
                  done++;
                  try {
                     this.scanChunk((WorldChunk) chunk, key);
                  } catch (Throwable throwable) {
                     this.readErrors++;
                  }
               }
            }

            int prune = radius + 4;
            this.scannedAt.keySet().removeIf(key ->
               Math.abs(ChunkPos.getPackedX(key) - center.x) > prune
                  || Math.abs(ChunkPos.getPackedZ(key) - center.z) > prune);
         }

         this.refreshRegions();
         this.selectCore();
      } finally {
         this.scanning.set(false);
      }
   }

   private void scanChunk(WorldChunk chunk, long key) {
      ClientWorld world = EventItemUse.world;
      if (world == null) return;

      int minX = chunk.getPos().getStartX();
      int minZ = chunk.getPos().getStartZ();
      int border = this.i(this.yThreshold);

      RimResult rim = this.scanRim(world, minX, minZ, border);
      if (this.suppressMineshafts.getValue() && rim.mineshaft) {
         this.setBaseHeat(key, 0.0);
         if (this.d(this.mineshaftPenalty) > 0.0 && this.mineshaftChunks.add(key)) {
            this.addChannelHeat(key, -this.d(this.mineshaftPenalty));
         }
         return;
      }

      this.mineshaftChunks.remove(key);
      double value = 0.0;
      if (rim.human && rim.heat > 0.0) {
         value += rim.heat;
      }
      if (this.detectAutomation.getValue()) {
         value += this.automationHeat(chunk, border);
      }
      if (this.detectLight.getValue()) {
         LightState state = this.lightStates.computeIfAbsent(key, k -> new LightState());
         value += this.lightHeat(state, key, world, minX, minZ, border);
      }
      this.setBaseHeat(key, value);
   }

   private double automationHeat(WorldChunk chunk, int border) {
      int top = Math.min(chunk.getTopYInclusive(), border + 96);
      int bottom = Math.max(chunk.getBottomY(), border);
      if (bottom > top) return 0.0;

      int cap = this.i(this.automationCap);
      int automation = 0;
      int edited = 0;
      int firstSection = chunk.getSectionIndex(bottom);
      int lastSection = chunk.getSectionIndex(top);
      ChunkSection[] sections = chunk.getSectionArray();

      for (int index = firstSection; index <= lastSection && index < sections.length; index++) {
         if (index < 0) continue;
         ChunkSection section = sections[index];
         if (section == null || section.isEmpty()) continue;
         if (!section.hasAny(state -> classifyBlock(state.getBlock()) != 0)) continue;

         int sectionBottom = ChunkSectionPos.getBlockCoord(chunk.sectionIndexToCoord(index));
         int yStart = Math.max(bottom, sectionBottom);
         int yEnd = Math.min(top, sectionBottom + 15);

         for (int y = yStart; y <= yEnd; y++) {
            int localY = y & 15;
            for (int x = 0; x < 16; x++) {
               for (int z = 0; z < 16; z++) {
                  int kind = classifyBlock(section.getBlockState(x, localY, z).getBlock());
                  if (kind == 1) {
                     automation++;
                  } else if (kind == 2) {
                     edited++;
                  }
               }
            }
         }

         if (automation >= cap && edited >= cap) break;
      }

      if (automation <= 0) return 0.0;
      double automationCredit = (double) Math.min(cap, automation) * this.d(this.automationWeight);
      double editedCredit = (double) Math.min(cap, edited) * this.d(this.editedWeight);
      return automationCredit + editedCredit;
   }

   private RimResult scanRim(ClientWorld world, int minX, int minZ, int border) {
      RimResult result = new RimResult();
      if (!this.detectRimShaft.getValue()) return result;

      int open = 0;
      int human = 0;
      int mouthLight = 0;
      int rails = 0;
      int wood = 0;
      int cobweb = 0;
      int fluid = 0;

      for (int dx = 0; dx < 16; dx++) {
         for (int dz = 0; dz < 16; dz++) {
            int x = minX + dx;
            int z = minZ + dz;
            BlockState above = world.getBlockState(new BlockPos(x, border + 1, z));
            BlockState at = world.getBlockState(new BlockPos(x, border, z));
            BlockPos mouthPos = new BlockPos(x, border + 2, z);
            BlockState mouth = world.getBlockState(mouthPos);
            int light = world.getLightLevel(LightType.BLOCK, mouthPos);

            if (above.isAir() && at.isAir()) {
               open++;
               if (light > 0) mouthLight = 3;
            }

            String mouthId = blockId(mouth);
            String aboveId = blockId(above);
            String atId = blockId(at);
            if (isHumanBlock(mouthId) || isHumanBlock(aboveId) || isHumanBlock(atId)) human++;
            if (isRail(mouthId) || isRail(aboveId) || isRail(atId)) rails++;
            if (isWood(mouthId) || isWood(aboveId) || isWood(atId)) wood++;
            if (isCobweb(mouthId) || isCobweb(aboveId) || isCobweb(atId)) cobweb++;
            if (isFluid(mouth) || isFluid(above) || isFluid(at)) fluid++;
         }
      }

      if (fluid >= 48) return result;
      if (open > 90) return result;

      result.mineshaft = rails >= 3 && wood + cobweb >= 4 && cobweb > 0 && human == 0;
      if (result.mineshaft) return result;

      if (this.requireHumanShaft.getValue()) {
         if (human == 0 && mouthLight == 0) return result;
      } else if (open == 0 && human == 0) {
         return result;
      }

      result.human = true;
      result.heat = this.requireHumanShaft.getValue()
         ? (double) human * 2.0 + (double) mouthLight
         : (double) open * 1.5 + (double) human * 2.0 + (double) mouthLight;
      double cap = this.requireHumanShaft.getValue() ? 8.0 : 10.0;
      if (result.heat > cap) result.heat = cap;
      return result;
   }

   private double lightHeat(LightState state, long key, ClientWorld world, int minX, int minZ, int border) {
      double peak = 0.0;
      boolean skyLit = false;
      BlockPos.Mutable pos = new BlockPos.Mutable();

      for (int x = minX + 2; x <= minX + 14; x += 6) {
         for (int z = minZ + 2; z <= minZ + 14; z += 6) {
            for (int y = Math.max(-63, border - 79); y <= border - 1; y += 8) {
               pos.set(x, y, z);
               if (world.getLightLevel(LightType.SKY, pos) > 0) skyLit = true;
               double light = (double) world.getLightLevel(LightType.BLOCK, pos);
               if (light > peak) peak = light;
            }
         }
      }

      if (peak <= 0.0) {
         state.present = false;
         return 0.0;
      }

      long now = System.currentTimeMillis();
      if (peak >= state.maxLight + 2.0) {
         this.addChannelHeat(key, 12.0);
         this.markWitness(key);
      } else if (state.lastLight >= 6.0 && peak <= state.lastLight - 3.0) {
         this.addChannelHeat(key, 8.0);
         this.markWitness(key);
      }

      double credit = 0.0;
      if (peak >= 6.0 && !skyLit) {
         state.present = true;
         credit = 3.0;
      } else if (peak < 4.0) {
         state.present = false;
      } else if (state.present) {
         credit = 3.0;
      }

      state.maxLight = Math.max(state.maxLight, peak);
      state.lastLight = peak;
      state.updatedAt = now;
      return credit;
   }

   private boolean spawnProtected(long key) {
      if (!this.spawnProtection.getValue()) return false;
      ClientWorld world = EventItemUse.world;
      if (world == null || EventItemUse.player == null) return false;

      BlockPos spawn = world.getLevelProperties().getSpawnPoint().getPos();
      int chunkX = ChunkPos.getPackedX(key);
      int chunkZ = ChunkPos.getPackedZ(key);
      double dx = (double) (chunkX * 16 + 8 - spawn.getX());
      double dz = (double) (chunkZ * 16 + 8 - spawn.getZ());
      int radius = this.i(this.spawnRadius);
      return dx * dx + dz * dz < (double) radius * (double) radius;
   }

   // --- core selection ------------------------------------------------------

   private void selectCore() {
      Long best = this.corePicker.select(
         this.heat,
         this.d(this.hitThreshold) * 0.6,
         this.d(this.coreLockMargin),
         this.d(this.stabilityMargin),
         this.d(this.heatHull),
         Comparator.comparingLong(Long::longValue)
      );
      double bestHeat = this.corePicker.score();

      this.coreChunk = best;
      this.coreHeat = bestHeat;

      if (best == null) {
         this.coreMinX = 0.0;
         this.coreMinZ = 0.0;
         this.coreMaxX = 0.0;
         this.coreMaxZ = 0.0;
         return;
      }

      long[] bounds = this.heatBounds(Math.min(this.d(this.heatHull), Math.max(1.0, bestHeat)));
      this.coreMinX = (double) bounds[0] * 16.0;
      this.coreMinZ = (double) bounds[1] * 16.0;
      this.coreMaxX = (double) (bounds[2] + 1L) * 16.0;
      this.coreMaxZ = (double) (bounds[3] + 1L) * 16.0;

      if (bestHeat < this.d(this.hitThreshold)) return;
      if (this.coreLock.getValue() && !this.corePicker.isLocked()) {
         this.corePicker.lockCurrent();
      }

      int chunkX = ChunkPos.getPackedX(best);
      int chunkZ = ChunkPos.getPackedZ(best);
      int nearby = 0;
      long center = ChunkPos.toLong(chunkX, chunkZ);
      for (int dx = -1; dx <= 1; dx++) {
         for (int dz = -1; dz <= 1; dz++) {
            if (this.witnesses.contains(ChunkPos.toLong(chunkX + dx, chunkZ + dz))) {
               nearby++;
            }
         }
      }

      if (this.spawnProtected(center)) return;

      long now = System.currentTimeMillis();
      if (now - this.lastAnnounceAt < (long) this.i(this.markerCooldown)) return;
      this.lastAnnounceAt = now;

      String message = String.format(
         "[donut-core] CORE chunk %d,%d heat %.1f (witnesses %d)", chunkX, chunkZ, bestHeat, nearby
      );
      if (bounds[2] > bounds[0] || bounds[3] > bounds[1]) {
         message += String.format(
            " | area %dx%d at %d,%d",
            bounds[2] - bounds[0] + 1L,
            bounds[3] - bounds[1] + 1L,
            bounds[0],
            bounds[1]
         );
      }
      List<Region> current = this.regions;
      if (!current.isEmpty()) {
         Region region = current.get(0);
         message += String.format(
            " | sus origin %dx%d at %d,%d (w%d)",
            region.width(), region.height(), region.minX, region.minZ, region.witnesses
         );
      }

      String text = message;
      MinecraftClient mc = EventItemUse;
      mc.execute(() -> {
         if (this.chatAlerts.getValue() && mc.player != null) {
            mc.player.sendMessage(Text.literal(text), false);
         }
      });
   }

   private long[] heatBounds(double threshold) {
      Long core = this.coreChunk;
      if (core == null) return new long[]{0L, 0L, 0L, 0L};

      int chunkX = ChunkPos.getPackedX(core);
      int chunkZ = ChunkPos.getPackedZ(core);
      long start = ChunkPos.toLong(chunkX, chunkZ);
      int minX = chunkX;
      int maxX = chunkX;
      int minZ = chunkZ;
      int maxZ = chunkZ;

      if (this.heat.getOrDefault(start, 0.0) < threshold) {
         return new long[]{(long) chunkX, (long) chunkZ, (long) chunkX, (long) chunkZ};
      }

      Set<Long> seen = new HashSet<>();
      seen.add(start);
      ArrayDeque<Long> queue = new ArrayDeque<>();
      queue.add(start);

      while (!queue.isEmpty()) {
         long key = queue.poll();
         int x = ChunkPos.getPackedX(key);
         int z = ChunkPos.getPackedZ(key);
         minX = Math.min(minX, x);
         maxX = Math.max(maxX, x);
         minZ = Math.min(minZ, z);
         maxZ = Math.max(maxZ, z);

         for (int dx = -1; dx <= 1; dx++) {
            for (int dz = -1; dz <= 1; dz++) {
               if (dx == 0 && dz == 0) continue;
               long next = ChunkPos.toLong(x + dx, z + dz);
               if (seen.add(next) && this.heat.getOrDefault(next, 0.0) >= threshold) {
                  queue.add(next);
               }
            }
         }
      }

      return new long[]{(long) minX, (long) minZ, (long) maxX, (long) maxZ};
   }

   // --- suspect origin ------------------------------------------------------

   private void refreshRegions() {
      long now = System.currentTimeMillis();
      if (!this.susRegions.getValue()) {
         this.regions = Collections.emptyList();
         this.regionsAt = now;
         return;
      }
      if (this.regionsAt == 0L || now - this.regionsAt > REGION_REFRESH_MS) {
         this.regions = this.computeRegions();
         this.regionsAt = now;
      }
   }

   private List<Region> computeRegions() {
      if (this.witnesses.isEmpty()) return Collections.emptyList();

      double hull = this.d(this.heatHull);
      List<Entry<Long, Double>> hot = new ArrayList<>();
      for (long key : this.witnesses) {
         double value = this.heat.getOrDefault(key, 0.0);
         if (value >= hull) {
            hot.add(new SimpleEntry<>(key, value));
         }
      }
      hot.sort((a, b) -> Double.compare(b.getValue(), a.getValue()));
      if (hot.size() > 24) {
         hot = hot.subList(0, 24);
      }

      List<long[]> candidates = new ArrayList<>();
      for (Entry<Long, Double> entry : hot) {
         int chunkX = ChunkPos.getPackedX(entry.getKey());
         int chunkZ = ChunkPos.getPackedZ(entry.getKey());
         boolean adjacent = false;
         for (int dx = -1; dx <= 1 && !adjacent; dx++) {
            for (int dz = -1; dz <= 1 && !adjacent; dz++) {
               if (this.heat.getOrDefault(ChunkPos.toLong(chunkX + dx, chunkZ + dz), 0.0) >= hull) {
                  candidates.add(new long[]{(long) chunkX, (long) chunkZ});
                  adjacent = true;
               }
            }
         }
      }
      if (candidates.isEmpty()) {
         for (Entry<Long, Double> entry : hot) {
            candidates.add(new long[]{
               (long) ChunkPos.getPackedX(entry.getKey()),
               (long) ChunkPos.getPackedZ(entry.getKey())
            });
         }
      }
      if (candidates.size() < 2) return Collections.emptyList();

      int distance = Math.max(2, this.i(this.simulationDistance));
      int count = candidates.size();
      boolean[][] adjacent = new boolean[count][count];
      for (int i = 0; i < count; i++) {
         for (int j = i + 1; j < count; j++) {
            long[] a = candidates.get(i);
            long[] b = candidates.get(j);
            if (Math.abs(a[0] - b[0]) <= (long) (2 * distance) && Math.abs(a[1] - b[1]) <= (long) (2 * distance)) {
               adjacent[i][j] = true;
               adjacent[j][i] = true;
            }
         }
      }

      List<Set<Integer>> cliques = new ArrayList<>();
      Set<Integer> remaining = new HashSet<>();
      for (int i = 0; i < count; i++) {
         remaining.add(i);
      }
      bronKerbosch(new HashSet<>(), remaining, new HashSet<>(), adjacent, cliques);

      List<Region> out = new ArrayList<>();
      Set<String> seen = new HashSet<>();
      Set<Integer> used = new HashSet<>();

      for (Set<Integer> clique : cliques) {
         if (clique.size() < 2) continue;

         int maxX = Integer.MIN_VALUE;
         int minX = Integer.MAX_VALUE;
         int maxZ = Integer.MIN_VALUE;
         int minZ = Integer.MAX_VALUE;
         for (int index : clique) {
            long[] chunk = candidates.get(index);
            maxX = Math.max(maxX, (int) chunk[0] - distance);
            minX = Math.min(minX, (int) chunk[0] + distance);
            maxZ = Math.max(maxZ, (int) chunk[1] - distance);
            minZ = Math.min(minZ, (int) chunk[1] + distance);
         }

         if (maxX <= minX && maxZ <= minZ) {
            String id = maxX + ":" + minX + ":" + maxZ + ":" + minZ;
            if (seen.add(id)) {
               out.add(new Region(maxX, maxZ, minX, minZ, clique.size()));
               used.addAll(clique);
            }
         }
      }

      for (int i = 0; i < count; i++) {
         if (used.contains(i)) continue;
         long[] chunk = candidates.get(i);
         String id = (chunk[0] - distance) + ":" + (chunk[0] + distance)
            + ":" + (chunk[1] - distance) + ":" + (chunk[1] + distance);
         if (seen.add(id)) {
            out.add(new Region(
               (int) chunk[0] - distance,
               (int) chunk[1] - distance,
               (int) chunk[0] + distance,
               (int) chunk[1] + distance,
               1
            ));
         }
      }

      out.sort((a, b) -> Integer.compare(b.witnesses, a.witnesses));
      return out;
   }

   private static void bronKerbosch(Set<Integer> current, Set<Integer> candidates, Set<Integer> excluded,
                                    boolean[][] adjacent, List<Set<Integer>> out) {
      if (candidates.isEmpty() && excluded.isEmpty()) {
         if (!current.isEmpty()) out.add(new HashSet<>(current));
         return;
      }

      List<Integer> snapshot = new ArrayList<>(candidates);
      for (int vertex : snapshot) {
         Set<Integer> next = new HashSet<>(current);
         next.add(vertex);

         Set<Integer> nextCandidates = new HashSet<>();
         for (int other : candidates) {
            if (adjacent[vertex][other]) nextCandidates.add(other);
         }
         Set<Integer> nextExcluded = new HashSet<>();
         for (int other : excluded) {
            if (adjacent[vertex][other]) nextExcluded.add(other);
         }

         bronKerbosch(next, nextCandidates, nextExcluded, adjacent, out);
         candidates.remove(vertex);
         excluded.add(vertex);
      }
   }

   // --- rendering -----------------------------------------------------------

   public void render(MatrixStack matrices, Vec3d camera) {
      MinecraftClient mc = EventItemUse;
      if (mc.player == null || mc.world == null) return;
      Render3DUtils renderer = Render3DUtils.getFrame();
      if (renderer == null) return;

      this.camX = camera.x;
      this.camY = camera.y;
      this.camZ = camera.z;

      long now = System.nanoTime();
      double dt = this.lastFrameAt == 0L ? 0.016 : Math.min(0.1, (double) (now - this.lastFrameAt) / 1.0E9);
      this.lastFrameAt = now;

      boolean animate = this.animations.getValue();
      double speed = this.d(this.animationSpeed);
      int maxRender = this.i(this.maxRenderChunks);
      double hull = this.d(this.heatHull);

      Long core = this.coreChunk;
      double coreValue = this.coreHeat;
      if (!this.heat.isEmpty() && core != null && coreValue >= hull) {
         double normalize = Math.max(coreValue, this.d(this.hitThreshold));
         List<Entry<Long, Double>> renderList = new ArrayList<>();
         if (this.highlightOnlyHottest.getValue()) {
            renderList.add(new SimpleEntry<>(core, coreValue));
         } else {
            for (Entry<Long, Double> entry : this.heat.entrySet()) {
               if (entry.getValue() >= hull) renderList.add(entry);
            }
            renderList.sort((a, b) -> Double.compare(b.getValue(), a.getValue()));
            if (maxRender > 0 && renderList.size() > maxRender) {
               renderList = renderList.subList(0, maxRender);
            }
         }

         for (Entry<Long, Double> entry : renderList) {
            if (entry.getKey() == null) continue;
            if (core != null && core.equals(entry.getKey())) continue;
            double ratio = Math.min(1.0, entry.getValue() / normalize);
            int color = lerpColor(this.coldColor.getValue(), this.hotColor.getValue(), ratio);
            this.drawChunk(renderer, entry.getKey(), color);
         }
      }

      this.renderCore(renderer, dt, speed, animate);

      if (this.susRegions.getValue()) {
         List<Region> current = this.regions;
         long nowMs = System.currentTimeMillis();
         if (current.isEmpty() && this.regionsAt != 0L && nowMs - this.regionsAt > REGION_REFRESH_MS) {
            this.refreshRegions();
            current = this.regions;
         }
         if (!current.isEmpty()) {
            this.renderRegions(renderer, Collections.singletonList(current.get(0)), dt, speed, animate);
         }
      }
   }

   private void renderCore(Render3DUtils renderer, double dt, double speed, boolean animate) {
      Long core = this.coreChunk;
      if (core != null && this.coreHeat >= this.d(this.heatHull)) {
         if (this.coreBox == null) {
            this.coreBox = new AnimatedBox(this.coreMinX, this.coreMinZ, this.coreMaxX, this.coreMaxZ);
            this.coreBox.targetAlpha = 1.0;
         } else {
            this.coreBox.tx1 = this.coreMinX;
            this.coreBox.tz1 = this.coreMinZ;
            this.coreBox.tx2 = this.coreMaxX;
            this.coreBox.tz2 = this.coreMaxZ;
            this.coreBox.targetAlpha = 1.0;
         }
      } else if (this.coreBox != null) {
         this.coreBox.targetAlpha = 0.0;
      }

      if (this.coreBox == null) return;
      this.coreBox.update(dt, speed, animate);
      if (this.coreBox.finished) {
         this.coreBox = null;
         return;
      }

      int hot = this.hotColor.getValue();
      int fillAlpha = (int) Math.round(Math.max(1.0, Math.min(255.0, (double) alphaOf(hot) * this.coreBox.alpha)));
      int fill = withAlpha(hot, fillAlpha);
      this.drawCore(renderer, this.coreBox, fill);

      double lineBase = this.coreHeat >= this.d(this.hitThreshold) ? 255.0 : 160.0;
      int lineAlpha = (int) Math.round(Math.max(1.0, Math.min(255.0, lineBase * this.coreBox.alpha)));
      this.drawCoreLabel(renderer, this.coreBox, withAlpha(hot, lineAlpha));
   }

   private void renderRegions(Render3DUtils renderer, List<Region> list, double dt, double speed, boolean animate) {
      this.updateRegionBoxes(list);

      int base = this.susColor.getValue();
      double plateY = (double) this.i(this.susPlateY);
      double plateTop = plateY + 0.5;
      double opacity = this.d(this.susOpacity);

      for (Iterator<AnimatedBox> it = this.regionBoxes.iterator(); it.hasNext(); ) {
         AnimatedBox box = it.next();
         box.update(dt, speed, animate);
         if (box.finished) {
            it.remove();
            continue;
         }

         int alpha = (int) Math.round((double) alphaOf(base) * opacity * box.alpha);
         alpha = Math.max(0, Math.min(255, alpha));
         if (alpha <= 0) continue;

         int fill = withAlpha(base, alpha);
         this.drawBox(renderer, box.x1, plateY, box.z1, box.x2, plateTop, box.z2, fill, brightLine(fill), true, true);
      }
   }

   private void updateRegionBoxes(List<Region> list) {
      for (AnimatedBox box : this.regionBoxes) {
         box.targetAlpha = 0.0;
      }

      for (Region region : list) {
         double x1 = (double) region.minX * 16.0;
         double z1 = (double) region.minZ * 16.0;
         double x2 = (double) (region.maxX + 1) * 16.0;
         double z2 = (double) (region.maxZ + 1) * 16.0;
         double centerX = (x1 + x2) / 2.0;
         double centerZ = (z1 + z2) / 2.0;

         AnimatedBox best = null;
         double bestDistance = Double.MAX_VALUE;
         for (AnimatedBox box : this.regionBoxes) {
            if (box.targetAlpha != 0.0) continue;
            double boxX = (box.tx1 + box.tx2) / 2.0;
            double boxZ = (box.tz1 + box.tz2) / 2.0;
            double dx = boxX - centerX;
            double dz = boxZ - centerZ;
            double distance = dx * dx + dz * dz;
            if (distance < bestDistance) {
               bestDistance = distance;
               best = box;
            }
         }

         if (best != null && bestDistance < 10000.0) {
            best.tx1 = x1;
            best.tz1 = z1;
            best.tx2 = x2;
            best.tz2 = z2;
            best.targetAlpha = 1.0;
         } else {
            AnimatedBox box = new AnimatedBox(x1, z1, x2, z2);
            box.targetAlpha = 1.0;
            this.regionBoxes.add(box);
         }
      }
   }

   private void drawChunk(Render3DUtils renderer, long key, int color) {
      int chunkX = ChunkPos.getPackedX(key);
      int chunkZ = ChunkPos.getPackedZ(key);
      double x = (double) chunkX * 16.0;
      double z = (double) chunkZ * 16.0;
      String mode = this.renderMode.getValue();

      if (mode.equals("Beam")) {
         double width = this.beamWidth(x + 8.0, z + 8.0);
         this.drawEmphasized(
            renderer,
            x + 8.0 - width, this.d(this.yMin), z + 8.0 - width,
            x + 8.0 + width, this.d(this.yMax), z + 8.0 + width,
            color
         );
      } else if (mode.equals("Pillar")) {
         this.drawEmphasized(
            renderer,
            x, this.d(this.yMin), z,
            x + 16.0, this.d(this.yMax), z + 16.0,
            color
         );
      } else {
         double y = (double) this.i(this.chunkPlateY);
         this.drawBox(renderer, x, y, z, x + 16.0, y + 1.0, z + 16.0, color, brightLine(color), true, true);
      }
   }

   private void drawCore(Render3DUtils renderer, AnimatedBox box, int color) {
      String mode = this.renderMode.getValue();
      if (mode.equals("Beam")) {
         double centerX = (box.x1 + box.x2) / 2.0;
         double centerZ = (box.z1 + box.z2) / 2.0;
         double width = this.beamWidth(centerX, centerZ);
         this.drawEmphasized(
            renderer,
            centerX - width, this.d(this.yMin), centerZ - width,
            centerX + width, this.d(this.yMax), centerZ + width,
            color
         );
      } else if (mode.equals("Pillar")) {
         this.drawEmphasized(
            renderer,
            box.x1, this.d(this.yMin), box.z1,
            box.x2, this.d(this.yMax), box.z2,
            color
         );
      } else {
         double y = (double) this.i(this.chunkPlateY);
         this.drawBox(renderer, box.x1, y, box.z1, box.x2, y + 1.0, box.z2, color, brightLine(color), true, true);
      }
   }

   private void drawCoreLabel(Render3DUtils renderer, AnimatedBox box, int color) {
      int chunkX = (int) Math.floor((box.x1 + box.x2) / 2.0 / 16.0);
      int chunkZ = (int) Math.floor((box.z1 + box.z2) / 2.0 / 16.0);
      double top = this.chunkTop(chunkX, chunkZ);
      this.drawBox(renderer, box.x1, top + 1.0, box.z1, box.x2, top + 3.0, box.z2, color, color, false, true);
   }

   private void drawEmphasized(Render3DUtils renderer, double x1, double y1, double z1,
                               double x2, double y2, double z2, int color) {
      int line = brightLine(color);
      if (!this.playerInside(x1, z1, x2, z2)) {
         this.drawBox(renderer, x1, y1, z1, x2, y2, z2, color, line, true, true);
         return;
      }

      int dim = withAlpha(color, Math.max(8, alphaOf(color) / 4));
      this.drawBox(renderer, x1, y1, z1, x2, y2, z2, dim, line, true, true);
      MinecraftClient mc = EventItemUse;
      if (mc.player == null) return;

      double eyeY = mc.player.getEyePos().y;
      double feetY = mc.player.getY();
      this.drawBox(renderer, x1, eyeY - 0.06, z1, x2, eyeY + 0.06, z2, line, line, true, true);
      this.drawBox(renderer, x1, feetY - 0.06, z1, x2, feetY + 0.06, z2, dim, line, true, true);
   }

   private boolean playerInside(double x1, double z1, double x2, double z2) {
      MinecraftClient mc = EventItemUse;
      if (mc.player == null) return false;
      Vec3d eye = mc.player.getEyePos();
      double minX = Math.min(x1, x2) - 0.5;
      double maxX = Math.max(x1, x2) + 0.5;
      double minZ = Math.min(z1, z2) - 0.5;
      double maxZ = Math.max(z1, z2) + 0.5;
      return eye.x >= minX && eye.x <= maxX && eye.z >= minZ && eye.z <= maxZ;
   }

   private void drawBox(Render3DUtils renderer, double x1, double y1, double z1,
                        double x2, double y2, double z2,
                        int sideColor, int lineColor, boolean fill, boolean outline) {
      double minX = Math.min(x1, x2);
      double maxX = Math.max(x1, x2);
      double minY = Math.min(y1, y2);
      double maxY = Math.max(y1, y2);
      double minZ = Math.min(z1, z2);
      double maxZ = Math.max(z1, z2);

      ClientWorld world = EventItemUse.world;
      if (world != null) {
         double bottom = world.getBottomY();
         double top = bottom + world.getHeight();
         minY = Math.max(bottom, Math.min(top, minY));
         maxY = Math.max(bottom, Math.min(top, maxY));
      }

      if (maxX - minX < 0.05) maxX = minX + 0.05;
      if (maxY - minY < 0.05) maxY = minY + 0.05;
      if (maxZ - minZ < 0.05) maxZ = minZ + 0.05;

      double rx1 = minX - this.camX;
      double ry1 = minY - this.camY;
      double rz1 = minZ - this.camZ;
      double rx2 = maxX - this.camX;
      double ry2 = maxY - this.camY;
      double rz2 = maxZ - this.camZ;

      if (fill && alphaOf(sideColor) > 0) {
         renderer.renderStorageFilledBox(rx1, ry1, rz1, rx2, ry2, rz2, sideColor, 0);
      }
      if (outline && alphaOf(lineColor) > 0) {
         double[][] edges = {
            {rx1, ry1, rz1, rx2, ry1, rz1}, {rx2, ry1, rz1, rx2, ry1, rz2},
            {rx2, ry1, rz2, rx1, ry1, rz2}, {rx1, ry1, rz2, rx1, ry1, rz1},
            {rx1, ry2, rz1, rx2, ry2, rz1}, {rx2, ry2, rz1, rx2, ry2, rz2},
            {rx2, ry2, rz2, rx1, ry2, rz2}, {rx1, ry2, rz2, rx1, ry2, rz1},
            {rx1, ry1, rz1, rx1, ry2, rz1}, {rx2, ry1, rz1, rx2, ry2, rz1},
            {rx2, ry1, rz2, rx2, ry2, rz2}, {rx1, ry1, rz2, rx1, ry2, rz2}
         };
         for (double[] edge : edges) {
            renderer.renderStorageLine(lineColor, edge[0], edge[1], edge[2], edge[3], edge[4], edge[5], 1.0F);
         }
      }
   }

   private double chunkTop(int chunkX, int chunkZ) {
      ClientWorld world = EventItemUse.world;
      if (world == null) return this.d(this.yMin);
      int bottom = world.getBottomY();
      int top = world.getTopY(Heightmap.Type.WORLD_SURFACE, chunkX * 16 + 8, chunkZ * 16 + 8);
      if (top > bottom) return top;
      return EventItemUse.player != null ? EventItemUse.player.getY() : bottom;
   }

   private double beamWidth(double x, double z) {
      double base = (double) this.i(this.beamWidth) / 2.0;
      MinecraftClient mc = EventItemUse;
      if (mc.player == null) return base;
      double dx = x - mc.player.getX();
      double dz = z - mc.player.getZ();
      double distance = Math.sqrt(dx * dx + dz * dz);
      return Math.min(8.0, Math.max(base, distance * 0.02));
   }

   // --- helpers -------------------------------------------------------------

   private int i(SliderSetting setting) {
      return Math.round(setting.getValue());
   }

   private double d(SliderSetting setting) {
      return (double) setting.getValue();
   }

   private static int alphaOf(int argb) {
      return argb >>> 24;
   }

   private static int withAlpha(int argb, int alpha) {
      return (argb & 0xFFFFFF) | (Math.max(0, Math.min(255, alpha)) << 24);
   }

   private static int lerpColor(int from, int to, double t) {
      int r = (int) ((double) ((from >> 16) & 255) + (double) (((to >> 16) & 255) - ((from >> 16) & 255)) * t);
      int g = (int) ((double) ((from >> 8) & 255) + (double) (((to >> 8) & 255) - ((from >> 8) & 255)) * t);
      int b = (int) ((double) (from & 255) + (double) ((to & 255) - (from & 255)) * t);
      int a = (int) ((double) alphaOf(from) + (double) (alphaOf(to) - alphaOf(from)) * t);
      return (a << 24) | (r << 16) | (g << 8) | b;
   }

   private static int brightLine(int argb) {
      return withAlpha(argb, Math.min(255, Math.max(160, alphaOf(argb) + 80)));
   }

   private static String blockId(BlockState state) {
      return blockId(state.getBlock());
   }

   private static String blockId(Block block) {
      try {
         Identifier id = block.getRegistryEntry().getKey()
            .map(RegistryKey::getValue)
            .orElse(null);
         return id != null ? id.getPath() : "";
      } catch (Throwable throwable) {
         return "";
      }
   }

   private static int classifyBlock(Block block) {
      Integer cached = BLOCK_KIND.get(block);
      if (cached != null) return cached;

      String id = blockId(block);
      int kind = isAutomationBlock(id) ? 1 : (isEditedBlock(id) ? 2 : 0);
      BLOCK_KIND.put(block, kind);
      return kind;
   }

   private static boolean isAutomationBlock(String id) {
      if (id == null || id.isEmpty()) return false;
      if (id.equals("air") || id.equals("cave_air") || id.equals("void_air")) return false;
      return id.contains("repeater")
         || id.contains("comparator")
         || id.equals("redstone_wire")
         || id.contains("piston")
         || id.equals("observer")
         || id.equals("target")
         || id.equals("lever")
         || id.equals("note_block")
         || id.equals("redstone_torch")
         || id.equals("redstone_lamp")
         || id.equals("redstone_block")
         || id.endsWith("_rail")
         || id.equals("rail")
         || id.equals("hopper")
         || id.equals("dispenser")
         || id.equals("dropper")
         || id.equals("daylight_detector");
   }

   private static boolean isEditedBlock(String id) {
      if (id == null || id.isEmpty()) return false;
      return id.contains("glass")
         || id.contains("glass_pane")
         || id.contains("bricks")
         || id.contains("flower_pot")
         || id.contains("_wool")
         || id.contains("_concrete")
         || id.contains("_door")
         || id.contains("_glazed_terracotta")
         || id.contains("bookshelf")
         || id.equals("lantern")
         || id.equals("soul_lantern")
         || id.equals("chain")
         || id.equals("barrel")
         || id.equals("composter")
         || id.equals("cartography_table")
         || id.equals("smithing_table")
         || id.equals("fletching_table")
         || id.equals("loom")
         || id.equals("stonecutter")
         || id.equals("campfire")
         || id.equals("soul_campfire")
         || id.contains("_sign");
   }

   private static boolean isPresenceSound(String id) {
      if (id.startsWith("entity.player.") || id.startsWith("entity.shulker")) return true;
      if (!id.startsWith("block.")) return false;
      if (id.endsWith(".step") || id.endsWith(".hit") || id.contains(".ambient")) return false;
      return id.contains("chest")
         || id.endsWith(".open")
         || id.endsWith(".close")
         || id.endsWith(".place")
         || id.endsWith(".break")
         || id.contains("door")
         || id.contains("trapdoor")
         || id.contains("button")
         || id.contains("anvil")
         || id.contains("grindstone")
         || id.contains("barrel")
         || id.contains("shulker")
         || id.contains("furnace")
         || id.contains("enchanting_table")
         || id.contains("hopper")
         || id.contains("brewing_stand")
         || id.contains("beacon")
         || id.contains("piston")
         || id.contains("trial");
   }

   private static boolean isHumanBlock(String id) {
      if (id == null) return false;
      return id.contains("ladder")
         || id.contains("trapdoor")
         || id.contains("_stairs")
         || id.equals("lightning_rod")
         || id.contains("grindstone")
         || id.contains("furnace")
         || id.contains("_shulker")
         || id.equals("ender_chest")
         || id.contains("_chest");
   }

   private static boolean isRail(String id) {
      return id != null && (id.equals("rail") || id.endsWith("_rail"));
   }

   private static boolean isWood(String id) {
      return id != null && (id.contains("planks") || id.contains("_fence") || id.contains("log"));
   }

   private static boolean isCobweb(String id) {
      return "cobweb".equals(id);
   }

   private static boolean isFluid(BlockState state) {
      return state.isOf(Blocks.WATER) || state.isOf(Blocks.LAVA);
   }

   // --- data ----------------------------------------------------------------

   private static final class LightState {
      double lastLight;
      double maxLight;
      long updatedAt;
      boolean present;
   }

   private static final class RimResult {
      boolean human;
      boolean mineshaft;
      double heat;
   }

   private static final class AnimatedBox {
      double x1;
      double z1;
      double x2;
      double z2;
      double tx1;
      double tz1;
      double tx2;
      double tz2;
      double alpha;
      double targetAlpha;
      boolean finished;

      AnimatedBox(double x1, double z1, double x2, double z2) {
         this.x1 = x1;
         this.z1 = z1;
         this.x2 = x2;
         this.z2 = z2;
         this.tx1 = x1;
         this.tz1 = z1;
         this.tx2 = x2;
         this.tz2 = z2;
         this.alpha = 0.0;
         this.targetAlpha = 1.0;
      }

      void update(double dt, double speed, boolean animate) {
         double factor = animate ? 1.0 - Math.exp(-dt * speed) : 1.0;
         if (animate) {
            this.x1 += (this.tx1 - this.x1) * factor;
            this.z1 += (this.tz1 - this.z1) * factor;
            this.x2 += (this.tx2 - this.x2) * factor;
            this.z2 += (this.tz2 - this.z2) * factor;
         } else {
            this.x1 = this.tx1;
            this.z1 = this.tz1;
            this.x2 = this.tx2;
            this.z2 = this.tz2;
         }
         this.alpha += (this.targetAlpha - this.alpha) * factor;
         if (this.targetAlpha == 0.0 && this.alpha < 0.01) {
            this.finished = true;
         }
      }
   }

   public static final class Region {
      final int minX;
      final int minZ;
      final int maxX;
      final int maxZ;
      final int witnesses;

      Region(int minX, int minZ, int maxX, int maxZ, int witnesses) {
         this.minX = minX;
         this.minZ = minZ;
         this.maxX = maxX;
         this.maxZ = maxZ;
         this.witnesses = witnesses;
      }

      int width() {
         return this.maxX - this.minX + 1;
      }

      int height() {
         return this.maxZ - this.minZ + 1;
      }
   }
}
