package a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.util.LruCache;
import android.view.View;
import com.omarea.vtools.R;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class bt {
    public static Bitmap f;
    public static final LruCache g = new LruCache(3);
    public static final LinkedHashMap h = new LinkedHashMap();
    public static final int i = Color.parseColor("#20ffffff");
    public static final int j;
    public static final Paint k;
    public static final float l;
    public static boolean m;

    /* renamed from: a, reason: collision with root package name */
    public final View f57a;
    public int[] b;
    public Integer[] c;
    public boolean d;
    public Bitmap e;

    static {
        int parseColor = Color.parseColor("#40ffffff");
        j = parseColor;
        Paint paint = new Paint();
        paint.setColor(parseColor);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(4.0f);
        k = paint;
        l = 30.0f;
    }

    public bt(View view) {
        xk1.A(view, "view");
        this.f57a = view;
        this.b = new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE};
        this.c = new Integer[]{0, 0};
    }

    public final void a() {
        if1 if1Var = new if1(l);
        View view = this.f57a;
        view.setOutlineProvider(if1Var);
        view.setClipToOutline(true);
        view.getViewTreeObserver().addOnPreDrawListener(new at(0, this));
    }

    public final void b() {
        Bitmap bitmap;
        Bitmap bitmap2 = f;
        if (bitmap2 != null && !m && bitmap2 != null && this.f57a.getWidth() > 0 && this.f57a.getHeight() > 0 && this.f57a.isAttachedToWindow()) {
            Context context = this.f57a.getContext();
            xk1.y(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            pm pmVar = (pm) context;
            if (!pmVar.isInPictureInPictureMode() && !pmVar.isInMultiWindowMode()) {
                int[] iArr = new int[2];
                this.f57a.getLocationInWindow(iArr);
                int[] iArr2 = this.b;
                if (iArr2[0] == iArr[0] && iArr2[1] == iArr[1] && this.c[0].intValue() == this.f57a.getWidth() && this.c[1].intValue() == this.f57a.getHeight()) {
                    return;
                }
                this.b = iArr;
                this.c = new Integer[]{Integer.valueOf(this.f57a.getWidth()), Integer.valueOf(this.f57a.getHeight())};
                try {
                    float width = this.f57a.getRootView().getWidth() / 192.0f;
                    int width2 = (int) (this.f57a.getWidth() / width);
                    int height = (int) (this.f57a.getHeight() / width);
                    int i2 = (int) (iArr[0] / width);
                    int i3 = (int) (iArr[1] / width);
                    int width3 = bitmap2.getWidth() - i2;
                    int height2 = bitmap2.getHeight() - i3;
                    if (height <= height2) {
                        height2 = height;
                    }
                    if (width2 <= width3) {
                        width3 = width2;
                    }
                    Bitmap bitmap3 = this.e;
                    if (bitmap3 == null || bitmap3 == null || bitmap3.getWidth() != width2 || (bitmap = this.e) == null || bitmap.getHeight() != height) {
                        Bitmap bitmap4 = this.e;
                        if (bitmap4 != null) {
                            bitmap4.recycle();
                        }
                        this.e = Bitmap.createBitmap(width2, height, Bitmap.Config.ARGB_8888);
                    }
                    Bitmap bitmap5 = this.e;
                    xk1.x(bitmap5);
                    Canvas canvas = new Canvas(bitmap5);
                    canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                    int i4 = i2 < 0 ? 0 : i2;
                    int i5 = i3 < 0 ? 0 : i3;
                    int i6 = width3 + i2;
                    int width4 = bitmap2.getWidth();
                    if (i6 > width4) {
                        i6 = width4;
                    }
                    int i7 = height2 + i3;
                    int height3 = bitmap2.getHeight();
                    if (i7 > height3) {
                        i7 = height3;
                    }
                    Rect rect = new Rect(i4, i5, i6, i7);
                    canvas.drawBitmap(bitmap2, rect, new Rect(i2 < 0 ? -i2 : 0, i3 < 0 ? -i3 : 0, (i2 < 0 ? -i2 : 0) + rect.width(), (i3 < 0 ? -i3 : 0) + rect.height()), (Paint) null);
                    this.f57a.setBackground(new BitmapDrawable(this.f57a.getResources(), this.e));
                    this.d = true;
                    return;
                } catch (Exception unused) {
                }
            }
        }
        if (this.d) {
            View view = this.f57a;
            Context context2 = view.getContext();
            Object obj = gz.f201a;
            view.setBackground(ez.b(context2, R.drawable.krscript_item_ripple_inactive));
            this.d = false;
        }
    }
}
