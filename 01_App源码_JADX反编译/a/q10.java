package a;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public abstract class q10 extends f21 {
    public static final /* synthetic */ int A = 0;
    public o10 z;

    public q10(o10 o10Var) {
        super(o10Var);
        this.z = o10Var;
    }

    @Override // a.f21, android.graphics.drawable.Drawable
    public final Drawable mutate() {
        this.z = new o10(this.z);
        return this;
    }

    public final void p(float f, float f2, float f3, float f4) {
        RectF rectF = this.z.v;
        if (f == rectF.left && f2 == rectF.top && f3 == rectF.right && f4 == rectF.bottom) {
            return;
        }
        rectF.set(f, f2, f3, f4);
        invalidateSelf();
    }
}
