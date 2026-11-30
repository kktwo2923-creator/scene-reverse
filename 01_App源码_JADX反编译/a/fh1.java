package a;

/* loaded from: classes.dex */
public final class fh1 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ StringBuilder h;
    public final /* synthetic */ int i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fh1(StringBuilder sb, int i, kz kzVar) {
        super(2, kzVar);
        this.h = sb;
        this.i = i;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new fh1(this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            ga1 ga1Var = kh1.m;
            f30 f30Var = f30.f142a;
            String sb = this.h.toString();
            xk1.z(sb, "cmds.toString()");
            int i2 = this.i * 1000;
            this.g = 1;
            jw0 jw0Var = new jw0();
            jw0Var.o(sb, "shell");
            jw0Var.p("delay", i2);
            String jw0Var2 = jw0Var.toString();
            xk1.z(jw0Var2, "task.toString()");
            obj = f30.L(f30Var, "shell-delayed-add", jw0Var2, new Long(1000L), this, 8);
            if (obj == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        kh1.n = (String) obj;
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((fh1) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
