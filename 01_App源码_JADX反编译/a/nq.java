package a;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class nq extends sk1 implements Map {
    public mq j;

    public nq(nq nqVar) {
        if (nqVar != null) {
            int i = nqVar.e;
            b(i);
            if (this.e != 0) {
                for (int i2 = 0; i2 < i; i2++) {
                    put(nqVar.h(i2), nqVar.j(i2));
                }
            } else if (i > 0) {
                System.arraycopy(nqVar.c, 0, this.c, 0, i);
                System.arraycopy(nqVar.d, 0, this.d, 0, i << 1);
                this.e = i;
            }
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        int i = 0;
        if (this.j == null) {
            this.j = new mq(i, this);
        }
        mq mqVar = this.j;
        if (((c11) mqVar.b) == null) {
            mqVar.b = new c11(mqVar, i);
        }
        return (c11) mqVar.b;
    }

    @Override // java.util.Map
    public final Set keySet() {
        if (this.j == null) {
            this.j = new mq(0, this);
        }
        mq mqVar = this.j;
        if (((c11) mqVar.c) == null) {
            mqVar.c = new c11(mqVar, 1);
        }
        return (c11) mqVar.c;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        b(map.size() + this.e);
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        if (this.j == null) {
            this.j = new mq(0, this);
        }
        mq mqVar = this.j;
        if (((e11) mqVar.d) == null) {
            mqVar.d = new e11(mqVar);
        }
        return (e11) mqVar.d;
    }
}
