package a;

import android.animation.ValueAnimator;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.textfield.TextInputLayout;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class et implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f137a;
    public final /* synthetic */ Object b;

    public /* synthetic */ et(int i, Object obj) {
        this.f137a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f137a;
        Object obj = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f21 f21Var = ((BottomSheetBehavior) obj).i;
                if (f21Var != null) {
                    e21 e21Var = f21Var.c;
                    if (e21Var.j != floatValue) {
                        e21Var.j = floatValue;
                        f21Var.g = true;
                        f21Var.invalidateSelf();
                        break;
                    }
                }
                break;
            case 1:
                ((TabLayout) obj).scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
                break;
            default:
                ((TextInputLayout) obj).u0.k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
