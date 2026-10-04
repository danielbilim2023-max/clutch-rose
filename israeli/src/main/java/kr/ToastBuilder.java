/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1113
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_2561
 *  net.minecraft.class_2583
 *  net.minecraft.class_5251
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package kr;

import kr.KryptonToast;
import net.minecraft.class_1113;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_5251;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ToastBuilder {
    @NotNull
    public class_2561 waf;
    @Nullable
    public class_2561 dhl;
    @Nullable
    public class_1799 jbp;
    @Nullable
    public class_1113 izt = KryptonToast.yag;
    public long cz = 6000L;

    public ToastBuilder(@NotNull String var1) {
        this.waf = class_2561.method_43470((String)var1).method_10862(class_2583.field_24360.method_27703(class_5251.method_27717((int)KryptonToast.qxa)));
    }

    public ToastBuilder kq(@Nullable String var1) {
        this.dhl = var1 != null && !var1.trim().isEmpty() ? class_2561.method_43470((String)var1).method_10862(class_2583.field_24360.method_27703(class_5251.method_27717((int)KryptonToast.snnm))) : null;
        return this;
    }

    public ToastBuilder faw(@Nullable class_1792 var1) {
        this.jbp = var1 != null ? var1.method_7854() : null;
        return this;
    }

    public ToastBuilder iqy(@Nullable class_1113 var1) {
        this.izt = var1;
        return this;
    }

    public ToastBuilder qzl(long var1) {
        this.cz = Math.max(0L, var1);
        return this;
    }

    public KryptonToast cwc() {
        return new KryptonToast(this);
    }
}

