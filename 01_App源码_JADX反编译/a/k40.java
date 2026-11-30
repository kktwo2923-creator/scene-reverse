package a;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class k40 extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f301a;
    public final /* synthetic */ View b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ kl1 d;
    public final /* synthetic */ n40 e;

    public k40(ViewGroup viewGroup, View view, boolean z, kl1 kl1Var, n40 n40Var) {
        this.f301a = viewGroup;
        this.b = view;
        this.c = z;
        this.d = kl1Var;
        this.e = n40Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ViewGroup viewGroup = this.f301a;
        View view = this.b;
        viewGroup.endViewTransition(view);
        if (this.c) {
            wk1.a(this.d.f319a, view);
        }
        this.e.b();
    }
}
