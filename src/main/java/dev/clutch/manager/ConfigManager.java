package dev.clutch.manager;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.event.EventManager;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.MatrixSetting;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.module.setting.StringSetting;
import dev.clutch.utils.misc.Of;
import dev.clutch.utils.misc.Pf;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.utils.misc.Rf;
import dev.clutch.utils.misc.Tf;
import dev.clutch.utils.misc.Vf;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.utils.misc.Yf;
import dev.clutch.module.setting.MultiSetting;
import dev.clutch.module.Module;
import dev.clutch.auth.StrDec;
import dev.clutch.Client;
import dev.clutch.module.setting.Setting;
import dev.clutch.module.impl.misc.UnHook;
import dev.clutch.event.impl.EventSync;
import dev.clutch.event.impl.EventRenderModel;

import dev.clutch.module.setting.SettingVisibility;
@Environment(EnvType.CLIENT)
public class ConfigManager {
   public static final String AUTO_CONFIG = "auto";
   /** Bumped when the on-disk layout changes so old configs can be migrated forward. */
   public static final int SCHEMA_VERSION = 1;
   private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
   private static final Path CONFIG_DIR = Path.of("clutch/client1_21_11/config");
   private int f5 = 0;

   public boolean save(String name) {
      Path path = this.configPath(name);
      if (path == null) {
         return false;
      }

      try {
         JsonObject v2 = new JsonObject();
         JsonObject v3 = new JsonObject();
         Iterator v4 = Client.get().moduleManager().values().iterator();

         while (v4.hasNext()) {

            Module v5 = (Module)v4.next();

            JsonObject v6 = new JsonObject();
            v6.addProperty("enabled", v5.isEnabled());
            v6.addProperty("key", v5.getKey());
            JsonObject v7 = new JsonObject();

            for (Setting v9 : v5.getSettings()) {
               this.m43(v7, v9);
            }

            v6.add("settings", v7);
            v3.add(v5.getName(), v6);
         }

         v2.addProperty("version", SCHEMA_VERSION);
         v2.add("modules", v3);
         this.snapshot(path);
         return this.writeAtomically(path, GSON.toJson(v2));
      } catch (RuntimeException e) {
         return false;
      }
   }

   /** Returns a validated config as JSON for clipboard or file export, or null on failure. */
   public String exportConfig(String name) {
      Path path = this.configPath(name);
      if (path == null || !Files.isRegularFile(path)) {
         return null;
      }

      try {
         String json = Files.readString(path, StandardCharsets.UTF_8);
         JsonObject config = this.parseConfig(json);
         return config == null ? null : GSON.toJson(config);
      } catch (IOException | RuntimeException e) {
         return null;
      }
   }

   /** Validates and atomically stores imported config JSON under the supplied name. */
   public boolean importConfig(String name, String json) {
      Path path = this.configPath(name);
      if (path == null || this.isAutoConfig(name) || json == null) {
         return false;
      }

      JsonObject config = this.parseConfig(json);
      return config != null && this.writeAtomically(path, GSON.toJson(config));
   }

   /** Renames a saved config without allowing the reserved autosave to be moved. */
   public boolean renameConfig(String oldName, String newName) {
      Path source = this.configPath(oldName);
      Path target = this.configPath(newName);
      if (source == null || target == null || this.isAutoConfig(oldName) || this.isAutoConfig(newName)) {
         return false;
      }
      if (oldName.equals(newName)) {
         return Files.isRegularFile(source);
      }
      if (!Files.isRegularFile(source) || Files.exists(target)) {
         return false;
      }

      try {
         try {
            Files.move(source, target, StandardCopyOption.ATOMIC_MOVE);
         } catch (AtomicMoveNotSupportedException e) {
            Files.move(source, target);
         }
         return true;
      } catch (IOException e) {
         return false;
      }
   }

