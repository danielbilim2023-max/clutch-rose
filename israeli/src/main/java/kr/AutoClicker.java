/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1792
 *  net.minecraft.class_1811
 *  net.minecraft.class_239$class_240
 *  net.minecraft.class_304
 *  net.minecraft.class_3675$class_306
 *  net.minecraft.class_3675$class_307
 *  net.minecraft.class_9334
 *  org.lwjgl.glfw.GLFW
 */
package kr;

import kr.BooleanSetting;
import kr.EnumSetting;
import kr.EventHandler;
import kr.Module;
import kr.ModuleCategory;
import kr.MouseButton;
import kr.NumberSetting;
import kr.WorldTickEvent;
import net.minecraft.class_1792;
import net.minecraft.class_1811;
import net.minecraft.class_239;
import net.minecraft.class_304;
import net.minecraft.class_3675;
import net.minecraft.class_9334;
import org.lwjgl.glfw.GLFW;

public class AutoClicker
extends Module {
    public BooleanSetting mn;
    public NumberSetting wb;
    public NumberSetting rdi;
    public EnumSetting jw;
    public long up;

    /*
     * Enabled aggressive block sorting
     */
    public AutoClicker() {
        super("", "", -1, ModuleCategory.MISC);
        int var10001;
        int var1 = 1807614015;
        StringBuilder var10002 = new StringBuilder("\u001d! /|\u0013(53+1\"");
        for (var10001 = 0; var10001 < 12; ++var10001) {
            int var34 = (var10002.charAt(var10001) ^ 0x5A) + 111;
            char var35 = (char)(((var34 & 0) >> 16 | var34 << 0) + 7 - 124);
            var10002.setCharAt(var10001, (char)(((var34 & 0) >> 16 | var34 << 0) + 7 - 124));
        }
        String var5 = var10002.toString();
        StringBuilder var37 = new StringBuilder("\u0216\u03f6\u038e\u03a6\u03b6\u0316\u038e\u0356\u0306\u0316\u034e\u034e\u03d6\u012e\u0306\u034e\u0356\u0306\u0346\u0386\u012e\u037e\u03a6\u039e\u012e\u03d6\u03a6\u03f6");
        for (int var18 = 0; var18 < 28; ++var18) {
            int var65 = var37.charAt(var18) - 2;
            int var10006 = (var65 & 0xC000) >> 14;
            int var66 = (((var65 & 0xC000) >> 14 | var65 << 2) ^ 0xC5) - 117;
            int var111 = ((((var65 & 0xC000) >> 14 | var65 << 2) ^ 0xC5) - 117 & 0xFFE0) >> 5;
            char var67 = (char)((((var10006 | var65 << 2) ^ 0xC5) - 117 & 0xFFE0) >> 5 | (((var65 & 0xC000) >> 14 | var65 << 2) ^ 0xC5) - 117 << 11);
            var37.setCharAt(var18, (char)(var111 | var66 << 11));
        }
        this.name = var5;
        this.description = var37.toString();
        var10002 = new StringBuilder("\ubeab\u7eb3\ufea0\ubea8\ufeb3\u3eb2\ubeb0\ubeb2");
        for (var10001 = 0; var10001 < 8; ++var10001) {
            int var40 = var10002.charAt(var10001) + 110 + 240 + 16;
            char var41 = (char)(((var40 & 0xC000) >> 14 | var40 << 2) - 24);
            var10002.setCharAt(var10001, (char)(((var40 & 0xC000) >> 14 | var40 << 2) - 24));
        }
        BooleanSetting var8 = new BooleanSetting(var10002.toString(), true);
        var37 = new StringBuilder("\u26c0\u2aa0\u2a60\u2c00\u20e0\u2940\u2a60\u2a00\u2940\u2a40\u2b40\u20e0\u2bc0\u29e0\u2980\u2aa0\u20e0\u2a80\u2ac0\u2b80\u2b40\u2980\u20e0\u2920\u2b80\u2b60\u2b60\u2ac0\u2aa0\u20e0\u2a00\u2b40\u20e0\u29e0\u2980\u2a60\u2960");
        for (int var22 = 0; var22 < 37; ++var22) {
            char var71 = var37.charAt(var22);
            char var74 = (char)(((((((var71 & 0xFFF8) >> 3 | var71 << 13) & 0xFFFC) >> 2 | ((var71 & 0xFFF8) >> 3 | var71 << 13) << 14) & 0) >> 16 | ((((var71 & 0xFFF8) >> 3 | var71 << 13) & 0xFFFC) >> 2 | ((var71 & 0xFFF8) >> 3 | var71 << 13) << 14) << 0) - 65 - 166);
            var37.setCharAt(var22, (char)(((((((var71 & 0xFFF8) >> 3 | var71 << 13) & 0xFFFC) >> 2 | ((var71 & 0xFFF8) >> 3 | var71 << 13) << 14) & 0) >> 16 | ((((var71 & 0xFFF8) >> 3 | var71 << 13) & 0xFFFC) >> 2 | ((var71 & 0xFFF8) >> 3 | var71 << 13) << 14) << 0) - 65 - 166));
        }
        this.mn = var8.aud(var37.toString());
        AutoClicker var10000 = this;
        var10002 = new StringBuilder("\u01b5\u02bd\u02f5\u029d\u035d");
        for (var10001 = 0; var10001 < 5; ++var10001) {
            int var46 = var10002.charAt(var10001) + '\u0001' - 68;
            int var101 = (var46 & 0xFFFF) >> 0;
            int var47 = ((var46 & 0xFFFF) >> 0 | var46 << 16) + 174;
            int var102 = (((var46 & 0xFFFF) >> 0 | var46 << 16) + 174 & 0xFFF8) >> 3;
            char var48 = (char)(((var101 | var46 << 16) + 174 & 0xFFF8) >> 3 | ((var46 & 0xFFFF) >> 0 | var46 << 16) + 174 << 13);
            var10002.setCharAt(var10001, (char)(var102 | var47 << 13));
        }
        NumberSetting var11 = new NumberSetting(var10002.toString(), 0.0, 1000.0, 0.0, 1.0);
        int var26 = 0;
        var37 = new StringBuilder("\u2255\u32d5\u3655\u30d5\u3cd5\u1055\u3155\u32d5\u3a55\u3bd5\u32d5\u32d5\u3755\u1055\u31d5\u3655\u34d5\u31d5\u35d5\u39d5\u1055\u34d5\u3755\u1055\u36d5\u34d5\u3655\u3655\u34d5\u39d5\u32d5\u31d5\u37d5\u3755\u3255\u39d5");
        block11: while (true) {
            var1 = -84308403;
            while (true) {
                block20: {
                    switch (((var1 ^ 0x2C5B5C22) - 1986724259 + 876162359 ^ 0x590198E6) + 486867569 + 1812855757) {
                        case 440200517: {
                            var10002 = var37;
                            if (var26 < 31) {
                                int var92 = (var37.charAt(var26) ^ '\u0001') + 18 + 106;
                                char var93 = (char)(((var92 & 0xE000) >> 13 | var92 << 3) + 66);
                                var37.setCharAt(var26, (char)(((var92 & 0xE000) >> 13 | var92 << 3) + 66));
                                ++var26;
                                break block20;
                            } else {
                                var1 = 1175046593;
                                break;
                            }
                        }
                        default: {
                            var10002 = var37;
                            if (var26 < 36) {
                                int var79 = (var37.charAt(var26) - 51 - 110 ^ 0x5A) + 18;
                                char var80 = (char)((var79 & 0xFF80) >> 7 | var79 << 9);
                                var37.setCharAt(var26, (char)((var79 & 0xFF80) >> 7 | var79 << 9));
                                ++var26;
                                continue block11;
                            }
                            var1 = -761206919;
                        }
                    }
                    switch (((var1 + 627593542 ^ 0x73C9DC8D ^ 0x301426FF) + 21505443 ^ 0x3E3EC3B6) - 128458511) {
                        case 270443935: {
                            var10000.rdi = var11.oih(var10002.toString());
                            var10002 = new StringBuilder("\u2716\u9f16\ufb16\u8716\u8f16\u9316\udf16");
                            for (var10001 = 0; var10001 < 7; ++var10001) {
                                char var58 = var10002.charAt(var10001);
                                int var105 = (var58 & '\u0000') >> 16;
                                int var59 = ((var58 & '\u0000') >> 16 | var58 << 0) + 160 + 75;
                                int var106 = (((var58 & '\u0000') >> 16 | var58 << 0) + 160 + 75 & 0xFC00) >> 10;
                                char var60 = (char)((((var105 | var58 << 0) + 160 + 75 & 0xFC00) >> 10 | ((var58 & '\u0000') >> 16 | var58 << 0) + 160 + 75 << 6) ^ 0xB);
                                var10002.setCharAt(var10001, (char)((var106 | var59 << 6) ^ 0xB));
                            }
                            EnumSetting<MouseButton> var16 = new EnumSetting<MouseButton>(var10002.toString(), MouseButton.duj, MouseButton.class);
                            int var32 = 0;
                            var37 = new StringBuilder("\u1c02\u6002\u6402\u4c02\u6002\u4003\u7402\u7c02\u9402\u8c02\u5402\u4003\u4802\u9402\u9002\u9002\u7c02\u7802\u8c02\u4003\u9002\u7c02\u4003\u4402\u9402\u9002\u7c02\u7403\u4c02\u7002\u6402\u4c02\u6c02");
                            while (true) {
                                if (var32 >= 33) {
                                    this.jw = var16.nx(var37.toString());
                                    this.up = 0L;
                                    this.addSettings(this.mn, this.wb, this.rdi, this.jw);
                                    return;
                                }
                                int var87 = var37.charAt(var32) ^ '\u0001';
                                char var90 = (char)(((((((var87 & 0xF000) >> 12 | var87 << 4) & 0xFFE0) >> 5 | ((var87 & 0xF000) >> 12 | var87 << 4) << 11) & 0xFE00) >> 9 | ((((var87 & 0xF000) >> 12 | var87 << 4) & 0xFFE0) >> 5 | ((var87 & 0xF000) >> 12 | var87 << 4) << 11) << 7) - 112);
                                var37.setCharAt(var32, (char)(((((((var87 & 0xF000) >> 12 | var87 << 4) & 0xFFE0) >> 5 | ((var87 & 0xF000) >> 12 | var87 << 4) << 11) & 0xFE00) >> 9 | ((((var87 & 0xF000) >> 12 | var87 << 4) & 0xFFE0) >> 5 | ((var87 & 0xF000) >> 12 | var87 << 4) << 11) << 7) - 112));
                                ++var32;
                            }
                        }
                    }
                    var10000.wb = var11.oih(var10002.toString());
                    var10000 = this;
                    var10002 = new StringBuilder("\u601b\u0010\u2017\uc010\u6017\ua017");
                    for (var10001 = 0; var10001 < 6; ++var10001) {
                        int var54 = (var10002.charAt(var10001) ^ 0x8C) + 139 - 43 - 239;
                        char var55 = (char)((var54 & 0xE000) >> 13 | var54 << 3);
                        var10002.setCharAt(var10001, (char)((var54 & 0xE000) >> 13 | var54 << 3));
                    }
                    var11 = new NumberSetting(var10002.toString(), 0.0, 100.0, 100.0, 1.0);
                    var26 = 0;
                    var37 = new StringBuilder("\u1f85\ubf89\udf86\u7f88\u1f89\u5f89\udf7e\u9f88\u7f89\udf7e\u1f89\u3f88\udf89\u1f89\u1f88\udf89\u7f88\u9f89\udf7e\udf81\ubf88\u5f89\uff8b\u1f89\u5f89\u7f88\u3f8b\udf86\u9f89\u5f89\uff81");
                }
                var1 = 637603951;
            }
            break;
        }
    }

    @Override
    public void onEnable() {
        this.up = System.currentTimeMillis();
        super.onEnable();
    }

    @Override
    public void onDisable() {
        super.onDisable();
    }

    @EventHandler
    public void gd(WorldTickEvent var1) {
        int var4 = -1634325609;
        if (this.mc.field_1724 != null) {
            var4 = 2069871931;
            block9: while (true) {
                switch ((var4 ^ 0x11B1FCEA ^ 0x4EA722EF) - 1013457578 - 1261205402 ^ 0x19C3A5EE ^ 0x4400F57E) {
                    case -1049126806: {
                        if (this.mc.field_1755 != null) {
                            return;
                        }
                        var4 = 1847950274;
                        continue block9;
                    }
                    default: {
                        long var2 = System.currentTimeMillis();
                        if ((float)(var2 - this.up) < this.wb.ati()) {
                            return;
                        }
                        var4 = 1337453859;
                        block10: while (true) {
                            switch (((var4 ^ 0xD8EB2C4) - 1195020468 + 250466296 + 184945568 ^ 0x23FA4FC6) - 1568471066) {
                                case -1905806700: {
                                    if (this.jw.zke(MouseButton.duj)) {
                                        this.fcl();
                                    }
                                    var4 = 1357235828;
                                    continue block10;
                                }
                                case -1235093448: {
                                    if (this.jw.zke(MouseButton.sej)) {
                                        this.jts();
                                    }
                                    var4 = 322411547;
                                    continue block10;
                                }
                                case -645141261: {
                                    if (this.rdi.fzg() < this.lnk(1, 100)) {
                                        return;
                                    }
                                    var4 = -118806464;
                                    continue block10;
                                }
                            }
                            break;
                        }
                        return;
                    }
                    case -195273965: 
                }
                if (this.mc.field_1765 == null) {
                    return;
                }
                var4 = 1489838542;
            }
        }
    }

    public void jts() {
        int var3 = -1212072332;
        class_1792 var1 = this.mc.field_1724.method_6047().method_7909();
        class_1792 var2 = this.mc.field_1724.method_6079().method_7909();
        if (!var1.method_57347().method_57832(class_9334.field_50075)) {
            var3 = 1013735766;
            block6: while (true) {
                switch ((var3 + 394303415 + 129519045 + 2144087833 ^ 0x38F2ADF7) + 1581328321 - 2038354585) {
                    case -1507536332: {
                        if (!(var1 instanceof class_1811) && !(var2 instanceof class_1811)) {
                            var3 = 556437900;
                            continue block6;
                        }
                        var3 = 1270959321;
                        continue block6;
                    }
                    default: {
                        return;
                    }
                    case -934924988: {
                        if (var2.method_57347().method_57832(class_9334.field_50075)) {
                            return;
                        }
                        var3 = 1519107174;
                        continue block6;
                    }
                    case -576757506: {
                        if (this.mn.ax() && GLFW.glfwGetMouseButton((long)this.mc.method_22683().method_4490(), (int)1) != 1) {
                            return;
                        }
                        var3 = -1437809927;
                        continue block6;
                    }
                    case 1449512865: 
                }
                break;
            }
            class_304.method_1420((class_3675.class_306)class_3675.class_307.field_1672.method_1447(1));
            this.up = System.currentTimeMillis();
            return;
        }
    }

    public void fcl() {
        int var1 = 432731071;
        if (this.mc.field_1765.method_17783() != class_239.class_240.field_1332) {
            var1 = -1364460049;
            block4: while (true) {
                switch (((var1 ^ 0x6CBD4713) + 440976258 + 1451247281 ^ 0x6E07A461) - 1857999742 - 215346669) {
                    case -735838949: {
                        if (this.mn.ax() && GLFW.glfwGetMouseButton((long)this.mc.method_22683().method_4490(), (int)0) != 1) {
                            return;
                        }
                        var1 = 1535356526;
                        continue block4;
                    }
                    case -515661853: {
                        if (this.mc.field_1724.method_6115()) {
                            return;
                        }
                        var1 = -599042137;
                        continue block4;
                    }
                }
                break;
            }
            class_304.method_1420((class_3675.class_306)class_3675.class_307.field_1672.method_1447(0));
            return;
        }
    }

    public int lnk(int var1, int var2) {
        return var1 + (int)(Math.random() * (double)(var2 - var1 + 1));
    }
}

