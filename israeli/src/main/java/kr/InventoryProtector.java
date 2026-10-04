/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1747
 *  net.minecraft.class_1799
 *  net.minecraft.class_310
 *  net.minecraft.class_437
 *  net.minecraft.class_465
 */
package kr;

import kr.BooleanSetting;
import kr.KryptonClient;
import kr.Module;
import kr.ModuleCategory;
import net.minecraft.class_1747;
import net.minecraft.class_1799;
import net.minecraft.class_310;
import net.minecraft.class_437;
import net.minecraft.class_465;

public class InventoryProtector
extends Module {
    public BooleanSetting hideHotbar = new BooleanSetting("Hide Hotbar", true);
    public BooleanSetting hideInventory = new BooleanSetting("Hide Inventory", true);
    public BooleanSetting hideAll = new BooleanSetting("Hide All Items", false);
    public static boolean hotbarActive = false;

    public InventoryProtector() {
        super("Inventory Protector", "Hides blocks in your inventory and hotbar (still usable)", -1, ModuleCategory.MISC);
        this.addSettings(this.hideHotbar, this.hideInventory, this.hideAll);
    }

    public static boolean shouldHide(class_1799 stack) {
        if (stack == null || stack.method_7960()) {
            return false;
        }
        return stack.method_7909() instanceof class_1747;
    }

    public static boolean hideStack(class_1799 stack) {
        if (stack == null || stack.method_7960()) {
            return false;
        }
        try {
            InventoryProtector mod;
            Module m = KryptonClient.euq.xp().is(InventoryProtector.class);
            if (!(m instanceof InventoryProtector) || !(mod = (InventoryProtector)m).isEnabled()) {
                return false;
            }
            if (mod.hideAll != null && mod.hideAll.ax()) {
                return true;
            }
        }
        catch (Throwable ignored) {
            return false;
        }
        return InventoryProtector.shouldHide(stack);
    }

    public static boolean isCursorStack(class_1799 stack) {
        if (stack == null || stack.method_7960()) {
            return false;
        }
        try {
            class_310 mc = class_310.method_1551();
            class_437 class_4372 = mc.field_1755;
            if (class_4372 instanceof class_465) {
                class_465 hs2 = (class_465)class_4372;
                return hs2.method_17577().method_34255() == stack;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return false;
    }

    public static boolean active() {
        try {
            InventoryProtector mod;
            Module m = KryptonClient.euq.xp().is(InventoryProtector.class);
            return m instanceof InventoryProtector && (mod = (InventoryProtector)m).isEnabled();
        }
        catch (Throwable ignored) {
            return false;
        }
    }
}

