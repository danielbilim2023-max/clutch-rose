/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1923
 *  net.minecraft.class_1937
 *  net.minecraft.class_1944
 *  net.minecraft.class_2246
 *  net.minecraft.class_2338
 *  net.minecraft.class_2338$class_2339
 *  net.minecraft.class_2382
 *  net.minecraft.class_2680
 *  net.minecraft.class_2818
 *  net.minecraft.class_638
 */
package kr;

import java.lang.invoke.CallSite;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kr.BlockUpdateEvent;
import kr.BooleanSetting;
import kr.ChunkDataEvent;
import kr.ColorSetting;
import kr.EnumSetting;
import kr.EspStyle;
import kr.EventHandler;
import kr.KryptonColor;
import kr.KryptonEnum;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.WorldRenderEvent;
import kr.WorldTickEvent;
import net.minecraft.class_1923;
import net.minecraft.class_1937;
import net.minecraft.class_1944;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2382;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_638;

public class ShurraSusChunkFinder
extends Module {
    private static final int MIN_Y = -64;
    private static final int MAX_Y = 64;
    private static final double FIXED_Y_LEVEL = 63.0;
    private static final double PLATE_THICKNESS = 0.05;
    private static final int MAX_RENDER_BOXES_PER_CHUNK = 400;
    private static final int[][] NEIGHBORS = new int[][]{{1, 0, 0}, {-1, 0, 0}, {0, 1, 0}, {0, -1, 0}, {0, 0, 1}, {0, 0, -1}};
    public BooleanSetting susChunks;
    public EnumSetting susShapeMode;
    public EnumSetting shapeStyle;
    public NumberSetting threshold;
    public NumberSetting susDistance;
    public NumberSetting susOpacity;
    public ColorSetting susSideColor;
    public ColorSetting susLineColor;
    public BooleanSetting animations;
    public NumberSetting animSpeed;
    public BooleanSetting markChunks;
    public ColorSetting chunkSideColor;
    public ColorSetting chunkLineColor;
    public BooleanSetting renderClusters;
    public EnumSetting shapeMode;
    public ColorSetting sideColor;
    public ColorSetting lineColor;
    public final Set<Long> queuedChunks = ConcurrentHashMap.newKeySet();
    public final Set<class_1923> notifiedChunks = ConcurrentHashMap.newKeySet();
    public final Set<class_1923> markedChunks = ConcurrentHashMap.newKeySet();
    public final Set<class_1923> ungrownChunks = ConcurrentHashMap.newKeySet();
    public final Set<class_1923> confirmedGrownChunks = ConcurrentHashMap.newKeySet();
    public final Map<class_1923, Integer> geodeChunkHits = new ConcurrentHashMap<class_1923, Integer>();
    public final Map<class_1923, Integer> visibleBuddingHits = new ConcurrentHashMap<class_1923, Integer>();
    public final Map<class_1923, Set<class_2338>> foundPositions = new ConcurrentHashMap<class_1923, Set<class_2338>>();
    public final ExecutorService scanExecutor = Executors.newSingleThreadExecutor(runnable -> {
        Thread thread = new Thread(runnable, "ShurraSus-HorizonScanner");
        thread.setDaemon(true);
        thread.setPriority(1);
        return thread;
    });
    public final LinkedBlockingQueue<long[]> scanQueue = new LinkedBlockingQueue();
    public final AtomicBoolean scannerRunning = new AtomicBoolean(false);
    private int tickCounter;
    private final List<AnimatedSusBox> animatedBoxes = new ArrayList<AnimatedSusBox>();
    private long lastFrameTime = 0L;

    public ShurraSusChunkFinder() {
        super("Shurra Sus Chunk Finder", "Finds sus geode regions and amethyst clusters", -1, ModuleCategory.BASEFINDING);
        this.susChunks = new BooleanSetting("Sus Chunks", true);
        this.susShapeMode = new EnumSetting<EspStyle>("Sus Shape Mode", EspStyle.mko, EspStyle.class);
        this.shapeStyle = new EnumSetting<PlateStyle>("Render Style", PlateStyle.Rectangles, PlateStyle.class);
        this.threshold = new NumberSetting("Sensitivity", 32.0, 100.0, 32.0, 1.0);
        this.susDistance = new NumberSetting("Simulation Distance", 2.0, 16.0, 4.0, 1.0);
        this.susOpacity = new NumberSetting("Sus Opacity", 0.0, 1.0, 0.5, 0.05);
        this.susSideColor = new ColorSetting("Sus Side Color", 240, 25, 25, 140);
        this.susLineColor = new ColorSetting("Sus Line Color", 255, 30, 30, 255);
        this.animations = new BooleanSetting("Animations", true);
        this.animSpeed = new NumberSetting("Animation Speed", 1.0, 20.0, 4.0, 0.5);
        this.markChunks = new BooleanSetting("Mark Grown Geodes", false);
        this.chunkSideColor = new ColorSetting("Grown Side Color", 180, 100, 255, 60);
        this.chunkLineColor = new ColorSetting("Grown Line Color", 180, 100, 255, 255);
        this.renderClusters = new BooleanSetting("Render Clusters", true);
        this.shapeMode = new EnumSetting<EspStyle>("Cluster Shape Mode", EspStyle.mko, EspStyle.class);
        this.sideColor = new ColorSetting("Cluster Side Color", 180, 100, 255, 60);
        this.lineColor = new ColorSetting("Cluster Line Color", 180, 100, 255, 160);
        this.addSettings(this.susChunks, this.susShapeMode, this.shapeStyle, this.threshold, this.susDistance, this.susOpacity, this.susSideColor, this.susLineColor, this.animations, this.animSpeed, this.markChunks, this.chunkSideColor, this.chunkLineColor, this.renderClusters, this.shapeMode, this.sideColor, this.lineColor);
    }

    public int getEffectiveScanRadius() {
        if (this.mc != null && this.mc.field_1690 != null) {
            try {
                return Math.max(2, Math.min(32, (Integer)this.mc.field_1690.method_42503().method_41753()));
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return 16;
    }

    public int getEffectiveSusRadius() {
        return (int)this.susDistance.ati();
    }

    @Override
    public void onEnable() {
        super.onEnable();
        this.scanQueue.clear();
        this.queuedChunks.clear();
        this.foundPositions.clear();
        this.geodeChunkHits.clear();
        this.visibleBuddingHits.clear();
        this.markedChunks.clear();
        this.ungrownChunks.clear();
        this.notifiedChunks.clear();
        this.animatedBoxes.clear();
        this.lastFrameTime = 0L;
        this.tickCounter = 0;
        this.enqueueFullScan();
    }

    @Override
    public void onDisable() {
        super.onDisable();
        this.scanQueue.clear();
        this.queuedChunks.clear();
        this.foundPositions.clear();
        this.geodeChunkHits.clear();
        this.visibleBuddingHits.clear();
        this.markedChunks.clear();
        this.ungrownChunks.clear();
        this.confirmedGrownChunks.clear();
        this.notifiedChunks.clear();
        this.animatedBoxes.clear();
    }

    @EventHandler
    public void lg(ChunkDataEvent var1) {
        if (this.mc.field_1687 == null || this.mc.field_1724 == null) {
            return;
        }
        this.enqueueChunk(var1.jn.method_11523(), var1.jn.method_11524());
    }

    @EventHandler
    public void ou(BlockUpdateEvent var1) {
        if (this.mc.field_1687 == null || this.mc.field_1724 == null) {
            return;
        }
        class_2338 pos = var1.ae;
        if (pos == null) {
            return;
        }
        if (this.scannerRunning.compareAndSet(false, true)) {
            this.scanExecutor.submit(() -> {
                try {
                    this.enqueueChunk(pos.method_10263() >> 4, pos.method_10260() >> 4);
                }
                finally {
                    this.scannerRunning.set(false);
                }
            });
        }
    }

    @EventHandler
    public void gd(WorldTickEvent var1) {
        if (this.mc.field_1724 == null || this.mc.field_1687 == null) {
            return;
        }
        ++this.tickCounter;
        if (this.tickCounter % 10 == 0) {
            if (this.mc.field_1724 == null || this.mc.field_1687 == null) {
                return;
            }
            this.pruneFarClusters();
            int n = this.getEffectiveScanRadius();
            class_1923 playerPos = this.mc.field_1724.method_31476();
            for (int i = -n; i <= n; ++i) {
                for (int j = -n; j <= n; ++j) {
                    this.enqueueChunk(playerPos.field_9181 + i, playerPos.field_9180 + j);
                }
            }
        }
        this.drainScanQueue();
    }

    private void pruneFarClusters() {
        if (this.mc.field_1724 == null) {
            return;
        }
        int n = this.getEffectiveScanRadius() + 6;
        class_1923 playerPos = this.mc.field_1724.method_31476();
        HashSet<class_1923> all = new HashSet<class_1923>();
        all.addAll(this.markedChunks);
        all.addAll(this.ungrownChunks);
        all.addAll(this.confirmedGrownChunks);
        all.addAll(this.foundPositions.keySet());
        all.addAll(this.geodeChunkHits.keySet());
        all.addAll(this.visibleBuddingHits.keySet());
        for (class_1923 pos : all) {
            int dz;
            int dx = Math.abs(pos.field_9181 - playerPos.field_9181);
            if (Math.max(dx, dz = Math.abs(pos.field_9180 - playerPos.field_9180)) <= n) continue;
            this.unloadChunk(pos);
        }
    }

    public void unloadChunk(class_1923 pos) {
        this.foundPositions.remove(pos);
        this.geodeChunkHits.remove(pos);
        this.visibleBuddingHits.remove(pos);
        this.markedChunks.remove(pos);
        this.ungrownChunks.remove(pos);
        this.confirmedGrownChunks.remove(pos);
        this.notifiedChunks.remove(pos);
        this.queuedChunks.remove(ShurraSusChunkFinder.encodeChunk(pos.field_9181, pos.field_9180));
    }

    private void syncAnimatedBoxes(List<SusRegion> list) {
        for (AnimatedSusBox box : this.animatedBoxes) {
            box.targetAlpha = 0.0;
        }
        for (SusRegion region : list) {
            double x1 = region.minBlockX();
            double z1 = region.minBlockZ();
            double x2 = region.maxBlockX();
            double z2 = region.maxBlockZ();
            AnimatedSusBox bestBox = null;
            double minSqDist = Double.MAX_VALUE;
            for (AnimatedSusBox box : this.animatedBoxes) {
                double dz;
                double dx;
                double sqDist;
                if (box.targetAlpha > 0.0 || (sqDist = (dx = (box.targetX1 + box.targetX2) / 2.0 - (x1 + x2) / 2.0) * dx + (dz = (box.targetZ1 + box.targetZ2) / 2.0 - (z1 + z2) / 2.0) * dz) >= minSqDist) continue;
                minSqDist = sqDist;
                bestBox = box;
            }
            if (bestBox != null && minSqDist < 10000.0) {
                bestBox.targetX1 = x1;
                bestBox.targetZ1 = z1;
                bestBox.targetX2 = x2;
                bestBox.targetZ2 = z2;
                bestBox.targetAlpha = 1.0;
                continue;
            }
            AnimatedSusBox newBox = new AnimatedSusBox(x1, z1, x2, z2);
            newBox.targetAlpha = 1.0;
            this.animatedBoxes.add(newBox);
        }
    }

    @EventHandler
    public void jw(WorldRenderEvent var1) {
        if (this.mc.field_1687 == null || this.mc.field_1724 == null) {
            return;
        }
        long l = System.nanoTime();
        double delta = this.lastFrameTime == 0L ? 0.016 : Math.min(0.1, (double)(l - this.lastFrameTime) / 1.0E9);
        this.lastFrameTime = l;
        double y1 = 63.0;
        double y2 = y1 + 0.05;
        if (this.susChunks.ax() && !this.geodeChunkHits.isEmpty()) {
            List<SusRegion> regions = this.calculateSusRegions();
            KryptonColor side = this.susSideColor.hh();
            KryptonColor line = this.susLineColor.hh();
            boolean doAnim = this.animations.ax();
            this.syncAnimatedBoxes(regions);
            double speed = this.animSpeed.ati();
            double opacity = this.susOpacity.ati();
            EspStyle sMode = (EspStyle)this.susShapeMode.ew();
            Iterator<AnimatedSusBox> it = this.animatedBoxes.iterator();
            while (it.hasNext()) {
                AnimatedSusBox box = it.next();
                box.update(delta, speed, doAnim);
                if (box.dead) {
                    it.remove();
                    continue;
                }
                double a = Math.max(0.0, Math.min(1.0, box.alpha)) * opacity;
                KryptonColor f = ShurraSusChunkFinder.withAlpha(side, a);
                KryptonColor o = ShurraSusChunkFinder.withAlpha(line, a);
                var1.xhi.vqo(box.currX1, y1, box.currZ1, box.currX2, y2, box.currZ2, f, o, sMode, 0);
            }
        } else {
            this.animatedBoxes.clear();
        }
        if (this.markChunks.ax() && !this.markedChunks.isEmpty()) {
            KryptonColor grownSide = this.chunkSideColor.hh();
            KryptonColor grownLine = this.chunkLineColor.hh();
            for (class_1923 pos : this.markedChunks) {
                double sx = pos.method_8326();
                double sz = pos.method_8328();
                var1.xhi.vqo(sx, y1, sz, sx + 16.0, y2, sz + 16.0, grownSide, grownLine, EspStyle.mko, 0);
            }
        }
        if (this.foundPositions.isEmpty() || !this.renderClusters.ax()) {
            return;
        }
        KryptonColor clusterSide = this.sideColor.hh();
        KryptonColor clusterLine = this.lineColor.hh();
        EspStyle mode = (EspStyle)this.shapeMode.ew();
        int thresh = Math.max(6, (int)this.threshold.ati());
        block2: for (Map.Entry<class_1923, Set<class_2338>> entry : this.foundPositions.entrySet()) {
            class_1923 pos = entry.getKey();
            int hits = this.geodeChunkHits.getOrDefault(pos, 0);
            Set<class_2338> set = entry.getValue();
            if (!this.markedChunks.contains(pos) && hits < thresh || set == null || set.isEmpty()) continue;
            int count = 0;
            for (class_2338 bpos : set) {
                if (count++ >= 400) continue block2;
                var1.xhi.vqo(bpos.method_10263(), bpos.method_10264(), bpos.method_10260(), bpos.method_10263() + 1, bpos.method_10264() + 1, bpos.method_10260() + 1, clusterSide, clusterLine, mode, 0);
            }
        }
    }

    private static KryptonColor withAlpha(KryptonColor c, double a) {
        return new KryptonColor(c.kfl, c.smq, c.gx, (int)Math.max(0.0, Math.min(255.0, (double)c.qg * a)));
    }

    public List<SusRegion> calculateSusRegions() {
        if (this.geodeChunkHits.isEmpty() && this.ungrownChunks.isEmpty() && this.confirmedGrownChunks.isEmpty()) {
            return Collections.emptyList();
        }
        int susRad = this.getEffectiveSusRadius();
        int sensitivity = (int)this.threshold.ati();
        HashSet<class_1923> allGeodeChunks = new HashSet<class_1923>(this.geodeChunkHits.keySet());
        allGeodeChunks.addAll(this.ungrownChunks);
        allGeodeChunks.addAll(this.confirmedGrownChunks);
        ArrayList<class_1923> chunkList = new ArrayList<class_1923>(allGeodeChunks);
        ArrayList<GeodeStructure> structures = new ArrayList<GeodeStructure>();
        HashSet<class_1923> visited = new HashSet<class_1923>();
        for (class_1923 root : chunkList) {
            if (visited.contains(root)) continue;
            ArrayList<class_1923> cluster = new ArrayList<class_1923>();
            ArrayDeque<class_1923> queue = new ArrayDeque<class_1923>();
            queue.add(root);
            visited.add(root);
            int minCx = root.field_9181;
            int maxCx = root.field_9181;
            int minCz = root.field_9180;
            int maxCz = root.field_9180;
            int totalHits = 0;
            int maxHits = 0;
            int totalBudding = 0;
            while (!queue.isEmpty()) {
                class_1923 cur = (class_1923)queue.poll();
                cluster.add(cur);
                int n = this.geodeChunkHits.getOrDefault(cur, 0);
                int b = this.visibleBuddingHits.getOrDefault(cur, 0);
                totalHits += n;
                maxHits = Math.max(maxHits, n);
                totalBudding += b;
                minCx = Math.min(minCx, cur.field_9181);
                maxCx = Math.max(maxCx, cur.field_9181);
                minCz = Math.min(minCz, cur.field_9180);
                maxCz = Math.max(maxCz, cur.field_9180);
                for (class_1923 other : chunkList) {
                    if (visited.contains(other) || Math.abs(cur.field_9181 - other.field_9181) > 1 || Math.abs(cur.field_9180 - other.field_9180) > 1 || Math.max(maxCx, other.field_9181) - Math.min(minCx, other.field_9181) > 1 || Math.max(maxCz, other.field_9180) - Math.min(minCz, other.field_9180) > 1) continue;
                    visited.add(other);
                    queue.add(other);
                }
            }
            boolean isGrown = maxHits >= sensitivity || totalHits >= sensitivity;
            for (class_1923 c : cluster) {
                if (!this.confirmedGrownChunks.contains(c)) continue;
                isGrown = true;
                break;
            }
            structures.add(new GeodeStructure(minCx, maxCx, minCz, maxCz, cluster, totalHits, maxHits, totalBudding, isGrown));
        }
        ArrayList<GeodeStructure> grownList = new ArrayList<GeodeStructure>();
        ArrayList<GeodeStructure> ungrownList = new ArrayList<GeodeStructure>();
        HashSet<class_1923> grownPos = new HashSet<class_1923>();
        HashSet<class_1923> ungrownPos = new HashSet<class_1923>();
        for (GeodeStructure g : structures) {
            if (g.isGrown) {
                grownList.add(g);
                grownPos.addAll(g.chunks);
                this.confirmedGrownChunks.addAll(g.chunks);
                continue;
            }
            ungrownList.add(g);
            ungrownPos.addAll(g.chunks);
        }
        this.markedChunks.clear();
        this.markedChunks.addAll(grownPos);
        this.ungrownChunks.clear();
        this.ungrownChunks.addAll(ungrownPos);
        int grownCount = grownList.size();
        if (grownCount == 0) {
            return Collections.emptyList();
        }
        ArrayList<int[]> candidateBoxes = new ArrayList<int[]>();
        ArrayList<Integer> geodeCounts = new ArrayList<Integer>();
        if (grownCount == 1) {
            GeodeStructure g = (GeodeStructure)grownList.get(0);
            candidateBoxes.add(new int[]{g.centerCx - susRad, g.centerCz - susRad, g.centerCx + susRad, g.centerCz + susRad});
            geodeCounts.add(1);
        } else {
            boolean[][] adj = new boolean[grownCount][grownCount];
            for (int i = 0; i < grownCount; ++i) {
                for (int j = i + 1; j < grownCount; ++j) {
                    GeodeStructure g1 = (GeodeStructure)grownList.get(i);
                    GeodeStructure g2 = (GeodeStructure)grownList.get(j);
                    int n = Math.abs(g1.centerCx - g2.centerCx);
                    int dz = Math.abs(g1.centerCz - g2.centerCz);
                    if (n > 2 * susRad || dz > 2 * susRad) continue;
                    adj[i][j] = true;
                    adj[j][i] = true;
                }
            }
            ArrayList<Set<Integer>> cliques = new ArrayList<Set<Integer>>();
            HashSet<Integer> allIdx = new HashSet<Integer>();
            for (int i = 0; i < grownCount; ++i) {
                allIdx.add(i);
            }
            ShurraSusChunkFinder.bronKerbosch(new HashSet<Integer>(), allIdx, new HashSet<Integer>(), adj, cliques);
            HashSet handled = new HashSet();
            for (Set set : cliques) {
                if (set.size() <= 1) continue;
                int minX = Integer.MIN_VALUE;
                int maxX = Integer.MAX_VALUE;
                int minZ = Integer.MIN_VALUE;
                int maxZ = Integer.MAX_VALUE;
                Iterator iterator = set.iterator();
                while (iterator.hasNext()) {
                    int idx = (Integer)iterator.next();
                    GeodeStructure g = (GeodeStructure)grownList.get(idx);
                    minX = Math.max(minX, g.centerCx - susRad);
                    maxX = Math.min(maxX, g.centerCx + susRad);
                    minZ = Math.max(minZ, g.centerCz - susRad);
                    maxZ = Math.min(maxZ, g.centerCz + susRad);
                }
                if (minX > maxX || minZ > maxZ) continue;
                candidateBoxes.add(new int[]{minX, minZ, maxX, maxZ});
                geodeCounts.add(set.size());
                handled.addAll(set);
            }
            for (int i = 0; i < grownCount; ++i) {
                if (handled.contains(i)) continue;
                GeodeStructure geodeStructure = (GeodeStructure)grownList.get(i);
                candidateBoxes.add(new int[]{geodeStructure.centerCx - susRad, geodeStructure.centerCz - susRad, geodeStructure.centerCx + susRad, geodeStructure.centerCz + susRad});
                geodeCounts.add(1);
            }
        }
        ArrayList<SusRegion> regions = new ArrayList<SusRegion>();
        HashSet<CallSite> regionKeys = new HashSet<CallSite>();
        for (int i = 0; i < candidateBoxes.size(); ++i) {
            int[] box = (int[])candidateBoxes.get(i);
            int minX = box[0];
            int n = box[1];
            int maxX = box[2];
            int maxZ = box[3];
            int count = (Integer)geodeCounts.get(i);
            int width = maxX - minX + 1;
            int height = maxZ - n + 1;
            if (width <= 0 || height <= 0) continue;
            ArrayList<GeodeStructure> overlappingUngrown = new ArrayList<GeodeStructure>();
            for (GeodeStructure ug : ungrownList) {
                int ugMinX = ug.centerCx - susRad;
                int ugMaxX = ug.centerCx + susRad;
                int ugMinZ = ug.centerCz - susRad;
                int ugMaxZ = ug.centerCz + susRad;
                if (ugMinX > maxX || ugMaxX < minX || ugMinZ > maxZ || ugMaxZ < n) continue;
                overlappingUngrown.add(ug);
            }
            if (overlappingUngrown.isEmpty()) {
                String key = minX + ":" + n + ":" + maxX + ":" + maxZ;
                if (!regionKeys.add((CallSite)((Object)key))) continue;
                regions.add(new SusRegion(minX, n, maxX, maxZ, count, susRad));
                continue;
            }
            boolean[][] grid = new boolean[width][height];
            int validCount = 0;
            for (int gx = 0; gx < width; ++gx) {
                int worldCx = minX + gx;
                for (int gz = 0; gz < height; ++gz) {
                    int worldCz = n + gz;
                    boolean excluded = false;
                    for (GeodeStructure ug : overlappingUngrown) {
                        if (worldCx < ug.centerCx - susRad || worldCx > ug.centerCx + susRad || worldCz < ug.centerCz - susRad || worldCz > ug.centerCz + susRad) continue;
                        excluded = true;
                        break;
                    }
                    boolean bl = grid[gx][gz] = !excluded;
                    if (excluded) continue;
                    ++validCount;
                }
            }
            if (validCount == 0) {
                String key = minX + ":" + n + ":" + maxX + ":" + maxZ;
                if (!regionKeys.add((CallSite)((Object)key))) continue;
                regions.add(new SusRegion(minX, n, maxX, maxZ, count, susRad));
                continue;
            }
            for (int gz = 0; gz < height; ++gz) {
                for (int gx = 0; gx < width; ++gx) {
                    if (!grid[gx][gz]) continue;
                    int rectW = 0;
                    while (gx + rectW < width && grid[gx + rectW][gz]) {
                        ++rectW;
                    }
                    int rectH = 1;
                    while (gz + rectH < height) {
                        boolean rowOk = true;
                        for (int k = 0; k < rectW; ++k) {
                            if (grid[gx + k][gz + rectH]) continue;
                            rowOk = false;
                            break;
                        }
                        if (!rowOk) break;
                        ++rectH;
                    }
                    for (int dy = 0; dy < rectH; ++dy) {
                        for (int dx = 0; dx < rectW; ++dx) {
                            grid[gx + dx][gz + dy] = false;
                        }
                    }
                    int rMinX = minX + gx;
                    int rMinZ = n + gz;
                    int rMaxX = minX + gx + rectW - 1;
                    int rMaxZ = n + gz + rectH - 1;
                    String key = rMinX + ":" + rMinZ + ":" + rMaxX + ":" + rMaxZ;
                    if (!regionKeys.add((CallSite)((Object)key))) continue;
                    regions.add(new SusRegion(rMinX, rMinZ, rMaxX, rMaxZ, count, susRad));
                }
            }
        }
        return regions;
    }

    private static void bronKerbosch(Set<Integer> r, Set<Integer> p, Set<Integer> x, boolean[][] adj, List<Set<Integer>> cliques) {
        if (p.isEmpty() && x.isEmpty()) {
            if (!r.isEmpty()) {
                cliques.add(new HashSet<Integer>(r));
            }
            return;
        }
        ArrayList<Integer> pList = new ArrayList<Integer>(p);
        Iterator iterator = pList.iterator();
        while (iterator.hasNext()) {
            int v = (Integer)iterator.next();
            HashSet<Integer> newR = new HashSet<Integer>(r);
            newR.add(v);
            HashSet<Integer> newP = new HashSet<Integer>();
            for (int u : p) {
                if (!adj[v][u]) continue;
                newP.add(u);
            }
            HashSet<Integer> newX = new HashSet<Integer>();
            for (int u : x) {
                if (!adj[v][u]) continue;
                newX.add(u);
            }
            ShurraSusChunkFinder.bronKerbosch(newR, newP, newX, adj, cliques);
            p.remove(v);
            x.add(v);
        }
    }

    public void enqueueChunk(int cx, int cz2) {
        long key = ShurraSusChunkFinder.encodeChunk(cx, cz2);
        if (this.queuedChunks.add(key)) {
            this.scanQueue.offer(new long[]{cx, cz2});
        }
    }

    public void drainScanQueue() {
        if (this.scannerRunning.get() || this.scanQueue.isEmpty()) {
            return;
        }
        if (!this.scannerRunning.compareAndSet(false, true)) {
            return;
        }
        this.scanExecutor.submit(() -> {
            try {
                long[] pair;
                class_638 w = this.mc.field_1687;
                if (w == null) {
                    return;
                }
                while ((pair = this.scanQueue.poll()) != null && this.isEnabled()) {
                    if (this.mc.field_1687 == null) {
                        break;
                    }
                    int cx = (int)pair[0];
                    int cz2 = (int)pair[1];
                    this.queuedChunks.remove(ShurraSusChunkFinder.encodeChunk(cx, cz2));
                    class_2818 chunk = w.method_8497(cx, cz2);
                    if (chunk == null) continue;
                    this.scanChunk((class_1937)w, chunk);
                }
            }
            catch (Exception e) {
                e.printStackTrace();
            }
            finally {
                this.scannerRunning.set(false);
            }
        });
    }

    private void enqueueFullScan() {
        if (this.scannerRunning.get() || !this.scanQueue.isEmpty()) {
            return;
        }
        if (!this.scannerRunning.compareAndSet(false, true)) {
            return;
        }
        this.scanExecutor.submit(() -> {
            try {
                if (this.mc.field_1724 == null || this.mc.field_1687 == null) {
                    return;
                }
                class_1923 playerPos = this.mc.field_1724.method_31476();
                int r = this.getEffectiveScanRadius();
                for (int dx = -r; dx <= r; ++dx) {
                    for (int dz = -r; dz <= r; ++dz) {
                        this.enqueueChunk(playerPos.field_9181 + dx, playerPos.field_9180 + dz);
                    }
                }
            }
            finally {
                this.scannerRunning.set(false);
            }
        });
    }

    private void scanChunk(class_1937 world, class_2818 chunk) {
        if (chunk == null) {
            return;
        }
        class_1923 pos = chunk.method_12004();
        if (this.confirmedGrownChunks.contains(pos)) {
            return;
        }
        class_2338 center = this.findGeodeCenter(world, chunk);
        if (center != null) {
            this.scanChunkStandardWithCenter(world, chunk, center);
            if (!this.confirmedGrownChunks.contains(pos)) {
                this.scanChunkLightOnly(world, chunk);
            }
        } else {
            this.scanChunkLightOnly(world, chunk);
        }
    }

    private int blockLight(class_2338 pos) {
        try {
            return this.mc.field_1687.method_22336().method_15562(class_1944.field_9282).method_15543(pos);
        }
        catch (Throwable ignored) {
            return 0;
        }
    }

    private void scanChunkStandardWithCenter(class_1937 world, class_2818 chunk, class_2338 center) {
        class_1923 pos = chunk.method_12004();
        HashSet<class_2338> clusterPositions = new HashSet<class_2338>();
        HashSet<class_2338> buddingPositions = new HashSet<class_2338>();
        class_2338.class_2339 mutablePos = new class_2338.class_2339();
        class_2338.class_2339 neighborPos = new class_2338.class_2339();
        int startX = pos.method_8326();
        int startZ = pos.method_8328();
        int minX = Math.max(startX - 2, center.method_10263() - 8);
        int maxX = Math.min(startX + 17, center.method_10263() + 8);
        int minY = Math.max(-64, center.method_10264() - 8);
        int maxY = Math.min(64, center.method_10264() + 8);
        int minZ = Math.max(startZ - 2, center.method_10260() - 8);
        int maxZ = Math.min(startZ + 17, center.method_10260() + 8);
        for (int y = minY; y <= maxY; ++y) {
            for (int x = minX; x <= maxX; ++x) {
                for (int z2 = minZ; z2 <= maxZ; ++z2) {
                    boolean isFluidOrAir;
                    Object nbr22;
                    mutablePos.method_10103(x, y, z2);
                    class_2680 state = world.method_8320((class_2338)mutablePos);
                    if (state.method_27852(class_2246.field_29032)) {
                        boolean bl = false;
                        for (Object nbr22 : NEIGHBORS) {
                            boolean isPassable;
                            neighborPos.method_10103(x + nbr22[0], y + nbr22[1], z2 + nbr22[2]);
                            class_2680 nState = world.method_8320((class_2338)neighborPos);
                            boolean bl2 = isPassable = nState.method_26215() || nState.method_27852(class_2246.field_10382) || nState.method_27852(class_2246.field_10164) || !nState.method_26227().method_15769();
                            if (!isPassable || nState.method_27852(class_2246.field_27160)) continue;
                            bl = true;
                            break;
                        }
                        if (!bl) continue;
                        buddingPositions.add(mutablePos.method_10062());
                        continue;
                    }
                    if (state.method_27852(class_2246.field_27161)) {
                        clusterPositions.add(mutablePos.method_10062());
                        continue;
                    }
                    if (clusterPositions.size() >= 9000) continue;
                    boolean bl = isFluidOrAir = state.method_26215() || state.method_27852(class_2246.field_10382) || state.method_27852(class_2246.field_10164);
                    if (!isFluidOrAir) {
                        z2 = this.walkForward(world, x, y, z2);
                        continue;
                    }
                    int light = this.blockLight((class_2338)mutablePos);
                    if (light == 4) {
                        z2 = this.walkForward(world, x, y, z2);
                        continue;
                    }
                    int maxNbrLight = 0;
                    int n = 0;
                    nbr22 = NEIGHBORS;
                    int nState = ((int[])nbr22).length;
                    for (int i = 0; i < nState; ++i) {
                        int nbr3 = nbr22[i];
                        neighborPos.method_10103(x + nbr3[0], y + nbr3[1], z2 + nbr3[2]);
                        int nLight = this.blockLight((class_2338)neighborPos);
                        if (nLight > maxNbrLight) {
                            maxNbrLight = nLight;
                        }
                        class_2680 nState2 = world.method_8320((class_2338)neighborPos);
                        if (nLight != 4 || !nState2.method_26215() && !nState2.method_27852(class_2246.field_27161)) continue;
                        n = 1;
                    }
                    if (maxNbrLight == 4 && n != 0) {
                        clusterPositions.add(mutablePos.method_10062());
                    }
                    if (maxNbrLight < 4) continue;
                    z2 = this.walkForward(world, x, y, z2);
                }
            }
        }
        int reqHits = Math.max(6, (int)this.threshold.ati());
        ArrayList list = new ArrayList(clusterPositions);
        ArrayList connectedClusters = new ArrayList();
        boolean[] visited = new boolean[list.size()];
        for (int i = 0; i < list.size(); ++i) {
            if (visited[i]) continue;
            HashSet<class_2338> cluster = new HashSet<class_2338>();
            ArrayDeque<Integer> queue = new ArrayDeque<Integer>();
            queue.add(i);
            visited[i] = true;
            while (!queue.isEmpty()) {
                int n = (Integer)queue.poll();
                class_2338 curPos = (class_2338)list.get(n);
                cluster.add(curPos);
                for (int j = 0; j < list.size(); ++j) {
                    if (visited[j] || curPos.method_10262((class_2382)list.get(j)) > 36.0) continue;
                    visited[j] = true;
                    queue.add(j);
                }
            }
            if (cluster.size() < reqHits) continue;
            connectedClusters.add(cluster);
        }
        Set largestCluster = null;
        int maxClusterSize = 0;
        for (Set set : connectedClusters) {
            if (set.size() <= maxClusterSize) continue;
            maxClusterSize = set.size();
            largestCluster = set;
        }
        if (largestCluster != null && maxClusterSize >= reqHits) {
            this.geodeChunkHits.put(pos, maxClusterSize);
            this.visibleBuddingHits.put(pos, buddingPositions.size());
            this.foundPositions.put(pos, largestCluster);
            this.confirmedGrownChunks.add(pos);
            this.ungrownChunks.remove(pos);
            this.notifiedChunks.add(pos);
        } else if (!this.confirmedGrownChunks.contains(pos)) {
            this.geodeChunkHits.put(pos, 0);
            this.visibleBuddingHits.put(pos, Math.max(1, buddingPositions.size()));
            this.ungrownChunks.add(pos);
            this.foundPositions.remove(pos);
            this.notifiedChunks.add(pos);
        }
    }

    private void scanChunkLightOnly(class_1937 world, class_2818 chunk) {
        if (chunk == null) {
            return;
        }
        class_1923 pos = chunk.method_12004();
        int startX = pos.method_8326();
        int startZ = pos.method_8328();
        class_2338.class_2339 mutablePos = new class_2338.class_2339();
        class_2338.class_2339 neighborPos = new class_2338.class_2339();
        ArrayList<class_2338> candidatePositions = new ArrayList<class_2338>();
        HashSet<Long> brightRegions = new HashSet<Long>();
        for (int y = -64; y <= 64; ++y) {
            for (int dx = 0; dx < 16; ++dx) {
                int x = startX + dx;
                for (int dz = 0; dz < 16; ++dz) {
                    int z2 = startZ + dz;
                    mutablePos.method_10103(x, y, z2);
                    class_2680 state = world.method_8320((class_2338)mutablePos);
                    if (state.method_27852(class_2246.field_10336) || state.method_27852(class_2246.field_22092)) {
                        this.unloadChunk(pos);
                        return;
                    }
                    int light = this.blockLight((class_2338)mutablePos);
                    if (light >= 6) {
                        brightRegions.add(ShurraSusChunkFinder.encodeChunk(x >> 3, z2 >> 3));
                        continue;
                    }
                    if (light < 3 || light > 5) continue;
                    boolean bl = false;
                    for (int[] nbr : NEIGHBORS) {
                        neighborPos.method_10103(x + nbr[0], y + nbr[1], z2 + nbr[2]);
                        class_2680 nState = world.method_8320((class_2338)neighborPos);
                        if (!nState.method_27852(class_2246.field_10336) && !nState.method_27852(class_2246.field_22092)) continue;
                        bl = true;
                        break;
                    }
                    if (bl) {
                        this.unloadChunk(pos);
                        return;
                    }
                    boolean isPeak = true;
                    for (int[] nbr : NEIGHBORS) {
                        neighborPos.method_10103(x + nbr[0], y + nbr[1], z2 + nbr[2]);
                        int nLight = this.blockLight((class_2338)neighborPos);
                        if (nLight >= 6) {
                            brightRegions.add(ShurraSusChunkFinder.encodeChunk(x >> 3, z2 >> 3));
                            isPeak = false;
                            break;
                        }
                        if (nLight <= light) continue;
                        isPeak = false;
                        break;
                    }
                    if (!isPeak) continue;
                    candidatePositions.add(new class_2338(x, y, z2));
                }
            }
        }
        ArrayList<class_2338> filtered = new ArrayList<class_2338>();
        for (class_2338 bpos : candidatePositions) {
            long key = ShurraSusChunkFinder.encodeChunk(bpos.method_10263() >> 3, bpos.method_10260() >> 3);
            if (brightRegions.contains(key)) continue;
            filtered.add(bpos);
        }
        int reqHits = Math.max(6, (int)this.threshold.ati());
        if (filtered.size() < reqHits) {
            if (!this.confirmedGrownChunks.contains(pos) && !this.ungrownChunks.contains(pos)) {
                this.unloadChunk(pos);
            }
            return;
        }
        ArrayList clusters = new ArrayList();
        boolean[] visited = new boolean[filtered.size()];
        for (int i = 0; i < filtered.size(); ++i) {
            if (visited[i]) continue;
            ArrayList<class_2338> cluster = new ArrayList<class_2338>();
            ArrayDeque<Integer> queue = new ArrayDeque<Integer>();
            queue.add(i);
            visited[i] = true;
            while (!queue.isEmpty()) {
                int n = (Integer)queue.poll();
                class_2338 cur = (class_2338)filtered.get(n);
                cluster.add(cur);
                for (int j = 0; j < filtered.size(); ++j) {
                    if (visited[j] || cur.method_10262((class_2382)filtered.get(j)) > 121.0) continue;
                    visited[j] = true;
                    queue.add(j);
                }
            }
            if (cluster.size() < reqHits) continue;
            clusters.add(cluster);
        }
        int bestHits = 0;
        HashSet bestCluster = new HashSet();
        for (List list : clusters) {
            double w;
            double v;
            double u;
            double radSq;
            int n = list.size();
            if (n < reqHits) continue;
            double sumX = 0.0;
            double sumY = 0.0;
            double sumZ = 0.0;
            for (class_2338 p : list) {
                sumX += (double)p.method_10263();
                sumY += (double)p.method_10264();
                sumZ += (double)p.method_10260();
            }
            double meanX = sumX / (double)n;
            double meanY = sumY / (double)n;
            double meanZ = sumZ / (double)n;
            double[][] mat = new double[4][4];
            double[] vec = new double[4];
            for (class_2338 p : list) {
                double dx = (double)p.method_10263() - meanX;
                double dy = (double)p.method_10264() - meanY;
                double dz = (double)p.method_10260() - meanZ;
                double rSq = dx * dx + dy * dy + dz * dz;
                double[] row = new double[]{dx, dy, dz, 1.0};
                for (int r = 0; r < 4; ++r) {
                    for (int c = 0; c < 4; ++c) {
                        mat[r][c] = mat[r][c] + row[r] * row[c];
                    }
                    vec[r] = vec[r] + row[r] * rSq;
                }
            }
            double[] sol = ShurraSusChunkFinder.solve4x4(mat, vec);
            if (sol == null || (radSq = sol[3] + (u = sol[0] / 2.0) * u + (v = sol[1] / 2.0) * v + (w = sol[2] / 2.0) * w) <= 0.0) continue;
            double radius = Math.sqrt(radSq);
            double cX = meanX + u;
            double cY = meanY + v;
            double cZ = meanZ + w;
            if (radius < 3.0 || radius > 7.0) continue;
            double devSum = 0.0;
            double dirX = 0.0;
            double dirY = 0.0;
            double dirZ = 0.0;
            HashSet<Integer> octants = new HashSet<Integer>();
            int bMinX = Integer.MAX_VALUE;
            int bMaxX = Integer.MIN_VALUE;
            int bMinY = Integer.MAX_VALUE;
            int bMaxY = Integer.MIN_VALUE;
            int bMinZ = Integer.MAX_VALUE;
            int bMaxZ = Integer.MIN_VALUE;
            for (class_2338 p : list) {
                double dz;
                double dy;
                double dx = (double)p.method_10263() - cX;
                double dist = Math.sqrt(dx * dx + (dy = (double)p.method_10264() - cY) * dy + (dz = (double)p.method_10260() - cZ) * dz);
                if (dist < 1.0E-4) {
                    dist = 1.0;
                }
                devSum += Math.abs(dist - radius);
                dirX += dx / dist;
                dirY += dy / dist;
                dirZ += dz / dist;
                int oct = (dx >= 0.0 ? 1 : 0) | (dy >= 0.0 ? 1 : 0) << 1 | (dz >= 0.0 ? 1 : 0) << 2;
                octants.add(oct);
                bMinX = Math.min(bMinX, p.method_10263());
                bMaxX = Math.max(bMaxX, p.method_10263());
                bMinY = Math.min(bMinY, p.method_10264());
                bMaxY = Math.max(bMaxY, p.method_10264());
                bMinZ = Math.min(bMinZ, p.method_10260());
                bMaxZ = Math.max(bMaxZ, p.method_10260());
            }
            double meanDev = devSum / (double)n;
            double normDir = Math.sqrt(dirX * dirX + dirY * dirY + dirZ * dirZ) / (double)n;
            if (meanDev > 1.35 || octants.size() < 3 || normDir > 0.72) continue;
            mutablePos.method_10103((int)Math.round(cX), (int)Math.round(cY), (int)Math.round(cZ));
            if (this.blockLight((class_2338)mutablePos) > 3) continue;
            int spanX = bMaxX - bMinX + 1;
            int spanY = bMaxY - bMinY + 1;
            int spanZ = bMaxZ - bMinZ + 1;
            if (spanX < 3 && spanZ < 3 || spanX + spanZ < 6 || spanY < 2 || n <= bestHits) continue;
            bestHits = n;
            bestCluster = new HashSet(list);
        }
        if (bestHits >= reqHits) {
            this.geodeChunkHits.put(pos, bestHits);
            this.visibleBuddingHits.put(pos, 0);
            this.foundPositions.put(pos, bestCluster);
            this.confirmedGrownChunks.add(pos);
            this.ungrownChunks.remove(pos);
            this.notifiedChunks.add(pos);
        } else if (!this.confirmedGrownChunks.contains(pos) && !this.ungrownChunks.contains(pos)) {
            this.unloadChunk(pos);
        }
    }

    private static double[] solve4x4(double[][] a, double[] b) {
        int i;
        int n = 4;
        double[][] aug = new double[4][5];
        for (i = 0; i < 4; ++i) {
            System.arraycopy(a[i], 0, aug[i], 0, 4);
            aug[i][4] = b[i];
        }
        for (i = 0; i < n; ++i) {
            int maxRow = i;
            for (int k = i + 1; k < n; ++k) {
                if (!(Math.abs(aug[k][i]) > Math.abs(aug[maxRow][i]))) continue;
                maxRow = k;
            }
            double[] temp = aug[i];
            aug[i] = aug[maxRow];
            aug[maxRow] = temp;
            if (Math.abs(aug[i][i]) < 1.0E-9) {
                return null;
            }
            for (int k = i + 1; k < n; ++k) {
                double factor = aug[k][i] / aug[i][i];
                for (int j = i; j <= n; ++j) {
                    aug[k][j] = aug[k][j] - factor * aug[i][j];
                }
            }
        }
        double[] x = new double[n];
        for (int i2 = n - 1; i2 >= 0; --i2) {
            double sum = 0.0;
            for (int j = i2 + 1; j < n; ++j) {
                sum += aug[i2][j] * x[j];
            }
            x[i2] = (aug[i2][n] - sum) / aug[i2][i2];
        }
        return x;
    }

    private int walkForward(class_1937 world, int x, int y, int z2) {
        class_2338.class_2339 m = new class_2338.class_2339();
        int nextZ = z2 + 1;
        while (true) {
            m.method_10103(x, y, nextZ);
            class_2680 s = world.method_8320((class_2338)m);
            if (!s.method_26215() && !s.method_27852(class_2246.field_27161)) {
                return nextZ;
            }
            if (this.blockLight((class_2338)m) != 4) {
                return nextZ - 1;
            }
            ++nextZ;
        }
    }

    private class_2338 findGeodeCenter(class_1937 world, class_2818 chunk) {
        class_1923 pos = chunk.method_12004();
        int startX = pos.method_8326();
        int startZ = pos.method_8328();
        class_2338.class_2339 m = new class_2338.class_2339();
        int sumX = 0;
        int sumY = 0;
        int sumZ = 0;
        int count = 0;
        for (int y = -64; y <= 64; ++y) {
            for (int x = startX; x < startX + 16; ++x) {
                for (int z2 = startZ; z2 < startZ + 16; ++z2) {
                    m.method_10103(x, y, z2);
                    class_2680 s = world.method_8320((class_2338)m);
                    if (!s.method_27852(class_2246.field_27159) && !s.method_27852(class_2246.field_27160) && !s.method_27852(class_2246.field_27114) && !s.method_27852(class_2246.field_29032)) continue;
                    sumX += x;
                    sumY += y;
                    sumZ += z2;
                    ++count;
                }
            }
        }
        if (count < 5) {
            return null;
        }
        return new class_2338(sumX / count, sumY / count, sumZ / count);
    }

    private static long encodeChunk(int cx, int cz2) {
        return (long)cx << 32 | (long)cz2 & 0xFFFFFFFFL;
    }

    public static enum PlateStyle implements KryptonEnum
    {
        Rectangles,
        Rounded;


        public String toString() {
            return this.name();
        }
    }

    private static class AnimatedSusBox {
        double currX1;
        double currZ1;
        double currX2;
        double currZ2;
        double targetX1;
        double targetZ1;
        double targetX2;
        double targetZ2;
        double alpha = 0.0;
        double targetAlpha = 1.0;
        boolean dead = false;

        AnimatedSusBox(double x1, double z1, double x2, double z2) {
            this.currX1 = x1;
            this.currZ1 = z1;
            this.currX2 = x2;
            this.currZ2 = z2;
            this.targetX1 = x1;
            this.targetZ1 = z1;
            this.targetX2 = x2;
            this.targetZ2 = z2;
            this.alpha = 0.0;
            this.targetAlpha = 1.0;
        }

        void update(double dt, double speed, boolean anim) {
            double factor;
            double d = factor = anim ? 1.0 - Math.exp(-speed * dt) : 1.0;
            if (anim) {
                this.currX1 += (this.targetX1 - this.currX1) * factor;
                this.currZ1 += (this.targetZ1 - this.currZ1) * factor;
                this.currX2 += (this.targetX2 - this.currX2) * factor;
                this.currZ2 += (this.targetZ2 - this.currZ2) * factor;
            } else {
                this.currX1 = this.targetX1;
                this.currZ1 = this.targetZ1;
                this.currX2 = this.targetZ2;
                this.currZ2 = this.targetZ2;
            }
            this.alpha += (this.targetAlpha - this.alpha) * factor;
            if (this.targetAlpha == 0.0 && this.alpha < 0.01) {
                this.dead = true;
            }
        }
    }

    public static class SusRegion {
        public final int minChunkX;
        public final int minChunkZ;
        public final int maxChunkX;
        public final int maxChunkZ;
        public final int geodeCount;
        public final int radiusUsed;

        public SusRegion(int a, int b, int c, int d, int e, int f) {
            this.minChunkX = a;
            this.minChunkZ = b;
            this.maxChunkX = c;
            this.maxChunkZ = d;
            this.geodeCount = e;
            this.radiusUsed = f;
        }

        public int widthChunks() {
            return this.maxChunkX - this.minChunkX + 1;
        }

        public int heightChunks() {
            return this.maxChunkZ - this.minChunkZ + 1;
        }

        public double minBlockX() {
            return (double)this.minChunkX * 16.0;
        }

        public double maxBlockX() {
            return (double)(this.maxChunkX + 1) * 16.0;
        }

        public double minBlockZ() {
            return (double)this.minChunkZ * 16.0;
        }

        public double maxBlockZ() {
            return (double)(this.maxChunkZ + 1) * 16.0;
        }
    }

    private static class GeodeStructure {
        final int minCx;
        final int maxCx;
        final int minCz;
        final int maxCz;
        final int centerCx;
        final int centerCz;
        final List<class_1923> chunks;
        final int totalHits;
        final int maxHits;
        final int totalVisibleBudding;
        final boolean isGrown;

        GeodeStructure(int minCx, int maxCx, int minCz, int maxCz, List<class_1923> chunks, int totalHits, int maxHits, int totalVisibleBudding, boolean isGrown) {
            this.minCx = minCx;
            this.maxCx = maxCx;
            this.minCz = minCz;
            this.maxCz = maxCz;
            this.centerCx = (int)Math.round((double)(minCx + maxCx) / 2.0);
            this.centerCz = (int)Math.round((double)(minCz + maxCz) / 2.0);
            this.chunks = chunks;
            this.totalHits = totalHits;
            this.maxHits = maxHits;
            this.totalVisibleBudding = totalVisibleBudding;
            this.isGrown = isGrown;
        }
    }
}

