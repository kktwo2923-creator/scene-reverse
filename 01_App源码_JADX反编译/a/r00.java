package a;

import com.omarea.ui.fps.CpuCyclesView;

/* loaded from: classes.dex */
public final class r00 extends om1 implements as0 {
    public final /* synthetic */ CpuCyclesView g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r00(CpuCyclesView cpuCyclesView, kz kzVar) {
        super(2, kzVar);
        this.g = cpuCyclesView;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new r00(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        this.g.invalidate();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        r00 r00Var = (r00) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        r00Var.e(ur1Var);
        return ur1Var;
    }
}
