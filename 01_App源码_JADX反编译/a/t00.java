package a;

import com.omarea.ui.fps.CpuFrequencyStat;

/* loaded from: classes.dex */
public final class t00 extends om1 implements as0 {
    public final /* synthetic */ CpuFrequencyStat g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t00(CpuFrequencyStat cpuFrequencyStat, kz kzVar) {
        super(2, kzVar);
        this.g = cpuFrequencyStat;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new t00(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        this.g.invalidate();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        t00 t00Var = (t00) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        t00Var.e(ur1Var);
        return ur1Var;
    }
}
