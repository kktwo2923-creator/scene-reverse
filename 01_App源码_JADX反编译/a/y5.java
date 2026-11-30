package a;

import com.omarea.vtools.activities.ActivityChargeControl;

/* loaded from: classes.dex */
public final class y5 extends om1 implements as0 {
    public final /* synthetic */ ActivityChargeControl g;
    public final /* synthetic */ int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y5(ActivityChargeControl activityChargeControl, int i, kz kzVar) {
        super(2, kzVar);
        this.g = activityChargeControl;
        this.h = i;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new y5(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        this.g.G.getClass();
        rs.j(this.h, false);
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        y5 y5Var = (y5) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        y5Var.e(ur1Var);
        return ur1Var;
    }
}
