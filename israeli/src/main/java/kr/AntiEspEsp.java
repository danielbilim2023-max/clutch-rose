/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2246
 *  net.minecraft.class_2338
 *  net.minecraft.class_2338$class_2339
 *  net.minecraft.class_2680
 *  net.minecraft.class_638
 */
package kr;

import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import kr.EspStyle;
import kr.EventHandler;
import kr.KryptonColor;
import kr.Module;
import kr.ModuleCategory;
import kr.WorldRenderEvent;
import kr.WorldTickEvent;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_638;

public class AntiEspEsp
extends Module {
    private static final KryptonColor WHITE = new KryptonColor(255, 255, 255, 255);
    private static final KryptonColor TRANSPARENT = new KryptonColor(0, 0, 0, 0);
    private volatile int[] flaggedChunks = new int[0];
    private int tickCounter;
    private ExecutorService scanExecutor;
    private final AtomicBoolean scanning = new AtomicBoolean(false);

    public AntiEspEsp() {
        super("AntiEspEsp", "Useful for relog (only works on donut)", -1, ModuleCategory.BASEFINDING);
    }

    @Override
    public void onEnable() {
        super.onEnable();
        this.flaggedChunks = new int[0];
        this.tickCounter = 0;
        this.scanning.set(false);
        if (this.scanExecutor == null || this.scanExecutor.isShutdown()) {
            this.scanExecutor = Executors.newSingleThreadExecutor(r -> {
                Thread t2 = new Thread(r, "AntiEspEsp-Scan");
                t2.setDaemon(true);
                return t2;
            });
        }
    }

    @Override
    public void onDisable() {
        super.onDisable();
        if (this.scanExecutor != null) {
            this.scanExecutor.shutdownNow();
            this.scanExecutor = null;
        }
        this.scanning.set(false);
        this.flaggedChunks = new int[0];
    }

    @EventHandler
    public void gd(WorldTickEvent var1) {
        if (this.mc.field_1687 == null || this.mc.field_1724 == null) {
            return;
        }
        if (++this.tickCounter < 10) {
            return;
        }
        this.tickCounter = 0;
        if (!this.scanning.compareAndSet(false, true)) {
            return;
        }
        int playerX = this.mc.field_1724.method_24515().method_10263();
        int playerZ = this.mc.field_1724.method_24515().method_10260();
        int vd = (Integer)this.mc.field_1690.method_42503().method_41753();
        class_638 w = this.mc.field_1687;
        this.scanExecutor.submit(() -> {
            try {
                if (w != null) {
                    this.runScan(w, playerX, playerZ, vd);
                }
            }
            catch (Throwable t2) {
                t2.printStackTrace();
            }
            finally {
                this.scanning.set(false);
            }
        });
    }

    private void runScan(class_638 w, int playerX, int playerZ, int vd) {
        int pcx = playerX >> 4;
        int pcz = playerZ >> 4;
        class_2338.class_2339 mp = new class_2338.class_2339();
        ArrayList<int[]> flagged = new ArrayList<int[]>();
        for (int chX = pcx - vd; chX <= pcx + vd; ++chX) {
            for (int chZ = pcz - vd; chZ <= pcz + vd; ++chZ) {
                if (!w.method_8393(chX, chZ)) continue;
                boolean hasOther = false;
                for (int lx = 0; lx < 16 && !hasOther; ++lx) {
                    for (int lz = 0; lz < 16 && !hasOther; ++lz) {
                        mp.method_10103(chX * 16 + lx, -63, chZ * 16 + lz);
                        class_2680 bs = w.method_8320((class_2338)mp);
                        if (bs.method_26215() || bs.method_27852(class_2246.field_28888)) continue;
                        hasOther = true;
                    }
                }
                if (!hasOther) continue;
                flagged.add(new int[]{chX, chZ});
            }
        }
        int[] buf = new int[flagged.size() * 2];
        int i = 0;
        for (int[] p : flagged) {
            buf[i++] = p[0];
            buf[i++] = p[1];
        }
        this.flaggedChunks = buf;
    }

    @EventHandler
    public void jw(WorldRenderEvent var1) {
        int[] cf = this.flaggedChunks;
        if (cf.length == 0 || this.mc.field_1687 == null) {
            return;
        }
        for (int i = 0; i < cf.length; i += 2) {
            if (!this.mc.field_1687.method_8393(cf[i], cf[i + 1])) continue;
            double x = (double)cf[i] * 16.0;
            double z2 = (double)cf[i + 1] * 16.0;
            this.band(var1, x, z2, x + 16.0, z2);
            this.band(var1, x, z2 + 16.0, x + 16.0, z2 + 16.0);
            this.band(var1, x, z2, x, z2 + 16.0);
            this.band(var1, x + 16.0, z2, x + 16.0, z2 + 16.0);
        }
    }

    private void band(WorldRenderEvent event, double x1, double z1, double x2, double z2) {
        if (x1 == x2) {
            event.xhi.vqo(x1 - 0.05, 64.0, Math.min(z1, z2), x1 + 0.05, 64.001, Math.max(z1, z2), WHITE, TRANSPARENT, EspStyle.kg, 0);
        } else {
            event.xhi.vqo(Math.min(x1, x2), 64.0, z1 - 0.05, Math.max(x1, x2), 64.001, z1 + 0.05, WHITE, TRANSPARENT, EspStyle.kg, 0);
        }
    }
}

