package a;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class h11 extends e {
    public final /* synthetic */ i11 c;

    public h11(i11 i11Var) {
        this.c = i11Var;
    }

    @Override // a.e
    public final int a() {
        return this.c.f233a.groupCount() + 1;
    }

    @Override // a.e, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null || (obj instanceof g11)) {
            return super.contains((g11) obj);
        }
        return false;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new ct0(new yt1(1, new qv0(0, a() - 1, 1)), new p20(17, this)).iterator();
    }
}
