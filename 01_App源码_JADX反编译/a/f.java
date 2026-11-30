package a;

/* loaded from: classes.dex */
public abstract class f extends uw0 implements kz, l00 {
    public final c00 e;

    public f(c00 c00Var, boolean z) {
        super(z);
        F((lw0) c00Var.g(mz.f));
        this.e = c00Var.c(this);
    }

    @Override // a.uw0
    public final void E(sm0 sm0Var) {
        q30.r0(this.e, sm0Var);
    }

    @Override // a.uw0
    public String J() {
        return super.J();
    }

    @Override // a.uw0
    public final void M(Object obj) {
        if (obj instanceof ix) {
            ix ixVar = (ix) obj;
            Throwable th = ixVar.f263a;
            ixVar.getClass();
            ix.b.get(ixVar);
        }
    }

    public final void S(int i, f fVar, as0 as0Var) {
        if (i == 0) {
            throw null;
        }
        int i2 = i - 1;
        if (i2 == 0) {
            q30.C1(as0Var, fVar, this);
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                xk1.A(as0Var, "<this>");
                xk1.A0(xk1.P(fVar, this, as0Var)).j(ur1.f627a);
                return;
            }
            if (i2 != 3) {
                throw new sm0();
            }
            try {
                c00 c00Var = this.e;
                Object P1 = xk1.P1(c00Var, null);
                try {
                    xk1.k(as0Var);
                    Object g = as0Var.g(fVar, this);
                    if (g != m00.c) {
                        j(g);
                    }
                } finally {
                    xk1.k1(c00Var, P1);
                }
            } catch (Throwable th) {
                j(xk1.R(th));
            }
        }
    }

    @Override // a.uw0, a.lw0
    public final boolean a() {
        return super.a();
    }

    @Override // a.l00
    public final c00 b() {
        return this.e;
    }

    @Override // a.kz
    public final c00 h() {
        return this.e;
    }

    @Override // a.kz
    public final void j(Object obj) {
        Throwable a2 = te1.a(obj);
        if (a2 != null) {
            obj = new ix(a2, false);
        }
        Object I = I(obj);
        if (I == xk1.j) {
            return;
        }
        n(I);
    }

    @Override // a.uw0
    public final String r() {
        return getClass().getSimpleName().concat(" was cancelled");
    }
}
