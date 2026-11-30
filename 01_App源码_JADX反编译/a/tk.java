package a;

/* loaded from: classes.dex */
public final class tk extends om1 implements as0 {
    public final /* synthetic */ uk g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tk(uk ukVar, kz kzVar) {
        super(2, kzVar);
        this.g = ukVar;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new tk(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        int i = uk.o;
        uk ukVar = this.g;
        ukVar.b();
        ukVar.c();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        tk tkVar = (tk) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        tkVar.e(ur1Var);
        return ur1Var;
    }
}
