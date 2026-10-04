/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  com.google.gson.JsonPrimitive
 */
package kr;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.Reader;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;
import kr.CategoryEntry;
import kr.ConfigScreen;
import kr.CryptoMode;
import kr.KeybindSetting;
import kr.KryptonClient;
import kr.Module;
import kr.ModuleCategory;
import kr.ModuleManager;
import kr.SearchResult;
import kr.Setting;

public class ConfigManager {
    private static final String[] CATEGORY_NAMES = new String[]{"Krypton", "Krypton", "Krypton", "Krypton", "Krypton", "Krypton"};
    private static final String[][] MODULE_ROWS = new String[][]{{"KillAura", "Attacks nearby targets", "0"}, {"AutoTotem", "Keeps a totem ready", "0"}, {"Velocity", "Adjusts knockback", "0"}, {"Speed", "Movement speed module", "1"}, {"Fly", "Air movement module", "1"}, {"NoFall", "Prevents fall damage", "1"}, {"ESP", "Highlights entities", "2"}, {"Fullbright", "Raises world brightness", "2"}, {"HUD", "Draws the client overlay", "2"}, {"ChestStealer", "Moves chest items quickly", "3"}, {"Scaffold", "Places blocks while moving", "4"}, {"ClickGUI", "Opens this screen", "5"}};
    public JsonObject leg = new JsonObject();
    private final Path configDir = Path.of(System.getProperty("user.dir", "."), "config", "kryptonplus");
    private final Path activeProfilePath = this.configDir.resolve("active-profile.txt");
    private Path configPath = this.readActiveConfigPath();

    public ConfigManager() {
        this.loadFromDisk();
    }

    public String ns() {
        return this.nck(false).toString();
    }

    public String cg() {
        return this.nck(true).toString();
    }

    public JsonObject nck(boolean var1) {
        JsonObject var2 = this.leg == null ? new JsonObject() : this.leg.deepCopy();
        JsonObject var3 = new JsonObject();
        for (Object var5 : ConfigManager.modules()) {
            if (!(var5 instanceof Module)) continue;
            Module var6 = (Module)var5;
            String var7 = ModuleManager.moduleName(var6);
            var3.add(var7 != null && !var7.isBlank() ? var7 : var6.getClass().getName(), (JsonElement)this.moduleToJson(var6, var1));
        }
        var2.add("modules", (JsonElement)var3);
        return var2;
    }

