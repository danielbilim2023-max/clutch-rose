package dev.clutch.module.setting;

import java.util.LinkedHashMap;
import java.util.Map;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import dev.clutch.module.Module;
import dev.clutch.screen.EnchantPickerScreen;

/**
 * Enchantment requirements, edited in {@link EnchantPickerScreen}.
 *
 * <p>Stored as {@code id=level} pairs joined by commas (e.g.
 * {@code minecraft:sharpness=5,minecraft:mending=1}) so config save/load keeps working
 * through {@link StringSetting}. Bare ids are accepted and default to level 1.</p>
 */
@Environment(EnvType.CLIENT)
public class EnchantSelectionSetting extends StringSetting {
   public EnchantSelectionSetting(Module parent, String name) {
      super(parent, name, "");
   }

   public LinkedHashMap<String, Integer> entries() {
      LinkedHashMap<String, Integer> map = new LinkedHashMap<>();
      String raw = this.getValue();
      if (raw == null || raw.isBlank()) return map;
      for (String part : raw.split("[,;\\s]+")) {
         String piece = part.trim();
         if (piece.isEmpty()) continue;
         int equals = piece.indexOf('=');
         String id;
         int level = 1;
         if (equals > 0) {
            id = piece.substring(0, equals).trim();
            try {
               level = Math.max(1, Integer.parseInt(piece.substring(equals + 1).trim()));
            } catch (NumberFormatException ignored) {
               level = 1;
            }
         } else {
            id = piece;
         }
         if (id.isEmpty()) continue;
         if (!id.contains(":")) {
            id = "minecraft:" + id;
         }
         map.put(id, level);
      }
      return map;
   }

   public void setEntries(Map<String, Integer> map) {
      StringBuilder builder = new StringBuilder();
      for (Map.Entry<String, Integer> entry : map.entrySet()) {
         if (builder.length() > 0) builder.append(',');
         builder.append(entry.getKey()).append('=').append(Math.max(1, entry.getValue()));
      }
      this.set(builder.toString());
   }

   public boolean contains(String id) {
      return this.entries().containsKey(id);
   }

   public int levelOf(String id) {
      return this.entries().getOrDefault(id, 0);
   }

   public void toggle(String id) {
      LinkedHashMap<String, Integer> map = this.entries();
      if (map.containsKey(id)) {
         map.remove(id);
      } else {
         map.put(id, 1);
      }
      this.setEntries(map);
   }

   public void setLevel(String id, int level) {
      LinkedHashMap<String, Integer> map = this.entries();
      if (!map.containsKey(id)) return;
      if (level < 1) {
         map.remove(id);
      } else {
         map.put(id, level);
      }
      this.setEntries(map);
   }

   public int size() {
      return this.entries().size();
   }

   public void openPicker() {
      MinecraftClient client = MinecraftClient.getInstance();
      client.setScreen(new EnchantPickerScreen(this, client.currentScreen));
   }
}
