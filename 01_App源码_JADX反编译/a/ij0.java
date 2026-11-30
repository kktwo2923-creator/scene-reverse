package a;

/* loaded from: classes.dex */
public final class ij0 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ sj0 h;
    public final /* synthetic */ int i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ Runnable k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ij0(sj0 sj0Var, int i, boolean z, Runnable runnable, kz kzVar) {
        super(2, kzVar);
        this.h = sj0Var;
        this.i = i;
        this.j = z;
        this.k = runnable;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ij0(this.h, this.i, this.j, this.k, kzVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0073 A[RETURN] */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        ur1 ur1Var = ur1.f627a;
        if (i == 0) {
            xk1.B1(obj);
            pd1 pd1Var = this.h.k;
            this.g = 1;
            pd1Var.getClass();
            Object L = f30.L(f30.f142a, "set-refresh-rate", String.valueOf(this.i), new Long(500L), this, 8);
            if (L != m00Var) {
                L = ur1Var;
            }
            if (L == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        xk1.B1(obj);
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xk1.B1(obj);
                j40 j40Var = za0.f763a;
                y01 y01Var = a11.f10a;
                hj0 hj0Var = new hj0(this.k, null);
                this.g = 3;
                return q30.L1(y01Var, hj0Var, this) != m00Var ? m00Var : ur1Var;
            }
            xk1.B1(obj);
        }
        if (!this.j) {
            this.g = 2;
            if (q30.I(200L, this) == m00Var) {
                return m00Var;
            }
            j40 j40Var2 = za0.f763a;
            y01 y01Var2 = a11.f10a;
            hj0 hj0Var2 = new hj0(this.k, null);
            this.g = 3;
            if (q30.L1(y01Var2, hj0Var2, this) != m00Var) {
            }
        }
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((ij0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
