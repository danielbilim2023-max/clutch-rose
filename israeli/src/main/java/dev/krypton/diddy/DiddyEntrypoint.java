/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.fabricmc.api.ClientModInitializer
 *  net.fabricmc.api.ModInitializer
 *  net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint
 *  org.lwjgl.glfw.GLFW
 */
package dev.krypton.diddy;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint;
import org.lwjgl.glfw.GLFW;

public final class DiddyEntrypoint
implements PreLaunchEntrypoint,
ModInitializer,
ClientModInitializer {
    private static boolean lastRightShift;
    private static Object clientInstance;
    private static Object kryptonClient;
    private static long lastOpenFailureLog;
    private static int nkiRenderCalls;
    private static int nkiQppCalls;
    private static int forcedNkiQppCalls;
    private static int vpQppCalls;
    private static int forcedVpQppCalls;
    private static int hudEnableChecks;
    private static boolean hudModulePrimed;
    private static int autosaveTicks;
    private static boolean clickGuiPrimed;
    private static Object configAppliedToManager;
    private static boolean applyingConfig;
    private static boolean savingConfig;
    private static final Set<Object> initializedModules;
    private static final IdentityHashMap<Object, Object> keybindOwners;

    public void onPreLaunch() {
        DiddyEntrypoint.ensureKryptonClientSkeleton();
    }

    public void onInitialize() {
        DiddyEntrypoint.ensureKryptonClientSkeleton();
    }

    public void onInitializeClient() {
        DiddyEntrypoint.ensureKryptonClientSkeleton();
    }

    public static synchronized void initializeClientAtMinecraftTail(Object var0) {
        DiddyEntrypoint.bindClient(var0);
    }

    public static void onClientTick(Object var0) {
        DiddyEntrypoint.bindClient(var0);
        DiddyEntrypoint.dispatchEvent("xr");
        if (DiddyEntrypoint.isInGame(var0) && (++hudEnableChecks & 0x1F) == 1) {
            DiddyEntrypoint.primeClickGuiState();
            if (!hudModulePrimed) {
                hudModulePrimed = true;
                DiddyEntrypoint.enableHudModule();
            }
            DiddyEntrypoint.initializeEnabledModules();
        }
        if (DiddyEntrypoint.isInGame(var0)) {
            DiddyEntrypoint.dispatchEvent("mk");
        }
        DiddyEntrypoint.forwardMovementKeys(var0);
        boolean var1 = DiddyEntrypoint.isRightShiftDown(var0);
        if (var1 && !lastRightShift && !DiddyEntrypoint.shouldSuppressKeybinds()) {
            DiddyEntrypoint.openClickGui(var0);
        }
        lastRightShift = var1;
        DiddyEntrypoint.autosaveAppliedConfig();
    }

    private static synchronized void bindClient(Object var0) {
        if (var0 != null) {
            clientInstance = var0;
            try {
                ClassLoader var1 = DiddyEntrypoint.class.getClassLoader();
                Class<?> var2 = Class.forName("kr.KryptonClient", true, var1);
                DiddyEntrypoint.ensureKryptonClientSkeleton();
                DiddyEntrypoint.setStaticField(var2, "lr", var0);
                DiddyEntrypoint.setStaticField(var2, "euq", kryptonClient);
                DiddyEntrypoint.ensureClientField(var2, "qn", Class.forName("kr.ConfigManager", true, var1));
                DiddyEntrypoint.ensureRealClientField(var2, "bs", Class.forName("kr.ModuleManager", true, var1));
                DiddyEntrypoint.setInstanceField(kryptonClient, "config", var2.getField("qn").get(kryptonClient));
                DiddyEntrypoint.ensureClientField(var2, "av", Class.forName("kr.EventBus", true, var1));
                DiddyEntrypoint.ensureRenderMatrixStack(var1);
                DiddyEntrypoint.initializeRenderer(var1);
                DiddyEntrypoint.initializeFontRenderer(var1);
                DiddyEntrypoint.applyConfigOnce(var2);
            }
            catch (ReflectiveOperationException var3) {
                throw new RuntimeException("Failed to bind Krypton client state", var3);
            }
        }
    }

    public static void ensureRenderMatrixStack() {
        DiddyEntrypoint.ensureRenderMatrixStack(DiddyEntrypoint.class.getClassLoader());
    }

    private static void ensureRenderMatrixStack(ClassLoader var0) {
        try {
            Class<?> var1 = Class.forName("kr.KryptonClient", true, var0);
            Field var2 = var1.getField("wwv");
            if (var2.get(null) == null) {
                Class<?> var3 = Class.forName("net.minecraft.class_4587", false, var0);
                var2.set(null, var3.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
            }
        }
        catch (LinkageError | ReflectiveOperationException throwable) {
            // empty catch block
        }
    }

    private static synchronized void ensureKryptonClientSkeleton() {
        try {
            ClassLoader var0 = DiddyEntrypoint.class.getClassLoader();
            Class<?> var1 = Class.forName("kr.KryptonClient", true, var0);
            if (kryptonClient == null) {
                kryptonClient = DiddyEntrypoint.allocateWithoutConstructor(var1);
            }
            DiddyEntrypoint.setStaticField(var1, "euq", kryptonClient);
            DiddyEntrypoint.ensureAllocatedClientField(var1, "qn", Class.forName("kr.ConfigManager", true, var0));
            DiddyEntrypoint.setInstanceField(kryptonClient, "config", var1.getField("qn").get(kryptonClient));
            DiddyEntrypoint.ensureMinimalModuleManager(var1, Class.forName("kr.ModuleManager", true, var0));
            DiddyEntrypoint.ensureAllocatedClientField(var1, "av", Class.forName("kr.EventBus", true, var0));
        }
        catch (LinkageError | ReflectiveOperationException throwable) {
            // empty catch block
        }
    }

    private static Object allocateWithoutConstructor(Class<?> var0) throws ReflectiveOperationException {
        Constructor var1 = Object.class.getDeclaredConstructor(new Class[0]);
        var1.setAccessible(true);
        Class<?> var2 = Class.forName("sun.reflect.ReflectionFactory");
        Object var3 = var2.getMethod("getReflectionFactory", new Class[0]).invoke(null, new Object[0]);
        Method var4 = var2.getMethod("newConstructorForSerialization", Class.class, Constructor.class);
        Constructor var5 = (Constructor)var4.invoke(var3, var0, var1);
        var5.setAccessible(true);
        return var5.newInstance(new Object[0]);
    }

    private static void ensureAllocatedClientField(Class<?> var0, String var1, Class<?> var2) throws ReflectiveOperationException {
        Field var3 = var0.getField(var1);
        Object var4 = var3.get(kryptonClient);
        if (var4 == null || !var2.isInstance(var4)) {
            var3.set(kryptonClient, DiddyEntrypoint.allocateWithoutConstructor(var2));
        }
    }

    private static void ensureMinimalModuleManager(Class<?> var0, Class<?> var1) throws ReflectiveOperationException {
        Field var2 = var0.getField("bs");
        Object var3 = var2.get(kryptonClient);
        if (var3 == null || !var1.isInstance(var3)) {
            Object var4 = DiddyEntrypoint.allocateWithoutConstructor(var1);
            ArrayList var5 = new ArrayList();
            DiddyEntrypoint.setInstanceField(var4, "modules", var5);
            DiddyEntrypoint.setInstanceField(var4, "bt", var5);
            var2.set(kryptonClient, var4);
        }
    }

    private static boolean isRightShiftDown(Object var0) {
        try {
            Method var1 = var0.getClass().getMethod("method_22683", new Class[0]);
            Object var2 = var1.invoke(var0, new Object[0]);
            Method var3 = var2.getClass().getMethod("method_4490", new Class[0]);
            long var4 = (Long)var3.invoke(var2, new Object[0]);
            return GLFW.glfwGetKey((long)var4, (int)344) == 1;
        }
        catch (ReflectiveOperationException var6) {
            return false;
        }
    }

    public static void openClickGui(Object var0) {
        block7: {
            try {
                if (var0 == null) {
                    var0 = clientInstance;
                }
                if (var0 == null) {
                    return;
                }
                if (!DiddyEntrypoint.isInGame(var0)) {
                    return;
                }
                if (DiddyEntrypoint.shouldSuppressKeybinds()) {
                    return;
                }
                DiddyEntrypoint.bindClient(var0);
                Object var1 = DiddyEntrypoint.getCurrentScreen(var0);
                if (DiddyEntrypoint.isClickGuiScreen(var1)) {
                    return;
                }
                Object var5 = DiddyEntrypoint.clickGuiScreen();
                DiddyEntrypoint.setClientField("os", DiddyEntrypoint.shouldRenderBehindClickGui(var1) ? var1 : null);
                DiddyEntrypoint.setClientField("ql", null);
                DiddyEntrypoint.setClientField("eag", var5);
                DiddyEntrypoint.setScreen(var0, var5);
                DiddyEntrypoint.setClientField("eag", var5);
            }
            catch (LinkageError | ReflectiveOperationException var4) {
                long var2 = System.currentTimeMillis();
                if (var2 - lastOpenFailureLog <= 5000L) break block7;
                lastOpenFailureLog = var2;
                var4.printStackTrace();
            }
        }
    }

    private static Object clickGuiScreen() throws ReflectiveOperationException {
        return DiddyEntrypoint.createClickGuiScreen();
    }

    private static void primeClickGuiState() {
        if (!clickGuiPrimed) {
            try {
                DiddyEntrypoint.createClickGuiScreen();
                clickGuiPrimed = true;
            }
            catch (LinkageError | ReflectiveOperationException throwable) {
                // empty catch block
            }
        }
    }

    public static Object createClickGuiScreen() throws ReflectiveOperationException {
        Object var4;
        Class<?> var0 = Class.forName("kr.ClickGuiScreen", true, DiddyEntrypoint.class.getClassLoader());
        Field var1 = Class.forName("kr.KryptonClient", true, DiddyEntrypoint.class.getClassLoader()).getField("eag");
        if (kryptonClient == null) {
            Class<?> var2 = Class.forName("kr.KryptonClient", true, DiddyEntrypoint.class.getClassLoader());
            Constructor<?> var3 = var2.getDeclaredConstructor(new Class[0]);
            var3.setAccessible(true);
            kryptonClient = var3.newInstance(new Object[0]);
            var2.getField("euq").set(null, kryptonClient);
        }
        if (var0.isInstance(var4 = var1.get(kryptonClient))) {
            return var4;
        }
        Object var5 = DiddyEntrypoint.constructClickGuiWithoutBeacon(var0);
        var1.set(kryptonClient, var5);
        return var5;
    }

    private static Object constructClickGuiWithoutBeacon(Class<?> var0) throws ReflectiveOperationException {
        ClassLoader var1 = DiddyEntrypoint.class.getClassLoader();
        Object var2 = DiddyEntrypoint.allocateScreenWithBaseConstructor(var0, DiddyEntrypoint.emptyText(var1));
        ArrayList var3 = new ArrayList();
        DiddyEntrypoint.setInstanceField(var2, "cvs", var3);
        DiddyEntrypoint.setInstanceField(var2, "ie", null);
        DiddyEntrypoint.setInstanceField(var2, "ru", -1.0);
        DiddyEntrypoint.setInstanceField(var2, "bh", null);
        Class<?> var4 = Class.forName("kr.ModuleCategory", true, var1);
        Object[] var5 = (Object[])var4.getMethod("values", new Class[0]).invoke(null, new Object[0]);
        Class<?> var6 = Class.forName("kr.CategoryPanel", true, var1);
        Constructor<?> var7 = var6.getDeclaredConstructor(Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, var4, var0);
        var7.setAccessible(true);
        int var8 = 50;
        for (Object var12 : var5) {
            Object var13 = var7.newInstance(var8, 50, 230, 30, var12, var2);
            var3.add(var13);
            var8 = (short)(var8 + 250);
        }
        Class<?> var14 = Class.forName("kr.SearchPanel", true, var1);
        Constructor<?> var15 = var14.getDeclaredConstructor(Integer.TYPE, Integer.TYPE, Integer.TYPE, var0);
        var15.setAccessible(true);
        Object var16 = var15.newInstance(var8, 50, 230, var2);
        DiddyEntrypoint.setInstanceField(var2, "qjq", var16);
        return var2;
    }

    private static void normalizeCategoryNames(ClassLoader var0) {
        try {
            Object[] var2;
            Class<?> var1 = Class.forName("kr.ModuleCategory", true, var0);
            for (Object var6 : var2 = (Object[])var1.getMethod("values", new Class[0]).invoke(null, new Object[0])) {
                DiddyEntrypoint.setStringFieldIfPresent(var6, "name", "Pedro");
                DiddyEntrypoint.setStringFieldIfPresent(var6, "pzn", "redstone");
            }
        }
        catch (LinkageError | ReflectiveOperationException throwable) {
            // empty catch block
        }
    }

    private static void setStringFieldIfPresent(Object var0, String var1, String var2) {
        if (var0 != null) {
            try {
                Field var3 = DiddyEntrypoint.declaredField(var0.getClass(), var1);
                var3.setAccessible(true);
                var3.set(var0, var2);
            }
            catch (LinkageError | ReflectiveOperationException throwable) {
                // empty catch block
            }
        }
    }

    private static Object allocateScreenWithBaseConstructor(Class<?> var0, Object var1) throws ReflectiveOperationException {
        ClassLoader var2 = DiddyEntrypoint.class.getClassLoader();
        Class<?> var3 = Class.forName("net.minecraft.class_2561", false, var2);
        Class<?> var4 = Class.forName("net.minecraft.class_437", false, var2);
        Constructor<?> var5 = var4.getDeclaredConstructor(var3);
        var5.setAccessible(true);
        Class<?> var6 = Class.forName("sun.reflect.ReflectionFactory");
        Object var7 = var6.getMethod("getReflectionFactory", new Class[0]).invoke(null, new Object[0]);
        Method var8 = var6.getMethod("newConstructorForSerialization", Class.class, Constructor.class);
        Constructor var9 = (Constructor)var8.invoke(var7, var0, var5);
        var9.setAccessible(true);
        return var9.newInstance(var1);
    }

    private static Object emptyText(ClassLoader var0) throws ReflectiveOperationException {
        Class<?> var1 = Class.forName("net.minecraft.class_2561", false, var0);
        for (Method var5 : var1.getMethods()) {
            Class<?>[] var6;
            if (!Modifier.isStatic(var5.getModifiers()) || !var1.isAssignableFrom(var5.getReturnType()) || (var6 = var5.getParameterTypes()).length != 1 || var6[0] != String.class) continue;
            var5.setAccessible(true);
            return var5.invoke(null, "");
        }
        throw new NoSuchMethodException("empty text factory");
    }

    private static boolean shouldRenderBehindClickGui(Object var0) {
        return var0 != null && !"kr.ClickGuiScreen".equals(var0.getClass().getName()) && !"kr.ConfigScreen".equals(var0.getClass().getName());
    }

    private static boolean isClickGuiScreen(Object var0) {
        if (var0 == null) {
            return false;
        }
        String var1 = var0.getClass().getName();
        return "kr.ClickGuiScreen".equals(var1);
    }

    private static void setScreen(Object var0, Object var1) throws ReflectiveOperationException {
        Class<?> var2 = Class.forName("net.minecraft.class_437", false, DiddyEntrypoint.class.getClassLoader());
        Method var3 = var0.getClass().getMethod("method_1507", var2);
        var3.invoke(var0, var1);
    }

    private static Object getCurrentScreen(Object var0) {
        try {
            Field var1 = var0.getClass().getDeclaredField("field_1755");
            var1.setAccessible(true);
            return var1.get(var0);
        }
        catch (ReflectiveOperationException var2) {
            return null;
        }
    }

    public static boolean isInGame(Object var0) {
        if (var0 == null) {
            return false;
        }
        try {
            Field var1 = var0.getClass().getDeclaredField("field_1687");
            Field var2 = var0.getClass().getDeclaredField("field_1724");
            var1.setAccessible(true);
            var2.setAccessible(true);
            return var1.get(var0) != null && var2.get(var0) != null;
        }
        catch (ReflectiveOperationException var3) {
            return false;
        }
    }

    private static void enableHudModule() {
        try {
            Class<?> var0 = Class.forName("kr.Module", true, DiddyEntrypoint.class.getClassLoader());
            Method var1 = kryptonClient.getClass().getMethod("modules", new Class[0]);
            Object var2 = var1.invoke(kryptonClient, new Object[0]);
            if (!(var2 instanceof Iterable)) {
                return;
            }
            for (Object var5 : (Iterable)var2) {
                String var6;
                if (var5 == null || !var0.isInstance(var5) || !"hud".equalsIgnoreCase(var6 = DiddyEntrypoint.moduleName(var5))) continue;
                Method var7 = Class.forName("kr.ModuleManager", true, DiddyEntrypoint.class.getClassLoader()).getMethod("setModuleEnabled", var0, Boolean.TYPE);
                var7.invoke(null, var5, true);
                DiddyEntrypoint.initializeModule(var5);
                return;
            }
        }
        catch (LinkageError | ReflectiveOperationException throwable) {
            // empty catch block
        }
    }

    private static void initializeEnabledModules() {
        try {
            Class<?> var0 = Class.forName("kr.Module", true, DiddyEntrypoint.class.getClassLoader());
            Method var1 = kryptonClient.getClass().getMethod("modules", new Class[0]);
            Object object = var1.invoke(kryptonClient, new Object[0]);
            if (!(object instanceof Iterable)) {
                return;
            }
            Iterable var3 = (Iterable)object;
            Method var4 = Class.forName("kr.ModuleManager", true, DiddyEntrypoint.class.getClassLoader()).getMethod("moduleEnabled", var0);
            for (Object var6 : var3) {
                if (var6 == null || !var0.isInstance(var6) || !Boolean.TRUE.equals(var4.invoke(null, var6))) continue;
                DiddyEntrypoint.initializeModule(var6);
            }
        }
        catch (LinkageError | ReflectiveOperationException throwable) {
            // empty catch block
        }
    }

    private static void initializeModule(Object var0) {
        if (var0 != null && initializedModules.add(var0) && !DiddyEntrypoint.shouldSkipModuleLifecycle(var0)) {
            try {
                var0.getClass().getMethod("onEnable", new Class[0]).invoke(var0, new Object[0]);
            }
            catch (Throwable var2) {
                DiddyEntrypoint.fallbackModuleStart(var0);
            }
        }
    }

    public static void fallbackModuleLifecycle(Object var0, boolean var1) {
        if (var1) {
            DiddyEntrypoint.fallbackModuleStart(var0);
        } else {
            DiddyEntrypoint.fallbackModuleStop(var0);
        }
    }

    private static void fallbackModuleStart(Object var0) {
        if (var0 != null) {
            DiddyEntrypoint.ensureModuleExecutors(var0);
        }
    }

    private static void fallbackModuleStop(Object var0) {
        if (var0 != null) {
            for (Field var2 : DiddyEntrypoint.allFields(var0.getClass())) {
                if (!ExecutorService.class.isAssignableFrom(var2.getType())) continue;
                try {
                    ExecutorService var4;
                    var2.setAccessible(true);
                    Object object = var2.get(var0);
                    if (!(object instanceof ExecutorService) || (var4 = (ExecutorService)object).isShutdown()) continue;
                    var4.shutdownNow();
                }
                catch (Throwable throwable) {}
            }
        }
    }

    private static void ensureModuleExecutors(Object var0) {
        for (Field var2 : DiddyEntrypoint.allFields(var0.getClass())) {
            if (!ExecutorService.class.isAssignableFrom(var2.getType())) continue;
            try {
                ExecutorService var4;
                var2.setAccessible(true);
                Object object = var2.get(var0);
                if (object instanceof ExecutorService && !(var4 = (ExecutorService)object).isShutdown()) continue;
                String var6 = var0.getClass().getName();
                var2.set(var0, Executors.newSingleThreadExecutor(var2x -> {
                    Thread var3 = new Thread(var2x, "krypton-" + var6 + "-" + var2.getName());
                    var3.setDaemon(true);
                    return var3;
                }));
            }
            catch (Throwable throwable) {}
        }
    }

    private static List<Field> allFields(Class<?> var0) {
        ArrayList<Field> var1 = new ArrayList<Field>();
        for (Class<?> var2 = var0; var2 != null; var2 = var2.getSuperclass()) {
            Collections.addAll(var1, var2.getDeclaredFields());
        }
        return var1;
    }

    public static void forwardMovementKeys() {
        DiddyEntrypoint.forwardMovementKeys(clientInstance);
    }

    private static void forwardMovementKeys(Object var0) {
        if (var0 != null && DiddyEntrypoint.isClickGuiScreen(DiddyEntrypoint.getCurrentScreen(var0))) {
            try {
                Field var1 = DiddyEntrypoint.declaredField(var0.getClass(), "options");
                var1.setAccessible(true);
                Object var2 = var1.get(var0);
                Object var3 = var0.getClass().getMethod("method_22683", new Class[0]).invoke(var0, new Object[0]);
                long var4 = (Long)var3.getClass().getMethod("method_4490", new Class[0]).invoke(var3, new Object[0]);
                DiddyEntrypoint.setKeyPressed(var2, "forwardKey", var4, 87, 265);
                DiddyEntrypoint.setKeyPressed(var2, "leftKey", var4, 65, 263);
                DiddyEntrypoint.setKeyPressed(var2, "backKey", var4, 83, 264);
                DiddyEntrypoint.setKeyPressed(var2, "rightKey", var4, 68, 262);
                DiddyEntrypoint.setKeyPressed(var2, "jumpKey", var4, 32);
                DiddyEntrypoint.setKeyPressed(var2, "sneakKey", var4, 340);
                DiddyEntrypoint.setKeyPressed(var2, "sprintKey", var4, 341);
            }
            catch (LinkageError | ReflectiveOperationException throwable) {
                // empty catch block
            }
        }
    }

    private static void setKeyPressed(Object var0, String var1, long var2, int ... var4) throws ReflectiveOperationException {
        Field var5 = DiddyEntrypoint.declaredField(var0.getClass(), var1);
        var5.setAccessible(true);
        Object var6 = var5.get(var0);
        boolean var7 = false;
        for (int var11 : var4) {
            var7 |= GLFW.glfwGetKey((long)var2, (int)var11) == 1;
        }
        var6.getClass().getMethod("method_23481", Boolean.TYPE).invoke(var6, var7);
    }

    public static boolean shouldForceVpRender() {
        return false;
    }

    public static boolean shouldSuppressKeybinds() {
        Object var0 = DiddyEntrypoint.getCurrentScreen(clientInstance);
        return var0 != null && !DiddyEntrypoint.isClickGuiScreen(var0);
    }

    public static void handleKeyPress(long var0, int var2, Object var3) {
        if (var2 == 1 && var3 != null && !DiddyEntrypoint.shouldSuppressKeybinds()) {
            int var4;
            try {
                Object object = var3.getClass().getMethod("comp_4795", new Class[0]).invoke(var3, new Object[0]);
                if (!(object instanceof Number)) {
                    return;
                }
                Number var6 = (Number)object;
                var4 = var6.intValue();
            }
            catch (LinkageError | ReflectiveOperationException var7) {
                return;
            }
            if (var4 != -1 && !DiddyEntrypoint.toggleModuleKeybind(var4) && var4 == 344) {
                DiddyEntrypoint.openClickGui(clientInstance);
            }
        }
    }

    private static boolean toggleModuleKeybind(int var0) {
        try {
            Class<?> var1 = Class.forName("kr.KryptonClient", true, DiddyEntrypoint.class.getClassLoader());
            Object var2 = var1.getField("euq").get(null);
            if (var2 == null) {
                return false;
            }
            Object var3 = var1.getField("bs").get(var2);
            if (var3 == null) {
                return false;
            }
            Object var4 = var3.getClass().getMethod("handleKeybind", Integer.TYPE).invoke(var3, var0);
            return Boolean.TRUE.equals(var4);
        }
        catch (LinkageError | ReflectiveOperationException var5) {
            return false;
        }
    }

    public static boolean shouldSkipModuleLifecycle(Object var0) {
        String var1 = DiddyEntrypoint.moduleName(var0);
        return "Krypton+".equalsIgnoreCase(var1) || var0 != null && "kr.KryptonPlus".equals(var0.getClass().getName());
    }

    public static void saveConfig() {
        if (!savingConfig && !applyingConfig && configAppliedToManager != null) {
            savingConfig = true;
            try {
                Object var0 = DiddyEntrypoint.getConfigObject();
                if (var0 != null) {
                    var0.getClass().getMethod("saveCurrent", new Class[0]).invoke(var0, new Object[0]);
                }
            }
            catch (LinkageError | ReflectiveOperationException throwable) {
            }
            finally {
                savingConfig = false;
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void registerKeybindSetting(Object var0, Object var1) {
        if (var0 != null && var1 != null) {
            IdentityHashMap<Object, Object> identityHashMap = keybindOwners;
            synchronized (identityHashMap) {
                keybindOwners.put(var0, var1);
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void syncKeybindOwner(Object var0) {
        block12: {
            Object var1;
            IdentityHashMap<Object, Object> identityHashMap = keybindOwners;
            synchronized (identityHashMap) {
                var1 = keybindOwners.get(var0);
            }
            if (var1 != null) {
                try {
                    Object var11;
                    try {
                        var11 = var0.getClass().getMethod("fh", new Class[0]).invoke(var0, new Object[0]);
                    }
                    catch (NoSuchMethodException var8) {
                        var11 = var0.getClass().getMethod("wo", new Class[0]).invoke(var0, new Object[0]);
                    }
                    if (!(var11 instanceof Number)) break block12;
                    Number var3 = (Number)var11;
                    int var4 = var3.intValue();
                    try {
                        var1.getClass().getMethod("mw", Integer.TYPE).invoke(var1, var4);
                    }
                    catch (ReflectiveOperationException reflectiveOperationException) {
                        // empty catch block
                    }
                    try {
                        Field var5 = DiddyEntrypoint.declaredField(var1.getClass(), "keybind");
                        var5.setAccessible(true);
                        var5.setInt(var1, var4);
                    }
                    catch (ReflectiveOperationException reflectiveOperationException) {}
                }
                catch (LinkageError | ReflectiveOperationException throwable) {
                    // empty catch block
                }
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static void applyConfigOnce(Class<?> var0) {
        block7: {
            try {
                List var2;
                Object object;
                Object var1 = var0.getField("bs").get(kryptonClient);
                if (var1 != null && var1 == configAppliedToManager) {
                    return;
                }
                if (var1 == null || !((object = var1.getClass().getMethod("kx", new Class[0]).invoke(var1, new Object[0])) instanceof List) || (var2 = (List)object).isEmpty()) {
                    return;
                }
                Object var9 = DiddyEntrypoint.getConfigObject();
                if (var9 == null) break block7;
                applyingConfig = true;
                try {
                    var9.getClass().getMethod("applyConfig", new Class[0]).invoke(var9, new Object[0]);
                    configAppliedToManager = var1;
                    autosaveTicks = 0;
                }
                finally {
                    applyingConfig = false;
                }
            }
            catch (LinkageError | ReflectiveOperationException var8) {
                applyingConfig = false;
            }
        }
    }

    private static void autosaveAppliedConfig() {
        if (configAppliedToManager != null && ++autosaveTicks >= 20) {
            autosaveTicks = 0;
            DiddyEntrypoint.saveConfig();
        }
    }

    private static Object getConfigObject() throws ReflectiveOperationException {
        if (kryptonClient == null) {
            return null;
        }
        Class<?> var0 = Class.forName("kr.KryptonClient", true, DiddyEntrypoint.class.getClassLoader());
        Object var1 = var0.getField("qn").get(kryptonClient);
        if (var1 == null) {
            try {
                var1 = var0.getDeclaredMethod("ru", Long.TYPE).invoke(kryptonClient, 0L);
            }
            catch (ReflectiveOperationException reflectiveOperationException) {
                // empty catch block
            }
        }
        return var1;
    }

    private static String moduleName(Object var0) {
        try {
            Method var1 = Class.forName("kr.ModuleManager", true, DiddyEntrypoint.class.getClassLoader()).getMethod("moduleName", Class.forName("kr.Module", true, DiddyEntrypoint.class.getClassLoader()));
            Object var2 = var1.invoke(null, var0);
            return var2 == null ? "" : var2.toString();
        }
        catch (LinkageError | ReflectiveOperationException var3) {
            return "";
        }
    }

    private static void dispatchEvent(String var0) {
        try {
            ClassLoader var1 = DiddyEntrypoint.class.getClassLoader();
            Object var2 = Class.forName(var0, true, var1).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            Method var3 = Class.forName("kr.EventBus", true, var1).getMethod("ae", Class.forName("kr.Event", true, var1));
            var3.invoke(null, var2);
        }
        catch (LinkageError | ReflectiveOperationException throwable) {
            // empty catch block
        }
    }

    private static void setStaticField(Class<?> var0, String var1, Object var2) throws ReflectiveOperationException {
        Field var3 = var0.getField(var1);
        var3.set(null, var2);
    }

    private static void setClientField(String var0, Object var1) throws ReflectiveOperationException {
        Field var2 = Class.forName("kr.KryptonClient", true, DiddyEntrypoint.class.getClassLoader()).getField(var0);
        var2.set(kryptonClient, var1);
    }

    private static void setInstanceField(Object var0, String var1, Object var2) throws ReflectiveOperationException {
        Field var3 = DiddyEntrypoint.declaredField(var0.getClass(), var1);
        var3.setAccessible(true);
        var3.set(var0, var2);
    }

    private static Field declaredField(Class<?> var0, String var1) throws NoSuchFieldException {
        for (Class<?> var2 = var0; var2 != null; var2 = var2.getSuperclass()) {
            try {
                return var2.getDeclaredField(var1);
            }
            catch (NoSuchFieldException noSuchFieldException) {
                continue;
            }
        }
        throw new NoSuchFieldException(var1);
    }

    private static void ensureClientField(Class<?> var0, String var1, Class<?> var2) throws ReflectiveOperationException {
        Field var3 = var0.getField(var1);
        Object var4 = var3.get(kryptonClient);
        if (var4 == null || !var2.isInstance(var4) || DiddyEntrypoint.isUnconstructedConfig(var4, var2)) {
            Constructor<?> var5 = var2.getDeclaredConstructor(new Class[0]);
            var5.setAccessible(true);
            var3.set(kryptonClient, var5.newInstance(new Object[0]));
        }
    }

    private static boolean isUnconstructedConfig(Object var0, Class<?> var1) {
        if (!"kr.ConfigManager".equals(var1.getName())) {
            return false;
        }
        try {
            Field var2 = DiddyEntrypoint.declaredField(var1, "leg");
            var2.setAccessible(true);
            return var2.get(var0) == null;
        }
        catch (ReflectiveOperationException var3) {
            return true;
        }
    }

    private static void ensureRealClientField(Class<?> var0, String var1, Class<?> var2) throws ReflectiveOperationException {
        Field var3 = var0.getField(var1);
        Object var4 = var3.get(kryptonClient);
        if (var2.isInstance(var4)) {
            try {
                List var6;
                Object object = var2.getMethod("kx", new Class[0]).invoke(var4, new Object[0]);
                if (object instanceof List && !(var6 = (List)object).isEmpty()) {
                    return;
                }
            }
            catch (ReflectiveOperationException var7) {
                return;
            }
        }
        Constructor<?> var8 = var2.getDeclaredConstructor(new Class[0]);
        var8.setAccessible(true);
        var3.set(kryptonClient, var8.newInstance(new Object[0]));
    }

    private static void initializeRenderer(ClassLoader var0) {
        try {
            Class<?> var1 = Class.forName("kr.GlBatch", true, var0);
            Field var2 = var1.getField("so");
            if (var2.get(null) == null) {
                Method var3 = var1.getMethod("smv", new Class[0]);
                var3.invoke(null, new Object[0]);
            }
        }
        catch (LinkageError | ReflectiveOperationException throwable) {
            // empty catch block
        }
    }

    private static void initializeFontRenderer(ClassLoader var0) {
        try {
            Class<?> var1 = Class.forName("kr.VanillaFontRenderer", true, var0);
            var1.getField("oei").get(null);
            Object var2 = Class.forName("kr.FontRenderer", true, var0).getMethod("nkq", new Class[0]).invoke(null, new Object[0]);
            if (var2 != null) {
                return;
            }
            Class<?> var3 = Class.forName("kr.FontManager", true, var0);
            Method var4 = var3.getMethod("ke", new Class[0]);
            var4.invoke(null, new Object[0]);
            var2 = Class.forName("kr.FontRenderer", true, var0).getMethod("nkq", new Class[0]).invoke(null, new Object[0]);
            if (var2 == null) {
                DiddyEntrypoint.disableCustomFont(var0);
            }
        }
        catch (LinkageError | ReflectiveOperationException var5) {
            DiddyEntrypoint.disableCustomFont(var0);
        }
    }

    private static void disableCustomFont(ClassLoader var0) {
        try {
            Class<?> var1 = Class.forName("kr.KryptonPlus", true, var0);
            Field var2 = var1.getField("mct");
            Object var3 = var2.get(null);
            if (var3 != null) {
                Method var4 = var3.getClass().getMethod("obi", Boolean.TYPE);
                var4.invoke(var3, false);
            }
            Class.forName("kr.VanillaFontRenderer", true, var0).getField("oei").get(null);
        }
        catch (LinkageError | ReflectiveOperationException throwable) {
            // empty catch block
        }
    }

    public static Object getClientInstance() {
        return clientInstance;
    }

    public static void onNkiRenderHead(Object var0) {
        DiddyEntrypoint.normalizeNkiScreen(var0);
    }

    public static void onNkiQppHead(Object var0) {
        DiddyEntrypoint.normalizeNkiScreen(var0);
    }

    public static void onForcedNkiQpp(Object var0) {
        DiddyEntrypoint.normalizeNkiScreen(var0);
    }

    public static void onForcedNkiQppFailure(Throwable var0) {
        long var1 = System.currentTimeMillis();
        if (var1 - lastOpenFailureLog > 5000L) {
            lastOpenFailureLog = var1;
            var0.printStackTrace();
        }
    }

    public static void onVpQppHead(Object var0) {
        ++vpQppCalls;
        DiddyEntrypoint.forwardMovementKeys();
    }

    public static void onForcedVpQpp(Object var0) {
        ++forcedVpQppCalls;
    }

    public static void onForcedVpQppFailure(Throwable var0) {
        long var1 = System.currentTimeMillis();
        if (var1 - lastOpenFailureLog > 5000L) {
            lastOpenFailureLog = var1;
            var0.printStackTrace();
        }
    }

    private static void normalizeNkiScreen(Object var0) {
        if (var0 != null && "kr.ConfigScreen".equals(var0.getClass().getName())) {
            try {
                Field var1 = var0.getClass().getField("ht");
                Field var2 = var0.getClass().getField("ikh");
                Field var3 = var0.getClass().getField("oy");
                if (var3.getInt(var0) == 0) {
                    var3.setInt(var0, 255);
                }
            }
            catch (ReflectiveOperationException reflectiveOperationException) {
                // empty catch block
            }
        }
    }

    private static String describeNki(Object var0) {
        if (var0 == null) {
            return "null";
        }
        try {
            return "ht=" + String.valueOf(var0.getClass().getField("ht").get(var0)) + " ikh=" + String.valueOf(var0.getClass().getField("ikh").get(var0)) + " pdl=" + String.valueOf(var0.getClass().getField("pdl").get(var0)) + " xnj=" + String.valueOf(var0.getClass().getField("xnj").get(var0)) + " wpn=" + String.valueOf(var0.getClass().getField("wpn").get(var0)) + " oy=" + String.valueOf(var0.getClass().getField("oy").get(var0));
        }
        catch (ReflectiveOperationException var2) {
            return var0.getClass().getName();
        }
    }

    static {
        initializedModules = Collections.newSetFromMap(new IdentityHashMap());
        keybindOwners = new IdentityHashMap();
    }
}

