/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.Bitstream;
import kr.BitstreamException;
import kr.Crc16;

public final class Header {
    public static final int[][] okg = new int[][]{{22050, 24000, 16000, 1}, {44100, 48000, 32000, 1}, {11025, 12000, 8000, 1}};
    public static final int lkl = 0;
    public static final int ibe = 2;
    public static final int zrc = 1;
    public static final int icq = 0;
    public static final int rv = 1;
    public static final int bz = 2;
    public static final int peh = 3;
    public static final int rew = 0;
    public static final int wej = 1;
    public static final int uj = 2;
    private int twf;
    private int qy;
    private int vdf;
    private int pht;
    private int klj;
    private int avu;
    private int mc;
    private int gpj;
    private int ljy;
    private int ahs;
    private boolean ivv;
    private boolean ehm;
    private double[] kx = new double[]{-1.0, 384.0, 1152.0, 1152.0};
    private boolean yj;
    private int iug;
    private int vwt;
    private int kq;
    private byte[] agp;
    private byte uia = Bitstream.yv;
    private Crc16 srtj;
    public short xij;
    public int hbl;
    public int tvp;
    private int ib = -1;
    public static final int[][][] ezq = new int[][][]{new int[][]{{0, 32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000, 0}, {0, 8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 0}, {0, 8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 0}}, new int[][]{{0, 32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000, 0}, {0, 32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000, 0}, {0, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 0}}, new int[][]{{0, 32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000, 0}, {0, 8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 0}, {0, 8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 0}}};
    public static final String[][][] fv = new String[][][]{{{"free format", "32 kbit/s", "48 kbit/s", "56 kbit/s", "64 kbit/s", "80 kbit/s", "96 kbit/s", "112 kbit/s", "128 kbit/s", "144 kbit/s", "160 kbit/s", "176 kbit/s", "192 kbit/s", "224 kbit/s", "256 kbit/s", "forbidden"}, {"free format", "8 kbit/s", "16 kbit/s", "24 kbit/s", "32 kbit/s", "40 kbit/s", "48 kbit/s", "56 kbit/s", "64 kbit/s", "80 kbit/s", "96 kbit/s", "112 kbit/s", "128 kbit/s", "144 kbit/s", "160 kbit/s", "forbidden"}, {"free format", "8 kbit/s", "16 kbit/s", "24 kbit/s", "32 kbit/s", "40 kbit/s", "48 kbit/s", "56 kbit/s", "64 kbit/s", "80 kbit/s", "96 kbit/s", "112 kbit/s", "128 kbit/s", "144 kbit/s", "160 kbit/s", "forbidden"}}, {{"free format", "32 kbit/s", "64 kbit/s", "96 kbit/s", "128 kbit/s", "160 kbit/s", "192 kbit/s", "224 kbit/s", "256 kbit/s", "288 kbit/s", "320 kbit/s", "352 kbit/s", "384 kbit/s", "416 kbit/s", "448 kbit/s", "forbidden"}, {"free format", "32 kbit/s", "48 kbit/s", "56 kbit/s", "64 kbit/s", "80 kbit/s", "96 kbit/s", "112 kbit/s", "128 kbit/s", "160 kbit/s", "192 kbit/s", "224 kbit/s", "256 kbit/s", "320 kbit/s", "384 kbit/s", "forbidden"}, {"free format", "32 kbit/s", "40 kbit/s", "48 kbit/s", "56 kbit/s", "64 kbit/s", "80 kbit/s", "96 kbit/s", "112 kbit/s", "128 kbit/s", "160 kbit/s", "192 kbit/s", "224 kbit/s", "256 kbit/s", "320 kbit/s", "forbidden"}}, {{"free format", "32 kbit/s", "48 kbit/s", "56 kbit/s", "64 kbit/s", "80 kbit/s", "96 kbit/s", "112 kbit/s", "128 kbit/s", "144 kbit/s", "160 kbit/s", "176 kbit/s", "192 kbit/s", "224 kbit/s", "256 kbit/s", "forbidden"}, {"free format", "8 kbit/s", "16 kbit/s", "24 kbit/s", "32 kbit/s", "40 kbit/s", "48 kbit/s", "56 kbit/s", "64 kbit/s", "80 kbit/s", "96 kbit/s", "112 kbit/s", "128 kbit/s", "144 kbit/s", "160 kbit/s", "forbidden"}, {"free format", "8 kbit/s", "16 kbit/s", "24 kbit/s", "32 kbit/s", "40 kbit/s", "48 kbit/s", "56 kbit/s", "64 kbit/s", "80 kbit/s", "96 kbit/s", "112 kbit/s", "128 kbit/s", "144 kbit/s", "160 kbit/s", "forbidden"}}};

