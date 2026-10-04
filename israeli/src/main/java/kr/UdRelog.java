/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2596
 *  net.minecraft.class_7439
 */
package kr;

import kr.EventHandler;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.PacketReceiveEvent;
import kr.WorldTickEvent;
import net.minecraft.class_2596;
import net.minecraft.class_7439;

public class UdRelog
extends Module {
    private static final int HOME_DELAY_TICKS = 5;
    private static final int RTP_DELAY_TICKS = 10;
    private static final double RTP_DONE_MOVE_SQ = 64.0;
    private static final int RTP_TIMEOUT_TICKS = 600;
    public NumberSetting triggerY = new NumberSetting("Trigger Y", -64.0, -2.0, -2.0, 1.0);
    public NumberSetting homeSlot = new NumberSetting("Home Slot", 1.0, 3.0, 1.0, 1.0);
    public NumberSetting redoDelay = new NumberSetting("Redo Delay (s)", 1.0, 60.0, 10.0, 1.0);
    private int step = 0;
    private int delayTicks;
    private int cooldownTicks;
    private int rtpWaitTicks;
    private double rtpOriginX;
    private double rtpOriginY;
    private double rtpOriginZ;
    private boolean rtpFinished;

    public UdRelog() {
        super("UD Relog", "Underground relog sequence: sets home, rtp's away and back to lose trackers", -1, ModuleCategory.BASEFINDING);
        this.addSettings(this.triggerY, this.homeSlot, this.redoDelay);
    }

    @Override
    public void onEnable() {
        super.onEnable();
        this.resetState();
    }

    @Override
    public void onDisable() {
        super.onDisable();
        this.resetState();
    }

    private void resetState() {
        this.step = 0;
        this.delayTicks = 0;
        this.cooldownTicks = 0;
        this.rtpWaitTicks = 0;
        this.rtpFinished = false;
    }

    @EventHandler
    public void gd(WorldTickEvent var1) {
        if (this.mc.field_1724 == null || this.mc.field_1687 == null) {
            return;
        }
        if (this.cooldownTicks > 0) {
            --this.cooldownTicks;
            return;
        }
        switch (this.step) {
            case 0: {
                if (!(this.mc.field_1724.method_23318() <= (double)this.triggerY.ati())) break;
                this.sendCommand("delhome " + (int)this.homeSlot.ati());
                this.delayTicks = 5;
                this.step = 1;
                break;
            }
            case 1: {
                if (!this.tickDelayDone()) break;
                this.sendCommand("sethome " + (int)this.homeSlot.ati());
                this.delayTicks = 10;
                this.step = 2;
                break;
            }
            case 2: {
                if (!this.tickDelayDone()) break;
                this.sendCommand("rtp");
                this.rtpOriginX = this.mc.field_1724.method_23317();
                this.rtpOriginY = this.mc.field_1724.method_23318();
                this.rtpOriginZ = this.mc.field_1724.method_23321();
                this.rtpWaitTicks = 0;
                this.rtpFinished = false;
                this.step = 3;
                break;
            }
            case 3: {
                ++this.rtpWaitTicks;
                if (!this.rtpFinished && !this.rtpMoved() && this.rtpWaitTicks < 600) break;
                this.delayTicks = 5;
                this.step = 4;
                break;
            }
            case 4: {
                if (!this.tickDelayDone()) break;
                this.sendCommand("home " + (int)this.homeSlot.ati());
                this.cooldownTicks = (int)this.redoDelay.ati() * 20;
                this.step = 0;
            }
        }
    }

    @EventHandler
    public void wy(PacketReceiveEvent var1) {
        class_7439 pkt;
        String low;
        class_2596 class_25962;
        if (this.step == 3 && (class_25962 = var1.emx) instanceof class_7439 && ((low = (pkt = (class_7439)class_25962).comp_763().getString().toLowerCase()).contains("random location") || low.contains("teleported") || low.contains("teleport"))) {
            this.rtpFinished = true;
        }
    }

    private boolean rtpMoved() {
        double dz;
        double dy;
        double dx = this.mc.field_1724.method_23317() - this.rtpOriginX;
        return dx * dx + (dy = this.mc.field_1724.method_23318() - this.rtpOriginY) * dy + (dz = this.mc.field_1724.method_23321() - this.rtpOriginZ) * dz >= 64.0;
    }

    private boolean tickDelayDone() {
        if (this.delayTicks > 0) {
            --this.delayTicks;
            return false;
        }
        return true;
    }

    private void sendCommand(String command) {
        if (this.mc.field_1724 != null && this.mc.field_1724.field_3944 != null) {
            this.mc.field_1724.field_3944.method_45730(command);
        }
    }
}

