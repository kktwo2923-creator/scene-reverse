package a;

import android.content.Context;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Typeface;

/* loaded from: classes.dex */
public final class jv {
    public static final ym1 f = new ym1(iv.e);
    public static final ym1 g = new ym1(iv.f);

    /* renamed from: a, reason: collision with root package name */
    public final int f293a;
    public final float b;
    public final float c;
    public final DashPathEffect d;
    public final int e;

    public jv(Context context) {
        int V = xk1.V(context, 1.0f);
        this.f293a = V;
        float f2 = V;
        this.b = 24.0f * f2;
        this.c = f2 * 8.5f;
        this.d = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);
        this.e = Color.parseColor("#50888888");
    }

    public static void b(Paint paint) {
        paint.reset();
        paint.setColor(ga1.h());
        paint.setAntiAlias(true);
        paint.setStrokeWidth(8.0f);
        paint.setStyle(Paint.Style.STROKE);
        paint.setPathEffect(null);
    }

    public final void a(int i, boolean z, Paint paint) {
        xk1.A(paint, "paint");
        int i2 = this.e;
        if (i == 0) {
            paint.setPathEffect(null);
            paint.setStrokeWidth(2.0f);
            paint.setColor(i2);
        } else if (z) {
            paint.setPathEffect(null);
            paint.setStrokeWidth(1.0f);
            paint.setColor(i2);
        } else {
            paint.setPathEffect(this.d);
            paint.setStrokeWidth(1.0f);
            paint.setColor(i2);
        }
    }

    public final void c(Paint paint) {
        xk1.A(paint, "paint");
        paint.setTypeface(Typeface.create(Typeface.SANS_SERIF, 0));
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setColor(Color.parseColor("#888888"));
        paint.setTextSize(this.c);
    }

    public final void d(Paint paint) {
        xk1.A(paint, "paint");
        paint.setTypeface(Typeface.create(Typeface.SANS_SERIF, 0));
        paint.setTextAlign(Paint.Align.RIGHT);
        paint.setColor(Color.parseColor("#888888"));
        paint.setTextSize(this.c);
    }
}
