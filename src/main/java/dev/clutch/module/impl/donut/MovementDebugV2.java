package dev.clutch.module.impl.player;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventStep;
import dev.clutch.event.impl.EventSync;
import dev.clutch.event.impl.EventTick;
import dev.clutch.event.impl.EventTrace;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.SliderSetting;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.network.packet.s2c.play.ChunkDataS2CPacket;
import net.minecraft.network.packet.s2c.play.LightUpdateS2CPacket;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.network.packet.s2c.play.BlockBreakingProgressS2CPacket;
import net.minecraft.network.packet.s2c.play.BlockEventS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ExplosionS2CPacket;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import dev.clutch.module.impl.misc.ActivityInspector;
import org.joml.Matrix4f;
import dev.clutch.module.impl.render.Optimization;
import dev.clutch.utils.light.ChunkLightCache;
import dev.clutch.utils.light.ChunkLightSnapshot;
import dev.clutch.utils.light.ChunkPacketIntake;
import dev.clutch.utils.light.LightSectionStatus;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@ModuleAnnotation(
   name = "Movement Debug V2",
   category = Category.PLAYER,
   desc = "Scores nearby world activity and marks likely points of interest"
)
@Environment(EnvType.CLIENT)
public final class MovementDebugV2 extends Module {
   private static final Logger LOGGER = LoggerFactory.getLogger("client/MovementDebugV2");
   private static final int MAX_TRACKED_POINTS = 512;
   private static final int MAX_PENDING_SIGNALS = 4096;
   private static final int MAX_MARKERS = 128;
   private static final long HALF_LIFE_NANOS = 18_000_000_000L;
   private static final long EVIDENCE_WINDOW_NANOS = 12_000_000_000L;
   private static final long SIGNAL_COOLDOWN_NANOS = 450_000_000L;
   private static final long RETENTION_NANOS = 75_000_000_000L;

   private static RenderPipeline markerPipeline;
   private static RenderLayer markerLayer;
   private static RenderLayer markerUnderlayLayer;

   public final SliderSetting sensitivity = new SliderSetting(this, "Sensitivity", 55.0F, 0.0F, 100.0F, 1.0F);

   private final ConcurrentLinkedQueue<Signal> pendingSignals = new ConcurrentLinkedQueue<>();
   private final AtomicInteger pendingCount = new AtomicInteger();
   private final Map<BlockPos, ChunkActivity> activity = new HashMap<>();
   private final Set<Long> lightCandidateChunks = ConcurrentHashMap.newKeySet();
   private final BufferAllocator allocator = new BufferAllocator(131072);
   private final BufferAllocator underlayAllocator = new BufferAllocator(65536);
   private long worldKey;
   private long lastRenderStatusLogMs;
   private long lastRenderErrorLogMs;
   private static volatile long lastSignalLogNanos;
   private static volatile boolean pipelineReadyLogged;

   @Override
   protected void onEnable() {
      clearState();
      this.worldKey = EventItemUse.world == null ? 0L : EventItemUse.world.getRegistryKey().getValue().hashCode();
      super.onEnable();
   }

   @EventTarget
   public void onPacket(EventStep event) {
      if (event.isSend() || EventItemUse.world == null || EventItemUse.player == null) return;

      Object packet = event.getPacket();
      if (!isActivityInspectorEnabled()) {
         if (packet instanceof ChunkDataS2CPacket chunk) {
            ChunkPacketIntake.offer(chunk.getChunkX(), chunk.getChunkZ(), chunk.getLightData());
         } else if (packet instanceof LightUpdateS2CPacket light) {
            ChunkPacketIntake.offer(light.getChunkX(), light.getChunkZ(), light.getData());
         }
      }
      if (packet instanceof BlockBreakingProgressS2CPacket mining) {
         if (mining.getProgress() >= 0) {
            enqueue(mining.getPos(), SignalType.MINING);
         }
      } else if (packet instanceof BlockEventS2CPacket blockEvent) {
         enqueueBlockEvent(blockEvent);
      } else if (packet instanceof ChunkDeltaUpdateS2CPacket delta) {
         enqueueLocalizedUpdate(delta);
      } else if (packet instanceof ExplosionS2CPacket explosion) {
         enqueue(BlockPos.ofFloored(explosion.center()), SignalType.EXPLOSION);
      }
   }

