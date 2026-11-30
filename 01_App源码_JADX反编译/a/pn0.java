package a;

/* loaded from: classes.dex */
public final class pn0 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ do0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pn0(do0 do0Var, kz kzVar) {
        super(2, kzVar);
        this.h = do0Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new pn0(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            this.g = 1;
            if (do0.T(this.h, this) == m00Var) {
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
        return ((pn0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
