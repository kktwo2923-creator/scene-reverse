package a;

import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityPowerBench;
import com.omarea.vtools.activities.ActivitySwap;

/* loaded from: classes.dex */
public final /* synthetic */ class wd implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ lr0 d;

    public /* synthetic */ wd(lr0 lr0Var, int i) {
        this.c = i;
        this.d = lr0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        lr0 lr0Var = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ex0[] ex0VarArr = ActivityPowerBench.U;
                xk1.A(lr0Var, "$tmp0");
                lr0Var.b();
                break;
            case 1:
                ex0[] ex0VarArr2 = ActivitySwap.X;
                xk1.A(lr0Var, "$tmp0");
                lr0Var.b();
                break;
            default:
                ex0[] ex0VarArr3 = pp0.x0;
                xk1.A(lr0Var, "$next");
                lr0Var.b();
                break;
        }
    }
}
