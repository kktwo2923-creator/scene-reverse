package a;

import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class t6 implements Map.Entry, bx0 {
    public final /* synthetic */ List c;

    public t6(List list) {
        this.c = list;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return (String) this.c.get(0);
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return Long.valueOf(Long.parseLong((String) this.c.get(1)));
    }

    @Override // java.util.Map.Entry
    public final /* bridge */ /* synthetic */ Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
