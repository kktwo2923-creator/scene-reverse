package a;

/* loaded from: classes.dex */
public final class er extends cu {
    public final dr[] c;

    public er(dr[] drVarArr) {
        this.c = drVarArr;
    }

    @Override // a.cu
    public final void a(Throwable th) {
        c();
    }

    public final void c() {
        for (dr drVar : this.c) {
            cb0 cb0Var = drVar.h;
            if (cb0Var == null) {
                xk1.C1("handle");
                throw null;
            }
            cb0Var.c();
        }
    }

    @Override // a.wr0
    public final Object i(Object obj) {
        c();
        return ur1.f627a;
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.c + ']';
    }
}
