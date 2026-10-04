/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2246
 *  net.minecraft.class_2248
 */
package kr;

import dev.krypton.nativ.Loader;
import java.util.HashSet;
import kr.TunnelBaseFinder;
import net.minecraft.class_2246;
import net.minecraft.class_2248;

public class StorageBlocks
extends HashSet<class_2248> {
    protected TunnelBaseFinder kt;

    public StorageBlocks(TunnelBaseFinder var1) {
        this.kt = var1;
        this.add(class_2246.field_10034);
        this.add(class_2246.field_10443);
        this.add(class_2246.field_16328);
        this.add(class_2246.field_10181);
        this.add(class_2246.field_16333);
        this.add(class_2246.field_16334);
        this.add(class_2246.field_10485);
        this.add(class_2246.field_10282);
        this.add(class_2246.field_10312);
        this.add(class_2246.field_10560);
    }

    public static native void guard();

    static {
        Loader.init(StorageBlocks.class);
    }
}

