package a;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class lx1 {
    public static final lx1 b;

    /* renamed from: a, reason: collision with root package name */
    public final ix1 f364a;

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            b = hx1.q;
        } else {
            b = ix1.b;
        }
    }

    public lx1() {
        this.f364a = new ix1(this);
    }

    public lx1(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            this.f364a = new hx1(this, windowInsets);
            return;
        }
        if (i >= 29) {
            this.f364a = new gx1(this, windowInsets);
        } else if (i >= 28) {
            this.f364a = new fx1(this, windowInsets);
        } else {
            this.f364a = new ex1(this, windowInsets);
        }
    }

    public static lv0 e(lv0 lv0Var, int i, int i2, int i3, int i4) {
        int max = Math.max(0, lv0Var.f361a - i);
        int max2 = Math.max(0, lv0Var.b - i2);
        int max3 = Math.max(0, lv0Var.c - i3);
        int max4 = Math.max(0, lv0Var.d - i4);
        return (max == i && max2 == i2 && max3 == i3 && max4 == i4) ? lv0Var : lv0.b(max, max2, max3, max4);
    }

    public static lx1 h(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        lx1 lx1Var = new lx1(windowInsets);
        if (view != null) {
            WeakHashMap weakHashMap = qt1.f501a;
            if (bt1.b(view)) {
                lx1 a2 = ft1.a(view);
                ix1 ix1Var = lx1Var.f364a;
                ix1Var.p(a2);
                ix1Var.d(view.getRootView());
            }
        }
        return lx1Var;
    }

    public final int a() {
        return this.f364a.j().d;
    }

    public final int b() {
        return this.f364a.j().f361a;
    }

    public final int c() {
        return this.f364a.j().c;
    }

    public final int d() {
        return this.f364a.j().b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lx1)) {
            return false;
        }
        return x51.a(this.f364a, ((lx1) obj).f364a);
    }

    public final lx1 f(int i, int i2, int i3, int i4) {
        int i5 = Build.VERSION.SDK_INT;
        cx1 bx1Var = i5 >= 30 ? new bx1(this) : i5 >= 29 ? new ax1(this) : new yw1(this);
        bx1Var.g(lv0.b(i, i2, i3, i4));
        return bx1Var.b();
    }

    public final WindowInsets g() {
        ix1 ix1Var = this.f364a;
        if (ix1Var instanceof dx1) {
            return ((dx1) ix1Var).c;
        }
        return null;
    }

    public final int hashCode() {
        ix1 ix1Var = this.f364a;
        if (ix1Var == null) {
            return 0;
        }
        return ix1Var.hashCode();
    }
}
