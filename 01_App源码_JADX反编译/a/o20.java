package a;

/* loaded from: classes.dex */
public final class o20 extends om1 implements as0 {
    public final /* synthetic */ Boolean g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o20(Boolean bool, kz kzVar) {
        super(2, kzVar);
        this.g = bool;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new o20(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        f30 f30Var = f30.f142a;
        Boolean bool = Boolean.TRUE;
        Boolean bool2 = this.g;
        f30.M("accessibility-daemon", xk1.g(bool2, bool) ? "60" : bool2 == null ? "-1" : "0", new Long(10000L));
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        o20 o20Var = (o20) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        o20Var.e(ur1Var);
        return ur1Var;
    }
}
