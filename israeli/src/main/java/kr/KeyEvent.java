/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11908
 */
package kr;

import kr.CancellableEvent;
import net.minecraft.class_11908;

public class KeyEvent
extends CancellableEvent {
    public class_11908 ubd;
    public int wad;
    public long yzt;

    public KeyEvent(class_11908 var1, long var2, int var4) {
        this.ubd = var1;
        this.yzt = var2;
        this.wad = var4;
    }
}

