package a;

/* loaded from: classes.dex */
public abstract class g implements a00 {
    public final b00 c;

    public g(b00 b00Var) {
        this.c = b00Var;
    }

    @Override // a.c00
    public final c00 c(c00 c00Var) {
        xk1.A(c00Var, "context");
        return xk1.T0(this, c00Var);
    }

    @Override // a.c00
    public c00 d(b00 b00Var) {
        return xk1.J0(this, b00Var);
    }

    @Override // a.c00
    public a00 g(b00 b00Var) {
        return xk1.c0(this, b00Var);
    }

    @Override // a.a00
    public final b00 getKey() {
        return this.c;
    }

    @Override // a.c00
    public final Object k(Object obj, as0 as0Var) {
        return as0Var.g(obj, this);
    }
}
