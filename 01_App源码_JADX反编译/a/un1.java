package a;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;

/* loaded from: classes.dex */
public final class un1 extends xk1 {
    public final /* synthetic */ Context E;
    public final /* synthetic */ TextPaint F;
    public final /* synthetic */ xk1 G;
    public final /* synthetic */ vn1 H;

    public un1(vn1 vn1Var, Context context, TextPaint textPaint, xk1 xk1Var) {
        this.H = vn1Var;
        this.E = context;
        this.F = textPaint;
        this.G = xk1Var;
    }

    @Override // a.xk1
    public final void O0(int i) {
        this.G.O0(i);
    }

    @Override // a.xk1
    public final void Q0(Typeface typeface, boolean z) {
        this.H.g(this.E, this.F, typeface);
        this.G.Q0(typeface, z);
    }
}
