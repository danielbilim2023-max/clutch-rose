/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_332
 *  net.minecraft.class_3417
 */
package kr;

import kr.EventHandler;
import kr.GlBatch;
import kr.HudRenderEvent;
import kr.KryptonColor;
import kr.MathUtil;
import kr.Module;
import kr.ModuleCategory;
import kr.WeatherType;
import kr.WorldTickEvent;
import net.minecraft.class_332;
import net.minecraft.class_3417;

public class WeatherNotifier
extends Module {
    public static long stg = 10000L;
    public WeatherType ddv;
    public boolean hbi;
    public long he;
    public float nxn;
    public WeatherType cld;

    public WeatherNotifier() {
        super("Weather Notifier", "Notifies you when the weather changes", -1, ModuleCategory.MISC);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Weather Notifier");
        String var2 = "Weather Notifier";
        boolean var4 = false;
        StringBuilder var13 = new StringBuilder("Notifies you when the weather changes");
        this.ddv = null;
        this.hbi = false;
        this.he = 0L;
        this.nxn = 0.0f;
        this.cld = null;
    }

    @Override
    public void onEnable() {
        super.onEnable();
        this.ddv = null;
        this.hbi = false;
    }

    @Override
    public void onDisable() {
        super.onDisable();
        this.ddv = null;
        this.hbi = false;
    }

    @EventHandler
    public void gd(WorldTickEvent var1) {
        int var3 = -2021178761;
        if (this.mc.field_1687 != null) {
            WeatherType var2;
            var3 = -1142173667;
            block9: while (true) {
                switch ((var3 - 1757677562 - 440959006 ^ 0x424A3CEF ^ 0x5DDB6D23) + 1785477100 - 600401996) {
                    case -1313795708: {
                        if (this.mc.field_1687.method_8419()) {
                            var2 = WeatherType.RAIN;
                            break block9;
                        }
                        var3 = 159363104;
                        continue block9;
                    }
                    default: {
                        var2 = WeatherType.CLEAR;
                        break block9;
                    }
                    case 1844504937: {
                        if (this.mc.field_1687.method_8546()) {
                            var2 = WeatherType.THUNDER;
                            break block9;
                        }
                        var3 = -139749312;
                        continue block9;
                    }
                }
                break;
            }
            var3 = 115411445;
            block10: while (true) {
                switch (((var3 ^ 0x17F2D76C) + 872466576 - 437089427 ^ 0x3507DE3D) + 464715949 - 247941955) {
                    case -952052560: {
                        this.ddv = var2;
                        break;
                    }
                    default: {
                        if (var2 == this.ddv) break;
                        this.cld = var2;
                        this.hbi = true;
                        this.he = System.currentTimeMillis();
                        this.nxn = 0.0f;
                        if (this.mc.field_1724 != null) {
                            this.mc.field_1724.method_5783(class_3417.field_14627, 1.0f, 1.0f);
                        }
                        var3 = 1655552530;
                        continue block10;
                    }
                    case 720151061: {
                        if (this.ddv == null) {
                            this.ddv = var2;
                            return;
                        }
                        var3 = 888091272;
                        continue block10;
                    }
                    case 1673878374: {
                        return;
                    }
                }
                var3 = 1578758312;
            }
        }
    }

    @EventHandler
    public void pb(HudRenderEvent var1) {
        int var20 = -106214090;
        var20 = this.hbi && this.cld != null ? 750482352 : -923231112;
        switch ((var20 ^ 0x34FA7B44) - 602135343 - 694251446 + 2032737222 + 1940155485 - 898922956) {
            case -2110469018: {
                float var4;
                long var2 = System.currentTimeMillis() - this.he;
                if (var2 > 10000L) {
                    this.hbi = false;
                    return;
                }
                var20 = 138513728;
                block13: while (true) {
                    switch (((var20 ^ 0x7437DD53) + 84361817 - 260704204 + 295467532 ^ 0x3412ED00) - 1265525559) {
                        case -1440840299: {
                            if (var2 >= 9700L) {
                                var20 = -229917219;
                                continue block13;
                            }
                            this.nxn = 1.0f;
                            break;
                        }
                        case -1249246425: {
                            if (var2 > 9800L) {
                                var4 = 1.0f - (float)(var2 - 9800L) / 200.0f;
                                break block13;
                            }
                            var20 = 1112101459;
                            continue block13;
                        }
                        case -1105441950: {
                            var4 = 1.0f;
                            break block13;
                        }
                        case 1813284469: {
                            if (var2 >= 300L) {
                                var20 = -827093920;
                                continue block13;
                            }
                            this.nxn = MathUtil.qpr(this.nxn, 1.0f, 20.0f);
                            break;
                        }
                        case 1819308115: {
                            if (var2 < 200L) {
                                var4 = (float)var2 / 200.0f;
                                break block13;
                            }
                            var20 = 1508314006;
                            continue block13;
                        }
                        default: {
                            this.nxn = MathUtil.qpr(this.nxn, 0.0f, 20.0f);
                        }
                    }
                    var20 = 142955682;
                }
                var20 = -305639966;
                block14: while (true) {
                    switch ((var20 + 1242949367 ^ 0x7BCEF529) + 334913192 + 90563519 + 286148252 - 1151403468) {
                        case 836388135: {
                            if (var4 <= 0.0f) {
                                return;
                            }
                            var20 = -1542795063;
                            continue block14;
                        }
                    }
                    break;
                }
                class_332 var5 = var1.sqx;
                int var6 = this.mc.method_22683().method_4486();
                int var7 = 160;
                int var8 = 42;
                int var9 = (var6 - var7) / 2;
                int var10 = (int)((float)(-var8) + (float)(var8 + 8) * this.nxn);
                int var11 = (int)(var4 * 255.0f);
                GlBatch.vsp(var5, new KryptonColor(30.0f, 30.0f, 35.0f, 160.0f * var4), var9, var10, var9 + var7, var10 + var8, 6.0, 6.0, 6.0, 6.0);
                int var12 = var9 + 6;
                int var13 = var10 + (var8 - 16) / 2;
                var5.method_51427(this.cld.jbp, var12, var13);
                int var14 = var12 + 22;
                int var15 = new KryptonColor(240, 240, 245, var11).lil();
                var5.method_51433(this.mc.field_1772, this.cld.dqv, var14, var10 + 8, var15, true);
                int var16 = new KryptonColor(160.0f, 160.0f, 170.0f, 220.0f * var4).lil();
                var5.method_51433(this.mc.field_1772, this.cld.uyr, var14, var10 + 20, var16, true);
                int var17 = var10 + var8 - 3;
                GlBatch.vsp(var5, new KryptonColor(20.0f, 20.0f, 25.0f, 180.0f * var4), var9, var17, var9 + var7, var10 + var8, 0.0, 0.0, 6.0, 6.0);
                float var18 = Math.max(0.0f, 1.0f - (float)var2 / 10000.0f);
                int var19 = (int)((float)var7 * var18);
                if (var19 > 0) {
                    GlBatch.vsp(var5, new KryptonColor(this.cld.eoq.jtr(), this.cld.eoq.kj(), this.cld.eoq.lgv(), var11), var9, var17, var9 + var19, var10 + var8, 0.0, 0.0, 6.0, var19 >= var7 ? 6.0 : 0.0);
                }
                return;
            }
        }
    }
}

