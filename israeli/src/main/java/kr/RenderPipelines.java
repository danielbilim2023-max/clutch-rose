/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.pipeline.BlendFunction
 *  com.mojang.blaze3d.pipeline.RenderPipeline
 *  com.mojang.blaze3d.pipeline.RenderPipeline$Builder
 *  com.mojang.blaze3d.pipeline.RenderPipeline$Snippet
 *  com.mojang.blaze3d.platform.DepthTestFunction
 *  com.mojang.blaze3d.systems.GpuDevice
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.blaze3d.vertex.VertexFormat$class_5596
 *  net.minecraft.class_10789
 *  net.minecraft.class_290
 *  org.apache.commons.io.IOUtils
 */
package kr;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import kr.CustomVertexFormats;
import kr.KryptonClient;
import kr.PipelineBuilder;
import net.minecraft.class_10789;
import net.minecraft.class_290;
import org.apache.commons.io.IOUtils;

public abstract class RenderPipelines {
    public static List<RenderPipeline> fsu;
    public static RenderPipeline lgp;
    public static RenderPipeline.Snippet dq;
    public static RenderPipeline jjm;
    public static RenderPipeline jzm;
    public static RenderPipeline meq;
    public static RenderPipeline iak;
    public static RenderPipeline mfh;
    public static RenderPipeline qkn;
    public static RenderPipeline nl;
    public static RenderPipeline zrp;
    public static RenderPipeline rmu;
    public static RenderPipeline lce;
    public static RenderPipeline mcw;
    public static RenderPipeline oka;
    public static RenderPipeline vrvh;
    public static RenderPipeline ngk;
    public static RenderPipeline mze;

    public static RenderPipeline hd(RenderPipeline var0) {
        fsu.add(var0);
        return var0;
    }

    public static void yq() {
        GpuDevice var0 = RenderSystem.getDevice();
        for (RenderPipeline var2 : fsu) {
            var0.precompilePipeline(var2, (var0x, var1) -> {
                String[] var2xCandidates;
                String var7 = var0x.method_12832();
                String var6 = var0x.method_12836();
                String[] arr$ = var2xCandidates = new String[]{"assets/" + var6 + "/" + var7, "assets/" + var6 + "/shaders/" + var7 + ".vsh", "assets/" + var6 + "/shaders/" + var7 + ".fsh", "assets/" + var6 + "/shaders/" + var7 + ".vert", "assets/" + var6 + "/shaders/" + var7 + ".frag", "assets/" + var6 + "/shaders/" + var7 + ".glsl", "assets/" + var6 + "/shaders/" + var7 + ".json"};
                int len$ = arr$.length;
                int i$ = 0;
                while (true) {
                    if (i$ >= len$) {
                        var7 = String.valueOf(var0x);
                        StringBuilder var10002 = new StringBuilder();
                        var10002.append("Shader not found: ");
                        RuntimeException var12 = new RuntimeException(var10002.append((Object)var7).toString());
                        throw var12;
                    }
                    String var2x = arr$[i$];
                    try (InputStream var3 = RenderPipelines.class.getClassLoader().getResourceAsStream(var2x);){
                        if (var3 != null) {
                            String string = IOUtils.toString((InputStream)var3, (Charset)StandardCharsets.UTF_8);
                            return string;
                        }
                    }
                    catch (IOException var10) {
                        throw new RuntimeException(var10);
                    }
                    ++i$;
                }
            });
        }
    }

