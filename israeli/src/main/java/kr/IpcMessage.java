/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package kr;

import com.google.gson.JsonObject;
import kr.ProxyFrame;

public class IpcMessage {
    public ProxyFrame pxk;
    public JsonObject slj;

    public IpcMessage(ProxyFrame var1, JsonObject var2) {
        this.pxk = var1;
        this.slj = var2;
    }

    public ProxyFrame agkl() {
        return this.pxk;
    }

    public JsonObject loc() {
        return this.slj;
    }
}

