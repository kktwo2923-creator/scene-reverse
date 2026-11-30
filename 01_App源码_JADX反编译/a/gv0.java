package a;

/* loaded from: classes.dex */
public final class gv0 implements ku1 {
    public final iu1[] c;

    public gv0(iu1... iu1VarArr) {
        xk1.A(iu1VarArr, "initializers");
        this.c = iu1VarArr;
    }

    @Override // a.ku1
    public final hu1 d(Class cls, q41 q41Var) {
        hu1 hu1Var = null;
        for (iu1 iu1Var : this.c) {
            if (xk1.g(iu1Var.f261a, cls)) {
                Object i = iu1Var.b.i(q41Var);
                hu1Var = i instanceof hu1 ? (hu1) i : null;
            }
        }
        if (hu1Var != null) {
            return hu1Var;
        }
        throw new IllegalArgumentException("No initializer set for given class ".concat(cls.getName()));
    }
}
