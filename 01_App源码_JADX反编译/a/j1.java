package a;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.transformation.ExpandableTransformationBehavior;
import com.omarea.krscript.model.ShellHandlerBase;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class j1 extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f269a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j1(int i, Object obj) {
        this.f269a = i;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.f269a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.b;
                actionBarOverlayLayout.y = null;
                actionBarOverlayLayout.m = false;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i = this.f269a;
        Object obj = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) obj;
                actionBarOverlayLayout.y = null;
                actionBarOverlayLayout.m = false;
                return;
            case 1:
                ((rq1) obj).m();
                animator.removeListener(this);
                return;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                gm gmVar = (gm) obj;
                ArrayList arrayList = new ArrayList(gmVar.g);
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ColorStateList colorStateList = ((x11) arrayList.get(i2)).b.q;
                    if (colorStateList != null) {
                        ib0.h(gmVar, colorStateList);
                    }
                }
                return;
            case 3:
                ((HideBottomViewOnScrollBehavior) obj).h = null;
                return;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
            default:
                super.onAnimationEnd(animator);
                return;
            case 5:
                dl1.t(obj);
                throw null;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                hm1 hm1Var = (hm1) obj;
                if (((ValueAnimator) hm1Var.d) == animator) {
                    hm1Var.d = null;
                    return;
                }
                return;
            case 7:
                cc0 cc0Var = (cc0) obj;
                cc0Var.q();
                cc0Var.r.start();
                return;
            case 8:
                ((ExpandableTransformationBehavior) obj).b = null;
                return;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i = this.f269a;
        Object obj = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                gm gmVar = (gm) obj;
                ArrayList arrayList = new ArrayList(gmVar.g);
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    z11 z11Var = ((x11) arrayList.get(i2)).b;
                    ColorStateList colorStateList = z11Var.q;
                    if (colorStateList != null) {
                        ib0.g(gmVar, colorStateList.getColorForState(z11Var.u, colorStateList.getDefaultColor()));
                    }
                }
                return;
            case 3:
            default:
                super.onAnimationStart(animator);
                return;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                dl1.t(obj);
                throw null;
            case 5:
                dl1.t(obj);
                throw null;
        }
    }
}
