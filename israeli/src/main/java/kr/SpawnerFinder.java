/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2246
 *  net.minecraft.class_2338
 *  net.minecraft.class_2561
 *  net.minecraft.class_2818
 *  net.minecraft.class_2826
 *  net.minecraft.class_368
 *  net.minecraft.class_370
 *  net.minecraft.class_370$class_9037
 */
package kr;

import java.util.LinkedHashSet;
import java.util.Set;
import kr.BlockUpdateEvent;
import kr.ChunkDataEvent;
import kr.ColorSetting;
import kr.EspStyle;
import kr.EventHandler;
import kr.GameJoinEvent;
import kr.KryptonColor;
import kr.Module;
import kr.ModuleCategory;
import kr.WorldHelper;
import kr.WorldRenderEvent;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2561;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_368;
import net.minecraft.class_370;

public class SpawnerFinder
extends Module {
    public ColorSetting pillarColor;
    private final Set<class_2338> foundSpawners = new LinkedHashSet<class_2338>();

    public SpawnerFinder() {
        super("Spawner Finder", "Finds mob spawners", -1, ModuleCategory.BASEFINDING);
        this.pillarColor = new ColorSetting("Beacon Color", 255, 0, 0, 90);
        this.addSettings(this.pillarColor);
    }

    @Override
    public void onEnable() {
        super.onEnable();
        this.foundSpawners.clear();
        if (this.mc.field_1687 != null) {
            for (Object o : WorldHelper.zo()) {
                if (!(o instanceof class_2818)) continue;
                class_2818 chunk = (class_2818)o;
                this.scanChunk(chunk);
            }
        }
    }

    @Override
    public void onDisable() {
        super.onDisable();
        this.foundSpawners.clear();
    }

    @EventHandler
    public void ej(GameJoinEvent var1) {
        this.foundSpawners.clear();
    }

    @EventHandler
    public void lg(ChunkDataEvent var1) {
        if (this.mc.field_1687 == null) {
            return;
        }
        class_2818 chunk = this.mc.field_1687.method_8497(var1.jn.method_11523(), var1.jn.method_11524());
        if (chunk != null) {
            this.scanChunk(chunk);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    public void ou(BlockUpdateEvent var1) {
        if (this.mc.field_1687 == null || var1.ae == null) {
            return;
        }
        try {
            if (var1.mj != null && var1.mj.method_27852(class_2246.field_10260)) {
                this.detectPosition(var1.ae);
                return;
            }
            if (this.foundSpawners.remove(var1.ae) && var1.fra != null && var1.fra.method_27852(class_2246.field_10260)) return;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    @EventHandler
    public void jw(WorldRenderEvent var1) {
        if (this.mc.field_1687 == null || this.foundSpawners.isEmpty()) {
            return;
        }
        KryptonColor selected = this.pillarColor.hh();
        KryptonColor glow = new KryptonColor(selected.kfl, selected.smq, selected.gx, Math.min(selected.qg, 32));
        KryptonColor core = new KryptonColor(selected.kfl, selected.smq, selected.gx, Math.max(selected.qg, 150));
        KryptonColor outline = new KryptonColor(selected.kfl, selected.smq, selected.gx, 255);
        double pulse = (Math.sin((double)System.currentTimeMillis() / 220.0) + 1.0) * 0.025;
        for (class_2338 pos : new LinkedHashSet<class_2338>(this.foundSpawners)) {
            var1.xhi.vqo((double)pos.method_10263() + 0.08 - pulse, -64.0, (double)pos.method_10260() + 0.08 - pulse, (double)pos.method_10263() + 0.92 + pulse, 200.0, (double)pos.method_10260() + 0.92 + pulse, glow, glow, EspStyle.kg, 0);
            var1.xhi.vqo((double)pos.method_10263() + 0.38, -64.0, (double)pos.method_10260() + 0.38, (double)pos.method_10263() + 0.62, 200.0, (double)pos.method_10260() + 0.62, core, outline, EspStyle.mko, 0);
            var1.xhi.vqo(pos.method_10263(), pos.method_10264(), pos.method_10260(), pos.method_10263() + 1, pos.method_10264() + 1, pos.method_10260() + 1, glow, outline, EspStyle.mko, 0);
        }
    }

    private void scanChunk(class_2818 chunk) {
        if (chunk == null) {
            return;
        }
        class_2826[] sections = chunk.method_12006();
        int sx = chunk.method_12004().method_8326();
        int sz = chunk.method_12004().method_8328();
        int bottomY = chunk.method_31607();
        for (int si = 0; si < sections.length; ++si) {
            class_2826 sec = sections[si];
            if (sec == null || sec.method_38292()) continue;
            boolean hasSpawner = false;
            try {
                hasSpawner = sec.method_19523(s -> s.method_27852(class_2246.field_10260));
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            if (!hasSpawner) continue;
            int baseY = bottomY + (si << 4);
            for (int ly = 0; ly < 16; ++ly) {
                for (int lz = 0; lz < 16; ++lz) {
                    for (int lx = 0; lx < 16; ++lx) {
                        try {
                            if (!sec.method_12254(lx, ly, lz).method_27852(class_2246.field_10260)) continue;
                            this.detectPosition(new class_2338(sx + lx, baseY + ly, sz + lz));
                            continue;
                        }
                        catch (Throwable throwable) {
                            // empty catch block
                        }
                    }
                }
            }
        }
    }

    private void detectPosition(class_2338 position) {
        class_2338 pos = position.method_10062();
        if (this.foundSpawners.add(pos)) {
            try {
                this.mc.method_1566().method_1999((class_368)new class_370(class_370.class_9037.field_47588, (class_2561)class_2561.method_43470((String)"Spawner Located"), (class_2561)class_2561.method_43470((String)("X: " + pos.method_10263() + "  Y: " + pos.method_10264() + "  Z: " + pos.method_10260()))));
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }
}

