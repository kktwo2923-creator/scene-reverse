package a;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Process;
import android.os.UserHandle;
import android.os.UserManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import android.widget.Toast;
import com.omarea.model.AppInfo;
import com.omarea.ui.SwitchOptionItemView;
import com.omarea.vtools.R;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class e60 {

    /* renamed from: a, reason: collision with root package name */
    public final Activity f127a;
    public final ArrayList b;
    public final a5 c;
    public final String d;

    public e60(xm0 xm0Var, ArrayList arrayList, a5 a5Var) {
        xk1.A(a5Var, "handler");
        this.f127a = xm0Var;
        this.b = arrayList;
        this.c = a5Var;
        this.d = bx.f61a;
        String absolutePath = xm0Var.getFilesDir().getAbsolutePath();
        xk1.z(absolutePath, "context.filesDir.absolutePath");
        xk1.z(xm0Var.getPackageName(), "context.packageName");
        xk1.z(absolutePath.substring(0, am1.j2(absolutePath, r2, 0, false, 6) - 1), "this as java.lang.String…ing(startIndex, endIndex)");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0128 -> B:18:0x012b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(e60 e60Var, boolean z, kz kzVar) {
        w50 w50Var;
        int i;
        boolean z2;
        e60 e60Var2;
        v80 v80Var;
        StringBuilder sb;
        boolean z3;
        Iterator it;
        e60 e60Var3 = e60Var;
        e60Var.getClass();
        if (kzVar instanceof w50) {
            w50Var = (w50) kzVar;
            int i2 = w50Var.m;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                w50Var.m = i2 - Integer.MIN_VALUE;
                Object obj = w50Var.k;
                m00 m00Var = m00.c;
                i = w50Var.m;
                int i3 = 2;
                int i4 = 1;
                if (i != 0) {
                    xk1.B1(obj);
                    j40 j40Var = za0.f763a;
                    y01 y01Var = a11.f10a;
                    y50 y50Var = new y50(e60Var3, null);
                    w50Var.f = e60Var3;
                    z2 = z;
                    w50Var.j = z2;
                    w50Var.m = 1;
                    obj = q30.L1(y01Var, y50Var, w50Var);
                    if (obj == m00Var) {
                        return m00Var;
                    }
                } else if (i == 1) {
                    boolean z4 = w50Var.j;
                    e60 e60Var4 = w50Var.f;
                    xk1.B1(obj);
                    z2 = z4;
                    e60Var3 = e60Var4;
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        xk1.B1(obj);
                        return ur1.f627a;
                    }
                    z3 = w50Var.j;
                    it = w50Var.i;
                    StringBuilder sb2 = w50Var.h;
                    v80 v80Var2 = w50Var.g;
                    e60 e60Var5 = w50Var.f;
                    xk1.B1(obj);
                    v80Var = v80Var2;
                    e60Var2 = e60Var5;
                    String str = (String) obj;
                    if (sb2.length() > 0) {
                        sb2.append(str);
                        sb2.append("\n");
                    }
                    sb = sb2;
                    i3 = 2;
                    i4 = 1;
                    if (!it.hasNext()) {
                        AppInfo appInfo = (AppInfo) it.next();
                        String packageName = appInfo.getPackageName();
                        String str2 = e60Var2.f127a.getString(R.string.apps_op_restore_app) + " [" + appInfo.getAppName() + "]";
                        v80Var.getClass();
                        xk1.A(str2, "message");
                        v80Var.b.post(new vp(v80Var, 3, str2));
                        f30 f30Var = f30.f142a;
                        w50Var.f = e60Var2;
                        w50Var.g = v80Var;
                        w50Var.h = sb;
                        w50Var.i = it;
                        w50Var.j = z3;
                        w50Var.m = i3;
                        String str3 = e60Var2.d;
                        if (am1.e2(str3, "/", false)) {
                            str3 = str3.substring(0, str3.length() - i4);
                            xk1.z(str3, "this as java.lang.String…ing(startIndex, endIndex)");
                        }
                        e60 e60Var6 = e60Var2;
                        Object L = f30.L(f30Var, "app-restore", packageName + "|" + str3 + "|" + z3, new Long(3600000L), w50Var, 8);
                        if (L == m00Var) {
                            return m00Var;
                        }
                        sb2 = sb;
                        obj = L;
                        e60Var2 = e60Var6;
                        String str4 = (String) obj;
                        if (sb2.length() > 0) {
                        }
                        sb = sb2;
                        i3 = 2;
                        i4 = 1;
                        if (!it.hasNext()) {
                            j40 j40Var2 = za0.f763a;
                            y01 y01Var2 = a11.f10a;
                            x50 x50Var = new x50(sb, e60Var2, v80Var, null);
                            w50Var.f = null;
                            w50Var.g = null;
                            w50Var.h = null;
                            w50Var.i = null;
                            w50Var.m = 3;
                            if (q30.L1(y01Var2, x50Var, w50Var) == m00Var) {
                                return m00Var;
                            }
                            return ur1.f627a;
                        }
                    }
                }
                StringBuilder sb3 = new StringBuilder();
                Iterator it2 = e60Var3.b.iterator();
                e60Var2 = e60Var3;
                v80Var = (v80) obj;
                sb = sb3;
                z3 = z2;
                it = it2;
                if (!it.hasNext()) {
                }
            }
        }
        w50Var = new w50(e60Var3, kzVar);
        Object obj2 = w50Var.k;
        m00 m00Var2 = m00.c;
        i = w50Var.m;
        int i32 = 2;
        int i42 = 1;
        if (i != 0) {
        }
        StringBuilder sb32 = new StringBuilder();
        Iterator it22 = e60Var3.b.iterator();
        e60Var2 = e60Var3;
        v80Var = (v80) obj2;
        sb = sb32;
        z3 = z2;
        it = it22;
        if (!it.hasNext()) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0203, code lost:
    
        r17 = r9;
        r6 = new a.ef1(r1, 3, new a.n1(r14.f127a, 5));
        r4 = new a.xw0();
        r6.i(r4);
        r4 = r4.r(2);
        a.xk1.z(r4, "tocJson");
        r6 = a.wk1.e(r3, "_toc.json");
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x022d, code lost:
    
        if (r12.c == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0233, code lost:
    
        if (a.mz.Y(r6, r4) == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0235, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0238, code lost:
    
        r12.c = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x023a, code lost:
    
        if (r4 == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x023c, code lost:
    
        r2 = a.xk1.h(r2, r6);
        a.vw.r2(r2, r1);
        r1 = a.wk1.e(r3, ".apks");
        r8.f = r14;
        r8.g = r7;
        r8.h = r11;
        r8.i = r15;
        r8.j = r12;
        r8.k = r13;
        r8.l = r10;
        r8.m = r6;
        r8.n = r12;
        r8.o = r0;
        r8.r = 3;
        r1 = a.mz.g.Z(r2, r1, null, r8);
        r9 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x026d, code lost:
    
        if (r1 != r9) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0271, code lost:
    
        r2 = r8;
        r3 = r9;
        r9 = r11;
        r8 = r15;
        r15 = r12;
        r7 = r6;
        r6 = r7;
        r20 = r13;
        r13 = r10;
        r10 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0294, code lost:
    
        r3 = r17;
        r9 = r11;
        r1 = r15;
        r15 = r12;
        r19 = r13;
        r13 = r10;
        r10 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x02a0, code lost:
    
        r2 = false;
        r7 = r6;
        r6 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0237, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0167, code lost:
    
        r1 = a.f30.f142a;
        r3 = new java.io.File(r3).getParent();
        a.xk1.x(r3);
        r8.f = r14;
        r8.g = r6;
        r8.h = r5;
        r8.i = r15;
        r8.j = r12;
        r8.k = r13;
        r8.l = r4;
        r8.m = null;
        r8.n = null;
        r8.o = r0;
        r8.r = 2;
        r22 = r4;
        r21 = r5;
        r18 = r7;
        r7 = r6;
        r1 = a.f30.L(r1, "app-backup", r2 + "|" + r3 + "|true", new java.lang.Long(3600000), r8, 8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01c6, code lost:
    
        if (r1 != r9) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01cb, code lost:
    
        r6 = r7;
        r4 = r22;
        r5 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0101, code lost:
    
        r7 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0333, code lost:
    
        if (a.q30.L1(r0, r7, r8) == r9) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x030a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x0271 -> B:19:0x0280). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object d(e60 e60Var, boolean z, kz kzVar) {
        a60 a60Var;
        int i;
        String str;
        String str2;
        PackageManager packageManager;
        boolean z2;
        e60 e60Var2;
        v80 v80Var;
        boolean z3;
        StringBuilder sb;
        a60 a60Var2;
        m00 m00Var;
        PackageManager packageManager2;
        Iterator it;
        zc1 zc1Var;
        String str3;
        Iterator it2;
        PackageManager packageManager3;
        String str4;
        String str5;
        boolean z4;
        v80 v80Var2;
        boolean z5;
        e60 e60Var3 = e60Var;
        e60Var.getClass();
        if (kzVar instanceof a60) {
            a60Var = (a60) kzVar;
            int i2 = a60Var.r;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                a60Var.r = i2 - Integer.MIN_VALUE;
                Object obj = a60Var.p;
                m00 m00Var2 = m00.c;
                i = a60Var.r;
                str = "true";
                if (i != 0) {
                    xk1.B1(obj);
                    str2 = bx.f61a;
                    String substring = str2.substring(0, str2.length() - 1);
                    xk1.z(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                    try {
                        new File(substring).mkdirs();
                    } catch (Exception unused) {
                        f30 f30Var = f30.f142a;
                        xk1.g(f30.M("path-create", substring, null), "true");
                    }
                    packageManager = e60Var3.f127a.getPackageManager();
                    j40 j40Var = za0.f763a;
                    y01 y01Var = a11.f10a;
                    c60 c60Var = new c60(e60Var3, null);
                    a60Var.f = e60Var3;
                    a60Var.g = str2;
                    a60Var.h = packageManager;
                    z2 = z;
                    a60Var.o = z2;
                    a60Var.r = 1;
                    obj = q30.L1(y01Var, c60Var, a60Var);
                    if (obj == m00Var2) {
                        return m00Var2;
                    }
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            z3 = a60Var.o;
                            it = a60Var.l;
                            StringBuilder sb2 = a60Var.k;
                            zc1 zc1Var2 = a60Var.j;
                            v80 v80Var3 = a60Var.i;
                            PackageManager packageManager4 = a60Var.h;
                            String str6 = a60Var.g;
                            e60 e60Var4 = a60Var.f;
                            xk1.B1(obj);
                            String str7 = "true";
                            v80Var = v80Var3;
                            e60Var2 = e60Var4;
                            a60Var2 = a60Var;
                            sb = sb2;
                            packageManager2 = packageManager4;
                            m00Var = m00Var2;
                            zc1Var = zc1Var2;
                            str3 = str6;
                            String str8 = (String) obj;
                            if (str8.length() > 0) {
                                sb.append(str8);
                            }
                            str = str7;
                            while (true) {
                                if (!it.hasNext()) {
                                }
                                zc1Var.c = z4;
                                str3 = str4;
                                it = it2;
                                packageManager2 = packageManager3;
                                str = str5;
                            }
                            return m00Var;
                        }
                        if (i != 3) {
                            if (i != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            xk1.B1(obj);
                            return ur1.f627a;
                        }
                        z3 = a60Var.o;
                        zc1 zc1Var3 = a60Var.n;
                        String str9 = a60Var.m;
                        Iterator it3 = a60Var.l;
                        StringBuilder sb3 = a60Var.k;
                        zc1 zc1Var4 = a60Var.j;
                        v80 v80Var4 = a60Var.i;
                        PackageManager packageManager5 = a60Var.h;
                        str3 = a60Var.g;
                        e60 e60Var5 = a60Var.f;
                        xk1.B1(obj);
                        String str10 = "true";
                        String str11 = str9;
                        StringBuilder sb4 = sb3;
                        zc1Var = zc1Var3;
                        e60Var2 = e60Var5;
                        if (((Boolean) obj).booleanValue()) {
                            v80Var2 = v80Var4;
                            a60Var2 = a60Var;
                            z5 = true;
                        } else {
                            v80Var2 = v80Var4;
                            a60Var2 = a60Var;
                            z5 = false;
                            str11 = str11;
                            str3 = str3;
                        }
                        zc1Var.c = z5;
                        mz.j(str11);
                        packageManager2 = packageManager5;
                        it = it3;
                        zc1Var = zc1Var4;
                        str = str10;
                        v80Var = v80Var2;
                        m00Var = m00Var2;
                        sb = sb4;
                        while (true) {
                            if (!it.hasNext()) {
                                AppInfo appInfo = (AppInfo) it.next();
                                String packageName = appInfo.getPackageName();
                                String str12 = e60Var2.f127a.getString(z3 ? R.string.apps_op_backup_all : R.string.apps_op_backup_apk) + " [" + appInfo.getAppName() + "]";
                                v80Var.getClass();
                                xk1.A(str12, "message");
                                v80Var.b.post(new vp(v80Var, 3, str12));
                                String str13 = str3 + packageName;
                                e60Var2.i(packageName);
                                if (!z3) {
                                    it2 = it;
                                    packageManager3 = packageManager2;
                                    str10 = str;
                                    str4 = str3;
                                    String obj2 = appInfo.path.toString();
                                    ApplicationInfo applicationInfo = packageManager3.getApplicationInfo(appInfo.getPackageName(), 0);
                                    xk1.z(applicationInfo, "pm.getApplicationInfo(item.packageName, 0)");
                                    String[] strArr = applicationInfo.splitSourceDirs;
                                    if (strArr != null && strArr.length != 0) {
                                        break;
                                    }
                                    if (zc1Var.c) {
                                        String str14 = str13 + ".apk";
                                        xk1.A(obj2, "src");
                                        xk1.A(str14, "dst");
                                        f30 f30Var2 = f30.f142a;
                                        str5 = str10;
                                        if (xk1.g(f30.M("copy", obj2 + ":" + str14, null), str5)) {
                                            z4 = true;
                                            zc1Var.c = z4;
                                            str3 = str4;
                                            it = it2;
                                            packageManager2 = packageManager3;
                                            str = str5;
                                        }
                                    } else {
                                        str5 = str10;
                                    }
                                    z4 = false;
                                    zc1Var.c = z4;
                                    str3 = str4;
                                    it = it2;
                                    packageManager2 = packageManager3;
                                    str = str5;
                                } else {
                                    break;
                                }
                            } else {
                                j40 j40Var2 = za0.f763a;
                                y01 y01Var2 = a11.f10a;
                                b60 b60Var = new b60(zc1Var, sb, e60Var2, v80Var, null);
                                a60Var2.f = null;
                                a60Var2.g = null;
                                a60Var2.h = null;
                                a60Var2.i = null;
                                a60Var2.j = null;
                                a60Var2.k = null;
                                a60Var2.l = null;
                                a60Var2.m = null;
                                a60Var2.n = null;
                                a60Var2.r = 4;
                            }
                        }
                        return m00Var;
                    }
                    boolean z6 = a60Var.o;
                    packageManager = a60Var.h;
                    str2 = a60Var.g;
                    e60 e60Var6 = a60Var.f;
                    xk1.B1(obj);
                    z2 = z6;
                    e60Var3 = e60Var6;
                }
                zc1 zc1Var5 = new zc1();
                zc1Var5.c = true;
                StringBuilder sb5 = new StringBuilder();
                Iterator it4 = e60Var3.b.iterator();
                e60Var2 = e60Var3;
                v80Var = (v80) obj;
                z3 = z2;
                sb = sb5;
                a60Var2 = a60Var;
                m00Var = m00Var2;
                String str15 = str2;
                packageManager2 = packageManager;
                it = it4;
                zc1Var = zc1Var5;
                str3 = str15;
                while (true) {
                    if (!it.hasNext()) {
                    }
                    zc1Var.c = z4;
                    str3 = str4;
                    it = it2;
                    packageManager2 = packageManager3;
                    str = str5;
                }
                return m00Var;
            }
        }
        a60Var = new a60(e60Var3, kzVar);
        Object obj3 = a60Var.p;
        m00 m00Var22 = m00.c;
        i = a60Var.r;
        str = "true";
        if (i != 0) {
        }
        zc1 zc1Var52 = new zc1();
        zc1Var52.c = true;
        StringBuilder sb52 = new StringBuilder();
        Iterator it42 = e60Var3.b.iterator();
        e60Var2 = e60Var3;
        v80Var = (v80) obj3;
        z3 = z2;
        sb = sb52;
        a60Var2 = a60Var;
        m00Var = m00Var22;
        String str152 = str2;
        packageManager2 = packageManager;
        it = it42;
        zc1Var = zc1Var52;
        str3 = str152;
        while (true) {
            if (!it.hasNext()) {
            }
            zc1Var.c = z4;
            str3 = str4;
            it = it2;
            packageManager2 = packageManager3;
            str = str5;
        }
        return m00Var;
    }

    public static boolean m() {
        f30 f30Var = f30.f142a;
        String m = f30.m("su -v");
        Locale locale = Locale.getDefault();
        xk1.z(locale, "getDefault()");
        String upperCase = m.toUpperCase(locale);
        xk1.z(upperCase, "this as java.lang.String).toUpperCase(locale)");
        return am1.d2(upperCase, "MAGISKSU");
    }

    public static boolean n(String str) {
        String str2 = "df | grep tmpfs | grep \"" + str + "\"";
        xk1.A(str2, "shell");
        f30 f30Var = f30.f142a;
        String m = f30.m(str2);
        Locale locale = Locale.getDefault();
        xk1.z(locale, "getDefault()");
        String upperCase = m.toUpperCase(locale);
        xk1.z(upperCase, "this as java.lang.String).toUpperCase(locale)");
        return am1.D2(upperCase).toString().length() > 0;
    }

    public final void a() {
        StringBuilder sb = new StringBuilder();
        Iterator it = this.b.iterator();
        boolean z = false;
        while (it.hasNext()) {
            AppInfo appInfo = (AppInfo) it.next();
            String packageName = appInfo.getPackageName();
            sb.append("echo '[disable " + appInfo.getAppName() + "]'\n");
            sb.append("pm disable " + packageName + "\n");
            sb.append("echo '[delete " + appInfo.getAppName() + "]'\n");
            if (xk1.K0()) {
                String obj = appInfo.path.toString();
                xk1.A(obj, "orginPath");
                if (mz.J(obj)) {
                    mz.Y(xk1.o0(obj), "");
                }
                z = true;
            } else {
                String obj2 = appInfo.dir.toString();
                sb.append("busybox mount -o rw,remount / 2>/dev/null\nmount -o rw,remount /system 2>/dev/null\nbusybox mount -o rw,remount / 2>/dev/null\nmount -o rw,remount /system 2>/dev/null\nbusybox mount -o remount,rw /dev/block/bootdevice/by-name/system /system 2>/dev/null\nmount -o remount,rw /dev/block/bootdevice/by-name/system /system 2>/dev/null\nbusybox mount -o rw,remount /vendor 2>/dev/null\nmount -o rw,remount /vendor 2>/dev/null\n");
                sb.append("rm -rf " + obj2 + "/oat\n");
                dl1.u("rm -rf ", obj2, "/lib\n", sb);
                sb.append("rm -rf '" + ((Object) appInfo.path) + "'\n");
            }
        }
        sb.append("echo '[operation completed]'\n");
        l(sb);
        if (z) {
            int i = w80.f674a;
            Activity activity = this.f127a;
            String string = activity.getString(R.string.apps_op_magisk_reboot);
            xk1.z(string, "context.getString(R.string.apps_op_magisk_reboot)");
            nv1.G(activity, string, "", null);
        }
    }

    public final void b(boolean z, boolean z2) {
        ArrayList arrayList = this.b;
        if (!z) {
            StringBuilder sb = new StringBuilder();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                AppInfo appInfo = (AppInfo) it.next();
                String packageName = appInfo.getPackageName();
                dl1.u("echo '[uninstall ", appInfo.getAppName(), "]'\n", sb);
                if (z2) {
                    dl1.u("pm uninstall -k ", packageName, "\n", sb);
                } else {
                    dl1.u("pm uninstall ", packageName, "\n", sb);
                }
            }
            sb.append("echo '[operation completed]'\n");
            l(sb);
            return;
        }
        Activity activity = this.f127a;
        UserManager userManager = (UserManager) activity.getSystemService("user");
        UserHandle myUserHandle = Process.myUserHandle();
        if (userManager == null) {
            Toast.makeText(activity, "获取用户ID失败！", 0).show();
            return;
        }
        long serialNumberForUser = userManager.getSerialNumberForUser(myUserHandle);
        StringBuilder sb2 = new StringBuilder();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            AppInfo appInfo2 = (AppInfo) it2.next();
            String packageName2 = appInfo2.getPackageName();
            dl1.u("echo '[uninstall ", appInfo2.getAppName(), "]'\n", sb2);
            if (z2) {
                sb2.append("pm uninstall -k --user " + serialNumberForUser + " " + packageName2 + "\n");
            } else {
                sb2.append("pm uninstall --user " + serialNumberForUser + " " + packageName2 + "\n");
            }
        }
        sb2.append("echo '[operation completed]'\n");
        l(sb2);
    }

    public final void e() {
        Activity activity = this.f127a;
        View inflate = activity.getLayoutInflater().inflate(R.layout.dialog_app_backup_mode, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.confirm_message);
        String string = activity.getString(R.string.apps_op_backup_confirm);
        xk1.z(string, "context.getString(R.string.apps_op_backup_confirm)");
        dl1.v(new Object[]{Integer.valueOf(this.b.size())}, 1, string, "format(format, *args)", textView);
        int i = w80.f674a;
        u80 m = nv1.m(this.f127a, inflate, true);
        SwitchOptionItemView switchOptionItemView = (SwitchOptionItemView) inflate.findViewById(R.id.backup_data);
        f30 f30Var = f30.f142a;
        switchOptionItemView.setEnabled(xk1.g(f30.u(), "root"));
        inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 15));
        inflate.findViewById(R.id.btn_confirm).setOnClickListener(new r50(m, this, switchOptionItemView, 1));
    }

    public final void f() {
        Activity activity = this.f127a;
        View inflate = activity.getLayoutInflater().inflate(R.layout.dialog_app_clear_mode, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.confirm_message);
        String string = activity.getString(R.string.apps_op_frozen_confirm);
        xk1.z(string, "context.getString(R.string.apps_op_frozen_confirm)");
        dl1.v(new Object[]{Integer.valueOf(this.b.size())}, 1, string, "format(format, *args)", textView);
        int i = w80.f674a;
        u80 m = nv1.m(this.f127a, inflate, true);
        CompoundButton compoundButton = (CompoundButton) inflate.findViewById(R.id.clear_user_only);
        inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 13));
        inflate.findViewById(R.id.btn_confirm).setOnClickListener(new vh(m, this, compoundButton, 17));
    }

    public final void g() {
        Activity activity = this.f127a;
        String string = activity.getString(R.string.apps_op_delete);
        xk1.z(string, "context.getString(R.string.apps_op_delete)");
        String string2 = activity.getString(R.string.apps_op_delete_confirm);
        xk1.z(string2, "context.getString(R.string.apps_op_delete_confirm)");
        String m = dl1.m(new Object[]{Integer.valueOf(this.b.size())}, 1, string2, "format(format, *args)");
        s50 s50Var = new s50(this, 1);
        int i = w80.f674a;
        nv1.l(this.f127a, string, m, s50Var);
    }

    public final void h() {
        Activity activity = this.f127a;
        String string = activity.getString(R.string.apps_op_delete_backup);
        xk1.z(string, "context.getString(R.string.apps_op_delete_backup)");
        String string2 = activity.getString(R.string.apps_op_delete_backup_confirm);
        xk1.z(string2, "context.getString(R.stri…op_delete_backup_confirm)");
        s50 s50Var = new s50(this, 0);
        int i = w80.f674a;
        nv1.l(this.f127a, string, string2, s50Var);
    }

    public final void i(String str) {
        String k = dl1.k(new StringBuilder(), this.d, str);
        mz.j(k + ".apk");
        mz.j(k + ".apks");
        mz.j(k + ".data.zip");
        mz.j(k + ".json");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j() {
        Activity activity = this.f127a;
        View inflate = activity.getLayoutInflater().inflate(R.layout.dialog_app_dex2oat_mode, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.confirm_message);
        String string = activity.getString(R.string.apps_op_dex2oat_confirm);
        xk1.z(string, "context.getString(R.stri….apps_op_dex2oat_confirm)");
        dl1.v(new Object[]{Integer.valueOf(this.b.size())}, 1, string, "format(format, *args)", textView);
        SwitchOptionItemView[] switchOptionItemViewArr = new SwitchOptionItemView[3];
        switchOptionItemViewArr[0] = inflate.findViewById(R.id.dex2oat_speed);
        switchOptionItemViewArr[1] = inflate.findViewById(R.id.dex2oat_everything);
        View findViewById = inflate.findViewById(R.id.dex2oat_compact);
        SwitchOptionItemView switchOptionItemView = (SwitchOptionItemView) findViewById;
        if (Build.VERSION.SDK_INT < 33) {
            switchOptionItemView.setEnabled(false);
        }
        switchOptionItemViewArr[2] = findViewById;
        pb1 pb1Var = new pb1(switchOptionItemViewArr);
        pb1Var.d(0);
        SwitchOptionItemView switchOptionItemView2 = (SwitchOptionItemView) inflate.findViewById(R.id.dex2oat_force);
        int i = w80.f674a;
        u80 m = nv1.m(this.f127a, inflate, true);
        inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 17));
        inflate.findViewById(R.id.btn_confirm).setOnClickListener(new d71(m, pb1Var, this, switchOptionItemView2, 5));
    }

    public final void k(String str, boolean z) {
        StringBuilder sb = new StringBuilder();
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            AppInfo appInfo = (AppInfo) it.next();
            String packageName = appInfo.getPackageName();
            dl1.u("echo '[compile ", appInfo.getAppName(), "]'\n", sb);
            if (z) {
                sb.append(dl1.j("cmd package compile -f -m ", str, " ", packageName, "\n\n"));
            } else {
                sb.append(dl1.j("cmd package compile -m ", str, " ", packageName, "\n\n"));
            }
        }
        sb.append("echo '[operation completed]'\n\n");
        l(sb);
    }

    public final void l(StringBuilder sb) {
        Boolean bool;
        Activity activity = this.f127a;
        View inflate = LayoutInflater.from(activity).inflate(R.layout.dialog_loading, (ViewGroup) null);
        View findViewById = inflate.findViewById(R.id.dialog_text);
        xk1.y(findViewById, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) findViewById).setText(activity.getText(R.string.please_wait));
        int i = w80.f674a;
        v50 v50Var = new v50(activity, inflate, nv1.m(activity, inflate, false), this.c);
        String sb2 = sb.toString();
        xk1.z(sb2, "sb.toString()");
        sn snVar = new sn(v50Var, sb2);
        FutureTask futureTask = new FutureTask(new ci1(snVar, (String) snVar.e));
        q30.K0(q30.b(za0.b), null, new uq(futureTask, null), 3);
        try {
            bool = (Boolean) futureTask.get(100L, TimeUnit.MILLISECONDS);
        } catch (Exception unused) {
            bool = Boolean.FALSE;
        }
        xk1.z(bool, "connected");
        bool.booleanValue();
        snVar.J();
    }

    public final void o() {
        Activity activity = this.f127a;
        View inflate = activity.getLayoutInflater().inflate(R.layout.dialog_app_disable_mode, (ViewGroup) null);
        int i = w80.f674a;
        Activity activity2 = this.f127a;
        xk1.z(inflate, "view");
        u80 m = nv1.m(activity2, inflate, true);
        TextView textView = (TextView) inflate.findViewById(R.id.confirm_message);
        String string = activity.getString(R.string.apps_op_frozen_confirm);
        xk1.z(string, "context.getString(R.string.apps_op_frozen_confirm)");
        ArrayList arrayList = this.b;
        dl1.v(new Object[]{Integer.valueOf(arrayList.size())}, 1, string, "format(format, *args)", textView);
        SwitchOptionItemView switchOptionItemView = (SwitchOptionItemView) inflate.findViewById(R.id.disable_suspend);
        SwitchOptionItemView switchOptionItemView2 = (SwitchOptionItemView) inflate.findViewById(R.id.disable_freeze);
        SwitchOptionItemView switchOptionItemView3 = (SwitchOptionItemView) inflate.findViewById(R.id.disable_hide);
        if (Build.VERSION.SDK_INT < 28) {
            switchOptionItemView.setEnabled(false);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            Boolean bool = ((AppInfo) obj).suspended;
            xk1.z(bool, "it.suspended");
            if (bool.booleanValue()) {
                arrayList2.add(obj);
            }
        }
        switchOptionItemView.setChecked(arrayList2.size() == arrayList.size());
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (!((AppInfo) obj2).enabled.booleanValue()) {
                arrayList3.add(obj2);
            }
        }
        switchOptionItemView2.setChecked(arrayList3.size() == arrayList.size());
        f30 f30Var = f30.f142a;
        if (xk1.g(f30.u(), "adb")) {
            switchOptionItemView3.setEnabled(false);
        }
        inflate.findViewById(R.id.btn_confirm).setOnClickListener(new a9(m, switchOptionItemView, switchOptionItemView2, switchOptionItemView3, this, 7));
        inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 16));
    }

    public final void p() {
        Activity activity = this.f127a;
        View inflate = activity.getLayoutInflater().inflate(R.layout.dialog_app_restore_mode, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.confirm_message);
        String string = activity.getString(R.string.apps_op_restore_confirm);
        xk1.z(string, "context.getString(R.stri….apps_op_restore_confirm)");
        dl1.v(new Object[]{Integer.valueOf(this.b.size())}, 1, string, "format(format, *args)", textView);
        int i = w80.f674a;
        u80 m = nv1.m(this.f127a, inflate, true);
        SwitchOptionItemView switchOptionItemView = (SwitchOptionItemView) inflate.findViewById(R.id.restore_data);
        f30 f30Var = f30.f142a;
        switchOptionItemView.setEnabled(xk1.g(f30.u(), "root"));
        inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 11));
        inflate.findViewById(R.id.btn_confirm).setOnClickListener(new r50(m, this, switchOptionItemView, 0));
    }

    public final void q() {
        f30 f30Var = f30.f142a;
        boolean g = xk1.g(f30.u(), "basic");
        ArrayList arrayList = this.b;
        Activity activity = this.f127a;
        if (g) {
            Uri parse = Uri.parse("package:" + ((AppInfo) ww.w2(arrayList)).getPackageName());
            xk1.z(parse, "parse(\"package:$packageName\")");
            activity.startActivityForResult(new Intent("android.intent.action.DELETE", parse), 0);
            return;
        }
        View inflate = activity.getLayoutInflater().inflate(R.layout.dialog_app_uninstall_mode, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.confirm_message);
        String string = activity.getString(R.string.apps_op_uninstall_confirm);
        xk1.z(string, "context.getString(R.stri…pps_op_uninstall_confirm)");
        dl1.v(new Object[]{Integer.valueOf(arrayList.size())}, 1, string, "format(format, *args)", textView);
        int i = w80.f674a;
        u80 m = nv1.m(this.f127a, inflate, true);
        SwitchOptionItemView switchOptionItemView = (SwitchOptionItemView) inflate.findViewById(R.id.uninstall_user_only);
        SwitchOptionItemView switchOptionItemView2 = (SwitchOptionItemView) inflate.findViewById(R.id.uninstall_keep_data);
        inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 12));
        inflate.findViewById(R.id.btn_confirm).setOnClickListener(new t50(m, this, switchOptionItemView, switchOptionItemView2, 0));
    }

    public final void r(boolean z) {
        f30 f30Var = f30.f142a;
        boolean g = xk1.g(f30.u(), "basic");
        ArrayList arrayList = this.b;
        Activity activity = this.f127a;
        if (g) {
            Uri parse = Uri.parse("package:" + ((AppInfo) ww.w2(arrayList)).getPackageName());
            xk1.z(parse, "parse(\"package:$packageName\")");
            activity.startActivityForResult(new Intent("android.intent.action.DELETE", parse), 0);
            return;
        }
        View inflate = activity.getLayoutInflater().inflate(R.layout.dialog_app_uninstall_mode, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.confirm_message);
        String string = activity.getString(R.string.apps_op_uninstall_updated_confirm);
        xk1.z(string, "context.getString(R.stri…ninstall_updated_confirm)");
        dl1.v(new Object[]{Integer.valueOf(arrayList.size())}, 1, string, "format(format, *args)", textView);
        int i = w80.f674a;
        u80 m = nv1.m(this.f127a, inflate, true);
        SwitchOptionItemView switchOptionItemView = (SwitchOptionItemView) inflate.findViewById(R.id.uninstall_user_only);
        SwitchOptionItemView switchOptionItemView2 = (SwitchOptionItemView) inflate.findViewById(R.id.uninstall_keep_data);
        switchOptionItemView.setEnabled(false);
        if (z) {
            switchOptionItemView.setEnabled(false);
            switchOptionItemView2.setEnabled(false);
            switchOptionItemView.setChecked(false);
            switchOptionItemView2.setChecked(false);
        } else {
            switchOptionItemView.setEnabled(false);
            switchOptionItemView.setChecked(true);
        }
        inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 14));
        inflate.findViewById(R.id.btn_confirm).setOnClickListener(new t50(m, this, switchOptionItemView, switchOptionItemView2, 1));
    }
}