   private void enqueueLocalizedUpdate(ChunkDeltaUpdateS2CPacket packet) {
      List<BlockPos> changed = new ArrayList<>();
      packet.visitUpdates((pos, state) -> {
         if (changed.size() < 128) changed.add(pos.toImmutable());
      });
      if (changed.size() < 4) return;

      int minX = Integer.MAX_VALUE;
      int minY = Integer.MAX_VALUE;
      int minZ = Integer.MAX_VALUE;
      int maxX = Integer.MIN_VALUE;
      int maxY = Integer.MIN_VALUE;
      int maxZ = Integer.MIN_VALUE;
      for (BlockPos pos : changed) {
         minX = Math.min(minX, pos.getX());
         minY = Math.min(minY, pos.getY());
         minZ = Math.min(minZ, pos.getZ());
         maxX = Math.max(maxX, pos.getX());
         maxY = Math.max(maxY, pos.getY());
         maxZ = Math.max(maxZ, pos.getZ());
      }
      if (maxX - minX > 8 || maxY - minY > 6 || maxZ - minZ > 8) return;
      for (BlockPos pos : changed) enqueue(pos, SignalType.MULTI_BLOCK);
   }

   private void enqueueBlockEvent(BlockEventS2CPacket packet) {
      String blockId = net.minecraft.registry.Registries.BLOCK.getId(packet.getBlock()).getPath();
      int type = packet.getType();
      if (blockId.equals("chest") || blockId.equals("trapped_chest") || blockId.equals("ender_chest")) {
         if (type == 1) enqueue(packet.getPos(), SignalType.CONTAINER);
      } else if (blockId.equals("piston") || blockId.equals("sticky_piston")) {
         enqueue(packet.getPos(), SignalType.MECHANISM);
      }
   }

   private void enqueue(BlockPos pos, SignalType type) {
      if (pos == null) return;
      BlockPos point = pos.toImmutable();
      int chunkX = point.getX() >> 4;
      int chunkZ = point.getZ() >> 4;
      int count = this.pendingCount.incrementAndGet();
      if (count > MAX_PENDING_SIGNALS) {
         this.pendingCount.decrementAndGet();
         LOGGER.warn("[MovementDebugV2] SIGNAL_DROPPED reason=queue_full type={} block={},{},{}",
            type, point.getX(), point.getY(), point.getZ());
         return;
      }
      this.pendingSignals.offer(new Signal(point, type));
      logSignal(type, point, count);
   }

   private static synchronized void logSignal(SignalType type, BlockPos pos, int queued) {
      long now = System.nanoTime();
      if (now - lastSignalLogNanos < 1_000_000_000L) return;
      lastSignalLogNanos = now;
      LOGGER.info("[MovementDebugV2] SIGNAL_RECEIVED type={} block={},{},{} queued={}", type,
         pos.getX(), pos.getY(), pos.getZ(), queued);
   }

   @EventTarget
   public void onTick(EventTick event) {
      if (EventItemUse.world == null || EventItemUse.player == null) {
         clearState();
         return;
      }

      long currentWorld = EventItemUse.world.getRegistryKey().getValue().hashCode();
      if (this.worldKey != currentWorld) {
         clearState();
         this.worldKey = currentWorld;
      }

      if (!isActivityInspectorEnabled()) {
         ChunkLightCache.tick(EventItemUse.world);
      }
      this.collectLightCandidates();

      long now = System.nanoTime();
      Signal signal;
      while ((signal = this.pendingSignals.poll()) != null) {
         this.pendingCount.decrementAndGet();
         BlockPos key = signal.pos;
         ChunkActivity chunk = this.activity.get(key);
         if (chunk == null) {
            if (this.activity.size() >= MAX_TRACKED_POINTS) {
               removeWeakest();
            }
            chunk = new ChunkActivity(now);
            this.activity.put(key, chunk);
         }
         chunk.add(signal.type, now);
      }

      this.activity.entrySet().removeIf(entry -> {
         ChunkActivity chunk = entry.getValue();
         chunk.decay(now);
         return now - chunk.lastSeen > RETENTION_NANOS || chunk.evidence < 0.12;
      });
   }

