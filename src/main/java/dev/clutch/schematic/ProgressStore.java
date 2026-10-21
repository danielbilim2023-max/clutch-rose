package dev.clutch.schematic;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Base64;
import java.util.BitSet;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.math.BlockPos;

/**
 * Go 3 progress persistence.
 *
 * <p>One text file per schematic: {@code <gameDir>/clutch/schematics/<name>.progress}.
 * The format is intentionally trivial to inspect and repair:</p>
 *
 * <pre>
 * # clutch schematic progress
 * version=1
 * name=castle
 * origin=120,-60,-34
 * dimension=minecraft:overworld
 * placed=AQIDBAU=            (base64 of BitSet.toByteArray())
 * </pre>
 *
 * <p>The {@code placed} payload is the raw little-endian long array of the builder's
 * {@link BitSet}, so any bit index maps 1:1 to a schematic block index. Saving is atomic:
 * the data is written to {@code <name>.progress.tmp} and then moved over the target
 * (falling back to a plain replace when the filesystem cannot do atomic moves).</p>
 *
 * <p>A resume only matches when <b>name + origin + dimension</b> all agree; moving the
 * build or changing world therefore starts a fresh file instead of restoring a set that
 * belongs to another place.</p>
 */
@Environment(EnvType.CLIENT)
public final class ProgressStore {
   public static final String EXTENSION = ".progress";
   public static final int VERSION = 1;
   private static final int MAX_NAME_LENGTH = 96;

   private ProgressStore() {
   }

   /** Saved state for one schematic at one origin in one dimension. */
   public record Progress(String name, BlockPos origin, String dimension, BitSet placed, Path file) {
      public Progress {
         placed = (BitSet) placed.clone();
      }

      public int placedCount(int limit) {
         int count = 0;
         for (int index = this.placed.nextSetBit(0); index >= 0 && index < limit;
              index = this.placed.nextSetBit(index + 1)) {
            count++;
         }
         return count;
      }
   }

   public static Path folder() throws IOException {
      return SchematicLoader.folder();
   }

   /** Progress file path for a schematic name; the name is sanitised for the filesystem. */
   public static Path file(String schematicName) throws IOException {
      return folder().resolve(sanitize(schematicName) + EXTENSION);
   }

   public static String sanitize(String name) {
      String base = name == null ? "" : name.trim();
      if (base.isEmpty()) base = "unnamed";
      String cleaned = base.replaceAll("[^A-Za-z0-9._-]", "_");
      if (cleaned.length() > MAX_NAME_LENGTH) {
         cleaned = cleaned.substring(0, MAX_NAME_LENGTH);
      }
      return cleaned;
   }

   public static boolean exists(String schematicName) {
      try {
         return Files.isRegularFile(file(schematicName));
      } catch (IOException | RuntimeException exception) {
         return false;
      }
   }

   /** Reads the file; returns {@code null} when it is missing, unreadable or malformed. */
   public static Progress load(String schematicName) {
      try {
         Path path = file(schematicName);
         if (!Files.isRegularFile(path)) return null;
         String name = "";
         BlockPos origin = null;
         String dimension = "";
         BitSet placed = new BitSet();

         for (String raw : Files.readAllLines(path, StandardCharsets.UTF_8)) {
            String line = raw.trim();
            if (line.isEmpty() || line.startsWith("#")) continue;
            int equals = line.indexOf('=');
            if (equals <= 0) continue;
            String key = line.substring(0, equals).trim();
            String value = line.substring(equals + 1).trim();
            switch (key) {
               case "name" -> name = value;
               case "dimension" -> dimension = value;
               case "origin" -> origin = parsePos(value);
               case "placed" -> placed = decode(value);
               default -> {
                  // version and any future field are ignored on purpose.
               }
            }
         }
         if (origin == null) return null;
         if (name.isEmpty()) name = schematicName;
         return new Progress(name, origin, dimension, placed, path);
      } catch (IOException | RuntimeException exception) {
         return null;
      }
   }

   /** Writes atomically. Returns false (and never throws) when the file cannot be written. */
   public static boolean save(String schematicName, BlockPos origin, String dimension, BitSet placed) {
      if (schematicName == null || origin == null || placed == null) return false;
      Path target = null;
      try {
         target = file(schematicName);
         Files.createDirectories(target.getParent());
         String text = "# clutch schematic progress\n"
            + "version=" + VERSION + "\n"
            + "name=" + schematicName.replace('\n', ' ').replace('\r', ' ') + "\n"
            + "origin=" + origin.getX() + "," + origin.getY() + "," + origin.getZ() + "\n"
            + "dimension=" + (dimension == null ? "" : dimension) + "\n"
            + "placed=" + encode(placed) + "\n";
         Path temp = target.resolveSibling(target.getFileName() + ".tmp");
         Files.writeString(temp, text, StandardCharsets.UTF_8);
         try {
            Files.move(temp, target, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
         } catch (AtomicMoveNotSupportedException exception) {
            Files.move(temp, target, StandardCopyOption.REPLACE_EXISTING);
         }
         return true;
      } catch (IOException | RuntimeException exception) {
         return false;
      }
   }

   /** Deletes the progress file. Returns true when a file was removed. */
   public static boolean delete(String schematicName) {
      try {
         return Files.deleteIfExists(file(schematicName));
      } catch (IOException | RuntimeException exception) {
         return false;
      }
   }

   /**
    * True when a stored file exists and its name/origin/dimension match the live build.
    * This is the exact key used by {@code Resume}; changing the origin invalidates it.
    */
   public static boolean matches(String schematicName, BlockPos origin, String dimension) {
      Progress stored = load(schematicName);
      if (stored == null || origin == null) return false;
      if (!stored.name().equalsIgnoreCase(schematicName)) return false;
      if (!stored.origin().equals(origin)) return false;
      String saved = stored.dimension() == null ? "" : stored.dimension();
      String live = dimension == null ? "" : dimension;
      return saved.equals(live);
   }

   /** Human-readable one-liner for the info screen and {@code .schematic info}. */
   public static String describe(String schematicName, BlockPos origin, String dimension) {
      Progress stored = load(schematicName);
      if (stored == null) return "none";
      if (!matches(schematicName, origin, dimension)) {
         return "saved at " + stored.origin().getX() + "," + stored.origin().getY() + "," + stored.origin().getZ()
            + " in " + (stored.dimension().isEmpty() ? "?" : stored.dimension()) + " (origin/dimension differ)";
      }
      return stored.placed().cardinality() + " bit(s) for this origin, "
         + stored.placed().length() + " highest index";
   }

   private static String encode(BitSet placed) {
      return Base64.getEncoder().encodeToString(placed.toByteArray());
   }

   private static BitSet decode(String value) {
      if (value == null || value.isEmpty()) return new BitSet();
      try {
         return BitSet.valueOf(Base64.getDecoder().decode(value));
      } catch (IllegalArgumentException exception) {
         return new BitSet();
      }
   }

   private static BlockPos parsePos(String value) {
      String[] parts = value.split(",");
      if (parts.length != 3) return null;
      try {
         return new BlockPos(
            Integer.parseInt(parts[0].trim()),
            Integer.parseInt(parts[1].trim()),
            Integer.parseInt(parts[2].trim()));
      } catch (NumberFormatException exception) {
         return null;
      }
   }
}
