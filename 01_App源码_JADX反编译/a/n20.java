package a;

/* loaded from: classes.dex */
public final class n20 extends om1 implements as0 {
    public int g;

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new n20(2, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            m20 m20Var = new m20(2, null);
            this.g = 1;
            obj = q30.M1(10000L, m20Var, this);
            if (obj == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        String str = (String) obj;
        return str == null ? "error" : str;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((n20) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
