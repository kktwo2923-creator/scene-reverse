package a;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class b40 extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ View c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public b40(g40 g40Var, vc1 vc1Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f39a = 0;
        this.e = g40Var;
        this.b = vc1Var;
        this.d = viewPropertyAnimator;
        this.c = view;
    }

    public /* synthetic */ b40(g40 g40Var, Object obj, View view, ViewPropertyAnimator viewPropertyAnimator, int i) {
        this.f39a = i;
        this.e = g40Var;
        this.b = obj;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.f39a) {
            case 1:
                this.c.setAlpha(1.0f);
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i = this.f39a;
        Object obj = this.e;
        View view = this.c;
        Object obj2 = this.d;
        Object obj3 = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ((ViewPropertyAnimator) obj2).setListener(null);
                view.setAlpha(1.0f);
                g40 g40Var = (g40) obj;
                vc1 vc1Var = (vc1) obj3;
                g40Var.c(vc1Var);
                g40Var.q.remove(vc1Var);
                g40Var.i();
                break;
            case 1:
                ((ViewPropertyAnimator) obj2).setListener(null);
                g40 g40Var2 = (g40) obj;
                vc1 vc1Var2 = (vc1) obj3;
                g40Var2.c(vc1Var2);
                g40Var2.o.remove(vc1Var2);
                g40Var2.i();
                break;
            default:
                ((ViewGroup) obj3).endViewTransition(view);
                animator.removeListener(this);
                tm0 tm0Var = (tm0) obj2;
                View view2 = tm0Var.H;
                if (view2 != null && tm0Var.B) {
                    view2.setVisibility(8);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i = this.f39a;
        Object obj = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ((g40) obj).getClass();
                break;
            case 1:
                ((g40) obj).getClass();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
