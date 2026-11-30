package a;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class ow extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f450a;
    public final /* synthetic */ pw b;

    public /* synthetic */ ow(pw pwVar, int i) {
        this.f450a = i;
        this.b = pwVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f450a) {
            case 1:
                this.b.b.g(false);
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f450a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                this.b.b.g(true);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
