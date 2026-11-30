package a;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.media.MediaMetadataRetriever;
import android.util.LruCache;
import android.widget.ImageView;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes.dex */
public final class zf0 extends xk1 {
    public final Context E;
    public final int F;
    public final LruCache G;
    public final HashSet H;
    public final ym1 I;
    public final HashSet J;
    public final HashSet K;

    public zf0(Context context) {
        xk1.A(context, "context");
        this.E = context;
        this.F = 128;
        this.G = new LruCache(128);
        this.H = new HashSet();
        this.I = new ym1(new wf1(13, this));
        this.J = rg0.b;
        this.K = rg0.c;
    }

    public static Bitmap c2(Bitmap bitmap, int i) {
        if (bitmap.getWidth() <= i && bitmap.getHeight() <= i) {
            return bitmap;
        }
        float f = i;
        float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
        xk1.z(createScaledBitmap, "createScaledBitmap(\n    …           true\n        )");
        return createScaledBitmap;
    }

    public final PackageManager X1() {
        Object a2 = this.I.a();
        xk1.z(a2, "<get-pm>(...)");
        return (PackageManager) a2;
    }

    public final Drawable Y1(String str) {
        ApplicationInfo applicationInfo;
        try {
            PackageInfo packageArchiveInfo = X1().getPackageArchiveInfo(str, 1);
            if (packageArchiveInfo == null || (applicationInfo = packageArchiveInfo.applicationInfo) == null) {
                return null;
            }
            applicationInfo.sourceDir = str;
            applicationInfo.publicSourceDir = str;
            Drawable loadIcon = applicationInfo.loadIcon(X1());
            if (loadIcon == null) {
                return null;
            }
            int i = this.F;
            return xk1.K(loadIcon, i, i);
        } catch (Exception unused) {
            return null;
        }
    }

    public final Drawable Z1(String str) {
        ApplicationInfo applicationInfo;
        Drawable loadIcon;
        try {
            PackageInfo packageInfo = X1().getPackageInfo(str, 0);
            if (packageInfo == null || (applicationInfo = packageInfo.applicationInfo) == null || (loadIcon = applicationInfo.loadIcon(X1())) == null) {
                return null;
            }
            int i = this.F;
            return xk1.K(loadIcon, i, i);
        } catch (Exception unused) {
            return null;
        }
    }

