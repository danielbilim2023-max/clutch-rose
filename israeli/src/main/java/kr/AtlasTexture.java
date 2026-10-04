/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.blaze3d.textures.AddressMode
 *  com.mojang.blaze3d.textures.FilterMode
 *  com.mojang.blaze3d.textures.TextureFormat
 *  net.minecraft.class_1011
 *  net.minecraft.class_1011$class_1012
 *  net.minecraft.class_1044
 *  org.jetbrains.annotations.NotNull
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.system.MemoryUtil
 */
package kr;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.TextureFormat;
import java.nio.ByteBuffer;
import net.minecraft.class_1011;
import net.minecraft.class_1044;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.BufferUtils;
import org.lwjgl.system.MemoryUtil;

public class AtlasTexture
extends class_1044 {
    public AtlasTexture(int var1, int var2, TextureFormat var3, FilterMode var4, FilterMode var5) {
        this.field_56974 = RenderSystem.getDevice().createTexture("", 15, var3, var1, var2, 1, 1);
        this.field_63613 = RenderSystem.getSamplerCache().method_75293(AddressMode.REPEAT, AddressMode.REPEAT, var4, var5, false);
        this.field_60597 = RenderSystem.getDevice().createTextureView(this.field_56974);
    }

    public int qxv() {
        return this.method_68004().getWidth(0);
    }

    public int nb() {
        return this.method_68004().getHeight(0);
    }

    public void rp(byte[] var1) {
        this.plc(BufferUtils.createByteBuffer((int)var1.length).put(var1));
    }

    public void plc(ByteBuffer var1) {
        class_1011 var2 = this.vug();
        var1.rewind();
        MemoryUtil.memCopy((long)MemoryUtil.memAddress((ByteBuffer)var1), (long)var2.method_67769(), (long)var1.remaining());
        RenderSystem.getDevice().createCommandEncoder().writeToTexture(this.field_56974, var2);
        var2.close();
    }

    public void uploadFrom(class_1011 var1) {
        RenderSystem.getDevice().createCommandEncoder().writeToTexture(this.field_56974, var1);
    }

    @NotNull
    public class_1011 vug() {
        class_1011.class_1012 var1 = switch (this.field_56974.getFormat()) {
            case TextureFormat.RGBA8 -> class_1011.class_1012.field_4997;
            case TextureFormat.RED8 -> class_1011.class_1012.field_4998;
            default -> throw new IllegalArgumentException();
        };
        return new class_1011(var1, this.qxv(), this.nb(), false);
    }
}

