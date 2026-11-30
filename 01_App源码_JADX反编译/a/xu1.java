package a;

import android.animation.ValueAnimator;
import android.view.View;
import com.omarea.common.ui.RippleLoadingView;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final /* synthetic */ class xu1 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f726a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xu1(Object obj, int i, Object obj2) {
        this.f726a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f726a;
        Object obj = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ((View) ((mw1) ((ux0) obj).d).d.getParent()).invalidate();
                break;
            default:
                RippleLoadingView rippleLoadingView = (RippleLoadingView) obj;
                ValueAnimator valueAnimator2 = (ValueAnimator) this.c;
                int i2 = RippleLoadingView.k;
                xk1.A(rippleLoadingView, "this$0");
                xk1.A(valueAnimator, "it");
                Object animatedValue = valueAnimator2.getAnimatedValue();
                xk1.y(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                rippleLoadingView.j = ((Float) animatedValue).floatValue();
                rippleLoadingView.invalidate();
                break;
        }
    }
}
