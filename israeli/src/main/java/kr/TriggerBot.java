/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 *  net.minecraft.class_1642
 *  net.minecraft.class_1657
 *  net.minecraft.class_1802
 *  net.minecraft.class_1819
 *  net.minecraft.class_2246
 *  net.minecraft.class_239
 *  net.minecraft.class_239$class_240
 *  net.minecraft.class_3966
 *  net.minecraft.class_9334
 *  org.lwjgl.glfw.GLFW
 */
package kr;

import java.lang.invoke.LambdaMetafactory;
import java.util.Objects;
import java.util.function.Supplier;
import kr.AttackEvent;
import kr.BooleanSetting;
import kr.EventHandler;
import kr.Friends;
import kr.ItemSetting;
import kr.KryptonClient;
import kr.Module;
import kr.ModuleCategory;
import kr.RangeSetting;
import kr.Setting;
import kr.WorldHelper;
import kr.WorldTickEvent;
import net.minecraft.class_1297;
import net.minecraft.class_1642;
import net.minecraft.class_1657;
import net.minecraft.class_1802;
import net.minecraft.class_1819;
import net.minecraft.class_2246;
import net.minecraft.class_239;
import net.minecraft.class_3966;
import net.minecraft.class_9334;
import org.lwjgl.glfw.GLFW;

