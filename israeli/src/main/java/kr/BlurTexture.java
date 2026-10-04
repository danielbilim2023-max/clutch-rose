/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.buffers.GpuBufferSlice
 *  com.mojang.blaze3d.pipeline.RenderPipeline
 *  com.mojang.blaze3d.systems.CommandEncoder
 *  com.mojang.blaze3d.systems.GpuDevice
 *  com.mojang.blaze3d.systems.RenderPass
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.blaze3d.textures.AddressMode
 *  com.mojang.blaze3d.textures.FilterMode
 *  com.mojang.blaze3d.textures.GpuTexture
 *  com.mojang.blaze3d.textures.GpuTextureView
 *  com.mojang.blaze3d.textures.TextureFormat
 *  com.mojang.blaze3d.vertex.VertexFormat$class_5595
 *  net.minecraft.class_1011
 *  net.minecraft.class_1011$class_1012
 *  net.minecraft.class_12137
 *  net.minecraft.class_276
 *  net.minecraft.class_310
 *  org.joml.Matrix4f
 */
package kr;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.util.OptionalInt;
import kr.BlurUbo;
import kr.FullscreenQuad;
import kr.MeshUbo;
import kr.RenderPipelines;
import kr.RenderState;
import net.minecraft.class_1011;
import net.minecraft.class_12137;
import net.minecraft.class_276;
import net.minecraft.class_310;
import org.joml.Matrix4f;

public class BlurTexture {
    public static int jz = 5;
    public static GpuTexture[] iop = new GpuTexture[5];
    public static GpuTextureView[] ls = new GpuTextureView[5];
    public static int lad;
    public static int ilo;
    public static int rw;
    public static boolean wzz;
    private static long wzzAt;
    public static class_12137 ly;
    public static GpuTextureView fw;
    private static GpuTexture fbTex;
    private static GpuTextureView fbView;

    private static void latch() {
        if (!wzz) {
            wzz = true;
            wzzAt = System.currentTimeMillis();
            new Exception("[Krypton] blur chain failed (retrying in 5s)").printStackTrace();
        } else if (System.currentTimeMillis() - wzzAt > 5000L) {
            wzz = false;
            BlurTexture.hg();
        }
    }

    public static void rs() {
    }

    public static class_12137 bkq() {
        if (ly == null) {
            ly = RenderSystem.getSamplerCache().method_75293(AddressMode.CLAMP_TO_EDGE, AddressMode.CLAMP_TO_EDGE, FilterMode.LINEAR, FilterMode.LINEAR, false);
        }
        return ly;
    }

    public static GpuTextureView rdt() {
        return fw;
    }

    public static GpuTextureView fallback() {
        if (fbView != null) {
            return fbView;
        }
        try {
            if (fbTex == null) {
                fbTex = RenderSystem.getDevice().createTexture("krypton-glass-fallback", 15, TextureFormat.RGBA8, 1, 1, 1, 1);
                class_1011 img = new class_1011(class_1011.class_1012.field_4997, 1, 1, false);
                img.method_61941(0, 0, -15592934);
                RenderSystem.getDevice().createCommandEncoder().writeToTexture(fbTex, img);
                img.close();
            }
            fbView = RenderSystem.getDevice().createTextureView(fbTex);
        }
        catch (Throwable t2) {
            fbView = null;
        }
        return fbView;
    }

    public static GpuTextureView mn() {
        class_276 var0;
        if (ls[0] == null && !wzz && (var0 = class_310.method_1551().method_1522()) != null && var0.field_1482 > 0 && var0.field_1481 > 0) {
            BlurTexture.yqg(var0.field_1482, var0.field_1481);
        }
        return ls[0];
    }

    public static boolean shr() {
        return fw != null;
    }

    public static String describe(GpuTextureView var0) {
        if (var0 == null) {
            return "null";
        }
        if (var0 == fw) {
            return "blur";
        }
        if (var0 == fbView) {
            return "fallback";
        }
        for (int var1 = 0; var1 < 5; ++var1) {
            if (var0 != ls[var1]) continue;
            return "mip" + var1;
        }
        return "other";
    }

    public static void yqg(int var0, int var1) {
        if (iop[0] == null || ilo != var0 || rw != var1) {
            BlurTexture.hg();
            ilo = var0;
            rw = var1;
            try {
                lad = 0;
                for (int var2 = 0; var2 < 5; ++var2) {
                    int var3 = Math.max(1, var0 >> var2 + 1);
                    int var4 = Math.max(1, var1 >> var2 + 1);
                    if (var3 < 4 || var4 < 4) break;
                    GpuTexture[] var10000 = iop;
                    GpuDevice var10002 = RenderSystem.getDevice();
                    int var5 = var2;
                    StringBuilder var10003 = new StringBuilder();
                    boolean var10004 = false;
                    StringBuilder var10005 = new StringBuilder("krypton-blur-l");
                    var10000[var2] = var10002.createTexture(var10003.append("krypton-blur-l").append(var5).toString(), 15, TextureFormat.RGBA8, var3, var4, 1, 1);
                    BlurTexture.ls[var2] = RenderSystem.getDevice().createTextureView(iop[var2]);
                    ++lad;
                }
                if (lad < 2) {
                    BlurTexture.latch();
                    BlurTexture.hg();
                    return;
                }
                wzz = false;
            }
            catch (Throwable var6) {
                BlurTexture.latch();
                BlurTexture.hg();
            }
        }
    }

