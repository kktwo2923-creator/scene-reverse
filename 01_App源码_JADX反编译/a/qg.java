package a;

import java.util.concurrent.FutureTask;

/* loaded from: classes.dex */
public final class qg extends om1 implements as0 {
    public final /* synthetic */ FutureTask g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qg(FutureTask futureTask, kz kzVar) {
        super(2, kzVar);
        this.g = futureTask;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new qg(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        for (int i = 0; i < 6; i++) {
            f30 f30Var = f30.f142a;
            if (f30.r()) {
                break;
            }
            f30.U(300L);
        }
        f30 f30Var2 = f30.f142a;
        if (f30.r()) {
            this.g.cancel(true);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        qg qgVar = (qg) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        qgVar.e(ur1Var);
        return ur1Var;
    }
}
