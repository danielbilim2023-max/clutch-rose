/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.textures.FilterMode
 *  com.mojang.blaze3d.textures.TextureFormat
 *  it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.stb.STBTTFontinfo
 *  org.lwjgl.stb.STBTTPackContext
 *  org.lwjgl.stb.STBTTPackRange
 *  org.lwjgl.stb.STBTTPackRange$Buffer
 *  org.lwjgl.stb.STBTTPackedchar
 *  org.lwjgl.stb.STBTTPackedchar$Buffer
 *  org.lwjgl.stb.STBTruetype
 *  org.lwjgl.system.MemoryStack
 *  org.lwjgl.system.Struct
 */
package kr;

import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.TextureFormat;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import kr.AtlasTexture;
import kr.BakedGlyph;
import kr.KryptonColor;
import kr.VertexBuilder;
import org.lwjgl.BufferUtils;
import org.lwjgl.stb.STBTTFontinfo;
import org.lwjgl.stb.STBTTPackContext;
import org.lwjgl.stb.STBTTPackRange;
import org.lwjgl.stb.STBTTPackedchar;
import org.lwjgl.stb.STBTruetype;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.Struct;

public class FontPage {
    public static int xbn = 2048;
    public AtlasTexture txx;
    public int rf;
    public float jwn;
    public float aij;
    public Int2ObjectOpenHashMap yii = new Int2ObjectOpenHashMap();

    public FontPage(ByteBuffer var1, int var2) {
        this.rf = var2;
        STBTTFontinfo var3 = STBTTFontinfo.create();
        STBTruetype.stbtt_InitFont((STBTTFontinfo)var3, (ByteBuffer)var1);
        ByteBuffer var4 = BufferUtils.createByteBuffer((int)0x400000);
        STBTTPackedchar.Buffer[] var5 = new STBTTPackedchar.Buffer[]{STBTTPackedchar.create((int)95), STBTTPackedchar.create((int)96), STBTTPackedchar.create((int)128), STBTTPackedchar.create((int)144), STBTTPackedchar.create((int)256), STBTTPackedchar.create((int)1)};
        STBTTPackContext var6 = STBTTPackContext.create();
        STBTruetype.stbtt_PackBegin((STBTTPackContext)var6, (ByteBuffer)var4, (int)2048, (int)2048, (int)0, (int)1);
        STBTTPackRange.Buffer var7 = STBTTPackRange.create((int)var5.length);
        var7.put((Struct)STBTTPackRange.create().set((float)var2, 32, null, 95, var5[0], (byte)2, (byte)2));
        var7.put((Struct)STBTTPackRange.create().set((float)var2, 160, null, 96, var5[1], (byte)2, (byte)2));
        var7.put((Struct)STBTTPackRange.create().set((float)var2, 256, null, 128, var5[2], (byte)2, (byte)2));
        var7.put((Struct)STBTTPackRange.create().set((float)var2, 880, null, 144, var5[3], (byte)2, (byte)2));
        var7.put((Struct)STBTTPackRange.create().set((float)var2, 1024, null, 256, var5[4], (byte)2, (byte)2));
        var7.put((Struct)STBTTPackRange.create().set((float)var2, 8734, null, 1, var5[5], (byte)2, (byte)2));
        var7.flip();
        STBTruetype.stbtt_PackFontRanges((STBTTPackContext)var6, (ByteBuffer)var1, (int)0, (STBTTPackRange.Buffer)var7);
        STBTruetype.stbtt_PackEnd((STBTTPackContext)var6);
        this.txx = new AtlasTexture(2048, 2048, TextureFormat.RED8, FilterMode.LINEAR, FilterMode.LINEAR);
        this.txx.plc(var4);
        this.jwn = STBTruetype.stbtt_ScaleForPixelHeight((STBTTFontinfo)var3, (float)var2);
        try (MemoryStack var8 = MemoryStack.stackPush();){
            IntBuffer var9 = var8.mallocInt(1);
            STBTruetype.stbtt_GetFontVMetrics((STBTTFontinfo)var3, (IntBuffer)var9, null, null);
            this.aij = var9.get(0);
        }
        for (int var17 = 0; var17 < var5.length; ++var17) {
            STBTTPackedchar.Buffer var18 = var5[var17];
            int var10 = ((STBTTPackRange)var7.get(var17)).first_unicode_codepoint_in_range();
            for (int var11 = 0; var11 < var18.capacity(); ++var11) {
                STBTTPackedchar var12 = (STBTTPackedchar)var18.get(var11);
                float var13 = 4.8828125E-4f;
                float var14 = 4.8828125E-4f;
                this.yii.put(var11 + var10, (Object)new BakedGlyph(var12.xoff(), var12.yoff(), var12.xoff2(), var12.yoff2(), (float)var12.x0() * var13, (float)var12.y0() * var14, (float)var12.x1() * var13, (float)var12.y1() * var14, var12.xadvance()));
            }
        }
    }

    public double uwz(String var1, int var2) {
        double var3 = 0.0;
        for (int var5 = 0; var5 < var2; ++var5) {
            char var6 = var1.charAt(var5);
            BakedGlyph var7 = (BakedGlyph)this.yii.get((int)var6);
            if (var7 == null) {
                var7 = (BakedGlyph)this.yii.get(32);
            }
            var3 += (double)var7.ybr;
        }
        return var3;
    }

    public int aul() {
        return this.rf;
    }

    public double xdg(VertexBuilder var1, String var2, double var3, double var5, KryptonColor var7, double var8) {
        var5 += (double)(this.aij * this.jwn) * var8;
        int var10 = var2.length();
        var1.fyg(var10 * 4, var10 * 6);
        for (int var11 = 0; var11 < var10; ++var11) {
            char var12 = var2.charAt(var11);
            BakedGlyph var13 = (BakedGlyph)this.yii.get((int)var12);
            if (var13 == null) {
                var13 = (BakedGlyph)this.yii.get(32);
            }
            var1.uhx(var1.dky(var3 + (double)var13.rlw * var8, var5 + (double)var13.ui * var8).dky(var13.irv, var13.yzd).arf(var7).zea(), var1.dky(var3 + (double)var13.rlw * var8, var5 + (double)var13.wo * var8).dky(var13.irv, var13.zi).arf(var7).zea(), var1.dky(var3 + (double)var13.sto * var8, var5 + (double)var13.wo * var8).dky(var13.sjn, var13.zi).arf(var7).zea(), var1.dky(var3 + (double)var13.sto * var8, var5 + (double)var13.ui * var8).dky(var13.sjn, var13.yzd).arf(var7).zea());
            var3 += (double)var13.ybr * var8;
        }
        return var3;
    }
}

