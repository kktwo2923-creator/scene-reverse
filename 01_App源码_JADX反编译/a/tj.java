package a;

/* loaded from: classes.dex */
public final class tj extends om1 implements as0 {
    public final /* synthetic */ wj g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tj(wj wjVar, kz kzVar) {
        super(2, kzVar);
        this.g = wjVar;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new tj(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        wj wjVar = this.g;
        wjVar.f();
        ta1 ta1Var = wjVar.j;
        xk1.x(ta1Var);
        ta1Var.a();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        tj tjVar = (tj) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        tjVar.e(ur1Var);
        return ur1Var;
    }
}
