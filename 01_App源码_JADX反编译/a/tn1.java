package a;

import android.graphics.Typeface;

/* loaded from: classes.dex */
public final class tn1 extends xk1 {
    public final /* synthetic */ xk1 E;
    public final /* synthetic */ vn1 F;

    public tn1(vn1 vn1Var, xk1 xk1Var) {
        this.F = vn1Var;
        this.E = xk1Var;
    }

    @Override // a.xk1
    public final void O0(int i) {
        this.F.m = true;
        this.E.O0(i);
    }

    @Override // a.xk1
    public final void P0(Typeface typeface) {
        vn1 vn1Var = this.F;
        vn1Var.n = Typeface.create(typeface, vn1Var.c);
        vn1Var.m = true;
        this.E.Q0(vn1Var.n, false);
    }
}