   private void removeWeakest() {
      Map.Entry<BlockPos, ChunkActivity> weakest = this.activity.entrySet().stream()
         .min(Comparator.comparingDouble(entry -> entry.getValue().evidence))
         .orElse(null);
      if (weakest != null) this.activity.remove(weakest.getKey());
   }

   @EventTarget
   public void onWorldSync(EventSync event) {
      clearState();
      this.worldKey = EventItemUse.world == null ? 0L : EventItemUse.world.getRegistryKey().getValue().hashCode();
   }

   private void clearState() {
      while (this.pendingSignals.poll() != null) this.pendingCount.decrementAndGet();
      this.activity.clear();
      this.lightCandidateChunks.clear();
   }

   private static boolean isActivityInspectorEnabled() {
      ActivityInspector inspector = ActivityInspector.getInstance();
      return inspector != null && inspector.isEnabled();
   }

   private void collectLightCandidates() {
      if (EventItemUse.player == null || EventItemUse.world == null) return;
      ActivityInspector inspector = ActivityInspector.getInstance();
      int minY = inspector == null ? -64 : inspector.getAlertMinY();
      int maxY = inspector == null ? 62 : inspector.getAlertMaxY();
      int minSections = inspector == null ? 1 : inspector.getMinSections();
      ChunkPos center = EventItemUse.player.getChunkPos();
      Set<Long> current = new HashSet<>();
      for (int cx = center.x - 16; cx <= center.x + 16; cx++) {
         for (int cz = center.z - 16; cz <= center.z + 16; cz++) {
            long key = ChunkPos.toLong(cx, cz);
            ChunkLightSnapshot snapshot = ChunkLightCache.SNAPSHOTS.get(key);
            if (snapshot == null || countBaseSignalSections(snapshot, minY, maxY) < minSections) continue;
            current.add(key);
            if (this.lightCandidateChunks.add(key)) {
               enqueue(new BlockPos((cx << 4) + 8, 64, (cz << 4) + 8), SignalType.BASE_LIGHT);
               LOGGER.info("[MovementDebugV2] BASE_LIGHT_CANDIDATE chunk={},{} anomalousSections={} confirmed={}",
                  cx, cz, countBaseSignalSections(snapshot, minY, maxY), ChunkLightCache.isActivityAlerted(key));
            }
         }
      }
      this.lightCandidateChunks.retainAll(current);
   }

   private static int countBaseSignalSections(ChunkLightSnapshot snapshot, int minY, int maxY) {
      int anomalous = 0;
      for (int i = 1; i <= snapshot.sectionCount; i++) {
         int sectionBottomY = (snapshot.bottomSectionY + i - 1) * 16;
         int sectionTopY = sectionBottomY + 15;
         if (sectionTopY < -64 || sectionBottomY > 184 || sectionTopY < minY || sectionTopY >= maxY) continue;
         if (snapshot.sky[i] == LightSectionStatus.ZEROED_PRESENT) anomalous++;
      }
      return anomalous;
   }

   @Override
   protected void onDisable() {
      clearState();
      super.onDisable();
   }

