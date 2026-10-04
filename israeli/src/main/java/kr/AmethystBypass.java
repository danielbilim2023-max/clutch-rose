/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1923
 *  net.minecraft.class_1944
 *  net.minecraft.class_2246
 *  net.minecraft.class_2248
 *  net.minecraft.class_2338
 *  net.minecraft.class_2338$class_2339
 *  net.minecraft.class_2350
 *  net.minecraft.class_243
 *  net.minecraft.class_2680
 *  net.minecraft.class_2818
 *  net.minecraft.class_2826
 *  net.minecraft.class_310
 *  net.minecraft.class_3562
 *  net.minecraft.class_638
 */
package kr;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import kr.AmethystMethod;
import kr.BooleanSetting;
import kr.EnumSetting;
import kr.EspStyle;
import kr.EventHandler;
import kr.KryptonColor;
import kr.Module;
import kr.ModuleCategory;
import kr.WorldRenderEvent;
import kr.WorldTickEvent;
import net.minecraft.class_1923;
import net.minecraft.class_1944;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_310;
import net.minecraft.class_3562;
import net.minecraft.class_638;

public class AmethystBypass
extends Module {
    private static final KryptonColor FILL = new KryptonColor(200, 130, 255, 255);
    private static final KryptonColor LINE = new KryptonColor(200, 130, 255, 255);
    private static final long LIGHT_BUDGET_NANOS = 2000000L;
    private static final int RESCAN_TICKS = 20;
    public EnumSetting method;
    public BooleanSetting tracer;
    private volatile int[] hits = new int[0];
    private int tick;
    private ExecutorService exec;
    private final AtomicBoolean scanning = new AtomicBoolean(false);
    private final Queue<class_1923> litQueue = new ArrayDeque<class_1923>();
    private final Set<Long> litFound = new HashSet<Long>();

    public AmethystBypass() {
        super("AmethystBypass", "Shows amethyst on donut", -1, ModuleCategory.BASEFINDING);
        this.method = new EnumSetting<AmethystMethod>("Method", AmethystMethod.BYPASS, AmethystMethod.class);
        this.tracer = new BooleanSetting("Tracer", false);
        this.method.onChanged(() -> {
            if (this.isEnabled()) {
                this.restart();
            }
        });
        this.addSettings(this.method, this.tracer);
    }

    public AmethystMethod method() {
        return (AmethystMethod)this.method.ew();
    }

    @Override
    public void onEnable() {
        super.onEnable();
        this.restart();
    }

    @Override
    public void onDisable() {
        super.onDisable();
        if (this.exec != null) {
            this.exec.shutdownNow();
            this.exec = null;
        }
        this.scanning.set(false);
        this.hits = new int[0];
        this.litQueue.clear();
        this.litFound.clear();
    }

    private void restart() {
        if (this.exec != null) {
            this.exec.shutdownNow();
            this.exec = null;
        }
        this.hits = new int[0];
        this.tick = 0;
        this.scanning.set(false);
        this.litQueue.clear();
        this.litFound.clear();
        this.exec = Executors.newSingleThreadExecutor(r -> {
            Thread t2 = new Thread(r, "AmethystBypass-Scan");
            t2.setDaemon(true);
            return t2;
        });
    }

    private static boolean isBud(class_2680 s) {
        class_2248 b = s.method_26204();
        return b == class_2246.field_27164 || b == class_2246.field_27163 || b == class_2246.field_27162;
    }

    private static boolean isGeode(class_2680 s) {
        return s.method_27852(class_2246.field_27159) || s.method_27852(class_2246.field_27160);
    }

    @EventHandler
    public void gd(WorldTickEvent var1) {
        if (this.mc.field_1687 == null || this.mc.field_1724 == null) {
            return;
        }
        if (this.method() == AmethystMethod.LIGHT) {
            this.tickLight();
            return;
        }
        if (++this.tick < 20) {
            return;
        }
        this.tick = 0;
        if (!this.scanning.compareAndSet(false, true)) {
            return;
        }
        class_1923 pp = new class_1923(this.mc.field_1724.method_24515());
        int vd = (Integer)this.mc.field_1690.method_42503().method_41753();
        class_638 w = this.mc.field_1687;
        this.exec.submit(() -> {
            try {
                if (w != null) {
                    this.scan(w, pp.field_9181, pp.field_9180, vd);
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

    private void tickLight() {
        if (this.litQueue.isEmpty()) {
            if (++this.tick < 20) {
                return;
            }
            this.tick = 0;
            class_1923 pp = new class_1923(this.mc.field_1724.method_24515());
            int vd = (Integer)this.mc.field_1690.method_42503().method_41753();
            this.litFound.clear();
            for (int cx = pp.field_9181 - vd; cx <= pp.field_9181 + vd; ++cx) {
                for (int cz2 = pp.field_9180 - vd; cz2 <= pp.field_9180 + vd; ++cz2) {
                    if (!this.mc.field_1687.method_8393(cx, cz2)) continue;
                    this.litQueue.add(new class_1923(cx, cz2));
                }
            }
        }
        long deadline = System.nanoTime() + 2000000L;
        while (!this.litQueue.isEmpty() && System.nanoTime() < deadline) {
            class_1923 cp = this.litQueue.poll();
            if (!this.mc.field_1687.method_8393(cp.field_9181, cp.field_9180)) continue;
            AmethystBypass.collectGrowth(this.mc.field_1687.method_8497(cp.field_9181, cp.field_9180), this.litFound);
        }
        if (!this.litQueue.isEmpty()) {
            return;
        }
        int[] buf = new int[this.litFound.size() * 3];
        int i = 0;
        for (long packed : this.litFound) {
            buf[i++] = class_2338.method_10061((long)packed);
            buf[i++] = class_2338.method_10071((long)packed);
            buf[i++] = class_2338.method_10083((long)packed);
        }
        this.hits = buf;
    }

    static void collectGrowth(class_2818 chunk, Set<Long> into) {
        if (chunk == null) {
            return;
        }
        class_2826[] sections = chunk.method_12006();
        int bottom = chunk.method_31607();
        class_1923 cp = chunk.method_12004();
        for (int si = 0; si < sections.length; ++si) {
            class_2826 s = sections[si];
            if (s == null || s.method_38292() || !s.method_19523(AmethystBypass::isGeode)) continue;
            int baseY = bottom + (si << 4);
            for (int ly = 0; ly < 16; ++ly) {
                for (int lz = 0; lz < 16; ++lz) {
                    for (int lx = 0; lx < 16; ++lx) {
                        class_2338 at;
                        int light;
                        class_2680 state = s.method_12254(lx, ly, lz);
                        if (state.method_26213() > 0 || !AmethystBypass.isStageLight(light = AmethystBypass.blockLight(at = new class_2338(cp.method_8326() + lx, baseY + ly, cp.method_8328() + lz))) || !AmethystBypass.linesGeode(at) || !AmethystBypass.isSource(at, light)) continue;
                        into.add(at.method_10063());
                    }
                }
            }
        }
    }

    private static int blockLight(class_2338 pos) {
        try {
            return class_310.method_1551().field_1687.method_22336().method_15562(class_1944.field_9282).method_15543(pos);
        }
        catch (Throwable ignored) {
            return 0;
        }
    }

    private static boolean linesGeode(class_2338 pos) {
        class_310 mc = class_310.method_1551();
        if (mc.field_1687 == null) {
            return false;
        }
        for (class_2350 dir : class_2350.values()) {
            if (!AmethystBypass.isGeode(mc.field_1687.method_8320(pos.method_10093(dir)))) continue;
            return true;
        }
        return false;
    }

    private static boolean isStageLight(int light) {
        return light == 1 || light == 2 || light == 4 || light == 5;
    }

    private static boolean isSource(class_2338 pos, int light) {
        class_3562 prov;
        class_310 mc = class_310.method_1551();
        if (mc.field_1687 == null) {
            return false;
        }
        try {
            prov = mc.field_1687.method_22336().method_15562(class_1944.field_9282);
        }
        catch (Throwable ignored) {
            return false;
        }
        for (class_2350 dir : class_2350.values()) {
            if (prov.method_15543(pos.method_10093(dir)) < light) continue;
            return false;
        }
        return true;
    }

    private void scan(class_638 w, int pcx, int pcz, int vd) {
        ArrayList<int[]> out = new ArrayList<int[]>();
        for (int cx = pcx - vd; cx <= pcx + vd; ++cx) {
            block1: for (int cz2 = pcz - vd; cz2 <= pcz + vd; ++cz2) {
                class_2818 chunk;
                if (!w.method_8393(cx, cz2) || (chunk = w.method_8497(cx, cz2)) == null) continue;
                class_2826[] sections = chunk.method_12006();
                int bottom = chunk.method_31607();
                class_1923 cp = chunk.method_12004();
                for (int si = 0; si < sections.length; ++si) {
                    class_2826 s = sections[si];
                    if (s == null || !s.method_19523(AmethystBypass::isBud)) continue;
                    int baseY = bottom + (si << 4);
                    int[] spot = this.pick(chunk, s, baseY, cp);
                    if (spot != null) {
                        out.add(spot);
                        continue block1;
                    }
                    out.add(new int[]{cp.method_8326() + 8, baseY + 8, cp.method_8328() + 8});
                    continue block1;
                }
            }
        }
        int[] buf = new int[out.size() * 3];
        int i = 0;
        for (int[] h : out) {
            buf[i++] = h[0];
            buf[i++] = h[1];
            buf[i++] = h[2];
        }
        this.hits = buf;
    }

    private int[] pick(class_2818 chunk, class_2826 s, int baseY, class_1923 cp) {
        class_2338.class_2339 probe = new class_2338.class_2339();
        int[] best = null;
        int bestHash = Integer.MAX_VALUE;
        for (int ly = 0; ly < 16; ++ly) {
            int wy = baseY + ly;
            for (int lz = 0; lz < 16; ++lz) {
                for (int lx = 0; lx < 16; ++lx) {
                    int hash;
                    if (!s.method_12254(lx, ly, lz).method_26215()) continue;
                    int wx = cp.method_8326() + lx;
                    int wz = cp.method_8328() + lz;
                    boolean lining = false;
                    for (class_2350 dir : class_2350.values()) {
                        int px = wx + dir.method_10148();
                        int py = wy + dir.method_10164();
                        int pz = wz + dir.method_10165();
                        if (px >> 4 != cp.field_9181 || pz >> 4 != cp.field_9180) continue;
                        probe.method_10103(px, py, pz);
                        class_2248 b = chunk.method_8320((class_2338)probe).method_26204();
                        if (b != class_2246.field_27159 && b != class_2246.field_27160) continue;
                        lining = true;
                        break;
                    }
                    if (!lining || (hash = AmethystBypass.scatter(wx, wy, wz)) >= bestHash) continue;
                    bestHash = hash;
                    best = new int[]{wx, wy, wz};
                }
            }
        }
        return best;
    }

    private static int scatter(int x, int y, int z2) {
        long h = (long)x * -7046029254386353131L ^ (long)y * -4417276706812531889L ^ (long)z2 * 1609587929392839161L;
        h ^= h >>> 29;
        h *= -4658895280553007687L;
        h ^= h >>> 32;
        return Math.floorMod(h, 100);
    }

    @EventHandler
    public void jw(WorldRenderEvent var1) {
        int[] h = this.hits;
        if (h.length == 0 || this.mc.field_1687 == null) {
            return;
        }
        boolean doTracer = this.tracer.ax() && this.mc.field_1773.method_19418() != null;
        double cx = 0.0;
        double cy = 0.0;
        double cz2 = 0.0;
        if (doTracer) {
            class_243 cam = this.mc.field_1773.method_19418().method_71156();
            cx = cam.field_1352;
            cy = cam.field_1351;
            cz2 = cam.field_1350;
        }
        for (int i = 0; i < h.length; i += 3) {
            if (!this.mc.field_1687.method_8393(h[i] >> 4, h[i + 2] >> 4)) continue;
            var1.xhi.vqo(h[i], h[i + 1], h[i + 2], h[i] + 1, h[i + 1] + 1, h[i + 2] + 1, FILL, LINE, EspStyle.mko, 0);
            if (!doTracer) continue;
            var1.xhi.fzs(cx, cy, cz2, (double)h[i] + 0.5, (double)h[i + 1] + 0.5, (double)h[i + 2] + 0.5, LINE, LINE);
        }
    }
}

