package a;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import com.omarea.ui.fps.DDRView;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class v10 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ DDRView h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v10(DDRView dDRView, kz kzVar) {
        super(2, kzVar);
        this.h = dDRView;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new v10(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var;
        float f;
        Paint paint;
        float f2;
        m00 m00Var2 = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            DDRView dDRView = this.h;
            dDRView.k = Bitmap.createBitmap(dDRView.getWidth(), dDRView.getHeight(), Bitmap.Config.ARGB_8888);
            Bitmap bitmap = dDRView.k;
            xk1.x(bitmap);
            Canvas canvas = new Canvas(bitmap);
            h81 h81Var = dDRView.c;
            if (h81Var == null) {
                xk1.C1("storage");
                throw null;
            }
            ArrayList A = h81Var.A(dDRView.f);
            dDRView.i = A;
            if (A.size() < 1) {
                m00Var = m00Var2;
            } else {
                ArrayList h = xk1.h(0);
                Iterator it = A.iterator();
                int i2 = 4266;
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    if (!h.contains(num)) {
                        h.add(num);
                    }
                    xk1.z(num, "value");
                    if (num.intValue() > i2) {
                        i2 = num.intValue();
                    }
                }
                Paint paint2 = dDRView.j;
                paint2.reset();
                paint2.setStrokeWidth(2.0f);
                int size = A.size() - 1;
                if (size < 1) {
                    size = 1;
                }
                double d = size / 60.0d;
                int W = xk1.W(dDRView, 1.0f);
                float f3 = W;
                float f4 = f3 * 8.5f;
                paint2.setTextSize(f4);
                StringBuilder sb = new StringBuilder();
                int i3 = 0;
                for (int length = String.valueOf(i2).length(); i3 < length; length = length) {
                    sb.append("9");
                    i3++;
                }
                float f5 = f3 * 4.0f;
                float measureText = paint2.measureText(sb.toString()) + f5;
                float f6 = f3 * 18.0f;
                double width = (((dDRView.getWidth() - measureText) - f6) * 1.0d) / d;
                m00Var = m00Var2;
                int i4 = W;
                float height = (float) ((((dDRView.getHeight() - f6) - f5) * 1.0d) / i2);
                float height2 = dDRView.getHeight() - f6;
                paint2.setTextAlign(Paint.Align.CENTER);
                double d2 = d / 5;
                paint2.setStrokeWidth(1.0f);
                paint2.setStyle(Paint.Style.FILL);
                int i5 = 0;
                while (true) {
                    int i6 = i4;
                    float f7 = ((int) (r5 * width)) + measureText;
                    paint2.setColor(Color.parseColor("#888888"));
                    dDRView.d.getClass();
                    f = i6 * 2;
                    canvas.drawText(mz.q(i5 * d2), f7, (dDRView.getHeight() - f6) + f4 + f, paint2);
                    paint2.setColor(Color.parseColor("#40888888"));
                    double d3 = d2;
                    int i7 = i5;
                    paint = paint2;
                    canvas.drawLine(f7, f5, f7, dDRView.getHeight() - f6, paint2);
                    if (i7 == 5) {
                        break;
                    }
                    i5 = i7 + 1;
                    paint2 = paint;
                    i4 = i6;
                    d2 = d3;
                }
                float f8 = 2.0f;
                paint.setStrokeWidth(2.0f);
                paint.setPathEffect(dDRView.e);
                paint.setTextAlign(Paint.Align.RIGHT);
                if (i2 >= 0) {
                    int i8 = 0;
                    while (true) {
                        paint.setColor(Color.parseColor("#888888"));
                        if (h.contains(Integer.valueOf(i8))) {
                            if (i8 > 0) {
                                canvas.drawText(String.valueOf(i8), measureText - f, (f4 / 2.2f) + f5 + ((int) ((i2 - i8) * height)), paint);
                            }
                            paint.setStrokeWidth(i8 == 0 ? 4.0f : f8);
                            if (i8 == 0) {
                                paint.setColor(Color.parseColor("#888888"));
                            } else {
                                paint.setColor(Color.parseColor("#aa888888"));
                            }
                            float f9 = f5 + ((int) ((i2 - i8) * height));
                            f2 = f8;
                            canvas.drawLine(measureText, f9, dDRView.getWidth() - f6, f9, paint);
                        } else {
                            f2 = f8;
                        }
                        if (i8 == i2) {
                            break;
                        }
                        i8++;
                        f8 = f2;
                    }
                }
                paint.reset();
                ym1 ym1Var = jv.f;
                paint.setColor(ga1.i());
                paint.setAntiAlias(true);
                paint.setStrokeWidth(8.0f);
                paint.setStyle(Paint.Style.FILL);
                paint.setPathEffect(null);
                Object y2 = ww.y2(A);
                if (y2 == null || ((Number) y2).intValue() < 0) {
                    y2 = 0;
                }
                Path path = new Path();
                path.moveTo(measureText, height2 - (((Number) y2).floatValue() * height));
                Iterator it2 = A.iterator();
                int i9 = 0;
                while (it2.hasNext()) {
                    Integer num2 = (Integer) it2.next();
                    xk1.z(num2, "sample");
                    if (num2.intValue() < 0) {
                        num2 = 0;
                    }
                    path.lineTo(((float) ((i9 / 60.0f) * width)) + measureText, height2 - (num2.intValue() * height));
                    i9++;
                }
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(4.0f);
                canvas.drawPath(path, paint);
            }
            j40 j40Var = za0.f763a;
            y01 y01Var = a11.f10a;
            u10 u10Var = new u10(dDRView, null);
            this.g = 1;
            Object L1 = q30.L1(y01Var, u10Var, this);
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
        return ((v10) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