   @EventTarget
   public void onRender3D(EventTrace event) {
      if (EventItemUse.world == null || EventItemUse.player == null) return;
      if (EventItemUse.gameRenderer == null || EventItemUse.gameRenderer.getCamera() == null) return;

      long statusNow = System.currentTimeMillis();
      boolean logStatus = statusNow - this.lastRenderStatusLogMs >= 5_000L;
      ChunkPos playerChunk = EventItemUse.player.getChunkPos();
      if (this.activity.isEmpty() && !hasNearbyLightCandidate(playerChunk)) {
         if (logStatus) {
            this.lastRenderStatusLogMs = statusNow;
            LOGGER.info("[MovementDebugV2] RENDER status=no_activity pendingSignals={} worldReady=true playerReady=true",
               this.pendingCount.get());
         }
         return;
      }

      try {
         ensureMarkerLayer();
      } catch (RuntimeException error) {
         this.logRenderError("pipeline_init_failed", error);
         return;
      }
      MatrixStack matrices = event.getMatrixStack();
      Matrix4f matrix = matrices.peek().getPositionMatrix();
      Vec3d camera = EventItemUse.gameRenderer.getCamera().getCameraPos();
      Frustum frustum = null;
      try {
         if (Optimization.optFrustum) frustum = Optimization.buildFrustum();
      } catch (Exception ignored) {
      }

      double threshold = 0.6 + (100.0 - this.sensitivity.getValue()) * 0.012;
      Immediate immediate = VertexConsumerProvider.immediate(this.allocator);
      Immediate underlayImmediate = VertexConsumerProvider.immediate(this.underlayAllocator);
      VertexConsumer consumer = immediate.getBuffer(markerLayer);
      VertexConsumer underlay = underlayImmediate.getBuffer(markerUnderlayLayer);
      float phase = (System.nanoTime() % 4_000_000_000L) / 4_000_000_000.0F;
      long now = System.nanoTime();
      List<Map.Entry<BlockPos, ChunkActivity>> candidates = new ArrayList<>(this.activity.entrySet());
      candidates.sort((a, b) -> Double.compare(b.getValue().effectiveEvidence(), a.getValue().effectiveEvidence()));
      int rendered = 0;
      int qualified = 0;
      int unloaded = 0;
      int frustumCulled = 0;

      for (Map.Entry<BlockPos, ChunkActivity> entry : candidates) {
         BlockPos pos = entry.getKey();
         ChunkActivity score = entry.getValue();
         double normalized = score.effectiveEvidence() / threshold;
         if (normalized < 1.0 || rendered >= MAX_MARKERS) continue;
         qualified++;
         if (!score.loggedMarker) {
            score.loggedMarker = true;
            LOGGER.info("[MovementDebugV2] MARKER_FOUND block={},{},{} score={} threshold={}",
               pos.getX(), pos.getY(), pos.getZ(),
               String.format(java.util.Locale.ROOT, "%.2f", score.effectiveEvidence()),
               String.format(java.util.Locale.ROOT, "%.2f", threshold));
         }
         int chunkX = pos.getX() >> 4;
         int chunkZ = pos.getZ() >> 4;
         if (Math.abs(chunkX - playerChunk.x) > 24 || Math.abs(chunkZ - playerChunk.z) > 24) continue;

         int x = pos.getX();
         int y = pos.getY();
         int z = pos.getZ();
         if (!EventItemUse.world.getChunkManager().isChunkLoaded(chunkX, chunkZ)) {
            unloaded++;
            continue;
         }

         Box bounds = new Box(x, y, z, x + 1.0, y + 1.0, z + 1.0);
         if (frustum != null && !frustum.isVisible(bounds)) {
            frustumCulled++;
            continue;
         }

         float x0 = (float)(x - camera.x);
         float x1 = x0 + 1.0F;
         float y0 = (float)(y - camera.y);
         float y1 = y0 + 1.0F;
         float z0 = (float)(z - camera.z);
         float z1 = z0 + 1.0F;
         float confidence = (float)Math.max(0.0, Math.min(1.0, normalized - 1.0));
         float ageFade = (float)Math.max(0.25, Math.min(1.0, 1.0 - (now - score.lastSeen) / (double)RETENTION_NANOS));
         int alpha = Math.round((140.0F + confidence * 60.0F) * ageFade);
         int seed = (int)(mix64(pos.asLong()) & 255L);
         int red = Math.round(phase * 255.0F);

         emitAespirahBox(underlay, matrix, x0, y0, z0, x1, y1, z1, 180, 100, 255, alpha);
         emitAnimatedBox(consumer, matrix, x0, y0, z0, x1, y1, z1,
            red, Math.round(confidence * 255.0F), seed, alpha);
         rendered++;
      }
      int lightPlates = renderLightCandidates(underlay, consumer, matrix, camera, playerChunk, phase,
         isActivityInspectorEnabled());
      try {
      underlayImmediate.draw(markerUnderlayLayer);
         immediate.draw(markerLayer);
      } catch (RuntimeException error) {
         this.logRenderError("draw_failed markers=" + rendered + " qualified=" + qualified, error);
         return;
      }
      if (logStatus) {
         this.lastRenderStatusLogMs = statusNow;
         double topScore = candidates.isEmpty() ? 0.0 : candidates.get(0).getValue().effectiveEvidence();
      LOGGER.info("[MovementDebugV2] RENDER status=ok trackedPoints={} topScore={} threshold={} qualifiedPoints={} unloaded={} frustumCulled={} drawnSquares={}",
            this.activity.size(), String.format(java.util.Locale.ROOT, "%.2f", topScore),
            String.format(java.util.Locale.ROOT, "%.2f", threshold), qualified, unloaded, frustumCulled, rendered + lightPlates);
      }
   }

