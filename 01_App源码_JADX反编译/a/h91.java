package a;

import com.omarea.ui.fps.PowerView;

/* loaded from: classes.dex */
public final class h91 extends om1 implements as0 {
    public final /* synthetic */ PowerView g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h91(PowerView powerView, kz kzVar) {
        super(2, kzVar);
        this.g = powerView;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new h91(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        this.g.invalidate();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        h91 h91Var = (h91) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        h91Var.e(ur1Var);
        return ur1Var;
    }
}
