package a;

/* loaded from: classes.dex */
public final class bq extends om1 implements as0 {
    public final /* synthetic */ fq g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bq(fq fqVar, kz kzVar) {
        super(2, kzVar);
        this.g = fqVar;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new bq(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        int i = fq.E;
        fq fqVar = this.g;
        fqVar.getClass();
        a41.d = "";
        fqVar.u = "";
        fqVar.h();
        zl zlVar = zl.c;
        zl.d = true;
        zl.f(true);
        fqVar.k();
        fqVar.j();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        bq bqVar = (bq) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        bqVar.e(ur1Var);
        return ur1Var;
    }
}
