package a;

/* loaded from: classes.dex */
public final class q70 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ff1 h;
    public final /* synthetic */ String i;
    public final /* synthetic */ a80 j;
    public final /* synthetic */ v80 k;
    public final /* synthetic */ String l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q70(ff1 ff1Var, String str, a80 a80Var, v80 v80Var, String str2, kz kzVar) {
        super(2, kzVar);
        this.h = ff1Var;
        this.i = str;
        this.j = a80Var;
        this.k = v80Var;
        this.l = str2;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new q70(this.h, this.i, this.j, this.k, this.l, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            String str = this.h.c;
            xk1.A(str, "src");
            String str2 = this.i;
            xk1.A(str2, "dst");
            f30 f30Var = f30.f142a;
            boolean g = xk1.g(f30.M("move", str + ":" + str2, null), "true");
            y01 y01Var = a11.f10a;
            p70 p70Var = new p70(g, this.j, this.k, this.l, null);
            this.g = 1;
            if (q30.L1(y01Var, p70Var, this) == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((q70) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
