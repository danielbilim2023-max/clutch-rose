/*
 * Decompiled with CFR 0.152.
 */
package kr;

public class GridPos {
    public int la;
    public int ioi;

    public GridPos(int var1, int var2) {
        this.la = var1;
        this.ioi = var2;
    }

    public boolean equals(Object var1) {
        int var3 = -821172972;
        if (this == var1) {
            return true;
        }
        var3 = -1166480802;
        while (true) {
            switch (((var3 + 1766999145 ^ 0x7161CBCB) + 88980655 + 1427920407 ^ 0x895B152) - 1614329195) {
                case -1342985022: {
                    return false;
                }
            }
            if (var1 instanceof GridPos) {
                GridPos var2 = (GridPos)var1;
                var3 = -1475701624;
                while (true) {
                    switch (var3 + 1073417539 + 877253475 - 1823823095 - 1441726236 - 997583492 ^ 0xA16AD88) {
                        default: {
                            return false;
                        }
                        case 337877791: 
                    }
                    if (this.la == var2.la && this.ioi == var2.ioi) {
                        return true;
                    }
                    var3 = 666917538;
                }
            }
            var3 = 1708902153;
        }
    }

    public int hashCode() {
        return this.la * 31 + this.ioi;
    }
}

