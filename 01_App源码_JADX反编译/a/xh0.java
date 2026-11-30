package a;

/* loaded from: classes.dex */
public final class xh0 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ gi0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xh0(gi0 gi0Var, kz kzVar) {
        super(2, kzVar);
        this.h = gi0Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new xh0(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            this.h.s.getClass();
            mz.u();
            f30 f30Var = f30.f142a;
            this.g = 1;
            if (f30Var.n(this) == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((xh0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
