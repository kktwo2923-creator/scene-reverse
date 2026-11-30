package a;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.util.LruCache;
import com.omarea.model.AppInfo;
import java.io.File;

/* loaded from: classes.dex */
public final class pp extends xk1 {
    public final Context E;
    public final int F;
    public final ym1 G;
    public final ym1 H;
    public final ym1 I;
    public final LruCache J;
    public PackageManager K;

    public pp(Context context, int i, int i2) {
        xk1.A(context, "context");
        this.E = context;
        this.F = i2;
        this.G = new ym1(new mp(this, 0));
        this.H = new ym1(new mp(this, 1));
        this.I = new ym1(new mp(this, 2));
        this.J = i < 1 ? null : new LruCache(i);
    }

    public /* synthetic */ pp(Context context, int i, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? 128 : 0);
    }

    public final Drawable X1(String str) {
        return xk1.g(str, "com.tencent.mm:appbrand") ? (Drawable) this.I.a() : xk1.g(str, "standby") ? (Drawable) this.H.a() : (Drawable) this.G.a();
    }

    public final PackageManager Y1() {
        if (this.K == null) {
            this.K = this.E.getPackageManager();
        }
        PackageManager packageManager = this.K;
        xk1.x(packageManager);
        return packageManager;
    }

    public final t40 Z1(String str) {
        xk1.A(str, "packageName");
        c00 c00Var = za0.b;
        as0 npVar = new np(this, str, null);
        int i = 2 & 1;
        c00 c00Var2 = sd0.c;
        if (i != 0) {
            c00Var = c00Var2;
        }
        int i2 = (2 & 2) != 0 ? 1 : 0;
        c00 O = q30.O(c00Var2, c00Var, true);
        j40 j40Var = za0.f763a;
        if (O != j40Var && O.g(mz.c) == null) {
            O = O.c(j40Var);
        }
        t40 yx0Var = i2 == 2 ? new yx0(O, npVar) : new t40(O, true);
        yx0Var.S(i2, yx0Var, npVar);
        return yx0Var;
    }

    public final Drawable a2(AppInfo appInfo) {
        CharSequence charSequence;
        ApplicationInfo applicationInfo;
        xk1.A(appInfo, "item");
        Drawable drawable = null;
        LruCache lruCache = this.J;
        Drawable drawable2 = lruCache != null ? (Drawable) lruCache.get(appInfo.getPackageName()) : null;
        if (drawable2 != null) {
            return drawable2;
        }
        Drawable b2 = b2(appInfo.getPackageName());
        if (b2 != null || (charSequence = appInfo.path) == null || charSequence.length() == 0) {
            return b2;
        }
        try {
            File file = new File(appInfo.path.toString());
            if (!file.exists() || !file.canRead()) {
                return b2;
            }
            PackageInfo packageArchiveInfo = Y1().getPackageArchiveInfo(file.getAbsolutePath(), 1);
            b2 = (packageArchiveInfo == null || (applicationInfo = packageArchiveInfo.applicationInfo) == null) ? null : applicationInfo.loadIcon(Y1());
            if (b2 != null) {
                int i = this.F;
                drawable = xk1.K(b2, i, i);
            }
            try {
                String packageName = appInfo.getPackageName();
                if (lruCache != null && drawable != null) {
                    lruCache.put(packageName, drawable);
                }
            } catch (Exception unused) {
            }
            return drawable;
        } catch (Exception unused2) {
            return b2;
        }
    }

    public final Drawable b2(String str) {
        Drawable drawable;
        xk1.A(str, "packageName");
        Drawable drawable2 = null;
        LruCache lruCache = this.J;
        Drawable drawable3 = lruCache != null ? (Drawable) lruCache.get(str) : null;
        if (drawable3 != null) {
            return drawable3;
        }
        try {
            ApplicationInfo applicationInfo = Y1().getPackageInfo(str, 0).applicationInfo;
            if (applicationInfo == null || (drawable = applicationInfo.loadIcon(Y1())) == null) {
                drawable = X1(str);
            }
        } catch (Exception unused) {
            drawable = null;
        }
        if (drawable != null) {
            int i = this.F;
            drawable2 = xk1.K(drawable, i, i);
        }
        if (lruCache != null && drawable2 != null) {
            lruCache.put(str, drawable2);
        }
        return drawable2;
    }

    public final t40 c2(String str) {
        xk1.A(str, "packageName");
        c00 c00Var = za0.b;
        as0 opVar = new op(this, str, null);
        int i = 2 & 1;
        c00 c00Var2 = sd0.c;
        if (i != 0) {
            c00Var = c00Var2;
        }
        int i2 = (2 & 2) != 0 ? 1 : 0;
        c00 O = q30.O(c00Var2, c00Var, true);
        j40 j40Var = za0.f763a;
        if (O != j40Var && O.g(mz.c) == null) {
            O = O.c(j40Var);
        }
        t40 yx0Var = i2 == 2 ? new yx0(O, opVar) : new t40(O, true);
        yx0Var.S(i2, yx0Var, opVar);
        return yx0Var;
    }
}