   private void m43(JsonObject obj, Setting<?> setting) {
      if (setting instanceof Vf v14) {
         JsonObject v18 = new JsonObject();
         v18.addProperty("x", v14.position.x);
         v18.addProperty("y", v14.position.y);
         obj.add(setting.getName(), v18);
      } else if (setting instanceof MultiSetting v13) {
         JsonObject v17 = new JsonObject();
         Iterator result = v13.getValues().iterator();

         Iterator v21 = result;

         while (v21.hasNext()) {
            BooleanSetting v24 = (BooleanSetting)v21.next();

            v17.addProperty(v24.getName().toLowerCase(), v24.getValue());
         }

         obj.add(setting.getName(), v17);
      } else if (setting instanceof Pf v12) {
         JsonArray v16 = new JsonArray();

         for (String v23 : v12.getIds()) {
            v16.add(v23);
         }

         obj.add(setting.getName(), v16);
      } else {

         if (!(setting instanceof MatrixSetting v3)) {
            Object v11 = setting.getValue();
            if (v11 instanceof Boolean v15) {
               obj.addProperty(setting.getName(), v15);
            } else if (v11 instanceof Float v19) {
               obj.addProperty(setting.getName(), v19);
            } else if (v11 instanceof String v22) {
               obj.addProperty(setting.getName(), v22);
            } else if (v11 instanceof Integer v7) {
               obj.addProperty(setting.getName(), v7);
            }
         } else {
            JsonArray v4 = new JsonArray();

            for (String v6 : v3.toRows()) {
               v4.add(v6);
            }

            obj.add(setting.getName(), v4);
         }
      }
   }

   public Path getConfigDir() {

      return CONFIG_DIR;
   }

   public void autoSave() {
      if (!UnHook.unhooked) {

         this.save("auto");
      }
   }

   public void init() {

      this.load("auto");
   }

   @EventTarget
   public void onWorldLoad(EventSync event) {
   }

   @EventTarget
   public void onTick(EventRenderModel event) {

      int result = ++this.f5;

      if (result >= 1200) {
         this.f5 = 0;
         if (!UnHook.unhooked) {
            this.save("auto");
         }
      }
   }

   public boolean load(String name) {
      Path v2 = this.configPath(name);
      if (v2 == null || !Files.isRegularFile(v2)) {
         return false;
      } else {
         try {
            boolean v19;
            try (InputStreamReader v3 = new InputStreamReader(new FileInputStream(v2.toFile()), StandardCharsets.UTF_8)) {
               JsonObject v4 = this.parseConfig(JsonParser.parseReader(v3));
               if (v4 == null) {
                  return false;
               }
               this.migrate(v4);
               JsonObject v5 = v4.getAsJsonObject("modules");

               for (Module v7 : Client.get().moduleManager().values()) {
                  if (v5.has(v7.getName())) {
                     JsonObject v8 = v5.getAsJsonObject(v7.getName());
                     if (v8.has("enabled")) {
                        v7.setEnabled(v8.get("enabled").getAsBoolean(), false);
                     }

                     if (v8.has("key")) {
                        v7.setKey(v8.get("key").getAsInt());
                     }

                     if (v8.has("settings")) {
                        JsonObject v9 = v8.getAsJsonObject("settings");
                        if (v7 instanceof ConfigFile v10) {
                           v10.onPreLoad(v9);
                        }

                        for (Setting v11 : v7.getSettings()) {
                           try {
                              this.m44(v9, v11);
                           } catch (Exception v16) {
                           }
                        }

                        if (v7 instanceof ConfigFile v21) {
                           v21.onPostLoad(v9);
                        }
                     }
                  }
               }

               v19 = true;
            }

            return v19;
         } catch (IOException | RuntimeException v18) {
            return false;
         }
      }
   }