   private static boolean hasNearbyLightCandidate(ChunkPos center) {
      ActivityInspector inspector = ActivityInspector.getInstance();
      int minY = inspector == null ? -64 : inspector.getAlertMinY();
      int maxY = inspector == null ? 62 : inspector.getAlertMaxY();
      int minSections = inspector == null ? 1 : inspector.getMinSections();
      for (int cx = center.x - 16; cx <= center.x + 16; cx++) {
         for (int cz = center.z - 16; cz <= center.z + 16; cz++) {
            ChunkLightSnapshot snapshot = ChunkLightCache.SNAPSHOTS.get(ChunkPos.toLong(cx, cz));
            if (snapshot != null && countBaseSignalSections(snapshot, minY, maxY) >= minSections) return true;
         }
      }
      return false;
   }

   private static int renderLightCandidates(VertexConsumer underlay, VertexConsumer animated,
         Matrix4f matrix, Vec3d camera, ChunkPos center, float phase, boolean inspectorEnabled) {
      ActivityInspector inspector = ActivityInspector.getInstance();
      int minY = inspector == null ? -64 : inspector.getAlertMinY();
      int maxY = inspector == null ? 62 : inspector.getAlertMaxY();
      int minSections = inspector == null ? 1 : inspector.getMinSections();
      int rendered = 0;
      for (int cx = center.x - 16; cx <= center.x + 16; cx++) {
         for (int cz = center.z - 16; cz <= center.z + 16; cz++) {
            long key = ChunkPos.toLong(cx, cz);
            ChunkLightSnapshot snapshot = ChunkLightCache.SNAPSHOTS.get(key);
            if (snapshot == null || countBaseSignalSections(snapshot, minY, maxY) < minSections) continue;
            boolean confirmed = inspectorEnabled && ChunkLightCache.isActivityAlerted(key);
            int alpha = confirmed ? 96 : 34;
            float x0 = (float) ((cx << 4) - camera.x);
            float y0 = (float) (64.0 - camera.y);
            float z0 = (float) ((cz << 4) - camera.z);
            emitAespirahBox(underlay, matrix, x0, y0, z0, x0 + 16.0F, y0 + 1.0F, z0 + 16.0F,
               255, 40, 40, alpha);
            emitAnimatedBox(animated, matrix, x0, y0, z0, x0 + 16.0F, y0 + 1.0F, z0 + 16.0F,
               Math.round(phase * 255.0F), 40, (cx * 31 + cz) & 255, alpha);
            rendered++;
         }
      }
      return rendered;
   }

