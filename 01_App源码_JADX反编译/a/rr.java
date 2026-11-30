package a;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.view.ViewPropertyAnimator;
import com.google.android.material.snackbar.SnackbarContentLayout;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class rr extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f517a;
    public final /* synthetic */ as b;

    public /* synthetic */ rr(as asVar, int i) {
        this.f517a = i;
        this.b = asVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i = this.f517a;
        as asVar = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                asVar.c();
                break;
            default:
                asVar.c();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f517a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                as asVar = this.b;
                az azVar = asVar.j;
                int i = asVar.c;
                int i2 = asVar.f29a;
                int i3 = i - i2;
                SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) azVar;
                snackbarContentLayout.c.setAlpha(0.0f);
                long j = i2;
                ViewPropertyAnimator duration = snackbarContentLayout.c.animate().alpha(1.0f).setDuration(j);
                TimeInterpolator timeInterpolator = snackbarContentLayout.e;
                long j2 = i3;
                duration.setInterpolator(timeInterpolator).setStartDelay(j2).start();
                if (snackbarContentLayout.d.getVisibility() == 0) {
                    snackbarContentLayout.d.setAlpha(0.0f);
                    snackbarContentLayout.d.animate().alpha(1.0f).setDuration(j).setInterpolator(timeInterpolator).setStartDelay(j2).start();
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
