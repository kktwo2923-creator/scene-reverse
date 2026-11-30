package a;

/* loaded from: classes.dex */
public final class kp0 extends om1 implements wr0 {
    public int g;
    public final /* synthetic */ pp0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kp0(pp0 pp0Var, kz kzVar) {
        super(1, kzVar);
        this.h = pp0Var;
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            this.g = 1;
            if (pp0.T(this.h, this) == m00Var) {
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

    @Override // a.wr0
    public final Object i(Object obj) {
        return new kp0(this.h, (kz) obj).e(ur1.f627a);
    }
}
