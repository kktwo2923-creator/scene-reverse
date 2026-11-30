package a;

import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final /* synthetic */ class v60 implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ c70 d;

    public /* synthetic */ v60(c70 c70Var, int i) {
        this.c = i;
        this.d = c70Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        c70 c70Var = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(c70Var, "this$0");
                c70Var.d();
                break;
            case 1:
                xk1.A(c70Var, "this$0");
                c70Var.d();
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                xk1.A(c70Var, "this$0");
                ((y1) c70Var.b).b();
                break;
            case 3:
                xk1.A(c70Var, "this$0");
                ((y1) c70Var.b).b();
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                xk1.A(c70Var, "this$0");
                ((y1) c70Var.b).b();
                break;
            case 5:
                c70Var.c();
                break;
            default:
                c70Var.c();
                break;
        }
    }
}
