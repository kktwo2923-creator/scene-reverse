package a;

/* loaded from: classes.dex */
public final class z20 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ wr0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z20(wr0 wr0Var, kz kzVar) {
        super(2, kzVar);
        this.h = wr0Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new z20(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            wr0 wr0Var = this.h;
            this.g = 1;
            gu guVar = new gu(xk1.A0(this));
            guVar.p();
            wr0Var.i(guVar);
            obj = guVar.o();
            if (obj == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return obj;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((z20) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
