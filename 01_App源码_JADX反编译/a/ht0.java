package a;

/* loaded from: classes.dex */
public final class ht0 extends om1 implements as0 {
    public int g;

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ht0(2, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            mz mzVar = rs.e;
            this.g = 1;
            obj = mzVar.m(this);
            if (obj == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return obj;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((ht0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