    Header() {
    }

    public String toString() {
        StringBuffer buffer = new StringBuffer(200);
        buffer.append("Layer ");
        buffer.append(this.wwm());
        buffer.append(" frame ");
        buffer.append(this.sff());
        buffer.append(' ');
        buffer.append(this.dte());
        if (!this.eko()) {
            buffer.append(" no");
        }
        buffer.append(" checksums");
        buffer.append(' ');
        buffer.append(this.lf());
        buffer.append(',');
        buffer.append(' ');
        buffer.append(this.ioe());
        return buffer.toString();
    }

    void fcv(Bitstream stream, Crc16[] crcp) throws BitstreamException {
        int headerstring;
        boolean sync = false;
        do {
            this.ib = headerstring = stream.xry(this.uia);
            if (this.uia == Bitstream.yv) {
                this.avu = headerstring >>> 19 & 1;
                if ((headerstring >>> 20 & 1) == 0) {
                    if (this.avu != 0) {
                        throw stream.gqb(256);
                    }
                    this.avu = 2;
                }
                if ((this.gpj = headerstring >>> 10 & 3) == 3) {
                    throw stream.gqb(256);
                }
            }
            this.twf = 4 - (headerstring >>> 17) & 3;
            this.qy = headerstring >>> 16 & 1;
            this.vdf = headerstring >>> 12 & 0xF;
            this.pht = headerstring >>> 9 & 1;
            this.mc = headerstring >>> 6 & 3;
            this.klj = headerstring >>> 4 & 3;
            this.ahs = this.mc == 1 ? (this.klj << 2) + 4 : 0;
            if ((headerstring >>> 3 & 1) == 1) {
                this.ivv = true;
            }
            if ((headerstring >>> 2 & 1) == 1) {
                this.ehm = true;
            }
            if (this.twf == 1) {
                this.ljy = 32;
            } else {
                int channel_bitrate = this.vdf;
                if (this.mc != 3) {
                    channel_bitrate = channel_bitrate == 4 ? 1 : (channel_bitrate -= 4);
                }
                this.ljy = channel_bitrate != 1 && channel_bitrate != 2 ? (this.gpj != 1 && (channel_bitrate < 3 || channel_bitrate > 5) ? 30 : 27) : (this.gpj == 2 ? 12 : 8);
            }
            if (this.ahs > this.ljy) {
                this.ahs = this.ljy;
            }
            this.fe();
            int framesizeloaded = stream.lx(this.hbl);
            if (this.hbl >= 0 && framesizeloaded != this.hbl) {
                throw stream.gqb(261);
            }
            if (stream.wrq(this.uia)) {
                if (this.uia == Bitstream.yv) {
                    this.uia = Bitstream.py;
                    stream.cw(headerstring & 0xFFF80CC0);
                }
                sync = true;
                continue;
            }
            stream.bh();
        } while (!sync);
        stream.mtb();
        if (this.qy == 0) {
            this.xij = (short)stream.um(16);
            if (this.srtj == null) {
                this.srtj = new Crc16();
            }
            this.srtj.bdd(headerstring, 16);
            crcp[0] = this.srtj;
        } else {
            crcp[0] = null;
        }
        if (this.gpj == 0) {
            // empty if block
        }
    }

