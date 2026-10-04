/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  net.minecraft.class_332
 */
package kr;

import com.mojang.blaze3d.systems.RenderSystem;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.List;
import kr.BoundsSetting;
import kr.DrawHelper;
import kr.EventHandler;
import kr.FontRenderer;
import kr.GlBatch;
import kr.HudDragHandler;
import kr.HudRegistry;
import kr.HudRenderEvent;
import kr.KryptonColor;
import kr.Module;
import kr.ModuleCategory;
import kr.MouseEvent;
import kr.NumberSetting;
import kr.RenderPassHook;
import kr.RenderState;
import net.minecraft.class_332;

public class Spotify
extends Module {
    public BoundsSetting ya;
    public NumberSetting sc;
    private static final int OS_LINUX = 0;
    private static final int OS_MAC = 1;
    private static final int OS_WIN = 2;
    private static final int OS_OTHER = 3;
    private static final int OS;
    private static final String MAC_SCRIPT = "if application \"Spotify\" is running then\ntell application \"Spotify\"\nset st to (player state as string)\nif st is \"playing\" or st is \"paused\" then\nreturn st & \"|||\" & (name of current track) & \"|||\" & (artist of current track)\nelse\nreturn \"Stopped|||Nothing playing|||Spotify\"\nend if\nend tell\nelse\nreturn \"Stopped|||Nothing playing|||Spotify\"\nend if";
    private static final String WIN_SCRIPT = "$ErrorActionPreference = 'Stop'\nAdd-Type -AssemblyName System.Runtime.WindowsRuntime\n$null = [Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager, Windows.Media.Control, ContentType = WindowsRuntime]\n$asTaskGeneric = ([System.WindowsRuntimeSystemExtensions].GetMethods() | Where-Object { $_.Name -eq 'AsTask' -and $_.GetParameters().Count -eq 1 -and $_.GetParameters()[0].ParameterType.Name -eq 'IAsyncOperation`1' })[0]\n$asTask = $asTaskGeneric.MakeGenericMethod([Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager])\n$netTask = $asTask.Invoke($null, @([Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager]::RequestAsync()))\n$netTask.Wait(-1) | Out-Null\n$mgr = $netTask.Result\n$s = $mgr.GetSessions() | Where-Object { $_.SourceAppUserModelId -like '*Spotify*' } | Select-Object -First 1\nif ($s) {\n  $info = $s.TryGetMediaPropertiesAsync().GetAwaiter().GetResult()\n  $st = $s.GetPlaybackInfo().PlaybackStatus.ToString()\n  Write-Output (\"{0}|||{1}|||{2}\" -f $st, $info.Title, $info.Artist)\n} else {\n  Write-Output \"Stopped|||Nothing playing|||Spotify\"\n}\n";
    private Path winScriptPath;
    private int linuxMode = 0;
    private long lastFrame = 0L;
    private long pauseUntil = 0L;
    private double scrollPos = 0.0;
    private int scrollDir = 1;
    private String scrollKey = "";
    public volatile String title = "";
    public volatile String artist = "";
    public volatile boolean playing = false;
    public volatile boolean detected = false;
    private final List<String[]> queue = new ArrayList<String[]>();
    private int queueIndex = -1;
    private Thread poller;
    private volatile boolean run;

    public Spotify() {
        super("Spotify", "Shows the song currently playing on Spotify (Linux/macOS/Windows) with playback controls", -1, ModuleCategory.CLIENT);
        this.ya = new BoundsSetting("Position");
        this.ya.zyv = 50;
        this.ya.jcu = 50;
        this.ya.la = 50;
        this.ya.uf = 50;
        this.sc = new NumberSetting("Scale", 0.4, 2.0, 0.75, 0.05);
        this.addSettings(this.ya, this.sc);
        this.queue.add(new String[]{"Nothing playing", "Spotify"});
        this.queueIndex = 0;
        HudRegistry.jkv("Spotify", (var1, var2) -> this.ya.rpo((int)var1, (int)var2));
    }

    @Override
    public void onEnable() {
        super.onEnable();
        this.run = true;
        this.poller = new Thread(this::pollLoop, "krypton-spotify");
        this.poller.setDaemon(true);
        this.poller.start();
    }

    @Override
    public void onDisable() {
        super.onDisable();
        this.run = false;
        if (this.poller != null) {
            this.poller.interrupt();
            this.poller = null;
        }
    }

    private void pollLoop() {
        while (this.run) {
            if (!this.isEnabled() || this.mc.field_1687 == null) {
                try {
                    Thread.sleep(500L);
                    continue;
                }
                catch (InterruptedException var3) {
                    return;
                }
            }
            try {
                this.detectOnce();
            }
            catch (Throwable var2) {
                this.detected = false;
                this.title = "Spotify not detected";
                this.artist = "";
                this.playing = false;
            }
            try {
                Thread.sleep(2000L);
            }
            catch (InterruptedException var3) {
                return;
            }
        }
    }

    private void detectOnce() throws Exception {
        String line;
        switch (OS) {
            case 1: {
                line = this.runCommand(new String[]{"osascript", "-e", MAC_SCRIPT});
                break;
            }
            case 2: {
                line = this.runCommand(new String[]{"powershell", "-NoProfile", "-ExecutionPolicy", "Bypass", "-File", this.ensureWindowsScript()});
                break;
            }
            default: {
                String[] direct = new String[]{"playerctl", "--player=spotify,spotifyd,%any", "metadata", "--format", "{{status}}|||{{title}}|||{{artist}}"};
                String[] bridged = new String[]{"flatpak-spawn", "--host", "playerctl", "--player=spotify,spotifyd,%any", "metadata", "--format", "{{status}}|||{{title}}|||{{artist}}"};
                line = null;
                if (this.linuxMode != 2) {
                    try {
                        line = this.runCommand(direct);
                    }
                    catch (Throwable throwable) {
                        // empty catch block
                    }
                    if (line == null || line.isBlank()) {
                        if (this.linuxMode == 1) {
                            this.linuxMode = 0;
                        }
                    } else {
                        this.linuxMode = 1;
                    }
                }
                if (line != null && !line.isBlank() || this.linuxMode == 1) break;
                try {
                    line = this.runCommand(bridged);
                    if (line == null || line.isBlank()) break;
                    this.linuxMode = 2;
                    break;
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
        }
        if (line == null || line.isBlank()) {
            this.detected = false;
            this.title = "Nothing playing";
            this.artist = "Spotify";
            this.playing = false;
            return;
        }
        String[] parts = line.split("\\|\\|\\|");
        if (parts.length < 3) {
            return;
        }
        String status = parts[0].trim();
        String title = parts[1].trim();
        String artist = parts[2].trim();
        if (title.isEmpty()) {
            title = "Nothing playing";
        }
        if (artist.isEmpty()) {
            artist = "Spotify";
        }
        this.detected = true;
        this.playing = "Playing".equalsIgnoreCase(status);
        if (!title.equals(this.title)) {
            this.title = title;
            this.artist = artist;
            this.queue.add(new String[]{title, artist});
            if (this.queue.size() > 20) {
                this.queue.remove(0);
            }
            this.queueIndex = this.queue.size() - 1;
        } else {
            this.artist = artist;
        }
    }

    private String runCommand(String[] cmd) throws Exception {
        ProcessBuilder pb = new ProcessBuilder(cmd);
        pb.redirectErrorStream(true);
        Process p = pb.start();
        StringBuilder out = new StringBuilder();
        try (BufferedReader r = new BufferedReader(new InputStreamReader(p.getInputStream(), StandardCharsets.UTF_8));){
            String l;
            while ((l = r.readLine()) != null) {
                if (out.length() > 0) {
                    out.append('\n');
                }
                out.append(l);
            }
        }
        p.waitFor();
        return out.toString().trim();
    }

    private synchronized String ensureWindowsScript() throws Exception {
        if (this.winScriptPath == null) {
            this.winScriptPath = Files.createTempFile("krypton-spotify", ".ps1", new FileAttribute[0]);
            Files.write(this.winScriptPath, WIN_SCRIPT.getBytes(StandardCharsets.UTF_8), new OpenOption[0]);
            this.winScriptPath.toFile().deleteOnExit();
        }
        return this.winScriptPath.toAbsolutePath().toString();
    }

    private String[] shown() {
        String[] stringArray;
        int idx = Math.max(0, Math.min(this.queueIndex, this.queue.size() - 1));
        if (this.queue.isEmpty()) {
            String[] stringArray2 = new String[2];
            stringArray2[0] = "Nothing playing";
            stringArray = stringArray2;
            stringArray2[1] = "Spotify";
        } else {
            stringArray = this.queue.get(idx);
        }
        return stringArray;
    }

    private String truncate(String s, float maxFbPx) {
        if (s == null) {
            return "";
        }
        Object out = s;
        while (((String)out).length() > 3 && (float)FontRenderer.nkq().vzf((String)out) > maxFbPx) {
            out = ((String)out).substring(0, ((String)out).length() - 4) + "\u2026";
        }
        return out;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @EventHandler
    public void pb(HudRenderEvent var1) {
        if (this.mc.field_1687 == null || this.mc.field_1724 == null) {
            return;
        }
        class_332 var2 = var1.sqx;
        double scale = this.mc.method_22683().method_4495();
        float s = this.sc.ati();
        int w = 150;
        int h = 38;
        int px = this.ya.egw() ? this.ya.bd() : 50;
        int py = this.ya.egw() ? this.ya.fck() : 50;
        float x = (float)px * (float)scale;
        float y = (float)py * (float)scale;
        float fw = (float)w * s * (float)scale;
        float fh = (float)h * s * (float)scale;
        boolean inChat = HudDragHandler.ti();
        if (!inChat && !this.ya.egw()) {
            HudRegistry.nf().remove("Spotify");
            HudRegistry.kkt().remove("Spotify");
            return;
        }
        HudRegistry.bhe("Spotify", px, py, (int)((float)w * s), (int)((float)h * s));
        KryptonColor bg = new KryptonColor(18, 18, 22, 200);
        KryptonColor none = new KryptonColor(0, 0, 0, 0);
        RenderState.sf();
        DrawHelper.vrx(var2, x, y, x + fw, y + fh, 7.0 * (double)s * scale, 7.0 * (double)s * scale, 7.0 * (double)s * scale, 7.0 * (double)s * scale, bg, none, none, 0.0, true);
        double sf = scale;
        int fbW = this.mc.method_22683().method_4489();
        int fbH = this.mc.method_22683().method_4506();
        int sx = (int)Math.round((double)x * sf);
        int sy = (int)Math.round((double)fbH - (double)(y + fh) * sf);
        int sw = Math.max(0, (int)Math.round((double)fw * sf));
        int sh = Math.max(0, (int)Math.round((double)fh * sf));
        try {
            GlBatch.so.svl();
            if (FontRenderer.nkq().to()) {
                FontRenderer.nkq().bj();
            }
            ((RenderPassHook)RenderSystem.getDevice()).ola(sx, sy, sw, sh);
            String[] cur = this.shown();
            float tx = x + 8.0f * s * (float)scale;
            KryptonColor white = KryptonColor.olz;
            KryptonColor dim = new KryptonColor(170, 170, 185, 255);
            long now = System.currentTimeMillis();
            long dt = this.lastFrame == 0L ? 16L : Math.min(100L, now - this.lastFrame);
            this.lastFrame = now;
            FontRenderer.nkq().rzn(0.8 * (double)s);
            float avail = fw - 70.0f * s * (float)scale;
            double tw = FontRenderer.nkq().vzf(cur[0]);
            double aw = FontRenderer.nkq().vzf(cur[1]);
            double fullW = Math.max(tw, aw);
            String key = cur[0] + "|" + cur[1];
            if (!key.equals(this.scrollKey)) {
                this.scrollKey = key;
                this.scrollPos = 0.0;
                this.scrollDir = 1;
                this.pauseUntil = 0L;
            }
            if (fullW > (double)avail) {
                double travel = fullW - (double)avail;
                if (now >= this.pauseUntil) {
                    this.scrollPos += (double)this.scrollDir * ((double)dt / 1000.0) * (26.0 * (double)s * scale);
                    if (this.scrollDir > 0 && this.scrollPos >= travel) {
                        this.scrollPos = travel;
                        this.scrollDir = -1;
                        this.pauseUntil = now + 1100L;
                    } else if (this.scrollDir < 0 && this.scrollPos <= 0.0) {
                        this.scrollPos = 0.0;
                        this.scrollDir = 1;
                        this.pauseUntil = now + 1100L;
                    }
                }
            } else {
                this.scrollPos = 0.0;
                this.scrollDir = 1;
            }
            float ox = tx - (float)this.scrollPos;
            FontRenderer.nkq().jq(cur[0], ox, y + 7.0f * s * (float)scale, white, true);
            FontRenderer.nkq().jq(cur[1], ox, y + 18.0f * s * (float)scale, dim, true);
            FontRenderer.nkq().bj();
            float lw = (fw - 70.0f * s * (float)scale) * (this.playing ? 0.66f : 0.12f);
            GlBatch.scl(x + 8.0f * s * (float)scale, y + fh - 7.0f * s * (float)scale, x + 8.0f * s * (float)scale + lw, y + fh - 5.8f * s * (float)scale, new KryptonColor(140, 90, 255, 180).lil());
            GlBatch.scl(x + 8.0f * s * (float)scale, y + fh - 6.4f * s * (float)scale, x + fw - 62.0f * s * (float)scale, y + fh - 5.8f * s * (float)scale, new KryptonColor(255, 255, 255, 30).lil());
            float r = 7.0f * s * (float)scale;
            float cy = y + fh / 2.0f;
            float cxPlay = x + fw - 16.0f * s * (float)scale;
            float cxPrev = x + fw - 38.0f * s * (float)scale;
            float cxNext = x + fw - 60.0f * s * (float)scale;
            KryptonColor btn = new KryptonColor(255, 255, 255, this.playing ? 235 : 150);
            KryptonColor btnDim = new KryptonColor(220, 220, 235, 160);
            KryptonColor disc = new KryptonColor(45, 45, 58, 235);
            GlBatch.so.mxl();
            GlBatch.chs(var2, disc, cxNext, cy, r);
            GlBatch.chs(var2, disc, cxPrev, cy, r);
            GlBatch.chs(var2, disc, cxPlay, cy, r + 1.5f * (float)scale);
            this.drawPrev(var2, cxPrev, cy, r * 0.55f, btnDim.lil());
            this.drawNext(var2, cxNext, cy, r * 0.55f, btnDim.lil());
            if (this.playing) {
                this.drawPause(var2, cxPlay, cy, r * 0.5f, btn.lil());
            } else {
                this.drawPlay(var2, cxPlay, cy, r * 0.6f, btn.lil());
            }
            GlBatch.so.svl();
            if (FontRenderer.nkq().to()) {
                FontRenderer.nkq().bj();
            }
        }
        finally {
            ((RenderPassHook)RenderSystem.getDevice()).ni();
        }
        RenderState.win();
    }

    private void drawPlay(class_332 var1, float cx, float cy, float r, int color) {
        KryptonColor c = new KryptonColor(color);
        GlBatch.so.hjs(cx - r * 0.5f, cy - r, cx - r * 0.5f, cy + r, cx + r, cy, c);
    }

    private void drawPause(class_332 var1, float cx, float cy, float r, int color) {
        GlBatch.scl(cx - r, cy - r, cx - r * 0.35f, cy + r, color);
        GlBatch.scl(cx + r * 0.35f, cy - r, cx + r, cy + r, color);
    }

    private void drawNext(class_332 var1, float cx, float cy, float r, int color) {
        KryptonColor c = new KryptonColor(color);
        GlBatch.so.hjs(cx - r * 0.6f, cy - r, cx - r * 0.6f, cy + r, cx + r * 0.4f, cy, c);
        GlBatch.scl(cx + r * 0.5f, cy - r, cx + r * 0.9f, cy + r, color);
    }

    private void drawPrev(class_332 var1, float cx, float cy, float r, int color) {
        KryptonColor c = new KryptonColor(color);
        GlBatch.so.hjs(cx + r * 0.6f, cy - r, cx + r * 0.6f, cy + r, cx - r * 0.4f, cy, c);
        GlBatch.scl(cx - r * 0.9f, cy - r, cx - r * 0.5f, cy + r, color);
    }

    @EventHandler
    public void dmk(MouseEvent var1) {
        if (var1.wad == 1 && var1.dpy != null && var1.dpy.method_74245() == 0 && this.mc.field_1687 != null && this.mc.field_1724 != null) {
            double mx = var1.dpy.comp_4798();
            double my = var1.dpy.comp_4799();
            int px = this.ya.egw() ? this.ya.bd() : 50;
            int py = this.ya.egw() ? this.ya.fck() : 50;
            float cxp = px;
            float cyp = py;
            float s = this.sc.ati();
            float cy = cyp + 19.0f * s;
            float r = 7.0f * s;
            float cxPrev = cxp + 112.0f * s;
            float cxPlay = cxp + 134.0f * s;
            float cxNext = cxp + 90.0f * s;
            boolean cancel = false;
            if (this.hit(mx, my, cxPlay, cy, r + 3.0f)) {
                this.playing = !this.playing;
                cancel = true;
            } else if (this.hit(mx, my, cxNext, cy, r + 3.0f)) {
                this.fakeNext();
                cancel = true;
            } else if (this.hit(mx, my, cxPrev, cy, r + 3.0f)) {
                this.fakePrev();
                cancel = true;
            }
            if (cancel) {
                var1.li();
            }
        }
    }

    private boolean hit(double mx, double my, float cx, float cy, float r) {
        double dx = mx - (double)cx;
        double dy = my - (double)cy;
        return dx * dx + dy * dy <= (double)(r * r);
    }

    private void fakeNext() {
        if (!this.queue.isEmpty()) {
            this.queueIndex = (this.queueIndex + 1) % this.queue.size();
        }
    }

    private void fakePrev() {
        if (!this.queue.isEmpty()) {
            this.queueIndex = (this.queueIndex - 1 + this.queue.size()) % this.queue.size();
        }
    }

    static {
        String n = System.getProperty("os.name", "").toLowerCase();
        OS = n.contains("linux") ? 0 : (n.contains("mac") || n.contains("darwin") ? 1 : (n.contains("windows") || n.contains("win") ? 2 : 3));
    }
}

