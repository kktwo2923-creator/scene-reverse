package a;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public abstract class jl0 {

    /* renamed from: a, reason: collision with root package name */
    public static final t01 f282a = new t01(16);
    public static final ThreadPoolExecutor b;
    public static final Object c;
    public static final sk1 d;

    static {
        zd1 zd1Var = new zd1();
        zd1Var.f765a = "fonts-androidx";
        zd1Var.b = 10;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), zd1Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        b = threadPoolExecutor;
        c = new Object();
        d = new sk1();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static il0 a(String str, Context context, rm rmVar, int i) {
        t01 t01Var = f282a;
        Typeface typeface = (Typeface) t01Var.a(str);
        if (typeface != null) {
            return new il0(typeface);
        }
        try {
            wl Z = q30.Z(context, rmVar);
            int i2 = Z.d;
            int i3 = 1;
            if (i2 != 0) {
                if (i2 == 1) {
                    i3 = -2;
                    if (i3 != 0) {
                        return new il0(i3);
                    }
                    Typeface w = kr1.f326a.w(context, (pl0[]) Z.e, i);
                    if (w == null) {
                        return new il0(-3);
                    }
                    t01Var.b(str, w);
                    return new il0(w);
                }
                i3 = -3;
                if (i3 != 0) {
                }
            } else {
                pl0[] pl0VarArr = (pl0[]) Z.e;
                if (pl0VarArr != null && pl0VarArr.length != 0) {
                    int length = pl0VarArr.length;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= length) {
                            i3 = 0;
                            break;
                        }
                        int i5 = pl0VarArr[i4].e;
                        if (i5 == 0) {
                            i4++;
                        } else if (i5 >= 0) {
                            i3 = i5;
                        }
                    }
                }
                if (i3 != 0) {
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
            return new il0(-1);
        }
    }
}
