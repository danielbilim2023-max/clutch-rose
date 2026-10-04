/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2246
 *  net.minecraft.class_2248
 *  net.minecraft.class_2338
 *  net.minecraft.class_2586
 *  net.minecraft.class_2627
 *  net.minecraft.class_2669
 *  net.minecraft.class_2818
 */
package kr;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kr.BlockColorSetting;
import kr.BooleanSetting;
import kr.EspStyle;
import kr.EventHandler;
import kr.KryptonColor;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.RenderState;
import kr.WorldHelper;
import kr.WorldRenderEvent;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2586;
import net.minecraft.class_2627;
import net.minecraft.class_2669;
import net.minecraft.class_2818;

public class StorageEsp
extends Module {
    public static List qm = List.of(class_2246.field_10034, class_2246.field_10380, class_2246.field_10443, class_2246.field_10603, class_2246.field_10199, class_2246.field_10407, class_2246.field_10063, class_2246.field_10203, class_2246.field_10600, class_2246.field_10275, class_2246.field_10051, class_2246.field_10140, class_2246.field_10320, class_2246.field_10532, class_2246.field_10268, class_2246.field_10605, class_2246.field_10373, class_2246.field_10055, class_2246.field_10068, class_2246.field_10371, class_2246.field_16328, class_2246.field_10181, class_2246.field_16333, class_2246.field_16334, class_2246.field_10260, class_2246.field_10485, class_2246.field_10560, class_2246.field_10615, class_2246.field_10312, class_2246.field_10228, class_2246.field_10200, class_2246.field_10333);
    public NumberSetting jv;
    public BooleanSetting zv;
    public BlockColorSetting ue;

    public StorageEsp() {
        super("Storage ESP", "Renders storage blocks through walls", -1, ModuleCategory.RENDER);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Storage ESP");
        String var2 = "Storage ESP";
        boolean var11 = false;
        StringBuilder var22 = new StringBuilder("Renders storage blocks through walls");
        var10001 = false;
        var10002 = new StringBuilder("Alpha");
        this.jv = new NumberSetting("Alpha", 1.0, 255.0, 125.0, 1.0);
        var10001 = false;
        var10002 = new StringBuilder("Tracers");
        BooleanSetting var7 = new BooleanSetting("Tracers", false);
        boolean var17 = false;
        var22 = new StringBuilder("Draws a line from your player to the storage block");
        this.zv = var7.aud("Draws a line from your player to the storage block");
        var10001 = false;
        var10002 = new StringBuilder("Storages");
        this.ue = new BlockColorSetting("Storages", StorageEsp.oo(), qm);
        this.addSettings(this.jv, this.zv, this.ue);
    }

    public static Map oo() {
        HashMap<class_2248, KryptonColor> var0 = new HashMap<class_2248, KryptonColor>();
        var0.put(class_2246.field_10034, new KryptonColor(156, 91, 0));
        var0.put(class_2246.field_10380, new KryptonColor(200, 91, 0));
        var0.put(class_2246.field_10443, new KryptonColor(117, 0, 255));
        var0.put(class_2246.field_10260, new KryptonColor(138, 126, 166));
        var0.put(class_2246.field_10603, new KryptonColor(134, 0, 158));
        var0.put(class_2246.field_10181, new KryptonColor(125, 125, 125));
        var0.put(class_2246.field_16328, new KryptonColor(255, 140, 140));
        var0.put(class_2246.field_10485, new KryptonColor(80, 80, 255));
        var0.put(class_2246.field_10560, new KryptonColor(35, 226, 0));
        return var0;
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
    public void jw(WorldRenderEvent var1) {
        this.ar(var1);
    }

    public KryptonColor om(class_2586 var1, int var2) {
        KryptonColor var10000;
        int var8;
        block25: {
            block23: {
                block24: {
                    KryptonColor var4;
                    var8 = -1758252311;
                    class_2248 var3 = var1.method_11010().method_26204();
                    if (var1 instanceof class_2627) {
                        var4 = this.ue.gps(var3);
                        if (var4 == null) {
                            var4 = this.ue.gps(class_2246.field_10603);
                        }
                        var8 = -1687486577;
                    } else {
                        var8 = -1067607836;
                        block13: while (true) {
                            switch (((var8 ^ 0x365CD8E6) + 479728632 - 786700170 - 1410497256 ^ 0x6D3926A9) - 582446893) {
                                default: {
                                    if (var1 instanceof class_2669) {
                                        var4 = this.ue.gps(var3);
                                        if (var4 == null) {
                                            var4 = this.ue.gps(class_2246.field_10560);
                                        }
                                        var8 = 2025315338;
                                        break block13;
                                    }
                                    var8 = -1615969636;
                                    continue block13;
                                }
                                case 200657788: {
                                    var4 = this.ue.gps(var3);
                                    if (var4 != null) {
                                        var10000 = new KryptonColor(var4.kfl, var4.smq, var4.gx, var2);
                                        break block23;
                                    }
                                    var8 = -339666579;
                                    break block13;
                                }
                            }
                            break;
                        }
                    }
                    block14: while (true) {
                        switch (((var8 ^ 0x186CD59D) + 1522600195 - 1222400158 ^ 0x34167AE0 ^ 0x1904D0F5) + 1772885144) {
                            case -1842549800: {
                                var10000 = null;
                                break block23;
                            }
                            case -916903807: {
                                if (var4 == null) {
                                    var8 = 1721387432;
                                    continue block14;
                                }
                                var10000 = new KryptonColor(var4.kfl, var4.smq, var4.gx, var2);
                                break block14;
                            }
                            case 597984506: {
                                if (var4 == null) {
                                    var8 = 1725454615;
                                    continue block14;
                                }
                                var10000 = new KryptonColor(var4.kfl, var4.smq, var4.gx, var2);
                                break block24;
                            }
                            default: {
                                var10000 = null;
                                break block24;
                            }
                            case 662043431: {
                                var10000 = null;
                            }
                        }
                        break;
                    }
                    var8 = -1330406028;
                    break block25;
                }
                var8 = -259212323;
                break block25;
            }
            var8 = -1228394602;
        }
        switch ((var8 ^ 0x21AFA21F) - 1503409090 + 884261018 - 2013748785 - 447763166 - 1021704889) {
            case -1667817349: {
                return var10000;
            }
            default: {
                return var10000;
            }
            case -593626414: 
        }
        return var10000;
    }

    public void ar(WorldRenderEvent var1) {
        int var21 = -229751085;
        Iterator var2 = WorldHelper.zo().iterator();
        block6: while (true) {
            var21 = 915782350;
            while (true) {
                switch ((var21 + 379999341 ^ 0x225A536A) + 1590089801 + 1424852456 - 1039129725 - 1875760785) {
                    default: {
                        return;
                    }
                    case 1969031028: 
                }
                if (var2.hasNext()) {
                    class_2818 var3 = (class_2818)var2.next();
                    Iterator var4 = var3.method_12021().iterator();
                    block8: while (true) {
                        var21 = 1909842739;
                        while (true) {
                            switch ((var21 + 1660302910 + 713091762 ^ 0x3F5BC2E3) + 1579880148 ^ 0x181F3900 ^ 0x3BBBBAF2) {
                                default: {
                                    continue block6;
                                }
                                case 1038440038: 
                            }
                            if (var4.hasNext()) {
                                KryptonColor var20;
                                KryptonColor var7;
                                class_2338 var5 = (class_2338)var4.next();
                                class_2586 var6 = this.mc.field_1687.method_8321(var5);
                                if (var6 == null || (var7 = this.om(var6, this.jv.fzg())) == null) continue block8;
                                double var8 = (double)var5.method_10263() + 0.1;
                                double var10 = (double)var5.method_10264() + 0.05;
                                double var12 = (double)var5.method_10260() + 0.1;
                                double var14 = (double)var5.method_10263() + 0.9;
                                double var16 = (double)var5.method_10264() + 0.85;
                                double var18 = (double)var5.method_10260() + 0.9;
                                var1.xhi.vqo(var8, var10, var12, var14, var16, var18, var7, var7, EspStyle.kg, 0);
                                if (!this.zv.ax() || this.mc.field_1765 == null || (var20 = this.om(var6, 255)) == null) continue block8;
                                var1.xhi.aen(var8 + 0.4, var10 + 0.4, var12 + 0.4, RenderState.oeg.field_1352, RenderState.oeg.field_1351, RenderState.oeg.field_1350, var20);
                                continue block8;
                            }
                            var21 = -155658813;
                        }
                        break;
                    }
                }
                var21 = -1420542944;
            }
            break;
        }
    }
}

