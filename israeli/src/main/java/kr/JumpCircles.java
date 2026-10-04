/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1011
 *  net.minecraft.class_1043
 *  net.minecraft.class_1044
 *  net.minecraft.class_2960
 *  net.minecraft.class_3532
 */
package kr;

import java.awt.AlphaComposite;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import kr.BooleanSetting;
import kr.ColorUtil;
import kr.EffectChain;
import kr.EventHandler;
import kr.JumpRecord;
import kr.KryptonColor;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.RenderPipelines;
import kr.Setting;
import kr.VertexBuilder;
import kr.WorldRenderEvent;
import kr.WorldTickEvent;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_1044;
import net.minecraft.class_2960;
import net.minecraft.class_3532;

public class JumpCircles
extends Module {
    public static class_2960 tm;
    public static boolean ow;
    public NumberSetting bki;
    public NumberSetting y;
    public NumberSetting jv;
    public NumberSetting id;
    public BooleanSetting mxj;
    public BooleanSetting if_;
    public List<JumpRecord> zgr;
    public boolean ss;

    /*
     * Unable to fully structure code
     */
    public JumpCircles() {
        super("", "", -1, ModuleCategory.RENDER);
        var1 = 2114619094;
        var10002 = new StringBuilder("\u8044nr\u8073\u805bIt\u8070y\u8075vq");
        for (var10001 = 0; var10001 < 12; ++var10001) {
            var42 = var10002.charAt(var10001);
            var45 = (char)((((((((var42 & '\u0000') >> 16 | var42 << 0) & 57344) >> 13 | ((var42 & '\u0000') >> 16 | var42 << 0) << 3) & 65532) >> 2 | ((((var42 & '\u0000') >> 16 | var42 << 0) & 57344) >> 13 | ((var42 & '\u0000') >> 16 | var42 << 0) << 3) << 14) ^ 188) + 21);
            var10002.setCharAt(var10001, (char)((((((((var42 & '\u0000') >> 16 | var42 << 0) & 57344) >> 13 | ((var42 & '\u0000') >> 16 | var42 << 0) << 3) & 65532) >> 2 | ((((var42 & '\u0000') >> 16 | var42 << 0) & 57344) >> 13 | ((var42 & '\u0000') >> 16 | var42 << 0) << 3) << 14) ^ 188) + 21));
        }
        var8 = var10002.toString();
        var47 = new StringBuilder("\udc00\u2801\u4c01\u2401\u2801\u5c01\u6001\u1400\u6401\u2801\u7401\u6401\u1400\u5c01\u3801\u4c01\u3001\u1400\u1801\u6401\u1400\u3c01\u6801\u4801\u5401\u1400\u5401\u5001\u6001\u3801\u6401\u3801\u5001\u4c01\u6001");
        for (var24 = 0; var24 < 35; ++var24) {
            var89 = var47.charAt(var24);
            var92 = (char)(((((((var89 & 65520) >> 4 | var89 << 12) & 32768) >> 15 | ((var89 & 65520) >> 4 | var89 << 12) << 1) & 65408) >> 7 | ((((var89 & 65520) >> 4 | var89 << 12) & 32768) >> 15 | ((var89 & 65520) >> 4 | var89 << 12) << 1) << 9) - 199 + 226);
            var47.setCharAt(var24, (char)(((((((var89 & 65520) >> 4 | var89 << 12) & 32768) >> 15 | ((var89 & 65520) >> 4 | var89 << 12) << 1) & 65408) >> 7 | ((((var89 & 65520) >> 4 | var89 << 12) & 32768) >> 15 | ((var89 & 65520) >> 4 | var89 << 12) << 1) << 9) - 199 + 226));
        }
        this.name = var8;
        this.description = var47.toString();
        var10000 = this;
        var10002 = new StringBuilder("\u3201\u3f80\u4f00\u4580\u6400\u3e00\u3f80\u4180\u4580");
        for (var10001 = 0; var10001 < 9; ++var10001) {
            var50 = var10002.charAt(var10001);
            var51 = (char)((((var50 & 65408) >> 7 | var50 << 9) - 101 ^ 254) - 6 ^ 183);
            var10002.setCharAt(var10001, (char)((((var50 & 65408) >> 7 | var50 << 9) - 101 ^ 254) - 6 ^ 183));
        }
        var11 = new NumberSetting(var10002.toString(), 0.5, 1.5, 1.0, 0.1);
        var28 = 0;
        var47 = new StringBuilder("\u7f4f\u3f59\u3f5b\u7f45\u7f58\u3f59\uff59\u3f57\u7f45\u3f56\ubf57\uff5a\u3f56\u7f58\ubf56\u3f5a\u7f45\u7f58\ubf55\u3f5a\u7f5a\u7f45\ubf57\uff59\u7f45\u3f5a\ubf56\u3f56\u3f59\uff59\u7f56\u3f5a");
        block17: while (true) {
            var1 = -1995640047;
            while (true) {
                block28: {
                    block29: {
                        switch (((var1 ^ 76098200) + 666448910 - 1287295185 ^ 1897615469) + 1854102855 - 1936756512) {
                            case -1648596539: {
                                var10002 = var47;
                                if (var28 >= 36) ** GOTO lbl43
                                var131 = var47.charAt(var28) - 126 ^ 139;
                                var180 = (var131 & 0) >> 16;
                                var132 = ((var131 & 0) >> 16 | var131 << 0) + 42;
                                var181 = (((var131 & 0) >> 16 | var131 << 0) + 42 & 65535) >> 0;
                                var133 = (char)(((var180 | var131 << 0) + 42 & 65535) >> 0 | ((var131 & 0) >> 16 | var131 << 0) + 42 << 16);
                                var47.setCharAt(var28, (char)(var181 | var132 << 16));
                                ++var28;
                                break block28;
lbl43:
                                // 1 sources

                                var1 = 1738546411;
                                break;
                            }
                            default: {
                                var10002 = var47;
                                if (var28 < 32) {
                                    var102 = var47.charAt(var28) + 240;
                                    var171 = (var102 & 49152) >> 14;
                                    var103 = ((var102 & 49152) >> 14 | var102 << 2) - 43;
                                    var172 = (((var102 & 49152) >> 14 | var102 << 2) - 43 & 0) >> 16;
                                    var104 = (char)((((var171 | var102 << 2) - 43 & 0) >> 16 | ((var102 & 49152) >> 14 | var102 << 2) - 43 << 0) - 139);
                                    var47.setCharAt(var28, (char)((var172 | var103 << 0) - 139));
                                    ++var28;
                                    continue block17;
                                }
                                var1 = 945532144;
                                break;
                            }
                            case 1284324194: {
                                var10002 = var47;
                                if (var28 >= 23) ** GOTO lbl66
                                var96 = var47.charAt(var28) + 28;
                                var99 = (char)(((((((var96 & 0) >> 16 | var96 << 0) ^ 64) & 65535) >> 0 | (((var96 & 0) >> 16 | var96 << 0) ^ 64) << 16) & 64512) >> 10 | (((((var96 & 0) >> 16 | var96 << 0) ^ 64) & 65535) >> 0 | (((var96 & 0) >> 16 | var96 << 0) ^ 64) << 16) << 6);
                                var47.setCharAt(var28, (char)(((((((var96 & 0) >> 16 | var96 << 0) ^ 64) & 65535) >> 0 | (((var96 & 0) >> 16 | var96 << 0) ^ 64) << 16) & 64512) >> 10 | (((((var96 & 0) >> 16 | var96 << 0) ^ 64) & 65535) >> 0 | (((var96 & 0) >> 16 | var96 << 0) ^ 64) << 16) << 6));
                                ++var28;
                                break block29;
lbl66:
                                // 1 sources

                                var1 = -1893960946;
                            }
                        }
                        switch ((var1 - 5258776 - 1426638132 - 918430155 ^ 1742663282) + 2053038653 - 49907397) {
                            case -599720195: {
                                var10000.y = var11.oih(var10002.toString());
                                var10002 = new StringBuilder("\u031c\u02b0\u02e0\u02c0\u029c");
                                for (var10001 = 0; var10001 < 5; ++var10001) {
                                    var77 = var10002.charAt(var10001);
                                    var80 = (char)(((((((var77 & '\u0000') >> 16 | var77 << 0) & 49152) >> 14 | ((var77 & '\u0000') >> 16 | var77 << 0) << 2) & 65520) >> 4 | ((((var77 & '\u0000') >> 16 | var77 << 0) & 49152) >> 14 | ((var77 & '\u0000') >> 16 | var77 << 0) << 2) << 12) + 29 ^ 165);
                                    var10002.setCharAt(var10001, (char)(((((((var77 & '\u0000') >> 16 | var77 << 0) & 49152) >> 14 | ((var77 & '\u0000') >> 16 | var77 << 0) << 2) & 65520) >> 4 | ((((var77 & '\u0000') >> 16 | var77 << 0) & 49152) >> 14 | ((var77 & '\u0000') >> 16 | var77 << 0) << 2) << 12) + 29 ^ 165));
                                }
                                this.jv = new NumberSetting(var10002.toString(), 0.0, 255.0, 150.0, 1.0);
                                var10000 = this;
                                var10002 = new StringBuilder("\u2a0c\u2e6c\u2d4c\u2dac\u246c\u2a0c\u2e6c\u2ccc\u2ccc\u2cec");
                                for (var10001 = 0; var10001 < 10; ++var10001) {
                                    var83 = var10002.charAt(var10001) ^ 108;
                                    var84 = (char)(((var83 & 65504) >> 5 | var83 << 11) + 192 - 215 - 233);
                                    var10002.setCharAt(var10001, (char)(((var83 & 65504) >> 5 | var83 << 11) + 192 - 215 - 233));
                                }
                                var11 = new NumberSetting(var10002.toString(), 0.0, 200.0, 60.0, 5.0);
                                var28 = 0;
                                var47 = new StringBuilder("\u0121\u014c\u013f\u013a\u013f\u0132\u014c\u014d\ufffb\u0140\u014b\u012e\u012e\u012f\ufffb\u0132\u014d\ufffb\u012f\u012e\u0134\u0141\u012e\u012e\u0140\ufffb\u014b\u012e\u0141\ufffb\u0140\u012e\u0130\u014c\u014d\u012f");
                                break block28;
                            }
                            case 867923230: {
                                var10000.id = var11.oih(var10002.toString());
                                var10000 = this;
                                var10002 = new StringBuilder("\udedc\u90dc\u9adc\u98dc\u12dc\uccdc\ub8dc\ubadc");
                                for (var10001 = 0; var10001 < 8; ++var10001) {
                                    var63 = var10002.charAt(var10001) - 220;
                                    var148 = (var63 & 64512) >> 10;
                                    var64 = (var63 & 64512) >> 10 | var63 << 6;
                                    var149 = (((var63 & 64512) >> 10 | var63 << 6) & 32768) >> 15;
                                    var65 = (char)((((var148 | var63 << 6) & 32768) >> 15 | ((var63 & 64512) >> 10 | var63 << 6) << 1) ^ 87 ^ 126);
                                    var10002.setCharAt(var10001, (char)((var149 | var64 << 1) ^ 87 ^ 126));
                                }
                                var16 = new BooleanSetting(var10002.toString(), true);
                                var34 = 0;
                                var47 = new StringBuilder("\u1521\u8121\u8d21\u9121\u7d20\ucd21\u9d21\u9121\u7d20\u8921\ua121\uc521\u8921\uad21\u9121\u7d20\ub921\ud521\u9121\uc521\u7d20\ua121\ucd21\uc921\u7d20\uad21\ua121\u9521\u9121\ucd21\ua121\ub121\u9121");
                                block22: while (true) {
                                    var1 = -1464998912;
                                    while (true) {
                                        switch ((var1 ^ 603070581) - 1191848386 + 280729965 + 128664835 - 961803144 + 1557741484) {
                                            case -2143173305: {
                                                var10002 = var47;
                                                if (var34 < 33) {
                                                    var121 = var47.charAt(var34);
                                                    var176 = (var121 & 49152) >> 14;
                                                    var122 = (var121 & 49152) >> 14 | var121 << 2;
                                                    var177 = (((var121 & 49152) >> 14 | var121 << 2) & 65472) >> 6;
                                                    var121 = ((var176 | var121 << 2) & 65472) >> 6 | ((var121 & 49152) >> 14 | var121 << 2) << 10;
                                                    var176 = ((var177 | var122 << 10) & 32768) >> 15;
                                                    var124 = (((var177 | var122 << 10) & 32768) >> 15 | var121 << 1) + 92;
                                                    var179 = ((((var177 | var122 << 10) & 32768) >> 15 | var121 << 1) + 92 & 65408) >> 7;
                                                    var125 = (char)(((var176 | var121 << 1) + 92 & 65408) >> 7 | (((var177 | var122 << 10) & 32768) >> 15 | var121 << 1) + 92 << 9);
                                                    var47.setCharAt(var34, (char)(var179 | var124 << 9));
                                                    ++var34;
                                                    continue block22;
                                                }
                                                var1 = 815040372;
                                                break;
                                            }
                                            default: {
                                                var10002 = var47;
                                                if (var34 >= 38) ** GOTO lbl132
                                                var112 = var47.charAt(var34);
                                                var115 = (char)(((((((var112 & 61440) >> 12 | var112 << 4) ^ 153) - 14 & 0) >> 16 | (((var112 & 61440) >> 12 | var112 << 4) ^ 153) - 14 << 0) & 65024) >> 9 | (((((var112 & 61440) >> 12 | var112 << 4) ^ 153) - 14 & 0) >> 16 | (((var112 & 61440) >> 12 | var112 << 4) ^ 153) - 14 << 0) << 7);
                                                var47.setCharAt(var34, (char)(((((((var112 & 61440) >> 12 | var112 << 4) ^ 153) - 14 & 0) >> 16 | (((var112 & 61440) >> 12 | var112 << 4) ^ 153) - 14 << 0) & 65024) >> 9 | (((((var112 & 61440) >> 12 | var112 << 4) ^ 153) - 14 & 0) >> 16 | (((var112 & 61440) >> 12 | var112 << 4) ^ 153) - 14 << 0) << 7));
                                                ++var34;
                                                ** GOTO lbl152
lbl132:
                                                // 1 sources

                                                var1 = -238876728;
                                            }
                                        }
                                        switch ((var1 - 355655452 - 376536588 + 1762665752 - 1714700249 ^ 1866407566) + 263684470) {
                                            default: {
                                                var10000.if_ = var16.aud(var10002.toString());
                                                this.zgr = new ArrayList<JumpRecord>();
                                                this.ss = true;
                                                this.addSettings(new Setting[]{this.bki, this.y, this.jv, this.id, this.mxj, this.if_});
                                                return;
                                            }
                                            case 2024444539: 
                                        }
                                        var10000.mxj = var16.aud(var10002.toString());
                                        var10000 = this;
                                        var10002 = new StringBuilder("\u3db3\u4053\u4193\u4073\u4113\u40b3");
                                        for (var10001 = 0; var10001 < 6; ++var10001) {
                                            var71 = var10002.charAt(var10001) + 45;
                                            var74 = (char)((((((var71 & 65472) >> 6 | var71 << 10) - 206 & 32768) >> 15 | ((var71 & 65472) >> 6 | var71 << 10) - 206 << 1) & 65535) >> 0 | ((((var71 & 65472) >> 6 | var71 << 10) - 206 & 32768) >> 15 | ((var71 & 65472) >> 6 | var71 << 10) - 206 << 1) << 16);
                                            var10002.setCharAt(var10001, (char)((((((var71 & 65472) >> 6 | var71 << 10) - 206 & 32768) >> 15 | ((var71 & 65472) >> 6 | var71 << 10) - 206 << 1) & 65535) >> 0 | ((((var71 & 65472) >> 6 | var71 << 10) - 206 & 32768) >> 15 | ((var71 & 65472) >> 6 | var71 << 10) - 206 << 1) << 16));
                                        }
                                        var16 = new BooleanSetting(var10002.toString(), true);
                                        var34 = 0;
                                        var47 = new StringBuilder("\u7a69\u7d09\u7e49\u7d29\u7dc9\u7d69\u7409\u7e89\u7d09\u7ca9\u7409\u7c69\u7d29\u7e49\u7c69\u7d89\u7ca9\u7409\u7c49\u7ca9\u7cc9\u7de9\u7e49\u7ca9\u7409\u7d29\u7e89\u7409\u7c89\u7d29\u7e69\u7c29\u7e09\u7e09\u7ca9\u7c29\u7e49\u7e69");
lbl152:
                                        // 2 sources

                                        var1 = -1039914117;
                                    }
                                    break;
                                }
                            }
                            default: {
                                var10000.bki = var11.oih(var10002.toString());
                                var10000 = this;
                                var10002 = new StringBuilder("H(\\2$");
                                for (var10001 = 0; var10001 < 5; ++var10001) {
                                    var58 = var10002.charAt(var10001) + 223 ^ 165;
                                    var146 = (var58 & 65535) >> 0;
                                    var59 = ((var58 & 65535) >> 0 | var58 << 16) - 220;
                                    var147 = (((var58 & 65535) >> 0 | var58 << 16) - 220 & 65534) >> 1;
                                    var60 = (char)(((var146 | var58 << 16) - 220 & 65534) >> 1 | ((var58 & 65535) >> 0 | var58 << 16) - 220 << 15);
                                    var10002.setCharAt(var10001, (char)(var147 | var59 << 15));
                                }
                                var11 = new NumberSetting(var10002.toString(), 10.0, 150.0, 55.0, 5.0);
                                var28 = 0;
                                var47 = new StringBuilder("\u0c25\ua425\uc825\u8c25\ub025\u9425\u8024\ucc25\u8c25\u8425\ub025\u9425\u8024\uc025\u9425\uc825\u8c25\u9425\ub825\ud025\u8425\u9c25\u9425");
                            }
                        }
                    }
                    var1 = 1105965185;
                    continue;
                }
                var1 = -63110610;
            }
            break;
        }
    }

    public static BufferedImage cu(String var0, int var1) {
        String var11;
        int var24 = 407950464;
        BufferedImage var2 = new BufferedImage(var1, var1, 2);
        Graphics2D var3 = var2.createGraphics();
        var3.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        var3.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        float var4 = (float)var1 / 2.0f;
        float var5 = (float)var1 / 2.0f - 8.0f;
        float var6 = var5 * 0.62f;
        float var7 = (var5 + var6) / 2.0f;
        var3.setComposite(AlphaComposite.SrcOver.derive(0.2f));
        var3.setColor(Color.WHITE);
        var3.fillOval((int)(var4 - var5), (int)(var4 - var5), (int)(var5 * 2.0f), (int)(var5 * 2.0f));
        var3.setComposite(AlphaComposite.Clear);
        var3.fillOval((int)(var4 - var6), (int)(var4 - var6), (int)(var6 * 2.0f), (int)(var6 * 2.0f));
        var3.setComposite(AlphaComposite.SrcOver.derive(0.6f));
        var3.setColor(Color.WHITE);
        var3.setStroke(new BasicStroke(2.5f));
        var3.drawOval((int)(var4 - var5), (int)(var4 - var5), (int)(var5 * 2.0f), (int)(var5 * 2.0f));
        var3.drawOval((int)(var4 - var6), (int)(var4 - var6), (int)(var6 * 2.0f), (int)(var6 * 2.0f));
        var3.setComposite(AlphaComposite.SrcOver);
        var3.setColor(Color.WHITE);
        float var8 = (float)var1 * 0.09f;
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("Arial");
        Font var9 = new Font("Arial", 1, (int)var8);
        var3.setFont(var9);
        FontMetrics var10 = var3.getFontMetrics();
        var10000 = false;
        var10001 = new StringBuilder("  \u2022  ");
        String var23 = var11 = "  \u2022  ";
        String var22 = var0;
        String var12 = (var22 + var23).repeat(3);
        float var13 = var10.stringWidth(var12);
        int var14 = 0;
        block3: while (true) {
            var24 = -1178677165;
            while (true) {
                switch (var24 - 1214091394 - 835319238 + 1009749398 - 1379000973 - 1990159844 ^ 0x66BFC578) {
                    case -749770798: {
                        var3.dispose();
                        return var2;
                    }
                }
                if (var14 < var12.length()) {
                    char var15 = var12.charAt(var14);
                    if (var15 != ' ') {
                        float var16 = (float)var10.stringWidth(var12.substring(0, var14)) + (float)var10.charWidth(var15) / 2.0f;
                        float var17 = var16 / var13 * ((float)Math.PI * 2) - 1.5707964f;
                        float var18 = var4 + (float)Math.cos(var17) * var7;
                        float var19 = var4 + (float)Math.sin(var17) * var7;
                        AffineTransform var20 = var3.getTransform();
                        var3.translate(var18, var19);
                        var3.rotate((double)var17 + 1.5707963267948966);
                        float var21 = var10.charWidth(var15);
                        var3.drawString(String.valueOf(var15), -var21 / 2.0f, var8 * 0.35f);
                        var3.setTransform(var20);
                    }
                    ++var14;
                    continue block3;
                }
                var24 = -1128666163;
            }
            break;
        }
    }

    public static class_1011 zje(BufferedImage var0) {
        int var6 = -1578434411;
        int var1 = var0.getWidth();
        int var2 = var0.getHeight();
        class_1011 var3 = new class_1011(var1, var2, true);
        int var4 = 0;
        block6: while (true) {
            var6 = 604589592;
            while (true) {
                switch ((var6 - 1420700561 + 443066710 + 281611307 ^ 0x414E285D) + 1293087542 ^ 0x61206D4C) {
                    case -170891127: {
                        return var3;
                    }
                }
                if (var4 < var2) {
                    int var5 = 0;
                    block8: while (true) {
                        var6 = 1285866939;
                        while (true) {
                            switch ((var6 + 1018502415 + 1417565858 + 634454784 ^ 0x2F5D8EC0) + 1068230843 - 185219465) {
                                case 1099216868: {
                                    ++var4;
                                    continue block6;
                                }
                            }
                            if (var5 < var1) {
                                var3.method_61941(var1 - 1 - var5, var4, var0.getRGB(var5, var4));
                                ++var5;
                                continue block8;
                            }
                            var6 = 1824133057;
                        }
                        break;
                    }
                }
                var6 = 806334690;
            }
            break;
        }
    }

    @Override
    public void onEnable() {
        super.onEnable();
        this.zgr.clear();
        this.ss = true;
        this.fk();
    }

    @Override
    public void onDisable() {
        super.onDisable();
        this.zgr.clear();
    }

    public void fk() {
        if (!ow) {
            try {
                boolean var10000 = false;
                StringBuilder var10001 = new StringBuilder("KRYPTON CLIENT");
                BufferedImage var1 = JumpCircles.cu("KRYPTON CLIENT", 512);
                class_1011 var2 = JumpCircles.zje(var1);
                this.mc.method_1531().method_4616(tm, (class_1044)new class_1043(() -> {
                    boolean var10000x = false;
                    StringBuilder var10001x = new StringBuilder("krypton_jump_circle");
                    return "krypton_jump_circle";
                }, var2));
                ow = true;
            }
            catch (Exception var3) {
                var3.printStackTrace();
            }
        }
    }

    @EventHandler
    public void gd(WorldTickEvent var1) {
        if (this.mc.field_1724 != null) {
            boolean var2 = this.mc.field_1724.method_24828();
            if (!var2 && this.ss && this.mc.field_1690.field_1903.method_1434()) {
                this.fk();
                this.zgr.add(new JumpRecord(this.mc.field_1724.method_73189(), this.mc.field_1724.method_18798().method_10214(), System.currentTimeMillis()));
            }
            this.ss = var2;
        }
    }

    /*
     * Unable to fully structure code
     */
    @EventHandler
    public void jw(WorldRenderEvent var1) {
        var22 = -540506164;
        var22 = this.mc.field_1724 != null && this.mc.field_1687 != null ? 1991484342 : 418840552;
        block16: while (true) {
            switch ((var22 ^ 1473277192) - 1998186114 - 598221957 + 934216005 + 1013584396 + 565629993) {
                case 477211441: {
                    if (!JumpCircles.ow) {
                        return;
                    }
                    var22 = 2014794515;
                    continue block16;
                }
                case 718609038: {
                    var2 = (float)this.bki.apn();
                    var3 = System.currentTimeMillis();
                    this.zgr.removeIf((Predicate<JumpRecord>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$jw$0(long float kr.JumpRecord ), (Lkr/JumpRecord;)Z)((long)var3, (float)var2));
                    var5 = (float)(this.y.apn() / 100.0);
                    var6 = this.mc.method_1531().method_4619(JumpCircles.tm);
                    var22 = var6 != null && var6.method_68004() != null ? -297481935 : 1530614201;
                    switch (((var22 ^ 300333573 ^ 258670348) - 1078272188 ^ 641039992) - 604673831 ^ 1711145543) {
                        case -1698171870: {
                            return;
                        }
                    }
                    var7 = this.zgr.iterator();
                    block17: while (true) {
                        var22 = -972877867;
                        block18: while (true) {
                            switch (var22 + 150093064 - 1040129510 - 1722927400 - 942513108 ^ 57260520 ^ 42711432) {
                                case -202061413: {
                                    if (var7.hasNext()) {
                                        var8 = var7.next();
                                        var9 = (float)(var3 - var8.z) / 1000.0f;
                                        var10 = var9 / var2;
                                        var11 = Math.min(var10 * 3.0f, 1.0f) * var5;
                                        if (this.if_.ax() && var10 > 0.7f) {
                                            var12 = (1.0f - var10) / 0.3f;
                                            var11 *= var12;
                                        }
                                        var22 = -769738131;
                                        block19: while (true) {
                                            switch ((var22 + 1236113698 - 1309963151 ^ 1210720669 ^ 1065258479) - 1622833777 - 646778504) {
                                                case 865846137: {
                                                    if (var11 <= 0.01f) continue block17;
                                                    var22 = -1690170726;
                                                    continue block19;
                                                }
                                            }
                                            break;
                                        }
                                        var13 = var23 = this.jv.fzg();
                                        if (this.mxj.ax()) {
                                            var13 = (int)((float)var23 * (1.0f - var10));
                                        }
                                        var22 = -1623795827;
                                        while (true) {
                                            switch (((var22 - 281509516 - 686864715 ^ 1500646646) - 515410726 ^ 1583798585) - 702240361) {
                                                default: {
                                                    var14 = new KryptonColor(ColorUtil.ruo(var13, 1));
                                                    var15 = var8.gz.field_1352;
                                                    var17 = var8.gz.field_1351 - var8.zn;
                                                    var19 = var8.gz.field_1350;
                                                    var21 = (float)Math.toRadians(this.id.apn()) * var9;
                                                    this.hgk(var6, var15, var17, var19, var11, var21, var14);
                                                    continue block17;
                                                }
                                                case 425163450: 
                                            }
                                            var13 = class_3532.method_15340((int)var13, (int)0, (int)255);
                                            if (var13 > 0) ** break;
                                            continue block17;
                                            var22 = 241735811;
                                        }
                                    }
                                    var22 = 138975894;
                                    continue block18;
                                }
                            }
                            break;
                        }
                        break;
                    }
                    return;
                }
            }
            break;
        }
    }

    public void hgk(class_1044 var1, double var2, double var4, double var6, float var8, float var9, KryptonColor var10) {
        int var21 = -1238528697;
        float var11 = (float)Math.cos(var9);
        float var12 = (float)Math.sin(var9);
        double[] var13 = new double[4];
        double[] var14 = new double[4];
        float[][] var15 = new float[][]{{-var8, -var8}, {var8, -var8}, {var8, var8}, {-var8, var8}};
        int var16 = 0;
        block3: while (true) {
            var21 = -1139498534;
            while (true) {
                switch ((var21 + 1872104075 + 2124413066 - 531072991 - 1279726674 ^ 0x52C20C2D) - 869365470) {
                    case 557339674: {
                        VertexBuilder var22 = new VertexBuilder(RenderPipelines.zrp);
                        var22.zag();
                        var22.fyg(4, 6);
                        int var23 = var22.gqf(var13[0], var4, var14[0]).cmk(0.0f, 1.0f).arf(var10).zea();
                        int var24 = var22.gqf(var13[1], var4, var14[1]).cmk(1.0f, 1.0f).arf(var10).zea();
                        int var19 = var22.gqf(var13[2], var4, var14[2]).cmk(1.0f, 0.0f).arf(var10).zea();
                        int var20 = var22.gqf(var13[3], var4, var14[3]).cmk(0.0f, 0.0f).arf(var10).zea();
                        var22.uhx(var23, var24, var19, var20);
                        EffectChain var10000 = EffectChain.hxu().yc(this.mc.method_1522()).hi(RenderPipelines.zrp).v(var22);
                        boolean var10001 = false;
                        StringBuilder var10002 = new StringBuilder("u_Texture");
                        var10000.h("u_Texture", var1.method_71659(), var1.method_75484()).jg();
                        return;
                    }
                }
                if (var16 < 4) {
                    float var17 = var15[var16][0];
                    float var18 = var15[var16][1];
                    var13[var16] = var2 + (double)(var17 * var11) - (double)(var18 * var12);
                    var14[var16] = var6 + (double)(var17 * var12) + (double)(var18 * var11);
                    ++var16;
                    continue block3;
                }
                var21 = -2054922255;
            }
            break;
        }
    }

    private static /* synthetic */ boolean lambda$jw$0(long var3, float var2, JumpRecord var3x) {
        return (float)(var3 - var3x.z) / 1000.0f > var2;
    }

    static {
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("krypton");
        String var1 = "krypton";
        boolean var3 = false;
        StringBuilder var8 = new StringBuilder("jump_circle_ring");
        tm = class_2960.method_60655((String)var1, (String)"jump_circle_ring");
        ow = false;
    }
}

