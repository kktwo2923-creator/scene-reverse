package a;

import android.animation.ValueAnimator;
import android.view.View;

/* loaded from: classes.dex */
public final class gn1 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f192a;
    public final /* synthetic */ View b;
    public final /* synthetic */ hn1 c;

    public gn1(hn1 hn1Var, View view, View view2) {
        this.c = hn1Var;
        this.f192a = view;
        this.b = view2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.c.c(this.f192a, this.b, valueAnimator.getAnimatedFraction());
    }
}
