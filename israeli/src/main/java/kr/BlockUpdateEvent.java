/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2338
 *  net.minecraft.class_2680
 */
package kr;

import kr.CancellableEvent;
import net.minecraft.class_2338;
import net.minecraft.class_2680;

public class BlockUpdateEvent
extends CancellableEvent {
    public class_2338 ae;
    public class_2680 fra;
    public class_2680 mj;

    public BlockUpdateEvent(class_2338 var1, class_2680 var2, class_2680 var3) {
        this.ae = var1;
        this.fra = var2;
        this.mj = var3;
    }
}

