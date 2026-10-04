/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  net.minecraft.class_1011
 *  net.minecraft.class_1043
 *  net.minecraft.class_1044
 *  net.minecraft.class_10799
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_1935
 *  net.minecraft.class_2960
 *  net.minecraft.class_327
 *  net.minecraft.class_332
 */
package kr;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.imageio.ImageIO;
import kr.BlurTexture;
import kr.BoundsSetting;
import kr.DrawHelper;
import kr.EventHandler;
import kr.FontBaker;
import kr.HudRegistry;
import kr.HudRenderEvent;
import kr.KryptonColor;
import kr.Module;
import kr.ModuleCategory;
import kr.RenderState;
import kr.WorldTickEvent;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_1044;
import net.minecraft.class_10799;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1935;
import net.minecraft.class_2960;
import net.minecraft.class_327;
import net.minecraft.class_332;

public class SpotifyHud
extends Module {
    public BoundsSetting xf;
    public volatile String dw;
    public volatile String zqe;
    public volatile int vb;
    public volatile boolean pdz;
    public volatile long an;
    public long wf;
    public String zd;
    public long ra;
    public AtomicBoolean wq;
    public static long rr;
    public volatile class_2960 be;
    public int yw;
    public static long cqx;
    public static String ef;
    public static int ri;
    public static int cj;
    public static int tc;
    public static int bg;
    public static int to;
    public static KryptonColor er;
    public static KryptonColor uq;
    public static KryptonColor fy;
    public static class_1799 il;
    public HttpClient qu;

    private static <T extends Throwable> void sneakyThrow(Throwable t2) throws T {
        throw t2;
    }

    public SpotifyHud() {
        super("", "", -1, ModuleCategory.RENDER);
        int var10001;
        StringBuilder var6 = null;
        StringBuilder var10002 = new StringBuilder("\ufed4\ufef1\ufef0\ufef5\ufeea\ufee7\ufefa\ufec9\ufed6\ufec5");
        for (var10001 = 0; var10001 < 10; ++var10001) {
            int var18 = var10002.charAt(var10001) + 172;
            char var21 = (char)(((((((var18 & 0xFFF8) >> 3 | var18 << 13) & 0xFFF0) >> 4 | ((var18 & 0xFFF8) >> 3 | var18 << 13) << 12) & 0xFE00) >> 9 | ((((var18 & 0xFFF8) >> 3 | var18 << 13) & 0xFFF0) >> 4 | ((var18 & 0xFFF8) >> 3 | var18 << 13) << 12) << 7) + 211);
            var10002.setCharAt(var10001, (char)(((((((var18 & 0xFFF8) >> 3 | var18 << 13) & 0xFFF0) >> 4 | ((var18 & 0xFFF8) >> 3 | var18 << 13) << 12) & 0xFE00) >> 9 | ((((var18 & 0xFFF8) >> 3 | var18 << 13) & 0xFFF0) >> 4 | ((var18 & 0xFFF8) >> 3 | var18 << 13) << 12) << 7) + 211));
        }
        String var3 = var10002.toString();
        StringBuilder var23 = new StringBuilder("\u2670\u5070\u5e70\u6e70\u6670\uc06f\u4670\u6a70\u6470\u6470\u4a70\u5c70\u6870\uc06f\u2670\u6070\u5e70\u6870\u5270\u4c70\u7270\uc06f\u6870\u6470\u4270\u4670\u5670\uc06f\u5e70\u5c70\uc06f\u6670\u4670\u6470\u4a70\u4a70\u5c70");
        for (int var9 = 0; var9 < 37; ++var9) {
            char var37 = var23.charAt(var9);
            char var40 = (char)((((((var37 & 0xC000) >> 14 | var37 << 2) & 0xFFFE) >> 1 | ((var37 & 0xC000) >> 14 | var37 << 2) << 15) - 192 - 31 & 0xFC00) >> 10 | ((((var37 & 0xC000) >> 14 | var37 << 2) & 0xFFFE) >> 1 | ((var37 & 0xC000) >> 14 | var37 << 2) << 15) - 192 - 31 << 6);
            var23.setCharAt(var9, (char)((((((var37 & 0xC000) >> 14 | var37 << 2) & 0xFFFE) >> 1 | ((var37 & 0xC000) >> 14 | var37 << 2) << 15) - 192 - 31 & 0xFC00) >> 10 | ((((var37 & 0xC000) >> 14 | var37 << 2) & 0xFFFE) >> 1 | ((var37 & 0xC000) >> 14 | var37 << 2) << 15) - 192 - 31 << 6));
        }
        this.name = var3;
        this.description = var23.toString();
        var10002 = new StringBuilder("3\uf030\u3031\u9030\u4031\u9030\uf030\ue030");
        for (var10001 = 0; var10001 < 8; ++var10001) {
            char var26 = var10002.charAt(var10001);
            int var53 = (var26 & 0xFFFF) >> 0;
            int var27 = ((var26 & 0xFFFF) >> 0 | var26 << 16) ^ 0x36;
            int var54 = ((((var26 & 0xFFFF) >> 0 | var26 << 16) ^ 0x36) & 0xFFE0) >> 5;
            int var28 = (((var53 | var26 << 16) ^ 0x36) & 0xFFE0) >> 5 | (((var26 & 0xFFFF) >> 0 | var26 << 16) ^ 0x36) << 11;
            var53 = ((var54 | var27 << 11) & 0xF000) >> 12;
            int var29 = ((var54 | var27 << 11) & 0xF000) >> 12 | var28 << 4;
            int var56 = ((((var54 | var27 << 11) & 0xF000) >> 12 | var28 << 4) & 0xF800) >> 11;
            char var30 = (char)(((var53 | var28 << 4) & 0xF800) >> 11 | (((var54 | var27 << 11) & 0xF000) >> 12 | var28 << 4) << 5);
            var10002.setCharAt(var10001, (char)(var56 | var29 << 5));
        }
        this.xf = new BoundsSetting(var10002.toString());
        this.dw = "";
        this.zqe = "";
        this.vb = 0;
        this.pdz = false;
        this.an = 0L;
        this.wf = 0L;
        this.zd = "";
        this.ra = 0L;
        this.wq = new AtomicBoolean(false);
        this.be = null;
        this.yw = 0;
        this.qu = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5L)).build();
        this.addSettings(this.xf);
        var6 = new StringBuilder("\u0140\u011a\u0118\u0182\u012c\u0126\u018c");
        for (int var10000 = 0; var10000 < 7; ++var10000) {
            int var14 = var6.charAt(var10000) - 16 ^ 0xB0;
            int var46 = (var14 & 0xFFF8) >> 3;
            int var15 = (var14 & 0xFFF8) >> 3 | var14 << 13;
            int var47 = (((var14 & 0xFFF8) >> 3 | var14 << 13) & 0xC000) >> 14;
            char var16 = (char)((((var46 | var14 << 13) & 0xC000) >> 14 | ((var14 & 0xFFF8) >> 3 | var14 << 13) << 2) - 109);
            var6.setCharAt(var10000, (char)((var47 | var15 << 2) - 109));
        }
        HudRegistry.jkv(var6.toString(), (var1, var2) -> this.xf.rpo((int)var1, (int)var2));
    }

    @Override
    public void onEnable() {
        this.onEnable();
        this.wf = 0L;
        this.ra = 0L;
        this.pdz = false;
        this.zd = "";
        this.be = null;
    }

    @Override
    public void onDisable() {
        this.onDisable();
        this.pdz = false;
        this.dw = "";
        this.zqe = "";
    }

    @EventHandler
    public void gd(WorldTickEvent var1) {
        int var4 = -1128546768;
        if (this.mc.field_1687 != null) {
            long var2 = System.currentTimeMillis();
            if (var2 - this.wf >= 2500L) {
                this.wf = var2;
                CompletableFuture.runAsync(this::jo);
            }
            var4 = -1697585530;
            block3: while (true) {
                switch (var4 - 40407192 - 345967082 + 1045933376 - 1147325037 + 1289319679 - 187174912) {
                    default: {
                        if (this.pdz && var2 - this.ra >= 5000L && this.wq.compareAndSet(false, true)) {
                            this.ra = var2;
                            CompletableFuture.runAsync(() -> {
                                Throwable var10000;
                                block11: {
                                    int var2x = 728762313;
                                    try {
                                        var2x = -721757693;
                                    }
                                    catch (Throwable var14) {
                                        var10000 = var14;
                                        boolean var10001 = false;
                                        break block11;
                                    }
                                    block10: while (true) {
                                        switch ((var2x - 1618960456 - 1189799869 - 1409925495 ^ 0x1F16E861) + 98735361 ^ 0x69961DCC) {
                                            case -1584611563: {
                                                return;
                                            }
                                            default: {
                                                try {
                                                    this.mm();
                                                }
                                                catch (Throwable var13) {
                                                    var10000 = var13;
                                                    boolean var17 = false;
                                                    break block10;
                                                }
                                                var2x = -1037884963;
                                                continue block10;
                                            }
                                            case -1240819507: {
                                                try {
                                                    this.wq.set(false);
                                                }
                                                catch (Throwable var12) {
                                                    var10000 = var12;
                                                    boolean var16 = false;
                                                    break block10;
                                                }
                                                var2x = -660410571;
                                                continue block10;
                                            }
                                        }
                                        break;
                                    }
                                }
                                Throwable var1x = var10000;
                                this.wq.set(false);
                                SpotifyHud.sneakyThrow(var1x);
                            });
                        }
                        var4 = 1125763003;
                        continue block3;
                    }
                    case 1740141835: 
                }
                break;
            }
            return;
        }
    }

    public void jo() {
        StringBuilder r0 = null;
        int i = 0;
        StringBuilder r2 = null;
        StringBuilder r1 = null;
        int i2 = 0;
        try {
            ProcessBuilder processBuilder;
            String strJNT;
            int r3 = 0;
            StringBuilder r4 = new StringBuilder("\udc54\ue454\u5a54\uda54\uc054\ud854\uc854");
            while (true) {
                int r5 = r3;
                r0 = r4;
                if (r5 >= 7) break;
                int iJNT = r0.charAt(r5) + 232 + 225 - 203 + 174;
                char c = (char)((iJNT & 0xFE00) >> 9 | iJNT << 7);
                r0.setCharAt(r5, c);
                r3 = c + '\u0001';
            }
            String str = strJNT = System.getProperty(r0.toString(), "").toLowerCase();
            int i3 = 0;
            StringBuilder r6 = new StringBuilder("\u08ad\uf0ac\uf4ac");
            int i4 = 1656586674;
            StringBuilder r7 = r6;
            block23: while (true) {
                switch ((i4 ^ 0x5AA3C5C0) + 654137656 - 1467077197 - 1273958660 + 1977457881 ^ 0x2CE7A586) {
                    default: {
                        int r8 = i3;
                        StringBuilder r9 = r7;
                        if (r8 >= 3) {
                            i = -1360333009;
                            r1 = r9;
                            break block23;
                        }
                        int iJNT2 = r9.charAt(r8) - 172;
                        int i5 = ((iJNT2 & 0xFE00) >> 9 | iJNT2 << 7) - 112;
                        char c2 = (char)(((i5 & 0) >> 16 | i5 << 0) + 89);
                        i3 = c2 + '\u0001';
                        r9.setCharAt(r8, c2);
                        break;
                    }
                    case 1588692862: {
                        int r10 = i3;
                        StringBuilder r11 = r7;
                        if (r10 >= 6) {
                            i = -2030045302;
                            r1 = r11;
                            break block23;
                        }
                        char cJNT = r11.charAt(r10);
                        int i6 = ((cJNT & 0xFFF8) >> 3 | cJNT << 13) ^ 0x78;
                        char c3 = (char)(((i6 & 0) >> 16 | i6 << 0) + 163 + 244);
                        i3 = c3 + '\u0001';
                        r11.setCharAt(r10, c3);
                        i4 = 578803192;
                    }
                }
                switch ((i + 352780924 - 919725132 - 735106710 ^ 0x4852152B) - 480929234 - 1366769154) {
                    case -1157920754: {
                        if (str.contains(r1.toString())) continue block23;
                        str = strJNT;
                        i3 = 0;
                        r2 = new StringBuilder("\uf5af\uf597\uf51f\uf4c7\uf557\uf57f");
                        i4 = 578803192;
                        continue block23;
                    }
                }
                i2 = !str.contains(r1.toString()) ? 2014705878 : -1235783798;
            }
            if (switch ((i2 + 117248578 ^ 0x2C199213) + 1734585515 + 1393022212 ^ 0xB004315 ^ 0x3A55CEA6) {
                case 1008965385 -> false;
                default -> true;
            }) {
                StringBuilder r20;
                StringBuilder r17;
                StringBuilder r14;
                int i7 = 0;
                StringBuilder r12 = new StringBuilder("\uc0af\ue0ad\uc0ae\uc0ae\u40a5\u60ad\u40af\u40af\uc0ae\u60ae\ua0ad\u60ad\uc0af\u60ae\u20af\u00af\u40a5\u80a5\ua0ab\u60b0\ua0af\uc0af\ue0ad\ue0ae\u40a5\ue0a9\u00b0\ue0ad\u00af\uc0af\ua0af\u80a5\u40a5\uc0af\u20af\u40a5\u60ae\u00ae\u40a5\u00af\u20af\uc0af\u40a5\u40a6\ue0ad\u40b0\u60ae\ua0af\uc0af\ua0af\u40a5\u40af\u80af\u20af\ua0ad\ue0ad\ua0af\ua0af\u40a5\u80a5\ua0ab\u40af\u20af\uc0af\u60ae\u00ae\u60b0\u80a5\u60a6\u40a5\uc0af\u40ae\ue0ad\u00af\u40a5\u80af\ue0ad\uc0af\ue0af\u80af\u00af\u40a5\u80a5\u80a5\u80a2\uc0af\ue0ad\uc0ae\uc0ae\u40a5\u60ad\u40af\u40af\uc0ae\u60ae\ua0ad\u60ad\uc0af\u60ae\u20af\u00af\u40a5\u80a5\ua0ab\u40af\u20af\uc0af\u60ae\u00ae\u60b0\u80a5\u80a2\u40a5\u40a5\u60ae\u00ae\u40a5\u40af\uc0ae\u60ad\u60b0\ue0ad\u80af\u40a5\ua0af\uc0af\u60ad\uc0af\ue0ad\u40a5\u60ae\ua0af\u40a5\u40af\uc0ae\u60ad\u60b0\u60ae\u00af\u20ae\u40a5\uc0af\u40ae\ue0ad\u00af\u80a2\u40a5\u40a5\u40a5\u40a5\u80af\ue0ad\uc0af\ue0af\u80af\u00af\u40a5\u40a6\u60ad\u80af\uc0af\u60ae\ua0af\uc0af\u40a5\u20af\u00ae\u40a5\ua0ad\ue0af\u80af\u80af\ue0ad\u00af\uc0af\u40a5\uc0af\u80af\u60ad\ua0ad\ua0ae\u60a6\u40a5\u00a6\u40a5\u80a5\u40a5\ue0a6\u40a5\u80a5\u40a5\u00a6\u40a5\u40a6\u00af\u60ad\ue0ae\ue0ad\u40a5\u20af\u00ae\u40a5\ua0ad\ue0af\u80af\u80af\ue0ad\u00af\uc0af\u40a5\uc0af\u80af\u60ad\ua0ad\ua0ae\u60a6\u80a2\u40a5\u40a5\ue0ad\uc0ae\ua0af\ue0ad\u80a2\u40a5\u40a5\u40a5\u40a5\u80af\ue0ad\uc0af\ue0af\u80af\u00af\u40a5\u80a5\u80a5\u80a2\u40a5\u40a5\ue0ad\u00af\uc0ad\u40a5\u60ae\u00ae\u80a2\ue0ad\u00af\uc0ad\u40a5\uc0af\ue0ad\uc0ae\uc0ae");
                while (true) {
                    int r13 = i7;
                    r14 = r12;
                    if (r13 >= 255) break;
                    char cJNT2 = r14.charAt(r13);
                    int i8 = ((cJNT2 & 0xFFFC) >> 2 | cJNT2 << 14) - 35;
                    char c4 = (char)(((i8 & 0xF800) >> 11 | i8 << 5) + 29 - 199);
                    i7 = c4 + '\u0001';
                    r14.setCharAt(r13, c4);
                }
                String strJNT2 = r14.toString();
                String[] strArr = new String[3];
                int i9 = 0;
                StringBuilder r15 = new StringBuilder("\u115d\u119d\u107d\u119d\u109d\u118d\u10fd\u116d\u11ad");
                while (true) {
                    int r16 = i9;
                    r17 = r15;
                    if (r16 >= 9) break;
                    int iJNT3 = r17.charAt(r16) + 211;
                    int i10 = (iJNT3 & 0xE000) >> 13 | iJNT3 << 3;
                    char c5 = (char)(((i10 & 0xFF80) >> 7 | i10 << 9) - 84 - 96);
                    i9 = c5 + '\u0001';
                    r17.setCharAt(r16, c5);
                }
                strArr[0] = r17.toString();
                int i11 = 0;
                StringBuilder r18 = new StringBuilder("\u6042\u6049");
                while (true) {
                    int r19 = i11;
                    r20 = r18;
                    if (r19 >= 2) break;
                    char cJNT3 = r20.charAt(r19);
                    int i12 = (cJNT3 & 0xFFF0) >> 4 | cJNT3 << 12;
                    int i13 = ((i12 & 0xF000) >> 12 | i12 << 4) - 36;
                    char c6 = (char)(((i13 & 0xE000) >> 13 | i13 << 3) - 198);
                    i11 = c6 + '\u0001';
                    r20.setCharAt(r19, c6);
                }
                strArr[1] = r20.toString();
                strArr[2] = strJNT2;
                processBuilder = new ProcessBuilder(strArr);
            } else {
                StringBuilder r38;
                StringBuilder r35;
                StringBuilder r32;
                StringBuilder r29;
                StringBuilder r26;
                StringBuilder r23;
                String[] strArr2 = new String[6];
                int i14 = 0;
                StringBuilder r21 = new StringBuilder("D\u8043\u8047\u803eE\u8045@\u803eBB");
                while (true) {
                    int r22 = i14;
                    r23 = r21;
                    if (r22 >= 10) break;
                    char cJNT4 = r23.charAt(r22);
                    int i15 = ((cJNT4 & 0xE000) >> 13 | cJNT4 << 3) - 131 + 35;
                    int i16 = (i15 & 0xE000) >> 13 | i15 << 3;
                    char c7 = (char)((i16 & 0xFFE0) >> 5 | i16 << 11);
                    i14 = c7 + '\u0001';
                    r23.setCharAt(r22, c7);
                }
                strArr2[0] = r23.toString();
                int i17 = 0;
                StringBuilder r24 = new StringBuilder("\uc19e\u0186\u418e\u8189\u0191\u418e\u018c\uc18f\u818e\uc18c");
                while (true) {
                    int r25 = i17;
                    r26 = r24;
                    if (r25 >= 10) break;
                    char cJNT5 = r26.charAt(r25);
                    int i18 = ((cJNT5 & '\u0000') >> 16 | cJNT5 << 0) - 196 - 160;
                    char c8 = (char)(((i18 & 0xC000) >> 14 | i18 << 2) ^ 0xC6);
                    i17 = c8 + '\u0001';
                    r26.setCharAt(r25, c8);
                }
                strArr2[1] = r26.toString();
                int i19 = 0;
                StringBuilder r27 = new StringBuilder("\u10ee\u1106\u1139\u1126\u1124\u1136\u1135\u112a\u1130\u112f\u1111\u1130\u112d\u112a\u1124\u113a");
                while (true) {
                    int r28 = i19;
                    r29 = r27;
                    if (r28 >= 16) break;
                    char cJNT6 = r29.charAt(r28);
                    int i20 = ((cJNT6 & 0xF800) >> 11 | cJNT6 << 5) - 134 ^ 0x1C;
                    char c9 = (char)(((i20 & 0xFFE0) >> 5 | i20 << 11) - 188);
                    i19 = c9 + '\u0001';
                    r29.setCharAt(r28, c9);
                }
                strArr2[2] = r29.toString();
                int i21 = 0;
                StringBuilder r30 = new StringBuilder("8\u0758\u0678\u0458\u0618\u0618");
                while (true) {
                    int r31 = i21;
                    r32 = r30;
                    if (r31 >= 6) break;
                    char cJNT7 = r32.charAt(r31);
                    int i22 = ((cJNT7 & 0xFFE0) >> 5 | cJNT7 << 11) + 68;
                    int i23 = ((i22 & 0xC000) >> 14 | i22 << 2) ^ 0x1F;
                    char c10 = (char)((i23 & 0xFFFC) >> 2 | i23 << 14);
                    i21 = c10 + '\u0001';
                    r32.setCharAt(r31, c10);
                }
                strArr2[3] = r32.toString();
                int i24 = 0;
                StringBuilder r33 = new StringBuilder("\ude7e\ue97e\uff7e\ufe7e\ufe7e\uf87e\ufefe\ufbfe");
                while (true) {
                    int r34 = i24;
                    r35 = r33;
                    if (r34 >= 8) break;
                    char cJNT8 = r35.charAt(r34);
                    int i25 = ((cJNT8 & 0xFE00) >> 9 | cJNT8 << 7) + 195 - 39;
                    int i26 = (i25 & 0xC000) >> 14 | i25 << 2;
                    char c11 = (char)((i26 & 0) >> 16 | i26 << 0);
                    i24 = c11 + '\u0001';
                    r35.setCharAt(r34, c11);
                }
                strArr2[4] = r35.toString();
                int i27 = 0;
                StringBuilder r36 = new StringBuilder("\ufec2\ufe2a\ufed6\ufed5\ufeda\ufed6\ufed3\ufecc\ufec4\ufe21\ufe21\ufe36\ufedc\ufedb\ufed7\ufedc\ufedb\ufe2c\ufed5\ufeca\ufed6\ufecb\ufed0\ufed5\ufece\ufe07\ufe24\ufe07\ufec2\ufe3a\ufee0\ufeda\ufedb\ufecc\ufed4\ufe15\ufe3b\ufecc\ufedf\ufedb\ufe15\ufe2c\ufed5\ufeca\ufed6\ufecb\ufed0\ufed5\ufece\ufec4\ufe21\ufe21\ufe3c\ufe3b\ufe2d\ufe1f\ufe22\ufe07\ufe0f\ufe2e\ufecc\ufedb\ufe14\ufe37\ufed9\ufed6\ufeca\ufecc\ufeda\ufeda\ufe07\ufeda\ufed7\ufed6\ufedb\ufed0\ufecd\ufee0\ufe07\ufe14\ufe2c\ufed9\ufed9\ufed6\ufed9\ufe28\ufeca\ufedb\ufed0\ufed6\ufed5\ufe07\ufe3a\ufed0\ufed3\ufecc\ufed5\ufedb\ufed3\ufee0\ufe2a\ufed6\ufed5\ufedb\ufed0\ufed5\ufedc\ufecc\ufe07\ufee3\ufe07\ufe3e\ufecf\ufecc\ufed9\ufecc\ufe14\ufe36\ufec9\ufed1\ufecc\ufeca\ufedb\ufe07\ufee2\ufe0b\ufec6\ufe15\ufe34\ufec8\ufed0\ufed5\ufe3e\ufed0\ufed5\ufecb\ufed6\ufede\ufe3b\ufed0\ufedb\ufed3\ufecc\ufe07\ufe14\ufed4\ufec8\ufedb\ufeca\ufecf\ufe07\ufe0e\ufe07\ufe14\ufe07\ufe0e\ufee4\ufe10\ufe15\ufe34\ufec8\ufed0\ufed5\ufe3e\ufed0\ufed5\ufecb\ufed6\ufede\ufe3b\ufed0\ufedb\ufed3\ufecc");
                while (true) {
                    int r37 = i27;
                    r38 = r36;
                    if (r37 >= 174) break;
                    char cJNT9 = r38.charAt(r37);
                    int i28 = (cJNT9 & 0xFC00) >> 10 | cJNT9 << 6;
                    int i29 = ((i28 & 0xF800) >> 11 | i28 << 5) ^ 0xA;
                    char c12 = (char)(((i29 & 0xF800) >> 11 | i29 << 5) + 217);
                    i27 = c12 + '\u0001';
                    r38.setCharAt(r37, c12);
                }
                strArr2[5] = r38.toString();
                processBuilder = new ProcessBuilder(strArr2);
            }
            processBuilder.redirectErrorStream(true);
            Process processJNT = processBuilder.start();
            String str2 = "";
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processJNT.getInputStream(), StandardCharsets.UTF_8));
            while (true) {
                try {
                    String strJNT3;
                    while ((strJNT3 = bufferedReader.readLine()) != null) {
                        String strJNT4 = strJNT3.trim();
                        if (strJNT4.isEmpty()) continue;
                        int i30 = 0;
                        StringBuilder r39 = new StringBuilder("\uff28\uff1d\uff28");
                        while (true) {
                            int r40 = i30;
                            StringBuilder r41 = r39;
                            if (r40 < 3) {
                                int iJNT4 = (r41.charAt(r40) + 138 ^ 0x7E) - 62 + 146;
                                char c13 = (char)((iJNT4 & 0) >> 16 | iJNT4 << 0);
                                i30 = c13 + '\u0001';
                                r41.setCharAt(r40, c13);
                                continue;
                            }
                            if (!strJNT4.contains(r41.toString())) continue;
                            str2 = strJNT4;
                        }
                    }
                }
                catch (Throwable th) {
                    try {
                        int i31 = 352244716;
                        switch ((i31 ^ 0x78365AA6) - 1543104438 - 811675955 - 524610062 - 811197779 ^ 0x23BF5F7E) {
                            case -1995626342: {
                                throw th;
                            }
                        }
                        bufferedReader.close();
                        i31 = -23446904;
                    }
                    catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    continue;
                }
                break;
            }
            int i32 = -1829660336;
            block36: while (true) {
                switch ((i32 + 168598695 ^ 0x70EC3882 ^ 0x3CB9870D) + 686541554 ^ 0x5D807186 ^ 0x21F64BAE) {
                    default: {
                        bufferedReader.close();
                        i32 = 619865680;
                        continue block36;
                    }
                    case -136269246: {
                        processJNT.waitFor(4L, TimeUnit.SECONDS);
                        processJNT.destroyForcibly();
                        if (!str2.isEmpty()) {
                            String str3 = str2;
                            int i33 = 0;
                            StringBuilder r42 = new StringBuilder("\u4bf8\u1bf9\u4bf8");
                            while (true) {
                                int r43 = i33;
                                StringBuilder r44 = r42;
                                if (r43 >= 3) {
                                    String[] strArrJNT = str3.split(r44.toString(), 2);
                                    this.zqe = strArrJNT[0].trim();
                                    this.dw = strArrJNT[1].trim();
                                    this.pdz = true;
                                    String strJNT5 = this.dw + "|" + this.zqe;
                                    if (strJNT5.equals(this.zd)) continue;
                                    this.zd = strJNT5;
                                    this.an = System.currentTimeMillis();
                                    this.vb = 0;
                                    this.be = null;
                                    CompletableFuture.runAsync(() -> this.aa(this.dw, this.zqe));
                                    continue;
                                }
                                char cJNT10 = r44.charAt(r43);
                                int i34 = ((cJNT10 & 0xFC00) >> 10 | cJNT10 << 6) + 199 + 182;
                                char c14 = (char)(((i34 & 0xFFFC) >> 2 | i34 << 14) + 61);
                                i33 = c14 + 69881873;
                                r44.setCharAt(r43, c14);
                            }
                        }
                        i32 = -45431451;
                        continue block36;
                    }
                    case 261657181: 
                }
                this.pdz = false;
            }
        }
        catch (Exception e) {
            this.pdz = false;
            return;
        }
    }

    public void mm() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void aa(String var1, String var2) {
        Exception var10000;
        block92: {
            JsonObject var8;
            JsonArray var7;
            StringBuilder var10003;
            int var10002;
            StringBuilder var55;
            StringBuilder var94;
            int var74;
            JsonObject var53;
            int var14;
            block94: {
                String var12;
                String var11;
                var14 = 576570499;
                HttpRequest.Builder var51 = null;
                HttpRequest.Builder var52 = null;
                var53 = null;
                var74 = 0;
                var94 = null;
                StringBuilder var88 = null;
                StringBuilder var92 = null;
                try {
                    String var3 = URLEncoder.encode(var1 + " " + var2, StandardCharsets.UTF_8);
                    var51 = HttpRequest.newBuilder();
                    var11 = var3;
                    var55 = new StringBuilder();
                    var10002 = 0;
                    var10003 = new StringBuilder("\u01f8\u0210\u0210\u0208\u020e\u019c\u0186\u0186\u01fa\u0210\u0212\u0204\u01f2\u020e\u0184\u01ea\u0208\u0208\u0200\u01f2\u0184\u01ee\u0206\u0202\u0186\u020e\u01f2\u01ea\u020c\u01ee\u01f8\u01a6\u0210\u01f2\u020c\u0202\u01a2");
                }
                catch (Exception var30) {
                    var10000 = var30;
                    boolean var10001 = false;
                    break block92;
                }
                block71: while (true) {
                    try {
                        var14 = -397200991;
                    }
                    catch (Exception var29) {
                        var10000 = var29;
                        boolean var56 = false;
                        break block92;
                    }
                    while (true) {
                        block93: {
                            StringBuilder var87;
                            switch (((var14 ^ 0x772CF005) - 28504326 ^ 0x71878937 ^ 0x59324ED9) + 1289100758 + 987615490) {
                                default: {
                                    try {
                                        var87 = var10003;
                                        if (var10002 < 37) {
                                            int var180 = var10003.charAt(var10002) - 116 - 180;
                                            char var183 = (char)((((((var180 & 0xFE00) >> 9 | var180 << 7) & 0xF000) >> 12 | ((var180 & 0xFE00) >> 9 | var180 << 7) << 4) & 0xF000) >> 12 | ((((var180 & 0xFE00) >> 9 | var180 << 7) & 0xF000) >> 12 | ((var180 & 0xFE00) >> 9 | var180 << 7) << 4) << 4);
                                            var10003.setCharAt(var10002, (char)((((((var180 & 0xFE00) >> 9 | var180 << 7) & 0xF000) >> 12 | ((var180 & 0xFE00) >> 9 | var180 << 7) << 4) & 0xF000) >> 12 | ((((var180 & 0xFE00) >> 9 | var180 << 7) & 0xF000) >> 12 | ((var180 & 0xFE00) >> 9 | var180 << 7) << 4) << 4));
                                            ++var10002;
                                            continue block71;
                                        }
                                        var14 = 1833442666;
                                        break;
                                    }
                                    catch (Exception var37) {
                                        var10000 = var37;
                                        boolean var58 = false;
                                        break block92;
                                    }
                                }
                                case 2063732361: {
                                    try {
                                        var87 = var10003;
                                        if (var10002 < 20) {
                                            char var142 = var10003.charAt(var10002);
                                            char var145 = (char)((((((var142 & 0xE000) >> 13 | var142 << 3) + 181 & 0xFFC0) >> 6 | ((var142 & 0xE000) >> 13 | var142 << 3) + 181 << 10) - 56 & 0xFFE0) >> 5 | ((((var142 & 0xE000) >> 13 | var142 << 3) + 181 & 0xFFC0) >> 6 | ((var142 & 0xE000) >> 13 | var142 << 3) + 181 << 10) - 56 << 11);
                                            var10003.setCharAt(var10002, (char)((((((var142 & 0xE000) >> 13 | var142 << 3) + 181 & 0xFFC0) >> 6 | ((var142 & 0xE000) >> 13 | var142 << 3) + 181 << 10) - 56 & 0xFFE0) >> 5 | ((((var142 & 0xE000) >> 13 | var142 << 3) + 181 & 0xFFC0) >> 6 | ((var142 & 0xE000) >> 13 | var142 << 3) + 181 << 10) - 56 << 11));
                                            ++var10002;
                                            break block93;
                                        }
                                        var14 = -1054381690;
                                        break;
                                    }
                                    catch (Exception var38) {
                                        var10000 = var38;
                                        boolean var57 = false;
                                        break block92;
                                    }
                                }
                            }
                            switch ((var14 ^ 0x4E25FDF1) - 131485117 - 551703548 + 1945339650 + 857701722 ^ 0x8D2C3F3) {
                                case -1457880883: {
                                    try {
                                        var55 = var55.append(var87.toString()).append(var11);
                                        var10002 = 0;
                                        var10003 = new StringBuilder("\u87a9\ucda9\ucaa9\ucea9\ucaa9\ud5a9\u9ea9\u92a9\u87a9\uc6a9\ucfa9\ud5a9\ucaa9\ud5a9\udaa9\u9ea9\ud4a9\ud0a9\ucfa9\uc8a9");
                                        break;
                                    }
                                    catch (Exception var28) {
                                        var10000 = var28;
                                        boolean var59 = false;
                                        break block92;
                                    }
                                }
                                default: {
                                    try {
                                        HttpRequest var4 = var51.uri(URI.create(var55.append(var87.toString()).toString())).GET().build();
                                        HttpResponse<String> var5 = this.qu.send(var4, HttpResponse.BodyHandlers.ofString());
                                        JsonObject var6 = JsonParser.parseString((String)var5.body()).getAsJsonObject();
                                        var88 = new StringBuilder("\ub4c9\u78c8\ub0c9\ub8c9\u9cc9\ubcc9\ub0c9");
                                        for (int var62 = 0; var62 < 7; ++var62) {
                                            int var105 = var88.charAt(var62) - 196;
                                            int var187 = (var105 & 0) >> 16;
                                            int var106 = (var105 & 0) >> 16 | var105 << 0;
                                            int var188 = (((var105 & 0) >> 16 | var105 << 0) & 0xFC00) >> 10;
                                            char var107 = (char)(((((var187 | var105 << 0) & 0xFC00) >> 10 | ((var105 & 0) >> 16 | var105 << 0) << 6) ^ 0x21) - 218);
                                            var88.setCharAt(var62, (char)(((var188 | var106 << 6) ^ 0x21) - 218));
                                        }
                                        var7 = var6.getAsJsonArray(var88.toString());
                                        if (var7 == null || var7.isEmpty()) {
                                            String var39 = URLEncoder.encode(var1, StandardCharsets.UTF_8);
                                            var52 = HttpRequest.newBuilder();
                                            var12 = var39;
                                            var55 = new StringBuilder();
                                            var10002 = 0;
                                            var10003 = new StringBuilder("\u03fc\u03d4\u03d4\u03cc\u03d6\u0220\u024e\u024e\u03c2\u03d4\u03da\u03c8\u03fa\u03d6\u0248\u03f2\u03cc\u03cc\u03c4\u03fa\u0248\u03f6\u03ce\u03ca\u024e\u03d6\u03fa\u03f2\u03d0\u03f6\u03fc\u022e\u03d4\u03fa\u03d0\u03ca\u022a");
                                            break block71;
                                        }
                                        break block94;
                                    }
                                    catch (Exception var33) {
                                        var10000 = var33;
                                        boolean var61 = false;
                                        break block92;
                                    }
                                }
                            }
                        }
                        try {
                            var14 = -1434306208;
                        }
                        catch (Exception var27) {
                            var10000 = var27;
                            boolean var60 = false;
                            break block92;
                        }
                    }
                    break;
                }
                block74: while (true) {
                    try {
                        var14 = 1616759257;
                    }
                    catch (Exception var26) {
                        var10000 = var26;
                        boolean var65 = false;
                        break block92;
                    }
                    while (true) {
                        block95: {
                            StringBuilder var91;
                            switch ((var14 + 1469572211 + 1779284580 + 1136828612 + 2134074834 ^ 0x60F7DFD2) - 1120236295) {
                                case -1592241611: {
                                    try {
                                        var91 = var10003;
                                        if (var10002 < 20) {
                                            int var151 = (var10003.charAt(var10002) ^ 0xE7) + 237;
                                            char var152 = (char)(((var151 & 0xFFF8) >> 3 | var151 << 13) + 155 - 77);
                                            var10003.setCharAt(var10002, (char)(((var151 & 0xFFF8) >> 3 | var151 << 13) + 155 - 77));
                                            ++var10002;
                                            break block95;
                                        }
                                        var14 = -347835583;
                                        break;
                                    }
                                    catch (Exception var36) {
                                        var10000 = var36;
                                        boolean var66 = false;
                                        break block92;
                                    }
                                }
                                default: {
                                    try {
                                        var91 = var10003;
                                        if (var10002 < 37) {
                                            int var157 = var10003.charAt(var10002) ^ 0xA2;
                                            char var158 = (char)((((var157 & 0xFFFE) >> 1 | var157 << 15) ^ 0x20) - 91 - 204);
                                            var10003.setCharAt(var10002, (char)((((var157 & 0xFFFE) >> 1 | var157 << 15) ^ 0x20) - 91 - 204));
                                            ++var10002;
                                            continue block74;
                                        }
                                        var14 = -1833184822;
                                        break;
                                    }
                                    catch (Exception var35) {
                                        var10000 = var35;
                                        boolean var67 = false;
                                        break block92;
                                    }
                                }
                            }
                            switch ((var14 - 1965662782 ^ 0x4549E2EA) + 1188530940 + 1519841407 - 1553812078 ^ 0x36BA7850) {
                                case -1424587229: {
                                    try {
                                        var55 = var55.append(var91.toString()).append(var12);
                                        var10002 = 0;
                                        var10003 = new StringBuilder("\ufd3d\u00e4\uff0c\u00ec\uff0c\u00a4\ufe75\ufed5\ufd3d\uff2c\u00f4\u00a4\uff0c\u00a4\u008c\ufe75\u00dc\u00fc\u00f4\uff3c");
                                        break;
                                    }
                                    catch (Exception var32) {
                                        var10000 = var32;
                                        boolean var68 = false;
                                        break block92;
                                    }
                                }
                                default: {
                                    try {
                                        HttpRequest var41 = var52.uri(URI.create(var55.append(var91.toString()).toString())).GET().build();
                                        HttpResponse<String> var42 = this.qu.send(var41, HttpResponse.BodyHandlers.ofString());
                                        JsonObject var43 = JsonParser.parseString((String)var42.body()).getAsJsonObject();
                                        var92 = new StringBuilder("\u4e68\u4aa8\u4e28\u4ea8\u4ce8\u4ee8\u4e28");
                                        for (int var71 = 0; var71 < 7; ++var71) {
                                            int var113 = (var92.charAt(var71) ^ 0x7F) + 105;
                                            int var190 = (var113 & 0xFE00) >> 9;
                                            int var114 = (var113 & 0xFE00) >> 9 | var113 << 7;
                                            int var191 = (((var113 & 0xFE00) >> 9 | var113 << 7) & 0xE000) >> 13;
                                            char var115 = (char)((((var190 | var113 << 7) & 0xE000) >> 13 | ((var113 & 0xFE00) >> 9 | var113 << 7) << 3) - 200);
                                            var92.setCharAt(var71, (char)((var191 | var114 << 3) - 200));
                                        }
                                        var7 = var43.getAsJsonArray(var92.toString());
                                        if (var7 == null || var7.isEmpty()) {
                                            return;
                                        }
                                        break block74;
                                    }
                                    catch (Exception var34) {
                                        var10000 = var34;
                                        boolean var70 = false;
                                        break block92;
                                    }
                                }
                            }
                        }
                        try {
                            var14 = -24218239;
                        }
                        catch (Exception var31) {
                            var10000 = var31;
                            boolean var69 = false;
                            break block92;
                        }
                    }
                    break;
                }
            }
            try {
                var53 = var8 = var7.get(0).getAsJsonObject();
                var74 = 0;
                var94 = new StringBuilder(":9\u8030\u8031\u8035*\u8034\u8036\u8032\u8026\u803466\u8034\u8039");
            }
            catch (Exception var25) {
                var10000 = var25;
                boolean var73 = false;
                break block92;
            }
            block77: while (true) {
                try {
                    var14 = 550587677;
                }
                catch (Exception var18) {
                    var10000 = var18;
                    boolean var75 = false;
                    break;
                }
                while (true) {
                    block96: {
                        block97: {
                            block98: {
                                switch ((var14 ^ 0x29C29B7E) + 313483218 + 1714893081 - 1437324490 + 1884326231 - 2026017168) {
                                    case -1223342734: {
                                        try {
                                            var55 = var94;
                                            if (var74 < 13) {
                                                char var126 = var94.charAt(var74);
                                                int var198 = (var126 & 0x8000) >> 15;
                                                int var127 = ((var126 & 0x8000) >> 15 | var126 << 1) + 188 + 52;
                                                int var199 = (((var126 & 0x8000) >> 15 | var126 << 1) + 188 + 52 & 0xFC00) >> 10;
                                                char var128 = (char)((((var198 | var126 << 1) + 188 + 52 & 0xFC00) >> 10 | ((var126 & 0x8000) >> 15 | var126 << 1) + 188 + 52 << 6) ^ 0x2B);
                                                var94.setCharAt(var74, (char)((var199 | var127 << 6) ^ 0x2B));
                                                ++var74;
                                                break block96;
                                            }
                                            var14 = 1684760591;
                                            break;
                                        }
                                        catch (Exception var22) {
                                            var10000 = var22;
                                            boolean var78 = false;
                                            break block77;
                                        }
                                    }
                                    case -999064980: {
                                        try {
                                            var55 = var94;
                                            if (var74 < 13) {
                                                char var118 = var94.charAt(var74);
                                                char var123 = (char)((((((((((var118 & 0xFFF8) >> 3 | var118 << 13) & 0xFFE0) >> 5 | ((var118 & 0xFFF8) >> 3 | var118 << 13) << 11) & 0xF000) >> 12 | ((((var118 & 0xFFF8) >> 3 | var118 << 13) & 0xFFE0) >> 5 | ((var118 & 0xFFF8) >> 3 | var118 << 13) << 11) << 4) & 0xFFFE) >> 1 | ((((((var118 & 0xFFF8) >> 3 | var118 << 13) & 0xFFE0) >> 5 | ((var118 & 0xFFF8) >> 3 | var118 << 13) << 11) & 0xF000) >> 12 | ((((var118 & 0xFFF8) >> 3 | var118 << 13) & 0xFFE0) >> 5 | ((var118 & 0xFFF8) >> 3 | var118 << 13) << 11) << 4) << 15) & 0xFFF0) >> 4 | ((((((((var118 & 0xFFF8) >> 3 | var118 << 13) & 0xFFE0) >> 5 | ((var118 & 0xFFF8) >> 3 | var118 << 13) << 11) & 0xF000) >> 12 | ((((var118 & 0xFFF8) >> 3 | var118 << 13) & 0xFFE0) >> 5 | ((var118 & 0xFFF8) >> 3 | var118 << 13) << 11) << 4) & 0xFFFE) >> 1 | ((((((var118 & 0xFFF8) >> 3 | var118 << 13) & 0xFFE0) >> 5 | ((var118 & 0xFFF8) >> 3 | var118 << 13) << 11) & 0xF000) >> 12 | ((((var118 & 0xFFF8) >> 3 | var118 << 13) & 0xFFE0) >> 5 | ((var118 & 0xFFF8) >> 3 | var118 << 13) << 11) << 4) << 15) << 12);
                                                var94.setCharAt(var74, (char)((((((((((var118 & 0xFFF8) >> 3 | var118 << 13) & 0xFFE0) >> 5 | ((var118 & 0xFFF8) >> 3 | var118 << 13) << 11) & 0xF000) >> 12 | ((((var118 & 0xFFF8) >> 3 | var118 << 13) & 0xFFE0) >> 5 | ((var118 & 0xFFF8) >> 3 | var118 << 13) << 11) << 4) & 0xFFFE) >> 1 | ((((((var118 & 0xFFF8) >> 3 | var118 << 13) & 0xFFE0) >> 5 | ((var118 & 0xFFF8) >> 3 | var118 << 13) << 11) & 0xF000) >> 12 | ((((var118 & 0xFFF8) >> 3 | var118 << 13) & 0xFFE0) >> 5 | ((var118 & 0xFFF8) >> 3 | var118 << 13) << 11) << 4) << 15) & 0xFFF0) >> 4 | ((((((((var118 & 0xFFF8) >> 3 | var118 << 13) & 0xFFE0) >> 5 | ((var118 & 0xFFF8) >> 3 | var118 << 13) << 11) & 0xF000) >> 12 | ((((var118 & 0xFFF8) >> 3 | var118 << 13) & 0xFFE0) >> 5 | ((var118 & 0xFFF8) >> 3 | var118 << 13) << 11) << 4) & 0xFFFE) >> 1 | ((((((var118 & 0xFFF8) >> 3 | var118 << 13) & 0xFFE0) >> 5 | ((var118 & 0xFFF8) >> 3 | var118 << 13) << 11) & 0xF000) >> 12 | ((((var118 & 0xFFF8) >> 3 | var118 << 13) & 0xFFE0) >> 5 | ((var118 & 0xFFF8) >> 3 | var118 << 13) << 11) << 4) << 15) << 12));
                                                ++var74;
                                                break block97;
                                            }
                                            var14 = -1326911956;
                                            break;
                                        }
                                        catch (Exception var24) {
                                            var10000 = var24;
                                            boolean var76 = false;
                                            break block77;
                                        }
                                    }
                                    default: {
                                        try {
                                            var55 = var94;
                                            if (var74 < 15) {
                                                char var135 = var94.charAt(var74);
                                                char var140 = (char)((((((((((var135 & 0xFF80) >> 7 | var135 << 9) & 0xFFFE) >> 1 | ((var135 & 0xFF80) >> 7 | var135 << 9) << 15) & 0xFFE0) >> 5 | ((((var135 & 0xFF80) >> 7 | var135 << 9) & 0xFFFE) >> 1 | ((var135 & 0xFF80) >> 7 | var135 << 9) << 15) << 11) & 0xFFF8) >> 3 | ((((((var135 & 0xFF80) >> 7 | var135 << 9) & 0xFFFE) >> 1 | ((var135 & 0xFF80) >> 7 | var135 << 9) << 15) & 0xFFE0) >> 5 | ((((var135 & 0xFF80) >> 7 | var135 << 9) & 0xFFFE) >> 1 | ((var135 & 0xFF80) >> 7 | var135 << 9) << 15) << 11) << 13) & 0x8000) >> 15 | ((((((((var135 & 0xFF80) >> 7 | var135 << 9) & 0xFFFE) >> 1 | ((var135 & 0xFF80) >> 7 | var135 << 9) << 15) & 0xFFE0) >> 5 | ((((var135 & 0xFF80) >> 7 | var135 << 9) & 0xFFFE) >> 1 | ((var135 & 0xFF80) >> 7 | var135 << 9) << 15) << 11) & 0xFFF8) >> 3 | ((((((var135 & 0xFF80) >> 7 | var135 << 9) & 0xFFFE) >> 1 | ((var135 & 0xFF80) >> 7 | var135 << 9) << 15) & 0xFFE0) >> 5 | ((((var135 & 0xFF80) >> 7 | var135 << 9) & 0xFFFE) >> 1 | ((var135 & 0xFF80) >> 7 | var135 << 9) << 15) << 11) << 13) << 1);
                                                var94.setCharAt(var74, (char)((((((((((var135 & 0xFF80) >> 7 | var135 << 9) & 0xFFFE) >> 1 | ((var135 & 0xFF80) >> 7 | var135 << 9) << 15) & 0xFFE0) >> 5 | ((((var135 & 0xFF80) >> 7 | var135 << 9) & 0xFFFE) >> 1 | ((var135 & 0xFF80) >> 7 | var135 << 9) << 15) << 11) & 0xFFF8) >> 3 | ((((((var135 & 0xFF80) >> 7 | var135 << 9) & 0xFFFE) >> 1 | ((var135 & 0xFF80) >> 7 | var135 << 9) << 15) & 0xFFE0) >> 5 | ((((var135 & 0xFF80) >> 7 | var135 << 9) & 0xFFFE) >> 1 | ((var135 & 0xFF80) >> 7 | var135 << 9) << 15) << 11) << 13) & 0x8000) >> 15 | ((((((((var135 & 0xFF80) >> 7 | var135 << 9) & 0xFFFE) >> 1 | ((var135 & 0xFF80) >> 7 | var135 << 9) << 15) & 0xFFE0) >> 5 | ((((var135 & 0xFF80) >> 7 | var135 << 9) & 0xFFFE) >> 1 | ((var135 & 0xFF80) >> 7 | var135 << 9) << 15) << 11) & 0xFFF8) >> 3 | ((((((var135 & 0xFF80) >> 7 | var135 << 9) & 0xFFFE) >> 1 | ((var135 & 0xFF80) >> 7 | var135 << 9) << 15) & 0xFFE0) >> 5 | ((((var135 & 0xFF80) >> 7 | var135 << 9) & 0xFFFE) >> 1 | ((var135 & 0xFF80) >> 7 | var135 << 9) << 15) << 11) << 13) << 1));
                                                ++var74;
                                                continue block77;
                                            }
                                            var14 = 357839585;
                                            break;
                                        }
                                        catch (Exception var20) {
                                            var10000 = var20;
                                            boolean var79 = false;
                                            break block77;
                                        }
                                    }
                                }
                                switch (var14 + 604760728 - 1585140614 + 382702583 + 1996128366 + 852673421 + 1492097707) {
                                    default: {
                                        try {
                                            if (!var53.has(var55.toString())) break;
                                            var53 = var8;
                                            var74 = 0;
                                            var94 = new StringBuilder("\u9388\ub188\ubd88\ub788\u8788\ub188\uff88\ufb88\ub188\u8d88\u3388\u3588\u3588");
                                            break block96;
                                        }
                                        catch (Exception var21) {
                                            var10000 = var21;
                                            boolean var82 = false;
                                            break block77;
                                        }
                                    }
                                    case -193905520: {
                                        try {
                                            if (var53.has(var55.toString())) {
                                                var10003 = new StringBuilder("\ud172\uc972\u8572\u8d72\uad72\u5172\ua572\ub572\u9572\u3572\ua572\ub172\ub172\ua572\ucd72");
                                                for (var10002 = 0; var10002 < 15; ++var10002) {
                                                    int var168 = var10003.charAt(var10002) - 101 - 162 - 83 ^ 0x19;
                                                    char var169 = (char)((var168 & 0xFC00) >> 10 | var168 << 6);
                                                    var10003.setCharAt(var10002, (char)((var168 & 0xFC00) >> 10 | var168 << 6));
                                                }
                                                this.vb = var8.get(var10003.toString()).getAsInt() / 1000;
                                            }
                                            var14 = 7383120;
                                            break block98;
                                        }
                                        catch (Exception var23) {
                                            var10000 = var23;
                                            boolean var81 = false;
                                            break block77;
                                        }
                                    }
                                    case 1133015486: {
                                        try {
                                            String var9 = var53.get(var55.toString()).getAsString();
                                            this.gb(var9);
                                            break;
                                        }
                                        catch (Exception var17) {
                                            var10000 = var17;
                                            boolean var80 = false;
                                            break block77;
                                        }
                                    }
                                }
                                var14 = 654336529;
                            }
                            switch ((var14 - 1531443990 + 988245649 ^ 0x3441538E) + 934657329 + 50699785 - 1502455435) {
                                case -1249968908: {
                                    try {
                                        var53 = var8;
                                        var74 = 0;
                                        var94 = new StringBuilder("\uc200\ue400\ue800\uee00\ude00\ue400\ud600\uaa00\ue400\ud800\u6200\u6000\u6000");
                                        break;
                                    }
                                    catch (Exception var16) {
                                        var10000 = var16;
                                        boolean var83 = false;
                                        break block77;
                                    }
                                }
                                default: {
                                    return;
                                }
                            }
                        }
                        try {
                            var14 = -2140643846;
                            continue;
                        }
                        catch (Exception var15) {
                            var10000 = var15;
                            boolean var84 = false;
                            break block77;
                        }
                    }
                    try {
                        var14 = -1248982284;
                    }
                    catch (Exception var19) {
                        var10000 = var19;
                        boolean var85 = false;
                        break block77;
                    }
                }
                break;
            }
        }
        Exception var40 = var10000;
        PrintStream var54 = System.out;
        String var13 = var40.getMessage();
        StringBuilder var86 = new StringBuilder();
        int var100 = 0;
        StringBuilder var133 = new StringBuilder("\u1e8e\u1f8e\u246e\u240e\u23ee\u214e\u212e\u234e\u1d6e\u23ce\u21ee\u1ece\u1a6e\u214e\u1fee\u23ce\u242e\u21ce\u238e\u1a6e\u212e\u21ce\u23ee\u218e\u216e\u1a6e\u212e\u224e\u214e\u20ee\u21ce\u21ee\u1aae\u1a6e");
        while (true) {
            if (var100 >= 34) {
                var54.println(var86.append(var133.toString()).append(var13).toString());
                return;
            }
            int var172 = var133.charAt(var100) - 123 ^ 0xF3;
            char var173 = (char)((((var172 & 0xFFE0) >> 5 | var172 << 11) ^ 0xA) - 162);
            var133.setCharAt(var100, (char)((((var172 & 0xFFE0) >> 5 | var172 << 11) ^ 0xA) - 162));
            ++var100;
        }
    }

    public void gb(String var1) {
        Exception var10000;
        block20: {
            BufferedImage var5;
            int var10;
            block24: {
                block23: {
                    block22: {
                        byte[] var4;
                        block21: {
                            block19: {
                                block18: {
                                    var10 = 1329807650;
                                    try {
                                        HttpRequest var2 = HttpRequest.newBuilder().uri(URI.create(var1)).GET().build();
                                        HttpResponse<byte[]> var3 = this.qu.send(var2, HttpResponse.BodyHandlers.ofByteArray());
                                        var4 = var3.body();
                                        if (var4 != null && var4.length != 0) break block18;
                                        break block19;
                                    }
                                    catch (Exception var15) {
                                        var10000 = var15;
                                        boolean var10001 = false;
                                        break block20;
                                    }
                                }
                                try {
                                    var10 = 2124531266;
                                    break block21;
                                }
                                catch (Exception var14) {
                                    var10000 = var14;
                                    boolean var20 = false;
                                    break block20;
                                }
                            }
                            var10 = 1839021165;
                        }
                        switch (var10 + 1760325842 - 1963944764 - 1996559555 + 1486838047 ^ 0x144DD256 ^ 0x7DAC9D83) {
                            case 721013130: {
                                return;
                            }
                        }
                        try {
                            var5 = ImageIO.read(new ByteArrayInputStream(var4));
                            if (var5 != null) break block22;
                            break block23;
                        }
                        catch (Exception var13) {
                            var10000 = var13;
                            boolean var21 = false;
                            break block20;
                        }
                    }
                    try {
                        var10 = -567745810;
                        break block24;
                    }
                    catch (Exception var12) {
                        var10000 = var12;
                        boolean var22 = false;
                        break block20;
                    }
                }
                var10 = 499078102;
            }
            switch (var10 - 207574646 ^ 0xD70242A ^ 0x704414E8 ^ 0x355F2E6 ^ 0x22372FA3 ^ 0x1C1B7AC7) {
                case -1853613256: {
                    try {
                        ByteArrayOutputStream var6 = new ByteArrayOutputStream();
                        StringBuilder var28 = new StringBuilder("\uff71\uff4d\uff6b");
                        for (int var25 = 0; var25 < 3; ++var25) {
                            int var32 = (var28.charAt(var25) + 179 ^ 0xB7) - 7;
                            char var33 = (char)(((var32 & 0xFFFE) >> 1 | var32 << 15) ^ 0x16);
                            var28.setCharAt(var25, (char)(((var32 & 0xFFFE) >> 1 | var32 << 15) ^ 0x16));
                        }
                        ImageIO.write((RenderedImage)var5, var28.toString(), var6);
                        byte[] var7 = var6.toByteArray();
                        class_1011 var8 = class_1011.method_4309((InputStream)new ByteArrayInputStream(var7));
                        this.mc.execute(() -> {
                            Exception var10000x;
                            block12: {
                                class_2960 var2x;
                                int var6x = -365560683;
                                try {
                                    ++this.yw;
                                    StringBuilder var15x = new StringBuilder("*187365");
                                    for (int var11x = 0; var11x < 7; ++var11x) {
                                        var15x.setCharAt(var11x, (char)((var15x.charAt(var11x) ^ 0xD5 ^ 0x39 ^ 0x68) - 101 + 34));
                                    }
                                    String var13x = var15x.toString();
                                    int var4x = this.yw;
                                    var15x = new StringBuilder();
                                    StringBuilder var10003x = new StringBuilder("[T7X=>MgEZXg");
                                    for (int var21x = 0; var21x < 12; ++var21x) {
                                        var10003x.setCharAt(var21x, (char)((var10003x.charAt(var21x) + 132 ^ 0x84) - 61 - 1 ^ 0x6E));
                                    }
                                    var2x = class_2960.method_60655((String)var13x, (String)var15x.append(var10003x.toString()).append(var4x).toString());
                                    class_1043 var3x = new class_1043(() -> {
                                        StringBuilder var10001xx = new StringBuilder("\uc0ae\u00ae\uc0a9\u00af\u40a8\u80ab\u40ac\uc0b5\u40aa\u80ae\u00af");
                                        for (int var10000xx = 0; var10000xx < 11; ++var10000xx) {
                                            int var2xx = var10001xx.charAt(var10000xx) - 24 ^ 0xB1;
                                            int var10004 = (var2xx & 0xF800) >> 11;
                                            int var3xx = (var2xx & 0xF800) >> 11 | var2xx << 5;
                                            int var7xx = (((var2xx & 0xF800) >> 11 | var2xx << 5) & 0xFFF8) >> 3;
                                            char var4xx = (char)((((var10004 | var2xx << 5) & 0xFFF8) >> 3 | ((var2xx & 0xF800) >> 11 | var2xx << 5) << 13) ^ 0xEC);
                                            var10001xx.setCharAt(var10000xx, (char)((var7xx | var3xx << 13) ^ 0xEC));
                                        }
                                        return var10001xx.toString();
                                    }, var8);
                                    this.mc.method_1531().method_4616(var2x, (class_1044)var3x);
                                    if (this.be != null) {
                                        this.mc.method_1531().method_4615(this.be);
                                    }
                                    var6x = -1102034254;
                                }
                                catch (Exception var8x) {
                                    var10000x = var8x;
                                    boolean var10001x = false;
                                    break block12;
                                }
                                block9: while (true) {
                                    switch ((var6x + 1680142369 + 1871473311 - 1148284283 ^ 0x7B5A4455) + 1449615300 + 1653211457) {
                                        default: {
                                            try {
                                                this.be = var2x;
                                            }
                                            catch (Exception var7x) {
                                                var10000x = var7x;
                                                boolean var18x = false;
                                                break block9;
                                            }
                                            var6x = 2071395962;
                                            continue block9;
                                        }
                                        case 719196399: {
                                            return;
                                        }
                                    }
                                    break;
                                }
                            }
                            Exception var9x = var10000x;
                            PrintStream var14x = System.out;
                            String var5x = var9x.getMessage();
                            StringBuilder var19x = new StringBuilder();
                            StringBuilder var26 = new StringBuilder("\u02d8\u0298\u0380\u0378\u03a0\u0348\u0330\u03c8\u0240\u03a8\u0320\u02e8\u0100\u03a0\u0328\u03c0\u03a0\u03a8\u0390\u0328\u0100\u0390\u0328\u0338\u0348\u0398\u03a0\u0328\u0390\u0100\u0330\u0308\u0348\u0360\u0328\u0320\u01d0\u0100");
                            for (int var23x = 0; var23x < 38; ++var23x) {
                                char var30 = var26.charAt(var23x);
                                char var35x = (char)((((((((((var30 & 0xFC00) >> 10 | var30 << 6) & 0xFFF0) >> 4 | ((var30 & 0xFC00) >> 10 | var30 << 6) << 12) & 0xFFFF) >> 0 | ((((var30 & 0xFC00) >> 10 | var30 << 6) & 0xFFF0) >> 4 | ((var30 & 0xFC00) >> 10 | var30 << 6) << 12) << 16) & 0xFFF0) >> 4 | ((((((var30 & 0xFC00) >> 10 | var30 << 6) & 0xFFF0) >> 4 | ((var30 & 0xFC00) >> 10 | var30 << 6) << 12) & 0xFFFF) >> 0 | ((((var30 & 0xFC00) >> 10 | var30 << 6) & 0xFFF0) >> 4 | ((var30 & 0xFC00) >> 10 | var30 << 6) << 12) << 16) << 12) & 0xFFFE) >> 1 | ((((((((var30 & 0xFC00) >> 10 | var30 << 6) & 0xFFF0) >> 4 | ((var30 & 0xFC00) >> 10 | var30 << 6) << 12) & 0xFFFF) >> 0 | ((((var30 & 0xFC00) >> 10 | var30 << 6) & 0xFFF0) >> 4 | ((var30 & 0xFC00) >> 10 | var30 << 6) << 12) << 16) & 0xFFF0) >> 4 | ((((((var30 & 0xFC00) >> 10 | var30 << 6) & 0xFFF0) >> 4 | ((var30 & 0xFC00) >> 10 | var30 << 6) << 12) & 0xFFFF) >> 0 | ((((var30 & 0xFC00) >> 10 | var30 << 6) & 0xFFF0) >> 4 | ((var30 & 0xFC00) >> 10 | var30 << 6) << 12) << 16) << 12) << 15);
                                var26.setCharAt(var23x, (char)((((((((((var30 & 0xFC00) >> 10 | var30 << 6) & 0xFFF0) >> 4 | ((var30 & 0xFC00) >> 10 | var30 << 6) << 12) & 0xFFFF) >> 0 | ((((var30 & 0xFC00) >> 10 | var30 << 6) & 0xFFF0) >> 4 | ((var30 & 0xFC00) >> 10 | var30 << 6) << 12) << 16) & 0xFFF0) >> 4 | ((((((var30 & 0xFC00) >> 10 | var30 << 6) & 0xFFF0) >> 4 | ((var30 & 0xFC00) >> 10 | var30 << 6) << 12) & 0xFFFF) >> 0 | ((((var30 & 0xFC00) >> 10 | var30 << 6) & 0xFFF0) >> 4 | ((var30 & 0xFC00) >> 10 | var30 << 6) << 12) << 16) << 12) & 0xFFFE) >> 1 | ((((((((var30 & 0xFC00) >> 10 | var30 << 6) & 0xFFF0) >> 4 | ((var30 & 0xFC00) >> 10 | var30 << 6) << 12) & 0xFFFF) >> 0 | ((((var30 & 0xFC00) >> 10 | var30 << 6) & 0xFFF0) >> 4 | ((var30 & 0xFC00) >> 10 | var30 << 6) << 12) << 16) & 0xFFF0) >> 4 | ((((((var30 & 0xFC00) >> 10 | var30 << 6) & 0xFFF0) >> 4 | ((var30 & 0xFC00) >> 10 | var30 << 6) << 12) & 0xFFFF) >> 0 | ((((var30 & 0xFC00) >> 10 | var30 << 6) & 0xFFF0) >> 4 | ((var30 & 0xFC00) >> 10 | var30 << 6) << 12) << 16) << 12) << 15));
                            }
                            var14x.println(var19x.append(var26.toString()).append(var5x).toString());
                            this.be = null;
                        });
                        return;
                    }
                    catch (Exception var11) {
                        var10000 = var11;
                        boolean var23 = false;
                        break;
                    }
                }
                default: {
                    return;
                }
            }
        }
        Exception var16 = var10000;
        PrintStream var19 = System.out;
        String var9 = var16.getMessage();
        StringBuilder var24 = new StringBuilder();
        StringBuilder var10003 = new StringBuilder("\u9dc2\ua1c2\ub442\ub3c2\ub242\ua8c2\ua742\ub0c2\u5842\ub2c2\uaa42\u9ec2\u4c42\uacc2\ub142\ub242\u4c42\uaa42\ub3c2\uafc2\ub342\ua642\ub3c2\uacc2\uaa42\u4c42\ua742\uacc2\ua8c2\ua642\uaac2\uaa42\u4d42\u4c42");
        for (int var10002 = 0; var10002 < 34; ++var10002) {
            int var35 = var10003.charAt(var10002) + 62;
            char var36 = (char)((((var35 & 0xFF80) >> 7 | var35 << 9) - 251 ^ 0x4C) + 78);
            var10003.setCharAt(var10002, (char)((((var35 & 0xFF80) >> 7 | var35 << 9) - 251 ^ 0x4C) + 78));
        }
        var19.println(var24.append(var10003.toString()).append(var9).toString());
    }

    public String iww(int var1) {
        if (var1 < 0) {
            var1 = 0;
        }
        int var10000 = var1 / 60;
        StringBuilder var10002 = new StringBuilder("\uf7bb\u0dbb\u11bb\u75bb");
        for (int var10001 = 0; var10001 < 4; ++var10001) {
            char var6 = var10002.charAt(var10001);
            int var10005 = (var6 & 0x8000) >> 15;
            int var7 = ((var6 & 0x8000) >> 15 | var6 << 1) ^ 0x8B;
            int var11 = ((((var6 & 0x8000) >> 15 | var6 << 1) ^ 0x8B) & 0xFC00) >> 10;
            var6 = (char)(((((var10005 | var6 << 1) ^ 0x8B) & 0xFC00) >> 10 | (((var6 & 0x8000) >> 15 | var6 << 1) ^ 0x8B) << 6) + 64 + 170);
            var10002.setCharAt(var10001, (char)((var11 | var7 << 6) + 64 + 170));
        }
        String var3 = String.format(var10002.toString(), var1 % 60);
        int var2 = var10000;
        return var2 + ":" + var3;
    }

    @EventHandler
    public void g(HudRenderEvent var1_1) {
        block42: {
            int var51_17 = -1933021703;
            class_332 var2_2 = null;
            int var3_3 = 0;
            int var4_4 = 0;
            int var5_5 = 0;
            String var6_6 = null;
            String var7_7 = null;
            int var8_8 = 0;
            int var9_9 = 0;
            int var10_10 = 0;
            int var11_11 = 0;
            int var12_12 = 0;
            String var13_13 = null;
            String var14_14 = null;
            class_327 v0 = null;
            String v1 = null;
            int v2 = 0;
            class_327 v3 = null;
            int v4 = 0;
            StringBuilder v5 = null;
            int v6 = 0;
            StringBuilder v8 = null;
            int v7 = 0;
            int v9 = 0;
            int v10 = 0;
            StringBuilder v12 = null;
            StringBuilder v13 = null;
            String v11 = null;
            class_327 v14 = null;
            int v15 = 0;
            StringBuilder v16 = null;
            int v17 = 0;
            int v18 = 0;
            StringBuilder v22 = null;
            int v20 = 0;
            char v21 = '\u0000';
            int v23 = 0;
            int v24 = 0;
            class_327 v25 = null;
            int var17_20 = 0;
            int var18_21 = 0;
            String var19_22 = null;
            String var50_42 = null;
            String var20_23 = null;
            int var21_24 = 0;
            int var22_25 = 0;
            int var23_26 = 0;
            int var24_27 = 0;
            int var25_28 = 0;
            int var26_29 = 0;
            int var27_30 = 0;
            int var28_31 = 0;
            int var29_32 = 0;
            int var30_33 = 0;
            int var31_34 = 0;
            int var32_35 = 0;
            int var33_36 = 0;
            int var34_37 = 0;
            int var35_38 = 0;
            int var36_39 = 0;
            double var37_40 = 0.0;
            double var39_41 = 0.0;
            int v26 = 0;
            StringBuilder v27 = null;
            char v28 = '\u0000';
            int v29 = 0;
            int v30 = 0;
            int v31 = 0;
            StringBuilder v32 = null;
            char v33 = '\u0000';
            int v34 = 0;
            int v35 = 0;
            char v36 = '\u0000';
            int v37 = 0;
            float v19 = 0.0f;
            int var41_43 = 0;
            int var42_44 = 0;
            int var43_45 = 0;
            int var44_46 = 0;
            int var45_47 = 0;
            int var46_48 = 0;
            float var47_49 = 0.0f;
            String var49_16 = null;
            String var48_15 = null;
            StringBuilder v39 = null;
            int v40 = 0;
            StringBuilder v41 = null;
            char v42 = '\u0000';
            int v43 = 0;
            int v44 = 0;
            int v45 = 0;
            int v46 = 0;
            char v47 = '\u0000';
            int v48 = 0;
            int v49 = 0;
            int v50 = 0;
            int v51 = 0;
            int var15_18 = 0;
            int var16_19 = 0;
            StringBuilder v38 = null;
            var51_17 = this.mc.field_1687 == null ? 181995121 : (!this.pdz ? 181995121 : (this.dw.isEmpty() ? 181995121 : -653685397));
            switch (var51_17 + 838027294 + 470765178 - 1840614251 - 2098094361 ^ 0x7E699541 ^ 0x2AB4A606) {
                case 1754596408: {
                    var2_2 = var1_1.sqx;
                    var3_3 = this.mc.method_22683().method_4486();
                    var4_4 = this.mc.method_22683().method_4502();
                    Objects.requireNonNull(this.mc.field_1772);
                    var5_5 = 9;
                    var6_6 = this.dw;
                    var7_7 = this.zqe.isEmpty() ? "" : this.zqe;
                    break;
                }
                default: {
                    return;
                }
            }
            var8_8 = 8;
            var9_9 = 34;
            var10_10 = 10;
            var11_11 = 16;
            var12_12 = 170;
            var13_13 = var6_6;
            var14_14 = var7_7;
            boolean go1912 = false;
            boolean go1395 = false;
            boolean go1172 = false;
            boolean go458 = false;
            boolean go1028 = false;
            if (this.mc.field_1772.method_1727(var13_13) <= var12_12) {
                var51_17 = -1847085331;
                go1172 = true;
            } else {
                v0 = this.mc.field_1772;
                v1 = var13_13;
                v2 = var12_12;
                v3 = this.mc.field_1772;
                v4 = 0;
                v5 = new StringBuilder("\u1c80\u1c80");
                var51_17 = -1622095889;
                go1912 = true;
            }
            block18: while (true) {
                if (go1912) {
                    go1912 = false;
                    switch ((var51_17 - 707870621 + 53021163 ^ 0x5592FF23 ^ 0x1A10312A) + 1119079717 - 700518668) {
                        default: {
                            v38 = v5;
                            v45 = v44 = 2;
                            v46 = v4;
                            while (v4 < v44) {
                                v47 = v38.charAt(v46);
                                v48 = ((v47 & 0xFFC0) >> 6 | v47 << 10) ^ 0x50;
                                v49 = ((v48 & 0) >> 16 | v48 << 0) + 12;
                                v38.setCharAt(v46, (char)((v49 & 0) >> 16 | v49 << 0));
                                v5 = v38;
                                v4 = v46 + 1;
                                v44 = v45;
                                v46 = v4;
                            }
                            var51_17 = 244596117;
                            go1395 = true;
                            continue block18;
                        }
                        case 1354569805: 
                    }
                    v38 = v5;
                    v45 = v50 = 2;
                    v46 = v4;
                    while (v4 < v50) {
                        v51 = v38.charAt(v46) + 68 + 132 - 127 - 79;
                        v38.setCharAt(v46, (char)((v51 & 0xC000) >> 14 | v51 << 2));
                        v5 = v38;
                        v4 = v46 + 1;
                        v45 = v50;
                        v46 = v4;
                    }
                    var51_17 = 1408708513;
                    go1395 = true;
                    continue;
                }
                if (go1395) {
                    go1395 = false;
                    switch ((var51_17 - 603433314 - 594688793 + 235085182 ^ 0x24240C77 ^ 0x527F860D) - 1701331961) {
                        case 123969253: {
                            var49_16 = v0.method_27523(v1, v2 - v3.method_1727(v38.toString()));
                            v12 = new StringBuilder().append(var49_16);
                            v13 = new StringBuilder("\ubc15\ubc15");
                            for (v35 = 0; v35 < 2; ++v35) {
                                v36 = v13.charAt(v35);
                                v37 = ((v36 & 0xFE00) >> 9 | v36 << 7) ^ 0xDE;
                                v13.setCharAt(v35, (char)(((v37 & 0xFFC0) >> 6 | v37 << 10) ^ 0xBE ^ 0xB8));
                            }
                            var14_14 = v12.append(v13.toString()).toString();
                            var51_17 = -1658283445;
                            go1172 = true;
                            continue block18;
                        }
                    }
                    var48_15 = v0.method_27523(v1, v2 - v3.method_1727(v38.toString()));
                    v39 = new StringBuilder().append(var48_15);
                    v41 = new StringBuilder("\ubffe\ubffe");
                    for (v40 = 0; v40 < 2; ++v40) {
                        v42 = v41.charAt(v40);
                        v43 = (v42 & 0xF000) >> 12 | v42 << 4;
                        v41.setCharAt(v40, (char)((((v43 & 0xFFFF) >> 0 | v43 << 16) ^ 0x2E) - 109 + 214));
                    }
                    var13_13 = v39.append(v41.toString()).toString();
                    var51_17 = -1847085331;
                    go1172 = true;
                    continue;
                }
                if (go1172) {
                    go1172 = false;
                    switch ((var51_17 + 1461182506 + 763144499 - 1329705160 ^ 0x721357D ^ 0x3D3FC1A0) - 2076331005) {
                        case -2124271774: {
                            if (this.mc.field_1772.method_1727(var14_14) > var12_12) {
                                v0 = this.mc.field_1772;
                                v1 = var14_14;
                                v2 = var12_12;
                                v3 = this.mc.field_1772;
                                v4 = 0;
                                v5 = new StringBuilder("\u8011\u8011");
                                var51_17 = -1622095889;
                                go1912 = true;
                                continue block18;
                            }
                            var51_17 = -1658283445;
                            go1172 = true;
                            continue block18;
                        }
                    }
                    var15_18 = this.mc.field_1772.method_1727(var13_13);
                    var16_19 = this.mc.field_1772.method_1727(var14_14);
                    v25 = this.mc.field_1772;
                    v22 = new StringBuilder("\u02c9\u02d9\u0359\ufdf8\u02e9\u02a9\u01f9\u0379\u0279\u02c9\u0259");
                    for (v20 = 0; v20 < 11; ++v20) {
                        v21 = v22.charAt(v20);
                        v23 = (v21 & '\u0000') >> 16 | v21 << 0;
                        v24 = ((v23 & 0xFFFF) >> 0 | v23 << 16) + 135;
                        v22.setCharAt(v20, (char)(((v24 & 0xFFF0) >> 4 | v24 << 12) + 57));
                    }
                    var17_20 = v25.method_1727(v22.toString());
                    var18_21 = 0;
                    if (this.an > 0L) {
                        var18_21 = (int)((System.currentTimeMillis() - this.an) / 1000L);
                        if (this.vb > 0) {
                            var18_21 = Math.min(var18_21, this.vb);
                        }
                    }
                    var19_22 = this.iww(var18_21);
                    if (this.vb > 0) {
                        var50_42 = this.iww(Math.max(0, this.vb - var18_21));
                        v11 = "-" + var50_42;
                    } else {
                        v8 = new StringBuilder("\u00f3\u00f3\u00e4\u00f3\u00f3");
                        for (v6 = 0; v6 < 5; ++v6) {
                            v7 = v8.charAt(v6) ^ 0x76;
                            v9 = (v7 & 0xE000) >> 13 | v7 << 3;
                            v10 = (v9 & 0xFFC0) >> 6 | v9 << 10;
                            v8.setCharAt(v6, (char)(((v10 & 0xE000) >> 13 | v10 << 3) - 88));
                        }
                        v11 = v8.toString();
                    }
                    var20_23 = v11;
                    var21_24 = this.mc.field_1772.method_1727(var19_22);
                    var22_25 = this.mc.field_1772.method_1727(var20_23);
                    var23_26 = 8 + var11_11;
                    var24_27 = Math.max(var17_20 + var23_26, Math.max(var15_18 + var23_26, var16_19));
                    var25_28 = var21_24 + 60 + var22_25;
                    var26_29 = Math.max(var8_8 + var9_9 + var10_10 + var24_27 + var8_8, var8_8 + var25_28 + var8_8);
                    var27_30 = var5_5 + 4 + var5_5 + 2 + var5_5;
                    var28_31 = Math.max(var27_30, var9_9);
                    var29_32 = 9;
                    var30_33 = var8_8 + var28_31 + 4 + var29_32 + var8_8;
                    var31_34 = this.xf.egw() ? this.xf.bd() : var3_3 - var26_29 - 5;
                    var32_35 = this.xf.egw() ? this.xf.fck() : var4_4 - var30_33 - 5;
                    v27 = new StringBuilder("\uffd0\u5fd4\u7fd4\udfd4\ubfd3\u1fd3\ubfd5");
                    for (v26 = 0; v26 < 7; ++v26) {
                        v28 = v27.charAt(v26);
                        v29 = ((v28 & 0xC000) >> 14 | v28 << 2) + 206;
                        v30 = ((v29 & 0xC000) >> 14 | v29 << 2) + 98;
                        v27.setCharAt(v26, (char)((v30 & 0xFFFE) >> 1 | v30 << 15));
                    }
                    HudRegistry.bhe(v27.toString(), var31_34, var32_35, var26_29, var30_33);
                    var33_36 = var31_34 + var8_8;
                    var34_37 = var32_35 + var8_8;
                    var35_38 = var31_34 + var26_29 - var8_8 - var11_11;
                    var36_39 = var34_37;
                    RenderState.sf();
                    var37_40 = this.mc.method_22683().method_4495();
                    var39_41 = 10.0 * var37_40;
                    BlurTexture.bbq(5, 9.0f);
                    DrawHelper.vhu(var2_2, (double)var31_34 * var37_40, (double)var32_35 * var37_40, (double)(var31_34 + var26_29) * var37_40, (double)(var32_35 + var30_33) * var37_40, var39_41, var39_41, var39_41, var39_41, er, uq, uq, 0.0);
                    v32 = new StringBuilder("\u0b76\u0ba6\u0cb6\u0b66\u0d16\u0c46\u0c16");
                    for (v31 = 0; v31 < 7; ++v31) {
                        v33 = v32.charAt(v31);
                        v34 = ((v33 & 0xFFFE) >> 1 | v33 << 15) - 243;
                        v32.setCharAt(v31, (char)(((v34 & 0xFFF8) >> 3 | v34 << 13) - 117 ^ 0x57));
                    }
                    FontBaker.uk(v32.toString(), (double)var35_38 * var37_40, (double)var36_39 * var37_40, (double)var11_11 * var37_40, fy);
                    RenderState.win();
                    if (this.be == null) {
                        var51_17 = 1330622477;
                        go458 = true;
                        continue;
                    }
                    var2_2.method_25290(class_10799.field_56883, this.be, var33_36, var34_37, 0.0f, 0.0f, var9_9, var9_9, var9_9, var9_9);
                    var51_17 = -2059816159;
                    go458 = true;
                    continue;
                }
                if (go458) {
                    go458 = false;
                    switch (var51_17 - 356011743 + 884412376 + 1969003267 - 1999411686 + 1946173972 + 748175647) {
                        case 227997014: {
                            var2_2.method_25294(var33_36, var34_37, var33_36 + var9_9, var34_37 + var9_9, -14803418);
                            var2_2.method_51427(il, var33_36 + (var9_9 - 16) / 2, var34_37 + (var9_9 - 16) / 2);
                            var51_17 = -2059816159;
                            go458 = true;
                            continue block18;
                        }
                    }
                    var41_43 = var33_36 + var9_9 + var10_10;
                    var42_44 = var34_37;
                    v14 = this.mc.field_1772;
                    v16 = new StringBuilder("\u17d7\u17e7\u1767\u0d37\u1837\u17f7\u0947\u17c7\u18c7\u17d7\u1867");
                    for (v15 = 0; v15 < 11; ++v15) {
                        v17 = v16.charAt(v15) - 215;
                        v18 = 0;
                        v18 = (v17 & 0xFE00) >> 9 | v17 << 7;
                        v16.setCharAt(v15, (char)((((v18 & 0xF800) >> 11 | v18 << 5) ^ 0x7A) - 156));
                    }
                    var2_2.method_51433(v14, v16.toString(), var41_43, var42_44, -5000269, false);
                    var2_2.method_51433(this.mc.field_1772, var13_13, var41_43, var42_44 + var5_5 + 4, -1, true);
                    var2_2.method_51433(this.mc.field_1772, var14_14, var41_43, var42_44 + var5_5 * 2 + 6, -5000269, false);
                    var43_45 = var32_35 + var30_33 - var8_8 - var29_32;
                    var44_46 = var43_45 + (var29_32 - var5_5) / 2 + 1;
                    var2_2.method_51433(this.mc.field_1772, var19_22, var31_34 + var8_8, var44_46, -1, false);
                    var2_2.method_51433(this.mc.field_1772, var20_23, var31_34 + var26_29 - var8_8 - var22_25, var44_46, -5000269, false);
                    var45_47 = var31_34 + var8_8 + var21_24 + 6;
                    var46_48 = var31_34 + var26_29 - var8_8 - var22_25 - 6;
                    if (var46_48 <= var45_47 + 8) {
                        var51_17 = -1788850670;
                        go1028 = true;
                        continue;
                    }
                    if (this.vb <= 0) {
                        var51_17 = -1788850670;
                        go1028 = true;
                        continue;
                    }
                    var47_49 = v19 = Math.min(1.0f, (float)var18_21 / (float)this.vb);
                    this.aix(var2_2, var45_47, var43_45, var46_48, var43_45 + var29_32, var47_49);
                    var51_17 = -1788850670;
                    go1028 = true;
                    continue;
                }
                if (!go1028) break block42;
                go1028 = false;
                switch ((var51_17 + 746460453 - 1468108580 + 902770967 ^ 0x754EA38F) + 1072125684 - 1952199943) {
                    case -2066568087: {
                        var47_49 = v19 = 0.0f;
                        this.aix(var2_2, var45_47, var43_45, var46_48, var43_45 + var29_32, var47_49);
                        var13_13 = var6_6;
                        var14_14 = var7_7;
                        var51_17 = -1788850670;
                        go1028 = true;
                        continue block18;
                    }
                }
                break;
            }
            return;
        }
    }

    public void aix(class_332 var1, int var2, int var3, int var4, int var5, float var6) {
        int var30 = -991845005;
        int var7 = var4 - var2;
        int var8 = var5 - var3;
        var30 = var7 > 0 && var8 > 0 ? 1662396276 : 1804741969;
        switch (var30 + 2078537771 - 1178720531 + 656254864 ^ 0x7718B014 ^ 0x48149613 ^ 0x5E4ACFB9) {
            case -1458103737: {
                return;
            }
        }
        int var9 = Math.min(32, Math.max(8, var7 / 3));
        float var10 = (float)var7 / (float)var9;
        int var11 = var3 + var8 / 2;
        int var12 = var8 / 2;
        float var13 = System.currentTimeMillis() - this.an;
        if (var13 < 0.0f) {
            var13 = 0.0f;
        }
        float var14 = var13 / 500.0f % 1.0f;
        float var15 = (float)Math.exp(-var14 * 4.5f);
        float var16 = var13 / 500.0f / 4.0f % 1.0f;
        float var17 = (float)Math.exp(-var16 * 2.0f) * 0.7f;
        float var18 = Math.min(1.0f, 0.35f + var15 * 0.55f + var17);
        int var19 = 0;
        block6: while (true) {
            var30 = 1154899824;
            block7: while (true) {
                switch (((var30 + 2056279641 ^ 0x2FA6EEA3) + 588339056 ^ 0x7B3F0C07) - 337916808 ^ 0x194248CC) {
                    case -1383545959: {
                        if (var19 < var9) {
                            float var20 = (float)var19 / (float)Math.max(1, var9 - 1);
                            float var21 = (float)Math.sin((double)var20 * Math.PI);
                            var21 = 0.45f + 0.55f * var21;
                            float var22 = var13 / 500.0f * (float)Math.PI * 2.0f + (float)var19 * 0.35f;
                            float var23 = 0.75f + 0.25f * (float)Math.sin(var22);
                            float var24 = 0.2f + 0.8f * var21 * var23 * var18;
                            int var25 = (int)Math.max(1.0f, var24 * (float)var12);
                            int var26 = var2 + (int)((float)var19 * var10);
                            int var27 = (int)Math.max(1.0f, var10 - 1.0f);
                            boolean var28 = ((float)var19 + 0.5f) / (float)var9 <= var6;
                            int var29 = var28 ? -14829228 : -11316397;
                            var1.method_25294(var26, var11 - var25, var26 + var27, var11 + var25, var29);
                            ++var19;
                            continue block6;
                        }
                        var30 = -816143626;
                        continue block7;
                    }
                }
                break;
            }
            break;
        }
    }

    public void rq() {
        this.aa(this.dw, this.zqe);
    }

    public void vs(class_1011 nativeImage) {
        class_2960 object;
        int n2 = -365560683;
        try {
            SpotifyHud ku2 = this;
            ++ku2.yw;
            StringBuilder stringBuilder3 = new StringBuilder("*187365");
            for (int n4 = 0; n4 < 7; ++n4) {
                stringBuilder3.setCharAt(n4, (char)((stringBuilder3.charAt(n4) ^ 0xD5 ^ 0x39 ^ 0x68) - 101 + 34));
            }
            String object4 = stringBuilder3.toString();
            Integer object5 = this.yw;
            StringBuilder stringBuilder4 = new StringBuilder();
            StringBuilder stringBuilder5 = new StringBuilder("[T7X=>MgEZXg");
            for (int n5 = 0; n5 < 12; ++n5) {
                stringBuilder5.setCharAt(n5, (char)((stringBuilder5.charAt(n5) + 132 ^ 0x84) - 61 - 1 ^ 0x6E));
            }
            object = class_2960.method_60655((String)object4, (String)stringBuilder4.append(stringBuilder5.toString()).append(object5).toString());
            class_1043 nativeImageBackedTexture = new class_1043(() -> {
                StringBuilder sbl = new StringBuilder("\uc0ae\u00ae\uc0a9\u00af\u40a8\u80ab\u40ac\uc0b5\u40aa\u80ae\u00af");
                for (int n2l = 0; n2l < 11; ++n2l) {
                    int n3l = sbl.charAt(n2l) - 24 ^ 0xB1;
                    int n4l = (n3l & 0xF800) >> 11 | n3l << 5;
                    sbl.setCharAt(n2l, (char)(((n4l & 0xFFF8) >> 3 | n4l << 13) ^ 0xEC));
                }
                return sbl.toString();
            }, nativeImage);
            this.mc.method_1531().method_4616(object, (class_1044)nativeImageBackedTexture);
            if (this.be != null) {
                this.mc.method_1531().method_4615(this.be);
            }
            n2 = -1102034254;
        }
        catch (Exception exception) {
            PrintStream object3 = System.out;
            String object2 = exception.getMessage();
            StringBuilder stringBuilder2 = new StringBuilder();
            int n3 = 0;
            StringBuilder stringBuilder = new StringBuilder("\u02d8\u0298\u0380\u0378\u03a0\u0348\u0330\u03c8\u0240\u03a8\u0320\u02e8\u0100\u03a0\u0328\u03c0\u03a0\u03a8\u0390\u0328\u0100\u0390\u0328\u0338\u0348\u0398\u03a0\u0328\u0390\u0100\u0330\u0308\u0348\u0360\u0328\u0320\u01d0\u0100");
            while (true) {
                if (n3 >= 38) {
                    object3.println(stringBuilder2.append(stringBuilder.toString()).append((Object)object2).toString());
                    this.be = null;
                    return;
                }
                char object6 = stringBuilder.charAt(n3);
                int n6 = (object6 & 0xFC00) >> 10 | object6 << 6;
                int n7 = (n6 & 0xFFF0) >> 4 | n6 << 12;
                int n8 = (n7 & 0xFFFF) >> 0 | n7 << 16;
                int n9 = (n8 & 0xFFF0) >> 4 | n8 << 12;
                stringBuilder.setCharAt(n3, (char)((n9 & 0xFFFE) >> 1 | n9 << 15));
                ++n3;
            }
        }
        block8: while (true) {
            switch ((n2 + 1680142369 + 1871473311 - 1148284283 ^ 0x7B5A4455) + 1449615300 + 1653211457) {
                default: {
                    this.be = object;
                    n2 = 2071395962;
                    continue block8;
                }
                case 719196399: 
            }
            break;
        }
    }

    static {
        ri = -14829228;
        cj = -1;
        tc = -5000269;
        bg = -11316397;
        to = 32;
        StringBuilder var10001 = new StringBuilder("\ufff9\uff91\uffcd\uffcc\uffc1\uffcd\uffce\ufff7\uffff\uff98\uff98\uffed\uffc7\uffc6\uffc2\uffc7\uffc6\uff97\uffcc\ufff1\uffcd\ufff6\uffcb\uffcc\ufff5\uffb2\uff9f\uffb2\ufff9\uffe1\uffdb\uffc1\uffc6\ufff7\uffcf\uff8c\uffe6\ufff7\uffda\uffc6\uff8c\uff97\uffcc\ufff1\uffcd\ufff6\uffcb\uffcc\ufff5\uffff\uff98\uff98\uffe7\uffe6\uff94\uff9a\uff99\uffb2\uffb6\uffc0\uffb2\uff9f\uffb2\uffb5\uffb5\uff99\uffb2\uffc6\uffc0\uffdb\uffb2\uffd9\uffb2\uff93\ufff6\ufff6\uff8f\uffe6\uffdb\uffc2\ufff7\uffb2\uff8f\uff93\uffc1\uffc1\ufff7\uffcf\ufff0\uffce\uffdb\uffec\ufff3\uffcf\ufff7\uffb2\uffe1\uffdb\uffc1\uffc6\ufff7\uffcf\uff8c\uffe0\uffc7\uffcc\uffc6\uffcb\uffcf\ufff7\uff8c\uffe5\uffcb\uffcc\ufff6\uffcd\uffc5\uffc1\uffe0\uffc7\uffcc\uffc6\uffcb\uffcf\ufff7\uff99\uffb2\uffb6\ufff3\uffc1\uffe6\ufff3\uffc1\uffc9\uff95\ufff7\uffcc\ufff7\uffc0\uffcb\ufff1\uffb2\uff9f\uffb2\uff8a\ufff9\uffe1\uffdb\uffc1\uffc6\ufff7\uffcf\uff8c\uffe5\uffcb\uffcc\ufff6\uffcd\uffc5\uffc1\uffe0\uffc7\uffcc\uffc6\uffcb\uffcf\ufff7\uffe1\uffdb\uffc1\uffc6\ufff7\uffcf\uff97\uffda\uffc6\ufff7\uffcc\uffc1\uffcb\uffcd\uffcc\uffc1\uffff\uff8c\uff95\ufff7\uffc6\uffef\ufff7\uffc6\uffca\uffcd\ufff6\uffc1\uff8a\uff8b\uffb2\uffde\uffb2\uffe5\uffca\ufff7\uffc0\ufff7\uff8f\uffed\ufff0\uffc8\ufff7\ufff1\uffc6\uffb2\uffd9\uffb2\uffb6\ufffd\uff8c\uffec\ufff3\uffcf\ufff7\uffb2\uff8f\ufff7\uffc3\uffb2\uffb5\uff93\uffc1\uffe6\ufff3\uffc1\uffc9\uffb5\uffb2\uff8f\ufff3\uffcc\ufff6\uffb2\uffb6\ufffd\uff8c\uff95\ufff7\uffc6\uffe2\ufff3\uffc0\ufff3\uffcf\ufff7\uffc6\ufff7\uffc0\uffc1\uff8a\uff8b\uff8c\uff91\uffcd\uffc7\uffcc\uffc6\uffb2\uff8f\ufff7\uffc3\uffb2\uff83\uffb2\uff8f\ufff3\uffcc\ufff6\uffb2\uffb6\ufffd\uff8c\uff95\ufff7\uffc6\uffe2\ufff3\uffc0\ufff3\uffcf\ufff7\uffc6\ufff7\uffc0\uffc1\uff8a\uff8b\ufff9\uff82\uffff\uff8c\uffe2\ufff3\uffc0\ufff3\uffcf\ufff7\uffc6\ufff7\uffc0\uffe6\uffdb\uffc2\ufff7\uff8c\uffec\ufff3\uffcf\ufff7\uffb2\uff8f\ufff7\uffc3\uffb2\uffb5\uffeb\uff93\uffc1\uffdb\uffcc\ufff1\uffed\uffc2\ufff7\uffc0\ufff3\uffc6\uffcb\uffcd\uffcc\ufff2\uff83\uffb5\uffb2\uffdf\uff8b\ufff9\uff82\uffff\uff99\uffb2\ufff4\uffc7\uffcc\ufff1\uffc6\uffcb\uffcd\uffcc\uffb2\uff93\uffc5\ufff3\uffcb\uffc6\uff8a\uffb6\uffe5\uffcb\uffcc\uffe0\uffc6\uffe6\ufff3\uffc1\uffc9\uff8e\uffb2\uffb6\uffe0\ufff7\uffc1\uffc7\uffce\uffc6\uffe6\uffdb\uffc2\ufff7\uff8b\uffb2\uffd9\uffb2\uffb6\ufff3\uffc1\uffe6\ufff3\uffc1\uffc9\uffb2\uff9f\uffb2\uffb6\ufff3\uffc1\uffe6\ufff3\uffc1\uffc9\uff95\ufff7\uffcc\ufff7\uffc0\uffcb\ufff1\uff8c\uffef\ufff3\uffc9\ufff7\uff95\ufff7\uffcc\ufff7\uffc0\uffcb\ufff1\uffef\ufff7\uffc6\uffca\uffcd\ufff6\uff8a\uffb6\uffe0\ufff7\uffc1\uffc7\uffce\uffc6\uffe6\uffdb\uffc2\ufff7\uff8b\uff99\uffb2\uffb6\uffcc\ufff7\uffc6\uffe6\ufff3\uffc1\uffc9\uffb2\uff9f\uffb2\uffb6\ufff3\uffc1\uffe6\ufff3\uffc1\uffc9\uff8c\uffeb\uffcc\uffc4\uffcd\uffc9\ufff7\uff8a\uffb6\uffcc\uffc7\uffce\uffce\uff8e\uffb2\uff92\uff8a\uffb6\uffe5\uffcb\uffcc\uffe0\uffc6\uffe6\ufff3\uffc1\uffc9\uff8b\uff8b\uff99\uffb2\uffb6\uffcc\ufff7\uffc6\uffe6\ufff3\uffc1\uffc9\uff8c\uffe5\ufff3\uffcb\uffc6\uff8a\uff8f\uff83\uff8b\uffb2\uffde\uffb2\uffed\uffc7\uffc6\uff8f\uffec\uffc7\uffce\uffce\uff99\uffb2\uffb6\uffcc\ufff7\uffc6\uffe6\ufff3\uffc1\uffc9\uff8c\uffe0\ufff7\uffc1\uffc7\uffce\uffc6\uffb2\uffdf\uff99\uffb2\ufff9\uffe5\uffcb\uffcc\ufff6\uffcd\uffc5\uffc1\uff8c\uffef\ufff7\ufff6\uffcb\ufff3\uff8c\uff91\uffcd\uffcc\uffc6\uffc0\uffcd\uffce\uff8c\uff95\uffce\uffcd\ufff0\ufff3\uffce\uffe1\uffdb\uffc1\uffc6\ufff7\uffcf\uffef\ufff7\ufff6\uffcb\ufff3\uffe6\uffc0\ufff3\uffcc\uffc1\uffc2\uffcd\uffc0\uffc6\uff91\uffcd\uffcc\uffc6\uffc0\uffcd\uffce\uffc1\uffe1\ufff7\uffc1\uffc1\uffcb\uffcd\uffcc\uffef\ufff3\uffcc\ufff3\ufff5\ufff7\uffc0\uff8e\uffb2\uffe5\uffcb\uffcc\ufff6\uffcd\uffc5\uffc1\uff8c\uffef\ufff7\ufff6\uffcb\ufff3\uff8c\uff91\uffcd\uffcc\uffc6\uffc0\uffcd\uffce\uff8e\uffb2\uff91\uffcd\uffcc\uffc6\ufff7\uffcc\uffc6\uffe6\uffdb\uffc2\ufff7\uff9f\uffe5\uffcb\uffcc\ufff6\uffcd\uffc5\uffc1\uffe0\uffc7\uffcc\uffc6\uffcb\uffcf\ufff7\uffff\uffb2\uffde\uffb2\uffed\uffc7\uffc6\uff8f\uffec\uffc7\uffce\uffce\uff99\uffb2\uffb6\uffcf\ufff5\uffc0\uffb2\uff9f\uffb2\uff93\uffc5\ufff3\uffcb\uffc6\uffb2\uff8a\ufff9\uffe5\uffcb\uffcc\ufff6\uffcd\uffc5\uffc1\uff8c\uffef\ufff7\ufff6\uffcb\ufff3\uff8c\uff91\uffcd\uffcc\uffc6\uffc0\uffcd\uffce\uff8c\uff95\uffce\uffcd\ufff0\ufff3\uffce\uffe1\uffdb\uffc1\uffc6\ufff7\uffcf\uffef\ufff7\ufff6\uffcb\ufff3\uffe6\uffc0\ufff3\uffcc\uffc1\uffc2\uffcd\uffc0\uffc6\uff91\uffcd\uffcc\uffc6\uffc0\uffcd\uffce\uffc1\uffe1\ufff7\uffc1\uffc1\uffcb\uffcd\uffcc\uffef\ufff3\uffcc\ufff3\ufff5\ufff7\uffc0\uffff\uff98\uff98\uffe0\ufff7\uffc3\uffc7\ufff7\uffc1\uffc6\uff93\uffc1\uffdb\uffcc\ufff1\uff8a\uff8b\uff8b\uffb2\uff8a\ufff9\uffe5\uffcb\uffcc\ufff6\uffcd\uffc5\uffc1\uff8c\uffef\ufff7\ufff6\uffcb\ufff3\uff8c\uff91\uffcd\uffcc\uffc6\uffc0\uffcd\uffce\uff8c\uff95\uffce\uffcd\ufff0\ufff3\uffce\uffe1\uffdb\uffc1\uffc6\ufff7\uffcf\uffef\ufff7\ufff6\uffcb\ufff3\uffe6\uffc0\ufff3\uffcc\uffc1\uffc2\uffcd\uffc0\uffc6\uff91\uffcd\uffcc\uffc6\uffc0\uffcd\uffce\uffc1\uffe1\ufff7\uffc1\uffc1\uffcb\uffcd\uffcc\uffef\ufff3\uffcc\ufff3\ufff5\ufff7\uffc0\uffff\uff8b\uff99\uffb2\uffb6\uffc1\uffb2\uff9f\uffb2\uffb6\uffcc\uffc7\uffce\uffce\uff99\uffb2\ufff4\uffcd\uffc0\ufff7\ufff3\ufff1\uffca\uffb2\uff8a\uffb6\uffc1\ufff7\uffc1\uffc1\uffb2\uffcb\uffcc\uffb2\uffb6\uffcf\ufff5\uffc0\uff8c\uff95\ufff7\uffc6\uffe1\ufff7\uffc1\uffc1\uffcb\uffcd\uffcc\uffc1\uff8a\uff8b\uff8b\uffb2\uffd9\uffb2\uffcb\ufff4\uffb2\uff8a\uffb6\uffc1\ufff7\uffc1\uffc1\uff8c\uffe1\uffcd\uffc7\uffc0\ufff1\ufff7\uff93\uffc2\uffc2\uffe7\uffc1\ufff7\uffc0\uffef\uffcd\ufff6\ufff7\uffce\uffeb\ufff6\uffb2\uff8f\uffce\uffcb\uffc9\ufff7\uffb2\uffb5\uff88\uffc1\uffc2\uffcd\uffc6\uffcb\ufff4\uffdb\uff88\uffb5\uff8b\uffb2\uffd9\uffb2\uffb6\uffc1\uffb2\uff9f\uffb2\uffb6\uffc1\ufff7\uffc1\uffc1\uff99\uffb2\ufff0\uffc0\ufff7\ufff3\uffc9\uffb2\uffdf\uffb2\uffdf\uff99\uffb2\uffcb\ufff4\uffb2\uff8a\uffb6\uffc1\uff8b\uffb2\uffd9\uffb2\uffb6\uffc6\uffce\uffb2\uff9f\uffb2\uffb6\uffc1\uff8c\uff95\ufff7\uffc6\uffe6\uffcb\uffcf\ufff7\uffce\uffcb\uffcc\ufff7\uffe2\uffc0\uffcd\uffc2\ufff7\uffc0\uffc6\uffcb\ufff7\uffc1\uff8a\uff8b\uff99\uffb2\uffb6\uffc2\uffcb\uffb2\uff9f\uffb2\uffb6\uffc1\uff8c\uff95\ufff7\uffc6\uffe2\uffce\ufff3\uffdb\ufff0\ufff3\ufff1\uffc9\uffeb\uffcc\ufff4\uffcd\uff8a\uff8b\uff99\uffb2\uffb6\uffcf\uffc2\uffb2\uff9f\uffb2\uff93\uffc5\ufff3\uffcb\uffc6\uffb2\uff8a\uffb6\uffc1\uff8c\uffe6\uffc0\uffdb\uff95\ufff7\uffc6\uffef\ufff7\ufff6\uffcb\ufff3\uffe2\uffc0\uffcd\uffc2\ufff7\uffc0\uffc6\uffcb\ufff7\uffc1\uff93\uffc1\uffdb\uffcc\ufff1\uff8a\uff8b\uff8b\uffb2\uff8a\ufff9\uffe5\uffcb\uffcc\ufff6\uffcd\uffc5\uffc1\uff8c\uffef\ufff7\ufff6\uffcb\ufff3\uff8c\uff91\uffcd\uffcc\uffc6\uffc0\uffcd\uffce\uff8c\uff95\uffce\uffcd\ufff0\ufff3\uffce\uffe1\uffdb\uffc1\uffc6\ufff7\uffcf\uffef\ufff7\ufff6\uffcb\ufff3\uffe6\uffc0\ufff3\uffcc\uffc1\uffc2\uffcd\uffc0\uffc6\uff91\uffcd\uffcc\uffc6\uffc0\uffcd\uffce\uffc1\uffe1\ufff7\uffc1\uffc1\uffcb\uffcd\uffcc\uffef\ufff7\ufff6\uffcb\ufff3\uffe2\uffc0\uffcd\uffc2\ufff7\uffc0\uffc6\uffcb\ufff7\uffc1\uffff\uff8b\uff99\uffb2\uffcb\ufff4\uffb2\uff8a\uffb6\uffcf\uffc2\uff8c\uffe6\uffcb\uffc6\uffce\ufff7\uff8b\uffb2\uffd9\uffb2\uffb6\uffc0\uffb2\uff9f\uffb2\uffb5\uffe1\uffef\uffe6\uff91\uffde\uffb5\uffb2\uff89\uffb2\uffb6\uffcf\uffc2\uff8c\uff93\uffc0\uffc6\uffcb\uffc1\uffc6\uffb2\uff89\uffb2\uffb5\uffb2\uff8f\uffb2\uffb5\uffb2\uff89\uffb2\uffb6\uffcf\uffc2\uff8c\uffe6\uffcb\uffc6\uffce\ufff7\uffb2\uff89\uffb2\uffb5\uffde\uffb5\uffb2\uff89\uffb2\ufff9\uffcb\uffcc\uffc6\uffff\uffb6\uffc6\uffce\uff8c\uffe2\uffcd\uffc1\uffcb\uffc6\uffcb\uffcd\uffcc\uff8c\uffe6\uffcd\uffc6\ufff3\uffce\uffef\uffcb\uffce\uffce\uffcb\uffc1\ufff7\ufff1\uffcd\uffcc\ufff6\uffc1\uffb2\uff89\uffb2\uffb5\uffde\uffb5\uffb2\uff89\uffb2\ufff9\uffcb\uffcc\uffc6\uffff\uffb6\uffc6\uffce\uff8c\uff97\uffcc\ufff6\uffe6\uffcb\uffcf\ufff7\uff8c\uffe6\uffcd\uffc6\ufff3\uffce\uffef\uffcb\uffce\uffce\uffcb\uffc1\ufff7\ufff1\uffcd\uffcc\ufff6\uffc1\uffb2\uff89\uffb2\uffb5\uffde\uffb5\uffb2\uff89\uffb2\uffb6\uffc2\uffcb\uff8c\uffe2\uffce\ufff3\uffdb\ufff0\ufff3\ufff1\uffc9\uffe1\uffc6\ufff3\uffc6\uffc7\uffc1\uffb2\uffdf\uffb2\uffdf\uffb2\uffdf\uffb2\ufff1\ufff3\uffc6\ufff1\uffca\uffb2\uffd9\uffb2\uffdf\uff99\uffb2\uffcb\ufff4\uffb2\uff8a\uffb6\uffc0\uffb2\uff8f\ufff7\uffc3\uffb2\uffb5\uffb5\uff8b\uffb2\uffd9\uffb2\uffb6\uffc6\uffb2\uff9f\uffb2\uff8a\uff95\ufff7\uffc6\uff8f\uffe2\uffc0\uffcd\ufff1\ufff7\uffc1\uffc1\uffb2\uffc1\uffc2\uffcd\uffc6\uffcb\ufff4\uffdb\uffb2\uff8f\uff97\uff93\uffb2\uffe1\uffcb\uffce\ufff7\uffcc\uffc6\uffce\uffdb\uff91\uffcd\uffcc\uffc6\uffcb\uffcc\uffc7\ufff7\uffb2\uffde\uffb2\uffe5\uffca\ufff7\uffc0\ufff7\uff8f\uffed\ufff0\uffc8\ufff7\ufff1\uffc6\uffb2\uffd9\uffb6\ufffd\uff8c\uffef\ufff3\uffcb\uffcc\uffe5\uffcb\uffcc\ufff6\uffcd\uffc5\uffe6\uffcb\uffc6\uffce\ufff7\uffb2\uff8f\uffcf\ufff3\uffc6\ufff1\uffca\uffb2\uffb5\uffb2\uff8f\uffb2\uffb5\uffdf\uff8b\uff8c\uffef\ufff3\uffcb\uffcc\uffe5\uffcb\uffcc\ufff6\uffcd\uffc5\uffe6\uffcb\uffc6\uffce\ufff7\uff99\uffb2\uffcb\ufff4\uffb2\uff8a\uffb6\uffc6\uff8b\uffb2\uffd9\uffb2\uffb6\uffc0\uffb2\uff9f\uffb2\uffb5\uffe6\uffeb\uffe6\uffee\uff97\uffde\uffb5\uffb2\uff89\uffb2\uffb6\uffc6\uffb2\uffdf\uffb2\uffdf\uff99\uffb2\uffcb\ufff4\uffb2\uff8a\uffb6\uffc0\uffb2\uff8f\uffcc\ufff7\uffb2\uffb5\uffb5\uff8b\uffb2\uffd9\uffb2\uffe5\uffc0\uffcb\uffc6\ufff7\uff8f\uffed\uffc7\uffc6\uffc2\uffc7\uffc6\uffb2\uffb6\uffc0\uffb2\uffdf");
        for (int var10000 = 0; var10000 < 1584; ++var10000) {
            char var2 = var10001.charAt(var10000);
            char var5 = (char)(((((((var2 & '\u0000') >> 16 | var2 << 0) ^ 0x2A) + 136 & 0xFFE0) >> 5 | (((var2 & '\u0000') >> 16 | var2 << 0) ^ 0x2A) + 136 << 11) & 0xF800) >> 11 | (((((var2 & '\u0000') >> 16 | var2 << 0) ^ 0x2A) + 136 & 0xFFE0) >> 5 | (((var2 & '\u0000') >> 16 | var2 << 0) ^ 0x2A) + 136 << 11) << 5);
            var10001.setCharAt(var10000, (char)(((((((var2 & '\u0000') >> 16 | var2 << 0) ^ 0x2A) + 136 & 0xFFE0) >> 5 | (((var2 & '\u0000') >> 16 | var2 << 0) ^ 0x2A) + 136 << 11) & 0xF800) >> 11 | (((((var2 & '\u0000') >> 16 | var2 << 0) ^ 0x2A) + 136 & 0xFFE0) >> 5 | (((var2 & '\u0000') >> 16 | var2 << 0) ^ 0x2A) + 136 << 11) << 5));
        }
        ef = var10001.toString();
        cqx = 2500L;
        rr = 5000L;
        er = new KryptonColor(18, 18, 24, 190);
        uq = new KryptonColor(0, 0, 0, 0);
        fy = new KryptonColor(29, 185, 84, 255);
        il = new class_1799((class_1935)class_1802.field_23984);
    }
}

