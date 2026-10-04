/*
 * Decompiled with CFR 0.152.
 */
package kr;

import java.util.Arrays;
import kr.LightSectionStatus;
import kr.NibbleSummary;

public final class ChunkLightSnapshot {
    public final int chunkX;
    public final int chunkZ;
    public final int sectionCount;
    public final int bottomSectionY;
    public final LightSectionStatus[] block;
    public final LightSectionStatus[] sky;
    public final NibbleSummary[] blockValues;
    public final NibbleSummary[] skyValues;
    public final long[] blockUpdatedNanos;
    public final long[] skyUpdatedNanos;

    public ChunkLightSnapshot(int chunkX, int chunkZ, int sectionCount, int bottomSectionY) {
        this.chunkX = chunkX;
        this.chunkZ = chunkZ;
        this.sectionCount = sectionCount;
        this.bottomSectionY = bottomSectionY;
        int n = sectionCount + 2;
        this.block = new LightSectionStatus[n];
        this.sky = new LightSectionStatus[n];
        this.blockValues = new NibbleSummary[n];
        this.skyValues = new NibbleSummary[n];
        this.blockUpdatedNanos = new long[n];
        this.skyUpdatedNanos = new long[n];
        Arrays.fill((Object[])this.block, (Object)LightSectionStatus.UNKNOWN);
        Arrays.fill((Object[])this.sky, (Object)LightSectionStatus.UNKNOWN);
    }
}

