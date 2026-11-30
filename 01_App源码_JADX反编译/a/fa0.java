package a;

import android.view.View;

/* loaded from: classes.dex */
public final class fa0 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ w31 h;
    public final /* synthetic */ View i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa0(w31 w31Var, View view, kz kzVar) {
        super(2, kzVar);
        this.h = w31Var;
        this.i = view;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new fa0(this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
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
        ea0 ea0Var = new ea0(this.h, this.i, null);
        this.g = 2;
        if (q30.L1(y01Var, ea0Var, this) == m00Var) {
            return m00Var;
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((fa0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
