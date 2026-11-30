package a;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewGroup;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public final class tb1 {
    public static final ExecutorService q = Executors.newSingleThreadExecutor(new sb1());

    /* renamed from: a, reason: collision with root package name */
    public final ViewGroup f580a;
    public final boolean b;
    public boolean e;
    public boolean f;
    public long g;
    public BitmapDrawable h;
    public sn j;
    public volatile boolean k;
    public int l;
    public final float c = 0.25f;
    public final int d = 15;
    public final Object i = new Object();
    public final at m = new at(1, this);
    public final mu n = new mu(4, this);
    public final Paint o = new Paint(1);
    public final Paint p = new Paint(1);

    public tb1(ViewGroup viewGroup, boolean z) {
        this.f580a = viewGroup;
        this.b = z;
    }

    public final void a(Bitmap bitmap, Bitmap bitmap2) {
        boolean z = this.b;
        float f = z ? 0.7f : 1.2f;
        Paint paint = this.o;
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.set(new float[]{f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        Canvas canvas = new Canvas(bitmap2);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        Paint paint2 = this.p;
        paint2.setColor(z ? -16777216 : Color.rgb(220, 220, 220));
        paint2.setAlpha(z ? 80 : 120);
        canvas.drawRect(0.0f, 0.0f, bitmap2.getWidth(), bitmap2.getHeight(), paint2);
    }
}
