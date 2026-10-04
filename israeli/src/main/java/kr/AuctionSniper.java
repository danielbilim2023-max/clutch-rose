/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  net.minecraft.class_1657
 *  net.minecraft.class_1703
 *  net.minecraft.class_1707
 *  net.minecraft.class_1713
 *  net.minecraft.class_1792
 *  net.minecraft.class_1792$class_9635
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_1836
 *  net.minecraft.class_1935
 *  net.minecraft.class_2561
 *  net.minecraft.class_634
 *  net.minecraft.class_746
 */
package kr;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.krypton.nativ.Loader;
import java.io.IOException;
import java.io.PrintStream;
import java.lang.invoke.LambdaMetafactory;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;
import java.util.regex.Pattern;
import kr.BooleanSetting;
import kr.DiscordWebhook;
import kr.EnumSetting;
import kr.EventHandler;
import kr.InventoryUtil;
import kr.ItemSetting;
import kr.MathUtil;
import kr.Module;
import kr.ModuleCategory;
import kr.MultiSelectSetting;
import kr.NumberSetting;
import kr.PriceMode;
import kr.SelectOption;
import kr.Setting;
import kr.StringSetting;
import kr.WorldTickEvent;
import net.minecraft.class_1657;
import net.minecraft.class_1703;
import net.minecraft.class_1707;
import net.minecraft.class_1713;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1836;
import net.minecraft.class_1935;
import net.minecraft.class_2561;
import net.minecraft.class_634;
import net.minecraft.class_746;

