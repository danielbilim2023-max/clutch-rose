/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.buffers.GpuBuffer
 *  com.mojang.blaze3d.vertex.VertexFormat$class_5596
 */
package kr;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.vertex.VertexFormat;
import kr.CustomVertexFormats;
import kr.VertexBuilder;

public class FullscreenQuad {
    public static GpuBuffer tps;
    public static GpuBuffer xq;
    public static VertexBuilder zx;

    public static void nup() {
        zx = new VertexBuilder(CustomVertexFormats.qmk, VertexFormat.class_5596.field_27379, 4, 6);
        zx.zag();
        zx.uhx(zx.dky(-1.0, -1.0).zea(), zx.dky(-1.0, 1.0).zea(), zx.dky(1.0, 1.0).zea(), zx.dky(1.0, -1.0).zea());
        zx.zfy();
        tps = zx.oxq();
        xq = zx.voj();
    }
}

