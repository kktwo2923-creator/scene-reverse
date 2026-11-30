package a;

import android.content.Context;
import android.widget.CompoundButton;

/* loaded from: classes.dex */
public final class nj0 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ rs h;
    public final /* synthetic */ CompoundButton i;
    public final /* synthetic */ Context j;
    public final /* synthetic */ Runnable k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nj0(rs rsVar, CompoundButton compoundButton, Context context, Runnable runnable, kz kzVar) {
        super(2, kzVar);
        this.h = rsVar;
        this.i = compoundButton;
        this.j = context;
        this.k = runnable;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new nj0(this.h, this.i, this.j, this.k, kzVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0073 A[RETURN] */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        boolean z;
        boolean z2;
        y01 y01Var;
        mj0 mj0Var;
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            try {
                this.h.getClass();
                z = rs.b();
            } catch (Exception unused) {
                z = false;
            }
            if (z) {
                if (rs.i == null) {
                    f30 f30Var = f30.f142a;
                    String M = f30.M("charge-control", "status", null);
                    rs.i = xk1.g(M, "error") ? null : Boolean.valueOf(xk1.g(M, "true"));
                }
                if (xk1.g(rs.i, Boolean.TRUE)) {
                    z2 = true;
                    j40 j40Var = za0.f763a;
                    y01Var = a11.f10a;
                    mj0Var = new mj0(z, this.i, z2, this.j, this.k, this.h, null);
                    this.g = 1;
                    if (q30.L1(y01Var, mj0Var, this) == m00Var) {
                        return m00Var;
                    }
                }
            }
            z2 = false;
            j40 j40Var2 = za0.f763a;
            y01Var = a11.f10a;
            mj0Var = new mj0(z, this.i, z2, this.j, this.k, this.h, null);
            this.g = 1;
            if (q30.L1(y01Var, mj0Var, this) == m00Var) {
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((nj0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
