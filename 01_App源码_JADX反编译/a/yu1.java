package a;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class yu1 extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f751a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ yu1(Object obj, Object obj2, Object obj3, int i) {
        this.f751a = i;
        this.d = obj;
        this.c = obj2;
        this.b = obj3;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.f751a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ((dv1) this.c).b((View) this.b);
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i = this.f751a;
        Object obj = this.c;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ((dv1) obj).a();
                break;
            default:
                ((ww1) obj).f694a.d(1.0f);
                sw1.e((View) this.b);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f751a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ((dv1) this.c).c();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
