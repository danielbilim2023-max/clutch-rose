/*
 * Decompiled with CFR 0.152.
 */
package kr;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import kr.AdvancedPlayer;
import kr.JavaLayerException;
import kr.PlaybackAdapter;
import kr.VerbosePlaybackListener;

public class Jlap {
    public static void main(String[] args) {
        Jlap test = new Jlap();
        if (args.length != 1) {
            test.nfb();
            System.exit(0);
        } else {
            try {
                test.pvu(args[0]);
            }
            catch (Exception ex) {
                System.err.println(ex.getMessage());
                System.exit(0);
            }
        }
    }

    public void pvu(String filename) throws JavaLayerException, IOException {
        VerbosePlaybackListener lst = new VerbosePlaybackListener(this);
        Jlap.nnk(new File(filename), lst);
    }

    public void nfb() {
        System.out.println("Usage: jla <filename>");
        System.out.println("");
        System.out.println(" e.g. : java javazoom.jl.player.advanced.jlap localfile.mp3");
    }

    public static AdvancedPlayer nnk(File mp3, PlaybackAdapter listener) throws IOException, JavaLayerException {
        return Jlap.hxx(mp3, 0, Integer.MAX_VALUE, listener);
    }

    public static AdvancedPlayer hxx(File mp3, int start, int end, PlaybackAdapter listener) throws IOException, JavaLayerException {
        return Jlap.cr(new BufferedInputStream(new FileInputStream(mp3)), start, end, listener);
    }

    public static AdvancedPlayer cr(InputStream is, final int start, final int end, PlaybackAdapter listener) throws JavaLayerException {
        final AdvancedPlayer player = new AdvancedPlayer(is);
        player.ibm(listener);
        new Thread(){

            @Override
            public void run() {
                try {
                    player.mmu(start, end);
                }
                catch (Exception e) {
                    throw new RuntimeException(e.getMessage());
                }
            }
        }.start();
        return player;
    }
}

