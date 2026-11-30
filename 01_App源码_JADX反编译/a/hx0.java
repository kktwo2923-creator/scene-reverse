package a;

/* loaded from: classes.dex */
public final class hx0 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ String h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hx0(String str, kz kzVar) {
        super(2, kzVar);
        this.h = str;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new hx0(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            lx0 lx0Var = lx0.f363a;
            this.g = 1;
            obj = lx0Var.e(this.h, this);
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
        return ((hx0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
