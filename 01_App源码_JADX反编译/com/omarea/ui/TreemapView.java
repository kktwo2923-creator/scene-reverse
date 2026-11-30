package com.omarea.ui;

import a.ar1;
import a.br1;
import a.dl1;
import a.dr1;
import a.fr1;
import a.lx;
import a.q30;
import a.sq;
import a.vz;
import a.wr0;
import a.ww;
import a.xk1;
import a.za0;
import a.zq1;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class TreemapView extends View {
    public static final /* synthetic */ int N = 0;
    public wr0 A;
    public wr0 B;
    public wr0 C;
    public boolean D;
    public final HashMap E;
    public final HashSet F;
    public final HashSet G;
    public float H;
    public float I;
    public br1 J;
    public boolean K;
    public final Handler L;
    public final lx M;
    public int c;
    public int d;
    public br1 e;
    public final ArrayList f;
    public final ArrayList g;
    public boolean h;
    public int i;
    public final Paint j;
    public final Paint k;
    public final TextPaint l;
    public final Paint m;
    public final int[] n;
    public final int[] o;
    public final int p;
    public final int q;
    public float r;
    public float s;
    public float t;
    public float u;
    public float v;
    public float w;
    public float x;
    public wr0 y;
    public wr0 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TreemapView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xk1.A(context, "context");
        xk1.A(attributeSet, "attrs");
        this.f = new ArrayList();
        this.g = new ArrayList();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.j = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setColor(872415231);
        this.k = paint2;
        TextPaint textPaint = new TextPaint();
        textPaint.setAntiAlias(true);
        textPaint.setColor(-1);
        textPaint.setTextAlign(Paint.Align.LEFT);
        this.l = textPaint;
        Paint paint3 = new Paint();
        paint3.setAntiAlias(true);
        paint3.setStyle(style);
        paint3.setColor(1929379840);
        this.m = paint3;
        this.n = new int[]{227, 242, 253};
        this.o = new int[]{21, 101, 192};
        this.p = -14796193;
        this.q = -1;
        this.r = 2.0f;
        this.D = true;
        this.E = new HashMap();
        this.F = new HashSet();
        this.G = new HashSet();
        this.L = new Handler(Looper.getMainLooper());
        this.M = new lx(19, this);
    }

    public static double d(ArrayList arrayList, double d) {
        double d2 = Double.MAX_VALUE;
        if (!arrayList.isEmpty()) {
            double d3 = 0.0d;
            if (d > 0.0d) {
                Iterator it = arrayList.iterator();
                double d4 = 0.0d;
                while (it.hasNext()) {
                    double doubleValue = ((Number) it.next()).doubleValue();
                    d4 += doubleValue;
                    if (doubleValue > d3) {
                        d3 = doubleValue;
                    }
                    if (doubleValue < d2) {
                        d2 = doubleValue;
                    }
                }
                double d5 = d * d;
                double d6 = d4 * d4;
                return Math.max((d3 * d5) / d6, d6 / (d5 * d2));
            }
        }
        return Double.MAX_VALUE;
    }

    public final br1 a() {
        ArrayList arrayList = this.f;
        return arrayList.isEmpty() ? this.e : (br1) ww.D2(arrayList);
    }

    public final void b(br1 br1Var) {
        if (!br1Var.d || br1Var.c != null || this.B == null || this.h) {
            return;
        }
        c(br1Var, this.i, false);
    }

    public final void c(br1 br1Var, int i, boolean z) {
        wr0 wr0Var = this.B;
        if (wr0Var == null) {
            return;
        }
        this.h = true;
        invalidate();
        q30.K0(q30.b(za0.b), null, new fr1(wr0Var, br1Var, this, i, z, null), 3);
    }

    public final String getCurrentPath() {
        br1 br1Var = this.e;
        if (br1Var == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder(br1Var.f56a);
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            br1 br1Var2 = (br1) it.next();
            sb.append("/");
            sb.append(br1Var2.f56a);
        }
        String sb2 = sb.toString();
        xk1.z(sb2, "sb.toString()");
        return sb2;
    }

    public final wr0 getDataLoader() {
        return this.B;
    }

    public final wr0 getIconLoader() {
        return this.C;
    }

    public final boolean getIconsEnabled() {
        return this.D;
    }

    public final wr0 getOnNodeClick() {
        return this.y;
    }

    public final wr0 getOnNodeLongClick() {
        return this.z;
    }

    public final wr0 getOnPathChange() {
        return this.A;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0489  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        int i;
        double d;
        int i2;
        TreemapView treemapView;
        ArrayList arrayList;
        long j;
        float E;
        TreemapView treemapView2;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i3;
        long j2;
        ArrayList arrayList4;
        TextPaint textPaint;
        Iterator it;
        br1 br1Var;
        float f;
        Canvas canvas2;
        wr0 wr0Var;
        ArrayList arrayList5;
        int i4;
        float f2;
        float f3;
        String str;
        int i5;
        float f4;
        RectF rectF;
        TextPaint textPaint2;
        float f5;
        float f6;
        String str2;
        ArrayList arrayList6;
        boolean z;
        xk1.A(canvas, "canvas");
        super.onDraw(canvas);
        br1 a2 = a();
        if (a2 == null) {
            return;
        }
        if (this.d <= 0 || this.c <= 0) {
            return;
        }
        ArrayList arrayList7 = new ArrayList();
        long j3 = a2.b;
        if (j3 > 0) {
            arrayList7.add(new br1("（自身占用）", j3, false, null, 28));
        }
        ArrayList arrayList8 = a2.c;
        if (arrayList8 != null) {
            arrayList7.addAll(arrayList8);
        }
        ArrayList arrayList9 = this.g;
        arrayList9.clear();
        RectF rectF2 = new RectF(0.0f, 0.0f, this.d, this.c);
        ArrayList arrayList10 = new ArrayList();
        Iterator it2 = arrayList7.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((br1) next).a() > 0) {
                arrayList10.add(next);
            }
        }
        List L2 = ww.L2(arrayList10, new vz(10));
        boolean isEmpty = L2.isEmpty();
        int i6 = this.p;
        int i7 = this.q;
        if (isEmpty) {
            treemapView = this;
            arrayList = arrayList9;
            i = i6;
            i2 = i7;
        } else {
            long a3 = ((br1) L2.get(0)).a();
            ArrayList arrayList11 = new ArrayList(L2.size());
            float f7 = rectF2.left;
            float f8 = rectF2.top;
            float width = rectF2.width();
            float height = rectF2.height();
            Iterator it3 = L2.iterator();
            i = i6;
            long j4 = 0;
            while (it3.hasNext()) {
                j4 = ((br1) it3.next()).a() + j4;
            }
            ArrayList arrayList12 = arrayList11;
            double d2 = (width * height) / j4;
            ArrayList arrayList13 = new ArrayList(sq.Y1(L2, 10));
            Iterator it4 = L2.iterator();
            while (it4.hasNext()) {
                arrayList13.add(Double.valueOf(((br1) it4.next()).a() * d2));
            }
            ArrayList arrayList14 = new ArrayList();
            float f9 = f8;
            int i8 = 0;
            while (true) {
                d = 0.0d;
                if (i8 >= L2.size()) {
                    break;
                }
                double min = Math.min(width, height);
                double doubleValue = ((Number) arrayList13.get(i8)).doubleValue();
                if (arrayList14.isEmpty()) {
                    arrayList2 = arrayList9;
                    arrayList3 = arrayList13;
                    i3 = i7;
                } else {
                    double d3 = d(arrayList14, min);
                    arrayList3 = arrayList13;
                    Double valueOf = Double.valueOf(doubleValue);
                    i3 = i7;
                    ArrayList arrayList15 = new ArrayList(arrayList14.size() + 1);
                    arrayList15.addAll(arrayList14);
                    arrayList15.add(valueOf);
                    if (d3 >= d(arrayList15, min)) {
                        arrayList2 = arrayList9;
                    } else {
                        Iterator it5 = arrayList14.iterator();
                        while (it5.hasNext()) {
                            d = ((Number) it5.next()).doubleValue() + d;
                        }
                        if (width >= height) {
                            float f10 = (float) (d / height);
                            Iterator it6 = arrayList14.iterator();
                            float f11 = f9;
                            while (it6.hasNext()) {
                                float doubleValue2 = ((float) (((Double) it6.next()).doubleValue() / f10)) + f11;
                                arrayList12.add(new RectF(f7, f11, f7 + f10, doubleValue2));
                                arrayList9 = arrayList9;
                                f11 = doubleValue2;
                            }
                            arrayList2 = arrayList9;
                            arrayList4 = arrayList12;
                            f7 += f10;
                            width -= f10;
                            j2 = a3;
                        } else {
                            arrayList2 = arrayList9;
                            arrayList4 = arrayList12;
                            float f12 = (float) (d / width);
                            Iterator it7 = arrayList14.iterator();
                            float f13 = f7;
                            while (it7.hasNext()) {
                                float doubleValue3 = ((float) (((Double) it7.next()).doubleValue() / f12)) + f13;
                                arrayList4.add(new RectF(f13, f9, doubleValue3, f9 + f12));
                                f13 = doubleValue3;
                                a3 = a3;
                            }
                            j2 = a3;
                            f9 += f12;
                            height -= f12;
                        }
                        arrayList14.clear();
                        arrayList12 = arrayList4;
                        arrayList13 = arrayList3;
                        arrayList9 = arrayList2;
                        i7 = i3;
                        a3 = j2;
                    }
                }
                j2 = a3;
                arrayList4 = arrayList12;
                arrayList14.add(Double.valueOf(doubleValue));
                i8++;
                arrayList12 = arrayList4;
                arrayList13 = arrayList3;
                arrayList9 = arrayList2;
                i7 = i3;
                a3 = j2;
            }
            ArrayList arrayList16 = arrayList9;
            i2 = i7;
            long j5 = a3;
            ArrayList arrayList17 = arrayList12;
            if (!arrayList14.isEmpty()) {
                Iterator it8 = arrayList14.iterator();
                while (it8.hasNext()) {
                    d = ((Number) it8.next()).doubleValue() + d;
                }
                if (width >= height) {
                    float f14 = (float) (d / height);
                    Iterator it9 = arrayList14.iterator();
                    while (it9.hasNext()) {
                        float doubleValue4 = ((float) (((Double) it9.next()).doubleValue() / f14)) + f9;
                        arrayList17.add(new RectF(f7, f9, f7 + f14, doubleValue4));
                        f9 = doubleValue4;
                    }
                } else {
                    float f15 = (float) (d / width);
                    Iterator it10 = arrayList14.iterator();
                    while (it10.hasNext()) {
                        float doubleValue5 = ((float) (((Double) it10.next()).doubleValue() / f15)) + f7;
                        arrayList17.add(new RectF(f7, f9, doubleValue5, f9 + f15));
                        f7 = doubleValue5;
                    }
                }
            }
            int size = L2.size();
            int i9 = 0;
            while (i9 < size) {
                br1 br1Var2 = (br1) L2.get(i9);
                Object obj = arrayList17.get(i9);
                xk1.z(obj, "rects[i]");
                RectF rectF3 = (RectF) obj;
                long a4 = ((br1) L2.get(i9)).a();
                if (j5 <= 0) {
                    E = 0.0f;
                    treemapView2 = this;
                    j = j5;
                } else {
                    j = j5;
                    E = xk1.E((float) Math.sqrt(a4 / j), 0.0f, 1.0f);
                    treemapView2 = this;
                }
                int[] iArr = treemapView2.n;
                int i10 = iArr[0];
                int i11 = size;
                int[] iArr2 = treemapView2.o;
                ArrayList arrayList18 = arrayList17;
                arrayList16.add(new ar1(br1Var2, rectF3, Color.rgb((int) (((iArr2[0] - i10) * E) + i10), (int) (((iArr2[1] - r9) * E) + iArr[1]), (int) (((iArr2[2] - r8) * E) + iArr[2])), ((j5 > 0L ? 1 : (j5 == 0L ? 0 : -1)) <= 0 ? 0.0f : xk1.E((float) Math.sqrt(((double) ((br1) L2.get(i9)).a()) / ((double) j)), 0.0f, 1.0f)) > 0.45f ? i2 : i));
                i9++;
                j5 = j;
                size = i11;
                arrayList17 = arrayList18;
            }
            treemapView = this;
            arrayList = arrayList16;
        }
        Iterator it11 = arrayList.iterator();
        while (true) {
            boolean hasNext = it11.hasNext();
            textPaint = treemapView.l;
            if (!hasNext) {
                break;
            }
            ar1 ar1Var = (ar1) it11.next();
            xk1.z(ar1Var, "p");
            RectF rectF4 = ar1Var.b;
            float f16 = rectF4.left;
            float f17 = treemapView.r;
            float f18 = f16 + f17;
            float f19 = rectF4.top + f17;
            float f20 = rectF4.right - f17;
            float f21 = rectF4.bottom - f17;
            Paint paint = treemapView.j;
            paint.setColor(ar1Var.c);
            canvas.drawRect(f18, f19, f20, f21, paint);
            boolean z2 = treemapView.D && rectF4.width() >= treemapView.u && rectF4.height() >= treemapView.u;
            HashMap hashMap = treemapView.E;
            br1 br1Var3 = ar1Var.f28a;
            zq1 zq1Var = (zq1) hashMap.get(br1Var3);
            if (zq1Var == null || !z2) {
                it = it11;
                br1Var = br1Var3;
                f = 0.0f;
                canvas2 = canvas;
                if (z2 && (wr0Var = treemapView.C) != null && !hashMap.containsKey(br1Var) && !treemapView.F.contains(br1Var)) {
                    HashSet hashSet = treemapView.G;
                    if (!hashSet.contains(br1Var)) {
                        hashSet.add(br1Var);
                        arrayList5 = null;
                        q30.K0(q30.b(za0.b), null, new dr1(wr0Var, br1Var, treemapView, null), 3);
                        i4 = ar1Var.d;
                        ArrayList arrayList19 = arrayList5;
                        canvas.drawRect(f18, f19, f20, f21, treemapView.k);
                        float width2 = rectF4.width();
                        float f22 = treemapView.r;
                        float f23 = 2;
                        float f24 = treemapView.s;
                        f2 = (width2 - (f22 * f23)) - (f23 * f24);
                        float f25 = ((rectF4.bottom - f22) - f24) - f19;
                        f3 = treemapView.x;
                        if (f2 < f3 && f25 >= f3) {
                            long a5 = br1Var.a();
                            if (a5 >= 1073741824) {
                                str = dl1.m(new Object[]{Double.valueOf(a5 / 1.073741824E9d)}, 1, "%.2f GB", "format(format, *args)");
                            } else if (a5 >= 1048576) {
                                str = dl1.m(new Object[]{Double.valueOf(a5 / 1048576.0d)}, 1, "%.2f MB", "format(format, *args)");
                            } else if (a5 >= 1024) {
                                str = dl1.m(new Object[]{Double.valueOf(a5 / 1024.0d)}, 1, "%.2f KB", "format(format, *args)");
                            } else {
                                str = a5 + " B";
                            }
                            int i12 = 4;
                            float[] fArr = {1.0f, 0.85f, 0.72f, 0.5f};
                            float f26 = f;
                            float f27 = f26;
                            int i13 = 0;
                            while (true) {
                                if (i13 >= i12) {
                                    i5 = i4;
                                    f4 = f19;
                                    rectF = rectF4;
                                    textPaint2 = textPaint;
                                    break;
                                }
                                float f28 = treemapView.w * fArr[i13];
                                textPaint.setTextSize(f28);
                                float f29 = 1.15f * f28;
                                float[] fArr2 = fArr;
                                int i14 = (int) (f25 / f29);
                                f4 = f19;
                                if (i14 >= 1 && f2 >= 1.5f * f28) {
                                    ArrayList arrayList20 = new ArrayList();
                                    int i15 = 0;
                                    while (true) {
                                        String str3 = br1Var.f56a;
                                        if (i15 >= str3.length()) {
                                            f5 = f25;
                                            f6 = f28;
                                            i5 = i4;
                                            str2 = str3;
                                            arrayList6 = arrayList20;
                                            rectF = rectF4;
                                            textPaint2 = textPaint;
                                            z = true;
                                            break;
                                        }
                                        f5 = f25;
                                        i5 = i4;
                                        int i16 = i15;
                                        ArrayList arrayList21 = arrayList20;
                                        z = true;
                                        rectF = rectF4;
                                        f6 = f28;
                                        textPaint2 = textPaint;
                                        int breakText = textPaint.breakText(str3, i15, str3.length(), true, f2, null);
                                        if (breakText <= 0) {
                                            str2 = str3;
                                            arrayList6 = arrayList21;
                                            break;
                                        }
                                        i15 = i16 + breakText;
                                        String substring = str3.substring(i16, i15);
                                        xk1.z(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                                        arrayList21.add(substring);
                                        i4 = i5;
                                        textPaint = textPaint2;
                                        arrayList20 = arrayList21;
                                        f28 = f6;
                                        f25 = f5;
                                        rectF4 = rectF;
                                    }
                                    if (arrayList6.isEmpty()) {
                                        arrayList6.add(str2);
                                    }
                                    boolean z3 = (arrayList6.size() >= i14 || !((textPaint2.measureText(str) > f2 ? 1 : (textPaint2.measureText(str) == f2 ? 0 : -1)) <= 0 ? z : false)) ? false : z;
                                    ArrayList arrayList22 = new ArrayList();
                                    int i17 = 0;
                                    int i18 = 0;
                                    for (int size2 = z3 ? arrayList6.size() : Math.min(arrayList6.size(), i14); i17 < size2; size2 = size2) {
                                        Object obj2 = arrayList6.get(i17);
                                        xk1.z(obj2, "wrapped[i]");
                                        String str4 = (String) obj2;
                                        i18 += str4.length();
                                        arrayList22.add(str4);
                                        i17++;
                                    }
                                    if (i18 < str2.length()) {
                                        int m0 = xk1.m0(arrayList22);
                                        String substring2 = str2.substring(i18);
                                        xk1.z(substring2, "this as java.lang.String).substring(startIndex)");
                                        arrayList22.set(m0, TextUtils.ellipsize(substring2, textPaint2, f2, TextUtils.TruncateAt.END).toString());
                                    }
                                    if (z3) {
                                        arrayList22.add(str);
                                    }
                                    if (i18 >= str2.length() && z3) {
                                        arrayList19 = arrayList22;
                                        f27 = f29;
                                        f26 = f6;
                                        break;
                                    } else {
                                        arrayList19 = arrayList22;
                                        f27 = f29;
                                        f26 = f6;
                                    }
                                } else {
                                    f5 = f25;
                                    i5 = i4;
                                    rectF = rectF4;
                                    textPaint2 = textPaint;
                                }
                                i13++;
                                i4 = i5;
                                textPaint = textPaint2;
                                fArr = fArr2;
                                f19 = f4;
                                f25 = f5;
                                rectF4 = rectF;
                                i12 = 4;
                            }
                            if (arrayList19 != null) {
                                textPaint2.setTextSize(f26);
                                textPaint2.setColor(i5);
                                float f30 = f4 + treemapView.s + f26;
                                Iterator it12 = arrayList19.iterator();
                                while (it12.hasNext()) {
                                    canvas2.drawText((String) it12.next(), rectF.left + treemapView.r + treemapView.s, f30, textPaint2);
                                    f30 += f27;
                                }
                            }
                        }
                        it11 = it;
                    }
                }
            } else {
                boolean z4 = zq1Var.b;
                Drawable drawable = zq1Var.f776a;
                if (z4) {
                    canvas.save();
                    canvas.clipRect(f18, f19, f20, f21);
                    int intrinsicWidth = drawable.getIntrinsicWidth();
                    int intrinsicHeight = drawable.getIntrinsicHeight();
                    if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
                        it = it11;
                    } else {
                        float f31 = f20 - f18;
                        float f32 = f21 - f19;
                        float f33 = intrinsicWidth;
                        float f34 = intrinsicHeight;
                        float max = Math.max(f31 / f33, f32 / f34);
                        float f35 = f33 * max;
                        float f36 = f34 * max;
                        float f37 = 2;
                        float f38 = ((f31 - f35) / f37) + f18;
                        float f39 = ((f32 - f36) / f37) + f19;
                        it = it11;
                        drawable.setBounds((int) f38, (int) f39, (int) (f38 + f35), (int) (f39 + f36));
                        drawable.draw(canvas);
                    }
                    br1Var = br1Var3;
                    canvas.drawRect(f18, f19, f20, f21, treemapView.m);
                    canvas.restore();
                    canvas2 = canvas;
                    i4 = i2;
                    arrayList5 = null;
                    f = 0.0f;
                    ArrayList arrayList192 = arrayList5;
                    canvas.drawRect(f18, f19, f20, f21, treemapView.k);
                    float width22 = rectF4.width();
                    float f222 = treemapView.r;
                    float f232 = 2;
                    float f242 = treemapView.s;
                    f2 = (width22 - (f222 * f232)) - (f232 * f242);
                    float f252 = ((rectF4.bottom - f222) - f242) - f19;
                    f3 = treemapView.x;
                    if (f2 < f3) {
                    }
                    it11 = it;
                } else {
                    it = it11;
                    br1Var = br1Var3;
                    canvas2 = canvas;
                    float min2 = Math.min(Math.min(f20 - f18, f21 - f19) * 0.4f, treemapView.v);
                    f = 0.0f;
                    if (min2 > 0.0f) {
                        float f40 = treemapView.s;
                        float f41 = f20 - f40;
                        float f42 = f21 - f40;
                        drawable.setBounds((int) (f41 - min2), (int) (f42 - min2), (int) f41, (int) f42);
                        drawable.draw(canvas2);
                    }
                }
            }
            arrayList5 = null;
            i4 = ar1Var.d;
            ArrayList arrayList1922 = arrayList5;
            canvas.drawRect(f18, f19, f20, f21, treemapView.k);
            float width222 = rectF4.width();
            float f2222 = treemapView.r;
            float f2322 = 2;
            float f2422 = treemapView.s;
            f2 = (width222 - (f2222 * f2322)) - (f2322 * f2422);
            float f2522 = ((rectF4.bottom - f2222) - f2422) - f19;
            f3 = treemapView.x;
            if (f2 < f3) {
            }
            it11 = it;
        }
        if (treemapView.h) {
            canvas.drawColor(-1711276033);
            textPaint.setTextAlign(Paint.Align.CENTER);
            textPaint.setTextSize(treemapView.w);
            textPaint.setColor(i);
            canvas.drawText("加载中…", treemapView.d / 2.0f, treemapView.c / 2.0f, textPaint);
            textPaint.setTextAlign(Paint.Align.LEFT);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.d = i;
        this.c = i2;
        this.r = xk1.W(this, 1.0f);
        this.s = xk1.W(this, 6.0f);
        this.t = xk1.W(this, 8.0f);
        this.u = xk1.W(this, 16.0f);
        this.v = xk1.W(this, 48.0f);
        this.w = xk1.W(this, 13.0f);
        this.x = xk1.W(this, 11.0f);
        this.l.setTextSize(this.w);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xk1.A(motionEvent, "event");
        int action = motionEvent.getAction();
        ArrayList arrayList = this.g;
        lx lxVar = this.M;
        Handler handler = this.L;
        br1 br1Var = null;
        if (action == 0) {
            this.H = motionEvent.getX();
            this.I = motionEvent.getY();
            this.K = false;
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ar1 ar1Var = (ar1) it.next();
                if (ar1Var.b.contains(x, y)) {
                    br1Var = ar1Var.f28a;
                    break;
                }
            }
            this.J = br1Var;
            if (br1Var != null && this.z != null) {
                handler.postDelayed(lxVar, ViewConfiguration.getLongPressTimeout());
            }
            return true;
        }
        if (action != 1) {
            if (action != 2) {
                if (action == 3) {
                    handler.removeCallbacks(lxVar);
                    this.J = null;
                }
                return super.onTouchEvent(motionEvent);
            }
            float x2 = motionEvent.getX() - this.H;
            float y2 = motionEvent.getY() - this.I;
            float f = (y2 * y2) + (x2 * x2);
            float f2 = this.t;
            if (f >= f2 * f2) {
                handler.removeCallbacks(lxVar);
                this.J = null;
            }
            return true;
        }
        float x3 = motionEvent.getX() - this.H;
        float y3 = motionEvent.getY() - this.I;
        handler.removeCallbacks(lxVar);
        this.J = null;
        if (!this.K) {
            float f3 = (y3 * y3) + (x3 * x3);
            float f4 = this.t;
            if (f3 < f4 * f4) {
                float x4 = motionEvent.getX();
                float y4 = motionEvent.getY();
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    ar1 ar1Var2 = (ar1) it2.next();
                    if (ar1Var2.b.contains(x4, y4)) {
                        br1Var = ar1Var2.f28a;
                        break;
                    }
                }
                if (br1Var != null) {
                    wr0 wr0Var = this.y;
                    if (wr0Var != null) {
                        wr0Var.i(br1Var);
                    }
                    if (br1Var.d && !this.h) {
                        if (br1Var.c == null) {
                            c(br1Var, this.i, true);
                        } else if (!r9.isEmpty()) {
                            this.f.add(br1Var);
                            this.i++;
                            wr0 wr0Var2 = this.A;
                            if (wr0Var2 != null) {
                                wr0Var2.i(getCurrentPath());
                            }
                            invalidate();
                        }
                    }
                }
            }
        }
        return true;
    }

    public final void setData(br1 br1Var) {
        xk1.A(br1Var, "root");
        this.e = br1Var;
        this.f.clear();
        this.i++;
        this.E.clear();
        this.F.clear();
        this.G.clear();
        wr0 wr0Var = this.A;
        if (wr0Var != null) {
            wr0Var.i(getCurrentPath());
        }
        invalidate();
        b(br1Var);
    }

    public final void setDataLoader(wr0 wr0Var) {
        this.B = wr0Var;
    }

    public final void setIconLoader(wr0 wr0Var) {
        this.C = wr0Var;
    }

    public final void setIconsEnabled(boolean z) {
        this.D = z;
    }

    public final void setOnNodeClick(wr0 wr0Var) {
        this.y = wr0Var;
    }

    public final void setOnNodeLongClick(wr0 wr0Var) {
        this.z = wr0Var;
    }

    public final void setOnPathChange(wr0 wr0Var) {
        this.A = wr0Var;
    }
}
