package a;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import com.omarea.ui.fps.BatteryIOView;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class fs extends om1 implements as0 {
    public int g;
    public final /* synthetic */ BatteryIOView h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fs(BatteryIOView batteryIOView, kz kzVar) {
        super(2, kzVar);
        this.h = batteryIOView;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new fs(this.h, kzVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0651 A[RETURN] */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        m00 m00Var;
        float f;
        double d;
        float f2;
        DashPathEffect dashPathEffect;
        float f3;
        int i;
        int i2;
        ArrayList arrayList;
        char c;
        float f4;
        int i3;
        int i4;
        float f5;
        int i5;
        ArrayList arrayList2;
        float f6;
        float f7;
        Object L1;
        m00 m00Var2;
        m00 m00Var3 = m00.c;
        int i6 = this.g;
        int i7 = 1;
        if (i6 == 0) {
            xk1.B1(obj);
            BatteryIOView batteryIOView = this.h;
            batteryIOView.h = Bitmap.createBitmap(batteryIOView.getWidth(), batteryIOView.getHeight(), Bitmap.Config.ARGB_8888);
            Bitmap bitmap = batteryIOView.h;
            xk1.x(bitmap);
            Canvas canvas = new Canvas(bitmap);
            h81 h81Var = batteryIOView.c;
            if (h81Var == null) {
                xk1.C1("storage");
                throw null;
            }
            long j = batteryIOView.f;
            ArrayList arrayList3 = new ArrayList();
            try {
                SQLiteDatabase g = h81Var.g();
                StringBuilder sb = new StringBuilder();
                sb.append(j);
                Cursor rawQuery = g.rawQuery("select bat_current from fps_record where session = ?", new String[]{sb.toString()});
                xk1.z(rawQuery, "database.rawQuery(\n     … sessionId)\n            )");
                while (rawQuery.moveToNext()) {
                    arrayList3.add(Long.valueOf(rawQuery.getLong(0)));
                }
                rawQuery.close();
            } catch (Exception unused) {
            }
            batteryIOView.k = arrayList3;
            if (arrayList3.size() < 1) {
                m00Var = m00Var3;
            } else {
                Paint paint = batteryIOView.g;
                paint.reset();
                paint.setStrokeWidth(2.0f);
                int size = arrayList3.size() - 1;
                if (size < 1) {
                    size = 1;
                }
                double d2 = size / 60.0d;
                Object F2 = ww.F2(arrayList3);
                xk1.x(F2);
                long longValue = ((Number) F2).longValue();
                int i8 = longValue > 4000 ? 5000 : longValue > 3000 ? 4000 : longValue > 2500 ? 3000 : longValue > 2000 ? 2500 : longValue > 1500 ? 2000 : longValue > 1000 ? 1500 : 1000;
                int W = xk1.W(batteryIOView, 1.0f);
                float f8 = W;
                float f9 = f8 * 8.5f;
                paint.setTextSize(f9);
                StringBuilder sb2 = new StringBuilder();
                int i9 = 0;
                for (int length = String.valueOf(i8).length(); i9 < length; length = length) {
                    sb2.append("9");
                    i9++;
                }
                float measureText = paint.measureText(sb2.toString());
                float f10 = f8 * 4.0f;
                float f11 = measureText + f10;
                float f12 = f8 * 18.0f;
                double width = (((batteryIOView.getWidth() - f11) - f12) * 1.0d) / d2;
                m00Var = m00Var3;
                float height = (float) ((((batteryIOView.getHeight() - f12) - f10) * 1.0d) / i8);
                float height2 = batteryIOView.getHeight() - f12;
                paint.setTextAlign(Paint.Align.CENTER);
                int i10 = i8;
                double d3 = d2 / 5;
                paint.setStrokeWidth(1.0f);
                paint.setStyle(Paint.Style.FILL);
                int i11 = 0;
                while (true) {
                    double d4 = i11 * d3;
                    int i12 = i11;
                    float f13 = ((int) (d4 * width)) + f11;
                    paint.setColor(Color.parseColor("#888888"));
                    batteryIOView.d.getClass();
                    float f14 = W * 2;
                    canvas.drawText(mz.q(d4), f13, (batteryIOView.getHeight() - f12) + f9 + f14, paint);
                    paint.setColor(Color.parseColor("#40888888"));
                    int i13 = W;
                    f = f11;
                    d = width;
                    f2 = f14;
                    canvas.drawLine(f13, f10, f13, batteryIOView.getHeight() - f12, paint);
                    if (i12 == 5) {
                        break;
                    }
                    i11 = i12 + 1;
                    W = i13;
                    f11 = f;
                    width = d;
                }
                float f15 = 2.0f;
                paint.setStrokeWidth(2.0f);
                DashPathEffect dashPathEffect2 = batteryIOView.e;
                paint.setPathEffect(dashPathEffect2);
                paint.setTextAlign(Paint.Align.RIGHT);
                ArrayList h = i10 > 4000 ? xk1.h(0, 1000, 2000, 3000, 4000, Integer.valueOf(i10)) : i10 > 3000 ? xk1.h(0, 500, 1000, 1500, 2000, 2500, 3000, 3500, Integer.valueOf(i10)) : i10 > 2500 ? xk1.h(0, 500, 1000, 1500, 2000, 2500, Integer.valueOf(i10)) : i10 > 2000 ? xk1.h(0, 400, 800, 1200, 1600, 2000, Integer.valueOf(i10)) : i10 > 1500 ? xk1.h(0, 400, 800, 1200, 1600, 2000) : i10 > 1000 ? xk1.h(0, 300, 600, 900, 1200, 1500) : xk1.h(0, 200, 400, 600, 800, 1000);
                if (i10 >= 0) {
                    int i14 = 0;
                    while (true) {
                        paint.setColor(Color.parseColor("#888888"));
                        if (h.contains(Integer.valueOf(i14))) {
                            if (i14 > 0) {
                                f7 = f;
                                canvas.drawText(String.valueOf(i14), f7 - f2, (f9 / 2.2f) + f10 + ((int) ((i10 - i14) * height)), paint);
                            } else {
                                f7 = f;
                            }
                            paint.setStrokeWidth(i14 == 0 ? 4.0f : f15);
                            if (i14 == 0) {
                                paint.setColor(Color.parseColor("#888888"));
                            } else {
                                paint.setColor(Color.parseColor("#aa888888"));
                            }
                            float f16 = f10 + ((int) ((i10 - i14) * height));
                            f3 = f7;
                            f5 = f9;
                            i5 = i14;
                            arrayList2 = h;
                            f6 = f2;
                            i = 8;
                            dashPathEffect = dashPathEffect2;
                            canvas.drawLine(f7, f16, batteryIOView.getWidth() - f12, f16, paint);
                        } else {
                            f5 = f9;
                            i5 = i14;
                            arrayList2 = h;
                            dashPathEffect = dashPathEffect2;
                            f6 = f2;
                            f3 = f;
                            i = 8;
                        }
                        if (i5 == i10) {
                            break;
                        }
                        i14 = i5 + 1;
                        f = f3;
                        dashPathEffect2 = dashPathEffect;
                        f2 = f6;
                        f9 = f5;
                        h = arrayList2;
                        f15 = 2.0f;
                    }
                } else {
                    dashPathEffect = dashPathEffect2;
                    f3 = f;
                    i = 8;
                }
                paint.reset();
                ym1 ym1Var = jv.f;
                paint.setColor(ga1.h());
                paint.setAntiAlias(true);
                paint.setStrokeWidth(8.0f);
                paint.setStyle(Paint.Style.FILL);
                paint.setPathEffect(null);
                Object y2 = ww.y2(arrayList3);
                long j2 = 0;
                if (y2 == null || ((Number) y2).longValue() < 0) {
                    y2 = 0L;
                }
                Path path = new Path();
                path.moveTo(f3, height2 - (((Number) y2).floatValue() * height));
                Iterator it = arrayList3.iterator();
                int i15 = 0;
                while (it.hasNext()) {
                    Long l = (Long) it.next();
                    xk1.z(l, "sample");
                    if (l.longValue() < j2) {
                        l = Long.valueOf(j2);
                    }
                    path.lineTo(((float) ((i15 / 60.0f) * d)) + f3, height2 - (l.longValue() * height));
                    i15++;
                    j2 = 0;
                }
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(4.0f);
                canvas.drawPath(path, paint);
                h81 h81Var2 = batteryIOView.c;
                if (h81Var2 == null) {
                    xk1.C1("storage");
                    throw null;
                }
                ArrayList r = h81Var2.r(batteryIOView.f);
                batteryIOView.l = r;
                i7 = 1;
                if (r.size() >= 1) {
                    paint.reset();
                    paint.setStrokeWidth(2.0f);
                    float W2 = xk1.W(batteryIOView, 1.0f);
                    float f17 = 18.0f * W2;
                    float f18 = W2 * 4.0f;
                    int size2 = r.size() - 1;
                    if (size2 < 1) {
                        size2 = 1;
                    }
                    int width2 = batteryIOView.getWidth();
                    double width3 = (((batteryIOView.getWidth() - f3) - f17) * 1.0d) / (size2 / 60.0d);
                    int i16 = 100;
                    float height3 = (float) ((((batteryIOView.getHeight() - f17) - f18) * 1.0d) / 100);
                    float height4 = batteryIOView.getHeight() - f17;
                    float f19 = W2 * 8.5f;
                    paint.setTextSize(f19);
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
                                canvas.drawText(String.valueOf(i17), (width2 - f17) + i, (f19 / 2.2f) + f18 + ((int) ((100 - i17) * height3)), paint);
                            }
                            if (i17 != i16) {
                                paint.setStrokeWidth(i17 == 0 ? 4.0f : 2.0f);
                                paint.setColor(Color.parseColor("#4087d3ff"));
                                float f20 = f18 + ((int) ((100 - i17) * height3));
                                i2 = i17;
                                arrayList = h2;
                                c = 0;
                                f4 = height3;
                                i3 = i16;
                                canvas.drawLine(f3, f20, batteryIOView.getWidth() - f17, f20, paint);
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
                        i = 8;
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
                    float f21 = height4 - (floatValue * f4);
                    float f22 = f3;
                    int i18 = 0;
                    while (it2.hasNext()) {
                        float f23 = ((float) ((i18 / 60.0f) * width3)) + f3;
                        float floatValue2 = height4 - (((Float) it2.next()).floatValue() * f4);
                        canvas.drawLine(f22, f21, f23, floatValue2, paint);
                        i18++;
                        f21 = floatValue2;
                        f22 = f23;
                    }
                    i4 = 1;
                    j40 j40Var = za0.f763a;
                    y01 y01Var = a11.f10a;
                    es esVar = new es(batteryIOView, null);
                    this.g = i4;
                    L1 = q30.L1(y01Var, esVar, this);
                    m00Var2 = m00Var;
                    if (L1 == m00Var2) {
                        return m00Var2;
                    }
                }
            }
            i4 = i7;
            j40 j40Var2 = za0.f763a;
            y01 y01Var2 = a11.f10a;
            es esVar2 = new es(batteryIOView, null);
            this.g = i4;
            L1 = q30.L1(y01Var2, esVar2, this);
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
        return ((fs) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
