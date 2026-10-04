/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.AnimationMode;
import kr.KryptonPlus;
import kr.MathUtil;

public class AnimatedDouble {
    public double cyo;
    public double hf;

    public AnimatedDouble(double var1) {
        this.hf = var1;
        this.cyo = var1;
    }

    public double pxs(double var1, double var3) {
        int var5 = -1127876007;
        if (KryptonPlus.sja.zke(AnimationMode.crv)) {
            this.hf = MathUtil.vep((float)var1, this.hf, var3);
            var5 = 1190347120;
        } else {
            var5 = 309022625;
        }
        block4: while (true) {
            switch (var5 - 1830413193 - 785027064 - 465045830 - 710575723 + 200858161 - 425248189) {
                case -1666569546: {
                    if (!KryptonPlus.sja.zke(AnimationMode.kha)) break;
                    this.hf = var3;
                    break;
                }
                default: {
                    if (KryptonPlus.sja.zke(AnimationMode.gmh)) {
                        this.hf = MathUtil.uaq(var1, this.hf, var3);
                        break;
                    }
                    var5 = -1946085004;
                    continue block4;
                }
                case 1469862578: {
                    return this.hf;
                }
            }
            var5 = 1190347120;
        }
    }

    public double cp() {
        return this.hf;
    }

    public void wqo(double var1) {
        this.hf = MathUtil.uaq(var1, this.hf, this.cyo);
    }
}

