package com.omarea.ui.fps;

import a.ga1;
import a.gq1;
import a.h81;
import a.i91;
import a.jv;
import a.kv;
import a.lv;
import a.mv;
import a.mz;
import a.q30;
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
import java.util.Arrays;

/* loaded from: classes.dex */
public final class PowerView extends View implements gq1 {
    public final h81 c;
    public final mz d;
    public final DashPathEffect e;
    public long f;
    public Float g;
    public kv h;
    public final Paint i;
    public Bitmap j;
    public ArrayList k;
    public ArrayList l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PowerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xk1.A(context, "context");
        xk1.A(attributeSet, "attrs");
        this.d = new mz();
        this.e = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);
        this.i = new Paint();
        this.k = new ArrayList();
        this.l = new ArrayList();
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
        Bitmap bitmap = this.j;
        if (bitmap != null && bitmap.getWidth() == getWidth()) {
            Bitmap bitmap2 = this.j;
            xk1.x(bitmap2);
            canvas.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
        } else if (this.f >= 1) {
            q30.K0(q30.b(za0.f763a), null, new i91(this, null), 3);
        }
        Float f = this.g;
        if (f != null) {
            f.floatValue();
            Float f2 = this.g;
            if (f2 != null) {
                float floatValue = f2.floatValue();
                ArrayList arrayList = this.k;
                if (arrayList.isEmpty()) {
                    return;
                }
                Double G2 = ww.G2(arrayList);
                xk1.x(G2);
                double doubleValue = G2.doubleValue();
                int i = doubleValue > 25.0d ? 30 : doubleValue > 20.0d ? 25 : doubleValue > 15.0d ? 20 : doubleValue > 10.0d ? 15 : doubleValue > 8.0d ? 10 : doubleValue > 7.0d ? 8 : doubleValue > 6.0d ? 7 : doubleValue > 5.0d ? 6 : 5;
                float W = xk1.W(this, 1.0f);
                float f3 = 8.5f * W;
                Paint paint = this.i;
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
                int e = mv.e(floatValue, f5, f6, getWidth(), arrayList.size());
                Object obj = arrayList.get(e);
                xk1.z(obj, "powerData[index]");
                double doubleValue2 = ((Number) obj).doubleValue();
                float a2 = mv.a(floatValue, f5, f6, getWidth());
                mv.d(canvas, a2, f4, getHeight() - f6, paint);
                RectF rectF = new RectF(f5, f4, getWidth() - f6, getHeight() - f6);
                Float a3 = lv.a(this);
                float floatValue2 = a3 != null ? a3.floatValue() : f4;
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                String format = String.format("Power %.2fW", Arrays.copyOf(new Object[]{Double.valueOf(doubleValue2)}, 1));
                xk1.z(format, "format(format, *args)");
                arrayList2.add(format);
                ym1 ym1Var = jv.f;
                arrayList3.add(Integer.valueOf(ga1.h()));
                ArrayList arrayList4 = this.l;
                if (e < arrayList4.size()) {
                    String format2 = String.format("Capacity %.0f%%", Arrays.copyOf(new Object[]{arrayList4.get(e)}, 1));
                    xk1.z(format2, "format(format, *args)");
                    arrayList2.add(format2);
                    arrayList3.add(Integer.valueOf(ga1.i()));
                }
                mv.c(canvas, a2, floatValue2, rectF, arrayList2, f3, paint, arrayList3, 0, 768);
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
            this.j = null;
            this.k = new ArrayList();
            this.l = new ArrayList();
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
