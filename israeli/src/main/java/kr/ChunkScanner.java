/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_124
 *  net.minecraft.class_2561
 *  net.minecraft.class_2596
 *  net.minecraft.class_2672
 *  net.minecraft.class_2676
 *  net.minecraft.class_310
 *  net.minecraft.class_368
 *  net.minecraft.class_370
 *  net.minecraft.class_370$class_9037
 */
package kr;

import kr.ChunkLightCache;
import kr.ChunkPacketIntake;
import kr.EspStyle;
import kr.EventHandler;
import kr.KryptonColor;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.PacketReceiveEvent;
import kr.WorldRenderEvent;
import kr.WorldTickEvent;
import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_2596;
import net.minecraft.class_2672;
import net.minecraft.class_2676;
import net.minecraft.class_310;
import net.minecraft.class_368;
import net.minecraft.class_370;

public class ChunkScanner
extends Module {
    public NumberSetting alpha = new NumberSetting("Alpha", 0.0, 255.0, 140.0, 1.0);

    public ChunkScanner() {
        super("Chunk Scanner", "Flags chunks with anomalous light data", -1, ModuleCategory.BASEFINDING);
        this.addSettings(this.alpha);
    }

    @Override
    public void onEnable() {
        super.onEnable();
        ChunkLightCache.resetBaseline();
    }

    public static void onChunkFound(int chunkX, int chunkZ) {
        try {
            if (class_310.method_1551().method_1566() != null) {
                int x = (chunkX << 4) + 8;
                int z2 = (chunkZ << 4) + 8;
                class_310.method_1551().method_1566().method_1999((class_368)new class_370(class_370.class_9037.field_47588, (class_2561)class_2561.method_43470((String)"FlaggedChunk").method_27692(class_124.field_1060), (class_2561)class_2561.method_43470((String)("X: " + x + " Z: " + z2))));
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    @EventHandler
    public void gd(WorldTickEvent var1) {
        if (this.mc.field_1687 == null) {
            return;
        }
        ChunkLightCache.tick(this.mc.field_1687);
    }

    @EventHandler
    public void ae(PacketReceiveEvent var1) {
        class_2596 class_25962 = var1.emx;
        if (class_25962 instanceof class_2672) {
            class_2672 chunk = (class_2672)class_25962;
            try {
                ChunkPacketIntake.offer(chunk.method_11523(), chunk.method_11524(), chunk.method_38599());
            }
            catch (Throwable throwable) {}
        } else {
            class_25962 = var1.emx;
            if (class_25962 instanceof class_2676) {
                class_2676 light = (class_2676)class_25962;
                try {
                    ChunkPacketIntake.offer(light.method_11558(), light.method_11554(), light.method_38600());
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
        }
    }

    @EventHandler
    public void jw(WorldRenderEvent var1) {
        if (this.mc.field_1687 == null || this.mc.field_1724 == null || !ChunkLightCache.hasAlertedChunks()) {
            return;
        }
        int a = Math.max(0, Math.min(255, (int)this.alpha.ati()));
        KryptonColor side = new KryptonColor(255, 50, 50, Math.min(a, 50));
        KryptonColor line = new KryptonColor(255, 50, 50, Math.max(a, 200));
        int worldBottom = this.mc.field_1687.method_31607();
        int worldTop = worldBottom + this.mc.field_1687.method_31605();
        for (long key : ChunkLightCache.alertedChunks()) {
            int cx = (int)(key & 0xFFFFFFFFL);
            int cz2 = (int)(key >> 32 & 0xFFFFFFFFL);
            double x = cx << 4;
            double z2 = cz2 << 4;
            var1.xhi.vqo(x, worldBottom, z2, x + 16.0, worldTop, z2 + 16.0, side, line, EspStyle.mko, 0);
        }
    }

    @Override
    public void onDisable() {
        super.onDisable();
        ChunkLightCache.resetBaseline();
    }
}

