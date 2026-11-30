package a;

import android.animation.ValueAnimator;
import android.graphics.Matrix;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* loaded from: classes.dex */
public final class mk0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f379a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float g;
    public final /* synthetic */ Matrix h;
    public final /* synthetic */ qk0 i;

    public mk0(qk0 qk0Var, float f, float f2, float f3, float f4, float f5, float f6, float f7, Matrix matrix) {
        this.i = qk0Var;
        this.f379a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = f6;
        this.g = f7;
        this.h = matrix;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        qk0 qk0Var = this.i;
        qk0Var.s.setAlpha(hm.b(this.f379a, this.b, 0.0f, 0.2f, floatValue));
        FloatingActionButton floatingActionButton = qk0Var.s;
        float f = this.c;
        float f2 = this.d;
        floatingActionButton.setScaleX(hm.a(f, f2, floatValue));
        qk0Var.s.setScaleY(hm.a(this.e, f2, floatValue));
        float f3 = this.f;
        float f4 = this.g;
        qk0Var.p = hm.a(f3, f4, floatValue);
        float a2 = hm.a(f3, f4, floatValue);
        Matrix matrix = this.h;
        qk0Var.a(a2, matrix);
        qk0Var.s.setImageMatrix(matrix);
    }
}
