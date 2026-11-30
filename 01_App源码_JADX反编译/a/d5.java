package a;

/* loaded from: classes.dex */
public final class d5 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ pp h;
    public final /* synthetic */ String i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d5(pp ppVar, String str, kz kzVar) {
        super(2, kzVar);
        this.h = ppVar;
        this.i = str;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new d5(this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            t40 Z1 = this.h.Z1(this.i);
            this.g = 1;
            obj = Z1.o(this);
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
        return ((d5) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
