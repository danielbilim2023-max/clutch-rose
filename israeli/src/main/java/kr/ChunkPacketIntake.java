/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_6606
 */
package kr;

import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.class_6606;

public final class ChunkPacketIntake {
    public static final ConcurrentLinkedQueue<PendingLight> QUEUE = new ConcurrentLinkedQueue();

    private ChunkPacketIntake() {
    }

    public static void offer(int chunkX, int chunkZ, class_6606 data) {
        if (data == null) {
            return;
        }
        QUEUE.offer(new PendingLight(chunkX, chunkZ, data, System.nanoTime()));
    }

    public record PendingLight(int chunkX, int chunkZ, class_6606 data, long arrivalNanos) {
    }
}

