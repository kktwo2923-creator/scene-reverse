package com.omarea.ui.fps;

import a.dl1;
import a.e10;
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
import a.ww;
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
import java.util.List;

/* loaded from: classes.dex */
public final class CpuTemperatureView extends View implements gq1 {
    public final h81 c;
    public final mz d;
    public final DashPathEffect e;
    public long f;
    public final Paint g;
    public Bitmap h;
    public Float i;
    public kv j;
    public List k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CpuTemperatureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xk1.A(context, "context");
        xk1.A(attributeSet, "attrs");
        this.d = new mz();
        this.e = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);
        this.g = new Paint();
        this.k = ud0.c;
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
        return this.i;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        xk1.A(canvas, "canvas");
        super.onDraw(canvas);
        Bitmap bitmap = this.h;
        if (bitmap == null || bitmap.getWidth() != getWidth()) {
            if (this.f < 1) {
                return;
            }
            q30.K0(q30.b(za0.f763a), null, new e10(this, null), 3);
            return;
        }
        Bitmap bitmap2 = this.h;
        xk1.x(bitmap2);
        canvas.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
        Float f = this.i;
        if (f != null) {
            f.floatValue();
            List list = this.k;
            if (this.i == null || list.size() < 1) {
                return;
            }
            float W = xk1.W(this, 1.0f);
            float f2 = W * 8.5f;
            Paint paint = this.g;
            paint.setTextSize(f2);
            Double G2 = ww.G2(list);
            xk1.x(G2);
            double doubleValue = G2.doubleValue();
            int i = doubleValue > 130.0d ? 150 : doubleValue > 120.0d ? 130 : doubleValue > 110.0d ? 120 : doubleValue > 100.0d ? 110 : 100;
            StringBuilder sb = new StringBuilder();
            int length = String.valueOf(i).length();
            for (int i2 = 0; i2 < length; i2++) {
                sb.append("9");
            }
            float measureText = paint.measureText(sb.toString());
            float f3 = 4.0f * W;
            float f4 = measureText + f3;
            float f5 = W * 18.0f;
            DashPathEffect dashPathEffect = mv.f389a;
            Float f6 = this.i;
            xk1.x(f6);
            double doubleValue2 = ((Number) list.get(mv.e(f6.floatValue(), f4, f5, getWidth(), list.size()))).doubleValue();
            Float f7 = this.i;
            xk1.x(f7);
            float a2 = mv.a(f7.floatValue(), f4, f5, getWidth());
            mv.d(canvas, a2, f3, getHeight() - f5, paint);
            RectF rectF = new RectF(f4, f3, getWidth() - f5, getHeight() - f5);
            Float a3 = lv.a(this);
            float floatValue = a3 != null ? a3.floatValue() : f3;
            String m = dl1.m(new Object[]{Double.valueOf(doubleValue2)}, 1, "CPU %.1f℃", "format(format, *args)");
            ym1 ym1Var = jv.f;
            mv.b(canvas, a2, floatValue, rectF, m, f2, paint, ga1.i());
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xk1.A(motionEvent, "event");
        if (lv.b(this, motionEvent, this.j)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void setSessionId(long j) {
        if (this.f != j) {
            this.f = j;
            this.h = null;
            this.k = ud0.c;
            invalidate();
        }
    }

    public final void setTooltipGroup(kv kvVar) {
        kv kvVar2 = this.j;
        if (kvVar2 != null) {
            kvVar2.b(this);
        }
        this.j = kvVar;
        if (kvVar != null) {
            kvVar.a(this);
        }
    }

    @Override // a.gq1
    public void setTooltipPosition(Float f) {
        if (xk1.f(this.i, f)) {
            return;
        }
        this.i = f;
        invalidate();
    }
}
