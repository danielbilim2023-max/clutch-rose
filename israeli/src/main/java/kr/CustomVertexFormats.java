/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.VertexFormat
 *  com.mojang.blaze3d.vertex.VertexFormat$Builder
 *  com.mojang.blaze3d.vertex.VertexFormatElement
 */
package kr;

import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import kr.PositionElement;

public abstract class CustomVertexFormats {
    public static VertexFormat qmk;
    public static VertexFormat vhg;
    public static VertexFormat uzp;
    public static VertexFormat vmx;

    static {
        VertexFormat.Builder var10000 = VertexFormat.builder();
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Position");
        qmk = var10000.add("Position", PositionElement.xxk).build();
        var10000 = VertexFormat.builder();
        var10001 = false;
        var10002 = new StringBuilder("Position");
        var10000 = var10000.add("Position", PositionElement.xxk);
        var10001 = false;
        var10002 = new StringBuilder("Color");
        vhg = var10000.add("Color", VertexFormatElement.COLOR).build();
        var10000 = VertexFormat.builder();
        var10001 = false;
        var10002 = new StringBuilder("Position");
        var10000 = var10000.add("Position", PositionElement.xxk);
        var10001 = false;
        var10002 = new StringBuilder("Texture");
        var10000 = var10000.add("Texture", VertexFormatElement.UV);
        var10001 = false;
        var10002 = new StringBuilder("Color");
        uzp = var10000.add("Color", VertexFormatElement.COLOR).build();
        var10000 = VertexFormat.builder();
        var10001 = false;
        var10002 = new StringBuilder("Position");
        var10000 = var10000.add("Position", VertexFormatElement.POSITION);
        var10001 = false;
        var10002 = new StringBuilder("Texture");
        var10000 = var10000.add("Texture", VertexFormatElement.UV);
        var10001 = false;
        var10002 = new StringBuilder("Color");
        vmx = var10000.add("Color", VertexFormatElement.COLOR).build();
    }
}

