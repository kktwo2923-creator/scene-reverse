package com.omarea.ui.fps;

import a.dl1;
import a.ga1;
import a.gq1;
import a.h81;
import a.jv;
import a.kv;
import a.lv;
import a.mv;
import a.mz;
import a.q30;
import a.ud0;
import a.v10;
import a.xk1;
import a.ym1;
import a.za0;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.omarea.vtools.R;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class DDRView extends View implements gq1 {
    public final h81 c;
    public final mz d;
    public final DashPathEffect e;
    public long f;
    public Float g;
    public kv h;
    public List i;
    public final Paint j;
    public Bitmap k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DDRView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xk1.A(context, "context");
        xk1.A(attributeSet, "attrs");
        this.d = new mz();
        this.e = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);
        this.i = ud0.c;
        this.j = new Paint();
        this.c = new h81(getContext());
    }

    @Override // a.gq1
    public View getChartView() {
        return this;
    }

    public final int getColorAccent() {
        return getResources().getColor(R.color.colorAccent);
    }

    public final long getSessionId() {
        return this.f;
    }

    @Override // a.gq1
    public Float getTooltipPosition() {
        return this.g;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        xk1.A(canvas, "canvas");
        super.onDraw(canvas);
        Bitmap bitmap = this.k;
        if (bitmap == null || bitmap.getWidth() != getWidth()) {
            if (this.f < 1) {
                return;
            }
            q30.K0(q30.b(za0.f763a), null, new v10(this, null), 3);
            return;
        }
        Bitmap bitmap2 = this.k;
        xk1.x(bitmap2);
        canvas.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
        Float f = this.g;
        if (f != null) {
            f.floatValue();
            Float f2 = this.g;
            if (f2 != null) {
                float floatValue = f2.floatValue();
                List list = this.i;
                if (list.isEmpty()) {
                    return;
                }
                Iterator it = list.iterator();
                int i = 4266;
                while (it.hasNext()) {
                    int intValue = ((Number) it.next()).intValue();
                    if (intValue > i) {
                        i = intValue;
                    }
                }
                Paint paint = this.j;
                paint.reset();
                float W = xk1.W(this, 1.0f);
                float f3 = W * 8.5f;
                paint.setTextSize(f3);
                StringBuilder sb = new StringBuilder();
                int length = String.valueOf(i).length();
                for (int i2 = 0; i2 < length; i2++) {
                    sb.append("9");
                }
                float measureText = paint.measureText(sb.toString());
                float f4 = 4.0f * W;
                float f5 = measureText + f4;
                float f6 = W * 18.0f;
                DashPathEffect dashPathEffect = mv.f389a;
                String m = dl1.m(new Object[]{Integer.valueOf(((Number) list.get(mv.e(floatValue, f5, f6, getWidth(), list.size()))).intValue())}, 1, "DDR %dMHz", "format(format, *args)");
                float a2 = mv.a(floatValue, f5, f6, getWidth());
                mv.d(canvas, a2, f4, getHeight() - f6, paint);
                RectF rectF = new RectF(f5, f4, getWidth() - f6, getHeight() - f6);
                Float a3 = lv.a(this);
                float floatValue2 = a3 != null ? a3.floatValue() : f4;
                ym1 ym1Var = jv.f;
                mv.b(canvas, a2, floatValue2, rectF, m, f3, paint, ga1.i());
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xk1.A(motionEvent, "event");
        if (lv.b(this, motionEvent, this.h)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void setSessionId(long j) {
        if (this.f != j) {
            this.f = j;
            this.i = ud0.c;
            this.k = null;
            invalidate();
        }
    }

    public final void setTooltipGroup(kv kvVar) {
        kv kvVar2 = this.h;
        if (kvVar2 != null) {
            kvVar2.b(this);
        }
        this.h = kvVar;
        if (kvVar != null) {
            kvVar.a(this);
        }
    }

    @Override // a.gq1
    public void setTooltipPosition(Float f) {
        if (xk1.f(this.g, f)) {
            return;
        }
        this.g = f;
        invalidate();
    }
}
