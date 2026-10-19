package dev.clutch.module.setting;

import java.util.LinkedHashMap;
import java.util.Map;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import dev.clutch.module.Module;
import dev.clutch.screen.BlockPickerScreen;

/**
 * A multi-select block setting where every selected block carries its own RGB colour.
 *
 * <p>Extends {@link StringSetting} so it stores a plain string — {@code id=RRGGBB} pairs
 * joined by commas — which means config save/load, visibility and the ClickGUI's value
 * plumbing work without touching serialization.</p>
 *
 * <p>Selecting blocks, and picking their colours, happens in {@link BlockPickerScreen}.</p>
 */
@Environment(EnvType.CLIENT)
public class BlockSelectionSetting extends StringSetting {
   public static final int DEFAULT_COLOR = 0x00FFC8;

   public BlockSelectionSetting(Module parent, String name) {
      super(parent, name, "");
   }

   public BlockSelectionSetting(Module parent, String name, String initial) {
      super(parent, name, initial);
   }

   /** Ordered so the picker and the config stay stable. */
   public LinkedHashMap<String, Integer> entries() {
      LinkedHashMap<String, Integer> map = new LinkedHashMap<>();
      String raw = this.getValue();
      if (raw == null || raw.isBlank()) return map;
      // Accept the legacy "id, id, id" format as well as "id=RRGGBB" so old configs keep working.
      for (String part : raw.split("[,;\\s]+")) {
         String piece = part.trim();
         if (piece.isEmpty()) continue;
         int equals = piece.indexOf('=');
         String id;
         int color = DEFAULT_COLOR;
         if (equals > 0) {
            id = piece.substring(0, equals).trim();
            String hex = piece.substring(equals + 1).trim().replace("#", "");
            try {
               color = Integer.parseInt(hex, 16) & 0xFFFFFF;
            } catch (NumberFormatException ignored) {
               color = DEFAULT_COLOR;
            }
         } else {
            id = piece;
         }
         if (id.isEmpty()) continue;
         if (!id.contains(":")) {
            id = "minecraft:" + id;
         }
         map.put(id, color);
      }
      return map;
   }

   public void setEntries(Map<String, Integer> map) {
      StringBuilder builder = new StringBuilder();
      for (Map.Entry<String, Integer> entry : map.entrySet()) {
         if (builder.length() > 0) builder.append(',');
         builder.append(entry.getKey()).append('=').append(String.format("%06X", entry.getValue() & 0xFFFFFF));
      }
      this.set(builder.toString());
   }

   public boolean contains(String id) {
      return this.entries().containsKey(id);
   }

   public int colorOf(String id) {
      return this.entries().getOrDefault(id, DEFAULT_COLOR);
   }

   public void toggle(String id, int color) {
      LinkedHashMap<String, Integer> map = this.entries();
      if (map.containsKey(id)) {
         map.remove(id);
      } else {
         map.put(id, color);
      }
      this.setEntries(map);
   }

   public void setColor(String id, int rgb) {
      LinkedHashMap<String, Integer> map = this.entries();
      if (!map.containsKey(id)) return;
      map.put(id, rgb & 0xFFFFFF);
      this.setEntries(map);
   }

   public int size() {
      return this.entries().size();
   }

   public void openPicker() {
      MinecraftClient client = MinecraftClient.getInstance();
      client.setScreen(new BlockPickerScreen(this, client.currentScreen));
   }
}
