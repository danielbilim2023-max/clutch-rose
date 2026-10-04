/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_3532
 *  net.minecraft.class_5498
 */
package kr;

import java.lang.invoke.LambdaMetafactory;
import java.util.Objects;
import java.util.function.Supplier;
import kr.BooleanSetting;
import kr.CameraMode;
import kr.EnumSetting;
import kr.EventHandler;
import kr.Freecam;
import kr.HudRenderEvent;
import kr.InputUtil;
import kr.KryptonClient;
import kr.LerpMode;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.Setting;
import kr.WorldTickEvent;
import net.minecraft.class_3532;
import net.minecraft.class_5498;

public class FreeLook
extends Module {
    public static boolean nn;
    public EnumSetting jw;
    public NumberSetting iaa;
    public EnumSetting je;
    public BooleanSetting sv;
    public BooleanSetting eo;
    public BooleanSetting zrg;
    public NumberSetting nvh;
    public BooleanSetting osm;
    public float bmd;
    public float beu;
    public float ziv;
    public float tap;
    public float tzt;
    public float oa;
    public class_5498 qp;

    /*
     * Unable to fully structure code
     */
    public FreeLook() {
        super("", "", -1, ModuleCategory.RENDER);
        var1 = 2122292736;
        var10002 = new StringBuilder("\u3004\u1001\u2801\u2801\u87fe\ue003\uf800\uf800\u5801");
        for (var10001 = 0; var10001 < 9; ++var10001) {
            var57 = var10002.charAt(var10001);
            var58 = (char)((((var57 & 63488) >> 11 | var57 << 5) - 28 ^ 25 ^ 81) + 36);
            var10002.setCharAt(var10001, (char)((((var57 & 63488) >> 11 | var57 << 5) - 28 ^ 25 ^ 81) + 36));
        }
        var10 = var10002.toString();
        var60 = new StringBuilder("\u0095\u806a\u806alxv\u80a4ylw\u80a4\u8076l\u80a4\u806allj\u80a4\u0085\u806dlw\u806b\u806e\u80a4ylw\u80a4xq\u8076\u8070lw\u8076\u80a4kl\u8077q\u806bp\u80a4ylw\u806d\u80a4\u8070o\u0085\u806e");
        for (var33 = 0; var33 < 54; ++var33) {
            var113 = var60.charAt(var33) - 42 ^ 116;
            var10006 = (var113 & 57344) >> 13;
            var114 = (var113 & 57344) >> 13 | var113 << 3;
            var204 = (((var113 & 57344) >> 13 | var113 << 3) & 65532) >> 2;
            var115 = (char)((((var10006 | var113 << 3) & 65532) >> 2 | ((var113 & 57344) >> 13 | var113 << 3) << 14) + 3);
            var60.setCharAt(var33, (char)((var204 | var114 << 14) + 3));
        }
        this.name = var10;
        this.description = var60.toString();
        var10002 = new StringBuilder("\u984b\u986d\u9862\u9863");
        for (var10001 = 0; var10001 < 4; ++var10001) {
            var63 = var10002.charAt(var10001);
            var172 = (var63 & 65472) >> 6;
            var64 = (var63 & 65472) >> 6 | var63 << 10;
            var173 = (((var63 & 65472) >> 6 | var63 << 10) & 65528) >> 3;
            var65 = (((var172 | var63 << 10) & 65528) >> 3 | ((var63 & 65472) >> 6 | var63 << 10) << 13) + 180;
            var172 = ((var173 | var64 << 13) + 180 & 0) >> 16;
            var66 = ((var173 | var64 << 13) + 180 & 0) >> 16 | var65 << 0;
            var175 = ((((var173 | var64 << 13) + 180 & 0) >> 16 | var65 << 0) & 65408) >> 7;
            var67 = (char)(((var172 | var65 << 0) & 65408) >> 7 | (((var173 | var64 << 13) + 180 & 0) >> 16 | var65 << 0) << 9);
            var10002.setCharAt(var10001, (char)(var175 | var66 << 9));
        }
        this.jw = new EnumSetting<CameraMode>(var10002.toString(), CameraMode.CAMERA, CameraMode.class);
        var10000 = this;
        var10002 = new StringBuilder("\uff19\uff0b\ufef2\ufef9\uff0f\ufef8\uff0f\ufefa\uff0f\ufef8\ufeff");
        for (var10001 = 0; var10001 < 11; ++var10001) {
            var10002.setCharAt(var10001, (char)((var10002.charAt(var10001) - 103 + 209 + 38 ^ 49) + 187));
        }
        var15 = new NumberSetting(var10002.toString(), 1.0, 10.0, 3.0, 1.0);
        var39 = 0;
        var60 = new StringBuilder("\u9081\u9701\u96a1\u9e01\u9701\u9721\u96e1\u9701\u96a1\u9441\u9e01\u9481\u9701\u96a1\u9e01\u9461\u96a1\u97c1\u9461\u9721\u9481\u9721\u94c1\u9721\u9481\u9521\u9f81\u9e01\u9481\u9701\u96a1\u9e01\u9701\u9721\u96e1\u9701\u96a1\u9441\u9e01\u9481\u9701\u96a1\u9e01\u9441\u97e1\u9481\u9621\u9481\u9721\u97e1\u97c1\u9e01\u9461\u9401\u96a1\u96a1\u9681");
        block20: while (true) {
            var1 = -1837123857;
            while (true) {
                block34: {
                    switch (((var1 ^ 1507034151) - 1941377285 - 2083646351 - 865402518 ^ 670516149) - 64569097) {
                        default: {
                            var10002 = var60;
                            if (var39 < 57) {
                                var165 = var60.charAt(var39);
                                var168 = (char)(((((((var165 & 65528) >> 3 | var165 << 13) & 65472) >> 6 | ((var165 & 65528) >> 3 | var165 << 13) << 10) - 48 ^ 157) & 61440) >> 12 | (((((var165 & 65528) >> 3 | var165 << 13) & 65472) >> 6 | ((var165 & 65528) >> 3 | var165 << 13) << 10) - 48 ^ 157) << 4);
                                var60.setCharAt(var39, (char)(((((((var165 & 65528) >> 3 | var165 << 13) & 65472) >> 6 | ((var165 & 65528) >> 3 | var165 << 13) << 10) - 48 ^ 157) & 61440) >> 12 | (((((var165 & 65528) >> 3 | var165 << 13) & 65472) >> 6 | ((var165 & 65528) >> 3 | var165 << 13) << 10) - 48 ^ 157) << 4));
                                ++var39;
                                continue block20;
                            }
                            var1 = -1084218388;
                            break;
                        }
                        case -1076627895: {
                            var10002 = var60;
                            if (var39 >= 30) ** GOTO lbl68
                            var122 = var60.charAt(var39);
                            var205 = (var122 & 61440) >> 12;
                            var123 = (((var122 & 61440) >> 12 | var122 << 4) ^ 138) - 173;
                            var206 = ((((var122 & 61440) >> 12 | var122 << 4) ^ 138) - 173 & 64512) >> 10;
                            var122 = (char)(((((var205 | var122 << 4) ^ 138) - 173 & 64512) >> 10 | (((var122 & 61440) >> 12 | var122 << 4) ^ 138) - 173 << 6) - 215);
                            var60.setCharAt(var39, (char)((var206 | var123 << 6) - 215));
                            ++var39;
                            break block34;
lbl68:
                            // 1 sources

                            var1 = -1320629618;
                        }
                    }
                    switch ((var1 - 883109658 + 859313627 - 1122942397 + 1639057251 ^ 1616325837) - 27136298) {
                        default: {
                            var10000.nvh = var15.oih(var10002.toString());
                            var10000 = this;
                            var10002 = new StringBuilder("\u801a\u2021\u2020&\ua021\ue021\u601f\uc01a&\u8020\u601f\ue01a\u4021\u4026\u8026\uc027");
                            for (var10001 = 0; var10001 < 16; ++var10001) {
                                var87 = var10002.charAt(var10001);
                                var183 = (var87 & 63488) >> 11;
                                var88 = (var87 & 63488) >> 11 | var87 << 5;
                                var184 = (((var87 & 63488) >> 11 | var87 << 5) & 65532) >> 2;
                                var89 = (char)(((((var183 | var87 << 5) & 65532) >> 2 | ((var87 & 63488) >> 11 | var87 << 5) << 14) ^ 144 ^ 184) - 179);
                                var10002.setCharAt(var10001, (char)(((var184 | var88 << 14) ^ 144 ^ 184) - 179));
                            }
                            var21 = new BooleanSetting(var10002.toString(), false);
                            var47 = 0;
                            var60 = new StringBuilder("\u4878\u7079\ub079\u2879\u9079\ua079\u9879\u007f\u0879\u9079\u9079\u7879\ub879\u007f\u9079\u7879\ua079\u0879\ua079\u4879\u7879\u7079\u007f\u6079\u7879\u3879\u4879\u1879");
                            var1 = -337740886;
                            break;
                        }
                        case -1152293004: {
                            var10000.iaa = var15.oih(var10002.toString());
                            var10002 = new StringBuilder("\u2046\uc07c\uc07c\u607c\u607fB\u8079\ua07a\uc07c|");
                            for (var10001 = 0; var10001 < 10; ++var10001) {
                                var75 = var10002.charAt(var10001) ^ 54 ^ 126;
                                var76 = (char)((((var75 & 57344) >> 13 | var75 << 3) ^ 138) - 186);
                                var10002.setCharAt(var10001, (char)((((var75 & 57344) >> 13 | var75 << 3) ^ 138) - 186));
                            }
                            var18 = new EnumSetting<LerpMode>(var10002.toString(), LerpMode.ou, LerpMode.class);
                            var60 = new StringBuilder("\u0eca\u109a\u10ea\u105a\u101a\u112a\u0c0a\u109a\u10ea\u114a\u105a\u112a\u110a\u10fa\u10ca\u101a\u114a\u109a\u10fa\u10ea\u0c0a\u114a\u10fa\u0c0a\u115a\u113a\u105a\u0c0a\u106a\u10fa\u112a\u0c0a\u112a\u10fa\u114a\u101a\u114a\u109a\u10fa\u10ea");
                            for (var43 = 0; var43 < 40; ++var43) {
                                var129 = var60.charAt(var43) + 23 - 145;
                                var207 = (var129 & 65528) >> 3;
                                var130 = (var129 & 65528) >> 3 | var129 << 13;
                                var208 = (((var129 & 65528) >> 3 | var129 << 13) & 65534) >> 1;
                                var131 = (char)((((var207 | var129 << 13) & 65534) >> 1 | ((var129 & 65528) >> 3 | var129 << 13) << 15) - 153);
                                var60.setCharAt(var43, (char)((var208 | var130 << 15) - 153));
                            }
                            this.je = var18.nx(var60.toString());
                            var10000 = this;
                            var10002 = new StringBuilder("\ube61\ube2b\ube3b\ube3b\ube31\ube47\ubec9\ube85\ubea7");
                            for (var10001 = 0; var10001 < 9; ++var10001) {
                                var81 = var10002.charAt(var10001);
                                var181 = (var81 & 64512) >> 10;
                                var82 = ((var81 & 64512) >> 10 | var81 << 6) + 16;
                                var182 = (((var81 & 64512) >> 10 | var81 << 6) + 16 & 65408) >> 7;
                                var83 = (char)(((((var181 | var81 << 6) + 16 & 65408) >> 7 | ((var81 & 64512) >> 10 | var81 << 6) + 16 << 9) ^ 253) + 135);
                                var10002.setCharAt(var10001, (char)(((var182 | var82 << 9) ^ 253) + 135));
                            }
                            var21 = new BooleanSetting(var10002.toString(), true);
                            var47 = 0;
                            var60 = new StringBuilder("\u2036\ua043\ua03f\ua03f\u2042\ua03e\ua045\u201c\u202f\ua026\u2022\u201c\ua043\u2046\u2040\ua03e\u2045\ua047\ua040\ua045\ua03e\u201c\ua048\ua043\ua046\u201c\ua045\u2046\ua03c\ua048\u201c\ua040\u2043\u201c\ua024\ua045\u2046\u201c\u2044\ua03e\u2045\ua045\ua043\u2043\u201c\u2047\ua040\ua03e\ua047");
                            var1 = -2028717659;
                        }
                    }
                    block26: while (true) {
                        block35: {
                            switch ((var1 - 1316908333 - 1004234559 ^ 689773984) - 407378563 ^ 105868519 ^ 365503346) {
                                case -1361505917: {
                                    var10002 = var60;
                                    if (var47 < 49) {
                                        var159 = var60.charAt(var47);
                                        var213 = (var159 & 63488) >> 11;
                                        var160 = (var159 & 63488) >> 11 | var159 << 5;
                                        var214 = (((var159 & 63488) >> 11 | var159 << 5) & 65532) >> 2;
                                        var159 = ((var213 | var159 << 5) & 65532) >> 2 | ((var159 & 63488) >> 11 | var159 << 5) << 14;
                                        var213 = ((var214 | var160 << 14) & 32768) >> 15;
                                        var162 = (((var214 | var160 << 14) & 32768) >> 15 | var159 << 1) - 194;
                                        var216 = ((((var214 | var160 << 14) & 32768) >> 15 | var159 << 1) - 194 & 65528) >> 3;
                                        var163 = (char)(((var213 | var159 << 1) - 194 & 65528) >> 3 | (((var214 | var160 << 14) & 32768) >> 15 | var159 << 1) - 194 << 13);
                                        var60.setCharAt(var47, (char)(var216 | var162 << 13));
                                        ++var47;
                                        var1 = -2028717659;
                                        continue block26;
                                    }
                                    var1 = 1236963178;
                                    break;
                                }
                                case 601354126: {
                                    var10002 = var60;
                                    if (var47 < 28) {
                                        var147 = (var60.charAt(var47) ^ 244) - 33 - 52 - 53;
                                        var148 = (char)((var147 & 63488) >> 11 | var147 << 5);
                                        var60.setCharAt(var47, (char)((var147 & 63488) >> 11 | var147 << 5));
                                        ++var47;
                                        var1 = -337740886;
                                        continue block26;
                                    }
                                    var1 = 1785451476;
                                    break;
                                }
                                default: {
                                    var10002 = var60;
                                    if (var47 < 45) {
                                        var143 = var60.charAt(var47);
                                        var144 = (char)((((var143 & 32768) >> 15 | var143 << 1) - 242 ^ 66 ^ 57) - 117);
                                        var60.setCharAt(var47, (char)((((var143 & 32768) >> 15 | var143 << 1) - 242 ^ 66 ^ 57) - 117));
                                        ++var47;
                                        var1 = -266443471;
                                        continue block26;
                                    }
                                    var1 = 2038893506;
                                    break;
                                }
                                case 897479005: {
                                    var10002 = var60;
                                    if (var47 >= 65) ** GOTO lbl173
                                    var138 = var60.charAt(var47) ^ 246;
                                    var209 = (var138 & 65534) >> 1;
                                    var139 = (var138 & 65534) >> 1 | var138 << 15;
                                    var210 = (((var138 & 65534) >> 1 | var138 << 15) & 32768) >> 15;
                                    var140 = (char)((((var209 | var138 << 15) & 32768) >> 15 | ((var138 & 65534) >> 1 | var138 << 15) << 1) ^ 150 ^ 145);
                                    var60.setCharAt(var47, (char)((var210 | var139 << 1) ^ 150 ^ 145));
                                    ++var47;
                                    break block35;
lbl173:
                                    // 1 sources

                                    var1 = 127863753;
                                }
                            }
                            switch (var1 - 1308121692 - 110992807 - 737787429 - 893715919 - 1306131457 ^ 982844668) {
                                case 962942765: {
                                    var10000.eo = var21.aud(var10002.toString());
                                    var10000 = this;
                                    var10002 = new StringBuilder("\u0908\u9109\u9109\u7909\ub909\u010b\u5908\u2909\uc909\u9909");
                                    for (var10001 = 0; var10001 < 10; ++var10001) {
                                        var106 = var10002.charAt(var10001);
                                        var193 = (var106 & 65024) >> 9;
                                        var107 = (var106 & 65024) >> 9 | var106 << 7;
                                        var194 = (((var106 & 65024) >> 9 | var106 << 7) & 61440) >> 12;
                                        var108 = ((var193 | var106 << 7) & 61440) >> 12 | ((var106 & 65024) >> 9 | var106 << 7) << 4;
                                        var193 = ((var194 | var107 << 4) & 61440) >> 12;
                                        var109 = (((var194 | var107 << 4) & 61440) >> 12 | var108 << 4) ^ 133;
                                        var196 = (((((var194 | var107 << 4) & 61440) >> 12 | var108 << 4) ^ 133) & 64512) >> 10;
                                        var110 = (char)((((var193 | var108 << 4) ^ 133) & 64512) >> 10 | ((((var194 | var107 << 4) & 61440) >> 12 | var108 << 4) ^ 133) << 6);
                                        var10002.setCharAt(var10001, (char)(var196 | var109 << 6));
                                    }
                                    var21 = new BooleanSetting(var10002.toString(), true);
                                    var47 = 0;
                                    var60 = new StringBuilder("\u80df\u00c6\u00c6\u80c8\u80c4\u80c2\u00f0\u80c3\u80c8\u80c1\u00f0\u00c2\u80c8\u00f0\u80c1\u80c2\u80c9\u00f0\u80cf\u00c7\u00c7\u80c8\u80c4\u00f0\u80c6\u80c9\u80c3\u80c2\u00f0\u80c8\u00c5\u00f0\u80c3\u80c8\u80c1\u00c7\u00f0\u80d6\u80c9\u80c3\u00cf\u80c8\u80cf\u00c7\u00ca");
                                    var1 = -266443471;
                                    continue block26;
                                }
                                case 1330468662: {
                                    var10000.zrg = var21.aud(var10002.toString());
                                    var10000 = this;
                                    var10002 = new StringBuilder("\ue60f\ue91f\ue91f\ue8ef\ue96f\ue5ff\ue72f\ue8ff\ue84f\ue84f\ue83f");
                                    for (var10001 = 0; var10001 < 11; ++var10001) {
                                        var100 = var10002.charAt(var10001);
                                        var103 = (char)((((((var100 & 65024) >> 9 | var100 << 7) - 235 + 250 & 65520) >> 4 | ((var100 & 65024) >> 9 | var100 << 7) - 235 + 250 << 12) & 65408) >> 7 | ((((var100 & 65024) >> 9 | var100 << 7) - 235 + 250 & 65520) >> 4 | ((var100 & 65024) >> 9 | var100 << 7) - 235 + 250 << 12) << 9);
                                        var10002.setCharAt(var10001, (char)((((((var100 & 65024) >> 9 | var100 << 7) - 235 + 250 & 65520) >> 4 | ((var100 & 65024) >> 9 | var100 << 7) - 235 + 250 << 12) & 65408) >> 7 | ((((var100 & 65024) >> 9 | var100 << 7) - 235 + 250 & 65520) >> 4 | ((var100 & 65024) >> 9 | var100 << 7) - 235 + 250 << 12) << 9));
                                    }
                                    var15 = new NumberSetting(var10002.toString(), 1.0, 10.0, 1.0, 1.0);
                                    var39 = 0;
                                    var60 = new StringBuilder("\uba43\u8183\u82c3\ube03\u82c3\u8003\u8183\u8143\uadc3\u8283\u81c3\ubf03\ubf03\ubec3\uadc3\u8383\ubfc3\ubf03\u8143\uadc3\u8303\u8283\u8003\u8143\ubf83\uadc3\u8083\ubf03\u8403\u8283");
                                    break block26;
                                }
                                case 1546133280: {
                                    var10000.osm = var21.aud(var10002.toString());
                                    this.qp = class_5498.field_26664;
                                    var7 = this.nvh;
                                    var26 = this.zrg;
                                    Objects.requireNonNull(var26);
                                    var7.visible((Supplier<Object>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, ax(), ()Ljava/lang/Object;)((BooleanSetting)var26));
                                    var8 = this.osm;
                                    var27 = this.zrg;
                                    Objects.requireNonNull(var27);
                                    var8.visible((Supplier<Object>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, ax(), ()Ljava/lang/Object;)((BooleanSetting)var27));
                                    this.addSettings(new Setting[]{this.jw, this.iaa, this.sv, this.eo, this.zrg, this.nvh, this.osm, this.je});
                                    return;
                                }
                                default: {
                                    var10000.sv = var21.aud(var10002.toString());
                                    var10000 = this;
                                    var10002 = new StringBuilder("\u3803\uc403\uc403\ub403\u8802\u5803\ua803\ud003\uc403\udc03\ua403\ua803\u8802\u6403\u8c03\ub803\ub803\ud403");
                                    for (var10001 = 0; var10001 < 18; ++var10001) {
                                        var96 = var10002.charAt(var10001);
                                        var97 = (char)(((var96 & 64512) >> 10 | var96 << 6) + 170 + 4 - 206 - 98);
                                        var10002.setCharAt(var10001, (char)(((var96 & 64512) >> 10 | var96 << 6) + 170 + 4 - 206 - 98));
                                    }
                                    var21 = new BooleanSetting(var10002.toString(), false);
                                    var47 = 0;
                                    var60 = new StringBuilder("\u00bd\u0094\u0085\u0082\u00d1\u0085\u0099\u0094\u00d1\u0092\u0090\u009c\u0094\u0083\u0090\u00d1\u0092\u009d\u0098\u0081\u00d1\u0085\u0099\u0083\u009e\u0084\u0096\u0099\u00d1\u0086\u0090\u009d\u009d\u0082\u00d1\u0085\u009e\u00d1\u0083\u0094\u0087\u0094\u0090\u009d\u00d1\u0092\u0090\u0087\u0094\u0082\u00d1\u0090\u009f\u0095\u00d1\u0082\u0085\u0083\u0084\u0092\u0085\u0084\u0083\u0094\u0082");
                                    break;
                                }
                            }
                        }
                        var1 = -1598613161;
                    }
                }
                var1 = 1577842230;
            }
            break;
        }
    }

    public static double omd(double var0, double var2, float var4) {
        double var5 = 1.70158;
        double var7 = 2.70158;
        double var9 = 1.0 - Math.pow(1.0 - (double)var4, 3.0);
        return var0 + class_3532.method_15338((double)(var2 - var0)) * (1.0 + var7 * Math.pow(var9 - 1.0, 3.0) + var5 * Math.pow(var9 - 1.0, 2.0));
    }

    @Override
    public void onEnable() {
        int var2 = -650941474;
        var2 = this.mc.field_1690 != null && this.mc.field_1724 != null ? -1838769124 : 122887781;
        switch ((var2 ^ 0x3364F09E ^ 0x79A76B81) + 549716624 - 146558389 ^ 0x45863AE4 ^ 0xD0C2B01) {
            default: {
                Freecam var1 = (Freecam)KryptonClient.euq.bs.is(Freecam.class);
                if (var1 != null && var1.isEnabled()) {
                    var1.setEnabled(false);
                }
                var2 = -1920535748;
                while (true) {
                    switch (var2 + 1320701702 + 1322708226 - 473883175 + 264250123 ^ 0x4D313E9A ^ 0x76B9984) {
                        case -1341076857: {
                            return;
                        }
                    }
                    this.qp = this.mc.field_1690.method_31044();
                    this.bmd = this.mc.field_1724.method_36454();
                    this.beu = this.mc.field_1724.method_36455();
                    this.ziv = this.bmd;
                    this.tap = this.beu;
                    this.tzt = this.bmd;
                    this.oa = this.beu;
                    if (this.qp != class_5498.field_26665 && this.sv.ax()) {
                        this.mc.field_1690.method_31043(class_5498.field_26665);
                    }
                    var2 = 1765404845;
                }
            }
            case 756165552: 
        }
    }

    @Override
    public void onDisable() {
        int var1 = -11467118;
        if (this.mc.field_1690 != null) {
            var1 = 1612138840;
            while (true) {
                switch ((var1 + 1829421205 - 2039830150 - 1992188327 ^ 0x4DE1044F) - 64331765 ^ 0x7467FD31) {
                    default: {
                        return;
                    }
                    case -113358677: 
                }
                if (this.mc.field_1690.method_31044() != this.qp && this.sv.ax()) {
                    this.mc.field_1690.method_31043(this.qp);
                }
                var1 = 225232543;
            }
        }
    }

    @EventHandler
    public void gd(WorldTickEvent var1) {
        int var2 = 523024678;
        if (this.eo.ax()) {
            var2 = 1926406428;
            block4: while (true) {
                switch ((var2 - 1124374486 ^ 0x6074AF86 ^ 0x2616C78) + 1686854098 - 277950865 + 404277593) {
                    case -1175536558: {
                        if (this.mc.method_1560() == null) {
                            return;
                        }
                        var2 = -2098155963;
                        continue block4;
                    }
                    default: {
                        if (this.mc.method_1560().method_5757()) {
                            this.mc.method_1560().field_5960 = true;
                        }
                        var2 = -735380783;
                        continue block4;
                    }
                    case 1598460575: 
                }
                break;
            }
            return;
        }
    }

    @EventHandler
    public void vm(HudRenderEvent var1) {
        int var6;
        block62: {
            var6 = -79246299;
            if (!this.zrg.ax()) break block62;
            float var2 = this.nvh.ati() * 0.5f;
            float var3 = 0.15f;
            switch (this.jw.ew().ordinal() + 830907937 + 2096727268 + 82084707 + 1206965159 + 1278469497 ^ 0x2B400D5E) {
                case 1825139414: {
                    var6 = -1541306895;
                    break;
                }
                case 1825139415: {
                    var6 = -1230645074;
                    break;
                }
                default: {
                    break block62;
                }
            }
            block44: while (true) {
                block64: {
                    block63: {
                        switch (((var6 ^ 0x7A8906CD ^ 0x5F1EECF) + 1041714740 ^ 0x331785A4) + 339907924 ^ 0x680AEF2F) {
                            case -2126191558: {
                                switch ((this.je.ew().ordinal() + 1592144259 + 883308152 ^ 0x45E3EED0) + 1140725519 + 1422862099 + 749539513) {
                                    case -1679173626: {
                                        var6 = -1924569638;
                                        continue block44;
                                    }
                                    case -1679173625: {
                                        var6 = 921592300;
                                        continue block44;
                                    }
                                    case -1679173624: {
                                        var6 = -1347273832;
                                        continue block44;
                                    }
                                }
                                break block63;
                            }
                            case -1956586574: {
                                break block44;
                            }
                            case -1837563669: {
                                if (this.osm.ax()) {
                                    if (InputUtil.mc(263)) {
                                        this.tzt -= var2;
                                    }
                                    var6 = -1809272030;
                                    continue block44;
                                }
                                var6 = -2098998501;
                                continue block44;
                            }
                            case -1716472146: {
                                switch ((this.je.ew().ordinal() + 499523030 - 2002790706 - 78345428 ^ 0x25D0FFA2) - 172750359 ^ 0x47D795F1) {
                                    case 1036591016: {
                                        var6 = 342202784;
                                        continue block44;
                                    }
                                    case 1036591018: {
                                        var6 = -957975811;
                                        continue block44;
                                    }
                                    case 1036591021: {
                                        var6 = -1420607688;
                                        continue block44;
                                    }
                                }
                                break block44;
                            }
                            case -1594483211: {
                                this.bmd = (float)this.cgz(var3, this.bmd, this.ziv);
                                this.beu = (float)this.cgz(var3, this.beu, this.tap);
                                break block63;
                            }
                            case -1353544888: {
                                if (InputUtil.mc(262)) {
                                    this.tzt -= var2;
                                }
                                var6 = 1717070076;
                                continue block44;
                            }
                            case -1326453052: {
                                float var8 = this.ep(var3, this.mc.field_1724.method_36454(), this.tzt);
                                float var10 = this.ep(var3, this.mc.field_1724.method_36455(), this.oa);
                                this.mc.field_1724.method_36456(var8);
                                this.mc.field_1724.method_36457(var10);
                                break block44;
                            }
                            case -965795607: {
                                float var7 = (float)FreeLook.omd(this.mc.field_1724.method_36454(), this.tzt, var3);
                                float var9 = (float)FreeLook.omd(this.mc.field_1724.method_36455(), this.oa, var3);
                                this.mc.field_1724.method_36456(var7);
                                this.mc.field_1724.method_36457(var9);
                                break block44;
                            }
                            case -820430872: {
                                if (!InputUtil.mc(264)) break block64;
                                this.oa -= var2;
                                break block64;
                            }
                            case -809333697: {
                                if (InputUtil.mc(263)) {
                                    this.ziv += var2;
                                }
                                var6 = -1224747679;
                                continue block44;
                            }
                            default: {
                                if (InputUtil.mc(265)) {
                                    this.oa -= var2;
                                }
                                var6 = 1763191735;
                                continue block44;
                            }
                            case 275263685: {
                                if (InputUtil.mc(265)) {
                                    this.oa += var2;
                                }
                                var6 = 483889313;
                                continue block44;
                            }
                            case 330876558: {
                                if (!InputUtil.mc(264)) break block64;
                                this.oa += var2;
                                break block64;
                            }
                            case 393743744: {
                                if (!InputUtil.mc(264)) break;
                                this.tap += var2;
                                break;
                            }
                            case 549538984: {
                                if (InputUtil.mc(262)) {
                                    this.ziv -= var2;
                                }
                                var6 = -569613946;
                                continue block44;
                            }
                            case 556564407: {
                                if (!nn && this.mc.field_1724 == null) {
                                    throw new AssertionError();
                                }
                                var6 = -394823262;
                                continue block44;
                            }
                            case 976410257: {
                                this.bmd = (float)FreeLook.omd(this.bmd, this.ziv, var3);
                                this.beu = (float)FreeLook.omd(this.beu, this.tap, var3);
                                break block63;
                            }
                            case 1186475371: {
                                if (InputUtil.mc(262)) {
                                    this.tzt += var2;
                                }
                                var6 = 1989259794;
                                continue block44;
                            }
                            case 1314255987: {
                                if (!InputUtil.mc(264)) break;
                                this.tap -= var2;
                                break;
                            }
                            case 1453531640: {
                                if (this.osm.ax()) {
                                    if (InputUtil.mc(263)) {
                                        this.ziv -= var2;
                                    }
                                    var6 = -1883813656;
                                    continue block44;
                                }
                                var6 = 486674918;
                                continue block44;
                            }
                            case 1514073889: {
                                if (InputUtil.mc(262)) {
                                    this.ziv += var2;
                                }
                                var6 = -47829191;
                                continue block44;
                            }
                            case 1570625841: {
                                float var4 = (float)this.cgz(var3, this.mc.field_1724.method_36454(), this.tzt);
                                float var5 = (float)this.cgz(var3, this.mc.field_1724.method_36455(), this.oa);
                                this.mc.field_1724.method_36456(var4);
                                this.mc.field_1724.method_36457(var5);
                                break block44;
                            }
                            case 1758726239: {
                                if (InputUtil.mc(265)) {
                                    this.tap += var2;
                                }
                                var6 = -1651810950;
                                continue block44;
                            }
                            case 1873725744: {
                                if (InputUtil.mc(265)) {
                                    this.tap -= var2;
                                }
                                var6 = 1701352137;
                                continue block44;
                            }
                            case 1961708818: {
                                if (InputUtil.mc(263)) {
                                    this.tzt += var2;
                                }
                                var6 = 1049760897;
                                continue block44;
                            }
                            case 2141913555: {
                                this.bmd = this.ep(var3, this.bmd, this.ziv);
                                this.beu = this.ep(var3, this.beu, this.tap);
                                break block63;
                            }
                        }
                        var6 = -679654861;
                        continue;
                    }
                    var6 = -1050663749;
                    continue;
                }
                var6 = -818930857;
            }
        }
        var6 = -1288233756;
        block45: while (true) {
            switch ((var6 ^ 0x397AC5C3 ^ 0x35793D41 ^ 0x1FD3CC3) + 995060247 ^ 0x71E63B0C ^ 0x155962FF) {
                case -1633281201: {
                    this.tap = class_3532.method_15363((float)this.tap, (float)-90.0f, (float)90.0f);
                    this.beu = class_3532.method_15363((float)this.beu, (float)-90.0f, (float)90.0f);
                    this.oa = class_3532.method_15363((float)this.oa, (float)-90.0f, (float)90.0f);
                    if (this.mc.field_1724 != null) {
                        this.mc.field_1724.method_36457(class_3532.method_15363((float)this.mc.field_1724.method_36455(), (float)-90.0f, (float)90.0f));
                    }
                    var6 = 986102814;
                    continue block45;
                }
            }
            break;
        }
    }

    public float ep(float var1, float var2, float var3) {
        return var2 + class_3532.method_15393((float)(var3 - var2)) * var1;
    }

    public double cgz(double var1, double var3, double var5) {
        var1 = Math.max(0.0, Math.min(1.0, var1));
        double var7 = var1 * var1 * (3.0 - 2.0 * var1);
        return var3 + class_3532.method_15338((double)(var5 - var3)) * var7;
    }
}

