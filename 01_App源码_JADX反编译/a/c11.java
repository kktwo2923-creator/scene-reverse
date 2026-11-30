package a;

import com.omarea.krscript.model.ShellHandlerBase;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class c11 implements Set {
    public final /* synthetic */ int c;
    public final /* synthetic */ or d;

    public /* synthetic */ c11(or orVar, int i) {
        this.c = i;
        this.d = orVar;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                or orVar = this.d;
                int f = orVar.f();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    orVar.i(entry.getKey(), entry.getValue());
                }
                return f != orVar.f();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        int i = this.c;
        or orVar = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                orVar.c();
                break;
            default:
                orVar.c();
                break;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        int i = this.c;
        or orVar = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int g = orVar.g(entry.getKey());
                    if (g >= 0) {
                        Object d = orVar.d(g, 1);
                        Object value = entry.getValue();
                        if (d == value || (d != null && d.equals(value))) {
                            break;
                        }
                    }
                }
                break;
            default:
                if (orVar.g(obj) >= 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    if (!contains(it.next())) {
                        break;
                    }
                }
                break;
            default:
                nq e = this.d.e();
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    if (!e.containsKey(it2.next())) {
                        break;
                    }
                }
                break;
        }
        return false;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        switch (this.c) {
        }
        return or.l(this, obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        int i = this.c;
        or orVar = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                int i2 = 0;
                for (int f = orVar.f() - 1; f >= 0; f--) {
                    Object d = orVar.d(f, 0);
                    Object d2 = orVar.d(f, 1);
                    i2 += (d == null ? 0 : d.hashCode()) ^ (d2 == null ? 0 : d2.hashCode());
                }
                return i2;
            default:
                int i3 = 0;
                for (int f2 = orVar.f() - 1; f2 >= 0; f2--) {
                    Object d3 = orVar.d(f2, 0);
                    i3 += d3 == null ? 0 : d3.hashCode();
                }
                return i3;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        int i = this.c;
        or orVar = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                if (orVar.f() == 0) {
                    break;
                }
                break;
            default:
                if (orVar.f() == 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        int i = this.c;
        or orVar = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return new d11(orVar);
            default:
                return new b11(orVar, 0);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                throw new UnsupportedOperationException();
            default:
                or orVar = this.d;
                int g = orVar.g(obj);
                if (g < 0) {
                    return false;
                }
                orVar.j(g);
                return true;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                throw new UnsupportedOperationException();
            default:
                nq e = this.d.e();
                int i = e.e;
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    e.remove(it.next());
                }
                return i != e.e;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                throw new UnsupportedOperationException();
            default:
                return or.q(this.d.e(), collection);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        int i = this.c;
        or orVar = this.d;
        switch (i) {
        }
        return orVar.f();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                throw new UnsupportedOperationException();
            default:
                or orVar = this.d;
                int f = orVar.f();
                Object[] objArr = new Object[f];
                for (int i = 0; i < f; i++) {
                    objArr[i] = orVar.d(i, 0);
                }
                return objArr;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                throw new UnsupportedOperationException();
            default:
                return this.d.r(0, objArr);
        }
    }
}
