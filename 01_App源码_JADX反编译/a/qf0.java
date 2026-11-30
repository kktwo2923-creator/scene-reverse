package a;

import android.animation.ValueAnimator;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class qf0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f486a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qf0(int i, Object obj) {
        this.f486a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f486a;
        Object obj = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
                rf0 rf0Var = (rf0) obj;
                rf0Var.c.setAlpha(floatValue);
                rf0Var.d.setAlpha(floatValue);
                rf0Var.s.invalidate();
                break;
            default:
                ((xv0) obj).m = valueAnimator.getAnimatedFraction();
                break;
        }
    }
}
