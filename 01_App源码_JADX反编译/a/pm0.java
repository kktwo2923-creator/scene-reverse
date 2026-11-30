package a;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import com.omarea.ui.fps.FpsJankView;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class pm0 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ FpsJankView h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pm0(FpsJankView fpsJankView, kz kzVar) {
        super(2, kzVar);
        this.h = fpsJankView;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new pm0(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var;
        float f;
        Canvas canvas;
        double d;
        float f2;
        float f3;
        String str;
        float f4;
        String str2;
        float f5;
        int i;
        m00 m00Var2 = m00.c;
        int i2 = this.g;
        if (i2 == 0) {
            xk1.B1(obj);
            FpsJankView fpsJankView = this.h;
            fpsJankView.j = Bitmap.createBitmap(fpsJankView.getWidth(), fpsJankView.getHeight(), Bitmap.Config.ARGB_8888);
            Bitmap bitmap = fpsJankView.j;
            xk1.x(bitmap);
            Canvas canvas2 = new Canvas(bitmap);
            h81 h81Var = fpsJankView.c;
            if (h81Var == null) {
                xk1.C1("storage");
                throw null;
            }
            long j = fpsJankView.f;
            ArrayList arrayList = new ArrayList();
            try {
                SQLiteDatabase g = h81Var.g();
                StringBuilder sb = new StringBuilder();
                sb.append(j);
                Cursor rawQuery = g.rawQuery("select jank from fps_record where session = ?", new String[]{sb.toString()});
                xk1.z(rawQuery, "database.rawQuery(\n     … sessionId)\n            )");
                while (rawQuery.moveToNext()) {
                    arrayList.add(Integer.valueOf(rawQuery.getInt(0)));
                }
                rawQuery.close();
            } catch (Exception unused) {
            }
            fpsJankView.g = arrayList;
            h81 h81Var2 = fpsJankView.c;
            if (h81Var2 == null) {
                xk1.C1("storage");
                throw null;
            }
            long j2 = fpsJankView.f;
            ArrayList arrayList2 = new ArrayList();
            try {
                SQLiteDatabase g2 = h81Var2.g();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(j2);
                Cursor rawQuery2 = g2.rawQuery("select big_jank from fps_record where session = ?", new String[]{sb2.toString()});
                xk1.z(rawQuery2, "database.rawQuery(\n     … sessionId)\n            )");
                while (rawQuery2.moveToNext()) {
                    arrayList2.add(Integer.valueOf(rawQuery2.getInt(0)));
                }
                rawQuery2.close();
            } catch (Exception unused2) {
            }
            fpsJankView.h = arrayList2;
            ArrayList arrayList3 = fpsJankView.g;
            if (arrayList3.size() < 1 || arrayList2.size() < 1) {
                m00Var = m00Var2;
            } else {
                Paint paint = fpsJankView.i;
                paint.reset();
                paint.setStrokeWidth(2.0f);
                int size = arrayList3.size() - 1;
                if (size < 1) {
                    size = 1;
                }
                double d2 = size / 60.0d;
                Object F2 = ww.F2(arrayList3);
                xk1.x(F2);
                int intValue = ((Number) F2).intValue();
                int i3 = intValue > 3 ? intValue : 3;
                int W = xk1.W(fpsJankView, 1.0f);
                float f6 = W;
                float f7 = f6 * 8.5f;
                paint.setTextSize(f7);
                StringBuilder sb3 = new StringBuilder();
                int i4 = 0;
                for (int length = String.valueOf(i3).length(); i4 < length; length = length) {
                    sb3.append("9");
                    i4++;
                }
                float f8 = f6 * 4.0f;
                float measureText = paint.measureText(sb3.toString()) + f8;
                float f9 = f6 * 18.0f;
                double width = (((fpsJankView.getWidth() - measureText) - f9) * 1.0d) / d2;
                m00Var = m00Var2;
                Canvas canvas3 = canvas2;
                float height = (float) ((((fpsJankView.getHeight() - f9) - f8) * 1.0d) / i3);
                float height2 = fpsJankView.getHeight() - f9;
                paint.setTextAlign(Paint.Align.CENTER);
                int i5 = i3;
                double d3 = d2 / 5;
                paint.setStrokeWidth(1.0f);
                paint.setStyle(Paint.Style.FILL);
                int i6 = 0;
                while (true) {
                    float f10 = ((int) (r5 * width)) + measureText;
                    paint.setColor(Color.parseColor("#888888"));
                    fpsJankView.d.getClass();
                    f = W * 2;
                    float height3 = (fpsJankView.getHeight() - f9) + f7 + f;
                    canvas = canvas3;
                    canvas.drawText(mz.q(i6 * d3), f10, height3, paint);
                    paint.setColor(Color.parseColor("#40888888"));
                    int i7 = W;
                    int i8 = i6;
                    d = width;
                    f2 = 2.0f;
                    f3 = measureText;
                    canvas.drawLine(f10, f8, f10, fpsJankView.getHeight() - f9, paint);
                    if (i8 == 5) {
                        break;
                    }
                    i6 = i8 + 1;
                    canvas3 = canvas;
                    measureText = f3;
                    W = i7;
                    width = d;
                }
                paint.setStrokeWidth(2.0f);
                paint.setPathEffect(fpsJankView.e);
                paint.setTextAlign(Paint.Align.RIGHT);
                ArrayList h = i5 > 5 ? xk1.h(0, 5, 10, 15, 20) : i5 > 3 ? xk1.h(0, 3, 6, 9) : xk1.h(0, 1, 2, 3);
                if (i5 >= 0) {
                    int i9 = 0;
                    while (true) {
                        paint.setColor(Color.parseColor("#888888"));
                        if (h.contains(Integer.valueOf(i9))) {
                            if (i9 > 0) {
                                canvas.drawText(String.valueOf(i9), f3 - f, (f7 / 2.2f) + f8 + ((int) ((i5 - i9) * height)), paint);
                            }
                            paint.setStrokeWidth(i9 == 0 ? 4.0f : f2);
                            if (i9 == 0) {
                                paint.setColor(Color.parseColor("#888888"));
                            } else {
                                paint.setColor(Color.parseColor("#aa888888"));
                            }
                            float f11 = f8 + ((int) ((i5 - i9) * height));
                            i = i9;
                            canvas.drawLine(f3, f11, fpsJankView.getWidth() - f9, f11, paint);
                        } else {
                            i = i9;
                        }
                        if (i == i5) {
                            break;
                        }
                        i9 = i + 1;
                        f2 = 2.0f;
                    }
                }
                paint.reset();
                paint.setColor(Color.parseColor("#8087d3ff"));
                paint.setAntiAlias(true);
                paint.setStrokeWidth(8.0f);
                paint.setStyle(Paint.Style.FILL);
                paint.setPathEffect(null);
                Object y2 = ww.y2(arrayList3);
                if (y2 == null || ((Number) y2).intValue() < 0) {
                    y2 = 0;
                }
                Path path = new Path();
                Number number = (Number) y2;
                path.moveTo(f3, height2 - (number.floatValue() * height));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(2.0f);
                Iterator it = arrayList3.iterator();
                int i10 = 0;
                while (true) {
                    str = "sample";
                    f4 = 60.0f;
                    if (!it.hasNext()) {
                        break;
                    }
                    Integer num = (Integer) it.next();
                    xk1.z(num, "sample");
                    if (num.intValue() < 0) {
                        num = 0;
                    }
                    int intValue2 = num.intValue();
                    float f12 = (i10 > 0 ? (float) (((i10 - 1) / 60.0f) * d) : 0.0f) + f3;
                    float f13 = ((float) ((i10 / 60.0f) * d)) + f3;
                    float f14 = height2 - (intValue2 * height);
                    path.lineTo(f12, height2);
                    path.lineTo(f12, f14);
                    path.lineTo(f13, f14);
                    path.lineTo(f13, height2);
                    i10++;
                }
                canvas.drawPath(path, paint);
                path.reset();
                paint.setColor(Color.parseColor("#FDB6E2"));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(2.0f);
                path.moveTo(f3, height2 - (number.floatValue() * height));
                Iterator it2 = arrayList2.iterator();
                int i11 = 0;
                while (it2.hasNext()) {
                    Integer num2 = (Integer) it2.next();
                    xk1.z(num2, str);
                    if (num2.intValue() < 0) {
                        num2 = 0;
                    }
                    int intValue3 = num2.intValue();
                    if (i11 > 0) {
                        str2 = str;
                        f5 = (float) (((i11 - 1) / f4) * d);
                    } else {
                        str2 = str;
                        f5 = 0.0f;
                    }
                    float f15 = f5 + f3;
                    float f16 = ((float) ((i11 / f4) * d)) + f3;
                    float f17 = height2 - (intValue3 * height);
                    path.lineTo(f15, height2);
                    path.lineTo(f15, f17);
                    path.lineTo(f16, f17);
                    path.lineTo(f16, height2);
                    i11++;
                    str = str2;
                    f4 = 60.0f;
                }
                canvas.drawPath(path, paint);
            }
            j40 j40Var = za0.f763a;
            y01 y01Var = a11.f10a;
            om0 om0Var = new om0(fpsJankView, null);
            this.g = 1;
            Object L1 = q30.L1(y01Var, om0Var, this);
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
        return ((pm0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
