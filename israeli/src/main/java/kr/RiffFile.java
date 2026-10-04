/*
 * Decompiled with CFR 0.152.
 */
package kr;

import java.io.IOException;
import java.io.RandomAccessFile;
import kr.RiffChunkHeader;

public class RiffFile {
    public static final int yqv = 0;
    public static final int xmk = 1;
    public static final int pd = 2;
    public static final int kme = 3;
    public static final int was = 4;
    public static final int abb = 5;
    public static final int tdd = 6;
    public static final int fpa = 0;
    public static final int oga = 1;
    public static final int xcdl = 2;
    private RiffChunkHeader ylc = new RiffChunkHeader(this);
    protected int vuj = 0;
    protected RandomAccessFile klk = null;

    public RiffFile() {
        this.ylc.iqh = RiffFile.ls("RIFF");
        this.ylc.icw = 0;
    }

    public int va() {
        return this.vuj;
    }

    public int lr(String Filename, int NewMode) {
        int retcode = 0;
        if (this.vuj != 0) {
            retcode = this.xi();
        }
        if (retcode == 0) {
            switch (NewMode) {
                case 1: {
                    try {
                        this.klk = new RandomAccessFile(Filename, "rw");
                        try {
                            byte br7;
                            byte[] br = new byte[8];
                            br[0] = (byte)(this.ylc.iqh >>> 24 & 0xFF);
                            br[1] = (byte)(this.ylc.iqh >>> 16 & 0xFF);
                            br[2] = (byte)(this.ylc.iqh >>> 8 & 0xFF);
                            br[3] = (byte)(this.ylc.iqh & 0xFF);
                            byte br4 = (byte)(this.ylc.icw >>> 24 & 0xFF);
                            byte br5 = (byte)(this.ylc.icw >>> 16 & 0xFF);
                            byte br6 = (byte)(this.ylc.icw >>> 8 & 0xFF);
                            br[4] = br7 = (byte)(this.ylc.icw & 0xFF);
                            br[5] = br6;
                            br[6] = br5;
                            br[7] = br4;
                            this.klk.write(br, 0, 8);
                            this.vuj = 1;
                        }
                        catch (IOException ioe) {
                            this.klk.close();
                            this.vuj = 0;
                        }
                    }
                    catch (IOException ioe) {
                        this.vuj = 0;
                        retcode = 3;
                    }
                    break;
                }
                case 2: {
                    try {
                        this.klk = new RandomAccessFile(Filename, "r");
                        try {
                            byte[] br = new byte[8];
                            this.klk.read(br, 0, 8);
                            this.vuj = 2;
                            this.ylc.iqh = br[0] << 24 & 0xFF000000 | br[1] << 16 & 0xFF0000 | br[2] << 8 & 0xFF00 | br[3] & 0xFF;
                            this.ylc.icw = br[4] << 24 & 0xFF000000 | br[5] << 16 & 0xFF0000 | br[6] << 8 & 0xFF00 | br[7] & 0xFF;
                        }
                        catch (IOException ioe) {
                            this.klk.close();
                            this.vuj = 0;
                        }
                    }
                    catch (IOException ioe) {
                        this.vuj = 0;
                        retcode = 3;
                    }
                    break;
                }
                default: {
                    retcode = 4;
                }
            }
        }
        return retcode;
    }

    public int hvd(byte[] Data, int NumBytes) {
        if (this.vuj != 1) {
            return 4;
        }
        try {
            this.klk.write(Data, 0, NumBytes);
            this.vuj = 1;
        }
        catch (IOException ioe) {
            return 3;
        }
        this.ylc.icw += NumBytes;
        return 0;
    }

    public int dpk(short[] Data, int NumBytes) {
        byte[] theData = new byte[NumBytes];
        int yc = 0;
        for (int y = 0; y < NumBytes; y += 2) {
            theData[y] = (byte)(Data[yc] & 0xFF);
            theData[y + 1] = (byte)(Data[yc++] >>> 8 & 0xFF);
        }
        if (this.vuj != 1) {
            return 4;
        }
        try {
            this.klk.write(theData, 0, NumBytes);
            this.vuj = 1;
        }
        catch (IOException ioe) {
            return 3;
        }
        this.ylc.icw += NumBytes;
        return 0;
    }

    public int tur(RiffChunkHeader Triff_header, int NumBytes) {
        byte br7;
        byte[] br = new byte[8];
        br[0] = (byte)(Triff_header.iqh >>> 24 & 0xFF);
        br[1] = (byte)(Triff_header.iqh >>> 16 & 0xFF);
        br[2] = (byte)(Triff_header.iqh >>> 8 & 0xFF);
        br[3] = (byte)(Triff_header.iqh & 0xFF);
        byte br4 = (byte)(Triff_header.icw >>> 24 & 0xFF);
        byte br5 = (byte)(Triff_header.icw >>> 16 & 0xFF);
        byte br6 = (byte)(Triff_header.icw >>> 8 & 0xFF);
        br[4] = br7 = (byte)(Triff_header.icw & 0xFF);
        br[5] = br6;
        br[6] = br5;
        br[7] = br4;
        if (this.vuj != 1) {
            return 4;
        }
        try {
            this.klk.write(br, 0, NumBytes);
            this.vuj = 1;
        }
        catch (IOException ioe) {
            return 3;
        }
        this.ylc.icw += NumBytes;
        return 0;
    }

