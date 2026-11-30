package a;

import android.view.View;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final /* synthetic */ class n80 implements View.OnClickListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ u80 d;
    public final /* synthetic */ Runnable e;

    public /* synthetic */ n80(u80 u80Var, Runnable runnable, int i) {
        this.c = i;
        this.d = u80Var;
        this.e = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.c;
        Runnable runnable = this.e;
        u80 u80Var = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(u80Var, "$dialog");
                u80Var.a();
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 1:
                xk1.A(u80Var, "$dialog");
                u80Var.a();
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                xk1.A(u80Var, "$dialog");
                u80Var.a();
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 3:
                xk1.A(u80Var, "$dialog");
                u80Var.a();
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                xk1.A(u80Var, "$dialog");
                u80Var.a();
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                xk1.A(u80Var, "$dialog");
                u80Var.a();
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
