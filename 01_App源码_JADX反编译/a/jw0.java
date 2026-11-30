package a;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class jw0 {
    public static final Double b = Double.valueOf(-0.0d);
    public static final nv1 c = new nv1(4);

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f295a;

    public jw0() {
        this.f295a = new LinkedHashMap();
    }

    public jw0(String str) {
        Object c2 = new wl(str).c();
        if (c2 instanceof jw0) {
            this.f295a = ((jw0) c2).f295a;
        } else {
            xk1.N1(c2, "JSONObject");
            throw null;
        }
    }

    public jw0(Map map) {
        this();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (str == null) {
                throw new NullPointerException("key == null");
            }
            this.f295a.put(str, s(entry.getValue()));
        }
    }

    public static Object s(Object obj) {
        nv1 nv1Var = c;
        if (obj == null) {
            return nv1Var;
        }
        if ((obj instanceof hw0) || (obj instanceof jw0) || obj.equals(nv1Var)) {
            return obj;
        }
        if (obj instanceof Collection) {
            hw0 hw0Var = new hw0();
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                hw0Var.e(s(it.next()));
            }
            return hw0Var;
        }
        if (obj.getClass().isArray()) {
            return new hw0(obj);
        }
        if (obj instanceof Map) {
            return new jw0((Map) obj);
        }
        if (!(obj instanceof Boolean) && !(obj instanceof Byte) && !(obj instanceof Character) && !(obj instanceof Double) && !(obj instanceof Float) && !(obj instanceof Integer) && !(obj instanceof Long) && !(obj instanceof Short) && !(obj instanceof String)) {
            if (obj.getClass().getPackage().getName().startsWith("java.")) {
                return obj.toString();
            }
            return null;
        }
        return obj;
    }

    public final Object a(String str) {
        Object obj = this.f295a.get(str);
        if (obj != null) {
            return obj;
        }
        throw new iw0(dl1.h("No value for ", str));
    }

    public final boolean b(String str) {
        Object a2 = a(str);
        Boolean D1 = xk1.D1(a2);
        if (D1 != null) {
            return D1.booleanValue();
        }
        xk1.M1(str, a2, "boolean");
        throw null;
    }

    public final double c(String str) {
        Object a2 = a(str);
        Double E1 = xk1.E1(a2);
        if (E1 != null) {
            return E1.doubleValue();
        }
        xk1.M1(str, a2, "double");
        throw null;
    }

    public final int d(String str) {
        Object a2 = a(str);
        Integer F1 = xk1.F1(a2);
        if (F1 != null) {
            return F1.intValue();
        }
        xk1.M1(str, a2, "int");
        throw null;
    }

    public final hw0 e(String str) {
        Object a2 = a(str);
        if (a2 instanceof hw0) {
            return (hw0) a2;
        }
        xk1.M1(str, a2, "JSONArray");
        throw null;
    }

    public final jw0 f(String str) {
        Object a2 = a(str);
        if (a2 instanceof jw0) {
            return (jw0) a2;
        }
        xk1.M1(str, a2, "JSONObject");
        throw null;
    }

    public final long g(String str) {
        Object a2 = a(str);
        Long G1 = xk1.G1(a2);
        if (G1 != null) {
            return G1.longValue();
        }
        xk1.M1(str, a2, "long");
        throw null;
    }

    public final String h(String str) {
        Object a2 = a(str);
        String I1 = xk1.I1(a2);
        if (I1 != null) {
            return I1;
        }
        xk1.M1(str, a2, "String");
        throw null;
    }

    public final boolean i(String str) {
        Object obj = this.f295a.get(str);
        return obj == null || obj == c;
    }

    public final Iterator j() {
        return this.f295a.keySet().iterator();
    }

    public final int k(String str, int i) {
        Integer F1 = xk1.F1(this.f295a.get(str));
        return F1 != null ? F1.intValue() : i;
    }

    public final hw0 l(String str) {
        Object obj = this.f295a.get(str);
        if (obj instanceof hw0) {
            return (hw0) obj;
        }
        return null;
    }

    public final long m(String str) {
        Long G1 = xk1.G1(this.f295a.get(str));
        if (G1 != null) {
            return G1.longValue();
        }
        return 0L;
    }

    public final String n(String str) {
        String I1 = xk1.I1(this.f295a.get(str));
        return I1 != null ? I1 : "";
    }

    public final void o(Object obj, String str) {
        LinkedHashMap linkedHashMap = this.f295a;
        if (obj == null) {
            linkedHashMap.remove(str);
            return;
        }
        if (obj instanceof Number) {
            xk1.w(((Number) obj).doubleValue());
        }
        if (str == null) {
            throw new iw0("Names must be non-null");
        }
        linkedHashMap.put(str, obj);
    }

    public final void p(String str, int i) {
        this.f295a.put(str, Integer.valueOf(i));
    }

    public final void q(String str, boolean z) {
        this.f295a.put(str, Boolean.valueOf(z));
    }

    public final String r(int i) {
        ql qlVar = new ql(i);
        t(qlVar);
        return qlVar.toString();
    }

    public final void t(ql qlVar) {
        kw0 kw0Var = kw0.e;
        qlVar.I(kw0Var, "{");
        Iterator it = this.f295a.entrySet().iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            kw0 kw0Var2 = kw0.g;
            if (!hasNext) {
                qlVar.d(kw0Var, kw0Var2, "}");
                return;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            if (str == null) {
                throw new iw0("Names must be non-null");
            }
            kw0 J = qlVar.J();
            if (J == kw0Var2) {
                ((StringBuilder) qlVar.d).append(',');
            } else if (J != kw0Var) {
                throw new iw0("Nesting problem");
            }
            qlVar.F();
            kw0 kw0Var3 = kw0.f;
            ((List) qlVar.e).set(r5.size() - 1, kw0Var3);
            qlVar.U(str);
            qlVar.X(entry.getValue());
        }
    }

    public final String toString() {
        try {
            ql qlVar = new ql(6, 0);
            t(qlVar);
            return qlVar.toString();
        } catch (iw0 unused) {
            return null;
        }
    }
}
