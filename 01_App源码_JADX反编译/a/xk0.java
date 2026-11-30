package a;

import android.os.Build;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class xk0 {

    /* renamed from: a, reason: collision with root package name */
    public final sd1 f717a = new sd1("[0-9]+:.*/[ua0-9]+");

    /* JADX WARN: Removed duplicated region for block: B:14:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0191 A[LOOP:0: B:25:0x0096->B:61:0x0191, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01c2 A[EDGE_INSN: B:62:0x01c2->B:15:0x01c2 BREAK  A[LOOP:0: B:25:0x0096->B:61:0x0191], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable a(kz kzVar) {
        wk0 wk0Var;
        int i;
        ArrayList arrayList;
        xk0 xk0Var;
        String str;
        int i2;
        List<String> list;
        String str2;
        if (kzVar instanceof wk0) {
            wk0Var = (wk0) kzVar;
            int i3 = wk0Var.j;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                wk0Var.j = i3 - Integer.MIN_VALUE;
                wk0 wk0Var2 = wk0Var;
                Object obj = wk0Var2.h;
                m00 m00Var = m00.c;
                i = wk0Var2.j;
                int i4 = 1;
                if (i != 0) {
                    xk1.B1(obj);
                    ArrayList arrayList2 = new ArrayList();
                    if (Build.VERSION.SDK_INT >= 28) {
                        wk0Var2.f = this;
                        wk0Var2.g = arrayList2;
                        wk0Var2.j = 1;
                        Object i5 = f30.f142a.i("activity", new String[]{"lru"}, wk0Var2);
                        if (i5 == m00Var) {
                            return m00Var;
                        }
                        arrayList = arrayList2;
                        obj = i5;
                        xk0Var = this;
                        str = (String) obj;
                        if (!xk1.g(str, "error")) {
                            int i6 = 0;
                            while (r1.hasNext()) {
                            }
                        }
                    } else {
                        f30 f30Var = f30.f142a;
                        wk0Var2.f = arrayList2;
                        wk0Var2.j = 2;
                        Object L = f30.L(f30Var, "focused-activity", "", null, wk0Var2, 12);
                        if (L == m00Var) {
                            return m00Var;
                        }
                        arrayList = arrayList2;
                        obj = L;
                        str2 = (String) obj;
                        if (am1.d2(str2, "/")) {
                        }
                    }
                } else if (i == 1) {
                    arrayList = wk0Var2.g;
                    xk0Var = (xk0) wk0Var2.f;
                    xk1.B1(obj);
                    str = (String) obj;
                    if (!xk1.g(str, "error") && !am1.d2(str, "Unknown command")) {
                        int i62 = 0;
                        for (String str3 : am1.w2(str, new String[]{"\n"}, 0, 6)) {
                            int i7 = i62 + 1;
                            if (am1.d2(str3, ":activities")) {
                                int j2 = am1.j2(str3, ":", 0, false, 6);
                                int n2 = am1.n2(str3, "/", 6);
                                if (i4 <= j2 && j2 < n2) {
                                    String substring = str3.substring(j2 + 1, n2);
                                    xk1.z(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                                    String obj2 = am1.D2(substring).toString();
                                    Pattern compile = Pattern.compile(" +");
                                    xk1.z(compile, "compile(pattern)");
                                    xk1.A(obj2, "input");
                                    am1.u2(0);
                                    Matcher matcher = compile.matcher(obj2);
                                    if (matcher.find()) {
                                        ArrayList arrayList3 = new ArrayList(10);
                                        int i8 = 0;
                                        do {
                                            arrayList3.add(obj2.subSequence(i8, matcher.start()).toString());
                                            i8 = matcher.end();
                                        } while (matcher.find());
                                        arrayList3.add(obj2.subSequence(i8, obj2.length()).toString());
                                        list = arrayList3;
                                    } else {
                                        list = xk1.D0(obj2.toString());
                                    }
                                    if (list.size() >= 3) {
                                        String str4 = (String) list.get(0);
                                        if (list.contains("TOP") || xk1.g(str4, "fg") || xk1.g(str4, "fore") || xk1.g(str4, "vis") || xk1.g(str4, "vis+")) {
                                            for (String str5 : list) {
                                                if (xk0Var.f717a.c(str5)) {
                                                    String substring2 = str5.substring(am1.j2(str5, ":", 0, false, 6) + 1, am1.j2(str5, "/", 0, false, 6));
                                                    xk1.z(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
                                                    arrayList.add(substring2);
                                                }
                                            }
                                        }
                                    }
                                    i2 = 1;
                                    if (i62 <= 9) {
                                        break;
                                    }
                                    i62 = i7;
                                    i4 = i2;
                                }
                            }
                            i2 = i4;
                            if (i62 <= 9) {
                            }
                        }
                    }
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    arrayList = (ArrayList) wk0Var2.f;
                    xk1.B1(obj);
                    str2 = (String) obj;
                    if (am1.d2(str2, "/")) {
                        String substring3 = str2.substring(0, am1.j2(str2, "/", 0, false, 6));
                        xk1.z(substring3, "this as java.lang.String…ing(startIndex, endIndex)");
                        arrayList.add(substring3);
                    }
                }
                return arrayList;
            }
        }
        wk0Var = new wk0(this, kzVar);
        wk0 wk0Var22 = wk0Var;
        Object obj3 = wk0Var22.h;
        m00 m00Var2 = m00.c;
        i = wk0Var22.j;
        int i42 = 1;
        if (i != 0) {
        }
        return arrayList;
    }
}
