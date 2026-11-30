package a;

/* loaded from: classes.dex */
public final class av0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f31a;
    public final Object b;

    public av0(int i, Object obj) {
        this.f31a = i;
        this.b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof av0)) {
            return false;
        }
        av0 av0Var = (av0) obj;
        return this.f31a == av0Var.f31a && xk1.g(this.b, av0Var.b);
    }

    public final int hashCode() {
        int hashCode = Integer.hashCode(this.f31a) * 31;
        Object obj = this.b;
        return hashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        return "IndexedValue(index=" + this.f31a + ", value=" + this.b + ')';
    }
}