    public final void a2(ff1 ff1Var, ImageView imageView) {
        xk1.A(ff1Var, "file");
        xk1.A(imageView, "imageView");
        String str = ff1Var.c;
        imageView.setTag(str);
        boolean z = ff1Var.f154a;
        if (!z) {
            String str2 = (String) ww.E2(am1.w2(ff1Var.b, new String[]{"."}, 0, 6));
            if (ww.v2(rg0.f, str2)) {
                imageView.setImageResource(R.drawable.rar);
                return;
            }
            if (ww.v2(rg0.e, str2)) {
                imageView.setImageResource(R.drawable.word);
                return;
            } else if (xk1.g(str2, "img")) {
                imageView.setImageResource(R.drawable.disk);
                return;
            } else if (xk1.g(str2, "apks")) {
                imageView.setImageResource(R.drawable.process_android);
                return;
            }
        }
        imageView.setImageResource(z ? R.drawable.folder : R.drawable.file);
        Drawable drawable = (Drawable) this.G.get(str);
        if (drawable != null) {
            imageView.setImageDrawable(drawable);
        } else {
            if (this.H.contains(str)) {
                return;
            }
            q30.K0(q30.b(za0.b), null, new yf0(this, ff1Var, imageView, str, null), 3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0102 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0115 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Drawable b2(ff1 ff1Var) {
        String str;
        String str2;
        int m2;
        boolean z;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        Drawable drawable;
        Drawable drawable2;
        BitmapFactory.Options options;
        Object obj;
        int i2;
        xk1.A(ff1Var, "file");
        String str3 = ff1Var.c;
        LruCache lruCache = this.G;
        Drawable drawable3 = (Drawable) lruCache.get(str3);
        if (drawable3 != null) {
            return drawable3;
        }
        HashSet hashSet2 = this.H;
        if (hashSet2.contains(str3)) {
            return null;
        }
        boolean z4 = ff1Var.f154a;
        if (z4) {
            String a2 = ff1Var.a();
            if (am1.e2(a2, "/Android/data", false) || am1.e2(a2, "/Android/obb", false)) {
                str = ff1Var.b;
            } else if (xk1.g(a2, "/data/data")) {
                str = ff1Var.b;
            } else {
                if (am1.z2(a2, "/data/user/") || am1.z2(a2, "/data/user_de/")) {
                    String B2 = am1.B2(a2, '/', a2);
                    for (int i = 0; i < B2.length(); i++) {
                        if (Character.isDigit(B2.charAt(i))) {
                        }
                    }
                    str = ff1Var.b;
                }
                if (am1.z2(a2, "/data/app/") && (m2 = am1.m2((str2 = ff1Var.b), '-')) > 0) {
                    str = str2.substring(0, m2);
                    xk1.z(str, "this as java.lang.String…ing(startIndex, endIndex)");
                }
            }
            boolean z5 = !z4 && xk1.g(ff1Var.a(), "/data/app");
            if (!z4) {
                String str4 = ff1Var.b;
                Locale locale = Locale.ROOT;
                String l = dl1.l(locale, "ROOT", str4, locale, "this as java.lang.String).toLowerCase(locale)");
                if (am1.e2(l, ".apk", false) || am1.e2(l, ".apk.1", false)) {
                    z = true;
                    if (z4) {
                        hashSet = hashSet2;
                    } else {
                        String str5 = ff1Var.b;
                        hashSet = hashSet2;
                        HashSet hashSet3 = this.J;
                        String B22 = am1.B2(str5, '.', "");
                        Locale locale2 = Locale.ROOT;
                        if (hashSet3.contains(dl1.l(locale2, "ROOT", B22, locale2, "this as java.lang.String).toLowerCase(locale)"))) {
                            z2 = true;
                            if (!z4) {
                                String str6 = ff1Var.b;
                                HashSet hashSet4 = this.K;
                                String B23 = am1.B2(str6, '.', "");
                                Locale locale3 = Locale.ROOT;
                                if (hashSet4.contains(dl1.l(locale3, "ROOT", B23, locale3, "this as java.lang.String).toLowerCase(locale)"))) {
                                    z3 = true;
                                    if (str != null && !z5 && !z && !z2 && !z3) {
                                        return null;
                                    }
                                    if (str != null) {
                                        drawable2 = Z1(str);
                                    } else {
                                        if (z5) {
                                            ArrayList K = mz.K(str3, false);
                                            Iterator it = K.iterator();
                                            while (true) {
                                                if (!it.hasNext()) {
                                                    obj = null;
                                                    break;
                                                }
                                                obj = it.next();
                                                ff1 ff1Var2 = (ff1) obj;
                                                if (!ff1Var2.f154a) {
                                                    String str7 = ff1Var2.b;
                                                    Locale locale4 = Locale.ROOT;
                                                    xk1.z(locale4, "ROOT");
                                                    String lowerCase = str7.toLowerCase(locale4);
                                                    xk1.z(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                                                    if (am1.e2(lowerCase, ".apk", false)) {
                                                        break;
                                                    }
                                                }
                                            }
                                            ff1 ff1Var3 = (ff1) obj;
                                            if (ff1Var3 != null) {
                                                drawable = Y1(ff1Var3.c);
                                            } else {
                                                Iterator it2 = K.iterator();
                                                while (it2.hasNext()) {
                                                    ff1 ff1Var4 = (ff1) it2.next();
                                                    if (ff1Var4.f154a && (i2 = am1.i2(ff1Var4.b, '-', false, 6)) > 0) {
                                                        String substring = ff1Var4.b.substring(0, i2);
                                                        xk1.z(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                                                        Drawable Z1 = Z1(substring);
                                                        if (Z1 != null) {
                                                            drawable = Z1;
                                                            break;
                                                        }
                                                    }
                                                }
                                                drawable = null;
                                            }
                                        } else if (z) {
                                            drawable2 = Y1(str3);
                                        } else {
                                            int i3 = this.F;
                                            Context context = this.E;
                                            if (z3) {
                                                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                                                try {
                                                    mediaMetadataRetriever.setDataSource(str3);
                                                    Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime(0L, 2);
                                                    if (frameAtTime != null) {
                                                        BitmapDrawable bitmapDrawable = new BitmapDrawable(context.getResources(), c2(frameAtTime, i3));
                                                        try {
                                                            mediaMetadataRetriever.release();
                                                        } catch (Exception unused) {
                                                        }
                                                        drawable = bitmapDrawable;
                                                    }
                                                } catch (Exception unused2) {
                                                } catch (Throwable th) {
                                                    try {
                                                        mediaMetadataRetriever.release();
                                                    } catch (Exception unused3) {
                                                    }
                                                    throw th;
                                                }
                                                mediaMetadataRetriever.release();
                                                drawable = null;
                                            } else {
                                                try {
                                                    options = new BitmapFactory.Options();
                                                    options.inJustDecodeBounds = true;
                                                    BitmapFactory.decodeFile(str3, options);
                                                } catch (Exception unused4) {
                                                }
                                                if (options.outWidth > 0) {
                                                    if (options.outHeight > 0) {
                                                        int i4 = 1;
                                                        while (true) {
                                                            int i5 = i4 * 2;
                                                            if (options.outWidth / i5 < i3 || options.outHeight / i5 < i3) {
                                                                break;
                                                            }
                                                            i4 = i5;
                                                        }
                                                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                                                        options2.inSampleSize = i4;
                                                        Bitmap decodeFile = BitmapFactory.decodeFile(str3, options2);
                                                        if (decodeFile != null) {
                                                            drawable = new BitmapDrawable(context.getResources(), c2(decodeFile, i3));
                                                        }
                                                    }
                                                }
                                                drawable = null;
                                            }
                                        }
                                        drawable2 = drawable;
                                    }
                                    if (drawable2 != null) {
                                        lruCache.put(str3, drawable2);
                                    } else {
                                        hashSet.add(str3);
                                    }
                                    return drawable2;
                                }
                            }
                            z3 = false;
                            if (str != null) {
                            }
                            if (str != null) {
                            }
                            if (drawable2 != null) {
                            }
                            return drawable2;
                        }
                    }
                    z2 = false;
                    if (!z4) {
                    }
                    z3 = false;
                    if (str != null) {
                    }
                    if (str != null) {
                    }
                    if (drawable2 != null) {
                    }
                    return drawable2;
                }
            }
            z = false;
            if (z4) {
            }
            z2 = false;
            if (!z4) {
            }
            z3 = false;
            if (str != null) {
            }
            if (str != null) {
            }
            if (drawable2 != null) {
            }
            return drawable2;
        }
        str = null;
        if (z4) {
        }
        if (!z4) {
        }
        z = false;
        if (z4) {
        }
        z2 = false;
        if (!z4) {
        }
        z3 = false;
        if (str != null) {
        }
        if (str != null) {
        }
        if (drawable2 != null) {
        }
        return drawable2;
    }
}
