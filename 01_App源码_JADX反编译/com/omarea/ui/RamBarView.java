package com.omarea.ui;

import a.cb1;
import a.sg1;
import a.xk1;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;

/* loaded from: classes.dex */
public final class RamBarView extends sg1 {
    public int l;
    public int m;
    public Paint n;
    public int o;
    public int p;
    public int q;
    public float r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RamBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xk1.A(context, "context");
        xk1.A(attributeSet, "attrs");
        this.q = 579373192;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, cb1.d);
        xk1.z(obtainStyledAttributes, "context.obtainStyledAttr…trs, R.styleable.RamInfo)");
        this.l = 100 - ((int) ((obtainStyledAttributes.getInteger(0, 1) * 100.0d) / obtainStyledAttributes.getInteger(1, 1)));
        obtainStyledAttributes.recycle();
        getColorAccent();
    }

    private final void getColorAccent() {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.colorAccent});
        xk1.z(obtainStyledAttributes, "context.obtainStyledAttributes(attrsArray)");
        this.q = obtainStyledAttributes.getColor(0, -16777216);
        obtainStyledAttributes.recycle();
    }

    public final void a(Canvas canvas, int i, int i2, float f) {
        Paint paint = this.n;
        if (paint != null) {
            paint.setColor(i2);
            float f2 = i;
            float f3 = ((f2 > 75 + this.r ? (int) ((((f2 - r11) - r0) / 25) * 50) : 0) + 125) * f;
            paint.setAlpha((f3 > 175.0f ? 175 : Float.valueOf(f3)).intValue());
            float f4 = (this.p / 100.0f) * f2;
            int i3 = this.o;
            canvas.drawRoundRect(0.0f, 0.0f, f4, i3, i3 / 2.0f, i3 / 2.0f, paint);
        }
    }

    public final void b(float f, float f2, float f3, float f4) {
        if (f2 == f && f == 0.0f) {
            this.l = 0;
            this.m = 0;
        } else {
            double d = f;
            this.l = 100 - ((int) ((f2 * 100.0d) / d));
            this.m = 100 - ((int) ((f4 * 100.0d) / d));
        }
        this.r = f3;
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        xk1.A(canvas, "canvas");
        super.onDraw(canvas);
        canvas.translate(0.0f, 0.0f);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeWidth(this.o);
        this.n = paint;
        paint.setColor(579373192);
        float f = this.p;
        float f2 = this.o;
        float f3 = f2 / 2.0f;
        canvas.drawRoundRect(0.0f, 0.0f, f, f2, f3, f3, paint);
        float f4 = this.l;
        float f5 = this.r;
        int full = f4 > ((float) 90) + f5 ? getFull() : f4 > ((float) 85) + f5 ? getVeryHigh() : f4 > ((float) 80) + f5 ? getHigh() : this.q;
        int i = this.m;
        if (i == 0 || i == 100) {
            a(canvas, this.l, full, 1.0f);
        } else {
            a(canvas, i, full, 0.5f);
            a(canvas, this.l, full, 0.5f);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.p = i;
        this.o = i2;
        xk1.W(this, 8.0f);
        xk1.W(this, 18.0f);
    }
}
