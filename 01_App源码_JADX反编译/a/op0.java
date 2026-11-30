package a;

/* loaded from: classes.dex */
public final class op0 extends om1 implements as0 {
    public boolean g;
    public int h;
    public final /* synthetic */ boolean i;
    public final /* synthetic */ pp0 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public op0(boolean z, pp0 pp0Var, kz kzVar) {
        super(2, kzVar);
        this.i = z;
        this.j = pp0Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new op0(this.i, this.j, kzVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004e, code lost:
    
        if (a.a41.d() == false) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0064 A[RETURN] */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        boolean d;
        y01 y01Var;
        np0 np0Var;
        m00 m00Var = m00.c;
        int i = this.h;
        pp0 pp0Var = this.j;
        boolean z = true;
        if (i == 0) {
            xk1.B1(obj);
            d = new kq1().d();
            if (this.i) {
                f30 f30Var = f30.f142a;
                this.g = d;
                this.h = 1;
                obj = f30Var.x(this);
                if (obj == m00Var) {
                    return m00Var;
                }
            }
            z = false;
            j40 j40Var = za0.f763a;
            y01Var = a11.f10a;
            np0Var = new np0(pp0Var, d, z, null);
            this.h = 2;
            if (q30.L1(y01Var, np0Var, this) == m00Var) {
                return m00Var;
            }
            return ur1.f627a;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
            return ur1.f627a;
        }
        d = this.g;
        xk1.B1(obj);
        if (((Boolean) obj).booleanValue()) {
            pp0Var.u0.getClass();
        }
        z = false;
        j40 j40Var2 = za0.f763a;
        y01Var = a11.f10a;
        np0Var = new np0(pp0Var, d, z, null);
        this.h = 2;
        if (q30.L1(y01Var, np0Var, this) == m00Var) {
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((op0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
