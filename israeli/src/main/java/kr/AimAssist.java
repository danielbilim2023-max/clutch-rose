/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 *  net.minecraft.class_1657
 *  net.minecraft.class_1802
 *  net.minecraft.class_239
 *  net.minecraft.class_243
 *  net.minecraft.class_3532
 *  net.minecraft.class_3966
 *  org.lwjgl.glfw.GLFW
 */
package kr;

import java.lang.invoke.LambdaMetafactory;
import java.util.Objects;
import java.util.function.Supplier;
import kr.AimTarget;
import kr.BooleanSetting;
import kr.EnumSetting;
import kr.EventHandler;
import kr.HudRenderEvent;
import kr.ItemSetting;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.RangeSetting;
import kr.Setting;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1802;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_3966;
import org.lwjgl.glfw.GLFW;

public class AimAssist
extends Module {
    public BooleanSetting qs;
    public NumberSetting va;
    public BooleanSetting me;
    public ItemSetting hi;
    public BooleanSetting kod;
    public EnumSetting nij;
    public BooleanSetting zqd;
    public BooleanSetting hnd;
    public NumberSetting qbb;
    public NumberSetting gov;
    public RangeSetting ote;
    public RangeSetting orz;
    public BooleanSetting mlr;
    public BooleanSetting fwg;
    public float chm;
    public float om;

    /*
     * Unable to fully structure code
     */
    public AimAssist() {
        super("", "", -1, ModuleCategory.COMBAT);
        var1 = 1200327901;
        var10002 = new StringBuilder("\u7f67\u7f7b\u7f7d\u7f57\u7f67\u7f80\u7f80\u7f7b\u7f80\uff81");
        for (var10001 = 0; var10001 < 10; ++var10001) {
            var75 = var10002.charAt(var10001) + 208 - 48;
            var76 = (char)(((var75 & 32768) >> 15 | var75 << 1) + 106 - 56);
            var10002.setCharAt(var10001, (char)(((var75 & 32768) >> 15 | var75 << 1) + 106 - 56));
        }
        var7 = var10002.toString();
        var78 = new StringBuilder("\u01e1\u0381\u0379\u0351\u0341\u02e1\u0379\u0321\u02f1\u02e1\u0339\u0339\u03a1\u00d9\u02e1\u0321\u0341\u0371\u00d9\u02e1\u0379\u00d9\u0359\u0339\u02e1\u03a1\u0301\u0369\u0371\u00d9\u0309\u0351\u0369\u00d9\u03a1\u0351\u0381");
        for (var41 = 0; var41 < 37; ++var41) {
            var155 = var78.charAt(var41);
            var10006 = (var155 & 49152) >> 14;
            var156 = ((var155 & 49152) >> 14 | var155 << 2) + 156;
            var254 = (((var155 & 49152) >> 14 | var155 << 2) + 156 & 61440) >> 12;
            var155 = ((var10006 | var155 << 2) + 156 & 61440) >> 12 | ((var155 & 49152) >> 14 | var155 << 2) + 156 << 4;
            var10006 = ((var254 | var156 << 4) & 65408) >> 7;
            var158 = ((var254 | var156 << 4) & 65408) >> 7 | var155 << 9;
            var256 = ((((var254 | var156 << 4) & 65408) >> 7 | var155 << 9) & 65532) >> 2;
            var159 = (char)(((var10006 | var155 << 9) & 65532) >> 2 | (((var254 | var156 << 4) & 65408) >> 7 | var155 << 9) << 14);
            var78.setCharAt(var41, (char)(var256 | var158 << 14));
        }
        this.name = var7;
        this.description = var78.toString();
        var10000 = this;
        var10002 = new StringBuilder("\u5c02\ud802\ud002\u0403\ua001\u6c02\ud002\udc02\uf002");
        for (var10001 = 0; var10001 < 9; ++var10001) {
            var81 = var10002.charAt(var10001);
            var218 = (var81 & 57344) >> 13;
            var82 = ((var81 & 57344) >> 13 | var81 << 3) + 75 - 13 - 71;
            var219 = (((var81 & 57344) >> 13 | var81 << 3) + 75 - 13 - 71 & 57344) >> 13;
            var83 = (char)(((var218 | var81 << 3) + 75 - 13 - 71 & 57344) >> 13 | ((var81 & 57344) >> 13 | var81 << 3) + 75 - 13 - 71 << 3);
            var10002.setCharAt(var10001, (char)(var219 | var82 << 3));
        }
        var10 = new BooleanSetting(var10002.toString(), false);
        var45 = 0;
        var78 = new StringBuilder(":\u80cb\u80c8\u00c1\u0012\u00ce\u00ca\u80cd\u00c8\u0012\u00ce\u80367\u80cb\u0012\u00cc\u80ca74\u00c9\u8037\u00c94\u0012\u8036\u00ca\u80cc\u80355\u80cd\u0012\u00cc\u80c8\u00ca\u80cc\u0012\u00c9\u00cc\u0012\u00cc7\u80c874\u80cc7\u8034");
        block15: while (true) {
            var1 = -1329794049;
            while (true) {
                block32: {
                    block35: {
                        block33: {
                            block34: {
                                switch ((var1 ^ 924836457) + 2093174633 + 19065659 + 326276277 - 1422841681 - 937414680) {
                                    case -1958892625: {
                                        var10002 = var78;
                                        if (var45 >= 83) ** GOTO lbl53
                                        var210 = var78.charAt(var45);
                                        var266 = (var210 & 65532) >> 2;
                                        var211 = ((var210 & 65532) >> 2 | var210 << 14) - 102 - 205 ^ 44;
                                        var267 = ((((var210 & 65532) >> 2 | var210 << 14) - 102 - 205 ^ 44) & 65535) >> 0;
                                        var210 = (char)((((var266 | var210 << 14) - 102 - 205 ^ 44) & 65535) >> 0 | (((var210 & 65532) >> 2 | var210 << 14) - 102 - 205 ^ 44) << 16);
                                        var78.setCharAt(var45, (char)(var267 | var211 << 16));
                                        ++var45;
                                        break block32;
lbl53:
                                        // 1 sources

                                        var1 = -1030515945;
                                        break;
                                    }
                                    case -1941096058: {
                                        var10002 = var78;
                                        if (var45 < 47) {
                                            var177 = (var78.charAt(var45) ^ 73) - 105;
                                            var262 = (var177 & 32768) >> 15;
                                            var178 = ((var177 & 32768) >> 15 | var177 << 1) + 59;
                                            var263 = (((var177 & 32768) >> 15 | var177 << 1) + 59 & 0) >> 16;
                                            var179 = (char)(((var262 | var177 << 1) + 59 & 0) >> 16 | ((var177 & 32768) >> 15 | var177 << 1) + 59 << 0);
                                            var78.setCharAt(var45, (char)(var263 | var178 << 0));
                                            ++var45;
                                            continue block15;
                                        }
                                        var1 = 1187221618;
                                        break;
                                    }
                                    case -1194035739: {
                                        var10002 = var78;
                                        if (var45 >= 46) ** GOTO lbl79
                                        var172 = var78.charAt(var45) ^ 221;
                                        var260 = (var172 & 63488) >> 11;
                                        var173 = (((var172 & 63488) >> 11 | var172 << 5) ^ 24) - 192;
                                        var261 = ((((var172 & 63488) >> 11 | var172 << 5) ^ 24) - 192 & 63488) >> 11;
                                        var174 = (char)((((var260 | var172 << 5) ^ 24) - 192 & 63488) >> 11 | (((var172 & 63488) >> 11 | var172 << 5) ^ 24) - 192 << 5);
                                        var78.setCharAt(var45, (char)(var261 | var173 << 5));
                                        ++var45;
                                        break block33;
lbl79:
                                        // 1 sources

                                        var1 = -836864664;
                                        break;
                                    }
                                    default: {
                                        var10002 = var78;
                                        if (var45 >= 36) ** GOTO lbl87
                                        var78.setCharAt(var45, (char)(var78.charAt(var45) - 135 - 79 + 35 ^ 144 ^ 56));
                                        ++var45;
                                        break block34;
lbl87:
                                        // 1 sources

                                        var1 = -1563557908;
                                        break;
                                    }
                                    case 58447660: {
                                        var10002 = var78;
                                        if (var45 >= 85) ** GOTO lbl97
                                        var164 = var78.charAt(var45) - 162;
                                        var167 = (char)((((((var164 & 61440) >> 12 | var164 << 4) + 187 & 63488) >> 11 | ((var164 & 61440) >> 12 | var164 << 4) + 187 << 5) & 65532) >> 2 | ((((var164 & 61440) >> 12 | var164 << 4) + 187 & 63488) >> 11 | ((var164 & 61440) >> 12 | var164 << 4) + 187 << 5) << 14);
                                        var78.setCharAt(var45, (char)((((((var164 & 61440) >> 12 | var164 << 4) + 187 & 63488) >> 11 | ((var164 & 61440) >> 12 | var164 << 4) + 187 << 5) & 65532) >> 2 | ((((var164 & 61440) >> 12 | var164 << 4) + 187 & 63488) >> 11 | ((var164 & 61440) >> 12 | var164 << 4) + 187 << 5) << 14));
                                        ++var45;
                                        break block35;
lbl97:
                                        // 1 sources

                                        var1 = 14807671;
                                    }
                                }
                                switch (var1 + 578445828 + 622776594 + 1326196436 - 1391704892 + 1393574965 ^ 1481075068) {
                                    case -2050876887: {
                                        var10000.qs = var10.aud(var10002.toString());
                                        var10002 = new StringBuilder("\ufd1b\ufd8b\ufadb\ufb0b");
                                        for (var10001 = 0; var10001 < 4; ++var10001) {
                                            var143 = var10002.charAt(var10001);
                                            var246 = (var143 & 65532) >> 2;
                                            var144 = ((var143 & 65532) >> 2 | var143 << 14) - 143;
                                            var247 = (((var143 & 65532) >> 2 | var143 << 14) - 143 & 65532) >> 2;
                                            var145 = (char)(((((var246 | var143 << 14) - 143 & 65532) >> 2 | ((var143 & 65532) >> 2 | var143 << 14) - 143 << 14) ^ 105) + 143);
                                            var10002.setCharAt(var10001, (char)(((var247 | var144 << 14) ^ 105) + 143));
                                        }
                                        var37 = new NumberSetting(var10002.toString(), 1.0, 9.0, 1.0, 1.0);
                                        var78 = new StringBuilder("\u5f60\u3f63\udf66\u9f64\u7f61\u9f66\u5f59\ubf66\udf63\u3f63\udf66\u5f59\u5f5c\u7f5b\uff5b\u7f5e\u7f5c");
                                        for (var71 = 0; var71 < 17; ++var71) {
                                            var204 = var78.charAt(var71) + 119;
                                            var264 = (var204 & 32768) >> 15;
                                            var205 = ((var204 & 32768) >> 15 | var204 << 1) ^ 67;
                                            var265 = ((((var204 & 32768) >> 15 | var204 << 1) ^ 67) & 49152) >> 14;
                                            var206 = (char)(((((var264 | var204 << 1) ^ 67) & 49152) >> 14 | (((var204 & 32768) >> 15 | var204 << 1) ^ 67) << 2) + 146);
                                            var78.setCharAt(var71, (char)((var265 | var205 << 2) + 146));
                                        }
                                        this.va = var37.oih(var78.toString());
                                        var10000 = this;
                                        var10002 = new StringBuilder("\u2649\u35c9\u34c9\u3b49\u0ec9\u2349\u38c9\u3149\u3549");
                                        for (var10001 = 0; var10001 < 9; ++var10001) {
                                            var150 = (var10002.charAt(var10001) ^ 120) + 251 + 84;
                                            var250 = (var150 & 61440) >> 12;
                                            var151 = (var150 & 61440) >> 12 | var150 << 4;
                                            var251 = (((var150 & 61440) >> 12 | var150 << 4) & 63488) >> 11;
                                            var152 = (char)(((var250 | var150 << 4) & 63488) >> 11 | ((var150 & 61440) >> 12 | var150 << 4) << 5);
                                            var10002.setCharAt(var10001, (char)(var251 | var151 << 5));
                                        }
                                        var10 = new BooleanSetting(var10002.toString(), false);
                                        var45 = 0;
                                        var78 = new StringBuilder("\u019a\u0179\u0177\u0184\u013b\u0192\u017a\u018d\u0176\u013b\u0192\u0173\u0180\u0179\u013b\u0173\u017a\u0177\u017f\u0174\u0179\u0182\u013b\u018e\u018b\u0180\u017e\u0174\u0181\u0174\u017e\u013b\u0174\u018f\u0180\u0178");
                                        break;
                                    }
                                    case -807093210: {
                                        var10000.hnd = var10.aud(var10002.toString());
                                        var10002 = new StringBuilder("\u13ec\u17ac\u186c\u19ac\u1cac\u1c2c");
                                        for (var10001 = 0; var10001 < 6; ++var10001) {
                                            var114 = var10002.charAt(var10001) + 177 - 29;
                                            var117 = (char)((((((var114 & 49152) >> 14 | var114 << 2) & 64512) >> 10 | ((var114 & 49152) >> 14 | var114 << 2) << 6) & 49152) >> 14 | ((((var114 & 49152) >> 14 | var114 << 2) & 64512) >> 10 | ((var114 & 49152) >> 14 | var114 << 2) << 6) << 2);
                                            var10002.setCharAt(var10001, (char)((((((var114 & 49152) >> 14 | var114 << 2) & 64512) >> 10 | ((var114 & 49152) >> 14 | var114 << 2) << 6) & 49152) >> 14 | ((((var114 & 49152) >> 14 | var114 << 2) & 64512) >> 10 | ((var114 & 49152) >> 14 | var114 << 2) << 6) << 2));
                                        }
                                        this.qbb = new NumberSetting(var10002.toString(), 0.1, 64.0, 32.0, 0.1);
                                        var10002 = new StringBuilder("\u09d9\u0af9\u0bd9");
                                        for (var10001 = 0; var10001 < 3; ++var10001) {
                                            var120 = var10002.charAt(var10001) - 95 - 159 - 49 + 22;
                                            var121 = (char)((var120 & 65504) >> 5 | var120 << 11);
                                            var10002.setCharAt(var10001, (char)((var120 & 65504) >> 5 | var120 << 11));
                                        }
                                        this.gov = new NumberSetting(var10002.toString(), 5.0, 360.0, 180.0, 1.0);
                                        var10002 = new StringBuilder("\ua8b3\u20b2\u88b2\u98b2\u40b2\u10b2\u00b2\u58b2\uf8b1\u90b3\u78b2\u20b2\u20b2\u18b2");
                                        for (var10001 = 0; var10001 < 14; ++var10001) {
                                            var124 = var10002.charAt(var10001) ^ 161;
                                            var239 = (var124 & 65520) >> 4;
                                            var125 = ((var124 & 65520) >> 4 | var124 << 12) + 247 - 120;
                                            var240 = (((var124 & 65520) >> 4 | var124 << 12) + 247 - 120 & 65408) >> 7;
                                            var126 = (char)(((var239 | var124 << 12) + 247 - 120 & 65408) >> 7 | ((var124 & 65520) >> 4 | var124 << 12) + 247 - 120 << 9);
                                            var10002.setCharAt(var10001, (char)(var240 | var125 << 9));
                                        }
                                        this.ote = new RangeSetting(var10002.toString(), 0.0, 10.0, 0.1, 2.0, 4.0);
                                        var10002 = new StringBuilder("\u5fd0\u1fd5\u7fd5\u5fd4\u7fda\u1fd5\uffd5\ubfd5\u7fd7\ubfd4\u5fcf\ubfd1\u3fd5\uffd7\uffd7\udfd7");
                                        for (var10001 = 0; var10001 < 16; ++var10001) {
                                            var129 = (var10002.charAt(var10001) ^ 226) + 202;
                                            var241 = (var129 & 65472) >> 6;
                                            var130 = (var129 & 65472) >> 6 | var129 << 10;
                                            var242 = (((var129 & 65472) >> 6 | var129 << 10) & 65408) >> 7;
                                            var131 = (char)((((var241 | var129 << 10) & 65408) >> 7 | ((var129 & 65472) >> 6 | var129 << 10) << 9) + 102);
                                            var10002.setCharAt(var10001, (char)((var242 | var130 << 9) + 102));
                                        }
                                        this.orz = new RangeSetting(var10002.toString(), 0.0, 10.0, 0.1, 2.0, 4.0);
                                        var10002 = new StringBuilder("\uffac\ufffa\u0000\uffee\u0010\ufffa\ufff8\u0004\uffde\ufff4");
                                        for (var10001 = 0; var10001 < 10; ++var10001) {
                                            var134 = var10002.charAt(var10001) + 210 + 143 - 125;
                                            var243 = (var134 & 65534) >> 1;
                                            var135 = (var134 & 65534) >> 1 | var134 << 15;
                                            var244 = (((var134 & 65534) >> 1 | var134 << 15) & 0) >> 16;
                                            var136 = (char)(((var243 | var134 << 15) & 0) >> 16 | ((var134 & 65534) >> 1 | var134 << 15) << 0);
                                            var10002.setCharAt(var10001, (char)(var244 | var135 << 0));
                                        }
                                        this.mlr = new BooleanSetting(var10002.toString(), true);
                                        var10002 = new StringBuilder("\u01ca\u01bd\u01ae\u01ac\u01b9\u01bf\u01b1\u01a4");
                                        for (var10001 = 0; var10001 < 8; ++var10001) {
                                            var139 = (var10002.charAt(var10001) ^ 246) - 137 - 73 - 20;
                                            var140 = (char)((var139 & 65535) >> 0 | var139 << 16);
                                            var10002.setCharAt(var10001, (char)((var139 & 65535) >> 0 | var139 << 16));
                                        }
                                        this.fwg = new BooleanSetting(var10002.toString(), true);
                                        var4 = this.va;
                                        var33 = this.qs;
                                        Objects.requireNonNull(var33);
                                        var4.visible((Supplier<Object>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, ax(), ()Ljava/lang/Object;)((BooleanSetting)var33));
                                        var5 = this.hi;
                                        var34 = this.me;
                                        Objects.requireNonNull(var34);
                                        var5.visible((Supplier<Object>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, ax(), ()Ljava/lang/Object;)((BooleanSetting)var34));
                                        this.addSettings(new Setting[]{this.qs, this.va, this.me, this.hi, this.kod, this.nij, this.zqd, this.hnd, this.qbb, this.gov, this.ote, this.orz, this.mlr, this.fwg});
                                        return;
                                    }
                                    case 17964166: {
                                        var10000.zqd = var10.aud(var10002.toString());
                                        var10000 = this;
                                        var10002 = new StringBuilder("\u0c11\u9011\ufc11\u8011\uc010\uc411\u9011\uc010\u1011\uc411\u8811\udc11\ud411\u9011\uc010\u6011\ufc11\u8811\ue411\ua811");
                                        for (var10001 = 0; var10001 < 20; ++var10001) {
                                            var108 = var10002.charAt(var10001) ^ 4;
                                            var111 = (char)(((((((var108 & 65535) >> 0 | var108 << 16) & 57344) >> 13 | ((var108 & 65535) >> 0 | var108 << 16) << 3) ^ 162) & 57344) >> 13 | (((((var108 & 65535) >> 0 | var108 << 16) & 57344) >> 13 | ((var108 & 65535) >> 0 | var108 << 16) << 3) ^ 162) << 3);
                                            var10002.setCharAt(var10001, (char)(((((((var108 & 65535) >> 0 | var108 << 16) & 57344) >> 13 | ((var108 & 65535) >> 0 | var108 << 16) << 3) ^ 162) & 57344) >> 13 | (((((var108 & 65535) >> 0 | var108 << 16) & 57344) >> 13 | ((var108 & 65535) >> 0 | var108 << 16) << 3) ^ 162) << 3));
                                        }
                                        var10 = new BooleanSetting(var10002.toString(), false);
                                        var45 = 0;
                                        var78 = new StringBuilder("\uf696\u3897\u2e97\u4097\u3697\ua096\u3097\u2e97\u3497\u2297\u4497\u2e97\u2c97\u3897\u1297\u2897\u2897\u4297\ua096\u1297\u3697\u3697\u2297\u3697\u3897\u2297\u2c97\u1e97\ua096\u2297\u1c97\ua096\u1297\u2897\u3497\u1a97\u1297\u1897\u4297\ua096\u1297\u2297\u2a97\u2297\u2c97\u1e97\ua096\u1297\u3897\ua096\u3897\u3097\u1a97\ua096\u1a97\u2c97\u3897\u2297\u3897\u4297\ua896\ua096\u3097\u1a97\u2897\u4097\u3697\ua096\u1497\u4297\u4097\u1297\u3697\u3697\ua096\u1297\u2c97\u3897\u2297\uaa96\u1697\u3097\u1a97\u1297\u3897");
                                        break block35;
                                    }
                                    case 1017590071: {
                                        var10000.kod = var10.aud(var10002.toString());
                                        var10002 = new StringBuilder("\u6416\uc416\ud416\ue017\u6416\ub016");
                                        for (var10001 = 0; var10001 < 6; ++var10001) {
                                            var98 = var10002.charAt(var10001) ^ 151;
                                            var101 = (char)(((((((var98 & 65408) >> 7 | var98 << 9) ^ 193) & 65408) >> 7 | (((var98 & 65408) >> 7 | var98 << 9) ^ 193) << 9) & 61440) >> 12 | (((((var98 & 65408) >> 7 | var98 << 9) ^ 193) & 65408) >> 7 | (((var98 & 65408) >> 7 | var98 << 9) ^ 193) << 9) << 4);
                                            var10002.setCharAt(var10001, (char)(((((((var98 & 65408) >> 7 | var98 << 9) ^ 193) & 65408) >> 7 | (((var98 & 65408) >> 7 | var98 << 9) ^ 193) << 9) & 61440) >> 12 | (((((var98 & 65408) >> 7 | var98 << 9) ^ 193) & 65408) >> 7 | (((var98 & 65408) >> 7 | var98 << 9) ^ 193) << 9) << 4));
                                        }
                                        this.nij = new EnumSetting<AimTarget>(var10002.toString(), AimTarget.gxu, AimTarget.class);
                                        var10000 = this;
                                        var10002 = new StringBuilder("\u6b82\u7c02\u7982\u7a02\u5202\u7282\u7c02\u5202\u6c02\u7282\u7b02\u7582\u7482\u7c02\u5202\u6d02\u7482\u7b02\u7c02");
                                        for (var10001 = 0; var10001 < 19; ++var10001) {
                                            var104 = var10002.charAt(var10001) + 253;
                                            var105 = (char)(((var104 & 65408) >> 7 | var104 << 9) - 50 + 238 + 191);
                                            var10002.setCharAt(var10001, (char)(((var104 & 65408) >> 7 | var104 << 9) - 50 + 238 + 191));
                                        }
                                        var10 = new BooleanSetting(var10002.toString(), true);
                                        var45 = 0;
                                        var78 = new StringBuilder("\u06c8\u062c\u05d8\u063c\u0648\u04fc\u0634\u05f0\u0644\u062c\u05e0\u0608\u0600\u05cc\u05cc\u0620\u04fc\u0600\u0648\u0648\u05e0\u0648\u062c\u05e0\u05d4\u05f8\u04fc\u05e0\u05f4\u04fc\u0600\u05cc\u0644\u05f0\u0600\u05ec\u0620\u04fc\u0600\u05e0\u05d0\u05e0\u05d4\u05f8\u04fc\u0600\u062c\u04fc\u062c\u05dc\u05f0\u04fc\u05f0\u05d4\u062c\u05e0\u062c\u0620\u04cc\u04fc\u05dc\u05f0\u05cc\u063c\u0648\u04fc\u0604\u0620\u063c\u0600\u0648\u0648\u04fc\u0600\u05d4\u062c\u05e0\u04d0\u0608\u05dc\u05f0\u0600\u062c");
                                        break block32;
                                    }
                                    default: {
                                        var10000.me = var10.aud(var10002.toString());
                                        var10002 = new StringBuilder("\u0c17\u2197\u1a17\u1e17");
                                        for (var10001 = 0; var10001 < 4; ++var10001) {
                                            var92 = var10002.charAt(var10001) + 154 - 49;
                                            var93 = (char)((((var92 & 65408) >> 7 | var92 << 9) ^ 2) + 46);
                                            var10002.setCharAt(var10001, (char)((((var92 & 65408) >> 7 | var92 << 9) ^ 2) + 46));
                                        }
                                        this.hi = new ItemSetting(var10002.toString(), class_1802.field_8802);
                                        var10000 = this;
                                        var10002 = new StringBuilder("5\u0014\uffd62\u001b\u001c\n\uffd69\u0012\u000f\u0019\u0011");
                                        for (var10001 = 0; var10001 < 13; ++var10001) {
                                            var10002.setCharAt(var10001, (char)(var10002.charAt(var10001) + 167 + 185 + 32 - 190 ^ 184));
                                        }
                                        var10 = new BooleanSetting(var10002.toString(), false);
                                        var45 = 0;
                                        var78 = new StringBuilder("\ud31b\udb5b\udbdb\ude9b\uc8db\ud91b\ud99b\udddb\udc1b\uc8db\udddb\udc5b\uda9b\ud91b\ud91b\ud99b\udc5b\ud99b\ud9db\uc8db\uda9b\ud95b\uc8db\udadb\udb1b\udbdb\ud9db\uda9b\udb5b\ud91b\uc8db\ud9db\udb1b\udd1b\udb5b\uc8db\udbdb\ud99b\ud95b\udddb\uc8db\ud81b\udbdb\uda9b\ud81b\uda1b");
                                        break block33;
                                    }
                                }
                            }
                            var1 = -56945013;
                            continue;
                        }
                        var1 = -2093633636;
                        continue;
                    }
                    var1 = -909226667;
                    continue;
                }
                var1 = -1316199978;
            }
            break;
        }
    }

    @Override
    public void onEnable() {
        this.chm = this.ote.aj();
        this.om = this.orz.aj();
        super.onEnable();
    }

    @Override
    public void onDisable() {
        super.onDisable();
    }

    /*
     * Unable to fully structure code
     */
    @EventHandler
    public void ysy(HudRenderEvent var1) {
        var11 = -578209802;
        var11 = this.mc.field_1724 != null && this.mc.field_1755 == null ? -367766071 : 1898128012;
        block15: while (true) {
            switch ((var11 + 1116098138 ^ 1440664305 ^ 937621012) - 492555526 + 1099212985 + 1723134621) {
                case -645634282: {
                    if (this.qs.ax() && this.mc.field_1724.method_31548().method_67532() != this.va.fzg() - 1) {
                        return;
                    }
                    var11 = -1017504468;
                    continue block15;
                }
                case -222681677: {
                    if (this.me.ax() && this.mc.field_1724.method_6047().method_7909() != this.hi.lpw()) {
                        return;
                    }
                    var11 = 1826792089;
                    continue block15;
                }
                default: {
                    var2 = this.kqq();
                    if (var2 == null) {
                        return;
                    }
                    var3 = var2.method_73189();
                    if (this.nij.ew() == AimTarget.qsu) {
                        var3 = var3.method_1031(0.0, 1.62, 0.0);
                        var11 = -1528298442;
                    } else {
                        var11 = 1399893328;
                    }
                    block16: while (true) {
                        switch (((var11 ^ 1489692242) - 1961888009 ^ 2112592603) + 988012301 + 504960818 + 1094587301) {
                            default: {
                                if (this.nij.ew() == AimTarget.gxu) {
                                    var3 = var3.method_1031(0.0, 1.0, 0.0);
                                    var11 = -1528298442;
                                    continue block16;
                                }
                                var11 = 437485802;
                                continue block16;
                            }
                            case -1793831580: {
                                var4 = this.ltg(var3);
                                var5 = this.hn(var4[0], var4[1]);
                                if (var5 > (double)this.gov.fzg() / 2.0) {
                                    return;
                                }
                                var7 = this.om / 50.0f;
                                var8 = this.chm / 50.0f;
                                var9 = this.txs(var7, this.mc.field_1724.method_36454(), var4[0]);
                                var10 = this.txs(var8, this.mc.field_1724.method_36455(), var4[1]);
                                if (!this.mlr.ax()) ** GOTO lbl-1000
                                if (!this.hnd.ax()) {
                                    var11 = 914794987;
                                } else if (!this.izl(var2)) {
                                    var11 = 914794987;
                                } else lbl-1000:
                                // 2 sources

                                {
                                    var11 = -212839742;
                                }
                                block17: while (true) {
                                    switch (((var11 ^ 1466513291) + 1998869127 + 1101734437 ^ 778194275 ^ 182190038) + 1641329308) {
                                        case -2031128370: {
                                            return;
                                        }
                                        case -1613015979: {
                                            this.mc.field_1724.method_36456(var9);
                                            var11 = -212839742;
                                            continue block17;
                                        }
                                        default: {
                                            if (this.fwg.ax()) {
                                                if (this.zqd.ax()) {
                                                    if (!this.izl(var2)) {
                                                        var11 = -2010802638;
                                                        continue block17;
                                                    }
                                                    var11 = 532324432;
                                                    continue block17;
                                                }
                                                var11 = -2010802638;
                                                continue block17;
                                            }
                                            var11 = 532324432;
                                            continue block17;
                                        }
                                        case 511334252: 
                                    }
                                    this.mc.field_1724.method_36457(var10);
                                    var11 = 532324432;
                                }
                            }
                            case 1245565272: 
                        }
                        if (this.nij.ew() == AimTarget.kdj) {
                            var3 = var3.method_1031(0.0, 0.5, 0.0);
                        }
                        var11 = -1528298442;
                    }
                }
                case 1479711334: {
                    if (this.kod.ax() && GLFW.glfwGetMouseButton((long)this.mc.method_22683().method_4490(), (int)0) != 1) {
                        return;
                    }
                    var11 = -1870384515;
                    continue block15;
                }
                case 1551047251: 
            }
            break;
        }
    }

    /*
     * Unable to fully structure code
     */
    public class_1657 kqq() {
        var8 = -959514178;
        var1 = null;
        var2 = this.qbb.ati();
        var4 = this.mc.field_1687.method_18456().iterator();
        block9: while (true) {
            var8 = 548921024;
            block10: while (true) {
                switch ((var8 ^ 405960889) + 1266972835 - 1889928977 ^ 251579691 ^ 1250978430 ^ 937696613) {
                    case 1626251835: {
                        if (var4.hasNext()) {
                            var5 = (class_1657)var4.next();
                            if (var5 == this.mc.field_1724) continue block9;
                            var8 = 540473680;
                            while (true) {
                                switch (var8 - 659009259 - 609708805 + 483963961 + 1278398115 + 1698283383 - 763694020) {
                                    case -1071922636: {
                                        var6 = this.mc.field_1724.method_5739((class_1297)var5);
                                        if (var6 > (double)this.qbb.ati()) continue block9;
                                        var8 = -589357155;
                                        while (true) {
                                            switch ((var8 ^ 479216696) - 1730603022 + 513227294 + 1670525424 + 1885678152 - 1312322811) {
                                                case -1673773735: {
                                                    continue block9;
                                                }
                                            }
                                            if (var6 < var2) {
                                                var2 = var6;
                                                var1 = var5;
                                            }
                                            var8 = 1134379060;
                                        }
                                    }
                                }
                                if (!var5.method_29504() && !(var5.method_6032() <= 0.0f)) ** break;
                                continue block9;
                                var8 = 1794811285;
                            }
                        }
                        var8 = 700383799;
                        continue block10;
                    }
                }
                break;
            }
            break;
        }
        return var1;
    }

    public float[] ltg(class_243 var1) {
        class_243 var2 = this.mc.field_1724.method_33571();
        double var3 = var1.field_1352 - var2.field_1352;
        double var5 = var1.field_1351 - var2.field_1351;
        double var7 = var1.field_1350 - var2.field_1350;
        double var9 = Math.sqrt(var3 * var3 + var7 * var7);
        float var11 = (float)Math.toDegrees(Math.atan2(var7, var3)) - 90.0f;
        float var12 = (float)(-Math.toDegrees(Math.atan2(var5, var9)));
        return new float[]{var11, var12};
    }

    public double hn(float var1, float var2) {
        float var3 = class_3532.method_15393((float)(var1 - this.mc.field_1724.method_36454()));
        float var4 = var2 - this.mc.field_1724.method_36455();
        return Math.sqrt(var3 * var3 + var4 * var4);
    }

    public boolean izl(class_1657 var1) {
        class_3966 var2;
        class_239 class_2392 = this.mc.field_1765;
        return class_2392 instanceof class_3966 ? (var2 = (class_3966)class_2392).method_17782() == var1 : false;
    }

    public float txs(float var1, float var2, float var3) {
        return var2 + class_3532.method_15393((float)(var3 - var2)) * var1;
    }
}

