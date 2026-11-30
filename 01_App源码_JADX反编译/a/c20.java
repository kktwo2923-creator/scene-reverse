package a;

/* loaded from: classes.dex */
public final class c20 extends om1 implements as0 {
    public int g;

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new c20(2, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            f30 f30Var = f30.f142a;
            this.g = 1;
            obj = f30Var.S(this);
            if (obj == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xk1.B1(obj);
                f30 f30Var2 = f30.f142a;
                f30.P(f30.t);
                f30.E(Boolean.valueOf(f30.s));
                return ur1.f627a;
            }
            xk1.B1(obj);
        }
        String str = (String) obj;
        if (str.length() > 0 && !xk1.g(str, "error") && !xk1.g(f30.k, str)) {
            f30.k = str;
        }
        if (f30.e.length() > 0) {
            f30 f30Var3 = f30.f142a;
            f30.g(f30.e);
        }
        this.g = 2;
        if (q30.I(500L, this) == m00Var) {
            return m00Var;
        }
        f30 f30Var22 = f30.f142a;
        f30.P(f30.t);
        f30.E(Boolean.valueOf(f30.s));
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((c20) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
