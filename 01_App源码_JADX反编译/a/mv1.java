package a;

import android.graphics.Matrix;
import android.view.View;

/* loaded from: classes.dex */
public final class mv1 extends lv1 {
    @Override // a.lv1, a.nv1
    public final void Q(View view, int i) {
        view.setTransitionVisibility(i);
    }

    @Override // a.iv1
    public final float b0(View view) {
        float transitionAlpha;
        transitionAlpha = view.getTransitionAlpha();
        return transitionAlpha;
    }

    @Override // a.iv1
    public final void c0(View view, float f) {
        view.setTransitionAlpha(f);
    }

    @Override // a.jv1
    public final void d0(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // a.jv1
    public final void e0(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }

    @Override // a.kv1
    public final void f0(View view, int i, int i2, int i3, int i4) {
        view.setLeftTopRightBottom(i, i2, i3, i4);
    }
}
