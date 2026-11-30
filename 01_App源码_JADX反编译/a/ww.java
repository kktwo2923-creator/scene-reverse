package a;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class ww extends vw {
    public static final void A2(Iterable iterable, StringBuilder sb, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, wr0 wr0Var) {
        xk1.A(iterable, "<this>");
        xk1.A(charSequence, "separator");
        xk1.A(charSequence2, "prefix");
        xk1.A(charSequence3, "postfix");
        xk1.A(charSequence4, "truncated");
        sb.append(charSequence2);
        int i2 = 0;
        for (Object obj : iterable) {
            i2++;
            if (i2 > 1) {
                sb.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            } else {
                xk1.c(sb, obj, wr0Var);
            }
        }
        if (i >= 0 && i2 > i) {
            sb.append(charSequence4);
        }
        sb.append(charSequence3);
    }

    public static String B2(Iterable iterable, String str, String str2, String str3, wr0 wr0Var, int i) {
        if ((i & 1) != 0) {
            str = ", ";
        }
        String str4 = str;
        String str5 = (i & 2) != 0 ? "" : str2;
        String str6 = (i & 4) != 0 ? "" : str3;
        int i2 = (i & 8) != 0 ? -1 : 0;
        CharSequence charSequence = (i & 16) != 0 ? "..." : null;
        wr0 wr0Var2 = (i & 32) != 0 ? null : wr0Var;
        xk1.A(iterable, "<this>");
        xk1.A(str4, "separator");
        xk1.A(str5, "prefix");
        xk1.A(str6, "postfix");
        xk1.A(charSequence, "truncated");
        StringBuilder sb = new StringBuilder();
        A2(iterable, sb, str4, str5, str6, i2, charSequence, wr0Var2);
        String sb2 = sb.toString();
        xk1.z(sb2, "joinTo(StringBuilder(), …ed, transform).toString()");
        return sb2;
    }

    public static Object C2(Collection collection) {
        if (collection instanceof List) {
            return D2((List) collection);
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static Object D2(List list) {
        xk1.A(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(xk1.m0(list));
    }

    public static Object E2(List list) {
        xk1.A(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    public static Comparable F2(List list) {
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) < 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    public static Double G2(List list) {
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            return null;
        }
        double doubleValue = ((Number) it.next()).doubleValue();
        while (it.hasNext()) {
            doubleValue = Math.max(doubleValue, ((Number) it.next()).doubleValue());
        }
        return Double.valueOf(doubleValue);
    }

    public static Float H2(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float floatValue = ((Number) it.next()).floatValue();
        while (it.hasNext()) {
            floatValue = Math.max(floatValue, ((Number) it.next()).floatValue());
        }
        return Float.valueOf(floatValue);
    }

    public static Comparable I2(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) > 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    public static Float J2(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float floatValue = ((Number) it.next()).floatValue();
        while (it.hasNext()) {
            floatValue = Math.min(floatValue, ((Number) it.next()).floatValue());
        }
        return Float.valueOf(floatValue);
    }

    public static List K2(List list) {
        if (list.size() <= 1) {
            return P2(list);
        }
        Object[] array = list.toArray(new Comparable[0]);
        Comparable[] comparableArr = (Comparable[]) array;
        xk1.A(comparableArr, "<this>");
        if (comparableArr.length > 1) {
            Arrays.sort(comparableArr);
        }
        return sq.X1(array);
    }

    public static List L2(Iterable iterable, Comparator comparator) {
        xk1.A(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            List R2 = R2(iterable);
            uw.q2(R2, comparator);
            return R2;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return P2(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        sq.l2(array, comparator);
        return sq.X1(array);
    }

    public static List M2(List list, int i) {
        xk1.A(list, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(dl1.f("Requested element count ", i, " is less than zero.").toString());
        }
        if (i == 0) {
            return ud0.c;
        }
        if (i >= list.size()) {
            return P2(list);
        }
        if (i == 1) {
            return xk1.D0(w2(list));
        }
        ArrayList arrayList = new ArrayList(i);
        Iterator it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return xk1.S0(arrayList);
    }

    public static boolean[] N2(ArrayList arrayList) {
        boolean[] zArr = new boolean[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            zArr[i] = ((Boolean) it.next()).booleanValue();
            i++;
        }
        return zArr;
    }

    public static void O2(Iterable iterable, AbstractCollection abstractCollection) {
        xk1.A(iterable, "<this>");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }

    public static List P2(Iterable iterable) {
        xk1.A(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return xk1.S0(R2(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return ud0.c;
        }
        if (size != 1) {
            return Q2(collection);
        }
        return xk1.D0(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
    }

    public static ArrayList Q2(Collection collection) {
        xk1.A(collection, "<this>");
        return new ArrayList(collection);
    }

    public static final List R2(Iterable iterable) {
        xk1.A(iterable, "<this>");
        if (iterable instanceof Collection) {
            return Q2((Collection) iterable);
        }
        ArrayList arrayList = new ArrayList();
        O2(iterable, arrayList);
        return arrayList;
    }

    public static Set S2(ArrayList arrayList) {
        wd0 wd0Var = wd0.c;
        int size = arrayList.size();
        if (size == 0) {
            return wd0Var;
        }
        if (size != 1) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(xk1.G0(arrayList.size()));
            O2(arrayList, linkedHashSet);
            return linkedHashSet;
        }
        Set singleton = Collections.singleton(arrayList.get(0));
        xk1.z(singleton, "singleton(element)");
        return singleton;
    }

    public static bv0 T2(Iterable iterable) {
        xk1.A(iterable, "<this>");
        return new bv0(new rq(2, iterable));
    }

    public static double s2(ArrayList arrayList) {
        xk1.A(arrayList, "<this>");
        Iterator it = arrayList.iterator();
        double d = 0.0d;
        int i = 0;
        while (it.hasNext()) {
            d += ((Number) it.next()).doubleValue();
            i++;
            if (i < 0) {
                throw new ArithmeticException("Count overflow has happened.");
            }
        }
        if (i == 0) {
            return Double.NaN;
        }
        return d / i;
    }

    public static double t2(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        double d = 0.0d;
        int i = 0;
        while (it.hasNext()) {
            d += ((Number) it.next()).intValue();
            i++;
            if (i < 0) {
                throw new ArithmeticException("Count overflow has happened.");
            }
        }
        if (i == 0) {
            return Double.NaN;
        }
        return d / i;
    }

    public static ArrayList u2(ArrayList arrayList) {
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList((size / 500) + (size % 500 == 0 ? 0 : 1));
        for (int i = 0; i >= 0 && i < size; i += 500) {
            int i2 = size - i;
            if (500 <= i2) {
                i2 = 500;
            }
            ArrayList arrayList3 = new ArrayList(i2);
            for (int i3 = 0; i3 < i2; i3++) {
                arrayList3.add(arrayList.get(i3 + i));
            }
            arrayList2.add(arrayList3);
        }
        return arrayList2;
    }

    public static boolean v2(Iterable iterable, Object obj) {
        int i;
        xk1.A(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(obj);
        }
        if (!(iterable instanceof List)) {
            int i2 = 0;
            for (Object obj2 : iterable) {
                if (i2 < 0) {
                    xk1.A1();
                    throw null;
                }
                if (xk1.g(obj, obj2)) {
                    i = i2;
                } else {
                    i2++;
                }
            }
            return false;
        }
        i = ((List) iterable).indexOf(obj);
        return i >= 0;
    }

    public static Object w2(List list) {
        xk1.A(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object x2(h11 h11Var) {
        if (h11Var instanceof List) {
            List list = (List) h11Var;
            if (list.isEmpty()) {
                return null;
            }
            return list.get(0);
        }
        Iterator it = h11Var.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static Object y2(List list) {
        xk1.A(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static Object z2(List list, int i) {
        xk1.A(list, "<this>");
        if (i < 0 || i > xk1.m0(list)) {
            return null;
        }
        return list.get(i);
    }
}
