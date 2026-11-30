package com.omarea.ui;

import a.sg1;
import a.xk1;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes.dex */
public final class CpuBigBarView extends sg1 {
    public Paint l;
    public float m;
    public final int n;
    public final LinkedBlockingQueue o;
    public float p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CpuBigBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xk1.A(context, "context");
        xk1.A(attributeSet, "attrs");
        this.n = 10;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        for (int i = 0; i < 10; i++) {
            linkedBlockingQueue.add(0);
        }
        this.o = linkedBlockingQueue;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float intValue;
        float f;
        xk1.A(canvas, "canvas");
        super.onDraw(canvas);
        if (this.l == null) {
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.FILL);
            this.l = paint;
            this.p = getWidth() / this.n;
            Paint paint2 = this.l;
            xk1.x(paint2);
            paint2.setStrokeWidth(0.0f);
        }
        float f2 = this.p;
        Iterator it = this.o.iterator();
        int i = 0;
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            Paint paint3 = this.l;
            xk1.x(paint3);
            xk1.z(num, "ratio");
            paint3.setColor(num.intValue() > 85 ? getVeryHigh() : num.intValue() > 65 ? getHigh() : getColorAccent());
            paint3.setAlpha(((int) (((num.intValue() / 100.0f) / 2) * 255)) + 35);
            if (num.intValue() <= 2) {
                intValue = this.m - 10.0f;
            } else if (num.intValue() >= 98) {
                f = 0.0f;
                float f3 = i * f2;
                float f4 = this.m;
                Paint paint4 = this.l;
                xk1.x(paint4);
                canvas.drawRoundRect((0.05f * f2) + f3, f, (0.95f * f2) + f3, f4, 5.0f, 5.0f, paint4);
                i++;
            } else {
                intValue = ((100 - num.intValue()) * this.m) / 100;
            }
            f = intValue;
            float f32 = i * f2;
            float f42 = this.m;
            Paint paint42 = this.l;
            xk1.x(paint42);
            canvas.drawRoundRect((0.05f * f2) + f32, f, (0.95f * f2) + f32, f42, 5.0f, 5.0f, paint42);
            i++;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.m = i2;
    }
}
