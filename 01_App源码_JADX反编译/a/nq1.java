package a;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class nq1 implements Iterator, bx0 {
    public final Iterator c;
    public final /* synthetic */ ct0 d;

    public nq1(ct0 ct0Var) {
        this.d = ct0Var;
        this.c = ((sj1) ct0Var.c).iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.d.b.i(this.c.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
