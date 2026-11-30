package a;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import com.omarea.ui.fps.CpuInstructionsView;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class a10 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ CpuInstructionsView h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a10(CpuInstructionsView cpuInstructionsView, kz kzVar) {
        super(2, kzVar);
        this.h = cpuInstructionsView;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new a10(this.h, kzVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0543  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0548  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x017e A[LOOP:2: B:78:0x017c->B:79:0x017e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0230 A[LOOP:3: B:82:0x01d9->B:84:0x0230, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x023d A[EDGE_INSN: B:85:0x023d->B:86:0x023d BREAK  A[LOOP:3: B:82:0x01d9->B:84:0x0230], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0259  */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        float f;
        int W;
        float f2;
        m00 m00Var;
        int length;
        int i;
        float f3;
        float measureText;
        float f4;
        float f5;
        double width;
        double d;
        int i2;
        float f6;
        float f7;
        float f8;
        int i3;
        float f9;
        int size;
        String str;
        Integer num;
        Integer num2;
        String str2;
        float f10;
        float f11;
        Integer num3;
        m00 m00Var2 = m00.c;
        int i4 = this.g;
        if (i4 == 0) {
            xk1.B1(obj);
            CpuInstructionsView cpuInstructionsView = this.h;
            cpuInstructionsView.o = Bitmap.createBitmap(cpuInstructionsView.getWidth(), cpuInstructionsView.getHeight(), Bitmap.Config.ARGB_8888);
            Bitmap bitmap = cpuInstructionsView.o;
            xk1.x(bitmap);
            Canvas canvas = new Canvas(bitmap);
            h81 h81Var = cpuInstructionsView.c;
            if (h81Var == null) {
                xk1.C1("storage");
                throw null;
            }
            ArrayList u = h81Var.u(cpuInstructionsView.i);
            cpuInstructionsView.p = u;
            h81 h81Var2 = cpuInstructionsView.c;
            if (h81Var2 == null) {
                xk1.C1("storage");
                throw null;
            }
            cpuInstructionsView.q = h81Var2.s(cpuInstructionsView.i);
            if (u.size() < 1) {
                m00Var = m00Var2;
            } else {
                Paint paint = cpuInstructionsView.e;
                paint.reset();
                paint.setStrokeWidth(2.0f);
                int size2 = u.size() - 1;
                if (size2 < 1) {
                    size2 = 1;
                }
                double d2 = size2 / 60.0d;
                y00 y00Var = cpuInstructionsView.h;
                y00 y00Var2 = y00.d;
                float f12 = y00Var == y00Var2 ? 2.0f : 2100.0f;
                new rt();
                ArrayList d3 = rt.d();
                xk1.z(d3, "cpuFrequencyUtils.clusterInfo");
                Object D2 = ww.D2(d3);
                xk1.z(D2, "cpuFrequencyUtils.clusterInfo.last()");
                xk1.z(sq.h2((Object[]) D2), "cpuFrequencyUtils.clusterInfo.last().last()");
                float h = (rt.h(Integer.parseInt((String) r8)) / 1000) * 1.5f;
                Iterator it = u.iterator();
                int i5 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        xk1.A1();
                        throw null;
                    }
                    ArrayList arrayList = (ArrayList) ww.z2(cpuInstructionsView.q, i5);
                    int i7 = 0;
                    for (Object obj2 : (ArrayList) next) {
                        int i8 = i7 + 1;
                        if (i7 < 0) {
                            xk1.A1();
                            throw null;
                        }
                        int intValue = ((Number) obj2).intValue();
                        int intValue2 = (arrayList == null || (num3 = (Integer) ww.z2(arrayList, i7)) == null) ? 0 : num3.intValue();
                        if (cpuInstructionsView.h == y00Var2) {
                            f11 = cpuInstructionsView.a(intValue2, intValue);
                            if (f11 > f12) {
                                if (f11 > 8.0f) {
                                }
                                f12 = f11;
                            }
                            i7 = i8;
                        } else {
                            f11 = intValue;
                            if (f11 > f12) {
                                if (f11 >= h) {
                                }
                                f12 = f11;
                            }
                            i7 = i8;
                        }
                    }
                    i5 = i6;
                }
                if (cpuInstructionsView.h == y00Var2) {
                    f12 = ((float) Math.ceil(f12 * 2.0f)) / 2.0f;
                    if (f12 < 2.0f) {
                        f = 2.0f;
                        W = xk1.W(cpuInstructionsView, 1.0f);
                        float f13 = W;
                        f2 = f13 * 8.5f;
                        paint.setTextSize(f2);
                        StringBuilder sb = new StringBuilder();
                        m00Var = m00Var2;
                        i = 0;
                        for (length = (cpuInstructionsView.h != y00Var2 ? dl1.m(new Object[]{Float.valueOf(f)}, 1, "%.1f", "format(format, *args)") : String.valueOf((int) f)).length(); i < length; length = length) {
                            sb.append("9");
                            i++;
                        }
                        f3 = f13 * 4.0f;
                        measureText = paint.measureText(sb.toString()) + f3;
                        f4 = f13 * 18.0f;
                        f5 = f13;
                        String str3 = "format(format, *args)";
                        width = (((cpuInstructionsView.getWidth() - measureText) - f4) * 1.0d) / d2;
                        float height = cpuInstructionsView.getHeight() - f4;
                        paint.setTextAlign(Paint.Align.CENTER);
                        float height2 = (((cpuInstructionsView.getHeight() - f4) - f3) * 1.0f) / f;
                        d = d2 / 5;
                        paint.setStrokeWidth(1.0f);
                        paint.setStyle(Paint.Style.FILL);
                        i2 = 0;
                        while (true) {
                            f6 = f3;
                            float f14 = ((int) (r5 * width)) + measureText;
                            paint.setColor(Color.parseColor("#888888"));
                            cpuInstructionsView.d.getClass();
                            canvas.drawText(mz.q(i2 * d), f14, (cpuInstructionsView.getHeight() - f4) + f2 + (W * 2), paint);
                            paint.setColor(Color.parseColor("#40888888"));
                            double d4 = d;
                            f7 = f2;
                            int i9 = W;
                            f8 = f5;
                            i3 = i2;
                            canvas.drawLine(f14, f6, f14, cpuInstructionsView.getHeight() - f4, paint);
                            if (i3 != 5) {
                                break;
                            }
                            i2 = i3 + 1;
                            W = i9;
                            f3 = f6;
                            f2 = f7;
                            f5 = f8;
                            d = d4;
                        }
                        paint.setStrokeWidth(2.0f);
                        paint.setPathEffect(cpuInstructionsView.f);
                        paint.setTextAlign(Paint.Align.RIGHT);
                        if (cpuInstructionsView.h != y00Var2) {
                            float f15 = 0.0f;
                            while (f15 <= 1.0E-4f + f) {
                                paint.setColor(Color.parseColor("#888888"));
                                if (f15 > 0.0f) {
                                    str2 = str3;
                                    f10 = height2;
                                    canvas.drawText(dl1.m(new Object[]{Float.valueOf(f15)}, 1, "%.1f", str2), measureText - (f8 * 3.5f), (f7 / 2.2f) + dl1.c(f, f15, f10, f6), paint);
                                } else {
                                    str2 = str3;
                                    f10 = height2;
                                }
                                paint.setStrokeWidth(f15 == 0.0f ? 4.0f : 2.0f);
                                paint.setColor(f15 == 0.0f ? Color.parseColor("#888888") : Color.parseColor("#aa888888"));
                                float f16 = ((f - f15) * f10) + f6;
                                canvas.drawLine(measureText, f16, cpuInstructionsView.getWidth() - f4, f16, paint);
                                f15 += 0.5f;
                                height2 = f10;
                                str3 = str2;
                            }
                            f9 = height2;
                        } else {
                            f9 = height2;
                            int i10 = (int) f;
                            ArrayList h2 = i10 > 8000 ? xk1.h(0, 1000, 2000, 3000, 4000, 5000, 6000, 7000, 8000, 9000, 10000) : i10 > 5600 ? xk1.h(0, 800, 1600, 2400, 3200, 4000, 4800, 5600, 6400, 7200, 8000) : i10 > 4400 ? xk1.h(0, 600, 1200, 1800, 2400, 3000, 3600, 4200, 4800, 5400) : i10 > 3300 ? xk1.h(0, 400, 800, 1200, 1600, 2000, 2400, 2800, 3200, 3600, 4000, 4400) : xk1.h(0, 300, 600, 900, 1200, 1500, 1800, 2100, 2400, 2700, 3000, 3300);
                            if (i10 >= 0) {
                                int i11 = 0;
                                int i12 = 0;
                                while (true) {
                                    if (h2.contains(Integer.valueOf(i12)) || (i12 == i10 && i12 - i11 > 100)) {
                                        paint.setColor(Color.parseColor("#888888"));
                                        if (i12 > 0) {
                                            canvas.drawText(String.valueOf(i12), measureText - (f8 * 3.5f), (f7 / 2.2f) + ((i10 - i12) * f9) + f6, paint);
                                        }
                                        paint.setStrokeWidth(i12 == 0 ? 4.0f : 2.0f);
                                        if (i12 == 0) {
                                            paint.setColor(Color.parseColor("#888888"));
                                        } else {
                                            paint.setColor(Color.parseColor("#aa888888"));
                                        }
                                        float f17 = ((i10 - i12) * f9) + f6;
                                        canvas.drawLine(measureText, f17, cpuInstructionsView.getWidth() - f4, f17, paint);
                                        i11 = i12;
                                    }
                                    if (i12 == i10) {
                                        break;
                                    }
                                    i12++;
                                }
                            }
                        }
                        paint.reset();
                        paint.setColor(cpuInstructionsView.getColorAccent());
                        paint.setAntiAlias(true);
                        paint.setStrokeWidth(8.0f);
                        paint.setStyle(Paint.Style.FILL);
                        paint.setPathEffect(null);
                        ArrayList arrayList2 = (ArrayList) ww.y2(u);
                        size = arrayList2 == null ? arrayList2.size() : 0;
                        if (size > 0) {
                            ArrayList arrayList3 = new ArrayList();
                            for (int i13 = 0; i13 < size; i13++) {
                                ArrayList arrayList4 = (ArrayList) ww.y2(cpuInstructionsView.q);
                                int intValue3 = (arrayList4 == null || (num2 = (Integer) ww.z2(arrayList4, i13)) == null) ? 0 : num2.intValue();
                                xk1.x(arrayList2);
                                Integer num4 = (Integer) ww.z2(arrayList2, i13);
                                int intValue4 = num4 != null ? num4.intValue() : 0;
                                Path path = new Path();
                                path.moveTo(measureText, height - (cpuInstructionsView.a(intValue3, intValue4) * f9));
                                arrayList3.add(path);
                            }
                            Iterator it2 = u.iterator();
                            int i14 = 0;
                            while (it2.hasNext()) {
                                int i15 = i14 + 1;
                                ArrayList arrayList5 = (ArrayList) it2.next();
                                int size3 = arrayList5.size();
                                float f18 = ((float) ((i14 / 60.0f) * width)) + measureText;
                                ArrayList arrayList6 = (ArrayList) ww.z2(cpuInstructionsView.q, i14);
                                int i16 = 0;
                                while (i16 < size) {
                                    float f19 = measureText;
                                    if (!cpuInstructionsView.m.contains(Integer.valueOf(i16))) {
                                        Integer num5 = size3 > i16 ? (Integer) arrayList5.get(i16) : 0;
                                        xk1.z(num5, "if (valuesCount > i) {\n …                        }");
                                        float a2 = cpuInstructionsView.a((arrayList6 == null || (num = (Integer) ww.z2(arrayList6, i16)) == null) ? 0 : num.intValue(), num5.intValue());
                                        if (cpuInstructionsView.h != y00Var2 ? !(a2 < 0.0f || a2 >= h) : !(a2 < 0.0f || a2 > f)) {
                                            ((Path) arrayList3.get(i16)).lineTo(f18, height - (a2 * f9));
                                        }
                                    }
                                    i16++;
                                    measureText = f19;
                                }
                                i14 = i15;
                            }
                            paint.setStyle(Paint.Style.STROKE);
                            paint.setStrokeWidth(3.0f);
                            Iterator it3 = arrayList3.iterator();
                            int i17 = 0;
                            while (it3.hasNext()) {
                                Object next2 = it3.next();
                                int i18 = i17 + 1;
                                if (i17 < 0) {
                                    xk1.A1();
                                    throw null;
                                }
                                Path path2 = (Path) next2;
                                String valueOf = String.valueOf(i17);
                                ArrayList arrayList7 = cpuInstructionsView.l;
                                xk1.z(arrayList7, "clusters");
                                Iterator it4 = arrayList7.iterator();
                                int i19 = 0;
                                int i20 = 0;
                                while (it4.hasNext()) {
                                    Object next3 = it4.next();
                                    int i21 = i20 + 1;
                                    if (i20 < 0) {
                                        xk1.A1();
                                        throw null;
                                    }
                                    String[] strArr = (String[]) next3;
                                    xk1.z(strArr, "cluster");
                                    int length2 = strArr.length;
                                    int i22 = 0;
                                    while (true) {
                                        if (i22 >= length2) {
                                            str = null;
                                            break;
                                        }
                                        str = strArr[i22];
                                        if (xk1.g(str, valueOf)) {
                                            break;
                                        }
                                        i22++;
                                    }
                                    if (str != null) {
                                        i19 = i20;
                                    }
                                    i20 = i21;
                                }
                                Object obj3 = cpuInstructionsView.n.get(i19);
                                xk1.z(obj3, "colors.get(colorIndex)");
                                paint.setColor(((Number) obj3).intValue());
                                paint.setStrokeWidth(i19 + 1.0f);
                                canvas.drawPath(path2, paint);
                                i17 = i18;
                            }
                        }
                    }
                }
                f = f12;
                W = xk1.W(cpuInstructionsView, 1.0f);
                float f132 = W;
                f2 = f132 * 8.5f;
                paint.setTextSize(f2);
                StringBuilder sb2 = new StringBuilder();
                m00Var = m00Var2;
                i = 0;
                while (i < length) {
                }
                f3 = f132 * 4.0f;
                measureText = paint.measureText(sb2.toString()) + f3;
                f4 = f132 * 18.0f;
                f5 = f132;
                String str32 = "format(format, *args)";
                width = (((cpuInstructionsView.getWidth() - measureText) - f4) * 1.0d) / d2;
                float height3 = cpuInstructionsView.getHeight() - f4;
                paint.setTextAlign(Paint.Align.CENTER);
                float height22 = (((cpuInstructionsView.getHeight() - f4) - f3) * 1.0f) / f;
                d = d2 / 5;
                paint.setStrokeWidth(1.0f);
                paint.setStyle(Paint.Style.FILL);
                i2 = 0;
                while (true) {
                    f6 = f3;
                    float f142 = ((int) (r5 * width)) + measureText;
                    paint.setColor(Color.parseColor("#888888"));
                    cpuInstructionsView.d.getClass();
                    canvas.drawText(mz.q(i2 * d), f142, (cpuInstructionsView.getHeight() - f4) + f2 + (W * 2), paint);
                    paint.setColor(Color.parseColor("#40888888"));
                    double d42 = d;
                    f7 = f2;
                    int i92 = W;
                    f8 = f5;
                    i3 = i2;
                    canvas.drawLine(f142, f6, f142, cpuInstructionsView.getHeight() - f4, paint);
                    if (i3 != 5) {
                    }
                    i2 = i3 + 1;
                    W = i92;
                    f3 = f6;
                    f2 = f7;
                    f5 = f8;
                    d = d42;
                }
                paint.setStrokeWidth(2.0f);
                paint.setPathEffect(cpuInstructionsView.f);
                paint.setTextAlign(Paint.Align.RIGHT);
                if (cpuInstructionsView.h != y00Var2) {
                }
                paint.reset();
                paint.setColor(cpuInstructionsView.getColorAccent());
                paint.setAntiAlias(true);
                paint.setStrokeWidth(8.0f);
                paint.setStyle(Paint.Style.FILL);
                paint.setPathEffect(null);
                ArrayList arrayList22 = (ArrayList) ww.y2(u);
                if (arrayList22 == null) {
                }
                if (size > 0) {
                }
            }
            j40 j40Var = za0.f763a;
            y01 y01Var = a11.f10a;
            z00 z00Var = new z00(cpuInstructionsView, null);
            this.g = 1;
            Object L1 = q30.L1(y01Var, z00Var, this);
            m00 m00Var3 = m00Var;
            if (L1 == m00Var3) {
                return m00Var3;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((a10) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
