package a;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class tj1 implements Iterator, kz, bx0 {
    public int c;
    public Object d;
    public Iterator e;
    public kz f;

    public final RuntimeException a() {
        int i = this.c;
        if (i == 4) {
            return new NoSuchElementException();
        }
        if (i == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.c);
    }

    public final void b(Object obj, kz kzVar) {
        this.d = obj;
        this.c = 3;
        this.f = kzVar;
        xk1.A(kzVar, "frame");
    }

    public final Object c(yt1 yt1Var, kz kzVar) {
        Object obj;
        Iterator it = yt1Var.iterator();
        boolean hasNext = it.hasNext();
        Object obj2 = m00.c;
        Object obj3 = ur1.f627a;
        if (hasNext) {
            this.e = it;
            this.c = 2;
            this.f = kzVar;
            xk1.A(kzVar, "frame");
            obj = obj2;
        } else {
            obj = obj3;
        }
        return obj == obj2 ? obj : obj3;
    }

    @Override // a.kz
    public final c00 h() {
        return sd0.c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        while (true) {
            int i = this.c;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2 || i == 3) {
                        return true;
                    }
                    if (i == 4) {
                        return false;
                    }
                    throw a();
                }
                Iterator it = this.e;
                xk1.x(it);
                if (it.hasNext()) {
                    this.c = 2;
                    return true;
                }
                this.e = null;
            }
            this.c = 5;
            kz kzVar = this.f;
            xk1.x(kzVar);
            this.f = null;
            kzVar.j(ur1.f627a);
        }
    }

    @Override // a.kz
    public final void j(Object obj) {
        xk1.B1(obj);
        this.c = 4;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.c;
        if (i == 0 || i == 1) {
            if (hasNext()) {
                return next();
            }
            throw new NoSuchElementException();
        }
        if (i == 2) {
            this.c = 1;
            Iterator it = this.e;
            xk1.x(it);
            return it.next();
        }
        if (i != 3) {
            throw a();
        }
        this.c = 0;
        Object obj = this.d;
        this.d = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
