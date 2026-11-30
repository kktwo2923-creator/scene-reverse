package a;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class d40 extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f97a;
    public final /* synthetic */ e40 b;
    public final /* synthetic */ ViewPropertyAnimator c;
    public final /* synthetic */ View d;
    public final /* synthetic */ g40 e;

    public /* synthetic */ d40(g40 g40Var, e40 e40Var, ViewPropertyAnimator viewPropertyAnimator, View view, int i) {
        this.f97a = i;
        this.e = g40Var;
        this.b = e40Var;
        this.c = viewPropertyAnimator;
        this.d = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i = this.f97a;
        g40 g40Var = this.e;
        e40 e40Var = this.b;
        View view = this.d;
        ViewPropertyAnimator viewPropertyAnimator = this.c;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                g40Var.c(e40Var.f126a);
                g40Var.r.remove(e40Var.f126a);
                g40Var.i();
                break;
            default:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                g40Var.c(e40Var.b);
                g40Var.r.remove(e40Var.b);
                g40Var.i();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i = this.f97a;
        g40 g40Var = this.e;
        e40 e40Var = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                vc1 vc1Var = e40Var.f126a;
                g40Var.getClass();
                break;
            default:
                vc1 vc1Var2 = e40Var.b;
                g40Var.getClass();
                break;
        }
    }
}
