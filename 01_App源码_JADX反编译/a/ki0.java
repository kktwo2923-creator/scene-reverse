package a;

/* loaded from: classes.dex */
public final class ki0 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ li0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ki0(li0 li0Var, kz kzVar) {
        super(2, kzVar);
        this.h = li0Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ki0(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            k21 k21Var = (k21) this.h.q.a();
            this.g = 1;
            obj = k21Var.b(this);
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
        return ((ki0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
