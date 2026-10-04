/*
 * Decompiled with CFR 0.152.
 */
package kr;

import java.lang.reflect.Method;
import kr.Event;
import kr.EventPriority;

public class HandlerRecord {
    public Object oq;
    public Method ujif;
    public EventPriority jxe;

    public HandlerRecord(Object var1, Method var2, EventPriority var3) {
        this.oq = var1;
        this.ujif = var2;
        this.jxe = var3;
    }

    public void at(Event var1) throws Exception {
        this.ujif.invoke(this.oq, var1);
    }

    public Object hdu() {
        return this.oq;
    }

    public Method suw() {
        return this.ujif;
    }

    public EventPriority ffm() {
        return this.jxe;
    }
}

