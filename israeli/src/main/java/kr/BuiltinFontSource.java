/*
 * Decompiled with CFR 0.152.
 */
package kr;

import java.io.InputStream;
import kr.FontDescriptor;
import kr.FontScanner;
import kr.FontSource;

public class BuiltinFontSource
extends FontSource {
    public String nb;

    public BuiltinFontSource(FontDescriptor var1, String var2) {
        super(var1);
        this.nb = var2;
    }

    @Override
    public InputStream xf() {
        InputStream var1 = FontScanner.aje(this.nb);
        if (var1 != null) {
            return var1;
        }
        String var2 = this.nb;
        StringBuilder var10002 = new StringBuilder();
        boolean var10003 = false;
        StringBuilder var10004 = new StringBuilder("Failed to load builtin font ");
        RuntimeException var10000 = new RuntimeException(var10002.append("Failed to load builtin font ").append((Object)var2).append(".").toString());
        throw var10000;
    }

    @Override
    public String toString() {
        String var1 = super.toString();
        StringBuilder var10000 = new StringBuilder().append((Object)var1);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder(" (builtin)");
        return var10000.append(" (builtin)").toString();
    }
}

