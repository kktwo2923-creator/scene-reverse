package a;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes.dex */
public final class jk0 extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public boolean f281a;
    public final /* synthetic */ boolean b = false;
    public final /* synthetic */ sn c = null;
    public final /* synthetic */ qk0 d;

    public jk0(qk0 qk0Var) {
        this.d = qk0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f281a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        qk0 qk0Var = this.d;
        qk0Var.r = 0;
        qk0Var.l = null;
        if (this.f281a) {
            return;
        }
        boolean z = this.b;
        qk0Var.s.a(z ? 8 : 4, z);
        sn snVar = this.c;
        if (snVar == null) {
            return;
        }
        dl1.t(snVar.d);
        throw null;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        qk0 qk0Var = this.d;
        qk0Var.s.a(0, this.b);
        qk0Var.r = 1;
        qk0Var.l = animator;
        this.f281a = false;
    }
}
