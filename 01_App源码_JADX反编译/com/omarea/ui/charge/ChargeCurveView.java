package com.omarea.ui.charge;

import a.am1;
import a.av;
import a.dl1;
import a.fv;
import a.ga1;
import a.gr1;
import a.jv;
import a.kp1;
import a.lx;
import a.mz;
import a.q30;
import a.ql;
import a.sn;
import a.sq;
import a.ww;
import a.xk1;
import a.ym1;
import a.yu;
import a.za0;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import com.omarea.model.ChargeStatRecord;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class ChargeCurveView extends View {
    public static final /* synthetic */ int E = 0;
    public final float A;
    public final float B;
    public final float C;
    public final sn D;
    public final fv c;
    public final DashPathEffect d;
    public int e;
    public final ym1 f;
    public final ym1 g;
    public volatile ql h;
    public float i;
    public float j;
    public float k;
    public boolean l;
    public boolean m;
    public boolean n;
    public final Handler o;
    public final ym1 p;
    public float q;
    public boolean r;
    public final lx s;
    public Bitmap t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChargeCurveView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xk1.A(context, "context");
        xk1.A(attributeSet, "attrs");
        this.c = fv.f();
        this.d = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);
        this.f = new ym1(new yu(this, 1));
        this.g = new ym1(new yu(this, 0));
        this.i = -1.0f;
        this.o = new Handler(Looper.getMainLooper());
        this.p = new ym1(new yu(this, 2));
        this.q = -1.0f;
        this.s = new lx(21, this);
        this.u = true;
        this.v = true;
        this.A = 4.5f;
        this.B = 25.0f;
        this.C = 50.0f;
        this.D = new sn(24);
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0066, code lost:
    
        if (r1 < 6) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0164  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ql a(ChargeCurveView chargeCurveView, Canvas canvas, ArrayList arrayList) {
        float f;
        Path path;
        int i;
        Iterator it;
        float[] fArr;
        float[] fArr2;
        chargeCurveView.getClass();
        Paint paint = new Paint();
        paint.setStrokeWidth(2.0f);
        int W = xk1.W(chargeCurveView, 1.0f);
        float f2 = chargeCurveView.getChartStyles().b;
        ArrayList arrayList2 = new ArrayList(sq.Y1(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Long.valueOf(((ChargeStatRecord) it2.next()).current));
        }
        Long l = (Long) ww.F2(arrayList2);
        long longValue = l != null ? (l.longValue() / 1000) + 1 : 10L;
        long j = longValue >= 3 ? 6L : 3L;
        longValue = j;
        int i2 = longValue < 7 ? 2 : 1;
        float height = (float) ((((chargeCurveView.getHeight() - f2) - chargeCurveView.getBottomPadding()) * 1.0d) / longValue);
        float height2 = chargeCurveView.getHeight() - chargeCurveView.getBottomPadding();
        Path path2 = new Path();
        double g = chargeCurveView.g(arrayList, f2, canvas, paint);
        float f3 = W * 8.5f;
        if (chargeCurveView.z) {
            chargeCurveView.f(canvas, f2, paint);
            path = path2;
            f = height;
        } else {
            Path path3 = path2;
            long j2 = i2 * longValue;
            paint.setPathEffect(chargeCurveView.d);
            if (0 <= j2) {
                long j3 = 0;
                while (true) {
                    double d = (j3 / 1.0d) / i2;
                    chargeCurveView.getChartStyles().d(paint);
                    int i3 = i2;
                    if (j3 <= 0 || j3 % 2 != 0) {
                        chargeCurveView.getChartStyles().a((int) j3, false, paint);
                    } else {
                        canvas.drawText(am1.t2(d + "A", ".0A", "A"), f2 - (chargeCurveView.getChartStyles().f293a * 4), (f3 / 2.2f) + ((int) (height * (r6 - d))) + f2, paint);
                        chargeCurveView.getChartStyles().a((int) j3, true, paint);
                    }
                    float f4 = f2 + ((int) ((r6 - d) * height));
                    long j4 = j3;
                    i = 0;
                    path = path3;
                    f = height;
                    canvas.drawLine(f2, f4, chargeCurveView.getWidth() - f2, f4, paint);
                    if (j4 == j2) {
                        break;
                    }
                    j3 = j4 + 1;
                    height = f;
                    path3 = path;
                    i2 = i3;
                }
                ChargeStatRecord chargeStatRecord = (ChargeStatRecord) ww.y2(arrayList);
                long j5 = chargeStatRecord == null ? chargeStatRecord.time : 0L;
                float[] fArr3 = new float[arrayList.size()];
                float[] fArr4 = new float[arrayList.size()];
                it = arrayList.iterator();
                int i4 = i;
                int i5 = 1;
                while (it.hasNext()) {
                    int i6 = i4 + 1;
                    float f5 = ((float) (((r2.time - j5) / 60000.0f) * g)) + f2;
                    Iterator it3 = it;
                    long j6 = ((ChargeStatRecord) it.next()).current;
                    float f6 = height2 - ((j6 < 0 ? 0.0f : j6 / 1000.0f) * f);
                    fArr3[i4] = f5;
                    fArr4[i4] = f6;
                    if (i5 != 0) {
                        path.moveTo(f5, f6);
                        it = it3;
                        i4 = i6;
                        i5 = i;
                    } else {
                        path.lineTo(f5, f6);
                        it = it3;
                        i4 = i6;
                    }
                }
                if (chargeCurveView.v) {
                    chargeCurveView.getChartStyles().getClass();
                    jv.b(paint);
                    canvas.drawPath(path, paint);
                }
                if (chargeCurveView.w) {
                    fArr = fArr4;
                    fArr2 = fArr3;
                } else {
                    fArr2 = fArr3;
                    fArr = fArr4;
                    chargeCurveView.h(canvas, arrayList, f2, height2, (chargeCurveView.getHeight() - f2) - chargeCurveView.getBottomPadding(), j5, g, paint);
                }
                if (chargeCurveView.y) {
                    chargeCurveView.e(canvas, arrayList, f2, height2, (chargeCurveView.getHeight() - f2) - chargeCurveView.getBottomPadding(), j5, g, paint);
                }
                if (chargeCurveView.x) {
                    chargeCurveView.d(canvas, arrayList, f2, height2, (chargeCurveView.getHeight() - f2) - chargeCurveView.getBottomPadding(), j5, g, paint);
                }
                return new ql(arrayList, fArr2, fArr);
            }
            f = height;
            path = path3;
        }
        i = 0;
        ChargeStatRecord chargeStatRecord2 = (ChargeStatRecord) ww.y2(arrayList);
        if (chargeStatRecord2 == null) {
        }
        float[] fArr32 = new float[arrayList.size()];
        float[] fArr42 = new float[arrayList.size()];
        it = arrayList.iterator();
        int i42 = i;
        int i52 = 1;
        while (it.hasNext()) {
        }
        if (chargeCurveView.v) {
        }
        if (chargeCurveView.w) {
        }
        if (chargeCurveView.y) {
        }
        if (chargeCurveView.x) {
        }
        return new ql(arrayList, fArr2, fArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e6 A[LOOP:1: B:31:0x00e4->B:32:0x00e6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ql b(ChargeCurveView chargeCurveView, Canvas canvas, ArrayList arrayList) {
        int i;
        int i2;
        int i3;
        int i4;
        float f;
        float f2;
        float f3;
        float f4;
        Double valueOf;
        Iterator it;
        float[] fArr;
        float[] fArr2;
        float f5;
        chargeCurveView.getClass();
        Paint paint = new Paint();
        Iterator it2 = arrayList.iterator();
        double d = 15.0d;
        while (it2.hasNext()) {
            double d2 = ((ChargeStatRecord) it2.next()).power;
            if (d2 > d) {
                d = d2;
            }
        }
        int i5 = 15;
        int i6 = 30;
        if (d > 200.0d) {
            i2 = 240;
        } else {
            if (d <= 150.0d) {
                if (d > 120.0d) {
                    i = 150;
                } else if (d > 100.0d) {
                    i2 = 120;
                } else if (d > 80.0d) {
                    i = 100;
                } else if (d > 60.0d) {
                    i = 80;
                } else if (d > 45.0d) {
                    i = 60;
                } else if (d > 30.0d) {
                    i2 = 45;
                } else {
                    i = d > 15.0d ? 30 : 15;
                }
                if (i <= 150) {
                    if (i > 80) {
                        i5 = 20;
                    } else if (i <= 60) {
                        i6 = i > 30 ? 10 : 5;
                    }
                    i6 = i5;
                }
                int i7 = i <= 100 ? d > 15.0d ? 5 : 1 : 10;
                float f6 = chargeCurveView.getChartStyles().b;
                float f7 = chargeCurveView.getChartStyles().b;
                float f8 = chargeCurveView.getChartStyles().b;
                float bottomPadding = chargeCurveView.getBottomPadding();
                double g = chargeCurveView.g(arrayList, f6, canvas, paint);
                float height = (float) ((((chargeCurveView.getHeight() - bottomPadding) - f8) * 1.0d) / i);
                float height2 = chargeCurveView.getHeight() - bottomPadding;
                for (i3 = 0; i3 < String.valueOf(i).length(); i3++) {
                }
                if (!chargeCurveView.z) {
                    chargeCurveView.f(canvas, f6, paint);
                } else if (i >= 0) {
                    int i8 = 0;
                    while (true) {
                        if (i8 % i7 == 0 || (i8 % 5 == 0 && i8 % i6 == 0)) {
                            chargeCurveView.getChartStyles().a(i8, i8 % i6 == 0, paint);
                            float f9 = f8 + ((int) ((i - i8) * height));
                            i4 = i8;
                            f = height2;
                            f2 = height;
                            f3 = f8;
                            canvas.drawLine(f6, f9, chargeCurveView.getWidth() - f7, f9, paint);
                        } else {
                            i4 = i8;
                            f = height2;
                            f2 = height;
                            f3 = f8;
                        }
                        if (i4 % 5 == 0 && i4 > 0 && i4 % i6 == 0) {
                            chargeCurveView.getChartStyles().d(paint);
                            f4 = f2;
                            canvas.drawText(dl1.d(i4, i < 100 ? "W" : ""), f6 - (chargeCurveView.getChartStyles().f293a * 4), (chargeCurveView.getChartStyles().c / 2.2f) + f3 + ((int) ((i - i4) * f4)), paint);
                        } else {
                            f4 = f2;
                        }
                        if (i4 == i) {
                            break;
                        }
                        i8 = i4 + 1;
                        height = f4;
                        f8 = f3;
                        height2 = f;
                    }
                    ChargeStatRecord chargeStatRecord = (ChargeStatRecord) ww.y2(arrayList);
                    valueOf = chargeStatRecord != null ? Double.valueOf(chargeStatRecord.power) : null;
                    double d3 = 0.0d;
                    if (valueOf != null || valueOf.doubleValue() < 0.0d) {
                        valueOf = Double.valueOf(0.0d);
                    }
                    Path path = new Path();
                    double d4 = f4;
                    float f10 = f;
                    path.moveTo(f6, f10 - ((float) (valueOf.doubleValue() * d4)));
                    ChargeStatRecord chargeStatRecord2 = (ChargeStatRecord) ww.y2(arrayList);
                    long j = chargeStatRecord2 != null ? chargeStatRecord2.time : 0L;
                    float[] fArr3 = new float[arrayList.size()];
                    float[] fArr4 = new float[arrayList.size()];
                    it = arrayList.iterator();
                    int i9 = 0;
                    boolean z = true;
                    while (it.hasNext()) {
                        int i10 = i9 + 1;
                        Iterator it3 = it;
                        double d5 = ((ChargeStatRecord) it.next()).power;
                        if (d5 < d3) {
                            d5 = d3;
                        }
                        float f11 = ((float) (((r0.time - j) / 60000.0f) * g)) + f6;
                        float f12 = (float) (f10 - (d5 * d4));
                        fArr3[i9] = f11;
                        fArr4[i9] = f12;
                        if (z) {
                            path.moveTo(f11, f12);
                            z = false;
                        }
                        path.lineTo(f11, f12);
                        i9 = i10;
                        it = it3;
                        d3 = 0.0d;
                    }
                    if (chargeCurveView.v) {
                        chargeCurveView.getChartStyles().getClass();
                        jv.b(paint);
                        canvas.drawPath(path, paint);
                    }
                    if (chargeCurveView.w) {
                        fArr = fArr3;
                        f5 = f6;
                        fArr2 = fArr4;
                        chargeCurveView.h(canvas, arrayList, f6, f10, (chargeCurveView.getHeight() - bottomPadding) - f3, j, g, paint);
                    } else {
                        fArr = fArr3;
                        fArr2 = fArr4;
                        f5 = f6;
                    }
                    if (chargeCurveView.y) {
                        chargeCurveView.e(canvas, arrayList, f5, f10, (chargeCurveView.getHeight() - bottomPadding) - f3, j, g, paint);
                    }
                    if (chargeCurveView.x) {
                        chargeCurveView.d(canvas, arrayList, f5, f10, (chargeCurveView.getHeight() - bottomPadding) - f3, j, g, paint);
                    }
                    return new ql(arrayList, fArr, fArr2);
                }
                f = height2;
                f4 = height;
                f3 = f8;
                ChargeStatRecord chargeStatRecord3 = (ChargeStatRecord) ww.y2(arrayList);
                if (chargeStatRecord3 != null) {
                }
                double d32 = 0.0d;
                if (valueOf != null) {
                }
                valueOf = Double.valueOf(0.0d);
                Path path2 = new Path();
                double d42 = f4;
                float f102 = f;
                path2.moveTo(f6, f102 - ((float) (valueOf.doubleValue() * d42)));
                ChargeStatRecord chargeStatRecord22 = (ChargeStatRecord) ww.y2(arrayList);
                long j2 = chargeStatRecord22 != null ? chargeStatRecord22.time : 0L;
                float[] fArr32 = new float[arrayList.size()];
                float[] fArr42 = new float[arrayList.size()];
                it = arrayList.iterator();
                int i92 = 0;
                boolean z2 = true;
                while (it.hasNext()) {
                }
                if (chargeCurveView.v) {
                }
                if (chargeCurveView.w) {
                }
                if (chargeCurveView.y) {
                }
                if (chargeCurveView.x) {
                }
                return new ql(arrayList, fArr, fArr2);
            }
            i2 = 210;
        }
        i = i2;
        if (i <= 150) {
        }
        if (i <= 100) {
        }
        float f62 = chargeCurveView.getChartStyles().b;
        float f72 = chargeCurveView.getChartStyles().b;
        float f82 = chargeCurveView.getChartStyles().b;
        float bottomPadding2 = chargeCurveView.getBottomPadding();
        double g2 = chargeCurveView.g(arrayList, f62, canvas, paint);
        float height3 = (float) ((((chargeCurveView.getHeight() - bottomPadding2) - f82) * 1.0d) / i);
        float height22 = chargeCurveView.getHeight() - bottomPadding2;
        while (i3 < String.valueOf(i).length()) {
        }
        if (!chargeCurveView.z) {
        }
        f = height22;
        f4 = height3;
        f3 = f82;
        ChargeStatRecord chargeStatRecord32 = (ChargeStatRecord) ww.y2(arrayList);
        if (chargeStatRecord32 != null) {
        }
        double d322 = 0.0d;
        if (valueOf != null) {
        }
        valueOf = Double.valueOf(0.0d);
        Path path22 = new Path();
        double d422 = f4;
        float f1022 = f;
        path22.moveTo(f62, f1022 - ((float) (valueOf.doubleValue() * d422)));
        ChargeStatRecord chargeStatRecord222 = (ChargeStatRecord) ww.y2(arrayList);
        long j22 = chargeStatRecord222 != null ? chargeStatRecord222.time : 0L;
        float[] fArr322 = new float[arrayList.size()];
        float[] fArr422 = new float[arrayList.size()];
        it = arrayList.iterator();
        int i922 = 0;
        boolean z22 = true;
        while (it.hasNext()) {
        }
        if (chargeCurveView.v) {
        }
        if (chargeCurveView.w) {
        }
        if (chargeCurveView.y) {
        }
        if (chargeCurveView.x) {
        }
        return new ql(arrayList, fArr, fArr2);
    }

    private final float getBottomPadding() {
        return ((Number) this.g.a()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final jv getChartStyles() {
        return (jv) this.f.a();
    }

    private final int getTouchSlop() {
        return ((Number) this.p.a()).intValue();
    }

    @Override // android.view.View
    public final void cancelLongPress() {
        if (this.r) {
            this.r = false;
            this.o.removeCallbacks(this.s);
        }
        this.q = -1.0f;
    }

    public final void d(Canvas canvas, ArrayList arrayList, float f, float f2, float f3, long j, double d, Paint paint) {
        if (arrayList.isEmpty()) {
            return;
        }
        float f4 = f3 / 101;
        ChargeStatRecord chargeStatRecord = (ChargeStatRecord) ww.w2(arrayList);
        ChargeStatRecord chargeStatRecord2 = (ChargeStatRecord) ww.D2(arrayList);
        float f5 = 60000.0f;
        float f6 = ((float) (((chargeStatRecord2.time - j) / 60000.0f) * d)) + f;
        Path path = new Path();
        path.moveTo(((float) (((chargeStatRecord.time - j) / 60000.0f) * d)) + f, f2 - (chargeStatRecord.capacity * f4));
        Integer[] numArr = {20, 40, 60, 80, 90};
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            ChargeStatRecord chargeStatRecord3 = (ChargeStatRecord) it.next();
            float f7 = ((float) (((chargeStatRecord3.time - j) / f5) * d)) + f;
            float f8 = f2 - (chargeStatRecord3.capacity * f4);
            path.lineTo(f7, f8);
            int i2 = chargeStatRecord3.capacity;
            if (i != i2) {
                if (sq.Z1(numArr, Integer.valueOf(i2))) {
                    arrayList2.add(new gr1(Float.valueOf(f7), Float.valueOf(f8), Integer.valueOf(i2)));
                }
                i = i2;
                f5 = 60000.0f;
            }
        }
        path.lineTo(f6, f2 - (chargeStatRecord2.capacity * f4));
        getChartStyles().getClass();
        paint.reset();
        paint.setColor(Color.parseColor("#8087d3ff"));
        paint.setAntiAlias(true);
        paint.setStrokeWidth(8.0f);
        paint.setStyle(Paint.Style.STROKE);
        paint.setPathEffect(null);
        canvas.drawPath(path, paint);
        paint.reset();
        paint.setAntiAlias(true);
        paint.setColor(Color.parseColor("#888888"));
        paint.setTextSize(getChartStyles().c);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTypeface(Typeface.create(Typeface.SANS_SERIF, 0));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            gr1 gr1Var = (gr1) it2.next();
            float floatValue = ((Number) gr1Var.c).floatValue();
            float floatValue2 = ((Number) gr1Var.d).floatValue();
            int intValue = ((Number) gr1Var.e).intValue();
            canvas.drawCircle(floatValue, floatValue2, 4.0f, paint);
            canvas.drawText(intValue + "%", floatValue, floatValue2, paint);
        }
    }

    public final void e(Canvas canvas, ArrayList arrayList, float f, float f2, float f3, long j, double d, Paint paint) {
        float f4 = this.C;
        float f5 = this.B;
        float f6 = f3 / (f4 - f5);
        Path path = new Path();
        Iterator it = arrayList.iterator();
        boolean z = true;
        while (it.hasNext()) {
            float f7 = ((ChargeStatRecord) it.next()).temperature;
            if (f7 > 0.0f) {
                float f8 = ((float) (((r9.time - j) / 60000.0f) * d)) + f;
                float E2 = f2 - ((xk1.E(f7, f5, f4) - f5) * f6);
                if (z) {
                    path.moveTo(f8, E2);
                    z = false;
                } else {
                    path.lineTo(f8, E2);
                }
            }
        }
        getChartStyles().getClass();
        paint.reset();
        paint.setColor(Color.parseColor("#80FF7E00"));
        paint.setAntiAlias(true);
        paint.setStrokeWidth(4.0f);
        paint.setStyle(Paint.Style.STROKE);
        paint.setPathEffect(null);
        canvas.drawPath(path, paint);
    }

    public final void f(Canvas canvas, float f, Paint paint) {
        int i = getChartStyles().f293a;
        float f2 = getChartStyles().c;
        float f3 = getChartStyles().b;
        float height = (getHeight() - f3) - getBottomPadding();
        float f4 = this.C;
        float f5 = this.B;
        float f6 = height / (f4 - f5);
        int i2 = (int) f5;
        int q0 = xk1.q0(i2, (int) f4, 5);
        if (i2 > q0) {
            return;
        }
        int i3 = i2;
        while (true) {
            float f7 = i3;
            float c = dl1.c(f4, f7, f6, f3);
            if (f7 > f5) {
                getChartStyles().d(paint);
                canvas.drawText(i3 + "℃", f - (i * 4), (f2 / 2.2f) + c, paint);
            }
            getChartStyles().a(i3 - i2, i3 % 10 == 0, paint);
            int i4 = i3;
            canvas.drawLine(f, c, getWidth() - f, c, paint);
            if (i4 == q0) {
                return;
            } else {
                i3 = i4 + 5;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final double g(ArrayList arrayList, float f, Canvas canvas, Paint paint) {
        kp1 kp1Var;
        kp1 kp1Var2;
        int i;
        float W = xk1.W(this, 1.0f) * 8.5f;
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTextSize(W);
        boolean z = false;
        paint.setTypeface(Typeface.create(Typeface.SANS_SERIF, 0));
        ChargeStatRecord chargeStatRecord = (ChargeStatRecord) ww.y2(arrayList);
        Long valueOf = chargeStatRecord != null ? Long.valueOf(chargeStatRecord.time) : null;
        ChargeStatRecord chargeStatRecord2 = (ChargeStatRecord) ww.E2(arrayList);
        double longValue = (valueOf == null || (chargeStatRecord2 != null ? Long.valueOf(chargeStatRecord2.time) : null) == null) ? 5.0d : (r2.longValue() - valueOf.longValue()) / 60000.0d;
        sn snVar = this.D;
        int[] iArr = (int[]) snVar.e;
        xk1.A(iArr, "<this>");
        if (iArr.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        int i2 = iArr[iArr.length - 1];
        if (longValue <= i2) {
            int[] iArr2 = (int[]) snVar.e;
            int length = iArr2.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    i2 = 0;
                    break;
                }
                int i4 = iArr2[i3];
                if (longValue <= i4) {
                    i2 = i4;
                    break;
                }
                i3++;
            }
        } else {
            do {
                i2 += 600;
            } while (i2 < longValue);
        }
        if (i2 == 0) {
            i2 = (int) longValue;
        }
        if (i2 == 5) {
            kp1Var = new kp1(i2, 10, 2, 2);
        } else {
            if (i2 == 15) {
                kp1Var2 = new kp1(i2, 15, 5, 5);
                double d = kp1Var2.f324a;
                i = kp1Var2.b;
                double d2 = d / i;
                double width = (((getWidth() - f) - f) * 1.0d) / d;
                if (i >= 0) {
                    int i5 = 0;
                    while (true) {
                        double d3 = i5 * d2;
                        float f2 = ((int) (d3 * width)) + f;
                        if (i5 % kp1Var2.d == 0) {
                            getChartStyles().c(paint);
                            ((mz) snVar.d).getClass();
                            canvas.drawText(mz.q(d3), f2, (getHeight() - getBottomPadding()) + W + (r8 * 2), paint);
                        }
                        getChartStyles().a(i5, i5 % kp1Var2.c == 0 ? true : z, paint);
                        int i6 = i5;
                        canvas.drawLine(f2, f, f2, getHeight() - getBottomPadding(), paint);
                        if (i6 == i) {
                            break;
                        }
                        i5 = i6 + 1;
                        z = false;
                    }
                }
                paint.reset();
                return width;
            }
            kp1Var = i2 != 30 ? i2 != 45 ? i2 != 60 ? i2 != 90 ? i2 != 120 ? new kp1(i2, 10, 2, 4) : new kp1(i2, 12, 3, 6) : new kp1(i2, 18, 3, 6) : new kp1(i2, 12, 2, 4) : new kp1(i2, 9, 2, 2) : new kp1(i2, 12, 2, 4);
        }
        kp1Var2 = kp1Var;
        double d4 = kp1Var2.f324a;
        i = kp1Var2.b;
        double d22 = d4 / i;
        double width2 = (((getWidth() - f) - f) * 1.0d) / d4;
        if (i >= 0) {
        }
        paint.reset();
        return width2;
    }

    public final int getColorAccent() {
        return getResources().getColor(R.color.colorAccent);
    }

    public final void h(Canvas canvas, ArrayList arrayList, float f, float f2, float f3, long j, double d, Paint paint) {
        float f4 = f3 / this.A;
        Path path = new Path();
        Iterator it = arrayList.iterator();
        boolean z = true;
        while (it.hasNext()) {
            double d2 = ((ChargeStatRecord) it.next()).voltage;
            if (d2 > 0.0d) {
                float f5 = ((float) (((r7.time - j) / 60000.0f) * d)) + f;
                double d3 = f2 - (d2 * f4);
                if (z) {
                    path.moveTo(f5, (float) d3);
                    z = false;
                } else {
                    path.lineTo(f5, (float) d3);
                }
            }
        }
        getChartStyles().getClass();
        paint.reset();
        paint.setColor(Color.parseColor("#80fc6bc5"));
        paint.setAntiAlias(true);
        paint.setStrokeWidth(4.0f);
        paint.setStyle(Paint.Style.STROKE);
        paint.setPathEffect(null);
        canvas.drawPath(path, paint);
    }

    public final void i() {
        this.m = false;
        this.i = -1.0f;
        this.l = false;
        j(this.e);
    }

    public final void j(int i) {
        if (getWidth() < 1 || getHeight() < 1) {
            return;
        }
        this.e = i;
        if (this.i >= 0.0f) {
            this.l = true;
            return;
        }
        Bitmap createBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        xk1.z(createBitmap, "createBitmap(width, heig… Bitmap.Config.ARGB_8888)");
        q30.K0(q30.b(za0.f763a), null, new av(this, i, createBitmap, null), 3);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        cancelLongPress();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        xk1.A(canvas, "originCanvas");
        super.onDraw(canvas);
        if (getHeight() < 0 || getWidth() < 0) {
            return;
        }
        Bitmap bitmap = this.t;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        }
        ql qlVar = this.h;
        if (qlVar == null || this.i < 0.0f || ((ArrayList) qlVar.d).isEmpty()) {
            return;
        }
        int length = ((float[]) qlVar.e).length;
        float f = Float.MAX_VALUE;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            float abs = Math.abs(((float[]) qlVar.e)[i2] - this.i);
            if (abs < f) {
                i = i2;
                f = abs;
            }
        }
        Object obj = ((ArrayList) qlVar.d).get(i);
        xk1.z(obj, "data.samples[index]");
        ChargeStatRecord chargeStatRecord = (ChargeStatRecord) obj;
        float f2 = ((float[]) qlVar.e)[i];
        float f3 = getChartStyles().b;
        int i3 = getChartStyles().f293a;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
        paint.setColor(Color.parseColor("#888888"));
        paint.setPathEffect(this.d);
        canvas.drawLine(f2, f3, f2, getHeight() - getBottomPadding(), paint);
        paint.setPathEffect(null);
        long j = chargeStatRecord.current;
        float f4 = j < 0 ? 0.0f : j / 1000.0f;
        double d = chargeStatRecord.power;
        if (d < 0.0d) {
            d = 0.0d;
        }
        int i4 = (int) ((chargeStatRecord.time - ((ChargeStatRecord) ww.w2((ArrayList) qlVar.d)).time) / 1000);
        String[] strArr = new String[6];
        strArr[0] = dl1.d(chargeStatRecord.capacity, "%");
        strArr[1] = dl1.m(new Object[]{Double.valueOf(d)}, 1, d >= 100.0d ? "%.0fW" : "%.1fW", "format(this, *args)");
        strArr[2] = dl1.m(new Object[]{Float.valueOf(f4)}, 1, "%.2fA", "format(this, *args)");
        strArr[3] = dl1.m(new Object[]{Double.valueOf(chargeStatRecord.voltage)}, 1, "%.2fV", "format(this, *args)");
        strArr[4] = dl1.m(new Object[]{Float.valueOf(chargeStatRecord.temperature)}, 1, "%.1f°C", "format(this, *args)");
        strArr[5] = am1.o2(dl1.m(new Object[]{Integer.valueOf(i4 / 60), Integer.valueOf(i4 % 60)}, 2, "%dm%02ds", "format(this, *args)"), 6, ' ');
        ym1 ym1Var = jv.f;
        Integer[] numArr = {Integer.valueOf(Color.parseColor("#87d3ff")), Integer.valueOf(ga1.h()), Integer.valueOf(ga1.h()), Integer.valueOf(Color.parseColor("#fc6bc5")), Integer.valueOf(Color.parseColor("#FF7E00")), Integer.valueOf(Color.parseColor("#888888"))};
        float f5 = getChartStyles().c;
        paint.setStyle(Paint.Style.FILL);
        paint.setTextSize(f5);
        paint.setTypeface(Typeface.create(Typeface.SANS_SERIF, 0));
        paint.setTextAlign(Paint.Align.LEFT);
        int i5 = 0;
        float f6 = 0.0f;
        for (int i6 = 6; i5 < i6; i6 = 6) {
            f6 = Math.max(f6, paint.measureText(strArr[i5]));
            i5++;
        }
        float f7 = 1.4f * f5;
        int i7 = i3 * 6;
        float f8 = i3;
        float max = Math.max(f6 + (i3 * 16), 48.0f * f8);
        float f9 = ((6 * f7) + (i3 * 12)) - (f7 - f5);
        float f10 = i3 * 8;
        float f11 = f2 + f10;
        if (f11 + max > getWidth()) {
            f11 = (f2 - f10) - max;
        }
        if (f11 < 0.0f) {
            f11 = 0.0f;
        }
        paint.setColor(Color.parseColor("#cc000000"));
        float f12 = f8 * 4.0f;
        canvas.drawRoundRect(new RectF(f11, f3, max + f11, f9 + f3), f12, f12, paint);
        for (int i8 = 0; i8 < 6; i8++) {
            paint.setColor(numArr[i8].intValue());
            canvas.drawText(strArr[i8], f11 + f10, (i8 * f7) + i7 + f3 + f5, paint);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0014, code lost:
    
        if (r0 != 3) goto L40;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xk1.A(motionEvent, "event");
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (this.n) {
                        return true;
                    }
                    if (this.i >= 0.0f) {
                        this.i = motionEvent.getX();
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                        invalidate();
                    } else if (this.r) {
                        this.q = motionEvent.getX();
                        if (Math.abs(motionEvent.getX() - this.j) > getTouchSlop() || Math.abs(motionEvent.getY() - this.k) > getTouchSlop()) {
                            cancelLongPress();
                        }
                    }
                }
            }
            cancelLongPress();
            if (!this.n && this.i >= 0.0f) {
                this.m = true;
            }
            this.n = false;
        } else {
            this.j = motionEvent.getX();
            this.k = motionEvent.getY();
            if (this.m) {
                this.n = true;
                this.m = false;
                this.i = -1.0f;
                if (this.l) {
                    this.l = false;
                    j(this.e);
                } else {
                    invalidate();
                }
            } else {
                this.n = false;
                this.q = motionEvent.getX();
                this.r = true;
                this.o.postDelayed(this.s, ViewConfiguration.getLongPressTimeout());
            }
        }
        return true;
    }
}
