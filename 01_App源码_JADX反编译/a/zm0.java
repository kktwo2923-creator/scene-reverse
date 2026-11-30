package a;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class zm0 extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f772a;
    public final /* synthetic */ View b;
    public final /* synthetic */ tm0 c;
    public final /* synthetic */ go0 d;
    public final /* synthetic */ iu e;

    public zm0(ViewGroup viewGroup, View view, tm0 tm0Var, go0 go0Var, iu iuVar) {
        this.f772a = viewGroup;
        this.b = view;
        this.c = tm0Var;
        this.d = go0Var;
        this.e = iuVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ViewGroup viewGroup = this.f772a;
        View view = this.b;
        viewGroup.endViewTransition(view);
        tm0 tm0Var = this.c;
        rm0 rm0Var = tm0Var.K;
        Animator animator2 = rm0Var == null ? null : rm0Var.b;
        tm0Var.c().b = null;
        if (animator2 == null || viewGroup.indexOfChild(view) >= 0) {
            return;
        }
        this.d.c(tm0Var, this.e);
    }
}
