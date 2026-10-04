/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap
 *  net.minecraft.class_1923
 *  net.minecraft.class_638
 */
package kr;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kr.ActivityInspector;
import kr.ChunkLightSnapshot;
import kr.ChunkPacketIntake;
import kr.ChunkScanner;
import kr.KryptonClient;
import kr.LightDataClassifier;
import kr.LightSectionStatus;
import kr.Module;
import kr.NibbleSummary;
import net.minecraft.class_1923;
import net.minecraft.class_638;

public final class ChunkLightCache {
    public static final Long2ObjectOpenHashMap<ChunkLightSnapshot> SNAPSHOTS = new Long2ObjectOpenHashMap();
    private static final Set<Long> ALERTED = ConcurrentHashMap.newKeySet();
    private static final Set<Long> ACTIVITY_ALERTED = ConcurrentHashMap.newKeySet();
    private static final Set<AlertKey> ALERTED_SECTIONS = ConcurrentHashMap.newKeySet();
    private static final int MAX_DRAIN_PER_TICK = 4096;
    private static Object lastWorld;

    private ChunkLightCache() {
    }

    public static boolean hasAlertedChunks() {
        return !ALERTED.isEmpty();
    }

    public static Set<Long> alertedChunks() {
        return ALERTED;
    }

    public static void resetBaseline() {
        ALERTED.clear();
        ACTIVITY_ALERTED.clear();
        ALERTED_SECTIONS.clear();
    }

    public static boolean isActivityAlerted(long chunkKey) {
        return ACTIVITY_ALERTED.contains(chunkKey);
    }

    public static void tick(class_638 world) {
        ChunkPacketIntake.PendingLight pending;
        if (world != lastWorld) {
            SNAPSHOTS.clear();
            ALERTED.clear();
            ACTIVITY_ALERTED.clear();
            ALERTED_SECTIONS.clear();
            ChunkPacketIntake.QUEUE.clear();
            lastWorld = world;
        }
        if (world == null) {
            return;
        }
        int sectionCount = world.method_32890();
        int bottomSectionY = world.method_32891();
        int drained = 0;
        while ((pending = ChunkPacketIntake.QUEUE.poll()) != null) {
            ChunkLightCache.ingest(pending, sectionCount, bottomSectionY);
            if (++drained < 4096) continue;
            break;
        }
    }

    private static void ingest(ChunkPacketIntake.PendingLight p, int sectionCount, int bottomSectionY) {
        long key = class_1923.method_8331((int)p.chunkX(), (int)p.chunkZ());
        ChunkLightSnapshot snap = (ChunkLightSnapshot)SNAPSHOTS.get(key);
        if (snap == null || snap.sectionCount != sectionCount || snap.bottomSectionY != bottomSectionY) {
            snap = new ChunkLightSnapshot(p.chunkX(), p.chunkZ(), sectionCount, bottomSectionY);
            SNAPSHOTS.put(key, (Object)snap);
        }
        try {
            LightDataClassifier.apply(p.data(), snap, p.arrivalNanos());
        }
        catch (Throwable t2) {
            System.err.println("[Krypton] ChunkScanner light classifier crashed on chunk " + p.chunkX() + "," + p.chunkZ() + ": " + String.valueOf(t2));
            return;
        }
        ChunkLightCache.maybeAlert(p.chunkX(), p.chunkZ(), key, snap, p.arrivalNanos());
        ChunkLightCache.maybeAlertActivity(p.chunkX(), p.chunkZ(), key, snap);
    }

    private static void maybeAlertActivity(int cx, int cz2, long key, ChunkLightSnapshot snap) {
        ActivityInspector inspector;
        Module mod;
        if (ACTIVITY_ALERTED.contains(key)) {
            return;
        }
        try {
            mod = KryptonClient.euq.xp().is(ActivityInspector.class);
        }
        catch (Throwable ignored) {
            return;
        }
        if (!(mod instanceof ActivityInspector) || !(inspector = (ActivityInspector)mod).isEnabled()) {
            return;
        }
        int last = snap.sectionCount + 1;
        for (int i = 1; i < last; ++i) {
            int sectionTopY = (snap.bottomSectionY + i - 1) * 16 + 15;
            int sectionBottomY = (snap.bottomSectionY + i - 1) * 16;
            if (sectionTopY < -64 || sectionBottomY > 184 || sectionTopY >= 62 || snap.sky[i] != LightSectionStatus.ZEROED_PRESENT) continue;
            ACTIVITY_ALERTED.add(key);
            inspector.onChunkSpotted(cx, cz2);
            return;
        }
    }

    private static void maybeAlert(int cx, int cz2, long key, ChunkLightSnapshot snap, long arrivalNanos) {
        ChunkScanner scanner;
        Module mod;
        try {
            mod = KryptonClient.euq.xp().is(ChunkScanner.class);
        }
        catch (Throwable ignored) {
            return;
        }
        if (!(mod instanceof ChunkScanner) || !(scanner = (ChunkScanner)mod).isEnabled()) {
            return;
        }
        int n = snap.sectionCount + 1;
        for (int i = 1; i < n; ++i) {
            int baseY = (snap.bottomSectionY + i - 1) * 16;
            if (baseY >= 1) continue;
            if (snap.skyUpdatedNanos[i] == arrivalNanos) {
                ChunkLightCache.inspectTrack(LightTrack.SKY, cx, cz2, key, baseY, snap.sky[i], snap.skyValues[i]);
            }
            if (snap.blockUpdatedNanos[i] != arrivalNanos) continue;
            ChunkLightCache.inspectTrack(LightTrack.BLOCK, cx, cz2, key, baseY, snap.block[i], snap.blockValues[i]);
        }
    }

    private static void inspectTrack(LightTrack track, int cx, int cz2, long key, int baseY, LightSectionStatus status, NibbleSummary summary) {
        if (summary != null && status != LightSectionStatus.UNKNOWN && status != LightSectionStatus.MISSING && status != LightSectionStatus.EMPTY_MASK && status != LightSectionStatus.NORMAL && ALERTED_SECTIONS.add(new AlertKey(key, baseY, track)) && ALERTED.add(key)) {
            ChunkScanner.onChunkFound(cx, cz2);
        }
    }

    private static enum LightTrack {
        SKY,
        BLOCK;

    }

    private record AlertKey(long chunkKey, int sectionY, LightTrack track) {
    }
}

