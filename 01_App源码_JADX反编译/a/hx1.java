package a;

import android.graphics.Insets;
import android.view.View;
import android.view.WindowInsets;

/* loaded from: classes.dex */
public final class hx1 extends gx1 {
    public static final lx1 q;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        q = lx1.h(null, windowInsets);
    }

    public hx1(lx1 lx1Var, WindowInsets windowInsets) {
        super(lx1Var, windowInsets);
    }

    @Override // a.dx1, a.ix1
    public final void d(View view) {
    }

    @Override // a.dx1, a.ix1
    public lv0 f(int i) {
        Insets insets;
        insets = this.c.getInsets(kx1.a(i));
        return lv0.c(insets);
    }
}
