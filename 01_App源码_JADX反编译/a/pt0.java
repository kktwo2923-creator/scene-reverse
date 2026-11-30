package a;

import com.omarea.ui.fps.GpuLoadView;

/* loaded from: classes.dex */
public final class pt0 extends om1 implements as0 {
    public final /* synthetic */ GpuLoadView g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pt0(GpuLoadView gpuLoadView, kz kzVar) {
        super(2, kzVar);
        this.g = gpuLoadView;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new pt0(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        this.g.invalidate();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        pt0 pt0Var = (pt0) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        pt0Var.e(ur1Var);
        return ur1Var;
    }
}
