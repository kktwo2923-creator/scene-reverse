package a;

/* loaded from: classes.dex */
public final class rq0 extends om1 implements as0 {
    public final /* synthetic */ zq0 g;
    public final /* synthetic */ String h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rq0(zq0 zq0Var, String str, kz kzVar) {
        super(2, kzVar);
        this.g = zq0Var;
        this.h = str;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new rq0(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        ex0[] ex0VarArr = zq0.v0;
        this.g.W().setText(this.h);
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        rq0 rq0Var = (rq0) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        rq0Var.e(ur1Var);
        return ur1Var;
    }
}
