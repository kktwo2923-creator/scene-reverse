package a;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class f20 extends om1 implements as0 {
    public final /* synthetic */ String g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f20(String str, kz kzVar) {
        super(2, kzVar);
        this.g = str;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new f20(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        if (f30.g != null) {
            String str = this.g;
            xk1.A(str, "message");
            if (gh0.i) {
                ArrayList arrayList = ge0.f180a;
                ge0.a(ne0.x, sq.e2(new y61("json", str)));
            } else {
                j40 j40Var = za0.f763a;
                q30.K0(q30.b(a11.f10a), null, new lg1(str, null), 3);
            }
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        f20 f20Var = (f20) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        f20Var.e(ur1Var);
        return ur1Var;
    }
}
