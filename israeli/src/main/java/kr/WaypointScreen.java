/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11905
 *  net.minecraft.class_11908
 *  net.minecraft.class_11909
 *  net.minecraft.class_310
 *  net.minecraft.class_437
 *  net.minecraft.class_746
 */
package kr;

import java.util.ArrayList;
import java.util.List;
import kr.KryptonClient;
import kr.KryptonColor;
import kr.KryptonScreen;
import kr.RenderContext;
import kr.TextField;
import kr.WaypointListSetting;
import kr.WaypointListWidget;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_310;
import net.minecraft.class_437;
import net.minecraft.class_746;

public class WaypointScreen
extends KryptonScreen {
    protected WaypointListWidget ult;
    public WaypointListSetting rvm;
    public TextField nameField;
    public TextField xField;
    public TextField yField;
    public TextField zField;
    public float rjg;
    public String error = "";
    public long errorAt;

    public WaypointScreen(WaypointListWidget var1, WaypointListSetting var2) {
        super("Waypoints");
        this.ult = var1;
        this.rvm = var2;
        this.nameField = new TextField();
        this.xField = new TextField();
        this.yField = new TextField();
        this.zField = new TextField();
        this.nameField.omw("");
        this.xField.omw("0");
        this.yField.omw("64");
        this.zField.omw("0");
    }

    @Override
    public int yfv() {
        return 40;
    }

    @Override
    public int rvj() {
        return 580;
    }

    @Override
    public int hc() {
        return 480;
    }

    private void unfocusAll() {
        this.nameField.mie(false);
        this.xField.mie(false);
        this.yField.mie(false);
        this.zField.mie(false);
    }

    private TextField focusedField() {
        if (this.nameField.lso()) {
            return this.nameField;
        }
        if (this.xField.lso()) {
            return this.xField;
        }
        if (this.yField.lso()) {
            return this.yField;
        }
        if (this.zField.lso()) {
            return this.zField;
        }
        return null;
    }

    private void fail(String msg) {
        this.error = msg;
        this.errorAt = System.currentTimeMillis();
    }

    private String currentDim() {
        try {
            return class_310.method_1551().field_1687.method_27983().method_29177().toString();
        }
        catch (Throwable ignored) {
            return "minecraft:overworld";
        }
    }

    private List<String> liveEntries() {
        try {
            ArrayList<String> out = new ArrayList<String>();
            for (Object o : this.rvm.jk()) {
                out.add(String.valueOf(o));
            }
            return out;
        }
        catch (Throwable ignored) {
            return new ArrayList<String>();
        }
    }

    private void fillOwnPosition() {
        try {
            class_746 p = class_310.method_1551().field_1724;
            if (p == null) {
                this.fail("No player position available");
                return;
            }
            this.xField.omw(String.valueOf((int)Math.floor(p.method_23317())));
            this.yField.omw(String.valueOf((int)Math.floor(p.method_23318())));
            this.zField.omw(String.valueOf((int)Math.floor(p.method_23321())));
            this.xField.yd();
            this.fail("");
        }
        catch (Throwable ignored) {
            this.fail("No player position available");
        }
    }

    private void addWaypoint() {
        double z2;
        double y;
        double x;
        String name = "";
        try {
            name = this.nameField.tl().trim();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (name.isEmpty()) {
            this.fail("Type a name first");
            return;
        }
        if (name.contains("|")) {
            this.fail("Name cannot contain |");
            return;
        }
        try {
            x = Double.parseDouble(this.xField.tl().trim());
            y = Double.parseDouble(this.yField.tl().trim());
            z2 = Double.parseDouble(this.zField.tl().trim());
        }
        catch (Throwable ignored) {
            this.fail("X / Y / Z must be numbers");
            return;
        }
        if (!(Double.isFinite(x) && Double.isFinite(y) && Double.isFinite(z2))) {
            this.fail("X / Y / Z must be numbers");
            return;
        }
        List<String> entries = this.liveEntries();
        entries.add(name + "|" + (int)Math.floor(x) + "|" + (int)Math.floor(y) + "|" + (int)Math.floor(z2) + "|" + this.currentDim());
        try {
            this.rvm.ob(entries);
        }
        catch (Throwable ignored) {
            this.fail("Could not save");
            return;
        }
        this.nameField.omw("");
        this.fail("");
    }

    private void deleteAt(int index) {
        List<String> entries = this.liveEntries();
        if (index < 0 || index >= entries.size()) {
            return;
        }
        entries.remove(index);
        try {
            this.rvm.ob(entries);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private void goBack() {
        this.unfocusAll();
        this.ult.lr.method_1507((class_437)KryptonClient.euq.eag);
    }

    @Override
    public void pn(RenderContext var1, int var2, int var3, int var4, int var5, int var6, int var7, float var8) {
        int px = var2;
        int py = var3;
        int w = var4;
        KryptonColor text = new KryptonColor(245, 245, 245);
        KryptonColor dim = new KryptonColor(150, 150, 160);
        KryptonColor btn = new KryptonColor(60, 60, 68, 255);
        KryptonColor btnAdd = new KryptonColor(40, 120, 70, 255);
        KryptonColor danger = new KryptonColor(180, 60, 60, 255);
        KryptonColor errRed = new KryptonColor(255, 90, 90);
        int y = py + 8;
        var1.gh("Name", px + 20, y, dim);
        this.nameField.nv(var1, px + 20, y += 14, w - 40, 24.0);
        int fw = (w - 40 - 16) / 3;
        int fx0 = px + 20;
        int fx1 = fx0 + fw + 8;
        int fx2 = fx1 + fw + 8;
        var1.gh("X", fx0, y += 32, dim);
        var1.gh("Y", fx1, y, dim);
        var1.gh("Z", fx2, y, dim);
        this.xField.nv(var1, fx0, y += 14, fw, 24.0);
        this.yField.nv(var1, fx1, y, fw, 24.0);
        this.zField.nv(var1, fx2, y, fw, 24.0);
        int bx = px + 20;
        this.soa(var1, "Set At Own Position", btn, bx, y += 34, 200, 28);
        this.soa(var1, "Add Waypoint", btnAdd, bx += 208, y, 150, 28);
        this.soa(var1, "Back", btn, bx += 158, y, 100, 28);
        List<String> entries = this.liveEntries();
        var1.gh("Saved waypoints (" + entries.size() + ")", px + 20, y += 38, dim);
        if (!this.error.isEmpty() && System.currentTimeMillis() - this.errorAt < 3000L) {
            var1.gh(this.error, px + 220, y, errRed);
        }
        int listTop = y += 18;
        int listBottom = var3 + var5 - 12;
        int rowH = 26;
        int maxScroll = Math.max(0, entries.size() * rowH - (listBottom - listTop));
        if (this.rjg > (float)maxScroll) {
            this.rjg = maxScroll;
        }
        if (this.rjg < 0.0f) {
            this.rjg = 0.0f;
        }
        int ry2 = (int)((float)listTop - this.rjg);
        for (int i = 0; i < entries.size(); ++i) {
            if (ry2 + rowH >= listTop && ry2 <= listBottom) {
                String[] parts = entries.get(i).split("\\|", -1);
                Object label = entries.get(i);
                if (parts.length >= 5) {
                    label = parts[0] + "   " + parts[1] + " " + parts[2] + " " + parts[3];
                }
                var1.gh((String)label, px + 24, ry2 + 6, text);
                this.soa(var1, "x", danger, px + w - 52, ry2 + 2, 22, 22);
            }
            ry2 += rowH;
        }
    }

    public boolean method_25402(class_11909 var1, boolean var2) {
        int w;
        int py;
        int y;
        int px;
        int var4;
        int var3 = this.rpx(var1.comp_4798());
        if (this.dgj(var3, var4 = this.rpx(var1.comp_4799()), (px = this.jld) + 20, y = (py = this.hiqd + this.yfv() + 1) + 8 + 14, (w = this.rvj()) - 40, 24)) {
            this.unfocusAll();
            this.nameField.mie(true);
            return true;
        }
        int fw = (w - 40 - 16) / 3;
        int fx0 = px + 20;
        int fx1 = fx0 + fw + 8;
        int fx2 = fx1 + fw + 8;
        if (this.dgj(var3, var4, fx0, y += 46, fw, 24)) {
            this.unfocusAll();
            this.xField.mie(true);
            this.xField.yd();
            return true;
        }
        if (this.dgj(var3, var4, fx1, y, fw, 24)) {
            this.unfocusAll();
            this.yField.mie(true);
            this.yField.yd();
            return true;
        }
        if (this.dgj(var3, var4, fx2, y, fw, 24)) {
            this.unfocusAll();
            this.zField.mie(true);
            this.zField.yd();
            return true;
        }
        int bx = px + 20;
        if (this.dgj(var3, var4, bx, y += 34, 200, 28)) {
            this.fillOwnPosition();
            return true;
        }
        if (this.dgj(var3, var4, bx += 208, y, 150, 28)) {
            this.addWaypoint();
            return true;
        }
        if (this.dgj(var3, var4, bx += 158, y, 100, 28)) {
            this.goBack();
            return true;
        }
        int listTop = y += 56;
        int listBottom = py + (this.hc() - this.yfv() - 1) - 12;
        List<String> entries = this.liveEntries();
        int ry2 = (int)((float)listTop - this.rjg);
        for (int i = 0; i < entries.size(); ++i) {
            if (ry2 + 26 >= listTop && ry2 <= listBottom && this.dgj(var3, var4, px + w - 52, ry2 + 2, 22, 22)) {
                this.deleteAt(i);
                return true;
            }
            ry2 += 26;
        }
        this.unfocusAll();
        return super.method_25402(var1, var2);
    }

    public boolean method_25404(class_11908 var1) {
        TextField f = this.focusedField();
        if (var1.method_74228() == 256) {
            if (f != null) {
                this.unfocusAll();
                return true;
            }
            this.goBack();
            return true;
        }
        if (var1.method_74228() == 257) {
            this.addWaypoint();
            return true;
        }
        if (f != null) {
            return f.dg(var1);
        }
        return super.method_25404(var1);
    }

    public boolean method_25400(class_11905 var1) {
        TextField f = this.focusedField();
        if (f != null) {
            return f.wto(var1);
        }
        return super.method_25400(var1);
    }

    public boolean method_25401(double var1, double var3, double var5, double var7) {
        List<String> entries = this.liveEntries();
        int maxScroll = Math.max(0, entries.size() * 26 - 200);
        this.rjg = (float)Math.max(0.0, Math.min((double)maxScroll, (double)this.rjg - var7 * 20.0));
        return true;
    }

    public void method_25419() {
        this.unfocusAll();
        super.method_25419();
    }

    public void method_25432() {
        this.unfocusAll();
        super.method_25432();
    }
}

