/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 *  net.minecraft.class_239$class_240
 *  net.minecraft.class_243
 *  net.minecraft.class_3532
 *  net.minecraft.class_3959
 *  net.minecraft.class_3959$class_242
 *  net.minecraft.class_3959$class_3960
 *  net.minecraft.class_3965
 *  net.minecraft.class_746
 */
package kr;

import kr.BooleanSetting;
import kr.EventHandler;
import kr.KryptonColor;
import kr.Module;
import kr.ModuleCategory;
import kr.RenderState;
import kr.WorldRenderEvent;
import net.minecraft.class_1297;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_746;

public class Cosmetics
extends Module {
    public BooleanSetting bearHat;
    public BooleanSetting dragonWings;
    public BooleanSetting kitsunePet;
    public BooleanSetting aura;
    public BooleanSetting dragonHat;
    private double lastX = Double.NaN;
    private double lastZ = Double.NaN;
    private double walkPhase;
    private long lastNano;
    private double yawSmooth = Double.NaN;

    private double smoothYaw(double target, double dt) {
        double d;
        if (Double.isNaN(this.yawSmooth)) {
            this.yawSmooth = target;
            return target;
        }
        for (d = target - this.yawSmooth; d > 180.0; d -= 360.0) {
        }
        while (d < -180.0) {
            d += 360.0;
        }
        this.yawSmooth += d * Math.min(1.0, dt * 14.0);
        return this.yawSmooth;
    }

    private boolean occluded(double px, double py, double pz) {
        try {
            class_243 cam = this.mc.field_1773.method_19418().method_71156();
            class_243 target = new class_243(px, py + 1.2, pz);
            class_3965 hit = this.mc.field_1687.method_17742(new class_3959(cam, target, class_3959.class_3960.field_17559, class_3959.class_242.field_1348, (class_1297)this.mc.field_1724));
            return hit.method_17783() == class_239.class_240.field_1332;
        }
        catch (Throwable ignored) {
            return false;
        }
    }

    public Cosmetics() {
        super("Cosmetics", "Wearable voxel cosmetics (only you see them)", -1, ModuleCategory.CLIENT);
        this.bearHat = new BooleanSetting("Bear Hat", true);
        this.dragonWings = new BooleanSetting("Dragon Wings", true);
        this.kitsunePet = new BooleanSetting("Kitsune Pet", true);
        this.aura = new BooleanSetting("Awakening Aura", true);
        this.dragonHat = new BooleanSetting("Dragon Hat", true);
        this.addSettings(this.bearHat, this.dragonWings, this.kitsunePet, this.aura, this.dragonHat);
    }

    private static int shade(int c, double f) {
        return (int)Math.max(0.0, Math.min(255.0, (double)c * f));
    }

    private static KryptonColor shade(KryptonColor c, double f) {
        return new KryptonColor(Cosmetics.shade(c.kfl, f), Cosmetics.shade(c.smq, f), Cosmetics.shade(c.gx, f), c.qg);
    }

    public static void quad(RenderState rs, double[] a, double[] b, double[] c, double[] d, KryptonColor col) {
        rs.sqq.asd();
        int i0 = rs.sqq.gqf(a[0], a[1], a[2]).arf(col).zea();
        int i1 = rs.sqq.gqf(b[0], b[1], b[2]).arf(col).zea();
        int i2 = rs.sqq.gqf(c[0], c[1], c[2]).arf(col).zea();
        int i3 = rs.sqq.gqf(d[0], d[1], d[2]).arf(col).zea();
        rs.sqq.uhx(i0, i1, i2, i3);
        rs.sqq.uhx(i3, i2, i1, i0);
    }

    public static void cuboid(RenderState rs, double cx, double cy, double cz2, double sx, double sy, double sz, double yawRad, double pitchRad, KryptonColor c) {
        double hx = sx / 2.0;
        double hy = sy / 2.0;
        double hz = sz / 2.0;
        double cosY = Math.cos(yawRad);
        double sinY = Math.sin(yawRad);
        double cosP = Math.cos(pitchRad);
        double sinP = Math.sin(pitchRad);
        double[][] v = new double[8][];
        int k = 0;
        for (int ix = -1; ix <= 1; ix += 2) {
            for (int iy = -1; iy <= 1; iy += 2) {
                for (int iz = -1; iz <= 1; iz += 2) {
                    double lx = (double)ix * hx;
                    double ly = (double)iy * hy;
                    double lz = (double)iz * hz;
                    double y1 = ly * cosP - lz * sinP;
                    double z1 = ly * sinP + lz * cosP;
                    double x2 = lx * cosY + z1 * sinY;
                    double z2 = -lx * sinY + z1 * cosY;
                    v[k++] = new double[]{cx + x2, cy + y1, cz2 + z2};
                }
            }
        }
        Cosmetics.quad(rs, v[1], v[3], v[7], v[5], Cosmetics.shade(c, 1.12));
        Cosmetics.quad(rs, v[0], v[4], v[6], v[2], Cosmetics.shade(c, 0.65));
        Cosmetics.quad(rs, v[2], v[3], v[7], v[6], Cosmetics.shade(c, 1.0));
        Cosmetics.quad(rs, v[0], v[4], v[5], v[1], Cosmetics.shade(c, 0.9));
        Cosmetics.quad(rs, v[4], v[6], v[7], v[5], Cosmetics.shade(c, 0.95));
        Cosmetics.quad(rs, v[0], v[2], v[3], v[1], Cosmetics.shade(c, 0.85));
    }

    private static double[] lerp2(double x, double y, double z2) {
        return new double[]{x, y, z2};
    }

    private void drawBearHat(RenderState rs, double ex, double ey, double ez, double yawRad, double pitchRad) {
        KryptonColor fur = new KryptonColor(238, 238, 245, 255);
        KryptonColor pink = new KryptonColor(255, 150, 175, 255);
        KryptonColor dark = new KryptonColor(20, 20, 25, 255);
        double tilt = pitchRad * 0.1;
        Cosmetics.cuboid(rs, ex, ey + 0.3, ez, 0.62, 0.16, 0.62, yawRad, tilt, fur);
        Cosmetics.cuboid(rs, ex, ey + 0.44, ez, 0.5, 0.16, 0.5, yawRad, tilt, fur);
        double fx = -Math.sin(yawRad);
        double fz = Math.cos(yawRad);
        double rx = Math.cos(yawRad);
        double rz = Math.sin(yawRad);
        for (int s = -1; s <= 1; s += 2) {
            double bx = ex + rx * 0.22 * (double)s;
            double bz = ez + rz * 0.22 * (double)s;
            Cosmetics.cuboid(rs, bx, ey + 0.58, bz, 0.17, 0.17, 0.14, yawRad, tilt, fur);
            Cosmetics.cuboid(rs, bx + fx * 0.045, ey + 0.58, bz + fz * 0.045, 0.09, 0.1, 0.06, yawRad, tilt, pink);
        }
        double fhx = ex + fx * 0.24;
        double fhz = ez + fz * 0.24;
        double fy = ey + 0.38;
        Cosmetics.cuboid(rs, fhx - rx * 0.13, fy + 0.03, fhz - rz * 0.13, 0.09, 0.07, 0.05, yawRad, tilt, dark);
        Cosmetics.cuboid(rs, fhx + rx * 0.13, fy + 0.03, fhz + rz * 0.13, 0.09, 0.07, 0.05, yawRad, tilt, dark);
        Cosmetics.cuboid(rs, fhx, fy - 0.06, fhz + 0.01, 0.2, 0.1, 0.06, yawRad, tilt, fur);
        Cosmetics.cuboid(rs, fhx, fy - 0.03, fhz + 0.03, 0.08, 0.06, 0.05, yawRad, tilt, dark);
        Cosmetics.cuboid(rs, fhx, fy - 0.1, fhz + 0.03, 0.05, 0.05, 0.04, yawRad, tilt, pink);
    }

    private void drawDragonWings(RenderState rs, double px, double py, double pz, double yawRad, double time) {
        KryptonColor membrane = new KryptonColor(28, 28, 40, 235);
        KryptonColor arm = new KryptonColor(95, 95, 110, 255);
        double flap = Math.sin(time * 5.0);
        double fx = -Math.sin(yawRad);
        double fz = Math.cos(yawRad);
        double rx = Math.cos(yawRad);
        double rz = Math.sin(yawRad);
        double sy = py + 1.38;
        for (int s = -1; s <= 1; s += 2) {
            double shx = px + rx * 0.26 * (double)s - fx * 0.1;
            double shz = pz + rz * 0.26 * (double)s - fz * 0.1;
            double elx = px + rx * 0.85 * (double)s - fx * 0.25;
            double ely = sy + 0.15 + flap * 0.25;
            double elz = pz + rz * 0.85 * (double)s - fz * 0.25;
            Cosmetics.wingSegment(rs, shx, sy, shz, elx, ely, elz, 0.09, arm, yawRad);
            double tipx = px + rx * 1.55 * (double)s - fx * 0.85;
            double tipy = sy - 0.55 + flap * 0.7;
            double tipz = pz + rz * 1.55 * (double)s - fz * 0.85;
            double rootx = px - fx * 0.3;
            double rooty = sy - 0.35;
            double rootz = pz - fz * 0.3;
            Cosmetics.quad(rs, Cosmetics.lerp2(shx, sy, shz), Cosmetics.lerp2(elx, ely, elz), Cosmetics.lerp2(tipx, tipy, tipz), Cosmetics.lerp2(rootx, rooty, rootz), Cosmetics.shade(membrane, 1.0));
            Cosmetics.wingSegment(rs, elx, ely, elz, tipx, tipy, tipz, 0.05, arm, yawRad);
        }
    }

    private static void wingSegment(RenderState rs, double x1, double y1, double z1, double x2, double y2, double z2, double thick, KryptonColor c, double yawRad) {
        double mx = (x1 + x2) / 2.0;
        double my = (y1 + y2) / 2.0;
        double mz = (z1 + z2) / 2.0;
        double dx = x2 - x1;
        double dy = y2 - y1;
        double dz = z2 - z1;
        double len = Math.sqrt(dx * dx + dy * dy + dz * dz);
        if (len < 1.0E-4) {
            return;
        }
        double segYaw = Math.atan2(-dx, dz);
        double segPitch = -Math.asin(Math.max(-1.0, Math.min(1.0, dy / len)));
        Cosmetics.cuboid(rs, mx, my, mz, thick, thick, len + thick, segYaw, segPitch, c);
    }

    private void drawKitsune(RenderState rs, double px, double py, double pz, double yawRad, double phase) {
        KryptonColor black = new KryptonColor(16, 16, 24, 255);
        KryptonColor red = new KryptonColor(255, 60, 30, 255);
        KryptonColor ember = new KryptonColor(255, 140, 40, 255);
        double fx = -Math.sin(yawRad);
        double fz = Math.cos(yawRad);
        double rx = Math.cos(yawRad);
        double rz = Math.sin(yawRad);
        double bx = px + rx * 0.42 + fx * 0.05;
        double by = py + 1.52;
        double bz = pz + rz * 0.42 + fz * 0.05;
        double bob = Math.sin(phase * 0.5) * 0.02;
        Cosmetics.cuboid(rs, bx, (by += bob) + 0.16, bz, 0.26, 0.28, 0.22, yawRad, 0.0, black);
        double hx = bx + fx * 0.16;
        double hz = bz + fz * 0.16;
        double hy = by + 0.4;
        Cosmetics.cuboid(rs, hx, hy, hz, 0.24, 0.22, 0.22, yawRad, 0.0, black);
        Cosmetics.cuboid(rs, hx + fx * 0.16, hy - 0.03, hz + fz * 0.16, 0.12, 0.09, 0.1, yawRad, 0.0, black);
        Cosmetics.cuboid(rs, hx + fx * 0.21, hy - 0.01, hz + fz * 0.21, 0.05, 0.04, 0.04, yawRad, 0.0, ember);
        for (int s = -1; s <= 1; s += 2) {
            double exx = hx + rx * 0.09 * (double)s;
            double ezz = hz + rz * 0.09 * (double)s;
            Cosmetics.cuboid(rs, exx, hy + 0.16, ezz, 0.08, 0.12, 0.07, yawRad, 0.0, black);
            Cosmetics.cuboid(rs, exx, hy + 0.22, ezz, 0.07, 0.05, 0.06, yawRad, 0.0, red);
        }
        Cosmetics.cuboid(rs, hx + fx * 0.115 + rx * 0.06, hy + 0.03, hz + fz * 0.115 + rz * 0.06, 0.045, 0.06, 0.03, yawRad, 0.0, red);
        Cosmetics.cuboid(rs, hx + fx * 0.115 - rx * 0.06, hy + 0.03, hz + fz * 0.115 - rz * 0.06, 0.045, 0.06, 0.03, yawRad, 0.0, red);
        for (int sx = -1; sx <= 1; sx += 2) {
            for (int sz = -1; sz <= 1; sz += 2) {
                double lx = bx + rx * 0.09 * (double)sx + fx * 0.06 * (double)sz;
                double lz = bz + rz * 0.09 * (double)sx + fz * 0.06 * (double)sz;
                Cosmetics.cuboid(rs, lx, by + 0.05, lz, 0.08, 0.12, 0.08, yawRad, 0.0, black);
                Cosmetics.cuboid(rs, lx, by + 0.005, lz, 0.085, 0.03, 0.085, yawRad, 0.0, red);
            }
        }
        double tx = bx - fx * 0.14;
        double tz = bz - fz * 0.14;
        double ty = by + 0.18;
        double[] spreads = new double[]{-0.55, -0.28, 0.0, 0.28, 0.55};
        for (int i = 0; i < 5; ++i) {
            double sway = Math.sin(phase + (double)i * 0.9) * 0.3;
            double lift = 0.35 + 0.12 * Math.sin(phase * 0.7 + (double)i * 1.3);
            double dirYaw = yawRad + Math.PI + spreads[i] + sway;
            double dx = -Math.sin(dirYaw);
            double dz = Math.cos(dirYaw);
            double segLen = 0.3;
            double mx = tx + dx * segLen;
            double mz = tz + dz * segLen;
            double my = ty + lift * segLen;
            Cosmetics.wingSegment(rs, tx, ty, tz, mx, my, mz, 0.11, black, yawRad);
            double tx2 = mx + dx * 0.2;
            double tz2 = mz + dz * 0.2;
            double ty2 = my + lift * 0.2 + 0.05;
            Cosmetics.wingSegment(rs, mx, my, mz, tx2, ty2, tz2, 0.09, red, yawRad);
        }
    }

    private void drawDragonHat(RenderState rs, double ex, double ey, double ez, double yawRad) {
        KryptonColor gold = new KryptonColor(215, 175, 55, 255);
        KryptonColor goldDark = new KryptonColor(170, 135, 40, 255);
        KryptonColor red = new KryptonColor(180, 40, 30, 255);
        KryptonColor darkRed = new KryptonColor(120, 25, 20, 255);
        KryptonColor white = new KryptonColor(240, 240, 245, 255);
        KryptonColor blue = new KryptonColor(90, 130, 255, 255);
        double fx = -Math.sin(yawRad);
        double fz = Math.cos(yawRad);
        double rx = Math.cos(yawRad);
        double rz = Math.sin(yawRad);
        Cosmetics.cuboid(rs, ex, ey + 0.3, ez, 0.6, 0.18, 0.6, yawRad, 0.0, gold);
        Cosmetics.cuboid(rs, ex + fx * 0.2, ey + 0.3, ez + fz * 0.2, 0.52, 0.16, 0.24, yawRad, 0.0, goldDark);
        double snx = ex + fx * 0.38;
        double snz = ez + fz * 0.38;
        Cosmetics.cuboid(rs, snx, ey + 0.26, snz, 0.34, 0.18, 0.26, yawRad, 0.0, gold);
        Cosmetics.cuboid(rs, snx, ey + 0.13, snz + fz * 0.02, 0.28, 0.08, 0.22, yawRad, 0.0, goldDark);
        Cosmetics.cuboid(rs, snx + rx * 0.11, ey + 0.075, snz + rz * 0.11, 0.05, 0.07, 0.05, yawRad, 0.0, white);
        Cosmetics.cuboid(rs, snx - rx * 0.11, ey + 0.075, snz - rz * 0.11, 0.05, 0.07, 0.05, yawRad, 0.0, white);
        Cosmetics.cuboid(rs, snx + rx * 0.13, ey + 0.3, snz + rz * 0.13, 0.09, 0.09, 0.05, yawRad, 0.0, white);
        Cosmetics.cuboid(rs, snx - rx * 0.13, ey + 0.3, snz - rz * 0.13, 0.09, 0.09, 0.05, yawRad, 0.0, white);
        Cosmetics.cuboid(rs, snx + rx * 0.13 + fx * 0.02, ey + 0.3, snz + rz * 0.13 + fz * 0.02, 0.045, 0.07, 0.05, yawRad, 0.0, blue);
        Cosmetics.cuboid(rs, snx - rx * 0.13 + fx * 0.02, ey + 0.3, snz - rz * 0.13 + fz * 0.02, 0.045, 0.07, 0.05, yawRad, 0.0, blue);
        for (int s = -1; s <= 1; s += 2) {
            double hbx = ex + rx * 0.24 * (double)s - fx * 0.1;
            double hbz = ez + rz * 0.24 * (double)s - fz * 0.1;
            Cosmetics.cuboid(rs, hbx, ey + 0.52, hbz, 0.11, 0.22, 0.11, yawRad + (double)s * 0.35, 0.5, gold);
            Cosmetics.cuboid(rs, hbx + rx * 0.06 * (double)s - fx * 0.08, ey + 0.66, hbz + rz * 0.06 * (double)s - fz * 0.08, 0.09, 0.12, 0.09, yawRad + (double)s * 0.35, 0.5, red);
        }
        double[] spikeT = new double[]{0.3, 0.16, 0.02, -0.12, -0.24};
        for (int i = 0; i < spikeT.length; ++i) {
            double t2 = spikeT[i];
            double hgt = 0.16 - (double)i * 0.015;
            Cosmetics.cuboid(rs, ex - fx * t2, ey + 0.46 + hgt / 2.0, ez - fz * t2, 0.13, hgt, 0.13, yawRad, -0.35, i % 2 == 0 ? red : darkRed);
        }
        for (int s = -1; s <= 1; s += 2) {
            double dx = ex + rx * 0.33 * (double)s;
            double dz = ez + rz * 0.33 * (double)s;
            Cosmetics.cuboid(rs, dx, ey + 0.1, dz, 0.1, 0.34, 0.3, yawRad, 0.0, darkRed);
            Cosmetics.cuboid(rs, dx + rx * 0.02 * (double)s, ey + 0.14, dz + rz * 0.02 * (double)s, 0.08, 0.26, 0.24, yawRad, 0.0, red);
        }
    }

    private void drawAura(RenderState rs, double px, double py, double pz, double yawRad, double time) {
        KryptonColor inner = new KryptonColor(120, 200, 255, 70);
        KryptonColor outer = new KryptonColor(90, 160, 255, 30);
        double flick = 0.75 + 0.25 * Math.sin(time * 7.0) * Math.sin(time * 3.1 + 1.7);
        double breathe = 1.0 + 0.04 * Math.sin(time * 2.2);
        double hw = 0.45 * breathe;
        double hh = 1.05 * breathe;
        Cosmetics.cuboid(rs, px, py + hh, pz, hw * 2.0, hh * 2.0, hw * 2.0, 0.0, 0.0, new KryptonColor(inner.kfl, inner.smq, inner.gx, (int)((double)inner.qg * flick)));
        double hw2 = 0.68 * breathe;
        double hh2 = 1.25 * breathe;
        Cosmetics.cuboid(rs, px, py + hh2, pz, hw2 * 2.0, hh2 * 2.0, hw2 * 2.0, 0.0, 0.0, new KryptonColor(outer.kfl, outer.smq, outer.gx, (int)((double)outer.qg * flick)));
        for (int i = 0; i < 10; ++i) {
            double f = (time * 0.35 + (double)i * 0.137) % 1.0;
            double ang = (double)i * 2.4 + time * (0.6 + (double)(i % 3) * 0.2);
            double rad = 0.55 + 0.25 * Math.sin(time * 1.3 + (double)i);
            double wx = px + Math.cos(ang) * rad;
            double wz = pz + Math.sin(ang) * rad;
            double wy = py + 0.1 + f * 2.1;
            int a = (int)(90.0 * (1.0 - f) * flick);
            if (a <= 2) continue;
            double s = 0.1 + 0.05 * Math.sin(time * 5.0 + (double)i * 2.0);
            Cosmetics.cuboid(rs, wx, wy, wz, s, s * 1.6, s, yawRad + ang * 0.1, 0.0, new KryptonColor(150, 215, 255, a));
        }
    }

    @EventHandler
    public void jw(WorldRenderEvent var1) {
        double eyeY;
        double pz;
        double py;
        double px;
        if (this.mc.field_1724 == null || this.mc.field_1687 == null) {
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
        class_746 p = this.mc.field_1724;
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
        if (!Double.isNaN(this.lastX) && !Double.isNaN(this.lastZ)) {
            double moved = Math.sqrt((px - this.lastX) * (px - this.lastX) + (pz - this.lastZ) * (pz - this.lastZ));
            this.walkPhase += moved * 4.0;
        }
        this.lastX = px;
        this.lastZ = pz;
        long now = System.nanoTime();
        double dt = this.lastNano == 0L ? 0.016 : Math.min(0.1, (double)(now - this.lastNano) / 1.0E9);
        this.lastNano = now;
        this.walkPhase += dt * 1.2;
        double time = (double)now / 1.0E9;
        double yawRad = Math.toRadians(this.smoothYaw(p.method_36454(), dt));
        double pitchRad = Math.toRadians(p.method_36455());
        if (this.occluded(px, py, pz)) {
            return;
        }
        try {
            eyeY = py + (p.method_5715() ? 1.27 : 1.62);
        }
        catch (Throwable ignored) {
            eyeY = py + 1.62;
        }
        try {
            if (this.bearHat.ax()) {
                this.drawBearHat(var1.xhi, px, eyeY, pz, yawRad, pitchRad);
            }
            if (this.dragonWings.ax()) {
                this.drawDragonWings(var1.xhi, px, py, pz, yawRad, time);
            }
            if (this.kitsunePet.ax()) {
                this.drawKitsune(var1.xhi, px, py, pz, yawRad, this.walkPhase);
            }
            if (this.aura.ax()) {
                this.drawAura(var1.xhi, px, py, pz, yawRad, time);
            }
            if (this.dragonHat.ax()) {
                this.drawDragonHat(var1.xhi, px, eyeY, pz, yawRad);
            }
        }
        catch (Throwable t2) {
            t2.printStackTrace();
        }
    }
}

