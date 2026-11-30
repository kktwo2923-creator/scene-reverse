package a;

import java.util.List;

/* loaded from: classes.dex */
public final class rm1 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ sm1 h;
    public final /* synthetic */ String i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rm1(sm1 sm1Var, String str, kz kzVar) {
        super(2, kzVar);
        this.h = sm1Var;
        this.i = str;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new rm1(this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            lx0 lx0Var = lx0.f363a;
            sm1 sm1Var = this.h;
            String str = sm1Var.m;
            StringBuilder sb = new StringBuilder("vm_swappiness=");
            String str2 = this.i;
            sb.append(str2);
            y61 y61Var = new y61(str, sb.toString());
            String h = dl1.h("kswapd_swappiness=", str2);
            String str3 = sm1Var.m;
            List P2 = ww.P2(xk1.h(y61Var, new y61(str3, h), new y61(str3, dl1.h("swapd_swappiness=", str2))));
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
        return ((rm1) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
