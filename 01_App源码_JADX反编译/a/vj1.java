package a;

import android.graphics.Paint;
import android.graphics.Path;

/* loaded from: classes.dex */
public final class vj1 {
    public static final int[] i = new int[3];
    public static final float[] j = {0.0f, 0.5f, 1.0f};
    public static final int[] k = new int[4];
    public static final float[] l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* renamed from: a, reason: collision with root package name */
    public final Paint f648a;
    public final Paint b;
    public final Paint c;
    public int d;
    public int e;
    public int f;
    public final Path g = new Path();
    public final Paint h;

    public vj1() {
        Paint paint = new Paint();
        this.h = paint;
        this.f648a = new Paint();
        a(-16777216);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.c = new Paint(paint2);
    }

    public final void a(int i2) {
        this.d = yw.d(i2, 68);
        this.e = yw.d(i2, 20);
        this.f = yw.d(i2, 0);
        this.f648a.setColor(this.d);
    }
}
