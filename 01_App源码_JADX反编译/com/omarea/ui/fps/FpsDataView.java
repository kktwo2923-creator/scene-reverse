package com.omarea.ui.fps;

import a.gq1;
import a.h81;
import a.kv;
import a.lm0;
import a.lv;
import a.mv;
import a.mz;
import a.nm0;
import a.q30;
import a.sq;
import a.ud0;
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
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class FpsDataView extends View implements gq1 {
    public final h81 c;
    public final mz d;
    public final Paint e;
    public final DashPathEffect f;
    public lm0 g;
    public long h;
    public Float i;
    public kv j;
    public List k;
    public List l;
    public List m;
    public List n;
    public List o;
    public List p;
    public Bitmap q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FpsDataView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xk1.A(context, "context");
        xk1.A(attributeSet, "attrs");
        this.d = new mz();
        this.e = new Paint();
        this.f = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);
        this.g = (lm0) sq.d2(lm0.values());
        ud0 ud0Var = ud0.c;
        this.k = ud0Var;
        this.l = ud0Var;
        this.m = ud0Var;
        this.n = ud0Var;
        this.o = ud0Var;
        this.p = ud0Var;
        this.c = new h81(getContext());
    }

    @Override // a.gq1
    public View getChartView() {
        return this;
    }

    public final int getColorAccent() {
        return getResources().getColor(R.color.colorAccent);
    }

    public final lm0 getRightDimension() {
        return this.g;
    }

    public final long getSessionId() {
        return this.h;
    }

    @Override // a.gq1
    public Float getTooltipPosition() {
        return this.i;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Float f;
        xk1.A(canvas, "canvas");
        super.onDraw(canvas);
        Bitmap bitmap = this.q;
        if (bitmap != null && bitmap.getWidth() == getWidth()) {
            Bitmap bitmap2 = this.q;
            xk1.x(bitmap2);
            canvas.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
        } else if (this.h >= 1) {
            q30.K0(q30.b(za0.f763a), null, new nm0(this, null), 3);
        }
        Float f2 = this.i;
        if (f2 != null) {
            f2.floatValue();
            Float f3 = this.i;
            if (f3 != null) {
                float floatValue = f3.floatValue();
                List list = this.k;
                if (list.size() < 1) {
                    return;
                }
                float W = xk1.W(this, 1.0f);
                float f4 = 18.0f * W;
                float f5 = 4.0f * W;
                DashPathEffect dashPathEffect = mv.f389a;
                int e = mv.e(floatValue, f4, f4, getWidth(), list.size());
                if (e < 0 || e >= list.size()) {
                    return;
                }
                float a2 = mv.a(floatValue, f4, f4, getWidth());
                Paint paint = this.e;
                mv.d(canvas, a2, f5, getHeight() - f4, paint);
                RectF rectF = new RectF(f4, f5, getWidth() - f4, getHeight() - f4);
                Float a3 = lv.a(this);
                float floatValue2 = a3 != null ? a3.floatValue() : f5;
                float floatValue3 = ((Number) list.get(e)).floatValue();
                float f6 = 8.5f * W;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                String format = String.format("FPS %.1f", Arrays.copyOf(new Object[]{Float.valueOf(floatValue3)}, 1));
                xk1.z(format, "format(format, *args)");
                arrayList.add(format);
                arrayList2.add(Integer.valueOf(Color.parseColor("#e0e0e0")));
                List list2 = this.l;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it = list2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (((Number) it.next()).intValue() > 0) {
                            Integer num = (Integer) ww.z2(this.l, e);
                            String format2 = String.format("Discard %d", Arrays.copyOf(new Object[]{Integer.valueOf(num != null ? num.intValue() : 0)}, 1));
                            xk1.z(format2, "format(format, *args)");
                            arrayList.add(format2);
                            arrayList2.add(Integer.valueOf(Color.parseColor("#a0a0a0")));
                        }
                    }
                }
                int ordinal = this.g.ordinal();
                if (ordinal == 0) {
                    Float f7 = (Float) ww.z2(this.m, e);
                    if (f7 != null) {
                        String format3 = String.format("TEMP %.1f℃", Arrays.copyOf(new Object[]{Float.valueOf(f7.floatValue())}, 1));
                        xk1.z(format3, "format(format, *args)");
                        arrayList.add(format3);
                        arrayList2.add(Integer.valueOf(Color.parseColor("#FF7E00")));
                    }
                } else if (ordinal == 1) {
                    Double d = (Double) ww.z2(this.o, e);
                    if (d != null) {
                        String format4 = String.format("CPU %.0f%%", Arrays.copyOf(new Object[]{Double.valueOf(d.doubleValue())}, 1));
                        xk1.z(format4, "format(format, *args)");
                        arrayList.add(format4);
                        arrayList2.add(Integer.valueOf(Color.parseColor("#fc6bc5")));
                    }
                    Float f8 = (Float) ww.z2(this.p, e);
                    if (f8 != null) {
                        String format5 = String.format("GPU %.0f%%", Arrays.copyOf(new Object[]{Float.valueOf(f8.floatValue())}, 1));
                        xk1.z(format5, "format(format, *args)");
                        arrayList.add(format5);
                        arrayList2.add(Integer.valueOf(Color.parseColor("#87d3ff")));
                    }
                } else if (ordinal == 2 && (f = (Float) ww.z2(this.n, e)) != null) {
                    String format6 = String.format("BAT %.0f%%", Arrays.copyOf(new Object[]{Float.valueOf(f.floatValue())}, 1));
                    xk1.z(format6, "format(format, *args)");
                    arrayList.add(format6);
                    arrayList2.add(Integer.valueOf(Color.parseColor("#87d3ff")));
                }
                mv.c(canvas, a2, floatValue2, rectF, arrayList, f6, paint, arrayList2, 0, 768);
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

    public final void setRightDimension(lm0 lm0Var) {
        xk1.A(lm0Var, "rightDIMENSION");
        if (this.g != lm0Var) {
            this.g = lm0Var;
            this.q = null;
            invalidate();
        }
    }

    public final void setSessionId(long j) {
        if (this.h != j) {
            this.h = j;
            this.q = null;
            ud0 ud0Var = ud0.c;
            this.k = ud0Var;
            this.l = ud0Var;
            this.m = ud0Var;
            this.n = ud0Var;
            this.o = ud0Var;
            this.p = ud0Var;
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
