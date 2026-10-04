/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_1820
 *  net.minecraft.class_2202
 *  net.minecraft.class_2211
 *  net.minecraft.class_2397
 *  net.minecraft.class_2680
 *  net.minecraft.class_3481
 *  net.minecraft.class_3489
 */
package kr;

import java.util.Objects;
import java.util.function.Predicate;
import kr.AttackBlockEvent;
import kr.BooleanSetting;
import kr.EventHandler;
import kr.InventoryUtil;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.WorldTickEvent;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1820;
import net.minecraft.class_2202;
import net.minecraft.class_2211;
import net.minecraft.class_2397;
import net.minecraft.class_2680;
import net.minecraft.class_3481;
import net.minecraft.class_3489;

public class AutoTool
extends Module {
    public BooleanSetting msd;
    public NumberSetting wzw;
    public boolean jar;
    public int lvm;
    public int wwat;

    public AutoTool() {
        super("Auto Tool", "Module that automatically switches to best tool", -1, ModuleCategory.MISC);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Auto Tool");
        String var2 = "Auto Tool";
        boolean var9 = false;
        StringBuilder var19 = new StringBuilder("Module that automatically switches to best tool");
        var10001 = false;
        var10002 = new StringBuilder("Anti Break");
        this.msd = new BooleanSetting("Anti Break", true);
        var10001 = false;
        var10002 = new StringBuilder("Anti Break Percentage");
        NumberSetting var10000 = this.wzw = new NumberSetting("Anti Break Percentage", 1.0, 100.0, 5.0, 1.0);
        BooleanSetting var7 = this.msd;
        Objects.requireNonNull(var7);
        var10000.visible(var7::ax);
        this.addSettings(this.msd, this.wzw);
    }

    public static double hlp(class_1799 var0, class_2680 var1, Predicate<class_1799> var2) {
        int var5 = 562246705;
        var5 = var2.test(var0) && AutoTool.arn(var0) ? -1284323416 : -102105377;
        block6: while (true) {
            switch ((var5 + 2135360054 + 1318530830 ^ 0x49F7D6C4) + 1857481056 + 733912030 + 1948404977) {
                case -1663583978: {
                    return -1.0;
                }
                case -1245175573: {
                    if (var0.method_7909() instanceof class_1820 && var1.method_26204() instanceof class_2397) break;
                    var5 = 601551216;
                    continue block6;
                }
                case -957954401: {
                    if (var1.method_26164(class_3481.field_15481)) break;
                    return -1.0;
                }
                default: {
                    if (var0.method_7951(var1) || var0.method_31573(class_3489.field_42611) && (var1.method_26204() instanceof class_2211 || var1.method_26204() instanceof class_2202)) break;
                    var5 = 552167220;
                    continue block6;
                }
                case 981521767: {
                    double var3 = 0.0;
                    return var3 + (double)(var0.method_7924(var1) * 1000.0f);
                }
            }
            var5 = -1807702856;
        }
    }

    public static boolean sm(class_1792 var0) {
        return AutoTool.arn(var0.method_7854());
    }

    public static boolean arn(class_1799 var0) {
        int var1 = -1222173352;
        var1 = !var0.method_31573(class_3489.field_42612) && !var0.method_31573(class_3489.field_42613) && !var0.method_31573(class_3489.field_42614) && !var0.method_31573(class_3489.field_42615) && !(var0.method_7909() instanceof class_1820) ? -918280936 : 2090018766;
        return switch (var1 ^ 0x73885746 ^ 0x69C609EF ^ 0x4D1FEE61 ^ 0x3C790BA ^ 0x7AEC23DD ^ 0x3081D65C) {
            default -> false;
            case 1651044925 -> true;
        };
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
        int var2 = 2022536691;
        if (this.lvm <= 0 && this.jar && this.wwat != -1) {
            InventoryUtil.vtj(this.wwat);
            this.jar = false;
            var2 = 521858835;
        } else {
            var2 = 1331846506;
        }
        while (true) {
            switch (((var2 + 1669799046 ^ 0x457E967) + 725669032 ^ 0x697CDFD5 ^ 0x69EA4BB9) + 354186163) {
                default: {
                    return;
                }
                case -158964474: 
            }
            --this.lvm;
            var2 = 521858835;
        }
    }

    @EventHandler
    public void dgi(AttackBlockEvent var1) {
        int var10 = -2109111851;
        class_2680 var2 = this.mc.field_1687.method_8320(var1.xox);
        class_1799 var3 = this.mc.field_1724.method_6047();
        double var4 = -1.0;
        this.wwat = -1;
        int var6 = 0;
        block10: while (true) {
            var10 = -1499891888;
            block11: while (true) {
                block16: {
                    switch ((var10 - 2031902003 - 1385889549 ^ 0x497E6BF0) - 476980941 + 221900533 - 524568030) {
                        case -555893692: {
                            return;
                        }
                        default: {
                            if (!this.rabn(var3) && AutoTool.arn(var3)) break;
                            break block16;
                        }
                        case 1475275508: {
                            if (this.wwat == -1 || !(var4 > AutoTool.hlp(var3, var2, var1x -> !this.rabn((class_1799)var1x)))) {
                                var10 = -862248716;
                                continue block11;
                            }
                            break block16;
                        }
                        case 1696854826: {
                            if (var6 < 9) {
                                class_1799 var7 = this.mc.field_1724.method_31548().method_5438(var6);
                                double var8 = AutoTool.hlp(var7, var2, var1x -> !this.rabn((class_1799)var1x));
                                var10 = var8 < 0.0 ? -530835525 : -1343180770;
                                while (true) {
                                    switch ((var10 + 18832349 - 553040010 ^ 0x136F17DA ^ 0x394A17E1) + 2106407795 + 1267780566) {
                                        default: {
                                            if (!(var8 > var4)) break;
                                            var4 = var8;
                                            this.wwat = var6;
                                            break;
                                        }
                                        case -1279278466: {
                                            ++var6;
                                            continue block10;
                                        }
                                    }
                                    var10 = -530835525;
                                }
                            }
                            var10 = -1697620070;
                            continue block11;
                        }
                        case 1901029153: {
                            InventoryUtil.vtj(this.wwat);
                            break;
                        }
                        case 1908245554: {
                            var3 = this.mc.field_1724.method_6047();
                            if (this.rabn(var3) && AutoTool.arn(var3)) {
                                this.mc.field_1690.field_1886.method_23481(false);
                                var1.li();
                            }
                            var10 = 266317386;
                            continue block11;
                        }
                    }
                    var10 = -1258305960;
                    continue;
                }
                var10 = -1569658009;
            }
            break;
        }
    }

    public boolean rabn(class_1799 var1) {
        return this.msd.ax() && var1.method_7936() - var1.method_7919() < var1.method_7936() * this.wzw.fzg() / 100;
    }
}

