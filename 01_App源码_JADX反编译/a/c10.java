package a;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import com.omarea.ui.fps.CpuLoadsView;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class c10 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ CpuLoadsView h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c10(CpuLoadsView cpuLoadsView, kz kzVar) {
        super(2, kzVar);
        this.h = cpuLoadsView;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new c10(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        Canvas canvas;
        float f;
        m00 m00Var;
        int i;
        float f2;
        String str;
        float f3;
        ArrayList arrayList;
        Float valueOf;
        Canvas canvas2;
        float f4;
        m00 m00Var2 = m00.c;
        int i2 = this.g;
        if (i2 == 0) {
            xk1.B1(obj);
            CpuLoadsView cpuLoadsView = this.h;
            cpuLoadsView.p = Bitmap.createBitmap(cpuLoadsView.getWidth(), cpuLoadsView.getHeight(), Bitmap.Config.ARGB_8888);
            Bitmap bitmap = cpuLoadsView.p;
            xk1.x(bitmap);
            Canvas canvas3 = new Canvas(bitmap);
            h81 h81Var = cpuLoadsView.c;
            if (h81Var == null) {
                xk1.C1("storage");
                throw null;
            }
            ArrayList v = h81Var.v(cpuLoadsView.g);
            cpuLoadsView.i = v;
            if (v.size() < 1) {
                m00Var = m00Var2;
            } else {
                Paint paint = cpuLoadsView.e;
                paint.reset();
                paint.setStrokeWidth(2.0f);
                int W = xk1.W(cpuLoadsView, 1.0f);
                float f5 = W;
                float f6 = f5 * 18.0f;
                float f7 = f5 * 4.0f;
                int size = v.size() - 1;
                if (size < 1) {
                    size = 1;
                }
                double d = size / 60.0d;
                double width = (((cpuLoadsView.getWidth() - f6) - f6) * 1.0d) / d;
                Canvas canvas4 = canvas3;
                float height = (float) ((((cpuLoadsView.getHeight() - f6) - f7) * 1.0d) / 100);
                float height2 = cpuLoadsView.getHeight() - f6;
                float f8 = 8.5f * f5;
                paint.setTextSize(f8);
                paint.setTextAlign(Paint.Align.CENTER);
                float f9 = f6;
                double d2 = d / 5;
                paint.setStrokeWidth(1.0f);
                paint.setStyle(Paint.Style.FILL);
                int i3 = 0;
                while (true) {
                    float f10 = ((int) (r5 * width)) + f9;
                    paint.setColor(Color.parseColor("#888888"));
                    cpuLoadsView.d.getClass();
                    Canvas canvas5 = canvas4;
                    canvas5.drawText(mz.q(i3 * d2), f10, (cpuLoadsView.getHeight() - f9) + f8 + (W * 2), paint);
                    paint.setColor(Color.parseColor("#40888888"));
                    float height3 = cpuLoadsView.getHeight() - f9;
                    canvas = canvas5;
                    f = f9;
                    m00Var = m00Var2;
                    int i4 = i3;
                    i = W;
                    canvas5.drawLine(f10, f7, f10, height3, paint);
                    if (i4 == 5) {
                        break;
                    }
                    i3 = i4 + 1;
                    W = i;
                    m00Var2 = m00Var;
                    canvas4 = canvas;
                    f9 = f;
                }
                float f11 = 2.0f;
                paint.setStrokeWidth(2.0f);
                paint.setPathEffect(cpuLoadsView.f);
                paint.setTextAlign(Paint.Align.RIGHT);
                int i5 = 0;
                while (true) {
                    paint.setColor(Color.parseColor("#888888"));
                    if (i5 % 10 == 0) {
                        if (i5 > 0) {
                            f4 = f;
                            canvas2 = canvas;
                            canvas2.drawText(String.valueOf(i5), f4 - (i * 4), (f8 / 2.2f) + f7 + ((int) ((100 - i5) * height)), paint);
                        } else {
                            canvas2 = canvas;
                            f4 = f;
                        }
                        paint.setStrokeWidth(i5 == 0 ? 4.0f : f11);
                        if (i5 == 0) {
                            paint.setColor(Color.parseColor("#888888"));
                        } else {
                            paint.setColor(Color.parseColor("#aa888888"));
                        }
                        float f12 = f7 + ((int) ((100 - i5) * height));
                        canvas = canvas2;
                        f2 = f4;
                        canvas2.drawLine(f4, f12, cpuLoadsView.getWidth() - f4, f12, paint);
                    } else {
                        f2 = f;
                    }
                    if (i5 == 100) {
                        break;
                    }
                    i5++;
                    f = f2;
                    f11 = 2.0f;
                }
                paint.reset();
                paint.setColor(cpuLoadsView.getColorAccent());
                double d3 = 0.0d;
                while (((Iterable) ww.w2(v)).iterator().hasNext()) {
                    d3 += ((Number) r5.next()).floatValue();
                }
                float f13 = height2 - (((float) d3) * height);
                paint.setAntiAlias(true);
                paint.setStrokeWidth(6.0f);
                paint.setStyle(Paint.Style.FILL);
                paint.setPathEffect(null);
                ArrayList arrayList2 = cpuLoadsView.m;
                if (!arrayList2.contains(-1)) {
                    paint.setColor(cpuLoadsView.n);
                    Iterator it = v.iterator();
                    float f14 = f2;
                    float f15 = f13;
                    int i6 = 0;
                    while (it.hasNext()) {
                        ArrayList arrayList3 = (ArrayList) it.next();
                        float f16 = ((float) ((i6 / 60.0f) * width)) + f2;
                        xk1.z(arrayList3, "sample");
                        double d4 = 0.0d;
                        for (Iterator it2 = arrayList3.iterator(); it2.hasNext(); it2 = it2) {
                            d4 += ((Number) it2.next()).floatValue();
                            i6 = i6;
                        }
                        float size2 = height2 - ((float) (height * (d4 / arrayList3.size())));
                        canvas.drawLine(f14, f15, f16, size2, paint);
                        i6++;
                        arrayList2 = arrayList2;
                        f15 = size2;
                        f14 = f16;
                    }
                }
                ArrayList arrayList4 = arrayList2;
                ArrayList arrayList5 = (ArrayList) ww.y2(v);
                int size3 = arrayList5 != null ? arrayList5.size() : 0;
                if (size3 + 1 > 0) {
                    ArrayList arrayList6 = new ArrayList();
                    for (int i7 = 0; i7 < size3; i7++) {
                        Path path = new Path();
                        if (arrayList5 == null || (valueOf = (Float) arrayList5.get(i7)) == null) {
                            valueOf = Float.valueOf(0.0f);
                        }
                        path.moveTo(f2, height2 - (valueOf.floatValue() * height));
                        arrayList6.add(path);
                    }
                    Iterator it3 = v.iterator();
                    int i8 = 0;
                    while (it3.hasNext()) {
                        ArrayList arrayList7 = (ArrayList) it3.next();
                        ArrayList arrayList8 = arrayList6;
                        int i9 = i8;
                        float f17 = ((float) ((i8 / 60.0f) * width)) + f2;
                        int i10 = 0;
                        while (i10 < size3) {
                            if (arrayList4.contains(Integer.valueOf(i10))) {
                                f3 = f2;
                                arrayList = arrayList8;
                            } else {
                                Object obj2 = arrayList7.get(i10);
                                f3 = f2;
                                xk1.z(obj2, "sample[i]");
                                float floatValue = height2 - (((Number) obj2).floatValue() * height);
                                arrayList = arrayList8;
                                ((Path) arrayList.get(i10)).lineTo(f17, floatValue);
                            }
                            i10++;
                            arrayList8 = arrayList;
                            f2 = f3;
                        }
                        i8 = i9 + 1;
                        arrayList6 = arrayList8;
                    }
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeWidth(3.0f);
                    Iterator it4 = arrayList6.iterator();
                    int i11 = 0;
                    while (it4.hasNext()) {
                        Object next = it4.next();
                        int i12 = i11 + 1;
                        if (i11 < 0) {
                            xk1.A1();
                            throw null;
                        }
                        Path path2 = (Path) next;
                        String valueOf2 = String.valueOf(i11);
                        ArrayList arrayList9 = cpuLoadsView.k;
                        xk1.z(arrayList9, "clusters");
                        Iterator it5 = arrayList9.iterator();
                        int i13 = 0;
                        int i14 = 0;
                        while (it5.hasNext()) {
                            Object next2 = it5.next();
                            int i15 = i14 + 1;
                            if (i14 < 0) {
                                xk1.A1();
                                throw null;
                            }
                            String[] strArr = (String[]) next2;
                            xk1.z(strArr, "cluster");
                            int length = strArr.length;
                            int i16 = 0;
                            while (true) {
                                if (i16 >= length) {
                                    str = null;
                                    break;
                                }
                                str = strArr[i16];
                                if (xk1.g(str, valueOf2)) {
                                    break;
                                }
                                i16++;
                            }
                            if (str != null) {
                                i13 = i14;
                            }
                            i14 = i15;
                        }
                        Object obj3 = cpuLoadsView.o.get(i13);
                        xk1.z(obj3, "colors.get(colorIndex)");
                        paint.setColor(((Number) obj3).intValue());
                        paint.setStrokeWidth(i13 + 1.0f);
                        canvas.drawPath(path2, paint);
                        i11 = i12;
                    }
                }
            }
            j40 j40Var = za0.f763a;
            y01 y01Var = a11.f10a;
            b10 b10Var = new b10(cpuLoadsView, null);
            this.g = 1;
            m00 m00Var3 = m00Var;
            if (q30.L1(y01Var, b10Var, this) == m00Var3) {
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
        return ((c10) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
