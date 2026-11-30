package a;

/* loaded from: classes.dex */
public abstract class g00 extends g implements nz {
    public static final f00 d = new f00(0);

    public g00() {
        super(mz.c);
    }

    @Override // a.g, a.c00
    public final c00 d(b00 b00Var) {
        xk1.A(b00Var, "key");
        boolean z = b00Var instanceof h;
        sd0 sd0Var = sd0.c;
        if (z) {
            h hVar = (h) b00Var;
            b00 b00Var2 = this.c;
            xk1.A(b00Var2, "key");
            if ((b00Var2 == hVar || hVar.d == b00Var2) && ((a00) hVar.c.i(this)) != null) {
                return sd0Var;
            }
        } else if (mz.c == b00Var) {
            return sd0Var;
        }
        return this;
    }

    @Override // a.g, a.c00
    public final a00 g(b00 b00Var) {
        xk1.A(b00Var, "key");
        if (!(b00Var instanceof h)) {
            if (mz.c == b00Var) {
                return this;
            }
            return null;
        }
        h hVar = (h) b00Var;
        b00 b00Var2 = this.c;
        xk1.A(b00Var2, "key");
        if (b00Var2 != hVar && hVar.d != b00Var2) {
            return null;
        }
        a00 a00Var = (a00) hVar.c.i(this);
        if (a00Var instanceof a00) {
            return a00Var;
        }
        return null;
    }

    public abstract void h(c00 c00Var, Runnable runnable);

    public boolean j() {
        return !(this instanceof rr1);
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + q30.a0(this);
    }
}
