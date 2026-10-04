/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.Event;

public abstract class CancellableEvent
implements Event {
    public boolean ome = false;

    @Override
    public boolean ay() {
        return this.ome;
    }

    public void li() {
        this.ome = true;
    }
}

