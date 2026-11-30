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
import a.q30;
import a.rt;
import a.ud0;
import a.w00;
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
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class CpuFrequencyView extends View implements gq1 {
    public final h81 c;
    public final mz d;
    public final Paint e;
    public final DashPathEffect f;
    public long g;
    public Float h;
    public kv i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public Bitmap m;
    public List n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CpuFrequencyView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xk1.A(context, "context");
        xk1.A(attributeSet, "attrs");
        this.d = new mz();
        this.e = new Paint();
        this.f = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);
        new rt();
        ArrayList d = rt.d();
        this.j = d;
        ArrayList arrayList = new ArrayList();
        xk1.z(d, "clusters");
        Iterator it = d.iterator();
        while (it.hasNext()) {
            String[] strArr = (String[]) it.next();
            if (strArr.length > 1) {
                int length = strArr.length;
                for (int i = 1; i < length; i++) {
                    String str = strArr[i];
                    xk1.x(str);
                    arrayList.add(Integer.valueOf(Integer.parseInt(str)));
                }
            }
        }
        this.k = arrayList;
        this.l = new kx(2).d();
        this.n = ud0.c;
        this.c = new h81(getContext());
    }

    public final void a() {
        if (this.g >= 1 && getWidth() > 0) {
            q30.K0(q30.b(za0.f763a), null, new w00(this, null), 3);
        }
    }

    @Override // a.gq1
    public View getChartView() {
        return this;
    }

    public final ArrayList<String[]> getClusters() {
        return this.j;
    }

    public final int getColorAccent() {
        return getResources().getColor(R.color.colorAccent);
    }

    public final ArrayList<Integer> getColors() {
        return this.l;
    }

    public final ArrayList<Integer> getExcludedCores() {
        return this.k;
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
        Iterator it;
        int i;
        String str;
        xk1.A(canvas, "canvas");
        super.onDraw(canvas);
        Bitmap bitmap = this.m;
        if (bitmap == null || bitmap.getWidth() != getWidth()) {
            a();
            return;
        }
        Bitmap bitmap2 = this.m;
        xk1.x(bitmap2);
        canvas.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
        Float f = this.h;
        if (f != null) {
            f.floatValue();
            Float f2 = this.h;
            if (f2 != null) {
                float floatValue = f2.floatValue();
                List list = this.n;
                int size = list.size();
                if (size < 1) {
                    return;
                }
                float W = xk1.W(this, 1.0f);
                float f3 = 8.5f * W;
                Paint paint = this.e;
                paint.setTextSize(f3);
                Iterator it2 = list.iterator();
                int i2 = 2100;
                while (it2.hasNext()) {
                    Iterator it3 = ((List) it2.next()).iterator();
                    while (it3.hasNext()) {
                        int intValue = ((Number) it3.next()).intValue();
                        if (intValue > i2) {
                            i2 = intValue;
                        }
                    }
                }
                StringBuilder sb = new StringBuilder();
                int length = String.valueOf(i2).length();
                for (int i3 = 0; i3 < length; i3++) {
                    sb.append("9");
                }
                float f4 = 4.0f * W;
                float measureText = paint.measureText(sb.toString()) + f4;
                float f5 = W * 18.0f;
                DashPathEffect dashPathEffect = mv.f389a;
                int e = mv.e(floatValue, measureText, f5, getWidth(), size);
                if (e < 0 || e >= size) {
                    return;
                }
                float a2 = mv.a(floatValue, measureText, f5, getWidth());
                mv.d(canvas, a2, f4, getHeight() - f5, paint);
                RectF rectF = new RectF(measureText, f4, getWidth() - f5, getHeight() - f5);
                Float a3 = lv.a(this);
                float floatValue2 = a3 != null ? a3.floatValue() : f4;
                List list2 = (List) list.get(e);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                Iterator it4 = list2.iterator();
                int i4 = 0;
                while (it4.hasNext()) {
                    Object next = it4.next();
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        xk1.A1();
                        throw null;
                    }
                    int intValue2 = ((Number) next).intValue();
                    if (this.k.contains(Integer.valueOf(i4))) {
                        it = it4;
                    } else {
                        String valueOf = String.valueOf(i4);
                        ArrayList arrayList3 = this.j;
                        xk1.z(arrayList3, "clusters");
                        Iterator it5 = arrayList3.iterator();
                        int i6 = 0;
                        int i7 = 0;
                        while (it5.hasNext()) {
                            Object next2 = it5.next();
                            int i8 = i7 + 1;
                            if (i7 < 0) {
                                xk1.A1();
                                throw null;
                            }
                            String[] strArr = (String[]) next2;
                            Iterator it6 = it4;
                            xk1.z(strArr, "cluster");
                            int length2 = strArr.length;
                            Iterator it7 = it5;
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
                            it4 = it6;
                            i7 = i8;
                            it5 = it7;
                        }
                        it = it4;
                        Integer num = (Integer) ww.z2(this.l, i6);
                        if (num != null) {
                            i = num.intValue();
                        } else {
                            ym1 ym1Var = jv.f;
                            i = ga1.i();
                        }
                        arrayList.add("CPU" + i4 + " " + intValue2 + "MHz");
                        arrayList2.add(Integer.valueOf(i));
                    }
                    i4 = i5;
                    it4 = it;
                }
                if (!arrayList.isEmpty()) {
                    mv.c(canvas, a2, floatValue2, rectF, arrayList, f3, paint, arrayList2, 0, 768);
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
            this.m = null;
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
