package com.omarea.ui.fps;

import a.dl1;
import a.er0;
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
public final class FrameTimeView extends View implements gq1 {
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
    public FrameTimeView(Context context, AttributeSet attributeSet) {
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
        if (bitmap != null && bitmap.getWidth() == getWidth()) {
            Bitmap bitmap2 = this.h;
            xk1.x(bitmap2);
            canvas.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
        } else if (this.f >= 1) {
            q30.K0(q30.b(za0.f763a), null, new er0(this, null), 3);
        }
        Float f = this.i;
        if (f != null) {
            f.floatValue();
            Float f2 = this.i;
            if (f2 != null) {
                float floatValue = f2.floatValue();
                List list = this.k;
                if (list.isEmpty()) {
                    return;
                }
                float W = xk1.W(this, 1.0f);
                float f3 = W * 8.5f;
                StringBuilder sb = new StringBuilder();
                int length = String.valueOf(100).length();
                for (int i = 0; i < length; i++) {
                    sb.append("9");
                }
                Paint paint = this.g;
                float f4 = 4.0f * W;
                float measureText = paint.measureText(sb.toString()) + f4;
                float f5 = W * 18.0f;
                DashPathEffect dashPathEffect = mv.f389a;
                double doubleValue = ((Number) list.get(mv.e(floatValue, measureText, f5, getWidth(), list.size()))).doubleValue();
                float a2 = mv.a(floatValue, measureText, f5, getWidth());
                mv.d(canvas, a2, f4, getHeight() - f5, paint);
                RectF rectF = new RectF(measureText, f4, getWidth() - f5, getHeight() - f5);
                Float a3 = lv.a(this);
                float floatValue2 = a3 != null ? a3.floatValue() : f4;
                String m = dl1.m(new Object[]{Double.valueOf(doubleValue)}, 1, "%.1fms", "format(format, *args)");
                ym1 ym1Var = jv.f;
                mv.b(canvas, a2, floatValue2, rectF, m, f3, paint, ga1.i() | (-16777216));
            }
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
