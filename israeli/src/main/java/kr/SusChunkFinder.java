/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1923
 *  net.minecraft.class_2246
 *  net.minecraft.class_2248
 *  net.minecraft.class_2338
 *  net.minecraft.class_2393
 *  net.minecraft.class_2541
 *  net.minecraft.class_2680
 *  net.minecraft.class_2741
 *  net.minecraft.class_2769
 *  net.minecraft.class_2818
 *  net.minecraft.class_2826
 *  net.minecraft.class_4776
 *  net.minecraft.class_4777
 *  net.minecraft.class_4865
 *  net.minecraft.class_4950
 *  net.minecraft.class_4951
 */
package kr;

import dev.krypton.nativ.Loader;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kr.BooleanSetting;
import kr.ChunkDataEvent;
import kr.ChunkScanResult;
import kr.EspStyle;
import kr.EventHandler;
import kr.KryptonColor;
import kr.Module;
import kr.ModuleCategory;
import kr.Notifications;
import kr.NumberSetting;
import kr.WorldHelper;
import kr.WorldRenderEvent;
import net.minecraft.class_1923;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2393;
import net.minecraft.class_2541;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_2769;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_4776;
import net.minecraft.class_4777;
import net.minecraft.class_4865;
import net.minecraft.class_4950;
import net.minecraft.class_4951;

