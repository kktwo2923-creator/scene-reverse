package a;

import com.omarea.Scene;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class a41 {
    public static final ql c = new ql(15, 0);
    public static String d = "";
    public static String e = "";
    public static rw f;
    public static String g;
    public static final bk h;
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public static final String n;
    public static final String o;
    public static final String p;
    public static final String q;
    public static final ArrayList r;

    static {
        fq fqVar = Scene.e;
        h = new bk(nv1.u());
        i = "powersave";
        j = "performance";
        k = "fast";
        l = "balance";
        m = "pedestal";
        n = "auto";
        o = "igoned";
        p = "balance";
        q = "init";
        r = new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(a41 a41Var, String str, String str2, String str3, kz kzVar) {
        z31 z31Var;
        int i2;
        a41Var.getClass();
        if (kzVar instanceof z31) {
            z31Var = (z31) kzVar;
            int i3 = z31Var.k;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                z31Var.k = i3 - Integer.MIN_VALUE;
                z31 z31Var2 = z31Var;
                Object obj = z31Var2.i;
                m00 m00Var = m00.c;
                i2 = z31Var2.k;
                ql qlVar = c;
                if (i2 != 0) {
                    xk1.B1(obj);
                    if (!xk1.g(str, o)) {
                        String l2 = ga1.l();
                        String str4 = xk1.g(h.c(str2), Boolean.TRUE) ? "game" : "app";
                        if (!xk1.g(d, l2)) {
                            a41Var.c();
                        }
                        if (e.length() == 0) {
                            return a41Var;
                        }
                        f30 f30Var = f30.f142a;
                        z31Var2.f = a41Var;
                        z31Var2.g = str;
                        z31Var2.h = str2;
                        z31Var2.k = 1;
                        if (f30Var.C(str4, str2, str, str3, l2, false, false, z31Var2) == m00Var) {
                            return m00Var;
                        }
                    }
                    qlVar.getClass();
                    xk1.A(str2, "value");
                    qlVar.e = str2;
                    return a41Var;
                }
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = z31Var2.h;
                str = z31Var2.g;
                a41Var = z31Var2.f;
                xk1.B1(obj);
                qlVar.d = str;
                qlVar.getClass();
                xk1.A(str2, "value");
                qlVar.e = str2;
                return a41Var;
            }
        }
        z31Var = new z31(a41Var, kzVar);
        z31 z31Var22 = z31Var;
        Object obj2 = z31Var22.i;
        m00 m00Var2 = m00.c;
        i2 = z31Var22.k;
        ql qlVar2 = c;
        if (i2 != 0) {
        }
        qlVar2.d = str;
        qlVar2.getClass();
        xk1.A(str2, "value");
        qlVar2.e = str2;
        return a41Var;
    }

    public static rw b() {
        rw rwVar;
        if (xk1.g(g, ga1.l()) && (rwVar = f) != null) {
            return rwVar;
        }
        try {
            String str = sg0.f545a;
            fq fqVar = Scene.e;
            File file = new File(sg0.d(nv1.u(), "manifest.json"));
            Charset defaultCharset = Charset.defaultCharset();
            xk1.z(defaultCharset, "defaultCharset()");
            String e1 = xk1.e1(file, defaultCharset);
            rw rwVar2 = new rw();
            rwVar2.c(new jw0(e1));
            return rwVar2;
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean d() {
        rw b;
        if (ga1.r()) {
            return true;
        }
        String l2 = ga1.l();
        if (xk1.g(l2, "SOURCE_SCENE_CUSTOM") || xk1.g(l2, "SOURCE_SCENE_ONLINE")) {
            return ga1.p() && (b = b()) != null && (xk1.g(b.h, "SCENE N1") || xk1.g(b.g, "SCENE N1"));
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [a.zx] */
    public final void c() {
        String d2;
        if (ga1.r()) {
            d2 = "/data/powercfg.sh";
        } else {
            String str = sg0.f545a;
            fq fqVar = Scene.e;
            d2 = sg0.d(nv1.u(), "powercfg.sh");
        }
        e = d2;
        if (d2.length() > 0) {
            String str2 = sg0.f545a;
            fq fqVar2 = Scene.e;
            String d3 = sg0.d(nv1.u(), "features/env.conf");
            StringBuilder sb = new StringBuilder();
            if (dl1.w(d3)) {
                File file = new File(d3);
                Charset defaultCharset = Charset.defaultCharset();
                xk1.z(defaultCharset, "defaultCharset()");
                ArrayList arrayList = new ArrayList();
                p20 p20Var = new p20(16, arrayList);
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), defaultCharset));
                try {
                    yt1 yt1Var = new yt1(bufferedReader);
                    if (!(yt1Var instanceof zx)) {
                        yt1Var = new zx(yt1Var);
                    }
                    Iterator it = yt1Var.iterator();
                    while (it.hasNext()) {
                        p20Var.i(it.next());
                    }
                    xk1.D(bufferedReader, null);
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        dl1.u("export ", (String) it2.next(), "\n", sb);
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        xk1.D(bufferedReader, th);
                        throw th2;
                    }
                }
            }
            sb.append("sh " + e + " " + q + " > /dev/null 2>&1");
            f30 f30Var = f30.f142a;
            String sb2 = sb.toString();
            xk1.z(sb2, "cmd.toString()");
            f30.l(5000L, sb2);
            c.d = "";
            d = ga1.l();
        }
    }

    public final void e(String str, String str2, String str3) {
        ArrayList arrayList;
        xk1.A(str, "mode");
        xk1.A(str2, "app");
        f30 f30Var = f30.f142a;
        if (xk1.g(f30.u(), "root")) {
            while (true) {
                arrayList = r;
                if (arrayList.size() <= 1) {
                    break;
                } else {
                    arrayList.removeLast();
                }
            }
            x31 x31Var = new x31();
            x31Var.c(str);
            x31Var.a(str2);
            x31Var.d(str3);
            String l2 = ga1.l();
            if (!xk1.g(l2, "SOURCE_SCENE_ONLINE") && !xk1.g(l2, "SOURCE_SCENE_CUSTOM")) {
                ql qlVar = c;
                if (!xk1.g(qlVar.y(), "standby")) {
                    String r2 = qlVar.r();
                    String str4 = n;
                    if (!xk1.g(r2, str4) && am1.w2(str2, new String[]{"."}, 0, 6).size() < 4) {
                        String str5 = i;
                        if (xk1.g(str, str5)) {
                            x31Var.b();
                        } else {
                            String[] strArr = {str5, l, p, j, k, m, str4};
                            if (sq.f2(strArr, str) <= sq.f2(strArr, ga1.k())) {
                                x31Var.b();
                            }
                        }
                    }
                }
            }
            arrayList.add(x31Var);
            if (arrayList.size() < 2) {
                q30.K0(q30.b(za0.b), null, new y31(this, null), 3);
            }
        }
    }
}
