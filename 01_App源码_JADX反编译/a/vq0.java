package a;

/* loaded from: classes.dex */
public final class vq0 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ zq0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vq0(zq0 zq0Var, kz kzVar) {
        super(2, kzVar);
        this.h = zq0Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new vq0(this.h, kzVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0057 A[RETURN] */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        y01 y01Var;
        uq0 uq0Var;
        m00 m00Var = m00.c;
        int i = this.g;
        zq0 zq0Var = this.h;
        if (i == 0) {
            xk1.B1(obj);
            c3 c3Var = new c3(zq0Var.L());
            this.g = 1;
            if (c3Var.a(null, this) == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    xk1.B1(obj);
                    return ur1.f627a;
                }
                xk1.B1(obj);
                j40 j40Var = za0.f763a;
                y01Var = a11.f10a;
                uq0Var = new uq0(zq0Var, null);
                this.g = 3;
                if (q30.L1(y01Var, uq0Var, this) == m00Var) {
                    return m00Var;
                }
                return ur1.f627a;
            }
            xk1.B1(obj);
        }
        this.g = 2;
        if (q30.I(1000L, this) == m00Var) {
            return m00Var;
        }
        j40 j40Var2 = za0.f763a;
        y01Var = a11.f10a;
        uq0Var = new uq0(zq0Var, null);
        this.g = 3;
        if (q30.L1(y01Var, uq0Var, this) == m00Var) {
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((vq0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
