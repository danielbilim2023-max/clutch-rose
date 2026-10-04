/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 *  net.minecraft.class_239$class_240
 *  net.minecraft.class_243
 *  net.minecraft.class_3959
 *  net.minecraft.class_3959$class_242
 *  net.minecraft.class_3959$class_3960
 *  net.minecraft.class_3965
 */
package kr;

import kr.BooleanSetting;
import kr.EspStyle;
import kr.EventHandler;
import kr.KryptonColor;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.WorldRenderEvent;
import net.minecraft.class_1297;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_3959;
import net.minecraft.class_3965;

public class Ambience
extends Module {
    public BooleanSetting wisps = new BooleanSetting("Wisps", true);
    public BooleanSetting lanterns = new BooleanSetting("Lanterns", true);
    public NumberSetting range = new NumberSetting("Range", 8.0, 48.0, 24.0, 1.0);

    public Ambience() {
        super("Ambience", "Rising wisps and floating new year lanterns", -1, ModuleCategory.RENDER);
        this.addSettings(this.wisps, this.lanterns, this.range);
    }

    private static double hash(int i, int salt) {
        long h = (long)i * 2654435761L + (long)salt * 40503L;
        h ^= h >>> 15;
        h *= 2246822519L;
        h ^= h >>> 13;
        return (double)(h & 0xFFFFFFL) / 1.6777215E7;
    }

    private boolean occluded(double x, double y, double z2) {
        try {
            class_243 cam = this.mc.field_1773.method_19418().method_71156();
            class_243 target = new class_243(x, y, z2);
            class_3965 hit = this.mc.field_1687.method_17742(new class_3959(cam, target, class_3959.class_3960.field_17559, class_3959.class_242.field_1348, (class_1297)this.mc.field_1724));
            return hit.method_17783() == class_239.class_240.field_1332;
        }
        catch (Throwable ignored) {
            return false;
        }
    }

    @EventHandler
    public void jw(WorldRenderEvent var1) {
        if (this.mc.field_1724 == null || this.mc.field_1687 == null) {
            return;
        }
        double px = this.mc.field_1724.method_23317();
        double py = this.mc.field_1724.method_23318();
        double pz = this.mc.field_1724.method_23321();
        double range = this.range.ati();
        double time = (double)System.nanoTime() / 1.0E9;
        try {
            if (this.wisps.ax()) {
                KryptonColor wisp = new KryptonColor(170, 235, 255, 110);
                for (int i = 0; i < 14; ++i) {
                    double ang = (double)i * 2.39996 + time * 0.06;
                    double rad = range * (0.25 + 0.65 * Ambience.hash(i, 7));
                    double wx = px + Math.cos(ang) * rad;
                    double wz = pz + Math.sin(ang) * rad;
                    double wy = py + (time * 0.45 + (double)i * 0.37) % 7.0 - 1.0;
                    double fade = 1.0 - Math.abs((time * 0.45 + (double)i * 0.37) % 7.0 / 7.0 * 2.0 - 1.0);
                    int a = (int)(110.0 * Math.max(0.0, fade));
                    if (a <= 3 || this.occluded(wx, wy, wz)) continue;
                    double s = 0.09 + 0.05 * Ambience.hash(i, 13);
                    KryptonColor c = new KryptonColor(wisp.kfl, wisp.smq, wisp.gx, a);
                    var1.xhi.vqo(wx - s, wy - s, wz - s, wx + s, wy + s, wz + s, c, c, EspStyle.mko, 0);
                }
            }
            if (this.lanterns.ax()) {
                for (int i = 0; i < 10; ++i) {
                    double ang = (double)i * 0.6283185 + 0.4 + time * 0.03;
                    double rad = range * (0.35 + 0.5 * Ambience.hash(i, 29));
                    double lx = px + Math.cos(ang) * rad;
                    double lz = pz + Math.sin(ang) * rad;
                    double ly = py + 3.0 + Ambience.hash(i, 43) * 5.0 + Math.sin(time * 0.8 + (double)i * 1.7) * 0.5;
                    if (this.occluded(lx, ly, lz)) continue;
                    double s = 0.16;
                    double flick = 0.85 + 0.15 * Math.sin(time * 3.0 + (double)i * 2.2);
                    KryptonColor body = new KryptonColor(255, 150, 50, (int)(220.0 * flick));
                    KryptonColor caps = new KryptonColor(150, 40, 25, 230);
                    KryptonColor glow = new KryptonColor(255, 200, 110, 90);
                    var1.xhi.vqo(lx - s * 1.8, ly - s * 1.8, lz - s * 1.8, lx + s * 1.8, ly + s * 1.8, lz + s * 1.8, glow, glow, EspStyle.mko, 0);
                    var1.xhi.vqo(lx - s, ly - s, lz - s, lx + s, ly + s, lz + s, body, body, EspStyle.mko, 0);
                    var1.xhi.vqo(lx - s * 0.6, ly + s, lz - s * 0.6, lx + s * 0.6, ly + s * 1.5, lz + s * 0.6, caps, caps, EspStyle.mko, 0);
                    var1.xhi.vqo(lx - s * 0.6, ly - s * 1.5, lz - s * 0.6, lx + s * 0.6, ly - s, lz + s * 0.6, caps, caps, EspStyle.mko, 0);
                }
            }
        }
        catch (Throwable t2) {
            t2.printStackTrace();
        }
    }
}

