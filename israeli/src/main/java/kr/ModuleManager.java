/*
 * Decompiled with CFR 0.152.
 */
package kr;

import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kr.DiddyModule;
import kr.KeyEvent;
import kr.KeybindSetting;
import kr.Module;
import kr.ModuleCategory;
import kr.MouseEvent;

public class ModuleManager {
    private static final String[] MODULE_CLASSES = new String[]{"kr.PlayerEsp", "kr.SuspiciousEsp", "kr.AutoSell", "kr.RtpBaseFinder", "kr.HoleEsp", "kr.MobEsp", "kr.SkinProtect", "kr.AutoReconnect", "kr.AutoTotem", "kr.FakePay", "kr.AutoMine", "kr.AutoWalk", "kr.AutoHitCrystal", "kr.WeatherNotifier", "kr.SpawnerProtect", "kr.Fullbright", "kr.FreeLook", "kr.AutoLoot", "kr.AutoFirework", "kr.ChatMacro", "kr.SpearSwap", "kr.ElytraSwap", "kr.BlockEsp", "kr.Friends", "kr.StorageEsp", "kr.StaticHitboxes", "kr.TotemOffhand", "kr.DoubleAnchor", "kr.KryptonPlus", "kr.CordSnapper", "kr.AntiTrap", "kr.Hitbox", "kr.AutoClicker", "kr.NetheriteFinder", "kr.TargetHud", "kr.Sprint", "kr.AnchorMacro", "kr.LightFinder", "kr.Radio", "kr.AutoCrystal", "kr.Freecam", "kr.ItemDropper", "kr.SafeAnchor", "kr.SeedChunkFinder", "kr.MaceBomber", "kr.AutoTool", "kr.TriggerBot", "kr.KeyWindCharge", "kr.KeyPearl", "kr.ShieldBreaker", "kr.FastPlace", "kr.CrystalOptimizer", "kr.DiscordPresence", "kr.BlockEntityDebug", "kr.MaceSwap", "kr.AutoDoubleHand", "kr.RealHitbox", "kr.PlayerChunks", "kr.PrimeChunkFinder", "kr.AutoEat", "kr.OreSim", "kr.TunnelBaseFinder", "kr.HoverTotem", "kr.AutoShulkerBuy", "kr.NoHitDelay", "kr.AimAssist", "kr.JumpCircles", "kr.Hud", "kr.AutoSpawnerSell", "kr.AutoInvTotem", "kr.SwingSpeed", "kr.NameTags", "kr.FakeStats", "kr.Proxy", "kr.AutoShop", "kr.AutoJumpReset", "kr.ElytraGlide", "kr.AutoTpa", "kr.AutoLog", "kr.NameProtect", "kr.SusChunkFinder", "kr.PearlTrajectory", "kr.SpawnerFinder", "kr.Spotify", "kr.StaffDetector", "kr.UdRelog", "kr.CustomCape", "kr.SignalScanner", "kr.AntiEspEsp", "kr.AmethystBypass", "kr.FullChunkFinder", "kr.ShurraSusChunkFinder", "kr.InventoryProtector", "kr.RegionMap", "kr.ChunkScanner", "kr.BoatFly", "kr.Waypoints", "kr.Cosmetics", "kr.Ambience", "kr.ElytraDebug", "kr.MagicCarpet", "kr.ActivityInspector"};
    public Object bt;
    private final List<Module> modules;

    public ModuleManager() {
        this.bt = this.modules = new ArrayList<Module>();
        this.seedModules();
    }

    public List<Module> kx() {
        return this.modules;
    }

    public Module fs(String var1, int var2) {
        if (var1 == null) {
            return null;
        }
        for (Module var4 : this.modules) {
            Module var5;
            if (!(var4 instanceof Module) || !var1.equals(ModuleManager.moduleName(var5 = var4))) continue;
            return var5;
        }
        return var2 >= 0 && var2 < this.modules.size() && this.modules.get(var2) instanceof Module ? this.modules.get(var2) : null;
    }

    public List<Module> px() {
        return this.modules;
    }

    public List ocp(ModuleCategory var1) {
        if (var1 == null) {
            return this.modules;
        }
        ArrayList<Module> var2 = new ArrayList<Module>();
        for (Module var4 : this.modules) {
            if (!(var4 instanceof Module) || ModuleManager.moduleCategory(var4) != var1) continue;
            var2.add(var4);
        }
        return var2;
    }

