/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_310
 */
package kr;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.BiConsumer;
import kr.ModuleCategory;
import kr.Setting;
import net.minecraft.class_310;

public abstract class Module {
    public List settings = new ArrayList();
    public List toggleListeners = new ArrayList();
    public String name;
    public String description;
    public ModuleCategory category;
    public class_310 mc = class_310.method_1551();
    public boolean enabled;
    public int keybind;

    public Module(String var1, String var2, int var3, ModuleCategory var4) {
        this.name = var1;
        this.description = var2;
        this.enabled = false;
        this.keybind = var3;
        this.category = var4;
    }

    public void toggle() {
        this.setEnabled(!this.enabled);
    }

    public String getName() {
        return this.name;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public void setEnabled(boolean var1) {
        int var4 = -1657481282;
        if (this.enabled != var1) {
            this.enabled = var1;
            if (var1) {
                this.onEnable();
                var4 = 1469510632;
            } else {
                var4 = -63920748;
            }
        } else {
            var4 = -266666566;
        }
        block4: while (true) {
            switch ((var4 + 210003338 + 1596537107 ^ 0xCDFDFE8) + 649701487 + 380046219 + 801228021) {
                default: {
                    return;
                }
                case -668724024: {
                    this.onDisable();
                    var4 = 1469510632;
                    continue block4;
                }
                case 1019070044: 
            }
            for (BiConsumer var3 : this.toggleListeners) {
                var3.accept(this, var1);
            }
            var4 = -266666566;
        }
    }

    public String getDescription() {
        return this.description;
    }

    public int getKeybind() {
        return this.keybind;
    }

    public void setKeybind(int var1) {
        this.keybind = var1;
    }

    public ModuleCategory getCategory() {
        return this.category;
    }

    public List getSettings() {
        return this.settings;
    }

    public void onEnable() {
    }

    public void onDisable() {
    }

    public void addSetting(Setting var1) {
        this.settings.add(var1);
    }

    public void addSettings(Setting ... var1) {
        this.settings.addAll(Arrays.asList(var1));
    }

    public void setEnabledSilent(boolean var1) {
        this.enabled = var1;
    }

    public void onToggle(BiConsumer var1) {
        this.toggleListeners.add(var1);
    }
}

