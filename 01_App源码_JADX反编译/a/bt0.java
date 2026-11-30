package a;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class bt0 implements Iterator, bx0 {
    public Object c;
    public int d = -2;
    public final /* synthetic */ ct0 e;

    public bt0(ct0 ct0Var) {
        this.e = ct0Var;
    }

    public final void a() {
        Object i;
        int i2 = this.d;
        ct0 ct0Var = this.e;
        if (i2 == -2) {
            i = ((lr0) ct0Var.c).b();
        } else {
            wr0 wr0Var = ct0Var.b;
            Object obj = this.c;
            xk1.x(obj);
            i = wr0Var.i(obj);
        }
        this.c = i;
        this.d = i == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.d < 0) {
            a();
        }
        return this.d == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.d < 0) {
            a();
        }
        if (this.d == 0) {
            throw new NoSuchElementException();
        }
        Object obj = this.c;
        xk1.y(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
        this.d = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
