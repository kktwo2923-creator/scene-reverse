package a;

/* loaded from: classes.dex */
public final class h20 extends om1 implements as0 {
    public final /* synthetic */ ed1 g;
    public final /* synthetic */ ed1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h20(ed1 ed1Var, ed1 ed1Var2, kz kzVar) {
        super(2, kzVar);
        this.g = ed1Var;
        this.h = ed1Var2;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new h20(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        mg1 mg1Var = f30.g;
        if (mg1Var != null) {
            mg1Var.a((String) this.g.c, (String) this.h.c);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        h20 h20Var = (h20) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        h20Var.e(ur1Var);
        return ur1Var;
    }
}
