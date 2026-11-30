package com.omarea.ui.fps;

import a.ga1;
import a.gq1;
import a.h81;
import a.jv;
import a.kv;
import a.kx;
import a.lv;
import a.mv;
import a.mz;
import a.q00;
import a.q30;
import a.rt;
import a.s00;
import a.sq;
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
import java.util.Iterator;

/* loaded from: classes.dex */
public final class CpuCyclesView extends View implements gq1 {
    public final h81 c;
    public final mz d;
    public final Paint e;
    public final DashPathEffect f;
    public q00 g;
    public long h;
    public Float i;
    public kv j;
    public final ArrayList k;
    public final ArrayList l;
    public final ArrayList m;
    public Bitmap n;
    public ArrayList o;
    public ArrayList p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CpuCyclesView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xk1.A(context, "context");
        xk1.A(attributeSet, "attrs");
        this.d = new mz();
        this.e = new Paint();
        this.f = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);
        this.g = (q00) sq.d2(q00.values());
        new rt();
        this.k = rt.d();
        this.l = new ArrayList();
        this.m = new kx(2).d();
        this.o = new ArrayList();
        this.p = new ArrayList();
        this.c = new h81(getContext());
    }

    @Override // a.gq1
    public View getChartView() {
        return this;
    }

    public final ArrayList<String[]> getClusters() {
        return this.k;
    }

    public final int getColorAccent() {
        return getResources().getColor(R.color.colorAccent);
    }

    public final ArrayList<Integer> getColors() {
        return this.m;
    }

    public final ArrayList<Integer> getExcludedCores() {
        return this.l;
    }

    public final q00 getRightDimension() {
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
        Iterator it;
        Paint paint;
        int i;
        String str;
        ArrayList arrayList;
        xk1.A(canvas, "canvas");
        super.onDraw(canvas);
        Bitmap bitmap = this.n;
        if (bitmap == null || bitmap.getWidth() != getWidth()) {
            if (this.h < 1) {
                return;
            }
            q30.K0(q30.b(za0.f763a), null, new s00(this, null), 3);
            return;
        }
        Bitmap bitmap2 = this.n;
        xk1.x(bitmap2);
        canvas.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
        Float f = this.i;
        if (f != null) {
            f.floatValue();
            Float f2 = this.i;
            if (f2 != null) {
                float floatValue = f2.floatValue();
                ArrayList arrayList2 = this.o;
                ArrayList arrayList3 = this.p;
                if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
                    return;
                }
                float W = xk1.W(this, 1.0f);
                float f3 = 8.5f * W;
                Paint paint2 = this.e;
                paint2.setTextSize(f3);
                new rt();
                ArrayList d = rt.d();
                xk1.z(d, "cpuFrequencyUtils.clusterInfo");
                Object D2 = ww.D2(d);
                xk1.z(D2, "cpuFrequencyUtils.clusterInfo.last()");
                xk1.z(sq.h2((Object[]) D2), "cpuFrequencyUtils.clusterInfo.last().last()");
                double h = (rt.h(Integer.parseInt((String) r9)) / 1000) * 1.5d;
                Iterator it2 = arrayList2.iterator();
                int i2 = 2100;
                while (it2.hasNext()) {
                    Iterator it3 = ((ArrayList) it2.next()).iterator();
                    while (it3.hasNext()) {
                        Integer num = (Integer) it3.next();
                        xk1.z(num, "value");
                        if (num.intValue() > i2) {
                            arrayList = arrayList2;
                            if (num.intValue() < h) {
                                i2 = num.intValue();
                            }
                        } else {
                            arrayList = arrayList2;
                        }
                        arrayList2 = arrayList;
                    }
                }
                ArrayList arrayList4 = arrayList2;
                StringBuilder sb = new StringBuilder();
                int length = String.valueOf(i2).length();
                for (int i3 = 0; i3 < length; i3++) {
                    sb.append("9");
                }
                float f4 = 4.0f * W;
                float measureText = paint2.measureText(sb.toString()) + f4;
                float f5 = W * 18.0f;
                DashPathEffect dashPathEffect = mv.f389a;
                float a2 = mv.a(floatValue, measureText, f5, getWidth());
                mv.d(canvas, a2, f4, getHeight() - f5, paint2);
                RectF rectF = new RectF(measureText, f4, getWidth() - f5, getHeight() - f5);
                Float a3 = lv.a(this);
                if (a3 != null) {
                    f4 = a3.floatValue();
                }
                int size = arrayList4.size();
                if (size < 1) {
                    return;
                }
                int e = mv.e(floatValue, measureText, f5, getWidth(), size);
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = (ArrayList) ww.z2(arrayList4, e);
                if (arrayList7 != null) {
                    Iterator it4 = arrayList7.iterator();
                    int i4 = 0;
                    while (it4.hasNext()) {
                        Object next = it4.next();
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            xk1.A1();
                            throw null;
                        }
                        int intValue = ((Number) next).intValue();
                        if (this.l.contains(Integer.valueOf(i4))) {
                            it = it4;
                            paint = paint2;
                        } else {
                            String valueOf = String.valueOf(i4);
                            ArrayList arrayList8 = this.k;
                            xk1.z(arrayList8, "clusters");
                            Iterator it5 = arrayList8.iterator();
                            int i6 = 0;
                            int i7 = 0;
                            while (it5.hasNext()) {
                                Object next2 = it5.next();
                                int i8 = i7 + 1;
                                if (i7 < 0) {
                                    xk1.A1();
                                    throw null;
                                }
                                Iterator it6 = it5;
                                String[] strArr = (String[]) next2;
                                Iterator it7 = it4;
                                xk1.z(strArr, "cluster");
                                int length2 = strArr.length;
                                Paint paint3 = paint2;
                                int i9 = 0;
                                while (true) {
                                    if (i9 >= length2) {
                                        str = null;
                                        break;
                                    }
                                    int i10 = length2;
                                    str = strArr[i9];
                                    if (xk1.g(str, valueOf)) {
                                        break;
                                    }
                                    i9++;
                                    length2 = i10;
                                }
                                if (str != null) {
                                    i6 = i7;
                                }
                                it4 = it7;
                                i7 = i8;
                                it5 = it6;
                                paint2 = paint3;
                            }
                            it = it4;
                            paint = paint2;
                            Integer num2 = (Integer) ww.z2(this.m, i6);
                            if (num2 != null) {
                                i = num2.intValue();
                            } else {
                                ym1 ym1Var = jv.f;
                                i = ga1.i();
                            }
                            arrayList5.add("CPU" + i4 + " " + intValue);
                            arrayList6.add(Integer.valueOf(i));
                        }
                        i4 = i5;
                        it4 = it;
                        paint2 = paint;
                    }
                }
                Paint paint4 = paint2;
                Double d2 = (Double) ww.z2(arrayList3, e);
                if (d2 != null) {
                    String format = String.format("TEMP %.1f℃", Arrays.copyOf(new Object[]{Float.valueOf((float) d2.doubleValue())}, 1));
                    xk1.z(format, "format(format, *args)");
                    arrayList5.add(format);
                    ym1 ym1Var2 = jv.f;
                    arrayList6.add(Integer.valueOf(ga1.i()));
                }
                if (!arrayList5.isEmpty()) {
                    mv.c(canvas, a2, f4, rectF, arrayList5, f3, paint4, arrayList6, 0, 768);
                }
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

    public final void setRightDimension(q00 q00Var) {
        xk1.A(q00Var, "rightDIMENSION");
        if (this.g != q00Var) {
            this.g = q00Var;
            this.n = null;
            invalidate();
        }
    }

    public final void setSessionId(long j) {
        if (this.h != j) {
            this.h = j;
            this.n = null;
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
