package a;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class pg1 extends om1 implements as0 {
    public int g;

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new pg1(2, kzVar);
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
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        ArrayList arrayList = ge0.f180a;
        ge0.c(zl.c);
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((pg1) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
