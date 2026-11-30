package com.omarea.ui;

import a.cb1;
import a.sg1;
import a.wf1;
import a.xk1;
import a.ym1;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;

/* loaded from: classes.dex */
public final class BatteryView extends sg1 {
    public int l;
    public int m;
    public float n;
    public float o;
    public final ym1 p;
    public final RectF q;
    public int r;
    public int s;
    public float t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BatteryView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xk1.A(context, "context");
        xk1.A(attributeSet, "attrs");
        this.n = 300.0f;
        this.o = 40.0f;
        this.p = new ym1(new wf1(9, this));
        float f = this.n;
        this.q = new RectF(0.0f, 0.0f, f, f);
        this.t = 35.0f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, cb1.d);
        xk1.z(obtainStyledAttributes, "context.obtainStyledAttr…trs, R.styleable.RamInfo)");
        this.l = 100 - ((int) ((obtainStyledAttributes.getInteger(0, 1) * 100.0d) / obtainStyledAttributes.getInteger(1, 1)));
        obtainStyledAttributes.recycle();
    }

    private final Paint getCyclePaint() {
        return (Paint) this.p.a();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        xk1.A(canvas, "canvas");
        super.onDraw(canvas);
        float f = this.s / 2;
        float f2 = this.n;
        float f3 = 2;
        canvas.translate(f - (f2 / f3), (this.r / 2) - (f2 / f3));
        getCyclePaint().setColor(579373192);
        RectF rectF = this.q;
        canvas.drawArc(rectF, 0.0f, 360.0f, false, getCyclePaint());
        Paint cyclePaint = getCyclePaint();
        float f4 = this.t;
        cyclePaint.setColor((f4 >= 48.0f || this.m < 11) ? Color.rgb(255, 15, 0) : (f4 > 44.0f || (i = this.l) < 16) ? getVeryHigh() : (f4 > 41.0f || i < 31) ? getHigh() : f4 > 20.0f ? getColorAccent() : getColorSecondary());
        if (this.l >= 1 || this.m > 2) {
            int i2 = this.m;
            if (i2 >= 98) {
                canvas.drawArc(rectF, -90.0f, 360.0f, false, getCyclePaint());
            } else {
                canvas.drawArc(rectF, -90.0f, i2 * 3.6f, false, getCyclePaint());
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.s = i;
        this.r = i2;
        this.o = i / 7;
        if (i > i2) {
            this.n = (int) ((i2 * 0.9d) - r5);
        } else {
            this.n = (int) ((i * 0.9d) - r5);
        }
        getCyclePaint().setStrokeWidth(this.o);
        RectF rectF = this.q;
        float f = this.n;
        rectF.set(0.0f, 0.0f, f, f);
    }
}
