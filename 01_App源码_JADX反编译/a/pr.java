package a;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.view.ViewPropertyAnimator;
import com.google.android.material.snackbar.SnackbarContentLayout;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class pr extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f471a;
    public final /* synthetic */ as b;

    public /* synthetic */ pr(as asVar, int i, int i2) {
        this.f471a = i2;
        this.b = asVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i = this.f471a;
        as asVar = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                asVar.b();
                break;
            default:
                asVar.b();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f471a) {
            case 1:
                as asVar = this.b;
                SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) asVar.j;
                snackbarContentLayout.c.setAlpha(1.0f);
                ViewPropertyAnimator alpha = snackbarContentLayout.c.animate().alpha(0.0f);
                long j = asVar.b;
                ViewPropertyAnimator duration = alpha.setDuration(j);
                TimeInterpolator timeInterpolator = snackbarContentLayout.e;
                long j2 = 0;
                duration.setInterpolator(timeInterpolator).setStartDelay(j2).start();
                if (snackbarContentLayout.d.getVisibility() == 0) {
                    snackbarContentLayout.d.setAlpha(1.0f);
                    snackbarContentLayout.d.animate().alpha(0.0f).setDuration(j).setInterpolator(timeInterpolator).setStartDelay(j2).start();
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
