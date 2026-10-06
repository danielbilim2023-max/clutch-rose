package dev.clutch.utils.light;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.network.packet.s2c.play.LightData;
import java.util.BitSet;
import java.util.List;

@Environment(EnvType.CLIENT)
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
            if (!allZero && !allFf) {
               return LightSectionStatus.NORMAL;
            }
         }
         if (allZero) {
            return LightSectionStatus.ZEROED_PRESENT;
         }
         return allFf ? LightSectionStatus.UNIFORM_MAX : LightSectionStatus.NORMAL;
      }
      return LightSectionStatus.UNKNOWN;
   }

   public static void apply(LightData data, ChunkLightSnapshot snap, long nowNanos) {
      applyTrack(data.getInitedBlock(), data.getUninitedBlock(), data.getBlockNibbles(),
         snap.block, snap.blockValues, snap.blockUpdatedNanos, nowNanos);
      applyTrack(data.getInitedSky(), data.getUninitedSky(), data.getSkyNibbles(),
         snap.sky, snap.skyValues, snap.skyUpdatedNanos, nowNanos);
   }

   private static void applyTrack(BitSet inited, BitSet uninited, List<byte[]> nibbleList,
         LightSectionStatus[] out, NibbleSummary[] summaries, long[] updatedNanos, long nowNanos) {
      int payloadIdx = 0;
      int n = out.length;
      for (int i = 0; i < n; ++i) {
         if (inited.get(i)) {
            byte[] nibbles = payloadIdx < nibbleList.size() ? nibbleList.get(payloadIdx) : null;
            ++payloadIdx;
            out[i] = classifyPayload(nibbles);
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
