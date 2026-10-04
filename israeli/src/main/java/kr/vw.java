/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.textures.TextureFormat
 */
package kr;

import com.mojang.blaze3d.textures.TextureFormat;

public class vw {
    public static int[] sd = new int[TextureFormat.values().length];

    static {
        try {
            vw.sd[TextureFormat.RGBA8.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            vw.sd[TextureFormat.RED8.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

