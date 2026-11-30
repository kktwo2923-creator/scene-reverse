package a;

/* loaded from: classes.dex */
public final class u20 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ String h;
    public final /* synthetic */ String i;
    public final /* synthetic */ Long j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u20(String str, String str2, Long l, kz kzVar) {
        super(2, kzVar);
        this.h = str;
        this.i = str2;
        this.j = l;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new u20(this.h, this.i, this.j, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            f30 f30Var = f30.f142a;
            String str = this.h;
            String str2 = this.i;
            Long l = this.j;
            this.g = 1;
            obj = f30.L(f30Var, str, str2, l, this, 8);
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
        return ((u20) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
