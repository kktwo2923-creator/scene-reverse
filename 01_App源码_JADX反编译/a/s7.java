package a;

/* loaded from: classes.dex */
public final class s7 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ y51 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s7(y51 y51Var, kz kzVar) {
        super(2, kzVar);
        this.h = y51Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new s7(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            String str = this.h.f738a;
            this.g = 1;
            if (f30.L(f30.f142a, "pull-confirm", str, null, this, 12) == m00Var) {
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
        return ((s7) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