public class AuctionSniper
extends Module {
    public ItemSetting sio;
    public MultiSelectSetting lfv;
    public MultiSelectSetting rlh;
    public StringSetting feh;
    public BooleanSetting vv;
    public EnumSetting jb;
    public StringSetting jtw;
    public NumberSetting nqs;
    public NumberSetting yz;
    public NumberSetting cwu;
    public BooleanSetting lfc;
    public BooleanSetting xal;
    public StringSetting nv;
    public StringSetting tq;
    public HttpClient qu;
    public Gson osk;
    public Map daz;
    public int hb;
    public boolean tul;
    public long tj;
    public boolean kgi;
    public boolean rhg;
    public boolean zu;
    public boolean gr;
    public boolean cde;
    public int gc;
    public int sfa;
    public String msu;
    public boolean lkd;
    public class_1792 chy;
    public double qz;
    public String zxs;
    public int sn;
    public Map nzf;

    /*
     * Unable to fully structure code
     */
    public AuctionSniper() {
        super("", "", -1, ModuleCategory.DONUT);
        var1 = 2091253275;
        var10002 = new StringBuilder("mqO~uKH\u008a\u001fHuzA|");
        for (var10001 = 0; var10001 < 14; ++var10001) {
            var91 = (var10002.charAt(var10001) ^ 211 ^ 5) + 43;
            var92 = (char)(((var91 & 0) >> 16 | var91 << 0) ^ 167);
            var10002.setCharAt(var10001, (char)(((var91 & 0) >> 16 | var91 << 0) ^ 167));
        }
        var9 = var10002.toString();
        var94 = new StringBuilder("\u00e7\u0142\u00cd\u0144\u00d9\u0147\u0094\u00cd\u0148\u00d9\u00d1\u0147\u0094\u0143\u0142\u0094\u00d5\u0149\u00d7\u0148\u00cd\u0143\u0142\u0094\u00cc\u0143\u0149\u0147\u00d9\u0094\u00ca\u0143\u0146\u0094\u00d7\u00cc\u00d9\u00d5\u0144");
        for (var47 = 0; var47 < 39; ++var47) {
            var94.setCharAt(var47, (char)((var94.charAt(var47) - 25 - 113 ^ 56) - 238 + 220));
        }
        this.name = var9;
        this.description = var94.toString();
        var10002 = new StringBuilder("\u6144\uc149\u2149\u0148\u2149\uc149\ue146\u015e\u2145\u8148\ua146\ua149");
        for (var10001 = 0; var10001 < 12; ++var10001) {
            var97 = (var10002.charAt(var10001) ^ 81) - 234 + 79 ^ 112;
            var98 = (char)((var97 & 57344) >> 13 | var97 << 3);
            var10002.setCharAt(var10001, (char)((var97 & 57344) >> 13 | var97 << 3));
        }
        this.sio = new ItemSetting(var10002.toString(), class_1802.field_8162);
        var10002 = new StringBuilder(";dY^Wdjc[dji");
        for (var10001 = 0; var10001 < 12; ++var10001) {
            var101 = var10002.charAt(var10001) - 123;
            var104 = (char)(((((((var101 & 49152) >> 14 | var101 << 2) & 65504) >> 5 | ((var101 & 49152) >> 14 | var101 << 2) << 11) & 57344) >> 13 | ((((var101 & 49152) >> 14 | var101 << 2) & 65504) >> 5 | ((var101 & 49152) >> 14 | var101 << 2) << 11) << 3) + 133);
            var10002.setCharAt(var10001, (char)(((((((var101 & 49152) >> 14 | var101 << 2) & 65504) >> 5 | ((var101 & 49152) >> 14 | var101 << 2) << 11) & 57344) >> 13 | ((((var101 & 49152) >> 14 | var101 << 2) & 65504) >> 5 | ((var101 & 49152) >> 14 | var101 << 2) << 11) << 3) + 133));
        }
        this.lfv = new MultiSelectSetting(var10002.toString());
        var10002 = new StringBuilder("\u07bf\uafbf\u83bf\u8bbf\uabbf\uafbf\ua3bf\ucbbf\ucfbf");
        for (var10001 = 0; var10001 < 9; ++var10001) {
            var107 = ((var10002.charAt(var10001) ^ 190) + 90 ^ 83) + 249;
            var108 = (char)((var107 & 64512) >> 10 | var107 << 6);
            var10002.setCharAt(var10001, (char)((var107 & 64512) >> 10 | var107 << 6));
        }
        var16 = new MultiSelectSetting(var10002.toString());
        var94 = new StringBuilder("\u12f2\u1582\u14d2\u1422\u14b2\u1582\u15e2\u1472\u14f2\u1582\u15e2\u15d2\u10a2\u15e2\u1592\u10a2\u14b2\u1502\u1592\u1432\u14e2\u10a2\u1022\u14f2\u1182\u1412\u1182\u10a2\u14d2\u15f2\u15c2\u15d2\u14f2\u15d2\u1032");
        for (var55 = 0; var55 < 35; ++var55) {
            var186 = var94.charAt(var55) - 130 + 133 ^ 133;
            var187 = (char)(((var186 & 65520) >> 4 | var186 << 12) - 226);
            var94.setCharAt(var55, (char)(((var186 & 65520) >> 4 | var186 << 12) - 226));
        }
        this.rlh = var16.rf(var94.toString());
        var10002 = new StringBuilder("7\u0151\u0018\"\u001c");
        for (var10001 = 0; var10001 < 5; ++var10001) {
            var10002.setCharAt(var10001, (char)((var10002.charAt(var10001) + 72 ^ 67 ^ 129 ^ 94) - 147));
        }
        var19 = var10002.toString();
        var94 = new StringBuilder("\u0015\u0245");
        for (var59 = 0; var59 < 2; ++var59) {
            var190 = (var94.charAt(var59) ^ 142) + 226 - 12 ^ 249;
            var191 = (char)((var190 & 65528) >> 3 | var190 << 13);
            var94.setCharAt(var59, (char)((var190 & 65528) >> 3 | var190 << 13));
        }
        this.feh = new StringSetting(var19, var94.toString());
        var10000 = this;
        var10002 = new StringBuilder("\u00db\u00ff\u00f3\u00ed\u00f5\u00aa\u00cc\u00ff\u0103");
        for (var10001 = 0; var10001 < 9; ++var10001) {
            var10002.setCharAt(var10001, (char)(var10002.charAt(var10001) + 8 - 235 - 72 + 57 + 104));
        }
        var22 = new BooleanSetting(var10002.toString(), false);
        var63 = 0;
        var94 = new StringBuilder("V\u804c\u8046\u8044\u8052F\u804c\u8045/]\u804fP\u8044E\u8031/F\u804eP\u8051/N\u8044E/F\u804c\u804d\u804f\u8050\u8050\u804cPM/P\u804fE/E\u804f/\u8044\u8045\u804c/c\u8062\u805bc/V\u8062\u8055\u8061");
        block21: while (true) {
            var1 = -1578048943;
            while (true) {
                block39: {
                    switch ((var1 + 1838149013 ^ 1168731887 ^ 2050267754) + 45050089 - 1857991104 - 1053780086) {
                        default: {
                            var10002 = var94;
                            if (var63 < 55) {
                                var247 = var94.charAt(var63) + 67;
                                var248 = (char)(((var247 & 32768) >> 15 | var247 << 1) + 42 - 247 ^ 55);
                                var94.setCharAt(var63, (char)(((var247 & 32768) >> 15 | var247 << 1) + 42 - 247 ^ 55));
                                ++var63;
                                continue block21;
                            }
                            var1 = 217043731;
                            break;
                        }
                        case 1935029817: {
                            var10002 = var94;
                            if (var63 >= 39) ** GOTO lbl89
                            var194 = var94.charAt(var63) - 130;
                            var295 = (var194 & 65528) >> 3;
                            var195 = (var194 & 65528) >> 3 | var194 << 13;
                            var296 = (((var194 & 65528) >> 3 | var194 << 13) & 32768) >> 15;
                            var196 = (char)(((((var295 | var194 << 13) & 32768) >> 15 | ((var194 & 65528) >> 3 | var194 << 13) << 1) ^ 47) - 209);
                            var94.setCharAt(var63, (char)(((var296 | var195 << 1) ^ 47) - 209));
                            ++var63;
                            break block39;
lbl89:
                            // 1 sources

                            var1 = 142531614;
                        }
                    }
                    switch (((var1 ^ 839698971) + 1139792250 - 2035541141 ^ 1344312813 ^ 760972273) + 1453878569) {
                        default: {
                            var10000.vv = var22.aud(var10002.toString());
                            var10002 = new StringBuilder("\u1428\u1538\u1560\u1568");
                            for (var10001 = 0; var10001 < 4; ++var10001) {
                                var141 = var10002.charAt(var10001);
                                var144 = (char)((((((((var141 & 65504) >> 5 | var141 << 11) ^ 181) & 65504) >> 5 | (((var141 & 65504) >> 5 | var141 << 11) ^ 181) << 11) & 65024) >> 9 | (((((var141 & 65504) >> 5 | var141 << 11) ^ 181) & 65504) >> 5 | (((var141 & 65504) >> 5 | var141 << 11) ^ 181) << 11) << 7) ^ 28);
                                var10002.setCharAt(var10001, (char)((((((((var141 & 65504) >> 5 | var141 << 11) ^ 181) & 65504) >> 5 | (((var141 & 65504) >> 5 | var141 << 11) ^ 181) << 11) & 65024) >> 9 | (((((var141 & 65504) >> 5 | var141 << 11) ^ 181) & 65504) >> 5 | (((var141 & 65504) >> 5 | var141 << 11) ^ 181) << 11) << 7) ^ 28));
                            }
                            var33 = new EnumSetting<PriceMode>(var10002.toString(), PriceMode.anf, PriceMode.class);
                            var94 = new StringBuilder("\u56a3\u56ad\ud6b3\u56b7\u56ad\ud6b2\ud68c\u56b1\u56b6\ud68c\ud6af\u56ad\u56b6\ud6b6\u56af\ud6b5\ud68c\ud6ad\u56b7\ud6b6\ud68c\u56ad\ud6b4\u56b1\ud68c\ud6ae\u56b4\u56af\u56b6\ud6b3\ud6b6\ud68c\ud6b5\u56af\u56b5\u56b7\u56b1\ud6b5\u56af\ud68c\u56ad\u56b7\u56ae\ud6b6\u56b1\u56b4\ud6b3\ud68c\u56b0\u56b7\u56b1\ud68c\u56b4\ud6b4\u56af\ud6b3\u56af\ud6ae\ud68c\u56ad\ud6b2\ud6b2\ud68c\ud6b6\ud6b0\u56af\ud68c\ud6b6\u56b1\u56b3\u56af");
                            for (var76 = 0; var76 < 71; ++var76) {
                                var217 = var94.charAt(var76);
                                var220 = (char)(((((((var217 & 64512) >> 10 | var217 << 6) & 61440) >> 12 | ((var217 & 64512) >> 10 | var217 << 6) << 4) + 166 & 65024) >> 9 | ((((var217 & 64512) >> 10 | var217 << 6) & 61440) >> 12 | ((var217 & 64512) >> 10 | var217 << 6) << 4) + 166 << 7) + 6);
                                var94.setCharAt(var76, (char)(((((((var217 & 64512) >> 10 | var217 << 6) & 61440) >> 12 | ((var217 & 64512) >> 10 | var217 << 6) << 4) + 166 & 65024) >> 9 | ((((var217 & 64512) >> 10 | var217 << 6) & 61440) >> 12 | ((var217 & 64512) >> 10 | var217 << 6) << 4) + 166 << 7) + 6));
                            }
                            this.jb = var33.nx(var94.toString());
                            var10000 = this;
                            var10002 = new StringBuilder("\u603c\ue024\u6028\ue00c\u6039\u602e\u6020");
                            for (var10001 = 0; var10001 < 7; ++var10001) {
                                var149 = var10002.charAt(var10001);
                                var276 = (var149 & 57344) >> 13;
                                var150 = ((var149 & 57344) >> 13 | var149 << 3) ^ 231;
                                var277 = ((((var149 & 57344) >> 13 | var149 << 3) ^ 231) & 65504) >> 5;
                                var151 = (((var276 | var149 << 3) ^ 231) & 65504) >> 5 | (((var149 & 57344) >> 13 | var149 << 3) ^ 231) << 11;
                                var276 = ((var277 | var150 << 11) & 65520) >> 4;
                                var152 = ((var277 | var150 << 11) & 65520) >> 4 | var151 << 12;
                                var279 = ((((var277 | var150 << 11) & 65520) >> 4 | var151 << 12) & 65024) >> 9;
                                var153 = (char)(((var276 | var151 << 12) & 65024) >> 9 | (((var277 | var150 << 11) & 65520) >> 4 | var151 << 12) << 7);
                                var10002.setCharAt(var10001, (char)(var279 | var152 << 7));
                            }
                            var30 = new StringSetting(var10002.toString(), "");
                            var73 = 0;
                            var94 = new StringBuilder("\uff6a\uff9c\uff96\uff63\uffa0\uffa2\uff9d\uff63\uffa4\uffa6\uff97\uff63\uff9a\uff97\uff63\uffa1\uff8a\uff63\uff97\uff8a\uff93\uff9a\uff9d\uffa4\uff63\uff5c\uffa2\uff93\uff9a\uff63\uff9a\uff9d\uff63\uffa0\uff9b\uffa2\uff97");
                            var1 = -1335261374;
                            break;
                        }
                        case -820147681: {
                            var10000.lfc = var22.aud(var10002.toString());
                            var10002 = new StringBuilder("\u1fe0\u1660\u1980\u1920\ue31f\u1dc0\u1860\u19a0\u1860\u1880\u1880");
                            for (var10001 = 0; var10001 < 11; ++var10001) {
                                var122 = var10002.charAt(var10001);
                                var259 = (var122 & 65504) >> 5;
                                var123 = (((var122 & 65504) >> 5 | var122 << 11) ^ 243) + 175 - 122;
                                var260 = ((((var122 & 65504) >> 5 | var122 << 11) ^ 243) + 175 - 122 & 0) >> 16;
                                var124 = (char)((((var259 | var122 << 11) ^ 243) + 175 - 122 & 0) >> 16 | (((var122 & 65504) >> 5 | var122 << 11) ^ 243) + 175 - 122 << 0);
                                var10002.setCharAt(var10001, (char)(var260 | var123 << 0));
                            }
                            this.xal = new BooleanSetting(var10002.toString(), false);
                            var10002 = new StringBuilder("\u8051VaV\u805a\u805a\u8038\u8050\u8061\\YV");
                            for (var10001 = 0; var10001 < 12; ++var10001) {
                                var127 = var10002.charAt(var10001) - 38;
                                var130 = (char)(((((((var127 & 57344) >> 13 | var127 << 3) & 61440) >> 12 | ((var127 & 57344) >> 13 | var127 << 3) << 4) & 65472) >> 6 | ((((var127 & 57344) >> 13 | var127 << 3) & 61440) >> 12 | ((var127 & 57344) >> 13 | var127 << 3) << 4) << 10) ^ 5);
                                var10002.setCharAt(var10001, (char)(((((((var127 & 57344) >> 13 | var127 << 3) & 61440) >> 12 | ((var127 & 57344) >> 13 | var127 << 3) << 4) & 65472) >> 6 | ((((var127 & 57344) >> 13 | var127 << 3) & 61440) >> 12 | ((var127 & 57344) >> 13 | var127 << 3) << 4) << 10) ^ 5));
                            }
                            var27 = var10002.toString();
                            var94 = new StringBuilder("\uaff9\u4ffd");
                            for (var69 = 0; var69 < 2; ++var69) {
                                var205 = var94.charAt(var69);
                                var297 = (var205 & 65472) >> 6;
                                var206 = (var205 & 65472) >> 6 | var205 << 10;
                                var298 = (((var205 & 65472) >> 6 | var205 << 10) & 57344) >> 13;
                                var205 = ((var297 | var205 << 10) & 57344) >> 13 | ((var205 & 65472) >> 6 | var205 << 10) << 3;
                                var297 = ((var298 | var206 << 3) & 65528) >> 3;
                                var208 = ((var298 | var206 << 3) & 65528) >> 3 | var205 << 13;
                                var300 = ((((var298 | var206 << 3) & 65528) >> 3 | var205 << 13) & 65472) >> 6;
                                var209 = (char)((((var297 | var205 << 13) & 65472) >> 6 | (((var298 | var206 << 3) & 65528) >> 3 | var205 << 13) << 10) + 151);
                                var94.setCharAt(var69, (char)((var300 | var208 << 10) + 151));
                            }
                            this.nv = new StringSetting(var27, var94.toString());
                            var10000 = this;
                            var10002 = new StringBuilder("RHG\u0085zz~");
                            for (var10001 = 0; var10001 < 7; ++var10001) {
                                var135 = var10002.charAt(var10001);
                                var268 = (var135 & 65535) >> 0;
                                var136 = ((var135 & 65535) >> 0 | var135 << 16) - 6;
                                var269 = (((var135 & 65535) >> 0 | var135 << 16) - 6 & 0) >> 16;
                                var137 = (char)(((((var268 | var135 << 16) - 6 & 0) >> 16 | ((var135 & 65535) >> 0 | var135 << 16) - 6 << 0) ^ 93) + 70);
                                var10002.setCharAt(var10001, (char)(((var269 | var136 << 0) ^ 93) + 70));
                            }
                            var30 = new StringSetting(var10002.toString(), "");
                            var73 = 0;
                            var94 = new StringBuilder("\ue0a3\ue0e9\ue0f5\ue0d5\ue0ed\ue0f7\ue0e3\ue05b\ue0fd\ue0e1\ue0d7\ue0eb\ue0ed\ue0ed\ue0e5\ue05b\ue103\ue0ed\ue05b\ue0ef\ue0ed\ue103\ue0e9\ue0df\ue109\ue05b\ue0fd\ue0eb\ue0e1\ue0ef\ue05b\ue0d9\ue0ef\ue05b\ue0e9\ue103\ue0e1\ue0f1\ue05b\ue0e9\ue0f5\ue05b\ue0f5\ue0ef\ue0e9\ue0fb\ue0e1\ue0e3");
                            var1 = 557862657;
                        }
                    }
                    block30: while (true) {
                        switch (((var1 - 1911303023 ^ 1690776399) + 2068878730 + 1697256863 ^ 573964864) - 2143865470) {
                            default: {
                                var10002 = var94;
                                if (var73 >= 37) {
                                    var1 = -2024330427;
                                    break block30;
                                }
                                var94.setCharAt(var73, (char)(var94.charAt(var73) + 70 + 146 ^ 33 ^ 167 ^ 157));
                                ++var73;
                                var1 = -1335261374;
                                continue block30;
                            }
                            case 242414536: {
                                var10002 = var94;
                                if (var73 >= 48) {
                                    var1 = -508199219;
                                    break block30;
                                }
                                var227 = var94.charAt(var73) - 20;
                                var304 = (var227 & 57344) >> 13;
                                var228 = ((var227 & 57344) >> 13 | var227 << 3) ^ 140 ^ 179;
                                var305 = ((((var227 & 57344) >> 13 | var227 << 3) ^ 140 ^ 179) & 65520) >> 4;
                                var229 = (char)((((var304 | var227 << 3) ^ 140 ^ 179) & 65520) >> 4 | (((var227 & 57344) >> 13 | var227 << 3) ^ 140 ^ 179) << 12);
                                var94.setCharAt(var73, (char)(var305 | var228 << 12));
                                ++var73;
                                var1 = 557862657;
                                continue block30;
                            }
                        }
                        break;
                    }
                    switch (((var1 ^ 1347539777 ^ 468689486) - 791732013 ^ 1846599663) - 1533596866 ^ 110225053) {
                        default: {
                            var10000.jtw = var30.ql(var10002.toString()).eu();
                            var10002 = new StringBuilder("\u0684\u07f4\u07c4\u0884\u07f4\u0894\u0824\u03a4\u05e4\u07f4\u0864\u07b4\u0934");
                            for (var10001 = 0; var10001 < 13; ++var10001) {
                                var158 = var10002.charAt(var10001) - 152 - 44 - 192 ^ 32;
                                var159 = (char)((var158 & 65520) >> 4 | var158 << 12);
                                var10002.setCharAt(var10001, (char)((var158 & 65520) >> 4 | var158 << 12));
                            }
                            this.nqs = new NumberSetting(var10002.toString(), 0.0, 100.0, 2.0, 1.0);
                            var10002 = new StringBuilder("0\u8049\u804b\u001f1\u8041E\u803f\u804b");
                            for (var10001 = 0; var10001 < 9; ++var10001) {
                                var162 = var10002.charAt(var10001);
                                var283 = (var162 & 49152) >> 14;
                                var163 = ((var162 & 49152) >> 14 | var162 << 2) + 201 - 58 - 203;
                                var284 = (((var162 & 49152) >> 14 | var162 << 2) + 201 - 58 - 203 & 65534) >> 1;
                                var164 = (char)(((var283 | var162 << 2) + 201 - 58 - 203 & 65534) >> 1 | ((var162 & 49152) >> 14 | var162 << 2) + 201 - 58 - 203 << 15);
                                var10002.setCharAt(var10001, (char)(var284 | var163 << 15));
                            }
                            this.yz = new NumberSetting(var10002.toString(), 0.0, 100.0, 2.0, 1.0);
                            var10002 = new StringBuilder("\u6e82\u7602\u7282\u5e02\u7702\u8082\u8102\u8702\u8082\u8782\u8202\u5e02\u7702\u7e82\u8802\u8082");
                            for (var10001 = 0; var10001 < 16; ++var10001) {
                                var167 = var10002.charAt(var10001);
                                var170 = (char)(((((((var167 & 61440) >> 12 | var167 << 4) & 49152) >> 14 | ((var167 & 61440) >> 12 | var167 << 4) << 2) - 127 & 57344) >> 13 | ((((var167 & 61440) >> 12 | var167 << 4) & 49152) >> 14 | ((var167 & 61440) >> 12 | var167 << 4) << 2) - 127 << 3) - 164);
                                var10002.setCharAt(var10001, (char)(((((((var167 & 61440) >> 12 | var167 << 4) & 49152) >> 14 | ((var167 & 61440) >> 12 | var167 << 4) << 2) - 127 & 57344) >> 13 | ((((var167 & 61440) >> 12 | var167 << 4) & 49152) >> 14 | ((var167 & 61440) >> 12 | var167 << 4) << 2) - 127 << 3) - 164));
                            }
                            var43 = new NumberSetting(var10002.toString(), 10.0, 5000.0, 250.0, 10.0);
                            var94 = new StringBuilder("\u09bb\u0d5b\u0e5b\u04bb\u0d5b\u0c7b\u0e3b\u0c1b\u0d7b\u04bb\u0e3b\u0d5b\u04bb\u0e9b\u0e1b\u0c1b\u0efb\u0f9b\u04bb\u0e3b\u0dbb\u0c1b\u04bb\u089b\u0abb\u099b\u04bb\u05bb\u0d9b\u0d7b\u04bb\u0d1b\u0d9b\u0d3b\u0d3b\u0d9b\u0edb\u0c1b\u0cdb\u0d5b\u0d7b\u0c3b\u0edb\u059b");
                            for (var87 = 0; var87 < 44; ++var87) {
                                var240 = var94.charAt(var87) ^ 187;
                                var306 = (var240 & 32768) >> 15;
                                var241 = (var240 & 32768) >> 15 | var240 << 1;
                                var307 = (((var240 & 32768) >> 15 | var240 << 1) & 57344) >> 13;
                                var240 = ((var306 | var240 << 1) & 57344) >> 13 | ((var240 & 32768) >> 15 | var240 << 1) << 3;
                                var306 = ((var307 | var241 << 3) & 0) >> 16;
                                var243 = ((var307 | var241 << 3) & 0) >> 16 | var240 << 0;
                                var309 = ((((var307 | var241 << 3) & 0) >> 16 | var240 << 0) & 65024) >> 9;
                                var244 = (char)(((var306 | var240 << 0) & 65024) >> 9 | (((var307 | var241 << 3) & 0) >> 16 | var240 << 0) << 7);
                                var94.setCharAt(var87, (char)(var309 | var243 << 7));
                            }
                            this.cwu = var43.oih(var94.toString());
                            var10000 = this;
                            var10002 = new StringBuilder("\ufe86\ufe3e\ufe66\uf9a6\ufcfe\ufff6\uff7e\uff36\ufcfe\uff6e\ufe66\uf99e\ufe36\ufe2e\ufe36\ufe06\ufef6\uf99e\ufe36\ufe66\ufe6e\uf986");
                            for (var10001 = 0; var10001 < 22; ++var10001) {
                                var175 = var10002.charAt(var10001) ^ 241;
                                var176 = (char)((((var175 & 65528) >> 3 | var175 << 13) ^ 175) + 232 + 10);
                                var10002.setCharAt(var10001, (char)((((var175 & 65528) >> 3 | var175 << 13) ^ 175) + 232 + 10));
                            }
                            var22 = new BooleanSetting(var10002.toString(), true);
                            var63 = 0;
                            var94 = new StringBuilder("\u04ae\u04da\u063e\u061e\u03fa\u04ee\u04da\u04f6\u062a\u03fa\u04c2\u063e\u062a\u04d6\u04e2\u04d6\u04ee\u04f6\u062a\u04d6\u063e\u04c2\u062e\u03fa\u04e2\u063e\u0632\u03fa\u0576\u04ba\u0556\u03fa\u04f6\u04ee\u062a\u04d6\u063e\u04c2\u062e");
                            break;
                        }
                        case -1074529243: {
                            var10000.tq = var30.ql(var10002.toString()).eu();
                            this.daz = new HashMap<K, V>();
                            this.tj = 0L;
                            this.kgi = false;
                            this.rhg = false;
                            this.zu = false;
                            this.gr = false;
                            this.cde = false;
                            this.gc = 0;
                            this.sfa = -1;
                            this.msu = "";
                            this.lkd = false;
                            this.chy = class_1802.field_8162;
                            this.qz = -1.0;
                            this.zxs = "";
                            this.sn = 0;
                            this.nzf = Collections.emptyMap();
                            this.qu = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5L)).build();
                            this.osk = new Gson();
                            this.jtw.visible((Supplier<Object>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, lambda$new$0(), ()Ljava/lang/Object;)((AuctionSniper)this));
                            this.cwu.visible((Supplier<Object>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, lambda$new$1(), ()Ljava/lang/Object;)((AuctionSniper)this));
                            this.lfc.visible((Supplier<Object>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, lambda$new$2(), ()Ljava/lang/Object;)((AuctionSniper)this));
                            this.nqs.visible((Supplier<Object>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, lambda$new$3(), ()Ljava/lang/Object;)((AuctionSniper)this));
                            var7 = this.nv;
                            var36 = this.xal;
                            Objects.requireNonNull(var36);
                            var7.visible((Supplier<Object>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, ax(), ()Ljava/lang/Object;)((BooleanSetting)var36));
                            this.addSettings(new Setting[]{this.sio, this.lfv, this.rlh, this.feh, this.vv, this.jb, this.jtw, this.nqs, this.yz, this.cwu, this.lfc, this.xal, this.nv, this.tq});
                            return;
                        }
                    }
                }
                var1 = -1273420434;
            }
            break;
        }
    }

    public static double uqp(String var0) {
        return MathUtil.dns(var0);
    }

    @Override
    public native void onEnable();

    @Override
    public void onDisable() {
        this.onDisable();
    }

    /*
     * Unable to fully structure code
     */
    @EventHandler
    public void gd(WorldTickEvent var1) {
        block44: {
            var10 = 771934493;
            if (this.mc.field_1724 == null) break block44;
            var10 = 676894283;
            block24: while (true) {
                block46: {
                    block47: {
                        block43: {
                            block45: {
                                switch (var10 + 1025967102 - 1264752532 + 1643191034 - 741132402 - 982814829 ^ 2116050907) {
                                    case -1441153714: {
                                        if (!this.jb.zke(PriceMode.anf)) break block43;
                                        var12 = this.mc.field_1724.field_7512;
                                        if (var12 instanceof class_1707) ** GOTO lbl12
                                        var10 = -1001025266;
                                        break block45;
lbl12:
                                        // 1 sources

                                        var11 = (class_1707)var12;
                                        var10 = -2658754;
                                        break;
                                    }
                                    case -1316800085: {
                                        return;
                                    }
                                    case -1188327649: {
                                        if (this.cde) {
                                            this.hb = 1200;
                                            this.cde = false;
                                            return;
                                        }
                                        var10 = 821436795;
                                        continue block24;
                                    }
                                    case -1022865883: {
                                        if (this.mc.field_1724.method_31548().method_67532() != 0) {
                                            InventoryUtil.vtj(0);
                                        }
                                        var10 = -1469500764;
                                        continue block24;
                                    }
                                    case -344113422: {
                                        this.gr = true;
                                        this.zu = false;
                                        this.hb = 20;
                                        return;
                                    }
                                    case -146388496: {
                                        var10002 = this.sn;
                                        this.sn = var10002 - 1;
                                        if (var10002 > 0) break block46;
                                        this.lkd = false;
                                        this.nzf = Collections.emptyMap();
                                        break block46;
                                    }
                                    case 852094188: {
                                        if (this.hb > 0) {
                                            --this.hb;
                                            return;
                                        }
                                        var10 = 705671786;
                                        continue block24;
                                    }
                                    default: {
                                        --this.gc;
                                        break block47;
                                    }
                                    case 1674186715: {
                                        var3 = this.mc.field_1724.field_7512;
                                        if (var3 instanceof class_1707) ** GOTO lbl55
                                        var10 = -1440483828;
                                        break block45;
lbl55:
                                        // 1 sources

                                        var11 = (class_1707)var3;
                                        if (var11.method_17388() != 3) {
                                            this.mc.field_1724.method_7346();
                                            this.hb = 20;
                                            return;
                                        }
                                        var10 = 1051360871;
                                        break;
                                    }
                                    case 1744930909: {
                                        if (this.jb.zke(PriceMode.iu)) {
                                            this.htl();
                                            return;
                                        }
                                        var10 = -414862320;
                                        continue block24;
                                    }
                                    case 1763950388: {
                                        if (this.gr) {
                                            if (this.mc.field_1724.method_31548().method_5438(0).method_31574(class_1802.field_8162)) {
                                                this.gr = false;
                                                this.cde = false;
                                                this.hb = 40;
                                                return;
                                            }
                                            var10 = -635985345;
                                            continue block24;
                                        }
                                        var10 = 556437564;
                                        continue block24;
                                    }
                                    case 1802279691: {
                                        if (!this.lkd) break block46;
                                        if (!this.tbu(this.chy)) {
                                            var10 = -1670256730;
                                            continue block24;
                                        }
                                        var2 = this.lcv(this.chy);
                                        this.dus(var2 != null ? var2 : new class_1799((class_1935)this.chy), this.qz, this.zxs);
                                        this.lkd = false;
                                        this.nzf = Collections.emptyMap();
                                        break block46;
                                    }
                                    case 1883169050: {
                                        if (!this.xal.ax() || !this.zu) break block47;
                                        if (!this.mc.field_1724.method_31548().method_5438(0).method_31574(class_1802.field_8162)) {
                                            var10 = -801905799;
                                            continue block24;
                                        }
                                        if (this.gc != 0) {
                                            var10 = 1624374973;
                                            continue block24;
                                        }
                                        this.zu = false;
                                        break block47;
                                    }
                                }
                                block25: while (true) {
                                    switch ((var10 + 1611517080 ^ 969634405) - 1430659693 - 1011926600 + 1413757368 - 763137337) {
                                        case -77656963: {
                                            if (var11.method_17388() == 6) {
                                                this.jzv(var11);
                                                break block25;
                                            }
                                            var10 = -1713926051;
                                            continue block25;
                                        }
                                        case 1017379940: {
                                            this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, 15, 1, class_1713.field_7794, (class_1657)this.mc.field_1724);
                                            this.cde = true;
                                            this.hb = 20;
                                            return;
                                        }
                                        default: {
                                            if (var11.method_17388() == 3) {
                                                this.bu(var11);
                                                break block25;
                                            }
                                            break block43;
                                        }
                                    }
                                    break;
                                }
                                break block43;
                            }
                            switch ((var10 + 533600060 + 474849602 + 1129029978 - 1185740569 ^ 369754440) + 1236129210) {
                                default: {
                                    var13 = new class_1799((class_1935)this.sio.lpw()).method_7964().getString();
                                    var4 = new StringBuilder();
                                    var5 = this.lfv.he().iterator();
                                    block26: while (true) {
                                        var10 = -187557122;
                                        block27: while (true) {
                                            switch ((var10 - 810825048 + 132859421 - 990988707 ^ 489846948) + 94390828 - 256211061) {
                                                default: {
                                                    if (var5.hasNext()) {
                                                        var6 = (SelectOption)var5.next();
                                                        var4.append(var6.axg());
                                                        var4.append(" ");
                                                        continue block26;
                                                    }
                                                    var10 = -2017898972;
                                                    continue block27;
                                                }
                                                case 795361177: 
                                            }
                                            break;
                                        }
                                        break;
                                    }
                                    var18 = this.mc.method_1562();
                                    var9 = String.valueOf(var4);
                                    var19 = new StringBuilder();
                                    var25 = new StringBuilder("\uffe1\uffda\uffa2");
                                    for (var22 = 0; var22 < 3; ++var22) {
                                        var25.setCharAt(var22, (char)((var25.charAt(var22) + 96 - 68 + 63 ^ 25) + 60));
                                    }
                                    var18.method_45730(var19.append(var25.toString()).append(var13).append(" ").append(var9).toString());
                                    this.hb = 20;
                                    return;
                                }
                                case 1048719165: 
                            }
                            var10000 = this.mc.method_1562();
                            var7 = AuctionSniper.uqp(this.nv.kk()) * (double)this.mc.field_1724.method_31548().method_5438(0).method_7947();
                            var10001 = new StringBuilder();
                            var10003 = new StringBuilder("\u21a4\u01a5\u01ac\u61a2\ua1a4\u81a5\u81a5\u01ac");
                            for (var20 = 0; var20 < 8; ++var20) {
                                var27 = var10003.charAt(var20);
                                var10006 = (var27 & 65535) >> 0;
                                var28 = (((var27 & 65535) >> 0 | var27 << 16) ^ 113) - 254 ^ 219;
                                var34 = (((((var27 & 65535) >> 0 | var27 << 16) ^ 113) - 254 ^ 219) & 57344) >> 13;
                                var27 = (char)(((((var10006 | var27 << 16) ^ 113) - 254 ^ 219) & 57344) >> 13 | ((((var27 & 65535) >> 0 | var27 << 16) ^ 113) - 254 ^ 219) << 3);
                                var10003.setCharAt(var20, (char)(var34 | var28 << 3));
                            }
                            var10000.method_45730(var10001.append(var10003.toString()).append(var7).toString());
                            this.hb = 20;
                            return;
                        }
                        var10 = -491833365;
                        continue;
                    }
                    var10 = 690858241;
                    continue;
                }
                var10 = 1609925810;
            }
        }
    }

    public void htl() {
        int var4 = 446971037;
        if (this.rhg) {
            class_1703 var2 = this.mc.field_1724.field_7512;
            if (var2 instanceof class_1707) {
                class_1707 var5 = (class_1707)var2;
                this.sfa = -1;
                if (var5.method_17388() == 6) {
                    this.jzv(var5);
                } else if (var5.method_17388() == 3) {
                    this.bu(var5);
                }
                var4 = -1711411522;
            } else {
                var4 = 1012167664;
            }
            block13: while (true) {
                switch ((var4 - 786981039 ^ 0x8325121 ^ 0x6023F0E2) - 93103088 + 524351194 ^ 0x750CDDFA) {
                    default: {
                        if (this.sfa > 40) {
                            this.rhg = false;
                            this.msu = "";
                            var4 = -1711411522;
                            continue block13;
                        }
                        var4 = -197726187;
                        continue block13;
                    }
                    case -1306567563: {
                        ++this.sfa;
                        var4 = -1711411522;
                        continue block13;
                    }
                    case 171890838: {
                        if (this.sfa == -1) {
                            class_634 var10 = this.mc.method_1562();
                            String var3 = this.msu;
                            StringBuilder var14 = new StringBuilder();
                            StringBuilder var29 = new StringBuilder("\u2042A:");
                            for (int var18 = 0; var18 < 3; ++var18) {
                                int var35 = var29.charAt(var18) + 107 ^ 0xA1;
                                char var38 = (char)((((((var35 & 0xC000) >> 14 | var35 << 2) & 0x8000) >> 15 | ((var35 & 0xC000) >> 14 | var35 << 2) << 1) & 0) >> 16 | ((((var35 & 0xC000) >> 14 | var35 << 2) & 0x8000) >> 15 | ((var35 & 0xC000) >> 14 | var35 << 2) << 1) << 0);
                                var29.setCharAt(var18, (char)((((((var35 & 0xC000) >> 14 | var35 << 2) & 0x8000) >> 15 | ((var35 & 0xC000) >> 14 | var35 << 2) << 1) & 0) >> 16 | ((((var35 & 0xC000) >> 14 | var35 << 2) & 0x8000) >> 15 | ((var35 & 0xC000) >> 14 | var35 << 2) << 1) << 0));
                            }
                            var10.method_45730(var14.append(var29.toString()).append(var3).toString());
                            this.sfa = 0;
                            var4 = -1711411522;
                            continue block13;
                        }
                        var4 = -803814159;
                        continue block13;
                    }
                    case 1773428556: 
                }
                break;
            }
            return;
        }
        var4 = 1056062988;
        block15: while (true) {
            switch ((var4 ^ 0x7674A532) + 1570891679 - 809884904 - 84286059 + 75039544 + 1234630428) {
                default: {
                    if (this.mc.field_1724.field_7512 instanceof class_1707) {
                        String var9 = this.mc.field_1755.method_25440().getString();
                        StringBuilder var16 = new StringBuilder("\u6e8e\u770e\u7a0e\u790e");
                        for (int var12 = 0; var12 < 4; ++var12) {
                            int var25 = var16.charAt(var12) - 219 - 51;
                            int var41 = (var25 & 0xFFFC) >> 2;
                            int var26 = (var25 & 0xFFFC) >> 2 | var25 << 14;
                            int var42 = (((var25 & 0xFFFC) >> 2 | var25 << 14) & 0xFFE0) >> 5;
                            char var27 = (char)((((var41 | var25 << 14) & 0xFFE0) >> 5 | ((var25 & 0xFFFC) >> 2 | var25 << 14) << 11) - 139);
                            var16.setCharAt(var12, (char)((var42 | var26 << 11) - 139));
                        }
                        if (var9.contains(var16.toString())) {
                            this.mc.field_1724.method_7346();
                            this.hb = 20;
                            return;
                        }
                    }
                    var4 = 206845034;
                    continue block15;
                }
                case -259621896: {
                    if (this.kgi) {
                        return;
                    }
                    var4 = -1750096539;
                    continue block15;
                }
                case 1480649463: 
            }
            break;
        }
        long var1 = System.currentTimeMillis();
        if (var1 - this.tj > (long)this.cwu.fzg()) {
            this.tj = var1;
            if (this.jtw.kk().isEmpty()) {
                if (this.lfc.ax()) {
                    class_746 var10000 = this.mc.field_1724;
                    StringBuilder var10002 = new StringBuilder("\u0163\uff9f\uffb9\uffcc\uffc1\uffdc\uffa7\uff9d\uff71\uffdc\uffa1\uffaf\uffdc\uffa6\uffab\uffb0\uffdc\uffaf\uff9d\uffb0\uffe6\uffdc\uffcf\uff9d\uffb0\uffdc\uffa1\uffb0\uffdc\uffad\uffaf\uffa1\uffa6\uffa3\uffdc\uffeb\uff99\uffac\uffa1\uffdc\uffa1\uffa6\uffe5\uffa3\uff99\uffa5\uff9d\uffe6");
                    for (int var10001 = 0; var10001 < 48; ++var10001) {
                        char var20 = var10002.charAt(var10001);
                        int var10005 = (var20 & '\u0000') >> 16;
                        int var21 = (var20 & '\u0000') >> 16 | var20 << 0;
                        int var40 = (((var20 & '\u0000') >> 16 | var20 << 0) & 0xFFFF) >> 0;
                        var20 = (char)(((((var10005 | var20 << 0) & 0xFFFF) >> 0 | ((var20 & '\u0000') >> 16 | var20 << 0) << 16) - 113 ^ 0xE2) + 151);
                        var10002.setCharAt(var10001, (char)(((var40 | var21 << 16) - 113 ^ 0xE2) + 151));
                    }
                    var10000.method_7353(class_2561.method_30163((String)var10002.toString()), false);
                }
                var4 = 1856849027;
            } else {
                var4 = -250334952;
            }
        } else {
            var4 = -630266456;
        }
        while (true) {
            switch (((var4 ^ 0x324A0D0F) - 78114571 + 1157459671 ^ 0x289F1AC2 ^ 0x6A67FBE) + 52886750) {
                default: {
                    return;
                }
                case 157944301: {
                    return;
                }
                case 816962429: 
            }
            this.kgi = true;
            this.ov().thenAccept(this::ki);
            var4 = -630266456;
        }
    }

    public CompletableFuture<List> ov() {
        return CompletableFuture.supplyAsync(this::vl);
    }

    /*
     * Unable to fully structure code
     */
    public void ki(List var1) {
        var49 = null;
        var19 = -1428330032;
        var2 = var1.iterator();
        block63: while (true) {
            var19 = -1166490798;
            while (true) {
                block83: {
                    block81: {
                        block82: {
                            block80: {
                                block79: {
                                    switch ((var19 ^ 1057288905 ^ 175927591) + 1052370015 + 1728227959 - 774197079 + 1155192571) {
                                        default: {
                                            return;
                                        }
                                        case 1265784630: 
                                    }
                                    if (!var2.hasNext()) break block83;
                                    var3 = (JsonObject)var2.next();
                                    try {
                                        var10002 = new StringBuilder("\u3dd5\ufdd8\u3dd4\u3dd6");
                                        for (var51 = 0; var51 < 4; ++var51) {
                                            var100 = var10002.charAt(var51) + 184 + 138 + 7 + 252;
                                            var101 = (char)((var100 & 49152) >> 14 | var100 << 2);
                                            var10002.setCharAt(var51, (char)((var100 & 49152) >> 14 | var100 << 2));
                                        }
                                        var4 = var3.getAsJsonObject(var10002.toString());
                                        var10002 = new StringBuilder("\ufe87\ufe82");
                                        for (var51 = 0; var51 < 2; ++var51) {
                                            var104 = var10002.charAt(var51);
                                            var107 = (char)(((((((var104 & 65408) >> 7 | var104 << 9) & 64512) >> 10 | ((var104 & 65408) >> 7 | var104 << 9) << 6) & 32768) >> 15 | ((((var104 & 65408) >> 7 | var104 << 9) & 64512) >> 10 | ((var104 & 65408) >> 7 | var104 << 9) << 6) << 1) + 242 + 240);
                                            var10002.setCharAt(var51, (char)(((((((var104 & 65408) >> 7 | var104 << 9) & 64512) >> 10 | ((var104 & 65408) >> 7 | var104 << 9) << 6) & 32768) >> 15 | ((((var104 & 65408) >> 7 | var104 << 9) & 64512) >> 10 | ((var104 & 65408) >> 7 | var104 << 9) << 6) << 1) + 242 + 240));
                                        }
                                        var5 = var4.get(var10002.toString()).getAsString();
                                        var48 = var5.toLowerCase();
                                        var10002 = new StringBuilder("\u1cc9\u1a09\u1d49\u1b09\u1ac9\u1949\u1c89\u17c9\u1889\u1bc9\u1e09");
                                        for (var51 = 0; var51 < 11; ++var51) {
                                            var110 = var10002.charAt(var51) + 215;
                                            var167 = (var110 & 65504) >> 5;
                                            var111 = ((var110 & 65504) >> 5 | var110 << 11) - 132 + 125;
                                            var168 = (((var110 & 65504) >> 5 | var110 << 11) - 132 + 125 & 65534) >> 1;
                                            var112 = (char)(((var167 | var110 << 11) - 132 + 125 & 65534) >> 1 | ((var110 & 65504) >> 5 | var110 << 11) - 132 + 125 << 15);
                                            var10002.setCharAt(var51, (char)(var168 | var111 << 15));
                                        }
                                        if (!var48.contains(var10002.toString())) break block79;
                                        break block80;
                                    }
                                    catch (Exception var39) {
                                        var10000 = var39;
                                        var10001 = false;
                                        break block81;
                                    }
                                }
                                try {
                                    var19 = 1789286657;
                                    break block82;
                                }
                                catch (Exception var38) {
                                    var10000 = var38;
                                    var57 = false;
                                    break block81;
                                }
                            }
                            var19 = 604128554;
                        }
                        block23 : switch (var19 + 1149457332 + 568723436 + 2070786549 + 1149177179 - 794872216 + 1689200668) {
                            default: {
                                try {
                                    var89 = new StringBuilder("\u00c6\u00bc\u00ad\u00ab\u00a9");
                                    for (var59 = 0; var59 < 5; ++var59) {
                                        var89.setCharAt(var59, (char)((var89.charAt(var59) + 161 - 230 + 252 ^ 43) - 230));
                                    }
                                    var6 = var3.get(var89.toString()).getAsLong();
                                    var89 = new StringBuilder("\uffa1S\uffa8\uffa8S\uffae");
                                    for (var59 = 0; var59 < 6; ++var59) {
                                        var89.setCharAt(var59, (char)(((var89.charAt(var59) ^ 156 ^ 201) - 140 ^ 220) + 191));
                                    }
                                    var8 = var3.getAsJsonObject(var89.toString());
                                    var89 = new StringBuilder("\uc492\u9092\uc092\ua092");
                                    for (var59 = 0; var59 < 4; ++var59) {
                                        var119 = var89.charAt(var59);
                                        var122 = (char)((((((((var119 & 63488) >> 11 | var119 << 5) & 65504) >> 5 | ((var119 & 63488) >> 11 | var119 << 5) << 11) ^ 146) & 64512) >> 10 | (((((var119 & 63488) >> 11 | var119 << 5) & 65504) >> 5 | ((var119 & 63488) >> 11 | var119 << 5) << 11) ^ 146) << 6) + 61);
                                        var89.setCharAt(var59, (char)((((((((var119 & 63488) >> 11 | var119 << 5) & 65504) >> 5 | ((var119 & 63488) >> 11 | var119 << 5) << 11) ^ 146) & 64512) >> 10 | (((((var119 & 63488) >> 11 | var119 << 5) & 65504) >> 5 | ((var119 & 63488) >> 11 | var119 << 5) << 11) ^ 146) << 6) + 61));
                                    }
                                    var9 = var8.get(var89.toString()).getAsString();
                                    var10 = this.daz.entrySet().iterator();
                                }
                                catch (Exception var37) {
                                    var10000 = var37;
                                    var58 = false;
                                    break;
                                }
                                while (true) {
                                    try {
                                        var19 = -990087160;
                                    }
                                    catch (Exception var31) {
                                        var10000 = var31;
                                        var65 = false;
                                        break block23;
                                    }
                                    while (true) {
                                        switch ((var19 + 855941018 + 1636614459 ^ 1290453350 ^ 1773177182) + 776350876 ^ 1451904247) {
                                            default: {
                                                continue block63;
                                            }
                                            case -40373898: 
                                        }
                                        try {
                                            if (!var10.hasNext()) ** GOTO lbl268
                                            var11 = var10.next();
                                            var12 = (String)var11.getKey();
                                            var13 = ((Number)var11.getValue()).doubleValue();
                                            if (!var5.contains(var12) || !((double)var6 <= var13)) ** GOTO lbl261
                                            if (this.lfc.ax() && this.mc.field_1724 != null) {
                                                var49 = this.mc.field_1724;
                                                var95 = this.eye(var6);
                                                var124 = this.eye(var13);
                                                var18 = var9;
                                                var17 = var124;
                                                var16 = var95;
                                                var15 = var5;
                                                var67 = new StringBuilder();
                                                var96 = 0;
                                                var125 = new StringBuilder("\uff39\u0512\u063a\u05c2\u04b2\u05fa\u052a\u030a");
                                            }
                                            ** GOTO lbl254
                                        }
                                        catch (Exception var32) {
                                            var10000 = var32;
                                            var66 = false;
                                            break block23;
                                        }
                                        block73: while (true) {
                                            try {
                                                var19 = -1758256060;
                                            }
                                            catch (Exception var30) {
                                                var10000 = var30;
                                                var68 = false;
                                                break block23;
                                            }
                                            while (true) {
                                                switch (((var19 + 1025023136 + 1613225644 ^ 771392815) - 1183651082 ^ 1273516656) - 310513836) {
                                                    default: {
                                                        try {
                                                            var97 = var125;
                                                            if (var96 < 8) {
                                                                var157 = (var125.charAt(var96) ^ 92) + 74;
                                                                var158 = (char)(((var157 & 65528) >> 3 | var157 << 13) + 31 ^ 179);
                                                                var125.setCharAt(var96, (char)(((var157 & 65528) >> 3 | var157 << 13) + 31 ^ 179));
                                                                ++var96;
                                                                continue block73;
                                                            }
                                                            var19 = -821006122;
                                                            break;
                                                        }
                                                        catch (Exception var33) {
                                                            var10000 = var33;
                                                            var72 = false;
                                                            break block23;
                                                        }
                                                    }
                                                    case -603852286: {
                                                        try {
                                                            var97 = var125;
                                                            if (var96 >= 5) ** GOTO lbl151
                                                            var151 = var125.charAt(var96) ^ 69;
                                                            var154 = (char)((((((var151 & 65408) >> 7 | var151 << 9) - 157 & 65520) >> 4 | ((var151 & 65408) >> 7 | var151 << 9) - 157 << 12) & 65535) >> 0 | ((((var151 & 65408) >> 7 | var151 << 9) - 157 & 65520) >> 4 | ((var151 & 65408) >> 7 | var151 << 9) - 157 << 12) << 16);
                                                            var125.setCharAt(var96, (char)((((((var151 & 65408) >> 7 | var151 << 9) - 157 & 65520) >> 4 | ((var151 & 65408) >> 7 | var151 << 9) - 157 << 12) & 65535) >> 0 | ((((var151 & 65408) >> 7 | var151 << 9) - 157 & 65520) >> 4 | ((var151 & 65408) >> 7 | var151 << 9) - 157 << 12) << 16));
                                                            ++var96;
                                                            ** GOTO lbl239
lbl151:
                                                            // 1 sources

                                                            var19 = 1517386199;
                                                            break;
                                                        }
                                                        catch (Exception var35) {
                                                            var10000 = var35;
                                                            var71 = false;
                                                            break block23;
                                                        }
                                                    }
                                                    case -387776508: {
                                                        try {
                                                            var97 = var125;
                                                            if (var96 >= 15) ** GOTO lbl169
                                                            var146 = (var125.charAt(var96) ^ 230) + 240;
                                                            var182 = (var146 & 63488) >> 11;
                                                            var147 = ((var146 & 63488) >> 11 | var146 << 5) ^ 84;
                                                            var183 = ((((var146 & 63488) >> 11 | var146 << 5) ^ 84) & 65535) >> 0;
                                                            var148 = (char)((((var182 | var146 << 5) ^ 84) & 65535) >> 0 | (((var146 & 63488) >> 11 | var146 << 5) ^ 84) << 16);
                                                            var125.setCharAt(var96, (char)(var183 | var147 << 16));
                                                            ++var96;
                                                            ** GOTO lbl232
lbl169:
                                                            // 1 sources

                                                            var19 = -906168898;
                                                            break;
                                                        }
                                                        catch (Exception var36) {
                                                            var10000 = var36;
                                                            var70 = false;
                                                            break block23;
                                                        }
                                                    }
                                                    case 670181783: {
                                                        try {
                                                            var97 = var125;
                                                            if (var96 >= 17) ** GOTO lbl187
                                                            var141 = var125.charAt(var96);
                                                            var10006 = (var141 & 63488) >> 11;
                                                            var142 = ((var141 & 63488) >> 11 | var141 << 5) + 238;
                                                            var181 = (((var141 & 63488) >> 11 | var141 << 5) + 238 & 0) >> 16;
                                                            var141 = (char)((((var10006 | var141 << 5) + 238 & 0) >> 16 | ((var141 & 63488) >> 11 | var141 << 5) + 238 << 0) - 8 ^ 213);
                                                            var125.setCharAt(var96, (char)((var181 | var142 << 0) - 8 ^ 213));
                                                            ++var96;
                                                            ** GOTO lbl246
lbl187:
                                                            // 1 sources

                                                            var19 = 1761472612;
                                                            break;
                                                        }
                                                        catch (Exception var34) {
                                                            var10000 = var34;
                                                            var69 = false;
                                                            break block23;
                                                        }
                                                    }
                                                }
                                                switch ((var19 - 1503654766 ^ 1320001173 ^ 645996526 ^ 265565440) - 822993149 - 238620307) {
                                                    case -750659197: {
                                                        try {
                                                            var67 = var67.append(var97.toString()).append(var15);
                                                            var96 = 0;
                                                            var125 = new StringBuilder("\u4ec4\u7ec6\uc6c6\udec6\u4ec4");
                                                            ** GOTO lbl239
                                                        }
                                                        catch (Exception var27) {
                                                            var10000 = var27;
                                                            var76 = false;
                                                            break block23;
                                                        }
                                                    }
                                                    case -664877413: {
                                                        try {
                                                            var67 = var67.append(var97.toString()).append(var17);
                                                            var96 = 0;
                                                            var125 = new StringBuilder("\ub000\u7800\u67fc\u77fe\u6ffe\u0ffe\ua7fe\u97fe\u7800\u07fe\u57fe\u9ffe\u9ffe\u57fe\u0ffe\u4800\u7800");
                                                            ** GOTO lbl246
                                                        }
                                                        catch (Exception var25) {
                                                            var10000 = var25;
                                                            var74 = false;
                                                            break block23;
                                                        }
                                                    }
                                                    default: {
                                                        try {
                                                            var67 = var67.append(var97.toString()).append(var16);
                                                            var96 = 0;
                                                            var125 = new StringBuilder("\u9ff5\u97f1\u2ff7\udff5\ufff7\udff7\u2ff7\u87f7\u37f7\udff7\ud7f7\ubff7\u7ff7\u6ff5\u9ff5");
                                                            break;
                                                        }
                                                        catch (Exception var29) {
                                                            var10000 = var29;
                                                            var78 = false;
                                                            break block23;
                                                        }
                                                    }
                                                    case 694049021: {
                                                        try {
                                                            var49.method_7353(class_2561.method_30163((String)var67.append(var97.toString()).append(var18).toString()), false);
                                                            break block73;
                                                        }
                                                        catch (Exception var23) {
                                                            var10000 = var23;
                                                            var73 = false;
                                                            break block23;
                                                        }
                                                    }
                                                }
lbl232:
                                                // 2 sources

                                                try {
                                                    var19 = 1033918361;
                                                    continue;
                                                }
                                                catch (Exception var28) {
                                                    var10000 = var28;
                                                    var79 = false;
                                                    break block23;
                                                }
lbl239:
                                                // 2 sources

                                                try {
                                                    var19 = 683894139;
                                                    continue;
                                                }
                                                catch (Exception var26) {
                                                    var10000 = var26;
                                                    var77 = false;
                                                    break block23;
                                                }
lbl246:
                                                // 2 sources

                                                try {
                                                    var19 = -124551994;
                                                }
                                                catch (Exception var24) {
                                                    var10000 = var24;
                                                    var75 = false;
                                                    break block23;
                                                }
                                            }
                                            break;
                                        }
lbl254:
                                        // 2 sources

                                        try {
                                            var19 = -512220997;
                                            break;
                                        }
                                        catch (Exception var22) {
                                            var10000 = var22;
                                            var80 = false;
                                            break block23;
                                        }
lbl261:
                                        // 1 sources

                                        try {
                                            var19 = 1950235002;
                                            break;
                                        }
                                        catch (Exception var21) {
                                            var10000 = var21;
                                            var81 = false;
                                            break block23;
                                        }
lbl268:
                                        // 1 sources

                                        var19 = 1342617383;
                                    }
                                    block75: while (true) {
                                        switch (((var19 ^ 801905442) - 113543949 + 1322146985 - 1723766000 ^ 496244619) + 470940761) {
                                            case -830641113: {
                                                try {
                                                    this.rhg = true;
                                                    this.msu = var9;
                                                }
                                                catch (Exception var20) {
                                                    var10000 = var20;
                                                    var82 = false;
                                                    break block23;
                                                }
                                                var19 = 156890746;
                                                continue block75;
                                            }
                                            default: {
                                                return;
                                            }
                                            case 1018905832: 
                                        }
                                        break;
                                    }
                                }
                            }
                            case 2141634206: {
                                continue block63;
                            }
                        }
                    }
                    var40 = var10000;
                    if (!this.lfc.ax() || this.mc.field_1724 == null) continue block63;
                    var50 = this.mc.field_1724;
                    var41 = var40.getMessage();
                    var83 = new StringBuilder();
                    var130 = new StringBuilder("\u21ff\u99ff\u5400\ubbff\ubbff\ub1ff\ubbff\u0e00\uafff\ubbff\ub1ff\u99ff\u95ff\ub9ff\ub9ff\u9dff\ub3ff\ua1ff\u0e00\u8dff\ub5ff\u99ff\ub7ff\u9dff\ub1ff\ub3ff\u4a00\u0e00");
                    for (var98 = 0; var98 < 28; ++var98) {
                        var161 = var130.charAt(var98);
                        var162 = (char)((((var161 & 65024) >> 9 | var161 << 7) + 130 ^ 54 ^ 245) - 42);
                        var130.setCharAt(var98, (char)((((var161 & 65024) >> 9 | var161 << 7) + 130 ^ 54 ^ 245) - 42));
                    }
                    var50.method_7353(class_2561.method_30163((String)var83.append(var130.toString()).append(var41).toString()), false);
                    continue block63;
                }
                var19 = -69777415;
            }
            break;
        }
    }

    /*
     * Unable to fully structure code
     */
    public void jzv(class_1707 var1) {
        block34: {
            block33: {
                var9 = 336857711;
                var2 = var1.method_7611(47).method_7677();
                if (!var2.method_31574(class_1802.field_8162)) break block33;
                this.hb = 2;
                break block34;
            }
            var3 = var2.method_7950(class_1792.class_9635.field_51353, (class_1657)this.mc.field_1724, (class_1836)class_1836.field_41070);
            var4 = var3.iterator();
            block19: while (true) {
                var9 = 779945761;
                while (true) {
                    block35: {
                        switch ((var9 + 150325059 ^ 208909943) + 970978231 - 1758348113 ^ 1096644055 ^ 63657485) {
                            case -1188314712: {
                                var10 = 0;
                                block21: while (true) {
                                    var9 = -777192905;
                                    block22: while (true) {
                                        switch (var9 - 1241603107 + 1395540698 - 1235881735 + 763039815 - 315355408 + 861914658) {
                                            case -830871246: {
                                                if (!this.rhg) {
                                                    var9 = 113868077;
                                                    continue block22;
                                                }
                                                this.rhg = false;
                                                this.msu = "";
                                                this.mc.field_1724.method_7346();
                                                break;
                                            }
                                            default: {
                                                if (var10 >= 44) {
                                                    var9 = -1058526167;
                                                    continue block22;
                                                }
                                                var5 = var1.method_7611(var10).method_7677();
                                                var9 = this.hvu(var5) != false ? -1739523344 : 584016685;
                                                while (true) {
                                                    switch (var9 + 1844387790 - 1057933585 + 1444099197 - 1352130749 ^ 494644509 ^ 914759325) {
                                                        default: {
                                                            ++var10;
                                                            continue block21;
                                                        }
                                                        case 427819363: {
                                                            return;
                                                        }
                                                        case 1407279567: {
                                                            this.tul = true;
                                                            this.hb = this.yz.fzg();
                                                            return;
                                                        }
                                                        case 2094448170: 
                                                    }
                                                    if (!var5.method_31574(this.sio.lpw()) || !this.tic(var5)) {
                                                        var9 = -1739523344;
                                                        continue;
                                                    }
                                                    if (this.tul) {
                                                        this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, var10, 1, this.vv.ax() != false ? class_1713.field_7794 : class_1713.field_7790, (class_1657)this.mc.field_1724);
                                                        this.zu = true;
                                                        this.gc = 60;
                                                        this.tul = false;
                                                        if (this.vv.ax()) {
                                                            var6 = var5.method_7950(class_1792.class_9635.field_51353, (class_1657)this.mc.field_1724, (class_1836)class_1836.field_41070);
                                                            var7 = this.qk(var6);
                                                            this.am(var5.method_7909(), var7, "");
                                                        }
                                                        var9 = -31324058;
                                                        continue;
                                                    }
                                                    var9 = 1136732114;
                                                }
                                            }
                                            case -46257814: {
                                                return;
                                            }
                                            case 341522998: {
                                                this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, 49, 1, class_1713.field_7794, (class_1657)this.mc.field_1724);
                                                this.hb = this.nqs.fzg();
                                            }
                                        }
                                        var9 = -273912735;
                                    }
                                    break;
                                }
                            }
                        }
                        if (!var4.hasNext()) break block35;
                        var11 = (class_2561)var4.next();
                        var12 = var11.toString();
                        var10002 = new StringBuilder("\u42bb\u82bd\u42bd\u82bd\ua2be\u62bf\u62be\u0240\u02b5\u82ba\u02be\u42bf\u62bf\u82bd\u62bd");
                        for (var10001 = 0; var10001 < 15; ++var10001) {
                            var26 = var10002.charAt(var10001) ^ 192;
                            var10005 = (var26 & 65532) >> 2;
                            var27 = ((var26 & 65532) >> 2 | var26 << 14) - 159;
                            var45 = (((var26 & 65532) >> 2 | var26 << 14) - 159 & 63488) >> 11;
                            var28 = (char)((((var10005 | var26 << 14) - 159 & 63488) >> 11 | ((var26 & 65532) >> 2 | var26 << 14) - 159 << 5) + 89);
                            var10002.setCharAt(var10001, (char)((var45 | var27 << 5) + 89));
                        }
                        if (!var12.contains(var10002.toString())) continue block19;
                        var10000 = var13 = var11.method_10866().toString();
                        var10001 = 0;
                        var10002 = new StringBuilder("\ue0be\u00c1\u20c1\u80be\ua0c0");
                        block25: while (true) {
                            var9 = -837163763;
                            while (true) {
                                block36: {
                                    switch ((var9 ^ 4363382 ^ 1595554221 ^ 72937746) - 1127674070 - 382161231 + 1628566132) {
                                        default: {
                                            var21 = var10002;
                                            if (var10001 < 5) {
                                                var35 = var10002.charAt(var10001) - 46 ^ 158;
                                                var38 = (char)((((((var35 & 65504) >> 5 | var35 << 11) & 65504) >> 5 | ((var35 & 65504) >> 5 | var35 << 11) << 11) & 65528) >> 3 | ((((var35 & 65504) >> 5 | var35 << 11) & 65504) >> 5 | ((var35 & 65504) >> 5 | var35 << 11) << 11) << 13);
                                                var10002.setCharAt(var10001, (char)((((((var35 & 65504) >> 5 | var35 << 11) & 65504) >> 5 | ((var35 & 65504) >> 5 | var35 << 11) << 11) & 65528) >> 3 | ((((var35 & 65504) >> 5 | var35 << 11) & 65504) >> 5 | ((var35 & 65504) >> 5 | var35 << 11) << 11) << 13));
                                                ++var10001;
                                                continue block25;
                                            }
                                            var9 = 1207079914;
                                            break;
                                        }
                                        case -1433471142: {
                                            var21 = var10002;
                                            if (var10001 >= 5) ** GOTO lbl106
                                            var31 = var10002.charAt(var10001) - 163 - 0 ^ 48;
                                            var32 = (char)(((var31 & 65520) >> 4 | var31 << 12) + 74);
                                            var10002.setCharAt(var10001, (char)(((var31 & 65520) >> 4 | var31 << 12) + 74));
                                            ++var10001;
                                            break block36;
lbl106:
                                            // 1 sources

                                            var9 = -1308080774;
                                        }
                                    }
                                    switch (((var9 ^ 1164236339 ^ 604273604 ^ 825831164) + 1992332884 ^ 167964570) + 216620688) {
                                        case -1856854209: {
                                            if (var10000.contains(var21.toString())) break block19;
                                            var10000 = var12;
                                            var10001 = 0;
                                            var10002 = new StringBuilder("\u0383\u0273\u0263\u0333\u0223");
                                            break;
                                        }
                                        default: {
                                            if (var10000.contains(var21.toString())) ** break;
                                            continue block19;
                                            break block19;
                                        }
                                    }
                                }
                                var9 = -126149694;
                            }
                            break;
                        }
                    }
                    var9 = 501857592;
                }
                break;
            }
            this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, 47, 1, class_1713.field_7794, (class_1657)this.mc.field_1724);
            this.hb = 5;
        }
    }

    public void bu(class_1707 var1) {
        int var6 = -682241417;
        class_1799 var2 = var1.method_7611(13).method_7677();
        if (this.hvu(var2)) {
            if (this.rhg) {
                this.rhg = false;
                this.msu = "";
            }
            var6 = 1318177759;
        } else {
            var6 = 1483731467;
        }
        block5: while (true) {
            switch ((var6 + 1745658370 - 1376245603 ^ 0x674EB02C ^ 0x469D1E5C) - 1081757403 ^ 0x2E2908B7) {
                case 554027848: {
                    if (this.tic(var2)) {
                        this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, 15, 1, class_1713.field_7794, (class_1657)this.mc.field_1724);
                        this.hb = 20;
                        List var3 = var2.method_7950(class_1792.class_9635.field_51353, (class_1657)this.mc.field_1724, (class_1836)class_1836.field_41070);
                        double var4 = this.qk(var3);
                        this.am(var2.method_7909(), var4, "");
                    }
                    var6 = 1558387652;
                    continue block5;
                }
                case 719577476: {
                    this.mc.field_1724.method_7346();
                    this.hb = 10;
                    return;
                }
                case 1016131983: {
                    if (this.rhg) {
                        this.rhg = false;
                        this.msu = "";
                    }
                    var6 = 1837771768;
                    continue block5;
                }
            }
            break;
        }
    }

    /*
     * Unable to fully structure code
     */
    public double qk(List var1) {
        var20 = null;
        var12 = -870863627;
        var12 = var1 != null && var1.isEmpty() == false ? 1428517971 : 1461049080;
        switch ((var12 ^ 945159693 ^ 529311551 ^ 2140462416) - 1488980385 + 856639250 + 1499133409) {
            case 1091773315: {
                var2 = var1.iterator();
                block12: while (true) {
                    var12 = -749215395;
                    block13: while (true) {
                        switch (((var12 ^ 493074109) - 1679296950 + 1062443150 ^ 1466733533 ^ 1282575259) - 211294159) {
                            case -1512446161: {
                                if (!var2.hasNext()) ** GOTO lbl62
                                var3 = (class_2561)var2.next();
                                var10000 = var4 = var3.getString();
                                var10001 = 0;
                                var10002 = new StringBuilder("\u019b\u01b2\u01dc\u019c\u01a1\u019d\u01e3\u01e5\u01dc\u01d6\u01d8\u01cf\u01e6\u019d\u01ad\u01cf\u01e6\u019d\u01cf\u0197\u01b2\u01a1\u019d");
                                block14: while (true) {
                                    var12 = 1400773894;
                                    while (true) {
                                        switch ((var12 - 737932325 - 1875116373 ^ 1924398791) - 873526353 + 985774452 ^ 1956430794) {
                                            default: {
                                                var19 = var10002;
                                                if (var10001 >= 4) ** GOTO lbl29
                                                var35 = var10002.charAt(var10001);
                                                var38 = (char)(((((((var35 & '\u0000') >> 16 | var35 << 0) ^ 221) + 44 & 0) >> 16 | (((var35 & '\u0000') >> 16 | var35 << 0) ^ 221) + 44 << 0) & 0) >> 16 | (((((var35 & '\u0000') >> 16 | var35 << 0) ^ 221) + 44 & 0) >> 16 | (((var35 & '\u0000') >> 16 | var35 << 0) ^ 221) + 44 << 0) << 0);
                                                var10002.setCharAt(var10001, (char)(((((((var35 & '\u0000') >> 16 | var35 << 0) ^ 221) + 44 & 0) >> 16 | (((var35 & '\u0000') >> 16 | var35 << 0) ^ 221) + 44 << 0) & 0) >> 16 | (((((var35 & '\u0000') >> 16 | var35 << 0) ^ 221) + 44 & 0) >> 16 | (((var35 & '\u0000') >> 16 | var35 << 0) ^ 221) + 44 << 0) << 0));
                                                ++var10001;
                                                ** GOTO lbl60
lbl29:
                                                // 1 sources

                                                var12 = 1468833597;
                                                break;
                                            }
                                            case -1088266844: {
                                                var19 = var10002;
                                                if (var10001 < 23) {
                                                    var28 = var10002.charAt(var10001);
                                                    var31 = (char)(((((((var28 & '\u0000') >> 16 | var28 << 0) & 0) >> 16 | ((var28 & '\u0000') >> 16 | var28 << 0) << 0) - 167 & 0) >> 16 | ((((var28 & '\u0000') >> 16 | var28 << 0) & 0) >> 16 | ((var28 & '\u0000') >> 16 | var28 << 0) << 0) - 167 << 0) - 204);
                                                    var10002.setCharAt(var10001, (char)(((((((var28 & '\u0000') >> 16 | var28 << 0) & 0) >> 16 | ((var28 & '\u0000') >> 16 | var28 << 0) << 0) - 167 & 0) >> 16 | ((((var28 & '\u0000') >> 16 | var28 << 0) & 0) >> 16 | ((var28 & '\u0000') >> 16 | var28 << 0) << 0) - 167 << 0) - 204));
                                                    ++var10001;
                                                    continue block14;
                                                }
                                                var12 = 1067901402;
                                            }
                                        }
                                        switch ((var12 + 87868064 ^ 1351041340) - 1361565189 - 1256022297 - 211829981 + 699091090) {
                                            case -1923879560: {
                                                var5 = var10000.replaceAll(var19.toString(), "");
                                                var20 = new StringBuilder("\ufb95\ufcc9\ufc65\ufc85\ufc61\ufb89\ufb95\ufcd9\ufd4d\ufc65\ufd1d\ufcc9\ufc65\ufc85\ufc61\ufb89\ufb91\ufcd9\ufb91\ufc65\ufe29\ufb8d\ufb95\ufcc9\ufd09\ufca1\ufced\ufcc5\ufc61\ufb91\ufcd9");
                                                for (var17 = 0; var17 < 31; ++var17) {
                                                    var25 = var20.charAt(var17) + 170;
                                                    var26 = (char)((((var25 & 65532) >> 2 | var25 << 14) ^ 51) + 169 + 67);
                                                    var20.setCharAt(var17, (char)((((var25 & 65532) >> 2 | var25 << 14) ^ 51) + 169 + 67));
                                                }
                                                var6 = Pattern.compile(var20.toString(), 2);
                                                var7 = var6.matcher(var5);
                                                if (!var7.find()) continue block12;
                                                var8 = var7.group(1);
                                                var9 = var7.group(2) != null ? var7.group(2).toUpperCase() : "";
                                                return AuctionSniper.uqp(var8 + var9);
                                            }
                                        }
                                        if (var10000.matches(var19.toString())) ** break;
                                        continue block12;
                                        var10000 = var4;
                                        var10001 = 0;
                                        var10002 = new StringBuilder("\u00f2\u00dd\uff25\u00ec");
lbl60:
                                        // 2 sources

                                        var12 = 590315820;
                                    }
                                    break;
                                }
lbl62:
                                // 1 sources

                                var12 = 810788237;
                                continue block13;
                            }
                        }
                        break;
                    }
                    break;
                }
                return -1.0;
            }
        }
        return -1.0;
    }

    public boolean tic(class_1799 var1_1) {
        int var10_9 = 1254244640;
        Iterator iter2 = this.lfv.he().iterator();
        var10_9 = 1748725269;
        List list2 = null;
        double var3_3 = 0.0;
        double var5_5 = 0.0;
        SelectOption var3_4 = null;
        int var7_6 = 0;
        String var9_8 = null;
        int var8_7 = 0;
        class_746 v0 = null;
        StringBuilder v1 = null;
        PrintStream v2 = null;
        StringBuilder v3 = null;
        int v4 = 0;
        StringBuilder v5 = null;
        char v6 = '\u0000';
        int v7 = 0;
        int v8 = 0;
        int v9 = 0;
        StringBuilder v10 = null;
        int v11 = 0;
        int v12 = 0;
        int v13 = 0;
        int v14 = 0;
        int v15 = 0;
        int v16 = 0;
        block23: while (true) {
            switch (((var10_9 + 1500869296 ^ 0x7487341A) - 574421781 ^ 0x4ACDF208) + 1998987962 ^ 0x1BD4E1AC) {
                case -1173450212: {
                    iter2 = this.rlh.he().iterator();
                    var10_9 = -1303990280;
                    continue block23;
                }
                case -1519500881: {
                    list2 = var1_1.method_7950(class_1792.class_9635.field_51353, (class_1657)this.mc.field_1724, (class_1836)class_1836.field_41070);
                    var3_3 = this.qk(list2) / (double)var1_1.method_7947();
                    var5_5 = AuctionSniper.uqp(this.feh.kk());
                    boolean skip844 = false;
                    boolean go615 = true;
                    if (var5_5 != -1.0) {
                        var10_9 = 470562980;
                    } else if (this.mc.field_1724 == null) {
                        var10_9 = -433222765;
                    } else {
                        v0 = this.mc.field_1724;
                        v9 = 0;
                        v10 = new StringBuilder("\u96fd\ubefe\ufeff\u56fe\ueefe\u96fe\uaefe\u4efc\ucefd\u1eff\u96fe\ua6fe\ub6fe");
                        var10_9 = 1373988205;
                        skip844 = true;
                        go615 = false;
                    }
                    block24: while (true) {
                        if (go615) {
                            go615 = false;
                            block25: while (true) {
                                switch ((var10_9 ^ 0x12EC521F ^ 0x65DB71E2 ^ 0x31DDE864 ^ 0x4EEC2621) - 1795673465 + 1051219768) {
                                    case -1629248380: {
                                        if (!(var3_3 <= var5_5)) {
                                            var10_9 = 1063046586;
                                            continue block25;
                                        }
                                        return true;
                                    }
                                    case -602000771: {
                                        this.setEnabled(false);
                                        return false;
                                    }
                                    case -1043599382: {
                                        this.setEnabled(false);
                                        return false;
                                    }
                                    case 184199617: {
                                        return false;
                                    }
                                }
                                if (var3_3 != -1.0) {
                                    var10_9 = -1018824835;
                                    continue;
                                }
                                if (this.mc.field_1724 != null) break;
                                var10_9 = 8078598;
                            }
                            v0 = this.mc.field_1724;
                            v9 = 0;
                            v10 = new StringBuilder("\u2549\ub949?\u8549\ub149\ua549\u9149\u8144\u0549\ud549\u8d49\ud149\ua549\ubd49\ub949\u8144\u2549\ud149\u9549\ub549\u8144\u4149\uc949\ua549\u8d49\u9549");
                        }
                        block26: while (true) {
                            if (!skip844) {
                                var10_9 = -1675341297;
                            }
                            skip844 = false;
                            switch (var10_9 - 221317934 - 1780030812 - 1841247070 - 309587926 + 974571804 - 1702683884) {
                                case 2034297473: {
                                    v1 = v10;
                                    v12 = v11 = 26;
                                    v13 = v9;
                                    if (v9 >= v11) {
                                        var10_9 = 1190267567;
                                        break block26;
                                    }
                                    v14 = (v1.charAt(v13) - 111 ^ 0x42) + 67 ^ 0xDA;
                                    v1.setCharAt(v13, (char)((v14 & 0xFC00) >> 10 | v14 << 6));
                                    v10 = v1;
                                    v9 = v13 + 1;
                                    continue block26;
                                }
                                default: {
                                    v1 = v10;
                                    v12 = v15 = 13;
                                    v13 = v9;
                                    if (v9 >= v15) {
                                        var10_9 = 1712653816;
                                        break block26;
                                    }
                                    v16 = v1.charAt(v13) + 99 + 164;
                                    v1.setCharAt(v13, (char)((((v16 & 0xF800) >> 11 | v16 << 5) ^ 4) - 78));
                                    v10 = v1;
                                    v9 = v13 + 1;
                                    var10_9 = 1373988205;
                                    skip844 = true;
                                    continue block26;
                                }
                            }
                            break;
                        }
                        switch (((var10_9 ^ 0x30EAB5A0 ^ 0x20BF33F6) + 754635481 - 1979274678 ^ 0x4BCE1F0D) + 11991192) {
                            case 1732450420: {
                                v0.method_7353(class_2561.method_30163((String)v1.toString()), true);
                                var10_9 = -433222765;
                                go615 = true;
                                continue block24;
                            }
                        }
                        v0.method_7353(class_2561.method_30163((String)v1.toString()), true);
                        var7_6 = 0;
                        while (true) {
                            if (var7_6 >= list2.size() - 1) {
                                var10_9 = 8078598;
                                go615 = true;
                                continue block24;
                            }
                            v2 = System.out;
                            var9_8 = ((class_2561)list2.get(var7_6)).getString();
                            var8_7 = var7_6;
                            v3 = new StringBuilder().append(var8_7);
                            v5 = new StringBuilder("\uf41f\uf77f");
                            for (v4 = 0; v4 < 2; ++v4) {
                                v6 = v5.charAt(v4);
                                v7 = (v6 & 0xFFF8) >> 3 | v6 << 13;
                                v8 = (v7 & 0) >> 16 | v7 << 0;
                                v5.setCharAt(v4, (char)((((v8 & 0xFFFE) >> 1 | v8 << 15) ^ 0xA2) + 75));
                            }
                            v2.println(v3.append(v5.toString()).append(var9_8).toString());
                            ++var7_6;
                        }
                        break;
                    }
                }
                case 1418309584: {
                    if (!iter2.hasNext()) {
                        var10_9 = -1665386663;
                        continue block23;
                    }
                    var3_4 = (SelectOption)iter2.next();
                    if (var3_4.fp(var1_1)) {
                        var10_9 = 990191290;
                        switch ((var10_9 + 463077880 + 1211532946 + 1067183836 ^ 0x58868FF8 ^ 0x42297A9F) - 1351762554) {
                            case 1951146189: {
                                var10_9 = 1748725269;
                                continue block23;
                            }
                        }
                        var10_9 = -1303990280;
                        continue block23;
                    }
                    return false;
                }
            }
            if (!iter2.hasNext()) {
                var10_9 = 27020188;
                continue;
            }
            var3_4 = (SelectOption)iter2.next();
            if (var3_4.fp(var1_1)) {
                return false;
            }
            var10_9 = 1504109876;
            switch ((var10_9 + 463077880 + 1211532946 + 1067183836 ^ 0x58868FF8 ^ 0x42297A9F) - 1351762554) {
                case 1951146189: {
                    var10_9 = 1748725269;
                    continue block23;
                }
            }
            var10_9 = -1303990280;
        }
    }

    public String eye(double var1) {
        StringBuilder var10001;
        int var10000;
        StringBuilder var7 = null;
        int var3 = 1299737939;
        if (var1 >= 1.0E9) {
            var10000 = 0;
            var10001 = new StringBuilder("\u2dab\u2eeb\u27eb\u3ceb\u33eb");
            var3 = -668873801;
        } else {
            var3 = 770008033;
            block14: while (true) {
                switch (((var3 ^ 0x4D9FE3F ^ 0x25C7D753 ^ 0x2900266C) - 29183590 ^ 0x18AE24E2) + 154249192) {
                    case -1778137298: {
                        if (var1 >= 1000.0) {
                            var10000 = 0;
                            var10001 = new StringBuilder("\u02d1\u02f5\u0325\u03d5\u0389");
                            var3 = 2073189436;
                            break block14;
                        }
                        var3 = 1488504757;
                        continue block14;
                    }
                    default: {
                        if (var1 >= 1000000.0) {
                            var10000 = 0;
                            var10001 = new StringBuilder("\u256d\u496d\u596d\u296e\uc56d");
                            var3 = 2018365950;
                            break block14;
                        }
                        var3 = -1641577206;
                        continue block14;
                    }
                    case 1601767061: {
                        var10000 = 0;
                        var10001 = new StringBuilder("\u00b2\u00c4\u00cc\u0134");
                        var3 = -264058792;
                        break block14;
                    }
                }
                break;
            }
        }
        block15: while (true) {
            switch (((var3 - 2092774765 ^ 0x53C71148) - 233823901 + 1215699513 ^ 0x7103D51A) - 624871344) {
                case 109879925: {
                    var7 = var10001;
                    if (var10000 >= 4) {
                        var3 = -1398103181;
                        break block15;
                    }
                    char var23 = var10001.charAt(var10000);
                    int var42 = (var23 & 0xFFFF) >> 0;
                    int var24 = (var23 & 0xFFFF) >> 0 | var23 << 16;
                    int var43 = (((var23 & 0xFFFF) >> 0 | var23 << 16) & 0xFFFE) >> 1;
                    var23 = (char)((((var42 | var23 << 16) & 0xFFFE) >> 1 | ((var23 & 0xFFFF) >> 0 | var23 << 16) << 15) + 165 - 84 - 133);
                    var10001.setCharAt(var10000, (char)((var43 | var24 << 15) + 165 - 84 - 133));
                    ++var10000;
                    var3 = -264058792;
                    continue block15;
                }
                case 216747988: {
                    var7 = var10001;
                    if (var10000 >= 5) {
                        var3 = -927321857;
                        break block15;
                    }
                    int var17 = var10001.charAt(var10000) + 21;
                    char var20 = (char)(((((((var17 & 0xF000) >> 12 | var17 << 4) & 0xFFE0) >> 5 | ((var17 & 0xF000) >> 12 | var17 << 4) << 11) & 0xFFE0) >> 5 | ((((var17 & 0xF000) >> 12 | var17 << 4) & 0xFFE0) >> 5 | ((var17 & 0xF000) >> 12 | var17 << 4) << 11) << 11) ^ 0x92);
                    var10001.setCharAt(var10000, (char)(((((((var17 & 0xF000) >> 12 | var17 << 4) & 0xFFE0) >> 5 | ((var17 & 0xF000) >> 12 | var17 << 4) << 11) & 0xFFE0) >> 5 | ((((var17 & 0xF000) >> 12 | var17 << 4) & 0xFFE0) >> 5 | ((var17 & 0xF000) >> 12 | var17 << 4) << 11) << 11) ^ 0x92));
                    ++var10000;
                    var3 = -668873801;
                    continue block15;
                }
                case 1855935679: {
                    var7 = var10001;
                    if (var10000 >= 5) {
                        var3 = 1762375025;
                        break block15;
                    }
                    int var12 = var10001.charAt(var10000) + 209;
                    int var10004 = (var12 & 0xFFC0) >> 6;
                    int var13 = ((var12 & 0xFFC0) >> 6 | var12 << 10) - 25;
                    int var38 = (((var12 & 0xFFC0) >> 6 | var12 << 10) - 25 & 0xFFF0) >> 4;
                    char var14 = (char)((((var10004 | var12 << 10) - 25 & 0xFFF0) >> 4 | ((var12 & 0xFFC0) >> 6 | var12 << 10) - 25 << 12) + 158);
                    var10001.setCharAt(var10000, (char)((var38 | var13 << 12) + 158));
                    ++var10000;
                    var3 = 2018365950;
                    continue block15;
                }
                default: {
                    var7 = var10001;
                    if (var10000 >= 5) {
                        var3 = 333008144;
                        break block15;
                    }
                    int var28 = var10001.charAt(var10000) - 109;
                    char var29 = (char)(((var28 & 0xFFFC) >> 2 | var28 << 14) + 8 ^ 0x40 ^ 0xC4);
                    var10001.setCharAt(var10000, (char)(((var28 & 0xFFFC) >> 2 | var28 << 14) + 8 ^ 0x40 ^ 0xC4));
                    ++var10000;
                    var3 = 2073189436;
                    continue block15;
                }
            }
            break;
        }
        switch ((var3 ^ 0x60D814AC ^ 0x4466D29A ^ 0x2B74FDBC) + 713796612 - 158693725 ^ 0x2000FB84) {
            default: {
                return String.format(var7.toString(), var1 / 1000000.0);
            }
            case -930691688: {
                return String.format(var7.toString(), var1 / 1.0E9);
            }
            case -462016476: {
                return String.format(var7.toString(), var1);
            }
            case 489247429: 
        }
        return String.format(var7.toString(), var1 / 1000.0);
    }

    public void am(class_1792 var1, double var2, String var4) {
        String var10001;
        block10: {
            AuctionSniper var10000;
            int var6;
            block11: {
                block8: {
                    block9: {
                        var6 = -1330689854;
                        String var5 = this.tq.kk();
                        var6 = var5 != null && !var5.isEmpty() ? -966582740 : -1482392605;
                        switch ((var6 - 2036590899 + 1848961191 ^ 0x3C83F6F9 ^ 0x3E5A54E3 ^ 0x14D92C23) - 1186038172) {
                            default: {
                                return;
                            }
                            case 1719865853: 
                        }
                        var10000 = this;
                        if (var1 == null) break block8;
                        this.chy = var1;
                        this.qz = var2;
                        var10000 = this;
                        if (var4 == null) break block9;
                        var10001 = var4;
                        break block10;
                    }
                    var6 = -1391161330;
                    break block11;
                }
                var6 = -1633742382;
            }
            block6: while (true) {
                switch (var6 - 2046708796 + 60894385 - 381238740 - 1873217312 - 423625092 + 2144117710) {
                    case 141447069: {
                        var10000.chy = class_1802.field_8162;
                        this.qz = var2;
                        var10000 = this;
                        if (var4 != null) {
                            var10001 = var4;
                            break block6;
                        }
                        var6 = -1391161330;
                        continue block6;
                    }
                    default: {
                        var10001 = "";
                        break block6;
                    }
                }
                break;
            }
        }
        var10000.zxs = var10001;
        this.nzf = this.mp();
        this.sn = 80;
        this.lkd = true;
    }

    public Map mp() {
        int var5 = 1137418444;
        HashMap<String, Integer> var1 = new HashMap<String, Integer>();
        if (this.mc.field_1724 == null) {
            return var1;
        }
        int var2 = 0;
        block6: while (true) {
            var5 = -560383597;
            while (true) {
                switch ((var5 - 744301247 + 1755172866 - 1061524735 ^ 0x7BB68D8C) - 301783124 + 1734472069) {
                    default: {
                        return var1;
                    }
                    case -175639156: 
                }
                if (var2 < this.mc.field_1724.method_31548().method_5439()) {
                    class_1799 var3 = this.mc.field_1724.method_31548().method_5438(var2);
                    var5 = var3 != null ? (var3.method_31574(class_1802.field_8162) ? 191719037 : -2075036172) : 191719037;
                    block8: while (true) {
                        switch ((var5 - 252280307 - 1449881032 ^ 0x30E54239 ^ 0x209DA89A) - 728027897 ^ 0x5B2CA4E2) {
                            case -1206703805: {
                                String var4 = var3.method_7909().toString();
                                var1.put(var4, var1.getOrDefault(var4, 0) + var3.method_7947());
                                var5 = 191719037;
                                continue block8;
                            }
                        }
                        break;
                    }
                    ++var2;
                    continue block6;
                }
                var5 = 300906850;
            }
            break;
        }
    }

    public boolean tbu(class_1792 var1) {
        int var6 = -2090133105;
        var6 = this.mc.field_1724 != null && var1 != null && var1 != class_1802.field_8162 ? -723849158 : 1327903681;
        switch ((var6 ^ 0x792127E8) + 323492899 - 1330798238 + 1587584385 - 807664386 + 1193612174) {
            case -409777308: {
                Map var2 = this.mp();
                String var3 = var1.toString();
                int var4 = this.nzf.getOrDefault(var3, 0);
                int var5 = var2.getOrDefault(var3, 0);
                return var5 > var4;
            }
        }
        return false;
    }

    public class_1799 lcv(class_1792 var1) {
        int var4 = -710781457;
        var4 = this.mc.field_1724 != null && var1 != null ? 1616432493 : -1823051346;
        switch (var4 + 1372905819 - 1444167876 + 962147320 - 452303503 - 1480231853 ^ 0x5BB1378A) {
            default: {
                return null;
            }
            case 2045987914: 
        }
        int var2 = 0;
        block6: while (true) {
            var4 = 1536105825;
            block7: while (true) {
                switch (((var4 + 1332687384 ^ 0x51691D5) + 495157555 ^ 0x5C96EE82 ^ 0x4DDBC0D9) - 638371383) {
                    default: {
                        if (var2 < this.mc.field_1724.method_31548().method_5439()) {
                            class_1799 var3 = this.mc.field_1724.method_31548().method_5438(var2);
                            if (var3 != null && var3.method_7909() == var1 && !var3.method_31574(class_1802.field_8162)) {
                                return var3;
                            }
                            ++var2;
                            continue block6;
                        }
                        var4 = -1972509741;
                        continue block7;
                    }
                    case -990550797: 
                }
                break;
            }
            break;
        }
        return null;
    }

    public void dus(class_1799 param1, double param2, String param4) {
    }

    public void vw() {
        this.hb = 0;
        this.tul = false;
        this.tj = 0L;
        this.daz.clear();
        this.kgi = false;
        this.rhg = false;
        this.zu = false;
        this.cde = false;
        this.gr = false;
        this.gc = 0;
        this.sfa = -1;
        this.msu = "";
        this.lkd = false;
        this.nzf = Collections.emptyMap();
    }

    public boolean hvu(class_1799 var1) {
        int var3 = 855046885;
        var3 = var1 != null && !var1.method_7960() ? -890881877 : -2139713323;
        switch ((var3 - 608676601 ^ 0x24C84B3F) - 1920846865 + 298541589 - 53060114 + 1694647036) {
            case -2088960645: {
                String var2 = var1.method_7909().toString().toLowerCase();
                StringBuilder var10002 = new StringBuilder("\u6c15\u4015\u7415\u5015\u4c15\u3415\u6815\u1c15\u2815\u5c15\u8015");
                for (int var10001 = 0; var10001 < 11; ++var10001) {
                    int var7 = (var10002.charAt(var10001) ^ 0xAF) - 183;
                    char var8 = (char)(((var7 & 0xFC00) >> 10 | var7 << 6) - 102 - 2);
                    var10002.setCharAt(var10001, (char)(((var7 & 0xFC00) >> 10 | var7 << 6) - 102 - 2));
                }
                return var2.contains(var10002.toString());
            }
        }
        return false;
    }

    public static native void guard();

    public Boolean jvp() {
        return this.jb.zke(PriceMode.anf);
    }

    public static void stj(DiscordWebhook pty2) {
        int n2 = -1739089692;
        try {
            while (true) {
                n2 = -436232992;
                switch ((n2 ^ 0x5A0A6FD6) - 193805989 + 1118107706 + 426857185 + 2085049819 + 1495966583) {
                    case 181931183: {
                        return;
                    }
                }
                pty2.po();
                n2 = -1093179087;
            }
        }
        catch (IOException iOException) {
            return;
        }
    }

    public List vl() {
        int v3 = 0;
        int v4 = 0;
        char v8 = '\u0000';
        int v9 = 0;
        int v14 = 0;
        int var15_1 = -1071525993;
        int var1_2 = 0;
        int var11_4 = 0;
        StringBuilder v0 = null;
        int v1 = 0;
        StringBuilder v2 = null;
        String var2_5 = null;
        HttpRequest.Builder v5 = null;
        int v6 = 0;
        StringBuilder v7 = null;
        String v10 = null;
        String var12_6 = null;
        StringBuilder v11 = null;
        int v12 = 0;
        StringBuilder v13 = null;
        HttpRequest.Builder v15 = null;
        int v16 = 0;
        StringBuilder v17 = null;
        int v18 = 0;
        char v19 = '\u0000';
        StringBuilder v20 = null;
        String v21 = null;
        class_746 v22 = null;
        StringBuilder v23 = null;
        StringBuilder v24 = null;
        int v25 = 0;
        int v26 = 0;
        StringBuilder v27 = null;
        class_746 v28 = null;
        StringBuilder v29 = null;
        int v30 = 0;
        StringBuilder v31 = null;
        char v32 = '\u0000';
        int v33 = 0;
        int v34 = 0;
        int v35 = 0;
        HttpRequest var3_9 = null;
        HttpResponse<String> var4_10 = null;
        int var13_11 = 0;
        String var14_16 = null;
        ArrayList var5_7 = null;
        JsonObject var5_8 = null;
        int v36 = 0;
        StringBuilder v37 = null;
        char v38 = '\u0000';
        JsonArray var6_12 = null;
        ArrayList<JsonObject> var7_13 = null;
        Iterator var8_14 = null;
        JsonElement var9_15 = null;
        int v39 = 0;
        int v40 = 0;
        int v41 = 0;
        int v42 = 0;
        char v43 = '\u0000';
        int v44 = 0;
        try {
            var1_2 = 1;
            var11_4 = 1;
            v0 = new StringBuilder();
            v2 = new StringBuilder("\uffc7\uffef\uffef\uffd7\uffed\ufe63\ufe55\ufe55\ufe31\uffd7\uffc1\ufe5b\uffcf\uffd5\ufe5b\ufe69\uffef\ufe6d\ufe59\uffd7\ufe5b\ufe5b\uffc9\uffef\ufe55\ufe6b\ufe51\ufe55\ufe31\ufe69\ufe4d\uffef\uffc1\uffd5\ufe5b\ufe55\uffdf\uffc1\ufe6d\uffef\ufe55");
            for (v1 = 0; v1 < 41; ++v1) {
                v3 = (v2.charAt(v1) ^ 0xCD) + 157;
                v4 = (v3 & 0xFFC0) >> 6 | v3 << 10;
                v2.setCharAt(v1, (char)(((v4 & 0xF800) >> 11 | v4 << 5) + 149));
            }
            var2_5 = v0.append(v2.toString()).append(var11_4).toString();
            v5 = HttpRequest.newBuilder().uri(URI.create(var2_5));
            v7 = new StringBuilder("\u00d0\u00ea\u80e9\u80e3\u00e7\u80e8\u00e4\u80ec\u00e0\u80e9\u00e4\u00e7\u80e6");
            for (v6 = 0; v6 < 13; ++v6) {
                v8 = v7.charAt(v6);
                v9 = (v8 & 0xF000) >> 12 | v8 << 4;
                v7.setCharAt(v6, (char)(((v9 & 0xFFF8) >> 3 | v9 << 13) - 70 - 248 - 33));
            }
            v10 = v7.toString();
            var12_6 = this.jtw.kk();
            v11 = new StringBuilder();
            v13 = new StringBuilder("\u3b1a\u30da\u31da\u371a\u30da\u371a\u229a");
            for (v12 = 0; v12 < 7; ++v12) {
                v14 = (v13.charAt(v12) - 37 ^ 0x44) - 241;
                v13.setCharAt(v12, (char)(((v14 & 0xFFC0) >> 6 | v14 << 10) ^ 0xA5));
            }
            v15 = v5.header(v10, v11.append(v13.toString()).append(var12_6).toString());
            v16 = 0;
            v17 = new StringBuilder("\uff4c\uff38\uff3b\uff3d\uff32\uff3b\uff3d\ufefa\uff5d\uff86\uff39\uff32");
            var15_1 = -2004657877;
            block19: while (true) {
                switch ((var15_1 + 320659499 ^ 0x12A32E21) - 1772308670 + 532278534 - 1099454416 - 944499008) {
                    default: {
                        v27 = v17;
                        v40 = v39 = 12;
                        v41 = v16;
                        if (v16 >= v39) {
                            var15_1 = -48812736;
                            break;
                        }
                        v27.setCharAt(v41, (char)((v27.charAt(v41) + 32 ^ 0x22) + 184 + 248 - 187));
                        v17 = v27;
                        v16 = v41 + 1;
                        var15_1 = -2004657877;
                        continue block19;
                    }
                    case 735157265: {
                        v27 = v17;
                        v40 = v42 = 27;
                        v41 = v16;
                        if (v16 >= v42) {
                            var15_1 = -316348972;
                            break;
                        }
                        v43 = v27.charAt(v41);
                        v44 = (v43 & '\u0000') >> 16 | v43 << 0;
                        v27.setCharAt(v41, (char)((((v44 & 0xFFFC) >> 2 | v44 << 14) ^ 0x25) - 143 - 253));
                        v17 = v27;
                        v16 = v41 + 1;
                        var15_1 = -368101683;
                        continue block19;
                    }
                }
                switch ((var15_1 ^ 0xB11F514) - 521927981 - 1657077904 + 2139085455 + 1700087253 - 491119303) {
                    case 1001723956: {
                        v21 = v27.toString();
                        v20 = new StringBuilder("\u01f5\u0186\u0186\u01fa\u01fd\u01f3\u01f5\u0182\u01fd\u0187\u01f8\u01c7\u01fc\u0183\u0187\u01f8");
                        for (v18 = 0; v18 < 16; ++v18) {
                            v19 = v20.charAt(v18);
                            v20.setCharAt(v18, (char)((((v19 & 0xFFFF) >> 0 | v19 << 16) ^ 0xC7) - 25 - 138 - 46));
                        }
                        v15 = v15.header(v21, v20.toString());
                        v16 = 0;
                        v17 = new StringBuilder("\u0888\u062c\u0768\u0778\u076c\u0894\u062c\u078c\u0624\u062c\u076c\u0750\u0728\u0750\u077c\u0894\u0774\u0880\u0738\u0774\u0740\u0768\u0894\u0750\u0754\u062c\u08b0");
                        var15_1 = -368101683;
                        continue block19;
                    }
                }
                break;
            }
            var3_9 = v15.POST(HttpRequest.BodyPublishers.ofString(v27.toString())).build();
            var4_10 = this.qu.send(var3_9, HttpResponse.BodyHandlers.ofString());
            if (var4_10.statusCode() != 200) {
                if (this.lfc.ax() && this.mc.field_1724 != null) {
                    v22 = this.mc.field_1724;
                    var13_11 = var4_10.statusCode();
                    v23 = new StringBuilder();
                    v24 = new StringBuilder("\uff40\ufe7c\ufe5a\ufe49\ufe62\ufeb9\ufe5e\ufe6b\ufe6b\ufe88\ufe6b\ufeb3\ufeb9");
                    for (v25 = 0; v25 < 13; ++v25) {
                        v26 = v24.charAt(v25) + 220 + 219 ^ 0x86;
                        v24.setCharAt(v25, (char)(((v26 & 0) >> 16 | v26 << 0) ^ 0xD6));
                    }
                    v22.method_7353(class_2561.method_30163((String)v23.append(v24.toString()).append(var13_11).toString()), false);
                    var15_1 = 1100805285;
                } else {
                    var15_1 = 1100805285;
                }
            } else {
                var15_1 = 198466557;
            }
            switch ((var15_1 + 788212903 + 52737698 + 1179530553 + 14763469 ^ 0x6B85BDE5) + 619863640) {
                case -161723031: {
                    var5_7 = new ArrayList();
                    this.kgi = false;
                    return var5_7;
                }
            }
            var5_8 = (JsonObject)this.osk.fromJson(var4_10.body(), JsonObject.class);
            v37 = new StringBuilder("\u8027!()\u8024\u8028");
            for (v36 = 0; v36 < 6; ++v36) {
                v38 = v37.charAt(v36);
                v37.setCharAt(v36, (char)(((v38 & 0x8000) >> 15 | v38 << 1) + 146 - 201 + 203 - 113));
            }
            var6_12 = var5_8.getAsJsonArray(v37.toString());
            var7_13 = new ArrayList<JsonObject>();
            var8_14 = var6_12.iterator();
            boolean skip1259 = false;
            while (true) {
                if (!skip1259) {
                    var15_1 = -1447735893;
                }
                skip1259 = false;
                switch (((var15_1 + 1658154206 ^ 0x6EC8770C) + 1065067676 + 1602467626 ^ 0x2928CB4E) - 1879801243) {
                    case -1516893730: {
                        this.kgi = false;
                        return var7_13;
                    }
                }
                if (!var8_14.hasNext()) {
                    var15_1 = -1871963489;
                    skip1259 = true;
                    continue;
                }
                var9_15 = (JsonElement)var8_14.next();
                var7_13.add(var9_15.getAsJsonObject());
            }
        }
        catch (IOException | InterruptedException var1_3) {
            try {
                if (this.lfc.ax() && this.mc.field_1724 != null) {
                    v28 = this.mc.field_1724;
                    var14_16 = var1_3.getMessage();
                    v29 = new StringBuilder();
                    v31 = new StringBuilder("\uc2b9\uc288\u4280\u0284\u4282\u0298\u4281\u828c\u828c\uc28b\u828c\u829e\u0298");
                    for (v30 = 0; v30 < 13; ++v30) {
                        v32 = v31.charAt(v30);
                        v33 = (v32 & 0xF800) >> 11 | v32 << 5;
                        v34 = (v33 & 0xC000) >> 14 | v33 << 2;
                        v35 = ((v34 & 0xFC00) >> 10 | v34 << 6) ^ 0x52;
                        v31.setCharAt(v30, (char)((v35 & 0xF800) >> 11 | v35 << 5));
                    }
                    v28.method_7353(class_2561.method_30163((String)v29.append(v31.toString()).append(var14_16).toString()), false);
                }
                ArrayList catchList = new ArrayList();
                this.kgi = false;
                return catchList;
            }
            catch (Throwable var10_17) {
                this.kgi = false;
                throw var10_17;
            }
        }
    }

    public Boolean wx() {
        return this.jb.zke(PriceMode.iu);
    }

    private /* synthetic */ Object lambda$new$3() {
        return this.jb.zke(PriceMode.anf);
    }

    private /* synthetic */ Object lambda$new$2() {
        return this.jb.zke(PriceMode.iu);
    }

    private /* synthetic */ Object lambda$new$1() {
        return this.jb.zke(PriceMode.iu);
    }

    private /* synthetic */ Object lambda$new$0() {
        return this.jb.zke(PriceMode.iu);
    }

    static {
        Loader.init(AuctionSniper.class);
    }
}

