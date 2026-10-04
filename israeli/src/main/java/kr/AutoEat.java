/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1792
 *  net.minecraft.class_4174
 *  net.minecraft.class_9334
 */
package kr;

import dev.krypton.mixin.MinecraftClientAccessor;
import kr.EventHandler;
import kr.InventoryUtil;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.WorldTickEvent;
import net.minecraft.class_1792;
import net.minecraft.class_4174;
import net.minecraft.class_9334;

public class AutoEat
extends Module {
    public static int ncr = 60;
    public static int vlp = 10;
    public NumberSetting nab;
    public NumberSetting lzs;
    public boolean sjy;
    public int dtk;
    public int lsz;
    public int wna;
    public int dl;

    public AutoEat() {
        super("Auto Eat", " It detects whenever the hungerbar/health falls a certain threshold, selects food in your hotbar, and starts eating.", -1, ModuleCategory.MISC);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Auto Eat");
        String var2 = "Auto Eat";
        boolean var8 = false;
        StringBuilder var19 = new StringBuilder(" It detects whenever the hungerbar/health falls a certain threshold, selects food in your hotbar, and starts eating.");
        var10001 = false;
        var10002 = new StringBuilder("Health Threshold");
        this.nab = new NumberSetting("Health Threshold", 0.0, 19.0, 17.0, 1.0);
        var10001 = false;
        var10002 = new StringBuilder("Hunger Threshold");
        this.lzs = new NumberSetting("Hunger Threshold", 0.0, 19.0, 19.0, 1.0);
        this.addSettings(this.nab, this.lzs);
    }

    @Override
    public void onEnable() {
        super.onEnable();
    }

    @Override
    public void onDisable() {
        super.onDisable();
        this.wna = 0;
        this.dl = 0;
    }

    @EventHandler
    public void gd(WorldTickEvent var1) {
        int var3 = 824658416;
        if (this.dl > 0) {
            --this.dl;
        } else {
            var3 = 779677773;
            block7: while (true) {
                switch ((var3 + 1815539031 + 1379792253 ^ 0x34A6F129 ^ 0x50C4EC6) + 928156614 + 695754915) {
                    case 1041389879: {
                        if (this.sjy) {
                            ++this.wna;
                            if (this.wna >= 60) {
                                this.kvg();
                                this.dl = 10;
                                return;
                            }
                            var3 = 1746129121;
                            continue block7;
                        }
                        var3 = 1985778610;
                        continue block7;
                    }
                    case 1715910098: {
                        if (!this.kzi()) break;
                        this.dtk = this.hr();
                        if (this.dtk == -1) break;
                        this.quuw();
                        break;
                    }
                    case 1933819954: {
                        this.kvg();
                        break;
                    }
                    case 1970693795: {
                        return;
                    }
                    case 2006535932: {
                        this.rrs();
                        break;
                    }
                    default: {
                        if (this.kzi()) {
                            if (this.mc.field_1724.method_31548().method_5438(this.dtk).method_58694(class_9334.field_50075) != null) {
                                int var2 = this.hr();
                                if (var2 == -1) {
                                    this.kvg();
                                    return;
                                }
                                this.txi(var2);
                            }
                            var3 = 1760557736;
                            continue block7;
                        }
                        var3 = 1700628818;
                        continue block7;
                    }
                }
                var3 = 1720509185;
            }
        }
    }

    public boolean kzi() {
        int var3 = -253984093;
        boolean var1 = this.mc.field_1724.method_6032() <= (float)this.nab.fzg();
        boolean var2 = this.mc.field_1724.method_7344().method_7586() <= this.lzs.fzg();
        var3 = this.hr() == -1 || !var1 && !var2 ? 2055001871 : 163889370;
        return switch ((var3 ^ 0x9DDD16F) + 1864415924 - 852918243 + 1091441116 + 13091430 ^ 0x30BFC23B) {
            default -> false;
            case 1317462771 -> true;
        };
    }

    public int hr() {
        int var7 = 1097443799;
        int var1 = -1;
        int var2 = -1;
        int var3 = 0;
        block3: while (true) {
            var7 = 1640734044;
            block4: while (true) {
                switch ((var7 - 244472669 - 672591398 ^ 0x644BE17) + 360347301 - 376810479 - 2013849957) {
                    case -1268592865: {
                        if (var3 < 9) {
                            int var6;
                            class_1792 var4 = this.mc.field_1724.method_31548().method_5438(var3).method_7909();
                            class_4174 var5 = (class_4174)var4.method_57347().method_58694(class_9334.field_50075);
                            if (var5 != null && (var6 = var5.comp_2491()) > var2) {
                                var1 = var3;
                                var2 = var6;
                            }
                            ++var3;
                            continue block3;
                        }
                        var7 = -1374326705;
                        continue block4;
                    }
                }
                break;
            }
            break;
        }
        return var1;
    }

    public void quuw() {
        this.lsz = this.mc.field_1724.method_31548().method_67532();
        this.wna = 0;
        this.rrs();
    }

    public void rrs() {
        this.txi(this.dtk);
        this.bsds(true);
        if (!this.mc.field_1724.method_6115()) {
            ((MinecraftClientAccessor)this.mc).invokeDoItemUse();
        }
        this.sjy = true;
    }

    public void kvg() {
        this.txi(this.lsz);
        this.bsds(false);
        this.sjy = false;
        this.wna = 0;
    }

    public void bsds(boolean var1) {
        this.mc.field_1690.field_1904.method_23481(var1);
    }

    public void txi(int var1) {
        InventoryUtil.vtj(var1);
        this.dtk = var1;
    }
}

