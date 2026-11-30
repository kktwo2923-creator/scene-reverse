package a;

import com.omarea.ui.BlurViewLinearLayout;

/* loaded from: classes.dex */
public final class jp0 extends om1 implements as0 {
    public final /* synthetic */ pp0 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jp0(pp0 pp0Var, kz kzVar) {
        super(2, kzVar);
        this.g = pp0Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new jp0(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        ex0[] ex0VarArr = pp0.x0;
        pp0 pp0Var = this.g;
        pp0Var.getClass();
        ((BlurViewLinearLayout) pp0Var.h0.a(pp0.x0[11])).setVisibility(((Boolean) ((ym1) ((xx0) new kq1().f)).a()).booleanValue() ? 0 : 8);
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        jp0 jp0Var = (jp0) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        jp0Var.e(ur1Var);
        return ur1Var;
    }
}
