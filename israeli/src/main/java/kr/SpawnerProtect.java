/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 *  net.minecraft.class_1657
 *  net.minecraft.class_1661
 *  net.minecraft.class_1703
 *  net.minecraft.class_1707
 *  net.minecraft.class_1713
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_1893
 *  net.minecraft.class_2246
 *  net.minecraft.class_2248
 *  net.minecraft.class_2338
 *  net.minecraft.class_2382
 *  net.minecraft.class_239
 *  net.minecraft.class_2561
 *  net.minecraft.class_2661
 *  net.minecraft.class_2673
 *  net.minecraft.class_3489
 *  net.minecraft.class_3965
 *  net.minecraft.class_634
 *  net.minecraft.class_638
 *  net.minecraft.class_746
 */
package kr;

import dev.krypton.nativ.Loader;
import java.io.IOException;
import java.lang.invoke.LambdaMetafactory;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;
import kr.AutoReconnect;
import kr.BooleanSetting;
import kr.DiscordWebhook;
import kr.EnchantmentUtil;
import kr.EventHandler;
import kr.Friends;
import kr.InputUtil;
import kr.InventoryUtil;
import kr.KryptonClient;
import kr.KryptonColor;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.PacketReceiveEvent;
import kr.Setting;
import kr.SpawnerState;
import kr.StringSetting;
import kr.Waypoint;
import kr.WorldHelper;
import kr.WorldTickEvent;
import kr.YawPitch;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1703;
import net.minecraft.class_1707;
import net.minecraft.class_1713;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1893;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2382;
import net.minecraft.class_239;
import net.minecraft.class_2561;
import net.minecraft.class_2661;
import net.minecraft.class_2673;
import net.minecraft.class_3489;
import net.minecraft.class_3965;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_746;

