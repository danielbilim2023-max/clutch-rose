/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1657
 *  net.minecraft.class_1707
 *  net.minecraft.class_1713
 *  net.minecraft.class_1792
 *  net.minecraft.class_1792$class_9635
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_1836
 *  net.minecraft.class_1937
 *  net.minecraft.class_2561
 *  net.minecraft.class_304
 *  net.minecraft.class_3675$class_306
 *  net.minecraft.class_3675$class_307
 */
package kr;

import dev.krypton.nativ.Loader;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kr.BooleanSetting;
import kr.EventHandler;
import kr.InventoryUtil;
import kr.ItemSetting;
import kr.MathUtil;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.Setting;
import kr.StringSetting;
import kr.WorldTickEvent;
import net.minecraft.class_1657;
import net.minecraft.class_1707;
import net.minecraft.class_1713;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1836;
import net.minecraft.class_1937;
import net.minecraft.class_2561;
import net.minecraft.class_304;
import net.minecraft.class_3675;

public class AutoSpawnerSell
extends Module {
    public static Pattern lbz;
    public ItemSetting hi;
    public NumberSetting iv;
    public NumberSetting iub;
    public NumberSetting jk;
    public NumberSetting lv;
    public StringSetting rcc;
    public StringSetting nue;
    public BooleanSetting aql;
    public NumberSetting fdm;
    public BooleanSetting jc;
    public int hb;
    public int nyn;
    public boolean ax;
    public boolean hn;
    public boolean su;
    public boolean nh;
    public boolean sk;
    public int yo;

    /*
     * Unable to fully structure code
     */
    public AutoSpawnerSell() {
        super("", "", -1, ModuleCategory.DONUT);
        var1 = 1069138019;
        var10002 = new StringBuilder("\u4393\u44a3\u445f\u444b\u430f\u43db\u444f\u4413\u44ab\u4447\u4463\u4457\u430f\u43db\u4463\u447f\u447f");
        for (var10001 = 0; var10001 < 17; ++var10001) {
            var66 = var10002.charAt(var10001);
            var10005 = (var66 & 49152) >> 14;
            var67 = ((var66 & 49152) >> 14 | var66 << 2) ^ 19 ^ 158;
            var201 = ((((var66 & 49152) >> 14 | var66 << 2) ^ 19 ^ 158) & 65520) >> 4;
            var66 = (char)(((((var10005 | var66 << 2) ^ 19 ^ 158) & 65520) >> 4 | (((var66 & 49152) >> 14 | var66 << 2) ^ 19 ^ 158) << 12) - 171);
            var10002.setCharAt(var10001, (char)((var201 | var67 << 12) - 171));
        }
        var12 = var10002.toString();
        var70 = new StringBuilder("\u0b5a\uab5b\ua35b\u7b5b\u6b5b\u0b5b\ua35b\u4b5b\u1b5b\u0b5b\u635b\u635b\ucb5b\u0359\u235b\u935b\u7b5b\u835b\u9b5b\u0359\u1b5b\u435b\u7b5b\u9b5b\u2b5b\u735b\u0359\u4b5b\ua35b\u2b5b\u6b5b\u9b5b\u0359\u335b\u935b\u7b5b\u6b5b\u0359\u9b5b\u835b\u0b5b\ubb5b\u735b\u2b5b\u935b\u0359\u0b5b\u735b\u235b\u0359\u9b5b\u2b5b\u635b\u635b\u9b5b\u0359\ua35b\u435b\u2b5b\u6b5b");
        for (var38 = 0; var38 < 60; ++var38) {
            var133 = var70.charAt(var38) + 212;
            var10006 = (var133 & 65532) >> 2;
            var134 = ((var133 & 65532) >> 2 | var133 << 14) - 95 - 172;
            var242 = (((var133 & 65532) >> 2 | var133 << 14) - 95 - 172 & 65024) >> 9;
            var135 = (char)(((var10006 | var133 << 14) - 95 - 172 & 65024) >> 9 | ((var133 & 65532) >> 2 | var133 << 14) - 95 - 172 << 7);
            var70.setCharAt(var38, (char)(var242 | var134 << 7));
        }
        this.name = var12;
        this.description = var70.toString();
        var10002 = new StringBuilder("\u0637\u05e7\u04f7\u0477");
        for (var10001 = 0; var10001 < 4; ++var10001) {
            var73 = var10002.charAt(var10001) ^ 183;
            var74 = (char)(((var73 & 65520) >> 4 | var73 << 12) - 112 + 178 ^ 227);
            var10002.setCharAt(var10001, (char)(((var73 & 65520) >> 4 | var73 << 12) - 112 + 178 ^ 227));
        }
        this.hi = new ItemSetting(var10002.toString(), class_1802.field_8606);
        var10000 = this;
        var10002 = new StringBuilder("\u0081\u00af\u00ac\u00ad]\u0081\u00a2\u00a9\u009e\u00b6");
        for (var10001 = 0; var10001 < 10; ++var10001) {
            var10002.setCharAt(var10001, (char)(var10002.charAt(var10001) + 58 + 44 - 36 - 28 - 99));
        }
        var17 = new NumberSetting(var10002.toString(), 0.0, 120.0, 30.0, 1.0);
        var44 = 0;
        var70 = new StringBuilder("\u09af\u073f\u05bf\u032f\u073f\u06cf\u05ef\u06df\u074f\u032f\u079f\u05ef\u032f\u05ff\u07af\u073f\u05df\u076f\u06ef\u032f\u05ff\u05ef\u071f\u060f\u05ef\u032f\u06ef\u060f\u073f\u062f\u062f\u079f\u074f\u06bf\u032f\u079f\u05ef\u06df\u075f\u05ff\u032f\u079f\u074f\u032f\u075f\u079f\u074f\u05df\u05ef\u06df\u05ff");
        block28: while (true) {
            var1 = -1085670102;
            while (true) {
                block46: {
                    block48: {
                        block45: {
                            block47: {
                                switch (var1 + 2084714933 + 1891836979 - 1735145341 - 1146502900 - 1698568807 ^ 1793746798) {
                                    case -1134911214: {
                                        var10002 = var70;
                                        if (var44 >= 29) ** GOTO lbl54
                                        var197 = (var70.charAt(var44) ^ 165) + 94;
                                        var261 = (var197 & 65408) >> 7;
                                        var198 = ((var197 & 65408) >> 7 | var197 << 9) ^ 64;
                                        var262 = ((((var197 & 65408) >> 7 | var197 << 9) ^ 64) & 65408) >> 7;
                                        var199 = (char)((((var261 | var197 << 9) ^ 64) & 65408) >> 7 | (((var197 & 65408) >> 7 | var197 << 9) ^ 64) << 9);
                                        var70.setCharAt(var44, (char)(var262 | var198 << 9));
                                        ++var44;
                                        break block45;
lbl54:
                                        // 1 sources

                                        var1 = -1310595756;
                                        break;
                                    }
                                    case -833627261: {
                                        var10002 = var70;
                                        if (var44 >= 53) ** GOTO lbl67
                                        var151 = var70.charAt(var44) - 182 - 0;
                                        var247 = (var151 & 32768) >> 15;
                                        var152 = (var151 & 32768) >> 15 | var151 << 1;
                                        var248 = (((var151 & 32768) >> 15 | var151 << 1) & 49152) >> 14;
                                        var153 = (char)((((var247 | var151 << 1) & 49152) >> 14 | ((var151 & 32768) >> 15 | var151 << 1) << 2) - 196);
                                        var70.setCharAt(var44, (char)((var248 | var152 << 2) - 196));
                                        ++var44;
                                        break block46;
lbl67:
                                        // 1 sources

                                        var1 = -1712830657;
                                        break;
                                    }
                                    case -737060053: {
                                        var10002 = var70;
                                        if (var44 >= 44) ** GOTO lbl80
                                        var146 = var70.charAt(var44) ^ 57;
                                        var245 = (var146 & 0) >> 16;
                                        var147 = ((var146 & 0) >> 16 | var146 << 0) ^ 52;
                                        var246 = ((((var146 & 0) >> 16 | var146 << 0) ^ 52) & 65408) >> 7;
                                        var148 = (char)(((((var245 | var146 << 0) ^ 52) & 65408) >> 7 | (((var146 & 0) >> 16 | var146 << 0) ^ 52) << 9) ^ 192);
                                        var70.setCharAt(var44, (char)((var246 | var147 << 9) ^ 192));
                                        ++var44;
                                        break block47;
lbl80:
                                        // 1 sources

                                        var1 = -740206170;
                                        break;
                                    }
                                    case -240865964: {
                                        var10002 = var70;
                                        if (var44 < 51) {
                                            var141 = var70.charAt(var44) - 233 - 214;
                                            var243 = (var141 & 65472) >> 6;
                                            var142 = (var141 & 65472) >> 6 | var141 << 10;
                                            var244 = (((var141 & 65472) >> 6 | var141 << 10) & 49152) >> 14;
                                            var143 = (char)((((var243 | var141 << 10) & 49152) >> 14 | ((var141 & 65472) >> 6 | var141 << 10) << 2) ^ 55);
                                            var70.setCharAt(var44, (char)((var244 | var142 << 2) ^ 55));
                                            ++var44;
                                            continue block28;
                                        }
                                        var1 = -2092549860;
                                        break;
                                    }
                                    default: {
                                        var10002 = var70;
                                        if (var44 >= 43) ** GOTO lbl101
                                        var70.setCharAt(var44, (char)(((var70.charAt(var44) ^ 148) - 24 + 217 ^ 149) - 61));
                                        ++var44;
                                        break block48;
lbl101:
                                        // 1 sources

                                        var1 = -94919748;
                                    }
                                }
                                block6 : switch ((var1 + 1928912560 - 1024712642 ^ 1834936906) - 2058565120 + 285081462 ^ 1462632301) {
                                    case -1535054533: {
                                        var10000.jk = var17.oih(var10002.toString());
                                        var10000 = this;
                                        var10002 = new StringBuilder("\u8780\u8700\u8380\u8900\u8d00");
                                        for (var10001 = 0; var10001 < 5; ++var10001) {
                                            var127 = var10002.charAt(var10001);
                                            var238 = (var127 & 65408) >> 7;
                                            var128 = ((var127 & 65408) >> 7 | var127 << 9) - 102 ^ 215;
                                            var239 = ((((var127 & 65408) >> 7 | var127 << 9) - 102 ^ 215) & 65535) >> 0;
                                            var129 = (char)(((((var238 | var127 << 9) - 102 ^ 215) & 65535) >> 0 | (((var127 & 65408) >> 7 | var127 << 9) - 102 ^ 215) << 16) ^ 26);
                                            var10002.setCharAt(var10001, (char)((var239 | var128 << 16) ^ 26));
                                        }
                                        var17 = new NumberSetting(var10002.toString(), 0.0, 20.0, 1.0, 1.0);
                                        var44 = 0;
                                        var70 = new StringBuilder("\udf12\u1f19\u5f1f\u1f1a\u1f0f\udf1b\u1f19\udf18\u5f1a\u1f18\u1f1e\u1f0f\u9f1f\u5f1e\u1f0f\u1f1e\u5f1e\u1f18\u5f1f\u5f65\u1f0f\u5f19\u9f18\u1f0f\u1f1a\u5f19\udf1f\udf19\udf1b");
                                        break block45;
                                    }
                                    case -1378974919: {
                                        var10000.iub = var17.oih(var10002.toString());
                                        var10000 = this;
                                        var10002 = new StringBuilder("\u00a0\u00c2\u00ce\u00ca@\u00a6\u00ee\u00d2\u00e8\u00c6\u00d0@\u0088\u00ca\u00d8\u00c2\u00f2");
                                        for (var10001 = 0; var10001 < 17; ++var10001) {
                                            var119 = var10002.charAt(var10001);
                                            var124 = (char)((((((((((var119 & 65535) >> 0 | var119 << 16) & 65408) >> 7 | ((var119 & 65535) >> 0 | var119 << 16) << 9) & 65532) >> 2 | ((((var119 & 65535) >> 0 | var119 << 16) & 65408) >> 7 | ((var119 & 65535) >> 0 | var119 << 16) << 9) << 14) & 32768) >> 15 | ((((((var119 & 65535) >> 0 | var119 << 16) & 65408) >> 7 | ((var119 & 65535) >> 0 | var119 << 16) << 9) & 65532) >> 2 | ((((var119 & 65535) >> 0 | var119 << 16) & 65408) >> 7 | ((var119 & 65535) >> 0 | var119 << 16) << 9) << 14) << 1) & 65024) >> 9 | ((((((((var119 & 65535) >> 0 | var119 << 16) & 65408) >> 7 | ((var119 & 65535) >> 0 | var119 << 16) << 9) & 65532) >> 2 | ((((var119 & 65535) >> 0 | var119 << 16) & 65408) >> 7 | ((var119 & 65535) >> 0 | var119 << 16) << 9) << 14) & 32768) >> 15 | ((((((var119 & 65535) >> 0 | var119 << 16) & 65408) >> 7 | ((var119 & 65535) >> 0 | var119 << 16) << 9) & 65532) >> 2 | ((((var119 & 65535) >> 0 | var119 << 16) & 65408) >> 7 | ((var119 & 65535) >> 0 | var119 << 16) << 9) << 14) << 1) << 7);
                                            var10002.setCharAt(var10001, (char)((((((((((var119 & 65535) >> 0 | var119 << 16) & 65408) >> 7 | ((var119 & 65535) >> 0 | var119 << 16) << 9) & 65532) >> 2 | ((((var119 & 65535) >> 0 | var119 << 16) & 65408) >> 7 | ((var119 & 65535) >> 0 | var119 << 16) << 9) << 14) & 32768) >> 15 | ((((((var119 & 65535) >> 0 | var119 << 16) & 65408) >> 7 | ((var119 & 65535) >> 0 | var119 << 16) << 9) & 65532) >> 2 | ((((var119 & 65535) >> 0 | var119 << 16) & 65408) >> 7 | ((var119 & 65535) >> 0 | var119 << 16) << 9) << 14) << 1) & 65024) >> 9 | ((((((((var119 & 65535) >> 0 | var119 << 16) & 65408) >> 7 | ((var119 & 65535) >> 0 | var119 << 16) << 9) & 65532) >> 2 | ((((var119 & 65535) >> 0 | var119 << 16) & 65408) >> 7 | ((var119 & 65535) >> 0 | var119 << 16) << 9) << 14) & 32768) >> 15 | ((((((var119 & 65535) >> 0 | var119 << 16) & 65408) >> 7 | ((var119 & 65535) >> 0 | var119 << 16) << 9) & 65532) >> 2 | ((((var119 & 65535) >> 0 | var119 << 16) & 65408) >> 7 | ((var119 & 65535) >> 0 | var119 << 16) << 9) << 14) << 1) << 7));
                                        }
                                        var17 = new NumberSetting(var10002.toString(), 0.0, 720.0, 4.0, 1.0);
                                        var44 = 0;
                                        var70 = new StringBuilder("\uffdb\uffec\ufff4\u0093\uffec\uffe1\ufff7\uffe2\uffe9\u0093\uffe6\ufff7\u0093\ufff0\ufffb\uffec\ufff2\uffef\uffe7\u0093\ufff0\ufff4\uffe6\ufff7\uffe0\ufffb\u0093\uffe3\uffde\uffe4\uffe2\ufff0\u0093\uffe6\uffe9\u0093\ufff0\uffe2\uffe0\uffec\uffe9\uffe7\ufff0");
                                        break block48;
                                    }
                                    default: {
                                        var10000.iv = var17.oih(var10002.toString());
                                        var10000 = this;
                                        var10002 = new StringBuilder("&\uffae\uffbe\uffce\u01a6\u00ae\u000e\ufffe\uff55\ufff6\uff4d");
                                        for (var10001 = 0; var10001 < 11; ++var10001) {
                                            var115 = var10002.charAt(var10001) + 90;
                                            var116 = (char)(((var115 & 65528) >> 3 | var115 << 13) + 136 + 10 ^ 242);
                                            var10002.setCharAt(var10001, (char)(((var115 & 65528) >> 3 | var115 << 13) + 136 + 10 ^ 242));
                                        }
                                        var17 = new NumberSetting(var10002.toString(), 1.0, 10.0, 2.0, 1.0);
                                        var44 = 0;
                                        var70 = new StringBuilder("\u440d\u578d\u5b8d\u700d\u568d\u508d\u570d\u5c8d\u700d\u580d\u508d\u538d\u528d\u598d\u700d\u598d\u540d\u578d\u5a8d\u560d\u520d\u700d\u548d\u5a0d\u700d\u520d\u590d\u578d\u580d\u700d\u510d\u528d\u530d\u578d\u590d\u528d\u700d\u598d\u528d\u560d\u560d\u548d\u570d\u538d");
                                        break block47;
                                    }
                                    case 1878231728: {
                                        var10000.fdm = var17.oih(var10002.toString());
                                        var10000 = this;
                                        var10002 = new StringBuilder("\uff30\uff78\uff60\uff54\uff64\ufece\uff16\uff58\uff66\uff60\uff7a\uff58\uff72");
                                        for (var10001 = 0; var10001 < 13; ++var10001) {
                                            var105 = var10002.charAt(var10001) + 125 + 149 - 154 + 250;
                                            var106 = (char)((var105 & 65534) >> 1 | var105 << 15);
                                            var10002.setCharAt(var10001, (char)((var105 & 65534) >> 1 | var105 << 15));
                                        }
                                        var23 = new BooleanSetting(var10002.toString(), true);
                                        var52 = 0;
                                        var70 = new StringBuilder("$\u4028\u2029'\u601e\u8026\ue027\ue027\u601e(\u8026\ue028\uc026\u6027\u8027\u2028\u4027\u601e\u8027\ue028'(\uc028\u601e\u8026\ue028\u601e\u4028\u2028\uc026'\u601e)\uc028\u8027\u2028\u4027\u601e\u2029\u8026\u2028\u8027\ue027\ue027\u8026\u601e\uc028\u6027\u8027\u2027\ue028 \ue026\u4028)\ua026\ue027' \uc026\ue027\u8027\uc026\uc027\u601e\u6028\u8026\ue028\ue028'\ua028\u2028");
                                        var1 = -330356813;
                                        break;
                                    }
                                    case 2010064915: {
                                        var10000.lv = var17.oih(var10002.toString());
                                        var10000 = this;
                                        var10002 = new StringBuilder("\u8007\uc00f\u800d\uc00c\u0003\uc00f\u0002\u807e\u807b\u400d");
                                        for (var10001 = 0; var10001 < 10; ++var10001) {
                                            var85 = (var10002.charAt(var10001) ^ 76 ^ 246) - 148;
                                            var86 = (char)(((var85 & 49152) >> 14 | var85 << 2) ^ 226);
                                            var10002.setCharAt(var10001, (char)(((var85 & 49152) >> 14 | var85 << 2) ^ 226));
                                        }
                                        var20 = new StringSetting(var10002.toString(), "");
                                        var48 = 0;
                                        var70 = new StringBuilder("\u01ab\u01a7\u018b\u0087\u0137\u018b\u0087\u0177\u0173\u0197\u01a3\u012f\u0173\u013f\u0087\u0137\u01a7\u0173\u0087\u017f\u018b\u018f\u0173\u013b\u0087\u018b\u0147\u0137\u01a3\u018b\u018f\u0183\u0197");
                                        block35: while (true) {
                                            var1 = -259669287;
                                            while (true) {
                                                switch ((var1 - 91888150 + 344547982 + 1193989404 ^ 1893572478) + 973406290 - 232813517) {
                                                    default: {
                                                        var10002 = var70;
                                                        if (var48 >= 84) ** GOTO lbl190
                                                        var170 = var70.charAt(var48);
                                                        var252 = (var170 & 65520) >> 4;
                                                        var171 = (var170 & 65520) >> 4 | var170 << 12;
                                                        var253 = (((var170 & 65520) >> 4 | var170 << 12) & 57344) >> 13;
                                                        var170 = ((var252 | var170 << 12) & 57344) >> 13 | ((var170 & 65520) >> 4 | var170 << 12) << 3;
                                                        var252 = ((var253 | var171 << 3) & 65535) >> 0;
                                                        var173 = (((var253 | var171 << 3) & 65535) >> 0 | var170 << 16) ^ 139;
                                                        var255 = (((((var253 | var171 << 3) & 65535) >> 0 | var170 << 16) ^ 139) & 57344) >> 13;
                                                        var174 = (char)((((var252 | var170 << 16) ^ 139) & 57344) >> 13 | ((((var253 | var171 << 3) & 65535) >> 0 | var170 << 16) ^ 139) << 3);
                                                        var70.setCharAt(var48, (char)(var255 | var173 << 3));
                                                        ++var48;
                                                        ** GOTO lbl229
lbl190:
                                                        // 1 sources

                                                        var1 = 115548256;
                                                        break;
                                                    }
                                                    case 1653017496: {
                                                        var10002 = var70;
                                                        if (var48 < 33) {
                                                            var158 = var70.charAt(var48) - 43;
                                                            var161 = (char)(((((((var158 & 65504) >> 5 | var158 << 11) & 65535) >> 0 | ((var158 & 65504) >> 5 | var158 << 11) << 16) & 57344) >> 13 | ((((var158 & 65504) >> 5 | var158 << 11) & 65535) >> 0 | ((var158 & 65504) >> 5 | var158 << 11) << 16) << 3) ^ 55);
                                                            var70.setCharAt(var48, (char)(((((((var158 & 65504) >> 5 | var158 << 11) & 65535) >> 0 | ((var158 & 65504) >> 5 | var158 << 11) << 16) & 57344) >> 13 | ((((var158 & 65504) >> 5 | var158 << 11) & 65535) >> 0 | ((var158 & 65504) >> 5 | var158 << 11) << 16) << 3) ^ 55));
                                                            ++var48;
                                                            continue block35;
                                                        }
                                                        var1 = -883025971;
                                                    }
                                                }
                                                switch ((var1 + 847819904 ^ 842455729) + 985696330 - 1931078548 + 1992956015 - 981444136) {
                                                    case -742316551: {
                                                        var10000.rcc = var20.ql(var10002.toString());
                                                        var10000 = this;
                                                        var10002 = new StringBuilder("\ud307\ubf07\ub407\u0604\uda07\ubb07\ub207\ubf07\uac07\ubb07\ua807\uaf07\u0604\ud207\ubb07\ubc07\uaa07");
                                                        for (var10001 = 0; var10001 < 17; ++var10001) {
                                                            var99 = var10002.charAt(var10001);
                                                            var102 = (char)(((((((var99 & 63488) >> 11 | var99 << 5) ^ 191) & 49152) >> 14 | (((var99 & 63488) >> 11 | var99 << 5) ^ 191) << 2) - 239 & 32768) >> 15 | (((((var99 & 63488) >> 11 | var99 << 5) ^ 191) & 49152) >> 14 | (((var99 & 63488) >> 11 | var99 << 5) ^ 191) << 2) - 239 << 1);
                                                            var10002.setCharAt(var10001, (char)(((((((var99 & 63488) >> 11 | var99 << 5) ^ 191) & 49152) >> 14 | (((var99 & 63488) >> 11 | var99 << 5) ^ 191) << 2) - 239 & 32768) >> 15 | (((((var99 & 63488) >> 11 | var99 << 5) ^ 191) & 49152) >> 14 | (((var99 & 63488) >> 11 | var99 << 5) ^ 191) << 2) - 239 << 1));
                                                        }
                                                        var20 = new StringSetting(var10002.toString(), "0");
                                                        var48 = 0;
                                                        var70 = new StringBuilder("\u4105\u410c\u810d\u410c\u410d\u410b\u410d\u011e\u810a\u410f\u410d\u410e\u410c\u810d\u410c\u810d\uc10f\u011e\u010f\u410f\u010d\u410c\u810b\u410f\u810a\u4108\u011e\u410e\u410d\uc10d\u410b\u810d\u010b\u011e\u010b\uc10d\u011e\u410e\uc10e\uc10e\u410f\u010a\u010b\u011e\u410e\u810d\u011e\uc10d\u810a\u010f\u410f\u810a\u011e\u011c\uc10a\u410b\u010a\u010a\uc10d\u810a\u010b\uc10a\u011e\uc104\uc11d\u4105\uc11d\u8106\u011d\u011e\u011a\u011e\u4119\u011e\u810d\uc10d\u011e\u810f\u410c\u010d\u010b\u410f\u810a\u411c");
                                                        break;
                                                    }
                                                    default: {
                                                        var10000.nue = var20.ql(var10002.toString());
                                                        var10000 = this;
                                                        var10002 = new StringBuilder("\udeff\u1200\u1100\u0c00\ubdff\ue0ff\u0900\u0200\ufeff\u0f00");
                                                        for (var10001 = 0; var10001 < 10; ++var10001) {
                                                            var92 = var10002.charAt(var10001);
                                                            var95 = (char)(((((((var92 & 65520) >> 4 | var92 << 12) & 65520) >> 4 | ((var92 & 65520) >> 4 | var92 << 12) << 12) - 68 & 65535) >> 0 | ((((var92 & 65520) >> 4 | var92 << 12) & 65520) >> 4 | ((var92 & 65520) >> 4 | var92 << 12) << 12) - 68 << 16) + 167);
                                                            var10002.setCharAt(var10001, (char)(((((((var92 & 65520) >> 4 | var92 << 12) & 65520) >> 4 | ((var92 & 65520) >> 4 | var92 << 12) << 12) - 68 & 65535) >> 0 | ((((var92 & 65520) >> 4 | var92 << 12) & 65520) >> 4 | ((var92 & 65520) >> 4 | var92 << 12) << 12) - 68 << 16) + 167));
                                                        }
                                                        var23 = new BooleanSetting(var10002.toString(), true);
                                                        var52 = 0;
                                                        var70 = new StringBuilder("\u2189\ua18f\u818f\ue18e\ua18e\u218d\u818f\u218e\u618d\u218d\u818e\u818e\u2190\u0185\u618d\u818e\ua18d\u218d\u418f\u0185\u618f\u018f\u218d\ue18f\uc18e\ua18d\u418f\u0185\ue18f\u018e\ua18d\uc18e\u0185\u218e\u818f\u0185\u418f\ua18d\u218d\u618d\u018e\ua18d\u618f\u0185\u818f\u018e\u418f\ua18d\u618f\u018e\ue18e\u818e\u818d");
                                                        var1 = -750419120;
                                                        break block6;
                                                    }
                                                }
lbl229:
                                                // 2 sources

                                                var1 = 1986524049;
                                            }
                                            break;
                                        }
                                    }
                                }
                                block39: while (true) {
                                    switch ((var1 ^ 574372104 ^ 1532221419 ^ 1559577133) - 816869300 - 1511151276 + 949212680) {
                                        default: {
                                            var10002 = var70;
                                            if (var52 >= 53) {
                                                var1 = -1806497041;
                                                break block39;
                                            }
                                            var184 = var70.charAt(var52) - 62 - 106 - 217;
                                            var259 = (var184 & 65534) >> 1;
                                            var185 = (var184 & 65534) >> 1 | var184 << 15;
                                            var260 = (((var184 & 65534) >> 1 | var184 << 15) & 61440) >> 12;
                                            var186 = (char)(((var259 | var184 << 15) & 61440) >> 12 | ((var184 & 65534) >> 1 | var184 << 15) << 4);
                                            var70.setCharAt(var52, (char)(var260 | var185 << 4));
                                            ++var52;
                                            var1 = -750419120;
                                            continue block39;
                                        }
                                        case 2007407397: {
                                            var10002 = var70;
                                            if (var52 >= 72) {
                                                var1 = 1590738511;
                                                break block39;
                                            }
                                            var178 = var70.charAt(var52);
                                            var181 = (char)(((((((var178 & 61440) >> 12 | var178 << 4) - 72 & 65520) >> 4 | ((var178 & 61440) >> 12 | var178 << 4) - 72 << 12) & 57344) >> 13 | ((((var178 & 61440) >> 12 | var178 << 4) - 72 & 65520) >> 4 | ((var178 & 61440) >> 12 | var178 << 4) - 72 << 12) << 3) - 175);
                                            var70.setCharAt(var52, (char)(((((((var178 & 61440) >> 12 | var178 << 4) - 72 & 65520) >> 4 | ((var178 & 61440) >> 12 | var178 << 4) - 72 << 12) & 57344) >> 13 | ((((var178 & 61440) >> 12 | var178 << 4) - 72 & 65520) >> 4 | ((var178 & 61440) >> 12 | var178 << 4) - 72 << 12) << 3) - 175));
                                            ++var52;
                                            var1 = -330356813;
                                            continue block39;
                                        }
                                    }
                                    break;
                                }
                                switch ((var1 - 1263653061 - 1588361274 + 677890276 ^ 156556649) + 515951369 ^ 2051775467) {
                                    case -1989921395: {
                                        var10000.jc = var23.aud(var10002.toString());
                                        this.nh = false;
                                        this.sk = false;
                                        this.yo = 0;
                                        var10 = this.fdm;
                                        var30 = this.aql;
                                        Objects.requireNonNull(var30);
                                        var10.visible((Supplier<Object>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, ax(), ()Ljava/lang/Object;)((BooleanSetting)var30));
                                        this.addSettings(new Setting[]{this.hi, this.iv, this.iub, this.jk, this.lv, this.rcc, this.nue, this.aql, this.fdm, this.jc});
                                        return;
                                    }
                                }
                                var10000.aql = var23.aud(var10002.toString());
                                var10000 = this;
                                var10002 = new StringBuilder("\uff67\uff50\uff59\uff45\ufeb6\uff04\uff68\uff5c\ufeb6\uff59\ufeb7\uff5c\uff53\uff50\uff58");
                                for (var10001 = 0; var10001 < 15; ++var10001) {
                                    var111 = var10002.charAt(var10001);
                                    var112 = (char)(((((var111 & 65535) >> 0 | var111 << 16) ^ 75) + 100 ^ 243) + 224);
                                    var10002.setCharAt(var10001, (char)(((((var111 & 65535) >> 0 | var111 << 16) ^ 75) + 100 ^ 243) + 224));
                                }
                                var17 = new NumberSetting(var10002.toString(), 1.0, 100.0, 80.0, 1.0);
                                var44 = 0;
                                var70 = new StringBuilder("\ue0d6\u00dc\u20db\ua0da\uc0dc\u80d2\ue0dc\u80dc\ua0da\u60dd\u40dc\u20db\uc0dc\u80d2\u60dd\u80db\u20db\u40dc\u80d2\u40db\ua0db\u00dc\u00dc\u80d2\u80dc\u20db\uc0dc\ue0da\u20db\u40dc\u00dd\ua0da\u60db\u20db\u80d2\u20db\u80dd\ue0da\u20db\u20db\u00db\ue0dc\u80d2\u00dd\u80db\ua0db\ue0dc\u80d2\u40dd\ua0da\u00dc\u20dd\u20db");
                                break block46;
                            }
                            var1 = -487166155;
                            continue;
                        }
                        var1 = -89392788;
                        continue;
                    }
                    var1 = 633310724;
                    continue;
                }
                var1 = -928976931;
            }
            break;
        }
    }

    @Override
    public native void onEnable();

    @Override
    public void onDisable() {
        super.onDisable();
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     */
    @EventHandler
    public void gd(WorldTickEvent var1) {
        block137: {
            block135: {
                block136: {
                    block134: {
                        var12 = 48420672;
                        var2xxx = null;
                        if (this.hb > 0) {
                            --this.hb;
                            return;
                        }
                        var12 = 142542037;
                        block67: while (true) {
                            switch (var12 - 238747809 + 1124396970 + 1102383680 + 1654091460 - 512308418 - 1697173149) {
                                case -1654230993: {
                                    if (!this.sk) {
                                        var12 = -1075670657;
                                        continue block67;
                                    }
                                    if (this.mc.field_1724.field_7512 instanceof class_1707 && (var2xxx = (class_1707)this.mc.field_1724.field_7512).method_17388() == 3) {
                                        if (this.yo < 2) {
                                            this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, 15, 0, class_1713.field_7790, (class_1657)this.mc.field_1724);
                                            ++this.yo;
                                            this.hb = 5;
                                            return;
                                        }
                                        var12 = 368346039;
                                        break block134;
                                    } else {
                                        var12 = 1471093857;
                                        break block67;
                                    }
                                }
                                case -867897264: {
                                    if (!this.hn) {
                                        var12 = -1554374059;
                                        continue block67;
                                    }
                                    if (this.mc.field_1724.field_7512 instanceof class_1707 && (var2xxx = (class_1707)this.mc.field_1724.field_7512) != null) {
                                        var12 = 818552676;
                                        break block134;
                                    } else {
                                        var12 = -1827187982;
                                        break block67;
                                    }
                                }
                                default: {
                                    if (this.mc.field_1724.field_7512 instanceof class_1707 && (var2xxx = (class_1707)this.mc.field_1724.field_7512) != null) {
                                        var12 = 1075229164;
                                        break block134;
                                    } else {
                                        var12 = 86682792;
                                        break block67;
                                    }
                                }
                                case 356972077: {
                                    if (this.nyn >= this.iub.fzg()) {
                                        this.hn = true;
                                        this.nyn = 0;
                                        this.hb = 40;
                                        return;
                                    }
                                    var12 = 1994427298;
                                    continue block67;
                                }
                                case 808295544: {
                                    if (this.nh && !(this.mc.field_1724.field_7512 instanceof class_1707)) {
                                        this.nh = false;
                                        this.sk = false;
                                        this.yo = 0;
                                        this.hb = 40;
                                        return;
                                    }
                                    var12 = 1208093569;
                                    continue block67;
                                }
                                case 1575184771: {
                                    if (this.mc.field_1724 == null) {
                                        return;
                                    }
                                    var12 = -624347190;
                                    continue block67;
                                }
                            }
                            break;
                        }
                        switch ((var12 ^ 1460513918 ^ 2121416187 ^ 1032736873) + 46667132 ^ 182220530 ^ 1835721775) {
                            default: {
                                var15 = this.oy();
                                var10002 = new StringBuilder("\u301e\ub018\u001b");
                                for (var10001 = 0; var10001 < 3; ++var10001) {
                                    var65 = var10002.charAt(var10001);
                                    var66 = (char)((((var65 & 61440) >> 12 | var65 << 4) ^ 173) - 43 - 105 ^ 251);
                                    var10002.setCharAt(var10001, (char)((((var65 & 61440) >> 12 | var65 << 4) ^ 173) - 43 - 105 ^ 251));
                                }
                                if (var15.equals(var10002.toString())) {
                                    this.hb = 20;
                                    this.hn = false;
                                    return;
                                }
                                var12 = 1881097486;
                                while (true) {
                                    switch ((var12 ^ 880717009) - 1618574966 - 1349614586 - 785607469 - 1247397133 - 841046956) {
                                        case -1254037953: {
                                            var10000 = this.mc.method_1562();
                                            var34 = var15;
                                            var52 = new StringBuilder();
                                            var58 = 0;
                                            var68 = new StringBuilder("\u022c\u0234\u02c4\u02dc\u0234\u00a4");
                                            while (true) {
                                                if (var58 >= 6) {
                                                    var10000.method_45730(var52.append(var68.toString()).append(var34).toString());
                                                    this.hb = 20;
                                                    return;
                                                }
                                                var85 = (var68.charAt(var58) ^ 142) + 76 + 138;
                                                var10006 = (var85 & 32768) >> 15;
                                                var86 = (var85 & 32768) >> 15 | var85 << 1;
                                                var103 = (((var85 & 32768) >> 15 | var85 << 1) & 65520) >> 4;
                                                var87 = (char)(((var10006 | var85 << 1) & 65520) >> 4 | ((var85 & 32768) >> 15 | var85 << 1) << 12);
                                                var68.setCharAt(var58, (char)(var103 | var86 << 12));
                                                ++var58;
                                            }
                                        }
                                    }
                                    if (!this.rcc.kk().isEmpty()) {
                                        var11 = this.rcc.kk();
                                        var10 = var15;
                                        var15 = var10 + " " + var11;
                                    }
                                    var12 = 621068356;
                                }
                            }
                            case 563110356: {
                                this.hb = 5;
                                return;
                            }
                            case 1930760221: 
                        }
                        class_304.method_1420((class_3675.class_306)class_3675.class_307.field_1672.method_1447(1));
                        this.hb = 20;
                        return;
                    }
                    block71: while (true) {
                        switch ((var12 ^ 894706620 ^ 1291561828) - 1028268106 + 1046806928 + 542863870 + 800166136) {
                            case -1964958352: {
                                if (var2xxx.method_7611(15).method_7677().method_31574(class_1802.field_8581)) {
                                    this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, 15, 1, class_1713.field_7794, (class_1657)this.mc.field_1724);
                                    this.hb = 10;
                                    return;
                                }
                                var12 = -457373641;
                                continue block71;
                            }
                            case -1702003720: {
                                if (var2xxx.method_17388() == 6) {
                                    var19 = var2xxx.method_7611(47).method_7677();
                                    if (var19.method_31574(class_1802.field_8162)) {
                                        this.hb = 2;
                                        this.mc.field_1724.method_7346();
                                        return;
                                    }
                                    var21 = class_1792.class_9635.method_59528((class_1937)this.mc.field_1687);
                                    var23 = var19.method_7950(var21, (class_1657)this.mc.field_1724, (class_1836)class_1836.field_41070);
                                    var24 = var23.iterator();
                                    break block71;
                                }
                                var12 = 1619363481;
                                continue block71;
                            }
                            default: {
                                this.nh = true;
                                this.sk = false;
                                this.yo = 0;
                                this.hb = 5;
                                return;
                            }
                            case -607728650: {
                                if (this.aql.ax() && (var17 = this.as(var2xxx)) >= this.fdm.fzg()) {
                                    this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, 48, 0, class_1713.field_7790, (class_1657)this.mc.field_1724);
                                    this.sk = true;
                                    this.yo = 0;
                                    this.hb = 5;
                                    return;
                                }
                                var12 = -1713248414;
                                while (true) {
                                    switch (var12 + 553194977 - 2065622309 - 445570177 + 1381244840 ^ 2110904819 ^ 939613615) {
                                        case -1500793253: {
                                            var18 = true;
                                            var20 = 0;
                                            var22 = 0;
                                            block73: while (true) {
                                                var12 = 1126851020;
                                                block74: while (true) {
                                                    switch ((var12 - 1563457323 ^ 2053655692 ^ 1787601795 ^ 1706575176) - 932795449 + 42005179) {
                                                        case -1456315402: {
                                                            this.mc.field_1724.method_7346();
                                                            this.hb = 1200 * this.iv.fzg();
                                                            return;
                                                        }
                                                        case -1044438525: {
                                                            if (this.ax) {
                                                                this.ax = false;
                                                                this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, 53, 0, class_1713.field_7790, (class_1657)this.mc.field_1724);
                                                                this.hb = 20;
                                                                return;
                                                            }
                                                            var12 = 2001102749;
                                                            continue block74;
                                                        }
                                                        case -62167294: {
                                                            if (var18) {
                                                                this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, 50, 1, class_1713.field_7795, (class_1657)this.mc.field_1724);
                                                                this.ax = true;
                                                                ++this.nyn;
                                                                if (this.nyn >= this.iub.fzg()) {
                                                                    this.mc.field_1724.method_7346();
                                                                    this.hb = 40;
                                                                    return;
                                                                }
                                                                var12 = 1544340664;
                                                                continue block74;
                                                            }
                                                            var12 = -524574479;
                                                            continue block74;
                                                        }
                                                        case 976287927: {
                                                            this.ax = false;
                                                            if (this.nyn != 0) {
                                                                this.nyn = 0;
                                                                this.hn = true;
                                                                this.hb = 40;
                                                                return;
                                                            }
                                                            var12 = 138864222;
                                                            continue block74;
                                                        }
                                                        case 1061750938: {
                                                            if (!this.mc.field_1724.field_7512.method_7611(var22).method_7677().method_7960()) {
                                                                var18 = false;
                                                                break;
                                                            }
                                                            ** GOTO lbl214
                                                        }
                                                        case 1234725682: {
                                                            if (var20 != 45) {
                                                                var18 = false;
                                                            }
                                                            var12 = -1586505230;
                                                            continue block74;
                                                        }
                                                        case 1449690700: {
                                                            this.hb = this.jk.fzg() * 20;
                                                            return;
                                                        }
                                                        case 1535958888: {
                                                            if (var22 >= 45) break;
                                                            if (!this.mc.field_1724.field_7512.method_7611(var22).method_7677().method_31574(this.hi.lpw())) {
                                                                var12 = 1584281482;
                                                                continue block74;
                                                            }
                                                            ++var20;
                                                            ** GOTO lbl214
                                                        }
                                                        default: {
                                                            ++var22;
                                                            continue block73;
                                                        }
                                                    }
                                                    var12 = 1763499554;
                                                    continue;
lbl214:
                                                    // 2 sources

                                                    var12 = 909398613;
                                                }
                                                break;
                                            }
                                        }
                                    }
                                    if (this.mc.field_1724.field_7512.method_7611(45).method_7677().method_31574(class_1802.field_8107)) {
                                        this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, 45, 0, class_1713.field_7790, (class_1657)this.mc.field_1724);
                                        this.hb = 20;
                                        return;
                                    }
                                    var12 = 96189988;
                                }
                            }
                            case 1611050583: {
                                return;
                            }
                            case -396192130: {
                                if (var2xxx.method_17388() == 3) {
                                    this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, 15, 1, class_1713.field_7794, (class_1657)this.mc.field_1724);
                                    this.su = true;
                                    this.hb = 10;
                                }
                                var12 = 2003911363;
                                continue block71;
                            }
                            case -298162901: {
                                if (!this.mc.field_1724.field_7512.method_7611(48).method_7677().method_31574(class_1802.field_8695)) {
                                    this.mc.field_1724.method_7346();
                                    this.hb = 20;
                                    return;
                                }
                                var12 = -214864030;
                                continue block71;
                            }
                            case 1783755389: {
                                if (var2xxx.method_17388() == 4) {
                                    var16 = InventoryUtil.kv(class_1802.field_8162);
                                    if (var16 > 0) {
                                        if (this.su && var16 == 36) {
                                            this.su = false;
                                            this.mc.field_1724.method_7346();
                                            return;
                                        }
                                        var12 = -1232098569;
                                        break block135;
                                    } else {
                                        var12 = 1729555446;
                                    }
                                    break block135;
                                }
                                var12 = -292210022;
                                continue block71;
                            }
                        }
                        break;
                    }
                    block75: while (true) {
                        var12 = 374027643;
                        block76: while (true) {
                            switch ((var12 + 1564847077 ^ 284261798) - 20247946 + 1232272417 + 365952999 ^ 141623816) {
                                case -920739508: {
                                    if (var24.hasNext()) {
                                        var27 = (class_2561)var24.next();
                                        var30 = var27.toString();
                                        var60 = new StringBuilder("\u08bc\u0cfc\u0d7c\u0d9c\u031c\u08bc\u0cfc\u0cdc\u0bbc\u0e3c\u031c\u091c\u0bbc\u0d5c\u031c\u083c\u0d9c\u0bbc\u0cbc");
                                        for (var53 = 0; var53 < 19; ++var53) {
                                            var71 = var60.charAt(var53);
                                            var97 = (var71 & 65528) >> 3;
                                            var72 = (var71 & 65528) >> 3 | var71 << 13;
                                            var98 = (((var71 & 65528) >> 3 | var71 << 13) & 32768) >> 15;
                                            var71 = (((var97 | var71 << 13) & 32768) >> 15 | ((var71 & 65528) >> 3 | var71 << 13) << 1) + 57;
                                            var97 = ((var98 | var72 << 1) + 57 & 65535) >> 0;
                                            var74 = ((var98 | var72 << 1) + 57 & 65535) >> 0 | var71 << 16;
                                            var100 = ((((var98 | var72 << 1) + 57 & 65535) >> 0 | var71 << 16) & 65528) >> 3;
                                            var75 = (char)(((var97 | var71 << 16) & 65528) >> 3 | (((var98 | var72 << 1) + 57 & 65535) >> 0 | var71 << 16) << 13);
                                            var60.setCharAt(var53, (char)(var100 | var74 << 13));
                                        }
                                        if (!var30.contains(var60.toString())) continue block75;
                                        var50 = var33 = var27.method_10866().toString();
                                        var53 = 0;
                                        var60 = new StringBuilder("\u9003\u5402\u5802\ua403\u6802");
                                        break block76;
                                    }
                                    var12 = -1379553166;
                                    continue block76;
                                }
                                default: {
                                    var25 = 0;
                                    break block136;
                                }
                            }
                            break;
                        }
                        block78: while (true) {
                            var12 = -458227906;
                            while (true) {
                                block138: {
                                    switch (((var12 - 1413834295 ^ 1065308841) - 2045822817 ^ 1537821867) - 1282771968 - 1754476554) {
                                        case -1182561060: {
                                            var56 = var60;
                                            if (var53 < 5) {
                                                var80 = var60.charAt(var53);
                                                var101 = (var80 & 65408) >> 7;
                                                var81 = (var80 & 65408) >> 7 | var80 << 9;
                                                var102 = (((var80 & 65408) >> 7 | var80 << 9) & 65528) >> 3;
                                                var80 = (char)(((((var101 | var80 << 9) & 65528) >> 3 | ((var80 & 65408) >> 7 | var80 << 9) << 13) ^ 172) - 85 + 132);
                                                var60.setCharAt(var53, (char)(((var102 | var81 << 13) ^ 172) - 85 + 132));
                                                ++var53;
                                                continue block78;
                                            }
                                            var12 = 1746492824;
                                            break;
                                        }
                                        default: {
                                            var56 = var60;
                                            if (var53 >= 5) ** GOTO lbl306
                                            var60.setCharAt(var53, (char)((var60.charAt(var53) + 85 ^ 238) - 68 + 133 - 45));
                                            ++var53;
                                            break block138;
lbl306:
                                            // 1 sources

                                            var12 = 829830946;
                                        }
                                    }
                                    switch (var12 - 1812479006 - 536889022 - 1279343163 + 467467596 + 1151609840 ^ 147057498) {
                                        case -1318172643: {
                                            if (var50.contains(var56.toString())) ** break;
                                            continue block75;
                                            break block75;
                                        }
                                        default: {
                                            if (var50.contains(var56.toString())) break block75;
                                            var50 = var30;
                                            var53 = 0;
                                            var60 = new StringBuilder("8ef9j");
                                        }
                                    }
                                }
                                var12 = 561436453;
                            }
                            break;
                        }
                        break;
                    }
                    this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, 47, 1, class_1713.field_7794, (class_1657)this.mc.field_1724);
                    this.hb = 5;
                    return;
                }
                block80: while (true) {
                    var12 = 2087333143;
                    while (true) {
                        switch ((var12 - 476977994 - 1174408657 + 285933439 ^ 997298506) + 1248452699 ^ 528930623) {
                            default: {
                                this.hb = 40;
                                this.mc.field_1724.method_7346();
                                return;
                            }
                            case 1164354995: 
                        }
                        if (var25 < 44) {
                            var26 = var2xxx.method_7611(var25).method_7677();
                            if (!var26.method_31574(this.zt())) {
                                var12 = -1001472162;
                                break;
                            }
                            var12 = -873480797;
                            break;
                        }
                        var12 = -1312067360;
                        ** break;
lbl342:
                        // 1 sources

                    }
                    block82: while (true) {
                        switch ((var12 - 415836083 + 761070993 ^ 260706223) - 1234942398 - 1141826380 + 1994223037) {
                            case -1063558330: {
                                ++var25;
                                continue block80;
                            }
                            default: {
                                if (MathUtil.dns(this.nue.kk()) > 0.0 && !this.ckz(var26)) {
                                    var12 = -1001472162;
                                    continue block82;
                                }
                                var12 = 878780462;
                                continue block82;
                            }
                            case 816955990: 
                        }
                        break;
                    }
                    break;
                }
                this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, var25, 1, class_1713.field_7794, (class_1657)this.mc.field_1724);
                this.hb = 10;
                return;
            }
            block83: while (true) {
                switch ((var12 ^ 1214463836 ^ 1391877606) + 1438559124 - 1197524481 + 70844005 - 1015764712) {
                    default: {
                        var4 = this.zt();
                        var5 = this.mc.field_1724.field_7512.field_7763;
                        var6 = new ArrayList<Integer>();
                        var7 = class_1799.field_8037;
                        var8 = 36;
                        var12 = -224584844;
                        while (true) {
                            block55 : switch (((var12 ^ 222791734) + 1092596750 ^ 444248625 ^ 1694739653 ^ 681405785) - 2112100422) {
                                case -2055879047: {
                                    this.hn = false;
                                    this.hb = 20;
                                    var12 = 1729555446;
                                    continue block83;
                                }
                                default: {
                                    if (var8 >= 72) {
                                        var12 = 1966448220;
                                        break;
                                    }
                                    var32 = (class_1799)this.mc.field_1724.field_7512.method_7602().get(var8);
                                    var12 = !var32.method_7960() ? (var32.method_7909() != var4 ? -1130697483 : 415218990) : -1130697483;
                                    block85: while (true) {
                                        switch ((var12 ^ 928576888) - 1409510153 - 1292327990 + 599272068 - 1254482308 ^ 2075928059) {
                                            case -1206534475: {
                                                ++var8;
                                                var12 = -224584844;
                                                break block55;
                                            }
                                            default: {
                                                if (class_1799.method_31577((class_1799)var7, (class_1799)var32)) {
                                                    var6.add(var8);
                                                }
                                                var12 = -1130697483;
                                                continue block85;
                                            }
                                            case 477294572: 
                                        }
                                        if (var7.method_7960()) {
                                            var7 = var32;
                                            var6.add(var8);
                                            var12 = -1130697483;
                                            continue;
                                        }
                                        var12 = 1430318827;
                                    }
                                }
                                case -1286252506: {
                                    var29 = var6.iterator();
                                    while (var29.hasNext()) {
                                        var31 = (Integer)var29.next();
                                        this.mc.field_1761.method_2906(var5, var31, 1, class_1713.field_7794, (class_1657)this.mc.field_1724);
                                        this.hb = this.lv.fzg();
                                        if (this.lv.fzg() == 0) continue;
                                        return;
                                    }
                                    break block137;
                                }
                                case 1888592271: {
                                    if (!var6.isEmpty()) {
                                        if (this.jc.ax() && var6.size() > 1) {
                                            var8 = (Integer)var6.get(0);
                                            this.mc.field_1761.method_2906(var5, var8, 0, class_1713.field_7790, (class_1657)this.mc.field_1724);
                                            var9 = 1;
                                            break block83;
                                        }
                                        var12 = 687523717;
                                        break;
                                    }
                                    var12 = 517632306;
                                    break;
                                }
                            }
                        }
                    }
                    case 1401886300: {
                        this.mc.field_1724.method_7346();
                        this.hb = 10;
                        return;
                    }
                }
                break;
            }
            block87: while (true) {
                var12 = 705380631;
                block88: while (true) {
                    switch (var12 - 480622017 + 65563094 + 403872130 - 1391160889 ^ 241348284 ^ 365674418) {
                        default: {
                            this.mc.field_1761.method_2906(var5, var8, 0, class_1713.field_7790, (class_1657)this.mc.field_1724);
                            this.mc.field_1761.method_2906(var5, var8, 0, class_1713.field_7794, (class_1657)this.mc.field_1724);
                            break block87;
                        }
                        case -841207429: {
                            if (var9 < var6.size()) {
                                this.mc.field_1761.method_2906(var5, ((Integer)var6.get(var9)).intValue(), 0, class_1713.field_7794, (class_1657)this.mc.field_1724);
                                ++var9;
                                continue block87;
                            }
                            var12 = 171314238;
                            continue block88;
                        }
                    }
                    break;
                }
                break;
            }
        }
        this.hb = 20;
    }

    public int as(class_1707 var1) {
        int var8;
        int var9 = -1450832885;
        class_1799 var2 = var1.method_7611(49).method_7677();
        if (var2.method_31574(class_1802.field_8162)) {
            return -1;
        }
        class_1792.class_9635 var3 = class_1792.class_9635.method_59528((class_1937)this.mc.field_1687);
        List var4 = var2.method_7950(var3, (class_1657)this.mc.field_1724, (class_1836)class_1836.field_41070);
        Iterator var5 = var4.iterator();
        block3: while (true) {
            var9 = 1329608429;
            while (true) {
                switch ((var9 - 693916877 + 749455249 - 1792226752 ^ 0x5D8FDBC3) - 1988966773 - 1506231131) {
                    default: {
                        return -1;
                    }
                    case -371250334: 
                }
                if (var5.hasNext()) {
                    class_2561 var6 = (class_2561)var5.next();
                    String var7 = this.ptv(var6.getString());
                    var8 = this.tb(var7);
                    if (var8 < 0) continue block3;
                    break block3;
                }
                var9 = -1641370799;
            }
            break;
        }
        return var8;
    }

    /*
     * Enabled aggressive block sorting
     */
    public String ptv(String var1) {
        int var2 = 199230952;
        if (var1 == null) {
            return "";
        }
        String var10000 = var1;
        int var10001 = 0;
        StringBuilder var10002 = new StringBuilder("\uc029\uc016\f\u400b\u400e\u4018\u400b\u8019\uc01a\u400b\uc01b\u801c\u4017");
        block6: while (true) {
            var2 = -396929809;
            while (true) {
                block12: {
                    StringBuilder var5;
                    switch ((var2 - 1156242608 - 820349235 + 85880489 + 812615256 ^ 0x2C130E97) + 2004538305) {
                        case -1750639600: {
                            var5 = var10002;
                            if (var10001 < 18) {
                                int var16 = var10002.charAt(var10001) ^ 0x8F;
                                int var30 = (var16 & 0xFFF8) >> 3;
                                int var17 = ((var16 & 0xFFF8) >> 3 | var16 << 13) - 143 ^ 0x9B;
                                int var31 = ((((var16 & 0xFFF8) >> 3 | var16 << 13) - 143 ^ 0x9B) & 0xFFFE) >> 1;
                                char var18 = (char)((((var30 | var16 << 13) - 143 ^ 0x9B) & 0xFFFE) >> 1 | (((var16 & 0xFFF8) >> 3 | var16 << 13) - 143 ^ 0x9B) << 15);
                                var10002.setCharAt(var10001, (char)(var31 | var17 << 15));
                                ++var10001;
                                break block12;
                            } else {
                                var2 = -980786793;
                                break;
                            }
                        }
                        default: {
                            var5 = var10002;
                            if (var10001 < 13) {
                                char var8 = var10002.charAt(var10001);
                                char var13 = (char)((((((((((var8 & 0xF000) >> 12 | var8 << 4) & 0xE000) >> 13 | ((var8 & 0xF000) >> 12 | var8 << 4) << 3) & 0xE000) >> 13 | ((((var8 & 0xF000) >> 12 | var8 << 4) & 0xE000) >> 13 | ((var8 & 0xF000) >> 12 | var8 << 4) << 3) << 3) & 0xFFFC) >> 2 | ((((((var8 & 0xF000) >> 12 | var8 << 4) & 0xE000) >> 13 | ((var8 & 0xF000) >> 12 | var8 << 4) << 3) & 0xE000) >> 13 | ((((var8 & 0xF000) >> 12 | var8 << 4) & 0xE000) >> 13 | ((var8 & 0xF000) >> 12 | var8 << 4) << 3) << 3) << 14) & 0xFFC0) >> 6 | ((((((((var8 & 0xF000) >> 12 | var8 << 4) & 0xE000) >> 13 | ((var8 & 0xF000) >> 12 | var8 << 4) << 3) & 0xE000) >> 13 | ((((var8 & 0xF000) >> 12 | var8 << 4) & 0xE000) >> 13 | ((var8 & 0xF000) >> 12 | var8 << 4) << 3) << 3) & 0xFFFC) >> 2 | ((((((var8 & 0xF000) >> 12 | var8 << 4) & 0xE000) >> 13 | ((var8 & 0xF000) >> 12 | var8 << 4) << 3) & 0xE000) >> 13 | ((((var8 & 0xF000) >> 12 | var8 << 4) & 0xE000) >> 13 | ((var8 & 0xF000) >> 12 | var8 << 4) << 3) << 3) << 14) << 10);
                                var10002.setCharAt(var10001, (char)((((((((((var8 & 0xF000) >> 12 | var8 << 4) & 0xE000) >> 13 | ((var8 & 0xF000) >> 12 | var8 << 4) << 3) & 0xE000) >> 13 | ((((var8 & 0xF000) >> 12 | var8 << 4) & 0xE000) >> 13 | ((var8 & 0xF000) >> 12 | var8 << 4) << 3) << 3) & 0xFFFC) >> 2 | ((((((var8 & 0xF000) >> 12 | var8 << 4) & 0xE000) >> 13 | ((var8 & 0xF000) >> 12 | var8 << 4) << 3) & 0xE000) >> 13 | ((((var8 & 0xF000) >> 12 | var8 << 4) & 0xE000) >> 13 | ((var8 & 0xF000) >> 12 | var8 << 4) << 3) << 3) << 14) & 0xFFC0) >> 6 | ((((((((var8 & 0xF000) >> 12 | var8 << 4) & 0xE000) >> 13 | ((var8 & 0xF000) >> 12 | var8 << 4) << 3) & 0xE000) >> 13 | ((((var8 & 0xF000) >> 12 | var8 << 4) & 0xE000) >> 13 | ((var8 & 0xF000) >> 12 | var8 << 4) << 3) << 3) & 0xFFFC) >> 2 | ((((((var8 & 0xF000) >> 12 | var8 << 4) & 0xE000) >> 13 | ((var8 & 0xF000) >> 12 | var8 << 4) << 3) & 0xE000) >> 13 | ((((var8 & 0xF000) >> 12 | var8 << 4) & 0xE000) >> 13 | ((var8 & 0xF000) >> 12 | var8 << 4) << 3) << 3) << 14) << 10));
                                ++var10001;
                                continue block6;
                            }
                            var2 = -316219987;
                        }
                    }
                    switch (var2 + 850611343 + 698837217 - 1138611310 - 408853674 - 585560926 - 1528326110) {
                        default: {
                            return var10000.replaceAll(var5.toString(), "");
                        }
                        case 1866843849: 
                    }
                    var10000 = var10000.replaceAll(var5.toString(), "");
                    var10001 = 0;
                    var10002 = new StringBuilder("\u051f\u088f\u0cdf\u0cdf\u05cf\u0caf\u056f\u0cdf\u0a0f\u0b4f\u07cf\u0a0f\u07bf\u066f\u0a0f\u062f\u08ff\u050f");
                }
                var2 = 1283585978;
            }
            break;
        }
    }

    public int tb(String var1) {
        int var5 = 954557662;
        if (var1 == null) {
            return -1;
        }
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("(\\d+)%");
        Pattern var2 = Pattern.compile("(\\d+)%");
        Matcher var3 = var2.matcher(var1);
        if (var3.find()) {
            try {
                var5 = -1279770276;
            }
            catch (NumberFormatException var7) {
                return -1;
            }
        } else {
            var5 = -173917672;
        }
        switch ((var5 + 466638575 + 1180954329 + 461649510 ^ 0x5CEDAB04 ^ 0x26FBA920) + 583921530) {
            case 739943388: {
                return -1;
            }
        }
        try {
            return Integer.parseInt(var3.group(1));
        }
        catch (NumberFormatException var6) {
            return -1;
        }
    }

    public boolean ckz(class_1799 var1) {
        Matcher var7;
        int var14 = -527690317;
        class_1792.class_9635 var2 = class_1792.class_9635.method_59528((class_1937)this.mc.field_1687);
        List var3 = var1.method_7950(var2, (class_1657)this.mc.field_1724, (class_1836)class_1836.field_41070);
        Iterator var4 = var3.iterator();
        block3: while (true) {
            var14 = 92702352;
            block4: while (true) {
                switch (var14 + 393705963 + 832778940 + 1761424202 - 1248809197 + 431422479 + 181606862) {
                    default: {
                        if (var4.hasNext()) {
                            class_2561 var5;
                            String var6;
                            if (!(var7 = lbz.matcher(var6 = this.ptv((var5 = (class_2561)var4.next()).getString()))).find()) continue block3;
                            break block3;
                        }
                        var14 = 1162995382;
                        continue block4;
                    }
                    case -779842665: {
                        return true;
                    }
                }
                break;
            }
            break;
        }
        double var8 = MathUtil.dns(var7.group(1));
        double var10 = MathUtil.dns(var7.group(2));
        double var12 = var10 - var8;
        return var12 >= MathUtil.dns(this.nue.kk());
    }

    public class_1792 zt() {
        return this.hi.lpw();
    }

    public String oy() {
        class_1792 var1 = this.zt();
        if (!var1.equals(class_1802.field_8606)) {
            return var1.method_63680().getString();
        }
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("Bones");
        return "Bones";
    }

    public static native void guard();

    static {
        Loader.init(AutoSpawnerSell.class);
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("([\\d.,]+[KkMmBb]?)/([\\d.,]+[KkMmBb]?)\\s*Delivered");
        lbz = Pattern.compile("([\\d.,]+[KkMmBb]?)/([\\d.,]+[KkMmBb]?)\\s*Delivered");
    }
}

