package a;

import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class lx0 {
    public static String c;

    /* renamed from: a, reason: collision with root package name */
    public static final lx0 f363a = new lx0();
    public static final ArrayList b = new ArrayList();
    public static String d = "";

    public static y61 a(String[] strArr) {
        xk1.A(strArr, "files");
        int i = 0;
        for (String str : g(strArr)) {
            if (str != null) {
                return new y61(strArr[i], str);
            }
            i++;
        }
        return null;
    }

    public static String c() {
        String str;
        List list;
        String str2 = c;
        if (str2 == null || str2.length() == 0) {
            int i = 0;
            String str3 = (String) ww.y2(am1.w2(d("/proc/version"), new String[]{"-"}, 0, 6));
            if (str3 != null) {
                Pattern compile = Pattern.compile("[\\s]+");
                xk1.z(compile, "compile(pattern)");
                am1.u2(0);
                Matcher matcher = compile.matcher(str3);
                if (matcher.find()) {
                    ArrayList arrayList = new ArrayList(10);
                    do {
                        arrayList.add(str3.subSequence(i, matcher.start()).toString());
                        i = matcher.end();
                    } while (matcher.find());
                    arrayList.add(str3.subSequence(i, str3.length()).toString());
                    list = arrayList;
                } else {
                    list = xk1.D0(str3.toString());
                }
                String str4 = (String) ww.E2(list);
                if (str4 != null) {
                    str = am1.D2(str4).toString();
                    c = str;
                }
            }
            str = null;
            c = str;
        }
        String str5 = c;
        return str5 == null ? "" : str5;
    }

    public static String d(String str) {
        xk1.A(str, "propName");
        return (String) q30.r1(new hx0(str, null));
    }

    public static String[] g(String[] strArr) {
        xk1.A(strArr, "files");
        return (String[]) q30.r1(new kx0(strArr, null));
    }

    public static boolean h() {
        return ((String) ww.w2(am1.w2(c(), new String[]{"."}, 0, 6))).compareTo("5") > 0;
    }

    public static boolean i(String str, String str2) {
        xk1.A(str, "propName");
        xk1.A(str2, "value");
        return j(str, str2, 292, 3000L);
    }

    public static boolean j(String str, String str2, int i, Long l) {
        f30 f30Var = f30.f142a;
        jw0 jw0Var = new jw0();
        jw0Var.o(str, "path");
        jw0Var.o(str2, "text");
        jw0Var.p("mode", i);
        xk1.z(jw0Var.toString(), "JSONObject().apply {\n   …ode)\n        }.toString()");
        return !xk1.g(f30.M("set-kernel-prop", r2, Long.valueOf(l != null ? l.longValue() : 3000L)), "error");
    }

    public static void k(String str, String str2, Long l) {
        xk1.A(str, "prop");
        f30 f30Var = f30.f142a;
        jw0 jw0Var = new jw0();
        jw0Var.o(str, "path");
        jw0Var.o(str2, "text");
        jw0Var.p("mode", 436);
        String jw0Var2 = jw0Var.toString();
        xk1.z(jw0Var2, "JSONObject().apply {\n   …ode)\n        }.toString()");
        xk1.g(f30.M("set-kernel-prop-slow", jw0Var2, Long.valueOf(l.longValue())), "error");
    }

    public static boolean l(String str, String str2) {
        xk1.A(str, "propName");
        xk1.A(str2, "value");
        return j(str, str2, 436, 3000L);
    }

    public static Object m(List list, kz kzVar) {
        String str;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            y61 y61Var = (y61) it.next();
            jw0 jw0Var = new jw0();
            jw0Var.o(y61Var.c, "path");
            jw0Var.o(y61Var.d, "text");
            jw0Var.p("mode", 436);
            arrayList.add(jw0Var);
        }
        f30 f30Var = f30.f142a;
        try {
            ql qlVar = new ql(6, 0);
            kw0 kw0Var = kw0.c;
            qlVar.I(kw0Var, "[");
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                qlVar.X(it2.next());
            }
            qlVar.d(kw0Var, kw0.d, "]");
            str = qlVar.toString();
        } catch (iw0 unused) {
            str = null;
        }
        String str2 = str;
        xk1.z(str2, "builder.toString()");
        Object L = f30.L(f30Var, "set-kernel-props", str2, new Long(15000L), kzVar, 8);
        return L == m00.c ? L : ur1.f627a;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, kz kzVar) {
        gx0 gx0Var;
        int i;
        if (kzVar instanceof gx0) {
            gx0Var = (gx0) kzVar;
            int i2 = gx0Var.h;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gx0Var.h = i2 - Integer.MIN_VALUE;
                gx0 gx0Var2 = gx0Var;
                Object obj = gx0Var2.f;
                m00 m00Var = m00.c;
                i = gx0Var2.h;
                if (i != 0) {
                    xk1.B1(obj);
                    f30 f30Var = f30.f142a;
                    Long l = new Long(1000L);
                    gx0Var2.h = 1;
                    obj = f30.L(f30Var, "get-kernel-prop", str, l, gx0Var2, 8);
                    if (obj == m00Var) {
                        return m00Var;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    xk1.B1(obj);
                }
                return am1.D2((String) obj).toString();
            }
        }
        gx0Var = new gx0(this, kzVar);
        gx0 gx0Var22 = gx0Var;
        Object obj2 = gx0Var22.f;
        m00 m00Var2 = m00.c;
        i = gx0Var22.h;
        if (i != 0) {
        }
        return am1.D2((String) obj2).toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0074 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0077 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, kz kzVar) {
        ix0 ix0Var;
        int i;
        if (kzVar instanceof ix0) {
            ix0Var = (ix0) kzVar;
            int i2 = ix0Var.h;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ix0Var.h = i2 - Integer.MIN_VALUE;
                Object obj = ix0Var.f;
                Object obj2 = m00.c;
                i = ix0Var.h;
                if (i != 0) {
                    xk1.B1(obj);
                    ArrayList arrayList = b;
                    if (!arrayList.contains(str)) {
                        File file = new File(str);
                        if (file.exists() && file.canRead()) {
                            try {
                                return am1.D2(xk1.e1(file, gv.f197a)).toString();
                            } catch (Exception unused) {
                                arrayList.add(str);
                            }
                        } else {
                            arrayList.add(str);
                        }
                    }
                    ix0Var.h = 1;
                    obj = b(str, ix0Var);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    xk1.B1(obj);
                }
                String str2 = (String) obj;
                return !xk1.g(str2, "error") ? "" : str2;
            }
        }
        ix0Var = new ix0(this, kzVar);
        Object obj3 = ix0Var.f;
        Object obj22 = m00.c;
        i = ix0Var.h;
        if (i != 0) {
        }
        String str22 = (String) obj3;
        if (!xk1.g(str22, "error")) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|1|(2:3|(11:5|6|7|(1:(1:10)(2:35|36))(2:37|(1:39))|11|12|13|(6:15|(2:17|(1:19)(4:20|(1:25)|26|27))|29|(2:22|25)|26|27)|30|31|32))|40|6|7|(0)(0)|11|12|13|(0)|30|31|32) */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.io.Serializable, java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable f(String[] strArr, kz kzVar) {
        jx0 jx0Var;
        int i;
        int size;
        int i2;
        Object obj;
        if (kzVar instanceof jx0) {
            jx0Var = (jx0) kzVar;
            int i3 = jx0Var.i;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                jx0Var.i = i3 - Integer.MIN_VALUE;
                jx0 jx0Var2 = jx0Var;
                Object obj2 = jx0Var2.g;
                m00 m00Var = m00.c;
                i = jx0Var2.i;
                if (i != 0) {
                    xk1.B1(obj2);
                    f30 f30Var = f30.f142a;
                    String g2 = sq.g2(strArr, "\n");
                    Long l = new Long(5000L);
                    jx0Var2.f = strArr;
                    jx0Var2.i = 1;
                    obj2 = f30.L(f30Var, "get-kernel-props", g2, l, jx0Var2, 8);
                    if (obj2 == m00Var) {
                        return m00Var;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    strArr = jx0Var2.f;
                    xk1.B1(obj2);
                }
                String obj3 = am1.D2((String) obj2).toString();
                ArrayList arrayList = new ArrayList(strArr.length);
                hw0 hw0Var = new hw0(obj3);
                List list = hw0Var.f227a;
                size = list.size();
                for (i2 = 0; i2 < size; i2++) {
                    String str = null;
                    if (i2 >= 0) {
                        if (i2 < list.size()) {
                            obj = list.get(i2);
                            if (obj != null && obj != jw0.c) {
                                str = hw0Var.d(i2);
                            }
                            arrayList.add(str);
                        }
                    }
                    obj = null;
                    if (obj != null) {
                        str = hw0Var.d(i2);
                    }
                    arrayList.add(str);
                }
                return arrayList.toArray(new String[0]);
            }
        }
        jx0Var = new jx0(this, kzVar);
        jx0 jx0Var22 = jx0Var;
        Object obj22 = jx0Var22.g;
        m00 m00Var2 = m00.c;
        i = jx0Var22.i;
        if (i != 0) {
        }
        String obj32 = am1.D2((String) obj22).toString();
        ArrayList arrayList2 = new ArrayList(strArr.length);
        hw0 hw0Var2 = new hw0(obj32);
        List list2 = hw0Var2.f227a;
        size = list2.size();
        while (i2 < size) {
        }
        return arrayList2.toArray(new String[0]);
    }
}
