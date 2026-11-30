package a;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class dt1 implements View.OnApplyWindowInsetsListener {

    /* renamed from: a, reason: collision with root package name */
    public lx1 f117a = null;
    public final /* synthetic */ View b;
    public final /* synthetic */ z51 c;

    public dt1(View view, z51 z51Var) {
        this.b = view;
        this.c = z51Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        lx1 h = lx1.h(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        z51 z51Var = this.c;
        if (i < 30) {
            et1.a(windowInsets, this.b);
            if (h.equals(this.f117a)) {
                return z51Var.u(view, h).g();
            }
        }
        this.f117a = h;
        lx1 u = z51Var.u(view, h);
        if (i >= 30) {
            return u.g();
        }
        WeakHashMap weakHashMap = qt1.f501a;
        ct1.c(view);
        return u.g();
    }
}
