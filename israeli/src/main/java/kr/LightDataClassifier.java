/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_6606
 */
package kr;

import java.util.BitSet;
import java.util.List;
import kr.ChunkLightSnapshot;
import kr.LightSectionStatus;
import kr.NibbleSummary;
import net.minecraft.class_6606;

public final class LightDataClassifier {
    private LightDataClassifier() {
    }

    public static LightSectionStatus classifyPayload(byte[] nibbles) {
        if (nibbles != null && nibbles.length == 2048) {
            boolean allZero = true;
            boolean allFf = true;
            for (byte b : nibbles) {
                if (b != 0) {
                    allZero = false;
                }
                if (b != -1) {
                    allFf = false;
                }
                if (allZero || allFf) continue;
                return LightSectionStatus.NORMAL;
            }
            if (allZero) {
                return LightSectionStatus.ZEROED_PRESENT;
            }
            return allFf ? LightSectionStatus.UNIFORM_MAX : LightSectionStatus.NORMAL;
        }
        return LightSectionStatus.UNKNOWN;
    }

    public static void apply(class_6606 data, ChunkLightSnapshot snap, long nowNanos) {
        LightDataClassifier.applyTrack(data.method_38608(), data.method_38609(), data.method_38610(), snap.block, snap.blockValues, snap.blockUpdatedNanos, nowNanos);
        LightDataClassifier.applyTrack(data.method_38601(), data.method_38604(), data.method_38606(), snap.sky, snap.skyValues, snap.skyUpdatedNanos, nowNanos);
    }

    private static void applyTrack(BitSet inited, BitSet uninited, List<byte[]> nibbleList, LightSectionStatus[] out, NibbleSummary[] summaries, long[] updatedNanos, long nowNanos) {
        int payloadIdx = 0;
        int n = out.length;
        for (int i = 0; i < n; ++i) {
            if (inited.get(i)) {
                byte[] nibbles = payloadIdx < nibbleList.size() ? nibbleList.get(payloadIdx) : null;
                ++payloadIdx;
                out[i] = LightDataClassifier.classifyPayload(nibbles);
                if (summaries != null) {
                    summaries[i] = NibbleSummary.fromPayload(nibbles);
                }
                updatedNanos[i] = nowNanos;
                continue;
            }
            if (!uninited.get(i)) continue;
            out[i] = LightSectionStatus.EMPTY_MASK;
            if (summaries != null) {
                summaries[i] = NibbleSummary.emptyMask();
            }
            updatedNanos[i] = nowNanos;
        }
    }
}

