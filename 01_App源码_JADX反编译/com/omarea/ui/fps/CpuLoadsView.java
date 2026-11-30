package com.omarea.ui.fps;

import a.c10;
import a.dl1;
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

/* loaded from: classes.dex */
public final class CpuLoadsView extends View implements gq1 {
    public final h81 c;
    public final mz d;
    public final Paint e;
    public final DashPathEffect f;
    public long g;
    public Float h;
    public ArrayList i;
    public kv j;
    public final ArrayList k;
    public final int l;
    public final ArrayList m;
    public final int n;
    public final ArrayList o;
    public Bitmap p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CpuLoadsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xk1.A(context, "context");
        xk1.A(attributeSet, "attrs");
        this.d = new mz();
        this.e = new Paint();
        this.f = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);
        this.i = new ArrayList();
        new rt();
        this.k = rt.d();
        new rt();
        this.l = rt.f();
        ArrayList arrayList = new ArrayList();
        arrayList.add(-1);
        this.m = arrayList;
        ym1 ym1Var = jv.f;
        this.n = ga1.i();
        this.o = new kx(2).d();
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
        return this.o;
    }

    public final int getCoreCount() {
        return this.l;
    }

    public final ArrayList<Integer> getExcludedCores() {
        return this.m;
    }

    public final int getMainColor() {
        return this.n;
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
        String str;
        xk1.A(canvas, "canvas");
        super.onDraw(canvas);
        Bitmap bitmap = this.p;
        if (bitmap != null && bitmap.getWidth() == getWidth()) {
            Bitmap bitmap2 = this.p;
            xk1.x(bitmap2);
            canvas.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
        } else if (this.g >= 1) {
            q30.K0(q30.b(za0.f763a), null, new c10(this, null), 3);
        }
        Float f = this.h;
        if (f != null) {
            f.floatValue();
            Float f2 = this.h;
            if (f2 != null) {
                float floatValue = f2.floatValue();
                ArrayList arrayList = this.i;
                if (arrayList.isEmpty()) {
                    return;
                }
                float W = xk1.W(this, 1.0f);
                float f3 = 18.0f * W;
                float f4 = 4.0f * W;
                float f5 = 8.5f * W;
                DashPathEffect dashPathEffect = mv.f389a;
                int e = mv.e(floatValue, f3, f3, getWidth(), arrayList.size());
                if (e < 0 || e >= arrayList.size()) {
                    return;
                }
                float a2 = mv.a(floatValue, f3, f3, getWidth());
                Paint paint = this.e;
                mv.d(canvas, a2, f4, getHeight() - f3, paint);
                RectF rectF = new RectF(f3, f4, getWidth() - f3, getHeight() - f3);
                Float a3 = lv.a(this);
                float floatValue2 = a3 != null ? a3.floatValue() : f4;
                Object obj = arrayList.get(e);
                xk1.z(obj, "fullSamples[index]");
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = ((ArrayList) obj).iterator();
                int i = 0;
                while (it2.hasNext()) {
                    Object next = it2.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        xk1.A1();
                        throw null;
                    }
                    float floatValue3 = ((Number) next).floatValue();
                    if (this.m.contains(Integer.valueOf(i))) {
                        it = it2;
                    } else {
                        String valueOf = String.valueOf(i);
                        ArrayList arrayList4 = this.k;
                        xk1.z(arrayList4, "clusters");
                        Iterator it3 = arrayList4.iterator();
                        int i3 = 0;
                        int i4 = 0;
                        while (it3.hasNext()) {
                            Object next2 = it3.next();
                            int i5 = i4 + 1;
                            if (i4 < 0) {
                                xk1.A1();
                                throw null;
                            }
                            String[] strArr = (String[]) next2;
                            Iterator it4 = it3;
                            xk1.z(strArr, "cluster");
                            int length = strArr.length;
                            Iterator it5 = it2;
                            int i6 = 0;
                            while (true) {
                                if (i6 >= length) {
                                    str = null;
                                    break;
                                }
                                int i7 = length;
                                str = strArr[i6];
                                if (xk1.g(str, valueOf)) {
                                    break;
                                }
                                i6++;
                                length = i7;
                            }
                            if (str != null) {
                                i3 = i4;
                            }
                            it3 = it4;
                            i4 = i5;
                            it2 = it5;
                        }
                        it = it2;
                        Integer num = (Integer) ww.z2(this.o, i3);
                        int intValue = num != null ? num.intValue() : this.n;
                        arrayList2.add("CPU" + i + " " + dl1.m(new Object[]{Float.valueOf(floatValue3)}, 1, "%.0f", "format(format, *args)") + "%");
                        arrayList3.add(Integer.valueOf(intValue));
                    }
                    i = i2;
                    it2 = it;
                }
                if (!arrayList2.isEmpty()) {
                    mv.c(canvas, a2, floatValue2, rectF, arrayList2, f5, paint, arrayList3, 0, 768);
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

    public final void setSessionId(long j) {
        if (this.g != j) {
            this.g = j;
            this.i = new ArrayList();
            this.p = null;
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
        if (xk1.f(this.h, f)) {
            return;
        }
        this.h = f;
        invalidate();
    }
}
