package a;

import android.view.WindowInsets;

/* loaded from: classes.dex */
public class ex1 extends dx1 {
    public lv0 m;

    public ex1(lx1 lx1Var, WindowInsets windowInsets) {
        super(lx1Var, windowInsets);
        this.m = null;
    }

    @Override // a.ix1
    public lx1 b() {
        return lx1.h(null, this.c.consumeStableInsets());
    }

    @Override // a.ix1
    public lx1 c() {
        return lx1.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override // a.ix1
    public final lv0 h() {
        if (this.m == null) {
            WindowInsets windowInsets = this.c;
            this.m = lv0.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.m;
    }

    @Override // a.ix1
    public boolean m() {
        return this.c.isConsumed();
    }

    @Override // a.ix1
    public void q(lv0 lv0Var) {
        this.m = lv0Var;
    }
}
