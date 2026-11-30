package a;

/* loaded from: classes.dex */
public final class eh1 extends om1 implements as0 {
    public int g;

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new eh1(2, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        ur1 ur1Var = ur1.f627a;
        if (i == 0) {
            xk1.B1(obj);
            f30 f30Var = f30.f142a;
            String str = kh1.n;
            this.g = 1;
            Object L = f30.L(f30Var, "shell-delayed-remove", str, new Long(1000L), this, 8);
            if (L != m00Var) {
                L = ur1Var;
            }
            if (L == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return ur1Var;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((eh1) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
