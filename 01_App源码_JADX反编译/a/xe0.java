package a;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* loaded from: classes.dex */
public final class xe0 extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f708a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public xe0(boolean z, View view, View view2) {
        this.f708a = z;
        this.b = view;
        this.c = view2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        super.onAnimationCancel(animator);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.f708a) {
            return;
        }
        ((View) this.b).setVisibility(4);
        View view = (View) this.c;
        view.setAlpha(1.0f);
        view.setVisibility(0);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        if (this.f708a) {
            ((View) this.b).setVisibility(0);
            View view = (View) this.c;
            view.setAlpha(0.0f);
            view.setVisibility(4);
        }
    }
}
