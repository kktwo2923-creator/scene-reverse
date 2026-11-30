package a;

/* loaded from: classes.dex */
public final class ar0 implements bu0, eg1, nu1 {
    public final mu1 c;
    public androidx.lifecycle.a d = null;
    public dg1 e = null;

    public ar0(mu1 mu1Var) {
        this.c = mu1Var;
    }

    public final void a(dy0 dy0Var) {
        this.d.e(dy0Var);
    }

    public final void b() {
        if (this.d == null) {
            this.d = new androidx.lifecycle.a(this);
            this.e = new dg1(this);
        }
    }

    @Override // a.ly0
    public final fy0 getLifecycle() {
        b();
        return this.d;
    }

    @Override // a.eg1
    public final cg1 getSavedStateRegistry() {
        b();
        return this.e.b;
    }

    @Override // a.nu1
    public final mu1 getViewModelStore() {
        b();
        return this.c;
    }
}
