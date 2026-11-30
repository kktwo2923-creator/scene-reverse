package com.omarea.ui.power;

import a.a11;
import a.am1;
import a.b91;
import a.bd1;
import a.d91;
import a.e91;
import a.f91;
import a.fq;
import a.fv;
import a.g91;
import a.ga1;
import a.j40;
import a.jv;
import a.l91;
import a.lx;
import a.mz;
import a.nv1;
import a.q01;
import a.q30;
import a.uw;
import a.wf1;
import a.ww;
import a.xk1;
import a.y61;
import a.ym1;
import a.za0;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import com.omarea.Scene;
import com.omarea.model.PowerStatRecord;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;

/* loaded from: classes.dex */
public final class PowerStatView extends View {
    public static final /* synthetic */ int w = 0;
    public final fv c;
    public final mz d;
    public int e;
    public boolean f;
    public final Paint g;
    public final Paint h;
    public final DashPathEffect i;
    public final int[] j;
    public final int[] k;
    public final int l;
    public final float m;
    public final float n;
    public final float o;
    public final int p;
    public final int q;
    public final int r;
    public final ym1 s;
    public Bitmap t;
    public final q01 u;
    public boolean v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PowerStatView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xk1.A(context, "context");
        xk1.A(attributeSet, "attrs");
        this.c = fv.g();
        this.d = new mz();
        this.f = true;
        this.g = new Paint();
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(2.0f);
        paint.setColor(-3355444);
        paint.setAlpha(128);
        this.h = paint;
        this.i = new DashPathEffect(new float[]{4.0f, 4.0f}, 2.0f);
        this.j = new int[]{10, 15, 30, 45, 60, 90, 120, 150, 180, 240, 300, 360, 420, 480, 540, 600, 660, 720, 960, 1200, 1440};
        this.k = new int[]{10, 6, 12, 9, 12, 9, 12, 10, 12, 12, 10, 12, 7, 8, 9, 10, 11, 12, 8, 12, 12};
        this.l = 20;
        this.m = 7.0f;
        this.n = 23.0f;
        this.o = 36.0f;
        int parseColor = Color.parseColor("#fdbb00");
        this.p = parseColor;
        this.q = Color.parseColor("#FF3A3A");
        this.r = Color.argb(0, Color.red(parseColor), Color.green(parseColor), Color.blue(parseColor));
        this.s = new ym1(new wf1(16, this));
        fq fqVar = Scene.e;
        this.u = new q01(nv1.u(), true, 4);
        this.v = true;
    }

    public static int a(float f, int i, int i2) {
        float E = xk1.E(f, 0.0f, 1.0f);
        return Color.argb(Color.alpha(i) + ((int) ((Color.alpha(i2) - Color.alpha(i)) * E)), Color.red(i) + ((int) ((Color.red(i2) - Color.red(i)) * E)), Color.green(i) + ((int) ((Color.green(i2) - Color.green(i)) * E)), Color.blue(i) + ((int) ((Color.blue(i2) - Color.blue(i)) * E)));
    }

    private final jv getChartStyles() {
        return (jv) this.s.a();
    }

    public final void b() {
        PowerStatView powerStatView;
        Long l;
        Long valueOf;
        int i;
        int i2;
        Canvas canvas;
        float f;
        float f2;
        float f3;
        char c;
        double d;
        Paint paint;
        float[] fArr;
        float f4;
        float f5;
        PowerStatRecord powerStatRecord;
        float f6;
        Canvas canvas2;
        g91 g91Var;
        bd1 bd1Var;
        float f7;
        PowerStatRecord powerStatRecord2;
        Paint paint2;
        float[] fArr2;
        long j;
        Canvas canvas3;
        Paint paint3;
        DashPathEffect dashPathEffect;
        Path path;
        Canvas canvas4;
        if (getHeight() < 0 || getWidth() < 0) {
            return;
        }
        this.t = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        Bitmap bitmap = this.t;
        xk1.x(bitmap);
        Canvas canvas5 = new Canvas(bitmap);
        int i3 = this.e;
        fv fvVar = this.c;
        fvVar.n();
        ArrayList arrayList = new ArrayList();
        try {
            Cursor rawQuery = ((SQLiteDatabase) fvVar.d).rawQuery("select time, capacity, screen_on, status, package from records where session = ?", new String[]{"" + i3});
            b91 b91Var = null;
            while (rawQuery.moveToNext()) {
                b91 b91Var2 = new b91(rawQuery);
                if (b91Var != null) {
                    if (Objects.equals(b91Var2.packageName, b91Var.packageName) && b91Var2.charging == b91Var.charging && b91Var2.capacity == b91Var.capacity && b91Var2.screenOn == b91Var.screenOn && b91Var2.startTime - b91Var.endTime < 10000) {
                        b91Var.endTime = b91Var2.endTime;
                    }
                    if (b91Var2.startTime - b91Var.endTime > 10000) {
                        b91Var2.fuzzy = true;
                    }
                    arrayList.add(b91Var);
                }
                b91Var = b91Var2;
            }
            if (b91Var != null) {
                arrayList.add(b91Var);
            }
            rawQuery.close();
        } catch (Exception unused) {
        }
        if (arrayList.size() > 0) {
            Paint paint4 = this.g;
            paint4.reset();
            paint4.setStrokeWidth(2.0f);
            int W = xk1.W(this, 1.0f);
            float f8 = W;
            float f9 = f8 * 24.0f;
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                Long valueOf2 = Long.valueOf(((PowerStatRecord) it.next()).startTime);
                while (it.hasNext()) {
                    Long valueOf3 = Long.valueOf(((PowerStatRecord) it.next()).startTime);
                    if (valueOf2.compareTo(valueOf3) > 0) {
                        valueOf2 = valueOf3;
                    }
                }
                l = valueOf2;
            } else {
                l = null;
            }
            Iterator it2 = arrayList.iterator();
            if (it2.hasNext()) {
                valueOf = Long.valueOf(((PowerStatRecord) it2.next()).endTime);
                while (it2.hasNext()) {
                    Long valueOf4 = Long.valueOf(((PowerStatRecord) it2.next()).endTime);
                    if (valueOf.compareTo(valueOf4) < 0) {
                        valueOf = valueOf4;
                    }
                }
            } else {
                valueOf = null;
            }
            double longValue = (l == null || valueOf == null) ? 30.0d : (valueOf.longValue() - l.longValue()) / 60000.0d;
            int[] iArr = this.j;
            xk1.A(iArr, "<this>");
            if (iArr.length == 0) {
                throw new NoSuchElementException("Array is empty.");
            }
            int i4 = iArr[iArr.length - 1];
            if (longValue <= i4) {
                int length = iArr.length;
                int i5 = 0;
                while (true) {
                    if (i5 >= length) {
                        i4 = (int) longValue;
                        break;
                    }
                    int i6 = iArr[i5];
                    if (longValue <= i6) {
                        i4 = i6;
                        break;
                    }
                    i5++;
                }
            } else {
                do {
                    i4 += 720;
                } while (i4 < longValue);
            }
            double d2 = i4;
            double width = (((getWidth() - f9) - f9) * 1.0d) / d2;
            Canvas canvas6 = canvas5;
            float height = (float) ((((getHeight() - f9) - f9) * 1.0d) / 101);
            float height2 = getHeight() - f9;
            float f10 = 8.5f * f8;
            int i7 = 0;
            paint4.setTypeface(Typeface.create(Typeface.SANS_SERIF, 0));
            paint4.setTextAlign(Paint.Align.CENTER);
            int length2 = iArr.length;
            while (true) {
                if (i7 >= length2) {
                    break;
                }
                if (i4 != iArr[i7]) {
                    i7++;
                } else if (i7 >= 0) {
                    int length3 = iArr.length;
                    int i8 = 0;
                    while (true) {
                        if (i8 >= length3) {
                            i8 = -1;
                            break;
                        } else if (i4 == iArr[i8]) {
                            break;
                        } else {
                            i8++;
                        }
                    }
                    powerStatView = this;
                    i = powerStatView.k[i8];
                }
            }
            powerStatView = this;
            i = 12;
            int i9 = i % 2;
            double d3 = d2 / i;
            if (i >= 0) {
                int i10 = 0;
                while (true) {
                    double d4 = i10 * d3;
                    float f11 = ((int) (d4 * width)) + f9;
                    if (i10 == 0 || i10 % 2 == i9) {
                        getChartStyles().c(paint4);
                        powerStatView.d.getClass();
                        canvas4 = canvas6;
                        canvas4.drawText(mz.q(d4), f11, (getHeight() - f9) + f10 + (W * 2), paint4);
                        getChartStyles().a(i10, true, paint4);
                    } else {
                        jv chartStyles = getChartStyles();
                        chartStyles.getClass();
                        paint4.setPathEffect(chartStyles.d);
                        paint4.setStrokeWidth(1.0f);
                        paint4.setColor(chartStyles.e);
                        canvas4 = canvas6;
                    }
                    int i11 = i9;
                    canvas = canvas4;
                    f = height2;
                    f2 = f9;
                    i2 = W;
                    canvas4.drawLine(f11, f9, f11, getHeight() - f9, paint4);
                    if (i10 == i) {
                        break;
                    }
                    i10++;
                    f9 = f2;
                    W = i2;
                    height2 = f;
                    canvas6 = canvas;
                    i9 = i11;
                }
            } else {
                i2 = W;
                canvas = canvas6;
                f = height2;
                f2 = f9;
            }
            paint4.setStrokeWidth(2.0f);
            DashPathEffect dashPathEffect2 = powerStatView.i;
            paint4.setPathEffect(dashPathEffect2);
            paint4.setTextAlign(Paint.Align.RIGHT);
            int i12 = 0;
            while (true) {
                if (i12 % 10 == 0) {
                    if (i12 <= 0 || i12 % 20 != 0) {
                        c = 3;
                    } else {
                        getChartStyles().d(paint4);
                        c = 3;
                        canvas.drawText(i12 + "%", f2 - (i2 * 3), (f10 / 2.2f) + ((int) ((101 - i12) * height)) + f2, paint4);
                    }
                    getChartStyles().a(i12, i12 % 20 == 0, paint4);
                    if (i12 == 0) {
                        paint4.setStrokeWidth(xk1.W(powerStatView, 1.2f));
                    }
                    float f12 = f2 + ((int) ((101 - i12) * height));
                    f3 = f10;
                    canvas.drawLine(f2, f12, getWidth() - f2, f12, paint4);
                } else {
                    f3 = f10;
                    c = 3;
                }
                if (i12 == 101) {
                    break;
                }
                i12++;
                f10 = f3;
            }
            paint4.reset();
            paint4.setColor(getColorAccent());
            if (l != null) {
                PowerStatRecord powerStatRecord3 = (PowerStatRecord) ww.w2(arrayList);
                PowerStatRecord powerStatRecord4 = (PowerStatRecord) ww.D2(arrayList);
                float longValue2 = ((float) (((powerStatRecord4.endTime - l.longValue()) / 60000.0f) * width)) + f2;
                bd1 bd1Var2 = new bd1();
                bd1Var2.c = ((float) (((powerStatRecord3.startTime - l.longValue()) / 60000.0f) * width)) + f2;
                float f13 = f - (powerStatRecord3.capacity * height);
                g91 g91Var2 = new g91(l, width, f2);
                long longValue3 = l.longValue();
                DashPathEffect dashPathEffect3 = dashPathEffect2;
                long j2 = powerStatRecord4.endTime;
                Long l2 = l;
                long j3 = j2 - longValue3;
                float f14 = ((float) ((j3 / 60000.0f) * width)) + f2;
                if (f14 - f2 < 4.0f) {
                    paint = paint4;
                    d = width;
                    f7 = longValue2;
                    powerStatRecord2 = powerStatRecord4;
                    f6 = f2;
                    canvas2 = canvas;
                    g91Var = g91Var2;
                    bd1Var = bd1Var2;
                } else {
                    int i13 = powerStatView.l;
                    d = width;
                    float[] fArr3 = new float[i13];
                    if (arrayList.isEmpty() || i13 <= 0 || j2 <= longValue3) {
                        paint = paint4;
                        fArr = fArr3;
                        f4 = f14;
                        f5 = longValue2;
                        powerStatRecord = powerStatRecord4;
                        f6 = f2;
                        canvas2 = canvas;
                    } else {
                        f5 = longValue2;
                        ArrayList arrayList2 = new ArrayList(arrayList.size());
                        Iterator it3 = arrayList.iterator();
                        while (it3.hasNext()) {
                            Iterator it4 = it3;
                            PowerStatRecord powerStatRecord5 = (PowerStatRecord) it3.next();
                            PowerStatRecord powerStatRecord6 = powerStatRecord4;
                            float f15 = f2;
                            long j4 = powerStatRecord5.startTime;
                            if (longValue3 > j2) {
                                throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j2 + " is less than minimum " + longValue3 + '.');
                            }
                            if (j4 < longValue3) {
                                j4 = longValue3;
                            } else if (j4 > j2) {
                                j4 = j2;
                            }
                            if (arrayList2.isEmpty()) {
                                arrayList2.add(new y61(Long.valueOf(j4), Integer.valueOf(powerStatRecord5.capacity)));
                                it3 = it4;
                                f2 = f15;
                                powerStatRecord4 = powerStatRecord6;
                            } else {
                                Canvas canvas7 = canvas;
                                float f16 = f14;
                                if (((Number) ((y61) ww.D2(arrayList2)).d).intValue() != powerStatRecord5.capacity) {
                                    if (j4 <= ((Number) ((y61) ww.D2(arrayList2)).c).longValue()) {
                                        arrayList2.set(xk1.m0(arrayList2), new y61(Long.valueOf(j4), Integer.valueOf(powerStatRecord5.capacity)));
                                    } else {
                                        arrayList2.add(new y61(Long.valueOf(j4), Integer.valueOf(powerStatRecord5.capacity)));
                                    }
                                }
                                it3 = it4;
                                f2 = f15;
                                powerStatRecord4 = powerStatRecord6;
                                canvas = canvas7;
                                f14 = f16;
                            }
                        }
                        f4 = f14;
                        powerStatRecord = powerStatRecord4;
                        f6 = f2;
                        canvas2 = canvas;
                        if (((Number) ((y61) ww.D2(arrayList2)).c).longValue() < j2) {
                            arrayList2.add(new y61(Long.valueOf(j2), Integer.valueOf(((PowerStatRecord) ww.D2(arrayList)).capacity)));
                        }
                        if (arrayList2.size() < 2) {
                            paint = paint4;
                            fArr = fArr3;
                        } else {
                            int size = arrayList2.size();
                            int i14 = size - 1;
                            float[] fArr4 = new float[i14];
                            int size2 = arrayList2.size() - 1;
                            int i15 = 0;
                            while (i15 < size2) {
                                int i16 = i15 + 1;
                                long longValue4 = ((Number) ((y61) arrayList2.get(i16)).c).longValue() - ((Number) ((y61) arrayList2.get(i15)).c).longValue();
                                if (longValue4 < 1) {
                                    paint2 = paint4;
                                    fArr2 = fArr3;
                                    j = 1;
                                } else {
                                    paint2 = paint4;
                                    fArr2 = fArr3;
                                    j = longValue4;
                                }
                                int i17 = size2;
                                int intValue = ((Number) ((y61) arrayList2.get(i15)).d).intValue() - ((Number) ((y61) arrayList2.get(i16)).d).intValue();
                                if (intValue < 0) {
                                    intValue = 0;
                                }
                                fArr4[i15] = (intValue * 3600000.0f) / j;
                                paint4 = paint2;
                                fArr3 = fArr2;
                                size2 = i17;
                                i15 = i16;
                            }
                            paint = paint4;
                            fArr = fArr3;
                            if (i14 > 1) {
                                if (i14 == 0) {
                                    throw new NoSuchElementException("Array is empty.");
                                }
                                int i18 = size - 2;
                                if (fArr4[i18] == 0.0f) {
                                    fArr4[i18] = fArr4[size - 3];
                                }
                            }
                            int i19 = i13 - 1;
                            if (i19 < 1) {
                                i19 = 1;
                            }
                            int i20 = 0;
                            while (i20 < i13) {
                                long j5 = j3;
                                long j6 = ((i20 * j3) / i19) + longValue3;
                                int i21 = size - 2;
                                int size3 = arrayList2.size() - 1;
                                int i22 = 0;
                                while (true) {
                                    if (i22 < size3) {
                                        int i23 = i22 + 1;
                                        if (j6 <= ((Number) ((y61) arrayList2.get(i23)).c).longValue()) {
                                            i21 = i22;
                                            break;
                                        }
                                        i22 = i23;
                                    }
                                }
                                fArr[i20] = fArr4[i21];
                                i20++;
                                j3 = j5;
                            }
                        }
                    }
                    int[] iArr2 = new int[i13];
                    for (int i24 = 0; i24 < i13; i24++) {
                        float f17 = fArr[i24];
                        if (f17 < 0.0f) {
                            f17 = 0.0f;
                        }
                        float f18 = powerStatView.m;
                        int i25 = powerStatView.r;
                        if (f17 > f18) {
                            float f19 = powerStatView.n;
                            int i26 = powerStatView.p;
                            if (f17 <= f19) {
                                i25 = a((f17 - f18) / (f19 - f18), i25, i26);
                            } else {
                                float f20 = powerStatView.o;
                                int i27 = powerStatView.q;
                                i25 = f17 < f20 ? a((f17 - f19) / (f20 - f19), i26, i27) : i27;
                            }
                        }
                        iArr2[i24] = i25;
                    }
                    paint.reset();
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setPathEffect(null);
                    paint.setStrokeWidth(xk1.W(powerStatView, 1.2f));
                    paint.setShader(new LinearGradient(f6, f, f4, f, iArr2, (float[]) null, Shader.TileMode.CLAMP));
                    g91Var = g91Var2;
                    bd1Var = bd1Var2;
                    f7 = f5;
                    powerStatRecord2 = powerStatRecord;
                    canvas2.drawLine(f6, f, f4, f, paint);
                    paint.setShader(null);
                }
                paint.reset();
                paint.setAntiAlias(true);
                float f21 = 8.0f;
                paint.setStrokeWidth(8.0f);
                paint.setStyle(Paint.Style.STROKE);
                paint.setColor(getColorAccent());
                Path path2 = new Path();
                PowerStatRecord powerStatRecord7 = powerStatRecord3;
                double d5 = d;
                PowerStatRecord powerStatRecord8 = powerStatRecord2;
                float f22 = f7;
                f91 f91Var = new f91(canvas2, bd1Var, f6, this, path2);
                Iterator it5 = arrayList.iterator();
                while (it5.hasNext()) {
                    PowerStatRecord powerStatRecord9 = (PowerStatRecord) it5.next();
                    float floatValue = ((Number) g91Var.i(Long.valueOf(powerStatRecord9.startTime))).floatValue();
                    float floatValue2 = ((Number) g91Var.i(Long.valueOf(powerStatRecord9.endTime))).floatValue();
                    float f23 = f - (powerStatRecord9.capacity * height);
                    path2.lineTo(floatValue, (!powerStatView.f && powerStatRecord9.screenOn && powerStatRecord7.screenOn) ? f13 : f23);
                    if (floatValue - bd1Var.c > f21) {
                        Path path3 = path2;
                        Paint paint5 = paint;
                        if (powerStatRecord9.startTime - powerStatRecord7.endTime > 10000) {
                            paint3 = paint5;
                            dashPathEffect = dashPathEffect3;
                            paint3.setPathEffect(dashPathEffect);
                            f91Var.i(Float.valueOf(floatValue));
                            paint3.setPathEffect(null);
                            bd1Var.c = floatValue;
                        } else {
                            paint3 = paint5;
                            dashPathEffect = dashPathEffect3;
                        }
                        path = path3;
                    } else {
                        paint3 = paint;
                        dashPathEffect = dashPathEffect3;
                        path = path2;
                    }
                    path.lineTo(floatValue2, f23);
                    f91Var.i(Float.valueOf(floatValue2));
                    bd1Var.c = ((Number) g91Var.i(Long.valueOf(powerStatRecord9.endTime))).floatValue();
                    if (powerStatRecord9.screenOn) {
                        ym1 ym1Var = jv.f;
                        paint3.setColor(ga1.h());
                    } else {
                        paint3.setColor(Color.parseColor("#80808080"));
                    }
                    powerStatRecord7 = powerStatRecord9;
                    path2 = path;
                    f13 = f23;
                    dashPathEffect3 = dashPathEffect;
                    f21 = 8.0f;
                    paint = paint3;
                }
                paint.setPathEffect(null);
                path2.lineTo(f22, f - (powerStatRecord8.capacity * height));
                f91Var.i(Float.valueOf(f22));
                if (powerStatView.v) {
                    HashMap hashMap = new HashMap();
                    HashMap hashMap2 = new HashMap();
                    Iterator it6 = arrayList.iterator();
                    while (it6.hasNext()) {
                        PowerStatRecord powerStatRecord10 = (PowerStatRecord) it6.next();
                        if (powerStatRecord10.endTime - powerStatRecord10.startTime > 3000) {
                            float longValue5 = (float) (((r6 - l2.longValue()) / 60000.0f) * d5);
                            float f24 = 32;
                            float longValue6 = (float) (((powerStatRecord10.endTime - l2.longValue()) / 60000.0f) * d5);
                            int i28 = (int) ((longValue5 - (longValue5 % f24)) + f6);
                            int q0 = xk1.q0(i28, (int) ((longValue6 - (longValue6 % f24)) + f6), 32);
                            if (i28 <= q0) {
                                while (true) {
                                    float f25 = i28;
                                    ArrayList arrayList3 = (ArrayList) hashMap2.get(Float.valueOf(f25));
                                    if (arrayList3 == null) {
                                        arrayList3 = new ArrayList();
                                    }
                                    if (!arrayList3.contains(powerStatRecord10.packageName)) {
                                        arrayList3.add(powerStatRecord10.packageName);
                                    }
                                    String str = powerStatRecord10.packageName;
                                    xk1.z(str, "sample.packageName");
                                    Long l3 = (Long) hashMap.get(powerStatRecord10.packageName);
                                    if (l3 == null) {
                                        l3 = 0L;
                                    }
                                    hashMap.put(str, Long.valueOf((l3.longValue() + powerStatRecord10.endTime) - powerStatRecord10.startTime));
                                    hashMap2.put(Float.valueOf(f25), arrayList3);
                                    if (i28 != q0) {
                                        i28 += 32;
                                    }
                                }
                            }
                        }
                    }
                    for (Map.Entry entry : hashMap2.entrySet()) {
                        float f26 = f - 35.0f;
                        List list = (List) entry.getValue();
                        if (list.size() > 1) {
                            uw.q2(list, new l91(4, hashMap));
                        }
                        Iterator it7 = ((ArrayList) entry.getValue()).iterator();
                        while (it7.hasNext()) {
                            String str2 = (String) it7.next();
                            xk1.z(str2, "app");
                            if (str2.length() <= 0 || xk1.g(str2, "standby") || xk1.g(str2, "android")) {
                                canvas3 = canvas2;
                            } else {
                                Bitmap a2 = powerStatView.u.a2((String) ww.w2(am1.w2(str2, new String[]{":"}, 0, 6)));
                                if (a2 != null) {
                                    float floatValue3 = ((Number) entry.getKey()).floatValue();
                                    RectF rectF = new RectF(floatValue3, f26, a2.getWidth() + floatValue3, a2.getHeight() + f26);
                                    Paint paint6 = powerStatView.h;
                                    canvas3 = canvas2;
                                    canvas3.drawBitmap(a2, floatValue3, f26, paint6);
                                    canvas3.drawRoundRect(rectF, 8.0f, 8.0f, paint6);
                                    f26 -= 34;
                                } else {
                                    canvas3 = canvas2;
                                }
                            }
                            canvas2 = canvas3;
                        }
                    }
                }
            }
        } else {
            powerStatView = this;
        }
        j40 j40Var = za0.f763a;
        q30.K0(q30.b(a11.f10a), null, new e91(powerStatView, null), 3);
    }

    public final int getColorAccent() {
        return getResources().getColor(R.color.colorAccent);
    }

    public final boolean getLadder() {
        return this.f;
    }

    public final int getSessionId() {
        return this.e;
    }

    public final boolean getShowIcons() {
        return this.v;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        xk1.A(canvas, "originCanvas");
        super.onDraw(canvas);
        Bitmap bitmap = this.t;
        if (bitmap == null) {
            q30.K0(q30.b(za0.f763a), null, new d91(this, null), 3);
        } else {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
            this.t = null;
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            this.t = null;
            invalidate();
        }
    }

    public final void setLadder(boolean z) {
        if (this.f != z) {
            this.f = z;
            this.t = null;
            invalidate();
        }
    }

    public final void setSessionId(int i) {
        if (this.e != i) {
            this.e = i;
            this.t = null;
            post(new lx(23, this));
        }
    }

    public final void setShowIcons(boolean z) {
        this.v = z;
    }
}
