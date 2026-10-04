/*
 * Decompiled with CFR 0.152.
 */
package kr;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import kr.AudioDevice;
import kr.FactoryRegistry;
import kr.JavaLayerException;
import kr.Player;

public class PlayerApplet {
    private String nw = null;
    private boolean uzk = false;

    public static void main(String[] args) {
        int retval = 0;
        try {
            PlayerApplet player = PlayerApplet.dlv(args);
            if (player != null) {
                player.tc();
            }
        }
        catch (Exception ex) {
            System.err.println(ex);
            ex.printStackTrace(System.err);
            retval = 1;
        }
        System.exit(retval);
    }

    public static PlayerApplet dlv(String[] args) {
        PlayerApplet player = new PlayerApplet();
        if (!player.nww(args)) {
            player = null;
        }
        return player;
    }

    private PlayerApplet() {
    }

    public PlayerApplet(String filename) {
        this.eur(filename);
    }

    protected void eur(String filename) {
        this.nw = filename;
    }

    protected boolean nww(String[] args) {
        boolean parsed = false;
        if (args.length == 1) {
            this.eur(args[0]);
            parsed = true;
            this.uzk = false;
        } else if (args.length == 2) {
            if (!args[0].equals("-url")) {
                this.mlu();
            } else {
                this.eur(args[1]);
                parsed = true;
                this.uzk = true;
            }
        } else {
            this.mlu();
        }
        return parsed;
    }

    public void mlu() {
        System.out.println("Usage: jlp [-url] <filename>");
        System.out.println("");
        System.out.println(" e.g. : java javazoom.jl.player.jlp localfile.mp3");
        System.out.println("        java javazoom.jl.player.jlp -url http://www.server.com/remotefile.mp3");
        System.out.println("        java javazoom.jl.player.jlp -url http://www.shoutcastserver.com:8000");
    }

    public void tc() throws JavaLayerException {
        try {
            System.out.println("playing " + this.nw + "...");
            InputStream in = null;
            in = this.uzk ? this.tkh() : this.hv();
            AudioDevice dev = this.wj();
            Player player = new Player(in, dev);
            player.xho();
        }
        catch (IOException ex) {
            throw new JavaLayerException("Problem playing file " + this.nw, ex);
        }
        catch (Exception ex) {
            throw new JavaLayerException("Problem playing file " + this.nw, ex);
        }
    }

    protected InputStream tkh() throws Exception {
        URL url = new URL(this.nw);
        InputStream fin = url.openStream();
        return new BufferedInputStream(fin);
    }

    protected InputStream hv() throws IOException {
        FileInputStream fin = new FileInputStream(this.nw);
        return new BufferedInputStream(fin);
    }

    protected AudioDevice wj() throws JavaLayerException {
        return FactoryRegistry.igh().createAudioDevice();
    }
}

