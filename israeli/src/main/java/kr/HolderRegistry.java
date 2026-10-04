/*
 * Decompiled with CFR 0.152.
 */
package kr;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;
import kr.ClientHolder;
import kr.KryptonClient;

public class HolderRegistry {
    public List mkc = new ArrayList();

    public List exe() {
        return this.mkc;
    }

    public ClientHolder iit(Class var1) {
        Stream var10000 = this.mkc.stream();
        Objects.requireNonNull(var1);
        return var10000.filter(var1::isInstance).findFirst().orElse(null);
    }

    public void wcd(ClientHolder var1) {
        KryptonClient.euq.lc().ncrs(var1);
        this.mkc.add(var1);
    }
}

