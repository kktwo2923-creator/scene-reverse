package a;

import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class e11 implements Collection {
    public final /* synthetic */ or c;

    public e11(or orVar) {
        this.c = orVar;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.c.c();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.c.h(obj) >= 0;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.c.f() == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new b11(this.c, 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        or orVar = this.c;
        int h = orVar.h(obj);
        if (h < 0) {
            return false;
        }
        orVar.j(h);
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        or orVar = this.c;
        int f = orVar.f();
        int i = 0;
        boolean z = false;
        while (i < f) {
            if (collection.contains(orVar.d(i, 1))) {
                orVar.j(i);
                i--;
                f--;
                z = true;
            }
            i++;
        }
        return z;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        or orVar = this.c;
        int f = orVar.f();
        int i = 0;
        boolean z = false;
        while (i < f) {
            if (!collection.contains(orVar.d(i, 1))) {
                orVar.j(i);
                i--;
                f--;
                z = true;
            }
            i++;
        }
        return z;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.c.f();
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        or orVar = this.c;
        int f = orVar.f();
        Object[] objArr = new Object[f];
        for (int i = 0; i < f; i++) {
            objArr[i] = orVar.d(i, 1);
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return this.c.r(1, objArr);
    }
}
