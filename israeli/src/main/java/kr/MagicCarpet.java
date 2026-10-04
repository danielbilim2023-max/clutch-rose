/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 *  net.minecraft.class_239$class_240
 *  net.minecraft.class_243
 *  net.minecraft.class_310
 *  net.minecraft.class_3532
 *  net.minecraft.class_3959
 *  net.minecraft.class_3959$class_242
 *  net.minecraft.class_3959$class_3960
 *  net.minecraft.class_3965
 *  net.minecraft.class_746
 */
package kr;

import kr.BooleanSetting;
import kr.Cosmetics;
import kr.EventHandler;
import kr.KryptonClient;
import kr.KryptonColor;
import kr.Module;
import kr.ModuleCategory;
import kr.RenderState;
import kr.WorldRenderEvent;
import net.minecraft.class_1297;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_746;

public class MagicCarpet
extends Module {
    public BooleanSetting carpet = new BooleanSetting("Carpet", true);
    public BooleanSetting sitPose = new BooleanSetting("Sitting Pose", true);
    public BooleanSetting hideElytra = new BooleanSetting("Hide Elytra", true);

    public MagicCarpet() {
        super("Flying Carpet", "Client-side magic carpet while gliding", -1, ModuleCategory.CLIENT);
        this.addSettings(this.carpet, this.sitPose, this.hideElytra);
    }

    private static MagicCarpet get() {
        try {
            MagicCarpet mod;
            Module m = KryptonClient.euq.xp().is(MagicCarpet.class);
            if (m instanceof MagicCarpet && (mod = (MagicCarpet)m).isEnabled()) {
                return mod;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private static boolean gliding() {
        try {
            class_310 mc = class_310.method_1551();
            return mc.field_1724 != null && mc.field_1724.method_6128();
        }
        catch (Throwable ignored) {
            return false;
        }
    }

    public static boolean sitActive() {
        MagicCarpet m = MagicCarpet.get();
        return m != null && m.carpet.ax() && m.sitPose.ax() && MagicCarpet.gliding();
    }

    public static boolean hideElytra() {
        MagicCarpet m = MagicCarpet.get();
        return m != null && m.hideElytra.ax() && MagicCarpet.gliding();
    }

    public static boolean isSelf(int id) {
        try {
            class_310 mc = class_310.method_1551();
            return mc.field_1724 != null && mc.field_1724.method_5628() == id;
        }
        catch (Throwable ignored) {
            return false;
        }
    }

    private boolean occluded(double px, double py, double pz) {
        try {
            class_243 cam = this.mc.field_1773.method_19418().method_71156();
            class_243 target = new class_243(px, py + 1.0, pz);
            class_3965 hit = this.mc.field_1687.method_17742(new class_3959(cam, target, class_3959.class_3960.field_17559, class_3959.class_242.field_1348, (class_1297)this.mc.field_1724));
            return hit.method_17783() == class_239.class_240.field_1332;
        }
        catch (Throwable ignored) {
            return false;
        }
    }

    @EventHandler
    public void jw(WorldRenderEvent var1) {
        double yawRad;
        double pz;
        double py;
        double px;
        class_746 p;
        if (this.mc.field_1724 == null || this.mc.field_1687 == null || !this.carpet.ax()) {
            return;
        }
        try {
            if (this.mc.field_1690.method_31044().method_31034()) {
                return;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            p = this.mc.field_1724;
            if (!p.method_6128()) {
                return;
            }
        }
        catch (Throwable ignored) {
            return;
        }
        float tickDelta = 1.0f;
        try {
            tickDelta = var1.vl;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            px = class_3532.method_16436((double)tickDelta, (double)p.field_6038, (double)p.method_23317());
            py = class_3532.method_16436((double)tickDelta, (double)p.field_5971, (double)p.method_23318());
            pz = class_3532.method_16436((double)tickDelta, (double)p.field_5989, (double)p.method_23321());
        }
        catch (Throwable ignored) {
            px = p.method_23317();
            py = p.method_23318();
            pz = p.method_23321();
        }
        if (this.occluded(px, py, pz)) {
            return;
        }
        try {
            yawRad = Math.toRadians(p.method_36454());
        }
        catch (Throwable ignored) {
            return;
        }
        double time = (double)System.nanoTime() / 1.0E9;
        try {
            this.drawCarpet(var1.xhi, px, py, pz, yawRad, time);
        }
        catch (Throwable t2) {
            t2.printStackTrace();
        }
    }

    private void drawCarpet(RenderState rs, double px, double py, double pz, double yawRad, double time) {
        KryptonColor red = new KryptonColor(178, 42, 52, 255);
        KryptonColor redDark = new KryptonColor(130, 28, 38, 255);
        KryptonColor gold = new KryptonColor(222, 182, 62, 255);
        KryptonColor goldDark = new KryptonColor(170, 135, 45, 255);
        double bob = Math.sin(time * 2.4) * 0.03;
        double cy = py - 0.18 + bob;
        double ripple = Math.sin(time * 3.1) * 0.04;
        Cosmetics.cuboid(rs, px, cy, pz, 1.7, 0.07, 2.3, yawRad, ripple * 0.4, red);
        double bw = 0.14;
        double fx = -Math.sin(yawRad);
        double fz = Math.cos(yawRad);
        double rx = Math.cos(yawRad);
        double rz = Math.sin(yawRad);
        for (int s = -1; s <= 1; s += 2) {
            Cosmetics.cuboid(rs, px + rx * (0.85 - bw / 2.0) * (double)s, cy + 0.005, pz + rz * (0.85 - bw / 2.0) * (double)s, bw, 0.09, 2.3, yawRad, ripple * 0.4, gold);
            Cosmetics.cuboid(rs, px + fx * (1.15 - bw / 2.0) * (double)s, cy + 0.005, pz + fz * (1.15 - bw / 2.0) * (double)s, 1.7 - bw, 0.09, bw, yawRad, ripple * 0.4, goldDark);
        }
        Cosmetics.cuboid(rs, px, cy + 0.02, pz, 0.6, 0.09, 0.9, yawRad, ripple * 0.4, goldDark);
        Cosmetics.cuboid(rs, px, cy + 0.03, pz, 0.34, 0.1, 0.5, yawRad + 0.7853981633974483, ripple * 0.4, gold);
        for (int sx = -1; sx <= 1; sx += 2) {
            for (int sz = -1; sz <= 1; sz += 2) {
                double tx = px + rx * 0.92 * (double)sx + fx * 1.22 * (double)sz;
                double tz = pz + rz * 0.92 * (double)sx + fz * 1.22 * (double)sz;
                double sway = Math.sin(time * 3.4 + (double)(sx * 2) + (double)(sz * 3)) * 0.03;
                Cosmetics.cuboid(rs, tx, cy - 0.06 + sway, tz, 0.09, 0.12, 0.09, yawRad, 0.0, gold);
            }
        }
    }
}

