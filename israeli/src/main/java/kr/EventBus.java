/*
 * Decompiled with CFR 0.152.
 */
package kr;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kr.Event;
import kr.EventHandler;
import kr.KeyEvent;
import kr.KryptonClient;
import kr.Module;
import kr.ModuleManager;

public class EventBus {
    public Map uah = new HashMap();
    private static final Map<Class<?>, Method[]> dispatchCache = new ConcurrentHashMap();
    private static final Map<Class<?>, Method[]> handlerCache = new ConcurrentHashMap();
    private static final Map<String, Long> errorTimes = new ConcurrentHashMap<String, Long>();

    public static void ae(Event var0) {
        KryptonClient kryptonClient = KryptonClient.euq;
        if (kryptonClient instanceof KryptonClient) {
            KryptonClient var2 = kryptonClient;
            var2.lc().ktj(var0);
        }
    }

    public void ncrs(Object var1) {
    }

    public void tnu(Object var1, Method var2, EventHandler var3) {
    }

    public void nps(Object var1) {
    }

    public void ff() {
        this.uah.clear();
    }

    public void ktj(Event var1) {
        KryptonClient kryptonClient;
        if (var1 != null && (kryptonClient = KryptonClient.euq) instanceof KryptonClient) {
            KryptonClient var2 = kryptonClient;
            if (!(var1 instanceof KeyEvent) || !EventBus.shouldSuppressKeybinds()) {
                ModuleManager var8 = var2.xp();
                if (var1 instanceof KeyEvent) {
                    KeyEvent var4 = (KeyEvent)var1;
                    var8.sr(var4);
                    if (var4.ay()) {
                        return;
                    }
                    if (EventBus.isMovementKey(var4.ubd.comp_4795()) && EventBus.isScreenOpen()) {
                        return;
                    }
                }
                for (Module var6 : var8.kx()) {
                    Module var7;
                    if (!(var6 instanceof Module) || !ModuleManager.moduleEnabled(var7 = var6)) continue;
                    EventBus.dispatch(var7, var1);
                }
            }
        }
    }

    public static void guard() {
    }

    private static Method[] dispatchMethods(Class<?> var0) {
        Method[] var1 = handlerCache.get(var0);
        if (var1 == null) {
            ArrayList<Method> var3 = new ArrayList<Method>();
            for (Method var6 : var0.getMethods()) {
                Class<?>[] var7 = var6.getParameterTypes();
                if (var7.length != 1 || !Event.class.isAssignableFrom(var7[0])) continue;
                var6.setAccessible(true);
                var3.add(var6);
            }
            var1 = var3.toArray(new Method[0]);
            handlerCache.put(var0, var1);
        }
        return var1;
    }

    private static void dispatch(Object var0, Object var1) {
        Method[] var2;
        for (Method var6 : var2 = EventBus.dispatchMethods(var0.getClass())) {
            if (!var6.getParameterTypes()[0].isInstance(var1)) continue;
            try {
                var6.invoke(var0, var1);
            }
            catch (Throwable var9) {
                EventBus.logHandlerError(var0, var6, var1, var9);
            }
        }
    }

    private static void logHandlerError(Object var0, Method var1, Object var2, Throwable var3) {
        String var4 = var0.getClass().getName() + "#" + var1.getName() + ":" + var3.getClass().getName();
        long var5 = System.currentTimeMillis();
        Long var7 = errorTimes.get(var4);
        if (var7 == null || var5 - var7 > 5000L) {
            errorTimes.put(var4, var5);
            System.err.println("[Krypton] event handler failed: " + var4 + " event=" + var2.getClass().getSimpleName() + ": " + String.valueOf(var3));
            var3.printStackTrace();
        }
    }

    private static boolean isMovementKey(int var0) {
        return var0 == 32 || var0 == 65 || var0 == 68 || var0 == 83 || var0 == 87 || var0 == 263 || var0 == 264 || var0 == 265 || var0 == 262 || var0 == 340 || var0 == 341 || var0 == 344 || var0 == 345;
    }

    private static boolean isScreenOpen() {
        try {
            Object var0 = Class.forName("dev.krypton.diddy.DiddyEntrypoint").getMethod("getClientInstance", new Class[0]).invoke(null, new Object[0]);
            if (var0 == null) {
                return false;
            }
            Field var1 = var0.getClass().getDeclaredField("field_1755");
            var1.setAccessible(true);
            return var1.get(var0) != null;
        }
        catch (Throwable var2) {
            return false;
        }
    }

    private static boolean shouldSuppressKeybinds() {
        try {
            return Boolean.TRUE.equals(Class.forName("dev.krypton.diddy.DiddyEntrypoint").getMethod("shouldSuppressKeybinds", new Class[0]).invoke(null, new Object[0]));
        }
        catch (Throwable var1) {
            return false;
        }
    }
}