public class TriggerBot
extends Module {
    public BooleanSetting kod;
    public RangeSetting eap;
    public BooleanSetting tsx;
    public BooleanSetting fwy;
    public BooleanSetting iva;
    public BooleanSetting nwf;
    public BooleanSetting aim;
    public BooleanSetting me;
    public ItemSetting hi;
    public int hb;

    /*
     * Unable to fully structure code
     */
    public TriggerBot() {
        super("", "", -1, ModuleCategory.COMBAT);
        var1 = 380751508;
        var10002 = new StringBuilder("\uf605\ub609\u9608\u5608\u5608\u1608\ub609\u75ff\ub603\u5609\uf609");
        for (var10001 = 0; var10001 < 11; ++var10001) {
            var50 = var10002.charAt(var10001) + 4;
            var10005 = (var50 & 65024) >> 9;
            var51 = ((var50 & 65024) >> 9 | var50 << 7) - 64 + 133;
            var166 = (((var50 & 65024) >> 9 | var50 << 7) - 64 + 133 & 65520) >> 4;
            var52 = (char)(((var10005 | var50 << 7) - 64 + 133 & 65520) >> 4 | ((var50 & 65024) >> 9 | var50 << 7) - 64 + 133 << 12);
            var10002.setCharAt(var10001, (char)(var166 | var51 << 12));
        }
        var6 = var10002.toString();
        var54 = new StringBuilder("\u8130\u8200\u81fc\u81e8\u81e0\u81b0\u81fc\u81d0\u81b8\u81b0\u81dc\u81dc\u8210\u80ac\u81cc\u81d0\u81fc\u81f8\u80ac\u81ec\u81dc\u81b0\u8210\u81c0\u81f4\u81f8\u80ac\u81c4\u81e8\u81f4\u80ac\u8210\u81e8\u8200");
        for (var28 = 0; var28 < 34; ++var28) {
            var110 = var54.charAt(var28) - 51;
            var113 = (char)((((((var110 & 61440) >> 12 | var110 << 4) + 104 & 64512) >> 10 | ((var110 & 61440) >> 12 | var110 << 4) + 104 << 6) & 61440) >> 12 | ((((var110 & 61440) >> 12 | var110 << 4) + 104 & 64512) >> 10 | ((var110 & 61440) >> 12 | var110 << 4) + 104 << 6) << 4);
            var54.setCharAt(var28, (char)((((((var110 & 61440) >> 12 | var110 << 4) + 104 & 64512) >> 10 | ((var110 & 61440) >> 12 | var110 << 4) + 104 << 6) & 61440) >> 12 | ((((var110 & 61440) >> 12 | var110 << 4) + 104 & 64512) >> 10 | ((var110 & 61440) >> 12 | var110 << 4) + 104 << 6) << 4));
        }
        this.name = var6;
        this.description = var54.toString();
        var10000 = this;
        var10002 = new StringBuilder("\u0809\u0c29\u03e9\u0869\u0b49\u0b29\u0d69\u03e9\u0789\u0c69\u0cc9\u0b89\u0c89");
        for (var10001 = 0; var10001 < 13; ++var10001) {
            var57 = (var10002.charAt(var10001) ^ 239 ^ 48 ^ 32) + 234;
            var58 = (char)((var57 & 65504) >> 5 | var57 << 11);
            var10002.setCharAt(var10001, (char)((var57 & 65504) >> 5 | var57 << 11));
        }
        var9 = new BooleanSetting(var10002.toString(), false);
        var32 = 0;
        var54 = new StringBuilder("\u3b6a\ub76a\uaf6a\ue36a\u7f69\u9b6a\u936a\ucf6a\ucb6a\u7f69\ucf6a\uc76a\ua36a\u9b6a\u9b6a\u936a\uc76a\u936a\u8f6a\u7f69\ua36a\u976a\u7f69\u9f6a\ubb6a\uaf6a\u8f6a\ua36a\ub76a\u9b6a\u7f69\u8f6a\ubb6a\udb6a\ub76a\u7f69\uaf6a\u936a\u976a\ucf6a\u7f69\u8b6a\uaf6a\ua36a\u8b6a\uab6a");
        block19: while (true) {
            var1 = 1728540688;
            while (true) {
                block35: {
                    block31: {
                        block34: {
                            block30: {
                                block32: {
                                    block33: {
                                        switch ((var1 + 51665042 + 1308901449 - 1919036481 ^ 941529988) - 1730647676 + 409637434) {
                                            case -2054966348: {
                                                var10002 = var54;
                                                if (var32 >= 36) ** GOTO lbl43
                                                var163 = var54.charAt(var32) + 68 + 174;
                                                var164 = (char)(((var163 & 61440) >> 12 | var163 << 4) + 65 + 60);
                                                var54.setCharAt(var32, (char)(((var163 & 61440) >> 12 | var163 << 4) + 65 + 60));
                                                ++var32;
                                                break block30;
lbl43:
                                                // 1 sources

                                                var1 = 1822270543;
                                                break;
                                            }
                                            case -1756489585: {
                                                var10002 = var54;
                                                if (var32 >= 24) ** GOTO lbl53
                                                var141 = var54.charAt(var32);
                                                var144 = (char)((((((((var141 & 32768) >> 15 | var141 << 1) & 65472) >> 6 | ((var141 & 32768) >> 15 | var141 << 1) << 10) ^ 168) & 65504) >> 5 | (((((var141 & 32768) >> 15 | var141 << 1) & 65472) >> 6 | ((var141 & 32768) >> 15 | var141 << 1) << 10) ^ 168) << 11) - 4);
                                                var54.setCharAt(var32, (char)((((((((var141 & 32768) >> 15 | var141 << 1) & 65472) >> 6 | ((var141 & 32768) >> 15 | var141 << 1) << 10) ^ 168) & 65504) >> 5 | (((((var141 & 32768) >> 15 | var141 << 1) & 65472) >> 6 | ((var141 & 32768) >> 15 | var141 << 1) << 10) ^ 168) << 11) - 4));
                                                ++var32;
                                                break block31;
lbl53:
                                                // 1 sources

                                                var1 = -1449876267;
                                                break;
                                            }
                                            case -1245589330: {
                                                var10002 = var54;
                                                if (var32 >= 56) ** GOTO lbl63
                                                var137 = (var54.charAt(var32) + 195 ^ 213) - 165;
                                                var138 = (char)(((var137 & 65535) >> 0 | var137 << 16) - 222);
                                                var54.setCharAt(var32, (char)(((var137 & 65535) >> 0 | var137 << 16) - 222));
                                                ++var32;
                                                break block32;
lbl63:
                                                // 1 sources

                                                var1 = 1538204492;
                                                break;
                                            }
                                            default: {
                                                var10002 = var54;
                                                if (var32 < 46) {
                                                    var133 = (var54.charAt(var32) - 159 + 167 ^ 124) + 243;
                                                    var134 = (char)((var133 & 64512) >> 10 | var133 << 6);
                                                    var54.setCharAt(var32, (char)((var133 & 64512) >> 10 | var133 << 6));
                                                    ++var32;
                                                    continue block19;
                                                }
                                                var1 = -1829553101;
                                                break;
                                            }
                                            case 1093200127: {
                                                var10002 = var54;
                                                if (var32 >= 41) ** GOTO lbl83
                                                var127 = var54.charAt(var32);
                                                var130 = (char)(((((((var127 & 65504) >> 5 | var127 << 11) - 227 & 57344) >> 13 | ((var127 & 65504) >> 5 | var127 << 11) - 227 << 3) ^ 176) & 0) >> 16 | (((((var127 & 65504) >> 5 | var127 << 11) - 227 & 57344) >> 13 | ((var127 & 65504) >> 5 | var127 << 11) - 227 << 3) ^ 176) << 0);
                                                var54.setCharAt(var32, (char)(((((((var127 & 65504) >> 5 | var127 << 11) - 227 & 57344) >> 13 | ((var127 & 65504) >> 5 | var127 << 11) - 227 << 3) ^ 176) & 0) >> 16 | (((((var127 & 65504) >> 5 | var127 << 11) - 227 & 57344) >> 13 | ((var127 & 65504) >> 5 | var127 << 11) - 227 << 3) ^ 176) << 0));
                                                ++var32;
                                                break block33;
lbl83:
                                                // 1 sources

                                                var1 = -1678738048;
                                                break;
                                            }
                                            case 1783347693: {
                                                var10002 = var54;
                                                if (var32 >= 70) ** GOTO lbl93
                                                var123 = var54.charAt(var32) + 104 - 128;
                                                var124 = (char)(((var123 & 57344) >> 13 | var123 << 3) + 218 + 73);
                                                var54.setCharAt(var32, (char)(((var123 & 57344) >> 13 | var123 << 3) + 218 + 73));
                                                ++var32;
                                                break block34;
lbl93:
                                                // 1 sources

                                                var1 = 569682263;
                                                break;
                                            }
                                            case 1923734768: {
                                                var10002 = var54;
                                                if (var32 >= 91) ** GOTO lbl103
                                                var117 = var54.charAt(var32) + 38;
                                                var120 = (char)((((((var117 & 65532) >> 2 | var117 << 14) & 65528) >> 3 | ((var117 & 65532) >> 2 | var117 << 14) << 13) - 179 & 65534) >> 1 | ((((var117 & 65532) >> 2 | var117 << 14) & 65528) >> 3 | ((var117 & 65532) >> 2 | var117 << 14) << 13) - 179 << 15);
                                                var54.setCharAt(var32, (char)((((((var117 & 65532) >> 2 | var117 << 14) & 65528) >> 3 | ((var117 & 65532) >> 2 | var117 << 14) << 13) - 179 & 65534) >> 1 | ((((var117 & 65532) >> 2 | var117 << 14) & 65528) >> 3 | ((var117 & 65532) >> 2 | var117 << 14) << 13) - 179 << 15));
                                                ++var32;
                                                break block35;
lbl103:
                                                // 1 sources

                                                var1 = -28039464;
                                            }
                                        }
                                        switch (((var1 ^ 1272397719) + 1425828970 - 373249749 ^ 1256926365) - 190713975 ^ 584878119) {
                                            default: {
                                                var10000.tsx = var9.aud(var10002.toString());
                                                var10000 = this;
                                                var10002 = new StringBuilder("\u27f6\u28ee\u28de\u2946\u267e\u2796\u290e\u28c6\u291e");
                                                for (var10001 = 0; var10001 < 9; ++var10001) {
                                                    var104 = var10002.charAt(var10001);
                                                    var197 = (var104 & 57344) >> 13;
                                                    var105 = ((var104 & 57344) >> 13 | var104 << 3) - 174 + 253;
                                                    var198 = (((var104 & 57344) >> 13 | var104 << 3) - 174 + 253 & 65472) >> 6;
                                                    var106 = (char)((((var197 | var104 << 3) - 174 + 253 & 65472) >> 6 | ((var104 & 57344) >> 13 | var104 << 3) - 174 + 253 << 10) - 177);
                                                    var10002.setCharAt(var10001, (char)((var198 | var105 << 10) - 177));
                                                }
                                                var9 = new BooleanSetting(var10002.toString(), false);
                                                var32 = 0;
                                                var54 = new StringBuilder("\u2f0b\u1f0d\uff0c\ucf0d\u3f08\u7f0c\u2f0d\u8f0c\u6f0d\u3f08\u6f0c\u5f0d\ucf0c\u7f0d\ucf0c\u6f0c\u4f0c\uff0c\u3f08\ubf0c\ucf0c\u7f0d\u6f0d\u3f08\uaf0d\ucf0c\u7f0d\ubf0c\u3f08\u4f0c\u3f08\u6f0d\uaf0d\u2f0d\u5f0d\u7f0c");
                                                break block30;
                                            }
                                            case -665024943: {
                                                var10000.aim = var9.aud(var10002.toString());
                                                var10000 = this;
                                                var10002 = new StringBuilder("\ue2a8\u22b0\ua2af\u62b3\ua29c\u62a7\ua2b1\u62ae\u62b0");
                                                for (var10001 = 0; var10001 < 9; ++var10001) {
                                                    var99 = var10002.charAt(var10001);
                                                    var195 = (var99 & 65408) >> 7;
                                                    var100 = (((var99 & 65408) >> 7 | var99 << 9) ^ 141) - 72;
                                                    var196 = ((((var99 & 65408) >> 7 | var99 << 9) ^ 141) - 72 & 65408) >> 7;
                                                    var101 = (char)(((((var195 | var99 << 9) ^ 141) - 72 & 65408) >> 7 | (((var99 & 65408) >> 7 | var99 << 9) ^ 141) - 72 << 9) - 83);
                                                    var10002.setCharAt(var10001, (char)((var196 | var100 << 9) - 83));
                                                }
                                                var9 = new BooleanSetting(var10002.toString(), false);
                                                var32 = 0;
                                                var54 = new StringBuilder("\u205c\u1fd8\u1fd0\u1f84\u1ea0\u1f70\u1f68\u1fc4\u1fbc\u1fbc\u1fb4\u1f68\u1ea0\u1f7c\u1fc0\u1fb4\u1fd8\u1ea0\u1fc0\u1fdc\u1fd0\u1fb0\u1fc4\u1fd8\u1fbc\u1ea0\u1fa4\u1ea0\u1f6c\u1f60\u1fb4\u1fac\u1fc4\u1fb8\u1fc4\u1fac\u1ea0\u1fc4\u1f70\u1fb4\u1fd4");
                                                break;
                                            }
                                            case -193857418: {
                                                var10000.iva = var9.aud(var10002.toString());
                                                var10000 = this;
                                                var10002 = new StringBuilder("\u2460\u29c0\u29c0\u2040\u24e0\u2a00\u2ac0\u2960\u2ac0\u2960\u28e0\u2aa0");
                                                for (var10001 = 0; var10001 < 12; ++var10001) {
                                                    var93 = var10002.charAt(var10001);
                                                    var96 = (char)(((((((var93 & 65504) >> 5 | var93 << 11) & 0) >> 16 | ((var93 & 65504) >> 5 | var93 << 11) << 0) - 219 & 65535) >> 0 | ((((var93 & 65504) >> 5 | var93 << 11) & 0) >> 16 | ((var93 & 65504) >> 5 | var93 << 11) << 0) - 219 << 16) - 7);
                                                    var10002.setCharAt(var10001, (char)(((((((var93 & 65504) >> 5 | var93 << 11) & 0) >> 16 | ((var93 & 65504) >> 5 | var93 << 11) << 0) - 219 & 65535) >> 0 | ((((var93 & 65504) >> 5 | var93 << 11) & 0) >> 16 | ((var93 & 65504) >> 5 | var93 << 11) << 0) - 219 << 16) - 7));
                                                }
                                                var9 = new BooleanSetting(var10002.toString(), false);
                                                var32 = 0;
                                                var54 = new StringBuilder("\u7901\ua101\ud501\ud501\u8500\u8101\uf501\uf501\u8101\u8901\ua901\u8500\u8101\ud501\ud501\u8500\ub101\udd01\uf501\ua101\uf501\ua101\ub101\uc901");
                                                break block31;
                                            }
                                            case 55706974: {
                                                var10000.fwy = var9.aud(var10002.toString());
                                                var10000 = this;
                                                var10002 = new StringBuilder("\u7818\u782b\u782a\u782f\u7826\u7863\u7802\u7834\u7824\u7826\u7831\u7827\u782a\u7831\u7828");
                                                for (var10001 = 0; var10001 < 15; ++var10001) {
                                                    var87 = var10002.charAt(var10001);
                                                    var90 = (char)(((((((var87 & 64512) >> 10 | var87 << 6) - 158 & 65472) >> 6 | ((var87 & 64512) >> 10 | var87 << 6) - 158 << 10) ^ 65) & 65535) >> 0 | (((((var87 & 64512) >> 10 | var87 << 6) - 158 & 65472) >> 6 | ((var87 & 64512) >> 10 | var87 << 6) - 158 << 10) ^ 65) << 16);
                                                    var10002.setCharAt(var10001, (char)(((((((var87 & 64512) >> 10 | var87 << 6) - 158 & 65472) >> 6 | ((var87 & 64512) >> 10 | var87 << 6) - 158 << 10) ^ 65) & 65535) >> 0 | (((((var87 & 64512) >> 10 | var87 << 6) - 158 & 65472) >> 6 | ((var87 & 64512) >> 10 | var87 << 6) - 158 << 10) ^ 65) << 16));
                                                }
                                                var9 = new BooleanSetting(var10002.toString(), false);
                                                var32 = 0;
                                                var54 = new StringBuilder("\u9ffe\ua001\u8001\u4002\ubff7\uc000\ue000\u4002\ubff7\ue000\u8000\ubff7\ue002\ua001\u6002\u9ff8\u0001\u6000\ubff7\udfff\u2002\u2000\u6000\u8001\u4000\ue000\u8001\ua000\ubff7\u8000\u0001\ua001\u6001\ubff7\udfff\ubff7\u0000\u6002\u6001\uc001\u3ff9\ubff7\ua001\u8001\u4001\ue002\ubff7\ue000\u8000\ubff7\ua001\u8001\ubff7\ua000\u0001\ua001\u6002\u8001\u4000\ubff7\ua001\u0001\ubff7\u8000\udfff\u4001\u4001\ue000\u8001\ua000");
                                                break block34;
                                            }
                                            case 443409053: {
                                                var10000.me = var9.aud(var10002.toString());
                                                var10002 = new StringBuilder("\u07ec\u0898\u085c\u087c");
                                                for (var10001 = 0; var10001 < 4; ++var10001) {
                                                    var82 = var10002.charAt(var10001);
                                                    var187 = (var82 & 65520) >> 4;
                                                    var83 = ((var82 & 65520) >> 4 | var82 << 12) - 178;
                                                    var188 = (((var82 & 65520) >> 4 | var82 << 12) - 178 & 49152) >> 14;
                                                    var84 = (char)((((var187 | var82 << 12) - 178 & 49152) >> 14 | ((var82 & 65520) >> 4 | var82 << 12) - 178 << 2) + 196 + 83);
                                                    var10002.setCharAt(var10001, (char)((var188 | var83 << 2) + 196 + 83));
                                                }
                                                var4 = this.hi = new ItemSetting(var10002.toString(), class_1802.field_8162);
                                                var18 = this.me;
                                                Objects.requireNonNull(var18);
                                                var4.visible((Supplier<Object>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, ax(), ()Ljava/lang/Object;)((BooleanSetting)var18));
                                                this.addSettings(new Setting[]{this.kod, this.eap, this.tsx, this.iva, this.aim, this.fwy, this.nwf, this.me, this.hi});
                                                return;
                                            }
                                            case 1112605684: {
                                                var10000.nwf = var9.aud(var10002.toString());
                                                var10000 = this;
                                                var10002 = new StringBuilder("\u7fe0\u7fdf\u7f95\u7fd9\uffbf\uffe7\uff95\u7fdf\u7f93\u7fd9\uff90");
                                                for (var10001 = 0; var10001 < 11; ++var10001) {
                                                    var78 = (var10002.charAt(var10001) + 8 ^ 181 ^ 105) + 245;
                                                    var79 = (char)((var78 & 32768) >> 15 | var78 << 1);
                                                    var10002.setCharAt(var10001, (char)((var78 & 32768) >> 15 | var78 << 1));
                                                }
                                                var9 = new BooleanSetting(var10002.toString(), false);
                                                var32 = 0;
                                                var54 = new StringBuilder("[v_`\u00b3_{z\u00b3cwnfz]\u00b3_{n_\u00b3ln`\u00b3]zpza_wf\u00b3n__npxzo\u00b7\u00b3|ddo\u00b3yd]\u00b3YYN");
                                                break block32;
                                            }
                                            case 1936764170: {
                                                var10000.kod = var9.aud(var10002.toString());
                                                var10002 = new StringBuilder("\u01cf\u00d7\u00ef\u028fo\u0377\u00af\u0097W");
                                                for (var10001 = 0; var10001 < 9; ++var10001) {
                                                    var69 = var10002.charAt(var10001) ^ 87;
                                                    var70 = (char)((((var69 & 65528) >> 3 | var69 << 13) ^ 217) + 5 ^ 167);
                                                    var10002.setCharAt(var10001, (char)((((var69 & 65528) >> 3 | var69 << 13) ^ 217) + 5 ^ 167));
                                                }
                                                this.eap = new RangeSetting(var10002.toString(), 0.0, 20.0, 1.0, 9.0, 11.0);
                                                var10000 = this;
                                                var10002 = new StringBuilder("\u6fe8\u6fcd\u6fce\u6fc8\u6fc0\u6f95\u6fd8\u6fcd\u6fc2\u6fce\u6fc1\u6fc9");
                                                for (var10001 = 0; var10001 < 12; ++var10001) {
                                                    var73 = var10002.charAt(var10001) ^ 58;
                                                    var184 = (var73 & 61440) >> 12;
                                                    var74 = ((var73 & 61440) >> 12 | var73 << 4) - 119;
                                                    var185 = (((var73 & 61440) >> 12 | var73 << 4) - 119 & 65520) >> 4;
                                                    var75 = (char)((((var184 | var73 << 4) - 119 & 65520) >> 4 | ((var73 & 61440) >> 12 | var73 << 4) - 119 << 12) + 121);
                                                    var10002.setCharAt(var10001, (char)((var185 | var74 << 12) + 121));
                                                }
                                                var9 = new BooleanSetting(var10002.toString(), false);
                                                var32 = 0;
                                                var54 = new StringBuilder("\u26fa\u303a\u2f7a\u2efa\u30fa\u32fa\u1e3a\u307a\u2fba\u1e3a\u333a\u303a\u2f7a\u1e3a\u323a\u313a\u2e7a\u347a\u2f7a\u32ba\u1e3a\u307a\u32fa\u1e3a\u2eba\u313a\u31fa\u2efa\u30fa\u307a\u31ba\u2ffa\u1e3a\u347a\u31fa\u337a\u32ba\u1e3a\u303a\u307a\u333a\u32fa\u1e3a\u33fa\u307a\u333a\u303a\u1e3a\u2e7a\u1e3a\u32fa\u303a\u307a\u2f7a\u313a\u2f3a\u1e3a\u203a\u2aba\u2f7a\u2efa\u31fa\u317a\u317a\u2f7a\u31ba\u2f3a\u2f7a\u2f3a\u1e3a\u33fa\u307a\u333a\u303a\u1e3a\u2afa\u303a\u307a\u2f7a\u313a\u2f3a\u1e3a\u273a\u307a\u32fa\u2e7a\u2eba\u313a\u2f7a\u32ba\u207a");
                                                break block35;
                                            }
                                        }
                                    }
                                    var1 = -649786837;
                                    continue;
                                }
                                var1 = 1571414746;
                                continue;
                            }
                            var1 = 229097432;
                            continue;
                        }
                        var1 = -1570785007;
                        continue;
                    }
                    var1 = -10544453;
                    continue;
                }
                var1 = 448925212;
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

    public boolean bq() {
        int var1 = 922207340;
        if (this.me.ax()) {
            if (this.mc.field_1724.method_6047().method_7909() == this.hi.lpw()) {
                return true;
            }
            var1 = -447768159;
        } else {
            var1 = -1164769613;
        }
        switch (var1 + 883192322 + 490913193 + 1046174082 - 1255486759 + 1915062146 + 504368793) {
            default: {
                return true;
            }
            case -1158511678: 
        }
        return false;
    }

    @EventHandler
    public void gd(WorldTickEvent var1) {
        block34: {
            int var6;
            block33: {
                var6 = -752040932;
                if (this.hb <= 0) break block33;
                --this.hb;
                break block34;
            }
            var6 = -1378525139;
            block16: while (true) {
                block36: {
                    block35: {
                        switch (var6 + 728234897 + 1513558686 + 72893310 - 1733437451 - 2054374024 ^ 0x2875640B) {
                            case -1884409585: {
                                class_239 class_2392 = this.mc.field_1765;
                                if (class_2392 instanceof class_3966) {
                                    class_3966 var2 = (class_3966)class_2392;
                                    if (this.mc.field_1765.method_17783() == class_239.class_240.field_1331) {
                                        class_1297 var7 = var2.method_17782();
                                        if (this.mc.field_1724.method_6052() != null && this.aim.ax() && var7 != this.mc.field_1724.method_6052()) {
                                            return;
                                        }
                                        var6 = -811438838;
                                        block17: while (true) {
                                            switch ((var6 - 1633060274 + 980880725 ^ 0x6306AAEC) + 1576754770 + 763845635 - 2009790490) {
                                                case -1117203348: {
                                                    WorldHelper.qyv(var7, true);
                                                    this.hb = this.eap.rd();
                                                    return;
                                                }
                                                case -1097670499: {
                                                    if (this.fwy.ax() && this.mc.field_1724.field_6017 <= 0.0) {
                                                        return;
                                                    }
                                                    var6 = -241749702;
                                                    continue block17;
                                                }
                                                default: {
                                                    if (!(var7 instanceof class_1657 || var7 instanceof class_1642 || this.nwf.ax() && var7 != null)) {
                                                        return;
                                                    }
                                                    var6 = -1498237896;
                                                    continue block17;
                                                }
                                                case 814568306: 
                                            }
                                            if (var7 instanceof class_1657) {
                                                class_1657 var4 = (class_1657)var7;
                                                Friends var5 = (Friends)KryptonClient.euq.bs.is(Friends.class);
                                                if (var5.kd.ax() && var5.vo(var4)) {
                                                    return;
                                                }
                                                if (this.tsx.ax() && var4.method_6039() && !WorldHelper.pz(var4)) {
                                                    return;
                                                }
                                            }
                                            var6 = -256037653;
                                        }
                                    }
                                }
                                return;
                            }
                            case -1652442194: {
                                return;
                            }
                            case -1037671192: {
                                if (this.iva.ax()) break;
                                if (this.mc.field_1724.method_24828() || !(this.mc.field_1724.method_18798().field_1351 > 0.0) || this.mc.field_1724.method_52535() || this.mc.field_1724.method_55667().method_26204().equals(class_2246.field_10343)) {
                                    var6 = 1050116771;
                                    continue block16;
                                }
                                break block35;
                            }
                            case -826536522: {
                                if (this.mc.field_1724.method_24828() || !(this.mc.field_1724.field_6017 <= 0.0)) break;
                                break block35;
                            }
                            case -816523431: {
                                if (this.mc.field_1724.method_6079().method_7909().method_57347().method_57832(class_9334.field_50075) || this.mc.field_1724.method_6047().method_7909().method_57347().method_57832(class_9334.field_50075) || this.mc.field_1724.method_6079().method_7909() instanceof class_1819 || this.mc.field_1724.method_6047().method_7909() instanceof class_1819) {
                                    var6 = 402001486;
                                    continue block16;
                                }
                                break block36;
                            }
                            case -397242013: {
                                if (GLFW.glfwGetMouseButton((long)this.mc.method_22683().method_4490(), (int)1) == 1) {
                                    return;
                                }
                                break block36;
                            }
                            case -85980132: {
                                if (this.kod.ax() && GLFW.glfwGetMouseButton((long)this.mc.method_22683().method_4490(), (int)0) != 1) {
                                    return;
                                }
                                var6 = 1055902776;
                                continue block16;
                            }
                            case -67700800: {
                                if (this.mc.field_1724 == null) {
                                    return;
                                }
                                var6 = -2010935278;
                                continue block16;
                            }
                            case 404755239: {
                                if (!this.bq()) {
                                    return;
                                }
                                var6 = 711164157;
                                continue block16;
                            }
                            default: {
                                if (this.mc.field_1755 != null) {
                                    return;
                                }
                                var6 = 726772913;
                                continue block16;
                            }
                        }
                        var6 = -5673494;
                        continue;
                    }
                    var6 = 230881419;
                    continue;
                }
                var6 = 1109465545;
            }
        }
    }

    @EventHandler
    public void dws(AttackEvent var1) {
        if (GLFW.glfwGetMouseButton((long)this.mc.method_22683().method_4490(), (int)0) != 1) {
            var1.li();
        }
    }
}

