package com.omarea.ui.fps;

import a.gq1;
import a.h81;
import a.kv;
import a.lv;
import a.mv;
import a.mz;
import a.pm0;
import a.q30;
import a.ww;
import a.xk1;
import a.za0;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.omarea.vtools.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class FpsJankView extends View implements gq1 {
    public final h81 c;
    public final mz d;
    public final DashPathEffect e;
    public long f;
    public ArrayList g;
    public ArrayList h;
    public final Paint i;
    public Bitmap j;
    public Float k;
    public kv l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FpsJankView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xk1.A(context, "context");
        xk1.A(attributeSet, "attrs");
        this.d = new mz();
        this.e = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.i = new Paint();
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
        return this.k;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        xk1.A(canvas, "canvas");
        super.onDraw(canvas);
        Bitmap bitmap = this.j;
        if (bitmap == null || bitmap.getWidth() != getWidth()) {
            if (this.f < 1) {
                return;
            }
            q30.K0(q30.b(za0.f763a), null, new pm0(this, null), 3);
            return;
        }
        Bitmap bitmap2 = this.j;
        xk1.x(bitmap2);
        canvas.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
        Float f = this.k;
        if (f != null) {
            f.floatValue();
            Float f2 = this.k;
            if (f2 != null) {
                float floatValue = f2.floatValue();
                ArrayList arrayList = this.g;
                ArrayList arrayList2 = this.h;
                if (arrayList.size() < 1 || arrayList2.size() < 1) {
                    return;
                }
                float W = xk1.W(this, 1.0f);
                float f3 = 8.5f * W;
                Paint paint = this.i;
                paint.setTextSize(f3);
                Object F2 = ww.F2(arrayList);
                xk1.x(F2);
                int intValue = ((Number) F2).intValue();
                int i = intValue > 3 ? intValue : 3;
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
                int e = mv.e(floatValue, f5, f6, getWidth(), arrayList.size());
                float a2 = mv.a(floatValue, f5, f6, getWidth());
                mv.d(canvas, a2, f4, getHeight() - f6, paint);
                RectF rectF = new RectF(f5, f4, getWidth() - f6, getHeight() - f6);
                Float a3 = lv.a(this);
                float floatValue2 = a3 != null ? a3.floatValue() : f4;
                int intValue2 = ((Number) ((e < 0 || e > xk1.m0(arrayList)) ? 0 : arrayList.get(e))).intValue();
                int intValue3 = ((Number) ((e < 0 || e > xk1.m0(arrayList2)) ? 0 : arrayList2.get(e))).intValue();
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add("JANK " + intValue2);
                arrayList3.add("BIG " + intValue3);
                mv.c(canvas, a2, floatValue2, rectF, arrayList3, f3, paint, xk1.E0(Integer.valueOf(Color.parseColor("#87d3ff")), Integer.valueOf(Color.parseColor("#FDB6E2"))), 0, 768);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xk1.A(motionEvent, "event");
        if (lv.b(this, motionEvent, this.l)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void setSessionId(long j) {
        if (j >= 1 && this.f != j) {
            this.f = j;
            this.j = null;
            this.g = new ArrayList();
            this.h = new ArrayList();
        }
    }

    public final void setTooltipGroup(kv kvVar) {
        kv kvVar2 = this.l;
        if (kvVar2 != null) {
            kvVar2.b(this);
        }
        this.l = kvVar;
        if (kvVar != null) {
            kvVar.a(this);
        }
    }

    @Override // a.gq1
    public void setTooltipPosition(Float f) {
        if (xk1.f(this.k, f)) {
            return;
        }
        this.k = f;
        invalidate();
    }
}
