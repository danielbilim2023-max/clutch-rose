/*
 * Decompiled with CFR 0.152.
 */
package kr;

import java.io.InputStream;
import java.nio.file.Path;
import kr.FontDescriptor;
import kr.FontScanner;
import kr.FontSource;

public class FileFontSource
extends FontSource {
    public Path zeid;

    public FileFontSource(FontDescriptor var1, Path var2) {
        super(var1);
        this.zeid = var2;
    }

    @Override
    public InputStream xf() {
        if (!this.zeid.toFile().exists()) {
            boolean var4 = false;
            StringBuilder var7 = new StringBuilder("Tried to load font that no longer exists.");
            RuntimeException var3 = new RuntimeException("Tried to load font that no longer exists.");
            throw var3;
        }
        InputStream var1 = FontScanner.bt(this.zeid.toFile());
        if (var1 != null) {
            return var1;
        }
        String var2 = String.valueOf(this.zeid);
        StringBuilder var10002 = new StringBuilder();
        boolean var10003 = false;
        StringBuilder var10004 = new StringBuilder("Failed to load font from ");
        RuntimeException var10000 = new RuntimeException(var10002.append("Failed to load font from ").append((Object)var2).append(".").toString());
        throw var10000;
    }

    @Override
    public String toString() {
        String var2 = this.zeid.toString();
        String var1 = super.toString();
        StringBuilder var10000 = new StringBuilder().append((Object)var1);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder(" (");
        return var10000.append(" (").append((Object)var2).append(")").toString();
    }
}

