package a;

import com.omarea.ui.fps.DDRView;

/* loaded from: classes.dex */
public final class u10 extends om1 implements as0 {
    public final /* synthetic */ DDRView g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u10(DDRView dDRView, kz kzVar) {
        super(2, kzVar);
        this.g = dDRView;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new u10(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        this.g.invalidate();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        u10 u10Var = (u10) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        u10Var.e(ur1Var);
        return ur1Var;
    }
}
