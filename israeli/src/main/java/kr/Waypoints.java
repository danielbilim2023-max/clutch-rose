/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_243
 *  net.minecraft.class_2561
 *  org.joml.Vector3f
 */
package kr;

import java.lang.invoke.CallSite;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import kr.BooleanSetting;
import kr.ColorSetting;
import kr.EnumSetting;
import kr.EventHandler;
import kr.FontRenderer;
import kr.GlBatch;
import kr.HudRenderEvent;
import kr.KryptonColor;
import kr.KryptonEnum;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.RenderState;
import kr.WaypointDim;
import kr.WaypointListSetting;
import kr.WorldTickEvent;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import org.joml.Vector3f;

public class Waypoints
extends Module {
    public WaypointListSetting waypointList = new WaypointListSetting("Waypoints", new ArrayList());
    public BooleanSetting saveCurrent = new BooleanSetting("Save Current Position", false);
    public BooleanSetting saveOnDeath = new BooleanSetting("Save On Death", true);
    public EnumSetting createDim = new EnumSetting<WaypointDim>("Create In", WaypointDim.CURRENT, WaypointDim.class);
    public NumberSetting waypointScale = new NumberSetting("Waypoint Scale", 0.5, 3.0, 1.0, 0.1);
    public ColorSetting waypointColor = new ColorSetting("Waypoint Color", 0, 220, 255, 200);
    public BooleanSetting showLabels = new BooleanSetting("Show Labels", true);
    private boolean wasDead = false;

    public Waypoints() {
        super("Waypoints", "World waypoint markers", -1, ModuleCategory.RENDER);
        this.addSettings(this.waypointList, this.saveCurrent, this.saveOnDeath, this.createDim, this.waypointScale, this.waypointColor, this.showLabels);
    }

    private static Entry parse(Object o) {
        if (o == null) {
            return null;
        }
        String[] parts = String.valueOf(o).split("\\|", -1);
        if (parts.length < 5) {
            return null;
        }
        try {
            Entry e = new Entry();
            e.name = parts[0].trim();
            e.x = Double.parseDouble(parts[1].trim());
            e.y = Double.parseDouble(parts[2].trim());
            e.z = Double.parseDouble(parts[3].trim());
            e.dim = parts[4].trim();
            if (e.name.isEmpty() || e.dim.isEmpty()) {
                return null;
            }
            return e;
        }
        catch (Throwable ignored) {
            return null;
        }
    }

    private String currentDim() {
        try {
            return this.mc.field_1687.method_27983().method_29177().toString();
        }
        catch (Throwable ignored) {
            return "";
        }
    }

    private List<Entry> entries() {
        List raw;
        String dim;
        ArrayList<Entry> out = new ArrayList<Entry>();
        try {
            dim = this.currentDim();
        }
        catch (Throwable ignored) {
            return out;
        }
        try {
            raw = this.waypointList.jk();
        }
        catch (Throwable ignored) {
            return out;
        }
        if (raw == null) {
            return out;
        }
        for (Object o : new ArrayList(raw)) {
            Entry e = Waypoints.parse(o);
            if (e == null) continue;
            if (e.dim.equals(dim)) {
                out.add(e);
                continue;
            }
            if (dim.equals("minecraft:the_nether") && e.dim.equals("minecraft:overworld")) {
                e.x /= 8.0;
                e.z /= 8.0;
                e.converted = true;
                out.add(e);
                continue;
            }
            if (!dim.equals("minecraft:overworld") || !e.dim.equals("minecraft:the_nether")) continue;
            e.x *= 8.0;
            e.z *= 8.0;
            e.converted = true;
            out.add(e);
        }
        return out;
    }

    private String resolveDim(double[] xyz) {
        String current;
        String target = current = this.currentDim();
        try {
            KryptonEnum sel = this.createDim.ew();
            if (sel == WaypointDim.OVERWORLD) {
                target = "minecraft:overworld";
            } else if (sel == WaypointDim.NETHER) {
                target = "minecraft:the_nether";
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (!target.equals(current)) {
            if (current.equals("minecraft:the_nether") && target.equals("minecraft:overworld")) {
                xyz[0] = xyz[0] * 8.0;
                xyz[2] = xyz[2] * 8.0;
            } else if (current.equals("minecraft:overworld") && target.equals("minecraft:the_nether")) {
                xyz[0] = xyz[0] / 8.0;
                xyz[2] = xyz[2] / 8.0;
            }
        }
        return target;
    }

    private void addEntry(String name, double x, double y, double z2) {
        try {
            double[] xyz = new double[]{x, y, z2};
            String dim = this.resolveDim(xyz);
            ArrayList<CallSite> raw = new ArrayList<CallSite>(this.waypointList.jk());
            raw.add((CallSite)((Object)(name + "|" + (int)Math.floor(xyz[0]) + "|" + (int)Math.floor(xyz[1]) + "|" + (int)Math.floor(xyz[2]) + "|" + dim)));
            this.waypointList.ob(raw);
            if (this.mc.field_1724 != null) {
                this.mc.field_1724.method_7353(class_2561.method_30163((String)("\u00a7b[Waypoints] \u00a7fsaved \"" + name + "\"")), false);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    @EventHandler
    public void gd(WorldTickEvent var1) {
        if (this.mc.field_1724 == null || this.mc.field_1687 == null) {
            return;
        }
        if (this.saveCurrent.ax()) {
            this.saveCurrent.obi(false);
            class_243 p = this.mc.field_1724.method_73189();
            int n = 1;
            try {
                n = this.waypointList.jk().size() + 1;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            this.addEntry("Waypoint " + n, p.field_1352, p.field_1351, p.field_1350);
        }
        boolean dead = false;
        try {
            dead = this.mc.field_1724.method_29504() || this.mc.field_1724.method_6032() <= 0.0f;
        }
        catch (Throwable n) {
            // empty catch block
        }
        if (dead && !this.wasDead && this.saveOnDeath.ax()) {
            class_243 p = this.mc.field_1724.method_73189();
            String t2 = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
            this.addEntry("Death " + t2, p.field_1352, p.field_1351, p.field_1350);
        }
        this.wasDead = dead;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @EventHandler
    public void nk(HudRenderEvent var1) {
        double sy;
        double sx;
        Vector3f sp;
        if (this.mc.field_1687 == null || this.mc.field_1724 == null) {
            return;
        }
        List<Entry> entries = this.entries();
        if (entries.isEmpty()) {
            return;
        }
        double scaleF = this.mc.method_22683().method_4495();
        double size = 5.0 * (double)this.waypointScale.ati() * scaleF;
        KryptonColor base = this.waypointColor.hh();
        KryptonColor fill = new KryptonColor(base.kfl, base.smq, base.gx, Math.min(base.qg, 160));
        KryptonColor edge = new KryptonColor(base.kfl, base.smq, base.gx, 255);
        class_243 pp = this.mc.field_1724.method_73189();
        RenderState.sf();
        boolean batching = GlBatch.so.bsw();
        if (!batching) {
            GlBatch.so.ceb();
        }
        try {
            for (Entry e : entries) {
                sp = RenderState.myky(e.x + 0.5, e.y + 0.5, e.z + 0.5);
                if (sp == null) continue;
                sx = (double)sp.x * scaleF;
                sy = (double)sp.y * scaleF;
                GlBatch.so.ejsz(sx - size, sy - size, size * 2.0, size * 2.0, fill);
                double b = Math.max(1.0, scaleF / 2.0);
                GlBatch.so.ejsz(sx - size, sy - size, size * 2.0, b, edge);
                GlBatch.so.ejsz(sx - size, sy + size - b, size * 2.0, b, edge);
                GlBatch.so.ejsz(sx - size, sy - size, b, size * 2.0, edge);
                GlBatch.so.ejsz(sx + size - b, sy - size, b, size * 2.0, edge);
            }
        }
        finally {
            if (!batching) {
                GlBatch.so.svl();
            }
        }
        if (!this.showLabels.ax()) {
            RenderState.win();
            return;
        }
        try {
            FontRenderer.nkq().rzn(this.waypointScale.ati());
            try {
                for (Entry e : entries) {
                    sp = RenderState.myky(e.x + 0.5, e.y + 0.5, e.z + 0.5);
                    if (sp == null) continue;
                    sx = (double)sp.x * scaleF;
                    sy = (double)sp.y * scaleF;
                    double dx = e.x + 0.5 - pp.field_1352;
                    double dy = e.y + 0.5 - pp.field_1351;
                    double dz = e.z + 0.5 - pp.field_1350;
                    int dist = (int)Math.sqrt(dx * dx + dy * dy + dz * dz);
                    String dText = dist + "m";
                    double dw = FontRenderer.nkq().vzf(dText);
                    double dh = FontRenderer.nkq().jcx();
                    FontRenderer.nkq().jq(dText, sx - dw / 2.0, sy - size - dh - 4.0 * scaleF, new KryptonColor(KryptonColor.olz.lil()), true);
                    String nText = e.converted ? e.name + (e.dim.equals("minecraft:overworld") ? " [OW]" : " [N]") : e.name;
                    double nw = FontRenderer.nkq().vzf(nText);
                    FontRenderer.nkq().jq(nText, sx - nw / 2.0, sy + size + 4.0 * scaleF, new KryptonColor(KryptonColor.olz.lil()), true);
                }
            }
            finally {
                FontRenderer.nkq().bj();
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        RenderState.win();
    }

    private static final class Entry {
        String name;
        double x;
        double y;
        double z;
        String dim;
        boolean converted;

        private Entry() {
        }
    }
}

