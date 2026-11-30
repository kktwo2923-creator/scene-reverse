package a;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import com.omarea.ui.fps.FrameTimeView;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class er0 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ FrameTimeView h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public er0(FrameTimeView frameTimeView, kz kzVar) {
        super(2, kzVar);
        this.h = frameTimeView;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new er0(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var;
        float f;
        float f2;
        Integer[] numArr;
        m00 m00Var2 = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            FrameTimeView frameTimeView = this.h;
            frameTimeView.h = Bitmap.createBitmap(frameTimeView.getWidth(), frameTimeView.getHeight(), Bitmap.Config.ARGB_8888);
            Bitmap bitmap = frameTimeView.h;
            xk1.x(bitmap);
            Canvas canvas = new Canvas(bitmap);
            h81 h81Var = frameTimeView.c;
            if (h81Var == null) {
                xk1.C1("storage");
                throw null;
            }
            long j = frameTimeView.f;
            ArrayList arrayList = new ArrayList();
            try {
                SQLiteDatabase g = h81Var.g();
                StringBuilder sb = new StringBuilder();
                sb.append(j);
                Cursor rawQuery = g.rawQuery("select max_ftime from fps_record where session = ?", new String[]{sb.toString()});
                xk1.z(rawQuery, "database.rawQuery(\n     … sessionId)\n            )");
                while (rawQuery.moveToNext()) {
                    arrayList.add(Double.valueOf(rawQuery.getDouble(0)));
                }
                rawQuery.close();
            } catch (Exception unused) {
            }
            frameTimeView.k = arrayList;
            if (arrayList.isEmpty()) {
                m00Var = m00Var2;
            } else {
                Paint paint = frameTimeView.g;
                paint.reset();
                paint.setStrokeWidth(2.0f);
                int size = arrayList.size() - 1;
                if (size < 1) {
                    size = 1;
                }
                double d = size / 60.0d;
                Integer[] numArr2 = {0, 8, 16, 25, 33, 41, 50, 58, 66, 75, 83, 91, 100};
                int W = xk1.W(frameTimeView, 1.0f);
                float f3 = W;
                float f4 = f3 * 8.5f;
                paint.setTextSize(f4);
                StringBuilder sb2 = new StringBuilder();
                int length = String.valueOf(100).length();
                for (int i2 = 0; i2 < length; i2++) {
                    sb2.append("9");
                }
                float f5 = f3 * 4.0f;
                float measureText = paint.measureText(sb2.toString()) + f5;
                float f6 = f3 * 18.0f;
                double width = (((frameTimeView.getWidth() - measureText) - f6) * 1.0d) / d;
                m00Var = m00Var2;
                float height = (float) ((((frameTimeView.getHeight() - f6) - f5) * 1.0d) / 100);
                float height2 = frameTimeView.getHeight() - f6;
                paint.setTextAlign(Paint.Align.CENTER);
                double d2 = d / 5;
                paint.setStrokeWidth(1.0f);
                paint.setStyle(Paint.Style.FILL);
                int i3 = 0;
                while (true) {
                    f = measureText;
                    float f7 = ((int) (r5 * width)) + f;
                    paint.setColor(Color.parseColor("#888888"));
                    frameTimeView.d.getClass();
                    f2 = W * 2;
                    canvas.drawText(mz.q(i3 * d2), f7, (frameTimeView.getHeight() - f6) + f4 + f2, paint);
                    paint.setColor(Color.parseColor("#40888888"));
                    int i4 = i3;
                    double d3 = d2;
                    numArr = numArr2;
                    canvas.drawLine(f7, f5, f7, frameTimeView.getHeight() - f6, paint);
                    if (i4 == 5) {
                        break;
                    }
                    i3 = i4 + 1;
                    measureText = f;
                    d2 = d3;
                    numArr2 = numArr;
                }
                paint.setStrokeWidth(2.0f);
                paint.setPathEffect(frameTimeView.e);
                paint.setTextAlign(Paint.Align.RIGHT);
                int i5 = 0;
                while (true) {
                    paint.setColor(Color.parseColor("#888888"));
                    Integer[] numArr3 = numArr;
                    if (sq.Z1(numArr3, Integer.valueOf(i5))) {
                        if (i5 > 0) {
                            canvas.drawText(String.valueOf(i5), f - f2, (f4 / 2.2f) + f5 + ((int) ((100 - i5) * height)), paint);
                        }
                        paint.setStrokeWidth(i5 == 0 ? 4.0f : 2.0f);
                        if (i5 == 0) {
                            paint.setColor(Color.parseColor("#888888"));
                        } else {
                            paint.setColor(Color.parseColor("#aa888888"));
                        }
                        float f8 = f5 + ((int) ((100 - i5) * height));
                        canvas.drawLine(f, f8, frameTimeView.getWidth() - f6, f8, paint);
                    }
                    if (i5 == 100) {
                        break;
                    }
                    i5++;
                    numArr = numArr3;
                }
                paint.reset();
                paint.setPathEffect(null);
                Path path = new Path();
                path.moveTo(f, height2);
                paint.setAntiAlias(true);
                ym1 ym1Var = jv.f;
                paint.setColor(ga1.i());
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(2.0f);
                Iterator it = arrayList.iterator();
                int i6 = 0;
                while (it.hasNext()) {
                    Double d4 = (Double) it.next();
                    float f9 = (i6 > 0 ? (float) (((i6 - 1) / 60.0f) * width) : 0.0f) + f;
                    float f10 = ((float) ((i6 / 60.0f) * width)) + f;
                    float doubleValue = height2 - (((float) d4.doubleValue()) * height);
                    path.lineTo(f9, height2);
                    path.lineTo(f9, doubleValue);
                    path.lineTo(f10, doubleValue);
                    path.lineTo(f10, height2);
                    i6++;
                }
                path.moveTo(f, height2);
                canvas.drawPath(path, paint);
            }
            j40 j40Var = za0.f763a;
            y01 y01Var = a11.f10a;
            dr0 dr0Var = new dr0(frameTimeView, null);
            this.g = 1;
            Object L1 = q30.L1(y01Var, dr0Var, this);
            m00 m00Var3 = m00Var;
            if (L1 == m00Var3) {
                return m00Var3;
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
        return ((er0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
