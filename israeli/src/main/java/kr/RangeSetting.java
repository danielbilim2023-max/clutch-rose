/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package kr;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Random;
import kr.Setting;

public class RangeSetting
extends Setting {
    public double tn;
    public double hs;
    public double kv;
    public double it;
    public double lz;
    public double hk;
    public double ey;

    public RangeSetting(String var1, double var2, double var4, double var6, double var8, double var10) {
        super(var1);
        this.tn = var2;
        this.hs = var4;
        this.kv = var6;
        this.hk = var8;
        this.ey = var10;
        this.it = var8;
        this.lz = var10;
    }

    public int kg() {
        return (int)this.hk;
    }

    public float no() {
        return (float)this.hk;
    }

    public long sa() {
        return (long)this.hk;
    }

    public int ia() {
        return (int)this.ey;
    }

    public float jb() {
        return (float)this.ey;
    }

    public long ft() {
        return (long)this.ey;
    }

    public double xk() {
        return this.tn;
    }

    public double la() {
        return this.hs;
    }

    public double ow() {
        return this.hk;
    }

    public void mq(double var1) {
        double var3 = 1.0 / this.kv;
        this.hk = (double)Math.round(Math.max(this.tn, Math.min(this.hs, var1)) * var3) / var3;
        this.notifyListeners();
    }

    public double gq() {
        return this.ey;
    }

    public void hf(double var1) {
        double var3 = 1.0 / this.kv;
        this.ey = (double)Math.round(Math.max(this.tn, Math.min(this.hs, var1)) * var3) / var3;
        this.notifyListeners();
    }

    public double vc() {
        return this.it;
    }

    public double yy() {
        return this.lz;
    }

    public double th() {
        return this.kv;
    }

    @Override
    public boolean s() {
        return this.hk == this.it && this.ey == this.lz;
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public JsonElement r() {
        JsonObject var1;
        int var2 = -113502393;
        JsonObject var10000 = var1 = new JsonObject();
        int var10001 = 0;
        StringBuilder var10002 = new StringBuilder("\u5365\u5364\u9365");
        block6: while (true) {
            var2 = 846822515;
            while (true) {
                block11: {
                    StringBuilder var5;
                    switch (((var2 ^ 0x277CE116) + 988502675 ^ 0x50BF1E97 ^ 0x4FD5F836 ^ 0xD10D509) + 1923434695) {
                        case -974291775: {
                            var5 = var10002;
                            if (var10001 < 3) {
                                int var13 = var10002.charAt(var10001) + 212;
                                int var21 = (var13 & 0xFC00) >> 10;
                                int var14 = (var13 & 0xFC00) >> 10 | var13 << 6;
                                int var22 = (((var13 & 0xFC00) >> 10 | var13 << 6) & 0xF000) >> 12;
                                char var15 = (char)((((var21 | var13 << 6) & 0xF000) >> 12 | ((var13 & 0xFC00) >> 10 | var13 << 6) << 4) - 108 + 0);
                                var10002.setCharAt(var10001, (char)((var22 | var14 << 4) - 108 + 0));
                                ++var10001;
                                break block11;
                            } else {
                                var2 = 534874119;
                                break;
                            }
                        }
                        default: {
                            var5 = var10002;
                            if (var10001 < 3) {
                                char var8 = var10002.charAt(var10001);
                                int var10005 = (var8 & 0xFFE0) >> 5;
                                int var9 = ((var8 & 0xFFE0) >> 5 | var8 << 11) - 186 ^ 0x1E;
                                int var20 = ((((var8 & 0xFFE0) >> 5 | var8 << 11) - 186 ^ 0x1E) & 0xFE00) >> 9;
                                var8 = (char)(((((var10005 | var8 << 11) - 186 ^ 0x1E) & 0xFE00) >> 9 | (((var8 & 0xFFE0) >> 5 | var8 << 11) - 186 ^ 0x1E) << 7) + 217);
                                var10002.setCharAt(var10001, (char)((var20 | var9 << 7) + 217));
                                ++var10001;
                                continue block6;
                            }
                            var2 = -46482260;
                        }
                    }
                    switch ((var2 + 1420136432 + 1710986900 ^ 0x471EF111) + 1768322002 - 667701225 + 1647713096) {
                        case -1802153646: {
                            var10000.addProperty(var5.toString(), (Number)this.hk);
                            var10000 = var1;
                            var10001 = 0;
                            var10002 = new StringBuilder("\u356c\u326c\u382c");
                            break;
                        }
                        default: {
                            var10000.addProperty(var5.toString(), (Number)this.ey);
                            return var1;
                        }
                    }
                }
                var2 = 557466793;
            }
            break;
        }
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void vz(JsonElement var1) {
        block19: {
            var3 = 1377424889;
            if (!var1.isJsonObject()) break block19;
            var10000 = var2 = var1.getAsJsonObject();
            var10001 = 0;
            var10002 = new StringBuilder("\u0b60\u0b20\u0b50");
            block12: while (true) {
                var3 = -595578150;
                while (true) {
                    block20: {
                        switch ((var3 + 248335909 ^ 192038190 ^ 1438500755) + 71646819 - 340232564 - 72108354) {
                            default: {
                                var9 = var10002;
                                if (var10001 < 3) {
                                    var23 = var10002.charAt(var10001);
                                    var42 = (var23 & 65535) >> 0;
                                    var24 = (var23 & 65535) >> 0 | var23 << 16;
                                    var43 = (((var23 & 65535) >> 0 | var23 << 16) & 65535) >> 0;
                                    var23 = ((var42 | var23 << 16) & 65535) >> 0 | ((var23 & 65535) >> 0 | var23 << 16) << 16;
                                    var42 = ((var43 | var24 << 16) & 65520) >> 4;
                                    var26 = ((var43 | var24 << 16) & 65520) >> 4 | var23 << 12;
                                    var45 = ((((var43 | var24 << 16) & 65520) >> 4 | var23 << 12) & 65535) >> 0;
                                    var27 = (char)((((var42 | var23 << 12) & 65535) >> 0 | (((var43 | var24 << 16) & 65520) >> 4 | var23 << 12) << 16) ^ 219);
                                    var10002.setCharAt(var10001, (char)((var45 | var26 << 16) ^ 219));
                                    ++var10001;
                                    continue block12;
                                }
                                var3 = -2132435334;
                                break;
                            }
                            case 86564760: {
                                var9 = var10002;
                                if (var10001 >= 3) ** GOTO lbl38
                                var15 = var10002.charAt(var10001) ^ 93;
                                var10005 = (var15 & 64512) >> 10;
                                var16 = ((var15 & 64512) >> 10 | var15 << 6) + 118;
                                var40 = (((var15 & 64512) >> 10 | var15 << 6) + 118 & 65534) >> 1;
                                var17 = (char)((((var10005 | var15 << 6) + 118 & 65534) >> 1 | ((var15 & 64512) >> 10 | var15 << 6) + 118 << 15) + 169);
                                var10002.setCharAt(var10001, (char)((var40 | var16 << 15) + 169));
                                ++var10001;
                                break block20;
lbl38:
                                // 1 sources

                                var3 = -238656564;
                            }
                        }
                        switch ((var3 ^ 716330261 ^ 40910811 ^ 322526529 ^ 501590724 ^ 1443573056) + 1514778818) {
                            default: {
                                if (!var10000.has(var9.toString())) ** GOTO lbl80
                                var8 = this;
                                var10 = var2;
                                var13 = 0;
                                var20 = new StringBuilder("\u009c\u0098\u009f");
                                block14: while (true) {
                                    var3 = 1756386435;
                                    while (true) {
                                        switch (((var3 ^ 639104538) + 132338660 ^ 917555039 ^ 406977903) + 1672476246 ^ 62734522) {
                                            case -543784423: {
                                                var10002 = var20;
                                                if (var13 < 3) {
                                                    var20.setCharAt(var13, (char)((var20.charAt(var13) ^ '\u0001') + 236 - 142 - 76 - 66));
                                                    ++var13;
                                                    continue block14;
                                                }
                                                var3 = 990680764;
                                                break;
                                            }
                                            default: {
                                                var10002 = var20;
                                                if (var13 >= 3) ** GOTO lbl66
                                                var31 = var20.charAt(var13) + 227 + 118 - 28;
                                                var32 = (char)(((var31 & 65408) >> 7 | var31 << 9) ^ 89);
                                                var20.setCharAt(var13, (char)(((var31 & 65408) >> 7 | var31 << 9) ^ 89));
                                                ++var13;
                                                ** GOTO lbl78
lbl66:
                                                // 1 sources

                                                var3 = 524873944;
                                            }
                                        }
                                        switch (var3 - 653621507 + 2017586485 + 1285700277 - 448939212 ^ 1280059438 ^ 1055188565) {
                                            case -862859604: {
                                                var8.mq(var10.get(var10002.toString()).getAsDouble());
                                                var8 = this;
                                                var10 = var2;
                                                var13 = 0;
                                                var20 = new StringBuilder("\u18c3\u1ac3\u0f43");
                                                break;
                                            }
                                            default: {
                                                var8.hf(var10.get(var10002.toString()).getAsDouble());
                                                return;
                                            }
                                        }
lbl78:
                                        // 2 sources

                                        var3 = -2107769604;
                                    }
                                    break;
                                }
lbl80:
                                // 1 sources

                                return;
                            }
                            case 1262083891: 
                        }
                        if (!var10000.has(var9.toString())) {
                            return;
                        }
                        var10000 = var2;
                        var10001 = 0;
                        var10002 = new StringBuilder("\u4fa1\uefa6\ua7a1");
                    }
                    var3 = 954966833;
                }
                break;
            }
        }
    }

    @Override
    public void l() {
        this.mq(this.it);
        this.hf(this.lz);
    }

    public double sd() {
        return this.gq() > this.ow() ? new Random().nextDouble(this.ow(), this.gq()) : this.ow();
    }

    public int rd() {
        return this.gq() > this.ow() ? new Random().nextInt(this.kg(), this.ia()) : this.kg();
    }

    public float aj() {
        return this.gq() > this.ow() ? new Random().nextFloat(this.no(), this.jb()) : this.no();
    }

    public long ie() {
        return this.gq() > this.ow() ? new Random().nextLong(this.sa(), this.ft()) : this.sa();
    }
}

