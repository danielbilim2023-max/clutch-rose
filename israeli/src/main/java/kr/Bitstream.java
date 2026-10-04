/*
 * Decompiled with CFR 0.152.
 */
package kr;

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;
import kr.BitstreamErrors;
import kr.BitstreamException;
import kr.Crc16;
import kr.Header;

public final class Bitstream
implements BitstreamErrors {
    static byte yv = 0;
    static byte py = 1;
    private static final int uje = 433;
    private final int[] lrz = new int[433];
    private int hbl;
    private byte[] fe = new byte[1732];
    private int wbr;
    private int gnc;
    private int yry;
    private int kb = 0;
    private boolean bck;
    private final int[] ybc = new int[]{0, 1, 3, 7, 15, 31, 63, 127, 255, 511, 1023, 2047, 4095, 8191, 16383, Short.MAX_VALUE, 65535, 131071};
    private final PushbackInputStream oly;
    private final Header zvf = new Header();
    private final byte[] rp = new byte[4];
    private Crc16[] mbq = new Crc16[1];
    private byte[] xm = null;
    private boolean ge = true;

    public Bitstream(InputStream in) {
        if (in == null) {
            throw new NullPointerException("in");
        }
        in = new BufferedInputStream(in);
        this.ifj(in);
        this.ge = true;
        this.oly = new PushbackInputStream(in, 1732);
        this.web();
    }

    public int xs() {
        return this.kb;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void ifj(InputStream in) {
        int size = -1;
        try {
            in.mark(10);
            this.kb = size = this.tud(in);
        }
        catch (IOException iOException) {
        }
        finally {
            try {
                in.reset();
            }
            catch (IOException iOException) {}
        }
        try {
            if (size > 0) {
                this.xm = new byte[size];
                in.read(this.xm, 0, this.xm.length);
            }
        }
        catch (IOException iOException) {
            // empty catch block
        }
    }

    private int tud(InputStream in) throws IOException {
        byte[] id3header = new byte[4];
        int size = -10;
        in.read(id3header, 0, 3);
        if (id3header[0] == 73 && id3header[1] == 68 && id3header[2] == 51) {
            in.read(id3header, 0, 3);
            byte majorVersion = id3header[0];
            byte revision = id3header[1];
            in.read(id3header, 0, 4);
            size = (id3header[0] << 21) + (id3header[1] << 14) + (id3header[2] << 7) + id3header[3];
        }
        return size + 10;
    }

    public InputStream qt() {
        return this.xm == null ? null : new ByteArrayInputStream(this.xm);
    }

    public void ble() throws BitstreamException {
        try {
            this.oly.close();
        }
        catch (IOException ex) {
            throw this.ku(258, ex);
        }
    }

    public Header lno() throws BitstreamException {
        Header result;
        block7: {
            result = null;
            try {
                result = this.ivg();
                if (this.ge) {
                    result.wtu(this.fe);
                    this.ge = false;
                }
            }
            catch (BitstreamException ex) {
                if (ex.zjy() == 261) {
                    try {
                        this.web();
                        result = this.ivg();
                    }
                    catch (BitstreamException e) {
                        if (e.zjy() != 260) {
                            throw this.ku(e.zjy(), e);
                        }
                        break block7;
                    }
                }
                if (ex.zjy() == 260) break block7;
                throw this.ku(ex.zjy(), ex);
            }
        }
        return result;
    }

    private Header ivg() throws BitstreamException {
        if (this.hbl == -1) {
            this.npk();
        }
        return this.zvf;
    }

    private void npk() throws BitstreamException {
        this.zvf.fcv(this, this.mbq);
    }

    public void bh() throws BitstreamException {
        if (this.wbr == -1 && this.gnc == -1 && this.hbl > 0) {
            try {
                this.oly.unread(this.fe, 0, this.hbl);
            }
            catch (IOException ex) {
                throw this.gqb(258);
            }
        }
    }

    public void web() {
        this.hbl = -1;
        this.wbr = -1;
        this.gnc = -1;
    }

    public boolean wrq(int syncmode) throws BitstreamException {
        int read = this.uz(this.rp, 0, 4);
        int headerstring = this.rp[0] << 24 & 0xFF000000 | this.rp[1] << 16 & 0xFF0000 | this.rp[2] << 8 & 0xFF00 | this.rp[3] << 0 & 0xFF;
        try {
            this.oly.unread(this.rp, 0, read);
        }
        catch (IOException iOException) {
            // empty catch block
        }
        boolean sync = false;
        switch (read) {
            case 0: {
                sync = true;
                break;
            }
            case 4: {
                sync = this.wch(headerstring, syncmode, this.yry);
            }
        }
        return sync;
    }

    public int xdh(int n) {
        return this.um(n);
    }

    public int ck(int n) {
        return this.um(n);
    }

    protected BitstreamException gqb(int errorcode) {
        return new BitstreamException(errorcode, null);
    }

    protected BitstreamException ku(int errorcode, Throwable throwable) {
        return new BitstreamException(errorcode, throwable);
    }

    int xry(byte syncmode) throws BitstreamException {
        boolean sync;
        int bytesRead = this.uz(this.rp, 0, 3);
        if (bytesRead != 3) {
            throw this.ku(260, null);
        }
        int headerstring = this.rp[0] << 16 & 0xFF0000 | this.rp[1] << 8 & 0xFF00 | this.rp[2] << 0 & 0xFF;
        do {
            headerstring <<= 8;
            if (this.uz(this.rp, 3, 1) == 1) continue;
            throw this.ku(260, null);
        } while (!(sync = this.wch(headerstring |= this.rp[3] & 0xFF, syncmode, this.yry)));
        return headerstring;
    }

    public boolean wch(int headerstring, int syncmode, int word) {
        boolean sync = false;
        if (syncmode == yv) {
            sync = (headerstring & 0xFFE00000) == -2097152;
        } else {
            boolean bl = (headerstring & 0xFFF80C00) == word && (headerstring & 0xC0) == 192 == this.bck ? true : (sync = false);
        }
        if (sync) {
            boolean bl = sync = (headerstring >>> 10 & 3) != 3;
        }
        if (sync) {
            boolean bl = sync = (headerstring >>> 17 & 3) != 0;
        }
        if (sync) {
            sync = (headerstring >>> 19 & 3) != 1;
        }
        return sync;
    }

    int lx(int bytesize) throws BitstreamException {
        int numread = 0;
        numread = this.gtc(this.fe, 0, bytesize);
        this.hbl = bytesize;
        this.wbr = -1;
        this.gnc = -1;
        return numread;
    }

    void mtb() throws BitstreamException {
        int b = 0;
        byte[] byteread = this.fe;
        int bytesize = this.hbl;
        for (int k = 0; k < bytesize; k += 4) {
            boolean convert = false;
            byte b0 = 0;
            byte b1 = 0;
            byte b2 = 0;
            byte b3 = 0;
            b0 = byteread[k];
            if (k + 1 < bytesize) {
                b1 = byteread[k + 1];
            }
            if (k + 2 < bytesize) {
                b2 = byteread[k + 2];
            }
            if (k + 3 < bytesize) {
                b3 = byteread[k + 3];
            }
            this.lrz[b++] = b0 << 24 & 0xFF000000 | b1 << 16 & 0xFF0000 | b2 << 8 & 0xFF00 | b3 & 0xFF;
        }
        this.wbr = 0;
        this.gnc = 0;
    }

    public int um(int number_of_bits) {
        int returnValue = 0;
        int sum = this.gnc + number_of_bits;
        if (this.wbr < 0) {
            this.wbr = 0;
        }
        if (sum <= 32) {
            returnValue = this.lrz[this.wbr] >>> 32 - sum & this.ybc[number_of_bits];
            if ((this.gnc += number_of_bits) == 32) {
                this.gnc = 0;
                ++this.wbr;
            }
            return returnValue;
        }
        int Right = this.lrz[this.wbr] & 0xFFFF;
        ++this.wbr;
        int Left = this.lrz[this.wbr] & 0xFFFF0000;
        returnValue = Right << 16 & 0xFFFF0000 | Left >>> 16 & 0xFFFF;
        returnValue >>>= 48 - sum;
        this.gnc = sum - 32;
        return returnValue &= this.ybc[number_of_bits];
    }

    void cw(int syncword0) {
        this.yry = syncword0 & 0xFFFFFF3F;
        this.bck = (syncword0 & 0xC0) == 192;
    }

    private int gtc(byte[] b, int offs, int len) throws BitstreamException {
        int nRead = 0;
        try {
            while (len > 0) {
                int bytesread = this.oly.read(b, offs, len);
                if (bytesread == -1) {
                    while (len-- > 0) {
                        b[offs++] = 0;
                    }
                    break;
                }
                nRead += bytesread;
                offs += bytesread;
                len -= bytesread;
            }
            return nRead;
        }
        catch (IOException ex) {
            throw this.ku(258, ex);
        }
    }

    private int uz(byte[] b, int offs, int len) throws BitstreamException {
        int totalBytesRead = 0;
        try {
            int bytesread;
            while (len > 0 && (bytesread = this.oly.read(b, offs, len)) != -1) {
                totalBytesRead += bytesread;
                offs += bytesread;
                len -= bytesread;
            }
            return totalBytesRead;
        }
        catch (IOException ex) {
            throw this.ku(258, ex);
        }
    }
}

