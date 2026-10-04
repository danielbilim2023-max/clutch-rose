/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.krypton.diddy.mixin;

import dev.krypton.diddy.DiddyEntrypoint;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets={"kr/NumberSetting", "kr/BlockColorSetting", "kr/MultiSelectSetting", "kr/StringListSetting", "kr/BooleanSetting", "kr/KeybindSetting", "kr/StringSetting", "kr/BlockSetSetting", "kr/ItemSetting", "kr/BlockEntrySetSetting", "kr/EnumSetting", "kr/MacroListSetting", "kr/BoundsSetting", "kr/ColorSetting", "kr/RangeSetting", "kr/EntityColorSetting"}, priority=2000)
public abstract class SettingSaveMixin {
    @Inject(method={"l"}, at={@At(value="TAIL")}, require=0)
    private void krypton$saveConfigAfterSettingChanged(CallbackInfo var1) {
        DiddyEntrypoint.saveConfig();
    }
}

