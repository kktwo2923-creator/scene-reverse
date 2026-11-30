package a;

/* loaded from: classes.dex */
public final class e9 extends om1 implements as0 {
    public final /* synthetic */ a81 g;
    public final /* synthetic */ String h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e9(a81 a81Var, String str, kz kzVar) {
        super(2, kzVar);
        this.g = a81Var;
        this.h = str;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new e9(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        mh1 mh1Var = new mh1();
        String str = this.g.j;
        xk1.A(str, "cloudId");
        String str2 = this.h;
        xk1.A(str2, "remark");
        try {
            String concat = ga1.j().concat("/pvp/user-report-remark");
            cf1 cf1Var = new cf1(2, str, str2);
            xw0 xw0Var = new xw0();
            cf1Var.i(xw0Var);
            String jw0Var = xw0Var.toString();
            xk1.z(jw0Var, "cloudId: String, remark:…\n            }.toString()");
            mh1Var.k(concat, jw0Var);
        } catch (Exception e) {
            e.getMessage();
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        e9 e9Var = (e9) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        e9Var.e(ur1Var);
        return ur1Var;
    }
}
