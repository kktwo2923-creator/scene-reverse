package a;

/* loaded from: classes.dex */
public final class hj0 extends om1 implements as0 {
    public final /* synthetic */ Runnable g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hj0(Runnable runnable, kz kzVar) {
        super(2, kzVar);
        this.g = runnable;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new hj0(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        this.g.run();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        hj0 hj0Var = (hj0) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        hj0Var.e(ur1Var);
        return ur1Var;
    }
}
