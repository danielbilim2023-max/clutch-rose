/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1661
 *  net.minecraft.class_1802
 */
package kr;

import java.lang.invoke.LambdaMetafactory;
import java.util.Objects;
import java.util.function.Supplier;
import kr.BooleanSetting;
import kr.EventHandler;
import kr.HudRenderEvent;
import kr.InventoryUtil;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.Setting;
import net.minecraft.class_1661;
import net.minecraft.class_1802;

public class AutoDoubleHand
extends Module {
    public BooleanSetting tsx;
    public BooleanSetting puj;
    public BooleanSetting wpx;
    public NumberSetting wwi;
    public boolean mkw;
    public boolean chhn;

    /*
     * Unable to fully structure code
     */
    public AutoDoubleHand() {
        super("", "", -1, ModuleCategory.COMBAT);
        var1 = -1506830246;
        var10002 = new StringBuilder("\u5ec0\u6bc0\u6b80\u6a40\u5680\u5f80\u6a40\u6bc0\u6700\u6980\u67c0\u5680\u6080\u66c0\u6a00\u6780");
        for (var10001 = 0; var10001 < 16; ++var10001) {
            var33 = var10002.charAt(var10001);
            var34 = (char)(((var33 & 65472) >> 6 | var33 << 10) - 239 + 100 - 10 - 165);
            var10002.setCharAt(var10001, (char)(((var33 & 65472) >> 6 | var33 << 10) - 239 + 100 - 10 - 165));
        }
        var6 = var10002.toString();
        var36 = new StringBuilder("\ue88d\ub88e\ub48e\ua08e\u988e\u688e\ub48e\u888e\u708e\u688e\u948e\u948e\uc88e\u648d\u988e\u688e\u9c8e\u688e\u808e\u788e\ub08e\u648d\ub48e\ua08e\ub48e\u788e\u988e\ub08e\u648d\u888e\u9c8e\u648d\ua08e\u7c8e\u7c8e\u848e\u688e\u9c8e\u748e");
        for (var19 = 0; var19 < 39; ++var19) {
            var63 = var36.charAt(var19) - 145;
            var10006 = (var63 & 57344) >> 13;
            var64 = (var63 & 57344) >> 13 | var63 << 3;
            var106 = (((var63 & 57344) >> 13 | var63 << 3) & 57344) >> 13;
            var65 = (char)((((var10006 | var63 << 3) & 57344) >> 13 | ((var63 & 57344) >> 13 | var63 << 3) << 3) + 155 + 109);
            var36.setCharAt(var19, (char)((var106 | var64 << 3) + 155 + 109));
        }
        this.name = var6;
        this.description = var36.toString();
        var10000 = this;
        var10002 = new StringBuilder("\u803a\uc043C\u8042\u8044\uc031\u803e\uc043DC\uc044\uc042");
        for (var10001 = 0; var10001 < 12; ++var10001) {
            var39 = var10002.charAt(var10001);
            var93 = (var39 & '\u0000') >> 16;
            var40 = ((var39 & '\u0000') >> 16 | var39 << 0) + 177 - 186;
            var94 = (((var39 & '\u0000') >> 16 | var39 << 0) + 177 - 186 & 49152) >> 14;
            var41 = (char)((((var93 | var39 << 0) + 177 - 186 & 49152) >> 14 | ((var39 & '\u0000') >> 16 | var39 << 0) + 177 - 186 << 2) - 131);
            var10002.setCharAt(var10001, (char)((var94 | var40 << 2) - 131));
        }
        var9 = new BooleanSetting(var10002.toString(), false);
        var23 = 0;
        var36 = new StringBuilder("\u303b\ud037\u7037\u3037\u3030\u3031\ud03e\uf037\u9037\ud03e\uf031\ub030\u7031\ub03f\u1031\u7037\ud03e\u1037\u5030\ub030\u3037\u3030\uf037\u9030\ub037\ud03e\ub031\uf037\u5031\ud037\ud03e\uf036\ud03e\u3031\ud037\uf037\u7037\u5030\u5037");
        block11: while (true) {
            var1 = 1818320048;
            while (true) {
                block18: {
                    block19: {
                        switch ((var1 ^ 495155011 ^ 1426507903 ^ 160569346) - 328774883 - 2053459212 ^ 237805746) {
                            default: {
                                var10002 = var36;
                                if (var23 < 39) {
                                    var87 = var36.charAt(var23) ^ 60;
                                    var112 = (var87 & 61440) >> 12;
                                    var88 = ((var87 & 61440) >> 12 | var87 << 4) + 167;
                                    var113 = (((var87 & 61440) >> 12 | var87 << 4) + 167 & 65534) >> 1;
                                    var89 = (char)((((var112 | var87 << 4) + 167 & 65534) >> 1 | ((var87 & 61440) >> 12 | var87 << 4) + 167 << 15) - 74);
                                    var36.setCharAt(var23, (char)((var113 | var88 << 15) - 74));
                                    ++var23;
                                    continue block11;
                                }
                                var1 = 1321684153;
                                break;
                            }
                            case -1518428495: {
                                var10002 = var36;
                                if (var23 >= 30) ** GOTO lbl57
                                var36.setCharAt(var23, (char)((var36.charAt(var23) - 200 ^ 240) - 27 - 7 ^ 105));
                                ++var23;
                                break block18;
lbl57:
                                // 1 sources

                                var1 = 204099350;
                                break;
                            }
                            case -648680068: {
                                var10002 = var36;
                                if (var23 >= 34) ** GOTO lbl70
                                var70 = var36.charAt(var23) - 65;
                                var107 = (var70 & 65024) >> 9;
                                var71 = (var70 & 65024) >> 9 | var70 << 7;
                                var108 = (((var70 & 65024) >> 9 | var70 << 7) & 32768) >> 15;
                                var72 = (char)(((((var107 | var70 << 7) & 32768) >> 15 | ((var70 & 65024) >> 9 | var70 << 7) << 1) ^ 143) + 27);
                                var36.setCharAt(var23, (char)(((var108 | var71 << 1) ^ 143) + 27));
                                ++var23;
                                break block19;
lbl70:
                                // 1 sources

                                var1 = -2096323443;
                            }
                        }
                        switch (((var1 ^ 1441872079) - 119111903 ^ 1907697098 ^ 57362649 ^ 1932401399) + 1582198245) {
                            case -1317015805: {
                                var10000.puj = var9.aud(var10002.toString());
                                var10000 = this;
                                var10002 = new StringBuilder("\u9b8b\u178c\u0f8b\uaf8b\u038c\u138c\u1f8c\ubf8b\u2f8c");
                                for (var10001 = 0; var10001 < 9; ++var10001) {
                                    var59 = var10002.charAt(var10001) + 122;
                                    var60 = (char)(((var59 & 64512) >> 10 | var59 << 6) - 99 - 171 ^ 22);
                                    var10002.setCharAt(var10001, (char)(((var59 & 64512) >> 10 | var59 << 6) - 99 - 171 ^ 22));
                                }
                                var9 = new BooleanSetting(var10002.toString(), false);
                                var23 = 0;
                                var36 = new StringBuilder("\ub741\ud341\uc141\ud641\uc741\uc241\uc541\ud741\u8a41\ud641\udb41\u8a41\ud641\udb41\ud641\uc541\udd41\u8a41\uc141\uc441\u8a41\ude41\udb41\ud341\u8a41\udb41\udc41\u8a41\uc241\uc541\uc941\ude41\ud641\uc241");
                                break;
                            }
                            default: {
                                var10000.wpx = var9.aud(var10002.toString());
                                var10002 = new StringBuilder("\ue147\ubb47\ub347\ua947\u9947\ua147");
                                for (var10001 = 0; var10001 < 6; ++var10001) {
                                    var53 = var10002.charAt(var10001) - 96 - 230;
                                    var54 = (char)((((var53 & 65024) >> 9 | var53 << 7) ^ 248) + 64);
                                    var10002.setCharAt(var10001, (char)((((var53 & 65024) >> 9 | var53 << 7) ^ 248) + 64));
                                }
                                var14 = new NumberSetting(var10002.toString(), 1.0, 20.0, 2.0, 1.0);
                                var36 = new StringBuilder("\u474b\u644b\u604b\u6b4b\u734b\u674b\u1f4b\u734b\u6e4b\u1f4b\u734b\u714b\u684b\u664b\u664b\u644b\u714b\u1f4b\u604b\u734b");
                                for (var29 = 0; var29 < 20; ++var29) {
                                    var81 = var36.charAt(var29) ^ 116;
                                    var84 = (char)((((((var81 & 65535) >> 0 | var81 << 16) + 193 & 63488) >> 11 | ((var81 & 65535) >> 0 | var81 << 16) + 193 << 5) & 57344) >> 13 | ((((var81 & 65535) >> 0 | var81 << 16) + 193 & 63488) >> 11 | ((var81 & 65535) >> 0 | var81 << 16) + 193 << 5) << 3);
                                    var36.setCharAt(var29, (char)((((((var81 & 65535) >> 0 | var81 << 16) + 193 & 63488) >> 11 | ((var81 & 65535) >> 0 | var81 << 16) + 193 << 5) & 57344) >> 13 | ((((var81 & 65535) >> 0 | var81 << 16) + 193 & 63488) >> 11 | ((var81 & 65535) >> 0 | var81 << 16) + 193 << 5) << 3));
                                }
                                var4 = this.wwi = var14.oih(var36.toString());
                                var15 = this.wpx;
                                Objects.requireNonNull(var15);
                                var4.visible((Supplier<Object>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, ax(), ()Ljava/lang/Object;)((BooleanSetting)var15));
                                this.addSettings(new Setting[]{this.tsx, this.puj, this.wpx, this.wwi});
                                this.mkw = false;
                                this.chhn = false;
                                return;
                            }
                            case 1950020184: {
                                var10000.tsx = var9.aud(var10002.toString());
                                var10000 = this;
                                var10002 = new StringBuilder("\u00b6\u00f8\u0174\u00d4\u00f6\u0114");
                                for (var10001 = 0; var10001 < 6; ++var10001) {
                                    var48 = var10002.charAt(var10001) + 97 - 7;
                                    var97 = (var48 & 63488) >> 11;
                                    var49 = (var48 & 63488) >> 11 | var48 << 5;
                                    var98 = (((var48 & 63488) >> 11 | var48 << 5) & 65472) >> 6;
                                    var50 = (char)((((var97 | var48 << 5) & 65472) >> 6 | ((var48 & 63488) >> 11 | var48 << 5) << 10) ^ 199);
                                    var10002.setCharAt(var10001, (char)((var98 | var49 << 10) ^ 199));
                                }
                                var9 = new BooleanSetting(var10002.toString(), false);
                                var23 = 0;
                                var36 = new StringBuilder("\u0174\u0178\u019a\u0197\u01a4\u019b\u01a6\u0194\u0163\u0197\u01a0\u0163\u01a2\u0163\u0197\u01a0\u0197\u01a6\u019e\u0163\u019a\u0189\u0163\u018a\u01a0\u0196\u0163\u0193\u01a0\u0193");
                                break block18;
                            }
                        }
                    }
                    var1 = 610330755;
                    continue;
                }
                var1 = 2017958092;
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
    public void pb(HudRenderEvent var1) {
        int var3 = -2012591925;
        if (this.mc.field_1724 != null) {
            class_1661 var2 = this.mc.field_1724.method_31548();
            if (!this.tsx.ax() || !this.mc.field_1724.method_6039()) {
                var3 = 357565960;
                block6: while (true) {
                    switch ((var3 + 1051732950 + 975367332 - 726372951 + 1381341855 ^ 0x1118B624) - 657563068) {
                        case -320752858: {
                            if ((double)this.mc.field_1724.method_6032() > this.wwi.apn()) {
                                this.mkw = false;
                            }
                            var3 = -261661601;
                            continue block6;
                        }
                        case 866205311: {
                            if ((double)this.mc.field_1724.method_6032() <= this.wwi.apn() && this.wpx.ax() && !this.mkw) {
                                this.mkw = true;
                                InventoryUtil.vzb(class_1802.field_8288);
                            }
                            var3 = 1697564164;
                            continue block6;
                        }
                        case 1192410456: {
                            if (this.mc.field_1724.method_6079().method_7909() == class_1802.field_8288) {
                                this.chhn = false;
                            }
                            var3 = -1410512547;
                            continue block6;
                        }
                        default: {
                            return;
                        }
                        case 2097410866: 
                    }
                    if (this.mc.field_1724.method_6079().method_7909() != class_1802.field_8288 && this.puj.ax() && !this.chhn) {
                        this.chhn = true;
                        InventoryUtil.vzb(class_1802.field_8288);
                    }
                    var3 = -545272722;
                }
            }
        }
    }
}

