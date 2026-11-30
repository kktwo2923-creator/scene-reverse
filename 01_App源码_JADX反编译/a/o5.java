package a;

/* loaded from: classes.dex */
public final class o5 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ p5 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o5(p5 p5Var, kz kzVar) {
        super(2, kzVar);
        this.h = p5Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new o5(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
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
                return ur1.f627a;
            }
            xk1.B1(obj);
        }
        f30 f30Var = f30.f142a;
        String packageName = this.h.getContext().getPackageName();
        xk1.z(packageName, "context.packageName");
        this.g = 2;
        if (f30Var.i("meminfo", new String[]{packageName}, this) == m00Var) {
            return m00Var;
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((o5) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
