package defpackage;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* renamed from: k, reason: case insensitive filesystem */
/* loaded from: res/8L.dex */
public final class C0010k implements Set {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0013n f807a;

    public C0010k(C0013n c0013n) {
        this.f807a = c0013n;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.f807a.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f807a.b(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        C0013n c0013n = this.f807a;
        c0013n.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!c0013n.b(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        try {
            if (size() == set.size()) {
                return containsAll(set);
            }
            return false;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        C0013n c0013n = this.f807a;
        int i = 0;
        for (int i2 = c0013n.c - 1; i2 >= 0; i2--) {
            Object h = c0013n.h(i2);
            i += h == null ? 0 : h.hashCode();
        }
        return i;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f807a.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C0009j(this.f807a, 0);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        C0013n c0013n = this.f807a;
        int f = c0013n.f(obj);
        if (f < 0) {
            return false;
        }
        c0013n.j(f);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        C0013n c0013n = this.f807a;
        int i = c0013n.c;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            c0013n.i(it.next());
        }
        return i != c0013n.c;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        C0013n c0013n = this.f807a;
        int i = c0013n.c;
        for (int i2 = i - 1; i2 >= 0; i2--) {
            if (!collection.contains(c0013n.h(i2))) {
                c0013n.j(i2);
            }
        }
        return i != c0013n.c;
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f807a.c;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        C0013n c0013n = this.f807a;
        int i = c0013n.c;
        Object[] objArr = new Object[i];
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = c0013n.h(i2);
        }
        return objArr;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        C0013n c0013n = this.f807a;
        int i = c0013n.c;
        if (objArr.length < i) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        }
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = c0013n.h(i2);
        }
        if (objArr.length > i) {
            objArr[i] = null;
        }
        return objArr;
    }
}
