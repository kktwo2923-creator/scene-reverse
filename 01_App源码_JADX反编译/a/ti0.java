package a;

import android.view.View;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final /* synthetic */ class ti0 implements View.OnClickListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ wi0 d;

    public /* synthetic */ ti0(wi0 wi0Var, int i) {
        this.c = i;
        this.d = wi0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.c;
        wi0 wi0Var = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(wi0Var, "this$0");
                wi0Var.d();
                break;
            default:
                xk1.A(wi0Var, "this$0");
                wi0Var.b();
                break;
        }
    }
}
