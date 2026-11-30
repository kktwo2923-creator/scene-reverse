package a;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class rw1 implements View.OnApplyWindowInsetsListener {

    /* renamed from: a, reason: collision with root package name */
    public final mv0 f527a;
    public lx1 b;

    public rw1(View view, mv0 mv0Var) {
        lx1 lx1Var;
        this.f527a = mv0Var;
        WeakHashMap weakHashMap = qt1.f501a;
        lx1 a2 = ft1.a(view);
        if (a2 != null) {
            int i = Build.VERSION.SDK_INT;
            lx1Var = (i >= 30 ? new bx1(a2) : i >= 29 ? new ax1(a2) : new yw1(a2)).b();
        } else {
            lx1Var = null;
        }
        this.b = lx1Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        ix1 ix1Var;
        if (!view.isLaidOut()) {
            this.b = lx1.h(view, windowInsets);
            return sw1.i(view, windowInsets);
        }
        lx1 h = lx1.h(view, windowInsets);
        if (this.b == null) {
            WeakHashMap weakHashMap = qt1.f501a;
            this.b = ft1.a(view);
        }
        if (this.b == null) {
            this.b = h;
            return sw1.i(view, windowInsets);
        }
        mv0 j = sw1.j(view);
        if (j != null && Objects.equals(j.f390a, windowInsets)) {
            return sw1.i(view, windowInsets);
        }
        lx1 lx1Var = this.b;
        int i = 1;
        int i2 = 0;
        while (true) {
            ix1Var = h.f364a;
            if (i > 256) {
                break;
            }
            if (!ix1Var.f(i).equals(lx1Var.f364a.f(i))) {
                i2 |= i;
            }
            i <<= 1;
        }
        if (i2 == 0) {
            return sw1.i(view, windowInsets);
        }
        lx1 lx1Var2 = this.b;
        ww1 ww1Var = new ww1(i2, (i2 & 8) != 0 ? ix1Var.f(8).d > lx1Var2.f364a.f(8).d ? sw1.e : sw1.f : sw1.g, 160L);
        ww1Var.f694a.d(0.0f);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(ww1Var.f694a.a());
        lv0 f = ix1Var.f(i2);
        lv0 f2 = lx1Var2.f364a.f(i2);
        int min = Math.min(f.f361a, f2.f361a);
        int i3 = f.b;
        int i4 = f2.b;
        int min2 = Math.min(i3, i4);
        int i5 = f.c;
        int i6 = f2.c;
        int min3 = Math.min(i5, i6);
        int i7 = f.d;
        int i8 = i2;
        int i9 = f2.d;
        sn snVar = new sn(lv0.b(min, min2, min3, Math.min(i7, i9)), 5, lv0.b(Math.max(f.f361a, f2.f361a), Math.max(i3, i4), Math.max(i5, i6), Math.max(i7, i9)));
        sw1.f(view, windowInsets, false);
        duration.addUpdateListener(new pw1(ww1Var, h, lx1Var2, i8, view));
        duration.addListener(new yu1(this, ww1Var, view, 1));
        k61.a(view, new qw1(view, ww1Var, snVar, duration));
        this.b = h;
        return sw1.i(view, windowInsets);
    }
}
