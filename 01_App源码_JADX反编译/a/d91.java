package a;

import com.omarea.ui.power.PowerStatView;

/* loaded from: classes.dex */
public final class d91 extends om1 implements as0 {
    public final /* synthetic */ PowerStatView g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d91(PowerStatView powerStatView, kz kzVar) {
        super(2, kzVar);
        this.g = powerStatView;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new d91(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        this.g.b();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        d91 d91Var = (d91) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        d91Var.e(ur1Var);
        return ur1Var;
    }
}
