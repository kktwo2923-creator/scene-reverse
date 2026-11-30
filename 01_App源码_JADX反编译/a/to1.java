package a;

import android.app.Activity;
import android.app.UiModeManager;
import android.app.WallpaperInfo;
import android.app.WallpaperManager;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Environment;
import android.util.DisplayMetrics;
import android.util.LruCache;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.WindowMetrics;
import com.omarea.Scene;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityMain;
import java.io.FileInputStream;

/* loaded from: classes.dex */
public abstract class to1 {
    public static Bitmap b;
    public static int c;
    public static boolean d;

    /* renamed from: a, reason: collision with root package name */
    public static final ym1 f592a = new ym1(d4.k);
    public static final LruCache e = new LruCache(3);

    public static Bitmap a(Activity activity) {
        String str = sg0.f545a;
        fq fqVar = Scene.e;
        Bitmap bitmap = null;
        if (dl1.w(sg0.d(nv1.u(), "windowBg.jpg"))) {
            Point g = g(activity);
            int i = g.x * g.y;
            if (b == null || i != c) {
                c = i;
                try {
                    FileInputStream fileInputStream = new FileInputStream((String) f592a.a());
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inSampleSize = 1;
                    Bitmap decodeStream = BitmapFactory.decodeStream(fileInputStream, null, options);
                    fileInputStream.close();
                    bitmap = decodeStream;
                } catch (Exception unused) {
                }
                xk1.z(bitmap, "this");
                d = c(bitmap);
                b = bitmap;
            }
        } else if (b(activity) && nv1.E().getInt("app_theme5", -1) == 10) {
            WallpaperManager wallpaperManager = WallpaperManager.getInstance(activity);
            int wallpaperId = wallpaperManager.getWallpaperId(1);
            if (b == null || c != wallpaperId) {
                WallpaperInfo wallpaperInfo = wallpaperManager.getWallpaperInfo();
                if ((wallpaperInfo != null ? wallpaperInfo.getPackageName() : null) == null) {
                    Drawable drawable = wallpaperManager.getDrawable();
                    xk1.y(drawable, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
                    bitmap = ((BitmapDrawable) drawable).getBitmap();
                }
                c = wallpaperId;
                if (bitmap != null) {
                    d = c(bitmap);
                    b = bitmap;
                }
            }
        }
        return b;
    }

    public static boolean b(Context context) {
        boolean isExternalStorageManager;
        if (Build.VERSION.SDK_INT < 30) {
            return q30.q(context, "android.permission.READ_EXTERNAL_STORAGE") == 0 && q30.q(context, "android.permission.WRITE_EXTERNAL_STORAGE") == 0;
        }
        isExternalStorageManager = Environment.isExternalStorageManager();
        return isExternalStorageManager;
    }

    public static boolean c(Bitmap bitmap) {
        int i;
        int i2;
        int height = bitmap.getHeight() - 1;
        int width = bitmap.getWidth() - 1;
        int i3 = (height <= 4 || width <= 4) ? 1 : 4;
        if (i3 >= 0) {
            int i4 = 0;
            i = 0;
            i2 = 0;
            while (true) {
                int i5 = (width / i3) * i4;
                if (i3 >= 0) {
                    int i6 = 0;
                    while (true) {
                        int pixel = bitmap.getPixel(i5, (height / i3) * i6);
                        int red = Color.red(pixel);
                        int blue = Color.blue(pixel);
                        int green = Color.green(pixel);
                        if (red + blue + green > 520 || red > 205 || blue > 205 || green > 205) {
                            i2++;
                        } else {
                            i++;
                        }
                        if (i6 == i3) {
                            break;
                        }
                        i6++;
                    }
                }
                if (i4 == i3) {
                    break;
                }
                i4++;
            }
        } else {
            i = 0;
            i2 = 0;
        }
        return i > i2;
    }

    public static boolean d(Context context) {
        xk1.A(context, "context");
        return (context.getApplicationContext().getResources().getConfiguration().uiMode & 48) == 32;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00c1, code lost:
    
        if (d(r14) != false) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d6 A[Catch: all -> 0x0069, TryCatch #0 {all -> 0x0069, blocks: (B:6:0x0040, B:8:0x004f, B:10:0x0055, B:15:0x0071, B:19:0x009f, B:24:0x00ab, B:28:0x00b9, B:31:0x00d2, B:33:0x00d6, B:34:0x00db, B:36:0x00df, B:38:0x00ee, B:40:0x00f4, B:41:0x00f7, B:43:0x0105, B:45:0x0113, B:47:0x00d9, B:48:0x00c5, B:49:0x00cc, B:51:0x0097, B:55:0x011d, B:58:0x01b4, B:61:0x01ba, B:63:0x0127, B:65:0x0149, B:67:0x0163, B:68:0x0173, B:69:0x0178, B:71:0x018d, B:72:0x0194, B:74:0x019b, B:76:0x01a7, B:77:0x01ad, B:79:0x01b1), top: B:5:0x0040 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00df A[Catch: all -> 0x0069, TryCatch #0 {all -> 0x0069, blocks: (B:6:0x0040, B:8:0x004f, B:10:0x0055, B:15:0x0071, B:19:0x009f, B:24:0x00ab, B:28:0x00b9, B:31:0x00d2, B:33:0x00d6, B:34:0x00db, B:36:0x00df, B:38:0x00ee, B:40:0x00f4, B:41:0x00f7, B:43:0x0105, B:45:0x0113, B:47:0x00d9, B:48:0x00c5, B:49:0x00cc, B:51:0x0097, B:55:0x011d, B:58:0x01b4, B:61:0x01ba, B:63:0x0127, B:65:0x0149, B:67:0x0163, B:68:0x0173, B:69:0x0178, B:71:0x018d, B:72:0x0194, B:74:0x019b, B:76:0x01a7, B:77:0x01ad, B:79:0x01b1), top: B:5:0x0040 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0105 A[Catch: all -> 0x0069, TryCatch #0 {all -> 0x0069, blocks: (B:6:0x0040, B:8:0x004f, B:10:0x0055, B:15:0x0071, B:19:0x009f, B:24:0x00ab, B:28:0x00b9, B:31:0x00d2, B:33:0x00d6, B:34:0x00db, B:36:0x00df, B:38:0x00ee, B:40:0x00f4, B:41:0x00f7, B:43:0x0105, B:45:0x0113, B:47:0x00d9, B:48:0x00c5, B:49:0x00cc, B:51:0x0097, B:55:0x011d, B:58:0x01b4, B:61:0x01ba, B:63:0x0127, B:65:0x0149, B:67:0x0163, B:68:0x0173, B:69:0x0178, B:71:0x018d, B:72:0x0194, B:74:0x019b, B:76:0x01a7, B:77:0x01ad, B:79:0x01b1), top: B:5:0x0040 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d9 A[Catch: all -> 0x0069, TryCatch #0 {all -> 0x0069, blocks: (B:6:0x0040, B:8:0x004f, B:10:0x0055, B:15:0x0071, B:19:0x009f, B:24:0x00ab, B:28:0x00b9, B:31:0x00d2, B:33:0x00d6, B:34:0x00db, B:36:0x00df, B:38:0x00ee, B:40:0x00f4, B:41:0x00f7, B:43:0x0105, B:45:0x0113, B:47:0x00d9, B:48:0x00c5, B:49:0x00cc, B:51:0x0097, B:55:0x011d, B:58:0x01b4, B:61:0x01ba, B:63:0x0127, B:65:0x0149, B:67:0x0163, B:68:0x0173, B:69:0x0178, B:71:0x018d, B:72:0x0194, B:74:0x019b, B:76:0x01a7, B:77:0x01ad, B:79:0x01b1), top: B:5:0x0040 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00cc A[Catch: all -> 0x0069, TryCatch #0 {all -> 0x0069, blocks: (B:6:0x0040, B:8:0x004f, B:10:0x0055, B:15:0x0071, B:19:0x009f, B:24:0x00ab, B:28:0x00b9, B:31:0x00d2, B:33:0x00d6, B:34:0x00db, B:36:0x00df, B:38:0x00ee, B:40:0x00f4, B:41:0x00f7, B:43:0x0105, B:45:0x0113, B:47:0x00d9, B:48:0x00c5, B:49:0x00cc, B:51:0x0097, B:55:0x011d, B:58:0x01b4, B:61:0x01ba, B:63:0x0127, B:65:0x0149, B:67:0x0163, B:68:0x0173, B:69:0x0178, B:71:0x018d, B:72:0x0194, B:74:0x019b, B:76:0x01a7, B:77:0x01ad, B:79:0x01b1), top: B:5:0x0040 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static so1 e(Activity activity) {
        int i;
        boolean z;
        boolean z2;
        Integer num;
        rx1 h;
        xk1.A(activity, "activity");
        Context baseContext = activity.getBaseContext();
        xk1.z(baseContext, "activity.baseContext");
        Resources resources = baseContext.getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        xk1.z(displayMetrics, "resource.displayMetrics");
        float min = Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels);
        float f = displayMetrics.density;
        float f2 = min / f;
        float f3 = 385;
        if (f2 < f3) {
            displayMetrics.density = (f2 / f3) * f;
            resources.getDisplayMetrics().setTo(displayMetrics);
        }
        so1 so1Var = new so1();
        try {
            fq fqVar = Scene.e;
            i = nv1.E().getInt("app_theme5", -1);
        } catch (Throwable th) {
            xk1.R(th);
        }
        if (i == 10 && !b(activity)) {
            nv1.E().edit().remove("app_theme5").apply();
            return e(activity);
        }
        int i2 = 2;
        if (i < 0) {
            Object systemService = activity.getApplicationContext().getSystemService("uimode");
            xk1.y(systemService, "null cannot be cast to non-null type android.app.UiModeManager");
            UiModeManager uiModeManager = (UiModeManager) systemService;
            int i3 = activity.getApplicationContext().getResources().getConfiguration().uiMode;
            if ((i3 & 32) != 32 && (i3 & 48) != 48) {
                z = false;
                if (uiModeManager.getNightMode() != 2 && !z) {
                    z2 = false;
                    so1Var.f553a = z2;
                    int i4 = R.style.AppThemeWhite;
                    if (i == -3) {
                        if (i != -2) {
                            num = -1;
                        } else {
                            so1Var.f553a = true;
                            num = 2;
                        }
                        i4 = R.style.AppThemeNoActionBarNight;
                    } else {
                        so1Var.f553a = false;
                        num = 1;
                    }
                    if (so1Var.f553a) {
                        so1Var.b = true;
                    } else {
                        so1Var.b = false;
                    }
                    if (activity instanceof pm) {
                        an delegate = ((pm) activity).getDelegate();
                        int i5 = an.d;
                        nn nnVar = (nn) delegate;
                        if (nnVar.U != i5) {
                            nnVar.U = i5;
                            if (nnVar.Q) {
                                nnVar.p(true, true);
                            }
                        }
                    }
                    activity.setTheme(i4);
                    an.m(num.intValue());
                    if (so1Var.b && (h = qt1.h(activity.getWindow().getDecorView())) != null) {
                        h.b(true);
                        h.a(true);
                    }
                }
                z2 = true;
                so1Var.f553a = z2;
                int i42 = R.style.AppThemeWhite;
                if (i == -3) {
                }
                if (so1Var.f553a) {
                }
                if (activity instanceof pm) {
                }
                activity.setTheme(i42);
                an.m(num.intValue());
                if (so1Var.b) {
                    h.b(true);
                    h.a(true);
                }
            }
            z = true;
            if (uiModeManager.getNightMode() != 2) {
                z2 = false;
                so1Var.f553a = z2;
                int i422 = R.style.AppThemeWhite;
                if (i == -3) {
                }
                if (so1Var.f553a) {
                }
                if (activity instanceof pm) {
                }
                activity.setTheme(i422);
                an.m(num.intValue());
                if (so1Var.b) {
                }
            }
            z2 = true;
            so1Var.f553a = z2;
            int i4222 = R.style.AppThemeWhite;
            if (i == -3) {
            }
            if (so1Var.f553a) {
            }
            if (activity instanceof pm) {
            }
            activity.setTheme(i4222);
            an.m(num.intValue());
            if (so1Var.b) {
            }
        } else if (i == 10) {
            Bitmap a2 = a(activity);
            boolean z3 = d;
            if (a2 != null) {
                activity.setTheme(R.style.AppThemeWallpaper);
                Window window = activity.getWindow();
                float f4 = f(activity);
                float hashCode = a2.hashCode() * f4;
                LruCache lruCache = e;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) lruCache.get(Float.valueOf(hashCode));
                if (bitmapDrawable == null) {
                    bitmapDrawable = ((double) Math.abs((((float) a2.getHeight()) / ((float) a2.getWidth())) - f4)) > 0.01d ? new BitmapDrawable(xk1.d0(a2, Float.valueOf(1 / f4))) : new BitmapDrawable(a2);
                }
                lruCache.put(Float.valueOf(hashCode), bitmapDrawable);
                Bitmap bitmap = bt.f;
                if (nv1.E().getBoolean("theme_fg_blur", true)) {
                    ga1.q(activity, bitmapDrawable.getBitmap(), z3);
                }
                window.setBackgroundDrawable(bitmapDrawable);
                so1Var.f553a = z3;
                if (!z3) {
                    so1Var.b = true;
                    rx1 h2 = qt1.h(window.getDecorView());
                    if (h2 != null) {
                        h2.b(true);
                        h2.a(true);
                    }
                    if (!(activity instanceof ActivityMain)) {
                        window.setNavigationBarColor(0);
                    }
                }
            }
            if (!so1Var.f553a) {
                i2 = 1;
            }
            an.m(i2);
        }
        return so1Var;
    }

    public static float f(Activity activity) {
        xk1.A(activity, "<this>");
        Point g = g(activity);
        return g.y / g.x;
    }

    public static Point g(Activity activity) {
        Point point;
        WindowMetrics currentWindowMetrics;
        Rect bounds;
        if (Build.VERSION.SDK_INT >= 30) {
            currentWindowMetrics = activity.getWindowManager().getCurrentWindowMetrics();
            bounds = currentWindowMetrics.getBounds();
            xk1.z(bounds, "windowManager.currentWindowMetrics.bounds");
            return new Point(bounds.width(), bounds.height());
        }
        View decorView = activity.getWindow().getDecorView();
        xk1.z(decorView, "window.decorView");
        if (decorView.getWidth() <= 0 || decorView.getHeight() <= 0) {
            Object systemService = activity.getSystemService("window");
            xk1.y(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) systemService).getDefaultDisplay().getRealMetrics(displayMetrics);
            point = new Point(displayMetrics.widthPixels, displayMetrics.heightPixels);
        } else {
            point = new Point(decorView.getWidth(), decorView.getHeight());
        }
        return point;
    }
}
