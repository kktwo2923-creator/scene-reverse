package a;

/* loaded from: classes.dex */
public final class ww0 extends hw0 {
    public ww0(wr0... wr0VarArr) {
        xk1.A(wr0VarArr, "items");
        for (wr0 wr0Var : wr0VarArr) {
            xw0 xw0Var = new xw0();
            wr0Var.i(xw0Var);
            e(xw0Var);
        }
    }

    public ww0(Object... objArr) {
        xk1.A(objArr, "items");
        for (Object obj : objArr) {
            if (obj instanceof is0) {
                throw new Exception(this + " 函数不能作为数据，请避免将 json{ ... } 写成 { ... }");
            }
            e(obj);
        }
    }
}
