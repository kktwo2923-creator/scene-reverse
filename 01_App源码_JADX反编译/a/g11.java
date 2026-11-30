package a;

/* loaded from: classes.dex */
public final class g11 {

    /* renamed from: a, reason: collision with root package name */
    public final String f171a;
    public final qv0 b;

    public g11(String str, qv0 qv0Var) {
        this.f171a = str;
        this.b = qv0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g11)) {
            return false;
        }
        g11 g11Var = (g11) obj;
        return xk1.g(this.f171a, g11Var.f171a) && xk1.g(this.b, g11Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f171a.hashCode() * 31);
    }

    public final String toString() {
        return "MatchGroup(value=" + this.f171a + ", range=" + this.b + ')';
    }
}
