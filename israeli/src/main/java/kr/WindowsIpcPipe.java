/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonParser
 */
package kr;

import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.function.Consumer;
import kr.IpcMessage;
import kr.IpcPipe;
import kr.ProxyFrame;

public class WindowsIpcPipe
extends IpcPipe {
    public RandomAccessFile ml;
    public Consumer ciy;

    public WindowsIpcPipe(String var1, Consumer var2) throws IOException {
        boolean var10002 = false;
        StringBuilder var10003 = new StringBuilder("rw");
        this.ml = new RandomAccessFile(var1, "rw");
        this.ciy = var2;
        Thread var3 = new Thread(this::run);
        boolean var10001 = false;
        StringBuilder var6 = new StringBuilder("Discord IPC - Read thread");
        var3.setName("Discord IPC - Read thread");
        var3.start();
    }

    @Override
    public void xyn(ByteBuffer var1) {
        int var3 = -245643032;
        var3 = 1935760019;
        block5: while (true) {
            switch (((var3 ^ 0x3B449C2) - 1163707503 ^ 0x2B7458F4) + 1497475728 + 1314043839 - 240289489) {
                default: {
                    try {
                        this.ml.write(var1.array());
                    }
                    catch (IOException var4) {
                        var4.printStackTrace();
                        return;
                    }
                    var3 = -1128719916;
                    continue block5;
                }
                case -335106351: 
            }
            break;
        }
    }

    public void run() {
        ByteBuffer var1 = ByteBuffer.allocate(4);
        try {
            while (true) {
                this.ryo(var1);
                ProxyFrame var2 = ProxyFrame.valueOf(Integer.reverseBytes(var1.getInt(0)));
                this.ryo(var1);
                int var3 = Integer.reverseBytes(var1.getInt(0));
                ByteBuffer var4 = ByteBuffer.allocate(var3);
                this.ryo(var4);
                String var5 = Charset.defaultCharset().decode(var4.rewind()).toString();
                this.ciy.accept(new IpcMessage(var2, JsonParser.parseString((String)var5).getAsJsonObject()));
            }
        }
        catch (Exception exception) {
            return;
        }
    }

    public void ryo(ByteBuffer var1) throws IOException {
        int var3 = 986398413;
        var1.rewind();
        block8: while (true) {
            var3 = -697113102;
            block9: while (true) {
                switch (((var3 - 1418395495 ^ 0xB4AC5DA) - 1132523193 - 1418094697 ^ 0xF14486B) - 1398689126) {
                    default: {
                        continue block8;
                    }
                    case -1437387042: {
                        if (this.ml.length() >= (long)var1.remaining()) break;
                        Thread.onSpinWait();
                        var3 = -1452743966;
                        continue block9;
                    }
                    case -303039904: {
                        if (!var1.hasRemaining()) {
                            var3 = -1977938972;
                            continue block9;
                        }
                        this.ml.getChannel().read(var1);
                        break;
                    }
                    case 1449717128: {
                        return;
                    }
                    case 1966946734: {
                        try {
                            Thread.sleep(100L);
                        }
                        catch (InterruptedException var4) {
                            var4.printStackTrace();
                            continue block8;
                        }
                        var3 = -293914285;
                        continue block9;
                    }
                }
                var3 = 1102488188;
            }
            break;
        }
    }

    @Override
    public void sws() {
        int var2 = 1084114957;
        var2 = 1382651165;
        block5: while (true) {
            switch ((var2 + 1661119230 - 1221392121 - 1650398864 ^ 0x44E52E6 ^ 0x3209183B) + 1555380167) {
                default: {
                    try {
                        this.ml.close();
                    }
                    catch (IOException var3) {
                        var3.printStackTrace();
                        return;
                    }
                    var2 = 812232037;
                    continue block5;
                }
                case 985413582: 
            }
            break;
        }
    }
}

