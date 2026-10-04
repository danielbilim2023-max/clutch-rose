/*
 * Decompiled with CFR 0.152.
 */
package kr;

import java.io.PrintWriter;
import kr.Header;
import kr.Obuffer;
import kr.ProgressListener;

public class PrintWriterProgressListener
implements ProgressListener {
    public static final int rm = 0;
    public static final int jyv = 1;
    public static final int tw = 2;
    public static final int fst = 7;
    public static final int xsk = 10;
    private PrintWriter gsb;
    private int dpq;

    public static PrintWriterProgressListener twz(int detail) {
        return new PrintWriterProgressListener(new PrintWriter(System.out, true), detail);
    }

    public PrintWriterProgressListener(PrintWriter writer, int detailLevel) {
        this.gsb = writer;
        this.dpq = detailLevel;
    }

    public boolean huu(int detail) {
        return this.dpq >= detail;
    }

    @Override
    public void converterUpdate(int updateID, int param1, int param2) {
        if (this.huu(2)) {
            switch (updateID) {
                case 2: {
                    if (param2 == 0) {
                        param2 = 1;
                    }
                    this.gsb.println();
                    this.gsb.println("Converted " + param2 + " frames in " + param1 + " ms (" + param1 / param2 + " ms per frame.)");
                }
            }
        }
    }

    @Override
    public void parsedFrame(int frameNo, Header header) {
        if (frameNo == 0 && this.huu(2)) {
            String headerString = header.toString();
            this.gsb.println("File is a " + headerString);
        } else if (this.huu(10)) {
            String headerString = header.toString();
            this.gsb.println("Prased frame " + frameNo + ": " + headerString);
        }
    }

    @Override
    public void readFrame(int frameNo, Header header) {
        if (frameNo == 0 && this.huu(2)) {
            String headerString = header.toString();
            this.gsb.println("File is a " + headerString);
        } else if (this.huu(10)) {
            String headerString = header.toString();
            this.gsb.println("Read frame " + frameNo + ": " + headerString);
        }
    }

    @Override
    public void decodedFrame(int frameNo, Header header, Obuffer o) {
        if (this.huu(10)) {
            String headerString = header.toString();
            this.gsb.println("Decoded frame " + frameNo + ": " + headerString);
            this.gsb.println("Output: " + String.valueOf(o));
        } else if (this.huu(2)) {
            if (frameNo == 0) {
                this.gsb.print("Converting.");
                this.gsb.flush();
            }
            if (frameNo % 10 == 0) {
                this.gsb.print('.');
                this.gsb.flush();
            }
        }
    }

    @Override
    public boolean converterException(Throwable t2) {
        if (this.dpq > 0) {
            t2.printStackTrace(this.gsb);
            this.gsb.flush();
        }
        return false;
    }
}

