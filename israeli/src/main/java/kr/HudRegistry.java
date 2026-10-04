/*
 * Decompiled with CFR 0.152.
 */
package kr;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.BiConsumer;

public class HudRegistry {
    public static Map rqg = new LinkedHashMap();
    public static Map zrt = new LinkedHashMap();
    public static Map dey = new LinkedHashMap();

    public static void bhe(String var0, int var1, int var2, int var3, int var4) {
        zrt.put(var0, new int[]{var3, var4});
        rqg.put(var0, new int[]{var1, var2});
    }

    public static void jkv(String var0, BiConsumer<Integer, Integer> var1) {
        dey.put(var0, var1);
    }

    public static void mi(String var0, int var1, int var2) {
        rqg.put(var0, new int[]{var1, var2});
        BiConsumer var3 = (BiConsumer)dey.get(var0);
        if (var3 != null) {
            var3.accept(var1, var2);
        }
    }

    public static Map nf() {
        return rqg;
    }

    public static Map kkt() {
        return zrt;
    }
}

