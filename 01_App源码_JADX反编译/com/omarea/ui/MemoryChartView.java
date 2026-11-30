package com.omarea.ui;

import a.cb1;
import a.sg1;
import a.xk1;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class MemoryChartView extends sg1 {
    public int l;
    public int m;
    public float n;
    public float o;
    public int p;
    public int q;
    public int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoryChartView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xk1.A(context, "context");
        xk1.A(attributeSet, "attrs");
        this.m = 100;
        this.n = 300.0f;
        this.o = 40.0f;
        this.r = 579373192;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, cb1.d);
        xk1.z(obtainStyledAttributes, "context.obtainStyledAttr…trs, R.styleable.RamInfo)");
        this.l = 100 - ((int) ((obtainStyledAttributes.getInteger(0, 1) * 100.0d) / obtainStyledAttributes.getInteger(1, 1)));
        obtainStyledAttributes.recycle();
        getColorAccent();
    }

    private final void getColorAccent() {
        this.r = getContext().getColor(R.color.colorAccent);
    }

    public final void a(float f, float f2, float f3) {
        if (f2 == f && f == 0.0f) {
            this.l = 0;
            this.m = 100;
        } else {
            double d = f;
            this.l = 100 - ((int) ((f2 * 100.0d) / d));
            this.m = (int) ((f3 * 100.0d) / d);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        xk1.A(canvas, "canvas");
        super.onDraw(canvas);
        float f = this.q / 2;
        float f2 = this.n / 2;
        canvas.translate(f - f2, (this.p / 2) - f2);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.o);
        paint.setColor(579373192);
        float f3 = this.n;
        canvas.drawArc(new RectF(0.0f, 0.0f, f3, f3), 0.0f, 360.0f, false, paint);
        int i = this.l;
        if (i == 0) {
            return;
        }
        float f4 = i / this.m;
        double d = f4;
        paint.setColor(d > 1.8d ? getFull() : d > 1.45d ? getVeryHigh() : d > 1.2d ? getHigh() : this.r);
        int i2 = (f4 > 1.0f ? (int) (((f4 - 1) / 0.8d) * 50) : 0) + 125;
        if (i2 > 175) {
            i2 = 175;
        }
        paint.setAlpha(Integer.valueOf(i2).intValue());
        paint.setStrokeCap(Paint.Cap.ROUND);
        float f5 = this.n;
        canvas.drawArc(new RectF(0.0f, 0.0f, f5, f5), -90.0f, (this.l * 3.6f) + 1.0f, false, paint);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.q = i;
        this.p = i2;
        this.o = i / 6;
        if (i > i2) {
            this.n = (int) ((i2 * 0.9d) - r5);
        } else {
            this.n = (int) ((i * 0.9d) - r5);
        }
    }
}
