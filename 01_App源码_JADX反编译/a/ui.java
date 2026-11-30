package a;

/* loaded from: classes.dex */
public final class ui extends om1 implements as0 {
    public int g;
    public final /* synthetic */ zi h;
    public final /* synthetic */ String i;
    public final /* synthetic */ vi j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ui(zi ziVar, String str, vi viVar, kz kzVar) {
        super(2, kzVar);
        this.h = ziVar;
        this.i = str;
        this.j = viVar;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ui(this.h, this.i, this.j, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        String str = this.i;
        if (i == 0) {
            xk1.B1(obj);
            pp ppVar = this.h.p;
            xk1.z(str, "app");
            t40 Z1 = ppVar.Z1(str);
            this.g = 1;
            obj = Z1.o(this);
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
        vi viVar = this.j;
        String str2 = viVar.A;
        if (str2 == null) {
            xk1.C1("packageName");
            throw null;
        }
        if (xk1.g(str2, str)) {
            j40 j40Var = za0.f763a;
            y01 y01Var = a11.f10a;
            ti tiVar = new ti(viVar, lpVar, null);
            this.g = 2;
            if (q30.L1(y01Var, tiVar, this) == m00Var) {
                return m00Var;
            }
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((ui) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
