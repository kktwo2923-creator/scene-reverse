package a;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* loaded from: classes.dex */
public abstract class dx1 extends ix1 {
    public static boolean h = false;
    public static Method i;
    public static Class j;
    public static Field k;
    public static Field l;
    public final WindowInsets c;
    public lv0[] d;
    public lv0 e;
    public lx1 f;
    public lv0 g;

    public dx1(lx1 lx1Var, WindowInsets windowInsets) {
        super(lx1Var);
        this.e = null;
        this.c = windowInsets;
    }

    @SuppressLint({"WrongConstant"})
    private lv0 r(int i2, boolean z) {
        lv0 lv0Var = lv0.e;
        for (int i3 = 1; i3 <= 256; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                lv0Var = lv0.a(lv0Var, s(i3, z));
            }
        }
        return lv0Var;
    }

    private lv0 t() {
        lx1 lx1Var = this.f;
        return lx1Var != null ? lx1Var.f364a.h() : lv0.e;
    }

    private lv0 u(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }
        if (!h) {
            v();
        }
        Method method = i;
        if (method != null && j != null && k != null) {
            try {
                Object invoke = method.invoke(view, new Object[0]);
                if (invoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) k.get(l.get(invoke));
                if (rect != null) {
                    return lv0.b(rect.left, rect.top, rect.right, rect.bottom);
                }
                return null;
            } catch (ReflectiveOperationException e) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
            }
        }
        return null;
    }

    @SuppressLint({"PrivateApi"})
    private static void v() {
        try {
            i = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            j = cls;
            k = cls.getDeclaredField("mVisibleInsets");
            l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            k.setAccessible(true);
            l.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
        }
        h = true;
    }

    @Override // a.ix1
    public void d(View view) {
        lv0 u = u(view);
        if (u == null) {
            u = lv0.e;
        }
        w(u);
    }

    @Override // a.ix1
    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return Objects.equals(this.g, ((dx1) obj).g);
        }
        return false;
    }

    @Override // a.ix1
    public lv0 f(int i2) {
        return r(i2, false);
    }

    @Override // a.ix1
    public final lv0 j() {
        if (this.e == null) {
            WindowInsets windowInsets = this.c;
            this.e = lv0.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.e;
    }

    @Override // a.ix1
    public lx1 l(int i2, int i3, int i4, int i5) {
        lx1 h2 = lx1.h(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        cx1 bx1Var = i6 >= 30 ? new bx1(h2) : i6 >= 29 ? new ax1(h2) : new yw1(h2);
        bx1Var.g(lx1.e(j(), i2, i3, i4, i5));
        bx1Var.e(lx1.e(h(), i2, i3, i4, i5));
        return bx1Var.b();
    }

    @Override // a.ix1
    public boolean n() {
        return this.c.isRound();
    }

    @Override // a.ix1
    public void o(lv0[] lv0VarArr) {
        this.d = lv0VarArr;
    }

    @Override // a.ix1
    public void p(lx1 lx1Var) {
        this.f = lx1Var;
    }

    public lv0 s(int i2, boolean z) {
        lv0 h2;
        int i3;
        if (i2 == 1) {
            return z ? lv0.b(0, Math.max(t().b, j().b), 0, 0) : lv0.b(0, j().b, 0, 0);
        }
        if (i2 == 2) {
            if (z) {
                lv0 t = t();
                lv0 h3 = h();
                return lv0.b(Math.max(t.f361a, h3.f361a), 0, Math.max(t.c, h3.c), Math.max(t.d, h3.d));
            }
            lv0 j2 = j();
            lx1 lx1Var = this.f;
            h2 = lx1Var != null ? lx1Var.f364a.h() : null;
            int i4 = j2.d;
            if (h2 != null) {
                i4 = Math.min(i4, h2.d);
            }
            return lv0.b(j2.f361a, 0, j2.c, i4);
        }
        lv0 lv0Var = lv0.e;
        if (i2 == 8) {
            lv0[] lv0VarArr = this.d;
            h2 = lv0VarArr != null ? lv0VarArr[q30.u0(8)] : null;
            if (h2 != null) {
                return h2;
            }
            lv0 j3 = j();
            lv0 t2 = t();
            int i5 = j3.d;
            if (i5 > t2.d) {
                return lv0.b(0, 0, 0, i5);
            }
            lv0 lv0Var2 = this.g;
            return (lv0Var2 == null || lv0Var2.equals(lv0Var) || (i3 = this.g.d) <= t2.d) ? lv0Var : lv0.b(0, 0, 0, i3);
        }
        if (i2 == 16) {
            return i();
        }
        if (i2 == 32) {
            return g();
        }
        if (i2 == 64) {
            return k();
        }
        if (i2 != 128) {
            return lv0Var;
        }
        lx1 lx1Var2 = this.f;
        bb0 e = lx1Var2 != null ? lx1Var2.f364a.e() : e();
        if (e == null) {
            return lv0Var;
        }
        int i6 = Build.VERSION.SDK_INT;
        DisplayCutout displayCutout = e.f42a;
        return lv0.b(i6 >= 28 ? ab0.d(displayCutout) : 0, i6 >= 28 ? ab0.f(displayCutout) : 0, i6 >= 28 ? ab0.e(displayCutout) : 0, i6 >= 28 ? ab0.c(displayCutout) : 0);
    }

    public void w(lv0 lv0Var) {
        this.g = lv0Var;
    }
}
