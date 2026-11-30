package a;

/* loaded from: classes.dex */
public final class a30 extends om1 implements as0 {
    public final /* synthetic */ boolean g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a30(boolean z, kz kzVar) {
        super(2, kzVar);
        this.g = z;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new a30(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        f30 f30Var = f30.f142a;
        f30.M("notify-accessibility-state", String.valueOf(this.g), null);
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        a30 a30Var = (a30) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        a30Var.e(ur1Var);
        return ur1Var;
    }
}
