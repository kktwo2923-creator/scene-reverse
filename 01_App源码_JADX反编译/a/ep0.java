package a;

/* loaded from: classes.dex */
public final class ep0 extends om1 implements as0 {
    public final /* synthetic */ pp0 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ep0(pp0 pp0Var, kz kzVar) {
        super(2, kzVar);
        this.g = pp0Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ep0(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        pp0 pp0Var = this.g;
        try {
            ex0[] ex0VarArr = pp0.x0;
            pp0Var.e0();
        } catch (Throwable th) {
            xk1.R(th);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        ep0 ep0Var = (ep0) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        ep0Var.e(ur1Var);
        return ur1Var;
    }
}
