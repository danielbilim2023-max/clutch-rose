/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_10799
 *  net.minecraft.class_2960
 *  net.minecraft.class_332
 *  net.minecraft.class_640
 */
package kr;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kr.BoundsSetting;
import kr.DrawHelper;
import kr.EventHandler;
import kr.FontRenderer;
import kr.HudDragHandler;
import kr.HudRegistry;
import kr.HudRenderEvent;
import kr.KryptonColor;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.RenderState;
import kr.WorldTickEvent;
import net.minecraft.class_10799;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_640;

public class StaffDetector
extends Module {
    public static final String[] STAFF = new String[]{"archivepedro", "frwost", "w1zox_", "fluffymaster07", "bautiedgar", "showered", "pastagamer08", "itszdeath", "0gsummer", "aepmiro"};
    private static final Map<String, String> DISPLAY = new HashMap<String, String>();
    public BoundsSetting ya;
    public NumberSetting sc;
    private final List<class_640> online = new ArrayList<class_640>();
    private int tickCounter = 0;
    private static final int POLL_TICKS = 10;

    public StaffDetector() {
        super("Staff Detector", "Shows which staff members are online, with their skins", -1, ModuleCategory.BASEFINDING);
        this.ya = new BoundsSetting("Position");
        this.ya.zyv = 50;
        this.ya.jcu = 50;
        this.ya.la = 50;
        this.ya.uf = 50;
        this.sc = new NumberSetting("Scale", 0.4, 2.0, 0.75, 0.05);
        this.addSettings(this.ya, this.sc);
        HudRegistry.jkv("Staff Detector", (var1, var2) -> this.ya.rpo((int)var1, (int)var2));
    }

    @EventHandler
    public void tick(WorldTickEvent var1) {
        if (++this.tickCounter % 10 != 0) {
            return;
        }
        this.refresh();
    }

    private void refresh() {
        this.online.clear();
        if (this.mc.method_1562() == null) {
            return;
        }
        try {
            for (class_640 e : this.mc.method_1562().method_2880()) {
                String n = e.method_2966().name();
                if (n == null || !StaffDetector.isStaff(n)) continue;
                this.online.add(e);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        this.online.sort((a, b) -> a.method_2966().name().compareToIgnoreCase(b.method_2966().name()));
    }

    public static boolean isStaff(String name) {
        String k = name.toLowerCase(Locale.ROOT);
        for (String s : STAFF) {
            if (!s.equals(k)) continue;
            return true;
        }
        return false;
    }

    public static String display(String key) {
        return DISPLAY.getOrDefault(key, key);
    }

    @EventHandler
    public void pb(HudRenderEvent var1) {
        if (this.mc.field_1687 == null || this.mc.field_1724 == null) {
            return;
        }
        class_332 var2 = var1.sqx;
        double scaleF = this.mc.method_22683().method_4495();
        float s = this.sc.ati();
        int rowH = 18;
        int pad = 6;
        int headSize = 12;
        int titleH = 14;
        int rows = Math.max(this.online.size(), 1);
        short w = (short)(110 + headSize);
        int h = titleH + pad + rows * rowH + pad;
        int px = this.ya.egw() ? this.ya.bd() : 50;
        int py = this.ya.egw() ? this.ya.fck() : 50;
        float x = (float)px * (float)scaleF;
        float y = (float)py * (float)scaleF;
        float fw = (float)w * s * (float)scaleF;
        float fh = (float)h * s * (float)scaleF;
        boolean inChat = HudDragHandler.ti();
        if (!inChat && !this.ya.egw()) {
            HudRegistry.nf().remove("Staff Detector");
            HudRegistry.kkt().remove("Staff Detector");
            return;
        }
        HudRegistry.bhe("Staff Detector", px, py, (int)((float)w * s), (int)((float)h * s));
        KryptonColor bg = new KryptonColor(18, 18, 22, 200);
        KryptonColor accent = new KryptonColor(140, 90, 255, 220);
        RenderState.sf();
        DrawHelper.vrx(var2, x, y, x + fw, y + fh, 7.0 * (double)s * scaleF, 7.0 * (double)s * scaleF, 7.0 * (double)s * scaleF, 7.0 * (double)s * scaleF, bg, new KryptonColor(0, 0, 0, 0), new KryptonColor(0, 0, 0, 0), 0.0, true);
        FontRenderer.nkq().rzn(0.85 * (double)s);
        FontRenderer.nkq().jq("Staff " + this.online.size() + "/" + STAFF.length, x + (float)pad * s * (float)scaleF, y + 5.0f * s * (float)scaleF, accent, true);
        FontRenderer.nkq().bj();
        float rowY = y + (float)titleH * s * (float)scaleF;
        if (this.online.isEmpty()) {
            FontRenderer.nkq().rzn(0.8 * (double)s);
            FontRenderer.nkq().jq("No staff online", x + (float)pad * s * (float)scaleF, rowY + 3.0f * s * (float)scaleF, new KryptonColor(150, 150, 165, 255), true);
            FontRenderer.nkq().bj();
        } else {
            float headPx = (float)headSize * s * (float)scaleF;
            for (class_640 e : this.online) {
                String name = e.method_2966().name();
                try {
                    class_2960 skin = e.method_52810().comp_1626().comp_3627();
                    RenderState.win();
                    int hx = (int)((double)(x + (float)pad * s * (float)scaleF) / scaleF);
                    int hy = (int)((double)rowY / scaleF);
                    int hs2 = Math.max(1, (int)((double)headPx / scaleF));
                    var2.method_25302(class_10799.field_56883, skin, hx, hy, 8.0f, 8.0f, hs2, hs2, 8, 8, 64, 64);
                    var2.method_25302(class_10799.field_56883, skin, hx, hy, 40.0f, 8.0f, hs2, hs2, 8, 8, 64, 64);
                    RenderState.sf();
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
                FontRenderer.nkq().rzn(0.8 * (double)s);
                FontRenderer.nkq().jq(StaffDetector.display(name.toLowerCase(Locale.ROOT)), x + (float)(pad + headSize + 5) * s * (float)scaleF, rowY + (headPx - 8.0f * s * (float)scaleF) / 2.0f, KryptonColor.olz, true);
                FontRenderer.nkq().bj();
                rowY += (float)rowH * s * (float)scaleF;
            }
        }
        RenderState.win();
    }

    static {
        DISPLAY.put("archivepedro", "archivePedro");
        DISPLAY.put("frwost", "Frwost");
        DISPLAY.put("w1zox_", "W1zoX_");
        DISPLAY.put("fluffymaster07", "Fluffymaster07");
        DISPLAY.put("bautiedgar", "bautiedgar");
        DISPLAY.put("showered", "Showered");
        DISPLAY.put("pastagamer08", "PastaGamer08");
        DISPLAY.put("itszdeath", "Itszdeath");
        DISPLAY.put("0gsummer", "0Gsummer");
        DISPLAY.put("aepmiro", "aepmiro");
    }
}

