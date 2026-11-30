package a;

/* loaded from: classes.dex */
public abstract class wa1 extends yt implements ex0 {
    public final boolean i;

    public wa1(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.i = (i & 2) == 2;
    }

    public final yw0 e() {
        if (this.i) {
            return this;
        }
        yw0 yw0Var = this.c;
        if (yw0Var != null) {
            return yw0Var;
        }
        yw0 a2 = a();
        this.c = a2;
        return a2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof wa1) {
            wa1 wa1Var = (wa1) obj;
            return c().equals(wa1Var.c()) && this.f.equals(wa1Var.f) && this.g.equals(wa1Var.g) && xk1.g(this.d, wa1Var.d);
        }
        if (obj instanceof ex0) {
            return obj.equals(e());
        }
        return false;
    }

    public final int hashCode() {
        return this.g.hashCode() + ((this.f.hashCode() + (c().hashCode() * 31)) * 31);
    }

    public final String toString() {
        yw0 e = e();
        return e != this ? e.toString() : dl1.k(new StringBuilder("property "), this.f, " (Kotlin reflection is not available)");
    }
}