public class SpawnerProtect
extends Module {
    public NumberSetting xhk;
    public NumberSetting ept;
    public NumberSetting yhb;
    public NumberSetting ysz;
    public BooleanSetting xd;
    public BooleanSetting cs;
    public BooleanSetting gpm;
    public BooleanSetting np;
    public NumberSetting mez;
    public StringSetting tq;
    public int hb;
    public int qod;
    public SpawnerState nri;
    public boolean lov;
    public String izh;
    public class_2338 tcb;
    public class_2338 vt;
    public int meb;
    public boolean ixe;
    public int ofd;
    public boolean cr;
    public boolean yby;
    public boolean szv;
    public int yy;
    public double kot;
    public double ykr;
    public double wgq;
    public boolean nk;
    public boolean hd;
    public int kes;
    public boolean pzv;
    public boolean frn;

    /*
     * Unable to fully structure code
     */
    public SpawnerProtect() {
        super("", "", -1, ModuleCategory.DONUT);
        var1 = 933615802;
        var10002 = new StringBuilder("\uc3a0\u37a1\ufba0\u53a1\u2fa1\u0ba1\u3fa1\uf7bf\ub7a0\u3fa1\u33a1\u47a1\u0ba1\u03a1\u47a1");
        for (var10001 = 0; var10001 < 15; ++var10001) {
            var57 = var10002.charAt(var10001);
            var10005 = (var57 & 65504) >> 5;
            var58 = ((var57 & 65504) >> 5 | var57 << 11) + 163;
            var167 = (((var57 & 65504) >> 5 | var57 << 11) + 163 & 65504) >> 5;
            var57 = (char)((((var10005 | var57 << 11) + 163 & 65504) >> 5 | ((var57 & 65504) >> 5 | var57 << 11) + 163 << 11) - 128 + 157);
            var10002.setCharAt(var10001, (char)((var167 | var58 << 11) - 128 + 157));
        }
        var6 = var10002.toString();
        var61 = new StringBuilder("\u900c\u100e\u300e\u500f\u100f\u9010\u300e\u900f\ud010\u9010\u300f\u300f\u900d\ub018\u100f\u900f\u700f\u1010\ud00e\ub018\ud00e\ub00e\u9010\u500e\u700f\u1010\uf00e\ud00e\ub018\u500e\ub00f\u1010\u700f\ub018\ud00e\u500f\u100f\u1010\u500f\u700f\u1010\ub018\u900f\ud00e\ub018\ud010\u300f\u500f\ud00e\u1010");
        for (var31 = 0; var31 < 50; ++var31) {
            var123 = var61.charAt(var31);
            var10006 = (var123 & 65024) >> 9;
            var124 = ((var123 & 65024) >> 9 | var123 << 7) + 232;
            var198 = (((var123 & 65024) >> 9 | var123 << 7) + 232 & 65520) >> 4;
            var123 = (char)((((var10006 | var123 << 7) + 232 & 65520) >> 4 | ((var123 & 65024) >> 9 | var123 << 7) + 232 << 12) - 87 ^ 93);
            var61.setCharAt(var31, (char)((var198 | var124 << 12) - 87 ^ 93));
        }
        this.name = var6;
        this.description = var61.toString();
        var10002 = new StringBuilder("\u0820\u08dc\u08b8\u08e4\u08b8\u08a0\u0898\u08c4\u0794\u0824\u08b8\u08e0\u08e4\u0898\u08cc\u08a0\u08a8");
        for (var10001 = 0; var10001 < 17; ++var10001) {
            var64 = var10002.charAt(var10001);
            var170 = (var64 & 65532) >> 2;
            var65 = ((var64 & 65532) >> 2 | var64 << 14) - 46;
            var171 = (((var64 & 65532) >> 2 | var64 << 14) - 46 & 0) >> 16;
            var66 = (char)((((var170 | var64 << 14) - 46 & 0) >> 16 | ((var64 & 65532) >> 2 | var64 << 14) - 46 << 0) - 220 - 187);
            var10002.setCharAt(var10001, (char)((var171 | var65 << 0) - 220 - 187));
        }
        this.xhk = new NumberSetting(var10002.toString(), 4.0, 20.0, 8.0, 1.0);
        var10002 = new StringBuilder("\uf32f\uf1af\uf12f\uf1ff\uf14f\uf12f\uf1bf\uf10f\ufe6f\uf4df\uf31f\uf16f\ufe0f\ufe1f\uf0ef\uf1bf\uf10f\uf12f");
        for (var10001 = 0; var10001 < 18; ++var10001) {
            var69 = var10002.charAt(var10001);
            var70 = (char)((((var69 & 65520) >> 4 | var69 << 12) ^ 96) + 42 + 159 + 42);
            var10002.setCharAt(var10001, (char)((((var69 & 65520) >> 4 | var69 << 12) ^ 96) + 42 + 159 + 42));
        }
        this.ept = new NumberSetting(var10002.toString(), 2.0, 10.0, 4.0, 1.0);
        var10000 = this;
        var10002 = new StringBuilder("\u310c\u3164\u3162\u3152\u3158\u316a\u3160\u3148\u316e\u3158\u3164\u3162\u30c6\u310e\u3150\u315e\u3148\u3178");
        for (var10001 = 0; var10001 < 18; ++var10001) {
            var73 = var10002.charAt(var10001) - 135;
            var76 = (char)((((((var73 & 64512) >> 10 | var73 << 6) + 52 & 49152) >> 14 | ((var73 & 64512) >> 10 | var73 << 6) + 52 << 2) & 65024) >> 9 | ((((var73 & 64512) >> 10 | var73 << 6) + 52 & 49152) >> 14 | ((var73 & 64512) >> 10 | var73 << 6) + 52 << 2) << 7);
            var10002.setCharAt(var10001, (char)((((((var73 & 64512) >> 10 | var73 << 6) + 52 & 49152) >> 14 | ((var73 & 64512) >> 10 | var73 << 6) + 52 << 2) & 65024) >> 9 | ((((var73 & 64512) >> 10 | var73 << 6) + 52 & 49152) >> 14 | ((var73 & 64512) >> 10 | var73 << 6) + 52 << 2) << 7));
        }
        var13 = new NumberSetting(var10002.toString(), 20.0, 100.0, 30.0, 1.0);
        var39 = 0;
        var61 = new StringBuilder("\u8017\u2010\u6011\u6010\u6013\u0019\u8013\ue010\u0019\ue013\u2011\u2010\u8013\u0019\u4011\ua011\uc011\ue010\u4013\ua011\u0019\u6011\ue010\uc010\uc011\u2010\u4013\ua010\u2010\uc010\ue011\u0019\u6013\u0013\u2011\ue013\uc010\ua011\u4013\u0019\u2010\u6013\u0019\u4011\u4013\ue010\u6010\ua011\uc010\u0019\u0018\uc011\ue010\u4013\u0019\u0010\u2010\ue011\u0010\u0019\u0013\u2010\uc010\ue011\u2018");
        block13: while (true) {
            var1 = 1512649604;
            while (true) {
                block24: {
                    block25: {
                        switch ((var1 - 1791866608 - 169959354 - 984747666 ^ 392160032) + 1232305605 - 1434451473) {
                            case -1312068324: {
                                var10002 = var61;
                                if (var39 < 65) {
                                    var164 = var61.charAt(var39);
                                    var165 = (char)(((var164 & 57344) >> 13 | var164 << 3) ^ 219 ^ 124 ^ 135 ^ 200);
                                    var61.setCharAt(var39, (char)(((var164 & 57344) >> 13 | var164 << 3) ^ 219 ^ 124 ^ 135 ^ 200));
                                    ++var39;
                                    continue block13;
                                }
                                var1 = 627044244;
                                break;
                            }
                            case 151947661: {
                                var10002 = var61;
                                if (var39 >= 41) ** GOTO lbl73
                                var139 = var61.charAt(var39);
                                var140 = (char)((((var139 & 49152) >> 14 | var139 << 2) + 128 ^ 140) + 143 ^ 32);
                                var61.setCharAt(var39, (char)((((var139 & 49152) >> 14 | var139 << 2) + 128 ^ 140) + 143 ^ 32));
                                ++var39;
                                break block24;
lbl73:
                                // 1 sources

                                var1 = -440256989;
                                break;
                            }
                            default: {
                                var10002 = var61;
                                if (var39 >= 46) ** GOTO lbl86
                                var134 = var61.charAt(var39) + 121;
                                var199 = (var134 & 65528) >> 3;
                                var135 = (((var134 & 65528) >> 3 | var134 << 13) ^ 49) + 231;
                                var200 = ((((var134 & 65528) >> 3 | var134 << 13) ^ 49) + 231 & 65472) >> 6;
                                var136 = (char)((((var199 | var134 << 13) ^ 49) + 231 & 65472) >> 6 | (((var134 & 65528) >> 3 | var134 << 13) ^ 49) + 231 << 10);
                                var61.setCharAt(var39, (char)(var200 | var135 << 10));
                                ++var39;
                                break block25;
lbl86:
                                // 1 sources

                                var1 = 1794615055;
                            }
                        }
                        switch (var1 + 903182521 + 233488750 - 1285269841 - 855280288 - 1445974274 + 868803112) {
                            case -2021307009: {
                                var10000.mez = var13.oih(var10002.toString());
                                var10002 = new StringBuilder("\u3ff6\ubfea\uffe9\u7fe7\u3fe8\u3fe8\u3fe7");
                                for (var10001 = 0; var10001 < 7; ++var10001) {
                                    var117 = var10002.charAt(var10001) + 169 ^ 137;
                                    var195 = (var117 & 57344) >> 13;
                                    var118 = ((var117 & 57344) >> 13 | var117 << 3) ^ 28;
                                    var196 = ((((var117 & 57344) >> 13 | var117 << 3) ^ 28) & 65534) >> 1;
                                    var119 = (char)((((var195 | var117 << 3) ^ 28) & 65534) >> 1 | (((var117 & 57344) >> 13 | var117 << 3) ^ 28) << 15);
                                    var10002.setCharAt(var10001, (char)(var196 | var118 << 15));
                                }
                                this.tq = new StringSetting(var10002.toString(), "").eu();
                                this.nri = SpawnerState.hdo;
                                var4 = this.mez;
                                var29 = this.np;
                                Objects.requireNonNull(var29);
                                var4.visible((Supplier<Object>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, ax(), ()Ljava/lang/Object;)((BooleanSetting)var29));
                                this.addSettings(new Setting[]{this.xd, this.xhk, this.ept, this.yhb, this.ysz, this.cs, this.gpm, this.np, this.mez, this.tq});
                                return;
                            }
                            default: {
                                var10000.yhb = var13.oih(var10002.toString());
                                var10000 = this;
                                var10002 = new StringBuilder("\u600f\ue010\u1011\ub010\u3010\uf00b\ub00e\ue010\u0010\u3010\uf00b\u300e\u4010\ub010\u0010\u8011");
                                for (var10001 = 0; var10001 < 16; ++var10001) {
                                    var110 = var10002.charAt(var10001);
                                    var191 = (var110 & 61440) >> 12;
                                    var111 = ((var110 & 61440) >> 12 | var110 << 4) - 159;
                                    var192 = (((var110 & 61440) >> 12 | var110 << 4) - 159 & 65532) >> 2;
                                    var112 = ((var191 | var110 << 4) - 159 & 65532) >> 2 | ((var110 & 61440) >> 12 | var110 << 4) - 159 << 14;
                                    var191 = ((var192 | var111 << 14) & 65520) >> 4;
                                    var113 = ((var192 | var111 << 14) & 65520) >> 4 | var112 << 12;
                                    var194 = ((((var192 | var111 << 14) & 65520) >> 4 | var112 << 12) & 64512) >> 10;
                                    var114 = (char)(((var191 | var112 << 12) & 64512) >> 10 | (((var192 | var111 << 14) & 65520) >> 4 | var112 << 12) << 6);
                                    var10002.setCharAt(var10001, (char)(var194 | var113 << 6));
                                }
                                var13 = new NumberSetting(var10002.toString(), 20.0, 200.0, 60.0, 10.0);
                                var39 = 0;
                                var61 = new StringBuilder("\ua0c7\ucac7\ubec7\ucec7\udec7\u38c7\ue0c7\ud6c7\u38c7\ue6c7\ubac7\ucac7\ue0c7\u38c7\ubac7\uc4c7\ue0c7\uc2c7\udcc7\u38c7\ue0c7\uc2c7\ud0c7\uc2c7\ud8c7\ud6c7\udcc7\ue0c7\u38c7\uc4c7\ud6c7\udcc7\u38c7\ue6c7\ud6c7\udcc7\ud0c7\uc0c7\u38c7\ue0c7\ud6c7\u38c7\ud0c7\ud6c7\ubac7\uc0c7");
                                break;
                            }
                            case 213565035: {
                                var10000.ysz = var13.oih(var10002.toString());
                                var10002 = new StringBuilder("\u05ee\u070e\u077e\u078e\u083e\u072e\u035e\u06fe\u083e\u07ee\u072e\u077e\u071e\u084e");
                                for (var10001 = 0; var10001 < 14; ++var10001) {
                                    var83 = (var10002.charAt(var10001) ^ 245) - 95 - 182 ^ 150;
                                    var84 = (char)((var83 & 65520) >> 4 | var83 << 12);
                                    var10002.setCharAt(var10001, (char)((var83 & 65520) >> 4 | var83 << 12));
                                }
                                this.xd = new BooleanSetting(var10002.toString(), true);
                                var10002 = new StringBuilder("\u10d5\u1b15\u1955\u1855\u1c95\u0815\u1255\u1b95\u1d95\u1955\u1b95\u1d15\u1bd5\u1c95\u1e55");
                                for (var10001 = 0; var10001 < 15; ++var10001) {
                                    var87 = var10002.charAt(var10001) - 21;
                                    var180 = (var87 & 63488) >> 11;
                                    var88 = (var87 & 63488) >> 11 | var87 << 5;
                                    var181 = (((var87 & 63488) >> 11 | var87 << 5) & 32768) >> 15;
                                    var89 = ((var180 | var87 << 5) & 32768) >> 15 | ((var87 & 63488) >> 11 | var87 << 5) << 1;
                                    var180 = ((var181 | var88 << 1) & 65532) >> 2;
                                    var90 = ((var181 | var88 << 1) & 65532) >> 2 | var89 << 14;
                                    var183 = ((((var181 | var88 << 1) & 65532) >> 2 | var89 << 14) & 64512) >> 10;
                                    var91 = (char)(((var180 | var89 << 14) & 64512) >> 10 | (((var181 | var88 << 1) & 65532) >> 2 | var89 << 14) << 6);
                                    var10002.setCharAt(var10001, (char)(var183 | var90 << 6));
                                }
                                this.cs = new BooleanSetting(var10002.toString(), false);
                                var10002 = new StringBuilder("\u0a7f\u0f5f\u0dff\u0e9f\u0d3f\u04df\u09bf\u0e1f\u04df\u093f\u0c7f\u0ddf\u0d3f\u0e7f\u0f5f");
                                for (var10001 = 0; var10001 < 15; ++var10001) {
                                    var94 = (var10002.charAt(var10001) - 206 - 151 ^ 98) + 232;
                                    var95 = (char)((var94 & 65504) >> 5 | var94 << 11);
                                    var10002.setCharAt(var10001, (char)((var94 & 65504) >> 5 | var94 << 11));
                                }
                                this.gpm = new BooleanSetting(var10002.toString(), true);
                                var10002 = new StringBuilder("\u082e\u0d6e\u0dce\u0c4e\u0d4e\u03ee\u082e\u0e2e\u0c8e\u0c0e\u0d4e\u03ee\u086e\u0c8e\u0e6e\u0c8e\u0c4e\u0e6e\u0d0e\u0dce\u0dae");
                                for (var10001 = 0; var10001 < 21; ++var10001) {
                                    var98 = var10002.charAt(var10001) + 20 ^ 2;
                                    var101 = (char)((((((var98 & 65534) >> 1 | var98 << 15) & 65504) >> 5 | ((var98 & 65534) >> 1 | var98 << 15) << 11) & 32768) >> 15 | ((((var98 & 65534) >> 1 | var98 << 15) & 65504) >> 5 | ((var98 & 65534) >> 1 | var98 << 15) << 11) << 1);
                                    var10002.setCharAt(var10001, (char)((((((var98 & 65534) >> 1 | var98 << 15) & 65504) >> 5 | ((var98 & 65534) >> 1 | var98 << 15) << 11) & 32768) >> 15 | ((((var98 & 65534) >> 1 | var98 << 15) & 65504) >> 5 | ((var98 & 65534) >> 1 | var98 << 15) << 11) << 1));
                                }
                                var22 = new BooleanSetting(var10002.toString(), false);
                                var61 = new StringBuilder("\u8155\u90d5\u9955\u90d5\u8fd5\u9955\u97d5\u6f55\u9055\u9555\u95d5\u8fd5\u93d5\u97d5\u6f55\u9055\u90d5\u92d5\u9655\u91d5\u6f55\u9055\u9855\u95d5\u93d5\u90d5\u9655\u6f55\u92d5\u9655\u6f55\u9555\u95d5\u8ed5\u9155\u90d5\u9155\u6f55\u8fd5\u9355\u98d5\u9655\u93d5\u97d5\u6f55\u8ed5\u9655\u9155\u6f55\u9555\u95d5\u91d5\u97d5\u6f55\u95d5\u98d5\u9955\u6f55\u8ed5\u9255\u9955\u90d5\u9855\u6f55\u9955\u9355\u9855\u90d5\u97d5\u9355\u95d5\u9555\u9155");
                                for (var49 = 0; var49 < 73; ++var49) {
                                    var153 = var61.charAt(var49) - 149 ^ 192;
                                    var202 = (var153 & 49152) >> 14;
                                    var154 = (var153 & 49152) >> 14 | var153 << 2;
                                    var203 = (((var153 & 49152) >> 14 | var153 << 2) & 65024) >> 9;
                                    var155 = (char)((((var202 | var153 << 2) & 65024) >> 9 | ((var153 & 49152) >> 14 | var153 << 2) << 7) - 188);
                                    var61.setCharAt(var49, (char)((var203 | var154 << 7) - 188));
                                }
                                this.np = var22.aud(var61.toString());
                                var10000 = this;
                                var10002 = new StringBuilder("\u0da8\u13a8\u1208\u1188\u12c8\u0968\u0fe8\u1268\u13a8\u1208\u13c8\u1268\u1348\u12e8\u11e8");
                                for (var10001 = 0; var10001 < 15; ++var10001) {
                                    var106 = var10002.charAt(var10001) + 219 ^ 3;
                                    var107 = (char)(((var106 & 65504) >> 5 | var106 << 11) - 228 + 178);
                                    var10002.setCharAt(var10001, (char)(((var106 & 65504) >> 5 | var106 << 11) - 228 + 178));
                                }
                                var13 = new NumberSetting(var10002.toString(), 1.0, 20.0, 5.0, 1.0);
                                var39 = 0;
                                var61 = new StringBuilder("\uffb4\ubfb2\ubfac\uffaf\ubfae\uffb3\u7fdf\u3fb3\uffae\u7fdf\uffaf\u7fac\u3fb3\u3fae\u3fac\u7fdf\uffaf\uffb3\ubfae\ubfaf\u3fac\u3fb2\u7fdf\uffaf\ubfae\uffae\u3fb3\uffb3\ubfae\u7fdf\u7fac\u3fb3\u3fad\u3fad\ubfad\uffac\u3fad\u7fdf\u3fb3\ubfb2\u7fb2");
                                break block24;
                            }
                        }
                    }
                    var1 = -368042750;
                    continue;
                }
                var1 = -1310322635;
            }
            break;
        }
    }

    @Override
    public native void onEnable();

    @Override
    public void onDisable() {
        super.onDisable();
        if (this.mc.field_1724 != null) {
            InputUtil.vn(false);
            WorldHelper.rvz(false, true);
        }
    }

    /*
     * Unable to fully structure code
     */
    @EventHandler
    public void wy(PacketReceiveEvent var1) {
        block32: {
            var7 = -533621056;
            if (!this.np.ax()) break block32;
            var7 = 576807514;
            block22: while (true) {
                switch ((var7 - 1092638530 + 639314912 + 739110014 + 1766539425 ^ 1685277287) - 1427862566) {
                    default: {
                        if (this.mc.field_1724 != null && this.mc.field_1687 != null) {
                            var7 = -6675752;
                            continue block22;
                        }
                        var7 = -1521648081;
                        continue block22;
                    }
                    case -931005748: {
                        var4_3 = var1.emx;
                        if (!(var4_3 instanceof class_2673)) ** GOTO lbl163
                        var2 = (class_2673)var4_3;
                        if (var2.method_11532() != 2001) {
                            return;
                        }
                        var8 = var2.method_11531();
                        var10000 = this.mc.field_1724;
                        var5 = var6 = var8.method_10260();
                        var4 = var8.method_10263();
                        var10001 = new StringBuilder();
                        var10002 = 0;
                        var10003 = new StringBuilder("\u096d\u054d\u062d\u06ad\u049d\u058d\u046d\u04fd\u054d\u04bd\u069d\u04bd\u04ed\u045d\u054d\u05ad\u045d\u05cd\u019d\u07bd\u04dd\u04ed\u05ad\u052d\u019d\u05bd\u04bd\u04ed\u052d\u054d\u04fd\u019d\u058d\u045d\u019d");
                        block23: while (true) {
                            var7 = 1181637615;
                            while (true) {
                                switch ((var7 + 793264355 - 1937189591 - 447933131 ^ 875992285 ^ 1268457366) - 103895085) {
                                    case -1846559666: {
                                        var16 = var10003;
                                        if (var10002 < 35) {
                                            var53 = var10003.charAt(var10002) ^ 91 ^ 102;
                                            var54 = (char)(((var53 & 65520) >> 4 | var53 << 12) + 4 ^ 62);
                                            var10003.setCharAt(var10002, (char)(((var53 & 65520) >> 4 | var53 << 12) + 4 ^ 62));
                                            ++var10002;
                                            continue block23;
                                        }
                                        var7 = 1459663095;
                                        break;
                                    }
                                    case 68993059: {
                                        var16 = var10003;
                                        if (var10002 >= 50) ** GOTO lbl50
                                        var41 = var10003.charAt(var10002) + 242;
                                        var69 = (var41 & 63488) >> 11;
                                        var42 = (var41 & 63488) >> 11 | var41 << 5;
                                        var70 = (((var41 & 63488) >> 11 | var41 << 5) & 65532) >> 2;
                                        var43 = (char)((((var69 | var41 << 5) & 65532) >> 2 | ((var41 & 63488) >> 11 | var41 << 5) << 14) - 156 + 26);
                                        var10003.setCharAt(var10002, (char)((var70 | var42 << 14) - 156 + 26));
                                        ++var10002;
                                        ** GOTO lbl161
lbl50:
                                        // 1 sources

                                        var7 = 1559579925;
                                        break;
                                    }
                                    case 825731743: {
                                        var16 = var10003;
                                        if (var10002 >= 2) ** GOTO lbl60
                                        var37 = (var10003.charAt(var10002) - 144 ^ 1) - 87;
                                        var38 = (char)(((var37 & 49152) >> 14 | var37 << 2) - 139);
                                        var10003.setCharAt(var10002, (char)(((var37 & 49152) >> 14 | var37 << 2) - 139));
                                        ++var10002;
                                        ** GOTO lbl159
lbl60:
                                        // 1 sources

                                        var7 = -1030903785;
                                        break;
                                    }
                                    default: {
                                        var16 = var10003;
                                        if (var10002 >= 2) ** GOTO lbl73
                                        var32 = var10003.charAt(var10002) ^ 190 ^ 249;
                                        var66 = (var32 & 65504) >> 5;
                                        var33 = (var32 & 65504) >> 5 | var32 << 11;
                                        var67 = (((var32 & 65504) >> 5 | var32 << 11) & 49152) >> 14;
                                        var34 = (char)((((var66 | var32 << 11) & 49152) >> 14 | ((var32 & 65504) >> 5 | var32 << 11) << 2) + 174);
                                        var10003.setCharAt(var10002, (char)((var67 | var33 << 2) + 174));
                                        ++var10002;
                                        ** GOTO lbl155
lbl73:
                                        // 1 sources

                                        var7 = 749527204;
                                        break;
                                    }
                                    case 2033673855: {
                                        var16 = var10003;
                                        if (var10002 >= 17) ** GOTO lbl86
                                        var27 = var10003.charAt(var10002) ^ 50;
                                        var10006 = (var27 & 64512) >> 10;
                                        var28 = ((var27 & 64512) >> 10 | var27 << 6) - 128 - 129;
                                        var65 = (((var27 & 64512) >> 10 | var27 << 6) - 128 - 129 & 65504) >> 5;
                                        var29 = (char)(((var10006 | var27 << 6) - 128 - 129 & 65504) >> 5 | ((var27 & 64512) >> 10 | var27 << 6) - 128 - 129 << 11);
                                        var10003.setCharAt(var10002, (char)(var65 | var28 << 11));
                                        ++var10002;
                                        ** GOTO lbl157
lbl86:
                                        // 1 sources

                                        var7 = 857662304;
                                    }
                                }
                                switch ((var7 - 364860240 - 1976125443 ^ 1534333170 ^ 1654317676) - 88445448 + 592814869) {
                                    case -1227175716: {
                                        var10001 = var10001.append(var16.toString()).append(var5);
                                        var10002 = 0;
                                        var10003 = new StringBuilder("\uc115\uc110");
                                        ** GOTO lbl159
                                    }
                                    case -1131885664: {
                                        var10000.method_7353((class_2561)class_2561.method_43470((String)var10001.append(var16.toString()).toString()), false);
                                        var6 = this.qod;
                                        var10001 = new StringBuilder();
                                        var10002 = 0;
                                        var10003 = new StringBuilder("\u3142\u7136\uf139\u7139\u4137\u5136\u3137\ua136\u1136\u6137\u4139\u6137\ub136\u0137\u1136\u7136\u0137\u9139\u413a\u6138\u8136\ub136\u7136\uf136\u413a\u6136\u6137\u1136\u5136\uf136\u413a\u0136\u1136\u0137\u1136\u7136\u0137\ud136\ub136\ua136\u413a\u0137\u6137\ud136\u3136\u3136\u1136\u6137\u1136\u0136\u413a\uc13a");
                                        block25: while (true) {
                                            var7 = -1067602150;
                                            while (true) {
                                                switch ((var7 ^ 166942562 ^ 1154401505 ^ 643586589 ^ 1883897232 ^ 956223999) + 217239831) {
                                                    default: {
                                                        var18 = var10003;
                                                        if (var10002 < 52) {
                                                            var49 = var10003.charAt(var10002);
                                                            var71 = (var49 & 65534) >> 1;
                                                            var50 = ((var49 & 65534) >> 1 | var49 << 15) - 155;
                                                            var72 = (((var49 & 65534) >> 1 | var49 << 15) - 155 & 63488) >> 11;
                                                            var49 = (char)((((var71 | var49 << 15) - 155 & 63488) >> 11 | ((var49 & 65534) >> 1 | var49 << 15) - 155 << 5) ^ 158 ^ 250);
                                                            var10003.setCharAt(var10002, (char)((var72 | var50 << 5) ^ 158 ^ 250));
                                                            ++var10002;
                                                            continue block25;
                                                        }
                                                        var7 = -2128703368;
                                                        break;
                                                    }
                                                    case 1826118973: {
                                                        var18 = var10003;
                                                        if (var10002 >= 17) ** GOTO lbl122
                                                        var10003.setCharAt(var10002, (char)((var10003.charAt(var10002) ^ 104 ^ 213 ^ 107 ^ 79) + 248));
                                                        ++var10002;
                                                        ** GOTO lbl132
lbl122:
                                                        // 1 sources

                                                        var7 = 2080301297;
                                                    }
                                                }
                                                switch (((var7 ^ 443693378) + 1176469082 + 330049862 + 373179880 ^ 1473528511) + 1792920831) {
                                                    case -947871364: {
                                                        var10001 = var10001.append(var18.toString()).append(var6);
                                                        var10002 = 0;
                                                        var10003 = new StringBuilder("\uffb1\ufff3\uffe3\ufff4\ufff0\uffea\uffe2\uffb1\ufff5\ufff4\uffe5\ufff4\ufff2\uffe5\ufff4\ufff5\uffa8");
                                                        break;
                                                    }
                                                    default: {
                                                        this.fzo(var10001.append(var18.toString()).toString(), true);
                                                        return;
                                                    }
                                                }
lbl132:
                                                // 2 sources

                                                var7 = 2083744215;
                                            }
                                            break;
                                        }
                                    }
                                    case 110253161: {
                                        var10001 = var10001.append(var16.toString()).append(var5);
                                        var10002 = 0;
                                        var10003 = new StringBuilder("\u842a\u8426\u0426\u0418\u8409\u8405\u8405\u840a\u0409\u8405\u0426\u8409\u840c\u040c\u0429\u0429\u0429");
                                        ** GOTO lbl157
                                    }
                                    default: {
                                        var10001 = var10001.append(var16.toString()).append(var4);
                                        var10002 = 0;
                                        var10003 = new StringBuilder("\ufbb0\ufbd0");
                                        break;
                                    }
                                    case 754716519: {
                                        var10000.method_7353((class_2561)class_2561.method_43470((String)var10001.append(var16.toString()).append(var6).toString()), false);
                                        ++this.qod;
                                        if (this.qod < this.mez.fzg()) {
                                            return;
                                        }
                                        var10000 = this.mc.field_1724;
                                        var5 = this.qod;
                                        var10001 = new StringBuilder();
                                        var10002 = 0;
                                        var10003 = new StringBuilder("\u1f33\u9f2a\u9f29\u9f28\u3f2c\u5f2a\u1f2d\uff2c\udf2a\u7f2c\u3f28\u7f2c\u1f2c\ubf2c\udf2a\u9f2a\ubf2c\udf29\u3f22\u7f26\ubf2b\u1f2c\u9f2a\u9f2b\u3f22\u7f2a\u7f2c\udf2a\u5f2a\u9f2b\u3f22\ubf2c\u3f2b\u7f2c\udf2a\u9f2c\u3f2b\u1f2c\ubf2b\ubf2a\u3f22\u7f2c\udf2a\u5f2a\u9f2a\u3f2b\udf2a\ubf2a\u3f22\u3f23");
                                        ** GOTO lbl161
                                    }
                                }
lbl155:
                                // 2 sources

                                var7 = 1971763870;
                                continue;
lbl157:
                                // 2 sources

                                var7 = 1604784806;
                                continue;
lbl159:
                                // 2 sources

                                var7 = -1482209722;
                                continue;
lbl161:
                                // 2 sources

                                var7 = -725258278;
                            }
                            break;
                        }
lbl163:
                        // 1 sources

                        return;
                    }
                    case 649511269: 
                }
                break;
            }
            return;
        }
    }

    @EventHandler
    public void gd(WorldTickEvent param1) {
    }

    public void swz() {
        class_1707 var1;
        int var4 = -1730401530;
        class_1703 class_17032 = this.mc.field_1724.field_7512;
        if (class_17032 instanceof class_1707 && (var1 = (class_1707)class_17032).method_17388() == 4) {
            var4 = -123829874;
            block6: while (true) {
                switch ((var4 - 97525594 ^ 0x7E6AF283) - 1219442693 + 1308190806 - 1302833874 + 711569471) {
                    default: {
                        if (!this.ixe) {
                            int var5 = 45;
                            block7: while (true) {
                                var4 = -2018125997;
                                block8: while (true) {
                                    switch (var4 + 1174168132 + 2059056032 + 1946235084 + 1280522078 - 68378343 - 1918028124) {
                                        case -1839518434: {
                                            if (var5 <= 80) {
                                                class_1799 var3 = (class_1799)this.mc.field_1724.field_7512.method_7602().get(var5);
                                                if (var3.method_7909() != class_1802.field_8162 && var3.method_7909() != class_1802.field_8849 && !var3.method_31573(class_3489.field_42614)) {
                                                    this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, var5, 0, class_1713.field_7794, (class_1657)this.mc.field_1724);
                                                }
                                                ++var5;
                                                continue block7;
                                            }
                                            var4 = -335039363;
                                            continue block8;
                                        }
                                    }
                                    break;
                                }
                                break;
                            }
                            this.ixe = true;
                            this.hb = 5;
                            return;
                        }
                        var4 = -395268169;
                        continue block6;
                    }
                    case 2127992988: 
                }
                break;
            }
            this.mc.field_1724.method_7346();
            this.nri = SpawnerState.crj;
            this.hb = 5;
            return;
        }
        class_634 var10000 = this.mc.method_1562();
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("sell");
        var10000.method_45730("sell");
        this.hb = 10;
    }

    public void xja() {
        int var3 = 1959224601;
        if (!this.frn) {
            this.frn = true;
            if (this.gpm.ax()) {
                this.vt = this.ec(6, class_2246.field_10443);
                this.pzv = this.vt != null;
            }
            var3 = 997260836;
        } else {
            var3 = -1324105758;
        }
        block16: while (true) {
            switch ((var3 - 639904791 ^ 0x299DD63A) + 2034358889 - 1088648238 - 1288208779 + 759711981) {
                case -1631429542: {
                    return;
                }
                case -1591859515: {
                    InputUtil.vn(true);
                    if (!this.tzb()) {
                        if (!this.rgx()) {
                            boolean var7 = false;
                            StringBuilder var10 = new StringBuilder("\u00a7c[SpawnerProtect] Lost silk touch pickaxe!");
                            this.fzo("\u00a7c[SpawnerProtect] Lost silk touch pickaxe!", true);
                            return;
                        }
                        var3 = -268894737;
                        continue block16;
                    }
                    var3 = 418296604;
                    continue block16;
                }
                case -1135578226: {
                    if (this.mc.field_1724.field_7512 instanceof class_1707) {
                        this.mc.field_1724.method_7346();
                        this.hb = 5;
                        return;
                    }
                    var3 = -943301847;
                    continue block16;
                }
                case -506039080: {
                    this.nri = SpawnerState.wcn;
                    var3 = -761387874;
                    continue block16;
                }
                default: {
                    if (this.tcb == null) {
                        this.tcb = this.ec(5, class_2246.field_10260);
                        if (this.tcb == null) {
                            InputUtil.vn(false);
                            WorldHelper.rvz(false, true);
                            if (!this.cr) {
                                this.ww();
                                this.cr = true;
                            }
                            var3 = -1719742103;
                            continue block16;
                        }
                        var3 = 1924394626;
                        continue block16;
                    }
                    var3 = 1151621130;
                    continue block16;
                }
                case -114870913: {
                    this.hb = 5;
                    return;
                }
                case 725547583: {
                    this.nri = SpawnerState.wcn;
                    var3 = -761387874;
                    continue block16;
                }
                case 1341926246: {
                    class_2248 var1 = this.mc.field_1687.method_8320(this.tcb).method_26204();
                    if (!var1.equals(class_2246.field_10260)) {
                        WorldHelper.rvz(false, true);
                        ++this.meb;
                        if (this.meb > this.yhb.fzg()) {
                            ++this.ofd;
                            ++this.yy;
                            this.tcb = null;
                            this.meb = 0;
                            if (this.yby && this.yy >= 1 && this.eeo()) {
                                this.yy = 0;
                                this.nri = SpawnerState.jkb;
                            }
                        }
                        var3 = 1233224158;
                    } else {
                        var3 = -409889624;
                    }
                    switch (var3 - 1231117198 ^ 0x6502534A ^ 0x1A6AA008 ^ 0x7A85D7F0 ^ 0x2DB1A9C2 ^ 0x756CC8C4) {
                        default: {
                            this.meb = 0;
                            YawPitch var2 = WorldHelper.em((class_1297)this.mc.field_1724, this.tcb.method_46558());
                            this.mc.field_1724.method_36456((float)var2.dz());
                            this.mc.field_1724.method_36457((float)var2.qyd());
                            WorldHelper.rvz(true, true);
                            return;
                        }
                        case 1561355236: 
                    }
                    return;
                }
                case 1409257659: {
                    if (this.gpm.ax()) {
                        if (this.eeo()) {
                            this.nri = SpawnerState.fax;
                            var3 = -761387874;
                            continue block16;
                        }
                        var3 = 126467352;
                        continue block16;
                    }
                    var3 = 126467352;
                    continue block16;
                }
                case 1437544916: {
                    if (!this.gpm.ax()) {
                        var3 = -1324105758;
                        continue block16;
                    }
                    if (this.pzv) {
                        var3 = -1324105758;
                        continue block16;
                    }
                    class_746 var10000 = this.mc.field_1724;
                    boolean var10001 = false;
                    StringBuilder var10002 = new StringBuilder("\u00a7c[SpawnerProtect] No echest nearby, will mine and log out.");
                    var10000.method_7353(class_2561.method_30163((String)"\u00a7c[SpawnerProtect] No echest nearby, will mine and log out."), false);
                    var3 = -1324105758;
                    continue block16;
                }
                case 1940234501: {
                    if (!this.szv) {
                        if (!this.yby) {
                            if (!this.pzv) {
                                var3 = 1646347951;
                                continue block16;
                            }
                            var3 = 954261819;
                            continue block16;
                        }
                        var3 = 1646347951;
                        continue block16;
                    }
                    var3 = 1646347951;
                    continue block16;
                }
                case 2112897518: 
            }
            this.meb = 0;
            var3 = 1151621130;
        }
    }

    public void svm() {
        int var4 = -652241102;
        WorldHelper.rvz(false, true);
        InputUtil.vn(false);
        class_1703 class_17032 = this.mc.field_1724.field_7512;
        if (class_17032 instanceof class_1707) {
            class_1707 var5 = (class_1707)class_17032;
            if (var5.method_17388() == 6) {
                this.nri = SpawnerState.jts;
            } else {
                this.mc.field_1724.method_7346();
                this.hb = 5;
            }
        } else {
            var4 = 421468322;
            while (true) {
                switch ((var4 + 443258756 - 1779539329 ^ 0x47ECDE73) + 1151130271 + 765835412 + 1324041610) {
                    case -432762033: {
                        class_3965 var6;
                        YawPitch var1 = WorldHelper.em((class_1297)this.mc.field_1724, this.vt.method_46558());
                        this.mc.field_1724.method_36456((float)var1.dz());
                        this.mc.field_1724.method_36457((float)var1.qyd());
                        class_239 class_2392 = this.mc.field_1765;
                        if (class_2392 instanceof class_3965 && this.mc.field_1687.method_8320((var6 = (class_3965)class_2392).method_17777()).method_26204() == class_2246.field_10443) {
                            WorldHelper.cy(var6, true);
                            this.hb = 10;
                        }
                        return;
                    }
                    default: {
                        class_746 var10000 = this.mc.field_1724;
                        boolean var10001 = false;
                        StringBuilder var10002 = new StringBuilder("\u00a7c[SpawnerProtect] Echest gone! Logging out with spawners.");
                        var10000.method_7353(class_2561.method_30163((String)"\u00a7c[SpawnerProtect] Echest gone! Logging out with spawners."), false);
                        this.nri = SpawnerState.wcn;
                        return;
                    }
                    case 1338221971: 
                }
                if (this.vt != null && this.mc.field_1687.method_8320(this.vt).method_26204() == class_2246.field_10443) {
                    var4 = -1299158306;
                    continue;
                }
                var4 = 2007067315;
            }
        }
    }

    public void oz() {
        class_1707 var1;
        int var6 = -1520940983;
        class_1703 class_17032 = this.mc.field_1724.field_7512;
        if (class_17032 instanceof class_1707 && (var1 = (class_1707)class_17032).method_17388() == 6) {
            int var7 = 0;
            int var3 = 0;
            while (true) {
                var6 = -1509083742;
                block10: while (true) {
                    switch (var6 - 46765738 + 853096879 - 1298205703 - 256235887 + 1051011563 + 232342035) {
                        case -1890197718: {
                            boolean var8 = false;
                            int var4 = 54;
                            block11: while (true) {
                                var6 = 13900309;
                                block12: while (true) {
                                    switch (((var6 ^ 0x6F381499) - 847679289 + 690788065 ^ 0x6EAF0DCC ^ 0x7DB113E4) + 115074158) {
                                        case -1255010296: {
                                            return;
                                        }
                                        case 660501096: {
                                            if (!var8) {
                                                this.mc.field_1724.method_7346();
                                                this.hb = 5;
                                                this.nri = SpawnerState.wcn;
                                            }
                                            var6 = -1449510253;
                                            continue block12;
                                        }
                                    }
                                    if (var4 < 90) {
                                        class_1792 var5 = ((class_1799)this.mc.field_1724.field_7512.method_7602().get(var4)).method_7909();
                                        if (var5 == class_1802.field_8849) {
                                            this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, var4, 0, class_1713.field_7794, (class_1657)this.mc.field_1724);
                                            var8 = true;
                                            this.hb = 2;
                                            return;
                                        }
                                        ++var4;
                                        continue block11;
                                    }
                                    var6 = 1406048435;
                                }
                                break;
                            }
                        }
                        default: {
                            if (var3 < 54) {
                                if (((class_1799)this.mc.field_1724.field_7512.method_7602().get(var3)).method_7909() == class_1802.field_8162) {
                                    ++var7;
                                }
                                var6 = 1434711200;
                                continue block10;
                            }
                            var6 = -482562336;
                            continue block10;
                        }
                        case 52680813: {
                            if (var7 == 0) {
                                this.mc.field_1724.method_7346();
                                boolean var10001 = false;
                                StringBuilder var10002 = new StringBuilder("\u00a7c[SpawnerProtect] Echest full! Leaving with spawners.");
                                this.fzo("\u00a7c[SpawnerProtect] Echest full! Leaving with spawners.", true);
                                return;
                            }
                            var6 = 1869526429;
                            continue block10;
                        }
                        case 1969954349: 
                    }
                    break;
                }
                ++var3;
            }
        }
        this.mc.field_1724.method_7346();
        this.nri = SpawnerState.fax;
        this.hb = 5;
    }

    public void wck() {
    }

    public void abm(class_1657 var1) {
        this.lov = true;
        this.izh = var1.method_5477().getString();
        this.pzv = false;
        this.frn = false;
        this.nri = SpawnerState.hdo;
        class_746 var10000 = this.mc.field_1724;
        String var2 = this.izh;
        StringBuilder var10001 = new StringBuilder();
        boolean var10002 = false;
        StringBuilder var10003 = new StringBuilder("\u00a7e[SpawnerProtect] Player detected: ");
        var10000.method_7353(class_2561.method_30163((String)var10001.append("\u00a7e[SpawnerProtect] Player detected: ").append(var2).toString()), false);
        this.isl(var1);
    }

    public class_1657 xv() {
        int var9 = 977767231;
        class_1657 var1 = null;
        double var2 = Double.MAX_VALUE;
        Iterator var4 = this.mc.field_1687.method_18112().iterator();
        block6: while (true) {
            var9 = 411996433;
            block7: while (true) {
                switch (((var9 ^ 0x1476A332) + 483529680 ^ 0x5FF02984 ^ 0x63EC0DC4) - 686940800 - 31393744) {
                    default: {
                        if (var4.hasNext()) {
                            class_1297 var5 = (class_1297)var4.next();
                            if (!(var5 instanceof class_1657)) continue block6;
                            class_1657 var6 = (class_1657)var5;
                            if (var5 == this.mc.field_1724) continue block6;
                            var9 = 1555893723;
                            block8: while (true) {
                                switch ((var9 ^ 0x6B12F2C4 ^ 0x60ABB59C) - 359633092 - 2091909546 - 2080118669 - 719387730) {
                                    case 503817270: {
                                        if (this.xd.ax() && ((Friends)KryptonClient.euq.bs.is(Friends.class)).vo(var6)) continue block6;
                                        var9 = -1095692625;
                                        continue block8;
                                    }
                                }
                                break;
                            }
                            double var7 = this.mc.field_1724.method_5858((class_1297)var6);
                            if (!(var7 < var2)) continue block6;
                            var2 = var7;
                            var1 = var6;
                            continue block6;
                        }
                        var9 = -62450187;
                        continue block7;
                    }
                    case 240059527: 
                }
                break;
            }
            break;
        }
        return var1;
    }

    public double yex() {
        int var8 = -224717928;
        double var1 = Double.MAX_VALUE;
        Iterator var3 = this.mc.field_1687.method_18112().iterator();
        block6: while (true) {
            var8 = 1160160654;
            while (true) {
                switch ((var8 + 687552870 ^ 0x4D612E98) + 1150154498 + 1446460263 + 264493624 ^ 0x1A127549) {
                    case -1305141390: {
                        return var1;
                    }
                }
                if (var3.hasNext()) {
                    class_1297 var4 = (class_1297)var3.next();
                    if (!(var4 instanceof class_1657)) continue block6;
                    class_1657 var5 = (class_1657)var4;
                    if (var4 == this.mc.field_1724) continue block6;
                    var8 = 213676389;
                    block8: while (true) {
                        switch (((var8 ^ 0x5FA511E9) - 4595258 ^ 0x23FC3D89 ^ 0x299F4B2E) - 369362539 + 1480120910) {
                            case -1696266024: {
                                if (this.xd.ax() && ((Friends)KryptonClient.euq.bs.is(Friends.class)).vo(var5)) continue block6;
                                var8 = -1221363481;
                                continue block8;
                            }
                        }
                        break;
                    }
                    double var6 = this.mc.field_1724.method_73189().method_1022(var5.method_73189());
                    if (!(var6 < var1)) continue block6;
                    var1 = var6;
                    continue block6;
                }
                var8 = -2012989028;
            }
            break;
        }
    }

    public boolean bb() {
        double var1 = this.mc.field_1724.method_23317();
        double var3 = this.mc.field_1724.method_23321();
        return var1 < 2.0 && var1 > -2.0 && var3 < 2.0 && var3 > -2.0;
    }

    public boolean al() {
        int var4 = 1233775855;
        class_1661 var1 = this.mc.field_1724.method_31548();
        int var2 = 0;
        block3: while (true) {
            var4 = -326505075;
            while (true) {
                switch ((var4 + 1302401546 - 1784026851 + 1188639504 ^ 0x6BE029AA ^ 0x3276EB52) - 56014826) {
                    default: {
                        return false;
                    }
                    case 1273110866: 
                }
                if (var2 < 9) {
                    class_1799 var3 = var1.method_5438(var2);
                    if (var3.method_31573(class_3489.field_42614) && EnchantmentUtil.cb(var3, class_1893.field_9099)) {
                        return true;
                    }
                    ++var2;
                    continue block3;
                }
                var4 = 781429163;
            }
            break;
        }
    }

    public boolean tzb() {
        class_1799 var1 = this.mc.field_1724.method_31548().method_7391();
        return var1.method_31573(class_3489.field_42614) && EnchantmentUtil.cb(var1, class_1893.field_9099);
    }

    public boolean rgx() {
        int var4 = -1976175095;
        class_1661 var1 = this.mc.field_1724.method_31548();
        int var2 = 0;
        block3: while (true) {
            var4 = -1369701998;
            while (true) {
                switch ((var4 ^ 0x3CFBFF1F) + 1563763742 - 1307312171 - 1733518132 ^ 0x2810A557 ^ 0x44DC3829) {
                    case -1670920979: {
                        return false;
                    }
                }
                if (var2 < 9) {
                    class_1799 var3 = var1.method_5438(var2);
                    if (var3.method_31573(class_3489.field_42614) && EnchantmentUtil.cb(var3, class_1893.field_9099)) {
                        InventoryUtil.vtj(var2);
                        return true;
                    }
                    ++var2;
                    continue block3;
                }
                var4 = 1951295435;
            }
            break;
        }
    }

    public boolean eeo() {
        int var3 = 1479506610;
        class_1661 var1 = this.mc.field_1724.method_31548();
        int var2 = 0;
        block4: while (true) {
            var3 = -149261011;
            block5: while (true) {
                switch (((var3 ^ 0x5C35FC92 ^ 0x657CC06E) - 1488954002 ^ 0x2F4FDD21) + 1983816590 + 1106764189) {
                    case -1188798793: {
                        ++var2;
                        continue block4;
                    }
                    case 320012105: {
                        if (var2 < var1.method_5439()) {
                            if (var1.method_5438(var2).method_7909() == class_1802.field_8849) {
                                return true;
                            }
                            var3 = -1322738749;
                            continue block5;
                        }
                        var3 = 993448468;
                        continue block5;
                    }
                }
                break;
            }
            break;
        }
        return false;
    }

    public class_2338 ec(int var1, class_2248 var2) {
        int var14 = -284470753;
        class_638 var3 = this.mc.field_1687;
        class_2338 var4 = this.mc.field_1724.method_24515();
        class_2338 var5 = null;
        double var6 = Double.MAX_VALUE;
        int var8 = -var1;
        block9: while (true) {
            var14 = -509848264;
            block10: while (true) {
                switch (((var14 ^ 0x7AC6B486) + 529410216 ^ 0x1A864EF3 ^ 0x6E9C9DFC ^ 0x69CD21A8) + 1955374527) {
                    case 466329216: {
                        if (var8 <= var1) {
                            int var9 = -var1;
                            block11: while (true) {
                                var14 = 1689924996;
                                while (true) {
                                    switch ((var14 - 1089540485 ^ 0x55E5FB27 ^ 0x6BA47A7A) - 1536021245 - 455726748 - 1913020675) {
                                        case 425947750: {
                                            ++var8;
                                            continue block9;
                                        }
                                    }
                                    if (var9 <= var1) {
                                        int var10 = -var1;
                                        block13: while (true) {
                                            var14 = 439211402;
                                            block14: while (true) {
                                                switch (((var14 ^ 0x26FF1EB8) + 1795617683 + 1661951093 ^ 0x45650BB7) + 986164192 ^ 0x416CD99) {
                                                    default: {
                                                        if (var10 <= var1) {
                                                            double var12;
                                                            class_2338 var11 = var4.method_10069(var8, var9, var10);
                                                            if (var3.method_8320(var11).method_26204() == var2 && (var12 = var4.method_10262((class_2382)var11)) < var6) {
                                                                var6 = var12;
                                                                var5 = var11;
                                                            }
                                                            ++var10;
                                                            continue block13;
                                                        }
                                                        var14 = -1035942070;
                                                        continue block14;
                                                    }
                                                    case 913048500: 
                                                }
                                                break;
                                            }
                                            break;
                                        }
                                        ++var9;
                                        continue block11;
                                    }
                                    var14 = 2102529508;
                                }
                                break;
                            }
                        }
                        var14 = -282075261;
                        continue block10;
                    }
                }
                break;
            }
            break;
        }
        return var5;
    }

    /*
     * Enabled aggressive block sorting
     */
    public void isl(class_1657 var1) {
        Waypoint var7;
        int var10001;
        int var11 = -146873693;
        String var2 = this.tq.kk();
        if (var2.isEmpty()) return;
        class_2338 var3 = var1.method_24515();
        DiscordWebhook var4 = new DiscordWebhook(var2);
        StringBuilder var10002 = new StringBuilder("\u8b01\u9981\u9201\u9d01\u9881\u9401\u9a81\u8981\u9a81\u9901\u9b81\u9401\u9301\u9b81");
        for (var10001 = 0; var10001 < 14; ++var10001) {
            int var35 = var10002.charAt(var10001) - 124 + 215 - 92;
            char var36 = (char)(((var35 & 0xFF80) >> 7 | var35 << 9) - 195);
            var10002.setCharAt(var10001, (char)(((var35 & 0xFF80) >> 7 | var35 << 9) - 195));
        }
        var4.hcc(var10002.toString());
        double var5 = this.mc.field_1724.method_73189().method_1022(var1.method_73189());
        Waypoint var10000 = var7 = new Waypoint();
        var10001 = 0;
        var10002 = new StringBuilder("\ufeb6\ufed2\ufed0\ufec8\ufed2\ufed1\ufec8\ufe83\ufed3\ufed8\ufecf\ufecf\ufec8\ufec7\ufe83\ufed8\ufed3");
        block13: while (true) {
            var11 = 257217689;
            while (true) {
                block28: {
                    block30: {
                        block29: {
                            block31: {
                                StringBuilder var16;
                                switch (var11 - 1120206085 - 2044925608 + 2045454885 + 504162036 + 1632567082 ^ 0x86B9CD6) {
                                    default: {
                                        var16 = var10002;
                                        if (var10001 < 87) {
                                            int var70 = var10002.charAt(var10001) - 177 + 210;
                                            int var114 = (var70 & 0xFF80) >> 7;
                                            int var71 = ((var70 & 0xFF80) >> 7 | var70 << 9) + 28;
                                            int var115 = (((var70 & 0xFF80) >> 7 | var70 << 9) + 28 & 0xFFFF) >> 0;
                                            char var72 = (char)(((var114 | var70 << 9) + 28 & 0xFFFF) >> 0 | ((var70 & 0xFF80) >> 7 | var70 << 9) + 28 << 16);
                                            var10002.setCharAt(var10001, (char)(var115 | var71 << 16));
                                            ++var10001;
                                            break block28;
                                        } else {
                                            var11 = 613406613;
                                            break;
                                        }
                                    }
                                    case -1598972738: {
                                        var16 = var10002;
                                        if (var10001 < 6) {
                                            int var55 = (var10002.charAt(var10001) ^ '\u0001') - 100 ^ 0x1D;
                                            int var105 = (var55 & 0xFFE0) >> 5;
                                            int var56 = (var55 & 0xFFE0) >> 5 | var55 << 11;
                                            int var106 = (((var55 & 0xFFE0) >> 5 | var55 << 11) & 0xFFF8) >> 3;
                                            char var57 = (char)(((var105 | var55 << 11) & 0xFFF8) >> 3 | ((var55 & 0xFFE0) >> 5 | var55 << 11) << 13);
                                            var10002.setCharAt(var10001, (char)(var106 | var56 << 13));
                                            ++var10001;
                                            break block29;
                                        } else {
                                            var11 = -379719234;
                                            break;
                                        }
                                    }
                                    case -1063785130: {
                                        var16 = var10002;
                                        if (var10001 < 3) {
                                            int var49 = var10002.charAt(var10001) ^ 0xCD;
                                            char var52 = (char)(((((((var49 & 0xE000) >> 13 | var49 << 3) & 0xFFC0) >> 6 | ((var49 & 0xE000) >> 13 | var49 << 3) << 10) & 0xFC00) >> 10 | ((((var49 & 0xE000) >> 13 | var49 << 3) & 0xFFC0) >> 6 | ((var49 & 0xE000) >> 13 | var49 << 3) << 10) << 6) - 168);
                                            var10002.setCharAt(var10001, (char)(((((((var49 & 0xE000) >> 13 | var49 << 3) & 0xFFC0) >> 6 | ((var49 & 0xE000) >> 13 | var49 << 3) << 10) & 0xFC00) >> 10 | ((((var49 & 0xE000) >> 13 | var49 << 3) & 0xFFC0) >> 6 | ((var49 & 0xE000) >> 13 | var49 << 3) << 10) << 6) - 168));
                                            ++var10001;
                                            break block30;
                                        } else {
                                            var11 = 767778503;
                                            break;
                                        }
                                    }
                                    case -663541129: {
                                        var16 = var10002;
                                        if (var10001 < 8) {
                                            int var45 = (var10002.charAt(var10001) - 155 ^ 0x72) + 116;
                                            char var46 = (char)(((var45 & 0xFFFF) >> 0 | var45 << 16) ^ 0x3D);
                                            var10002.setCharAt(var10001, (char)(((var45 & 0xFFFF) >> 0 | var45 << 16) ^ 0x3D));
                                            ++var10001;
                                            break block31;
                                        } else {
                                            var11 = 177924511;
                                            break;
                                        }
                                    }
                                    case 1134054905: {
                                        var16 = var10002;
                                        if (var10001 < 17) {
                                            int var39 = var10002.charAt(var10001) + 172 + 241;
                                            char var42 = (char)((((((var39 & 0xFE00) >> 9 | var39 << 7) & 0xFFE0) >> 5 | ((var39 & 0xFE00) >> 9 | var39 << 7) << 11) & 0xFFFC) >> 2 | ((((var39 & 0xFE00) >> 9 | var39 << 7) & 0xFFE0) >> 5 | ((var39 & 0xFE00) >> 9 | var39 << 7) << 11) << 14);
                                            var10002.setCharAt(var10001, (char)((((((var39 & 0xFE00) >> 9 | var39 << 7) & 0xFFE0) >> 5 | ((var39 & 0xFE00) >> 9 | var39 << 7) << 11) & 0xFFFC) >> 2 | ((((var39 & 0xFE00) >> 9 | var39 << 7) & 0xFFE0) >> 5 | ((var39 & 0xFE00) >> 9 | var39 << 7) << 11) << 14));
                                            ++var10001;
                                            continue block13;
                                        }
                                        var11 = 962019501;
                                    }
                                }
                                switch ((var11 + 808635729 + 584879009 - 895091532 ^ 0x6FA5E545) + 2121999310 + 2144367315) {
                                    case 589883337: {
                                        var10000.ypf(var16.toString(), var1.method_5477().getString(), true);
                                        var10000 = var7;
                                        var10001 = 0;
                                        var10002 = new StringBuilder("\u0112-CB5H31");
                                        break;
                                    }
                                    case 741105439: {
                                        var10000.hoq(var16.toString());
                                        var10000 = var7;
                                        var10001 = 0;
                                        var10002 = new StringBuilder("\ue0d2\u00ef\ue0ef");
                                        break block30;
                                    }
                                    case 922028471: {
                                        var10000.hhx(var16.toString());
                                        var7.ahy(KryptonColor.qnj);
                                        var10000 = var7;
                                        var10001 = 0;
                                        var10002 = new StringBuilder("\u25df\u2bdf\u2bdf\u29df\u2b5f\u0edf\u095f\u095f\u235f\u23df\u28df\u08df\u23df\u265f\u2b5f\u235f\u295f\u2adf\u23df\u225f\u29df\u29df\u08df\u235f\u295f\u285f\u095f\u225f\u2bdf\u2bdf\u225f\u235f\u25df\u285f\u245f\u28df\u2bdf\u2b5f\u095f\u0a5f\u0bdf\u0e5f\u0a5f\u0bdf\u0a5f\u09df\u0a5f\u0bdf\u0a5f\u0a5f\u0ddf\u0e5f\u0c5f\u09df\u0e5f\u0adf\u0ddf\u09df\u095f\u0a5f\u0bdf\u0e5f\u0adf\u0adf\u0cdf\u0a5f\u0c5f\u0ddf\u0adf\u0cdf\u0b5f\u0adf\u0b5f\u0e5f\u09df\u0ddf\u0bdf\u0ddf\u095f\u235f\u2adf\u225f\u29df\u08df\u29df\u28df\u255f");
                                        break block28;
                                    }
                                    default: {
                                        String var21 = var16.toString();
                                        StringBuilder var68 = new StringBuilder("\ufb62\ufbf2\ufc22\uff63\ufb12\uff32\uffc3\ufff3\uff42\uffb33\ufb12\uff22s\uff22\u0093");
                                        for (int var33 = 0; var33 < 16; ++var33) {
                                            int var93 = var68.charAt(var33) + 173;
                                            char var94 = (char)(((var93 & 0xFFF0) >> 4 | var93 << 12) + 69 - 15 + 47);
                                            var68.setCharAt(var33, (char)(((var93 & 0xFFF0) >> 4 | var93 << 12) + 69 - 15 + 47));
                                        }
                                        var10000.ypf(var21, String.format(var68.toString(), var5), true);
                                        var10000 = var7;
                                        var10001 = 0;
                                        var10002 = new StringBuilder("\u4380\u6f80\u6f80\u7280\u6480\u7380");
                                        break block29;
                                    }
                                    case 1728198850: {
                                        int var10;
                                        String var17 = var16.toString();
                                        int var9 = var10 = var3.method_10260();
                                        int var8 = var3.method_10263();
                                        var10000.ypf(var17, var8 + " " + var9 + " " + var10, false);
                                        var10002 = new StringBuilder("\u98cc\u10cc\u4ccc\u38cc\u20cc\u24cc");
                                        for (var10001 = 0; var10001 < 6; ++var10001) {
                                            char var61 = var10002.charAt(var10001);
                                            char var64 = (char)((((((((var61 & 0xFFFF) >> 0 | var61 << 16) ^ 0xCF) & 0xFFC0) >> 6 | (((var61 & 0xFFFF) >> 0 | var61 << 16) ^ 0xCF) << 10) & 0xFFF0) >> 4 | (((((var61 & 0xFFFF) >> 0 | var61 << 16) ^ 0xCF) & 0xFFC0) >> 6 | (((var61 & 0xFFFF) >> 0 | var61 << 16) ^ 0xCF) << 10) << 12) ^ 0xA7);
                                            var10002.setCharAt(var10001, (char)((((((((var61 & 0xFFFF) >> 0 | var61 << 16) ^ 0xCF) & 0xFFC0) >> 6 | (((var61 & 0xFFFF) >> 0 | var61 << 16) ^ 0xCF) << 10) & 0xFFF0) >> 4 | (((((var61 & 0xFFFF) >> 0 | var61 << 16) ^ 0xCF) & 0xFFC0) >> 6 | (((var61 & 0xFFFF) >> 0 | var61 << 16) ^ 0xCF) << 10) << 12) ^ 0xA7));
                                        }
                                        String var20 = var10002.toString();
                                        int var31 = 0;
                                        StringBuilder var66 = new StringBuilder("\u0de6\u1fe6\u1c66\u1fe6\u1c66\u18e6\u3b66\u12e6\u1366\u1be6\u10e6\u1c66\u19e6\u1266\u12e6\u3b66\u1c66\u1ce6\u10e6");
                                        while (true) {
                                            if (var31 >= 19) {
                                                var7.ypf(var20, var66.toString(), false);
                                                var4.ym(var7);
                                                CompletableFuture.runAsync(() -> {
                                                    int var2x = -2005687084;
                                                    var2x = 426871455;
                                                    block5: while (true) {
                                                        switch (((var2x + 2103223440 ^ 0x2114E585 ^ 0x54D5B3D6) + 346511311 ^ 0x5693CE7A) + 1354298791) {
                                                            case -237103912: {
                                                                try {
                                                                    var4.po();
                                                                }
                                                                catch (IOException var3x) {
                                                                    return;
                                                                }
                                                                var2x = 812150404;
                                                                continue block5;
                                                            }
                                                        }
                                                        break;
                                                    }
                                                });
                                                return;
                                            }
                                            int var87 = var66.charAt(var31) ^ 0xE6;
                                            char var90 = (char)(((((((var87 & 0x8000) >> 15 | var87 << 1) & 0xFFE0) >> 5 | ((var87 & 0x8000) >> 15 | var87 << 1) << 11) & 0xFFF8) >> 3 | ((((var87 & 0x8000) >> 15 | var87 << 1) & 0xFFE0) >> 5 | ((var87 & 0x8000) >> 15 | var87 << 1) << 11) << 13) ^ 0x57);
                                            var66.setCharAt(var31, (char)(((((((var87 & 0x8000) >> 15 | var87 << 1) & 0xFFE0) >> 5 | ((var87 & 0x8000) >> 15 | var87 << 1) << 11) & 0xFFF8) >> 3 | ((((var87 & 0x8000) >> 15 | var87 << 1) & 0xFFE0) >> 5 | ((var87 & 0x8000) >> 15 | var87 << 1) << 11) << 13) ^ 0x57));
                                            ++var31;
                                        }
                                    }
                                }
                            }
                            var11 = -1820739061;
                            continue;
                        }
                        var11 = 1815806930;
                        continue;
                    }
                    var11 = -1940032278;
                    continue;
                }
                var11 = 1228429309;
            }
            break;
        }
    }

    /*
     * Unable to fully structure code
     */
    public void ww() {
        block27: {
            var5 = 646197490;
            var1 = this.tq.kk();
            if (var1.isEmpty()) break block27;
            var2 = new DiscordWebhook(var1);
            var10002 = new StringBuilder("\uf632\uf392\uf5f2\uf3b2\uf452\uf572\uf3d2\uf792\uf3d2\uf4b2\uf312\uf572\uf432\uf312");
            for (var10001 = 0; var10001 < 14; ++var10001) {
                var29 = var10002.charAt(var10001) ^ 205;
                var10005 = (var29 & 65520) >> 4;
                var30 = (var29 & 65520) >> 4 | var29 << 12;
                var81 = (((var29 & 65520) >> 4 | var29 << 12) & 65534) >> 1;
                var31 = (char)((((var10005 | var29 << 12) & 65534) >> 1 | ((var29 & 65520) >> 4 | var29 << 12) << 15) + 241 ^ 251);
                var10002.setCharAt(var10001, (char)((var81 | var30 << 15) + 241 ^ 251));
            }
            var2.hcc(var10002.toString());
            var10000 = var3 = new Waypoint();
            var10001 = 0;
            var10002 = new StringBuilder("\u04be\u071e\u06fe\u083e\u075e\u067e\u08de\u08be\ufd01\u06fe\u08de\u067e\ufd01\u063e\u073e\u075e\u067e");
            block17: while (true) {
                var5 = 1476514186;
                while (true) {
                    block30: {
                        block29: {
                            block28: {
                                switch ((var5 + 1092018581 + 601509693 + 1964822403 ^ 131731369) - 1423086535 - 1269162941) {
                                    case -1789040910: {
                                        var12 = var10002;
                                        if (var10001 < 17) {
                                            var58 = var10002.charAt(var10001) ^ 217 ^ 39;
                                            var96 = (var58 & 65504) >> 5;
                                            var59 = ((var58 & 65504) >> 5 | var58 << 11) + 49;
                                            var97 = (((var58 & 65504) >> 5 | var58 << 11) + 49 & 65535) >> 0;
                                            var60 = (char)(((var96 | var58 << 11) + 49 & 65535) >> 0 | ((var58 & 65504) >> 5 | var58 << 11) + 49 << 16);
                                            var10002.setCharAt(var10001, (char)(var97 | var59 << 16));
                                            ++var10001;
                                            continue block17;
                                        }
                                        var5 = -1209533552;
                                        break;
                                    }
                                    case -1638284128: {
                                        var12 = var10002;
                                        if (var10001 >= 6) ** GOTO lbl43
                                        var44 = var10002.charAt(var10001) ^ 244 ^ 78 ^ 152;
                                        var45 = (char)(((var44 & 65520) >> 4 | var44 << 12) + 24);
                                        var10002.setCharAt(var10001, (char)(((var44 & 65520) >> 4 | var44 << 12) + 24));
                                        ++var10001;
                                        break block28;
lbl43:
                                        // 1 sources

                                        var5 = 117699367;
                                        break;
                                    }
                                    default: {
                                        var12 = var10002;
                                        if (var10001 >= 87) ** GOTO lbl56
                                        var39 = var10002.charAt(var10001) ^ 166;
                                        var84 = (var39 & 65520) >> 4;
                                        var40 = (((var39 & 65520) >> 4 | var39 << 12) ^ 184) - 219;
                                        var85 = ((((var39 & 65520) >> 4 | var39 << 12) ^ 184) - 219 & 65024) >> 9;
                                        var41 = (char)((((var84 | var39 << 12) ^ 184) - 219 & 65024) >> 9 | (((var39 & 65520) >> 4 | var39 << 12) ^ 184) - 219 << 7);
                                        var10002.setCharAt(var10001, (char)(var85 | var40 << 7));
                                        ++var10001;
                                        break block29;
lbl56:
                                        // 1 sources

                                        var5 = 776168115;
                                        break;
                                    }
                                    case 1522825505: {
                                        var12 = var10002;
                                        if (var10001 >= 5) ** GOTO lbl69
                                        var34 = var10002.charAt(var10001) + 237 + 226;
                                        var82 = (var34 & 63488) >> 11;
                                        var35 = ((var34 & 63488) >> 11 | var34 << 5) + 103;
                                        var83 = (((var34 & 63488) >> 11 | var34 << 5) + 103 & 65534) >> 1;
                                        var36 = (char)(((var82 | var34 << 5) + 103 & 65534) >> 1 | ((var34 & 63488) >> 11 | var34 << 5) + 103 << 15);
                                        var10002.setCharAt(var10001, (char)(var83 | var35 << 15));
                                        ++var10001;
                                        break block30;
lbl69:
                                        // 1 sources

                                        var5 = 2031450897;
                                    }
                                }
                                switch ((var5 ^ 1038323349 ^ 352762738 ^ 1418654738 ^ 1232738317) + 834529465 ^ 1526184127) {
                                    default: {
                                        var10000.hhx(var12.toString());
                                        var3.ahy(KryptonColor.ojp);
                                        var10000 = var3;
                                        var10001 = 0;
                                        var10002 = new StringBuilder("\u069b\u8698\u8698\u0698\u6698\u4691\ue693\ue693\u669a\u869a\uc69b\uc693\u869a\u269b\u6698\u669a\ue69b\u4698\u869a\u269a\u0698\u0698\uc693\u669a\ue69b\ua69b\ue693\u269a\u8698\u8698\u269a\u669a\u069b\ua69b\ua69a\uc69b\u8698\u6698\ue693\u2690\u8690\u2691\u2690\u8690\u2690\u0690\u2690\u8690\u2690\u2690\u0691\u2691\ua690\u0690\u2691\u4690\u0691\u0690\ue693\u2690\u8690\u2691\u4690\u4690\uc690\u2690\ua690\u0691\u4690\uc690\u6690\u4690\u6690\u2691\u0690\u0691\u8690\u0691\ue693\u669a\u4698\u269a\u0698\uc693\u0698\uc69b\ue69a");
                                        break block29;
                                    }
                                    case 401022139: {
                                        var10000.hoq(var12.toString());
                                        var10000 = var3;
                                        var10001 = 0;
                                        var10002 = new StringBuilder("\u0382\u04b2\u0532\u04e2\u04f2\u0582");
                                        break;
                                    }
                                    case 657797917: {
                                        var13 = var12.toString();
                                        var4 = this.ofd;
                                        var10002 = new StringBuilder().append(var4);
                                        var68 = new StringBuilder("\u5100\u5210\u53f8\u5380\u5230\u53e8\u53a0\u5208\u5210");
                                        for (var48 = 0; var48 < 9; ++var48) {
                                            var88 = var68.charAt(var48);
                                            var10007 = (var88 & 65408) >> 7;
                                            var89 = (((var88 & 65408) >> 7 | var88 << 9) ^ 26) - 188;
                                            var101 = ((((var88 & 65408) >> 7 | var88 << 9) ^ 26) - 188 & 61440) >> 12;
                                            var88 = (char)(((((var10007 | var88 << 9) ^ 26) - 188 & 61440) >> 12 | (((var88 & 65408) >> 7 | var88 << 9) ^ 26) - 188 << 4) + 81);
                                            var68.setCharAt(var48, (char)((var101 | var89 << 4) + 81));
                                        }
                                        var10000.ypf(var13, var10002.append(var68.toString()).toString(), true);
                                        var10002 = new StringBuilder("\u3fde\u7fe2\ubfe0\u7fe5\u7fd0\uffe3\u3fe4\u3fe6");
                                        for (var10001 = 0; var10001 < 8; ++var10001) {
                                            var51 = var10002.charAt(var10001);
                                            var92 = (var51 & 65532) >> 2;
                                            var52 = (var51 & 65532) >> 2 | var51 << 14;
                                            var93 = (((var51 & 65532) >> 2 | var51 << 14) & 61440) >> 12;
                                            var51 = (char)((((var92 | var51 << 14) & 61440) >> 12 | ((var51 & 65532) >> 2 | var51 << 14) << 4) + 12 + 152 + 59);
                                            var10002.setCharAt(var10001, (char)((var93 | var52 << 4) + 12 + 152 + 59));
                                        }
                                        var16 = var10002.toString();
                                        if (this.pzv) {
                                            var26 = 0;
                                            var55 = new StringBuilder("\uab13\ub314\u8b14\ua314\u3b14\u3314\u1312\u5b14\u8314\u1312\u3b14\u2b14\u5314\u3b14\uab14\ub314\u7312\u1312\u7314\u8b14\u4b14\u4b14\u5b14\u8314\u4b14\u1312\u8b14\u4314\u4314");
                                            var5 = -681206352;
                                        } else {
                                            var26 = 0;
                                            var55 = new StringBuilder("\u0098y\u00be\u0083}v\u0083mr\u00ba\u00bezy\u0081\u0081wx\u0081\u00bey\u0080\u0080\u00beqwrv\u00berv\u0083{");
                                            var5 = -934266761;
                                        }
                                        block21: while (true) {
                                            switch (var5 - 971667282 + 111614350 + 676296395 + 266941307 - 726695938 ^ 1709267676) {
                                                case -1005298133: {
                                                    var10002 = var55;
                                                    if (var26 >= 32) {
                                                        var5 = -1656790587;
                                                        break block21;
                                                    }
                                                    var55.setCharAt(var26, (char)(var55.charAt(var26) + 28 ^ 103 ^ 151 ^ 219 ^ 209));
                                                    ++var26;
                                                    var5 = -934266761;
                                                    continue block21;
                                                }
                                                default: {
                                                    var10002 = var55;
                                                    if (var26 >= 29) {
                                                        var5 = -1148843837;
                                                        break block21;
                                                    }
                                                    var73 = var55.charAt(var26) + 191;
                                                    var99 = (var73 & 65520) >> 4;
                                                    var74 = ((var73 & 65520) >> 4 | var73 << 12) - 197 ^ 120;
                                                    var100 = ((((var73 & 65520) >> 4 | var73 << 12) - 197 ^ 120) & 65408) >> 7;
                                                    var75 = (char)((((var99 | var73 << 12) - 197 ^ 120) & 65408) >> 7 | (((var73 & 65520) >> 4 | var73 << 12) - 197 ^ 120) << 9);
                                                    var55.setCharAt(var26, (char)(var100 | var74 << 9));
                                                    ++var26;
                                                    var5 = -681206352;
                                                    continue block21;
                                                }
                                            }
                                            break;
                                        }
                                        switch ((var5 ^ 1543330304) - 47228994 - 1562236106 - 1637646727 - 758143432 ^ 645805071) {
                                            case -675164569: {
                                                v0 = var10002.toString();
                                                break;
                                            }
                                            default: {
                                                v0 = var10002.toString();
                                            }
                                        }
                                        var3.ypf(var16, v0, false);
                                        var2.ym(var3);
                                        CompletableFuture.runAsync((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$ww$0(kr.DiscordWebhook ), ()V)((DiscordWebhook)var2));
                                        return;
                                    }
                                    case 958901031: {
                                        var10000.ypf(var12.toString(), this.izh, true);
                                        var10000 = var3;
                                        var10001 = 0;
                                        var10002 = new StringBuilder("\u9632\u5634\ua634\u1634\u0634");
                                        break block30;
                                    }
                                }
                            }
                            var5 = 1593455416;
                            continue;
                        }
                        var5 = -179294079;
                        continue;
                    }
                    var5 = 584646327;
                }
                break;
            }
        }
    }

    public void fzo(String var1, boolean var2) {
        int var4 = 919450982;
        InputUtil.vn(false);
        WorldHelper.rvz(false, true);
        AutoReconnect var3 = (AutoReconnect)KryptonClient.euq.bs.is(AutoReconnect.class);
        if (var3 != null && var3.isEnabled()) {
            var3.setEnabled(false);
        }
        var4 = 791023846;
        while (true) {
            switch ((var4 ^ 0x328AAD76 ^ 0xE089024 ^ 0x314C5D9A) + 1014717752 - 1585767960 ^ 0x1164CBFF) {
                default: {
                    return;
                }
                case 297413809: 
            }
            this.mc.field_1724.field_3944.method_52781(new class_2661((class_2561)class_2561.method_43470((String)var1)));
            if (var2) {
                this.setEnabled(false);
            }
            var4 = 471526478;
        }
    }

    public void vw() {
        this.hb = 0;
        this.qod = 0;
        this.nri = SpawnerState.hdo;
        this.lov = false;
        this.izh = null;
        this.tcb = null;
        this.vt = null;
        this.meb = 0;
        this.ixe = false;
        this.ofd = 0;
        this.cr = false;
        this.yby = false;
        this.szv = false;
        this.yy = 0;
        this.kot = 0.0;
        this.ykr = 0.0;
        this.wgq = 0.0;
        this.hd = false;
        this.kes = 0;
        this.pzv = false;
        this.frn = false;
        this.nk = false;
    }

    public static native void guard();

    private static /* synthetic */ void lambda$ww$0(DiscordWebhook var2) {
        int var2x = -2005687084;
        var2x = 426871455;
        block5: while (true) {
            switch (((var2x + 2103223440 ^ 0x2114E585 ^ 0x54D5B3D6) + 346511311 ^ 0x5693CE7A) + 1354298791) {
                case -237103912: {
                    try {
                        var2.po();
                    }
                    catch (IOException var3x) {
                        return;
                    }
                    var2x = 812150404;
                    continue block5;
                }
            }
            break;
        }
    }

    static {
        Loader.init(SpawnerProtect.class);
    }
}

