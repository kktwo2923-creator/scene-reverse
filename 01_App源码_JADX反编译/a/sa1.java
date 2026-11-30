package a;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.File;
import java.io.IOException;

/* loaded from: classes.dex */
public abstract class sa1 {

    /* renamed from: a, reason: collision with root package name */
    public static final be1 f542a = new be1();
    public static final Object b = new Object();
    public static mz c = null;

    public static long a(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? qa1.a(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    public static mz b() {
        mz mzVar = new mz();
        c = mzVar;
        be1 be1Var = f542a;
        be1Var.getClass();
        if (s.f.u(be1Var, null, mzVar)) {
            s.b(be1Var);
        }
        return c;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(21:14|(1:79)(1:18)|19|(1:78)(1:23)|24|25|26|(2:64|65)(1:28)|29|(8:36|(1:40)|(1:59)(1:47)|48|(2:55|56)|52|53|54)|(1:63)|(1:40)|(1:42)|59|48|(1:50)|55|56|52|53|54) */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x009d, code lost:
    
        r4 = 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void c(Context context, boolean z) {
        ra1 a2;
        ra1 ra1Var;
        int i;
        if (z || c == null) {
            synchronized (b) {
                if (!z) {
                    try {
                        if (c != null) {
                            return;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 28 && i2 != 30) {
                    File file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                    long length = file.length();
                    int i3 = 0;
                    boolean z2 = file.exists() && length > 0;
                    File file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                    long length2 = file2.length();
                    boolean z3 = file2.exists() && length2 > 0;
                    try {
                        long a3 = a(context);
                        File file3 = new File(context.getFilesDir(), "profileInstalled");
                        if (file3.exists()) {
                            try {
                                a2 = ra1.a(file3);
                            } catch (IOException unused) {
                                b();
                                return;
                            }
                        } else {
                            a2 = null;
                        }
                        if (a2 != null && a2.c == a3 && (i = a2.b) != 2) {
                            i3 = i;
                            if (z && z3 && i3 != 1) {
                                i3 = 2;
                            }
                            ra1Var = new ra1(1, (a2 == null && a2.b == 2 && i3 == 1 && length < a2.d) ? 3 : i3, a3, length2);
                            if (a2 != null || !a2.equals(ra1Var)) {
                                ra1Var.b(file3);
                            }
                            b();
                            return;
                        }
                        if (z3) {
                            i3 = 2;
                        }
                        if (z) {
                            i3 = 2;
                        }
                        ra1Var = new ra1(1, (a2 == null && a2.b == 2 && i3 == 1 && length < a2.d) ? 3 : i3, a3, length2);
                        if (a2 != null) {
                        }
                        ra1Var.b(file3);
                        b();
                        return;
                    } catch (PackageManager.NameNotFoundException unused2) {
                        b();
                        return;
                    }
                }
                b();
            }
        }
    }
}
