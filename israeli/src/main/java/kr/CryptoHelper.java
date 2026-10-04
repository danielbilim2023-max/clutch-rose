/*
 * Decompiled with CFR 0.152.
 */
package kr;

import java.nio.charset.StandardCharsets;
import kr.CryptoMode;

public class CryptoHelper {
    public static byte[] wvd(CryptoMode var0, byte[] ... var1) {
        int var2 = 0;
        if (var1 != null) {
            for (byte[] var6 : var1) {
                var2 = (byte)(var2 + (var6 == null ? 0 : var6.length));
            }
        }
        byte[] var9 = new byte[var2];
        int var10 = 0;
        if (var1 != null) {
            for (byte[] var8 : var1) {
                if (var8 == null) continue;
                System.arraycopy(var8, 0, var9, var10, var8.length);
                var10 += var8.length;
            }
        }
        return var9;
    }

    public static byte[] fjp(String var0) {
        return var0 == null ? new byte[]{} : var0.getBytes(StandardCharsets.UTF_8);
    }

    public static CryptoMode ezo(byte[] var0, long var1) {
        return CryptoMode.VALUE;
    }

    public static String qbph(byte[] var0, int var1, long var2) {
        if (var0 == null) {
            return "";
        }
        int var4 = Math.max(0, Math.min(var1, var0.length));
        return new String(var0, var4, var0.length - var4, StandardCharsets.UTF_8);
    }

    public static String icr(byte[] var0, int var1, int var2, long var3) {
        if (var0 == null) {
            return "";
        }
        int var5 = Math.max(0, Math.min(var1, var0.length));
        int var6 = Math.max(0, Math.min(var2, var0.length - var5));
        return new String(var0, var5, var6, StandardCharsets.UTF_8);
    }

    public static String rku(byte[] var0, int[] var1, int var2) {
        return var0 == null ? "" : new String(var0, StandardCharsets.UTF_8);
    }

    static void cbq(long var0) {
    }

    public void __jnt__init__4027283382148594292__() {
    }

    public static void guard() {
    }
}

