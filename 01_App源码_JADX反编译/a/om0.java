package a;

import com.omarea.ui.fps.FpsJankView;

/* loaded from: classes.dex */
public final class om0 extends om1 implements as0 {
    public final /* synthetic */ FpsJankView g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public om0(FpsJankView fpsJankView, kz kzVar) {
        super(2, kzVar);
        this.g = fpsJankView;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new om0(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        this.g.invalidate();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        om0 om0Var = (om0) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        om0Var.e(ur1Var);
        return ur1Var;
    }
}
