package a;

/* loaded from: classes.dex */
public final class uh1 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ xg1 h;
    public final /* synthetic */ String i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uh1(xg1 xg1Var, String str, kz kzVar) {
        super(2, kzVar);
        this.h = xg1Var;
        this.i = str;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new uh1(this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            xg1 xg1Var = this.h;
            String str = this.i;
            this.g = 1;
            gu guVar = new gu(xk1.A0(this));
            guVar.p();
            String str2 = "";
            if (str == null) {
                try {
                    str = ga1.j();
                } catch (Exception unused) {
                }
            }
            str2 = xg1Var.k(str.concat("/ping"), "");
            guVar.j(str2);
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
        return ((uh1) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
