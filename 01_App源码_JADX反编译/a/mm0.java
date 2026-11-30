package a;

import com.omarea.ui.fps.FpsDataView;

/* loaded from: classes.dex */
public final class mm0 extends om1 implements as0 {
    public final /* synthetic */ FpsDataView g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mm0(FpsDataView fpsDataView, kz kzVar) {
        super(2, kzVar);
        this.g = fpsDataView;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new mm0(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        this.g.invalidate();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        mm0 mm0Var = (mm0) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        mm0Var.e(ur1Var);
        return ur1Var;
    }
}
