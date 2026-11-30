package a;

import android.app.Application;
import android.content.Context;
import com.omarea.Scene;

/* loaded from: classes.dex */
public final class d1 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ mz h;
    public final /* synthetic */ Context i;
    public final /* synthetic */ Runnable j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(mz mzVar, Context context, Runnable runnable, kz kzVar) {
        super(2, kzVar);
        this.h = mzVar;
        this.i = context;
        this.j = runnable;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new d1(this.h, this.i, this.j, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        mz mzVar = this.h;
        if (i == 0) {
            xk1.B1(obj);
            fq fqVar = Scene.e;
            Application u = nv1.u();
            mzVar.getClass();
            mz.U(u);
            f30 f30Var = f30.f142a;
            f30.E(null);
            this.g = 1;
            if (q30.I(500L, this) == m00Var) {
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
        j40 j40Var = za0.f763a;
        y01 y01Var = a11.f10a;
        c1 c1Var = new c1(mzVar, this.i, this.j, null);
        this.g = 2;
        if (q30.L1(y01Var, c1Var, this) == m00Var) {
            return m00Var;
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((d1) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
