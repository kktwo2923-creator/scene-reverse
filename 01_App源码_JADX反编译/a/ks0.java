package a;

/* loaded from: classes.dex */
public abstract class ks0 extends yt implements js0, ax0 {
    public final int i;
    public final int j;

    public ks0() {
        super(xt.c, i11.class, "next", "next()Lkotlin/text/MatchResult;", false);
        this.i = 1;
        this.j = 0;
    }

    public ks0(int i, Object obj, Class cls, String str, String str2) {
        super(obj, cls, str, str2, false);
        this.i = i;
        this.j = 0;
    }

    @Override // a.yt
    public final yw0 a() {
        fd1.f150a.getClass();
        return this;
    }

    @Override // a.js0
    public final int d() {
        return this.i;
    }

    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ks0) {
            ks0 ks0Var = (ks0) obj;
            return this.f.equals(ks0Var.f) && this.g.equals(ks0Var.g) && this.j == ks0Var.j && this.i == ks0Var.i && xk1.g(this.d, ks0Var.d) && xk1.g(c(), ks0Var.c());
        }
        if (!(obj instanceof ax0)) {
            return false;
        }
        yw0 yw0Var = this.c;
        if (yw0Var == null) {
            a();
            this.c = this;
            yw0Var = this;
        }
        return obj.equals(yw0Var);
    }

    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final int hashCode() {
        return this.g.hashCode() + ((this.f.hashCode() + (c() == null ? 0 : c().hashCode() * 31)) * 31);
    }

    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final String toString() {
        yw0 yw0Var = this.c;
        if (yw0Var == null) {
            a();
            this.c = this;
            yw0Var = this;
        }
        if (yw0Var != this) {
            return yw0Var.toString();
        }
        String str = this.f;
        return "<init>".equals(str) ? "constructor (Kotlin reflection is not available)" : dl1.i("function ", str, " (Kotlin reflection is not available)");
    }
}
