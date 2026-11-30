package a;

import com.omarea.ui.fps.CpuInstructionsView;

/* loaded from: classes.dex */
public final class z00 extends om1 implements as0 {
    public final /* synthetic */ CpuInstructionsView g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z00(CpuInstructionsView cpuInstructionsView, kz kzVar) {
        super(2, kzVar);
        this.g = cpuInstructionsView;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new z00(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        this.g.invalidate();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        z00 z00Var = (z00) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        z00Var.e(ur1Var);
        return ur1Var;
    }
}