    public int lw(short Data, int NumBytes) {
        short theData = (short)(Data >>> 8 & 0xFF | Data << 8 & 0xFF00);
        if (this.vuj != 1) {
            return 4;
        }
        try {
            this.klk.writeShort(theData);
            this.vuj = 1;
        }
        catch (IOException ioe) {
            return 3;
        }
        this.ylc.icw += NumBytes;
        return 0;
    }

    public int gg(int Data, int NumBytes) {
        short theDataL = (short)(Data >>> 16 & 0xFFFF);
        short theDataR = (short)(Data & 0xFFFF);
        short theDataLI = (short)(theDataL >>> 8 & 0xFF | theDataL << 8 & 0xFF00);
        short theDataRI = (short)(theDataR >>> 8 & 0xFF | theDataR << 8 & 0xFF00);
        int theData = theDataRI << 16 & 0xFFFF0000 | theDataLI & 0xFFFF;
        if (this.vuj != 1) {
            return 4;
        }
        try {
            this.klk.writeInt(theData);
            this.vuj = 1;
        }
        catch (IOException ioe) {
            return 3;
        }
        this.ylc.icw += NumBytes;
        return 0;
    }

    public int quh(byte[] Data, int NumBytes) {
        int retcode = 0;
        try {
            this.klk.read(Data, 0, NumBytes);
        }
        catch (IOException ioe) {
            retcode = 3;
        }
        return retcode;
    }

    public int ncr(String Data, int NumBytes) {
        byte target = 0;
        int cnt = 0;
        try {
            while (NumBytes-- != 0) {
                target = this.klk.readByte();
                if (target == Data.charAt(cnt++)) continue;
                return 3;
            }
            return 0;
        }
        catch (IOException ioe) {
            return 3;
        }
    }

    public int xi() {
        int retcode = 0;
        switch (this.vuj) {
            case 1: {
                try {
                    this.klk.seek(0L);
                    try {
                        byte[] br = new byte[8];
                        br[0] = (byte)(this.ylc.iqh >>> 24 & 0xFF);
                        br[1] = (byte)(this.ylc.iqh >>> 16 & 0xFF);
                        br[2] = (byte)(this.ylc.iqh >>> 8 & 0xFF);
                        br[3] = (byte)(this.ylc.iqh & 0xFF);
                        br[7] = (byte)(this.ylc.icw >>> 24 & 0xFF);
                        br[6] = (byte)(this.ylc.icw >>> 16 & 0xFF);
                        br[5] = (byte)(this.ylc.icw >>> 8 & 0xFF);
                        br[4] = (byte)(this.ylc.icw & 0xFF);
                        this.klk.write(br, 0, 8);
                        this.klk.close();
                    }
                    catch (IOException ioe) {
                        retcode = 3;
                    }
                }
                catch (IOException ioe) {
                    retcode = 3;
                }
                break;
            }
            case 2: {
                try {
                    this.klk.close();
                    break;
                }
                catch (IOException ioe) {
                    retcode = 3;
                }
            }
        }
        this.klk = null;
        this.vuj = 0;
        return retcode;
    }

    public long hwo() {
        long position;
        try {
            position = this.klk.getFilePointer();
        }
        catch (IOException ioe) {
            position = -1L;
        }
        return position;
    }

    public int bm(long FileOffset, RiffChunkHeader Data, int NumBytes) {
        if (this.klk == null) {
            return 4;
        }
        try {
            this.klk.seek(FileOffset);
        }
        catch (IOException ioe) {
            return 3;
        }
        return this.tur(Data, NumBytes);
    }

    public int vlv(long FileOffset, byte[] Data, int NumBytes) {
        if (this.klk == null) {
            return 4;
        }
        try {
            this.klk.seek(FileOffset);
        }
        catch (IOException ioe) {
            return 3;
        }
        return this.hvd(Data, NumBytes);
    }

    protected int dmg(long offset) {
        int rc;
        try {
            this.klk.seek(offset);
            rc = 0;
        }
        catch (IOException ioe) {
            rc = 3;
        }
        return rc;
    }

    private String omr(int retcode) {
        switch (retcode) {
            case 0: {
                return "DDC_SUCCESS";
            }
            case 1: {
                return "DDC_FAILURE";
            }
            case 2: {
                return "DDC_OUT_OF_MEMORY";
            }
            case 3: {
                return "DDC_FILE_ERROR";
            }
            case 4: {
                return "DDC_INVALID_CALL";
            }
            case 5: {
                return "DDC_USER_ABORT";
            }
            case 6: {
                return "DDC_INVALID_FILE";
            }
        }
        return "Unknown Error";
    }

    public static int ls(String ChunkName) {
        byte[] p = new byte[]{32, 32, 32, 32};
        ChunkName.getBytes(0, 4, p, 0);
        return p[0] << 24 & 0xFF000000 | p[1] << 16 & 0xFF0000 | p[2] << 8 & 0xFF00 | p[3] & 0xFF;
    }
}

