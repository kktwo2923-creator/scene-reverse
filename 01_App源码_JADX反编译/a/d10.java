package a;

import com.omarea.ui.fps.CpuTemperatureView;

/* loaded from: classes.dex */
public final class d10 extends om1 implements as0 {
    public final /* synthetic */ CpuTemperatureView g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d10(CpuTemperatureView cpuTemperatureView, kz kzVar) {
        super(2, kzVar);
        this.g = cpuTemperatureView;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new d10(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        this.g.invalidate();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        d10 d10Var = (d10) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        d10Var.e(ur1Var);
        return ur1Var;
    }
}
