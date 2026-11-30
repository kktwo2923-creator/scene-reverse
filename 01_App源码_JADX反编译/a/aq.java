package a;

/* loaded from: classes.dex */
public final class aq extends om1 implements as0 {
    public final /* synthetic */ fq g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aq(fq fqVar, kz kzVar) {
        super(2, kzVar);
        this.g = fqVar;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new aq(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        int i = fq.E;
        this.g.h();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        aq aqVar = (aq) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        aqVar.e(ur1Var);
        return ur1Var;
    }
}
