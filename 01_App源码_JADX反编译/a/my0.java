package a;

/* loaded from: classes.dex */
public final class my0 {

    /* renamed from: a, reason: collision with root package name */
    public ey0 f394a;
    public jy0 b;

    public final void a(ly0 ly0Var, dy0 dy0Var) {
        ey0 a2 = dy0Var.a();
        ey0 ey0Var = this.f394a;
        xk1.A(ey0Var, "state1");
        if (a2.compareTo(ey0Var) < 0) {
            ey0Var = a2;
        }
        this.f394a = ey0Var;
        this.b.c(ly0Var, dy0Var);
        this.f394a = a2;
    }
}
