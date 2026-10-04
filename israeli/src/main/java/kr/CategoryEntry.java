/*
 * Decompiled with CFR 0.152.
 */
package kr;

public class CategoryEntry {
    public int sl;
    public String nb;
    public long jjo;

    public CategoryEntry(int var1, String var2, long var3) {
        this.sl = var1;
        this.nb = var2;
        this.jjo = var3;
    }

    public int nby() {
        return this.sl;
    }

    public String exs() {
        return this.nb;
    }

    public long qmsi() {
        return this.jjo;
    }
}

