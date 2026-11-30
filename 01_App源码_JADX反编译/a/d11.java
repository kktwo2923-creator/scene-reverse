package a;

import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class d11 implements Iterator, Map.Entry {
    public int c;
    public final /* synthetic */ or f;
    public boolean e = false;
    public int d = -1;

    public d11(or orVar) {
        this.f = orVar;
        this.c = orVar.f() - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.e) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        int i = this.d;
        or orVar = this.f;
        Object d = orVar.d(i, 0);
        if (key != d && (key == null || !key.equals(d))) {
            return false;
        }
        Object value = entry.getValue();
        Object d2 = orVar.d(this.d, 1);
        return value == d2 || (value != null && value.equals(d2));
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (!this.e) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        return this.f.d(this.d, 0);
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (!this.e) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        return this.f.d(this.d, 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.d < this.c;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.e) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        int i = this.d;
        or orVar = this.f;
        Object d = orVar.d(i, 0);
        Object d2 = orVar.d(this.d, 1);
        return (d == null ? 0 : d.hashCode()) ^ (d2 != null ? d2.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.d++;
        this.e = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.e) {
            throw new IllegalStateException();
        }
        this.f.j(this.d);
        this.d--;
        this.c--;
        this.e = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.e) {
            return this.f.k(this.d, obj);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
