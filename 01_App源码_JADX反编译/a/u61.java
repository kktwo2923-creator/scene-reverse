package a;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class u61 extends wy0 {
    public final /* synthetic */ int q;
    public final /* synthetic */ Object r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u61(Object obj, Context context, int i) {
        super(context);
        this.q = i;
        this.r = obj;
    }

    @Override // a.wy0
    public final int b(View view, int i) {
        switch (this.q) {
            case 1:
                ((CarouselLayoutManager) this.r).getClass();
                throw null;
            default:
                return super.b(view, i);
        }
    }

    @Override // a.wy0
    public final float c(DisplayMetrics displayMetrics) {
        switch (this.q) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return 100.0f / displayMetrics.densityDpi;
            case 1:
            default:
                return 25.0f / displayMetrics.densityDpi;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                return 100.0f / displayMetrics.densityDpi;
        }
    }

    @Override // a.wy0
    public final int d(int i) {
        switch (this.q) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return Math.min(100, super.d(i));
            default:
                return super.d(i);
        }
    }

    @Override // a.wy0
    public final PointF e(int i) {
        switch (this.q) {
            case 1:
                ((CarouselLayoutManager) this.r).getClass();
                return null;
            default:
                return super.e(i);
        }
    }

    @Override // a.wy0
    public final void g(View view, rc1 rc1Var, pc1 pc1Var) {
        switch (this.q) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                v61 v61Var = (v61) this.r;
                int[] a2 = v61Var.a(v61Var.f636a.getLayoutManager(), view);
                int i = a2[0];
                int i2 = a2[1];
                int ceil = (int) Math.ceil(d(Math.max(Math.abs(i), Math.abs(i2))) / 0.3356d);
                if (ceil > 0) {
                    DecelerateInterpolator decelerateInterpolator = this.j;
                    pc1Var.f459a = i;
                    pc1Var.b = i2;
                    pc1Var.c = ceil;
                    pc1Var.e = decelerateInterpolator;
                    pc1Var.f = true;
                    break;
                }
                break;
            default:
                super.g(view, rc1Var, pc1Var);
                break;
        }
    }
}
