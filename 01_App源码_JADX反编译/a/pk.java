package a;

/* loaded from: classes.dex */
public final class pk extends om1 implements as0 {
    public final /* synthetic */ qk g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pk(qk qkVar, kz kzVar) {
        super(2, kzVar);
        this.g = qkVar;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new pk(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        qk qkVar = this.g;
        if (!qkVar.g.isEmpty()) {
            qkVar.r();
            qkVar.s();
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        pk pkVar = (pk) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        pkVar.e(ur1Var);
        return ur1Var;
    }
}
