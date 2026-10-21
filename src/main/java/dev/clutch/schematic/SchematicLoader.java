package dev.clutch.schematic;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Stream;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtIo;
import net.minecraft.nbt.NbtSizeTracker;
import net.minecraft.registry.Registries;
import net.minecraft.state.property.Property;
import net.minecraft.util.Identifier;

/**
 * Reads Sponge {@code .schem} files from {@code <runDir>/clutch/schematics}.
 *
 * <p>Supported layouts:</p>
 * <ul>
 *   <li>v1/v2: flat root with {@code Width}/{@code Height}/{@code Length}, {@code Palette},
 *       {@code BlockData}.</li>
 *   <li>v3: the same fields nested under a {@code Schematic} compound, with
 *       {@code Blocks.Palette} and {@code Blocks.Data}.</li>
 *   <li>gzip-compressed and raw (uncompressed) NBT, detected by magic bytes.</li>
 * </ul>
 *
 * <p>Block indices follow the Sponge spec: {@code (y * Length + z) * Width + x}, i.e. X
 * varies fastest and Y slowest. Palette values are unsigned LEB128 varints; a truncated
 * {@code BlockData} array is treated as air, which is what the spec allows for trailing
 * air.</p>
 *
 * <p><b>Not implemented:</b> {@code .litematic} (Litematica's bit-packed long arrays and
 * multi-region layout) is rejected with an explicit error rather than half-parsed. Block
 * entity NBT is ignored because Go 1 places blocks only.</p>
 */
@Environment(EnvType.CLIENT)
public final class SchematicLoader {
   public static final int MAX_BLOCKS = 1_000_000;
   private static final int MAX_DIMENSION = 4096;
   private static final int MAX_PALETTE = 65_536;
   private SchematicLoader() {
   }

   /** Creates the schematics folder on first use and returns it. */
   public static Path folder() throws IOException {
      MinecraftClient client = MinecraftClient.getInstance();
      if (client == null || client.runDirectory == null) {
         throw new IOException("game directory is not available");
      }
      Path folder = client.runDirectory.toPath().resolve("clutch").resolve("schematics");
      Files.createDirectories(folder);
      return folder;
   }

   /** Every {@code .schem} and {@code .litematic} in the folder, sorted by name. */
   public static List<Path> listFiles() throws IOException {
      Path folder = folder();
      try (Stream<Path> stream = Files.list(folder)) {
         return stream
            .filter(Files::isRegularFile)
            .filter(SchematicLoader::isSchematicFile)
            .sorted(Comparator.comparing(path -> path.getFileName().toString(), String.CASE_INSENSITIVE_ORDER))
            .toList();
      }
   }

   public static boolean isSchematicFile(Path path) {
      String name = path.getFileName().toString().toLowerCase(Locale.ROOT);
      return name.endsWith(".schem") || name.endsWith(".litematic");
   }

   /** Resolves a user-supplied name inside the schematics folder, rejecting path traversal. */
   public static Path resolve(String name) throws IOException {
      String trimmed = name == null ? "" : name.trim();
      if (trimmed.isEmpty()) {
         throw new IOException("no schematic name given");
      }
      Path folder = folder().toAbsolutePath().normalize();
      String fileName;
      try {
         fileName = Path.of(trimmed.replace('\\', '/')).getFileName().toString();
      } catch (RuntimeException exception) {
         throw new IOException("invalid schematic name: " + trimmed);
      }
      if (fileName.isEmpty()) {
         throw new IOException("invalid schematic name: " + trimmed);
      }
      if (fileName.endsWith(".schem") || fileName.endsWith(".litematic")) {
         // keep the explicit extension
      } else {
         fileName += ".schem";
      }
      Path candidate = folder.resolve(fileName).normalize();
      if (!candidate.startsWith(folder)) {
         throw new IOException("schematic must be inside the schematics folder");
      }
      return candidate;
   }

   public static String displayName(Path path) {
      String name = path.getFileName().toString();
      int dot = name.lastIndexOf('.');
      return dot > 0 ? name.substring(0, dot) : name;
   }

