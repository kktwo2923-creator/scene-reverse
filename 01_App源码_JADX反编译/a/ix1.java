package a;

import android.os.Build;
import android.view.View;

/* loaded from: classes.dex */
public class ix1 {
    public static final lx1 b;

    /* renamed from: a, reason: collision with root package name */
    public final lx1 f264a;

    static {
        int i = Build.VERSION.SDK_INT;
        b = (i >= 30 ? new bx1() : i >= 29 ? new ax1() : new yw1()).b().f364a.a().f364a.b().f364a.c();
    }

    public ix1(lx1 lx1Var) {
        this.f264a = lx1Var;
    }

    public lx1 a() {
        return this.f264a;
    }

    public lx1 b() {
        return this.f264a;
    }

    public lx1 c() {
        return this.f264a;
    }

    public void d(View view) {
    }

    public bb0 e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ix1)) {
            return false;
        }
        ix1 ix1Var = (ix1) obj;
        return n() == ix1Var.n() && m() == ix1Var.m() && x51.a(j(), ix1Var.j()) && x51.a(h(), ix1Var.h()) && x51.a(e(), ix1Var.e());
    }

    public lv0 f(int i) {
        return lv0.e;
    }

    public lv0 g() {
        return j();
    }

    public lv0 h() {
        return lv0.e;
    }

    public int hashCode() {
        return x51.b(Boolean.valueOf(n()), Boolean.valueOf(m()), j(), h(), e());
    }

    public lv0 i() {
        return j();
    }

    public lv0 j() {
        return lv0.e;
    }

    public lv0 k() {
        return j();
    }

    public lx1 l(int i, int i2, int i3, int i4) {
        return b;
    }

    public boolean m() {
        return false;
    }

    public boolean n() {
        return false;
    }

    public void o(lv0[] lv0VarArr) {
    }

    public void p(lx1 lx1Var) {
    }

    public void q(lv0 lv0Var) {
    }
}
