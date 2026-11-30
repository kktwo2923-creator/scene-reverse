package a;

import java.util.List;

/* loaded from: classes.dex */
public final class qm1 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ sm1 h;
    public final /* synthetic */ String i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qm1(sm1 sm1Var, String str, kz kzVar) {
        super(2, kzVar);
        this.h = sm1Var;
        this.i = str;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new qm1(this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            lx0 lx0Var = lx0.f363a;
            sm1 sm1Var = this.h;
            String e = wk1.e(sm1Var.l, "/hybridswapd_swappiness");
            String str = this.i;
            y61 y61Var = new y61(e, str);
            StringBuilder sb = new StringBuilder();
            String str2 = sm1Var.l;
            List P2 = ww.P2(xk1.h(y61Var, new y61(dl1.k(sb, str2, "/vm_swappiness_threshold1"), str), new y61(wk1.e(str2, "/vm_swappiness_threshold2"), str)));
            this.g = 1;
            if (lx0.m(P2, this) == m00Var) {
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
        return ((qm1) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