    void wtu(byte[] firstframe) throws BitstreamException {
        String xing = "Xing";
        byte[] tmp = new byte[4];
        boolean offset = false;
        int var9 = this.avu == 1 ? (this.mc == 3 ? 17 : 32) : (this.mc == 3 ? 9 : 17);
        try {
            System.arraycopy(firstframe, var9, tmp, 0, 4);
            if (xing.equals(new String(tmp))) {
                this.yj = true;
                this.iug = -1;
                this.kq = -1;
                this.vwt = -1;
                this.agp = new byte[100];
                int length = 4;
                byte[] flags = new byte[4];
                System.arraycopy(firstframe, var9 + length, flags, 0, flags.length);
                length += flags.length;
                if ((flags[3] & 1) != 0) {
                    System.arraycopy(firstframe, var9 + length, tmp, 0, tmp.length);
                    this.iug = tmp[0] << 24 & 0xFF000000 | tmp[1] << 16 & 0xFF0000 | tmp[2] << 8 & 0xFF00 | tmp[3] & 0xFF;
                    length += 4;
                }
                if ((flags[3] & 2) != 0) {
                    System.arraycopy(firstframe, var9 + length, tmp, 0, tmp.length);
                    this.kq = tmp[0] << 24 & 0xFF000000 | tmp[1] << 16 & 0xFF0000 | tmp[2] << 8 & 0xFF00 | tmp[3] & 0xFF;
                    length += 4;
                }
                if ((flags[3] & 4) != 0) {
                    System.arraycopy(firstframe, var9 + length, this.agp, 0, this.agp.length);
                    length += this.agp.length;
                }
                if ((flags[3] & 8) != 0) {
                    System.arraycopy(firstframe, var9 + length, tmp, 0, tmp.length);
                    this.vwt = tmp[0] << 24 & 0xFF000000 | tmp[1] << 16 & 0xFF0000 | tmp[2] << 8 & 0xFF00 | tmp[3] & 0xFF;
                    length += 4;
                }
            }
        }
        catch (ArrayIndexOutOfBoundsException e) {
            throw new BitstreamException("XingVBRHeader Corrupted", (Throwable)e);
        }
        String vbri = "VBRI";
        var9 = 32;
        try {
            System.arraycopy(firstframe, var9, tmp, 0, 4);
            if (vbri.equals(new String(tmp))) {
                this.yj = true;
                this.iug = -1;
                this.kq = -1;
                this.vwt = -1;
                this.agp = new byte[100];
                int length = 10;
                System.arraycopy(firstframe, var9 + length, tmp, 0, tmp.length);
                this.kq = tmp[0] << 24 & 0xFF000000 | tmp[1] << 16 & 0xFF0000 | tmp[2] << 8 & 0xFF00 | tmp[3] & 0xFF;
                System.arraycopy(firstframe, var9 + (length += 4), tmp, 0, tmp.length);
                this.iug = tmp[0] << 24 & 0xFF000000 | tmp[1] << 16 & 0xFF0000 | tmp[2] << 8 & 0xFF00 | tmp[3] & 0xFF;
                length += 4;
            }
        }
        catch (ArrayIndexOutOfBoundsException e) {
            throw new BitstreamException("VBRIVBRHeader Corrupted", (Throwable)e);
        }
    }

    public int yvq() {
        return this.avu;
    }

    public int bs() {
        return this.twf;
    }

    public int gae() {
        return this.vdf;
    }

    public int kuq() {
        return this.gpj;
    }

    public int thk() {
        return okg[this.avu][this.gpj];
    }

    public int pol() {
        return this.mc;
    }

    public boolean eko() {
        return this.qy == 0;
    }

    public boolean aez() {
        return this.ivv;
    }

    public boolean mbk() {
        return this.ehm;
    }

    public boolean yf() {
        return this.yj;
    }

    public int rdo() {
        return this.vwt;
    }

    public byte[] zev() {
        return this.agp;
    }

    public boolean vsr() {
        return this.xij == this.srtj.uwt();
    }

    public boolean di() {
        return this.pht != 0;
    }

    public int it() {
        return this.tvp;
    }

    public int lmx() {
        return this.klj;
    }

