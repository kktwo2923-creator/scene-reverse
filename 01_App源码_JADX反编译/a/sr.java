package a;

import android.animation.ValueAnimator;

/* loaded from: classes.dex */
public final class sr implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ as f556a;

    public sr(as asVar, int i) {
        this.f556a = asVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        lf0 lf0Var = as.u;
        this.f556a.i.setTranslationY(intValue);
    }
}
