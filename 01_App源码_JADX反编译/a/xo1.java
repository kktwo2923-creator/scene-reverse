package a;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import com.omarea.ui.fps.ThreadCPUView;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class xo1 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ThreadCPUView h;
    public final /* synthetic */ long i;
    public final /* synthetic */ int j;
    public final /* synthetic */ String k;
    public final /* synthetic */ List l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xo1(ThreadCPUView threadCPUView, long j, int i, String str, List list, kz kzVar) {
        super(2, kzVar);
        this.h = threadCPUView;
        this.i = j;
        this.j = i;
        this.k = str;
        this.l = list;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new xo1(this.h, this.i, this.j, this.k, this.l, kzVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:187:0x0586 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:188:? A[RETURN, SYNTHETIC] */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        m00 m00Var;
        ur1 ur1Var;
        float f;
        int i;
        int i2;
        float f2;
        int i3;
        Integer num;
        String str;
        ThreadCPUView threadCPUView;
        Iterator it;
        int i4;
        double d;
        Iterator it2;
        int i5;
        float f3;
        m00 m00Var2 = m00.c;
        int i6 = this.g;
        ur1 ur1Var2 = ur1.f627a;
        if (i6 != 0) {
            if (i6 == 1) {
                xk1.B1(obj);
                return ur1Var2;
            }
            if (i6 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
            return ur1Var2;
        }
        xk1.B1(obj);
        ThreadCPUView threadCPUView2 = this.h;
        if (threadCPUView2.k == this.i) {
            fp1 fp1Var = threadCPUView2.l;
            if (fp1Var.f159a == this.j && xk1.g(fp1Var.a(), this.k)) {
                List list = this.l;
                threadCPUView2.e = list;
                int G0 = xk1.G0(sq.Y1(list, 10));
                if (G0 < 16) {
                    G0 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(G0);
                for (Object obj2 : list) {
                    linkedHashMap.put(new Long(((ep1) obj2).b), obj2);
                }
                threadCPUView2.p = linkedHashMap;
                threadCPUView2.s = Bitmap.createBitmap(threadCPUView2.getWidth(), threadCPUView2.getHeight(), Bitmap.Config.ARGB_8888);
                if (!threadCPUView2.e.isEmpty()) {
                    Bitmap bitmap = threadCPUView2.s;
                    xk1.x(bitmap);
                    Canvas canvas = new Canvas(bitmap);
                    if (!threadCPUView2.e.isEmpty() && threadCPUView2.n >= 1) {
                        Paint paint = threadCPUView2.i;
                        paint.reset();
                        paint.setStrokeWidth(2.0f);
                        int i7 = threadCPUView2.n - 1;
                        if (i7 < 1) {
                            i7 = 1;
                        }
                        double d2 = i7 / 60.0d;
                        float W = xk1.W(threadCPUView2, 1.0f);
                        float f4 = W * 1.0f;
                        float f5 = W * 7.5f;
                        paint.setTextSize(f5);
                        float f6 = W * 10.0f;
                        float f7 = W * 9.0f;
                        float f8 = W * 0.0f;
                        double width = (((threadCPUView2.getWidth() - f6) - f6) * 1.0d) / d2;
                        m00Var = m00Var2;
                        float height = (float) ((((threadCPUView2.getHeight() - f7) - f8) * 1.0d) / 100);
                        paint.setTextAlign(Paint.Align.CENTER);
                        float height2 = threadCPUView2.getHeight() - f7;
                        double d3 = d2 / 5;
                        paint.setStrokeWidth(1.0f);
                        paint.setStyle(Paint.Style.FILL);
                        int i8 = 0;
                        while (true) {
                            float f9 = ((int) (r10 * width)) + f6;
                            paint.setColor(Color.parseColor("#a0888888"));
                            threadCPUView2.h.getClass();
                            canvas.drawText(mz.q(i8 * d3), f9, (threadCPUView2.getHeight() - f7) + f5 + 2, paint);
                            paint.setColor(Color.parseColor("#40888888"));
                            int i9 = i8;
                            double d4 = d3;
                            float f10 = f5;
                            f = W;
                            canvas.drawLine(f9, f8, f9, threadCPUView2.getHeight() - f7, paint);
                            if (i9 == 5) {
                                break;
                            }
                            i8 = i9 + 1;
                            f5 = f10;
                            W = f;
                            d3 = d4;
                        }
                        paint.setStrokeWidth(2.0f);
                        paint.setPathEffect(threadCPUView2.j);
                        paint.setTextAlign(Paint.Align.RIGHT);
                        ArrayList h = xk1.h(0, 25, 50, 75, 100);
                        int i10 = 0;
                        while (true) {
                            if (h.contains(Integer.valueOf(i10))) {
                                paint.setColor(Color.parseColor("#80888888"));
                                float f11 = f8 + ((int) ((100 - i10) * height));
                                canvas.drawLine(f6, f11, threadCPUView2.getWidth() - f6, f11, paint);
                            }
                            if (i10 == 100) {
                                break;
                            }
                            i10++;
                        }
                        paint.reset();
                        paint.setColor(threadCPUView2.getColorAccent());
                        paint.setAntiAlias(true);
                        paint.setStrokeWidth(5.0f);
                        paint.setStyle(Paint.Style.FILL);
                        paint.setPathEffect(null);
                        paint.setStrokeWidth(f * 1.2f);
                        ep1 ep1Var = (ep1) ww.w2(threadCPUView2.e);
                        fp1 fp1Var2 = threadCPUView2.l;
                        double d5 = fp1Var2.c;
                        double d6 = fp1Var2.e;
                        int color = threadCPUView2.getContext().getColor((d5 > 90.0d || (d5 > 86.0d && d6 > 95.0d)) ? R.color.color_load_full : (d5 > 80.0d || (d5 > 75.0d && d6 > 90.0d)) ? R.color.color_load_very_high : (d5 > 70.0d || (d5 > 60.0d && d6 > 80.0d)) ? R.color.color_load_high : (d5 > 50.0d || (d5 > 35.0d && d6 > 65.0d)) ? R.color.color_load_mid : (d5 > 25.0d || (d5 > 15.0d && d6 > 35.0d)) ? R.color.color_load_low : R.color.color_load_none);
                        paint.setColor(color);
                        Path path = new Path();
                        Integer num2 = (Integer) threadCPUView2.m.get(Long.valueOf(ep1Var.b));
                        int intValue = num2 != null ? num2.intValue() : 0;
                        float f12 = ((float) ((intValue / 60.0f) * width)) + f6;
                        double d7 = height;
                        float f13 = height2 - ((float) (ep1Var.i * d7));
                        if (intValue > 0) {
                            canvas.drawCircle(f12, f13, f, paint);
                        }
                        ep1 ep1Var2 = (ep1) ww.D2(threadCPUView2.e);
                        Integer num3 = (Integer) threadCPUView2.m.get(Long.valueOf(ep1Var2.b));
                        if (num3 != null) {
                            i2 = num3.intValue();
                            i = 1;
                        } else {
                            i = 1;
                            i2 = threadCPUView2.n - 1;
                        }
                        if (i2 < threadCPUView2.n - i) {
                            canvas.drawCircle(((float) ((i2 / 60.0f) * width)) + f6, height2 - ((float) (ep1Var2.i * d7)), f, paint);
                        }
                        path.moveTo(f12, f13);
                        Iterator it3 = threadCPUView2.e.iterator();
                        int i11 = -1;
                        while (it3.hasNext()) {
                            ep1 ep1Var3 = (ep1) it3.next();
                            ThreadCPUView threadCPUView3 = threadCPUView2;
                            ur1 ur1Var3 = ur1Var2;
                            Integer num4 = (Integer) threadCPUView2.m.get(Long.valueOf(ep1Var3.b));
                            if (num4 != null) {
                                int intValue2 = num4.intValue();
                                if (i11 < 0 || intValue2 - i11 <= 2) {
                                    it2 = it3;
                                    i5 = color;
                                    f3 = height2;
                                } else {
                                    it2 = it3;
                                    i5 = color;
                                    f3 = height2;
                                    float f14 = (float) (f3 - (0.0d * d7));
                                    path.lineTo(((float) ((i11 / 60.0f) * width)) + f6, f14);
                                    path.lineTo(((float) (((intValue2 - 1) / 60.0f) * width)) + f6, f14);
                                }
                                path.lineTo(((float) ((intValue2 / 60.0f) * width)) + f6, (float) (f3 - (ep1Var3.i * d7)));
                                color = i5;
                                i11 = intValue2;
                                ur1Var2 = ur1Var3;
                                threadCPUView2 = threadCPUView3;
                                it3 = it2;
                                height2 = f3;
                            } else {
                                ur1Var2 = ur1Var3;
                                threadCPUView2 = threadCPUView3;
                            }
                        }
                        int i12 = color;
                        ur1Var = ur1Var2;
                        float f15 = height2;
                        paint.setStyle(Paint.Style.STROKE);
                        canvas.drawPath(path, paint);
                        paint.setColor(Color.argb(140, Color.red(i12), Color.green(i12), Color.blue(i12)));
                        paint.setStrokeWidth(0.8f * f);
                        Path path2 = new Path();
                        ThreadCPUView threadCPUView4 = threadCPUView2;
                        Iterator it4 = threadCPUView4.e.iterator();
                        int i13 = -1;
                        while (it4.hasNext()) {
                            ep1 ep1Var4 = (ep1) it4.next();
                            Integer num5 = (Integer) threadCPUView4.m.get(Long.valueOf(ep1Var4.b));
                            if (num5 != null) {
                                int intValue3 = num5.intValue();
                                if (i13 >= 0 && intValue3 - i13 > 2) {
                                    path2.lineTo(((float) ((i13 / 60.0f) * width)) + f6, f15);
                                    path2.lineTo(((float) (((intValue3 - 1) / 60.0f) * width)) + f6, f15);
                                }
                                float f16 = ((float) ((intValue3 / 60.0f) * width)) + f6;
                                double d8 = width;
                                long j = ep1Var4.e;
                                if (j > 0) {
                                    threadCPUView = threadCPUView4;
                                    it = it4;
                                    i4 = intValue3;
                                    d = ((ep1Var4.f + ep1Var4.g) * 100.0d) / j;
                                    if (d < 0.0d) {
                                        d = 0.0d;
                                    } else if (d > 100.0d) {
                                        d = 100.0d;
                                    }
                                } else {
                                    threadCPUView = threadCPUView4;
                                    it = it4;
                                    i4 = intValue3;
                                    d = ep1Var4.i;
                                }
                                float f17 = f15 - ((float) (d * d7));
                                if (i13 < 0) {
                                    path2.moveTo(f16, f17);
                                } else {
                                    path2.lineTo(f16, f17);
                                }
                                it4 = it;
                                i13 = i4;
                                threadCPUView4 = threadCPUView;
                                width = d8;
                            }
                        }
                        ThreadCPUView threadCPUView5 = threadCPUView4;
                        double d9 = width;
                        canvas.drawPath(path2, paint);
                        paint.reset();
                        paint.setStyle(Paint.Style.FILL);
                        int i14 = 0;
                        paint.setAntiAlias(false);
                        int parseColor = Color.parseColor("#80888888");
                        threadCPUView2 = threadCPUView5;
                        int i15 = -1;
                        for (ep1 ep1Var5 : threadCPUView2.e) {
                            Integer num6 = (Integer) threadCPUView2.m.get(Long.valueOf(ep1Var5.b));
                            if (num6 != null) {
                                int intValue4 = num6.intValue();
                                float f18 = ((float) ((intValue4 / 60.0f) * d9)) + f6;
                                float f19 = ((float) (((intValue4 + 1) / 60.0f) * d9)) + f6;
                                if (i15 < 0 || intValue4 - i15 <= 1) {
                                    f2 = f15;
                                } else {
                                    paint.setColor(parseColor);
                                    f2 = f15;
                                    canvas.drawRect(((float) (((i15 + 1) / 60.0f) * d9)) + f6, f15 - f4, f18, f15, paint);
                                }
                                String valueOf = String.valueOf(ep1Var5.d);
                                ArrayList arrayList = threadCPUView2.q;
                                xk1.z(arrayList, "clusters");
                                Iterator it5 = arrayList.iterator();
                                int i16 = i14;
                                int i17 = -1;
                                while (it5.hasNext()) {
                                    Object next = it5.next();
                                    int i18 = i16 + 1;
                                    if (i16 < 0) {
                                        xk1.A1();
                                        throw null;
                                    }
                                    String[] strArr = (String[]) next;
                                    xk1.z(strArr, "cluster");
                                    int length = strArr.length;
                                    int i19 = i14;
                                    while (true) {
                                        if (i19 >= length) {
                                            str = null;
                                            break;
                                        }
                                        str = strArr[i19];
                                        if (xk1.g(str, valueOf)) {
                                            break;
                                        }
                                        i19++;
                                    }
                                    if (str != null) {
                                        i17 = i16;
                                    }
                                    i16 = i18;
                                    i14 = 0;
                                }
                                if (i17 < 0 || (num = (Integer) ww.z2(threadCPUView2.r, i17)) == null) {
                                    i3 = parseColor;
                                } else {
                                    int intValue5 = num.intValue();
                                    i3 = Color.argb(128, Color.red(intValue5), Color.green(intValue5), Color.blue(intValue5));
                                }
                                paint.setColor(i3);
                                canvas.drawRect(f18, f2 - f4, f19, f2, paint);
                                i15 = intValue4;
                                f15 = f2;
                                i14 = 0;
                            }
                        }
                        j40 j40Var = za0.f763a;
                        y01 y01Var = a11.f10a;
                        wo1 wo1Var = new wo1(threadCPUView2, null);
                        this.g = 2;
                        Object L1 = q30.L1(y01Var, wo1Var, this);
                        m00 m00Var3 = m00Var;
                        return L1 != m00Var3 ? m00Var3 : ur1Var;
                    }
                }
                m00Var = m00Var2;
                ur1Var = ur1Var2;
                j40 j40Var2 = za0.f763a;
                y01 y01Var2 = a11.f10a;
                wo1 wo1Var2 = new wo1(threadCPUView2, null);
                this.g = 2;
                Object L12 = q30.L1(y01Var2, wo1Var2, this);
                m00 m00Var32 = m00Var;
                if (L12 != m00Var32) {
                }
            }
        }
        j40 j40Var3 = za0.f763a;
        y01 y01Var3 = a11.f10a;
        vo1 vo1Var = new vo1(threadCPUView2, null);
        this.g = 1;
        return q30.L1(y01Var3, vo1Var, this) == m00Var2 ? m00Var2 : ur1Var2;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((xo1) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
