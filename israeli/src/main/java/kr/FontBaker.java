/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.platform.TextureUtil
 *  com.mojang.blaze3d.textures.FilterMode
 *  com.mojang.blaze3d.textures.TextureFormat
 *  org.lwjgl.stb.STBImage
 *  org.lwjgl.system.MemoryStack
 *  org.lwjgl.system.MemoryUtil
 */
package kr;

import com.mojang.blaze3d.platform.TextureUtil;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.TextureFormat;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.HashMap;
import java.util.Map;
import kr.AtlasTexture;
import kr.GlBatch;
import kr.KryptonColor;
import kr.Vec2;
import org.lwjgl.stb.STBImage;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

public class FontBaker {
    public static String tu;
    public static String lc;
    public static Map zum;
    public static Map zup;
    public static AtlasTexture na;
    public static boolean eck;
    private static final String[] uqi;
    private static final Vec2 FULL;

    public static void my() {
        if (!eck) {
            eck = true;
            try {
                FontBaker.qx();
                FontBaker.vln();
            }
            catch (Exception var1) {
                var1.printStackTrace();
            }
            try {
                FontBaker.vup();
            }
            catch (Throwable var2) {
                var2.printStackTrace();
            }
        }
    }

    public static void vup() {
        ClassLoader loader = FontBaker.class.getClassLoader();
        for (String name : uqi) {
            try (InputStream in = loader.getResourceAsStream("assets/krypton/icons/" + name + ".png");){
                if (in == null) continue;
                ByteBuffer file = TextureUtil.readResource((InputStream)in);
                file.rewind();
                try (MemoryStack stack = MemoryStack.stackPush();){
                    IntBuffer w = stack.mallocInt(1);
                    IntBuffer h = stack.mallocInt(1);
                    IntBuffer ch = stack.mallocInt(1);
                    ByteBuffer pixels = STBImage.stbi_load_from_memory((ByteBuffer)file, (IntBuffer)w, (IntBuffer)h, (IntBuffer)ch, (int)4);
                    if (pixels != null) {
                        AtlasTexture tex = new AtlasTexture(w.get(0), h.get(0), TextureFormat.RGBA8, FilterMode.LINEAR, FilterMode.LINEAR);
                        tex.plc(pixels);
                        STBImage.stbi_image_free((ByteBuffer)pixels);
                        Vec2 uv = new Vec2(1.0, 1.0);
                        uv.oqw = 0.0;
                        uv.dtj = 0.0;
                        uv.lpa = 1.0;
                        uv.xqgr = 1.0;
                        zum.put("hud_" + name, uv);
                        zup.put("hud_" + name, tex);
                        if (!zup.containsKey(name)) {
                            zup.put(name, tex);
                            zum.put(name, uv);
                        }
                    }
                }
                MemoryUtil.memFree((Buffer)file);
            }
            catch (Throwable t2) {
                t2.printStackTrace();
            }
        }
    }

    public static void qx() throws Exception {
        ClassLoader var10000 = FontBaker.class.getClassLoader();
        StringBuilder var10002 = new StringBuilder("\ue9a4\uea44\uea44\ue964\uea74\uea44\ue684\ueac4\uea54\uea24\ueab4\uea74\uea84\uea94\ue684\ue924\ue944\uea84\uea94\ue984\ue9a4\uea74\ueaf4\ue9a4\uea44\ue694\uea74\uea34\uea74");
        for (int var10001 = 0; var10001 < 29; ++var10001) {
            int var18 = var10002.charAt(var10001) ^ 0xDB;
            char var19 = (char)(((var18 & 0xFFF0) >> 4 | var18 << 12) + 86 + 191 + 181);
            var10002.setCharAt(var10001, (char)(((var18 & 0xFFF0) >> 4 | var18 << 12) + 86 + 191 + 181));
        }
        InputStream var0 = var10000.getResourceAsStream(var10002.toString());
        if (var0 == null) {
            StringBuilder var21 = new StringBuilder("\uf6ee\uf8ae\uf94e\uf94e\uf8ae\uf8fe\uf88e\uf61e\uf82e\uf94e\uf94e\uf86e\uf95e\uf94e\uf50e\uf8ce\uf93e\uf9ae\uf91e\uf95e\uf90e\uf8fe\uf50e\uf8ae\uf84e\uf90e\uf8fe\uf80e\uf82e\uf95e\uf8de\uf82e\uf94e\uf4fe\uf95e\uf99e\uf95e");
            for (int var16 = 0; var16 < 37; ++var16) {
                int var24 = var21.charAt(var16) - 31;
                char var27 = (char)((((((var24 & 0xFE00) >> 9 | var24 << 7) + 7 & 0xFFF0) >> 4 | ((var24 & 0xFE00) >> 9 | var24 << 7) + 7 << 12) & 0xFF80) >> 7 | ((((var24 & 0xFE00) >> 9 | var24 << 7) + 7 & 0xFFF0) >> 4 | ((var24 & 0xFE00) >> 9 | var24 << 7) + 7 << 12) << 9);
                var21.setCharAt(var16, (char)((((((var24 & 0xFE00) >> 9 | var24 << 7) + 7 & 0xFFF0) >> 4 | ((var24 & 0xFE00) >> 9 | var24 << 7) + 7 << 12) & 0xFF80) >> 7 | ((((var24 & 0xFE00) >> 9 | var24 << 7) + 7 & 0xFFF0) >> 4 | ((var24 & 0xFE00) >> 9 | var24 << 7) + 7 << 12) << 9));
            }
            RuntimeException var13 = new RuntimeException(var21.toString());
            throw var13;
        }
        try (BufferedReader var1 = new BufferedReader(new InputStreamReader(var0));){
            String var2;
            while ((var2 = var1.readLine()) != null) {
                if ((var2 = var2.trim()).isEmpty() || var2.startsWith("#")) continue;
                String[] var3 = var2.split(",");
                String var4 = var3[0];
                int var5 = Integer.parseInt(var3[1]);
                int var6 = Integer.parseInt(var3[2]);
                int var7 = Integer.parseInt(var3[3]);
                int var8 = Integer.parseInt(var3[4]);
                Vec2 var9 = new Vec2(1.0, 1.0);
                var9.oqw = (double)var5 / (double)var7;
                var9.dtj = (double)var6 / (double)var8;
                var9.lpa = (double)(var5 + 1) / (double)var7;
                var9.xqgr = (double)(var6 + 1) / (double)var8;
                zum.put(var4, var9);
            }
        }
    }

