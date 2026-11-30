package a;

import com.omarea.ui.bench.CyclesPowerView;

/* loaded from: classes.dex */
public final class r10 extends om1 implements as0 {
    public final /* synthetic */ CyclesPowerView g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r10(CyclesPowerView cyclesPowerView, kz kzVar) {
        super(2, kzVar);
        this.g = cyclesPowerView;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new r10(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        this.g.invalidate();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        r10 r10Var = (r10) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        r10Var.e(ur1Var);
        return ur1Var;
    }
}
