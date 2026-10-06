package dev.clutch.utils.light;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import java.util.Arrays;
import java.util.StringJoiner;

@Environment(EnvType.CLIENT)
public final class NibbleSummary {
   private final Kind kind;
   private final int payloadLength;
   private final int[] counts;

   private NibbleSummary(Kind kind, int payloadLength, int[] counts) {
      this.kind = kind;
      this.payloadLength = payloadLength;
      this.counts = counts;
   }

   public static NibbleSummary fromPayload(byte[] payload) {
      if (payload != null && payload.length == 2048) {
         int[] counts = new int[16];
         for (byte packed : payload) {
            int unsigned = packed & 0xFF;
            counts[unsigned & 0xF]++;
            counts[(unsigned >>> 4) & 0xF]++;
         }
         return new NibbleSummary(Kind.PAYLOAD, payload.length, counts);
      }
      return new NibbleSummary(Kind.INVALID, payload == null ? -1 : payload.length, new int[16]);
   }

   public static NibbleSummary emptyMask() {
      return new NibbleSummary(Kind.EMPTY_MASK, 0, new int[16]);
   }

   public String describe() {
      if (this.kind == Kind.EMPTY_MASK) {
         return "EMPTY_MASK (no nibble payload)";
      }
      if (this.kind == Kind.INVALID) {
         return this.payloadLength < 0 ? "INVALID (missing nibble payload)" : "INVALID (payload bytes=" + this.payloadLength + ", expected=2048)";
      }
      StringJoiner values = new StringJoiner(", ", "{", "}");
      for (int value = 0; value < this.counts.length; ++value) {
         if (this.counts[value] <= 0) continue;
         values.add(value + "=" + this.counts[value]);
      }
      return "values=" + values + " (4096 nibbles)";
   }

   @Override
   public boolean equals(Object other) {
      if (this == other) {
         return true;
      }
      if (!(other instanceof NibbleSummary)) {
         return false;
      }
      NibbleSummary that = (NibbleSummary) other;
      return this.kind == that.kind && this.payloadLength == that.payloadLength && Arrays.equals(this.counts, that.counts);
   }

   @Override
   public int hashCode() {
      int result = this.kind.hashCode();
      result = 31 * result + this.payloadLength;
      return 31 * result + Arrays.hashCode(this.counts);
   }

   private enum Kind {
      PAYLOAD,
      EMPTY_MASK,
      INVALID
   }
}
