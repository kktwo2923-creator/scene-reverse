package a;

import android.graphics.Insets;
import android.view.WindowInsets;

/* loaded from: classes.dex */
public class gx1 extends fx1 {
    public lv0 n;
    public lv0 o;
    public lv0 p;

    public gx1(lx1 lx1Var, WindowInsets windowInsets) {
        super(lx1Var, windowInsets);
        this.n = null;
        this.o = null;
        this.p = null;
    }

    @Override // a.ix1
    public lv0 g() {
        Insets mandatorySystemGestureInsets;
        if (this.o == null) {
            mandatorySystemGestureInsets = this.c.getMandatorySystemGestureInsets();
            this.o = lv0.c(mandatorySystemGestureInsets);
        }
        return this.o;
    }

    @Override // a.ix1
    public lv0 i() {
        Insets systemGestureInsets;
        if (this.n == null) {
            systemGestureInsets = this.c.getSystemGestureInsets();
            this.n = lv0.c(systemGestureInsets);
        }
        return this.n;
    }

    @Override // a.ix1
    public lv0 k() {
        Insets tappableElementInsets;
        if (this.p == null) {
            tappableElementInsets = this.c.getTappableElementInsets();
            this.p = lv0.c(tappableElementInsets);
        }
        return this.p;
    }

    @Override // a.dx1, a.ix1
    public lx1 l(int i, int i2, int i3, int i4) {
        WindowInsets inset;
        inset = this.c.inset(i, i2, i3, i4);
        return lx1.h(null, inset);
    }

    @Override // a.ex1, a.ix1
    public void q(lv0 lv0Var) {
    }
}
