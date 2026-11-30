package com.omarea.ui.fps;

import a.a10;
import a.am1;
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
import a.sq;
import a.ww;
import a.x00;
import a.xk1;
import a.y00;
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
public final class CpuInstructionsView extends View implements gq1 {
    public final h81 c;
    public final mz d;
    public final Paint e;
    public final DashPathEffect f;
    public x00 g;
    public y00 h;
    public long i;
    public Float j;
    public kv k;
    public final ArrayList l;
    public final ArrayList m;
    public final ArrayList n;
    public Bitmap o;
    public ArrayList p;
    public ArrayList q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CpuInstructionsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xk1.A(context, "context");
        xk1.A(attributeSet, "attrs");
        this.d = new mz();
        this.e = new Paint();
        this.f = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);
        this.g = (x00) sq.d2(x00.values());
        this.h = y00.c;
        new rt();
        this.l = rt.d();
        this.m = new ArrayList();
        this.n = new kx(2).d();
        this.p = new ArrayList();
        this.q = new ArrayList();
        new ArrayList();
        this.c = new h81(getContext());
    }

    public final float a(int i, int i2) {
        if (this.h != y00.d) {
            return i2;
        }
        if (i > 0) {
            return i2 / i;
        }
        return 0.0f;
    }

    @Override // a.gq1
    public View getChartView() {
        return this;
    }

    public final ArrayList<String[]> getClusters() {
        return this.l;
    }

    public final int getColorAccent() {
        return getResources().getColor(R.color.colorAccent);
    }

    public final ArrayList<Integer> getColors() {
        return this.n;
    }

    public final y00 getDisplayMode() {
        return this.h;
    }

    public final ArrayList<Integer> getExcludedCores() {
        return this.m;
    }

    public final x00 getRightDimension() {
        return this.g;
    }

    public final long getSessionId() {
        return this.i;
    }

    @Override // a.gq1
    public Float getTooltipPosition() {
        return this.j;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        ArrayList arrayList;
        Iterator it;
        int i2;
        int i3;
        ArrayList arrayList2;
        float f;
        Paint paint;
        RectF rectF;
        double d;
        String str;
        CpuInstructionsView cpuInstructionsView = this;
        xk1.A(canvas, "canvas");
        super.onDraw(canvas);
        Bitmap bitmap = cpuInstructionsView.o;
        if (bitmap == null) {
            cpuInstructionsView = this;
        } else if (bitmap.getWidth() == getWidth()) {
            Bitmap bitmap2 = cpuInstructionsView.o;
            xk1.x(bitmap2);
            canvas.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
            Float f2 = cpuInstructionsView.j;
            if (f2 != null) {
                f2.floatValue();
                Float f3 = cpuInstructionsView.j;
                if (f3 != null) {
                    float floatValue = f3.floatValue();
                    ArrayList arrayList3 = cpuInstructionsView.q;
                    ArrayList arrayList4 = cpuInstructionsView.p;
                    if (!arrayList3.isEmpty() || !arrayList4.isEmpty()) {
                        float W = xk1.W(cpuInstructionsView, 1.0f);
                        float f4 = 8.5f * W;
                        Paint paint2 = cpuInstructionsView.e;
                        paint2.setTextSize(f4);
                        y00 y00Var = cpuInstructionsView.h;
                        y00 y00Var2 = y00.d;
                        if (y00Var == y00Var2) {
                            i = 8;
                        } else {
                            Iterator it2 = arrayList3.iterator();
                            int i4 = 2100;
                            while (it2.hasNext()) {
                                Iterator it3 = ((ArrayList) it2.next()).iterator();
                                while (it3.hasNext()) {
                                    Integer num = (Integer) it3.next();
                                    xk1.z(num, "value");
                                    if (num.intValue() > i4) {
                                        i4 = num.intValue();
                                    }
                                }
                            }
                            i = i4;
                        }
                        String m = cpuInstructionsView.h == y00Var2 ? dl1.m(new Object[]{Float.valueOf(i)}, 1, "%.1f", "format(format, *args)") : String.valueOf(i);
                        StringBuilder sb = new StringBuilder();
                        int length = m.length();
                        for (int i5 = 0; i5 < length; i5++) {
                            sb.append("9");
                        }
                        float measureText = paint2.measureText(sb.toString());
                        float f5 = 4.0f * W;
                        float f6 = measureText + f5;
                        float f7 = W * 18.0f;
                        DashPathEffect dashPathEffect = mv.f389a;
                        float a2 = mv.a(floatValue, f6, f7, getWidth());
                        mv.d(canvas, a2, f5, getHeight() - f7, paint2);
                        RectF rectF2 = new RectF(f6, f5, getWidth() - f7, getHeight() - f7);
                        Float a3 = lv.a(this);
                        if (a3 != null) {
                            f5 = a3.floatValue();
                        }
                        int size = arrayList3.size();
                        if (size >= 1) {
                            int e = mv.e(floatValue, f6, f7, getWidth(), size);
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) ww.z2(arrayList3, e);
                            if (!arrayList4.isEmpty()) {
                                Object obj = arrayList4.get(e);
                                xk1.z(obj, "{\n            instructionsData[index]\n        }");
                                arrayList = (ArrayList) obj;
                            } else {
                                arrayList = new ArrayList();
                            }
                            if (arrayList7 != null) {
                                if (!arrayList.isEmpty()) {
                                    arrayList5.add("CPU CYCLES INST  IPC");
                                } else {
                                    arrayList5.add("CPU CYCLES");
                                }
                                arrayList6.add(-1);
                                Iterator it4 = arrayList7.iterator();
                                int i6 = 0;
                                while (it4.hasNext()) {
                                    Object next = it4.next();
                                    int i7 = i6 + 1;
                                    if (i6 < 0) {
                                        xk1.A1();
                                        throw null;
                                    }
                                    int intValue = ((Number) next).intValue();
                                    if (cpuInstructionsView.m.contains(Integer.valueOf(i6))) {
                                        arrayList2 = arrayList;
                                        it = it4;
                                        f = f4;
                                        paint = paint2;
                                        rectF = rectF2;
                                        i2 = i7;
                                    } else {
                                        String valueOf = String.valueOf(i6);
                                        ArrayList arrayList8 = cpuInstructionsView.l;
                                        xk1.z(arrayList8, "clusters");
                                        Iterator it5 = arrayList8.iterator();
                                        int i8 = 0;
                                        int i9 = 0;
                                        while (it5.hasNext()) {
                                            Object next2 = it5.next();
                                            int i10 = i9 + 1;
                                            if (i9 < 0) {
                                                xk1.A1();
                                                throw null;
                                            }
                                            Iterator it6 = it5;
                                            String[] strArr = (String[]) next2;
                                            Iterator it7 = it4;
                                            xk1.z(strArr, "cluster");
                                            int length2 = strArr.length;
                                            int i11 = i7;
                                            int i12 = 0;
                                            while (true) {
                                                if (i12 >= length2) {
                                                    str = null;
                                                    break;
                                                }
                                                int i13 = length2;
                                                str = strArr[i12];
                                                if (xk1.g(str, valueOf)) {
                                                    break;
                                                }
                                                i12++;
                                                length2 = i13;
                                            }
                                            if (str != null) {
                                                i8 = i9;
                                            }
                                            it4 = it7;
                                            i9 = i10;
                                            it5 = it6;
                                            i7 = i11;
                                        }
                                        it = it4;
                                        i2 = i7;
                                        Integer num2 = (Integer) ww.z2(cpuInstructionsView.n, i8);
                                        if (num2 != null) {
                                            i3 = num2.intValue();
                                        } else {
                                            ym1 ym1Var = jv.f;
                                            i3 = ga1.i();
                                        }
                                        if (!arrayList.isEmpty()) {
                                            Object obj2 = arrayList.get(i6);
                                            xk1.z(obj2, "inst[i]");
                                            int intValue2 = ((Number) obj2).intValue();
                                            arrayList2 = arrayList;
                                            String o2 = am1.o2(String.valueOf(intValue), 6, ' ');
                                            paint = paint2;
                                            String o22 = am1.o2(String.valueOf(intValue2), 5, ' ');
                                            if (intValue > 0) {
                                                rectF = rectF2;
                                                f = f4;
                                                d = ((int) ((intValue2 * 100.0d) / intValue)) / 100.0d;
                                            } else {
                                                f = f4;
                                                rectF = rectF2;
                                                d = 0.0d;
                                            }
                                            arrayList5.add(" " + i6 + "  " + o2 + " " + o22 + " " + d);
                                        } else {
                                            arrayList2 = arrayList;
                                            f = f4;
                                            paint = paint2;
                                            rectF = rectF2;
                                            arrayList5.add(" " + i6 + "  " + intValue);
                                        }
                                        arrayList6.add(Integer.valueOf(i3));
                                    }
                                    cpuInstructionsView = this;
                                    arrayList = arrayList2;
                                    it4 = it;
                                    paint2 = paint;
                                    rectF2 = rectF;
                                    i6 = i2;
                                    f4 = f;
                                }
                            }
                            float f8 = f4;
                            Paint paint3 = paint2;
                            RectF rectF3 = rectF2;
                            if (!arrayList5.isEmpty()) {
                                mv.c(canvas, a2, f5, rectF3, arrayList5, f8, paint3, arrayList6, 0, 768);
                            }
                        }
                    }
                }
            }
            return;
        }
        if (cpuInstructionsView.i < 1) {
            return;
        }
        q30.K0(q30.b(za0.f763a), null, new a10(cpuInstructionsView, null), 3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xk1.A(motionEvent, "event");
        if (lv.b(this, motionEvent, this.k)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void setDisplayMode(y00 y00Var) {
        xk1.A(y00Var, "mode");
        if (this.h != y00Var) {
            this.h = y00Var;
            this.o = null;
            invalidate();
        }
    }

    public final void setRightDimension(x00 x00Var) {
        xk1.A(x00Var, "rightDIMENSION");
        if (this.g != x00Var) {
            this.g = x00Var;
            this.o = null;
            invalidate();
        }
    }

    public final void setSessionId(long j) {
        if (this.i != j) {
            this.i = j;
            this.o = null;
            invalidate();
        }
    }

    public final void setTooltipGroup(kv kvVar) {
        kv kvVar2 = this.k;
        if (kvVar2 != null) {
            kvVar2.b(this);
        }
        this.k = kvVar;
        if (kvVar != null) {
            kvVar.a(this);
        }
    }

    @Override // a.gq1
    public void setTooltipPosition(Float f) {
        if (xk1.f(this.j, f)) {
            return;
        }
        this.j = f;
        invalidate();
    }
}
