/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_10799
 *  net.minecraft.class_1293
 *  net.minecraft.class_1297
 *  net.minecraft.class_1304
 *  net.minecraft.class_1657
 *  net.minecraft.class_1799
 *  net.minecraft.class_2596
 *  net.minecraft.class_2824
 *  net.minecraft.class_2824$class_5908
 *  net.minecraft.class_2960
 *  net.minecraft.class_310
 *  net.minecraft.class_332
 *  net.minecraft.class_640
 *  org.joml.Matrix3x2fStack
 */
package kr;

import java.util.Collection;
import java.util.Iterator;
import kr.BooleanSetting;
import kr.BoundsSetting;
import kr.DrawHelper;
import kr.EventHandler;
import kr.HudRegistry;
import kr.HudRenderEvent;
import kr.KryptonColor;
import kr.MathUtil;
import kr.Module;
import kr.ModuleCategory;
import kr.PacketSendEvent;
import kr.PlayerInteractHandler;
import kr.RenderState;
import net.minecraft.class_10799;
import net.minecraft.class_1293;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_2596;
import net.minecraft.class_2824;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_640;
import org.joml.Matrix3x2fStack;

public class TargetHud
extends Module {
    public static long fp = 10000L;
    public static float in = 1.0f;
    public BooleanSetting bqb;
    public BoundsSetting ya;
    public long vj;
    public float dn;
    public class_1657 vda;

    public TargetHud() {
        super("Target HUD", "Displays detailed information about your target", -1, ModuleCategory.RENDER);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Target HUD");
        String var3 = "Target HUD";
        boolean var12 = false;
        StringBuilder var28 = new StringBuilder("Displays detailed information about your target");
        var10001 = false;
        var10002 = new StringBuilder("Timeout");
        BooleanSetting var6 = new BooleanSetting("Timeout", true);
        boolean var16 = false;
        var28 = new StringBuilder("Target hud disappears after 10 seconds");
        this.bqb = var6.aud("Target hud disappears after 10 seconds");
        var10001 = false;
        var10002 = new StringBuilder("Position");
        this.ya = new BoundsSetting("Position");
        this.vj = 0L;
        this.dn = 0.0f;
        this.vda = null;
        this.addSettings(this.bqb, this.ya);
        boolean var10000 = false;
        StringBuilder var9 = new StringBuilder("Target HUD");
        HudRegistry.jkv("Target HUD", (var1, var2) -> this.ya.rpo((int)var1, (int)var2));
    }

    @Override
    public void onDisable() {
        super.onDisable();
        this.vda = null;
    }

    public void ub(class_1657 var1) {
        if (this.vda != var1) {
            this.vda = var1;
            this.dn = var1.method_6032() + var1.method_6067();
        }
        this.vj = System.currentTimeMillis();
        in = 0.0f;
    }

    @EventHandler
    public void pb(HudRenderEvent var1) {
        boolean var5;
        int var13 = -483335802;
        class_332 var2 = var1.sqx;
        boolean var3 = this.vda != null && this.vda.method_5805() && this.mc.field_1724 != null && this.mc.field_1724.method_5739((class_1297)this.vda) < 50.0f;
        var13 = this.bqb.ax() && System.currentTimeMillis() - this.vj > 10000L ? 158885341 : -269528972;
        boolean var4 = switch ((var13 - 847148091 + 231845180 ^ 0x33631AC4) + 2042842801 - 1665858414 ^ 0x8F12619) {
            default -> false;
            case 107528429 -> true;
        };
        boolean bl = var5 = var3 && var4;
        if (!var5) {
            this.vda = null;
            in = 1.0f;
        } else {
            int var6 = 180;
            int var7 = 50;
            int var8 = 50;
            int var9 = 50;
            int var10 = this.ya.egw() ? this.ya.bd() : var8;
            int var11 = this.ya.egw() ? this.ya.fck() : var9;
            boolean var15 = false;
            StringBuilder var10001 = new StringBuilder("Target HUD");
            HudRegistry.bhe("Target HUD", var10, var11, var6, var7);
            class_640 var12 = this.mc.method_1562().method_2871(this.vda.method_5667());
            this.dn = this.vda.method_6032() + this.vda.method_6067();
            in = 0.0f;
            this.ht(var2, var10, var11, this.vda, var12, 1.0f);
        }
    }

    public void ht(class_332 var1, int var2, int var3, class_1657 var4, class_640 var5, float var6) {
        int var70 = 1655089292;
        int var7 = 180;
        int var8 = 50;
        double var9 = this.mc.method_22683().method_4495();
        float var11 = (float)((double)var2 * var9);
        float var12 = (float)((double)var3 * var9);
        float var13 = (float)((double)var7 * var9);
        float var14 = (float)((double)var8 * var9);
        float var15 = (float)(8.0 * var9);
        KryptonColor var16 = new KryptonColor(18.0f, 18.0f, 22.0f, 200.0f * var6);
        KryptonColor var17 = new KryptonColor(0, 0, 0, 0);
        RenderState.sf();
        DrawHelper.vrx(var1, var11, var12, var11 + var13, var12 + var14, var15, var15, var15, var15, var16, var17, var17, 0.0, true);
        if (var5 != null) {
            KryptonColor var30;
            float var18 = (float)((double)(var2 + 3) * var9);
            float var19 = (float)((double)(var3 + 3) * var9);
            float var20 = (float)(32.0 * var9);
            float var21 = (float)(6.0 * var9);
            KryptonColor var22 = new KryptonColor(30.0f, 30.0f, 35.0f, 160.0f * var6);
            DrawHelper.vrx(var1, var18, var19, var18 + var20, var19 + var20, var21, var21, var21, var21, var22, var17, var17, 0.0, false);
            float var23 = (float)((double)(var2 + 3) * var9);
            float var24 = (float)((double)(var3 + 37) * var9);
            float var25 = (float)(32.0 * var9);
            float var26 = (float)(9.0 * var9);
            float var27 = (float)(2.5 * var9);
            KryptonColor var28 = new KryptonColor(25.0f, 25.0f, 30.0f, 200.0f * var6);
            DrawHelper.vrx(var1, var23, var24, var23 + var25, var24 + var26, var27, var27, var27, var27, var28, var17, var17, 0.0, false);
            int var29 = var5.method_2959();
            if (var29 < 75) {
                var30 = new KryptonColor(90.0f, 220.0f, 110.0f, 230.0f * var6);
            } else {
                var70 = 892856016;
                block18: while (true) {
                    switch (((var70 + 1125730820 ^ 0x137E70E0) - 796207009 ^ 0x72D84D15) + 2051822739 - 28867236) {
                        case -1040830603: {
                            if (var29 < 150) {
                                var30 = new KryptonColor(250.0f, 210.0f, 80.0f, 230.0f * var6);
                                break block18;
                            }
                            var70 = -380407487;
                            continue block18;
                        }
                        default: {
                            var30 = new KryptonColor(240.0f, 90.0f, 90.0f, 230.0f * var6);
                            break block18;
                        }
                    }
                    break;
                }
            }
            float var31 = (float)(1.0 * var9);
            DrawHelper.vrx(var1, var23 + var31, var24 + var31, var23 + var25 - var31, var24 + var26 - var31, var27, var27, var27, var27, var30, var17, var17, 0.0, false);
        }
        int var71 = 18;
        int var72 = var2 + 40;
        int var73 = var3 + 16;
        int var74 = 14;
        KryptonColor var75 = new KryptonColor(30.0f, 30.0f, 35.0f, 150.0f * var6);
        int var76 = 0;
        block19: while (true) {
            var70 = -45980555;
            block20: while (true) {
                switch (((var70 ^ 0x9BF50F0) + 374259086 - 1129558229 ^ 0x32967CF4) - 811902767 + 299307718) {
                    case -689919647: {
                        if (var76 < 6) {
                            float var79 = (float)((double)(var72 + var76 * var71 - 1) * var9);
                            float var81 = (float)((double)(var73 - 1) * var9);
                            float var83 = (float)((double)var74 * var9);
                            float var85 = (float)((double)var74 * var9);
                            float var87 = (float)(2.0 * var9);
                            DrawHelper.vrx(var1, var79, var81, var79 + var83, var81 + var85, var87, var87, var87, var87, var75, var17, var17, 0.0, false);
                            ++var76;
                            continue block19;
                        }
                        var70 = 1434204613;
                        continue block20;
                    }
                }
                break;
            }
            break;
        }
        int var77 = 135;
        int var78 = var2 + 40;
        int var80 = var3 + 36;
        int var82 = 9;
        float var84 = (float)((double)var78 * var9);
        float var86 = (float)((double)var80 * var9);
        float var88 = (float)((double)var77 * var9);
        float var89 = (float)((double)var82 * var9);
        float var90 = (float)(2.5 * var9);
        KryptonColor var32 = new KryptonColor(25.0f, 25.0f, 30.0f, 200.0f * var6);
        DrawHelper.vrx(var1, var84, var86, var84 + var88, var86 + var89, var90, var90, var90, var90, var32, var17, var17, 0.0, false);
        float var33 = this.dn / var4.method_6063();
        float var34 = Math.min(1.0f, var33);
        float var35 = var88 * var34;
        float var36 = (float)(1.0 * var9);
        if (var35 > var36 * 2.0f) {
            KryptonColor var37 = new KryptonColor(90.0f, 220.0f, 120.0f, 240.0f * var6);
            DrawHelper.vrx(var1, var84 + var36, var86 + var36, var84 + var35 - var36, var86 + var89 - var36, var90, var90, var90, var90, var37, var17, var17, 0.0, false);
        }
        Collection var91 = var4.method_6026();
        int var38 = 14;
        int var39 = 2;
        int var40 = 0;
        Iterator var41 = var91.iterator();
        block21: while (true) {
            var70 = -576020197;
            while (true) {
                switch ((var70 - 922083537 ^ 0x21DC8501) - 709829146 - 741022825 + 750093688 ^ 0x74327B72) {
                    case -1599506351: {
                        RenderState.win();
                        if (var5 != null) {
                            int var101;
                            class_2960 var92 = var5.method_52810().comp_1626().comp_3627();
                            int var94 = 28;
                            int var96 = var2 + 5;
                            int var98 = var3 + 5;
                            var1.method_25302(class_10799.field_56883, var92, var96, var98, 8.0f, 8.0f, var94, var94, 8, 8, 64, 64);
                            var1.method_25302(class_10799.field_56883, var92, var96, var98, 40.0f, 8.0f, var94, var94, 8, 8, 64, 64);
                            int var66 = var101 = var5.method_2959();
                            StringBuilder var10000 = new StringBuilder().append(var66);
                            boolean var10001 = false;
                            StringBuilder var10002 = new StringBuilder("ms");
                            String var104 = var10000.append("ms").toString();
                            int var107 = this.mc.field_1772.method_1727(var104);
                            Matrix3x2fStack var110 = var1.method_51448();
                            var110.pushMatrix();
                            float var112 = 0.65f;
                            int var50 = var2 + 3 + 16 - (int)((float)var107 * var112 / 2.0f);
                            int var51 = var3 + 37 + 2;
                            var110.translate((float)var50, (float)var51);
                            var110.scale(var112, var112);
                            var110.translate((float)(-var50), (float)(-var51));
                            var1.method_51433(this.mc.field_1772, var104, var50, var51, KryptonColor.olz.lil(), true);
                            var110.popMatrix();
                        }
                        String var93 = var4.method_5477().getString();
                        int var95 = new KryptonColor(120.0f, 200.0f, 255.0f, 255.0f * var6).lil();
                        var1.method_51433(this.mc.field_1772, var93, var2 + 40, var3 + 5, var95, true);
                        class_1799[] var97 = new class_1799[]{var4.method_6047(), var4.method_6118(class_1304.field_6169), var4.method_6118(class_1304.field_6174), var4.method_6118(class_1304.field_6172), var4.method_6118(class_1304.field_6166), var4.method_6079()};
                        int var99 = 0;
                        block23: while (true) {
                            var70 = -216732481;
                            block24: while (true) {
                                switch ((var70 - 282601509 + 163445392 ^ 0x3B2437D1) + 571184735 ^ 0x95C08EE ^ 0x36F2DE42) {
                                    default: {
                                        if (var99 < var97.length) {
                                            class_1799 var103 = var97[var99];
                                            int var106 = var72 + var99 * var71;
                                            Matrix3x2fStack var109 = var1.method_51448();
                                            var109.pushMatrix();
                                            var109.translate((float)var106, (float)var73);
                                            var109.scale(0.75f, 0.75f);
                                            if (var103 != null && !var103.method_7960()) {
                                                var1.method_51427(var103, 0, 0);
                                                var1.method_51431(this.mc.field_1772, var103, 0, 0);
                                            }
                                            var109.popMatrix();
                                            ++var99;
                                            continue block23;
                                        }
                                        var70 = 500844606;
                                        continue block24;
                                    }
                                    case 1883313531: 
                                }
                                break;
                            }
                            break;
                        }
                        int var67 = Math.round(this.dn);
                        StringBuilder var122 = new StringBuilder().append(var67);
                        boolean var125 = false;
                        StringBuilder var129 = new StringBuilder(" HP");
                        String var100 = var122.append(" HP").toString();
                        int var102 = this.mc.field_1772.method_1727(var100);
                        Matrix3x2fStack var105 = var1.method_51448();
                        var105.pushMatrix();
                        float var108 = 0.85f;
                        int var111 = var78 + var77 / 2 - (int)((float)var102 * var108 / 2.0f);
                        int var113 = var80 + 1;
                        var105.translate((float)var111, (float)var113);
                        var105.scale(var108, var108);
                        var105.translate((float)(-var111), (float)(-var113));
                        var1.method_51433(this.mc.field_1772, var100, var111, var113, KryptonColor.olz.lil(), true);
                        var105.popMatrix();
                        double var68 = MathUtil.mte(var4.method_5739((class_1297)this.mc.field_1724), 1.0);
                        String var114 = var68 + "M";
                        int var115 = new KryptonColor(220.0f, 200.0f, 180.0f, 255.0f * var6).lil();
                        var1.method_51433(this.mc.field_1772, var114, var2 + var7 - this.mc.field_1772.method_1727(var114) - 3, var3 + 5, var115, true);
                        int var52 = 14;
                        int var53 = 2;
                        int var54 = 0;
                        Iterator var55 = var91.iterator();
                        block25: while (true) {
                            var70 = 642439121;
                            block26: while (true) {
                                switch ((var70 + 31410926 ^ 0x308EEA20) - 1399362126 - 74266072 - 609669678 ^ 0x4E2BCA29) {
                                    default: {
                                        if (var55.hasNext()) {
                                            class_1293 var56 = (class_1293)var55.next();
                                            class_2960 var57 = var56.method_5579().method_40230().map(var0 -> var0.method_29177()).orElse(null);
                                            if (var57 == null) continue block25;
                                            class_2960 var58 = var57.method_45138("mob_effect/");
                                            int var59 = var2 + var54 * (var52 + var53);
                                            int var60 = var3 + var8 + 2;
                                            if (var59 + var52 <= var2 + var7) {
                                                var70 = -1404577409;
                                                block27: while (true) {
                                                    switch (var70 + 1757802601 - 197484352 - 1493249090 - 196991978 - 179651714 + 229569102) {
                                                        default: {
                                                            var1.method_52706(class_10799.field_56883, var58, var59, var60, var52, var52);
                                                            if (var56.method_5578() > 0) {
                                                                String var61 = this.gw(var56.method_5578() + 1);
                                                                Matrix3x2fStack var62 = var1.method_51448();
                                                                var62.pushMatrix();
                                                                float var63 = 0.55f;
                                                                int var64 = var59 + var52 - 4;
                                                                int var65 = var60 + var52 - 4;
                                                                var62.translate((float)var64, (float)var65);
                                                                var62.scale(var63, var63);
                                                                var62.translate((float)(-var64), (float)(-var65));
                                                                var1.method_51433(this.mc.field_1772, var61, var64, var65, KryptonColor.olz.lil(), true);
                                                                var62.popMatrix();
                                                            }
                                                            var70 = 485462833;
                                                            continue block27;
                                                        }
                                                        case 405457402: 
                                                    }
                                                    break;
                                                }
                                                ++var54;
                                                continue block25;
                                            }
                                        }
                                        var70 = -1773012265;
                                        continue block26;
                                    }
                                    case 1656283064: 
                                }
                                break;
                            }
                            break;
                        }
                        return;
                    }
                }
                if (var41.hasNext()) {
                    class_1293 var42 = (class_1293)var41.next();
                    class_2960 var43 = var42.method_5579().method_40230().map(var0 -> var0.method_29177()).orElse(null);
                    if (var43 == null) continue block21;
                    int var44 = var2 + var40 * (var38 + var39);
                    int var45 = var3 + var8 + 2;
                    if (var44 + var38 <= var2 + var7) {
                        float var46 = (float)((double)(var44 - 1) * var9);
                        float var47 = (float)((double)(var45 - 1) * var9);
                        float var48 = (float)((double)(var38 + 2) * var9);
                        KryptonColor var49 = new KryptonColor(25.0f, 25.0f, 30.0f, 200.0f * var6);
                        DrawHelper.vrx(var1, var46, var47, var46 + var48, var47 + var48, 3.0 * var9, 3.0 * var9, 3.0 * var9, 3.0 * var9, var49, var17, var17, 0.0, false);
                        ++var40;
                        continue block21;
                    }
                }
                var70 = 377035264;
            }
            break;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public String gw(int var1) {
        String[] var10000;
        int var2 = 1555566764;
        var2 = var1 >= 1 && var1 <= 10 ? -1048301443 : -531407692;
        switch ((var2 + 324258057 - 1684532172 ^ 0x7B0EFAE9 ^ 0xDCD944F) - 1544567672 - 13424704) {
            case -1658895457: {
                return String.valueOf(var1);
            }
        }
        String[] var10001 = var10000 = new String[]{"I", null, null, null, null, null, null, null, null, null};
        int var10002 = 1;
        int var10003 = 0;
        StringBuilder var10004 = new StringBuilder("\u11e1\u11e1");
        block19: while (true) {
            var2 = 69471933;
            while (true) {
                block34: {
                    block38: {
                        block35: {
                            block39: {
                                block37: {
                                    block36: {
                                        StringBuilder var6;
                                        switch (((var2 ^ 0x5A917391) + 1165684166 ^ 0x17C84E13) - 308816854 + 130792476 - 1981214522) {
                                            default: {
                                                var6 = var10004;
                                                if (var10003 < 2) {
                                                    int var45 = var10004.charAt(var10003) - 32;
                                                    int var79 = (var45 & 0xFFFF) >> 0;
                                                    int var46 = (var45 & 0xFFFF) >> 0 | var45 << 16;
                                                    int var80 = (((var45 & 0xFFFF) >> 0 | var45 << 16) & 0xC000) >> 14;
                                                    var45 = ((var79 | var45 << 16) & 0xC000) >> 14 | ((var45 & 0xFFFF) >> 0 | var45 << 16) << 2;
                                                    var79 = ((var80 | var46 << 2) & 0xF800) >> 11;
                                                    int var48 = ((var80 | var46 << 2) & 0xF800) >> 11 | var45 << 5;
                                                    int var82 = ((((var80 | var46 << 2) & 0xF800) >> 11 | var45 << 5) & 0xFE00) >> 9;
                                                    char var49 = (char)(((var79 | var45 << 5) & 0xFE00) >> 9 | (((var80 | var46 << 2) & 0xF800) >> 11 | var45 << 5) << 7);
                                                    var10004.setCharAt(var10003, (char)(var82 | var48 << 7));
                                                    ++var10003;
                                                    break block34;
                                                } else {
                                                    var2 = -1805409774;
                                                    break;
                                                }
                                            }
                                            case -1445283616: {
                                                var6 = var10004;
                                                if (var10003 < 3) {
                                                    char var41 = var10004.charAt(var10003);
                                                    char var42 = (char)(((((var41 & 0xFE00) >> 9 | var41 << 7) ^ 0x43) - 58 ^ 0xFB) + 14);
                                                    var10004.setCharAt(var10003, (char)(((((var41 & 0xFE00) >> 9 | var41 << 7) ^ 0x43) - 58 ^ 0xFB) + 14));
                                                    ++var10003;
                                                    break block35;
                                                } else {
                                                    var2 = 377268466;
                                                    break;
                                                }
                                            }
                                            case -830997231: {
                                                var6 = var10004;
                                                if (var10003 < 2) {
                                                    char var36 = var10004.charAt(var10003);
                                                    int var76 = (var36 & 0xE000) >> 13;
                                                    int var37 = ((var36 & 0xE000) >> 13 | var36 << 3) + 144;
                                                    int var77 = (((var36 & 0xE000) >> 13 | var36 << 3) + 144 & 0xFFFC) >> 2;
                                                    var36 = (char)((((var76 | var36 << 3) + 144 & 0xFFFC) >> 2 | ((var36 & 0xE000) >> 13 | var36 << 3) + 144 << 14) - 69 + 212);
                                                    var10004.setCharAt(var10003, (char)((var77 | var37 << 14) - 69 + 212));
                                                    ++var10003;
                                                    break block36;
                                                } else {
                                                    var2 = -558875576;
                                                    break;
                                                }
                                            }
                                            case -823792612: {
                                                var6 = var10004;
                                                if (var10003 < 3) {
                                                    int var32 = var10004.charAt(var10003) - 181 + 16 ^ 0xA3;
                                                    char var33 = (char)(((var32 & 0) >> 16 | var32 << 0) + 113);
                                                    var10004.setCharAt(var10003, (char)(((var32 & 0) >> 16 | var32 << 0) + 113));
                                                    ++var10003;
                                                    break block37;
                                                } else {
                                                    var2 = 811011476;
                                                    break;
                                                }
                                            }
                                            case -658822946: {
                                                var6 = var10004;
                                                if (var10003 < 4) {
                                                    int var26 = var10004.charAt(var10003) - 237;
                                                    char var29 = (char)((((((var26 & 0x8000) >> 15 | var26 << 1) + 103 & 0) >> 16 | ((var26 & 0x8000) >> 15 | var26 << 1) + 103 << 0) & 0) >> 16 | ((((var26 & 0x8000) >> 15 | var26 << 1) + 103 & 0) >> 16 | ((var26 & 0x8000) >> 15 | var26 << 1) + 103 << 0) << 0);
                                                    var10004.setCharAt(var10003, (char)((((((var26 & 0x8000) >> 15 | var26 << 1) + 103 & 0) >> 16 | ((var26 & 0x8000) >> 15 | var26 << 1) + 103 << 0) & 0) >> 16 | ((((var26 & 0x8000) >> 15 | var26 << 1) + 103 & 0) >> 16 | ((var26 & 0x8000) >> 15 | var26 << 1) + 103 << 0) << 0));
                                                    ++var10003;
                                                    break block38;
                                                } else {
                                                    var2 = -152722986;
                                                    break;
                                                }
                                            }
                                            case -42727733: {
                                                var6 = var10004;
                                                if (var10003 < 2) {
                                                    char var20 = var10004.charAt(var10003);
                                                    char var23 = (char)((((((((var20 & 0xFFFE) >> 1 | var20 << 15) & 0xFFF0) >> 4 | ((var20 & 0xFFFE) >> 1 | var20 << 15) << 12) ^ 0x90) & 0xFFF8) >> 3 | (((((var20 & 0xFFFE) >> 1 | var20 << 15) & 0xFFF0) >> 4 | ((var20 & 0xFFFE) >> 1 | var20 << 15) << 12) ^ 0x90) << 13) - 184);
                                                    var10004.setCharAt(var10003, (char)((((((((var20 & 0xFFFE) >> 1 | var20 << 15) & 0xFFF0) >> 4 | ((var20 & 0xFFFE) >> 1 | var20 << 15) << 12) ^ 0x90) & 0xFFF8) >> 3 | (((((var20 & 0xFFFE) >> 1 | var20 << 15) & 0xFFF0) >> 4 | ((var20 & 0xFFFE) >> 1 | var20 << 15) << 12) ^ 0x90) << 13) - 184));
                                                    ++var10003;
                                                    break block39;
                                                } else {
                                                    var2 = 1030852581;
                                                    break;
                                                }
                                            }
                                            case 860145133: {
                                                var6 = var10004;
                                                if (var10003 < 2) {
                                                    int var14 = var10004.charAt(var10003) + 159;
                                                    char var17 = (char)(((((((var14 & 0xFC00) >> 10 | var14 << 6) & 0xFFF8) >> 3 | ((var14 & 0xFC00) >> 10 | var14 << 6) << 13) & 0xFE00) >> 9 | ((((var14 & 0xFC00) >> 10 | var14 << 6) & 0xFFF8) >> 3 | ((var14 & 0xFC00) >> 10 | var14 << 6) << 13) << 7) - 1);
                                                    var10004.setCharAt(var10003, (char)(((((((var14 & 0xFC00) >> 10 | var14 << 6) & 0xFFF8) >> 3 | ((var14 & 0xFC00) >> 10 | var14 << 6) << 13) & 0xFE00) >> 9 | ((((var14 & 0xFC00) >> 10 | var14 << 6) & 0xFFF8) >> 3 | ((var14 & 0xFC00) >> 10 | var14 << 6) << 13) << 7) - 1));
                                                    ++var10003;
                                                    continue block19;
                                                }
                                                var2 = -1231348426;
                                            }
                                        }
                                        switch (((var2 + 1664802806 + 601739422 ^ 0x1729752A) + 1065799369 ^ 0x5776D343) - 2079248980) {
                                            case -2126753034: {
                                                var10001[var10002] = var6.toString();
                                                var10001 = var10000;
                                                var10002 = 8;
                                                var10003 = 0;
                                                var10004 = new StringBuilder("\u1301\u0201");
                                                break block39;
                                            }
                                            case -1598139710: {
                                                var10001[var10002] = var6.toString();
                                                var10001 = var10000;
                                                var10002 = 6;
                                                var10003 = 0;
                                                var10004 = new StringBuilder("\u5c01\u7201\u7201");
                                                break block35;
                                            }
                                            case -1050115434: {
                                                var10001[var10002] = var6.toString();
                                                var10001 = var10000;
                                                var10002 = 2;
                                                var10003 = 0;
                                                var10004 = new StringBuilder("   ");
                                                break block37;
                                            }
                                            case -932313845: {
                                                var10001[var10002] = var6.toString();
                                                var10000[9] = "X";
                                                return var10000[var1 - 1];
                                            }
                                            default: {
                                                var10001[var10002] = var6.toString();
                                                var10001 = var10000;
                                                var10002 = 3;
                                                var10003 = 0;
                                                var10004 = new StringBuilder("\u7fcb\uffd1");
                                                break;
                                            }
                                            case 558192098: {
                                                var10001[var10002] = var6.toString();
                                                var10001 = var10000;
                                                var10002 = 7;
                                                var10003 = 0;
                                                var10004 = new StringBuilder("\u00e4\u80de\u80de\u80de");
                                                break block38;
                                            }
                                            case 1764747688: {
                                                var10001[var10002] = var6.toString();
                                                var10000[4] = "V";
                                                var10001 = var10000;
                                                var10002 = 5;
                                                var10003 = 0;
                                                var10004 = new StringBuilder("\u0178\u0144");
                                                break block34;
                                            }
                                        }
                                    }
                                    var2 = 1241077697;
                                    continue;
                                }
                                var2 = 1212638380;
                                continue;
                            }
                            var2 = 2128957047;
                            continue;
                        }
                        var2 = -1386602608;
                        continue;
                    }
                    var2 = 1404741738;
                    continue;
                }
                var2 = -2105209259;
            }
            break;
        }
    }

    @EventHandler
    public void arl(PacketSendEvent var1) {
        class_2596 class_25962 = var1.emx;
        if (class_25962 instanceof class_2824) {
            class_2824 var2 = (class_2824)class_25962;
            var2.method_34209((class_2824.class_5908)new PlayerInteractHandler(this));
        }
    }

    public static class_310 uv(TargetHud var0) {
        return var0.mc;
    }

    public static class_310 fr(TargetHud var0) {
        return var0.mc;
    }

    public static class_310 cz(TargetHud var0) {
        return var0.mc;
    }

    public static class_310 sj(TargetHud var0) {
        return var0.mc;
    }
}

