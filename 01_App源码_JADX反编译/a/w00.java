package a;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import com.omarea.ui.fps.CpuFrequencyView;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class w00 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ CpuFrequencyView h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w00(CpuFrequencyView cpuFrequencyView, kz kzVar) {
        super(2, kzVar);
        this.h = cpuFrequencyView;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new w00(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var;
        float f;
        double d;
        int i;
        String str;
        m00 m00Var2 = m00.c;
        int i2 = this.g;
        if (i2 == 0) {
            xk1.B1(obj);
            CpuFrequencyView cpuFrequencyView = this.h;
            cpuFrequencyView.m = Bitmap.createBitmap(cpuFrequencyView.getWidth(), cpuFrequencyView.getHeight(), Bitmap.Config.ARGB_8888);
            Bitmap bitmap = cpuFrequencyView.m;
            xk1.x(bitmap);
            Canvas canvas = new Canvas(bitmap);
            h81 h81Var = cpuFrequencyView.c;
            if (h81Var == null) {
                xk1.C1("storage");
                throw null;
            }
            ArrayList t = h81Var.t(cpuFrequencyView.g);
            cpuFrequencyView.n = t;
            if (t.size() < 1) {
                m00Var = m00Var2;
            } else {
                Paint paint = cpuFrequencyView.e;
                paint.reset();
                paint.setStrokeWidth(2.0f);
                int size = t.size() - 1;
                if (size < 1) {
                    size = 1;
                }
                double d2 = size / 60.0d;
                Iterator it = t.iterator();
                int i3 = 2100;
                while (it.hasNext()) {
                    Iterator it2 = ((ArrayList) it.next()).iterator();
                    while (it2.hasNext()) {
                        Integer num = (Integer) it2.next();
                        xk1.z(num, "value");
                        if (num.intValue() > i3) {
                            i3 = num.intValue();
                        }
                    }
                }
                float W = xk1.W(cpuFrequencyView, 1.0f);
                float f2 = 8.5f * W;
                paint.setTextSize(f2);
                StringBuilder sb = new StringBuilder();
                int length = String.valueOf(i3).length();
                for (int i4 = 0; i4 < length; i4++) {
                    sb.append("9");
                }
                float f3 = W * 4.0f;
                float measureText = paint.measureText(sb.toString()) + f3;
                float f4 = 18.0f * W;
                m00Var = m00Var2;
                double width = (((cpuFrequencyView.getWidth() - measureText) - f4) * 1.0d) / d2;
                float height = (float) ((((cpuFrequencyView.getHeight() - f4) - f3) * 1.0d) / i3);
                float height2 = cpuFrequencyView.getHeight() - f4;
                paint.setTextAlign(Paint.Align.CENTER);
                int i5 = i3;
                double d3 = d2 / 5;
                paint.setStrokeWidth(1.0f);
                paint.setStyle(Paint.Style.FILL);
                int i6 = 0;
                while (true) {
                    float f5 = ((int) (r5 * width)) + measureText;
                    paint.setColor(Color.parseColor("#888888"));
                    cpuFrequencyView.d.getClass();
                    canvas.drawText(mz.q(i6 * d3), f5, (cpuFrequencyView.getHeight() - f4) + f2 + (r9 * 2), paint);
                    paint.setColor(Color.parseColor("#40888888"));
                    f = f2;
                    d = width;
                    i = i5;
                    canvas.drawLine(f5, f3, f5, cpuFrequencyView.getHeight() - f4, paint);
                    if (i6 == 5) {
                        break;
                    }
                    i6++;
                    i5 = i;
                    f2 = f;
                    width = d;
                }
                paint.setStrokeWidth(2.0f);
                paint.setPathEffect(cpuFrequencyView.f);
                paint.setTextAlign(Paint.Align.RIGHT);
                ArrayList h = i > 4400 ? xk1.h(0, 400, 800, 1200, 1600, 2000, 2400, 2800, 3200, 3600, 4000, 4400, Integer.valueOf(i)) : i > 3300 ? xk1.h(0, 400, 800, 1200, 1600, 2000, 2400, 2800, 3200, 3600, 4000, 4400) : xk1.h(0, 300, 600, 900, 1200, 1500, 1800, 2100, 2400, 2700, 3000, 3300);
                if (i >= 0) {
                    int i7 = 0;
                    int i8 = 0;
                    while (true) {
                        if (h.contains(Integer.valueOf(i8)) || (i8 == i && i8 - i7 > 100)) {
                            paint.setColor(Color.parseColor("#888888"));
                            if (i8 > 0) {
                                canvas.drawText(String.valueOf(i8), measureText - (W * 3.5f), (f / 2.2f) + ((int) ((i - i8) * height)) + f3, paint);
                            }
                            paint.setStrokeWidth(i8 == 0 ? 4.0f : 2.0f);
                            if (i8 == 0) {
                                paint.setColor(Color.parseColor("#888888"));
                            } else {
                                paint.setColor(Color.parseColor("#aa888888"));
                            }
                            float f6 = f3 + ((int) ((i - i8) * height));
                            canvas.drawLine(measureText, f6, cpuFrequencyView.getWidth() - f4, f6, paint);
                            i7 = i8;
                        }
                        if (i8 == i) {
                            break;
                        }
                        i8++;
                    }
                }
                paint.reset();
                paint.setColor(cpuFrequencyView.getColorAccent());
                paint.setAntiAlias(true);
                paint.setStrokeWidth(8.0f);
                paint.setStyle(Paint.Style.FILL);
                paint.setPathEffect(null);
                ArrayList arrayList = (ArrayList) ww.y2(t);
                int size2 = arrayList != null ? arrayList.size() : 0;
                if (size2 > 0) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i9 = 0; i9 < size2; i9++) {
                        Path path = new Path();
                        xk1.x(arrayList);
                        path.moveTo(measureText, height2 - (((Number) arrayList.get(i9)).floatValue() * height));
                        arrayList2.add(path);
                    }
                    Iterator it3 = t.iterator();
                    int i10 = 0;
                    while (it3.hasNext()) {
                        ArrayList arrayList3 = (ArrayList) it3.next();
                        float f7 = ((float) ((i10 / 60.0f) * d)) + measureText;
                        int i11 = 0;
                        while (i11 < size2) {
                            if (!cpuFrequencyView.k.contains(Integer.valueOf(i11))) {
                                xk1.z(arrayList3.size() > i11 ? (Integer) arrayList3.get(i11) : 0, "if (sample.size > i) {\n …                        }");
                                ((Path) arrayList2.get(i11)).lineTo(f7, height2 - (r10.intValue() * height));
                            }
                            i11++;
                        }
                        i10++;
                    }
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeWidth(3.0f);
                    Iterator it4 = arrayList2.iterator();
                    int i12 = 0;
                    while (it4.hasNext()) {
                        Object next = it4.next();
                        int i13 = i12 + 1;
                        if (i12 < 0) {
                            xk1.A1();
                            throw null;
                        }
                        Path path2 = (Path) next;
                        String valueOf = String.valueOf(i12);
                        ArrayList arrayList4 = cpuFrequencyView.j;
                        xk1.z(arrayList4, "clusters");
                        Iterator it5 = arrayList4.iterator();
                        int i14 = 0;
                        int i15 = 0;
                        while (it5.hasNext()) {
                            Object next2 = it5.next();
                            int i16 = i15 + 1;
                            if (i15 < 0) {
                                xk1.A1();
                                throw null;
                            }
                            String[] strArr = (String[]) next2;
                            xk1.z(strArr, "cluster");
                            int length2 = strArr.length;
                            int i17 = 0;
                            while (true) {
                                if (i17 >= length2) {
                                    str = null;
                                    break;
                                }
                                str = strArr[i17];
                                if (xk1.g(str, valueOf)) {
                                    break;
                                }
                                i17++;
                            }
                            if (str != null) {
                                i14 = i15;
                            }
                            i15 = i16;
                        }
                        Object obj2 = cpuFrequencyView.l.get(i14);
                        xk1.z(obj2, "colors.get(colorIndex)");
                        paint.setColor(((Number) obj2).intValue());
                        paint.setStrokeWidth(i14 + 1.0f);
                        canvas.drawPath(path2, paint);
                        i12 = i13;
                    }
                }
            }
            j40 j40Var = za0.f763a;
            y01 y01Var = a11.f10a;
            v00 v00Var = new v00(cpuFrequencyView, null);
            this.g = 1;
            Object L1 = q30.L1(y01Var, v00Var, this);
            m00 m00Var3 = m00Var;
            if (L1 == m00Var3) {
                return m00Var3;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((w00) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
