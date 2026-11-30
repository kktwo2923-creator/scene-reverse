package com.omarea.common.ui;

import a.bb1;
import a.xk1;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;

/* loaded from: classes.dex */
public final class ProgressCircle extends View {
    public final int c;
    public float d;
    public float e;
    public int f;
    public Paint g;
    public Paint h;
    public Paint i;
    public final int j;
    public int k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProgressCircle(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xk1.A(context, "context");
        xk1.A(attributeSet, "attrs");
        this.d = 300.0f;
        this.e = 10.0f;
        this.f = 20;
        this.j = -7829368;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, bb1.d);
        xk1.z(obtainStyledAttributes, "context.obtainStyledAttr….styleable.ProgressState)");
        this.c = (int) ((obtainStyledAttributes.getInteger(0, 1) * 100.0d) / obtainStyledAttributes.getInteger(1, 1));
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        xk1.A(canvas, "canvas");
        super.onDraw(canvas);
        float f = this.l / 2;
        float f2 = this.d;
        float f3 = 2;
        canvas.translate(f - (f2 / f3), (this.k / 2) - (f2 / f3));
        Paint paint = new Paint();
        this.g = paint;
        paint.setAntiAlias(true);
        Paint paint2 = this.g;
        xk1.x(paint2);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        Paint paint3 = this.g;
        xk1.x(paint3);
        paint3.setStrokeWidth(this.e);
        Paint paint4 = new Paint();
        this.h = paint4;
        paint4.setAntiAlias(true);
        Paint paint5 = this.h;
        xk1.x(paint5);
        paint5.setColor(this.j);
        Paint paint6 = this.h;
        xk1.x(paint6);
        paint6.setStyle(style);
        Paint paint7 = this.h;
        xk1.x(paint7);
        paint7.setStrokeWidth(1.0f);
        Paint paint8 = this.h;
        xk1.x(paint8);
        paint8.setTextSize(this.f);
        Paint paint9 = new Paint();
        this.i = paint9;
        paint9.setAntiAlias(true);
        Paint paint10 = this.i;
        xk1.x(paint10);
        paint10.setStyle(Paint.Style.FILL);
        Paint paint11 = this.i;
        xk1.x(paint11);
        paint11.setStrokeWidth(20.0f);
        Paint paint12 = this.g;
        xk1.x(paint12);
        paint12.setColor(579373192);
        float f4 = this.d;
        RectF rectF = new RectF(0.0f, 0.0f, f4, f4);
        Paint paint13 = this.g;
        xk1.x(paint13);
        canvas.drawArc(rectF, 0.0f, 360.0f, false, paint13);
        Paint paint14 = this.g;
        xk1.x(paint14);
        paint14.setColor(Color.rgb(255, 15, 0));
        Paint paint15 = this.g;
        xk1.x(paint15);
        paint15.setStrokeCap(Paint.Cap.ROUND);
        if (this.c < 1) {
            return;
        }
        float f5 = this.d;
        Paint paint16 = this.g;
        xk1.x(paint16);
        canvas.drawArc(new RectF(0.0f, 0.0f, f5, f5), -90.0f, 0 * 3.6f, false, paint16);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.l = i;
        this.k = i2;
        Context context = getContext();
        xk1.z(context, "context");
        this.e = (int) ((10.0f * context.getResources().getDisplayMetrics().density) + 0.5f);
        Context context2 = getContext();
        xk1.z(context2, "context");
        this.f = (int) ((18.0f * context2.getResources().getDisplayMetrics().density) + 0.5f);
        if (i > i2) {
            this.d = (int) ((i2 * 0.9d) - r0);
        } else {
            this.d = (int) ((i * 0.9d) - r0);
        }
    }
}
