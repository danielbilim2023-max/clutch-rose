/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1799
 */
package kr;

import java.util.function.Predicate;
import net.minecraft.class_1799;

public class SelectOption {
    public String nb;
    public String eoh;
    public Predicate yny;

    public SelectOption(String var1, String var2, Predicate var3) {
        this.nb = var1;
        this.eoh = var2.toLowerCase();
        this.yny = var3;
    }

    public boolean kl(String var1) {
        int var2 = 1297734978;
        var2 = var1 != null && !var1.isEmpty() ? 652202369 : 890328856;
        switch ((var2 + 1586666051 ^ 0x4005C4F0) - 130662736 - 1133772922 ^ 0x497AD48B ^ 0x71ED3145) {
            case -1327524305: {
                return true;
            }
        }
        return this.eoh.contains(var1.toLowerCase());
    }

    public boolean fp(class_1799 var1) {
        return this.yny.test(var1);
    }

    public String ojq() {
        return this.nb;
    }

    public String axg() {
        return this.eoh;
    }

    public Predicate kc() {
        return this.yny;
    }
}

