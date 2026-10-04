/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1657
 *  net.minecraft.class_1802
 *  net.minecraft.class_437
 *  net.minecraft.class_490
 */
package kr;

import kr.EventHandler;
import kr.FakeInventoryScreen;
import kr.InputUtil;
import kr.InventoryUtil;
import kr.KeybindSetting;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.Setting;
import kr.WorldTickEvent;
import net.minecraft.class_1657;
import net.minecraft.class_1802;
import net.minecraft.class_437;
import net.minecraft.class_490;

public class AutoLoot
extends Module {
    public KeybindSetting vi;
    public NumberSetting xl;
    public NumberSetting yld;
    public int hb;

    /*
     * Unable to fully structure code
     */
    public AutoLoot() {
        super("", "", -1, ModuleCategory.MISC);
        var1 = 1396592868;
        var10002 = new StringBuilder("\u2a40\u3440\u33c0\u3140\ud9ff\u2fc0\u3140\u3140\u33c0");
        for (var10001 = 0; var10001 < 9; ++var10001) {
            var27 = var10002.charAt(var10001);
            var30 = (char)(((((((var27 & 65472) >> 6 | var27 << 10) ^ 161) + 122 & 63488) >> 11 | (((var27 & 65472) >> 6 | var27 << 10) ^ 161) + 122 << 5) & 65472) >> 6 | (((((var27 & 65472) >> 6 | var27 << 10) ^ 161) + 122 & 63488) >> 11 | (((var27 & 65472) >> 6 | var27 << 10) ^ 161) + 122 << 5) << 10);
            var10002.setCharAt(var10001, (char)(((((((var27 & 65472) >> 6 | var27 << 10) ^ 161) + 122 & 63488) >> 11 | (((var27 & 65472) >> 6 | var27 << 10) ^ 161) + 122 << 5) & 65472) >> 6 | (((((var27 & 65472) >> 6 | var27 << 10) ^ 161) + 122 & 63488) >> 11 | (((var27 & 65472) >> 6 | var27 << 10) ^ 161) + 122 << 5) << 10));
        }
        var5 = var10002.toString();
        var32 = new StringBuilder("\u1355\u5352\u4352\uf353\ud353\u1353\u4352\u9353\u3353\u1353\uc353\uc353\u9352\u035f\uc355\uf353\uf353\u4352\u3352\u035f\u6353\uf353\u2352\u035f\u9352\uf353\u5352");
        for (var15 = 0; var15 < 27; ++var15) {
            var56 = var32.charAt(var15) - 98 ^ 59;
            var10006 = (var56 & 65532) >> 2;
            var57 = ((var56 & 65532) >> 2 | var56 << 14) - 177;
            var97 = (((var56 & 65532) >> 2 | var56 << 14) - 177 & 64512) >> 10;
            var58 = (char)(((var10006 | var56 << 14) - 177 & 64512) >> 10 | ((var56 & 65532) >> 2 | var56 << 14) - 177 << 6);
            var32.setCharAt(var15, (char)(var97 | var57 << 6));
        }
        this.name = var5;
        this.description = var32.toString();
        var10002 = new StringBuilder("\u0328\u02ec\u030a\u02f8\u030e\u02e8\u030a\u02f0\u0262\u033c\u02f0\u0398");
        for (var10001 = 0; var10001 < 12; ++var10001) {
            var35 = var10002.charAt(var10001);
            var36 = (char)((((var35 & 65534) >> 1 | var35 << 15) - 235 ^ 33) - 66 - 5);
            var10002.setCharAt(var10001, (char)((((var35 & 65534) >> 1 | var35 << 15) - 235 ^ 33) - 66 - 5));
        }
        var8 = new KeybindSetting(var10002.toString(), 71, false);
        var32 = new StringBuilder("\u9ffc\ueffe\udffe\u5ffd\u1ff9\u5ffe\u9ffe\u8ffe\u2ffe\u1ff9\uaffe\u4ffd\u8fff\u1ff9\u5ffe\ueffe\u1ff9\udffe\ueffe\ueffe\u5ffe");
        for (var19 = 0; var19 < 21; ++var19) {
            var62 = var32.charAt(var19);
            var98 = (var62 & 57344) >> 13;
            var63 = (var62 & 57344) >> 13 | var62 << 3;
            var99 = (((var62 & 57344) >> 13 | var62 << 3) & 32768) >> 15;
            var62 = (char)(((((var98 | var62 << 3) & 32768) >> 15 | ((var62 & 57344) >> 13 | var62 << 3) << 1) ^ 63 ^ 54) + 136);
            var32.setCharAt(var19, (char)(((var99 | var63 << 1) ^ 63 ^ 54) + 136));
        }
        this.vi = var8.cs(var32.toString());
        var10000 = this;
        var10002 = new StringBuilder("\u5b25\u1325\u1d25\u1325\u1b25\u2b25\u1b25\u8125\u6925\u1f25\u2925\u0b25\u1b25\u2725");
        for (var10001 = 0; var10001 < 14; ++var10001) {
            var41 = var10002.charAt(var10001) - 127 - 116;
            var88 = (var41 & 49152) >> 14;
            var42 = ((var41 & 49152) >> 14 | var41 << 2) ^ 203;
            var89 = ((((var41 & 49152) >> 14 | var41 << 2) ^ 203) & 63488) >> 11;
            var43 = (char)((((var88 | var41 << 2) ^ 203) & 63488) >> 11 | (((var41 & 49152) >> 14 | var41 << 2) ^ 203) << 5);
            var10002.setCharAt(var10001, (char)(var89 | var42 << 5));
        }
        var11 = new NumberSetting(var10002.toString(), 1.0, 15.0, 0.0, 1.0);
        var23 = 0;
        var32 = new StringBuilder("\u9e00\ud600\ue000\ud600\ude00\uee00\ude00\u4400\uac00\ue200\uec00\uce00\ude00\uea00\u4400\uec00\ue200\u4400\ucc00\ue800\ue200\ue400");
        block11: while (true) {
            var1 = -2102885381;
            while (true) {
                block15: {
                    switch (((var1 + 2124876619 ^ 2031539638) + 256153186 + 800667330 ^ 1584121401) - 497930554) {
                        case -879813389: {
                            var10002 = var32;
                            if (var23 < 22) {
                                var75 = var32.charAt(var23);
                                var101 = (var75 & 65535) >> 0;
                                var76 = (var75 & 65535) >> 0 | var75 << 16;
                                var102 = (((var75 & 65535) >> 0 | var75 << 16) & 49152) >> 14;
                                var75 = ((var101 | var75 << 16) & 49152) >> 14 | ((var75 & 65535) >> 0 | var75 << 16) << 2;
                                var101 = ((var102 | var76 << 2) & 63488) >> 11;
                                var78 = ((var102 | var76 << 2) & 63488) >> 11 | var75 << 5;
                                var104 = ((((var102 | var76 << 2) & 63488) >> 11 | var75 << 5) & 65535) >> 0;
                                var79 = (char)((((var101 | var75 << 5) & 65535) >> 0 | (((var102 | var76 << 2) & 63488) >> 11 | var75 << 5) << 16) - 2);
                                var32.setCharAt(var23, (char)((var104 | var78 << 16) - 2));
                                ++var23;
                                continue block11;
                            }
                            var1 = -1183638532;
                            break;
                        }
                        default: {
                            var10002 = var32;
                            if (var23 >= 22) ** GOTO lbl80
                            var69 = var32.charAt(var23) ^ 78;
                            var70 = (char)(((var69 & 32768) >> 15 | var69 << 1) - 174 ^ 28 ^ 246);
                            var32.setCharAt(var23, (char)(((var69 & 32768) >> 15 | var69 << 1) - 174 ^ 28 ^ 246));
                            ++var23;
                            break block15;
lbl80:
                            // 1 sources

                            var1 = 1620891223;
                        }
                    }
                    switch (((var1 ^ 1661431527) + 1399215514 + 293720063 ^ 1936439576 ^ 1070899610) - 2084121598) {
                        default: {
                            var10000.yld = var11.oih(var10002.toString());
                            this.addSettings(new Setting[]{this.xl, this.yld, this.vi});
                            return;
                        }
                        case -139831752: 
                    }
                    var10000.xl = var11.oih(var10002.toString());
                    var10000 = this;
                    var10002 = new StringBuilder("\uc026\uc030\u4036\uc030\uc036\uc03a\uc036\u400f\u4027\uc032\uc02c\u4034\u4031\uc035");
                    for (var10001 = 0; var10001 < 14; ++var10001) {
                        var49 = var10002.charAt(var10001);
                        var91 = (var49 & 64512) >> 10;
                        var50 = (((var49 & 64512) >> 10 | var49 << 6) ^ 165) + 67 + 72;
                        var92 = ((((var49 & 64512) >> 10 | var49 << 6) ^ 165) + 67 + 72 & 65504) >> 5;
                        var51 = (char)((((var91 | var49 << 6) ^ 165) + 67 + 72 & 65504) >> 5 | (((var49 & 64512) >> 10 | var49 << 6) ^ 165) + 67 + 72 << 11);
                        var10002.setCharAt(var10001, (char)(var92 | var50 << 11));
                    }
                    var11 = new NumberSetting(var10002.toString(), 1.0, 15.0, 0.0, 1.0);
                    var23 = 0;
                    var32 = new StringBuilder("\u80e4\u80d6\u00d7\u80d6\u80d4\u80e8\u80d4\u00f2\u00fa\u80d0\u80d2\u00ed\u00d4\u80ed\u00f2\u00e8\u80d7\u00f2\u00d0\u00ed\u80d7\u00ea");
                }
                var1 = 845771846;
            }
            break;
        }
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
        int var4 = -1254463029;
        if (InputUtil.mc(this.vi.fh())) {
            class_437 class_4372 = this.mc.field_1755;
            if (class_4372 instanceof class_490) {
                class_490 var2 = (class_490)class_4372;
                var4 = -1791616747;
                while (true) {
                    switch ((var4 + 838666705 ^ 0x226A6B32 ^ 0x64A9B9F3) - 1705725946 + 2004153961 + 1829858901) {
                        default: {
                            InventoryUtil.lcg(class_1802.field_8288, var2, this.xl.fzg());
                            InventoryUtil.lcg(class_1802.field_8634, var2, this.yld.fzg());
                            return;
                        }
                        case 13370603: 
                    }
                    if (this.hb > 0) {
                        --this.hb;
                        return;
                    }
                    var4 = -785895201;
                }
            }
            this.mc.method_1507((class_437)new FakeInventoryScreen((class_1657)this.mc.field_1724));
        }
    }
}

