package a;

import java.util.concurrent.FutureTask;

/* loaded from: classes.dex */
public final class ei1 extends om1 implements as0 {
    public final /* synthetic */ FutureTask g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ei1(FutureTask futureTask, kz kzVar) {
        super(2, kzVar);
        this.g = futureTask;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ei1(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        this.g.run();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        ei1 ei1Var = (ei1) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        ei1Var.e(ur1Var);
        return ur1Var;
    }
}
