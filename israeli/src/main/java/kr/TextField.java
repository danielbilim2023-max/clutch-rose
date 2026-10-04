/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11905
 *  net.minecraft.class_11908
 *  net.minecraft.class_156
 *  net.minecraft.class_156$class_158
 *  net.minecraft.class_310
 *  org.lwjgl.glfw.GLFW
 */
package kr;

import kr.ColorUtil;
import kr.KryptonColor;
import kr.RenderContext;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_156;
import net.minecraft.class_310;
import org.lwjgl.glfw.GLFW;

public class TextField {
    public static int oiz = 530;
    public static KryptonColor ury = new KryptonColor(20, 20, 25, 255);
    public static KryptonColor uph = new KryptonColor(60, 60, 65, 255);
    public static KryptonColor ka = new KryptonColor(245, 245, 245);
    public static KryptonColor vu = new KryptonColor(120, 120, 130, 180);
    public String ke;
    public int jlc;
    public int uuj = -1;
    public boolean wdz = true;
    public int rz;
    public String iz = "";
    public Runnable yxd;
    public long qk;
    public boolean bn = true;

    public TextField(String var1, int var2) {
        this.ke = var1;
        this.rz = var2;
        this.jlc = var1.length();
    }

    public TextField() {
        this("", 200);
    }

    public static boolean xxo() {
        int var10000;
        int var2 = -1484819587;
        long var0 = class_310.method_1551().method_22683().method_4490();
        if (class_156.method_668() == class_156.class_158.field_1137) {
            var10000 = GLFW.glfwGetKey((long)var0, (int)343);
            var2 = 1976662669;
            switch ((var2 - 2136768778 + 1551647587 ^ 0x2A9E963B) - 2084225953 - 1318660572 - 1687290186) {
                default: {
                    return var10000 == 1;
                }
                case 1225374742: 
            }
        } else {
            var2 = 1394600218;
            switch ((var2 - 625157829 ^ 0x3DEFDF5B ^ 0x390F825B) - 1976434726 + 1664561053 - 605458535) {
                default: {
                    var10000 = GLFW.glfwGetKey((long)var0, (int)341);
                    var2 = 1976662669;
                    break;
                }
                case 198823451: {
                    var10000 = 0;
                    var2 = -1256623236;
                }
            }
            switch ((var2 - 2136768778 + 1551647587 ^ 0x2A9E963B) - 2084225953 - 1318660572 - 1687290186) {
                default: {
                    return var10000 == 1;
                }
                case 1225374742: 
            }
        }
        while (true) {
            if (var10000 != 1) {
                var2 = 1806342352;
                switch ((var2 - 625157829 ^ 0x3DEFDF5B ^ 0x390F825B) - 1976434726 + 1664561053 - 605458535) {
                    default: {
                        var10000 = GLFW.glfwGetKey((long)var0, (int)341);
                        var2 = 1976662669;
                        break;
                    }
                    case 198823451: {
                        var10000 = 0;
                        var2 = -1256623236;
                    }
                }
                switch ((var2 - 2136768778 + 1551647587 ^ 0x2A9E963B) - 2084225953 - 1318660572 - 1687290186) {
                    default: {
                        return var10000 == 1;
                    }
                    case 1225374742: 
                }
                continue;
            }
            var10000 = 1;
            var2 = -1256623236;
            switch ((var2 - 2136768778 + 1551647587 ^ 0x2A9E963B) - 2084225953 - 1318660572 - 1687290186) {
                default: {
                    return true;
                }
                case 1225374742: 
            }
        }
    }

    public void nv(RenderContext var1, double var2, double var4, double var6, double var8) {
        int var14 = 731713070;
        this.veh();
        var1.ncd(ury, var2, var4, var2 + var6, var4 + var8, 5.0, 5.0, 5.0, 5.0);
        var1.fzq(uph, var2, var4, var2 + var6, var4 + var8, 5.0, 5.0, 5.0, 5.0, 1.0);
        double var10 = var2 + 10.0;
        double var12 = var4 + (var8 - 14.0) / 2.0;
        if (this.ke.isEmpty() && !this.iz.isEmpty()) {
            var1.gh(this.iz, var10, var12, vu);
            var14 = 2004497510;
        } else {
            var14 = 108919062;
        }
        while (true) {
            switch ((var14 ^ 0x5A4EA7D8) + 1633569004 - 2108212498 + 1839989890 - 1535534628 - 198079550) {
                case 390152632: {
                    return;
                }
            }
            this.kjm(var1, var10, var12);
            var14 = 2004497510;
        }
    }