    static {
        int var10001;
        fsu = new ArrayList<RenderPipeline>();
        PipelineBuilder var10000 = new PipelineBuilder(new RenderPipeline.Snippet[0]);
        StringBuilder var10002 = new StringBuilder("\uff6f\uff70\uff6f\uff7c\uff6b\uff70\uff69\uff7c\u00aa\uff6f\uff6a\uff6e\uff63\u00aa\uff6a\uff6c\uff63\uff6b\uff70\uff69\uff7c");
        for (var10001 = 0; var10001 < 21; ++var10001) {
            char var337 = var10002.charAt(var10001);
            char var338 = (char)((((var337 & '\u0000') >> 16 | var337 << 0) ^ 0xA4) - 13 + 112 ^ 0x5E);
            var10002.setCharAt(var10001, (char)((((var337 & '\u0000') >> 16 | var337 << 0) ^ 0xA4) - 13 + 112 ^ 0x5E));
        }
        var10000 = var10000.gam(KryptonClient.ou(var10002.toString())).oli(CustomVertexFormats.qmk, VertexFormat.class_5596.field_27379);
        var10002 = new StringBuilder("\u0142\u014f\u0150\u0153\u014c\u0141\u0142\u00f6\u0137\u0136\u0142\u0143\u00f4\u0137\u0141\u0136\u0152\u014c\u0142\u0142\u00f6\u0151\u0150\u0142\u014c\u00f5\u013d\u014c\u0141\u0143");
        for (var10001 = 0; var10001 < 30; ++var10001) {
            var10002.setCharAt(var10001, (char)((var10002.charAt(var10001) - 159 - 53 ^ 0xB4) - 196 + 93));
        }
        var10000 = var10000.thj(KryptonClient.ou(var10002.toString()));
        var10002 = new StringBuilder("\u0e60\u0d00\u0c20\u0c80\u0ca0\u0e40\u0e60\u05e0\u0e00\u0de0\u0e60\u0e80\u05a0\u0e00\u0e40\u0de0\u0c60\u0ca0\u0e60\u0e60\u05e0\u0de0\u0ea0\u0e80\u0d80\u0d20\u0dc0\u0ca0\u05c0\u0cc0\u0e40\u0c20\u0ce0");
        for (var10001 = 0; var10001 < 33; ++var10001) {
            char var343 = var10002.charAt(var10001);
            char var346 = (char)(((((((var343 & 0xF000) >> 12 | var343 << 4) & 0xFFE0) >> 5 | ((var343 & 0xF000) >> 12 | var343 << 4) << 11) & 0xFFF0) >> 4 | ((((var343 & 0xF000) >> 12 | var343 << 4) & 0xFFE0) >> 5 | ((var343 & 0xF000) >> 12 | var343 << 4) << 11) << 12) ^ 0xE6 ^ 0xE6);
            var10002.setCharAt(var10001, (char)(((((((var343 & 0xF000) >> 12 | var343 << 4) & 0xFFE0) >> 5 | ((var343 & 0xF000) >> 12 | var343 << 4) << 11) & 0xFFF0) >> 4 | ((((var343 & 0xF000) >> 12 | var343 << 4) & 0xFFE0) >> 5 | ((var343 & 0xF000) >> 12 | var343 << 4) << 11) << 12) ^ 0xE6 ^ 0xE6));
        }
        var10000 = var10000.ptz(KryptonClient.ou(var10002.toString()));
        var10002 = new StringBuilder("\ufe53\u7e56\ube5b\ufe57\u81ac\ube53\ufe53\u3e53\ufe57");
        for (var10001 = 0; var10001 < 9; ++var10001) {
            char var349 = var10002.charAt(var10001);
            int var803 = (var349 & 0xFFFE) >> 1;
            int var350 = ((var349 & 0xFFFE) >> 1 | var349 << 15) ^ 0xD6;
            int var804 = ((((var349 & 0xFFFE) >> 1 | var349 << 15) ^ 0xD6) & 0xE000) >> 13;
            var349 = (char)(((((var803 | var349 << 15) ^ 0xD6) & 0xE000) >> 13 | (((var349 & 0xFFFE) >> 1 | var349 << 15) ^ 0xD6) << 3) + 26 + 92);
            var10002.setCharAt(var10001, (char)((var804 | var350 << 3) + 26 + 92));
        }
        var10000 = var10000.inz(var10002.toString());
        var10002 = new StringBuilder("\b\u7e08\u4608\u4808\u2808\u6208\u4808\u6208");
        for (var10001 = 0; var10001 < 8; ++var10001) {
            int var354 = var10002.charAt(var10001);
            int var805 = (var354 & 0xFE00) >> 9;
            int var355 = (var354 & 0xFE00) >> 9 | var354 << 7;
            int var806 = (((var354 & 0xFE00) >> 9 | var354 << 7) & 0xFFF0) >> 4;
            var354 = (((var805 | var354 << 7) & 0xFFF0) >> 4 | ((var354 & 0xFE00) >> 9 | var354 << 7) << 12) ^ 0x45;
            var805 = (((var806 | var355 << 12) ^ 0x45) & 0xF000) >> 12;
            int var357 = (((var806 | var355 << 12) ^ 0x45) & 0xF000) >> 12 | var354 << 4;
            int var808 = (((((var806 | var355 << 12) ^ 0x45) & 0xF000) >> 12 | var354 << 4) & 0) >> 16;
            char var358 = (char)(((var805 | var354 << 4) & 0) >> 16 | ((((var806 | var355 << 12) ^ 0x45) & 0xF000) >> 12 | var354 << 4) << 0);
            var10002.setCharAt(var10001, (char)(var808 | var357 << 0));
        }
        var10000 = var10000.pp(var10002.toString(), class_10789.field_60031);
        var10002 = new StringBuilder("\uff77\uff8a\u7f8a\u7f86\uff84\u7f87\uff82\u7f72\uff80\u7f8a\uff80");
        for (var10001 = 0; var10001 < 11; ++var10001) {
            char var361 = var10002.charAt(var10001);
            int var809 = (var361 & 0xFFE0) >> 5;
            int var362 = (var361 & 0xFFE0) >> 5 | var361 << 11;
            int var810 = (((var361 & 0xFFE0) >> 5 | var361 << 11) & 0xFC00) >> 10;
            var361 = (char)((((var809 | var361 << 11) & 0xFC00) >> 10 | ((var361 & 0xFFE0) >> 5 | var361 << 11) << 6) + 35 + 176 + 141);
            var10002.setCharAt(var10001, (char)((var810 | var362 << 6) + 35 + 176 + 141));
        }
        lgp = RenderPipelines.hd(var10000.pp(var10002.toString(), class_10789.field_60031).miv(DepthTestFunction.NO_DEPTH_TEST).sc(false).ybeh(BlendFunction.TRANSLUCENT).ok(false).wtq());
        RenderPipeline.Builder var5 = RenderPipeline.builder((RenderPipeline.Snippet[])new RenderPipeline.Snippet[0]);
        var10002 = new StringBuilder("\ua681\u0682\u3e82\u1282\u8281\uf681\u4282\uf681");
        for (var10001 = 0; var10001 < 8; ++var10001) {
            char var366 = var10002.charAt(var10001);
            char var369 = (char)((((((var366 & 0xFFC0) >> 6 | var366 << 10) - 213 - 245 & 0xC000) >> 14 | ((var366 & 0xFFC0) >> 6 | var366 << 10) - 213 - 245 << 2) & 0xFFC0) >> 6 | ((((var366 & 0xFFC0) >> 6 | var366 << 10) - 213 - 245 & 0xC000) >> 14 | ((var366 & 0xFFC0) >> 6 | var366 << 10) - 213 - 245 << 2) << 10);
            var10002.setCharAt(var10001, (char)((((((var366 & 0xFFC0) >> 6 | var366 << 10) - 213 - 245 & 0xC000) >> 14 | ((var366 & 0xFFC0) >> 6 | var366 << 10) - 213 - 245 << 2) & 0xFFC0) >> 6 | ((((var366 & 0xFFC0) >> 6 | var366 << 10) - 213 - 245 & 0xC000) >> 14 | ((var366 & 0xFFC0) >> 6 | var366 << 10) - 213 - 245 << 2) << 10));
        }
        dq = var5.withUniform(var10002.toString(), class_10789.field_60031).buildSnippet();
        var10000 = new PipelineBuilder(dq);
        var10002 = new StringBuilder("\u70de\u69de\u70de\u65de\u6cde\u69de\u6ede\u65de\u2fde\u77de\u6fde\u72de\u6cde\u64de\u5fde\u63de\u6fde\u6cde\u6fde\u72de\u65de\u64de");
        for (var10001 = 0; var10001 < 22; ++var10001) {
            int var372 = var10002.charAt(var10001) - 86;
            int var814 = (var372 & 0x8000) >> 15;
            int var373 = ((var372 & 0x8000) >> 15 | var372 << 1) - 55 - 217;
            int var815 = (((var372 & 0x8000) >> 15 | var372 << 1) - 55 - 217 & 0xFE00) >> 9;
            char var374 = (char)(((var814 | var372 << 1) - 55 - 217 & 0xFE00) >> 9 | ((var372 & 0x8000) >> 15 | var372 << 1) - 55 - 217 << 7);
            var10002.setCharAt(var10001, (char)(var815 | var373 << 7));
        }
        var10000 = var10000.gam(KryptonClient.ou(var10002.toString())).oli(class_290.field_1576, VertexFormat.class_5596.field_27379);
        var10002 = new StringBuilder("\u2fa7\u2a67\u3427\u2b67\u2b27\u27e7\u2fa7\u38a7\u2867\u28a7\u2fa7\u34a7\u2ba7\u28a7\u2967\u28a7\u27e7\u38e7\u2ee7\u2b27\u27e7\u2f67");
        for (var10001 = 0; var10001 < 22; ++var10001) {
            int var377 = var10002.charAt(var10001) + 25;
            char var378 = (char)((((var377 & 0xFFC0) >> 6 | var377 << 10) ^ 0xEF) - 162 + 197);
            var10002.setCharAt(var10001, (char)((((var377 & 0xFFC0) >> 6 | var377 << 10) ^ 0xEF) - 162 + 197));
        }
        var10000 = var10000.thj(KryptonClient.ou(var10002.toString()));
        var10002 = new StringBuilder("\u7ff1\u3fec\uffed\u3fed\uffec\ubff1\u7ff1\u7fe2\u3ff2\u7ff2\u7ff1\u7fee\u7fed\u7ff2\u3ff3\u7ff2\ubff1\ubfe2\ubfec\ubff1\uffed\u7fec");
        for (var10001 = 0; var10001 < 22; ++var10001) {
            char var381 = var10002.charAt(var10001);
            char var382 = (char)((((var381 & 0xC000) >> 14 | var381 << 2) ^ 0xF) - 194 + 187 + 176);
            var10002.setCharAt(var10001, (char)((((var381 & 0xC000) >> 14 | var381 << 2) ^ 0xF) - 194 + 187 + 176));
        }
        jjm = RenderPipelines.hd(var10000.ptz(KryptonClient.ou(var10002.toString())).miv(DepthTestFunction.NO_DEPTH_TEST).sc(false).ybeh(BlendFunction.TRANSLUCENT).ok(false).wtq());
        var10000 = new PipelineBuilder(dq).fyx();
        var10002 = new StringBuilder("\u014e\u0132\u014e\u0122\u013e\u0132\u0146\u0122J\u016a\u014a\u0156\u013e\u011e\u010a\u011a\u014a\u013e\u014a\u0156\u0122\u011e\u010a\u013e\u0132\u0146\u0122\u015a");
        for (var10001 = 0; var10001 < 28; ++var10001) {
            int var385 = var10002.charAt(var10001) + 96 - 102 + 120;
            int var818 = (var385 & 0) >> 16;
            int var386 = (var385 & 0) >> 16 | var385 << 0;
            int var819 = (((var385 & 0) >> 16 | var385 << 0) & 0xFFFC) >> 2;
            char var387 = (char)(((var818 | var385 << 0) & 0xFFFC) >> 2 | ((var385 & 0) >> 16 | var385 << 0) << 14);
            var10002.setCharAt(var10001, (char)(var819 | var386 << 14));
        }
        var10000 = var10000.gam(KryptonClient.ou(var10002.toString())).oli(class_290.field_1576, VertexFormat.class_5596.field_29344);
        var10002 = new StringBuilder("\u02c1\u02ed\u0209\u02fd\u02f9\u02c5\u02c1\u01d1\u02cd\u02d1\u02c1\u0211\u0201\u02d1\u02dd\u02d1\u02c5\u01d5\u02b5\u02f9\u02c5\u02bd");
        for (var10001 = 0; var10001 < 22; ++var10001) {
            int var390 = (var10002.charAt(var10001) ^ 0x6D ^ 0x12) - 211 - 31;
            char var391 = (char)((var390 & 0xFFFC) >> 2 | var390 << 14);
            var10002.setCharAt(var10001, (char)((var390 & 0xFFFC) >> 2 | var390 << 14));
        }
        var10000 = var10000.thj(KryptonClient.ou(var10002.toString()));
        var10002 = new StringBuilder("\u02ac\u02a7\u02be\u02bb\u02ba\u02ad\u02ac\u0160\u02af\u02a0\u02ac\u02b0\u02bc\u02a0\u02a3\u02a0\u02ad\u0161\u02b9\u02ad\u02be\u02b8");
        for (var10001 = 0; var10001 < 22; ++var10001) {
            var10002.setCharAt(var10001, (char)((var10002.charAt(var10001) ^ 0x97) - 157 - 114 - 136 - 49));
        }
        jzm = RenderPipelines.hd(var10000.ptz(KryptonClient.ou(var10002.toString())).miv(DepthTestFunction.NO_DEPTH_TEST).sc(false).ybeh(BlendFunction.TRANSLUCENT).ok(false).wtq());
        var10000 = new PipelineBuilder(dq);
        var10002 = new StringBuilder("\ua945\u2941\ua945\u293f\ua943\u2941\ua944\u293f\u2924\u2948\u2944\ua946\ua943\ua93f\u293c\u293e\u2944\ua943\u2944\ua946\u293f\ua93f\u293c\ua93f\u293f\ua945\ua947\ua941");
        for (var10001 = 0; var10001 < 28; ++var10001) {
            int var396 = var10002.charAt(var10001) + 243;
            int var821 = (var396 & 0xFE00) >> 9;
            int var397 = ((var396 & 0xFE00) >> 9 | var396 << 7) ^ 0x1E ^ 0x4B;
            int var822 = ((((var396 & 0xFE00) >> 9 | var396 << 7) ^ 0x1E ^ 0x4B) & 0xFFC0) >> 6;
            char var398 = (char)((((var821 | var396 << 7) ^ 0x1E ^ 0x4B) & 0xFFC0) >> 6 | (((var396 & 0xFE00) >> 9 | var396 << 7) ^ 0x1E ^ 0x4B) << 10);
            var10002.setCharAt(var10001, (char)(var822 | var397 << 10));
        }
        var10000 = var10000.gam(KryptonClient.ou(var10002.toString())).oli(class_290.field_1576, VertexFormat.class_5596.field_27379);
        var10002 = new StringBuilder("\u26dc\u239c\u235c\u229c\u245c\u271c\u26dc\u15dc\u259c\u25dc\u26dc\u21dc\u22dc\u25dc\u249c\u25dc\u271c\u161c\u281c\u245c\u271c\u269c");
        for (var10001 = 0; var10001 < 22; ++var10001) {
            int var401 = var10002.charAt(var10001) - 91 - 60 ^ 0xC5;
            char var402 = (char)(((var401 & 0xFFC0) >> 6 | var401 << 10) - 39);
            var10002.setCharAt(var10001, (char)(((var401 & 0xFFC0) >> 6 | var401 << 10) - 39));
        }
        var10000 = var10000.thj(KryptonClient.ou(var10002.toString()));
        var10002 = new StringBuilder("\u016e\u0119\u0110\u0125\u0124\u016f\u016e\u02aa\u0161\u016a\u016e\u011a\u011e\u016a\u016d\u016a\u016f\u02ab\u0123\u016f\u0110\u0122");
        for (var10001 = 0; var10001 < 22; ++var10001) {
            var10002.setCharAt(var10001, (char)(((var10002.charAt(var10001) ^ 0xB8) - 226 - 56 ^ 0x5B) - 116));
        }
        meq = RenderPipelines.hd(var10000.ptz(KryptonClient.ou(var10002.toString())).miv(DepthTestFunction.LEQUAL_DEPTH_TEST).sc(false).ybeh(BlendFunction.TRANSLUCENT).ok(false).wtq());
        var10000 = new PipelineBuilder(dq).fyx();
        var10002 = new StringBuilder("\uff2e\u3f2c\uff2e\u3f2b\uff2d\u3f2c\u7f2d\u3f2b\ubf1d\ubf2f\ubf2d\u7f2e\uff2d\uff2b\ubf29\ubf2a\ubf2d\uff2d\ubf2d\u7f2e\u3f2b\uff2b\ubf29\uff2d\u3f2c\u7f2d\u3f2b\ubf2e\ubf29\uff2b\u3f2b\uff2e\uff2f\uff2c");
        for (var10001 = 0; var10001 < 34; ++var10001) {
            int var407 = var10002.charAt(var10001) + 238;
            int var824 = (var407 & 0) >> 16;
            int var408 = (var407 & 0) >> 16 | var407 << 0;
            int var825 = (((var407 & 0) >> 16 | var407 << 0) & 0xFF80) >> 7;
            var407 = ((var824 | var407 << 0) & 0xFF80) >> 7 | ((var407 & 0) >> 16 | var407 << 0) << 9;
            var824 = ((var825 | var408 << 9) & 0xC000) >> 14;
            int var410 = ((var825 | var408 << 9) & 0xC000) >> 14 | var407 << 2;
            int var827 = ((((var825 | var408 << 9) & 0xC000) >> 14 | var407 << 2) & 0xFE00) >> 9;
            char var411 = (char)(((var824 | var407 << 2) & 0xFE00) >> 9 | (((var825 | var408 << 9) & 0xC000) >> 14 | var407 << 2) << 7);
            var10002.setCharAt(var10001, (char)(var827 | var410 << 7));
        }
        var10000 = var10000.gam(KryptonClient.ou(var10002.toString())).oli(class_290.field_1576, VertexFormat.class_5596.field_29344);
        var10002 = new StringBuilder("\uffe3\u7fde\uffda\u7fdc\uffdc\u7fe3\uffe3\uffc1\u7fe2\uffe1\uffe3\uffd9\uffdb\uffe1\u7fe0\uffe1\u7fe3\u7fc1\u7fe5\uffdc\u7fe3\u7fe4");
        for (var10001 = 0; var10001 < 22; ++var10001) {
            char var414 = var10002.charAt(var10001);
            char var417 = (char)(((((((var414 & 0xFFFF) >> 0 | var414 << 16) & 0xFFFF) >> 0 | ((var414 & 0xFFFF) >> 0 | var414 << 16) << 16) & 0x8000) >> 15 | ((((var414 & 0xFFFF) >> 0 | var414 << 16) & 0xFFFF) >> 0 | ((var414 & 0xFFFF) >> 0 | var414 << 16) << 16) << 1) + 43 + 129);
            var10002.setCharAt(var10001, (char)(((((((var414 & 0xFFFF) >> 0 | var414 << 16) & 0xFFFF) >> 0 | ((var414 & 0xFFFF) >> 0 | var414 << 16) << 16) & 0x8000) >> 15 | ((((var414 & 0xFFFF) >> 0 | var414 << 16) & 0xFFFF) >> 0 | ((var414 & 0xFFFF) >> 0 | var414 << 16) << 16) << 1) + 43 + 129));
        }
        var10000 = var10000.thj(KryptonClient.ou(var10002.toString()));
        var10002 = new StringBuilder("\u0002\u2802\u7002\u8802\u9002\uf801\u0002\u6000\ue801\u6002\u0002\ue002\u8002\u6002\u4802\u6002\uf801\u5800\u9802\uf801\u7002\ua002");
        for (var10001 = 0; var10001 < 22; ++var10001) {
            char var420 = var10002.charAt(var10001);
            char var423 = (char)(((((((var420 & 0xFFF0) >> 4 | var420 << 12) & 0xFFE0) >> 5 | ((var420 & 0xFFF0) >> 4 | var420 << 12) << 11) & 0xFFFC) >> 2 | ((((var420 & 0xFFF0) >> 4 | var420 << 12) & 0xFFE0) >> 5 | ((var420 & 0xFFF0) >> 4 | var420 << 12) << 11) << 14) + 139 ^ 0xB8);
            var10002.setCharAt(var10001, (char)(((((((var420 & 0xFFF0) >> 4 | var420 << 12) & 0xFFE0) >> 5 | ((var420 & 0xFFF0) >> 4 | var420 << 12) << 11) & 0xFFFC) >> 2 | ((((var420 & 0xFFF0) >> 4 | var420 << 12) & 0xFFE0) >> 5 | ((var420 & 0xFFF0) >> 4 | var420 << 12) << 11) << 14) + 139 ^ 0xB8));
        }
        iak = RenderPipelines.hd(var10000.ptz(KryptonClient.ou(var10002.toString())).miv(DepthTestFunction.LEQUAL_DEPTH_TEST).sc(false).ybeh(BlendFunction.TRANSLUCENT).ok(false).wtq());
        var10000 = new PipelineBuilder(dq);
        var10002 = new StringBuilder("\u00e0\u00d2\u00e0\u00ca\u00d8\u00d2\u00dc\u00ca^\u00ea\u00d2\u00be\u00c6\u00de\u00d8\u00de\u00e4\u00ca\u00c8");
        for (var10001 = 0; var10001 < 19; ++var10001) {
            char var426 = var10002.charAt(var10001);
            char var431 = (char)((((((((((var426 & 0xE000) >> 13 | var426 << 3) & 0xC000) >> 14 | ((var426 & 0xE000) >> 13 | var426 << 3) << 2) & 0xFE00) >> 9 | ((((var426 & 0xE000) >> 13 | var426 << 3) & 0xC000) >> 14 | ((var426 & 0xE000) >> 13 | var426 << 3) << 2) << 7) & 0xFFFC) >> 2 | ((((((var426 & 0xE000) >> 13 | var426 << 3) & 0xC000) >> 14 | ((var426 & 0xE000) >> 13 | var426 << 3) << 2) & 0xFE00) >> 9 | ((((var426 & 0xE000) >> 13 | var426 << 3) & 0xC000) >> 14 | ((var426 & 0xE000) >> 13 | var426 << 3) << 2) << 7) << 14) & 0xF800) >> 11 | ((((((((var426 & 0xE000) >> 13 | var426 << 3) & 0xC000) >> 14 | ((var426 & 0xE000) >> 13 | var426 << 3) << 2) & 0xFE00) >> 9 | ((((var426 & 0xE000) >> 13 | var426 << 3) & 0xC000) >> 14 | ((var426 & 0xE000) >> 13 | var426 << 3) << 2) << 7) & 0xFFFC) >> 2 | ((((((var426 & 0xE000) >> 13 | var426 << 3) & 0xC000) >> 14 | ((var426 & 0xE000) >> 13 | var426 << 3) << 2) & 0xFE00) >> 9 | ((((var426 & 0xE000) >> 13 | var426 << 3) & 0xC000) >> 14 | ((var426 & 0xE000) >> 13 | var426 << 3) << 2) << 7) << 14) << 5);
            var10002.setCharAt(var10001, (char)((((((((((var426 & 0xE000) >> 13 | var426 << 3) & 0xC000) >> 14 | ((var426 & 0xE000) >> 13 | var426 << 3) << 2) & 0xFE00) >> 9 | ((((var426 & 0xE000) >> 13 | var426 << 3) & 0xC000) >> 14 | ((var426 & 0xE000) >> 13 | var426 << 3) << 2) << 7) & 0xFFFC) >> 2 | ((((((var426 & 0xE000) >> 13 | var426 << 3) & 0xC000) >> 14 | ((var426 & 0xE000) >> 13 | var426 << 3) << 2) & 0xFE00) >> 9 | ((((var426 & 0xE000) >> 13 | var426 << 3) & 0xC000) >> 14 | ((var426 & 0xE000) >> 13 | var426 << 3) << 2) << 7) << 14) & 0xF800) >> 11 | ((((((((var426 & 0xE000) >> 13 | var426 << 3) & 0xC000) >> 14 | ((var426 & 0xE000) >> 13 | var426 << 3) << 2) & 0xFE00) >> 9 | ((((var426 & 0xE000) >> 13 | var426 << 3) & 0xC000) >> 14 | ((var426 & 0xE000) >> 13 | var426 << 3) << 2) << 7) & 0xFFFC) >> 2 | ((((((var426 & 0xE000) >> 13 | var426 << 3) & 0xC000) >> 14 | ((var426 & 0xE000) >> 13 | var426 << 3) << 2) & 0xFE00) >> 9 | ((((var426 & 0xE000) >> 13 | var426 << 3) & 0xC000) >> 14 | ((var426 & 0xE000) >> 13 | var426 << 3) << 2) << 7) << 14) << 5));
        }
        var10000 = var10000.gam(KryptonClient.ou(var10002.toString())).oli(CustomVertexFormats.vhg, VertexFormat.class_5596.field_27379);
        var10002 = new StringBuilder("\u7f92\uff8d\u7f89\uff8b\u7f8b\uff92\u7f92\u7f70\uff91\u7f90\u7f92\u7f88\u7f8a\u7f90\uff8f\u7f90\uff92\uff70\uff94\u7f8b\uff92\uff93");
        for (var10001 = 0; var10001 < 22; ++var10001) {
            int var434 = var10002.charAt(var10001) + 193 + 106 - 132;
            int var839 = (var434 & 0x8000) >> 15;
            int var435 = (var434 & 0x8000) >> 15 | var434 << 1;
            int var840 = (((var434 & 0x8000) >> 15 | var434 << 1) & 0) >> 16;
            char var436 = (char)(((var839 | var434 << 1) & 0) >> 16 | ((var434 & 0x8000) >> 15 | var434 << 1) << 0);
            var10002.setCharAt(var10001, (char)(var840 | var435 << 0));
        }
        var10000 = var10000.thj(KryptonClient.ou(var10002.toString()));
        var10002 = new StringBuilder("\u9972\u4172\u0972\u2172\u2972\u9172\u9972\u797c\u8172\u7972\u9972\uf973\u1972\u7972\u6172\u7972\u9172\u717c\u3172\u9172\u0972\u3972");
        for (var10001 = 0; var10001 < 22; ++var10001) {
            int var439 = (var10002.charAt(var10001) ^ 0x25) - 77 - 237 ^ 0x1E;
            char var440 = (char)((var439 & 0xF800) >> 11 | var439 << 5);
            var10002.setCharAt(var10001, (char)((var439 & 0xF800) >> 11 | var439 << 5));
        }
        mfh = RenderPipelines.hd(var10000.ptz(KryptonClient.ou(var10002.toString())).miv(DepthTestFunction.NO_DEPTH_TEST).sc(false).ybeh(BlendFunction.TRANSLUCENT).ok(true).wtq());
        var10000 = new PipelineBuilder(dq);
        var10002 = new StringBuilder("\u8807\u7107\u8807\u7d07\u7407\u7107\u7607\u7d07\ub707\u8d07\u7107\ua707\u7b07\u7707\u7407\u7707\u8a07\u7d07\u7c07\ua707\u7407\u7107\u7607\u7d07\u8b07");
        for (var10001 = 0; var10001 < 25; ++var10001) {
            char var443 = var10002.charAt(var10001);
            char var446 = (char)(((((((var443 & 0xFFFF) >> 0 | var443 << 16) & 0xF800) >> 11 | ((var443 & 0xFFFF) >> 0 | var443 << 16) << 5) - 158 ^ 0x5D) & 0xE000) >> 13 | (((((var443 & 0xFFFF) >> 0 | var443 << 16) & 0xF800) >> 11 | ((var443 & 0xFFFF) >> 0 | var443 << 16) << 5) - 158 ^ 0x5D) << 3);
            var10002.setCharAt(var10001, (char)(((((((var443 & 0xFFFF) >> 0 | var443 << 16) & 0xF800) >> 11 | ((var443 & 0xFFFF) >> 0 | var443 << 16) << 5) - 158 ^ 0x5D) & 0xE000) >> 13 | (((((var443 & 0xFFFF) >> 0 | var443 << 16) & 0xF800) >> 11 | ((var443 & 0xFFFF) >> 0 | var443 << 16) << 5) - 158 ^ 0x5D) << 3));
        }
        var10000 = var10000.gam(KryptonClient.ou(var10002.toString())).oli(CustomVertexFormats.vhg, VertexFormat.class_5596.field_29344);
        var10002 = new StringBuilder("\ubfde\udfe0\uffe1\u5fe0\u7fe0\u9fde\ubfde\u3fd8\udfdf\u3fe0\ubfde\u3fe2\ubfe0\u3fe0\u5fdf\u3fe0\u9fde\u1fd8\u1fdf\u7fe0\u9fde\u5fde");
        for (var10001 = 0; var10001 < 22; ++var10001) {
            char var449 = var10002.charAt(var10001);
            char var450 = (char)((((var449 & 0xE000) >> 13 | var449 << 3) + 139 - 53 ^ 0xBA) + 130);
            var10002.setCharAt(var10001, (char)((((var449 & 0xE000) >> 13 | var449 << 3) + 139 - 53 ^ 0xBA) + 130));
        }
        var10000 = var10000.thj(KryptonClient.ou(var10002.toString()));
        var10002 = new StringBuilder("\u0a01\uff00\uf800\ufb00\ufc00\u0901\u0a01\uc600\u0701\u0601\u0a01\uf600\ufa00\u0601\u0301\u0601\u0901\uc500\ufd00\u0901\uf800\ufe00");
        for (var10001 = 0; var10001 < 22; ++var10001) {
            int var453 = var10002.charAt(var10001);
            int var846 = (var453 & 0xFC00) >> 10;
            int var454 = (var453 & 0xFC00) >> 10 | var453 << 6;
            int var847 = (((var453 & 0xFC00) >> 10 | var453 << 6) & 0xFC00) >> 10;
            var453 = ((var846 | var453 << 6) & 0xFC00) >> 10 | ((var453 & 0xFC00) >> 10 | var453 << 6) << 6;
            var846 = ((var847 | var454 << 6) & 0xFFF0) >> 4;
            int var456 = (((var847 | var454 << 6) & 0xFFF0) >> 4 | var453 << 12) - 151;
            int var849 = ((((var847 | var454 << 6) & 0xFFF0) >> 4 | var453 << 12) - 151 & 0) >> 16;
            char var457 = (char)(((var846 | var453 << 12) - 151 & 0) >> 16 | (((var847 | var454 << 6) & 0xFFF0) >> 4 | var453 << 12) - 151 << 0);
            var10002.setCharAt(var10001, (char)(var849 | var456 << 0));
        }
        qkn = RenderPipelines.hd(var10000.ptz(KryptonClient.ou(var10002.toString())).miv(DepthTestFunction.NO_DEPTH_TEST).sc(false).ybeh(BlendFunction.TRANSLUCENT).ok(true).wtq());
        var10000 = new PipelineBuilder(dq);
        var10002 = new StringBuilder("\u4a8b\u4aef\u4a8b\u4adf\u4afb\u4aef\u4af3\u4adf\u4bf7\u4a9f\u4aef\u4a37\u4a9b\u4adf\u4aab\u4a9b\u4a9f\u4a83\u4adf\u4adb");
        for (var10001 = 0; var10001 < 20; ++var10001) {
            char var460 = var10002.charAt(var10001);
            char var463 = (char)((((((((var460 & 0xFFFF) >> 0 | var460 << 16) & 0xF800) >> 11 | ((var460 & 0xFFFF) >> 0 | var460 << 16) << 5) ^ 0x69) & 0xFF80) >> 7 | (((((var460 & 0xFFFF) >> 0 | var460 << 16) & 0xF800) >> 11 | ((var460 & 0xFFFF) >> 0 | var460 << 16) << 5) ^ 0x69) << 9) ^ 0xD2);
            var10002.setCharAt(var10001, (char)((((((((var460 & 0xFFFF) >> 0 | var460 << 16) & 0xF800) >> 11 | ((var460 & 0xFFFF) >> 0 | var460 << 16) << 5) ^ 0x69) & 0xFF80) >> 7 | (((((var460 & 0xFFFF) >> 0 | var460 << 16) & 0xF800) >> 11 | ((var460 & 0xFFFF) >> 0 | var460 << 16) << 5) ^ 0x69) << 9) ^ 0xD2));
        }
        var10000 = var10000.gam(KryptonClient.ou(var10002.toString())).oli(CustomVertexFormats.uzp, VertexFormat.class_5596.field_27379);
        var10002 = new StringBuilder("\u00b4\u00b3\u00baGF\u00b5\u00b4\u00e8\u00ab\u00a8\u00b4\u00b8\u00b7F\u00a3\u00b8D\u00a8\u00bf\u00a8\u00b5\u00e9\u00a1F\u00b5\u00b7");
        for (var10001 = 0; var10001 < 26; ++var10001) {
            var10002.setCharAt(var10001, (char)(((var10002.charAt(var10001) ^ 0x71 ^ 0xB5) - 4 ^ 0x99) - 130));
        }
        var10000 = var10000.thj(KryptonClient.ou(var10002.toString()));
        var10002 = new StringBuilder("\u02d8\u02cd\u02c6\u02c9\u02ca\u02d7\u02d8\u0294\u02d5\u02d4\u02d8\u02c4\u02d9\u02ca\u02dd\u02c4\u02c8\u02d4\u02d1\u02d4\u02d7\u0293\u02cb\u02d7\u02c6\u02cc");
        for (var10001 = 0; var10001 < 26; ++var10001) {
            var10002.setCharAt(var10001, (char)(var10002.charAt(var10001) - 254 - 205 + 89 - 182 - 61));
        }
        var10000 = var10000.ptz(KryptonClient.ou(var10002.toString()));
        var10002 = new StringBuilder("\ua403\u7ffc\u2bfc\u67fc\u9803\ua803\ua403\ub003\u67fc");
        for (var10001 = 0; var10001 < 9; ++var10001) {
            char var470 = var10002.charAt(var10001);
            char var471 = (char)((((var470 & 0xFC00) >> 10 | var470 << 6) ^ 0xEF) + 114 - 9 + 6);
            var10002.setCharAt(var10001, (char)((((var470 & 0xFC00) >> 10 | var470 << 6) ^ 0xEF) + 114 - 9 + 6));
        }
        nl = RenderPipelines.hd(var10000.inz(var10002.toString()).miv(DepthTestFunction.NO_DEPTH_TEST).sc(false).ybeh(BlendFunction.TRANSLUCENT).ok(true).wtq());
        var10000 = new PipelineBuilder(dq);
        var10002 = new StringBuilder("\u01b6\u01cd\u01b6\u01c9\u01d2\u01cd\u01d4\u01c9\u0213\u01bb\u01d3\u01b8\u01d2\u01ca\u01a3\u01ba\u01c9\u01be\u01ba\u01b9\u01b8\u01c9\u01ca");
        for (var10001 = 0; var10001 < 23; ++var10001) {
            var10002.setCharAt(var10001, (char)(var10002.charAt(var10001) - 100 - 209 + 17 - 113 ^ 0x51));
        }
        var10000 = var10000.gam(KryptonClient.ou(var10002.toString())).oli(CustomVertexFormats.vmx, VertexFormat.class_5596.field_27379);
        var10002 = new StringBuilder("\ueb3f\uf5ff\uf3bf\uf6ff\uf6bf\ueb7f\ueb3f\uf83f\ue7ff\ue83f\ueb3f\uf43f\ueaff\uf6bf\ue9ff\uf43f\uf73f\ue83f\ue8ff\ue83f\ueb7f\uf87f\uea7f\uf6bf\ueb7f\ueaff");
        for (var10001 = 0; var10001 < 26; ++var10001) {
            char var476 = var10002.charAt(var10001);
            int var854 = (var476 & 0xFFF0) >> 4;
            int var477 = (var476 & 0xFFF0) >> 4 | var476 << 12;
            int var855 = (((var476 & 0xFFF0) >> 4 | var476 << 12) & 0xFFFC) >> 2;
            var476 = (char)(((((var854 | var476 << 12) & 0xFFFC) >> 2 | ((var476 & 0xFFF0) >> 4 | var476 << 12) << 14) - 30 ^ 0x67) + 138);
            var10002.setCharAt(var10001, (char)(((var855 | var477 << 14) - 30 ^ 0x67) + 138));
        }
        var10000 = var10000.thj(KryptonClient.ou(var10002.toString()));
        var10002 = new StringBuilder("\u8ee0\u3ae0\u56e0\u4ae0\u46e0\u92e0\u8ee0\u1edf\u9ae0\u1ee0\u8ee0\udee0\u8ae0\u46e0\u7ae0\udee0\u4ee0\u1ee0\u2ae0\u1ee0\u92e0\u22df\u42e0\u92e0\u56e0\u3ee0");
        for (var10001 = 0; var10001 < 26; ++var10001) {
            char var481 = var10002.charAt(var10001);
            int var856 = (var481 & 0xFFFE) >> 1;
            int var482 = ((var481 & 0xFFFE) >> 1 | var481 << 15) + 145;
            int var857 = (((var481 & 0xFFFE) >> 1 | var481 << 15) + 145 & 0xFE00) >> 9;
            var481 = (char)((((var856 | var481 << 15) + 145 & 0xFE00) >> 9 | ((var481 & 0xFFFE) >> 1 | var481 << 15) + 145 << 7) + 56 ^ 0xAF);
            var10002.setCharAt(var10001, (char)((var857 | var482 << 7) + 56 ^ 0xAF));
        }
        var10000 = var10000.ptz(KryptonClient.ou(var10002.toString()));
        var10002 = new StringBuilder("\u568f\u408f\u358f\u468f\u598f\u558f\u568f\u538f\u468f");
        for (var10001 = 0; var10001 < 9; ++var10001) {
            int var486 = var10002.charAt(var10001) + 81 + 33;
            int var858 = (var486 & 0xF800) >> 11;
            int var487 = (var486 & 0xF800) >> 11 | var486 << 5;
            int var859 = (((var486 & 0xF800) >> 11 | var486 << 5) & 0xE000) >> 13;
            char var488 = (char)((((var858 | var486 << 5) & 0xE000) >> 13 | ((var486 & 0xF800) >> 11 | var486 << 5) << 3) - 226);
            var10002.setCharAt(var10001, (char)((var859 | var487 << 3) - 226));
        }
        zrp = RenderPipelines.hd(var10000.inz(var10002.toString()).miv(DepthTestFunction.NO_DEPTH_TEST).sc(false).ybeh(BlendFunction.TRANSLUCENT).ok(false).wtq());
        var10000 = new PipelineBuilder(dq);
        var10002 = new StringBuilder("\u93e5\u8ce5\u93e5\u80e5\u87e5\u8ce5\u89e5\u80e5\ucae5\u90e5\u8ce5\ubae5\u8fe5\u80e5\u9be5\u8fe5");
        for (var10001 = 0; var10001 < 16; ++var10001) {
            int var491 = var10002.charAt(var10001) + 28;
            char var494 = (char)(((((((var491 & 0xFC00) >> 10 | var491 << 6) & 0xFFFF) >> 0 | ((var491 & 0xFC00) >> 10 | var491 << 6) << 16) ^ 0x79) & 0xC000) >> 14 | (((((var491 & 0xFC00) >> 10 | var491 << 6) & 0xFFFF) >> 0 | ((var491 & 0xFC00) >> 10 | var491 << 6) << 16) ^ 0x79) << 2);
            var10002.setCharAt(var10001, (char)(((((((var491 & 0xFC00) >> 10 | var491 << 6) & 0xFFFF) >> 0 | ((var491 & 0xFC00) >> 10 | var491 << 6) << 16) ^ 0x79) & 0xC000) >> 14 | (((((var491 & 0xFC00) >> 10 | var491 << 6) & 0xFFFF) >> 0 | ((var491 & 0xFC00) >> 10 | var491 << 6) << 16) ^ 0x79) << 2));
        }
        var10000 = var10000.gam(KryptonClient.ou(var10002.toString())).oli(CustomVertexFormats.uzp, VertexFormat.class_5596.field_27379);
        var10002 = new StringBuilder("\u092d\u087d\u080d\u083d\u084d\u091d\u092d\u04ed\u093d\u084d\u097d\u093d\u04dd\u095d\u084d\u091d\u093d");
        for (var10001 = 0; var10001 < 17; ++var10001) {
            int var497 = var10002.charAt(var10001) - 203 - 137 - 169;
            int var863 = (var497 & 0xFFFF) >> 0;
            int var498 = (var497 & 0xFFFF) >> 0 | var497 << 16;
            int var864 = (((var497 & 0xFFFF) >> 0 | var497 << 16) & 0xFFF0) >> 4;
            char var499 = (char)(((var863 | var497 << 16) & 0xFFF0) >> 4 | ((var497 & 0xFFFF) >> 0 | var497 << 16) << 12);
            var10002.setCharAt(var10001, (char)(var864 | var498 << 12));
        }
        var10000 = var10000.thj(KryptonClient.ou(var10002.toString()));
        var10002 = new StringBuilder("\u0270\u0244\u0228\u0234\u0238\u026c\u0270\u0160\u0274\u0238\u0284\u0274\u015c\u023c\u026c\u0228\u0240");
        for (var10001 = 0; var10001 < 17; ++var10001) {
            int var502 = var10002.charAt(var10001) - 80 - 112;
            int var865 = (var502 & 0xF000) >> 12;
            int var503 = (var502 & 0xF000) >> 12 | var502 << 4;
            int var866 = (((var502 & 0xF000) >> 12 | var502 << 4) & 0xFFC0) >> 6;
            char var504 = (char)((((var865 | var502 << 4) & 0xFFC0) >> 6 | ((var502 & 0xF000) >> 12 | var502 << 4) << 10) + 7);
            var10002.setCharAt(var10001, (char)((var866 | var503 << 10) + 7));
        }
        var10000 = var10000.ptz(KryptonClient.ou(var10002.toString()));
        var10002 = new StringBuilder("\ua09a\u1c97\u3097\ue09a\ubc9a\uac9a\ua09a\ud49a\ue09a");
        for (var10001 = 0; var10001 < 9; ++var10001) {
            int var507 = var10002.charAt(var10001) - 153;
            int var867 = (var507 & 0xFFFE) >> 1;
            int var508 = (var507 & 0xFFFE) >> 1 | var507 << 15;
            int var868 = (((var507 & 0xFFFE) >> 1 | var507 << 15) & 0xFE00) >> 9;
            char var509 = (char)(((((var867 | var507 << 15) & 0xFE00) >> 9 | ((var507 & 0xFFFE) >> 1 | var507 << 15) << 7) ^ 0x7A) + 99);
            var10002.setCharAt(var10001, (char)(((var868 | var508 << 7) ^ 0x7A) + 99));
        }
        rmu = RenderPipelines.hd(var10000.inz(var10002.toString()).miv(DepthTestFunction.NO_DEPTH_TEST).sc(false).ybeh(BlendFunction.TRANSLUCENT).ok(true).wtq());
        var10000 = new PipelineBuilder(dq);
        var10002 = new StringBuilder("\ua14f\u314f\ua14f\u014e\u614f\u314f\u814f\u014e\ua14b\ua14f\u914f\ud14f\ue14f\ua14b\u314f\u714f\uc14e\u114f\u014e");
        for (var10001 = 0; var10001 < 19; ++var10001) {
            int var512 = var10002.charAt(var10001) - 206 - 129;
            int var869 = (var512 & 0) >> 16;
            int var513 = (var512 & 0) >> 16 | var512 << 0;
            int var870 = (((var512 & 0) >> 16 | var512 << 0) & 0xF000) >> 12;
            char var514 = (char)((((var869 | var512 << 0) & 0xF000) >> 12 | ((var512 & 0) >> 16 | var512 << 0) << 4) + 102);
            var10002.setCharAt(var10001, (char)((var870 | var513 << 4) + 102));
        }
        var10000 = var10000.gam(KryptonClient.ou(var10002.toString())).oli(CustomVertexFormats.qmk, VertexFormat.class_5596.field_27379);
        var10002 = new StringBuilder("\ub9c1\uaec1\ua7c1\uaac1\uabc1\ub8c1\ub9c1\u75c1\ub6c1\ub5c1\ub9c1\ubac1\u73c1\ub6c1\ub8c1\ub5c1\ua9c1\uabc1\ub9c1\ub9c1\u75c1\ua8c1\ua7c1\ub9c1\uabc1\u74c1\ubcc1\uabc1\ub8c1\ubac1");
        for (var10001 = 0; var10001 < 30; ++var10001) {
            int var517 = var10002.charAt(var10001) - 246;
            int var871 = (var517 & 0xFFFC) >> 2;
            int var518 = ((var517 & 0xFFFC) >> 2 | var517 << 14) - 51;
            int var872 = (((var517 & 0xFFFC) >> 2 | var517 << 14) - 51 & 0xFFC0) >> 6;
            char var519 = (char)((((var871 | var517 << 14) - 51 & 0xFFC0) >> 6 | ((var517 & 0xFFFC) >> 2 | var517 << 14) - 51 << 10) + 188);
            var10002.setCharAt(var10001, (char)((var872 | var518 << 10) + 188));
        }
        var10000 = var10000.thj(KryptonClient.ou(var10002.toString()));
        var10002 = new StringBuilder("\ucf1d\u771d\u3f1d\u571d\u5f1d\uc71d\ucf1d\uaf1f\ub71d\uaf1d\ucf1d\ud71d\u9f1f\ub71d\uc71d\uaf1d\u4f1d\u5f1d\ucf1d\ucf1d\uaf1f\u7f1d\u9f1d\u3f1d\u6f1d\u5f1d\ua71f\u671d\uc71d\u3f1d\u6f1d");
        for (var10001 = 0; var10001 < 31; ++var10001) {
            int var522 = var10002.charAt(var10001) ^ 0xE2;
            int var873 = (var522 & 0xF800) >> 11;
            int var523 = ((var522 & 0xF800) >> 11 | var522 << 5) - 28 + 150;
            int var874 = (((var522 & 0xF800) >> 11 | var522 << 5) - 28 + 150 & 0) >> 16;
            char var524 = (char)(((var873 | var522 << 5) - 28 + 150 & 0) >> 16 | ((var522 & 0xF800) >> 11 | var522 << 5) - 28 + 150 << 0);
            var10002.setCharAt(var10001, (char)(var874 | var523 << 0));
        }
        var10000 = var10000.ptz(KryptonClient.ou(var10002.toString()));
        var10002 = new StringBuilder("\uc03e\u4039\u8036\uc03a\u803f\u803e\uc03e>\uc03a");
        for (var10001 = 0; var10001 < 9; ++var10001) {
            int var527 = var10002.charAt(var10001);
            int var875 = (var527 & 0xFE00) >> 9;
            int var528 = (var527 & 0xFE00) >> 9 | var527 << 7;
            int var876 = (((var527 & 0xFE00) >> 9 | var527 << 7) & 0xFFFC) >> 2;
            var527 = ((var875 | var527 << 7) & 0xFFFC) >> 2 | ((var527 & 0xFE00) >> 9 | var527 << 7) << 14;
            var875 = ((var876 | var528 << 14) & 0xFE00) >> 9;
            int var530 = ((var876 | var528 << 14) & 0xFE00) >> 9 | var527 << 7;
            int var878 = ((((var876 | var528 << 14) & 0xFE00) >> 9 | var527 << 7) & 0xFC00) >> 10;
            char var531 = (char)((((var875 | var527 << 7) & 0xFC00) >> 10 | (((var876 | var528 << 14) & 0xFE00) >> 9 | var527 << 7) << 6) - 134);
            var10002.setCharAt(var10001, (char)((var878 | var530 << 6) - 134));
        }
        var10000 = var10000.inz(var10002.toString());
        var10002 = new StringBuilder("\u7758\u5d58\u5858\u6758\u7c58\u7858\u7758\u7258\u6758\u4b58");
        for (var10001 = 0; var10001 < 10; ++var10001) {
            char var534 = var10002.charAt(var10001);
            char var537 = (char)(((((((var534 & 0xFFFC) >> 2 | var534 << 14) - 65 & 0xFFFF) >> 0 | ((var534 & 0xFFFC) >> 2 | var534 << 14) - 65 << 16) ^ 0xD5) & 0xFFC0) >> 6 | (((((var534 & 0xFFFC) >> 2 | var534 << 14) - 65 & 0xFFFF) >> 0 | ((var534 & 0xFFFC) >> 2 | var534 << 14) - 65 << 16) ^ 0xD5) << 10);
            var10002.setCharAt(var10001, (char)(((((((var534 & 0xFFFC) >> 2 | var534 << 14) - 65 & 0xFFFF) >> 0 | ((var534 & 0xFFFC) >> 2 | var534 << 14) - 65 << 16) ^ 0xD5) & 0xFFC0) >> 6 | (((((var534 & 0xFFFC) >> 2 | var534 << 14) - 65 & 0xFFFF) >> 0 | ((var534 & 0xFFFC) >> 2 | var534 << 14) - 65 << 16) ^ 0xD5) << 10));
        }
        var10000 = var10000.inz(var10002.toString());
        var10002 = new StringBuilder("\u8024;5\u8036\u802e<\u8036<");
        for (var10001 = 0; var10001 < 8; ++var10001) {
            char var540 = var10002.charAt(var10001);
            int var882 = (var540 & '\u0000') >> 16;
            int var541 = (var540 & '\u0000') >> 16 | var540 << 0;
            int var883 = (((var540 & '\u0000') >> 16 | var540 << 0) & 0x8000) >> 15;
            var540 = (char)((((var882 | var540 << 0) & 0x8000) >> 15 | ((var540 & '\u0000') >> 16 | var540 << 0) << 1) ^ 0xA8 ^ 0xE0 ^ 0x51);
            var10002.setCharAt(var10001, (char)((var883 | var541 << 1) ^ 0xA8 ^ 0xE0 ^ 0x51));
        }
        var10000 = var10000.pp(var10002.toString(), class_10789.field_60031);
        var10002 = new StringBuilder("\u0124\u0204\u0264\u0254\u0244\u014c\u0264\u02cc\u0264");
        for (var10001 = 0; var10001 < 9; ++var10001) {
            int var545 = var10002.charAt(var10001) + 158 + 101 ^ 0x6F;
            int var884 = (var545 & 0xFC00) >> 10;
            int var546 = (var545 & 0xFC00) >> 10 | var545 << 6;
            int var885 = (((var545 & 0xFC00) >> 10 | var545 << 6) & 0xFE00) >> 9;
            char var547 = (char)(((var884 | var545 << 6) & 0xFE00) >> 9 | ((var545 & 0xFC00) >> 10 | var545 << 6) << 7);
            var10002.setCharAt(var10001, (char)(var885 | var546 << 7));
        }
        lce = RenderPipelines.hd(var10000.pp(var10002.toString(), class_10789.field_60031).miv(DepthTestFunction.NO_DEPTH_TEST).sc(false).ybeh(BlendFunction.TRANSLUCENT).ok(false).wtq());
        var10000 = new PipelineBuilder(dq);
        var10002 = new StringBuilder("\u5fc5\ubfc6\u5fc5\u3fc7\udfc5\ubfc6\u1fc6\u3fc7\u7fce\u9fc7\udfc5\u3fc5\u9fc5\u7fce\udfc6\u7fc6\u7fc5\u1fc6");
        for (var10001 = 0; var10001 < 18; ++var10001) {
            int var550 = var10002.charAt(var10001) ^ 0x34;
            char var551 = (char)((((var550 & 0xE000) >> 13 | var550 << 3) ^ 0xBE) + 223 ^ 0x63);
            var10002.setCharAt(var10001, (char)((((var550 & 0xE000) >> 13 | var550 << 3) ^ 0xBE) + 223 ^ 0x63));
        }
        var10000 = var10000.gam(KryptonClient.ou(var10002.toString())).oli(CustomVertexFormats.qmk, VertexFormat.class_5596.field_27379);
        var10002 = new StringBuilder("\uff1e\uff21\uff28\uff2d\uff2c\uff17\uff1e\uff5a\uff27\uff25\uff1c\uff17\uff63\uff1b\uff2c\uff17\uff1d");
        for (var10001 = 0; var10001 < 17; ++var10001) {
            var10002.setCharAt(var10001, (char)((var10002.charAt(var10001) + 123 + 142 ^ 0xDB) - 91 - 46));
        }
        var10000 = var10000.thj(KryptonClient.ou(var10002.toString()));
        var10002 = new StringBuilder("\u10aa\u0fca\u0eea\u0f4a\u0f6a\u108a\u10aa\u082a\u0e8a\u104a\u116a\u108a\u0e2a\u0f4a\u102a\u112a\u100a\u080a\u0f0a\u108a\u0eea\u0f2a");
        for (var10001 = 0; var10001 < 22; ++var10001) {
            int var556 = var10002.charAt(var10001) ^ 0x4A;
            int var887 = (var556 & 0xFFE0) >> 5;
            int var557 = ((var556 & 0xFFE0) >> 5 | var556 << 11) - 21;
            int var888 = (((var556 & 0xFFE0) >> 5 | var556 << 11) - 21 & 0) >> 16;
            char var558 = (char)((((var887 | var556 << 11) - 21 & 0) >> 16 | ((var556 & 0xFFE0) >> 5 | var556 << 11) - 21 << 0) + 1);
            var10002.setCharAt(var10001, (char)((var888 | var557 << 0) + 1));
        }
        var10000 = var10000.ptz(KryptonClient.ou(var10002.toString()));
        var10002 = new StringBuilder("\u0b4e\u09ee\u093e\u0a4e\u0b7e\u0b3e\u0b4e\u0b1e\u0a4e");
        for (var10001 = 0; var10001 < 9; ++var10001) {
            int var561 = var10002.charAt(var10001);
            int var889 = (var561 & 0xF000) >> 12;
            int var562 = (var561 & 0xF000) >> 12 | var561 << 4;
            int var890 = (((var561 & 0xF000) >> 12 | var561 << 4) & 0xC000) >> 14;
            var561 = (((var889 | var561 << 4) & 0xC000) >> 14 | ((var561 & 0xF000) >> 12 | var561 << 4) << 2) + 127;
            var889 = ((var890 | var562 << 2) + 127 & 0xFFF0) >> 4;
            int var564 = ((var890 | var562 << 2) + 127 & 0xFFF0) >> 4 | var561 << 12;
            int var892 = ((((var890 | var562 << 2) + 127 & 0xFFF0) >> 4 | var561 << 12) & 0xFFC0) >> 6;
            char var565 = (char)(((var889 | var561 << 12) & 0xFFC0) >> 6 | (((var890 | var562 << 2) + 127 & 0xFFF0) >> 4 | var561 << 12) << 10);
            var10002.setCharAt(var10001, (char)(var892 | var564 << 10));
        }
        var10000 = var10000.inz(var10002.toString());
        var10002 = new StringBuilder("\u0b80\u0e40\u0d60\u0d80\u0b40\u0fe0\u0d40\u0fe0");
        for (var10001 = 0; var10001 < 8; ++var10001) {
            int var568 = var10002.charAt(var10001);
            int var893 = (var568 & 0xFFF0) >> 4;
            int var569 = (var568 & 0xFFF0) >> 4 | var568 << 12;
            int var894 = (((var568 & 0xFFF0) >> 4 | var568 << 12) & 0xFFFE) >> 1;
            var568 = (((var893 | var568 << 12) & 0xFFFE) >> 1 | ((var568 & 0xFFF0) >> 4 | var568 << 12) << 15) ^ 0x1E;
            var893 = (((var894 | var569 << 15) ^ 0x1E) & 0xFFC0) >> 6;
            int var571 = (((var894 | var569 << 15) ^ 0x1E) & 0xFFC0) >> 6 | var568 << 10;
            int var896 = (((((var894 | var569 << 15) ^ 0x1E) & 0xFFC0) >> 6 | var568 << 10) & 0xFC00) >> 10;
            char var572 = (char)(((var893 | var568 << 10) & 0xFC00) >> 10 | ((((var894 | var569 << 15) ^ 0x1E) & 0xFFC0) >> 6 | var568 << 10) << 6);
            var10002.setCharAt(var10001, (char)(var896 | var571 << 6));
        }
        mcw = RenderPipelines.hd(var10000.pp(var10002.toString(), class_10789.field_60031).miv(DepthTestFunction.NO_DEPTH_TEST).sc(false).ybeh(BlendFunction.TRANSLUCENT).ok(false).wtq());
        var10000 = new PipelineBuilder(dq);
        var10002 = new StringBuilder("\u86f3\u8b73\u86f3\u8d73\u88f3\u8b73\u87f3\u8d73\u6873\u8df3\u88f3\u8573\u85f3\u6873\u8573\u86f3");
        for (var10001 = 0; var10001 < 16; ++var10001) {
            int var575 = var10002.charAt(var10001) - 202 ^ 0x29;
            char var576 = (char)(((var575 & 0xFF80) >> 7 | var575 << 9) - 190 ^ 0x3E);
            var10002.setCharAt(var10001, (char)(((var575 & 0xFF80) >> 7 | var575 << 9) - 190 ^ 0x3E));
        }
        var10000 = var10000.gam(KryptonClient.ou(var10002.toString())).oli(CustomVertexFormats.qmk, VertexFormat.class_5596.field_27379);
        var10002 = new StringBuilder("\ue880\ue5c0\ue200\ue4c0\ue500\ue840\ue880\ud780\ue440\ue6c0\ue900\ue840\ud740\ue940\ue500\ue840\ue8c0");
        for (var10001 = 0; var10001 < 17; ++var10001) {
            char var579 = var10002.charAt(var10001);
            char var582 = (char)(((((((var579 & 0xFE00) >> 9 | var579 << 7) & 0xFFFF) >> 0 | ((var579 & 0xFE00) >> 9 | var579 << 7) << 16) - 133 & 0xE000) >> 13 | ((((var579 & 0xFE00) >> 9 | var579 << 7) & 0xFFFF) >> 0 | ((var579 & 0xFE00) >> 9 | var579 << 7) << 16) - 133 << 3) + 250);
            var10002.setCharAt(var10001, (char)(((((((var579 & 0xFE00) >> 9 | var579 << 7) & 0xFFFF) >> 0 | ((var579 & 0xFE00) >> 9 | var579 << 7) << 16) - 133 & 0xE000) >> 13 | ((((var579 & 0xFE00) >> 9 | var579 << 7) & 0xFFFF) >> 0 | ((var579 & 0xFE00) >> 9 | var579 << 7) << 16) - 133 << 3) + 250));
        }
        var10000 = var10000.thj(KryptonClient.ou(var10002.toString()));
        var10002 = new StringBuilder("\u18b0\u1ef0\u1d30\u1bf0\u1c30\u1870\u18b0\u0db0\u1c70\u1df0\u1830\u1870\u11b0\u1830\u18f0\u0d70\u1b70\u1870\u1d30\u1bb0");
        for (var10001 = 0; var10001 < 20; ++var10001) {
            char var585 = var10002.charAt(var10001);
            int var901 = (var585 & 0xFFF0) >> 4;
            int var586 = ((var585 & 0xFFF0) >> 4 | var585 << 12) - 159 + 168;
            int var902 = (((var585 & 0xFFF0) >> 4 | var585 << 12) - 159 + 168 & 0xFFFC) >> 2;
            var585 = (char)((((var901 | var585 << 12) - 159 + 168 & 0xFFFC) >> 2 | ((var585 & 0xFFF0) >> 4 | var585 << 12) - 159 + 168 << 14) ^ 0x16);
            var10002.setCharAt(var10001, (char)((var902 | var586 << 14) ^ 0x16));
        }
        var10000 = var10000.ptz(KryptonClient.ou(var10002.toString()));
        var10002 = new StringBuilder("\u03ed\u0495\u0471\u03ad\u0421\u03f1\u03ed\u0409\u03ad");
        for (var10001 = 0; var10001 < 9; ++var10001) {
            int var590 = var10002.charAt(var10001) + 14 - 158 - 29;
            char var591 = (char)(((var590 & 0xFFFC) >> 2 | var590 << 14) ^ 0xA5);
            var10002.setCharAt(var10001, (char)(((var590 & 0xFFFC) >> 2 | var590 << 14) ^ 0xA5));
        }
        var10000 = var10000.inz(var10002.toString());
        var10002 = new StringBuilder("\u2002\uc004\u5005\u2005\u4002\u1004\u4005\u1004");
        for (var10001 = 0; var10001 < 8; ++var10001) {
            char var594 = var10002.charAt(var10001);
            char var597 = (char)(((((((var594 & 0xF000) >> 12 | var594 << 4) & 0) >> 16 | ((var594 & 0xF000) >> 12 | var594 << 4) << 0) + 178 & 0xFFFF) >> 0 | ((((var594 & 0xF000) >> 12 | var594 << 4) & 0) >> 16 | ((var594 & 0xF000) >> 12 | var594 << 4) << 0) + 178 << 16) - 146);
            var10002.setCharAt(var10001, (char)(((((((var594 & 0xF000) >> 12 | var594 << 4) & 0) >> 16 | ((var594 & 0xF000) >> 12 | var594 << 4) << 0) + 178 & 0xFFFF) >> 0 | ((((var594 & 0xF000) >> 12 | var594 << 4) & 0) >> 16 | ((var594 & 0xF000) >> 12 | var594 << 4) << 0) + 178 << 16) - 146));
        }
        oka = RenderPipelines.hd(var10000.pp(var10002.toString(), class_10789.field_60031).miv(DepthTestFunction.NO_DEPTH_TEST).sc(false).ybeh(BlendFunction.TRANSLUCENT).ok(false).wtq());
        var10000 = new PipelineBuilder(dq);
        var10002 = new StringBuilder("\u00f7\u00f0\u00f7\u00ec\u00f3\u00f0\u00f5\u00ec\u00b6\u00f9\u00f6\u00fc\u00f5\u00eb\u00ec\u00eb\u00e6\u00ee\u00f3\u00e8\u00fa\u00fa");
        for (var10001 = 0; var10001 < 22; ++var10001) {
            var10002.setCharAt(var10001, (char)(var10002.charAt(var10001) + 88 - 126 + 199 - 106 - 190));
        }
        var10000 = var10000.gam(KryptonClient.ou(var10002.toString())).oli(CustomVertexFormats.qmk, VertexFormat.class_5596.field_27379);
        var10002 = new StringBuilder("\u013e\u0111\u0108\u010d\u010c\u013f\u013e\u017a\u013f\u013a\u013c\u013b\u010d\u010c\u010d\u010a\u0112\u0115\u0108\u013e\u013e\u017b\u0143\u010c\u013f\u013d");
        for (var10001 = 0; var10001 < 26; ++var10001) {
            var10002.setCharAt(var10001, (char)((var10002.charAt(var10001) - 136 ^ 0xCF ^ 0x1C) + 109 - 95));
        }
        var10000 = var10000.thj(KryptonClient.ou(var10002.toString()));
        var10002 = new StringBuilder("\uf73c\uf1bc\uee3c\uefbc\uf03c\uf6bc\uf73c\ud53c\uf6bc\uf53c\uf83c\uf4bc\uefbc\uf03c\uefbc\ued3c\uf13c\uf3bc\uee3c\uf73c\uf73c\ud4bc\uf0bc\uf6bc\uee3c\uf13c");
        for (var10001 = 0; var10001 < 26; ++var10001) {
            char var604 = var10002.charAt(var10001);
            char var607 = (char)(((((((var604 & 0xFFFF) >> 0 | var604 << 16) - 189 & 0xFC00) >> 10 | ((var604 & 0xFFFF) >> 0 | var604 << 16) - 189 << 6) & 0xE000) >> 13 | ((((var604 & 0xFFFF) >> 0 | var604 << 16) - 189 & 0xFC00) >> 10 | ((var604 & 0xFFFF) >> 0 | var604 << 16) - 189 << 6) << 3) + 135);
            var10002.setCharAt(var10001, (char)(((((((var604 & 0xFFFF) >> 0 | var604 << 16) - 189 & 0xFC00) >> 10 | ((var604 & 0xFFFF) >> 0 | var604 << 16) - 189 << 6) & 0xE000) >> 13 | ((((var604 & 0xFFFF) >> 0 | var604 << 16) - 189 & 0xFC00) >> 10 | ((var604 & 0xFFFF) >> 0 | var604 << 16) - 189 << 6) << 3) + 135));
        }
        var10000 = var10000.ptz(KryptonClient.ou(var10002.toString()));
        var10002 = new StringBuilder("\u7833\uf805\ub80c\u3831\u7833\ub830\u380b\u7837\u3832");
        for (var10001 = 0; var10001 < 9; ++var10001) {
            int var610 = (var10002.charAt(var10001) ^ 0x92) - 135;
            int var910 = (var610 & 0xF800) >> 11;
            int var611 = ((var610 & 0xF800) >> 11 | var610 << 5) ^ 0xE7;
            int var911 = ((((var610 & 0xF800) >> 11 | var610 << 5) ^ 0xE7) & 0xFFF8) >> 3;
            char var612 = (char)((((var910 | var610 << 5) ^ 0xE7) & 0xFFF8) >> 3 | (((var610 & 0xF800) >> 11 | var610 << 5) ^ 0xE7) << 13);
            var10002.setCharAt(var10001, (char)(var911 | var611 << 13));
        }
        var10000 = var10000.inz(var10002.toString());
        var10002 = new StringBuilder("\u00f6\u0019\u00ec\u0002\u0002\u00f1\u00ec\u0001\u00ec");
        for (var10001 = 0; var10001 < 9; ++var10001) {
            int var615 = var10002.charAt(var10001) ^ 0xCE;
            int var912 = (var615 & 0xFFFF) >> 0;
            int var616 = ((var615 & 0xFFFF) >> 0 | var615 << 16) ^ 0x5D;
            int var913 = ((((var615 & 0xFFFF) >> 0 | var615 << 16) ^ 0x5D) & 0) >> 16;
            char var617 = (char)(((((var912 | var615 << 16) ^ 0x5D) & 0) >> 16 | (((var615 & 0xFFFF) >> 0 | var615 << 16) ^ 0x5D) << 0) - 30);
            var10002.setCharAt(var10001, (char)((var913 | var616 << 0) - 30));
        }
        vrvh = RenderPipelines.hd(var10000.pp(var10002.toString(), class_10789.field_60031).miv(DepthTestFunction.NO_DEPTH_TEST).sc(false).ybeh(BlendFunction.TRANSLUCENT).ok(false).wtq());
        var10000 = new PipelineBuilder(dq);
        var10002 = new StringBuilder("\u70bd\u00bd\u70bd\uc0ba\u30bd\u00bd\u50bd\uc0ba\u60b9\u90ba\u30bd\uc0bd\u90bd\u60ba\ua0bd\u80ba\u40bd\u70bd\u30bd\uc0ba");
        for (var10001 = 0; var10001 < 20; ++var10001) {
            int var620 = var10002.charAt(var10001) ^ 0xB1;
            int var914 = (var620 & 0xC000) >> 14;
            int var621 = (var620 & 0xC000) >> 14 | var620 << 2;
            int var915 = (((var620 & 0xC000) >> 14 | var620 << 2) & 0xC000) >> 14;
            char var622 = (char)((((var914 | var620 << 2) & 0xC000) >> 14 | ((var620 & 0xC000) >> 14 | var620 << 2) << 2) + 69 - 156);
            var10002.setCharAt(var10001, (char)((var915 | var621 << 2) + 69 - 156));
        }
        var10000 = var10000.gam(KryptonClient.ou(var10002.toString())).oli(CustomVertexFormats.qmk, VertexFormat.class_5596.field_27379);
        var10002 = new StringBuilder("\ua200\u8c00\u7e00\u8400\u8600\ua000\ua200\u1a00\u8000\u9400\ua600\ua000\u7a00\ua200\u7e00\u9600\u9c00\u9400\u8600\u1800\ua800\u8600\ua000\ua400");
        for (var10001 = 0; var10001 < 24; ++var10001) {
            int var625 = var10002.charAt(var10001);
            int var916 = (var625 & 0xE000) >> 13;
            int var626 = (var625 & 0xE000) >> 13 | var625 << 3;
            int var917 = (((var625 & 0xE000) >> 13 | var625 << 3) & 0xFC00) >> 10;
            var625 = (((var916 | var625 << 3) & 0xFC00) >> 10 | ((var625 & 0xE000) >> 13 | var625 << 3) << 6) + 136;
            var916 = ((var917 | var626 << 6) + 136 & 0x8000) >> 15;
            int var628 = ((var917 | var626 << 6) + 136 & 0x8000) >> 15 | var625 << 1;
            int var919 = ((((var917 | var626 << 6) + 136 & 0x8000) >> 15 | var625 << 1) & 0xFFF8) >> 3;
            char var629 = (char)(((var916 | var625 << 1) & 0xFFF8) >> 3 | (((var917 | var626 << 6) + 136 & 0x8000) >> 15 | var625 << 1) << 13);
            var10002.setCharAt(var10001, (char)(var919 | var628 << 13));
        }
        var10000 = var10000.thj(KryptonClient.ou(var10002.toString()));
        var10002 = new StringBuilder("\u90c4\uc0c5\u70c6\u80c5\ub0c5\u60c5\u90c4\u50c9\u60c6\u00c5\ub0c4\u60c5\u50c6\u90c4\u70c6\u30c5\u40c5\u00c5\ub0c5\u20c9\ua0c5\u60c5\u70c6\ud0c5");
        for (var10001 = 0; var10001 < 24; ++var10001) {
            int var632 = var10002.charAt(var10001) - 192;
            int var920 = (var632 & 0xFC00) >> 10;
            int var633 = (var632 & 0xFC00) >> 10 | var632 << 6;
            int var921 = (((var632 & 0xFC00) >> 10 | var632 << 6) & 0xFFFC) >> 2;
            char var634 = (char)(((((var920 | var632 << 6) & 0xFFFC) >> 2 | ((var632 & 0xFC00) >> 10 | var632 << 6) << 14) ^ 0xF9) - 61);
            var10002.setCharAt(var10001, (char)(((var921 | var633 << 14) ^ 0xF9) - 61));
        }
        var10000 = var10000.ptz(KryptonClient.ou(var10002.toString()));
        var10002 = new StringBuilder("\u3f45\ubf0f\u7f18\uff13\u3f45\u7f44\uff0d\u3f11\uff46");
        for (var10001 = 0; var10001 < 9; ++var10001) {
            int var637 = (var10002.charAt(var10001) + 35 + 241 ^ 0x18) - 36;
            char var638 = (char)((var637 & 0xC000) >> 14 | var637 << 2);
            var10002.setCharAt(var10001, (char)((var637 & 0xC000) >> 14 | var637 << 2));
        }
        var10000 = var10000.inz(var10002.toString());
        var10002 = new StringBuilder("\u905d\ue05e\u285f\u105f\u185e\u885e\ue85e_\ue05e\ua85e\ua05d\u885e\u205f\u885e");
        for (var10001 = 0; var10001 < 14; ++var10001) {
            int var641 = var10002.charAt(var10001) + 159 - 210 - 40;
            char var642 = (char)(((var641 & 0xF800) >> 11 | var641 << 5) - 16);
            var10002.setCharAt(var10001, (char)(((var641 & 0xF800) >> 11 | var641 << 5) - 16));
        }
        ngk = RenderPipelines.hd(var10000.pp(var10002.toString(), class_10789.field_60031).miv(DepthTestFunction.NO_DEPTH_TEST).sc(false).ybeh(BlendFunction.TRANSLUCENT).ok(false).wtq());
        var10000 = new PipelineBuilder(dq);
        var10002 = new StringBuilder("\u03bc\u03a0\u03bc\u0390\u03ac\u03a0\u03b4\u0390\u02b8\u0384\u03ac\u03d0\u03c4\u02b8\u03d0\u03bc");
        for (var10001 = 0; var10001 < 16; ++var10001) {
            int var645 = var10002.charAt(var10001);
            int var924 = (var645 & 0xFF80) >> 7;
            int var646 = (var645 & 0xFF80) >> 7 | var645 << 9;
            int var925 = (((var645 & 0xFF80) >> 7 | var645 << 9) & 0xFFC0) >> 6;
            var645 = ((var924 | var645 << 9) & 0xFFC0) >> 6 | ((var645 & 0xFF80) >> 7 | var645 << 9) << 10;
            var924 = ((var925 | var646 << 10) & 0xFFFC) >> 2;
            int var648 = ((var925 | var646 << 10) & 0xFFFC) >> 2 | var645 << 14;
            int var927 = ((((var925 | var646 << 10) & 0xFFFC) >> 2 | var645 << 14) & 0xFFF8) >> 3;
            char var649 = (char)((((var924 | var645 << 14) & 0xFFF8) >> 3 | (((var925 | var646 << 10) & 0xFFFC) >> 2 | var645 << 14) << 13) - 127);
            var10002.setCharAt(var10001, (char)((var927 | var648 << 13) - 127));
        }
        var10000 = var10000.gam(KryptonClient.ou(var10002.toString())).oli(CustomVertexFormats.qmk, VertexFormat.class_5596.field_27379);
        var10002 = new StringBuilder("\u805a_\u8053Q\u8051Z\u805a\u803c[\u8053\u805a\u805aY_Z\u805c\u8059\u8050_<X\u8051ZY");
        for (var10001 = 0; var10001 < 24; ++var10001) {
            int var652 = (var10002.charAt(var10001) ^ 5) - 36 ^ 2;
            int var928 = (var652 & 0xFFFC) >> 2;
            int var653 = (var652 & 0xFFFC) >> 2 | var652 << 14;
            int var929 = (((var652 & 0xFFFC) >> 2 | var652 << 14) & 0xE000) >> 13;
            char var654 = (char)(((var928 | var652 << 14) & 0xE000) >> 13 | ((var652 & 0xFFFC) >> 2 | var652 << 14) << 3);
            var10002.setCharAt(var10001, (char)(var929 | var653 << 3));
        }
        var10000 = var10000.thj(KryptonClient.ou(var10002.toString()));
        var10002 = new StringBuilder("\u80dd\u00e8\u80e4\u00e6\u80e6\u00dd\u80dd\u80cb\u00dc\u80e4\u80dd\u80dd\u00de\u00e8\u00dd\u80eb\u80de\u80e7\u00e8\u00cb\u00e7\u00dd\u80e4\u80e7");
        for (var10001 = 0; var10001 < 24; ++var10001) {
            char var657 = var10002.charAt(var10001);
            int var930 = (var657 & 0xFFFC) >> 2;
            int var658 = (var657 & 0xFFFC) >> 2 | var657 << 14;
            int var931 = (((var657 & 0xFFFC) >> 2 | var657 << 14) & 0xE000) >> 13;
            var657 = (char)((((var930 | var657 << 14) & 0xE000) >> 13 | ((var657 & 0xFFFC) >> 2 | var657 << 14) << 3) - 205 - 139 ^ 0x10);
            var10002.setCharAt(var10001, (char)((var931 | var658 << 3) - 205 - 139 ^ 0x10));
        }
        var10000 = var10000.ptz(KryptonClient.ou(var10002.toString()));
        var10002 = new StringBuilder("\u0b4f\uab4d\ufb4c\u0b4e\u3b4f\ufb4e\u0b4f\udb4e\u0b4e");
        for (var10001 = 0; var10001 < 9; ++var10001) {
            int var662 = var10002.charAt(var10001) + 197;
            int var932 = (var662 & 0xFC00) >> 10;
            int var663 = ((var662 & 0xFC00) >> 10 | var662 << 6) + 101;
            int var933 = (((var662 & 0xFC00) >> 10 | var662 << 6) + 101 & 0xFFFC) >> 2;
            char var664 = (char)((((var932 | var662 << 6) + 101 & 0xFFFC) >> 2 | ((var662 & 0xFC00) >> 10 | var662 << 6) + 101 << 14) - 229);
            var10002.setCharAt(var10001, (char)((var933 | var663 << 14) - 229));
        }
        mze = RenderPipelines.hd(var10000.inz(var10002.toString()).miv(DepthTestFunction.NO_DEPTH_TEST).sc(false).ybeh(BlendFunction.TRANSLUCENT).ok(false).wtq());
    }
}