    public void lp(Setting var1, Module var2) {
        try {
            var1.l();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        this.saveCurrent();
    }

    public void za() {
        this.saveCurrent();
        ConfigManager.publishGuiData(null);
    }

    public void cq(String var1, boolean var2) {
        this.rzs(var1, var2, false);
    }

    public void rzs(String var1, boolean var2, boolean var3) {
        if (var2) {
            this.saveProfile(var1, var3);
        } else {
            this.loadProfileOrJson(var1);
        }
    }

    public void fz(Setting var1, JsonElement var2, Module var3) {
        if (var1 != null && var2 != null && !var2.isJsonNull()) {
            try {
                var1.vz(var2);
                ConfigManager.applySettingValue(var1, var2);
                var1.l();
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    public void hsx(Setting var1, JsonObject var2) {
        if (var1 != null && var2 != null) {
            try {
                var2.add(ConfigManager.settingName(var1), ConfigManager.settingToJson(var1));
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    public void yw(CryptoMode var1, byte[] ... var2) {
    }

    public void ppu(int var1) {
        this.loadProfileByIndex(var1);
    }

    public void ddc(int var1, String var2) {
        if (var2 != null && !var2.isBlank()) {
            this.saveProfile(var2, false);
        }
        ConfigManager.publishGuiData(var2);
    }

    public void yt(int var1) {
        this.saveProfileByIndex(var1);
        ConfigManager.publishGuiData(null);
    }

    public void zr(int var1) {
        this.deleteProfileByIndex(var1);
        ConfigManager.publishGuiData(null);
    }

    public void djd(int var1) {
        this.loadProfileByIndex(var1);
        ConfigManager.publishGuiData(null);
    }

    public void sp(String var1) {
        this.saveProfile(var1, false);
        ConfigManager.publishGuiData(var1);
    }

    public void by(String var1) {
        this.loadProfileOrJson(var1);
        ConfigManager.publishGuiData(var1);
    }

    public void ghp() {
        this.loadProfileOrJson("default");
        ConfigManager.publishGuiData(null);
    }

    public void ucc() {
        this.saveProfile("default", false);
        ConfigManager.publishGuiData(null);
    }

    public void vd(String var1) {
        this.deleteProfile(var1);
        ConfigManager.publishGuiData(var1);
    }

    public int dgx(String var1) {
        return 0;
    }

    public List svi(String var1) {
        return ConfigManager.categoryRows();
    }

    public List ppn(String var1) {
        return ConfigManager.moduleRows(var1);
    }

    private static ArrayList categoryRows() {
        ArrayList<CategoryEntry> var0 = new ArrayList<CategoryEntry>();
        ModuleCategory[] var1 = ConfigManager.categories();
        if (var1.length != 0) {
            for (int var3 = 0; var3 < var1.length; ++var3) {
                var0.add(new CategoryEntry(var3, ConfigManager.categoryName(var1[var3], var3), 0L));
            }
            return var0;
        }
        for (int var2 = 0; var2 < CATEGORY_NAMES.length; ++var2) {
            var0.add(new CategoryEntry(var2, CATEGORY_NAMES[var2], 0L));
        }
        return var0;
    }

    private static ArrayList moduleRows(String var0) {
        ArrayList<SearchResult> var1 = new ArrayList<SearchResult>();
        String var2 = var0 == null ? "" : var0.trim().toLowerCase();
        List var3 = ConfigManager.modules();
        if (!var3.isEmpty()) {
            for (int var11 = 0; var11 < var3.size(); ++var11) {
                ModuleCategory var9;
                Object e = var3.get(var11);
                if (!(e instanceof Module)) continue;
                Module var6 = (Module)e;
                String var7 = ConfigManager.safe(ModuleManager.moduleName(var6));
                String var8 = ConfigManager.safe(ModuleManager.moduleDescription(var6));
                String var10 = ConfigManager.categoryName(var9, (var9 = ModuleManager.moduleCategory(var6)) == null ? 0 : var9.ordinal());
                if (!var2.isEmpty() && !var7.toLowerCase().contains(var2) && !var8.toLowerCase().contains(var2) && !var10.toLowerCase().contains(var2)) continue;
                var1.add(new SearchResult(var11, var7, var8, var9 == null ? 0 : var9.ordinal()));
            }
            return var1;
        }
        for (int var4 = 0; var4 < MODULE_ROWS.length; ++var4) {
            String[] var5 = MODULE_ROWS[var4];
            if (!var2.isEmpty() && !var5[0].toLowerCase().contains(var2) && !var5[1].toLowerCase().contains(var2) && !CATEGORY_NAMES[Integer.parseInt(var5[2])].toLowerCase().contains(var2)) continue;
            var1.add(new SearchResult(var4, var5[0], var5[1], Integer.parseInt(var5[2])));
        }
        return var1;
    }

    private static List modules() {
        KryptonClient kryptonClient = KryptonClient.euq;
        if (kryptonClient instanceof KryptonClient) {
            KryptonClient var1 = kryptonClient;
            try {
                ModuleManager moduleManager = var1.bs;
                if (moduleManager instanceof ModuleManager) {
                    ModuleManager var3 = moduleManager;
                    return var3.kx();
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return Collections.emptyList();
    }

    private static ModuleCategory[] categories() {
        try {
            return ModuleCategory.values();
        }
        catch (Throwable var1) {
            return new ModuleCategory[0];
        }
    }

    private static String categoryName(ModuleCategory var0, int var1) {
        return "Krypton";
    }

    private static String safe(String var0) {
        return var0 == null ? "" : var0;
    }

    private static void publishGuiData(String var0) {
        ConfigScreen var1 = ConfigManager.currentGui();
        if (var1 != null) {
            var1.ds(0, ConfigManager.categoryRows());
            var1.ehf(ConfigManager.moduleRows(var0));
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static ConfigScreen currentGui() {
        Object var2;
        Object object = KryptonClient.euq;
        if (!(object instanceof KryptonClient)) return null;
        KryptonClient var1 = object;
        object = var1.ql;
        if (!(object instanceof ConfigScreen)) return null;
        Object object2 = var2 = object;
        return object2;
    }

    public static void guard() {
    }

    public void applyConfig() {
        this.applyJson(this.leg);
    }

    private void applyJson(JsonObject var1) {
        JsonObject var2 = ConfigManager.object(var1, "modules");
        if (var2 != null) {
            for (Object var4 : ConfigManager.modules()) {
                JsonElement var9;
                if (!(var4 instanceof Module)) continue;
                Module var5 = (Module)var4;
                String var6 = ModuleManager.moduleName(var5);
                JsonObject var7 = ConfigManager.object(var2, var6);
                if (var7 == null) {
                    var7 = ConfigManager.object(var2, var5.getClass().getName());
                }
                if (var7 == null) continue;
                JsonElement var8 = var7.get("enabled");
                if (var8 != null && var8.isJsonPrimitive() && var8.getAsJsonPrimitive().isBoolean()) {
                    ModuleManager.setModuleEnabled(var5, var8.getAsBoolean());
                }
                if ((var9 = var7.get("key")) != null && var9.isJsonPrimitive() && var9.getAsJsonPrimitive().isNumber()) {
                    int var10 = var9.getAsInt();
                    try {
                        var5.setKeybind(var10);
                    }
                    catch (Throwable throwable) {
                        // empty catch block
                    }
                    var5.keybind = var10;
                }
                ModuleManager.ensureKeybindSetting(var5);
                ModuleManager.syncKeybindSetting(var5);
                JsonObject var13 = ConfigManager.object(var7, "settings");
                if (var13 == null) continue;
                this.applySettings(var5, var13);
            }
        }
    }

    public void saveCurrent() {
        this.leg = this.nck(false);
        this.saveToDisk();
    }

    private JsonObject moduleToJson(Module var1, boolean var2) {
        ModuleManager.ensureKeybindSetting(var1);
        JsonObject var3 = new JsonObject();
        var3.addProperty("enabled", Boolean.valueOf(ModuleManager.moduleEnabled(var1)));
        var3.addProperty("key", (Number)var1.keybind);
        var3.addProperty("class", var1.getClass().getName());
        JsonObject var4 = new JsonObject();
        JsonArray var5 = new JsonArray();
        try {
            for (Object e : var1.getSettings()) {
                Setting var13;
                if (!(e instanceof Setting) || ConfigManager.isModuleKeybindSetting(var13 = (Setting)e)) continue;
                Setting var8 = var13;
                if (var2) {
                    try {
                        if (!var8.s()) {
                            continue;
                        }
                    }
                    catch (Throwable throwable) {}
                }
                JsonElement var9 = ConfigManager.settingToJson(var8);
                var4.add(ConfigManager.settingName(var8), var9);
                JsonObject var10 = new JsonObject();
                var10.addProperty("name", ConfigManager.settingName(var8));
                var10.addProperty("field", var8.name);
                var10.addProperty("class", var8.getClass().getName());
                var10.add("value", var9);
                var5.add((JsonElement)var10);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        var3.add("settings", (JsonElement)var4);
        var3.add("settingsList", (JsonElement)var5);
        return var3;
    }

    private void applySettings(Module var1, JsonObject var2) {
        JsonArray var3 = null;
        try {
            JsonElement var5;
            JsonObject var4 = this.findSavedModule(var1);
            JsonElement jsonElement = var5 = var4 == null ? null : var4.get("settingsList");
            if (var5 != null && var5.isJsonArray()) {
                var3 = var5.getAsJsonArray();
            }
        }
        catch (Throwable var4) {
            // empty catch block
        }
        try {
            int var11 = 0;
            for (Object var6 : var1.getSettings()) {
                Setting var7;
                if (!(var6 instanceof Setting) || ConfigManager.isModuleKeybindSetting(var7 = (Setting)var6)) continue;
                JsonElement var8 = var2.get(ConfigManager.settingName(var7));
                if (var8 == null) {
                    var8 = var2.get(var7.name);
                }
                if (var8 == null) {
                    var8 = ConfigManager.valueFromSettingsList(var3, var7, var11);
                }
                this.fz(var7, var8, var1);
                ++var11;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private JsonObject findSavedModule(Module var1) {
        JsonObject var2 = ConfigManager.object(this.leg, "modules");
        if (var2 != null && var1 != null) {
            String var3 = ModuleManager.moduleName(var1);
            JsonObject var4 = ConfigManager.object(var2, var3);
            if (var4 == null) {
                var4 = ConfigManager.object(var2, var1.getClass().getName());
            }
            return var4;
        }
        return null;
    }

    private static JsonElement valueFromSettingsList(JsonArray var0, Setting var1, int var2) {
        if (var0 != null && var1 != null) {
            JsonElement var7;
            String var3 = ConfigManager.settingName(var1);
            String var4 = var1.name;
            String var5 = var1.getClass().getName();
            JsonObject var6 = null;
            if (var2 >= 0 && var2 < var0.size() && (var7 = var0.get(var2)) != null && var7.isJsonObject() && ConfigManager.matchesSettingEntry(var6 = var7.getAsJsonObject(), var3, var4, var5)) {
                return var6.get("value");
            }
            for (JsonElement var8 : var0) {
                JsonObject var9;
                if (var8 == null || !var8.isJsonObject() || !ConfigManager.matchesSettingEntry(var9 = var8.getAsJsonObject(), var3, var4, var5)) continue;
                return var9.get("value");
            }
            return null;
        }
        return null;
    }

    private static boolean matchesSettingEntry(JsonObject var0, String var1, String var2, String var3) {
        if (var0 == null) {
            return false;
        }
        String var4 = ConfigManager.string(var0, "class");
        if (var4 != null && var3 != null && !var4.equals(var3)) {
            return false;
        }
        String var5 = ConfigManager.string(var0, "name");
        String var6 = ConfigManager.string(var0, "field");
        return var5 != null && var5.equals(var1) || var6 != null && var6.equals(var2);
    }

    private static String string(JsonObject var0, String var1) {
        JsonElement var2 = var0 == null ? null : var0.get(var1);
        return var2 != null && var2.isJsonPrimitive() && var2.getAsJsonPrimitive().isString() ? var2.getAsString() : null;
    }

    private void saveProfile(String var1, boolean var2) {
        String var3 = ConfigManager.normalizeProfileName(var1);
        this.configPath = this.configDir.resolve(var3 + ".json");
        this.leg = this.nck(var2);
        this.saveToDisk();
    }

    private void loadProfileOrJson(String var1) {
        if (var1 != null && var1.trim().startsWith("{")) {
            try {
                JsonElement var4 = JsonParser.parseString((String)var1);
                if (var4 != null && var4.isJsonObject()) {
                    this.leg = var4.getAsJsonObject();
                    this.applyJson(this.leg);
                    this.saveToDisk();
                }
            }
            catch (Throwable var4) {}
        } else {
            String var2 = ConfigManager.normalizeProfileName(var1);
            this.configPath = this.configDir.resolve(var2 + ".json");
            this.loadFromDisk();
            this.applyConfig();
        }
    }

    private void loadProfileByIndex(int var1) {
        Path var2 = this.profileByIndex(var1);
        if (var2 != null) {
            this.configPath = var2;
            this.loadFromDisk();
            this.applyConfig();
        }
    }

    private void saveProfileByIndex(int var1) {
        Path var2 = this.profileByIndex(var1);
        if (var2 != null) {
            this.configPath = var2;
        }
        this.saveCurrent();
    }

    private void deleteProfileByIndex(int var1) {
        Path var2 = this.profileByIndex(var1);
        if (var2 != null) {
            this.deleteProfile(var2.getFileName().toString().replaceFirst("\\.json$", ""));
        }
    }

    private void deleteProfile(String var1) {
        try {
            Files.deleteIfExists(this.configDir.resolve(ConfigManager.normalizeProfileName(var1) + ".json"));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private Path profileByIndex(int var1) {
        try {
            List<Path> var2 = this.listProfiles();
            if (var1 >= 0 && var1 < var2.size()) {
                return var2.get(var1);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private List<Path> listProfiles() throws IOException {
        if (!Files.isDirectory(this.configDir, new LinkOption[0])) {
            return Collections.emptyList();
        }
        try (Stream<Path> var1 = Files.list(this.configDir);){
            List<Path> list = var1.filter(var0 -> var0.getFileName().toString().endsWith(".json")).sorted(Comparator.comparing(var0 -> var0.getFileName().toString())).toList();
            return list;
        }
    }

    private void loadFromDisk() {
        try {
            if (!Files.isRegularFile(this.configPath, new LinkOption[0])) {
                this.leg = new JsonObject();
                return;
            }
            try (BufferedReader var1 = Files.newBufferedReader(this.configPath, StandardCharsets.UTF_8);){
                JsonElement var2 = JsonParser.parseReader((Reader)var1);
                this.leg = var2 != null && var2.isJsonObject() ? var2.getAsJsonObject() : new JsonObject();
            }
        }
        catch (Throwable var6) {
            this.leg = new JsonObject();
        }
    }

    private void saveToDisk() {
        try {
            Files.createDirectories(this.configPath.getParent(), new FileAttribute[0]);
            try (BufferedWriter var1 = Files.newBufferedWriter(this.configPath, StandardCharsets.UTF_8, new OpenOption[0]);){
                var1.write(this.leg == null ? "{}" : this.leg.toString());
            }
            Files.writeString(this.activeProfilePath, (CharSequence)ConfigManager.profileName(this.configPath), StandardCharsets.UTF_8, new OpenOption[0]);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private Path readActiveConfigPath() {
        try {
            String var1;
            if (Files.isRegularFile(this.activeProfilePath, new LinkOption[0]) && !(var1 = Files.readString(this.activeProfilePath, StandardCharsets.UTF_8).trim()).isBlank()) {
                return this.configDir.resolve(ConfigManager.normalizeProfileName(var1) + ".json");
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return this.configDir.resolve("default.json");
    }

    private static JsonObject object(JsonObject var0, String var1) {
        if (var0 != null && var1 != null) {
            JsonElement var2 = var0.get(var1);
            return var2 != null && var2.isJsonObject() ? var2.getAsJsonObject() : null;
        }
        return null;
    }

    private static String settingName(Setting var0) {
        try {
            String var1 = var0.getName();
            if (var1 != null && !var1.isBlank()) {
                return var1;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            if (var0.name != null && !var0.name.isBlank()) {
                return var0.name;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return var0.getClass().getName();
    }

    private static JsonElement settingToJson(Setting var0) {
        JsonElement var1 = ConfigManager.pickerSettingToJson(var0);
        if (var1 != null) {
            return var1;
        }
        try {
            JsonElement var2 = var0.r();
            if (var2 != null) {
                return var2;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return ConfigManager.reflectiveSettingJson(var0);
    }

    private static JsonElement pickerSettingToJson(Setting var0) {
        if (var0 == null) {
            return null;
        }
        String var1 = var0.getClass().getName();
        if ("kr.BlockColorSetting".equals(var1) || "kr.EntityColorSetting".equals(var1)) {
            return ConfigManager.colorMapSettingToJson(var0, var1);
        }
        return !"kr.BlockSetSetting".equals(var1) && !"kr.BlockEntrySetSetting".equals(var1) && !"kr.MultiSelectSetting".equals(var1) ? null : ConfigManager.setSettingToJson(var0, var1);
    }

    private static JsonObject colorMapSettingToJson(Setting var0, String var1) {
        Map<?, ?> var5;
        JsonObject var2 = new JsonObject();
        Map<?, ?> var3 = ConfigManager.mapField(var0, "jky");
        Map<?, ?> var4 = ConfigManager.mapField(var0, "ta");
        Map<?, ?> map = var5 = var3 != null ? var3 : var4;
        if (var5 == null) {
            return var2;
        }
        for (Map.Entry<?, ?> var7 : var5.entrySet()) {
            String var8 = ConfigManager.pickerId(var1, var7.getKey());
            if (var8 == null || var8.isBlank()) continue;
            var2.add(var8, (JsonElement)ConfigManager.colorJson(var7.getValue()));
        }
        return var2;
    }

    private static JsonArray setSettingToJson(Setting var0, String var1) {
        Set<?> var5;
        JsonArray var2 = new JsonArray();
        Set<?> var3 = ConfigManager.setField(var0, "bm");
        Set<?> var4 = ConfigManager.setField(var0, "vngs");
        Set<?> set = var5 = var3 != null ? var3 : var4;
        if (var5 == null) {
            return var2;
        }
        ArrayList<String> var6 = new ArrayList<String>();
        for (Object var8 : var5) {
            String var9 = ConfigManager.pickerId(var1, var8);
            if (var9 == null || var9.isBlank()) continue;
            var6.add(var9);
        }
        Collections.sort(var6);
        for (String var11 : var6) {
            var2.add(var11);
        }
        return var2;
    }

    private static Map<?, ?> mapField(Object var0, String var1) {
        try {
            Map var3;
            Object object = var0.getClass().getField(var1).get(var0);
            return object instanceof Map ? (var3 = (Map)object) : null;
        }
        catch (Throwable var4) {
            return null;
        }
    }

    private static Set<?> setField(Object var0, String var1) {
        try {
            Set var3;
            Object object = var0.getClass().getField(var1).get(var0);
            return object instanceof Set ? (var3 = (Set)object) : null;
        }
        catch (Throwable var4) {
            return null;
        }
    }

    private static String pickerId(String var0, Object var1) {
        String var2;
        if (var1 == null) {
            return null;
        }
        switch (var0) {
            case "kr.BlockColorSetting": 
            case "kr.BlockSetSetting": {
                String string = "jnh";
                break;
            }
            case "kr.EntityColorSetting": {
                String string = "fbo";
                break;
            }
            default: {
                String string = var2 = null;
            }
        }
        if (var2 != null) {
            try {
                Class<?> var10 = Class.forName(var0, true, ConfigManager.class.getClassLoader());
                for (Method var7 : var10.getMethods()) {
                    Object var8;
                    if (!var7.getName().equals(var2) || var7.getParameterCount() != 1 || !var7.getParameterTypes()[0].isAssignableFrom(var1.getClass()) || (var8 = var7.invoke(null, var1)) == null) continue;
                    return var8.toString();
                }
            }
            catch (Throwable var10) {
                // empty catch block
            }
        }
        String var11 = var1.toString();
        int var13 = var11.indexOf(123);
        int var14 = var11.indexOf(125, var13 + 1);
        return var13 >= 0 && var14 > var13 ? var11.substring(var13 + 1, var14) : var11;
    }

    private static JsonObject colorJson(Object var0) {
        JsonObject var1 = new JsonObject();
        var1.addProperty("r", (Number)ConfigManager.colorComponent(var0, "kfl", 255));
        var1.addProperty("g", (Number)ConfigManager.colorComponent(var0, "smq", 255));
        var1.addProperty("b", (Number)ConfigManager.colorComponent(var0, "gx", 255));
        var1.addProperty("a", (Number)ConfigManager.colorComponent(var0, "qg", 255));
        return var1;
    }

    private static int colorComponent(Object var0, String var1, int var2) {
        if (var0 == null) {
            return var2;
        }
        try {
            return var0.getClass().getField(var1).getInt(var0);
        }
        catch (Throwable var4) {
            return var2;
        }
    }

    private static void applySettingValue(Setting var0, JsonElement var1) {
        if (var0 != null && var1 != null && !var1.isJsonNull()) {
            String var2 = var0.getClass().getName();
            try {
                if (var1.isJsonPrimitive()) {
                    JsonPrimitive var9 = var1.getAsJsonPrimitive();
                    if (var9.isBoolean()) {
                        boolean var13 = var9.getAsBoolean();
                        if ("kr.BooleanSetting".equals(var2)) {
                            ConfigManager.setBooleanField(var0, "mkk", var13);
                            ConfigManager.setBooleanField(var0, "wbf", var13);
                        }
                        return;
                    }
                    if (var9.isNumber()) {
                        double var12 = var9.getAsDouble();
                        if ("kr.NumberSetting".equals(var2)) {
                            ConfigManager.setDoubleField(var0, "cyo", var12);
                            ConfigManager.setDoubleField(var0, "hf", var12);
                        } else if ("kr.KeybindSetting".equals(var2)) {
                            int var6 = var9.getAsInt();
                            ConfigManager.setIntField(var0, "pt", var6);
                            ConfigManager.setIntField(var0, "upv", var6);
                        } else if ("kr.EnumSetting".equals(var2)) {
                            int var14 = var9.getAsInt();
                            ConfigManager.setIntField(var0, "jkm", var14);
                            ConfigManager.setIntField(var0, "dy", var14);
                        }
                        return;
                    }
                    if (var9.isString() && "kr.StringSetting".equals(var2)) {
                        String var11 = var9.getAsString();
                        ConfigManager.setObjectField(var0, "wz", var11);
                        ConfigManager.setObjectField(var0, "ko", var11);
                    }
                    return;
                }
                if (var1.isJsonObject()) {
                    JsonObject var3 = var1.getAsJsonObject();
                    if ("kr.BoundsSetting".equals(var2)) {
                        ConfigManager.setIntField(var0, "zyv", ConfigManager.intValue(var3, "x", -1));
                        ConfigManager.setIntField(var0, "jcu", ConfigManager.intValue(var3, "y", -1));
                        return;
                    }
                    if ("kr.ColorSetting".equals(var2)) {
                        Object var10 = ConfigManager.colorValue(var3);
                        if (var10 != null) {
                            ConfigManager.setObjectField(var0, "v", var10);
                            ConfigManager.setObjectField(var0, "u", var10);
                        }
                        if (var3.has("hue")) {
                            ConfigManager.setDoubleField(var0, "dc", var3.get("hue").getAsDouble());
                        }
                        return;
                    }
                }
                if (var1.isJsonArray() && "kr.StringListSetting".equals(var2)) {
                    ArrayList<String> var8 = new ArrayList<String>();
                    for (JsonElement var5 : var1.getAsJsonArray()) {
                        if (var5 == null || !var5.isJsonPrimitive()) continue;
                        var8.add(var5.getAsString());
                    }
                    ConfigManager.setObjectField(var0, "ud", var8);
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    private static int intValue(JsonObject var0, String var1, int var2) {
        try {
            JsonElement var3 = var0.get(var1);
            return var3 == null ? var2 : var3.getAsInt();
        }
        catch (Throwable var4) {
            return var2;
        }
    }

    private static Object colorValue(JsonObject var0) {
        try {
            Class<?> var1 = Class.forName("kr.KryptonColor", true, ConfigManager.class.getClassLoader());
            return var1.getConstructor(Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE).newInstance(ConfigManager.intValue(var0, "r", 255), ConfigManager.intValue(var0, "g", 255), ConfigManager.intValue(var0, "b", 255), ConfigManager.intValue(var0, "a", 255));
        }
        catch (Throwable var2) {
            return null;
        }
    }

    private static void setBooleanField(Object var0, String var1, boolean var2) {
        try {
            Field var3 = var0.getClass().getField(var1);
            var3.setBoolean(var0, var2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void setIntField(Object var0, String var1, int var2) {
        try {
            Field var3 = var0.getClass().getField(var1);
            var3.setInt(var0, var2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void setDoubleField(Object var0, String var1, double var2) {
        try {
            Field var4 = var0.getClass().getField(var1);
            var4.setDouble(var0, var2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void setObjectField(Object var0, String var1, Object var2) {
        try {
            Field var3 = var0.getClass().getField(var1);
            var3.set(var0, var2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static JsonElement reflectiveSettingJson(Setting var0) {
        JsonObject var1 = new JsonObject();
        try {
            for (Field var5 : var0.getClass().getFields()) {
                if (Modifier.isStatic(var5.getModifiers())) continue;
                Class<?> var6 = var5.getType();
                if (var6 == String.class) {
                    Object var7 = var5.get(var0);
                    if (var7 == null) continue;
                    var1.addProperty(var5.getName(), var7.toString());
                    continue;
                }
                if (var6 == Boolean.TYPE || var6 == Boolean.class) {
                    var1.addProperty(var5.getName(), Boolean.valueOf(var5.getBoolean(var0)));
                    continue;
                }
                if (var6 == Integer.TYPE || var6 == Integer.class) {
                    var1.addProperty(var5.getName(), (Number)var5.getInt(var0));
                    continue;
                }
                if (var6 == Long.TYPE || var6 == Long.class) {
                    var1.addProperty(var5.getName(), (Number)var5.getLong(var0));
                    continue;
                }
                if (var6 != Float.TYPE && var6 != Float.class && var6 != Double.TYPE && var6 != Double.class) continue;
                var1.addProperty(var5.getName(), (Number)var5.getDouble(var0));
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return var1;
    }

    private static String normalizeProfileName(String var0) {
        String var1 = var0 != null && !var0.isBlank() ? var0.trim() : "default";
        var1 = var1.replace('\\', '_').replace('/', '_').replace(':', '_');
        var1 = var1.replaceAll("[^A-Za-z0-9._ -]", "_").trim();
        return var1.isBlank() ? "default" : var1;
    }

    private static String profileName(Path var0) {
        return var0 != null && var0.getFileName() != null ? var0.getFileName().toString().replaceFirst("\\.json$", "") : "default";
    }

    private static boolean isModuleKeybindSetting(Setting var0) {
        try {
            KeybindSetting var1;
            if (var0 instanceof KeybindSetting && (var1 = (KeybindSetting)var0).uct()) {
                return true;
            }
        }
        catch (Throwable var1) {
            // empty catch block
        }
        try {
            String var4 = ConfigManager.settingName(var0);
            return "Keybind".equalsIgnoreCase(var4);
        }
        catch (Throwable var2) {
            return false;
        }
    }
}

