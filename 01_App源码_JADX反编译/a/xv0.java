package a;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;

/* loaded from: classes.dex */
public final class xv0 implements Animator.AnimatorListener {

    /* renamed from: a, reason: collision with root package name */
    public final float f728a;
    public final float b;
    public final float c;
    public final float d;
    public final vc1 e;
    public final int f;
    public final ValueAnimator g;
    public boolean h;
    public float i;
    public float j;
    public boolean k = false;
    public boolean l = false;
    public float m;
    public final /* synthetic */ int n;
    public final /* synthetic */ vc1 o;
    public final /* synthetic */ aw0 p;

    public xv0(aw0 aw0Var, vc1 vc1Var, int i, float f, float f2, float f3, float f4, int i2, vc1 vc1Var2) {
        this.p = aw0Var;
        this.n = i2;
        this.o = vc1Var2;
        this.f = i;
        this.e = vc1Var;
        this.f728a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.g = ofFloat;
        ofFloat.addUpdateListener(new qf0(1, this));
        ofFloat.setTarget(vc1Var.f642a);
        ofFloat.addListener(this);
        this.m = 0.0f;
    }

    public final void a(Animator animator) {
        if (!this.l) {
            this.e.r(true);
        }
        this.l = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.m = 1.0f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        a(animator);
        if (this.k) {
            return;
        }
        int i = this.n;
        vc1 vc1Var = this.o;
        aw0 aw0Var = this.p;
        if (i <= 0) {
            aw0Var.m.a(aw0Var.q, vc1Var);
        } else {
            aw0Var.f34a.add(vc1Var.f642a);
            this.h = true;
            if (i > 0) {
                aw0Var.q.post(new ox(aw0Var, this, i, 5));
            }
        }
        View view = aw0Var.v;
        View view2 = vc1Var.f642a;
        if (view == view2) {
            aw0Var.p(view2);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final /* bridge */ /* synthetic */ void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final /* bridge */ /* synthetic */ void onAnimationStart(Animator animator) {
    }
}
