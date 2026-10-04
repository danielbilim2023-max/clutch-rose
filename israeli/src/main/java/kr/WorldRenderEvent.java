/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_4587
 */
package kr;

import kr.Event;
import kr.RenderState;
import net.minecraft.class_4587;

public class WorldRenderEvent
implements Event {
    public class_4587 vtg;
    public RenderState xhi;
    public float vl;
    public double fhb;
    public double zn;
    public double xjm;

    public WorldRenderEvent(class_4587 var1, RenderState var2, float var3, double var4, double var6, double var8) {
        this.vtg = var1;
        this.xhi = var2;
        this.vl = var3;
        this.fhb = var4;
        this.zn = var6;
        this.xjm = var8;
    }
}

