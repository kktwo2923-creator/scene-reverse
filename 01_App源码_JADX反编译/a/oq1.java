package a;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.SearchInput;

/* loaded from: classes.dex */
public final class oq1 extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f442a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public oq1(SearchInput searchInput, vi1 vi1Var) {
        this.b = searchInput;
        this.c = vi1Var;
    }

    public /* synthetic */ oq1(Object obj, nq nqVar) {
        this.c = obj;
        this.b = nqVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i = this.f442a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ((nq) obj2).remove(animator);
                ((rq1) obj).o.remove(animator);
                break;
            default:
                xk1.A(animator, "animation");
                ((SearchInput) obj2).j = false;
                ((lr0) obj).b();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f442a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ((rq1) this.c).o.add(animator);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
