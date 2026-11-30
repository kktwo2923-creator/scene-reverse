package a;

/* loaded from: classes.dex */
public final class jx {

    /* renamed from: a, reason: collision with root package name */
    public final Object f296a;
    public final wr0 b;

    public jx(Object obj, wr0 wr0Var) {
        this.f296a = obj;
        this.b = wr0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jx)) {
            return false;
        }
        jx jxVar = (jx) obj;
        return xk1.g(this.f296a, jxVar.f296a) && xk1.g(this.b, jxVar.b);
    }

    public final int hashCode() {
        Object obj = this.f296a;
        return this.b.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        return "CompletedWithCancellation(result=" + this.f296a + ", onCancellation=" + this.b + ')';
    }
}
