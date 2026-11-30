package a;

import android.animation.ValueAnimator;

/* loaded from: classes.dex */
public final class tr implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ as f593a;

    public tr(as asVar) {
        this.f593a = asVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        lf0 lf0Var = as.u;
        this.f593a.i.setTranslationY(intValue);
    }
}