    public int fe() {
        if (this.twf == 1) {
            this.hbl = 12 * ezq[this.avu][0][this.vdf] / okg[this.avu][this.gpj];
            if (this.pht != 0) {
                ++this.hbl;
            }
            this.hbl <<= 2;
            this.tvp = 0;
        } else {
            this.hbl = 144 * ezq[this.avu][this.twf - 1][this.vdf] / okg[this.avu][this.gpj];
            if (this.avu == 0 || this.avu == 2) {
                this.hbl >>= 1;
            }
            if (this.pht != 0) {
                ++this.hbl;
            }
            this.tvp = this.twf == 3 ? (this.avu == 1 ? this.hbl - (this.mc == 3 ? 17 : 32) - (this.qy != 0 ? 0 : 2) - 4 : this.hbl - (this.mc == 3 ? 9 : 17) - (this.qy != 0 ? 0 : 2) - 4) : 0;
        }
        this.hbl -= 4;
        return this.hbl;
    }

    public int qh(int streamsize) {
        if (this.yj) {
            return this.iug;
        }
        return this.hbl + 4 - this.pht == 0 ? 0 : streamsize / (this.hbl + 4 - this.pht);
    }

    public int rur(int streamsize) {
        if (this.yj) {
            return this.iug;
        }
        return this.hbl + 5 - this.pht == 0 ? 0 : streamsize / (this.hbl + 5 - this.pht);
    }

    public float jpg() {
        if (!this.yj) {
            float[][] ms_per_frame_array = new float[][]{{8.707483f, 8.0f, 12.0f}, {26.12245f, 24.0f, 36.0f}, {26.12245f, 24.0f, 36.0f}};
            return ms_per_frame_array[this.twf - 1][this.gpj];
        }
        double tpf = this.kx[this.bs()] / (double)this.thk();
        if (this.avu == 0 || this.avu == 2) {
            tpf /= 2.0;
        }
        return (float)(tpf * 1000.0);
    }

    public float iw(int streamsize) {
        return (float)this.qh(streamsize) * this.jpg();
    }

    public int sy() {
        return this.ib;
    }

    public String wwm() {
        switch (this.twf) {
            case 1: {
                return "I";
            }
            case 2: {
                return "II";
            }
            case 3: {
                return "III";
            }
        }
        return null;
    }

    public String ioe() {
        return this.yj ? Integer.toString(this.wsr() / 1000) + " kb/s" : fv[this.avu][this.twf - 1][this.vdf];
    }

    public int wsr() {
        return this.yj ? (int)((float)(this.kq * 8) / (this.jpg() * (float)this.iug)) * 1000 : ezq[this.avu][this.twf - 1][this.vdf];
    }

    public int dlh() {
        return ezq[this.avu][this.twf - 1][this.vdf];
    }

    public String lf() {
        switch (this.gpj) {
            case 0: {
                if (this.avu == 1) {
                    return "44.1 kHz";
                }
                if (this.avu == 0) {
                    return "22.05 kHz";
                }
                return "11.025 kHz";
            }
            case 1: {
                if (this.avu == 1) {
                    return "48 kHz";
                }
                if (this.avu == 0) {
                    return "24 kHz";
                }
                return "12 kHz";
            }
            case 2: {
                if (this.avu == 1) {
                    return "32 kHz";
                }
                if (this.avu == 0) {
                    return "16 kHz";
                }
                return "8 kHz";
            }
        }
        return null;
    }

    public String sff() {
        switch (this.mc) {
            case 0: {
                return "Stereo";
            }
            case 1: {
                return "Joint stereo";
            }
            case 2: {
                return "Dual channel";
            }
            case 3: {
                return "Single channel";
            }
        }
        return null;
    }

    public String dte() {
        switch (this.avu) {
            case 0: {
                return "MPEG-2 LSF";
            }
            case 1: {
                return "MPEG-1";
            }
            case 2: {
                return "MPEG-2.5 LSF";
            }
        }
        return null;
    }

    public int oxx() {
        return this.ljy;
    }

    public int hcr() {
        return this.ahs;
    }
}