    public static void hg() {
        for (int var0 = 0; var0 < 5; ++var0) {
            try {
                if (ls[var0] != null) {
                    ls[var0].close();
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            try {
                if (iop[var0] != null) {
                    iop[var0].close();
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            BlurTexture.ls[var0] = null;
            BlurTexture.iop[var0] = null;
        }
        lad = 0;
    }

    public static GpuTextureView bbq(int var0, float var1) {
        if (wzz) {
            if (System.currentTimeMillis() - wzzAt > 5000L) {
                wzz = false;
                BlurTexture.hg();
            } else {
                fw = null;
                return null;
            }
        }
        class_276 var2 = class_310.method_1551().method_1522();
        int var3 = var2.field_1482;
        int var4 = var2.field_1481;
        BlurTexture.yqg(var3, var4);
        if (!wzz && lad >= 2) {
            int var5 = Math.max(1, Math.min(var0, lad - 1));
            try {
                if (FullscreenQuad.tps == null || FullscreenQuad.xq == null) {
                    FullscreenQuad.nup();
                }
                BlurTexture.owv(var2.method_71639(), ls[0], iop[0].getWidth(0), iop[0].getHeight(0));
                for (int var6 = 0; var6 < var5; ++var6) {
                    BlurTexture.ih(RenderPipelines.mcw, ls[var6], ls[var6 + 1], iop[var6 + 1].getWidth(0), iop[var6 + 1].getHeight(0), var1);
                }
                for (int var8 = var5; var8 > 0; --var8) {
                    BlurTexture.ih(RenderPipelines.oka, ls[var8], ls[var8 - 1], iop[var8 - 1].getWidth(0), iop[var8 - 1].getHeight(0), var1);
                }
                fw = ls[0];
                return fw;
            }
            catch (Throwable var71) {
                var71.printStackTrace();
                BlurTexture.latch();
                fw = null;
                return null;
            }
        }
        fw = null;
        return null;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void owv(GpuTextureView var0, GpuTextureView var1, int var2, int var3) {
        CommandEncoder var4 = RenderSystem.getDevice().createCommandEncoder();
        GpuBufferSlice var6 = MeshUbo.ukx(RenderState.rpq, (Matrix4f)RenderSystem.getModelViewStack());
        try (RenderPass var5 = var4.createRenderPass(() -> {
            boolean var10000 = false;
            StringBuilder var10001x = new StringBuilder("Krypton Blur Copy");
            return "Krypton Blur Copy";
        }, var1, OptionalInt.empty());){
            var5.setPipeline(RenderPipelines.mze);
            boolean var10001 = false;
            StringBuilder var10002 = new StringBuilder("MeshData");
            var5.setUniform("MeshData", var6);
            var10001 = false;
            var10002 = new StringBuilder("u_Texture");
            var5.bindTexture("u_Texture", var0, BlurTexture.bkq());
            var5.setVertexBuffer(0, FullscreenQuad.tps);
            var5.setIndexBuffer(FullscreenQuad.xq, VertexFormat.class_5595.field_27373);
            var5.drawIndexed(0, 0, 6, 1);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void ih(RenderPipeline var0, GpuTextureView var1, GpuTextureView var2, int var3, int var4, float var5) {
        float var6 = 0.5f / (float)var3;
        float var7 = 0.5f / (float)var4;
        CommandEncoder var8 = RenderSystem.getDevice().createCommandEncoder();
        GpuBufferSlice var10 = MeshUbo.ukx(RenderState.rpq, (Matrix4f)RenderSystem.getModelViewStack());
        GpuBufferSlice var11 = BlurUbo.ta(var6, var7, var5);
        try (RenderPass var9 = var8.createRenderPass(() -> {
            boolean var10000 = false;
            StringBuilder var10001x = new StringBuilder("Krypton Blur");
            return "Krypton Blur";
        }, var2, OptionalInt.empty());){
            var9.setPipeline(var0);
            boolean var10001 = false;
            StringBuilder var10002 = new StringBuilder("MeshData");
            var9.setUniform("MeshData", var10);
            var10001 = false;
            var10002 = new StringBuilder("BlurData");
            var9.setUniform("BlurData", var11);
            var10001 = false;
            var10002 = new StringBuilder("u_Texture");
            var9.bindTexture("u_Texture", var1, BlurTexture.bkq());
            var9.setVertexBuffer(0, FullscreenQuad.tps);
            var9.setIndexBuffer(FullscreenQuad.xq, VertexFormat.class_5595.field_27373);
            var9.drawIndexed(0, 0, 6, 1);
        }
    }

    static {
        wzzAt = 0L;
    }
}