   private void m44(JsonObject obj, Setting<?> setting) {
      if (obj.has(setting.getName())) {
         JsonElement v3 = obj.get(setting.getName());
         if (setting instanceof Vf v4 && v3.isJsonObject()) {
            JsonObject v25 = v3.getAsJsonObject();

            v4.position.set(v25.get("x").getAsFloat(), v25.get("y").getAsFloat());
            v4.targetPosition.set(v4.position);
            return;
         }

         if (setting instanceof MultiSetting v5 && v3.isJsonObject()) {
            JsonObject v24 = v3.getAsJsonObject();

            for (BooleanSetting v29 : v5.getValues()) {
               String v19 = v29.getName().toLowerCase();
               if (v24.has(v19)) {
                  v29.set(v24.get(v19).getAsBoolean());
               }
            }

            return;
         }

         if (setting instanceof Pf v6 && v3.isJsonArray()) {
            v6.getIds().clear();

            for (JsonElement v26 : v3.getAsJsonArray()) {
               String v28 = v26.getAsString();
               if (!v6.getIds().contains(v28)) {
                  v6.getIds().add(v28);
               }
            }

            return;
         }

         if (setting instanceof MatrixSetting v7 && v3.isJsonArray()) {
            ArrayList v16 = new ArrayList();

            for (JsonElement v18 : v3.getAsJsonArray()) {
               v16.add(v18.getAsString());
            }

            v7.fromRows(v16);
            return;
         }

         if (setting instanceof BooleanSetting v8) {
            v8.set(v3.getAsBoolean());
         } else if (setting instanceof Rf v9) {
            v9.set(v3.getAsBoolean());
         } else if (setting instanceof SliderSetting v10) {
            v10.set(v3.getAsFloat());
         } else if (setting instanceof ModeSetting v11) {
            v11.set(v3.getAsString());
         } else if (setting instanceof Yf v12) {
            v12.set(v3.getAsString());
         } else if (setting instanceof SettingVisibility v13) {
            try {
               v13.set(v3.getAsInt());
            } catch (Exception v21) {
            }
         } else if (setting instanceof Tf v14) {
            try {
               if (v3.isJsonPrimitive() && v3.getAsJsonPrimitive().isNumber()) {
                  v14.set(v3.getAsInt());
               } else if (v3.isJsonPrimitive()) {
                  v14.set((int)Long.parseLong(v3.getAsString()));
               }
            } catch (Exception v22) {
            }
         } else if (setting instanceof StringSetting v15) {
            v15.set(v3.getAsString());
         }
      }
   }

   public void setup() {
      try {
         Files.createDirectories(CONFIG_DIR);
      } catch (IOException v5) {
         v5.printStackTrace();
      }

      EventManager result = Client.eventHandler();
      result.subscribe(this);
   }

   public boolean deleteConfig(String name) {
      Path path = this.configPath(name);
      if (path == null || this.isAutoConfig(name)) {
         return false;
      }
      try {
         return Files.deleteIfExists(path);
      } catch (IOException e) {
         return false;
      }
   }

   public ConfigInfo getInfo(String name) {
      Path path = this.configPath(name);
      if (path == null || !Files.isRegularFile(path)) {
         return null;
      }

      try {
         JsonObject config = this.parseConfig(Files.readString(path, StandardCharsets.UTF_8));
         if (config == null) return null;

         JsonObject modules = config.getAsJsonObject("modules");
         int moduleCount = 0;
         int enabledCount = 0;
         int settingCount = 0;
         for (var entry : modules.entrySet()) {
            JsonElement value = entry.getValue();
            if (!value.isJsonObject()) continue;
            JsonObject module = value.getAsJsonObject();
            moduleCount++;
            JsonElement enabled = module.get("enabled");
            if (enabled != null && enabled.isJsonPrimitive() && enabled.getAsJsonPrimitive().isBoolean()
                  && enabled.getAsBoolean()) {
               enabledCount++;
            }
            JsonElement settings = module.get("settings");
            if (settings != null && settings.isJsonObject()) {
               settingCount += settings.getAsJsonObject().size();
            }
         }
         return new ConfigInfo(moduleCount, enabledCount, settingCount, Files.size(path));
      } catch (IOException | RuntimeException e) {
         return null;
      }
   }

   private JsonObject parseConfig(String json) {
      if (json == null) {
         return null;
      }
      try {
         return this.parseConfig(JsonParser.parseString(json));
      } catch (RuntimeException e) {
         return null;
      }
   }

   private JsonObject parseConfig(JsonElement root) {
      if (root == null || !root.isJsonObject()) {
         return null;
      }
      JsonObject config = root.getAsJsonObject();
      JsonElement modules = config.get("modules");
      return modules != null && modules.isJsonObject() ? config : null;
   }

