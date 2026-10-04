/*
 * Decompiled with CFR 0.152.
 */
package kr;

final class BitBuffer {
    private static final int bxb = 32768;
    private static final int mjc = Short.MAX_VALUE;
    private int krs = 0;
    private int gfg = 0;
    private int lfg = 0;
    private final int[] ory = new int[32768];
    private int ikk;

    BitBuffer() {
    }

    public int ugx() {
        return this.gfg;
    }

    public int bz(int N) {
        this.gfg += N;
        int val = 0;
        int pos = this.lfg;
        if (pos + N < 32768) {
            while (N-- > 0) {
                val <<= 1;
                val |= this.ory[pos++] != 0 ? 1 : 0;
            }
        } else {
            while (N-- > 0) {
                val <<= 1;
                val |= this.ory[pos] != 0 ? 1 : 0;
                pos = pos + 1 & Short.MAX_VALUE;
            }
        }
        this.lfg = pos;
        return val;
    }

    public int bkn() {
        ++this.gfg;
        int val = this.ory[this.lfg];
        this.lfg = this.lfg + 1 & Short.MAX_VALUE;
        return val;
    }

    public void gzm(int val) {
        int ofs = this.krs;
        this.ory[ofs++] = val & 0x80;
        this.ory[ofs++] = val & 0x40;
        this.ory[ofs++] = val & 0x20;
        this.ory[ofs++] = val & 0x10;
        this.ory[ofs++] = val & 8;
        this.ory[ofs++] = val & 4;
        this.ory[ofs++] = val & 2;
        this.ory[ofs++] = val & 1;
        this.krs = ofs == 32768 ? 0 : ofs;
    }

    public void xqs(int N) {
        this.gfg -= N;
        this.lfg -= N;
        if (this.lfg < 0) {
            this.lfg += 32768;
        }
    }

    public void pm(int N) {
        int bits = N << 3;
        this.gfg -= bits;
        this.lfg -= bits;
        if (this.lfg < 0) {
            this.lfg += 32768;
        }
    }
}

