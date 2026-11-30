package a;

/* loaded from: classes.dex */
public final class cq extends om1 implements as0 {
    public int g;
    public final /* synthetic */ fq h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cq(fq fqVar, kz kzVar) {
        super(2, kzVar);
        this.h = fqVar;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new cq(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        fq fqVar = this.h;
        if (i == 0) {
            xk1.B1(obj);
            this.g = 1;
            if (q30.I(1000L, this) == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xk1.B1(obj);
                int i2 = fq.E;
                fqVar.getClass();
                if (fq.g() && fqVar.u.length() > 0) {
                    String str = a41.i;
                    fqVar.u = str;
                    fqVar.e(str, "standby", "dynamic");
                }
                return ur1.f627a;
            }
            xk1.B1(obj);
        }
        if (!fqVar.y) {
            zl zlVar = zl.c;
            zl.e();
            fqVar.k();
            this.g = 2;
            if (fqVar.A.e(true, 30, this) == m00Var) {
                return m00Var;
            }
            int i22 = fq.E;
            fqVar.getClass();
            if (fq.g()) {
                String str2 = a41.i;
                fqVar.u = str2;
                fqVar.e(str2, "standby", "dynamic");
            }
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((cq) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
