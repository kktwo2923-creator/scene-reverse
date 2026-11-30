package a;

import android.view.View;

/* loaded from: classes.dex */
public final class cp0 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ View h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cp0(View view, kz kzVar) {
        super(2, kzVar);
        this.h = view;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new cp0(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            rt rtVar = new rt();
            String o = rt.o("");
            z30 z30Var = za0.b;
            bp0 bp0Var = new bp0(o, rtVar, this.h, null);
            this.g = 1;
            if (q30.L1(z30Var, bp0Var, this) == m00Var) {
                return m00Var;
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
        return ((cp0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
