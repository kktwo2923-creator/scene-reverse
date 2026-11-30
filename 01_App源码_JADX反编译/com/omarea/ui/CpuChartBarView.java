package com.omarea.ui;

import a.sg1;
import a.vw;
import a.xk1;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes.dex */
public final class CpuChartBarView extends sg1 {
    public Paint l;
    public float m;
    public int n;
    public int o;
    public int p;
    public final LinkedBlockingQueue q;
    public float r;
    public int s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CpuChartBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xk1.A(context, "context");
        xk1.A(attributeSet, "attrs");
        this.n = 5;
        this.o = 35;
        this.p = 255;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        int i = this.n;
        for (int i2 = 0; i2 < i; i2++) {
            linkedBlockingQueue.add(0);
        }
        this.q = linkedBlockingQueue;
        this.s = 579373192;
        getColorAccent();
    }

    private final void getColorAccent() {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.colorAccent});
        xk1.z(obtainStyledAttributes, "context.obtainStyledAttributes(attrsArray)");
        this.s = obtainStyledAttributes.getColor(0, -16777216);
        obtainStyledAttributes.recycle();
    }

    public final void a(float f, float f2) {
        LinkedBlockingQueue linkedBlockingQueue = this.q;
        linkedBlockingQueue.put(Integer.valueOf(100 - ((int) ((f2 * 100.0d) / 100.0f))));
        if (linkedBlockingQueue.size() > this.n) {
            linkedBlockingQueue.poll();
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float intValue;
        float f;
        xk1.A(canvas, "canvas");
        super.onDraw(canvas);
        if (this.l == null) {
            Paint paint = new Paint();
            this.l = paint;
            paint.setAntiAlias(true);
            Paint paint2 = this.l;
            xk1.x(paint2);
            paint2.setStyle(Paint.Style.FILL);
            this.r = getWidth() / this.n;
            Paint paint3 = this.l;
            xk1.x(paint3);
            paint3.setStrokeWidth(0.0f);
        }
        float f2 = this.r;
        Iterator it = this.q.iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            Integer num = (Integer) it.next();
            Paint paint4 = this.l;
            xk1.x(paint4);
            xk1.z(num, "ratio");
            paint4.setColor(num.intValue() > 85 ? getVeryHigh() : num.intValue() > 65 ? getHigh() : this.s);
            Paint paint5 = this.l;
            if (paint5 != null) {
                paint5.setAlpha(Math.min(this.o + ((int) (((num.intValue() / 100.0f) / 2) * 255)), this.p));
            }
            if (num.intValue() <= 5) {
                float f3 = this.m;
                intValue = f3 - (f3 / 20);
            } else if (num.intValue() >= 98) {
                f = 0.0f;
                float f4 = i * f2;
                float f5 = this.m;
                Paint paint6 = this.l;
                xk1.x(paint6);
                canvas.drawRoundRect((0.05f * f2) + f4, f, (0.95f * f2) + f4, f5, 5.0f, 5.0f, paint6);
                i = i2;
            } else {
                intValue = ((100 - num.intValue()) * this.m) / 100;
            }
            f = intValue;
            float f42 = i * f2;
            float f52 = this.m;
            Paint paint62 = this.l;
            xk1.x(paint62);
            canvas.drawRoundRect((0.05f * f2) + f42, f, (0.95f * f2) + f42, f52, 5.0f, 5.0f, paint62);
            i = i2;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.m = i2;
    }

    public final void setAccentColor(int i) {
        this.s = i;
    }

    public final void setData(Integer[] numArr) {
        xk1.A(numArr, "data");
        this.n = numArr.length;
        LinkedBlockingQueue linkedBlockingQueue = this.q;
        linkedBlockingQueue.clear();
        vw.r2(linkedBlockingQueue, numArr);
        invalidate();
    }

    public final void setMaxAlpha(int i) {
        this.p = i;
    }

    public final void setMaxHistory(int i) {
        LinkedBlockingQueue linkedBlockingQueue;
        this.n = i;
        while (true) {
            linkedBlockingQueue = this.q;
            if (linkedBlockingQueue.size() >= i) {
                break;
            } else {
                linkedBlockingQueue.put(0);
            }
        }
        while (linkedBlockingQueue.size() > i) {
            linkedBlockingQueue.poll();
        }
        this.r = getWidth() / i;
    }

    public final void setMinAlpha(int i) {
        this.o = i;
    }
}
