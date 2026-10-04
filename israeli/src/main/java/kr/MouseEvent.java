/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11909
 */
package kr;

import kr.CancellableEvent;
import net.minecraft.class_11909;

public class MouseEvent
extends CancellableEvent {
    public class_11909 dpy;
    public int wad;
    public long yzt;

    public MouseEvent(class_11909 var1, long var2, int var4) {
        this.dpy = var1;
        this.yzt = var2;
        this.wad = var4;
    }
}

