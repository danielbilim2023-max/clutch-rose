package dev.clutch.utils.light;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.ChunkPos;
import dev.clutch.module.impl.misc.ActivityInspector;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Environment(EnvType.CLIENT)
public final class ChunkLightCache {
   public static final Long2ObjectOpenHashMap<ChunkLightSnapshot> SNAPSHOTS = new Long2ObjectOpenHashMap<>();
   private static final Set<Long> ACTIVITY_ALERTED = ConcurrentHashMap.newKeySet();
   private static final ConcurrentHashMap<ChunkPos, Integer> CONFIRM_COUNTS = new ConcurrentHashMap<>();
   private static final int MAX_DRAIN_PER_TICK = 4096;
   private static Object lastWorld;

   private ChunkLightCache() {
   }

   public static void resetBaseline() {
      ACTIVITY_ALERTED.clear();
      CONFIRM_COUNTS.clear();
   }

   public static Set<Long> pendingCandidates() {
      Set<Long> out = new HashSet<>();
      for (ChunkPos pos : CONFIRM_COUNTS.keySet()) {
         long key = ChunkPos.toLong(pos.x, pos.z);
         if (!ACTIVITY_ALERTED.contains(key)) out.add(key);
      }
      return out;
   }

   public static void pruneConfirmations(int playerCx, int playerCz, int radius) {
      CONFIRM_COUNTS.keySet().removeIf(pos -> Math.max(Math.abs(pos.x - playerCx), Math.abs(pos.z - playerCz)) > radius);
   }

   public static boolean isActivityAlerted(long chunkKey) {
      return ACTIVITY_ALERTED.contains(chunkKey);
   }

   public static void tick(ClientWorld world) {
      ChunkPacketIntake.PendingLight pending;
      if (world != lastWorld) {
         SNAPSHOTS.clear();
         ACTIVITY_ALERTED.clear();
         CONFIRM_COUNTS.clear();
         ChunkPacketIntake.QUEUE.clear();
         lastWorld = world;
      }
      if (world == null) {
         return;
      }
      int sectionCount = world.countVerticalSections();
      int bottomSectionY = world.getBottomSectionCoord();
      int drained = 0;
      while ((pending = ChunkPacketIntake.QUEUE.poll()) != null) {
         ingest(pending, sectionCount, bottomSectionY);
         if (++drained < MAX_DRAIN_PER_TICK) continue;
         break;
      }
   }

   private static void ingest(ChunkPacketIntake.PendingLight p, int sectionCount, int bottomSectionY) {
      long key = ChunkPos.toLong(p.chunkX(), p.chunkZ());
      ChunkLightSnapshot snap = SNAPSHOTS.get(key);
      if (snap == null || snap.sectionCount != sectionCount || snap.bottomSectionY != bottomSectionY) {
         snap = new ChunkLightSnapshot(p.chunkX(), p.chunkZ(), sectionCount, bottomSectionY);
         SNAPSHOTS.put(key, snap);
      }
      try {
         LightDataClassifier.apply(p.data(), snap, p.arrivalNanos());
      } catch (Throwable t) {
         System.err.println("[Clutch] ActivityInspector light classifier crashed on chunk " + p.chunkX() + "," + p.chunkZ() + ": " + t);
         return;
      }
      maybeAlertActivity(p.chunkX(), p.chunkZ(), key, snap);
   }

   private static void maybeAlertActivity(int cx, int cz, long key, ChunkLightSnapshot snap) {
      if (ACTIVITY_ALERTED.contains(key)) {
         return;
      }
      ActivityInspector inspector;
      try {
         inspector = ActivityInspector.getInstance();
      } catch (Throwable ignored) {
         return;
      }
      if (inspector == null || !inspector.isEnabled()) {
         return;
      }
      ChunkPos pos = new ChunkPos(cx, cz);
      int minSections = inspector.getMinSections();
      int minY = inspector.getAlertMinY();
      int maxY = inspector.getAlertMaxY();
      int anomalous = 0;
      boolean torchSeen = false;
      int last = snap.sectionCount + 1;
      for (int i = 1; i < last; ++i) {
         int sectionTopY = (snap.bottomSectionY + i - 1) * 16 + 15;
         int sectionBottomY = (snap.bottomSectionY + i - 1) * 16;
         if (sectionTopY < -64 || sectionBottomY > 184 || sectionTopY < minY || sectionTopY >= maxY) continue;
         if (snap.sky[i] != LightSectionStatus.ZEROED_PRESENT) continue;
         anomalous++;
         if (snap.block[i] == LightSectionStatus.NORMAL) torchSeen = true;
      }
      if (anomalous < minSections) {
         CONFIRM_COUNTS.remove(pos);
         return;
      }
      if (inspector.isTorchConfirm() && !torchSeen) {
         CONFIRM_COUNTS.remove(pos);
         return;
      }
      if (inspector.isGrowthConfirm() && !inspector.isGrowthConfirmed(cx, cz)) {
         CONFIRM_COUNTS.remove(pos);
         return;
      }
      int seen = CONFIRM_COUNTS.merge(pos, 1, Integer::sum);
      if (seen < inspector.getConfirmations()) {
         return;
      }
      CONFIRM_COUNTS.remove(pos);
      ACTIVITY_ALERTED.add(key);
      inspector.onChunkSpotted(cx, cz, anomalous);
   }
}
