/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1799
 *  net.minecraft.class_368
 */
package kr;

import kr.Hud;
import kr.KryptonClient;
import kr.NotificationType;
import kr.ToastBuilder;
import net.minecraft.class_1799;
import net.minecraft.class_368;

public class Notifications {
    public static void vjq(NotificationType var0, String var1, String var2) {
        Notifications.tmf(var0, var1, var2, null, 2500L);
    }

    public static void bfh(NotificationType var0, String var1, String var2, class_1799 var3) {
        Notifications.tmf(var0, var1, var2, var3, 2500L);
    }

    public static void tmf(NotificationType var0, String var1, String var2, class_1799 var3, long var4) {
        int var9 = -1530708975;
        class_1799 var6 = var3 != null && !var3.method_7960() ? var3 : var0.lnd();
        Hud var7 = null;
        if (KryptonClient.euq != null && KryptonClient.euq.xp() != null) {
            var7 = (Hud)KryptonClient.euq.xp().is(Hud.class);
        }
        var9 = 424589199;
        while (true) {
            switch (((var9 ^ 0x4E006CD2) - 697175134 + 123845363 - 892621238 ^ 0x57C538C9) + 1989980881) {
                case -558384401: {
                    ToastBuilder var8 = new ToastBuilder(var1);
                    if (var2 != null && !var2.isEmpty()) {
                        var8.kq(var2);
                    }
                    var9 = 749660519;
                    block8: while (true) {
                        switch ((var9 + 1147454591 + 1207820794 ^ 0x1E878181) - 1301204869 + 841270135 + 1601482402) {
                            default: {
                                var8.qzl(var4);
                                if (KryptonClient.lr != null && KryptonClient.lr.method_1566() != null) {
                                    KryptonClient.lr.method_1566().method_1999((class_368)var8.cwc());
                                }
                                var9 = -1956098517;
                                continue block8;
                            }
                            case -341790475: {
                                if (var6 != null && !var6.method_7960()) {
                                    var8.faw(var6.method_7909());
                                }
                                var9 = -547201399;
                                continue block8;
                            }
                            case 1297618873: 
                        }
                        break;
                    }
                    return;
                }
            }
            if (var7 != null && var7.isEnabled()) {
                var7.gxt(var0, var1, var2, var6, var4);
                return;
            }
            var9 = -650199254;
        }
    }

    public static void bl(String var0, String var1) {
        Notifications.vjq(NotificationType.ivus, var0, var1);
    }

    public static void lyi(String var0, String var1) {
        Notifications.vjq(NotificationType.yh, var0, var1);
    }

    public static void hxk(String var0, String var1) {
        Notifications.vjq(NotificationType.wkz, var0, var1);
    }

    public static void ooc(String var0, String var1) {
        Notifications.vjq(NotificationType.al, var0, var1);
    }
}

