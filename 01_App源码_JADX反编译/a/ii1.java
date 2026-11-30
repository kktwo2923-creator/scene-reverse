package a;

import java.util.concurrent.FutureTask;

/* loaded from: classes.dex */
public final class ii1 extends om1 implements as0 {
    public final /* synthetic */ FutureTask g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ii1(FutureTask futureTask, kz kzVar) {
        super(2, kzVar);
        this.g = futureTask;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ii1(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        this.g.run();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        ii1 ii1Var = (ii1) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        ii1Var.e(ur1Var);
        return ur1Var;
    }
}
