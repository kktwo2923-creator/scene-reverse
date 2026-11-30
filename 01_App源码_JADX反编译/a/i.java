package a;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public abstract class i implements Iterator, bx0 {
    public int c = 2;
    public Object d;

    public abstract void a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.c;
        if (i == 4) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        int C = dl1.C(i);
        if (C == 0) {
            return true;
        }
        if (C != 2) {
            this.c = 4;
            a();
            if (this.c == 1) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.c = 2;
        return this.d;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
