package com.omarea.common.ui;

import a.bb1;
import a.dl1;
import a.xk1;
import a.xu1;
import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;

/* loaded from: classes.dex */
public final class RippleLoadingView extends View {
    public static final /* synthetic */ int k = 0;
    public final Paint c;
    public ValueAnimator d;
    public final int e;
    public final int f;
    public final float g;
    public final int h;
    public final int i;
    public float j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RippleLoadingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xk1.A(context, "context");
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        this.c = paint;
        this.e = 3;
        this.f = 1400;
        this.g = 0.1f;
        this.h = (int) ((2.5f * getResources().getDisplayMetrics().density) + 0.5f);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.colorAccent});
        xk1.z(obtainStyledAttributes, "context.obtainStyledAttr…roid.R.attr.colorAccent))");
        int color = obtainStyledAttributes.getColor(0, -15436572);
        obtainStyledAttributes.recycle();
        this.i = color;
        TypedArray obtainStyledAttributes2 = getContext().obtainStyledAttributes(attributeSet, bb1.e, 0, 0);
        xk1.z(obtainStyledAttributes2, "context.obtainStyledAttr…ingView, defStyleAttr, 0)");
        try {
            this.i = obtainStyledAttributes2.getColor(0, this.i);
            this.e = obtainStyledAttributes2.getInteger(1, this.e);
            this.f = obtainStyledAttributes2.getInteger(2, this.f);
            this.h = obtainStyledAttributes2.getDimensionPixelSize(4, this.h);
            this.g = obtainStyledAttributes2.getFloat(3, this.g);
            obtainStyledAttributes2.recycle();
            paint.setColor(this.i);
            paint.setStrokeWidth(this.h);
        } catch (Throwable th) {
            obtainStyledAttributes2.recycle();
            throw th;
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode()) {
            this.j = 0.33f;
            invalidate();
        } else {
            if (this.d != null) {
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.setDuration(this.f);
            ofFloat.setRepeatCount(-1);
            ofFloat.setInterpolator(new LinearInterpolator());
            ofFloat.addUpdateListener(new xu1(this, 1, ofFloat));
            ofFloat.start();
            this.d = ofFloat;
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator2 = this.d;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.d = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        xk1.A(canvas, "canvas");
        super.onDraw(canvas);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float min = Math.min(width, height) - (this.h / 2.0f);
        int i = this.e;
        for (int i2 = 0; i2 < i; i2++) {
            float f = (this.j + (i2 / this.e)) % 1.0f;
            float f2 = this.g;
            float c = dl1.c(1.0f, f2, f, f2);
            int i3 = (int) ((1.0f - f) * 255);
            if (i3 > 0) {
                Paint paint = this.c;
                paint.setAlpha(i3);
                canvas.drawCircle(width, height, c * min, paint);
            }
        }
    }
}
