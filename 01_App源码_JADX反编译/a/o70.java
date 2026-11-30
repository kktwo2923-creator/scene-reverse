package a;

/* loaded from: classes.dex */
public final class o70 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ a80 h;
    public final /* synthetic */ ff1 i;
    public final /* synthetic */ ed1 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o70(a80 a80Var, ff1 ff1Var, ed1 ed1Var, kz kzVar) {
        super(2, kzVar);
        this.h = a80Var;
        this.i = ff1Var;
        this.j = ed1Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new o70(this.h, this.i, this.j, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        a80 a80Var = this.h;
        if (i == 0) {
            xk1.B1(obj);
            this.g = 1;
            obj = a80.b(a80Var, this);
            if (obj == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        xe1 xe1Var = (xe1) obj;
        if (xe1Var != null) {
            String str = this.i.c;
            String str2 = (String) this.j.c;
            a80Var.getClass();
            ta1 ta1Var = new ta1(a80Var.f17a, String.valueOf(System.currentTimeMillis()));
            ta1.c(ta1Var);
            q30.K0(q30.b(za0.b), null, new s70(str, str2, xe1Var, a80Var, ta1Var, null), 3);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((o70) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
