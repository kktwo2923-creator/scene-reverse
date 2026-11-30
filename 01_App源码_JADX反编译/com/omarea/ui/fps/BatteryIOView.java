package com.omarea.ui.fps;

import a.fs;
import a.gq1;
import a.h81;
import a.kv;
import a.lv;
import a.mv;
import a.mz;
import a.q30;
import a.ud0;
import a.ww;
import a.xk1;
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
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class BatteryIOView extends View implements gq1 {
    public final h81 c;
    public final mz d;
    public final DashPathEffect e;
    public long f;
    public final Paint g;
    public Bitmap h;
    public Float i;
    public kv j;
    public List k;
    public List l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BatteryIOView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xk1.A(context, "context");
        xk1.A(attributeSet, "attrs");
        this.d = new mz();
        this.e = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);
        this.g = new Paint();
        ud0 ud0Var = ud0.c;
        this.k = ud0Var;
        this.l = ud0Var;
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
            q30.K0(q30.b(za0.f763a), null, new fs(this, null), 3);
            return;
        }
        Bitmap bitmap2 = this.h;
        xk1.x(bitmap2);
        canvas.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
        Float f = this.i;
        if (f != null) {
            f.floatValue();
            Float f2 = this.i;
            if (f2 != null) {
                float floatValue = f2.floatValue();
                List list = this.k;
                List list2 = this.l;
                if (list.isEmpty()) {
                    return;
                }
                float W = xk1.W(this, 1.0f);
                float f3 = 8.5f * W;
                Paint paint = this.g;
                paint.setTextSize(f3);
                Long l = (Long) ww.F2(list);
                long longValue = l != null ? l.longValue() : 0L;
                int i = longValue > 4000 ? 5000 : longValue > 3000 ? 4000 : longValue > 2500 ? 3000 : longValue > 2000 ? 2500 : longValue > 1500 ? 2000 : longValue > 1000 ? 1500 : 1000;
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
                int e = mv.e(floatValue, f5, f6, getWidth(), list.size());
                float a2 = mv.a(floatValue, f5, f6, getWidth());
                mv.d(canvas, a2, f4, getHeight() - f6, paint);
                RectF rectF = new RectF(f5, f4, getWidth() - f6, getHeight() - f6);
                Float a3 = lv.a(this);
                float floatValue2 = a3 != null ? a3.floatValue() : f4;
                Long l2 = (Long) ww.z2(list, e);
                long longValue2 = l2 != null ? l2.longValue() : 0L;
                Float f7 = (Float) ww.z2(list2, e);
                float floatValue3 = f7 != null ? f7.floatValue() : 0.0f;
                ArrayList arrayList = new ArrayList();
                String format = String.format("I/O %dmA", Arrays.copyOf(new Object[]{Long.valueOf(longValue2)}, 1));
                xk1.z(format, "format(format, *args)");
                arrayList.add(format);
                String format2 = String.format("Capacity %.0f%%", Arrays.copyOf(new Object[]{Float.valueOf(floatValue3)}, 1));
                xk1.z(format2, "format(format, *args)");
                arrayList.add(format2);
                mv.c(canvas, a2, floatValue2, rectF, arrayList, f3, paint, null, 0, 896);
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
            ud0 ud0Var = ud0.c;
            this.k = ud0Var;
            this.l = ud0Var;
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
