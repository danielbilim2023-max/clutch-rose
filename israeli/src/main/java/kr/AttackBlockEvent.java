/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2338
 *  net.minecraft.class_2350
 */
package kr;

import kr.CancellableEvent;
import net.minecraft.class_2338;
import net.minecraft.class_2350;

public class AttackBlockEvent
extends CancellableEvent {
    public class_2338 xox;
    public class_2350 jkr;

    public AttackBlockEvent(class_2338 var1, class_2350 var2) {
        this.xox = var1;
        this.jkr = var2;
    }
}

