/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package kr;

import com.google.gson.JsonObject;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.UUID;
import java.util.function.Consumer;
import kr.ProxyFrame;
import kr.UnixIpcPipe;
import kr.WindowsIpcPipe;

public abstract class IpcPipe {
    public static String[] ej;

    public static IpcPipe csy(Consumer var0) {
        int var11 = -1870987775;
        boolean var10000 = false;
        StringBuilder var10001 = new StringBuilder("os.name");
        String var1 = System.getProperty("os.name").toLowerCase();
        boolean var28 = false;
        StringBuilder var39 = new StringBuilder("win");
        if (var1.contains("win")) {
            int var17 = 0;
            block15: while (true) {
                var11 = 1421147628;
                while (true) {
                    switch (((var11 - 1787975767 ^ 0x588FB7F) - 141563367 ^ 0xB2223DF) - 1153119138 + 1678097293) {
                        case -1317333535: {
                            return null;
                        }
                        case 163122684: {
                            int var7 = var17++;
                            StringBuilder var26 = new StringBuilder();
                            boolean var34 = false;
                            var39 = new StringBuilder("\\\\?\\pipe\\discord-ipc-");
                            try {
                                return new WindowsIpcPipe(var26.append("\\\\?\\pipe\\discord-ipc-").append(var7).toString(), var0);
                            }
                            catch (IOException var13) {
                                continue block15;
                            }
                        }
                    }
                    if (var17 < 10) {
                        var11 = 1455855905;
                        continue;
                    }
                    var11 = 245143494;
                }
                break;
            }
        }
        String var2 = null;
        String[] var3 = ej;
        int var4 = var3.length;
        int var5 = 0;
        block17: while (true) {
            var11 = 1392548595;
            block18: while (true) {
                switch ((var11 ^ 0x2EFC2F94 ^ 0x4CF7940 ^ 0x22248F6) - 147151590 + 2095566773 - 1116290240) {
                    case -1398096672: {
                        String var6;
                        if (var5 < var4 && (var2 = System.getenv(var6 = var3[var5])) == null) {
                            ++var5;
                            continue block17;
                        }
                        var11 = -1868779878;
                        continue block18;
                    }
                    default: {
                        String var8 = var2;
                        StringBuilder var25 = new StringBuilder().append(var8);
                        boolean var32 = false;
                        var39 = new StringBuilder("/discord-ipc-");
                        var2 = var25.append("/discord-ipc-").toString();
                        int var18 = 0;
                        while (true) {
                            var11 = 1382132984;
                            block20: while (true) {
                                switch (var11 - 513025806 - 219299183 - 1642393213 ^ 0x3601BF73 ^ 0x5A656E38 ^ 0xEA22E4B) {
                                    case -1508858114: {
                                        if (var18 >= 10) {
                                            return null;
                                        }
                                        var11 = 141923008;
                                        continue block20;
                                    }
                                }
                                break;
                            }
                            try {
                                int var10 = var18;
                                String var9 = var2;
                                return new UnixIpcPipe(var9 + var10, var0);
                            }
                            catch (IOException var15) {
                                ++var18;
                                continue;
                            }
                            break;
                        }
                    }
                    case -366548793: 
                }
                if (var2 == null) {
                    var10000 = false;
                    var10001 = new StringBuilder("/tmp");
                    var2 = "/tmp";
                }
                var11 = -1437697876;
            }
            break;
        }
    }

    public void ut(ProxyFrame var1, JsonObject var2) {
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("nonce");
        var2.addProperty("nonce", UUID.randomUUID().toString());
        byte[] var3 = var2.toString().getBytes();
        ByteBuffer var4 = ByteBuffer.allocate(var3.length + 8);
        var4.putInt(Integer.reverseBytes(var1.ordinal()));
        var4.putInt(Integer.reverseBytes(var3.length));
        var4.put(var3);
        var4.rewind();
        this.xyn(var4);
    }

    public abstract void xyn(ByteBuffer var1);

    public abstract void sws();

