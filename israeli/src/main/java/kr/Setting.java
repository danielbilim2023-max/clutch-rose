/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 */
package kr;

import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Supplier;

public abstract class Setting {
    public String name;
    public List changeListeners = new ArrayList();
    public String description;
    public Supplier<Boolean> visibility = () -> true;
    public boolean listed = true;

    public Setting(String var1) {
        this.name = var1;
    }

    public abstract boolean s();

    public abstract JsonElement r();

    public abstract void vz(JsonElement var1);

    public abstract void l();

    public String getName() {
        return this.name;
    }

    public String getDescription() {
        return this.description;
    }

    public Setting p(String var1) {
        this.description = var1;
        return this;
    }

    public boolean isVisible() {
        return this.visibility.get();
    }

    public Setting visible(Supplier var1) {
        this.visibility = var1;
        return this;
    }

    public boolean isListed() {
        return this.listed;
    }

    public Setting unlisted() {
        this.listed = false;
        return this;
    }

    public Setting onChanged(Runnable var1) {
        this.changeListeners.add(var1);
        return this;
    }

    public void notifyListeners() {
        int var3 = -1247015719;
        Iterator var1 = this.changeListeners.iterator();
        block3: while (true) {
            var3 = 1516868304;
            block4: while (true) {
                switch ((var3 ^ 0x13B5BA46) - 348632987 + 1649126975 - 1283343460 + 1695395141 ^ 0x3D5459DD) {
                    default: {
                        if (var1.hasNext()) {
                            Runnable var2 = (Runnable)var1.next();
                            var2.run();
                            continue block3;
                        }
                        var3 = 1889386229;
                        continue block4;
                    }
                    case -194036251: 
                }
                break;
            }
            break;
        }
    }
}

