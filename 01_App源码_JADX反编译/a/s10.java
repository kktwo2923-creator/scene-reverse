package a;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import com.omarea.ui.bench.CyclesPowerView;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class s10 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ CyclesPowerView h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s10(CyclesPowerView cyclesPowerView, kz kzVar) {
        super(2, kzVar);
        this.h = cyclesPowerView;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new s10(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        Integer valueOf;
        Canvas canvas;
        float f;
        Canvas canvas2;
        float f2;
        float f3;
        m00 m00Var;
        String str;
        m00 m00Var2 = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            CyclesPowerView cyclesPowerView = this.h;
            cyclesPowerView.i = Bitmap.createBitmap(cyclesPowerView.getWidth(), cyclesPowerView.getHeight(), Bitmap.Config.ARGB_8888);
            Bitmap bitmap = cyclesPowerView.i;
            xk1.x(bitmap);
            Canvas canvas3 = new Canvas(bitmap);
            Paint paint = cyclesPowerView.c;
            paint.reset();
            paint.setStrokeWidth(2.0f);
            new rt();
            ArrayList d = rt.d();
            xk1.z(d, "cpuUtils.clusterInfo");
            Object D2 = ww.D2(d);
            xk1.z(D2, "cpuUtils.clusterInfo.last()");
            xk1.z(sq.h2((Object[]) D2), "cpuUtils.clusterInfo.last().last()");
            double h = (rt.h(Integer.parseInt((String) r5)) / 1000) * 1.5d;
            Iterator it = cyclesPowerView.h.iterator();
            if (it.hasNext()) {
                valueOf = Integer.valueOf(((w81) it.next()).c);
                while (it.hasNext()) {
                    Integer valueOf2 = Integer.valueOf(((w81) it.next()).c);
                    if (valueOf.compareTo(valueOf2) < 0) {
                        valueOf = valueOf2;
                    }
                }
            } else {
                valueOf = null;
            }
            int i2 = 0;
            int max = Math.max(valueOf != null ? valueOf.intValue() : 0, 6000);
            int i3 = 2500;
            if (cyclesPowerView.g) {
                Iterator it2 = cyclesPowerView.h.iterator();
                while (it2.hasNext()) {
                    Iterator it3 = ((w81) it2.next()).b().iterator();
                    while (it3.hasNext()) {
                        Integer num = (Integer) it3.next();
                        xk1.z(num, "value");
                        if (num.intValue() > i3) {
                            i3 = num.intValue();
                        }
                    }
                }
            } else {
                Iterator it4 = cyclesPowerView.h.iterator();
                while (it4.hasNext()) {
                    Iterator it5 = ((w81) it4.next()).a().iterator();
                    while (it5.hasNext()) {
                        Integer num2 = (Integer) it5.next();
                        xk1.z(num2, "value");
                        if (num2.intValue() > i3) {
                            canvas = canvas3;
                            if (num2.intValue() < h) {
                                i3 = num2.intValue();
                            }
                        } else {
                            canvas = canvas3;
                        }
                        canvas3 = canvas;
                    }
                }
            }
            Canvas canvas4 = canvas3;
            int i4 = i3;
            float W = xk1.W(cyclesPowerView, 1.0f);
            float f4 = W * 8.5f;
            paint.setTextSize(f4);
            StringBuilder sb = new StringBuilder();
            int length = String.valueOf(i4).length();
            for (int i5 = 0; i5 < length; i5++) {
                sb.append("9");
            }
            float f5 = W * 4.0f;
            float measureText = paint.measureText(sb.toString()) + f5;
            float f6 = W * 18.0f;
            double d2 = max;
            double width = (((cyclesPowerView.getWidth() - measureText) - f6) * 1.0d) / d2;
            float height = (float) ((((cyclesPowerView.getHeight() - f6) - f5) * 1.0d) / i4);
            float height2 = cyclesPowerView.getHeight() - f6;
            paint.setTextAlign(Paint.Align.CENTER);
            double d3 = d2 / 10;
            paint.setStrokeWidth(1.0f);
            paint.setStyle(Paint.Style.FILL);
            int i6 = 0;
            while (true) {
                f = height;
                float f7 = ((int) (r5 * width)) + measureText;
                paint.setColor(Color.parseColor("#888888"));
                canvas2 = canvas4;
                canvas2.drawText(String.valueOf((int) (i6 * d3)), f7, (cyclesPowerView.getHeight() - f6) + f4 + (r15 * 2), paint);
                paint.setColor(Color.parseColor("#40888888"));
                double d4 = d3;
                f2 = f4;
                f3 = W;
                canvas2.drawLine(f7, f5, f7, cyclesPowerView.getHeight() - f6, paint);
                if (i6 == 10) {
                    break;
                }
                i6++;
                height = f;
                W = f3;
                f4 = f2;
                d3 = d4;
                canvas4 = canvas2;
            }
            paint.setStrokeWidth(2.0f);
            paint.setPathEffect(cyclesPowerView.d);
            paint.setTextAlign(Paint.Align.RIGHT);
            ArrayList h2 = i4 > 4400 ? xk1.h(0, 400, 800, 1200, 1600, 2000, 2400, 2800, 3200, 3600, 4000, 4400, Integer.valueOf(i4)) : i4 > 3300 ? xk1.h(0, 400, 800, 1200, 1600, 2000, 2400, 2800, 3200, 3600, 4000, 4400) : xk1.h(0, 300, 600, 900, 1200, 1500, 1800, 2100, 2400, 2700, 3000, 3300);
            if (i4 >= 0) {
                int i7 = 0;
                int i8 = 0;
                while (true) {
                    if (h2.contains(Integer.valueOf(i8)) || (i8 == i4 && i8 - i7 > 100)) {
                        paint.setColor(Color.parseColor("#888888"));
                        if (i8 > 0) {
                            canvas2.drawText(String.valueOf(i8), measureText - (f3 * 3.5f), (f2 / 2.2f) + f5 + ((int) ((i4 - i8) * f)), paint);
                        }
                        paint.setStrokeWidth(i8 == 0 ? 4.0f : 2.0f);
                        if (i8 == 0) {
                            paint.setColor(Color.parseColor("#888888"));
                        } else {
                            paint.setColor(Color.parseColor("#aa888888"));
                        }
                        float f8 = f5 + ((int) ((i4 - i8) * f));
                        canvas2.drawLine(measureText, f8, cyclesPowerView.getWidth() - f6, f8, paint);
                        i7 = i8;
                    }
                    if (i8 == i4) {
                        break;
                    }
                    i8++;
                }
            }
            paint.reset();
            paint.setColor(cyclesPowerView.getColorAccent());
            paint.setAntiAlias(true);
            paint.setStrokeWidth(8.0f);
            paint.setStyle(Paint.Style.FILL);
            paint.setPathEffect(null);
            w81 w81Var = (w81) ww.y2(cyclesPowerView.h);
            int size = w81Var != null ? w81Var.a().size() : 0;
            if (size > 0) {
                ArrayList arrayList = new ArrayList();
                for (int i9 = 0; i9 < size; i9++) {
                    arrayList.add(new Path());
                }
                int size2 = arrayList.size();
                int[] iArr = new int[size2];
                for (int i10 = 0; i10 < size2; i10++) {
                    iArr[i10] = 0;
                }
                Iterator it6 = arrayList.iterator();
                int i11 = 0;
                while (it6.hasNext()) {
                    Object next = it6.next();
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        xk1.A1();
                        throw null;
                    }
                    String valueOf3 = String.valueOf(i11);
                    ArrayList arrayList2 = cyclesPowerView.e;
                    xk1.z(arrayList2, "clusters");
                    Iterator it7 = arrayList2.iterator();
                    int i13 = 0;
                    int i14 = 0;
                    while (it7.hasNext()) {
                        Object next2 = it7.next();
                        int i15 = i14 + 1;
                        if (i14 < 0) {
                            xk1.A1();
                            throw null;
                        }
                        Iterator it8 = it6;
                        String[] strArr = (String[]) next2;
                        int i16 = i12;
                        xk1.z(strArr, "cluster");
                        int length2 = strArr.length;
                        Iterator it9 = it7;
                        int i17 = 0;
                        while (true) {
                            if (i17 >= length2) {
                                str = null;
                                break;
                            }
                            int i18 = length2;
                            str = strArr[i17];
                            if (xk1.g(str, valueOf3)) {
                                break;
                            }
                            i17++;
                            length2 = i18;
                        }
                        if (str != null) {
                            i13 = i14;
                        }
                        i12 = i16;
                        i14 = i15;
                        it6 = it8;
                        it7 = it9;
                    }
                    Object obj2 = cyclesPowerView.f.get(i13);
                    xk1.z(obj2, "colors.get(colorIndex)");
                    iArr[i11] = ((Number) obj2).intValue();
                    i11 = i12;
                    it6 = it6;
                }
                paint.setStyle(Paint.Style.FILL);
                paint.setAlpha(128);
                Iterator it10 = cyclesPowerView.h.iterator();
                while (it10.hasNext()) {
                    w81 w81Var2 = (w81) it10.next();
                    int size3 = w81Var2.a().size();
                    int i19 = 0;
                    while (i19 < size) {
                        Integer num3 = size3 > i19 ? (Integer) (cyclesPowerView.g ? w81Var2.b() : w81Var2.a()).get(i19) : 0;
                        xk1.z(num3, "if (valuesCount > i) {\n …  0\n                    }");
                        int intValue = num3.intValue();
                        w81 w81Var3 = w81Var2;
                        int i20 = size3;
                        float f9 = ((float) (w81Var2.c * width)) + measureText;
                        m00 m00Var3 = m00Var2;
                        if (intValue < h && intValue >= 0) {
                            if (((Path) arrayList.get(i19)).isEmpty()) {
                                ((Path) arrayList.get(i19)).moveTo(f9, height2 - (intValue * f));
                            }
                            float f10 = height2 - (intValue * f);
                            ((Path) arrayList.get(i19)).lineTo(f9, f10);
                            paint.setColor(iArr[i19]);
                            canvas2.drawCircle(f9, f10, 6.0f, paint);
                        }
                        i19++;
                        m00Var2 = m00Var3;
                        w81Var2 = w81Var3;
                        size3 = i20;
                    }
                }
                m00Var = m00Var2;
                paint.setAlpha(255);
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(3.0f);
                Iterator it11 = arrayList.iterator();
                while (it11.hasNext()) {
                    Object next3 = it11.next();
                    int i21 = i2 + 1;
                    if (i2 < 0) {
                        xk1.A1();
                        throw null;
                    }
                    paint.setColor(iArr[i2]);
                    canvas2.drawPath((Path) next3, paint);
                    i2 = i21;
                }
            } else {
                m00Var = m00Var2;
            }
            j40 j40Var = za0.f763a;
            y01 y01Var = a11.f10a;
            r10 r10Var = new r10(cyclesPowerView, null);
            this.g = 1;
            if (q30.L1(y01Var, r10Var, this) == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((s10) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
