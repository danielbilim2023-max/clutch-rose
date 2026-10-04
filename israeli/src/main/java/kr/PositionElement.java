/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.VertexFormatElement
 *  com.mojang.blaze3d.vertex.VertexFormatElement$Type
 *  com.mojang.blaze3d.vertex.VertexFormatElement$Usage
 */
package kr;

import com.mojang.blaze3d.vertex.VertexFormatElement;

public abstract class PositionElement {
    public static VertexFormatElement xxk = VertexFormatElement.register((int)PositionElement.dpj(), (int)0, (VertexFormatElement.Type)VertexFormatElement.Type.FLOAT, (VertexFormatElement.Usage)VertexFormatElement.Usage.POSITION, (int)2);

    public static int dpj() {
        int var0 = 0;
        while (VertexFormatElement.byId((int)var0) != null) {
            if (++var0 < 32) continue;
            boolean var10002 = false;
            StringBuilder var10003 = new StringBuilder("Too many mods registering VertexFormatElements");
            RuntimeException var10000 = new RuntimeException("Too many mods registering VertexFormatElements");
            throw var10000;
        }
        return var0;
    }
}

