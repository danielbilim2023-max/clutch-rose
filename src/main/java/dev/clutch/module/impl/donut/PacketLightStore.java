package dev.clutch.module.impl.donut;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.network.packet.s2c.play.LightData;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.world.chunk.ChunkNibbleArray;

/**
 * Packet-sourced block-light map for {@link LightFinder}.
 *
 * <p>Instead of reading the client light engine, this keeps the raw block-light nibble arrays
 * exactly as the server sent them in {@link LightData} (from {@code LightUpdateS2CPacket} and
 * {@code ChunkDataS2CPacket}). Updates are merged per nibble with {@code max}, so a later
 * zeroed or darkened section from an anti-xray layer cannot erase a light leak that was already
 * observed. Sections at or above Y 0 are discarded; the finder only renders below Y 0.</p>
 */
@Environment(EnvType.CLIENT)
final class PacketLightStore {
   private final ConcurrentHashMap<Long, byte[]> sections = new ConcurrentHashMap<>();
   private final AtomicLong version = new AtomicLong();
   private final AtomicInteger deepInited = new AtomicInteger();
   private final AtomicInteger deepZero = new AtomicInteger();
   private final AtomicInteger deepUninited = new AtomicInteger();

   /** Feeds one server light payload; {@code bottomSectionY} is the world's bottom section coord. */
   void ingest(int chunkX, int chunkZ, int bottomSectionY, LightData data) {
      if (data == null) return;

      BitSet initialized = data.getInitedBlock();
      BitSet uninited = data.getUninitedBlock();
      List<byte[]> nibbles = data.getBlockNibbles();
      int index = 0;

      for (int bit = uninited.nextSetBit(0); bit >= 0; bit = uninited.nextSetBit(bit + 1)) {
         if (bottomSectionY + bit < 0) this.deepUninited.incrementAndGet();
      }

      for (int bit = initialized.nextSetBit(0); bit >= 0; bit = initialized.nextSetBit(bit + 1)) {
         if (index >= nibbles.size()) break;
         byte[] incoming = nibbles.get(index++);
         int sectionY = bottomSectionY + bit;
         if (sectionY >= 0) continue;
         if (incoming == null || incoming.length < ChunkNibbleArray.BYTES_LENGTH) continue;

         this.deepInited.incrementAndGet();
         long key = ChunkSectionPos.asLong(chunkX, sectionY, chunkZ);
         if (!this.merge(key, incoming)) this.deepZero.incrementAndGet();
      }
   }

   /** Seeds from the current engine so a module enabled mid-session is not blank until re-sends. */
   void seed(long key, byte[] bytes) {
      if (bytes == null || bytes.length < ChunkNibbleArray.BYTES_LENGTH) return;
      int sectionY = ChunkSectionPos.unpackY(key);
      if (sectionY >= 0) return;
      this.merge(key, bytes);
   }

   /** Restores a persisted section without touching the packet counters. */
   void restore(long key, byte[] bytes) {
      if (bytes == null || bytes.length < ChunkNibbleArray.BYTES_LENGTH) return;
      int sectionY = ChunkSectionPos.unpackY(key);
      if (sectionY >= 0) return;
      this.sections.put(key, bytes);
      this.version.incrementAndGet();
   }

   /** @return {@code true} when the payload actually contained light */
   private boolean merge(long key, byte[] incoming) {
      if (!hasLight(incoming)) return false;
      this.sections.compute(key, (k, current) -> {
         if (current == null) return incoming.clone();
         byte[] merged = new byte[current.length];
         for (int i = 0; i < current.length; i++) {
            int a = current[i] & 0xFF;
            int b = incoming[i] & 0xFF;
            int low = Math.max(a & 0x0F, b & 0x0F);
            int high = Math.max((a >> 4) & 0x0F, (b >> 4) & 0x0F);
            merged[i] = (byte) (low | (high << 4));
         }
         return merged;
      });
      this.version.incrementAndGet();
      return true;
   }

   private static boolean hasLight(byte[] bytes) {
      for (byte value : bytes) {
         if (value != 0) return true;
      }
      return false;
   }

   List<Entry<Long, byte[]>> snapshot() {
      return new ArrayList<>(this.sections.entrySet());
   }

   long version() {
      return this.version.get();
   }

   boolean isEmpty() {
      return this.sections.isEmpty();
   }

   int size() {
      return this.sections.size();
   }

   /** Below-Y0 light sections the server actually sent, regardless of their contents. */
   int deepInited() {
      return this.deepInited.get();
   }

   /** Of those, how many were fully dark (server sent zeroed light or nothing is lit). */
   int deepZero() {
      return this.deepZero.get();
   }

   /** Below-Y0 sections the server explicitly declared uninitialized (client assumes dark). */
   int deepUninited() {
      return this.deepUninited.get();
   }

   void clear() {
      this.sections.clear();
      this.deepInited.set(0);
      this.deepZero.set(0);
      this.deepUninited.set(0);
      this.version.incrementAndGet();
   }

   void prune(int chunkX, int chunkZ, int radiusChunks) {
      this.sections.keySet().removeIf(key ->
         Math.abs(ChunkSectionPos.unpackX(key) - chunkX) > radiusChunks
            || Math.abs(ChunkSectionPos.unpackZ(key) - chunkZ) > radiusChunks
      );
   }
}
