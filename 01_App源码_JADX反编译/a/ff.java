package a;

/* loaded from: classes.dex */
public final class ff extends om1 implements as0 {
    public final /* synthetic */ ed1 g;
    public final /* synthetic */ String h;
    public final /* synthetic */ String i;
    public final /* synthetic */ v80 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ff(ed1 ed1Var, String str, String str2, v80 v80Var, kz kzVar) {
        super(2, kzVar);
        this.g = ed1Var;
        this.h = str;
        this.i = str2;
        this.j = v80Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ff(this.g, this.h, this.i, this.j, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        lx0 lx0Var = lx0.f363a;
        lx0.k((String) this.g.c, "1", new Long(15000L));
        String str = this.h;
        if (xk1.g(str, "0")) {
            lx0.l(this.i, str);
        }
        this.j.a();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        ff ffVar = (ff) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        ffVar.e(ur1Var);
        return ur1Var;
    }
}
