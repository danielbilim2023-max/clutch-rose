/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1937
 *  net.minecraft.class_2246
 *  net.minecraft.class_2680
 *  net.minecraft.class_2791
 *  net.minecraft.class_2806
 *  net.minecraft.class_2826
 */
package kr;

import kr.KryptonClient;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2680;
import net.minecraft.class_2791;
import net.minecraft.class_2806;
import net.minecraft.class_2826;

public class SeedBlockCache {
    public class_1937 vf;
    public class_2791 xqv;

    public SeedBlockCache() {
        this.vf = KryptonClient.lr.field_1687;
    }

    public class_2680 uks(int var1, int var2, int var3) {
        int var8 = 18095560;
        if (this.vf.method_31601(var2)) {
            return class_2246.field_10243.method_9564();
        }
        int var4 = var1 >> 4;
        int var5 = var3 >> 4;
        class_2791 var6 = this.xqv != null && this.xqv.method_12004().field_9181 == var4 && this.xqv.method_12004().field_9180 == var5 ? this.xqv : this.vf.method_8402(var4, var5, class_2806.field_12803, false);
        var8 = -1724819911;
        while (true) {
            switch (((var8 - 2012456494 ^ 0xCE7B1D2) + 573990615 ^ 0x15CAB084) + 1101156969 - 790913876) {
                case -44351695: {
                    class_2826 var7 = var6.method_12006()[var6.method_31602(var2)];
                    if (var7 == null) {
                        return class_2246.field_10243.method_9564();
                    }
                    this.xqv = var6;
                    return var7.method_12254(var1 & 0xF, var2 & 0xF, var3 & 0xF);
                }
            }
            if (var6 == null) {
                return class_2246.field_10243.method_9564();
            }
            var8 = 1207594561;
        }
    }
}

