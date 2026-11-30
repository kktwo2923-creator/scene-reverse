package a;

import com.omarea.ui.fps.FrameTimeView2;

/* loaded from: classes.dex */
public final class fr0 extends om1 implements as0 {
    public final /* synthetic */ FrameTimeView2 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fr0(FrameTimeView2 frameTimeView2, kz kzVar) {
        super(2, kzVar);
        this.g = frameTimeView2;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new fr0(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        this.g.invalidate();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        fr0 fr0Var = (fr0) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        fr0Var.e(ur1Var);
        return ur1Var;
    }
}
