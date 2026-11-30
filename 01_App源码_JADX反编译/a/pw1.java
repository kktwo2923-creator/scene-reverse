package a;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* loaded from: classes.dex */
public final class pw1 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ww1 f476a;
    public final /* synthetic */ lx1 b;
    public final /* synthetic */ lx1 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ View e;

    public pw1(ww1 ww1Var, lx1 lx1Var, lx1 lx1Var2, int i, View view) {
        this.f476a = ww1Var;
        this.b = lx1Var;
        this.c = lx1Var2;
        this.d = i;
        this.e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        ww1 ww1Var = this.f476a;
        ww1Var.f694a.d(animatedFraction);
        float b = ww1Var.f694a.b();
        PathInterpolator pathInterpolator = sw1.e;
        int i = Build.VERSION.SDK_INT;
        lx1 lx1Var = this.b;
        cx1 bx1Var = i >= 30 ? new bx1(lx1Var) : i >= 29 ? new ax1(lx1Var) : new yw1(lx1Var);
        for (int i2 = 1; i2 <= 256; i2 <<= 1) {
            if ((this.d & i2) == 0) {
                bx1Var.c(i2, lx1Var.f364a.f(i2));
            } else {
                lv0 f = lx1Var.f364a.f(i2);
                lv0 f2 = this.c.f364a.f(i2);
                float f3 = 1.0f - b;
                bx1Var.c(i2, lx1.e(f, (int) (((f.f361a - f2.f361a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        sw1.g(this.e, bx1Var.b(), Collections.singletonList(ww1Var));
    }
}
