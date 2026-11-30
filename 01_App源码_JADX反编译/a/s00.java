package a;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import com.omarea.ui.fps.CpuCyclesView;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class s00 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ CpuCyclesView h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s00(CpuCyclesView cpuCyclesView, kz kzVar) {
        super(2, kzVar);
        this.h = cpuCyclesView;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new s00(this.h, kzVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x0347, code lost:
    
        if ((r9 - r5) > 100) goto L54;
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x03ca A[LOOP:6: B:103:0x0337->B:110:0x03ca, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x03da A[EDGE_INSN: B:111:0x03da->B:112:0x03da BREAK  A[LOOP:6: B:103:0x0337->B:110:0x03ca], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0704 A[LOOP:0: B:32:0x066e->B:42:0x0704, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0715 A[EDGE_INSN: B:43:0x0715->B:44:0x0715 BREAK  A[LOOP:0: B:32:0x066e->B:42:0x0704], SYNTHETIC] */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        m00 m00Var;
        String str;
        int i;
        Paint paint;
        double d;
        float f;
        DashPathEffect dashPathEffect;
        Canvas canvas;
        Paint paint2;
        Canvas canvas2;
        int i2;
        String str2;
        Iterator it;
        int i3;
        int i4;
        float f2;
        float f3;
        int i5;
        ArrayList arrayList;
        float f4;
        int i6;
        float f5;
        char c;
        int i7;
        int i8;
        float f6;
        ArrayList arrayList2;
        int i9;
        Canvas canvas3;
        m00 m00Var2 = m00.c;
        int i10 = this.g;
        if (i10 == 0) {
            xk1.B1(obj);
            CpuCyclesView cpuCyclesView = this.h;
            cpuCyclesView.n = Bitmap.createBitmap(cpuCyclesView.getWidth(), cpuCyclesView.getHeight(), Bitmap.Config.ARGB_8888);
            Bitmap bitmap = cpuCyclesView.n;
            xk1.x(bitmap);
            Canvas canvas4 = new Canvas(bitmap);
            h81 h81Var = cpuCyclesView.c;
            if (h81Var == null) {
                xk1.C1("storage");
                throw null;
            }
            ArrayList s = h81Var.s(cpuCyclesView.h);
            cpuCyclesView.o = s;
            int size = s.size();
            DashPathEffect dashPathEffect2 = cpuCyclesView.f;
            Paint paint3 = cpuCyclesView.e;
            if (size < 1) {
                m00Var = m00Var2;
                canvas2 = canvas4;
                paint2 = paint3;
                str = "storage";
                i2 = 100;
                dashPathEffect = dashPathEffect2;
            } else {
                paint3.reset();
                paint3.setStrokeWidth(2.0f);
                int size2 = s.size() - 1;
                if (size2 < 1) {
                    size2 = 1;
                }
                double d2 = size2 / 60.0d;
                new rt();
                ArrayList d3 = rt.d();
                xk1.z(d3, "cpuFrequencyUtils.clusterInfo");
                Object D2 = ww.D2(d3);
                xk1.z(D2, "cpuFrequencyUtils.clusterInfo.last()");
                xk1.z(sq.h2((Object[]) D2), "cpuFrequencyUtils.clusterInfo.last().last()");
                double h = 1.5d * (rt.h(Integer.parseInt((String) r5)) / 1000);
                Iterator it2 = s.iterator();
                int i11 = 2100;
                while (it2.hasNext()) {
                    Iterator it3 = ((ArrayList) it2.next()).iterator();
                    while (it3.hasNext()) {
                        Integer num = (Integer) it3.next();
                        xk1.z(num, "value");
                        if (num.intValue() > i11 && num.intValue() < h) {
                            i11 = num.intValue();
                        }
                    }
                }
                float W = xk1.W(cpuCyclesView, 1.0f);
                float f7 = W * 8.5f;
                paint3.setTextSize(f7);
                StringBuilder sb = new StringBuilder();
                DashPathEffect dashPathEffect3 = dashPathEffect2;
                int i12 = 0;
                for (int length = String.valueOf(i11).length(); i12 < length; length = length) {
                    sb.append("9");
                    i12++;
                }
                float f8 = W * 4.0f;
                float measureText = paint3.measureText(sb.toString()) + f8;
                float f9 = W * 18.0f;
                m00Var = m00Var2;
                double width = (((cpuCyclesView.getWidth() - measureText) - f9) * 1.0d) / d2;
                Canvas canvas5 = canvas4;
                str = "storage";
                float height = (float) ((((cpuCyclesView.getHeight() - f9) - f8) * 1.0d) / i11);
                float height2 = cpuCyclesView.getHeight() - f9;
                paint3.setTextAlign(Paint.Align.CENTER);
                double d4 = d2 / 5;
                paint3.setStrokeWidth(1.0f);
                paint3.setStyle(Paint.Style.FILL);
                int i13 = i11;
                int i14 = 0;
                while (true) {
                    double d5 = i14 * d4;
                    i = i13;
                    int i15 = i14;
                    float f10 = ((int) (d5 * width)) + measureText;
                    paint3.setColor(Color.parseColor("#888888"));
                    cpuCyclesView.d.getClass();
                    Canvas canvas6 = canvas5;
                    canvas6.drawText(mz.q(d5), f10, (cpuCyclesView.getHeight() - f9) + f7 + (r12 * 2), paint3);
                    paint3.setColor(Color.parseColor("#40888888"));
                    double d6 = d4;
                    paint = paint3;
                    d = width;
                    f = measureText;
                    dashPathEffect = dashPathEffect3;
                    canvas = canvas6;
                    canvas6.drawLine(f10, f8, f10, cpuCyclesView.getHeight() - f9, paint);
                    if (i15 == 5) {
                        break;
                    }
                    i14 = i15 + 1;
                    measureText = f;
                    dashPathEffect3 = dashPathEffect;
                    i13 = i;
                    paint3 = paint;
                    d4 = d6;
                    width = d;
                    canvas5 = canvas;
                }
                paint2 = paint;
                paint2.setStrokeWidth(2.0f);
                paint2.setPathEffect(dashPathEffect);
                paint2.setTextAlign(Paint.Align.RIGHT);
                ArrayList h2 = i > 4400 ? xk1.h(0, 400, 800, 1200, 1600, 2000, 2400, 2800, 3200, 3600, 4000, 4400, Integer.valueOf(i)) : i > 3300 ? xk1.h(0, 400, 800, 1200, 1600, 2000, 2400, 2800, 3200, 3600, 4000, 4400) : xk1.h(0, 300, 600, 900, 1200, 1500, 1800, 2100, 2400, 2700, 3000, 3300);
                if (i >= 0) {
                    int i16 = 0;
                    int i17 = 0;
                    while (true) {
                        if (!h2.contains(Integer.valueOf(i17))) {
                            if (i17 == i) {
                                i4 = 100;
                            } else {
                                i4 = 100;
                            }
                            i2 = i4;
                            arrayList = h2;
                            f2 = f7;
                            f3 = f8;
                            canvas2 = canvas;
                            i5 = i17;
                            if (i5 != i) {
                                break;
                            }
                            i17 = i5 + 1;
                            canvas = canvas2;
                            f7 = f2;
                            h2 = arrayList;
                            f8 = f3;
                        } else {
                            i4 = 100;
                        }
                        paint2.setColor(Color.parseColor("#888888"));
                        if (i17 > 0) {
                            float f11 = (f7 / 2.2f) + ((int) ((i - i17) * height)) + f8;
                            f2 = f7;
                            canvas2 = canvas;
                            canvas2.drawText(String.valueOf(i17), f - (3.5f * W), f11, paint2);
                        } else {
                            f2 = f7;
                            canvas2 = canvas;
                        }
                        paint2.setStrokeWidth(i17 == 0 ? 4.0f : 2.0f);
                        if (i17 == 0) {
                            paint2.setColor(Color.parseColor("#888888"));
                        } else {
                            paint2.setColor(Color.parseColor("#aa888888"));
                        }
                        float f12 = f8 + ((int) ((i - i17) * height));
                        i2 = i4;
                        f3 = f8;
                        i5 = i17;
                        arrayList = h2;
                        canvas2.drawLine(f, f12, cpuCyclesView.getWidth() - f9, f12, paint2);
                        i16 = i5;
                        if (i5 != i) {
                        }
                    }
                } else {
                    canvas2 = canvas;
                    i2 = 100;
                }
                paint2.reset();
                paint2.setColor(cpuCyclesView.getColorAccent());
                paint2.setAntiAlias(true);
                paint2.setStrokeWidth(8.0f);
                paint2.setStyle(Paint.Style.FILL);
                paint2.setPathEffect(null);
                ArrayList arrayList3 = (ArrayList) ww.y2(s);
                int size3 = arrayList3 != null ? arrayList3.size() : 0;
                if (size3 > 0) {
                    ArrayList arrayList4 = new ArrayList();
                    for (int i18 = 0; i18 < size3; i18++) {
                        Path path = new Path();
                        xk1.x(arrayList3);
                        path.moveTo(f, height2 - (((Number) arrayList3.get(i18)).floatValue() * height));
                        arrayList4.add(path);
                    }
                    Iterator it4 = s.iterator();
                    int i19 = 0;
                    while (it4.hasNext()) {
                        int i20 = i19 + 1;
                        ArrayList arrayList5 = (ArrayList) it4.next();
                        int size4 = arrayList5.size();
                        float f13 = ((float) ((i19 / 60.0f) * d)) + f;
                        int i21 = 0;
                        while (i21 < size3) {
                            float f14 = f;
                            if (cpuCyclesView.l.contains(Integer.valueOf(i21))) {
                                it = it4;
                                i3 = size3;
                            } else {
                                Integer num2 = size4 > i21 ? (Integer) arrayList5.get(i21) : 0;
                                xk1.z(num2, "if (valuesCount > i) {\n …                        }");
                                int intValue = num2.intValue();
                                it = it4;
                                i3 = size3;
                                if (intValue < h && intValue >= 0) {
                                    ((Path) arrayList4.get(i21)).lineTo(f13, height2 - (intValue * height));
                                }
                            }
                            i21++;
                            size3 = i3;
                            f = f14;
                            it4 = it;
                        }
                        i19 = i20;
                    }
                    paint2.setStyle(Paint.Style.STROKE);
                    paint2.setStrokeWidth(3.0f);
                    Iterator it5 = arrayList4.iterator();
                    int i22 = 0;
                    while (it5.hasNext()) {
                        Object next = it5.next();
                        int i23 = i22 + 1;
                        if (i22 < 0) {
                            xk1.A1();
                            throw null;
                        }
                        Path path2 = (Path) next;
                        String valueOf = String.valueOf(i22);
                        ArrayList arrayList6 = cpuCyclesView.k;
                        xk1.z(arrayList6, "clusters");
                        Iterator it6 = arrayList6.iterator();
                        int i24 = 0;
                        int i25 = 0;
                        while (it6.hasNext()) {
                            Object next2 = it6.next();
                            int i26 = i25 + 1;
                            if (i25 < 0) {
                                xk1.A1();
                                throw null;
                            }
                            String[] strArr = (String[]) next2;
                            xk1.z(strArr, "cluster");
                            int length2 = strArr.length;
                            int i27 = 0;
                            while (true) {
                                if (i27 >= length2) {
                                    str2 = null;
                                    break;
                                }
                                str2 = strArr[i27];
                                if (xk1.g(str2, valueOf)) {
                                    break;
                                }
                                i27++;
                            }
                            if (str2 != null) {
                                i24 = i25;
                            }
                            i25 = i26;
                        }
                        Object obj2 = cpuCyclesView.m.get(i24);
                        xk1.z(obj2, "colors.get(colorIndex)");
                        paint2.setColor(((Number) obj2).intValue());
                        paint2.setStrokeWidth(i24 + 1.0f);
                        canvas2.drawPath(path2, paint2);
                        i22 = i23;
                    }
                }
            }
            h81 h81Var2 = cpuCyclesView.c;
            if (h81Var2 == null) {
                xk1.C1(str);
                throw null;
            }
            ArrayList x = h81Var2.x(cpuCyclesView.h);
            cpuCyclesView.p = x;
            if (x.size() < 1) {
                i6 = 1;
            } else {
                paint2.reset();
                paint2.setStrokeWidth(4.0f);
                float W2 = xk1.W(cpuCyclesView, 1.0f);
                float f15 = W2 * 8.5f;
                paint2.setTextSize(f15);
                float f16 = 18.0f * W2;
                float f17 = W2 * 4.0f;
                float measureText2 = paint2.measureText("9999") + f17;
                int size5 = x.size() - 1;
                if (size5 < 1) {
                    size5 = 1;
                }
                double d7 = size5 / 60.0d;
                Double G2 = ww.G2(x);
                xk1.x(G2);
                double doubleValue = G2.doubleValue();
                int i28 = doubleValue > 130.0d ? 150 : doubleValue > 120.0d ? 130 : doubleValue > 110.0d ? 120 : doubleValue > 100.0d ? 110 : i2;
                int width2 = cpuCyclesView.getWidth();
                Canvas canvas7 = canvas2;
                double width3 = (((cpuCyclesView.getWidth() - measureText2) - f16) * 1.0d) / d7;
                DashPathEffect dashPathEffect4 = dashPathEffect;
                float height3 = (float) ((((cpuCyclesView.getHeight() - f16) - f17) * 1.0d) / i28);
                float height4 = cpuCyclesView.getHeight() - f16;
                char c2 = 0;
                paint2.setStrokeWidth(2.0f);
                paint2.setPathEffect(dashPathEffect4);
                paint2.setTextAlign(Paint.Align.LEFT);
                ArrayList h3 = xk1.h(0, 10, 20, 30, 40, 50, 60, 70, 80, 90, Integer.valueOf(i2), 110, 120, 130, 140, 150);
                paint2.setColor(Color.parseColor("#4087d3ff"));
                if (i28 >= 0) {
                    int i29 = 0;
                    while (true) {
                        if (h3.contains(Integer.valueOf(i29))) {
                            paint2.setColor(Color.parseColor("#808080"));
                            if (i29 > 0) {
                                i8 = width2;
                                arrayList2 = h3;
                                canvas3 = canvas7;
                                canvas3.drawText(String.valueOf(i29), (width2 - f16) + 8, (f15 / 2.2f) + ((int) ((i28 - i29) * height3)) + f17, paint2);
                            } else {
                                i8 = width2;
                                arrayList2 = h3;
                                canvas3 = canvas7;
                            }
                            if (i29 != i28) {
                                paint2.setStrokeWidth(i29 == 0 ? 4.0f : 2.0f);
                                paint2.setColor(Color.parseColor("#4087d3ff"));
                                float f18 = f17 + ((int) ((i28 - i29) * height3));
                                Canvas canvas8 = canvas3;
                                c = 0;
                                f5 = f17;
                                i7 = i29;
                                f6 = f15;
                                i9 = i28;
                                canvas7 = canvas3;
                                f4 = height4;
                                canvas8.drawLine(measureText2, f18, cpuCyclesView.getWidth() - f16, f18, paint2);
                                if (i7 != i9) {
                                    break;
                                }
                                i29 = i7 + 1;
                                i28 = i9;
                                height4 = f4;
                                h3 = arrayList2;
                                width2 = i8;
                                c2 = c;
                                f17 = f5;
                                f15 = f6;
                            } else {
                                f5 = f17;
                                i7 = i29;
                                f6 = f15;
                                canvas7 = canvas3;
                                c = 0;
                            }
                        } else {
                            f5 = f17;
                            c = c2;
                            i7 = i29;
                            i8 = width2;
                            f6 = f15;
                            arrayList2 = h3;
                        }
                        i9 = i28;
                        f4 = height4;
                        if (i7 != i9) {
                        }
                    }
                } else {
                    f4 = height4;
                }
                paint2.reset();
                paint2.setColor(cpuCyclesView.getColorAccent());
                double d8 = f4;
                double d9 = height3;
                double doubleValue2 = d8 - (((Number) ww.w2(x)).doubleValue() * d9);
                paint2.setAntiAlias(true);
                paint2.setStrokeWidth(4.0f);
                paint2.setStyle(Paint.Style.FILL);
                paint2.setPathEffect(null);
                ym1 ym1Var = jv.f;
                paint2.setColor(ga1.i());
                Iterator it7 = x.iterator();
                float f19 = measureText2;
                int i30 = 0;
                while (it7.hasNext()) {
                    Double d10 = (Double) it7.next();
                    Iterator it8 = it7;
                    Paint paint4 = paint2;
                    float f20 = ((float) ((i30 / 60.0f) * width3)) + measureText2;
                    double doubleValue3 = d8 - (d10.doubleValue() * d9);
                    canvas7.drawLine(f19, (float) doubleValue2, f20, (float) doubleValue3, paint4);
                    i30++;
                    f19 = f20;
                    doubleValue2 = doubleValue3;
                    d8 = d8;
                    paint2 = paint4;
                    it7 = it8;
                }
                i6 = 1;
            }
            j40 j40Var = za0.f763a;
            y01 y01Var = a11.f10a;
            r00 r00Var = new r00(cpuCyclesView, null);
            this.g = i6;
            m00 m00Var3 = m00Var;
            if (q30.L1(y01Var, r00Var, this) == m00Var3) {
                return m00Var3;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((s00) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
