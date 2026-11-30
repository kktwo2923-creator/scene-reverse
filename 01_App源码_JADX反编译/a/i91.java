package a;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import com.omarea.ui.fps.PowerView;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class i91 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ PowerView h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i91(PowerView powerView, kz kzVar) {
        super(2, kzVar);
        this.h = powerView;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new i91(this.h, kzVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x062d A[RETURN] */
    /* JADX WARN: Type inference failed for: r5v90, types: [java.lang.Double, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v91, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r5v96, types: [java.lang.Integer] */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        m00 m00Var;
        float f;
        double d;
        float f2;
        int i;
        float f3;
        int i2;
        ArrayList arrayList;
        char c;
        float f4;
        int i3;
        int i4;
        int i5;
        ArrayList arrayList2;
        Object L1;
        m00 m00Var2;
        m00 m00Var3 = m00.c;
        int i6 = this.g;
        int i7 = 1;
        if (i6 == 0) {
            xk1.B1(obj);
            PowerView powerView = this.h;
            powerView.j = Bitmap.createBitmap(powerView.getWidth(), powerView.getHeight(), Bitmap.Config.ARGB_8888);
            Bitmap bitmap = powerView.j;
            xk1.x(bitmap);
            Canvas canvas = new Canvas(bitmap);
            h81 h81Var = powerView.c;
            if (h81Var == null) {
                xk1.C1("storage");
                throw null;
            }
            long j = powerView.f;
            ArrayList arrayList3 = new ArrayList();
            try {
                SQLiteDatabase g = h81Var.g();
                StringBuilder sb = new StringBuilder();
                sb.append(j);
                Cursor rawQuery = g.rawQuery("select bat_current * voltage / 1000 from fps_record where session = ?", new String[]{sb.toString()});
                xk1.z(rawQuery, "database.rawQuery(\n     … sessionId)\n            )");
                while (rawQuery.moveToNext()) {
                    arrayList3.add(Double.valueOf(rawQuery.getDouble(0)));
                }
                rawQuery.close();
            } catch (Exception unused) {
            }
            powerView.k = arrayList3;
            if (arrayList3.size() < 1) {
                m00Var = m00Var3;
            } else {
                Paint paint = powerView.i;
                paint.reset();
                paint.setStrokeWidth(2.0f);
                int size = arrayList3.size() - 1;
                if (size < 1) {
                    size = 1;
                }
                double d2 = size / 60.0d;
                Double G2 = ww.G2(arrayList3);
                xk1.x(G2);
                double doubleValue = G2.doubleValue();
                int i8 = doubleValue > 25.0d ? 30 : doubleValue > 20.0d ? 25 : doubleValue > 15.0d ? 20 : doubleValue > 10.0d ? 15 : doubleValue > 8.0d ? 10 : doubleValue > 7.0d ? 8 : doubleValue > 6.0d ? 7 : doubleValue > 5.0d ? 6 : 5;
                int W = xk1.W(powerView, 1.0f);
                float f5 = W;
                float f6 = f5 * 8.5f;
                paint.setTextSize(f6);
                StringBuilder sb2 = new StringBuilder();
                int i9 = 0;
                for (int length = String.valueOf(i8).length(); i9 < length; length = length) {
                    sb2.append("9");
                    i9++;
                }
                float f7 = f5 * 4.0f;
                float measureText = paint.measureText(sb2.toString()) + f7;
                float f8 = f5 * 18.0f;
                double width = (((powerView.getWidth() - measureText) - f8) * 1.0d) / d2;
                m00Var = m00Var3;
                float height = (float) ((((powerView.getHeight() - f8) - f7) * 1.0d) / i8);
                float height2 = powerView.getHeight() - f8;
                paint.setTextAlign(Paint.Align.CENTER);
                double d3 = d2 / 5;
                paint.setStrokeWidth(1.0f);
                paint.setStyle(Paint.Style.FILL);
                int i10 = i8;
                int i11 = 0;
                while (true) {
                    double d4 = i11 * d3;
                    int i12 = i11;
                    float f9 = ((int) (d4 * width)) + measureText;
                    paint.setColor(Color.parseColor("#888888"));
                    powerView.d.getClass();
                    f = W * 2;
                    canvas.drawText(mz.q(d4), f9, (powerView.getHeight() - f8) + f6 + f, paint);
                    paint.setColor(Color.parseColor("#40888888"));
                    double d5 = d3;
                    int i13 = W;
                    d = width;
                    f2 = measureText;
                    i = i10;
                    f3 = 2.0f;
                    canvas.drawLine(f9, f7, f9, powerView.getHeight() - f8, paint);
                    if (i12 == 5) {
                        break;
                    }
                    i11 = i12 + 1;
                    measureText = f2;
                    i10 = i;
                    W = i13;
                    d3 = d5;
                    width = d;
                }
                paint.setStrokeWidth(2.0f);
                DashPathEffect dashPathEffect = powerView.e;
                paint.setPathEffect(dashPathEffect);
                paint.setTextAlign(Paint.Align.RIGHT);
                ArrayList h = i > 20 ? xk1.h(0, 5, 10, 15, 20, 25, 30, 35) : i > 15 ? xk1.h(0, 3, 6, 9, 12, 15, 18, 21) : i > 10 ? xk1.h(0, 2, 4, 6, 8, 10, 12, 14) : i > 8 ? xk1.h(0, 2, 4, 6, 8, 10) : i > 7 ? xk1.h(0, 1, 2, 3, 4, 5, 6, 7, 8) : xk1.h(0, 1, 2, 3, 4, 5, 6, 7);
                if (i >= 0) {
                    int i14 = 0;
                    while (true) {
                        paint.setColor(Color.parseColor("#888888"));
                        if (h.contains(Integer.valueOf(i14))) {
                            if (i14 > 0) {
                                canvas.drawText(String.valueOf(i14), f2 - f, (f6 / 2.2f) + f7 + ((int) ((i - i14) * height)), paint);
                            }
                            paint.setStrokeWidth(i14 == 0 ? 4.0f : f3);
                            if (i14 == 0) {
                                paint.setColor(Color.parseColor("#888888"));
                            } else {
                                paint.setColor(Color.parseColor("#aa888888"));
                            }
                            float f10 = f7 + ((int) ((i - i14) * height));
                            i5 = i14;
                            arrayList2 = h;
                            canvas.drawLine(f2, f10, powerView.getWidth() - f8, f10, paint);
                        } else {
                            i5 = i14;
                            arrayList2 = h;
                        }
                        if (i5 == i) {
                            break;
                        }
                        i14 = i5 + 1;
                        h = arrayList2;
                        f3 = 2.0f;
                    }
                }
                paint.reset();
                ym1 ym1Var = jv.f;
                paint.setColor(ga1.h());
                paint.setAntiAlias(true);
                paint.setStrokeWidth(8.0f);
                paint.setStyle(Paint.Style.FILL);
                paint.setPathEffect(null);
                Object y2 = ww.y2(arrayList3);
                if (y2 == null || ((Number) y2).doubleValue() < 0.0d) {
                    y2 = Double.valueOf(0.0d);
                }
                Path path = new Path();
                path.moveTo(f2, height2 - ((float) (((Number) y2).doubleValue() * height)));
                Iterator it = arrayList3.iterator();
                int i15 = 0;
                while (it.hasNext()) {
                    ?? r5 = (Double) it.next();
                    xk1.z(r5, "sample");
                    if (r5.doubleValue() < 0.0d) {
                        r5 = 0;
                    }
                    path.lineTo(((float) ((i15 / 60.0f) * d)) + f2, height2 - (r5.floatValue() * height));
                    i15++;
                }
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(4.0f);
                canvas.drawPath(path, paint);
                h81 h81Var2 = powerView.c;
                if (h81Var2 == null) {
                    xk1.C1("storage");
                    throw null;
                }
                ArrayList r = h81Var2.r(powerView.f);
                powerView.l = r;
                i7 = 1;
                if (r.size() >= 1) {
                    paint.reset();
                    paint.setStrokeWidth(2.0f);
                    float W2 = xk1.W(powerView, 1.0f);
                    float f11 = 18.0f * W2;
                    float f12 = W2 * 4.0f;
                    int size2 = r.size() - 1;
                    if (size2 < 1) {
                        size2 = 1;
                    }
                    int width2 = powerView.getWidth();
                    double width3 = (((powerView.getWidth() - f2) - f11) * 1.0d) / (size2 / 60.0d);
                    int i16 = 100;
                    float height3 = (float) ((((powerView.getHeight() - f11) - f12) * 1.0d) / 100);
                    float height4 = powerView.getHeight() - f11;
                    float f13 = W2 * 8.5f;
                    paint.setTextSize(f13);
                    char c2 = 0;
                    paint.setStrokeWidth(2.0f);
                    paint.setPathEffect(dashPathEffect);
                    paint.setTextAlign(Paint.Align.LEFT);
                    ArrayList h2 = xk1.h(20, 40, 60, 80, 100);
                    paint.setColor(Color.parseColor("#4087d3ff"));
                    int i17 = 0;
                    while (true) {
                        if (h2.contains(Integer.valueOf(i17))) {
                            paint.setColor(Color.parseColor("#808080"));
                            if (i17 > 0) {
                                canvas.drawText(String.valueOf(i17), (width2 - f11) + 8, (f13 / 2.2f) + ((int) ((100 - i17) * height3)) + f12, paint);
                            }
                            if (i17 != i16) {
                                paint.setStrokeWidth(i17 == 0 ? 4.0f : 2.0f);
                                paint.setColor(Color.parseColor("#4087d3ff"));
                                float f14 = f12 + ((int) ((100 - i17) * height3));
                                i2 = i17;
                                arrayList = h2;
                                c = 0;
                                f4 = height3;
                                i3 = i16;
                                canvas.drawLine(f2, f14, powerView.getWidth() - f11, f14, paint);
                            } else {
                                i2 = i17;
                                arrayList = h2;
                                f4 = height3;
                                i3 = i16;
                                c = 0;
                            }
                        } else {
                            i2 = i17;
                            arrayList = h2;
                            c = c2;
                            f4 = height3;
                            i3 = i16;
                        }
                        if (i2 == i3) {
                            break;
                        }
                        i17 = i2 + 1;
                        i16 = i3;
                        h2 = arrayList;
                        c2 = c;
                        height3 = f4;
                    }
                    paint.reset();
                    ((Number) ww.D2(r)).floatValue();
                    float floatValue = ((Number) ww.w2(r)).floatValue();
                    r.size();
                    paint.setAntiAlias(true);
                    paint.setStrokeWidth(4.0f);
                    paint.setStyle(Paint.Style.FILL);
                    paint.setPathEffect(null);
                    ym1 ym1Var2 = jv.f;
                    paint.setColor(ga1.i());
                    Iterator it2 = r.iterator();
                    float f15 = height4 - (floatValue * f4);
                    float f16 = f2;
                    int i18 = 0;
                    while (it2.hasNext()) {
                        float f17 = ((float) ((i18 / 60.0f) * width3)) + f2;
                        float floatValue2 = height4 - (((Float) it2.next()).floatValue() * f4);
                        canvas.drawLine(f16, f15, f17, floatValue2, paint);
                        i18++;
                        f15 = floatValue2;
                        f16 = f17;
                    }
                    i4 = 1;
                    j40 j40Var = za0.f763a;
                    y01 y01Var = a11.f10a;
                    h91 h91Var = new h91(powerView, null);
                    this.g = i4;
                    L1 = q30.L1(y01Var, h91Var, this);
                    m00Var2 = m00Var;
                    if (L1 == m00Var2) {
                        return m00Var2;
                    }
                }
            }
            i4 = i7;
            j40 j40Var2 = za0.f763a;
            y01 y01Var2 = a11.f10a;
            h91 h91Var2 = new h91(powerView, null);
            this.g = i4;
            L1 = q30.L1(y01Var2, h91Var2, this);
            m00Var2 = m00Var;
            if (L1 == m00Var2) {
            }
        } else {
            if (i6 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((i91) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
