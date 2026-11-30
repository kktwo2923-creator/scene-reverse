package a;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class b11 implements Iterator {
    public final int c;
    public int d;
    public int e;
    public boolean f = false;
    public final /* synthetic */ or g;

    public b11(or orVar, int i) {
        this.g = orVar;
        this.c = i;
        this.d = orVar.f();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.e < this.d;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object d = this.g.d(this.e, this.c);
        this.e++;
        this.f = true;
        return d;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f) {
            throw new IllegalStateException();
        }
        int i = this.e - 1;
        this.e = i;
        this.d--;
        this.f = false;
        this.g.j(i);
    }
}
