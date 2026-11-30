package a;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import com.omarea.common.ui.CapsuleToggle;
import com.omarea.common.ui.TickSlider;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.CpuChartView;
import com.omarea.ui.SearchInput;

/* loaded from: classes.dex */
public final /* synthetic */ class zb0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f764a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zb0(int i, Object obj) {
        this.f764a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f764a;
        Object obj = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                cc0 cc0Var = (cc0) obj;
                cc0Var.getClass();
                cc0Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                CapsuleToggle capsuleToggle = (CapsuleToggle) obj;
                int i2 = CapsuleToggle.x;
                xk1.A(capsuleToggle, "this$0");
                xk1.A(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                xk1.y(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                capsuleToggle.s = ((Float) animatedValue).floatValue();
                capsuleToggle.d();
                capsuleToggle.invalidate();
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                TickSlider tickSlider = (TickSlider) obj;
                int i3 = TickSlider.B;
                xk1.A(tickSlider, "this$0");
                xk1.A(valueAnimator, "it");
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                xk1.y(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                tickSlider.z = ((Float) animatedValue2).floatValue();
                tickSlider.invalidate();
                break;
            case 3:
                CpuChartView cpuChartView = (CpuChartView) obj;
                int i4 = CpuChartView.t;
                xk1.A(cpuChartView, "this$0");
                xk1.A(valueAnimator, "animation");
                Object animatedValue3 = valueAnimator.getAnimatedValue();
                xk1.y(animatedValue3, "null cannot be cast to non-null type kotlin.Int");
                cpuChartView.m = ((Integer) animatedValue3).intValue();
                cpuChartView.invalidate();
                break;
            default:
                SearchInput searchInput = (SearchInput) obj;
                int i5 = SearchInput.m;
                xk1.A(searchInput, "this$0");
                xk1.A(valueAnimator, "it");
                ViewGroup.LayoutParams layoutParams = searchInput.getLayoutParams();
                Object animatedValue4 = valueAnimator.getAnimatedValue();
                xk1.y(animatedValue4, "null cannot be cast to non-null type kotlin.Int");
                layoutParams.width = ((Integer) animatedValue4).intValue();
                searchInput.setLayoutParams(layoutParams);
                break;
        }
    }
}
