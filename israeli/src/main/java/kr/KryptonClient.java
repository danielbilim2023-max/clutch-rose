/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2960
 *  net.minecraft.class_310
 *  net.minecraft.class_437
 */
package kr;

import java.lang.reflect.Constructor;
import java.lang.reflect.Executable;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.List;
import kr.ClickGuiScreen;
import kr.ConfigManager;
import kr.ConfigScreen;
import kr.EventBus;
import kr.HolderRegistry;
import kr.ModuleManager;
import kr.NioSession;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_437;

public class KryptonClient {
    public static Object wwv;
    public static class_310 lr;
    public static KryptonClient euq;
    public static NioSession weg;
    public static Object bu;
    public static volatile long ila;
    public static int fl;
    public Object av;
    public ConfigManager qn;
    public ConfigScreen ql;
    public ModuleManager bs;
    public Object dx;
    public Object obw;
    public boolean cau;
    public ClickGuiScreen eag;
    public class_437 os;
    public volatile boolean eck;
    public volatile boolean te;
    public Object zjl;
    private final ConfigManager config = new ConfigManager();

    public KryptonClient() {
        euq = this;
        this.qn = this.config;
        if (this.bs == null) {
            this.bs = new ModuleManager();
        }
        if (this.av == null) {
            this.av = new EventBus();
        }
    }

    public static class_2960 ou(String var0) {
        try {
            Class<?> var1 = Class.forName("net.minecraft.class_2960");
            String var2 = var0 == null ? "" : var0;
            for (Method method : var1.getDeclaredMethods()) {
                if (!Modifier.isStatic(method.getModifiers()) || method.getReturnType() != var1) continue;
                Class<?>[] var7 = method.getParameterTypes();
                method.setAccessible(true);
                if (var7.length == 1 && var7[0] == String.class) {
                    try {
                        return (class_2960)method.invoke(null, var2);
                    }
                    catch (ReflectiveOperationException | RuntimeException exception) {
                        // empty catch block
                    }
                }
                if (var7.length != 2 || var7[0] != String.class || var7[1] != String.class) continue;
                String var8 = "krypton";
                String var9 = var2;
                int var10 = var2.indexOf(58);
                if (var10 >= 0) {
                    var8 = var2.substring(0, var10);
                    var9 = var2.substring(var10 + 1);
                }
                try {
                    return (class_2960)method.invoke(null, var8, var9);
                }
                catch (ReflectiveOperationException | RuntimeException exception) {
                    // empty catch block
                }
            }
            for (Executable executable : var1.getDeclaredConstructors()) {
                Class<?>[] var19 = ((Constructor)executable).getParameterTypes();
                ((Constructor)executable).setAccessible(true);
                if (var19.length != 2 || var19[0] != String.class || var19[1] != String.class) continue;
                String var20 = "krypton";
                String var21 = var2;
                int var22 = var2.indexOf(58);
                if (var22 >= 0) {
                    var20 = var2.substring(0, var22);
                    var21 = var2.substring(var22 + 1);
                }
                return (class_2960)((Constructor)executable).newInstance(var20, var21);
            }
        }
        catch (LinkageError | ReflectiveOperationException throwable) {
            // empty catch block
        }
        return null;
    }

    public void ee() {
    }

    public void ouo() {
    }

    public ConfigManager ru(long var1) {
        return this.config;
    }

    public ModuleManager xp() {
        if (!(this.bs instanceof ModuleManager)) {
            this.bs = new ModuleManager();
        }
        return this.bs;
    }

    public HolderRegistry jio(int var1) {
        return null;
    }

    public EventBus lc() {
        if (!(this.av instanceof EventBus)) {
            this.av = new EventBus();
        }
        return (EventBus)this.av;
    }

    public ClickGuiScreen wl(long var1) {
        if (!(this.eag instanceof ClickGuiScreen)) {
            try {
                Class<?> var3 = Class.forName("dev.krypton.diddy.DiddyEntrypoint");
                this.eag = (ClickGuiScreen)var3.getMethod("createClickGuiScreen", new Class[0]).invoke(null, new Object[0]);
            }
            catch (LinkageError | ReflectiveOperationException var4) {
                var4.printStackTrace();
            }
        }
        return this.eag;
    }

    public static void vf(Throwable var0) {
        if (var0 != null) {
            var0.printStackTrace();
        }
    }

    public void kb(String var1) {
    }

    public void iia(String var1, String var2) {
    }

    public void yp(String var1) {
    }

    public void tt(String var1, boolean var2) {
    }

    public void mh() {
    }

    public void ncf(List var1) {
    }

    public void vi(int var1, List var2) {
    }

    public void pw(String var1) {
    }

    public void qfm() {
    }

    public void yk() {
    }

    public void vna(int var1) {
    }

    public static void yb(String var0, String var1) {
    }

    public static Thread mv(Runnable var0) {
        Thread var1 = new Thread(var0, "Krypton-diddy");
        var1.setDaemon(true);
        var1.start();
        return var1;
    }

    public static void pij(int var0) {
    }

    public void __jnt__init__4077092992793081454__() {
    }

    public static void guard() {
    }

    public List modules() {
        return this.xp().kx();
    }
}

