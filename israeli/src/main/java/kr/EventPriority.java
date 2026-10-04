/*
 * Decompiled with CFR 0.152.
 */
package kr;

public enum EventPriority {
    LOWEST(0),
    LOW(1),
    NORMAL(2),
    HIGH(3),
    HIGHEST(4);

    public int aw;

    private EventPriority(int var3) {
        this.aw = var3;
    }

    public int wwo() {
        return this.aw;
    }
}

