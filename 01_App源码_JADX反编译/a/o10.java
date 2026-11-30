package a;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public final class o10 extends e21 {
    public final RectF v;

    public o10(o10 o10Var) {
        super(o10Var);
        this.v = o10Var.v;
    }

    public o10(xj1 xj1Var, RectF rectF) {
        super(xj1Var);
        this.v = rectF;
    }

    @Override // a.e21, android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        p10 p10Var = new p10(this);
        p10Var.invalidateSelf();
        return p10Var;
    }
}
