/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 *  net.minecraft.class_1690
 *  net.minecraft.class_243
 *  net.minecraft.class_2561
 *  org.lwjgl.glfw.GLFW
 */
package kr;

import kr.BooleanSetting;
import kr.EventHandler;
import kr.KeybindSetting;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.PlayerTickEvent;
import net.minecraft.class_1297;
import net.minecraft.class_1690;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import org.lwjgl.glfw.GLFW;

public class BoatFly
extends Module {
    public NumberSetting horizontalSpeed = new NumberSetting("Horizontal Speed", 0.0, 100.0, 15.0, 1.0);
    public NumberSetting verticalSpeed = new NumberSetting("Vertical Speed", 0.0, 50.0, 12.0, 1.0);
    public BooleanSetting continuousDescend = new BooleanSetting("Continuous Descend", true);
    public KeybindSetting descendKey = new KeybindSetting("Descend Key", 86, true);
    public BooleanSetting lockBoatYaw = new BooleanSetting("Lock Boat Yaw", true);
    private class_1297 phasedEntity;
    private boolean warnedPassenger;
    private boolean descending;
    private int lastDescendKey = -1;

    public BoatFly() {
        super("BoatFly", "Fly boats through blocks", -1, ModuleCategory.MOVEMENT);
        this.addSettings(this.horizontalSpeed, this.verticalSpeed, this.continuousDescend, this.descendKey, this.lockBoatYaw);
    }

    @Override
    public void onEnable() {
        super.onEnable();
        this.phasedEntity = null;
        this.warnedPassenger = false;
        this.descending = false;
        this.lastDescendKey = -1;
        if (this.mc.field_1724 != null) {
            this.mc.field_1724.method_7353(class_2561.method_30163((String)"Phase controls: WASD to move, Space up, tap V to toggle continuous down."), false);
        }
    }

    @Override
    public void onDisable() {
        super.onDisable();
        this.descending = false;
        this.restoreNoClip();
        if (this.mc.field_1724 != null) {
            this.mc.field_1724.field_6017 = 0.0;
            class_1297 vehicle = this.mc.field_1724.method_5854();
            if (vehicle != null) {
                vehicle.field_5960 = false;
            }
        }
    }

    @EventHandler
    public void gd(PlayerTickEvent var1) {
        if (this.mc.field_1724 == null || this.mc.field_1687 == null) {
            return;
        }
        this.pollDescendKey();
        class_1297 target = this.getTarget();
        if (target == null) {
            this.restoreNoClip();
            if (!this.warnedPassenger && this.mc.field_1724 != null) {
                this.warnedPassenger = true;
                this.mc.field_1724.method_7353(class_2561.method_30163((String)"You must control the vehicle you are riding to phase it."), false);
            }
            return;
        }
        this.warnedPassenger = false;
        if (target != this.phasedEntity) {
            this.restoreNoClip();
            this.phasedEntity = target;
        }
        target.field_5960 = true;
        if (target instanceof class_1690 && this.lockBoatYaw.ax()) {
            target.method_36456(this.mc.field_1724.method_36454());
        }
        target.method_18799(this.getPhaseVelocity());
        this.mc.field_1724.field_6017 = 0.0;
    }

    private void pollDescendKey() {
        int code = 86;
        try {
            code = this.descendKey.fh();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        boolean pressed = false;
        try {
            long handle = this.mc.method_22683().method_4490();
            pressed = GLFW.glfwGetKey((long)handle, (int)code) == 1;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (pressed && this.lastDescendKey != code && this.continuousDescend.ax()) {
            boolean bl = this.descending = !this.descending;
            if (this.mc.field_1724 != null) {
                this.mc.field_1724.method_7353(class_2561.method_30163((String)(this.descending ? "Continuous descent started." : "Continuous descent stopped.")), false);
            }
        }
        this.lastDescendKey = !pressed ? -1 : code;
        if (this.mc.field_1690.field_1903.method_1434()) {
            this.descending = false;
        }
    }

    private class_243 getPhaseVelocity() {
        double forward = 0.0;
        double strafe = 0.0;
        try {
            if (this.mc.field_1690.field_1894.method_1434()) {
                forward += 1.0;
            }
            if (this.mc.field_1690.field_1881.method_1434()) {
                forward -= 1.0;
            }
            if (this.mc.field_1690.field_1849.method_1434()) {
                strafe += 1.0;
            }
            if (this.mc.field_1690.field_1913.method_1434()) {
                strafe -= 1.0;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        double len = Math.sqrt(forward * forward + strafe * strafe);
        if (len > 0.0) {
            forward /= len;
            strafe /= len;
        }
        double speed = (double)this.horizontalSpeed.ati() / 20.0;
        double yaw = Math.toRadians(this.mc.field_1724.method_36454());
        double sin = Math.sin(yaw);
        double cos = Math.cos(yaw);
        double x = (strafe * cos - forward * sin) * speed;
        double z2 = (forward * cos + strafe * sin) * speed;
        double vertical = 0.0;
        double vspeed = (double)this.verticalSpeed.ati() / 20.0;
        boolean descendHeld = false;
        try {
            int code = this.descendKey.fh();
            descendHeld = GLFW.glfwGetKey((long)this.mc.method_22683().method_4490(), (int)code) == 1;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            if (this.mc.field_1690.field_1903.method_1434()) {
                vertical += vspeed;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (descendHeld || this.continuousDescend.ax() && this.descending) {
            vertical -= vspeed;
        }
        return new class_243(x, vertical, z2);
    }

    private class_1297 getTarget() {
        class_1690 boat;
        if (this.mc.field_1724 == null || this.mc.field_1687 == null) {
            return null;
        }
        class_1297 vehicle = this.mc.field_1724.method_5854();
        if (vehicle == null) {
            return this.mc.field_1724;
        }
        if (vehicle instanceof class_1690 && (boat = (class_1690)vehicle).method_31483() == this.mc.field_1724) {
            return boat;
        }
        return null;
    }

    private void restoreNoClip() {
        if (this.phasedEntity != null) {
            try {
                this.phasedEntity.field_5960 = false;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            this.phasedEntity = null;
        }
    }
}

