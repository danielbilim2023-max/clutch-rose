/*
 * Decompiled with CFR 0.152.
 */
package kr;

public final class Crc16 {
    private static short vti = (short)-32763;
    private short swsf = (short)-1;

    public void bdd(int bitstring, int length) {
        int bitmask = 1 << length - 1;
        do {
            if ((this.swsf & 0x8000) == 0 ^ (bitstring & bitmask) == 0) {
                this.swsf = (short)(this.swsf << 1);
                this.swsf = (short)(this.swsf ^ vti);
                continue;
            }
            this.swsf = (short)(this.swsf << 1);
        } while ((bitmask >>>= 1) != 0);
    }

    public short uwt() {
        short sum = this.swsf;
        this.swsf = (short)-1;
        return sum;
    }
}

