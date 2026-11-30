package a;

import com.omarea.ui.procs.ProcessGroupView;

/* loaded from: classes.dex */
public final class w91 extends om1 implements as0 {
    public final /* synthetic */ ProcessGroupView g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w91(ProcessGroupView processGroupView, kz kzVar) {
        super(2, kzVar);
        this.g = processGroupView;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new w91(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        ProcessGroupView processGroupView = this.g;
        if (!processGroupView.h.isEmpty()) {
            processGroupView.f();
            processGroupView.g();
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        w91 w91Var = (w91) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        w91Var.e(ur1Var);
        return ur1Var;
    }
}
