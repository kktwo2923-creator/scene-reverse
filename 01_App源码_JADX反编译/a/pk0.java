package a;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public abstract class pk0 extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public boolean f465a;
    public float b;
    public float c;
    public final /* synthetic */ qk0 d;

    public pk0(sk0 sk0Var) {
        this.d = sk0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f = (int) this.c;
        f21 f21Var = this.d.b;
        if (f21Var != null) {
            f21Var.k(f);
        }
        this.f465a = false;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        float f2;
        boolean z = this.f465a;
        qk0 qk0Var = this.d;
        if (!z) {
            f21 f21Var = qk0Var.b;
            float f3 = 0.0f;
            this.b = f21Var == null ? 0.0f : f21Var.c.n;
            ok0 ok0Var = (ok0) this;
            int i = ok0Var.e;
            qk0 qk0Var2 = ok0Var.f;
            switch (i) {
                case ShellHandlerBase.EVENT_START /* 0 */:
                    break;
                case 1:
                    f = qk0Var2.h;
                    f2 = qk0Var2.i;
                    f3 = f + f2;
                    break;
                case ShellHandlerBase.EVENT_REDE /* 2 */:
                    f = qk0Var2.h;
                    f2 = qk0Var2.j;
                    f3 = f + f2;
                    break;
                default:
                    f3 = qk0Var2.h;
                    break;
            }
            this.c = f3;
            this.f465a = true;
        }
        float f4 = this.b;
        float animatedFraction = (int) ((valueAnimator.getAnimatedFraction() * (this.c - f4)) + f4);
        f21 f21Var2 = qk0Var.b;
        if (f21Var2 != null) {
            f21Var2.k(animatedFraction);
        }
    }
}