   private boolean writeAtomically(Path target, String contents) {
      Path temp = null;
      try {
         Files.createDirectories(target.getParent());
         temp = Files.createTempFile(target.getParent(), target.getFileName().toString(), ".tmp");
         Files.writeString(temp, contents, StandardCharsets.UTF_8);
         try {
            Files.move(temp, target, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
         } catch (AtomicMoveNotSupportedException e) {
            Files.move(temp, target, StandardCopyOption.REPLACE_EXISTING);
         }
         return true;
      } catch (IOException | RuntimeException e) {
         return false;
      } finally {
         if (temp != null) {
            try {
               Files.deleteIfExists(temp);
            } catch (IOException ignored) {
            }
         }
      }
   }

   /** Applies forward migrations to configs written by older client versions. */
   private void migrate(JsonObject config) {
      int version = config.has("version") ? config.get("version").getAsInt() : 0;
      if (version > SCHEMA_VERSION) {
         // Written by a newer build: fall through and load it best-effort.
         return;
      }
      // v0 -> v1 carried no structural change; the version stamp simply enables future migrations.
   }

   /** Copies an existing config aside before it is overwritten so the prior state can be restored. */
   private void snapshot(Path path) {
      if (!Files.isRegularFile(path)) {
         return;
      }
      Path backup = path.resolveSibling(path.getFileName() + ".bak");
      try {
         Files.copy(path, backup, StandardCopyOption.REPLACE_EXISTING);
      } catch (IOException ignored) {
      }
   }

   /** Path of the one-deep backup for a config, or null if the name is invalid. */
   public Path backupPath(String name) {
      Path path = this.configPath(name);
      return path == null ? null : path.resolveSibling(path.getFileName() + ".bak");
   }

   public boolean hasBackup(String name) {
      Path backup = this.backupPath(name);
      return backup != null && Files.isRegularFile(backup);
   }

   /** Names of every saved config that currently has a restorable backup. */
   public java.util.Set<String> configsWithBackup() {
      java.util.Set<String> names = new java.util.HashSet<>();
      for (String name : this.listConfigs()) {
         if (this.hasBackup(name)) {
            names.add(name);
         }
      }
      return names;
   }

   /** Restores the previous contents of a config, keeping the pre-restore state as the new backup. */
   public boolean restoreBackup(String name) {
      Path path = this.configPath(name);
      Path backup = this.backupPath(name);
      if (path == null || backup == null || !Files.isRegularFile(backup)) {
         return false;
      }
      try {
         JsonObject config = this.parseConfig(Files.readString(backup, StandardCharsets.UTF_8));
         if (config == null) {
            return false;
         }
         this.snapshot(path);
         return this.writeAtomically(path, GSON.toJson(config));
      } catch (IOException | RuntimeException e) {
         return false;
      }
   }

   private Path configPath(String name) {
      if (!this.isValidConfigName(name)) {
         return null;
      }
      Path directory = CONFIG_DIR.toAbsolutePath().normalize();
      Path path = directory.resolve(name + ".json").normalize();
      return path.startsWith(directory) ? path : null;
   }

   private boolean isValidConfigName(String name) {
      if (name == null || name.isEmpty() || name.length() > 64 || !name.equals(name.trim())
            || name.startsWith(".") || name.endsWith(".")) {
         return false;
      }
      for (int i = 0; i < name.length(); i++) {
         char c = name.charAt(i);
         if (!(c >= 'a' && c <= 'z') && !(c >= 'A' && c <= 'Z')
               && !(c >= '0' && c <= '9') && c != ' ' && c != '_' && c != '-' && c != '.') {
            return false;
         }
      }

      String deviceName = name.toUpperCase(Locale.ROOT);
      int dot = deviceName.indexOf('.');
      if (dot >= 0) {
         deviceName = deviceName.substring(0, dot);
      }
      return !deviceName.equals("CON") && !deviceName.equals("PRN") && !deviceName.equals("AUX")
            && !deviceName.equals("NUL") && !deviceName.matches("COM[1-9]") && !deviceName.matches("LPT[1-9]");
   }

   private boolean isAutoConfig(String name) {
      return AUTO_CONFIG.equalsIgnoreCase(name);
   }

   public List<String> listConfigs() {
      ArrayList v1 = new ArrayList();

      try (DirectoryStream v2 = Files.newDirectoryStream(CONFIG_DIR, "*.json")) {
         Iterator v3 = v2.iterator();

         while (v3.hasNext()) {

            Path v4 = (Path)v3.next();

            String v5 = v4.getFileName().toString();
            v1.add(v5.substring(0, v5.length() - 5));
         }
      } catch (IOException v11) {
         v11.printStackTrace();
      }

      return v1;
   }

   public record ConfigInfo(int moduleCount, int enabledModules, int settingCount, long sizeBytes) {}

   
}
