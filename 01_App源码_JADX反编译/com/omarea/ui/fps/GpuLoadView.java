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
import a.qt0;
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
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class GpuLoadView extends View implements gq1 {
    public final h81 c;
    public final mz d;
    public final Paint e;
    public final DashPathEffect f;
    public long g;
    public Float h;
    public kv i;
    public final int j;
    public final int k;
    public Bitmap l;
    public ArrayList m;
    public ArrayList n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GpuLoadView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xk1.A(context, "context");
        xk1.A(attributeSet, "attrs");
        this.d = new mz();
        this.e = new Paint();
        this.f = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);
        ym1 ym1Var = jv.f;
        this.j = ga1.i();
        this.k = ga1.h();
        this.m = new ArrayList();
        this.n = new ArrayList();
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
        return this.g;
    }

    @Override // a.gq1
    public Float getTooltipPosition() {
        return this.h;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        xk1.A(canvas, "canvas");
        super.onDraw(canvas);
        Bitmap bitmap = this.l;
        if (bitmap != null && bitmap.getWidth() == getWidth()) {
            Bitmap bitmap2 = this.l;
            xk1.x(bitmap2);
            canvas.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
        } else if (this.g >= 1) {
            q30.K0(q30.b(za0.f763a), null, new qt0(this, null), 3);
        }
        Float f = this.h;
        if (f != null) {
            f.floatValue();
            Float f2 = this.h;
            if (f2 != null) {
                float floatValue = f2.floatValue();
                ArrayList arrayList = this.m;
                ArrayList arrayList2 = this.n;
                if (arrayList.isEmpty() && arrayList2.isEmpty()) {
                    return;
                }
                float W = xk1.W(this, 1.0f);
                float f3 = 8.5f * W;
                Paint paint = this.e;
                paint.setTextSize(f3);
                Integer num = (Integer) ww.F2(arrayList);
                int intValue = num != null ? num.intValue() : 600;
                int i = intValue > 600 ? ((intValue / 100) * 100) + (intValue % 100 <= 0 ? 0 : 100) : 600;
                StringBuilder sb = new StringBuilder();
                int length = String.valueOf(i).length();
                for (int i2 = 0; i2 < length; i2++) {
                    sb.append("9");
                }
                float f4 = 4.0f * W;
                float measureText = paint.measureText(sb.toString()) + f4;
                float f5 = W * 18.0f;
                int size = arrayList.isEmpty() ^ true ? arrayList.size() : arrayList2.size();
                DashPathEffect dashPathEffect = mv.f389a;
                int e = mv.e(floatValue, measureText, f5, getWidth(), size);
                float a2 = mv.a(floatValue, measureText, f5, getWidth());
                mv.d(canvas, a2, f4, getHeight() - f5, paint);
                RectF rectF = new RectF(measureText, f4, getWidth() - f5, getHeight() - f5);
                Float a3 = lv.a(this);
                float floatValue2 = a3 != null ? a3.floatValue() : f4;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Integer num2 = (Integer) ww.z2(arrayList, e);
                if (num2 != null) {
                    arrayList3.add("GPU Freq " + dl1.m(new Object[]{Integer.valueOf(num2.intValue())}, 1, "%d", "format(format, *args)") + "MHz");
                    arrayList4.add(Integer.valueOf(this.j));
                }
                Float f6 = (Float) ww.z2(arrayList2, e);
                if (f6 != null) {
                    arrayList3.add("GPU Load " + dl1.m(new Object[]{Float.valueOf(f6.floatValue())}, 1, "%.0f", "format(format, *args)") + "%");
                    arrayList4.add(Integer.valueOf(this.k));
                }
                if (!arrayList3.isEmpty()) {
                    mv.c(canvas, a2, floatValue2, rectF, arrayList3, f3, paint, arrayList4, 0, 768);
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xk1.A(motionEvent, "event");
        if (lv.b(this, motionEvent, this.i)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void setSessionId(long j) {
        if (this.g != j) {
            this.g = j;
            this.l = null;
            invalidate();
        }
    }

    public final void setTooltipGroup(kv kvVar) {
        kv kvVar2 = this.i;
        if (kvVar2 != null) {
            kvVar2.b(this);
        }
        this.i = kvVar;
        if (kvVar != null) {
            kvVar.a(this);
        }
    }

    @Override // a.gq1
    public void setTooltipPosition(Float f) {
        if (xk1.f(this.h, f)) {
            return;
        }
        this.h = f;
        invalidate();
    }
}
