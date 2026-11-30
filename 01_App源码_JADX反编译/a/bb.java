package a;

/* loaded from: classes.dex */
public final class bb extends om1 implements as0 {
    public int g;
    public final /* synthetic */ String h;
    public final /* synthetic */ String i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bb(String str, String str2, kz kzVar) {
        super(2, kzVar);
        this.h = str;
        this.i = str2;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new bb(this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            f30 f30Var = f30.f142a;
            StringBuilder sb = new StringBuilder("am start -n ");
            sb.append(this.h);
            sb.append("/");
            String k = dl1.k(sb, this.i, " -f 0x10200000");
            this.g = 1;
            if (f30.L(f30Var, "exec-shell", k, null, this, 12) == m00Var) {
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
        return ((bb) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
