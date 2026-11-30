package a;

/* loaded from: classes.dex */
public final class m20 extends om1 implements as0 {
    public int g;
    public /* synthetic */ Object h;

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        m20 m20Var = new m20(2, kzVar);
        m20Var.h = obj;
        return m20Var;
    }

    @Override // a.nr
    public final Object e(Object obj) {
        l00 l00Var;
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            l00Var = (l00) this.h;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l00Var = (l00) this.h;
            xk1.B1(obj);
        }
        do {
            lw0 lw0Var = (lw0) l00Var.b().g(mz.f);
            if (lw0Var != null && !lw0Var.a()) {
                return null;
            }
            f30 f30Var = f30.f142a;
            String M = f30.M("self-activate", "", new Long(5000L));
            if (!xk1.g(M, "error")) {
                return M;
            }
            this.h = l00Var;
            this.g = 1;
        } while (q30.I(300L, this) != m00Var);
        return m00Var;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((m20) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
