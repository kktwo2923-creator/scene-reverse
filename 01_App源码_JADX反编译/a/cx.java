package a;

/* loaded from: classes.dex */
public final class cx extends om1 implements wr0 {
    public int g;

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            f30 f30Var = f30.f142a;
            this.g = 1;
            obj = f30.L(f30Var, "dex2oat-clear", "all", new Long(1000L), this, 8);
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

    @Override // a.wr0
    public final Object i(Object obj) {
        return new cx(1, (kz) obj).e(ur1.f627a);
    }
}
