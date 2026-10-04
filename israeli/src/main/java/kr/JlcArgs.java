/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.Crc16;

public class JlcArgs {
    public int nob = 0;
    public int tdh;
    public boolean xca = false;
    public float vsi = 32768.0f;
    public String vw;
    public String uwe;
    public boolean hew = false;
    public int hri = 3;

    public boolean zdd(String[] argv) {
        this.uwe = null;
        Crc16[] crc = new Crc16[1];
        int argc = argv.length;
        this.hew = false;
        this.tdh = 0;
        this.vw = "";
        if (argc >= 2 && !argv[1].equals("-h")) {
            for (int i = 1; i < argc; ++i) {
                if (argv[i].charAt(0) == '-') {
                    if (argv[i].startsWith("-v")) {
                        this.hew = true;
                        if (argv[i].length() > 2) {
                            try {
                                String level = argv[i].substring(2);
                                this.hri = Integer.parseInt(level);
                            }
                            catch (NumberFormatException ex) {
                                System.err.println("Invalid verbose level. Using default.");
                            }
                        }
                        System.out.println("Verbose Activated (level " + this.hri + ")");
                        continue;
                    }
                    if (!argv[i].equals("-p")) {
                        return this.uhv();
                    }
                    if (++i == argc) {
                        System.out.println("Please specify an output filename after the -p option!");
                        System.exit(1);
                    }
                    this.vw = argv[i];
                    continue;
                }
                this.uwe = argv[i];
                System.out.println("FileName = " + argv[i]);
                if (this.uwe != null) continue;
                return this.uhv();
            }
            return this.uwe == null ? this.uhv() : true;
        }
        return this.uhv();
    }

    public boolean uhv() {
        System.out.println("JavaLayer Converter :");
        System.out.println("  -v[x]         verbose mode. ");
        System.out.println("                default = 2");
        System.out.println("  -p name    output as a PCM wave file");
        System.out.println("");
        System.out.println("  More info on http://www.javazoom.net");
        return false;
    }
}

