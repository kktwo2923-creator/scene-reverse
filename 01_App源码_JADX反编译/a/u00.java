package a;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import com.omarea.ui.fps.CpuFrequencyStat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class u00 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ CpuFrequencyStat h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u00(CpuFrequencyStat cpuFrequencyStat, kz kzVar) {
        super(2, kzVar);
        this.h = cpuFrequencyStat;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new u00(this.h, kzVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0317, code lost:
    
        if ((r12 - r28) > 100) goto L65;
     */
    /* JADX WARN: Removed duplicated region for block: B:75:0x037a A[LOOP:5: B:68:0x02f7->B:75:0x037a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0395 A[EDGE_INSN: B:76:0x0395->B:77:0x0395 BREAK  A[LOOP:5: B:68:0x02f7->B:75:0x037a], SYNTHETIC] */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        double d;
        float f;
        m00 m00Var;
        int i;
        float f2;
        ArrayList arrayList;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        m00 m00Var2 = m00.c;
        int i8 = this.g;
        if (i8 == 0) {
            xk1.B1(obj);
            CpuFrequencyStat cpuFrequencyStat = this.h;
            cpuFrequencyStat.k = Bitmap.createBitmap(cpuFrequencyStat.getWidth(), cpuFrequencyStat.getHeight(), Bitmap.Config.ARGB_8888);
            Bitmap bitmap = cpuFrequencyStat.k;
            xk1.x(bitmap);
            Canvas canvas = new Canvas(bitmap);
            h81 h81Var = cpuFrequencyStat.c;
            if (h81Var == null) {
                xk1.C1("storage");
                throw null;
            }
            ArrayList t = h81Var.t(cpuFrequencyStat.f);
            if (t.size() < 1) {
                m00Var = m00Var2;
            } else {
                ArrayList arrayList2 = (ArrayList) ww.y2(t);
                int size = arrayList2 != null ? arrayList2.size() : 0;
                ArrayList arrayList3 = new ArrayList();
                new rt();
                ArrayList d2 = rt.d();
                xk1.z(d2, "CPUUtils().clusterInfo");
                Iterator it = d2.iterator();
                int i9 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i10 = i9 + 1;
                    if (i9 < 0) {
                        xk1.A1();
                        throw null;
                    }
                    HashMap hashMap = new HashMap();
                    String str = ((String[]) next)[0];
                    xk1.z(str, "cluster[0]");
                    int parseInt = Integer.parseInt(str);
                    Iterator it2 = t.iterator();
                    while (it2.hasNext()) {
                        Object obj2 = ((ArrayList) it2.next()).get(parseInt);
                        xk1.z(obj2, "it[cpu]");
                        int intValue = ((Number) obj2).intValue();
                        Integer valueOf = Integer.valueOf(intValue);
                        Integer num = (Integer) hashMap.get(Integer.valueOf(intValue));
                        if (num == null) {
                            num = 0;
                        }
                        hashMap.put(valueOf, Integer.valueOf(num.intValue() + 1));
                    }
                    arrayList3.add(i9, hashMap);
                    i9 = i10;
                }
                Paint paint = cpuFrequencyStat.d;
                paint.reset();
                paint.setStrokeWidth(2.0f);
                t.size();
                Iterator it3 = t.iterator();
                int i11 = 2100;
                while (it3.hasNext()) {
                    Iterator it4 = ((ArrayList) it3.next()).iterator();
                    while (it4.hasNext()) {
                        Integer num2 = (Integer) it4.next();
                        xk1.z(num2, "value");
                        if (num2.intValue() > i11) {
                            i11 = num2.intValue();
                        }
                    }
                }
                int W = xk1.W(cpuFrequencyStat, 1.0f);
                float f3 = W;
                float f4 = 8.5f * f3;
                paint.setTextSize(f4);
                StringBuilder sb = new StringBuilder();
                int length = String.valueOf(i11).length();
                for (int i12 = 0; i12 < length; i12++) {
                    sb.append("9");
                }
                float f5 = f3 * 4.0f;
                float measureText = paint.measureText(sb.toString()) + f5;
                float f6 = f3 * 18.0f;
                cpuFrequencyStat.getWidth();
                float height = (float) ((((cpuFrequencyStat.getHeight() - f6) - f5) * 1.0d) / 100);
                m00 m00Var3 = m00Var2;
                double width = (((cpuFrequencyStat.getWidth() - measureText) - f6) * 1.0d) / i11;
                cpuFrequencyStat.getHeight();
                paint.setStyle(Paint.Style.FILL);
                paint.setStrokeWidth(2.0f);
                paint.setPathEffect(cpuFrequencyStat.e);
                ArrayList h = i11 > 4400 ? xk1.h(0, 400, 800, 1200, 1600, 2000, 2400, 2800, 3200, 3600, 4000, 4400, Integer.valueOf(i11)) : i11 > 3300 ? xk1.h(0, 400, 800, 1200, 1600, 2000, 2400, 2800, 3200, 3600, 4000, 4400) : xk1.h(0, 300, 600, 900, 1200, 1500, 1800, 2100, 2400, 2700, 3000, 3300);
                paint.setTextAlign(Paint.Align.CENTER);
                int i13 = i11 / 50;
                if (i13 >= 0) {
                    int i14 = 0;
                    int i15 = 0;
                    while (true) {
                        m00Var = m00Var3;
                        int i16 = i14 * 50;
                        int i17 = i14;
                        int i18 = i13;
                        float f7 = ((int) (i16 * width)) + measureText;
                        if (!h.contains(Integer.valueOf(i16))) {
                            if (i16 == i11) {
                                arrayList = h;
                                i7 = 100;
                            } else {
                                arrayList = h;
                                i7 = 100;
                            }
                            i5 = W;
                            i6 = i11;
                            i2 = i15;
                            i3 = i17;
                            f = f4;
                            double d3 = width;
                            i = i7;
                            i4 = i18;
                            d = d3;
                            if (i3 != i4) {
                                break;
                            }
                            i14 = i3 + 1;
                            i13 = i4;
                            f4 = f;
                            m00Var3 = m00Var;
                            width = d;
                            h = arrayList;
                            i15 = i2;
                            i11 = i6;
                            W = i5;
                        } else {
                            arrayList = h;
                        }
                        paint.setColor(Color.parseColor("#888888"));
                        f = f4;
                        canvas.drawText(String.valueOf(i16), f7, (cpuFrequencyStat.getHeight() - f6) + f4 + (W * 2), paint);
                        paint.setColor(Color.parseColor("#aa888888"));
                        i2 = i16;
                        i3 = i17;
                        double d4 = width;
                        i4 = i18;
                        d = d4;
                        i5 = W;
                        i = 100;
                        i6 = i11;
                        canvas.drawLine(f7, cpuFrequencyStat.getHeight() - f6, f7, f5, paint);
                        if (i3 != i4) {
                        }
                    }
                } else {
                    d = width;
                    f = f4;
                    m00Var = m00Var3;
                    i = 100;
                }
                paint.setTextAlign(Paint.Align.RIGHT);
                int i19 = 0;
                while (i19 < 101) {
                    if (i19 % 10 == 0) {
                        paint.setColor(Color.parseColor("#888888"));
                        if (i19 <= 0 || i19 % 20 != 0) {
                            f2 = 2.0f;
                        } else {
                            f2 = 2.0f;
                            canvas.drawText(dl1.d(i19, "%"), measureText - (f3 * 2.0f), (f / 2.2f) + ((int) ((100 - i19) * height)) + f5, paint);
                        }
                        paint.setStrokeWidth(i19 == 0 ? 4.0f : f2);
                        if (i19 == 0) {
                            paint.setColor(Color.parseColor("#888888"));
                        } else {
                            paint.setColor(Color.parseColor("#aa888888"));
                        }
                        float f8 = f5 + ((int) ((100 - i19) * height));
                        canvas.drawLine(measureText, f8, cpuFrequencyStat.getWidth() - f6, f8, paint);
                    }
                    i19++;
                }
                paint.reset();
                paint.setColor(cpuFrequencyStat.getColorAccent());
                paint.setAntiAlias(true);
                paint.setStrokeWidth(8.0f);
                paint.setStyle(Paint.Style.FILL);
                paint.setPathEffect(null);
                if (size > 0) {
                    float size2 = t.size();
                    paint.setStrokeWidth(5.0f);
                    Iterator it5 = arrayList3.iterator();
                    int i20 = 0;
                    while (it5.hasNext()) {
                        Object next2 = it5.next();
                        int i21 = i20 + 1;
                        if (i20 < 0) {
                            xk1.A1();
                            throw null;
                        }
                        HashMap hashMap2 = (HashMap) next2;
                        Object obj3 = cpuFrequencyStat.j.get(i20);
                        xk1.z(obj3, "colors.get(i)");
                        paint.setColor(((Number) obj3).intValue());
                        int size3 = arrayList3.size();
                        Iterator it6 = hashMap2.keySet().iterator();
                        while (it6.hasNext()) {
                            float intValue2 = (((i20 * 2) - size3) * 5.0f) + ((int) (r5.intValue() * d)) + measureText;
                            Integer num3 = (Integer) hashMap2.get((Integer) it6.next());
                            if (num3 == null) {
                                num3 = 0;
                            }
                            float intValue3 = (num3.intValue() / size2) * i;
                            if (intValue3 < 1.0f) {
                                intValue3 = 1.0f;
                            }
                            canvas.drawLine(intValue2, cpuFrequencyStat.getHeight() - f6, intValue2, (cpuFrequencyStat.getHeight() - f6) - (intValue3 * height), paint);
                            hashMap2 = hashMap2;
                        }
                        i20 = i21;
                    }
                }
            }
            j40 j40Var = za0.f763a;
            y01 y01Var = a11.f10a;
            t00 t00Var = new t00(cpuFrequencyStat, null);
            this.g = 1;
            Object L1 = q30.L1(y01Var, t00Var, this);
            m00 m00Var4 = m00Var;
            if (L1 == m00Var4) {
                return m00Var4;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((u00) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
