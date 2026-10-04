/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonParser
 */
package kr;

import com.google.gson.JsonParser;
import java.io.IOException;
import java.net.UnixDomainSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.Selector;
import java.nio.channels.SocketChannel;
import java.nio.charset.Charset;
import java.util.function.Consumer;
import kr.IpcMessage;
import kr.IpcPipe;
import kr.PacketField;
import kr.ProxyFrame;

public class UnixIpcPipe
extends IpcPipe {
    public Selector wol = Selector.open();
    public SocketChannel qun;
    public Consumer ciy;

    public UnixIpcPipe(String var1, Consumer var2) throws IOException {
        this.qun = SocketChannel.open(UnixDomainSocketAddress.of(var1));
        this.ciy = var2;
        this.qun.configureBlocking(false);
        this.qun.register(this.wol, 1);
        Thread var3 = new Thread(this::run);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Discord IPC - Read thread");
        var3.setName("Discord IPC - Read thread");
        var3.start();
    }

    public void run() {
        int var6 = 2011676158;
        PacketField var1 = PacketField.zlh;
        ByteBuffer var2 = ByteBuffer.allocate(4);
        ByteBuffer var3 = null;
        ProxyFrame var4 = null;
        block32: while (true) {
            try {
                var6 = 834693529;
            }
            catch (Exception var11) {
                return;
            }
            block33: while (true) {
                switch ((var6 - 1473826881 - 748359127 ^ 0x1068F27F ^ 0x144D6EDA) - 556778983 + 558114812) {
                    case -1503406914: {
                        try {
                            this.qun.read(var2);
                            if (var2.hasRemaining()) break;
                            var6 = 2139966110;
                            continue block33;
                        }
                        catch (Exception var15) {
                            return;
                        }
                    }
                    case -1451394759: {
                        try {
                            this.wol.select();
                            switch ((var1.ordinal() - 1496151179 + 262915924 + 1867760040 ^ 0x2A47085F) + 1728506686 ^ 0x7E3D5BF6) {
                                case 144792730: {
                                    var6 = 652135460;
                                    continue block33;
                                }
                                case 144792732: {
                                    var6 = -842037519;
                                    continue block33;
                                }
                                case 144792733: {
                                    var6 = 1069816689;
                                    continue block33;
                                }
                            }
                            break;
                        }
                        catch (Exception var14) {
                            return;
                        }
                    }
                    case -1271683982: {
                        continue block32;
                    }
                    case -1081474031: {
                        try {
                            this.qun.read(var2);
                            if (var2.hasRemaining()) break;
                            var6 = -114158510;
                            continue block33;
                        }
                        catch (Exception var13) {
                            return;
                        }
                    }
                    case -11447752: {
                        try {
                            var4 = ProxyFrame.valueOf(Integer.reverseBytes(var2.getInt(0)));
                            var1 = PacketField.mki;
                            var2.rewind();
                            break;
                        }
                        catch (Exception var9) {
                            return;
                        }
                    }
                    case 1301452433: {
                        try {
                            this.qun.read(var3);
                            if (var3.hasRemaining()) break;
                            var6 = -685342641;
                            continue block33;
                        }
                        catch (Exception var12) {
                            return;
                        }
                    }
                    default: {
                        try {
                            String var5 = Charset.defaultCharset().decode(var3.rewind()).toString();
                            this.ciy.accept(new IpcMessage(var4, JsonParser.parseString((String)var5).getAsJsonObject()));
                            var3 = null;
                            var1 = PacketField.zlh;
                            break;
                        }
                        catch (Exception var10) {
                            return;
                        }
                    }
                    case 1890585780: {
                        try {
                            var3 = ByteBuffer.allocate(Integer.reverseBytes(var2.getInt(0)));
                            var1 = PacketField.uiyc;
                            var2.rewind();
                            break;
                        }
                        catch (Exception var7) {
                            return;
                        }
                    }
                }
                try {
                    var6 = 883866896;
                }
                catch (Exception var8) {
                    return;
                }
            }
            break;
        }
    }

    @Override
    public void xyn(ByteBuffer var1) {
        int var3 = 1159990723;
        var3 = -332349083;
        while (true) {
            switch ((var3 - 1916097600 ^ 0x423ABC37) - 803902486 + 1479789383 ^ 0xD69F15C ^ 0x699BEE30) {
                case -605770288: {
                    return;
                }
            }
            try {
                this.qun.write(var1);
            }
            catch (IOException var4) {
                var4.printStackTrace();
                return;
            }
            var3 = 1194138620;
        }
    }

    @Override
    public void sws() {
        int var2 = 1967378928;
        var2 = -187827338;
        while (true) {
            switch ((var2 - 589144730 + 10336955 ^ 0x545CA660) - 143924249 + 703819812 - 1849774252) {
                default: {
                    return;
                }
                case 959494486: 
            }
            try {
                this.wol.close();
                this.qun.close();
            }
            catch (IOException var3) {
                var3.printStackTrace();
                return;
            }
            var2 = 1180808266;
        }
    }
}

