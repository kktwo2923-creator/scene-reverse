package a;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class g20 extends om1 implements as0 {
    public final /* synthetic */ String g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g20(String str, kz kzVar) {
        super(2, kzVar);
        this.g = str;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new g20(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        List w2 = am1.w2(this.g, new String[]{"|"}, 0, 6);
        if (w2.size() == 2 && f30.g != null) {
            String str = (String) w2.get(0);
            String str2 = (String) w2.get(1);
            xk1.A(str, "scene");
            xk1.A(str2, "mode");
            ym1 ym1Var = jt0.c;
            jt0.j = str;
            jt0.k = null;
            ql qlVar = a41.c;
            qlVar.getClass();
            qlVar.e = str;
            qlVar.d = str2;
            ArrayList arrayList = ge0.f180a;
            ge0.a(ne0.l, null);
            ge0.a(ne0.s, null);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        g20 g20Var = (g20) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        g20Var.e(ur1Var);
        return ur1Var;
    }
}