    public Module is(Class var1) {
        if (var1 == null) {
            return null;
        }
        for (Module var3 : this.modules) {
            if (!var1.isInstance(var3)) continue;
            return var3;
        }
        return null;
    }

    public void ko(Module var1, int var2) {
        if (var1 != null) {
            try {
                var1.setKeybind(var2);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            var1.keybind = var2;
            ModuleManager.saveConfig();
        }
    }

    public void sr(KeyEvent var1) {
        int var2;
        if (var1 != null && var1.ubd != null && var1.wad == 1 && (var2 = var1.ubd.comp_4795()) != -1) {
            for (Module var4 : this.modules) {
                if (!(var4 instanceof Module)) continue;
                Module var5 = var4;
                ModuleManager.ab(var1, var5);
                if (!var1.ay()) continue;
                return;
            }
        }
    }

    public boolean handleKeybind(int var1) {
        if (var1 == -1) {
            return false;
        }
        for (Module var3 : this.modules) {
            Module var4;
            if (!(var3 instanceof Module) || !ModuleManager.matchesKeybind(var4 = var3, var1)) continue;
            ModuleManager.setModuleEnabled(var4, !ModuleManager.moduleEnabled(var4));
            ModuleManager.saveConfig();
            return true;
        }
        return false;
    }

    public void xu(MouseEvent var1) {
    }

    public static void ug(MouseEvent var0, Module var1) {
    }

    public static void ab(KeyEvent var0, Module var1) {
        int var2;
        if (var0 != null && var1 != null && var0.ubd != null && var0.wad == 1 && ModuleManager.matchesKeybind(var1, var2 = var0.ubd.comp_4795())) {
            ModuleManager.setModuleEnabled(var1, !ModuleManager.moduleEnabled(var1));
            var0.li();
        }
    }

    private static boolean matchesKeybind(Module var0, int var1) {
        if (var0 == null) {
            return false;
        }
        int var2 = var0.keybind;
        return var1 != -1 && var2 == var1 && !ModuleManager.isClickGuiModule(var0);
    }

    public static boolean mgn(ModuleCategory var0, Module var1) {
        return var1 != null && ModuleManager.moduleCategory(var1) == var0;
    }

    public static boolean jqc(String var0, Module var1) {
        return var1 != null && var0 != null && var0.equals(ModuleManager.moduleName(var1));
    }

    static void au(int var0) {
    }

    public void __jnt__init__335709356644597222__() {
    }

    public static void guard() {
    }

    private void seedModules() {
        if (this.modules.isEmpty()) {
            ModuleCategory[] var1;
            this.seedRealModules();
            if (this.modules.isEmpty() && (var1 = ModuleManager.categories()).length != 0) {
                this.add("KillAura", "Attacks nearby targets", 0, ModuleManager.category(var1, 0));
                this.add("AutoTotem", "Keeps a totem ready", 0, ModuleManager.category(var1, 0));
                this.add("Velocity", "Adjusts knockback", 0, ModuleManager.category(var1, 0));
                this.add("Speed", "Movement speed module", 0, ModuleManager.category(var1, 1));
                this.add("Fly", "Air movement module", 0, ModuleManager.category(var1, 1));
                this.add("NoFall", "Prevents fall damage", 0, ModuleManager.category(var1, 1));
                this.add("ESP", "Highlights entities", 0, ModuleManager.category(var1, 2));
                this.add("Fullbright", "Raises world brightness", 0, ModuleManager.category(var1, 2));
                this.add("HUD", "Draws the client overlay", 0, ModuleManager.category(var1, 2));
                this.add("Scaffold", "Places blocks while moving", 0, ModuleManager.category(var1, 4));
                this.add("ChestStealer", "Moves chest items quickly", 0, ModuleManager.category(var1, 3));
                this.add("ClickGUI", "Opens this screen", 344, ModuleManager.category(var1, 5));
            }
        }
    }

    private void add(String var1, String var2, int var3, ModuleCategory var4) {
        if (var4 != null) {
            try {
                DiddyModule var5 = new DiddyModule(var1, var2, var3, var4);
                ModuleManager.ensureKeybindSetting(var5);
                this.modules.add(var5);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    private void seedRealModules() {
        ClassLoader var1 = ModuleManager.class.getClassLoader();
        for (String var5 : MODULE_CLASSES) {
            try {
                Class<?> var6 = Class.forName(var5, true, var1);
                if (!Module.class.isAssignableFrom(var6)) continue;
                Constructor<?> var7 = var6.getDeclaredConstructor(new Class[0]);
                var7.setAccessible(true);
                Object var8 = var7.newInstance(new Object[0]);
                Module var9 = (Module)var8;
                ModuleManager.ensureKeybindSetting(var9);
                this.modules.add(var9);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    private static ModuleCategory[] categories() {
        try {
            return ModuleCategory.values();
        }
        catch (Throwable var1) {
            return new ModuleCategory[0];
        }
    }

    private static ModuleCategory category(ModuleCategory[] var0, int var1) {
        return var0.length == 0 ? null : var0[Math.floorMod(var1, var0.length)];
    }

    public static String moduleName(Module var0) {
        try {
            String var1 = var0.getName();
            if (var1 != null) {
                return var1;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return var0.name;
    }

    public static String moduleDescription(Module var0) {
        try {
            String var1 = var0.getDescription();
            if (var1 != null) {
                return var1;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return var0.description == null ? "" : var0.description;
    }

    public static ModuleCategory moduleCategory(Module var0) {
        try {
            return var0.getCategory();
        }
        catch (Throwable var2) {
            return var0.category;
        }
    }

    public static boolean moduleEnabled(Module var0) {
        return var0 != null && var0.enabled;
    }

    public static void setModuleEnabled(Module var0, boolean var1) {
        try {
            var0.setEnabled(var1);
        }
        catch (Throwable var3) {
            var0.enabled = var1;
        }
    }

    public static void ensureKeybindSetting(Module var0) {
        if (var0 != null && !ModuleManager.isClickGuiModule(var0)) {
            try {
                List var1 = var0.getSettings();
                KeybindSetting var2 = null;
                Iterator var3 = var1.iterator();
                while (var3.hasNext()) {
                    KeybindSetting var5;
                    Object e = var3.next();
                    if (!(e instanceof KeybindSetting) || !ModuleManager.isModuleKeybindSetting(var5 = (KeybindSetting)e)) continue;
                    if (var2 == null) {
                        var2 = var5;
                        continue;
                    }
                    var3.remove();
                }
                if (var2 == null) {
                    var2 = new KeybindSetting("Keybind", var0.keybind, true);
                    var0.addSetting(var2);
                }
                ModuleManager.registerKeybindSetting(var2, var0);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    public static void syncKeybindFromSetting(Module var0) {
        if (var0 != null) {
            try {
                for (Object var2 : var0.getSettings()) {
                    KeybindSetting var3;
                    if (!(var2 instanceof KeybindSetting) || !ModuleManager.isModuleKeybindSetting(var3 = (KeybindSetting)var2)) continue;
                    int var4 = var3.fh();
                    try {
                        var0.setKeybind(var4);
                    }
                    catch (Throwable throwable) {
                        // empty catch block
                    }
                    var0.keybind = var4;
                    return;
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    public static void syncKeybindSetting(Module var0) {
        if (var0 != null) {
            try {
                for (Object var2 : var0.getSettings()) {
                    KeybindSetting var3;
                    if (!(var2 instanceof KeybindSetting) || !ModuleManager.isModuleKeybindSetting(var3 = (KeybindSetting)var2)) continue;
                    var3.zzu(var0.keybind);
                    return;
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    private static boolean isClickGuiModule(Module var0) {
        String var1 = ModuleManager.moduleName(var0);
        return "Krypton+".equalsIgnoreCase(var1) || "ClickGUI".equalsIgnoreCase(var1) || "kr.KryptonPlus".equals(var0.getClass().getName());
    }

    private static boolean isModuleKeybindSetting(KeybindSetting var0) {
        if (var0 == null) {
            return false;
        }
        try {
            if (var0.uct()) {
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            String var1 = var0.getName();
            if ("Keybind".equalsIgnoreCase(var1)) {
                return true;
            }
        }
        catch (Throwable var1) {
            // empty catch block
        }
        try {
            return "Keybind".equalsIgnoreCase(var0.name);
        }
        catch (Throwable var2) {
            return false;
        }
    }

    private static void saveConfig() {
        try {
            Class.forName("dev.krypton.diddy.DiddyEntrypoint").getMethod("saveConfig", new Class[0]).invoke(null, new Object[0]);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void registerKeybindSetting(Object var0, Module var1) {
        try {
            Class.forName("dev.krypton.diddy.DiddyEntrypoint").getMethod("registerKeybindSetting", Object.class, Object.class).invoke(null, var0, var1);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

