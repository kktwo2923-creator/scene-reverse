package a;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import com.omarea.ui.fps.GpuLoadView;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class qt0 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ GpuLoadView h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qt0(GpuLoadView gpuLoadView, kz kzVar) {
        super(2, kzVar);
        this.h = gpuLoadView;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new qt0(this.h, kzVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x02d9, code lost:
    
        if ((r9 - r5) <= r33) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0575 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0345 A[LOOP:2: B:41:0x02c2->B:48:0x0345, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0358 A[EDGE_INSN: B:49:0x0358->B:50:0x0358 BREAK  A[LOOP:2: B:41:0x02c2->B:48:0x0345], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0399 A[LOOP:3: B:51:0x0391->B:53:0x0399, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x04e9 A[LOOP:4: B:63:0x0464->B:75:0x04e9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x04f7 A[EDGE_INSN: B:76:0x04f7->B:77:0x04f7 BREAK  A[LOOP:4: B:63:0x0464->B:75:0x04e9], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0579  */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        m00 m00Var;
        float f;
        Canvas canvas;
        int i;
        float f2;
        int i2;
        ArrayList h;
        ArrayList h2;
        DashPathEffect dashPathEffect;
        float f3;
        Iterator it;
        h81 h81Var;
        int i3;
        ArrayList arrayList;
        char c;
        float f4;
        int i4;
        int i5;
        int i6;
        float f5;
        ArrayList arrayList2;
        int i7;
        Object L1;
        m00 m00Var2;
        m00 m00Var3 = m00.c;
        int i8 = this.g;
        int i9 = 1;
        if (i8 == 0) {
            xk1.B1(obj);
            GpuLoadView gpuLoadView = this.h;
            gpuLoadView.l = Bitmap.createBitmap(gpuLoadView.getWidth(), gpuLoadView.getHeight(), Bitmap.Config.ARGB_8888);
            Bitmap bitmap = gpuLoadView.l;
            xk1.x(bitmap);
            Canvas canvas2 = new Canvas(bitmap);
            h81 h81Var2 = gpuLoadView.c;
            if (h81Var2 == null) {
                xk1.C1("storage");
                throw null;
            }
            ArrayList H = h81Var2.H(gpuLoadView.g);
            gpuLoadView.m = H;
            if (H.size() < 1) {
                m00Var = m00Var3;
            } else {
                Paint paint = gpuLoadView.e;
                paint.reset();
                paint.setStrokeWidth(2.0f);
                int size = H.size() - 1;
                if (size < 1) {
                    size = 1;
                }
                double d = size / 60.0d;
                Object F2 = ww.F2(H);
                xk1.x(F2);
                int intValue = ((Number) F2).intValue();
                int i10 = intValue <= 600 ? 600 : ((intValue / 100) * 100) + (intValue % 100 > 0 ? 100 : 0);
                int W = xk1.W(gpuLoadView, 1.0f);
                float f6 = W;
                float f7 = f6 * 8.5f;
                paint.setTextSize(f7);
                StringBuilder sb = new StringBuilder();
                int i11 = 0;
                for (int length = String.valueOf(i10).length(); i11 < length; length = length) {
                    sb.append("9");
                    i11++;
                }
                float f8 = f6 * 4.0f;
                float measureText = paint.measureText(sb.toString()) + f8;
                float f9 = f6 * 18.0f;
                m00Var = m00Var3;
                double width = (((gpuLoadView.getWidth() - measureText) - f9) * 1.0d) / d;
                Canvas canvas3 = canvas2;
                float height = (float) ((((gpuLoadView.getHeight() - f9) - f8) * 1.0d) / i10);
                float height2 = gpuLoadView.getHeight() - f9;
                paint.setTextAlign(Paint.Align.CENTER);
                int i12 = i10;
                double d2 = d / 5;
                paint.setStrokeWidth(1.0f);
                paint.setStyle(Paint.Style.FILL);
                int i13 = 0;
                while (true) {
                    float f10 = ((int) (r5 * width)) + measureText;
                    paint.setColor(Color.parseColor("#888888"));
                    gpuLoadView.d.getClass();
                    f = W * 2;
                    canvas = canvas3;
                    canvas.drawText(mz.q(i13 * d2), f10, (gpuLoadView.getHeight() - f9) + f7 + f, paint);
                    paint.setColor(Color.parseColor("#40888888"));
                    i = i12;
                    f2 = measureText;
                    i2 = 100;
                    canvas.drawLine(f10, f8, f10, gpuLoadView.getHeight() - f9, paint);
                    if (i13 == 5) {
                        break;
                    }
                    i13++;
                    canvas3 = canvas;
                    i12 = i;
                    measureText = f2;
                }
                paint.setStrokeWidth(2.0f);
                DashPathEffect dashPathEffect2 = gpuLoadView.f;
                paint.setPathEffect(dashPathEffect2);
                paint.setTextAlign(Paint.Align.RIGHT);
                if (i > 1600) {
                    h2 = xk1.h(0, 200, 400, 600, 800, 1000, 1200, 1400, 1600, 1800, 2000);
                } else if (i > 1200) {
                    h2 = xk1.h(0, 150, 300, 450, 600, 750, 900, 1050, 1200, 1350, 1500);
                } else {
                    h = xk1.h(0, 100, 200, 300, 400, 500, 600, 700, 800, 900, 1000, 1100);
                    if (i < 0) {
                        int i14 = 0;
                        int i15 = 0;
                        while (true) {
                            paint.setColor(Color.parseColor("#888888"));
                            if (!h.contains(Integer.valueOf(i15))) {
                                if (i15 == i) {
                                }
                                dashPathEffect = dashPathEffect2;
                                arrayList2 = h;
                                f3 = f2;
                                i7 = i15;
                                if (i7 != i) {
                                    break;
                                }
                                i15 = i7 + 1;
                                f2 = f3;
                                h = arrayList2;
                                dashPathEffect2 = dashPathEffect;
                                i2 = 100;
                            }
                            if (i15 > 0) {
                                f5 = f2;
                                canvas.drawText(String.valueOf(i15), f5 - f, (f7 / 2.2f) + f8 + ((int) ((i - i15) * height)), paint);
                            } else {
                                f5 = f2;
                            }
                            paint.setStrokeWidth(i15 == 0 ? 4.0f : 2.0f);
                            if (i15 == 0) {
                                paint.setColor(Color.parseColor("#888888"));
                            } else {
                                paint.setColor(Color.parseColor("#aa888888"));
                            }
                            float f11 = f8 + ((int) ((i - i15) * height));
                            arrayList2 = h;
                            f3 = f5;
                            dashPathEffect = dashPathEffect2;
                            i7 = i15;
                            canvas.drawLine(f5, f11, gpuLoadView.getWidth() - f9, f11, paint);
                            i14 = i7;
                            if (i7 != i) {
                            }
                        }
                    } else {
                        dashPathEffect = dashPathEffect2;
                        f3 = f2;
                    }
                    paint.reset();
                    paint.setColor(gpuLoadView.j);
                    paint.setAntiAlias(true);
                    paint.setStrokeWidth(8.0f);
                    paint.setStyle(Paint.Style.FILL);
                    paint.setPathEffect(null);
                    Integer num = (Integer) ww.y2(H);
                    Path path = new Path();
                    xk1.x(num);
                    path.moveTo(f3, height2 - (num.intValue() * height));
                    it = H.iterator();
                    int i16 = 0;
                    while (it.hasNext()) {
                        path.lineTo(((float) ((i16 / 60.0f) * width)) + f3, height2 - (((Integer) it.next()).intValue() * height));
                        i16++;
                    }
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeWidth(4.0f);
                    canvas.drawPath(path, paint);
                    h81Var = gpuLoadView.c;
                    if (h81Var != null) {
                        xk1.C1("storage");
                        throw null;
                    }
                    ArrayList I = h81Var.I(gpuLoadView.g);
                    gpuLoadView.n = I;
                    i9 = 1;
                    if (I.size() >= 1) {
                        paint.reset();
                        paint.setStrokeWidth(2.0f);
                        float W2 = xk1.W(gpuLoadView, 1.0f);
                        float f12 = 18.0f * W2;
                        float f13 = W2 * 4.0f;
                        int size2 = I.size() - 1;
                        if (size2 < 1) {
                            size2 = 1;
                        }
                        int width2 = gpuLoadView.getWidth();
                        double width3 = (((gpuLoadView.getWidth() - f3) - f12) * 1.0d) / (size2 / 60.0d);
                        float height3 = (float) ((((gpuLoadView.getHeight() - f12) - f13) * 1.0d) / 100);
                        float height4 = gpuLoadView.getHeight() - f12;
                        float f14 = W2 * 8.5f;
                        paint.setTextSize(f14);
                        char c2 = 0;
                        paint.setStrokeWidth(2.0f);
                        paint.setPathEffect(dashPathEffect);
                        paint.setTextAlign(Paint.Align.LEFT);
                        ArrayList h3 = xk1.h(50, 75, 90, 100);
                        paint.setColor(Color.parseColor("#4087d3ff"));
                        int i17 = 0;
                        while (true) {
                            if (h3.contains(Integer.valueOf(i17))) {
                                paint.setColor(Color.parseColor("#808080"));
                                if (i17 > 0) {
                                    arrayList = h3;
                                    canvas.drawText(String.valueOf(i17), (width2 - f12) + 8, (f14 / 2.2f) + ((int) ((100 - i17) * height3)) + f13, paint);
                                } else {
                                    arrayList = h3;
                                }
                                i5 = 100;
                                if (i17 == 100) {
                                    i3 = i17;
                                    f4 = height3;
                                    i4 = width2;
                                    c = 0;
                                    if (i3 != i5) {
                                        break;
                                    }
                                    i17 = i3 + 1;
                                    h3 = arrayList;
                                    width2 = i4;
                                    c2 = c;
                                    height3 = f4;
                                } else {
                                    paint.setStrokeWidth(i17 == 0 ? 4.0f : 2.0f);
                                    paint.setColor(Color.parseColor("#4087d3ff"));
                                    float f15 = f13 + ((int) ((100 - i17) * height3));
                                    i3 = i17;
                                    c = 0;
                                    f4 = height3;
                                    i4 = width2;
                                    canvas.drawLine(f3, f15, gpuLoadView.getWidth() - f12, f15, paint);
                                }
                            } else {
                                i3 = i17;
                                arrayList = h3;
                                c = c2;
                                f4 = height3;
                                i4 = width2;
                            }
                            i5 = 100;
                            if (i3 != i5) {
                            }
                        }
                        paint.reset();
                        ((Number) ww.D2(I)).floatValue();
                        float floatValue = ((Number) ww.w2(I)).floatValue();
                        I.size();
                        paint.setAntiAlias(true);
                        paint.setStrokeWidth(4.0f);
                        paint.setStyle(Paint.Style.FILL);
                        paint.setColor(gpuLoadView.k);
                        paint.setPathEffect(null);
                        Iterator it2 = I.iterator();
                        float f16 = height4 - (floatValue * f4);
                        float f17 = f3;
                        int i18 = 0;
                        while (it2.hasNext()) {
                            float f18 = ((float) ((i18 / 60.0f) * width3)) + f3;
                            float floatValue2 = height4 - (((Float) it2.next()).floatValue() * f4);
                            canvas.drawLine(f17, f16, f18, floatValue2, paint);
                            i18++;
                            f17 = f18;
                            f16 = floatValue2;
                        }
                        i6 = 1;
                        j40 j40Var = za0.f763a;
                        y01 y01Var = a11.f10a;
                        pt0 pt0Var = new pt0(gpuLoadView, null);
                        this.g = i6;
                        L1 = q30.L1(y01Var, pt0Var, this);
                        m00Var2 = m00Var;
                        if (L1 == m00Var2) {
                            return m00Var2;
                        }
                    }
                }
                h = h2;
                if (i < 0) {
                }
                paint.reset();
                paint.setColor(gpuLoadView.j);
                paint.setAntiAlias(true);
                paint.setStrokeWidth(8.0f);
                paint.setStyle(Paint.Style.FILL);
                paint.setPathEffect(null);
                Integer num2 = (Integer) ww.y2(H);
                Path path2 = new Path();
                xk1.x(num2);
                path2.moveTo(f3, height2 - (num2.intValue() * height));
                it = H.iterator();
                int i162 = 0;
                while (it.hasNext()) {
                }
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(4.0f);
                canvas.drawPath(path2, paint);
                h81Var = gpuLoadView.c;
                if (h81Var != null) {
                }
            }
            i6 = i9;
            j40 j40Var2 = za0.f763a;
            y01 y01Var2 = a11.f10a;
            pt0 pt0Var2 = new pt0(gpuLoadView, null);
            this.g = i6;
            L1 = q30.L1(y01Var2, pt0Var2, this);
            m00Var2 = m00Var;
            if (L1 == m00Var2) {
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
        return ((qt0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
