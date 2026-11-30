package a;

import com.omarea.ui.fps.CpuLoadsView;

/* loaded from: classes.dex */
public final class b10 extends om1 implements as0 {
    public final /* synthetic */ CpuLoadsView g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b10(CpuLoadsView cpuLoadsView, kz kzVar) {
        super(2, kzVar);
        this.g = cpuLoadsView;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new b10(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        this.g.invalidate();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        b10 b10Var = (b10) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        b10Var.e(ur1Var);
        return ur1Var;
    }
}