    public void iwk(RenderContext var1, double var2, double var4) {
        int var6 = 1464500793;
        this.veh();
        if (this.ke.isEmpty() && !this.iz.isEmpty()) {
            var1.gh(this.iz, var2, var4, vu);
            var6 = -745240772;
        } else {
            var6 = 430724465;
        }
        while (true) {
            switch ((var6 ^ 0x55FCC7BD ^ 0x693C3E76 ^ 0x6AE6FB9F) + 1410895070 + 1937643132 + 1498748311) {
                default: {
                    return;
                }
                case 1886785558: 
            }
            this.kjm(var1, var2, var4);
            var6 = -745240772;
        }
    }

    public void kjm(RenderContext var1, double var2, double var4) {
        int var15 = -1646964207;
        if (this.pt()) {
            int var6 = Math.min(this.uuj, this.jlc);
            int var7 = Math.max(this.uuj, this.jlc);
            String var8 = this.ke.substring(0, var6);
            String var9 = this.ke.substring(var6, var7);
            String var10 = this.ke.substring(var7);
            double var11 = var1.yuj(var8);
            double var13 = var1.yuj(var9);
            var1.gh(var8, var2, var4, ka);
            var1.wte(var2 + var11, var4 - 2.0, var2 + var11 + var13, var4 + 14.0, ColorUtil.ruo(100, 1));
            var1.gh(var9, var2 + var11, var4, KryptonColor.olz);
            var1.gh(var10, var2 + var11 + var13, var4, ka);
            var15 = 1920603770;
        } else {
            var15 = 1595609164;
        }
        while (true) {
            switch (((var15 - 113787876 ^ 0x32BB6C37) - 2094812153 ^ 0x5A929695) + 670619157 - 23366874) {
                case -1387188872: {
                    return;
                }
            }
            var1.gh(this.ke, var2, var4, ka);
            if (this.wdz && this.bn) {
                String var16 = this.ke.substring(0, this.jlc);
                double var17 = var2 + var1.yuj(var16);
                var1.wte(var17, var4 - 2.0, var17 + 1.0, var4 + 14.0, ka);
            }
            var15 = 1920603770;
        }
    }

