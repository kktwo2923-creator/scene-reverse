package a;

import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final /* synthetic */ class u60 implements Runnable {
    public final /* synthetic */ int c = 1;
    public final /* synthetic */ c70 d;
    public final /* synthetic */ ed1 e;

    public /* synthetic */ u60(c70 c70Var, ed1 ed1Var) {
        this.d = c70Var;
        this.e = ed1Var;
    }

    public /* synthetic */ u60(ed1 ed1Var, c70 c70Var) {
        this.e = ed1Var;
        this.d = c70Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        ed1 ed1Var = this.e;
        c70 c70Var = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(ed1Var, "$d");
                xk1.A(c70Var, "this$0");
                ((u80) ed1Var.c).a();
                new w31(c70Var.f70a, c70Var.b, c70Var.c).d();
                break;
            default:
                xk1.A(c70Var, "this$0");
                xk1.A(ed1Var, "$d");
                new hm1(c70Var.f70a, c70Var.c, new sg(1, c70Var)).v();
                ((u80) ed1Var.c).a();
                break;
        }
    }
}