public class SusChunkFinder
extends Module {
    public NumberSetting fhs = new NumberSetting("Simulation Distance", 2.0, 16.0, 4.0, 1.0);
    public NumberSetting iaa = new NumberSetting("Sensitivity", 1.0, 20.0, 3.0, 1.0).oih("How many suspect hits before a chunk is flagged");
    public NumberSetting tge = new NumberSetting("Alpha", 10.0, 255.0, 80.0, 1.0);
    public BooleanSetting kk = new BooleanSetting("Kelp", true).aud("Fully-grown kelp in a chunk means someone built/loaded it");
    public BooleanSetting byk = new BooleanSetting("Cave Vines", true).aud("Detect cave vines with berries (player-planted)");
    public BooleanSetting pu = new BooleanSetting("Vines", true).aud("Detect vines hanging in unloaded areas");
    public BooleanSetting txe = new BooleanSetting("Amethyst", true).aud("Detect amethyst clusters");
    public BooleanSetting yis = new BooleanSetting("Bamboo", true).aud("Detect large bamboo stalks");
    public BooleanSetting nuq = new BooleanSetting("Bee Nest", true).aud("Bee nests with honey means someone loaded the chunk");
    public BooleanSetting fjd = new BooleanSetting("Rotated Deepslate", true).aud("Detect rotated deepslate buried between Y 0-60");
    public ConcurrentHashMap<class_1923, Integer> qho = new ConcurrentHashMap();
    public ConcurrentHashMap<class_1923, Integer> xin = new ConcurrentHashMap();
    public Set<class_1923> tz = ConcurrentHashMap.newKeySet();
    public Set<class_2338> nds = ConcurrentHashMap.newKeySet();
    public ConcurrentHashMap vse = new ConcurrentHashMap();
    public ConcurrentHashMap eqd = new ConcurrentHashMap();
    public ConcurrentHashMap iyb = new ConcurrentHashMap();
    public ExecutorService hmv;
    private static final String NAME = "Sus Chunk Finder";
    private static final String DESC = "Finds probable base locations using plant/amethyst growth and rotated deepslate";

    public SusChunkFinder() {
        super(NAME, DESC, -1, ModuleCategory.BASEFINDING);
        this.addSettings(this.fhs, this.iaa, this.tge, this.kk, this.byk, this.pu, this.txe, this.yis, this.nuq, this.fjd);
    }

    @Override
    public void onEnable() {
        super.onEnable();
        if (this.hmv == null || this.hmv.isShutdown()) {
            this.hmv = Executors.newSingleThreadExecutor(r -> {
                Thread t2 = new Thread(r, "Krypton-SusChunkFinder");
                t2.setDaemon(true);
                return t2;
            });
        }
        if (this.mc.field_1687 != null) {
            Iterator it = WorldHelper.zo().iterator();
            while (it.hasNext()) {
                this.ptb((class_2818)it.next());
            }
        }
    }

    @Override
    public void onDisable() {
        super.onDisable();
        if (this.hmv != null && !this.hmv.isShutdown()) {
            this.hmv.shutdownNow();
        }
        this.qho.clear();
        this.xin.clear();
        this.tz.clear();
        this.nds.clear();
        this.vse.clear();
        this.eqd.clear();
        this.iyb.clear();
    }

    @EventHandler
    public void gfr(ChunkDataEvent var1) {
        if (this.mc.field_1687 != null) {
            class_1923 var2 = new class_1923(var1.jn.method_11523(), var1.jn.method_11524());
            class_2818 var3 = this.mc.field_1687.method_8497(var2.field_9181, var2.field_9180);
            this.ptb(var3);
        }
    }

    public void ptb(class_2818 var1) {
        if (var1 == null) {
            return;
        }
        if (this.hmv == null || this.hmv.isShutdown()) {
            return;
        }
        try {
            this.hmv.submit(() -> {
                if (this.isEnabled() && this.mc.field_1687 != null) {
                    class_1923 var2x = var1.method_12004();
                    this.tz.add(var2x);
                    this.ogr(var2x, var1);
                }
            });
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public void ogr(class_1923 var1, class_2818 var2) {
        ChunkScanResult var3 = this.fet(var1, var2);
        if (var3 != null && var3.brf() >= this.iaa.fzg()) {
            int var4 = var3.brf();
            Integer var5 = this.qho.put(var1, var4);
            if (var5 == null) {
                Notifications.lyi(NAME, "Suspicious chunk " + var1.field_9181 + ", " + var1.field_9180 + " (" + var4 + " hits)");
            } else if (var4 > var5) {
                this.qho.put(var1, var4);
            }
        } else {
            this.qho.remove(var1);
        }
        this.xin.remove(var1);
        this.iyb.remove(var1);
        this.eqd.remove(var1);
        this.vse.remove(var1);
    }

    public void wmf(class_1923 var1) {
        this.xin.merge(var1, 1, Integer::sum);
    }

    public void xjb(class_1923 var1) {
        this.xin.compute(var1, (var0, var1x) -> {
            if (var1x == null) {
                return null;
            }
            int var2 = var1x - 1;
            return var2 <= 0 ? null : Integer.valueOf(var2);
        });
    }

    public boolean qsgf(class_1923 var1) {
        return this.xin.containsKey(var1);
    }

    public ChunkScanResult fet(class_1923 var1, class_2818 var2) {
        if (this.mc.field_1687 == null || var2 == null || !this.mc.field_1687.method_8393(var1.field_9181, var1.field_9180)) {
            return null;
        }
        class_2826[] var3 = var2.method_12006();
        int var4 = var2.method_32891();
        int var5 = var1.method_8326();
        int var6 = var1.method_8328();
        int kelp = 0;
        boolean rotatedFound = false;
        boolean bambooFound = false;
        int amethyst = 0;
        int beeNest = 0;
        int caveVines = 0;
        int vines = 0;
        ConcurrentHashMap.KeySetView hits = ConcurrentHashMap.newKeySet();
        for (int s = 0; s < var3.length; ++s) {
            class_2826 sec = var3[s];
            if (sec == null || sec.method_38292()) continue;
            int baseY = var4 + s << 4;
            for (int ly = 0; ly < 16; ++ly) {
                for (int lz = 0; lz < 16; ++lz) {
                    for (int lx = 0; lx < 16; ++lx) {
                        Integer honey;
                        Integer age;
                        int y;
                        class_2680 st = sec.method_12254(ly, lz, lx);
                        class_2248 b = st.method_26204();
                        class_2338 pos = new class_2338(var5 + lx, baseY + ly, var6 + lz);
                        if (this.kk.ax() && b instanceof class_2393 && (Integer)st.method_11654((class_2769)class_4865.field_22509) == 25) {
                            ++kelp;
                            hits.add(pos);
                        }
                        if (this.fjd.ax() && b == class_2246.field_28888 && (y = pos.method_10264()) >= 0 && y <= 60) {
                            rotatedFound = true;
                            hits.add(pos);
                        }
                        if (this.txe.ax() && b == class_2246.field_27161) {
                            ++amethyst;
                            hits.add(pos);
                        }
                        if (this.byk.ax() && b == class_2246.field_28675 && (age = (Integer)st.method_61767((class_2769)class_2741.field_12517, null)) != null && age == 25) {
                            ++caveVines;
                            hits.add(pos);
                        }
                        if (this.yis.ax() && b == class_2246.field_10211) {
                            bambooFound = true;
                            hits.add(pos);
                        }
                        if (this.pu.ax() && SusChunkFinder.isVine(b)) {
                            ++vines;
                            hits.add(pos);
                        }
                        if (!this.nuq.ax() || b != class_2246.field_20421 && b != class_2246.field_20422 || (honey = (Integer)st.method_61767((class_2769)class_2741.field_20432, null)) == null || honey < 5) continue;
                        ++beeNest;
                        hits.add(pos);
                    }
                }
            }
        }
        int total = kelp + amethyst + caveVines + vines + beeNest + (rotatedFound ? 2 : 0) + (bambooFound ? 1 : 0);
        return new ChunkScanResult(total, rotatedFound, hits);
    }

    private static boolean isVine(class_2248 b) {
        return b instanceof class_2541 || b instanceof class_4777 || b instanceof class_4950 || b instanceof class_4776 || b instanceof class_4951;
    }

    @EventHandler
    public void jlm(WorldRenderEvent var1) {
        KryptonColor var4;
        if (this.mc.field_1687 == null) {
            return;
        }
        float var2 = this.tge.fzg();
        int var3 = this.iaa.fzg();
        int px = this.mc.field_1724.method_31477() >> 4;
        int pz = this.mc.field_1724.method_31479() >> 4;
        int simDist = this.fhs.fzg();
        if (!this.qho.isEmpty()) {
            var4 = new KryptonColor(255.0f, 0.0f, 0.0f, var2);
            Iterator<Map.Entry<class_1923, Integer>> var5 = this.qho.entrySet().iterator();
            while (var5.hasNext()) {
                class_2338 var6 = var5.next();
                class_1923 var7 = var6.getKey();
                if (var6.getValue() < var3 || Math.abs(var7.field_9181 - px) > simDist || Math.abs(var7.field_9180 - pz) > simDist) continue;
                if (!this.mc.field_1687.method_8393(var7.field_9181, var7.field_9180)) {
                    var5.remove();
                    continue;
                }
                var1.xhi.vqo(var7.method_8326(), 63.0, var7.method_8328(), var7.method_8326() + 16, 63.1, var7.method_8328() + 16, var4, var4, EspStyle.kg, 0);
            }
        }
        if (!this.nds.isEmpty()) {
            var4 = new KryptonColor(0.0f, 255.0f, 255.0f, var2);
            this.nds.removeIf(pos -> !this.mc.field_1687.method_8393(pos.method_10263() >> 4, pos.method_10260() >> 4));
            for (class_2338 var6 : this.nds) {
                var1.xhi.vqo(var6.method_10263(), var6.method_10264(), var6.method_10260(), var6.method_10263() + 1, var6.method_10264() + 1, var6.method_10260() + 1, var4, var4, EspStyle.kg, 0);
            }
        }
    }

    public boolean ryb() {
        if (this.mc.method_1562() == null) {
            return false;
        }
        String var1 = this.mc.method_1562().method_52790();
        return var1 != null && var1.contains("DonutFolia");
    }

    public static void guard() {
        Loader.guard();
    }

    static {
        Loader.init(SusChunkFinder.class);
    }
}

