/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.GridPos;

public class PathNode {
    public GridPos bbk;
    public PathNode nd;
    public int auu;
    public int uzz;
    public int xbx;

    public PathNode(GridPos var1, PathNode var2, int var3, int var4) {
        this.bbk = var1;
        this.nd = var2;
        this.auu = var3;
        this.uzz = var4;
        this.xbx = var3 + var4;
    }
}

