package a;

/* loaded from: classes.dex */
public final class sr1 extends li1 {
    public final ThreadLocal g;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public sr1(kz kzVar, c00 c00Var) {
        super(kzVar, c00Var.g(r0) == null ? c00Var.c(r0) : c00Var);
        tr1 tr1Var = tr1.c;
        this.g = new ThreadLocal();
        if (kzVar.h().g(mz.c) instanceof g00) {
            return;
        }
        Object P1 = xk1.P1(c00Var, null);
        xk1.k1(c00Var, P1);
        U(c00Var, P1);
    }

    public final boolean T() {
        boolean z = this.threadLocalIsSet && this.g.get() == null;
        this.g.remove();
        return !z;
    }

    public final void U(c00 c00Var, Object obj) {
        this.threadLocalIsSet = true;
        this.g.set(new y61(c00Var, obj));
    }

    @Override // a.li1, a.uw0
    public final void n(Object obj) {
        if (this.threadLocalIsSet) {
            y61 y61Var = (y61) this.g.get();
            if (y61Var != null) {
                xk1.k1((c00) y61Var.c, y61Var.d);
            }
            this.g.remove();
        }
        Object k1 = q30.k1(obj);
        kz kzVar = this.f;
        c00 h = kzVar.h();
        Object P1 = xk1.P1(h, null);
        sr1 K1 = P1 != xk1.x ? q30.K1(kzVar, h, P1) : null;
        try {
            this.f.j(k1);
        } finally {
            if (K1 == null || K1.T()) {
                xk1.k1(h, P1);
            }
        }
    }
}
