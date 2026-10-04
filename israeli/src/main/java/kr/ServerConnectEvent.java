/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_639
 *  net.minecraft.class_642
 */
package kr;

import kr.Event;
import net.minecraft.class_639;
import net.minecraft.class_642;

public class ServerConnectEvent
implements Event {
    public class_639 pij;
    public class_642 mhd;

    public ServerConnectEvent(class_639 var1, class_642 var2) {
        this.pij = var1;
        this.mhd = var2;
    }

    public class_639 gwe() {
        return this.pij;
    }

    public class_642 wye() {
        return this.mhd;
    }
}