   private void logRenderError(String status, RuntimeException error) {
      long now = System.currentTimeMillis();
      if (now - this.lastRenderErrorLogMs < 5_000L) return;
      this.lastRenderErrorLogMs = now;
      LOGGER.error("[MovementDebugV2] RENDER status={}", status, error);
   }

   private static void emitAespirahBox(VertexConsumer out, Matrix4f matrix,
                                       float x0, float y0, float z0, float x1, float y1, float z1,
                                       int red, int green, int blue, int alpha) {
      out.vertex(matrix, x0, y0, z0).color(red, green, blue, alpha);
      out.vertex(matrix, x1, y0, z0).color(red, green, blue, alpha);
      out.vertex(matrix, x1, y0, z1).color(red, green, blue, alpha);
      out.vertex(matrix, x0, y0, z1).color(red, green, blue, alpha);
      out.vertex(matrix, x0, y1, z0).color(red, green, blue, alpha);
      out.vertex(matrix, x0, y1, z1).color(red, green, blue, alpha);
      out.vertex(matrix, x1, y1, z1).color(red, green, blue, alpha);
      out.vertex(matrix, x1, y1, z0).color(red, green, blue, alpha);
      out.vertex(matrix, x0, y0, z0).color(red, green, blue, alpha);
      out.vertex(matrix, x0, y1, z0).color(red, green, blue, alpha);
      out.vertex(matrix, x1, y1, z0).color(red, green, blue, alpha);
      out.vertex(matrix, x1, y0, z0).color(red, green, blue, alpha);
      out.vertex(matrix, x0, y0, z1).color(red, green, blue, alpha);
      out.vertex(matrix, x1, y0, z1).color(red, green, blue, alpha);
      out.vertex(matrix, x1, y1, z1).color(red, green, blue, alpha);
      out.vertex(matrix, x0, y1, z1).color(red, green, blue, alpha);
      out.vertex(matrix, x0, y0, z0).color(red, green, blue, alpha);
      out.vertex(matrix, x0, y0, z1).color(red, green, blue, alpha);
      out.vertex(matrix, x0, y1, z1).color(red, green, blue, alpha);
      out.vertex(matrix, x0, y1, z0).color(red, green, blue, alpha);
      out.vertex(matrix, x1, y0, z0).color(red, green, blue, alpha);
      out.vertex(matrix, x1, y1, z0).color(red, green, blue, alpha);
      out.vertex(matrix, x1, y1, z1).color(red, green, blue, alpha);
      out.vertex(matrix, x1, y0, z1).color(red, green, blue, alpha);
   }

   private static void emitAnimatedBox(VertexConsumer out, Matrix4f m,
                                       float x0, float y0, float z0, float x1, float y1, float z1,
                                       int phase, int confidence, int seed, int alpha) {
      emitAnimatedFace(out, m, x0, y0, z0, x1, y0, z0, x1, y0, z1, x0, y0, z1, phase, confidence, seed, alpha);
      emitAnimatedFace(out, m, x0, y1, z0, x0, y1, z1, x1, y1, z1, x1, y1, z0, phase, confidence, seed, alpha);
      emitAnimatedFace(out, m, x0, y0, z0, x0, y1, z0, x1, y1, z0, x1, y0, z0, phase, confidence, seed, alpha);
      emitAnimatedFace(out, m, x0, y0, z1, x1, y0, z1, x1, y1, z1, x0, y1, z1, phase, confidence, seed, alpha);
      emitAnimatedFace(out, m, x0, y0, z0, x0, y0, z1, x0, y1, z1, x0, y1, z0, phase, confidence, seed, alpha);
      emitAnimatedFace(out, m, x1, y0, z0, x1, y1, z0, x1, y1, z1, x1, y0, z1, phase, confidence, seed, alpha);
   }

