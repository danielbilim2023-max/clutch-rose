/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 */
package kr;

import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kr.StringListSetting;

public class WaypointListSetting
extends StringListSetting {
    public WaypointListSetting(String var1) {
        super(var1, new String[0]);
    }

    public WaypointListSetting(String var1, List var2) {
        super(var1, var2);
    }

    @Override
    public void vz(JsonElement var1) {
        super.vz(var1);
        try {
            this.ud = Collections.unmodifiableList(new ArrayList(this.ne));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

