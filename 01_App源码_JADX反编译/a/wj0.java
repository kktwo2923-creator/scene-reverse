package a;

/* loaded from: classes.dex */
public final class wj0 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ s40 h;
    public final /* synthetic */ String i;
    public final /* synthetic */ xj0 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wj0(s40 s40Var, String str, xj0 xj0Var, kz kzVar) {
        super(2, kzVar);
        this.h = s40Var;
        this.i = str;
        this.j = xj0Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new wj0(this.h, this.i, this.j, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            this.g = 1;
            obj = this.h.i(this);
            if (obj == m00Var) {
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
        lp lpVar = (lp) obj;
        String str = this.i;
        if (am1.d2(str, ".")) {
            str = str.substring(am1.n2(str, ".", 6));
            xk1.z(str, "this as java.lang.String).substring(startIndex)");
        }
        j40 j40Var = za0.f763a;
        y01 y01Var = a11.f10a;
        vj0 vj0Var = new vj0(lpVar, this.j, str, null);
        this.g = 2;
        if (q30.L1(y01Var, vj0Var, this) == m00Var) {
            return m00Var;
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((wj0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
