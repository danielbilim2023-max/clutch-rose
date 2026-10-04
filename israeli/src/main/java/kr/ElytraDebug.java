/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_124
 *  net.minecraft.class_1542
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_2561
 *  net.minecraft.class_2661
 *  net.minecraft.class_368
 *  net.minecraft.class_370
 *  net.minecraft.class_370$class_9037
 */
package kr;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kr.BooleanSetting;
import kr.ColorSetting;
import kr.EspStyle;
import kr.EventHandler;
import kr.KryptonColor;
import kr.Module;
import kr.ModuleCategory;
import kr.RenderState;
import kr.WorldRenderEvent;
import kr.WorldTickEvent;
import net.minecraft.class_124;
import net.minecraft.class_1542;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import net.minecraft.class_2661;
import net.minecraft.class_368;
import net.minecraft.class_370;

public class ElytraDebug
extends Module {
    public BooleanSetting tracers;
    public BooleanSetting toast;
    public BooleanSetting disconnectOnFind;
    public ColorSetting color;
    private final Set<Integer> announced = ConcurrentHashMap.newKeySet();
    private boolean disconnected;
    private static final Set<class_1792> WATCHED = Set.of(class_1802.field_41304, class_1802.field_22027, class_1802.field_22028, class_1802.field_22029, class_1802.field_22030, class_1802.field_22020, class_1802.field_22021, class_1802.field_22018, class_1802.field_22022, class_1802.field_22024, class_1802.field_22025, class_1802.field_22023, class_1802.field_22026, class_1802.field_22019, class_1802.field_8547, class_1802.field_8833);

    public ElytraDebug() {
        super("Elytra Debug", "Alerts on valuable dropped items", -1, ModuleCategory.RENDER);
        this.tracers = new BooleanSetting("Tracers", true);
        this.toast = new BooleanSetting("Toast", true);
        this.disconnectOnFind = new BooleanSetting("Disconnect On Find", false);
        this.color = new ColorSetting("Color", 255, 80, 80, 220);
        this.addSettings(this.tracers, this.toast, this.disconnectOnFind, this.color);
    }

    @Override
    public void onEnable() {
        super.onEnable();
        this.announced.clear();
        this.disconnected = false;
    }

    @Override
    public void onDisable() {
        super.onDisable();
        this.announced.clear();
        this.disconnected = false;
    }

    private static boolean watched(class_1799 stack) {
        return stack != null && !stack.method_7960() && WATCHED.contains(stack.method_7909());
    }

    @EventHandler
    public void gd(WorldTickEvent var1) {
        if (this.mc.field_1687 == null || this.mc.field_1724 == null) {
            return;
        }
        HashSet<Integer> present = null;
        for (Object o : this.mc.field_1687.method_18112()) {
            class_1542 item;
            if (!(o instanceof class_1542) || !ElytraDebug.watched((item = (class_1542)o).method_6983())) continue;
            if (present == null) {
                present = new HashSet<Integer>();
            }
            present.add(item.method_5628());
            if (!this.announced.add(item.method_5628())) continue;
            this.onFind(item);
        }
        if (present != null) {
            this.announced.retainAll(present);
        } else {
            this.announced.clear();
        }
    }

    private void onFind(class_1542 item) {
        int bz;
        int by;
        int bx;
        String name;
        try {
            name = item.method_6983().method_7964().getString();
            bx = item.method_31477();
            by = item.method_31478();
            bz = item.method_31479();
        }
        catch (Throwable ignored) {
            return;
        }
        if (this.toast.ax()) {
            try {
                this.mc.method_1566().method_1999((class_368)new class_370(class_370.class_9037.field_47588, (class_2561)class_2561.method_43470((String)"Valuable Drop").method_27692(class_124.field_1065), (class_2561)class_2561.method_43470((String)(name + " at " + bx + ", " + by + ", " + bz))));
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        if (this.disconnectOnFind.ax() && !this.disconnected) {
            this.disconnected = true;
            try {
                this.mc.field_1724.field_3944.method_52781(new class_2661((class_2561)class_2561.method_43470((String)("Disconnected by Elytra Debug: " + name + " found."))));
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    @EventHandler
    public void jw(WorldRenderEvent var1) {
        if (this.mc.field_1687 == null || this.mc.field_1724 == null) {
            return;
        }
        KryptonColor c = this.color.hh();
        boolean tracer = false;
        try {
            tracer = this.tracers.ax() && RenderState.oeg != null;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        for (Object o : this.mc.field_1687.method_18112()) {
            double z2;
            double y;
            double x;
            class_1542 item;
            if (!(o instanceof class_1542) || !ElytraDebug.watched((item = (class_1542)o).method_6983())) continue;
            try {
                x = item.method_23317();
                y = item.method_23318();
                z2 = item.method_23321();
            }
            catch (Throwable ignored) {
                continue;
            }
            var1.xhi.vqo(x - 0.3, y - 0.1, z2 - 0.3, x + 0.3, y + 0.5, z2 + 0.3, c, c, EspStyle.mko, 0);
            if (!tracer) continue;
            try {
                var1.xhi.aen(RenderState.oeg.field_1352, RenderState.oeg.field_1351, RenderState.oeg.field_1350, x, y + 0.2, z2, c);
            }
            catch (Throwable throwable) {}
        }
    }
}

