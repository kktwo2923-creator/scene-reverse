package a;

import android.view.WindowInsets;

/* loaded from: classes.dex */
public class ax1 extends cx1 {
    public final WindowInsets.Builder c;

    public ax1() {
        this.c = zw1.b();
    }

    public ax1(lx1 lx1Var) {
        super(lx1Var);
        WindowInsets g = lx1Var.g();
        this.c = g != null ? zw1.c(g) : zw1.b();
    }

    @Override // a.cx1
    public lx1 b() {
        WindowInsets build;
        a();
        build = this.c.build();
        lx1 h = lx1.h(null, build);
        h.f364a.o(this.b);
        return h;
    }

    @Override // a.cx1
    public void d(lv0 lv0Var) {
        this.c.setMandatorySystemGestureInsets(lv0Var.d());
    }

    @Override // a.cx1
    public void e(lv0 lv0Var) {
        this.c.setStableInsets(lv0Var.d());
    }

    @Override // a.cx1
    public void f(lv0 lv0Var) {
        this.c.setSystemGestureInsets(lv0Var.d());
    }

    @Override // a.cx1
    public void g(lv0 lv0Var) {
        this.c.setSystemWindowInsets(lv0Var.d());
    }

    @Override // a.cx1
    public void h(lv0 lv0Var) {
        this.c.setTappableElementInsets(lv0Var.d());
    }
}
