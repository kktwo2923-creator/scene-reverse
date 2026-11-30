package a;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.omarea.krscript.model.ShellHandlerBase;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class pf0 extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f462a = 0;
    public boolean b = false;
    public final Object c;

    public pf0(rf0 rf0Var) {
        this.c = rf0Var;
    }

    public pf0(View view) {
        this.c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.f462a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                this.b = true;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i = this.f462a;
        Object obj = this.c;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                if (!this.b) {
                    rf0 rf0Var = (rf0) obj;
                    if (((Float) rf0Var.z.getAnimatedValue()).floatValue() != 0.0f) {
                        rf0Var.A = 2;
                        rf0Var.s.invalidate();
                        break;
                    } else {
                        rf0Var.A = 0;
                        rf0Var.j(0);
                        break;
                    }
                } else {
                    this.b = false;
                    break;
                }
            default:
                View view = (View) obj;
                gv1.f198a.c0(view, 1.0f);
                if (this.b) {
                    view.setLayerType(0, null);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f462a) {
            case 1:
                View view = (View) this.c;
                WeakHashMap weakHashMap = qt1.f501a;
                if (ys1.h(view) && view.getLayerType() == 0) {
                    this.b = true;
                    view.setLayerType(2, null);
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
