package a;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class hw0 {

    /* renamed from: a, reason: collision with root package name */
    public final List f227a;

    public hw0() {
        this.f227a = new ArrayList();
    }

    public hw0(Object obj) {
        if (!obj.getClass().isArray()) {
            throw new iw0("Not a primitive array: " + obj.getClass());
        }
        int length = Array.getLength(obj);
        this.f227a = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            e(jw0.s(Array.get(obj, i)));
        }
    }

    public hw0(String str) {
        Object c = new wl(str).c();
        if (c instanceof hw0) {
            this.f227a = ((hw0) c).f227a;
        } else {
            xk1.N1(c, "JSONArray");
            throw null;
        }
    }

    public final Object a(int i) {
        List list = this.f227a;
        try {
            Object obj = list.get(i);
            if (obj != null) {
                return obj;
            }
            throw new iw0("Value at " + i + " is null.");
        } catch (IndexOutOfBoundsException e) {
            throw new iw0("Index " + i + " out of range [0.." + list.size() + ")", e);
        }
    }

    public final int b(int i) {
        Object a2 = a(i);
        Integer F1 = xk1.F1(a2);
        if (F1 != null) {
            return F1.intValue();
        }
        xk1.M1(Integer.valueOf(i), a2, "int");
        throw null;
    }

    public final jw0 c(int i) {
        Object a2 = a(i);
        if (a2 instanceof jw0) {
            return (jw0) a2;
        }
        xk1.M1(Integer.valueOf(i), a2, "JSONObject");
        throw null;
    }

    public final String d(int i) {
        Object a2 = a(i);
        String I1 = xk1.I1(a2);
        if (I1 != null) {
            return I1;
        }
        xk1.M1(Integer.valueOf(i), a2, "String");
        throw null;
    }

    public final void e(Object obj) {
        this.f227a.add(obj);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof hw0) && ((hw0) obj).f227a.equals(this.f227a);
    }

    public final void f(ql qlVar) {
        kw0 kw0Var = kw0.c;
        qlVar.I(kw0Var, "[");
        Iterator it = this.f227a.iterator();
        while (it.hasNext()) {
            qlVar.X(it.next());
        }
        qlVar.d(kw0Var, kw0.d, "]");
    }

    public final int hashCode() {
        return this.f227a.hashCode();
    }

    public final String toString() {
        try {
            ql qlVar = new ql(6, 0);
            f(qlVar);
            return qlVar.toString();
        } catch (iw0 unused) {
            return null;
        }
    }
}
