package a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class k21 {
    public static int a(String str) {
        String substring = str.substring(am1.j2(str, ":", 0, false, 6) + 1, am1.n2(str, " ", 6));
        xk1.z(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        int length = substring.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = xk1.H(substring.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        return Integer.parseInt(substring.subSequence(i, length + 1).toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x013a A[EDGE_INSN: B:48:0x013a->B:45:0x013a BREAK  A[LOOP:1: B:23:0x00d9->B:28:0x0137], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(kz kzVar) {
        j21 j21Var;
        int i;
        k21 k21Var;
        int i2;
        Matcher matcher;
        List list;
        Collection collection;
        int length;
        if (kzVar instanceof j21) {
            j21Var = (j21) kzVar;
            int i3 = j21Var.i;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                j21Var.i = i3 - Integer.MIN_VALUE;
                Object obj = j21Var.g;
                m00 m00Var = m00.c;
                i = j21Var.i;
                if (i != 0) {
                    xk1.B1(obj);
                    lx0 lx0Var = lx0.f363a;
                    j21Var.f = this;
                    j21Var.i = 1;
                    obj = lx0Var.e("/proc/meminfo", j21Var);
                    if (obj == m00Var) {
                        return m00Var;
                    }
                    k21Var = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    k21Var = j21Var.f;
                    xk1.B1(obj);
                }
                CharSequence charSequence = (CharSequence) obj;
                Pattern compile = Pattern.compile("\n");
                xk1.z(compile, "compile(pattern)");
                xk1.A(charSequence, "input");
                i2 = 0;
                am1.u2(0);
                matcher = compile.matcher(charSequence);
                if (matcher.find()) {
                    list = xk1.D0(charSequence.toString());
                } else {
                    ArrayList arrayList = new ArrayList(10);
                    int i4 = 0;
                    do {
                        arrayList.add(charSequence.subSequence(i4, matcher.start()).toString());
                        i4 = matcher.end();
                    } while (matcher.find());
                    arrayList.add(charSequence.subSequence(i4, charSequence.length()).toString());
                    list = arrayList;
                }
                if (!list.isEmpty()) {
                    ListIterator listIterator = list.listIterator(list.size());
                    while (listIterator.hasPrevious()) {
                        if (((String) listIterator.previous()).length() != 0) {
                            collection = ww.M2(list, listIterator.nextIndex() + 1);
                            break;
                        }
                    }
                }
                collection = ud0.c;
                String[] strArr = (String[]) collection.toArray(new String[0]);
                i21 i21Var = new i21();
                length = strArr.length;
                while (true) {
                    if (i2 < length) {
                        break;
                    }
                    String str = strArr[i2];
                    if (am1.z2(str, "MemTotal")) {
                        k21Var.getClass();
                        i21Var.f234a = a(str);
                    } else if (am1.z2(str, "MemAvailable")) {
                        k21Var.getClass();
                        i21Var.b = a(str);
                    } else if (am1.z2(str, "SwapCached")) {
                        k21Var.getClass();
                        i21Var.c = a(str);
                    } else if (am1.z2(str, "SwapTotal")) {
                        k21Var.getClass();
                        i21Var.d = a(str);
                    } else if (am1.z2(str, "SwapFree")) {
                        k21Var.getClass();
                        i21Var.e = a(str);
                        break;
                    }
                    i2++;
                }
                return i21Var;
            }
        }
        j21Var = new j21(this, kzVar);
        Object obj2 = j21Var.g;
        m00 m00Var2 = m00.c;
        i = j21Var.i;
        if (i != 0) {
        }
        CharSequence charSequence2 = (CharSequence) obj2;
        Pattern compile2 = Pattern.compile("\n");
        xk1.z(compile2, "compile(pattern)");
        xk1.A(charSequence2, "input");
        i2 = 0;
        am1.u2(0);
        matcher = compile2.matcher(charSequence2);
        if (matcher.find()) {
        }
        if (!list.isEmpty()) {
        }
        collection = ud0.c;
        String[] strArr2 = (String[]) collection.toArray(new String[0]);
        i21 i21Var2 = new i21();
        length = strArr2.length;
        while (true) {
            if (i2 < length) {
            }
            i2++;
        }
        return i21Var2;
    }
}
