package a;

import com.omarea.ui.fps.ThreadCPUView;

/* loaded from: classes.dex */
public final class wo1 extends om1 implements as0 {
    public final /* synthetic */ ThreadCPUView g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wo1(ThreadCPUView threadCPUView, kz kzVar) {
        super(2, kzVar);
        this.g = threadCPUView;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new wo1(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        ThreadCPUView threadCPUView = this.g;
        threadCPUView.f = false;
        threadCPUView.invalidate();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        wo1 wo1Var = (wo1) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        wo1Var.e(ur1Var);
        return ur1Var;
    }
}