    public static void vln() throws Exception {
        ClassLoader var10000 = FontBaker.class.getClassLoader();
        StringBuilder var10002 = new StringBuilder("\ua017\ue015\ue015\u2017\u0015\ue015\u601e\ue016\uc015\ua014\u8015\u0015\u6016\u4016\u601e\ua016\ue017\u6016\u4016\u6010\ua017\u0015\u0016\ua017\ue015\u401e\u8015\u4016\u6017");
        for (int var10001 = 0; var10001 < 29; ++var10001) {
            char var17 = var10002.charAt(var10001);
            char var20 = (char)((((((((var17 & 0xF000) >> 12 | var17 << 4) ^ 0x88) & 0xC000) >> 14 | (((var17 & 0xF000) >> 12 | var17 << 4) ^ 0x88) << 2) & 0xFFF8) >> 3 | (((((var17 & 0xF000) >> 12 | var17 << 4) ^ 0x88) & 0xC000) >> 14 | (((var17 & 0xF000) >> 12 | var17 << 4) ^ 0x88) << 2) << 13) ^ 0x98);
            var10002.setCharAt(var10001, (char)((((((((var17 & 0xF000) >> 12 | var17 << 4) ^ 0x88) & 0xC000) >> 14 | (((var17 & 0xF000) >> 12 | var17 << 4) ^ 0x88) << 2) & 0xFFF8) >> 3 | (((((var17 & 0xF000) >> 12 | var17 << 4) ^ 0x88) & 0xC000) >> 14 | (((var17 & 0xF000) >> 12 | var17 << 4) ^ 0x88) << 2) << 13) ^ 0x98));
        }
        InputStream var0 = var10000.getResourceAsStream(var10002.toString());
        if (var0 == null) {
            StringBuilder var24 = new StringBuilder("\u2604\u3404\u3904\u3904\u3404\u3784\u3304\u1084\u3004\u3904\u3904\u3204\u3a84\u3904\u1704\u3504\u3984\u3c04\u3884\u3a84\u3704\u3784\u1704\u3404\u3104\u3704\u3784\u2f04\u3004\u3a84\u3684\u3004\u3904\u1784\u3884\u3784\u3304");
            for (int var15 = 0; var15 < 37; ++var15) {
                int var31 = var24.charAt(var15) + 116 ^ 0xCE ^ 0x36;
                int var47 = (var31 & 0xE000) >> 13;
                int var32 = (var31 & 0xE000) >> 13 | var31 << 3;
                int var48 = (((var31 & 0xE000) >> 13 | var31 << 3) & 0xFC00) >> 10;
                char var33 = (char)(((var47 | var31 << 3) & 0xFC00) >> 10 | ((var31 & 0xE000) >> 13 | var31 << 3) << 6);
                var24.setCharAt(var15, (char)(var48 | var32 << 6));
            }
            RuntimeException var11 = new RuntimeException(var24.toString());
            throw var11;
        }
        ByteBuffer var1 = TextureUtil.readResource((InputStream)var0);
        var1.rewind();
        try (MemoryStack var2 = MemoryStack.stackPush();){
            IntBuffer var3 = var2.mallocInt(1);
            IntBuffer var4 = var2.mallocInt(1);
            IntBuffer var5 = var2.mallocInt(1);
            ByteBuffer var6 = STBImage.stbi_load_from_memory((ByteBuffer)var1, (IntBuffer)var3, (IntBuffer)var4, (IntBuffer)var5, (int)4);
            if (var6 == null) {
                String var7 = STBImage.stbi_failure_reason();
                var10002 = new StringBuilder();
                StringBuilder var28 = new StringBuilder("\u1e03\u2602\u6602\u4e02\u0602\u0e02\u2e00\u8e02\u5602\u2e00\u0e02\u0602\u3602\u5602\u0e02\u0602\u2e00\u6602\u3602\u5602\u5e02\u2e00\u2602\u8e02\u4e02\u2602\ub602\ufe00\u2e00");
                for (int var22 = 0; var22 < 29; ++var22) {
                    char var38 = var28.charAt(var22);
                    char var41 = (char)(((((((var38 & 0xFC00) >> 10 | var38 << 6) & 0x8000) >> 15 | ((var38 & 0xFC00) >> 10 | var38 << 6) << 1) ^ 0xE9 ^ 0x7E) & 0xFFFC) >> 2 | (((((var38 & 0xFC00) >> 10 | var38 << 6) & 0x8000) >> 15 | ((var38 & 0xFC00) >> 10 | var38 << 6) << 1) ^ 0xE9 ^ 0x7E) << 14);
                    var28.setCharAt(var22, (char)(((((((var38 & 0xFC00) >> 10 | var38 << 6) & 0x8000) >> 15 | ((var38 & 0xFC00) >> 10 | var38 << 6) << 1) ^ 0xE9 ^ 0x7E) & 0xFFFC) >> 2 | (((((var38 & 0xFC00) >> 10 | var38 << 6) & 0x8000) >> 15 | ((var38 & 0xFC00) >> 10 | var38 << 6) << 1) ^ 0xE9 ^ 0x7E) << 14));
                }
                RuntimeException var10 = new RuntimeException(var10002.append(var28.toString()).append((Object)var7).toString());
                throw var10;
            }
            na = new AtlasTexture(var3.get(0), var4.get(0), TextureFormat.RGBA8, FilterMode.LINEAR, FilterMode.LINEAR);
            na.plc(var6);
            STBImage.stbi_image_free((ByteBuffer)var6);
        }
        MemoryUtil.memFree((Buffer)var1);
    }

