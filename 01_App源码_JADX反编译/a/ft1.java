package a;

import android.view.View;
import android.view.WindowInsets;

/* loaded from: classes.dex */
public abstract class ft1 {
    public static lx1 a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        lx1 h = lx1.h(null, rootWindowInsets);
        ix1 ix1Var = h.f364a;
        ix1Var.p(h);
        ix1Var.d(view.getRootView());
        return h;
    }

    public static int b(View view) {
        return view.getScrollIndicators();
    }

    public static void c(View view, int i) {
        view.setScrollIndicators(i);
    }

    public static void d(View view, int i, int i2) {
        view.setScrollIndicators(i, i2);
    }
}
