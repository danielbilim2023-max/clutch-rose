/*
 * Decompiled with CFR 0.152.
 */
package kr;

import java.io.InputStream;
import kr.FontDescriptor;

public abstract class FontSource {
    public FontDescriptor afa;

    public FontSource(FontDescriptor var1) {
        this.afa = var1;
    }

    public abstract InputStream xf();

    public String toString() {
        return this.afa.toString();
    }
}

