package a;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class mv {

    /* renamed from: a, reason: collision with root package name */
    public static final DashPathEffect f389a = new DashPathEffect(new float[]{6.0f, 4.0f}, 0.0f);

    public static float a(float f, float f2, float f3, int i) {
        return xk1.E(f, f2, i - f3);
    }

    public static void b(Canvas canvas, float f, float f2, RectF rectF, String str, float f3, Paint paint, int i) {
        int parseColor = Color.parseColor("#cc000000");
        xk1.A(canvas, "canvas");
        xk1.A(paint, "paint");
        c(canvas, f, f2, rectF, xk1.D0(str), f3, paint, xk1.D0(Integer.valueOf(i)), parseColor, 512);
    }

    public static RectF c(Canvas canvas, float f, float f2, RectF rectF, List list, float f3, Paint paint, List list2, int i, int i2) {
        Integer num;
        List list3 = (i2 & 128) != 0 ? null : list2;
        int parseColor = (i2 & 256) != 0 ? Color.parseColor("#cc000000") : i;
        int i3 = (i2 & 512) != 0 ? -1 : 0;
        xk1.A(canvas, "canvas");
        xk1.A(paint, "paint");
        paint.reset();
        float f4 = 0.95f * f3;
        paint.setTextSize(f4);
        paint.setTypeface(Typeface.MONOSPACE);
        paint.setTextAlign(Paint.Align.LEFT);
        float f5 = 0.55f * f4;
        float f6 = 0.35f * f4;
        float f7 = 1.2f * f4;
        ArrayList arrayList = new ArrayList(sq.Y1(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Float.valueOf(paint.measureText((String) it.next())));
        }
        Float H2 = ww.H2(arrayList);
        float f8 = 2;
        float floatValue = (f5 * f8) + (H2 != null ? H2.floatValue() : 0.0f);
        float size = ((list.size() - 1) * f7) + (f6 * f8) + f4;
        float f9 = 5.0f * f4;
        float f10 = rectF.left;
        int i4 = i3;
        float f11 = rectF.right;
        float f12 = 0.8f * f4;
        float E = xk1.E(f > (f10 + f11) / f8 ? ((f - floatValue) - f9) - f12 : f + f9 + f12, f10, Math.max(f10, f11 - floatValue));
        float f13 = rectF.top;
        float E2 = xk1.E(f2 - (size / 2.0f), f13, Math.max(f13, rectF.bottom - size));
        RectF rectF2 = new RectF(E, E2, floatValue + E, size + E2);
        paint.setColor(parseColor);
        paint.setStyle(Paint.Style.FILL);
        float f14 = f4 / f8;
        canvas.drawRoundRect(rectF2, f14, f14, paint);
        float f15 = rectF2.top + f6 + f14;
        int i5 = 0;
        for (Object obj : list) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                xk1.A1();
                throw null;
            }
            String str = (String) obj;
            paint.setColor((list3 == null || (num = (Integer) ww.z2(list3, i5)) == null) ? i4 : num.intValue());
            paint.setStyle(Paint.Style.FILL);
            canvas.drawText(str, rectF2.left + f5, (f4 / 3) + (i5 * f7) + f15, paint);
            i5 = i6;
        }
        return rectF2;
    }

    public static void d(Canvas canvas, float f, float f2, float f3, Paint paint) {
        xk1.A(canvas, "canvas");
        xk1.A(paint, "paint");
        paint.reset();
        paint.setColor(Color.parseColor("#ff808080"));
        paint.setStrokeWidth(4.0f);
        paint.setPathEffect(f389a);
        canvas.drawLine(f, f2, f, f3, paint);
    }

    public static int e(float f, float f2, float f3, int i, int i2) {
        if (i2 <= 0) {
            return -1;
        }
        if (i2 == 1) {
            return 0;
        }
        int i3 = i2 - 1;
        return Math.max(0, Math.min(xk1.m1(((f - f2) / Math.max(1.0f, (i - f2) - f3)) * i3), i3));
    }
}
