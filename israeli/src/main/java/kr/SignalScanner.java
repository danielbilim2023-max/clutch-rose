/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1109
 *  net.minecraft.class_1113
 *  net.minecraft.class_1297
 *  net.minecraft.class_1923
 *  net.minecraft.class_1937
 *  net.minecraft.class_2246
 *  net.minecraft.class_2248
 *  net.minecraft.class_2561
 *  net.minecraft.class_2818
 *  net.minecraft.class_2826
 *  net.minecraft.class_2960
 *  net.minecraft.class_3414
 *  net.minecraft.class_3417
 *  net.minecraft.class_5321
 *  net.minecraft.class_7923
 */
package kr;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import kr.BooleanSetting;
import kr.ColorSetting;
import kr.EnumSetting;
import kr.EspStyle;
import kr.EventHandler;
import kr.KryptonColor;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.SearchAreaMode;
import kr.StringListSetting;
import kr.WorldRenderEvent;
import kr.WorldTickEvent;
import net.minecraft.class_1109;
import net.minecraft.class_1113;
import net.minecraft.class_1297;
import net.minecraft.class_1923;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2561;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_2960;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_5321;
import net.minecraft.class_7923;

public class SignalScanner
extends Module {
    public NumberSetting serverRadius;
    public NumberSetting scanRadius;
    public NumberSetting scanInterval;
    public BooleanSetting chatNotify;
    public BooleanSetting playSound;
    public StringListSetting extraBlocks;
    public BooleanSetting autoDiscover;
    public BooleanSetting render;
    public EnumSetting shapeMode;
    public BooleanSetting fullHeight;
    public NumberSetting yPadding;
    public ColorSetting sideColor;
    public ColorSetting lineColor;
    public BooleanSetting highEntity;
    public ColorSetting highEntityColor;
    public NumberSetting highEntityRadius;
    public NumberSetting highEntityY;
    public BooleanSetting renderSearchArea;
    public ColorSetting searchAreaColor;
    public EnumSetting searchAreaMode;
    public BooleanSetting clearOnEntry;
    private static final class_2248[] AUTO_DISCOVER_CANDIDATES = new class_2248[]{class_2246.field_22109, class_2246.field_10442, class_2246.field_29029, class_2246.field_10013, class_2246.field_29220, class_2246.field_10571, class_2246.field_29026, class_2246.field_23077, class_2246.field_10213, class_2246.field_10260, class_2246.field_47336, class_2246.field_48851};
    private volatile Map<class_1923, Signal> signals = Collections.emptyMap();
    private static boolean jwLogged;
    private static boolean boxLogged;
    private final Set<Long> announcedSignalKeys = ConcurrentHashMap.newKeySet();
    private final Set<Long> announcedDiscoverKeys = ConcurrentHashMap.newKeySet();
    private final Set<Long> seenNearby = ConcurrentHashMap.newKeySet();
    private final Set<Long> clearedSearchChunks = ConcurrentHashMap.newKeySet();
    private class_5321<class_1937> lastDimension;
    private final AtomicBoolean scanRunning = new AtomicBoolean(false);
    private ExecutorService executor;
    private int tickCounter;

    public SignalScanner() {
        super("Signal Scanner", "Detects anomalous signals in remote chunks", -1, ModuleCategory.BASEFINDING);
        this.serverRadius = new NumberSetting("Server Radius", 1.0, 16.0, 4.0, 1.0);
        this.scanRadius = new NumberSetting("Scan Radius", 5.0, 32.0, 12.0, 1.0);
        this.scanInterval = new NumberSetting("Scan Interval", 1.0, 100.0, 20.0, 1.0);
        this.chatNotify = new BooleanSetting("Chat Notify", true);
        this.playSound = new BooleanSetting("Play Sound", true);
        this.extraBlocks = new StringListSetting("Extra Blocks", new ArrayList());
        this.autoDiscover = new BooleanSetting("Auto Discover", false);
        this.render = new BooleanSetting("Render", true);
        this.shapeMode = new EnumSetting<EspStyle>("Shape Mode", EspStyle.mko, EspStyle.class);
        this.fullHeight = new BooleanSetting("Full Height", true);
        this.yPadding = new NumberSetting("Y Padding", 0.0, 32.0, 2.0, 1.0);
        this.sideColor = new ColorSetting("Side Color", 255, 50, 50, 40);
        this.lineColor = new ColorSetting("Line Color", 255, 50, 50, 220);
        this.highEntity = new BooleanSetting("High Entity Chunk", false);
        this.highEntityColor = new ColorSetting("High Entity Color", 120, 0, 255, 100);
        this.highEntityRadius = new NumberSetting("High Entity Radius", 1.0, 5.0, 2.0, 1.0);
        this.highEntityY = new NumberSetting("High Entity Y", -64.0, 320.0, 0.0, 1.0);
        this.renderSearchArea = new BooleanSetting("Render Search Area", false);
        this.searchAreaColor = new ColorSetting("Search Area Color", 200, 200, 200, 25);
        this.searchAreaMode = new EnumSetting<SearchAreaMode>("Search Area Mode", SearchAreaMode.FULL, SearchAreaMode.class);
        this.clearOnEntry = new BooleanSetting("Clear On Entry", true);
        this.addSettings(this.serverRadius, this.scanRadius, this.scanInterval, this.chatNotify, this.playSound, this.extraBlocks, this.autoDiscover, this.render, this.shapeMode, this.fullHeight, this.yPadding, this.sideColor, this.lineColor, this.highEntity, this.highEntityColor, this.highEntityRadius, this.highEntityY, this.renderSearchArea, this.searchAreaColor, this.searchAreaMode, this.clearOnEntry);
    }

    @Override
    public void onEnable() {
        super.onEnable();
        this.signals = Collections.emptyMap();
        this.announcedSignalKeys.clear();
        this.announcedDiscoverKeys.clear();
        this.seenNearby.clear();
        this.clearedSearchChunks.clear();
        this.lastDimension = null;
        this.tickCounter = 0;
        if (this.executor == null || this.executor.isShutdown()) {
            this.executor = Executors.newSingleThreadExecutor(r -> {
                Thread t2 = new Thread(r, "SignalScanner");
                t2.setDaemon(true);
                t2.setPriority(1);
                return t2;
            });
        }
    }

    @Override
    public void onDisable() {
        super.onDisable();
        if (this.executor != null) {
            this.executor.shutdownNow();
            this.executor = null;
        }
        this.signals = Collections.emptyMap();
        this.announcedSignalKeys.clear();
        this.announcedDiscoverKeys.clear();
        this.seenNearby.clear();
        this.clearedSearchChunks.clear();
    }

    private static long chunkKey(int x, int z2) {
        return (long)x << 32 | (long)z2 & 0xFFFFFFFFL;
    }

    private Set<class_2248> buildSignalSet() {
        HashSet<class_2248> set = new HashSet<class_2248>();
        set.add(class_2246.field_27160);
        for (Object id : this.extraBlocks.tz()) {
            try {
                String s = String.valueOf(id);
                Object full = s.contains(":") ? s : "minecraft:" + s;
                Optional.ofNullable((class_2248)class_7923.field_41175.method_63535(class_2960.method_60654((String)full))).ifPresent(set::add);
            }
            catch (Exception exception) {}
        }
        return set;
    }

    private Set<class_2248> buildScanSet(Set<class_2248> signalSet) {
        if (!this.autoDiscover.ax()) {
            return signalSet;
        }
        HashSet<class_2248> full = new HashSet<class_2248>(signalSet);
        full.addAll(Arrays.asList(AUTO_DISCOVER_CANDIDATES));
        return full;
    }

    @EventHandler
    public void gd(WorldTickEvent var1) {
        if (this.mc.field_1724 == null || this.mc.field_1687 == null) {
            return;
        }
        if (this.mc.field_1687.method_27983() != this.lastDimension) {
            this.lastDimension = this.mc.field_1687.method_27983();
            this.seenNearby.clear();
            this.announcedSignalKeys.clear();
            this.announcedDiscoverKeys.clear();
            this.clearedSearchChunks.clear();
            this.signals = Collections.emptyMap();
        }
        int serverR = (int)this.serverRadius.ati();
        class_1923 playerChunk = new class_1923(this.mc.field_1724.method_24515());
        if (this.clearOnEntry.ax()) {
            this.clearedSearchChunks.add(SignalScanner.chunkKey(playerChunk.field_9181, playerChunk.field_9180));
        }
        for (int cx = -serverR; cx <= serverR; ++cx) {
            for (int cz2 = -serverR; cz2 <= serverR; ++cz2) {
                this.seenNearby.add(SignalScanner.chunkKey(playerChunk.field_9181 + cx, playerChunk.field_9180 + cz2));
            }
        }
        if (++this.tickCounter < (int)this.scanInterval.ati()) {
            return;
        }
        this.tickCounter = 0;
        this.dispatchScan();
    }

    private void dispatchScan() {
        if (this.executor == null || this.executor.isShutdown()) {
            return;
        }
        if (!this.scanRunning.compareAndSet(false, true)) {
            return;
        }
        class_1923 playerChunk = new class_1923(this.mc.field_1724.method_24515());
        int serverR = (int)this.serverRadius.ati();
        int scanR = Math.max((int)this.scanRadius.ati(), serverR + 1);
        int worldBottom = this.mc.field_1687.method_31607();
        Set<class_2248> signalSet = this.buildSignalSet();
        Set<class_2248> scanSet = this.buildScanSet(signalSet);
        ArrayList<class_2818> chunks = new ArrayList<class_2818>();
        for (int cx = -scanR; cx <= scanR; ++cx) {
            for (int cz2 = -scanR; cz2 <= scanR; ++cz2) {
                class_2818 chunk;
                int wz;
                int wx;
                if (Math.max(Math.abs(cx), Math.abs(cz2)) <= serverR || this.seenNearby.contains(SignalScanner.chunkKey(wx = playerChunk.field_9181 + cx, wz = playerChunk.field_9180 + cz2)) || (chunk = this.mc.field_1687.method_8497(wx, wz)) == null || chunk.method_12223()) continue;
                chunks.add(chunk);
            }
        }
        this.executor.submit(() -> {
            try {
                this.runScan(chunks, playerChunk, worldBottom, signalSet, scanSet);
            }
            catch (Throwable t2) {
                t2.printStackTrace();
            }
            finally {
                this.scanRunning.set(false);
            }
        });
    }

    private void runScan(List<class_2818> chunks, class_1923 playerChunk, int worldBottom, Set<class_2248> signalSet, Set<class_2248> scanSet) {
        HashMap<class_1923, Signal> signalChunks = new HashMap<class_1923, Signal>();
        HashMap discoverHits = new HashMap();
        for (class_2818 chunk : chunks) {
            class_2826[] sections;
            try {
                sections = chunk.method_12006();
            }
            catch (Throwable ignored) {
                continue;
            }
            HashMap<class_2248, Integer> counts = new HashMap<class_2248, Integer>();
            int minY = Integer.MAX_VALUE;
            int maxY = Integer.MIN_VALUE;
            for (int i = 0; i < sections.length; ++i) {
                Object section = sections[i];
                if (section == null || section.method_38292()) continue;
                int baseY = worldBottom + (i << 4);
                for (int dy = 0; dy < 16; ++dy) {
                    for (int dx = 0; dx < 16; ++dx) {
                        for (int dz = 0; dz < 16; ++dz) {
                            class_2248 b;
                            try {
                                b = section.method_12254(dx, dy, dz).method_26204();
                            }
                            catch (Throwable ignored) {
                                continue;
                            }
                            if (!scanSet.contains(b)) continue;
                            int wy = baseY + dy;
                            counts.merge(b, 1, Integer::sum);
                            if (wy < minY) {
                                minY = wy;
                            }
                            if (wy <= maxY) continue;
                            maxY = wy;
                        }
                    }
                }
            }
            if (counts.isEmpty()) continue;
            int cdx = chunk.method_12004().field_9181 - playerChunk.field_9181;
            int cdz = chunk.method_12004().field_9180 - playerChunk.field_9180;
            int dist = Math.max(Math.abs(cdx), Math.abs(cdz));
            boolean hasSignal = false;
            for (class_2248 b : counts.keySet()) {
                if (!signalSet.contains(b)) continue;
                hasSignal = true;
                break;
            }
            if (hasSignal) {
                HashMap<class_2248, Integer> signalCounts = new HashMap<class_2248, Integer>(counts);
                signalCounts.keySet().retainAll(signalSet);
                signalChunks.put(chunk.method_12004(), new Signal(chunk.method_12004(), minY, maxY, dist, signalCounts));
            }
            if (!this.autoDiscover.ax()) continue;
            ArrayList<class_2248> discovered = new ArrayList<class_2248>();
            for (class_2248 b : counts.keySet()) {
                if (signalSet.contains(b)) continue;
                discovered.add(b);
            }
            if (discovered.isEmpty()) continue;
            discoverHits.put(chunk.method_12004(), discovered);
        }
        HashMap<class_1923, Signal> merged = new HashMap<class_1923, Signal>(this.signals);
        ArrayList<Signal> newSignals = new ArrayList<Signal>();
        for (Signal s : signalChunks.values()) {
            if (merged.put(s.pos, s) != null || !this.announcedSignalKeys.add(SignalScanner.chunkKey(s.pos.field_9181, s.pos.field_9180))) continue;
            newSignals.add(s);
        }
        this.signals = merged;
        ArrayList<String[]> newDiscoveries = new ArrayList<String[]>();
        for (Map.Entry entry : discoverHits.entrySet()) {
            class_1923 cp = (class_1923)entry.getKey();
            for (class_2248 b : (List)entry.getValue()) {
                long key = SignalScanner.chunkKey(cp.field_9181, cp.field_9180) ^ (long)class_7923.field_41175.method_10206((Object)b);
                if (!this.announcedDiscoverKeys.add(key)) continue;
                newDiscoveries.add(new String[]{"[" + cp.field_9181 + ", " + cp.field_9180 + "]", class_7923.field_41175.method_10221((Object)b).toString()});
            }
        }
        if (!(!this.chatNotify.ax() || newSignals.isEmpty() && newDiscoveries.isEmpty())) {
            this.mc.execute(() -> this.announce(newSignals, newDiscoveries));
        }
    }

    private void announce(List<Signal> newSignals, List<String[]> newDiscoveries) {
        if (!this.isEnabled() || this.mc.field_1687 == null || this.mc.field_1724 == null) {
            return;
        }
        if (!newSignals.isEmpty() && this.playSound.ax()) {
            try {
                this.mc.method_1483().method_4873((class_1113)class_1109.method_24877((class_3414)class_3417.field_14627, (float)1.0f, (float)1.0f));
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        for (Signal s : newSignals) {
            int total = 0;
            for (int c : s.blockCounts.values()) {
                total += c;
            }
            this.mc.field_1724.method_7353(class_2561.method_30163((String)("\u00a7cSignal \u00a77\u00bb \u00a7fchunk \u00a77[" + s.pos.field_9181 + ", " + s.pos.field_9180 + "] \u00a7f\u2014 \u00a7eIntensity: " + total + " \u00a77(" + s.chunkDistance + " chunks out)")), false);
        }
        for (String[] d : newDiscoveries) {
            int frequencyId = d[1].hashCode() & 0xFFFF;
            this.mc.field_1724.method_7353(class_2561.method_30163((String)String.format("\u00a7eNew frequency trace: \u00a7f#%04X \u00a77in chunk \u00a7f%s \u00a77\u2014 anomalous signal detected", frequencyId, d[0])), false);
        }
    }

    @EventHandler
    public void jw(WorldRenderEvent var1) {
        if (!jwLogged) {
            jwLogged = true;
            System.err.println("[Krypton] signalscanner jw reached, signals=" + this.signals.size() + " render=" + this.render.ax() + " xhiNull=" + (var1.xhi == null));
        }
        if (!this.render.ax() || this.mc.field_1687 == null) {
            return;
        }
        Map<class_1923, Signal> current = this.signals;
        if (current.isEmpty()) {
            return;
        }
        EspStyle mode = (EspStyle)this.shapeMode.ew();
        KryptonColor side = this.sideColor.hh();
        KryptonColor line = this.lineColor.hh();
        boolean full = this.fullHeight.ax();
        double pad = this.yPadding.ati();
        int worldBottom = this.mc.field_1687.method_31607();
        int worldTop = worldBottom + this.mc.field_1687.method_31605();
        for (Signal signal : current.values()) {
            double x1 = signal.pos.field_9181 << 4;
            double z1 = signal.pos.field_9180 << 4;
            if (!boxLogged) {
                boxLogged = true;
                System.err.println("[Krypton] signalscanner first box chunk=[" + signal.pos.field_9181 + "," + signal.pos.field_9180 + "] y=[" + (full ? (double)worldBottom : (double)signal.minY - pad) + "," + (full ? (double)worldTop : (double)(signal.maxY + 1) + pad) + "] mode=" + String.valueOf(mode) + " side=" + side.kfl + "," + side.smq + "," + side.gx + "," + side.qg + " line=" + line.kfl + "," + line.smq + "," + line.gx + "," + line.qg);
            }
            var1.xhi.vqo(x1, full ? (double)worldBottom : (double)signal.minY - pad, z1, x1 + 16.0, full ? (double)worldTop : (double)(signal.maxY + 1) + pad, z1 + 16.0, side, line, mode, 0);
        }
        if (this.highEntity.ax()) {
            HashMap<class_1923, Integer> entityCounts = new HashMap<class_1923, Integer>();
            for (class_1297 entity : this.mc.field_1687.method_18112()) {
                class_1923 cp = new class_1923(entity.method_24515());
                entityCounts.merge(cp, 1, Integer::sum);
            }
            int n = (int)this.highEntityRadius.ati();
            KryptonColor heColor = this.highEntityColor.hh();
            double ey = this.highEntityY.ati();
            HashSet<class_1923> best = new HashSet<class_1923>();
            for (Signal s : current.values()) {
                class_1923 bestPos = null;
                int maxCount = -1;
                for (int cx = -n; cx <= n; ++cx) {
                    for (int cz2 = -n; cz2 <= n; ++cz2) {
                        class_1923 p = new class_1923(s.pos.field_9181 + cx, s.pos.field_9180 + cz2);
                        int count = entityCounts.getOrDefault(p, 0);
                        if (count <= maxCount) continue;
                        maxCount = count;
                        bestPos = p;
                    }
                }
                if (bestPos == null) continue;
                best.add(bestPos);
            }
            for (class_1923 cp : best) {
                double x1 = cp.field_9181 << 4;
                double z1 = cp.field_9180 << 4;
                var1.xhi.vqo(x1, ey, z1, x1 + 16.0, ey + 0.1, z1 + 16.0, heColor, heColor, EspStyle.mko, 0);
            }
        }
        if (this.renderSearchArea.ax()) {
            HashSet<class_1923> searchChunks = new HashSet<class_1923>();
            int n = (int)this.highEntityRadius.ati();
            for (Signal s : current.values()) {
                for (int cx = -n; cx <= n; ++cx) {
                    for (int cz3 = -n; cz3 <= n; ++cz3) {
                        long key = SignalScanner.chunkKey(s.pos.field_9181 + cx, s.pos.field_9180 + cz3);
                        if (this.clearOnEntry.ax() && this.clearedSearchChunks.contains(key)) continue;
                        searchChunks.add(new class_1923(s.pos.field_9181 + cx, s.pos.field_9180 + cz3));
                    }
                }
            }
            KryptonColor sac = this.searchAreaColor.hh();
            SearchAreaMode areaMode = (SearchAreaMode)this.searchAreaMode.ew();
            double ey = this.highEntityY.ati();
            for (class_1923 cp : searchChunks) {
                double x1 = cp.field_9181 << 4;
                double z1 = cp.field_9180 << 4;
                double yMin = areaMode == SearchAreaMode.FULL ? (double)worldBottom : ey;
                double yMax = areaMode == SearchAreaMode.FULL ? (double)worldTop : ey + 0.1;
                var1.xhi.vqo(x1, yMin, z1, x1 + 16.0, yMax, z1 + 16.0, sac, sac, EspStyle.mko, 0);
            }
        }
    }

    public int getSignalCount() {
        return this.signals.size();
    }

    private static final class Signal {
        final class_1923 pos;
        final int minY;
        final int maxY;
        final int chunkDistance;
        final Map<class_2248, Integer> blockCounts;

        Signal(class_1923 pos, int minY, int maxY, int chunkDistance, Map<class_2248, Integer> blockCounts) {
            this.pos = pos;
            this.minY = minY;
            this.maxY = maxY;
            this.chunkDistance = chunkDistance;
            this.blockCounts = blockCounts;
        }
    }
}