   private static void emitAnimatedFace(VertexConsumer out, Matrix4f m,
                                        float ax, float ay, float az, float bx, float by, float bz,
                                        float cx, float cy, float cz, float dx, float dy, float dz,
                                        int phase, int confidence, int seed, int alpha) {
      out.vertex(m, ax, ay, az).texture(0.0F, 0.0F).color(phase, confidence, seed, alpha);
      out.vertex(m, bx, by, bz).texture(1.0F, 0.0F).color(phase, confidence, seed, alpha);
      out.vertex(m, cx, cy, cz).texture(1.0F, 1.0F).color(phase, confidence, seed, alpha);
      out.vertex(m, dx, dy, dz).texture(0.0F, 1.0F).color(phase, confidence, seed, alpha);
   }

   private static synchronized void ensureMarkerLayer() {
      if (markerLayer != null) return;
      markerUnderlayLayer = RenderLayers.debugFilledBox();
      Identifier shader = Identifier.of("client", "core/movement_debug_v2");
      markerPipeline = RenderPipelines.register(
         RenderPipeline.builder(new Snippet[]{RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET})
            .withLocation(Identifier.of("client", "pipeline/movement_debug_v2"))
            .withVertexShader(shader)
            .withFragmentShader(shader)
            .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withDepthWrite(false)
            .withCull(false)
            .build()
      );
      markerLayer = RenderLayer.of("movement_debug_v2", RenderSetup.builder(markerPipeline).expectedBufferSize(4096).build());
      if (!pipelineReadyLogged) {
         pipelineReadyLogged = true;
         LOGGER.info("[MovementDebugV2] RENDER pipeline_ready underlay=minecraft:debug_filled_box shader=client:core/movement_debug_v2");
      }
   }

   private static long mix64(long value) {
      value = (value ^ (value >>> 30)) * 0xbf58476d1ce4e5b9L;
      value = (value ^ (value >>> 27)) * 0x94d049bb133111ebL;
      return value ^ (value >>> 31);
   }

   private record Signal(BlockPos pos, SignalType type) { }

   private enum SignalType {
      MINING(1.25),
      CONTAINER(3.6),
      MECHANISM(1.8),
      MULTI_BLOCK(1.25),
      EXPLOSION(1.0),
      BASE_LIGHT(2.0);

      private final double weight;
      SignalType(double weight) { this.weight = weight; }
   }

   private static final class ChunkActivity {
      private double evidence;
      private long lastSeen;
      private long lastDecay;
      private int signalMask;
      private boolean loggedMarker;
      private final long[] lastSignal = new long[SignalType.values().length];

      private ChunkActivity(long now) {
         this.lastSeen = now;
         this.lastDecay = now;
      }

      private void add(SignalType type, long now) {
         this.decay(now);
         int index = type.ordinal();
         if (now - this.lastSignal[index] < SIGNAL_COOLDOWN_NANOS) return;
         this.lastSignal[index] = now;
         this.signalMask |= 1 << index;
         this.evidence += type.weight;
         this.lastSeen = now;
      }

      private void decay(long now) {
         long elapsed = now - this.lastDecay;
         if (elapsed > 0L) this.evidence *= Math.exp(-0.6931471805599453 * elapsed / HALF_LIFE_NANOS);
         this.lastDecay = now;
         this.signalMask = 0;
         for (int i = 0; i < this.lastSignal.length; i++) {
            if (this.lastSignal[i] > 0L && now - this.lastSignal[i] <= EVIDENCE_WINDOW_NANOS) {
               this.signalMask |= 1 << i;
            }
         }
      }

      private double effectiveEvidence() {
         int independentSignals = Integer.bitCount(this.signalMask);
         return this.evidence * (1.0 + Math.max(0, independentSignals - 1) * 0.22);
      }
   }
}
