package a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class am1 extends yl1 {
    public static final String A2(CharSequence charSequence, qv0 qv0Var) {
        xk1.A(charSequence, "<this>");
        xk1.A(qv0Var, "range");
        return charSequence.subSequence(Integer.valueOf(qv0Var.c).intValue(), Integer.valueOf(qv0Var.d).intValue() + 1).toString();
    }

    public static String B2(String str, char c, String str2) {
        xk1.A(str, "<this>");
        xk1.A(str2, "missingDelimiterValue");
        int m2 = m2(str, c);
        if (m2 == -1) {
            return str2;
        }
        String substring = str.substring(m2 + 1, str.length());
        xk1.z(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public static String C2(String str, String str2) {
        int j2 = j2(str, str2, 0, false, 6);
        if (j2 == -1) {
            return str;
        }
        String substring = str.substring(0, j2);
        xk1.z(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public static CharSequence D2(CharSequence charSequence) {
        xk1.A(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean B0 = xk1.B0(charSequence.charAt(!z ? i : length));
            if (z) {
                if (!B0) {
                    break;
                }
                length--;
            } else if (B0) {
                i++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    public static CharSequence E2(String str) {
        xk1.A(str, "<this>");
        int length = str.length() - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (!xk1.B0(str.charAt(length))) {
                    return str.subSequence(0, length + 1);
                }
                if (i < 0) {
                    break;
                }
                length = i;
            }
        }
        return "";
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001e, code lost:
    
        if (r1 >= 0) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0026, code lost:
    
        r7 = r7.subSequence(0, r0 + 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001c, code lost:
    
        if (r5 < 0) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String F2(String str, char... cArr) {
        xk1.A(str, "<this>");
        int length = str.length() - 1;
        if (length >= 0) {
            loop0: while (true) {
                int i = length - 1;
                char charAt = str.charAt(length);
                int length2 = cArr.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        break loop0;
                    }
                    if (charAt == cArr[i2]) {
                        break;
                    }
                    i2++;
                }
                length = i;
            }
        }
        CharSequence charSequence = "";
        return charSequence.toString();
    }

    public static int b2(String str, String str2) {
        xk1.A(str, "<this>");
        xk1.A(str2, "other");
        return str.compareToIgnoreCase(str2);
    }

    public static boolean c2(CharSequence charSequence, char c) {
        xk1.A(charSequence, "<this>");
        return i2(charSequence, c, false, 2) >= 0;
    }

    public static boolean d2(CharSequence charSequence, CharSequence charSequence2) {
        xk1.A(charSequence, "<this>");
        xk1.A(charSequence2, "other");
        if (charSequence2 instanceof String) {
            if (j2(charSequence, (String) charSequence2, 0, false, 2) < 0) {
                return false;
            }
        } else if (h2(charSequence, charSequence2, 0, charSequence.length(), false, false) < 0) {
            return false;
        }
        return true;
    }

    public static boolean e2(String str, String str2, boolean z) {
        xk1.A(str, "<this>");
        return !z ? str.endsWith(str2) : r2(str.length() - str2.length(), 0, str2.length(), str, str2, true);
    }

    public static final int f2(CharSequence charSequence) {
        xk1.A(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int g2(int i, CharSequence charSequence, String str, boolean z) {
        xk1.A(charSequence, "<this>");
        xk1.A(str, "string");
        return (z || !(charSequence instanceof String)) ? h2(charSequence, str, i, charSequence.length(), z, false) : ((String) charSequence).indexOf(str, i);
    }

    public static final int h2(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        ov0 ov0Var;
        if (z2) {
            int f2 = f2(charSequence);
            if (i > f2) {
                i = f2;
            }
            if (i2 < 0) {
                i2 = 0;
            }
            ov0Var = new ov0(i, i2, -1);
        } else {
            if (i < 0) {
                i = 0;
            }
            int length = charSequence.length();
            if (i2 > length) {
                i2 = length;
            }
            ov0Var = new qv0(i, i2, 1);
        }
        boolean z3 = charSequence instanceof String;
        int i3 = ov0Var.e;
        int i4 = ov0Var.d;
        int i5 = ov0Var.c;
        if (z3 && (charSequence2 instanceof String)) {
            if ((i3 > 0 && i5 <= i4) || (i3 < 0 && i4 <= i5)) {
                while (!r2(0, i5, charSequence2.length(), (String) charSequence2, (String) charSequence, z)) {
                    if (i5 != i4) {
                        i5 += i3;
                    }
                }
                return i5;
            }
        } else if ((i3 > 0 && i5 <= i4) || (i3 < 0 && i4 <= i5)) {
            while (!s2(charSequence2, 0, charSequence, i5, charSequence2.length(), z)) {
                if (i5 != i4) {
                    i5 += i3;
                }
            }
            return i5;
        }
        return -1;
    }

    public static int i2(CharSequence charSequence, char c, boolean z, int i) {
        if ((i & 4) != 0) {
            z = false;
        }
        xk1.A(charSequence, "<this>");
        return (z || !(charSequence instanceof String)) ? k2(0, charSequence, z, new char[]{c}) : ((String) charSequence).indexOf(c, 0);
    }

    public static /* synthetic */ int j2(CharSequence charSequence, String str, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return g2(i, charSequence, str, z);
    }

    public static final int k2(int i, CharSequence charSequence, boolean z, char[] cArr) {
        xk1.A(charSequence, "<this>");
        xk1.A(cArr, "chars");
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(sq.j2(cArr), i);
        }
        if (i < 0) {
            i = 0;
        }
        pv0 it = new qv0(i, f2(charSequence), 1).iterator();
        while (it.e) {
            int b = it.b();
            char charAt = charSequence.charAt(b);
            for (char c : cArr) {
                if (xk1.Y(c, charAt, z)) {
                    return b;
                }
            }
        }
        return -1;
    }

    public static boolean l2(CharSequence charSequence) {
        xk1.A(charSequence, "<this>");
        if (charSequence.length() == 0) {
            return true;
        }
        Iterable qv0Var = new qv0(0, charSequence.length() - 1, 1);
        if ((qv0Var instanceof Collection) && ((Collection) qv0Var).isEmpty()) {
            return true;
        }
        Iterator it = qv0Var.iterator();
        while (it.hasNext()) {
            if (!xk1.B0(charSequence.charAt(((pv0) it).b()))) {
                return false;
            }
        }
        return true;
    }

    public static int m2(CharSequence charSequence, char c) {
        int f2 = f2(charSequence);
        xk1.A(charSequence, "<this>");
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(c, f2);
        }
        char[] cArr = {c};
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(sq.j2(cArr), f2);
        }
        int f22 = f2(charSequence);
        if (f2 > f22) {
            f2 = f22;
        }
        while (-1 < f2) {
            if (xk1.Y(cArr[0], charSequence.charAt(f2), false)) {
                return f2;
            }
            f2--;
        }
        return -1;
    }

    public static int n2(CharSequence charSequence, String str, int i) {
        int f2 = (i & 2) != 0 ? f2(charSequence) : 0;
        xk1.A(charSequence, "<this>");
        xk1.A(str, "string");
        return !(charSequence instanceof String) ? h2(charSequence, str, f2, 0, false, true) : ((String) charSequence).lastIndexOf(str, f2);
    }

    public static String o2(String str, int i, char c) {
        CharSequence charSequence;
        xk1.A(str, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(dl1.f("Desired length ", i, " is less than zero."));
        }
        if (i <= str.length()) {
            charSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb = new StringBuilder(i);
            sb.append((CharSequence) str);
            pv0 it = new qv0(1, i - str.length(), 1).iterator();
            while (it.e) {
                it.b();
                sb.append(c);
            }
            charSequence = sb;
        }
        return charSequence.toString();
    }

    public static String p2(String str) {
        CharSequence charSequence;
        xk1.A(str, "<this>");
        if (6 <= str.length()) {
            charSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb = new StringBuilder(6);
            pv0 it = new qv0(1, 6 - str.length(), 1).iterator();
            while (it.e) {
                it.b();
                sb.append(' ');
            }
            sb.append((CharSequence) str);
            charSequence = sb;
        }
        return charSequence.toString();
    }

    public static w40 q2(CharSequence charSequence, String[] strArr, boolean z, int i) {
        u2(i);
        return new w40(charSequence, 0, i, new zl1(sq.X1(strArr), z, 1));
    }

    public static final boolean r2(int i, int i2, int i3, String str, String str2, boolean z) {
        xk1.A(str, "<this>");
        xk1.A(str2, "other");
        return !z ? str.regionMatches(i, str2, i2, i3) : str.regionMatches(z, i, str2, i2, i3);
    }

    public static final boolean s2(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        xk1.A(charSequence, "<this>");
        xk1.A(charSequence2, "other");
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!xk1.Y(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    public static String t2(String str, String str2, String str3) {
        xk1.A(str, "<this>");
        xk1.A(str2, "oldValue");
        xk1.A(str3, "newValue");
        int g2 = g2(0, str, str2, false);
        if (g2 < 0) {
            return str;
        }
        int length = str2.length();
        int i = length >= 1 ? length : 1;
        int length2 = str3.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        int i2 = 0;
        do {
            sb.append((CharSequence) str, i2, g2);
            sb.append(str3);
            i2 = g2 + length;
            if (g2 >= str.length()) {
                break;
            }
            g2 = g2(g2 + i, str, str2, false);
        } while (g2 > 0);
        sb.append((CharSequence) str, i2, str.length());
        String sb2 = sb.toString();
        xk1.z(sb2, "stringBuilder.append(this, i, length).toString()");
        return sb2;
    }

    public static final void u2(int i) {
        if (i < 0) {
            throw new IllegalArgumentException(wk1.d("Limit must be non-negative, but was ", i).toString());
        }
    }

    public static final List v2(int i, CharSequence charSequence, String str, boolean z) {
        u2(i);
        int i2 = 0;
        int g2 = g2(0, charSequence, str, z);
        if (g2 == -1 || i == 1) {
            return xk1.D0(charSequence.toString());
        }
        boolean z2 = i > 0;
        int i3 = 10;
        if (z2 && i <= 10) {
            i3 = i;
        }
        ArrayList arrayList = new ArrayList(i3);
        do {
            arrayList.add(charSequence.subSequence(i2, g2).toString());
            i2 = str.length() + g2;
            if (z2 && arrayList.size() == i - 1) {
                break;
            }
            g2 = g2(i2, charSequence, str, z);
        } while (g2 != -1);
        arrayList.add(charSequence.subSequence(i2, charSequence.length()).toString());
        return arrayList;
    }

    public static List w2(CharSequence charSequence, String[] strArr, int i, int i2) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        xk1.A(charSequence, "<this>");
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                return v2(i, charSequence, str, false);
            }
        }
        bv0 bv0Var = new bv0(q2(charSequence, strArr, false, i));
        ArrayList arrayList = new ArrayList(sq.Y1(bv0Var, 10));
        Iterator it = bv0Var.iterator();
        while (it.hasNext()) {
            arrayList.add(A2(charSequence, (qv0) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static List x2(String str, char[] cArr) {
        xk1.A(str, "<this>");
        boolean z = false;
        Object[] objArr = 0;
        if (cArr.length == 1) {
            return v2(0, str, String.valueOf(cArr[0]), false);
        }
        u2(0);
        bv0 bv0Var = new bv0(new w40(str, 0, 0, new zl1(cArr, z, objArr == true ? 1 : 0)));
        ArrayList arrayList = new ArrayList(sq.Y1(bv0Var, 10));
        Iterator it = bv0Var.iterator();
        while (it.hasNext()) {
            arrayList.add(A2(str, (qv0) it.next()));
        }
        return arrayList;
    }

    public static boolean y2(CharSequence charSequence, String str) {
        return charSequence instanceof String ? z2((String) charSequence, str) : s2(charSequence, 0, str, 0, str.length(), false);
    }

    public static boolean z2(String str, String str2) {
        xk1.A(str, "<this>");
        xk1.A(str2, "prefix");
        return str.startsWith(str2);
    }
}
