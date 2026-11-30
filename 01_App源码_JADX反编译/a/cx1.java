package a;

/* loaded from: classes.dex */
public abstract class cx1 {

    /* renamed from: a, reason: collision with root package name */
    public final lx1 f91a;
    public lv0[] b;

    public cx1() {
        this(new lx1());
    }

    public cx1(lx1 lx1Var) {
        this.f91a = lx1Var;
    }

    public final void a() {
        lv0[] lv0VarArr = this.b;
        if (lv0VarArr != null) {
            lv0 lv0Var = lv0VarArr[q30.u0(1)];
            lv0 lv0Var2 = this.b[q30.u0(2)];
            lx1 lx1Var = this.f91a;
            if (lv0Var2 == null) {
                lv0Var2 = lx1Var.f364a.f(2);
            }
            if (lv0Var == null) {
                lv0Var = lx1Var.f364a.f(1);
            }
            g(lv0.a(lv0Var, lv0Var2));
            lv0 lv0Var3 = this.b[q30.u0(16)];
            if (lv0Var3 != null) {
                f(lv0Var3);
            }
            lv0 lv0Var4 = this.b[q30.u0(32)];
            if (lv0Var4 != null) {
                d(lv0Var4);
            }
            lv0 lv0Var5 = this.b[q30.u0(64)];
            if (lv0Var5 != null) {
                h(lv0Var5);
            }
        }
    }

    public abstract lx1 b();

    public void c(int i, lv0 lv0Var) {
        if (this.b == null) {
            this.b = new lv0[9];
        }
        for (int i2 = 1; i2 <= 256; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.b[q30.u0(i2)] = lv0Var;
            }
        }
    }

    public void d(lv0 lv0Var) {
    }

    public abstract void e(lv0 lv0Var);

    public void f(lv0 lv0Var) {
    }

    public abstract void g(lv0 lv0Var);

    public void h(lv0 lv0Var) {
    }
}
