package a;

/* loaded from: classes.dex */
public final class u70 extends om1 implements as0 {
    public final /* synthetic */ v80 g;
    public final /* synthetic */ a80 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u70(v80 v80Var, a80 a80Var, kz kzVar) {
        super(2, kzVar);
        this.g = v80Var;
        this.h = a80Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new u70(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        this.g.a();
        lr0 lr0Var = this.h.b;
        if (lr0Var != null) {
            lr0Var.b();
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        u70 u70Var = (u70) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        u70Var.e(ur1Var);
        return ur1Var;
    }
}
