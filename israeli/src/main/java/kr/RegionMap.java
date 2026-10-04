/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.BooleanSetting;
import kr.BoundsSetting;
import kr.ColorSetting;
import kr.EventHandler;
import kr.FontRenderer;
import kr.GlBatch;
import kr.HudDragHandler;
import kr.HudRegistry;
import kr.HudRenderEvent;
import kr.KryptonColor;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.RenderState;

public class RegionMap
extends Module {
    private static final int MAP_SIZE = 9;
    private static final double REGION_SIZE = 50000.0;
    private static final double MAP_OFFSET = 225000.0;
    public BoundsSetting pos = new BoundsSetting("Position");
    public NumberSetting cellSize;
    public BooleanSetting showCoords;
    public BooleanSetting showLabels;
    public BooleanSetting showGrid;
    public BooleanSetting showPlayer;
    public NumberSetting transparency;
    public NumberSetting labelSize;
    public NumberSetting numberSize;
    public ColorSetting bgColor;
    public ColorSetting playerColor;
    public ColorSetting gridColor;
    private static final int[][] REGION_LAYOUT = new int[][]{{82, 5}, {100, 3}, {101, 3}, {102, 3}, {103, 2}, {104, 2}, {105, 2}, {106, 2}, {91, 2}, {83, 5}, {44, 3}, {75, 3}, {42, 3}, {41, 2}, {40, 2}, {39, 2}, {38, 2}, {92, 2}, {84, 5}, {45, 3}, {14, 3}, {13, 3}, {12, 2}, {11, 2}, {10, 2}, {37, 2}, {93, 2}, {85, 5}, {46, 5}, {74, 5}, {3, 3}, {2, 2}, {1, 2}, {25, 2}, {36, 2}, {94, 2}, {86, 4}, {47, 4}, {72, 4}, {71, 4}, {5, 2}, {4, 2}, {24, 2}, {35, 2}, {95, 2}, {87, 4}, {51, 1}, {17, 1}, {9, 0}, {8, 0}, {7, 0}, {23, 0}, {34, 0}, {96, 2}, {88, 4}, {54, 1}, {18, 1}, {61, 0}, {62, 0}, {21, 0}, {22, 0}, {33, 0}, {97, 0}, {89, 0}, {26, 1}, {27, 0}, {28, 0}, {29, 0}, {30, 0}, {59, 0}, {32, 0}, {98, 0}, {90, 0}, {107, 1}, {108, 1}, {109, 1}, {110, 1}, {111, 1}, {112, 1}, {113, 1}, {99, 0}};
    private static final String[] REGION_TYPE_NAMES = new String[]{"EU Central", "EU West", "NA East", "NA West", "Asia", "Oceania"};
    private static final int[][] REGION_TYPE_COLORS = new int[][]{{159, 206, 99}, {0, 166, 99}, {79, 173, 234}, {47, 110, 186}, {245, 194, 66}, {252, 136, 3}};

    public RegionMap() {
        super("Region Map", "DonutSMP region map with player position", -1, ModuleCategory.DONUT);
        this.pos.zyv = 15;
        this.pos.jcu = 15;
        this.pos.la = 15;
        this.pos.uf = 15;
        this.cellSize = new NumberSetting("Cell Size", 4.0, 50.0, 12.0, 1.0);
        this.showCoords = new BooleanSetting("Show Coordinates", true);
        this.showLabels = new BooleanSetting("Show Region Labels", true);
        this.showGrid = new BooleanSetting("Show Grid", true);
        this.showPlayer = new BooleanSetting("Show Player Indicator", true);
        this.transparency = new NumberSetting("Transparency", 0.1, 1.0, 0.75, 0.05);
        this.labelSize = new NumberSetting("Label Size", 0.4, 2.5, 0.9, 0.1);
        this.numberSize = new NumberSetting("Number Size", 0.4, 2.5, 0.9, 0.1);
        this.bgColor = new ColorSetting("Background Color", 25, 25, 25, 180);
        this.playerColor = new ColorSetting("Player Color", 255, 50, 50, 255);
        this.gridColor = new ColorSetting("Grid Color", 15, 15, 15, 255);
        this.addSettings(this.pos, this.cellSize, this.showCoords, this.showLabels, this.showGrid, this.showPlayer, this.transparency, this.labelSize, this.bgColor, this.playerColor, this.gridColor, this.numberSize);
        HudRegistry.jkv("Region Map", (var1, var2) -> this.pos.rpo((int)var1, (int)var2));
    }

    private static int regionIdAt(int index) {
        if (index < 0 || index >= REGION_LAYOUT.length || REGION_LAYOUT[index].length < 2) {
            return -1;
        }
        return REGION_LAYOUT[index][0];
    }

    private static int regionTypeAt(int index) {
        if (index < 0 || index >= REGION_LAYOUT.length || REGION_LAYOUT[index].length < 2) {
            return -1;
        }
        return Math.min(REGION_LAYOUT[index][1], REGION_TYPE_NAMES.length - 1);
    }

    private static int[] worldToGrid(double worldX, double worldZ) {
        int gridX = (int)((worldX + 225000.0) / 50000.0);
        int gridZ = (int)((worldZ + 225000.0) / 50000.0);
        return new int[]{gridX, gridZ};
    }

    private static double[] worldToCell(double worldX, double worldZ) {
        double cellX = (worldX + 225000.0) % 50000.0 / 50000.0;
        double cellZ = (worldZ + 225000.0) % 50000.0 / 50000.0;
        return new double[]{Math.max(0.0, Math.min(1.0, cellX)), Math.max(0.0, Math.min(1.0, cellZ))};
    }

    private static int regionAt(double worldX, double worldZ) {
        int[] g = RegionMap.worldToGrid(worldX, worldZ);
        if (g[0] < 0 || g[0] >= 9 || g[1] < 0 || g[1] >= 9) {
            return -1;
        }
        return RegionMap.regionIdAt(g[1] * 9 + g[0]);
    }

    private static String regionTypeNameAt(double worldX, double worldZ) {
        int[] g = RegionMap.worldToGrid(worldX, worldZ);
        if (g[0] < 0 || g[0] >= 9 || g[1] < 0 || g[1] >= 9) {
            return "Unknown";
        }
        int t2 = RegionMap.regionTypeAt(g[1] * 9 + g[0]);
        if (t2 < 0 || t2 >= REGION_TYPE_NAMES.length) {
            return "Unknown";
        }
        return REGION_TYPE_NAMES[t2];
    }

    private void rect(double x0, double y0, double x1, double y1, KryptonColor c) {
        GlBatch.so.ejsz(x0, y0, x1 - x0, y1 - y0, c);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @EventHandler
    public void pb(HudRenderEvent var1) {
        block34: {
            if (this.mc.field_1687 == null || this.mc.field_1724 == null) {
                return;
            }
            double scaleF = this.mc.method_22683().method_4495();
            boolean inChat = HudDragHandler.ti();
            if (!inChat && !this.pos.egw()) {
                HudRegistry.nf().remove("Region Map");
                HudRegistry.kkt().remove("Region Map");
                return;
            }
            int px = this.pos.egw() ? this.pos.bd() : 15;
            int py = this.pos.egw() ? this.pos.fck() : 15;
            RenderState.sf();
            double x0 = (double)px * scaleF;
            double y0 = (double)py * scaleF;
            int cell = Math.max(1, (int)this.cellSize.ati());
            double cellFb = (double)cell * scaleF;
            double mapW = 9.0 * cellFb;
            double mapH = 9.0 * cellFb;
            double alpha = Math.max(0.1, Math.min(1.0, (double)this.transparency.ati()));
            KryptonColor bgc = this.bgColor.hh();
            KryptonColor bg = new KryptonColor(bgc.kfl, bgc.smq, bgc.gx, (int)(alpha * 255.0));
            KryptonColor grid = this.gridColor.hh();
            int extraGui = 0;
            if (this.showCoords.ax()) {
                extraGui += 34;
            }
            if (this.showLabels.ax()) {
                extraGui += REGION_TYPE_NAMES.length * 18 + 6;
            }
            HudRegistry.bhe("Region Map", px, py, 9 * cell + 4, 9 * cell + extraGui + 4);
            boolean batching = GlBatch.so.bsw();
            if (!batching) {
                GlBatch.so.ceb();
            }
            try {
                double pwz;
                double pwx;
                int[] g;
                this.rect(x0, y0, x0 + mapW, y0 + mapH, bg);
                for (int row = 0; row < 9; ++row) {
                    for (int col = 0; col < 9; ++col) {
                        int t2 = RegionMap.regionTypeAt(row * 9 + col);
                        if (t2 < 0 || t2 >= REGION_TYPE_COLORS.length) continue;
                        int[] rgb = REGION_TYPE_COLORS[t2];
                        KryptonColor c = new KryptonColor(rgb[0], rgb[1], rgb[2], (int)(alpha * 255.0));
                        double cx0 = x0 + (double)col * cellFb + scaleF;
                        double cy0 = y0 + (double)row * cellFb + scaleF;
                        this.rect(cx0, cy0, cx0 + cellFb - 2.0 * scaleF, cy0 + cellFb - 2.0 * scaleF, c);
                    }
                }
                if (this.showGrid.ax()) {
                    for (int i = 0; i <= 9; ++i) {
                        double lx = x0 + (double)i * cellFb;
                        this.rect(lx, y0, lx + Math.max(1.0, scaleF / 2.0), y0 + mapH, grid);
                        double ly = y0 + (double)i * cellFb;
                        this.rect(x0, ly, x0 + mapW, ly + Math.max(1.0, scaleF / 2.0), grid);
                    }
                }
                if (this.showPlayer.ax() && (g = RegionMap.worldToGrid(pwx = this.mc.field_1724.method_23317(), pwz = this.mc.field_1724.method_23321()))[0] >= 0 && g[0] < 9 && g[1] >= 0 && g[1] < 9) {
                    double[] cellPos = RegionMap.worldToCell(pwx, pwz);
                    double ix = x0 + ((double)g[0] + cellPos[0]) * cellFb;
                    double iy = y0 + ((double)g[1] + cellPos[1]) * cellFb;
                    KryptonColor pc = this.playerColor.hh();
                    double r = 4.0 * scaleF;
                    this.rect(ix - r, iy - r, ix + r, iy + r, pc);
                    double ang = Math.toRadians((double)(-this.mc.field_1724.method_36454()) - 90.0);
                    double tx = ix + Math.cos(ang) * r * 2.2;
                    double ty = iy - Math.sin(ang) * r * 2.2;
                    GlBatch.so.xxr(ix, iy, tx, ty, pc);
                }
            }
            finally {
                if (!batching) {
                    GlBatch.so.svl();
                }
            }
            try {
                double numScale = this.numberSize.ati();
                FontRenderer.nkq().rzn(numScale);
                try {
                    for (int row = 0; row < 9; ++row) {
                        for (int col = 0; col < 9; ++col) {
                            int id = RegionMap.regionIdAt(row * 9 + col);
                            if (id < 0) continue;
                            String label = String.valueOf(id);
                            double w = FontRenderer.nkq().vzf(label);
                            double h = FontRenderer.nkq().jcx();
                            double lx = x0 + (double)col * cellFb + (cellFb - w) / 2.0;
                            double ly = y0 + (double)row * cellFb + (cellFb - h) / 2.0;
                            FontRenderer.nkq().jq(label, lx, ly, new KryptonColor(KryptonColor.olz.lil()), false);
                        }
                    }
                }
                finally {
                    FontRenderer.nkq().bj();
                }
                double fontScale = this.labelSize.ati();
                FontRenderer.nkq().rzn(fontScale);
                try {
                    double textY = y0 + mapH + 8.0 * scaleF;
                    if (this.showCoords.ax()) {
                        int bx = (int)this.mc.field_1724.method_23317();
                        int bz = (int)this.mc.field_1724.method_23321();
                        FontRenderer.nkq().jq("Position: X: " + bx + ", Z: " + bz, x0, textY, new KryptonColor(KryptonColor.olz.lil()), false);
                        textY += FontRenderer.nkq().jcx() + 6.0 * scaleF;
                        int rid = RegionMap.regionAt(bx, bz);
                        if (rid != -1) {
                            FontRenderer.nkq().jq("Current Region: " + rid + " (" + RegionMap.regionTypeNameAt(bx, bz) + ")", x0, textY, new KryptonColor(KryptonColor.olz.lil()), false);
                            textY += FontRenderer.nkq().jcx() + 6.0 * scaleF;
                        }
                    }
                    if (!this.showLabels.ax()) break block34;
                    for (int i = 0; i < REGION_TYPE_NAMES.length; ++i) {
                        int[] rgb = REGION_TYPE_COLORS[i];
                        boolean wasBatching = GlBatch.so.bsw();
                        if (!wasBatching) {
                            GlBatch.so.ceb();
                        }
                        try {
                            this.rect(x0, textY, x0 + 14.0 * scaleF, textY + 14.0 * scaleF, new KryptonColor(rgb[0], rgb[1], rgb[2], 255));
                        }
                        finally {
                            if (!wasBatching) {
                                GlBatch.so.svl();
                            }
                        }
                        FontRenderer.nkq().jq(REGION_TYPE_NAMES[i], x0 + 18.0 * scaleF, textY, new KryptonColor(KryptonColor.olz.lil()), false);
                        textY += 18.0 * scaleF;
                    }
                }
                finally {
                    FontRenderer.nkq().bj();
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        RenderState.win();
    }
}

