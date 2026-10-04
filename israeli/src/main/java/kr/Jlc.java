/*
 * Decompiled with CFR 0.152.
 */
package kr;

import java.io.PrintWriter;
import kr.Converter;
import kr.JavaLayerException;
import kr.JlcArgs;
import kr.PrintWriterProgressListener;

public class Jlc {
    public static void main(String[] args) {
        long start = System.currentTimeMillis();
        int argc = args.length + 1;
        String[] argv = new String[argc];
        argv[0] = "jlc";
        for (int i = 0; i < args.length; ++i) {
            argv[i + 1] = args[i];
        }
        JlcArgs ma = new JlcArgs();
        if (!ma.zdd(argv)) {
            System.exit(1);
        }
        Converter conv = new Converter();
        int detail = ma.hew ? ma.hri : 0;
        PrintWriterProgressListener listener = new PrintWriterProgressListener(new PrintWriter(System.out, true), detail);
        try {
            conv.hig(ma.uwe, ma.vw, listener);
        }
        catch (JavaLayerException ex) {
            System.err.println("Convertion failure: " + String.valueOf(ex));
        }
        System.exit(0);
    }
}

