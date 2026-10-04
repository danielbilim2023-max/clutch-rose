/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1268
 *  net.minecraft.class_1297
 *  net.minecraft.class_1657
 *  net.minecraft.class_1743
 */
package kr;

import java.util.Objects;
import kr.BooleanSetting;
import kr.EnumSetting;
import kr.EventHandler;
import kr.InputUtil;
import kr.InventoryUtil;
import kr.KeybindSetting;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.ShieldMode;
import kr.WorldHelper;
import kr.WorldTickEvent;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1743;

public class ShieldBreaker
extends Module {
    public EnumSetting jw;
    public KeybindSetting rd;
    public BooleanSetting ks;
    public NumberSetting oe;
    public int nm;
    public int fd;
    public boolean cpy;

    public ShieldBreaker() {
        super("Shield Breaker", "Automatically breaks opponents shield", -1, ModuleCategory.COMBAT);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Shield Breaker");
        String var2 = "Shield Breaker";
        boolean var14 = false;
        StringBuilder var32 = new StringBuilder("Automatically breaks opponents shield");
        var10001 = false;
        var10002 = new StringBuilder("Mode");
        this.jw = new EnumSetting<ShieldMode>("Mode", ShieldMode.ekp, ShieldMode.class);
        var10001 = false;
        var10002 = new StringBuilder("Activate Key");
        this.rd = new KeybindSetting("Activate Key", -1, false);
        var10001 = false;
        var10002 = new StringBuilder("Switch Back");
        BooleanSetting var9 = new BooleanSetting("Switch Back", true);
        boolean var22 = false;
        var32 = new StringBuilder("Switches back to the slot");
        this.ks = var9.aud("Switches back to the slot");
        var10001 = false;
        var10002 = new StringBuilder("Switch Delay");
        this.oe = new NumberSetting("Switch Delay", 0.0, 3.0, 0.0, 1.0);
        this.fd = -1;
        this.cpy = false;
        this.rd.visible(() -> this.jw.zke(ShieldMode.kcl));
        NumberSetting var10000 = this.oe;
        BooleanSetting var12 = this.ks;
        Objects.requireNonNull(var12);
        var10000.visible(var12::ax);
        this.addSettings(this.jw, this.rd, this.ks, this.oe);
    }

    @Override
    public void onEnable() {
        super.onEnable();
        this.vw();
    }

    @Override
    public void onDisable() {
        super.onDisable();
        this.vw();
    }

    @EventHandler
    public void gd(WorldTickEvent var1) {
        int var5 = 940902145;
        if (!this.cpy || !this.ks.ax()) {
            boolean var2 = false;
            if (this.jw.ew() == ShieldMode.ekp) {
                var2 = true;
            } else if (this.jw.ew() == ShieldMode.kcl) {
                var2 = InputUtil.mc(this.rd.fh());
            }
            var5 = 894783803;
            block10: while (true) {
                class_1297 class_12972;
                switch (var5 + 116049183 - 1864746471 + 878226462 + 2140868763 + 648750608 ^ 0x7361F8A5) {
                    default: {
                        if (!var2) {
                            return;
                        }
                        var5 = -438615618;
                        continue block10;
                    }
                    case 405835338: {
                        return;
                    }
                    case 727636762: 
                }
                if (this.mc.field_1692 != null && (class_12972 = this.mc.field_1692) instanceof class_1657) {
                    class_1657 var3 = (class_1657)class_12972;
                    var5 = -655469536;
                    block11: while (true) {
                        switch ((var5 - 807927160 ^ 0x28AA09D3 ^ 0x75C4205F) + 277686623 + 1932590075 ^ 0x4D2B6835) {
                            case -1288290483: {
                                if (this.ks.ax() && this.fd == -1) {
                                    this.fd = this.mc.field_1724.method_31548().method_67532();
                                }
                                var5 = -1807250605;
                                continue block11;
                            }
                            case -1236010754: {
                                return;
                            }
                            default: {
                                return;
                            }
                            case -268131964: {
                                if (InventoryUtil.qzk(var0 -> var0 instanceof class_1743)) {
                                    this.mc.field_1761.method_2918((class_1657)this.mc.field_1724, this.mc.field_1692);
                                    this.mc.field_1724.method_6104(class_1268.field_5808);
                                    if (this.ks.ax() && this.fd != -1) {
                                        this.cpy = true;
                                        this.nm = 0;
                                    }
                                }
                                var5 = -2059748405;
                                continue block11;
                            }
                            case 877513803: 
                        }
                        if (var3.method_6039() && !WorldHelper.pz(var3)) {
                            var5 = 1465456906;
                            continue;
                        }
                        var5 = 1526481013;
                    }
                }
                var5 = -118647570;
            }
        }
        this.st();
    }

    public void st() {
        int var1 = 822069842;
        if (this.nm < this.oe.fzg()) {
            ++this.nm;
        } else {
            var1 = 1081319230;
            while (true) {
                switch ((var1 + 1205888586 ^ 0x62EFB66D ^ 0x2777F342) + 487054801 + 1516487631 ^ 0x2572A599) {
                    case -1332374959: {
                        this.vw();
                        return;
                    }
                }
                if (this.fd != -1) {
                    InventoryUtil.vtj(this.fd);
                }
                var1 = 335768765;
            }
        }
    }

    public void vw() {
        this.fd = -1;
        this.nm = 0;
        this.cpy = false;
    }
}

