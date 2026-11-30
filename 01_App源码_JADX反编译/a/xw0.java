package a;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class xw0 extends jw0 {
    public xw0(wr0 wr0Var) {
        wr0Var.i(this);
    }

    public final void u(String str, wr0 wr0Var) {
        xw0 xw0Var = new xw0();
        wr0Var.i(xw0Var);
        o(xw0Var, str);
    }

    public final void v(String str, Collection collection) {
        xk1.A(collection, "values");
        hw0 hw0Var = new hw0();
        for (Object obj : collection) {
            if (obj instanceof is0) {
                throw new Exception(hw0Var + " 函数不能作为数据，请避免将 json{ ... } 写成 { ... }");
            }
            hw0Var.e(obj);
        }
        o(hw0Var, str);
    }

    public final void w(String str, HashMap hashMap) {
        xk1.A(hashMap, "values");
        jw0 jw0Var = new jw0();
        for (Map.Entry entry : hashMap.entrySet()) {
            if (entry.getValue() instanceof is0) {
                throw new Exception(jw0Var + " 函数不能作为数据，请避免将 json{ ... } 写成 { ... }");
            }
            jw0Var.o(entry.getValue(), (String) entry.getKey());
        }
        o(jw0Var, str);
    }

    public final void x(String str, Object[] objArr) {
        xk1.A(objArr, "values");
        hw0 hw0Var = new hw0();
        for (Object obj : objArr) {
            if (obj instanceof is0) {
                throw new Exception(hw0Var + " 函数不能作为数据，请避免将 json{ ... } 写成 { ... }");
            }
            hw0Var.e(obj);
        }
        o(hw0Var, str);
    }

    public final void y(wr0[] wr0VarArr) {
        o(new ww0((wr0[]) Arrays.copyOf(wr0VarArr, wr0VarArr.length)), "items");
    }
}
