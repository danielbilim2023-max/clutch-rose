/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_634
 */
package kr;

import kr.EnumSetting;
import kr.EventHandler;
import kr.Module;
import kr.ModuleCategory;
import kr.RangeSetting;
import kr.StringSetting;
import kr.TpaMode;
import kr.WorldTickEvent;
import net.minecraft.class_634;

public class AutoTpa
extends Module {
    public RangeSetting jhr;
    public EnumSetting ikg;
    public StringSetting euj;
    public int hb;

    public AutoTpa() {
        super("Auto Tpa", "Module that helps you teleport streamers to you", -1, ModuleCategory.MISC);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Auto Tpa");
        String var2 = "Auto Tpa";
        boolean var11 = false;
        StringBuilder var25 = new StringBuilder("Module that helps you teleport streamers to you");
        var10001 = false;
        var10002 = new StringBuilder("Delay");
        this.jhr = new RangeSetting("Delay", 1.0, 80.0, 1.0, 10.0, 30.0);
        var10001 = false;
        var10002 = new StringBuilder("Mode");
        this.ikg = new EnumSetting<TpaMode>("Mode", TpaMode.ldd, TpaMode.class);
        var10001 = false;
        var10002 = new StringBuilder("Player");
        String var9 = "Player";
        boolean var19 = false;
        var25 = new StringBuilder("DrDonutt");
        this.euj = new StringSetting(var9, "DrDonutt");
        this.addSettings(this.ikg, this.jhr, this.euj);
    }

    @Override
    public void onEnable() {
        super.onEnable();
    }

    @Override
    public void onDisable() {
        super.onDisable();
    }

    @EventHandler
    public void gd(WorldTickEvent var1) {
        int var4 = -1033877664;
        if (this.hb > 0) {
            --this.hb;
        } else {
            StringBuilder var7;
            StringBuilder var10002;
            int var10001;
            class_634 var10000 = this.mc.method_1562();
            if (this.ikg.ew().equals(TpaMode.fyb)) {
                var10001 = 0;
                var10002 = new StringBuilder("\u7101\u6d01\u5e01\u1d01");
                var4 = 1686967283;
            } else {
                var10001 = 0;
                var10002 = new StringBuilder("\u40c5\u00c5\u10c4\u80c4\u50c4\u20c5\u50c4\u00c8");
                var4 = -1317982508;
            }
            block6: while (true) {
                switch (((var4 ^ 0x1707AFDE) + 105110850 + 619671258 ^ 0x2AC5ABEF) + 1272630624 ^ 0x1A428C5F) {
                    case 437583193: {
                        var7 = var10002;
                        if (var10001 >= 4) {
                            var4 = -839527928;
                            break block6;
                        }
                        int var17 = var10002.charAt(var10001);
                        int var31 = (var17 & 0xFFC0) >> 6;
                        int var18 = (var17 & 0xFFC0) >> 6 | var17 << 10;
                        int var32 = (((var17 & 0xFFC0) >> 6 | var17 << 10) & 0xFFF0) >> 4;
                        var17 = ((var31 | var17 << 10) & 0xFFF0) >> 4 | ((var17 & 0xFFC0) >> 6 | var17 << 10) << 12;
                        var31 = ((var32 | var18 << 12) & 0x8000) >> 15;
                        int var20 = ((var32 | var18 << 12) & 0x8000) >> 15 | var17 << 1;
                        int var34 = ((((var32 | var18 << 12) & 0x8000) >> 15 | var17 << 1) & 0x8000) >> 15;
                        char var21 = (char)((((var31 | var17 << 1) & 0x8000) >> 15 | (((var32 | var18 << 12) & 0x8000) >> 15 | var17 << 1) << 1) - 253);
                        var10002.setCharAt(var10001, (char)((var34 | var20 << 1) - 253));
                        ++var10001;
                        var4 = 1686967283;
                        continue block6;
                    }
                    default: {
                        var7 = var10002;
                        if (var10001 >= 8) {
                            var4 = 956558124;
                            break block6;
                        }
                        int var11 = var10002.charAt(var10001) + 14;
                        char var14 = (char)(((((((var11 & 0) >> 16 | var11 << 0) ^ 0xD4) & 0xFC00) >> 10 | (((var11 & 0) >> 16 | var11 << 0) ^ 0xD4) << 6) & 0xFFFC) >> 2 | (((((var11 & 0) >> 16 | var11 << 0) ^ 0xD4) & 0xFC00) >> 10 | (((var11 & 0) >> 16 | var11 << 0) ^ 0xD4) << 6) << 14);
                        var10002.setCharAt(var10001, (char)(((((((var11 & 0) >> 16 | var11 << 0) ^ 0xD4) & 0xFC00) >> 10 | (((var11 & 0) >> 16 | var11 << 0) ^ 0xD4) << 6) & 0xFFFC) >> 2 | (((((var11 & 0) >> 16 | var11 << 0) ^ 0xD4) & 0xFC00) >> 10 | (((var11 & 0) >> 16 | var11 << 0) ^ 0xD4) << 6) << 14));
                        ++var10001;
                        var4 = -1317982508;
                        continue block6;
                    }
                }
                break;
            }
            String var8 = switch (var4 - 1234564347 - 113023325 ^ 0x58681779 ^ 0x424D7A98 ^ 0x42672A99 ^ 0x72A782A5) {
                case -1034643191 -> var7.toString();
                default -> var7.toString();
            };
            String var3 = this.euj.kk();
            String var2 = var8;
            var10000.method_45730(var2 + var3);
            this.hb = this.jhr.rd();
        }
    }
}

