package a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public abstract class sq extends xk1 {
    public static List X1(Object[] objArr) {
        xk1.A(objArr, "<this>");
        List asList = Arrays.asList(objArr);
        xk1.z(asList, "asList(this)");
        return asList;
    }

    public static int Y1(Iterable iterable, int i) {
        xk1.A(iterable, "<this>");
        return iterable instanceof Collection ? ((Collection) iterable).size() : i;
    }

    public static boolean Z1(Object[] objArr, Object obj) {
        xk1.A(objArr, "<this>");
        return f2(objArr, obj) >= 0;
    }

    public static final void a2(Object[] objArr, Object[] objArr2, int i, int i2, int i3) {
        xk1.A(objArr, "<this>");
        xk1.A(objArr2, "destination");
        System.arraycopy(objArr, i2, objArr2, i, i3 - i2);
    }

    public static final Object[] b2(int i, int i2, Object[] objArr) {
        int length = objArr.length;
        if (i2 <= length) {
            Object[] copyOfRange = Arrays.copyOfRange(objArr, i, i2);
            xk1.z(copyOfRange, "copyOfRange(this, fromIndex, toIndex)");
            return copyOfRange;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i2 + ") is greater than size (" + length + ").");
    }

    public static final void c2(Object[] objArr, int i, int i2) {
        xk1.A(objArr, "<this>");
        Arrays.fill(objArr, i, i2, (Object) null);
    }

    public static Object d2(Object[] objArr) {
        xk1.A(objArr, "<this>");
        if (objArr.length != 0) {
            return objArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static HashMap e2(y61... y61VarArr) {
        HashMap hashMap = new HashMap(xk1.G0(y61VarArr.length));
        i2(hashMap, y61VarArr);
        return hashMap;
    }

    public static int f2(Object[] objArr, Object obj) {
        xk1.A(objArr, "<this>");
        int i = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i < length) {
                if (objArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i < length2) {
            if (xk1.g(obj, objArr[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static String g2(Object[] objArr, String str) {
        xk1.A(objArr, "<this>");
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i = 0;
        for (Object obj : objArr) {
            i++;
            if (i > 1) {
                sb.append((CharSequence) str);
            }
            xk1.c(sb, obj, null);
        }
        sb.append((CharSequence) "");
        String sb2 = sb.toString();
        xk1.z(sb2, "joinTo(StringBuilder(), …ed, transform).toString()");
        return sb2;
    }

    public static Object h2(Object[] objArr) {
        if (objArr.length != 0) {
            return objArr[objArr.length - 1];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static final void i2(HashMap hashMap, y61[] y61VarArr) {
        for (y61 y61Var : y61VarArr) {
            hashMap.put(y61Var.c, y61Var.d);
        }
    }

    public static char j2(char[] cArr) {
        xk1.A(cArr, "<this>");
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static Object[] k2(Object[] objArr, qv0 qv0Var) {
        return qv0Var.isEmpty() ? b2(0, 0, objArr) : b2(Integer.valueOf(qv0Var.c).intValue(), Integer.valueOf(qv0Var.d).intValue() + 1, objArr);
    }

    public static void l2(Object[] objArr, Comparator comparator) {
        xk1.A(objArr, "<this>");
        if (objArr.length > 1) {
            Arrays.sort(objArr, comparator);
        }
    }

    public static final void m2(HashSet hashSet, Object[] objArr) {
        xk1.A(objArr, "<this>");
        for (Object obj : objArr) {
            hashSet.add(obj);
        }
    }

    public static List n2(Object[] objArr) {
        xk1.A(objArr, "<this>");
        int length = objArr.length;
        return length != 0 ? length != 1 ? new ArrayList(new iq(objArr, false)) : xk1.D0(objArr[0]) : ud0.c;
    }

    public static Map o2(ArrayList arrayList) {
        vd0 vd0Var = vd0.c;
        int size = arrayList.size();
        if (size == 0) {
            return vd0Var;
        }
        if (size != 1) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(xk1.G0(arrayList.size()));
            p2(arrayList, linkedHashMap);
            return linkedHashMap;
        }
        y61 y61Var = (y61) arrayList.get(0);
        xk1.A(y61Var, "pair");
        Map singletonMap = Collections.singletonMap(y61Var.c, y61Var.d);
        xk1.z(singletonMap, "singletonMap(pair.first, pair.second)");
        return singletonMap;
    }

    public static final void p2(ArrayList arrayList, LinkedHashMap linkedHashMap) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            y61 y61Var = (y61) it.next();
            linkedHashMap.put(y61Var.c, y61Var.d);
        }
    }
}
