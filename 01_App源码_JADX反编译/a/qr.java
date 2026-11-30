package a;

import android.animation.ValueAnimator;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class qr implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f498a;
    public final /* synthetic */ as b;

    public /* synthetic */ qr(as asVar, int i) {
        this.f498a = i;
        this.b = asVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f498a;
        as asVar = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                asVar.i.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                asVar.i.setScaleX(floatValue);
                asVar.i.setScaleY(floatValue);
                break;
        }
    }
}
