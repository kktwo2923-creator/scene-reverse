package a;

import android.view.KeyEvent;
import android.view.View;
import android.view.WindowManager;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final /* synthetic */ class cj0 implements View.OnKeyListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ cj0(int i, Object obj) {
        this.c = i;
        this.d = obj;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        int i2 = this.c;
        Object obj = this.d;
        switch (i2) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                sj0 sj0Var = (sj0) obj;
                xk1.A(sj0Var, "this$0");
                if (i == 4) {
                    sj0Var.a();
                    break;
                }
                break;
            case 1:
                uj0 uj0Var = (uj0) obj;
                WindowManager windowManager = uj0.e;
                xk1.A(uj0Var, "this$0");
                if (i == 4) {
                    uj0Var.a();
                    break;
                }
                break;
            default:
                xj0 xj0Var = (xj0) obj;
                xk1.A(xj0Var, "this$0");
                if (i == 4) {
                    xj0Var.a();
                    break;
                }
                break;
        }
        return true;
    }
}
