package a;

/* loaded from: classes.dex */
public final class nq0 extends om1 implements as0 {
    public final /* synthetic */ zq0 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nq0(zq0 zq0Var, kz kzVar) {
        super(2, kzVar);
        this.g = zq0Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new nq0(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        ex0[] ex0VarArr = zq0.v0;
        this.g.Z();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        nq0 nq0Var = (nq0) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        nq0Var.e(ur1Var);
        return ur1Var;
    }
}
