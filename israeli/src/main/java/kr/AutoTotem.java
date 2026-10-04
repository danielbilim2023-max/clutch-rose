/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1657
 *  net.minecraft.class_1661
 *  net.minecraft.class_1713
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 */
package kr;

import kr.AutoTotemMode;
import kr.EnumSetting;
import kr.EventHandler;
import kr.KryptonClient;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.RtpBaseFinder;
import kr.TotemPopEvent;
import kr.TunnelBaseFinder;
import kr.WorldTickEvent;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1713;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;

public class AutoTotem
extends Module {
    public EnumSetting jw;
    public NumberSetting wb;
    public int dk;
    public boolean mux;

    public AutoTotem() {
        super("Auto Totem", "Automatically holds totem in your off hand", -1, ModuleCategory.COMBAT);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Auto Totem");
        String var2 = "Auto Totem";
        boolean var8 = false;
        StringBuilder var20 = new StringBuilder("Automatically holds totem in your off hand");
        var10001 = false;
        var10002 = new StringBuilder("Mode");
        this.jw = new EnumSetting<AutoTotemMode>("Mode", AutoTotemMode.sg, AutoTotemMode.class);
        var10001 = false;
        var10002 = new StringBuilder("Delay");
        this.wb = new NumberSetting("Delay", 0.0, 5.0, 1.0, 1.0);
        this.addSettings(this.jw, this.wb);
    }

    public static int yio(int var0) {
        return var0 < 9 ? 36 + var0 : var0;
    }

    @Override
    public void onEnable() {
        super.onEnable();
    }

    @Override
    public void onDisable() {
        super.onDisable();
        this.mux = false;
        this.dk = 0;
    }

    @EventHandler
    public void irs(TotemPopEvent var1) {
        int var2 = 387577469;
        if (this.jw.zke(AutoTotemMode.cp)) {
            var2 = -922387913;
            block3: while (true) {
                switch (((var2 ^ 0x3BD46F69 ^ 0xBE03E6) - 684922831 ^ 0x6DAF44CA) + 1382442241 ^ 0x224618FE) {
                    case -723712038: {
                        if (this.mc.field_1724 == null) {
                            return;
                        }
                        var2 = -1685300475;
                        continue block3;
                    }
                }
                break;
            }
            this.mux = true;
            this.dk = this.wb.fzg();
            return;
        }
    }

    @EventHandler
    public void gd(WorldTickEvent var1) {
        TunnelBaseFinder var3;
        RtpBaseFinder var2;
        int var7 = -943964530;
        if (!(this.mc.field_1724 == null || (var2 = (RtpBaseFinder)KryptonClient.euq.bs.is(RtpBaseFinder.class)).isEnabled() && var2.nr() || (var3 = (TunnelBaseFinder)KryptonClient.euq.bs.is(TunnelBaseFinder.class)).isEnabled() && var3.nr())) {
            var7 = 524921585;
            block8: while (true) {
                switch ((var7 - 486438663 - 1279307656 - 1321633477 ^ 0x3E91FC4F) - 625738835 + 2026908216) {
                    case -1493348949: {
                        class_1661 var8 = this.mc.field_1724.method_31548();
                        class_1799 var5 = var8.method_5438(40);
                        if (var5.method_7909() == class_1802.field_8288) {
                            this.dk = this.wb.fzg();
                            return;
                        }
                        var7 = 693495033;
                        while (true) {
                            switch (var7 + 533487156 + 1636712290 - 1037671349 + 765187068 + 24259781 - 1364081519) {
                                case 682735529: {
                                    int var6 = this.pds(class_1802.field_8288);
                                    if (var6 == -1) {
                                        return;
                                    }
                                    this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, AutoTotem.yio(var6), 40, class_1713.field_7791, (class_1657)this.mc.field_1724);
                                    this.mc.field_1724.method_7346();
                                    this.dk = this.wb.fzg();
                                    return;
                                }
                            }
                            if (this.dk > 0) {
                                --this.dk;
                                return;
                            }
                            var7 = 124842102;
                        }
                    }
                    case -1386862665: {
                        if (this.jw.zke(AutoTotemMode.cp)) {
                            if (!this.mux) {
                                return;
                            }
                            var7 = 1931781284;
                            continue block8;
                        }
                        var7 = 636389597;
                        continue block8;
                    }
                    case -653053692: {
                        if (this.dk > 0) {
                            --this.dk;
                            return;
                        }
                        var7 = -1885259097;
                        continue block8;
                    }
                }
                break;
            }
            this.mux = false;
            int var4 = this.pds(class_1802.field_8288);
            if (var4 == -1) {
                return;
            }
            this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, AutoTotem.yio(var4), 40, class_1713.field_7791, (class_1657)this.mc.field_1724);
            this.mc.field_1724.method_7346();
            return;
        }
    }

    public int pds(class_1792 var1) {
        int var4 = 990945765;
        if (this.mc.field_1724 == null) {
            return -1;
        }
        class_1661 var2 = this.mc.field_1724.method_31548();
        int var3 = 0;
        block4: while (true) {
            var4 = 1112187647;
            block5: while (true) {
                switch ((var4 + 521717627 ^ 0x3C2A57E5) - 886815989 + 444254884 + 1785364181 ^ 0x3AADFE55) {
                    case -1744882570: {
                        if (var3 < 36) {
                            if (var2.method_5438(var3).method_31574(var1)) {
                                return var3;
                            }
                            var4 = 1478802795;
                            continue block5;
                        }
                        var4 = 89275785;
                        continue block5;
                    }
                    case -1584619054: {
                        ++var3;
                        continue block4;
                    }
                }
                break;
            }
            break;
        }
        return -1;
    }
}

