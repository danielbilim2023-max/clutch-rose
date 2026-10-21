package dev.clutch.schematic;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.item.Item;
import net.minecraft.item.Items;

/**
 * Immutable, world-independent description of a loaded Sponge schematic.
 *
 * <p>Only resources that exist on the registry are stored: air positions are dropped and
 * palette states that cannot be resolved are counted in {@link #unresolvedBlocks()} instead
 * of producing a fake block. Each entry keeps the local schematic coordinates
 * (x fastest, then z, then y — the Sponge YZX order), so callers can sort or scan by layer
 * without touching the world.</p>
 *
 * <p>This class performs no placement and holds no mutable progress; the builder module owns
 * that state. It can therefore be parsed on a worker thread and read from the render thread.</p>
 */
@Environment(EnvType.CLIENT)
public final class Schematic {
   private final String name;
   private final int width;
   private final int height;
   private final int length;
   private final List<BlockEntry> blocks;
   private final int[] layerStart;
   private final int unresolvedBlocks;
   private final Map<String, Integer> materialCounts;
   private final int placeableBlocks;

   public Schematic(String name, int width, int height, int length, List<BlockEntry> blocks,
                    int unresolvedBlocks, Map<String, Integer> materialCounts) {
      this.name = name;
      this.width = width;
      this.height = height;
      this.length = length;
      this.blocks = List.copyOf(blocks);
      this.unresolvedBlocks = unresolvedBlocks;
      this.materialCounts = Collections.unmodifiableMap(Map.copyOf(materialCounts));

      int placeable = 0;
      for (BlockEntry entry : this.blocks) {
         if (entry.hasItem()) placeable++;
      }
      this.placeableBlocks = placeable;

      // starts[y] = first entry whose local Y is >= y; makes "blocks near this layer" O(1).
      int[] starts = new int[height + 1];
      int index = 0;
      for (int y = 0; y < height; y++) {
         starts[y] = index;
         while (index < this.blocks.size() && this.blocks.get(index).y() == y) {
            index++;
         }
      }
      starts[height] = this.blocks.size();
      this.layerStart = starts;
   }

   public String name() {
      return this.name;
   }

   public int width() {
      return this.width;
   }

   public int height() {
      return this.height;
   }

   public int length() {
      return this.length;
   }

   /** Every non-air block with a resolvable palette state, in YZX order. */
   public List<BlockEntry> blocks() {
      return this.blocks;
   }

   /** Non-air blocks whose palette state could not be resolved (unknown mod block, bad string). */
   public int unresolvedBlocks() {
      return this.unresolvedBlocks;
   }

   /** Blocks that can actually be placed with an item (excludes fluids, fire, barrier-like states). */
   public int placeableBlocks() {
      return this.placeableBlocks;
   }

   public int blockCount() {
      return this.blocks.size();
   }

   /** Item registry id -> number of schematic blocks using it. */
   public Map<String, Integer> materialCounts() {
      return this.materialCounts;
   }

   /**
    * Index of the first entry whose local Y is at least {@code y}. Use with
    * {@link #blocks()} for allocation-free layer scans.
    */
   public int layerStartIndex(int y) {
      return this.layerStart[Math.max(0, Math.min(this.height, y))];
   }

   /**
    * One non-air block. {@code item} is {@code null} when the block has no item form
    * (water, fire, ...); such blocks still count towards the schematic but are skipped
    * by the placement pass and reported as unplaceable.
    */
   public record BlockEntry(int x, int y, int z, BlockState state, Item item, String itemId) {
      public static final Item NO_ITEM = Items.AIR;

      public boolean hasItem() {
         return this.item != null && this.item != NO_ITEM;
      }
   }
}
