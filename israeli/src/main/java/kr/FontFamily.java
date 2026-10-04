/*
 * Decompiled with CFR 0.152.
 */
package kr;

import java.util.ArrayList;
import java.util.List;
import kr.FontSource;
import kr.FontStyle;

public class FontFamily {
    public String nb;
    public List<FontSource> wvm = new ArrayList<FontSource>();

    public FontFamily(String var1) {
        this.nb = var1;
    }

    public boolean djx(FontSource var1) {
        return this.wvm.add(var1);
    }

    public boolean kjy(FontStyle var1) {
        return this.fg(var1) != null;
    }

    public FontSource fg(FontStyle var1) {
        if (var1 == null) {
            return null;
        }
        for (FontSource var3 : this.wvm) {
            if (!var3.afa.hps().equals(var1)) continue;
            return var3;
        }
        return null;
    }

    public String iro() {
        return this.nb;
    }
}