    /*
     * Unable to fully structure code
     */
    static {
        var0 = -1951345316;
        var10001 = var10000 = new String[4];
        var10002 = 0;
        var10003 = 0;
        var10004 = new StringBuilder("\u0152\u014e\u0141\u0129\u015c\u015f\u0158\u015e\u0143\u0147\u014f\u0129\u014e\u0143\u015c");
        block10: while (true) {
            var0 = -1142765583;
            while (true) {
                block15: {
                    block13: {
                        block14: {
                            switch ((var0 + 857120498 - 700333995 ^ 339609268 ^ 961748425) + 163556521 - 491056580) {
                                case -724501718: {
                                    var3 = var10004;
                                    if (var10003 < 15) {
                                        var23 = (var10004.charAt(var10003) ^ 143 ^ 231) - 147 - 79;
                                        var24 = (char)((var23 & 65535) >> 0 | var23 << 16);
                                        var10004.setCharAt(var10003, (char)((var23 & 65535) >> 0 | var23 << 16));
                                        ++var10003;
                                        continue block10;
                                    }
                                    var0 = 2083167417;
                                    break;
                                }
                                case 43823370: {
                                    var3 = var10004;
                                    if (var10003 >= 4) ** GOTO lbl28
                                    var19 = var10004.charAt(var10003) - 11 - 217 + 85;
                                    var20 = (char)(((var19 & 63488) >> 11 | var19 << 5) - 7);
                                    var10004.setCharAt(var10003, (char)(((var19 & 63488) >> 11 | var19 << 5) - 7));
                                    ++var10003;
                                    break block13;
lbl28:
                                    // 1 sources

                                    var0 = -28017999;
                                    break;
                                }
                                case 198063210: {
                                    var3 = var10004;
                                    if (var10003 >= 3) ** GOTO lbl41
                                    var14 = var10004.charAt(var10003) ^ 86 ^ 145;
                                    var34 = (var14 & 0) >> 16;
                                    var15 = ((var14 & 0) >> 16 | var14 << 0) - 114;
                                    var35 = (((var14 & 0) >> 16 | var14 << 0) - 114 & 65535) >> 0;
                                    var16 = (char)(((var34 | var14 << 0) - 114 & 65535) >> 0 | ((var14 & 0) >> 16 | var14 << 0) - 114 << 16);
                                    var10004.setCharAt(var10003, (char)(var35 | var15 << 16));
                                    ++var10003;
                                    break block14;
lbl41:
                                    // 1 sources

                                    var0 = 989875523;
                                    break;
                                }
                                default: {
                                    var3 = var10004;
                                    if (var10003 >= 6) ** GOTO lbl51
                                    var8 = var10004.charAt(var10003);
                                    var11 = (char)(((((((var8 & 65408) >> 7 | var8 << 9) ^ 136 ^ 168) & 65472) >> 6 | (((var8 & 65408) >> 7 | var8 << 9) ^ 136 ^ 168) << 10) & 65534) >> 1 | (((((var8 & 65408) >> 7 | var8 << 9) ^ 136 ^ 168) & 65472) >> 6 | (((var8 & 65408) >> 7 | var8 << 9) ^ 136 ^ 168) << 10) << 15);
                                    var10004.setCharAt(var10003, (char)(((((((var8 & 65408) >> 7 | var8 << 9) ^ 136 ^ 168) & 65472) >> 6 | (((var8 & 65408) >> 7 | var8 << 9) ^ 136 ^ 168) << 10) & 65534) >> 1 | (((((var8 & 65408) >> 7 | var8 << 9) ^ 136 ^ 168) & 65472) >> 6 | (((var8 & 65408) >> 7 | var8 << 9) ^ 136 ^ 168) << 10) << 15));
                                    ++var10003;
                                    break block15;
lbl51:
                                    // 1 sources

                                    var0 = -253769081;
                                }
                            }
                            switch (((var0 - 932997510 ^ 936505586) + 1442746034 ^ 1394374299) + 854493373 ^ 790321125) {
                                case -983529186: {
                                    var10001[var10002] = var3.toString();
                                    var10001 = var10000;
                                    var10002 = 2;
                                    var10003 = 0;
                                    var10004 = new StringBuilder("\u0001x\u0005");
                                    break;
                                }
                                case -500434368: {
                                    var10001[var10002] = var3.toString();
                                    var10001 = var10000;
                                    var10002 = 1;
                                    var10003 = 0;
                                    var10004 = new StringBuilder("\u1015\u5013\u1014\u1011\u5012\u9014");
                                    break block15;
                                }
                                default: {
                                    var10001[var10002] = var3.toString();
                                    var10001 = var10000;
                                    var10002 = 3;
                                    var10003 = 0;
                                    var10004 = new StringBuilder("\ud891\u6091\ua091\ub891");
                                    break block13;
                                }
                                case 1752815912: {
                                    var10001[var10002] = var3.toString();
                                    IpcPipe.ej = var10000;
                                    break block10;
                                }
                            }
                        }
                        var0 = 686165937;
                        continue;
                    }
                    var0 = 838109713;
                    continue;
                }
                var0 = -1297449674;
            }
            break;
        }
    }
}

