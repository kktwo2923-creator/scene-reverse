package a;

/* loaded from: classes.dex */
public final class l30 extends om1 implements wr0 {
    public int g;
    public final /* synthetic */ ne0 h;
    public final /* synthetic */ int i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l30(ne0 ne0Var, int i, kz kzVar) {
        super(1, kzVar);
        this.h = ne0Var;
        this.i = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x004c A[PHI: r5
      0x004c: PHI (r5v10 java.lang.Object) = (r5v5 java.lang.Object), (r5v0 java.lang.Object) binds: [B:15:0x0049, B:5:0x000c] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            if (this.h == ne0.j) {
                f30 f30Var = f30.f142a;
                this.g = 1;
                obj = f30Var.x(this);
                if (obj == m00Var) {
                    return m00Var;
                }
            }
            f30 f30Var2 = f30.f142a;
            this.g = 2;
            obj = f30Var2.y(this.i, "", this);
            return obj != m00Var ? m00Var : obj;
        }
        if (i != 1) {
            if (i == 2) {
                xk1.B1(obj);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        xk1.B1(obj);
        if (!((Boolean) obj).booleanValue()) {
            f30 f30Var3 = f30.f142a;
            f30.Q();
        }
        f30 f30Var22 = f30.f142a;
        this.g = 2;
        obj = f30Var22.y(this.i, "", this);
        if (obj != m00Var) {
        }
    }

    @Override // a.wr0
    public final Object i(Object obj) {
        return new l30(this.h, this.i, (kz) obj).e(ur1.f627a);
    }
}
