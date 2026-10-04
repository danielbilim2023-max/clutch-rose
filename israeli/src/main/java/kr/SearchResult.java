/*
 * Decompiled with CFR 0.152.
 */
package kr;

public class SearchResult {
    public int sl;
    public String nb;
    public String pn;
    public int htm;

    public SearchResult(int var1, String var2, String var3, int var4) {
        this.sl = var1;
        this.nb = var2;
        this.pn = var3;
        this.htm = var4;
    }

    public int qf() {
        return this.sl;
    }

    public String tak() {
        return this.nb;
    }

    public String kff() {
        return this.pn;
    }

    public int sct() {
        return this.htm;
    }
}

