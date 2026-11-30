package a;

/* loaded from: classes.dex */
public final class b70 extends om1 implements as0 {
    public final /* synthetic */ c70 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b70(c70 c70Var, kz kzVar) {
        super(2, kzVar);
        this.g = c70Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new b70(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        c70 c70Var = this.g;
        if (!c70Var.f70a.isDestroyed()) {
            c70Var.f(true);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        b70 b70Var = (b70) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        b70Var.e(ur1Var);
        return ur1Var;
    }
}
