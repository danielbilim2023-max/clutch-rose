/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2248
 */
package kr;

import kr.KryptonColor;
import net.minecraft.class_2248;

public class BlockEntry {
    public String nb;
    public KryptonColor kfp;
    public class_2248 qaz;

    public BlockEntry(String var1, KryptonColor var2, class_2248 var3) {
        this.nb = var1;
        this.kfp = var2;
        this.qaz = var3;
    }

    public String toString() {
        return this.nb;
    }

    public boolean equals(Object var1) {
        return !(var1 instanceof BlockEntry) ? false : ((BlockEntry)var1).nb.equals(this.nb);
    }

    public int hashCode() {
        return this.nb.hashCode();
    }

    public String ddb() {
        return this.nb;
    }

    public KryptonColor fsg() {
        return this.kfp;
    }

    public class_2248 mzv() {
        return this.qaz;
    }
}

