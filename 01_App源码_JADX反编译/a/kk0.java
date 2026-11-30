package a;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes.dex */
public final class kk0 extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f317a = false;
    public final /* synthetic */ sn b = null;
    public final /* synthetic */ qk0 c;

    public kk0(qk0 qk0Var) {
        this.c = qk0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        qk0 qk0Var = this.c;
        qk0Var.r = 0;
        qk0Var.l = null;
        sn snVar = this.b;
        if (snVar == null) {
            return;
        }
        dl1.t(snVar.d);
        throw null;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        qk0 qk0Var = this.c;
        qk0Var.s.a(0, this.f317a);
        qk0Var.r = 2;
        qk0Var.l = animator;
    }
}
