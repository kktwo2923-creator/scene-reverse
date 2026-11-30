package a;

import com.omarea.ui.fps.FrameTimeView3;

/* loaded from: classes.dex */
public final class ir0 extends om1 implements as0 {
    public final /* synthetic */ FrameTimeView3 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ir0(FrameTimeView3 frameTimeView3, kz kzVar) {
        super(2, kzVar);
        this.g = frameTimeView3;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ir0(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        this.g.invalidate();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        ir0 ir0Var = (ir0) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        ir0Var.e(ur1Var);
        return ur1Var;
    }
}
