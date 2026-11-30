package a;

import com.omarea.ui.fps.FrameTimeView;

/* loaded from: classes.dex */
public final class dr0 extends om1 implements as0 {
    public final /* synthetic */ FrameTimeView g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dr0(FrameTimeView frameTimeView, kz kzVar) {
        super(2, kzVar);
        this.g = frameTimeView;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new dr0(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        this.g.invalidate();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        dr0 dr0Var = (dr0) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        dr0Var.e(ur1Var);
        return ur1Var;
    }
}
