package a;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import com.omarea.ui.fps.CpuTemperatureView;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class e10 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ CpuTemperatureView h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e10(CpuTemperatureView cpuTemperatureView, kz kzVar) {
        super(2, kzVar);
        this.h = cpuTemperatureView;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new e10(this.h, kzVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x02e7 A[LOOP:3: B:58:0x02e1->B:60:0x02e7, LOOP_END] */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        m00 m00Var;
        float f;
        int i;
        Double valueOf;
        Iterator it;
        ArrayList arrayList;
        int i2;
        int i3;
        m00 m00Var2 = m00.c;
        int i4 = this.g;
        if (i4 == 0) {
            xk1.B1(obj);
            CpuTemperatureView cpuTemperatureView = this.h;
            cpuTemperatureView.h = Bitmap.createBitmap(cpuTemperatureView.getWidth(), cpuTemperatureView.getHeight(), Bitmap.Config.ARGB_8888);
            Bitmap bitmap = cpuTemperatureView.h;
            xk1.x(bitmap);
            Canvas canvas = new Canvas(bitmap);
            h81 h81Var = cpuTemperatureView.c;
            if (h81Var == null) {
                xk1.C1("storage");
                throw null;
            }
            ArrayList x = h81Var.x(cpuTemperatureView.f);
            cpuTemperatureView.k = x;
            if (x.size() < 1) {
                m00Var = m00Var2;
            } else {
                Paint paint = cpuTemperatureView.g;
                paint.reset();
                paint.setStrokeWidth(2.0f);
                int size = x.size() - 1;
                if (size < 1) {
                    size = 1;
                }
                double d = size / 60.0d;
                Double G2 = ww.G2(x);
                xk1.x(G2);
                double doubleValue = G2.doubleValue();
                int i5 = doubleValue > 130.0d ? 150 : doubleValue > 120.0d ? 130 : doubleValue > 110.0d ? 120 : doubleValue > 100.0d ? 110 : 100;
                int W = xk1.W(cpuTemperatureView, 1.0f);
                float f2 = W;
                float f3 = f2 * 8.5f;
                paint.setTextSize(f3);
                StringBuilder sb = new StringBuilder();
                int length = String.valueOf(i5).length();
                for (int i6 = 0; i6 < length; i6++) {
                    sb.append("9");
                }
                float measureText = paint.measureText(sb.toString());
                float f4 = f2 * 4.0f;
                float f5 = measureText + f4;
                float f6 = f2 * 18.0f;
                double width = (((cpuTemperatureView.getWidth() - f5) - f6) * 1.0d) / d;
                float height = (float) ((((cpuTemperatureView.getHeight() - f6) - f4) * 1.0d) / i5);
                float height2 = cpuTemperatureView.getHeight() - f6;
                paint.setTextAlign(Paint.Align.CENTER);
                m00Var = m00Var2;
                double d2 = d / 5;
                paint.setStrokeWidth(1.0f);
                paint.setStyle(Paint.Style.FILL);
                int i7 = 0;
                while (true) {
                    int i8 = W;
                    float f7 = ((int) (r5 * width)) + f5;
                    paint.setColor(Color.parseColor("#888888"));
                    cpuTemperatureView.d.getClass();
                    f = i8 * 2;
                    canvas.drawText(mz.q(i7 * d2), f7, (cpuTemperatureView.getHeight() - f6) + f3 + f, paint);
                    paint.setColor(Color.parseColor("#40888888"));
                    double d3 = d2;
                    int i9 = i7;
                    i = i5;
                    canvas.drawLine(f7, f4, f7, cpuTemperatureView.getHeight() - f6, paint);
                    if (i9 == 5) {
                        break;
                    }
                    i7 = i9 + 1;
                    W = i8;
                    d2 = d3;
                    i5 = i;
                }
                float f8 = 2.0f;
                paint.setStrokeWidth(2.0f);
                paint.setPathEffect(cpuTemperatureView.e);
                paint.setTextAlign(Paint.Align.RIGHT);
                ArrayList h = xk1.h(0, 10, 20, 30, 40, 50, 60, 70, 80, 90, 100, 110, 120, 130, 140, 150);
                int i10 = i;
                if (i10 >= 0) {
                    int i11 = 0;
                    while (true) {
                        paint.setColor(Color.parseColor("#888888"));
                        if (h.contains(Integer.valueOf(i11))) {
                            if (i11 > 0) {
                                canvas.drawText(String.valueOf(i11), f5 - f, (f3 / 2.2f) + f4 + ((int) ((i10 - i11) * height)), paint);
                            }
                            paint.setStrokeWidth(i11 == 0 ? 4.0f : f8);
                            if (i11 == 0) {
                                paint.setColor(Color.parseColor("#888888"));
                            } else {
                                paint.setColor(Color.parseColor("#aa888888"));
                            }
                            float f9 = f4 + ((int) ((i10 - i11) * height));
                            i2 = i11;
                            arrayList = h;
                            i3 = i10;
                            canvas.drawLine(f5, f9, cpuTemperatureView.getWidth() - f6, f9, paint);
                        } else {
                            arrayList = h;
                            i2 = i11;
                            i3 = i10;
                        }
                        if (i2 == i3) {
                            break;
                        }
                        i11 = i2 + 1;
                        i10 = i3;
                        h = arrayList;
                        f8 = 2.0f;
                    }
                }
                paint.reset();
                ym1 ym1Var = jv.f;
                paint.setColor(ga1.i());
                paint.setAntiAlias(true);
                paint.setStrokeWidth(8.0f);
                paint.setStyle(Paint.Style.FILL);
                paint.setPathEffect(null);
                Object y2 = ww.y2(x);
                if (y2 != null) {
                    Number number = (Number) y2;
                    double d4 = 0;
                    if (number.doubleValue() >= d4) {
                        valueOf = Double.valueOf(number.doubleValue() - d4);
                        Path path = new Path();
                        double d5 = height;
                        path.moveTo(f5, height2 - ((float) (valueOf.doubleValue() * d5)));
                        it = x.iterator();
                        int i12 = 0;
                        while (it.hasNext()) {
                            path.lineTo(((float) ((i12 / 60.0f) * width)) + f5, (float) (height2 - ((((Number) it.next()).doubleValue() - 0) * d5)));
                            i12++;
                        }
                        paint.setStyle(Paint.Style.STROKE);
                        paint.setStrokeWidth(4.0f);
                        canvas.drawPath(path, paint);
                    }
                }
                valueOf = Double.valueOf(0.0d);
                Path path2 = new Path();
                double d52 = height;
                path2.moveTo(f5, height2 - ((float) (valueOf.doubleValue() * d52)));
                it = x.iterator();
                int i122 = 0;
                while (it.hasNext()) {
                }
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(4.0f);
                canvas.drawPath(path2, paint);
            }
            j40 j40Var = za0.f763a;
            y01 y01Var = a11.f10a;
            d10 d10Var = new d10(cpuTemperatureView, null);
            this.g = 1;
            Object L1 = q30.L1(y01Var, d10Var, this);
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
        return ((e10) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
