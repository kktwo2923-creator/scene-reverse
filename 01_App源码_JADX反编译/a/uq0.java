package a;

/* loaded from: classes.dex */
public final class uq0 extends om1 implements as0 {
    public final /* synthetic */ zq0 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uq0(zq0 zq0Var, kz kzVar) {
        super(2, kzVar);
        this.g = zq0Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new uq0(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        xm0 d = this.g.d();
        if (d != null) {
            d.finishAfterTransition();
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        uq0 uq0Var = (uq0) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        uq0Var.e(ur1Var);
        return ur1Var;
    }
}