    public void veh() {
        long var1 = System.currentTimeMillis();
        if (var1 - this.qk > 530L) {
            this.bn = !this.bn;
            this.qk = var1;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public boolean dg(class_11908 var1) {
        int var11 = 968540942;
        if (!this.wdz) {
            return false;
        }
        this.rsit();
        int var2 = var1.method_74228();
        boolean var3 = (var1.comp_4797() & 1) != 0;
        boolean var4 = TextField.xxo();
        if (var2 == 65 && var4) {
            this.uuj = 0;
            this.jlc = this.ke.length();
            return true;
        }
        var11 = 1540664533;
        block25: while (true) {
            block54: {
                block52: {
                    block51: {
                        block53: {
                            block49: {
                                block50: {
                                    int var19;
                                    block55: {
                                        block48: {
                                            block47: {
                                                switch ((var11 ^ 0x47ABEAB) + 1129650088 + 121417613 - 396450239 + 1118001947 ^ 0x7A1E14B3) {
                                                    case -1988620452: {
                                                        if (var2 == 86 && var4) {
                                                            this.vmm();
                                                            return true;
                                                        }
                                                        var11 = -508169303;
                                                        continue block25;
                                                    }
                                                    case -1841151714: {
                                                        String var22 = this.ke.substring(0, this.jlc - 1);
                                                        String var14 = this.ke.substring(this.jlc);
                                                        String var13 = var22;
                                                        this.ke = var13 + var14;
                                                        --this.jlc;
                                                        break block49;
                                                    }
                                                    case -1819098160: {
                                                        return false;
                                                    }
                                                    case -1767346622: {
                                                        String var21 = this.ke.substring(0, this.jlc);
                                                        String var10 = this.ke.substring(this.jlc + 1);
                                                        String var15 = var21;
                                                        this.ke = var15 + var10;
                                                        break block50;
                                                    }
                                                    case -1560045203: {
                                                        if (this.jlc >= this.ke.length()) break block51;
                                                        if (!var4) {
                                                            var11 = 1935150283;
                                                            continue block25;
                                                        }
                                                        int var12 = this.lb(this.jlc);
                                                        String var20 = this.ke.substring(0, this.jlc);
                                                        String var9 = this.ke.substring(var12);
                                                        String var8 = var20;
                                                        this.ke = var8 + var9;
                                                        break block50;
                                                    }
                                                    default: {
                                                        if (var2 == 67 && var4) {
                                                            this.je();
                                                            return true;
                                                        }
                                                        var11 = -768924443;
                                                        continue block25;
                                                    }
                                                    case -1192189979: {
                                                        if (var2 == 269) {
                                                            this.xz(var3);
                                                            this.jlc = this.ke.length();
                                                            return true;
                                                        }
                                                        var11 = 2005119097;
                                                        continue block25;
                                                    }
                                                    case -1040250958: {
                                                        return true;
                                                    }
                                                    case -937211492: {
                                                        return true;
                                                    }
                                                    case -430376672: {
                                                        return true;
                                                    }
                                                    case -171416860: {
                                                        TextField var10000;
                                                        if (var2 != 263) {
                                                            var11 = -1892688805;
                                                            continue block25;
                                                        }
                                                        this.xz(var3);
                                                        if (this.jlc > 0) {
                                                            var10000 = this;
                                                            if (var4) {
                                                                var19 = this.im(this.jlc);
                                                                break block47;
                                                            } else {
                                                                var11 = 811685670;
                                                                break;
                                                            }
                                                        }
                                                        break block52;
                                                    }
                                                    case 561840416: {
                                                        if (var2 == 259) {
                                                            if (this.dyv()) {
                                                                return true;
                                                            }
                                                            var11 = -1964266338;
                                                            continue block25;
                                                        }
                                                        var11 = -624071282;
                                                        continue block25;
                                                    }
                                                    case 580288452: {
                                                        if (var2 == 268) {
                                                            this.xz(var3);
                                                            this.jlc = 0;
                                                            return true;
                                                        }
                                                        var11 = 1226865774;
                                                        continue block25;
                                                    }
                                                    case 777359109: {
                                                        if (var2 == 261) {
                                                            if (this.dyv()) {
                                                                return true;
                                                            }
                                                            var11 = 1744010214;
                                                            continue block25;
                                                        }
                                                        var11 = 506991469;
                                                        continue block25;
                                                    }
                                                    case 838563436: {
                                                        if (var2 == 88 && var4) {
                                                            this.qs();
                                                            return true;
                                                        }
                                                        var11 = 2041114101;
                                                        continue block25;
                                                    }
                                                    case 2017272828: {
                                                        return true;
                                                    }
                                                    case 2063023922: {
                                                        TextField var10000;
                                                        if (var2 != 262) {
                                                            var11 = -426894259;
                                                            continue block25;
                                                        }
                                                        this.xz(var3);
                                                        if (this.jlc < this.ke.length()) {
                                                            var10000 = this;
                                                            if (var4) {
                                                                var19 = this.lb(this.jlc);
                                                                break block48;
                                                            } else {
                                                                var11 = -135311318;
                                                                break;
                                                            }
                                                        }
                                                        break block53;
                                                    }
                                                    case 2117783157: {
                                                        if (this.jlc <= 0) break block54;
                                                        if (!var4) {
                                                            var11 = 1991390135;
                                                            continue block25;
                                                        }
                                                        int var5 = this.im(this.jlc);
                                                        String var10001 = this.ke.substring(0, var5);
                                                        String var7 = this.ke.substring(this.jlc);
                                                        String var6 = var10001;
                                                        this.ke = var6 + var7;
                                                        this.jlc = var5;
                                                        break block49;
                                                    }
                                                }
                                                switch ((var11 ^ 0x4A6488B1) - 20667038 - 414647769 + 1559601269 + 247396932 + 134450764) {
                                                    case -741627867: {
                                                        var19 = this.jlc - 1;
                                                        break;
                                                    }
                                                    default: {
                                                        var19 = this.jlc + 1;
                                                        break block48;
                                                    }
                                                }
                                            }
                                            var11 = -1564161206;
                                            break block55;
                                        }
                                        var11 = 115931424;
                                    }
                                    switch (((var11 ^ 0x10B1E686) + 1827611440 ^ 0x1E4C704C) + 308886063 - 148131759 + 1558873551) {
                                        case 58958569: {
                                            var10000.jlc = var19;
                                            break block53;
                                        }
                                        default: {
                                            var10000.jlc = var19;
                                            break;
                                        }
                                    }
                                    break block52;
                                }
                                this.od();
                                break block51;
                            }
                            this.od();
                            break block54;
                        }
                        var11 = 583637929;
                        continue;
                    }
                    var11 = 953362997;
                    continue;
                }
                var11 = 1110963419;
                continue;
            }
            var11 = -1997156331;
        }
    }

    public boolean wto(class_11905 var1) {
        int var9 = 651790379;
        if (!this.wdz) {
            return false;
        }
        var9 = 1304771561;
        block4: while (true) {
            switch ((var9 ^ 0x23376545 ^ 0x6F0B8DE8 ^ 0x768DB6FC) - 1161671031 - 1920619908 ^ 0x7B72630F) {
                case -2009153368: {
                    String var13 = this.ke.substring(0, this.jlc);
                    String var10002 = var1.method_74226();
                    String var8 = this.ke.substring(this.jlc);
                    String var11 = var10002;
                    String var10 = var13;
                    this.ke = var10 + var11 + var8;
                    ++this.jlc;
                    break block4;
                }
                case -1869698187: {
                    if (this.ke.length() >= this.rz) {
                        return true;
                    }
                    var9 = -1850346253;
                    continue block4;
                }
                default: {
                    this.rsit();
                    if (this.pt()) {
                        int var2 = Math.min(this.uuj, this.jlc);
                        int var3 = Math.max(this.uuj, this.jlc);
                        String var10000 = this.ke.substring(0, var2);
                        String var10001 = var1.method_74226();
                        String var7 = this.ke.substring(var3);
                        String var6 = var10001;
                        String var5 = var10000;
                        String var4 = var5 + var6 + var7;
                        if (var4.length() > this.rz) {
                            return true;
                        }
                        this.ke = var4;
                        this.jlc = var2 + 1;
                        this.uuj = -1;
                        break block4;
                    }
                    var9 = -1727688412;
                    continue block4;
                }
            }
            break;
        }
        this.od();
        return true;
    }

    public boolean pt() {
        return this.uuj != -1 && this.uuj != this.jlc;
    }

    public void xz(boolean var1) {
        int var2 = 1217573696;
        if (var1) {
            if (this.uuj == -1) {
                this.uuj = this.jlc;
            }
            var2 = -1006875253;
        } else {
            var2 = -327235682;
        }
        block3: while (true) {
            switch ((var2 ^ 0x28DC2893) - 1269931955 + 1956008389 + 885016926 + 132997991 + 251003917) {
                default: {
                    this.uuj = -1;
                    var2 = -1006875253;
                    continue block3;
                }
                case 1604896764: 
            }
            break;
        }
    }

    public boolean dyv() {
        if (!this.pt()) {
            return false;
        }
        int var1 = Math.min(this.uuj, this.jlc);
        int var2 = Math.max(this.uuj, this.jlc);
        String var10001 = this.ke.substring(0, var1);
        String var4 = this.ke.substring(var2);
        String var3 = var10001;
        this.ke = var3 + var4;
        this.jlc = var1;
        this.uuj = -1;
        this.od();
        return true;
    }

    public void je() {
        if (this.pt()) {
            int var1 = Math.min(this.uuj, this.jlc);
            int var2 = Math.max(this.uuj, this.jlc);
            long var3 = class_310.method_1551().method_22683().method_4490();
            GLFW.glfwSetClipboardString((long)var3, (CharSequence)this.ke.substring(var1, var2));
        }
    }

    public void qs() {
        if (this.pt()) {
            this.je();
            this.dyv();
        }
    }

    public void vmm() {
        String var1 = class_310.method_1551().field_1774.method_1460();
        if (this.pt()) {
            int var2 = Math.min(this.uuj, this.jlc);
            int var3 = Math.max(this.uuj, this.jlc);
            String var10000 = this.ke.substring(0, var2);
            String var7 = this.ke.substring(var3);
            String var6 = var1;
            String var5 = var10000;
            String var4 = var5 + var6 + var7;
            if (var4.length() > this.rz) {
                var4 = var4.substring(0, this.rz);
            }
            this.ke = var4;
            this.jlc = Math.min(var2 + var1.length(), this.ke.length());
            this.uuj = -1;
        } else {
            String var12 = this.ke.substring(0, this.jlc);
            String var8 = this.ke.substring(this.jlc);
            String var11 = var1;
            String var10 = var12;
            String var9 = var10 + var11 + var8;
            if (var9.length() > this.rz) {
                var9 = var9.substring(0, this.rz);
            }
            this.ke = var9;
            this.jlc = Math.min(this.jlc + var1.length(), this.ke.length());
        }
        this.od();
    }

    public int im(int var1) {
        int var2 = -306262088;
        block4: while (true) {
            var2 = -1999299369;
            block5: while (true) {
                switch ((var2 + 1366910403 ^ 0x39984369) + 208272746 + 528089133 - 553368187 ^ 0x9E4B834) {
                    case -1415619790: {
                        if (var1 <= 0 || !Character.isLetterOrDigit(this.ke.charAt(var1 - 1))) {
                            var2 = 862910013;
                            continue block5;
                        }
                        --var1;
                        break;
                    }
                    case -1044587855: {
                        return var1;
                    }
                    default: {
                        if (var1 <= 0 || Character.isLetterOrDigit(this.ke.charAt(var1 - 1))) break;
                        --var1;
                        continue block4;
                    }
                }
                var2 = 1553102528;
            }
            break;
        }
    }

    public int lb(int var1) {
        int var2 = 1363351866;
        block4: while (true) {
            var2 = 873180337;
            block5: while (true) {
                switch ((var2 ^ 0x72C9809A) + 1297789900 - 203981962 ^ 0x1709B46B ^ 0x52C2B09C ^ 0x1E7A66B7) {
                    case -1354003192: {
                        return var1;
                    }
                    case -599443155: {
                        if (var1 >= this.ke.length() || Character.isLetterOrDigit(this.ke.charAt(var1))) break;
                        ++var1;
                        continue block4;
                    }
                    default: {
                        if (var1 >= this.ke.length() || !Character.isLetterOrDigit(this.ke.charAt(var1))) {
                            var2 = -1056882532;
                            continue block5;
                        }
                        ++var1;
                    }
                }
                var2 = -1743643189;
            }
            break;
        }
    }

    public void rsit() {
        this.bn = true;
        this.qk = System.currentTimeMillis();
    }

    public void od() {
        if (this.yxd != null) {
            this.yxd.run();
        }
    }

    public String tl() {
        return this.ke;
    }

    public void omw(String var1) {
        this.ke = var1;
        this.jlc = Math.min(this.jlc, var1.length());
        if (this.uuj != -1) {
            this.uuj = Math.min(this.uuj, var1.length());
        }
    }

    public int xog() {
        return this.jlc;
    }

    public void yd() {
        this.jlc = this.ke.length();
        this.uuj = -1;
    }

    public boolean lso() {
        return this.wdz;
    }

    public void mie(boolean var1) {
        this.wdz = var1;
    }

    public void klq(String var1) {
        this.iz = var1;
    }

    public void bai(int var1) {
        this.rz = var1;
    }

    public void jvn(Runnable var1) {
        this.yxd = var1;
    }

    public void xkj() {
        this.ke = "";
        this.jlc = 0;
        this.uuj = -1;
        this.od();
    }
}

