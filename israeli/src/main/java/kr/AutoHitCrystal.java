/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_2246
 *  net.minecraft.class_2248
 *  net.minecraft.class_239
 *  net.minecraft.class_239$class_240
 *  net.minecraft.class_3489
 *  net.minecraft.class_3965
 */
package kr;

import kr.AttackEvent;
import kr.AutoCrystal;
import kr.BooleanSetting;
import kr.EventHandler;
import kr.InputUtil;
import kr.InventoryUtil;
import kr.ItemUseEvent;
import kr.KeybindSetting;
import kr.KryptonClient;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.WorldHelper;
import kr.WorldTickEvent;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_239;
import net.minecraft.class_3489;
import net.minecraft.class_3965;

public class AutoHitCrystal
extends Module {
    public KeybindSetting rd;
    public BooleanSetting qmx;
    public NumberSetting oht;
    public NumberSetting sar;
    public BooleanSetting jnq;
    public BooleanSetting sff;
    public BooleanSetting qux;
    public int blz;
    public int nm;
    public boolean at;
    public boolean zks;
    public boolean hji;

    public AutoHitCrystal() {
        super("Auto Hit Crystal", "Automatically hit-crystals for you", -1, ModuleCategory.COMBAT);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Auto Hit Crystal");
        String var2 = "Auto Hit Crystal";
        boolean var20 = false;
        StringBuilder var43 = new StringBuilder("Automatically hit-crystals for you");
        var10001 = false;
        var10002 = new StringBuilder("Activate Key");
        KeybindSetting var5 = new KeybindSetting("Activate Key", 1, false);
        boolean var24 = false;
        var43 = new StringBuilder("Key that does hit crystalling");
        this.rd = var5.cs("Key that does hit crystalling");
        var10001 = false;
        var10002 = new StringBuilder("Check Place");
        BooleanSetting var8 = new BooleanSetting("Check Place", false);
        boolean var28 = false;
        var43 = new StringBuilder("Checks if you can place the obsidian on that block");
        this.qmx = var8.aud("Checks if you can place the obsidian on that block");
        var10001 = false;
        var10002 = new StringBuilder("Switch Delay");
        this.oht = new NumberSetting("Switch Delay", 0.0, 20.0, 0.0, 1.0);
        var10001 = false;
        var10002 = new StringBuilder("Place Delay");
        this.sar = new NumberSetting("Place Delay", 0.0, 20.0, 0.0, 1.0);
        var10001 = false;
        var10002 = new StringBuilder("Work With Totem");
        this.jnq = new BooleanSetting("Work With Totem", false);
        var10001 = false;
        var10002 = new StringBuilder("Work With Crystal");
        this.sff = new BooleanSetting("Work With Crystal", false);
        var10001 = false;
        var10002 = new StringBuilder("Sword Swap");
        this.qux = new BooleanSetting("Sword Swap", true);
        this.blz = 0;
        this.nm = 0;
        this.addSettings(this.rd, this.qmx, this.oht, this.sar, this.jnq, this.sff, this.qux);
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
        int var5 = 971138781;
        if (this.mc.field_1755 == null) {
            var5 = -143973908;
            block24: while (true) {
                block0 : switch (var5 + 1949087815 - 1648173201 + 303085143 + 1796474427 - 1889128569 - 2022167249) {
                    case -1785426223: {
                        return;
                    }
                    case -1654795542: {
                        class_1799 var6;
                        if (!InputUtil.mc(this.rd.fh())) {
                            var5 = -657575031;
                            continue block24;
                        }
                        class_239 class_2392 = this.mc.field_1765;
                        if (class_2392 instanceof class_3965) {
                            class_3965 var2 = (class_3965)class_2392;
                            if (this.mc.field_1765.method_17783() == class_239.class_240.field_1332 && !this.at && !WorldHelper.ox(var2.method_17777()) && this.qmx.ax()) {
                                return;
                            }
                        }
                        var5 = !(var6 = this.mc.field_1724.method_6047()).method_31573(class_3489.field_42611) ? (this.jnq.ax() ? (!var6.method_31574(class_1802.field_8288) ? -77209727 : -721198567) : -77209727) : -721198567;
                        block25: while (true) {
                            switch ((var5 - 945639315 + 1639223340 + 2032573013 ^ 0x2DCBD498) - 1662369179 - 18254175) {
                                case -1999725960: {
                                    if (this.at) break;
                                    return;
                                }
                                case -165764443: {
                                    class_239 class_2393 = this.mc.field_1765;
                                    if (class_2393 instanceof class_3965) {
                                        class_3965 var7 = (class_3965)class_2393;
                                        if (!this.at && this.qux.ax() && this.mc.field_1765.method_17783() == class_239.class_240.field_1332) {
                                            class_2248 var10 = this.mc.field_1687.method_8320(var7.method_17777()).method_26204();
                                            var5 = var10 != class_2246.field_10540 && var10 != class_2246.field_9987 ? 869502886 : -1919819426;
                                            this.zks = switch (((var5 - 839073169 ^ 0x3355113C) - 345364372 + 1389215575 ^ 0x6C9C88C) + 345070462) {
                                                case -1962525218 -> false;
                                                default -> true;
                                            };
                                        }
                                    }
                                    var5 = -915986621;
                                    block26: while (true) {
                                        switch ((var5 ^ 0x4CCD7721) + 589401263 + 137592335 + 1141522167 - 1665906496 + 1596870449) {
                                            case -805079753: {
                                                AutoCrystal var9;
                                                if (!this.mc.field_1724.method_24518(class_1802.field_8301) || (var9 = (AutoCrystal)KryptonClient.euq.xp().is(AutoCrystal.class)).isEnabled()) break;
                                                var9.gd(null);
                                                break;
                                            }
                                            case -277094494: {
                                                break block0;
                                            }
                                            case -252956152: {
                                                this.at = true;
                                                if (!this.zks && (class_2393 = this.mc.field_1765) instanceof class_3965) {
                                                    class_3965 var8 = (class_3965)class_2393;
                                                    if (var8.method_17783() == class_239.class_240.field_1333) {
                                                        return;
                                                    }
                                                    var5 = -1471952571;
                                                    block27: while (true) {
                                                        switch ((var5 - 216308153 ^ 0x547EFF6C ^ 0x66CAB3E9 ^ 0x3F7A7066) - 609655307 + 813187194) {
                                                            case -2037931815: {
                                                                WorldHelper.cy(var8, true);
                                                                this.blz = this.sar.fzg();
                                                                this.zks = true;
                                                                break block27;
                                                            }
                                                            case -1565345314: {
                                                                if (!WorldHelper.zz(var8.method_17777(), class_2246.field_10540)) {
                                                                    if (WorldHelper.zz(var8.method_17777(), class_2246.field_23152) && WorldHelper.gor(var8.method_17777())) {
                                                                        return;
                                                                    }
                                                                    var5 = -32674290;
                                                                    continue block27;
                                                                }
                                                                var5 = -1261141099;
                                                                continue block27;
                                                            }
                                                            case -1237091410: {
                                                                this.zks = true;
                                                                break block27;
                                                            }
                                                            case -930565323: {
                                                                this.nm = this.oht.fzg();
                                                                InventoryUtil.vzb(class_1802.field_8281);
                                                                return;
                                                            }
                                                            default: {
                                                                if (!this.mc.field_1724.method_24518(class_1802.field_8281)) {
                                                                    if (this.nm > 0) {
                                                                        --this.nm;
                                                                        return;
                                                                    }
                                                                    var5 = -1098004002;
                                                                    continue block27;
                                                                }
                                                                var5 = 1867888351;
                                                                continue block27;
                                                            }
                                                            case 2078328884: {
                                                                if (!this.mc.field_1724.method_24518(class_1802.field_8281)) break block27;
                                                                if (this.blz > 0) {
                                                                    --this.blz;
                                                                    return;
                                                                }
                                                                var5 = -2070912958;
                                                                continue block27;
                                                            }
                                                        }
                                                        break;
                                                    }
                                                }
                                                var5 = 1582934641;
                                                continue block26;
                                            }
                                            default: {
                                                this.hji = InventoryUtil.vzb(class_1802.field_8301);
                                                this.nm = this.oht.fzg();
                                                return;
                                            }
                                            case 2111225590: {
                                                if (!this.zks) break;
                                                if (!this.mc.field_1724.method_24518(class_1802.field_8301) && !this.hji) {
                                                    if (this.nm > 0) {
                                                        --this.nm;
                                                        return;
                                                    }
                                                    var5 = -1376191443;
                                                    continue block26;
                                                }
                                                var5 = 671933616;
                                                continue block26;
                                            }
                                        }
                                        var5 = -923497763;
                                    }
                                }
                                default: {
                                    if (!this.sff.ax()) {
                                        var5 = 515070716;
                                        continue block25;
                                    }
                                    if (var6.method_31574(class_1802.field_8301)) break;
                                    var5 = 515070716;
                                    continue block25;
                                }
                            }
                            var5 = -721198567;
                        }
                    }
                    default: {
                        this.vw();
                    }
                }
                var5 = -274604589;
            }
        }
    }

    @EventHandler
    public void lrl(ItemUseEvent var1) {
        int var3 = 988999641;
        if (this.at) {
            class_1799 var2 = this.mc.field_1724.method_6047();
            var3 = !var2.method_31574(class_1802.field_8301) ? (var2.method_31574(class_1802.field_8281) ? -406602885 : -15398798) : -406602885;
            while (true) {
                switch ((var3 ^ 0x1D0496F9) + 1191465538 + 841034063 + 1994622066 ^ 0x79FA4272 ^ 0x23687BEC) {
                    default: {
                        return;
                    }
                    case -1337846757: 
                }
                if (!InputUtil.mc(this.rd.fh())) {
                    var1.li();
                }
                var3 = -15398798;
            }
        }
    }

    public void vw() {
        this.blz = this.sar.fzg();
        this.nm = this.oht.fzg();
        this.at = false;
        this.zks = false;
        this.hji = false;
    }

    @EventHandler
    public void dws(AttackEvent var1) {
        int var2 = 1253405026;
        if (this.at) {
            var2 = 2045277791;
            while (true) {
                switch ((var2 ^ 0x8B9E439 ^ 0x332BE9C8) + 1194025939 - 1536876337 + 1129852543 ^ 0x8671808) {
                    default: {
                        return;
                    }
                    case 2030319303: 
                }
                if (this.mc.field_1724.method_6047().method_31574(class_1802.field_8301) && !InputUtil.mc(this.rd.fh())) {
                    var1.li();
                }
                var2 = 1704431920;
            }
        }
    }
}

