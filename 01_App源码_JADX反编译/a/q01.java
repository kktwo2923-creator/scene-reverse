package a;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.LruCache;
import java.io.FileInputStream;

/* loaded from: classes.dex */
public final class q01 extends xk1 {
    public final Context E;
    public final boolean F;
    public final SharedPreferences G;
    public final LruCache H;

    public q01(Context context, boolean z, int i) {
        z = (i & 2) != 0 ? false : z;
        xk1.A(context, "context");
        this.E = context;
        this.F = z;
        this.G = context.getSharedPreferences("IconCacheManager", 0);
        this.H = null;
    }

    public final lp X1(String str) {
        xk1.A(str, "packageName");
        SharedPreferences sharedPreferences = this.G;
        if (!sharedPreferences.contains(str)) {
            b2(str);
        }
        String string = sharedPreferences.getString(str, null);
        Drawable Z1 = Z1(str);
        if (string != null) {
            str = string;
        }
        return new lp(Z1, str);
    }

    public final String Y1(String str) {
        String str2 = this.F ? "logo_cache_xs/" : "logo_cache/";
        String str3 = sg0.f545a;
        return sg0.d(this.E, wk1.f(str2, str, ".png"));
    }

    public final Drawable Z1(String str) {
        xk1.A(str, "packageName");
        if (am1.z2(str, ".")) {
            return null;
        }
        LruCache lruCache = this.H;
        Drawable drawable = lruCache != null ? (Drawable) lruCache.get(str) : null;
        if (drawable != null) {
            return drawable;
        }
        if (this.G.contains(str)) {
            Bitmap a2 = a2(str);
            BitmapDrawable bitmapDrawable = a2 != null ? new BitmapDrawable(a2) : null;
            if (bitmapDrawable == null) {
                b2(str);
            }
            drawable = bitmapDrawable;
        } else {
            b2(str);
        }
        if (drawable != null && lruCache != null) {
        }
        return drawable;
    }

    public final Bitmap a2(String str) {
        Bitmap bitmap;
        xk1.A(str, "packageName");
        try {
            FileInputStream fileInputStream = new FileInputStream(Y1(str));
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inSampleSize = 1;
            bitmap = BitmapFactory.decodeStream(fileInputStream, null, options);
            fileInputStream.close();
        } catch (Exception unused) {
            bitmap = null;
        }
        if (bitmap == null) {
            return null;
        }
        return bitmap;
    }

    public final void b2(String str) {
        xk1.A(str, "packageName");
        q30.r1(new p01(this, str, null));
    }

    public final void c2(Drawable drawable, String str) {
        xk1.A(str, "packageName");
        Bitmap bitmap = null;
        if (this.F) {
            Bitmap X = xk1.X(drawable);
            if (X != null) {
                bitmap = xk1.J(X, 32, 32);
            }
        } else {
            Bitmap X2 = xk1.X(drawable);
            if (X2 != null) {
                if (X2.getWidth() > 96) {
                    X2 = xk1.J(X2, X2.getWidth() / 2, X2.getHeight() / 2);
                }
                bitmap = X2;
            }
        }
        nv1.N(bitmap, Y1(str), Boolean.TRUE);
    }
}
