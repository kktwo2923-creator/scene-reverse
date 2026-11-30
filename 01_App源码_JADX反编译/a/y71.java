package a;

import com.omarea.sysmbol.PerfOptionsRender;

/* loaded from: classes.dex */
public final class y71 extends tx0 implements as0 {
    public final /* synthetic */ PerfOptionsRender d;
    public final /* synthetic */ wm1 e;
    public final /* synthetic */ v71 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y71(PerfOptionsRender perfOptionsRender, wm1 wm1Var, v71 v71Var) {
        super(2);
        this.d = perfOptionsRender;
        this.e = wm1Var;
        this.f = v71Var;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        mj1 mj1Var = (mj1) obj;
        ((Number) obj2).intValue();
        xk1.A(mj1Var, "option");
        String str = this.e.c;
        String b = this.f.b(mj1Var.c);
        xk1.x(b);
        PerfOptionsRender.b(this.d, str, b);
        return ur1.f627a;
    }
}
