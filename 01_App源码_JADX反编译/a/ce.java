package a;

/* loaded from: classes.dex */
public final class ce extends om1 implements as0 {
    public final /* synthetic */ v80 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ce(v80 v80Var, kz kzVar) {
        super(2, kzVar);
        this.g = v80Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ce(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        this.g.a();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        ce ceVar = (ce) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        ceVar.e(ur1Var);
        return ur1Var;
    }
}
