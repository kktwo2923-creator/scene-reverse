package a;

import android.view.MotionEvent;
import android.view.View;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final /* synthetic */ class oh0 implements View.OnTouchListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ hk0 d;

    public /* synthetic */ oh0(hk0 hk0Var, int i) {
        this.c = i;
        this.d = hk0Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i = this.c;
        hk0 hk0Var = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(hk0Var, "$guard");
                if (motionEvent != null && hk0Var.b(motionEvent)) {
                    break;
                }
                break;
            case 1:
                uh0 uh0Var = gi0.z;
                xk1.A(hk0Var, "$guard");
                if (motionEvent != null && hk0Var.b(motionEvent)) {
                    break;
                }
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                uh0 uh0Var2 = wi0.v;
                xk1.A(hk0Var, "$guard");
                if (motionEvent != null && hk0Var.b(motionEvent)) {
                    break;
                }
                break;
            default:
                uh0 uh0Var3 = bk0.g;
                xk1.A(hk0Var, "$guard");
                if (motionEvent != null && hk0Var.b(motionEvent)) {
                    break;
                }
                break;
        }
        return true;
    }
}