   /** Loads a file; safe to call from a worker thread (registries are read-only by then). */
   public static Schematic load(Path path) throws IOException, SchematicException {
      if (!Files.isRegularFile(path)) {
         throw new IOException("file not found: " + path.getFileName());
      }
      String lower = path.getFileName().toString().toLowerCase(Locale.ROOT);
      if (lower.endsWith(".litematic")) {
         throw new SchematicException("Litematica (.litematic) is not supported in Go 1; export a Sponge .schem instead");
      }

      NbtCompound root = readNbt(path);
      NbtCompound body = root.getCompoundOrEmpty("Schematic");
      boolean nested = !body.isEmpty();
      NbtCompound source = nested ? body : root;
      int version = readInt(source, "Version", readInt(root, "Version", nested ? 3 : 1));
      if (version < 1 || version > 3) {
         throw new SchematicException("unsupported Sponge schematic version " + version);
      }

      int width = readInt(source, "Width", -1);
      int height = readInt(source, "Height", -1);
      int length = readInt(source, "Length", -1);
      if (width <= 0 || height <= 0 || length <= 0) {
         throw new SchematicException("schematic is missing Width/Height/Length");
      }
      if (width > MAX_DIMENSION || height > MAX_DIMENSION || length > MAX_DIMENSION) {
         throw new SchematicException("schematic dimensions are too large: " + width + "x" + height + "x" + length);
      }
      long volume = (long) width * height * length;
      if (volume > MAX_BLOCKS) {
         throw new SchematicException("schematic has too many blocks: " + volume + " (limit " + MAX_BLOCKS + ")");
      }

      NbtCompound blocksNbt = source.getCompoundOrEmpty("Blocks");
      NbtCompound palette = blocksNbt.contains("Palette")
         ? blocksNbt.getCompoundOrEmpty("Palette")
         : source.getCompoundOrEmpty("Palette");
      byte[] data = blocksNbt.getByteArray("Data").orElse(null);
      if (data == null) {
         data = source.getByteArray("BlockData").orElse(null);
      }
      if (palette.isEmpty()) {
         throw new SchematicException("schematic has no Palette");
      }
      if (data == null) {
         throw new SchematicException("schematic has no BlockData");
      }

      int maxId = -1;
      Map<Integer, BlockState> parsed = new HashMap<>();
      for (String key : palette.getKeys()) {
         int id = palette.getInt(key, -1);
         if (id < 0 || id >= MAX_PALETTE) continue;
         maxId = Math.max(maxId, id);
         BlockState state = parseState(key);
         if (state != null) parsed.put(id, state);
      }
      if (maxId < 0) {
         throw new SchematicException("palette has no usable entries");
      }

      List<Schematic.BlockEntry> entries = new ArrayList<>((int) Math.min(volume, 200_000));
      Map<String, Integer> materials = new HashMap<>();
      int[] cursor = {0};
      int unresolved = 0;

      for (int y = 0; y < height; y++) {
         for (int z = 0; z < length; z++) {
            for (int x = 0; x < width; x++) {
               // A truncated array reads as air, which is what the spec allows for trailing air.
               int id = readVarInt(data, cursor);
               if (id < 0) {
                  unresolved++;
                  continue;
               }
               BlockState state = parsed.get(id);
               if (state == null) {
                  // Palette id 0 without an explicit air state is still air.
                  if (id == 0) continue;
                  unresolved++;
                  continue;
               }
               if (state.isAir()) continue;

               Block block = state.getBlock();
               Item item = block.asItem();
               if (item == Items.AIR) {
                  item = null;
               }
               String itemId = item == null ? null : Registries.ITEM.getId(item).toString();
               entries.add(new Schematic.BlockEntry(x, y, z, state, item, itemId));
               if (itemId != null) {
                  materials.merge(itemId, 1, Integer::sum);
               }
            }
         }
      }
      if (entries.isEmpty()) {
         throw new SchematicException("schematic contains no placeable non-air blocks");
      }

      return new Schematic(displayName(path), width, height, length, entries, unresolved, materials);
   }

   private static NbtCompound readNbt(Path path) throws IOException {
      try (InputStream raw = Files.newInputStream(path);
           BufferedInputStream input = new BufferedInputStream(raw)) {
         input.mark(2);
         int first = input.read();
         int second = input.read();
         input.reset();
         if (first == 0x1F && second == 0x8B) {
            return NbtIo.readCompressed(input, NbtSizeTracker.of(256L << 20));
         }
      }
      return NbtIo.read(path);
   }

   private static int readInt(NbtCompound nbt, String key, int fallback) {
      NbtElement element = nbt.get(key);
      if (element == null) return fallback;
      try {
         return element.asNumber().map(Number::intValue).orElse(fallback);
      } catch (RuntimeException exception) {
         return fallback;
      }
   }

   private static int readVarInt(byte[] data, int[] cursor) {
      int value = 0;
      int shift = 0;
      while (shift < 35) {
         if (cursor[0] >= data.length) {
            cursor[0]++;
            return 0;
         }
         byte next = data[cursor[0]++];
         value |= (next & 0x7F) << shift;
         if ((next & 0x80) == 0) {
            return value;
         }
         shift += 7;
      }
      return -1;
   }

   /**
    * Parses {@code minecraft:oak_stairs[facing=east,half=bottom,shape=straight]} into a
    * registry state. Unknown properties are ignored; an unknown block returns {@code null}.
    */
   @SuppressWarnings({"rawtypes", "unchecked"})
   public static BlockState parseState(String raw) {
      if (raw == null || raw.isBlank()) return null;
      String text = raw.trim();
      int bracket = text.indexOf('[');
      String idText = bracket >= 0 ? text.substring(0, bracket).trim() : text;
      String props = "";
      if (bracket >= 0 && text.endsWith("]") && text.length() > bracket + 1) {
         props = text.substring(bracket + 1, text.length() - 1);
      }
      if (idText.indexOf(':') < 0) {
         idText = "minecraft:" + idText;
      }
      Identifier id = Identifier.tryParse(idText);
      if (id == null) return null;
      Block block = Registries.BLOCK.getOptionalValue(id).orElse(null);
      if (block == null) return null;

      BlockState state = block.getDefaultState();
      if (props.isBlank()) return state;
      for (String pair : props.split(",")) {
         int equals = pair.indexOf('=');
         if (equals <= 0) continue;
         String name = pair.substring(0, equals).trim();
         String value = pair.substring(equals + 1).trim();
         for (Property property : state.getProperties()) {
            if (!property.getName().equals(name)) continue;
            Optional parsed = property.parse(value);
            if (parsed.isPresent()) {
               state = state.with(property, (Comparable) parsed.get());
            }
            break;
         }
      }
      return state;
   }

   /** Raised for malformed or unsupported schematic data, with a user-facing message. */
   public static final class SchematicException extends Exception {
      public SchematicException(String message) {
         super(message);
      }
   }
}