    public static void uk(String var0, double var1, double var3, double var5, KryptonColor var7) {
        Vec2 var8;
        if (!eck) {
            FontBaker.my();
        }
        if (zup != null && zup.containsKey(var0)) {
            FontBaker.drawq((AtlasTexture)((Object)zup.get(var0)), FULL, var1, var3, var5, var7);
        } else if (na != null && (var8 = (Vec2)zum.get(var0)) != null) {
            FontBaker.drawq(na, var8, var1, var3, var5, var7);
        }
    }

    private static void drawq(AtlasTexture var0, Vec2 var1, double var2, double var4, double var6, KryptonColor var8) {
        boolean var9 = GlBatch.so.bsw();
        if (var9) {
            GlBatch.so.svl();
        }
        GlBatch.tug.ceb();
        GlBatch.tug.rfi(var2, var4, var6, var6, var1, var8);
        GlBatch.tug.kli(var0.method_71659(), var0.method_75484());
        if (var9) {
            GlBatch.so.mxl();
        }
    }

    public static boolean kd(String var0) {
        if (!eck) {
            FontBaker.my();
        }
        return zup != null && zup.containsKey(var0) || zum.containsKey(var0);
    }

    static {
        uqi = new String[]{"swords", "render", "client", "misc", "donut", "basefinder", "keybinds", "compass", "search", "time", "ticks", "ping", "spotify", "potions", "kryptonlogo", "scan_capture_fps", "candy-cane", "bps"};
        FULL = new Vec2(1.0, 1.0);
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("assets/krypton/icon_atlas.txt");
        lc = "assets/krypton/icon_atlas.txt";
        var10000 = false;
        var10001 = new StringBuilder("assets/krypton/icon_atlas.png");
        tu = "assets/krypton/icon_atlas.png";
        zum = new HashMap();
        zup = new HashMap();
        eck = false;
        FontBaker.FULL.oqw = 0.0;
        FontBaker.FULL.dtj = 0.0;
        FontBaker.FULL.lpa = 1.0;
        FontBaker.FULL.xqgr = 1.0;
    }
}

