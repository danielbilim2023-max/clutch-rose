/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.ModuleButton;
import kr.Setting;
import kr.SettingWidget;

@FunctionalInterface
public interface WidgetFactory {
    public SettingWidget create(ModuleButton var1, Setting var2, int var3);
}

