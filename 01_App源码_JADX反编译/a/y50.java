package a;

/* loaded from: classes.dex */
public final class y50 extends om1 implements as0 {
    public final /* synthetic */ e60 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y50(e60 e60Var, kz kzVar) {
        super(2, kzVar);
        this.g = e60Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new y50(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        int i = w80.f674a;
        return nv1.K(this.g.f127a, null);
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((y50) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
